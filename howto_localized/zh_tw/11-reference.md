[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](10-other-mods.md)

# 參考資料

## 值清單

*值清單*

### 接受的名稱

*值清單*

下方表格中凡是寫著「其中一種材料」之類的地方，解析器都接受以下這些名稱。無法辨識的名稱會記入日誌，並以預設值取代。

**方塊材料。** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`。遊戲本身已不再有材料；每個名稱的作用就是該材料在 1.12.2 上的作用：它決定地圖顏色、方塊是否需要工具才會掉落東西、活塞如何對待它、熔岩是否會點燃它、流動的液體是否會沖走它，以及放置的方塊是否會取代它。

**音效類型。** `wood`、`ground`、`plant`、`stone`、`metal`、`glass`、`cloth`、`sand`、`snow`、`ladder`、`anvil`、`slime`。

**地圖顏色。** `air`、`grass`、`sand`、`cloth`、`tnt`、`ice`、`iron`、`foliage`、`snow`、`clay`、`dirt`、`stone`、`water`、`wood`、`quartz`、`adobe`、`magenta`、`light_blue`、`yellow`、`lime`、`pink`、`gray`、`silver`、`cyan`、`purple`、`blue`、`brown`、`green`、`red`、`black`、`gold`、`diamond`、`lapis`、`emerald`、`obsidian`、`netherrack`。

**彩現層。** `solid`、`cutout`、`cutout_mipped`、`translucent`。留空時，方塊會依其類型挑選合適的一個。

**稀有度。** `common`、`uncommon`、`rare`、`epic`。

**火把粒子。** `none`、`flame`、`colored`。`colored` 使用 `particleColor`。

**工具類別。** `pickaxe`、`axe`、`shovel`、`hoe`、`sword`。

**盔甲欄位。** `head` 或 `helmet`、`chest` 或 `chestplate`、`legs` 或 `leggings`、`feet` 或 `boots`。

**色調。** `biome`、`none`，或六位數的十六進位顏色。定義中任何地方的顏色都是十六進位，前面可以有或沒有 `#`。

**物品選擇器。** 凡是列表接受物品名稱的地方（禁用或鎖定檔案、配方檔案的 `inputs`、工具提示列表），`"@tab:<id>"` 代表創造模式分頁中該 id 的所有物品，例如 `"@tab:building_blocks"` 或 `"@tab:minecraft:tools_and_utilities"`。沒有命名空間時視為 `minecraft`。找不到的分頁會記錄一則錯誤，列出該選擇器與已知的分頁，且不會選取任何物品。

**行為**，用於 `behavesAs`。`till`、`path`、`bush`、`animals`。

**植物類型**，用於 `plantTypes`。`plains`、`desert`、`beach`、`cave`、`water`、`nether`、`crop`。僅限 1.20.1；1.21.1 會讀取該鍵但忽略它。

**生態域類型**，表格寫「生態域類型清單」之處，代表生態域標籤的詞，用於 `biomeTypes`、生態域的 `types`、範本的 `roles` 以及 `biomes` 區段：`ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`。原版的詞對應到 `minecraft:is_*` 標籤，其餘對應到慣例標籤，1.20.1 上是 `forge:is_*`，1.21.1 上是 `c:is_*`。寫出完整標籤的 `minecraft:is_forest` 或 `#minecraft:is_forest`，則照原樣採用。不分大小寫，因此 1.12.2 的 `FOREST` 仍然可讀。

**角色**，用於世界範本的 `roles`。可用上面任何一個生態域類型詞：每個詞指名一個生態域，在封鎖移除了帶有該標籤的生態域之後，由它填補這些位置，因此 `"ocean": "mypack:ruby_ocean"` 會在原本海洋被封鎖之處放上紅寶石海洋。

**結構**，用於世界範本的 `structures` 以及 `structures` 分組自己的清單：1.12.2 的名稱 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` 和 `endcities`，或遊戲或模組附帶的任何結構集，例如 `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`。1.12.2 的名稱會被讀作它原本代表的那些結構集，所以 `temples` 是沙漠神殿、叢林神廟、冰屋和女巫小屋的總和。1.12.2 的 populate 名稱也會讀取，視為它們在此版本世界中所對應的部分：`caves` 是洞穴雕刻器（雜訊洞穴是 `noiseCaves`），`ravines` 是峽谷，`dungeons` 是怪物房，`lavalakes` 是熔岩湖，`netherlava` 是地獄中開放的熔岩泉，`fire` 是地獄的火焰堆，`glowstone` 是它的螢光石，`ice` 是結凍的頂層，`animals` 是生成區塊時放置的動物。`waterlakes` 可接受但不起任何作用，因為此版本沒有水湖。

**生物類型**，用於生態域生成與比率。`creature`、`monster`、`ambient`、`water`。實體變體的生成也接受此版本的其他清單名稱，例如 `water_ambient` 或 `underground_water_creature`。

**礦石類型**，用於 `oreTypes`。`COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`，以及代表任何其他礦石的 `CUSTOM`。

**傷害類型**，用於實體變體的 `immuneTo`，不分大小寫，有無底線皆可。1.12.2 的名稱，各自涵蓋它在當時涵蓋的範圍：`inFire`（營火也算）、`onFire`（無人發射的火球也算）、`lava`、`hotFloor`、`inWall`（世界邊界也算）、`cramming`、`drown`、`starve`、`cactus`、`fall`、`flyIntoWall`、`outOfWorld`（`/kill` 也算）、`generic`、`magic`、`indirectMagic`、`wither`、`anvil`、`fallingBlock`、`dragonBreath`、`fireworks`、`lightningBolt`、`thorns`、`arrow`、`fireball`、`thrown`，`mob` 代表生物的攻擊、駱馬的口水、界伏蚌的子彈或凋零怪的頭顱，`player` 代表玩家的攻擊，`explosion` 代表無人引爆的爆炸，例如床，而 `explosion.player` 代表生物或玩家引爆的爆炸，例如苦力怕或點燃的 TNT。此版本自己的傷害也有名稱：`fire` 代表任一種燃燒，另有 `lightning`、`void`、`freeze`、`dryOut` 和 `sweetBerry`。其他任何名稱都會被當作傷害類型 id 讀取，`minecraft:sonic_boom` 或模組自己的。

**音效名稱**，用於實體變體的 `sounds`、鎖箱的 `openSound` 和傳送門的 `sound`：任何已註冊的音效事件，無論是遊戲的、模組的，或資源包透過 `sounds` 新增的。1.12.2 的名稱會被讀作該音效現在的名稱，所以 `entity.endermen.scream` 播放 `entity.enderman.scream`，`block.cloth.step` 播放 `block.wool.step`，`entity.small_slime.squish` 播放 `entity.slime.squish_small`，`record.cat` 播放 `music_disc.cat`。此版本已移除的四種鸚鵡模仿音，即終界使者、北極熊、狼和殭屍豬人的，什麼都不播放。

### 生態域清單項目

*值清單*

每個 `biomeNames`、`biomeWhitelist` 與 `flatBedrockBiomes` 的項目，都是單純名稱或以下其中一種物件。

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| 形式                     | 符合                                                                      |
| ------------------------ | ------------------------------------------------------------------------- |
| `"name"`                 | 友善名稱或完整的登錄名稱                                                  |
| `"#tag"`                 | 生態域標籤中的生態域，例如 `#minecraft:is_ocean`，或生態域類型詞 `#ocean` |
| `{"regex": "<pattern>"}` | 完整登錄名稱（如 `minecraft:ocean`）整個與該模式相符的生態域              |
| `{"and": [<entries>]}`   | 內部每個項目都符合的生態域                                                |
| `{"or": [<entries>]}`    | 內部至少一個項目符合的生態域                                              |

## 按鍵綁定、HUD 與用戶端事件的鍵

*參考資料*

五種在用戶端執行的資源包檔案的鍵。各節的規則見[按鍵綁定檔](09-control-1.md#按鍵綁定檔)、[模組名稱檔](09-control-1.md#模組名稱檔)、[HUD 檔](09-control-1.md#hud-檔)、[用戶端事件](09-control-1.md#用戶端事件)與[配方檢視檔](10-other-mods.md#配方檢視檔)。

### 按鍵綁定的鍵

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| 鍵         | 必填 | 值       | 預設   | 作用                                                                                                                                                    |
| ---------- | ---- | -------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 否   | 字串清單 | 無     | 必須存在的模組、命名空間或 `config:` 選項                                                                                                               |
| `key`      | 是   | 按鍵名稱 | 無     | 按下的按鍵，例如 `key.keyboard.g` 或 `key.mouse.left`                                                                                                   |
| `name`     | 是   | 文字     | 無     | 控制設定畫面中的標籤；語言鍵會被翻譯                                                                                                                    |
| `category` | 否   | 文字     | `RDPL` | 控制設定畫面中的分組                                                                                                                                    |
| `runs`     | 否   | 文字     | 無     | 按下時為玩家開始                                                                                                                                        |
| `cooldown` | 否   | 整數，刻 | `0`    | 兩次按下之間的最短時間                                                                                                                                  |
| `command`  | 否   | 小寫名稱 | 無     | 執行相同動作的資源包指令；需要函式形式的 `runs`。在 `/reload` 或重新啟動後出現                                                                          |
| `when`     | 否   | 物件     | 無     | 用戶端可以測試的條件；條件未達成時，按下按鍵不會送出任何東西。只有伺服器能測試的鍵會讓整個檔案被忽略。與卡片的[When](08-game-modes.md#時機)所用的鍵相同 |

重新載入會套用已變更的按鍵或分類，並保留玩家重新綁定的按鍵。新增或重新命名的按鍵綁定需要重新啟動。被移除或重新命名的按鍵會留在控制設定畫面中，直到遊戲重新啟動為止且不會有任何作用，記錄檔會記載一次。

### 模組名稱的鍵

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| 鍵            | 必填   | 值       | 預設 | 作用                                      |
| ------------- | ------ | -------- | ---- | ----------------------------------------- |
| `requires`    | 否     | 字串清單 | 無   | 必須存在的模組、命名空間或 `config:` 選項 |
| `mod`         | 是     | 模組 ID  | 無   | 要更名的已載入模組；未載入的模組會被忽略  |
| `name`        | 二選一 | 文字     | 無   | 模組清單與 JEI、HWYLA 提示列中的新名稱    |
| `description` | 二選一 | 文字     | 無   | 模組清單中的新描述                        |

### HUD 的鍵

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| 位置 | 鍵                                    | 值                                                                                                 | 預設                 | 作用                                                                                      |
| ---- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ----------------------------------------------------------------------------------------- |
| 檔案 | `requires`                            | 字串清單                                                                                           | 無                   | 必須存在的模組、命名空間或 `config:` 選項                                                 |
| 檔案 | `anchor`                              | `top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom`、`bottom_right` | `top_left`           | 整列所在的位置                                                                            |
| 檔案 | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | 使整列從錨點偏移，單位為像素                                                              |
| 檔案 | `show`                                | 物件                                                                                               | 永遠                 | 此列何時顯示                                                                              |
| 檔案 | `parts`                               | 清單                                                                                               | 無                   | 部件，由左至右繪製                                                                        |
| 顯示 | `synced`                              | 同步值名稱                                                                                         | 無                   | 下方各鍵所測試的同步值                                                                    |
| 顯示 | `is`、`isNot`                         | 文字、數字或真假值                                                                                 | 無                   | 等於，或不等於                                                                            |
| 顯示 | `atLeast`、`atMost`、`above`、`below` | 數字                                                                                               | 無                   | 數值界限；`above` 與 `below` 為嚴格比較                                                   |
| 顯示 | `set`                                 | 布林值                                                                                             | `true`               | `false` 只在該值未設定時顯示                                                              |
| 顯示 | `data`                                | 一項檢查或清單                                                                                     | 無                   | 檢查寫法與同步資料相同                                                                    |
| 顯示 | `stage`、`notStage`                   | 階段名稱或清單                                                                                     | 無                   | 持有或不持有這些階段時顯示                                                                |
| 顯示 | `holds`                               | 物品 ID、`#` 標籤或 `*`                                                                            | 無                   | 任一隻手持有符合的物品時顯示                                                              |
| 顯示 | `screen`                              | `none`、`any`，或畫面類別名稱                                                                      | `any`                | 可以開啟哪個畫面                                                                          |
| show | `when`                                | 物件                                                                                               | 無                   | 卡片的[When](08-game-modes.md#時機)鍵中用戶端可以測試的部分；只限伺服器的鍵會被記錄並忽略 |
| 部件 | `type`                                | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line`、`script`                           | 無                   | 要繪製的部件                                                                              |
| 部件 | `script`、`scriptFile`                | JavaScript，或 `scripts/` 下的路徑                                                                 | 無                   | `script` 部件所執行的內容，見[HUD 腳本](09-control-1.md#hud-腳本)                         |
| 部件 | `text`                                | 含 `{name}` 的文字                                                                                 | 空                   | 文字部件的內容                                                                            |
| 部件 | `texture`                             | `namespace:path`                                                                                   | 無                   | icon 的圖片，或 rectangle 的圖片                                                          |
| 部件 | `item`                                | 物品 ID                                                                                            | 無                   | item 部件的物品                                                                           |
| 部件 | `value`、`max`                        | 數字或 `{name}`                                                                                    | `0`、`100`           | 進度條的填滿程度，相對於 `max`                                                            |
| 部件 | `color`                               | 十六進位顏色                                                                                       | `#FFFFFF`            | 進度條填色、矩形或線條的顏色                                                              |
| 部件 | `back`                                | 十六進位顏色                                                                                       | `#000000`            | 進度條的底色                                                                              |
| 部件 | `from`、`to`                          | 漸層用的十六進位顏色                                                                               | `#FFFFFF`、`#000000` | 漸層的起點與終點                                                                          |
| 部件 | `to`                                  | 線條用的 `[x, y]`                                                                                  | 無                   | 線條的終點，相對於部件                                                                    |
| 部件 | `direction`                           | `vertical` 或 `horizontal`                                                                         | `vertical`           | 漸層的方向                                                                                |
| 部件 | `width`、`height`                     | 整數像素                                                                                           | 依類型               | 部件的大小                                                                                |
| 部件 | `x`、`y`、`alpha`                     | 整數像素；0 到 1                                                                                   | `0`、`1`             | 微調位置與透明度                                                                          |

部件可像同步值一樣讀取這些內建名稱：`screen_width`、`screen_height`、`mouse_x`、`mouse_y`、`weight`（你攜帶的重量）、`weight_max`、`season`（文字）、`day` 與 `hunger`。同名的同步值不會顯示出來，而 `show` 的 `synced` 與 `data` 檢查也看不到這些內建值。

### 用戶端事件的鍵

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
```

| 鍵           | 必填                | 值                                                                                                                                                     | 預設      | 作用                                                    |
| ------------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | ------------------------------------------------------- |
| `requires`   | 否                  | 字串清單                                                                                                                                               | 無        | 必須存在的模組、命名空間或 `config:` 選項               |
| `event`      | 是                  | `client_start`、`client_login`、`client_logout`、`client_tick`、`debug_text`、`block_highlight`、`tooltip`、`screen_open`、`key_press`、`client_event` | 無        | 事件種類                                                |
| `every`      | 否                  | 整數刻，至少為 1                                                                                                                                       | `20`      | 只用於 `client_tick`                                    |
| `filter`     | 否                  | `dimension`；`tooltip` 另可用 `item`，`block_highlight` 另可用 `block` 與 `item`                                                                       | 全部      | 哪些事件會計入                                          |
| `when`       | 否                  | 物件                                                                                                                                                   | 無        | 用戶端可測試的條件；其他的會拒絕該項目                  |
| `show`       | 否                  | HUD 檔 ID 清單                                                                                                                                         | 無        | 要顯示的 HUD 元素                                       |
| `hide`       | 否                  | HUD 檔 ID 清單                                                                                                                                         | 無        | 要隱藏的 HUD 元素                                       |
| `sound`      | 否                  | 音效事件 ID                                                                                                                                            | 無        | 要播放的音效，在 UI 類別中播放，不帶位置                |
| `volume`     | 否                  | 數字                                                                                                                                                   | `1.0`     | 音效的音量                                              |
| `pitch`      | 否                  | 數字                                                                                                                                                   | `1.0`     | 音效的音調                                              |
| `line`       | `debug_text` 必填   | 含 `{name}` 的文字                                                                                                                                     | 無        | 加入的 F3 行                                            |
| `side`       | 否                  | `left` 或 `right`                                                                                                                                      | `left`    | 這行放在 F3 畫面的哪一欄                                |
| `color`      | 否                  | 十六進位顏色                                                                                                                                           | `#000000` | `block_highlight` 的方框顏色                            |
| `alpha`      | 否                  | 0 到 1                                                                                                                                                 | `0.4`     | `block_highlight` 方框的透明度                          |
| `script`     | 否                  | 文字                                                                                                                                                   | 無        | 行內 JavaScript，不可與 `scriptFile` 同用               |
| `scriptFile` | 否                  | `scripts/` 下的路徑，以 `.js` 結尾                                                                                                                     | 無        | 同一命名空間的腳本檔                                    |
| `key`        | `key_press` 必填    | 按鍵綁定 ID                                                                                                                                            | 無        | 項目監聽的按鍵綁定                                      |
| `class`      | `client_event` 必填 | 事件類別完整名稱                                                                                                                                       | 無        | 要監聽的事件類別                                        |
| `bus`        | 否                  | `forge`                                                                                                                                                | `forge`   | 類別所在的匯流排，只接受 `forge`，只用於 `client_event` |
| `subclasses` | 否                  | 布林值                                                                                                                                                 | `false`   | 也對繼承 `class` 的類別執行                             |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low`、`lowest`                                                                                                           | `low`     | 監聽器在事件匯流排上的位置，僅用於 `client_event`       |

用戶端無法讀取的 `when` 鍵會拒絕該項目：`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`，以及計分與幸運的鍵。帶有 `script` 的 `when` 同樣會被拒絕。`hud_draw` 是類型為 `script` 的 HUD 檔部件，並非此處的種類；`screen_close` 在載入時會被拒絕。腳本：[用戶端事件](09-control-1.md#用戶端事件)。

### 檢視檔的鍵

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| 鍵               | 必填 | 值                                                      | 預設    | 作用                                                                                                                                                                                                         |
| ---------------- | ---- | ------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`       | 否   | 字串清單                                                | 無      | 必須存在的模組、命名空間或 `config:` 選項                                                                                                                                                                    |
| `info`           | 否   | 物件清單，含 `items` 與 `text`                          | 無      | JEI 中為列出的物品顯示的說明頁；`text` 是語言鍵。`items` 中不接受 `*`                                                                                                                                        |
| `hide_recipes`   | 否   | 配方選擇器，另加 `types`（JEI 分類 id）與 `anyCategory` | 無      | 隱藏選擇器選中的合成配方，以及 `types` 中的每個分類。`anyCategory`：`true` 會將 `inputs` 與 `outputs` 套用於每個 JEI 分類的配方，且只判斷物品堆；`names`、`regex`、`namespaces` 與 `groups` 仍只選取合成配方 |
| `anyCategory`    | 否   | `true` 或 `false`，位於 `hide_recipes` 之內             | `false` | 見 `hide_recipes`                                                                                                                                                                                            |
| `add_items`      | 否   | 物品 id 清單，可含 `{nbt}`                              | 無      | 加入 JEI 物品清單的物品堆；只與原物品差在自訂資料上的，需要 `subtypes`                                                                                                                                       |
| `hide_items`     | 否   | 方塊與物品名稱清單，可含 `#tag` 或 `*`                  | 無      | 從 JEI 物品清單中隱藏的物品；`*` 代表所有物品                                                                                                                                                                |
| `withPlacedForm` | 否   | `true` 或 `false`                                       | `false` | `true` 時，也會為 `hide_items` 中的每個物品隱藏它所放置的形式                                                                                                                                                |
| `hide_fluids`    | 否   | 流體 id 清單                                            | 無      | 從 JEI 材料清單中隱藏的流體                                                                                                                                                                                  |
| `subtypes`       | 否   | 物件，物品 id 對應到自訂資料鍵清單                      | 無      | 讓該物品的堆疊依這些自訂資料鍵計為不同項目                                                                                                                                                                   |
| `catalysts`      | 否   | 物件清單，含 `category` 與 `items`                      | 無      | 作為 JEI 分類催化劑顯示的物品                                                                                                                                                                                |
| `groups`         | 否   | 物件清單                                                | 無      | JEI 不支援：會記錄一次且不顯示                                                                                                                                                                               |
| `drops`          | 否   | `true` 或 `false`                                       | `false` | `true` 會為 `mob_drops` 或 `block_drops` 檔案所給予的每個物品加上 JEI 說明頁，列出它的掉落來源。專用伺服器上的玩家會看到用戶端自身資源包中的這些頁面                                                         |
| `categories`     | 否   | 分類物件清單                                            | 無      | 加入你自己的 JEI 分類，見下方                                                                                                                                                                                |

你自己的分類：

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| 位置     | 鍵          | 必填 | 值               | 預設  | 作用                                                                                                            |
| -------- | ----------- | ---- | ---------------- | ----- | --------------------------------------------------------------------------------------------------------------- |
| category | `id`        | 是   | 文字             | 無    | 為分類命名，在 JEI 中為 `resourcedatapackloader:viewer_<id>`；只能使用小寫字母、數字，以及 `/`、`.`、`_` 與 `-` |
| 分類     | `title`     | 否   | 語言鍵或文字     | 同 id | 頁籤的標題                                                                                                      |
| 分類     | `icon`      | 否   | 物品 ID          | 無    | 頁籤的圖示                                                                                                      |
| 分類     | `rows`      | 是   | 列物件清單       | 無    | 每列一個配方                                                                                                    |
| 分類     | `catalysts` | 否   | 物品 ID 清單     | 無    | 顯示為該分類催化劑的物品                                                                                        |
| 列       | `inputs`    | 是   | 1 至 9 個物品 ID | 無    | 放入的物品                                                                                                      |
| 列       | `outputs`   | 是   | 1 至 9 個物品 ID | 無    | 產出的物品                                                                                                      |
| 列       | `text`      | 否   | 語言鍵或文字     | 無    | 與配方一同顯示的一行文字                                                                                        |

沒有 `id` 或沒有可用列的分類會被略過；缺少 `inputs` 或 `outputs` 的列，或其中任一超過 9 個的列也會被略過，日誌會記錄原因。JEI 也會為資源包擁有的每種世界內轉換各取得一個分類：`resourcedatapackloader:item_in_fluid`、`resourcedatapackloader:burn`、`resourcedatapackloader:explosion` 與 `resourcedatapackloader:piston`，不需要檢視檔。帶有 `when` 或腳本的轉換會被標示為 Conditional。

## 資料夾清單

*值清單*

每個資料夾，連同它的完整路徑，以及指向描述它的那一節的連結，都在[檔案放在哪裡](01-getting-started.md#檔案放在哪裡)中。

## 指令

*值清單*

### 你自己的指令

*指令*

`/rdpl` 在你自己的機器上執行，不需要任何權限，因為它碰到的一切都是你的。重新載入會重新掃描你擁有的資料夾並更新你自己的資源；它不會連到任何伺服器，所以伺服器上的副本要改用 `/rdplserver reload` 重新載入。在單人遊戲中兩者是同一台機器，所以 `/rdpl reload` 也會重新套用你的[屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)並重新編組你的隊伍。

| 指令                                                                                                       | 等級       | 作用                                                                                                                                          |
| ---------------------------------------------------------------------------------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | 無         | 每個已載入的資源包、其優先順序，以及它包含的內容。點選資源包即可查詢其中的檔案                                                                |
| `/rdpl which <namespace:path>`                                                                             | 無         | 哪個資源包提供指定的檔案，以及它遮蔽了哪些資源包                                                                                              |
| `/rdpl reload`                                                                                             | 無         | 重新掃描資料夾並重新載入一切，包括遊戲自己的資源重新載入                                                                                      |
| `/rdpl reload <group>`                                                                                     | 無         | 只重新載入其中一類：`textures`、`models`、`languages`、`sounds` 或 `shaders`                                                                  |
| `/rdpl unused`                                                                                             | 無         | 你的資源包中尚無任何東西請求過的檔案，通常是路徑拼錯了                                                                                        |
| `/rdpl config unused`                                                                                      | 無         | `rdploader/config` 中不再有任何已安裝資源包定義的選項檔案                                                                                     |
| `/rdpl config prune`                                                                                       | 無         | 刪除這些檔案                                                                                                                                  |
| `/rdpl pixelmap <namespace:path>`                                                                          | 無         | 一張[像素圖](03-blocks-and-items-1.md#以像素圖編寫的材質)解析出來的結果，逐字元顯示                                                           |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | 無         | 每個能生成的生態域及其 id；`all` 包含那些沒有任何東西能生成的                                                                                 |
| `/rdpl biome here`                                                                                         | 無         | 你所站的生態域：其名稱、id 和編號                                                                                                             |
| `/rdpl biome find <name>`                                                                                  | 伺服器的   | 已連結。逐字轉交給 `/rdplserver`，由它決定，所以請見下方表格                                                                                  |
| `/rdpl dumpregistry`                                                                                       | 伺服器的   | 已連結。將每個方塊和物品的 ID 連同方塊狀態與預設元件寫入伺服器資料夾中的 `rdpl-registry.txt`                                                  |
| `/rdpl team`                                                                                               | 無         | 資源包派出的各陣營，每個以自己的顏色顯示，你在哪一邊，以及各自由誰領導                                                                        |
| `/rdpl team join [name]`                                                                                   | 無         | 加入一個陣營。只會提供資源包保持開放的陣營；由生物組成的陣營不是你能走進去的。省略名稱則會被放進依 `balance` 接受玩家的陣營中玩家最少的那一邊 |
| `/rdpl team leave`                                                                                         | 無         | 離開你所在的陣營                                                                                                                              |
| `/rdpl team vote <player>`                                                                                 | 無         | 在資源包以投票決定領導者之處，為你這一邊的領導者投票。平手時沒有人領導                                                                        |
| `/rdpl team claim`                                                                                         | 無         | 在資源包允許認領、且你這一邊沒有人擔任領導者之處，接下領導者的位置                                                                            |
| `/rdpl team members [side]`                                                                                | 伺服器的   | 已連結。每一方的玩家，或指定的那一方的玩家                                                                                                    |
| `/rdpl round end`                                                                                          | 伺服器設定 | 與伺服器指令連動。以正常的結束流程結束進行中的回合，並觸發 `round_end`。需要管理員權限                                                        |
| `/rdpl round scores`                                                                                       | 伺服器的   | 已連結。本回合每一方的分數                                                                                                                    |
| `/rdpl intro [player] [now]`                                                                               | 伺服器的   | 已連結。下次加入時重播開場介紹，或加上 `now` 立即重播。重播其他玩家需要管理員權限                                                             |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | 伺服器的   | 已連結。逐字轉交給 `/rdplserver`，由它決定，所以請見下方表格                                                                                  |

**哪些伺服器子指令有連結，以及其餘為何沒有。** `locate`、`goto`、`vein`、`gate`、`pregen`、`intro`、`team`、`round`、`dimensions`、`oregen` 和 `game` 只可能指伺服器的，因為只有伺服器知道世界、其玩家與回合，所以 `/rdpl` 把它們轉交過去。在單人遊戲中，這些指令之後的 Tab 自動補全提供的內容與 `/rdplserver` 相同；在伺服器上，`goto` 提供原版結構名稱。其餘的 `reload`、`list`、`which`、`unused`、`config`、`pixelmap` 和 `biome` 保有它們對你的資源包與用戶端的原本含義。連結指令由伺服器自己的權限檢查決定，因此用戶端既無法作弊，也不會被告知捏造的答案。

**日常編輯：** F3+T 重新載入材質、模型和語言檔案，`/reload` 重新載入伺服器的資料。當你*新增*或*刪除*檔案時請用 `/rdpl reload`，因為這會改變資料夾的內容。

### 伺服器指令

*指令*

在專用伺服器上，`/rdplserver` 對伺服器自己的資料夾副本做同樣的事。等級欄是發送者所需的權限等級：`3` 是管理員，`2` 也允許指令方塊，`0` 是任何玩家，`4` 高於管理員，誰都無法使用。

#### 資源包與檔案

*伺服器指令*

| 指令                                    | 等級 | 作用                                                                                                   |
| --------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------ |
| `/rdplserver reload`                    | 3    | 重新掃描伺服器的資料夾並重新載入一切，然後重新編組隊伍與目標                                           |
| `/rdplserver list`                      | 3    | 伺服器載入的每個資源包、其優先順序，以及它包含的內容                                                   |
| `/rdplserver which <namespace:path>`    | 3    | 哪個資源包提供指定的檔案，以及它遮蔽了哪些資源包                                                       |
| `/rdplserver unused`                    | 3    | 伺服器資源包中尚無任何東西請求過的檔案                                                                 |
| `/rdplserver config unused`             | 3    | `rdploader/config` 中不再有任何已安裝資源包定義的選項檔案                                              |
| `/rdplserver config prune`              | 3    | 刪除這些檔案                                                                                           |
| `/rdplserver dumpregistry`              | 3    | 將每個方塊和物品的 ID 連同方塊狀態與預設元件寫入伺服器資料夾中的 `rdpl-registry.txt`，並回覆路徑和數量 |
| `/rdplserver pixelmap <namespace:path>` | 3    | 一張像素圖解析出來的結果                                                                               |

`/rdplserver reload` 現在也會重新載入生成鎖和配方鎖。

#### 世界與生成

*伺服器指令*

| 指令                                      | 等級 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver oregen`                      | 3    | 被封鎖的礦石生成的累計總數，依模組與類型                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver generators`                  | 3    | 被封鎖的世界生成器的累計總數，依模組與類型                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver biome list [all]`            | 3    | 伺服器上每個能生成的生態域，附編號、id 和名稱；`all` 包含那些沒有任何東西能生成的                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome`                       | 3    | 你所站的生態域，以及資源包對它的處理：其 id、編號和名稱，`blockBiomes` 是否為 `true`、哪個世界範本正在生效，以及地面、其下的方塊，和 y 40 處的石頭                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver biome here [player]`         | 3    | 你，或所指名的玩家，所站的生態域：其名稱、id 和編號。主控台須指名一位玩家                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome find <name>`           | 3    | 在 6400 個方塊內，符合該 id 或顯示名稱的生態域生成的最近地點：其座標，以及與執行處的距離。若沒有那麼近的，或名稱不符合任何生態域，則會說明。`/rdpl biome find` 會轉交給它                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver dimensions`                  | 3    | 每個維度，包括資源包新增的                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver vein <entry> [radius]`       | 3    | 在執行處這麼多個區塊（1 到 64，預設 8）範圍內，`vein` 型世界生成項目的礦脈排定在哪裡，由近到遠，無論那些區塊是否已存在。`/rdpl vein` 會轉交給它                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3    | 不加 `grow` 時，印出該基座或樹苗位置的生長中樹木，或它所放置的任一方塊：其規則或樹苗、已選定的形狀及其旋轉與鏡像、目前的步數與最終形狀的總步數、最終形狀的高度與寬度、所處階段、模式、距離下一步的進度、年齡、最近一次未生長的原因、它擁有與已失去的方塊數，以及有多少原木脫離樹幹（完好時為 0）。被砍倒的樹會說明還要釋放多少樹葉。該位置沒有樹時會說 `no tree at x y z`。`grow n`（預設 1，最多 64）一次執行 n 步，樹苗階段優先，不做機率、光照或條件判定；空間仍會檢查。在有 `trees` 且尚未長出樹的對應樹苗上，第一次 `grow` 會將其啟動 |

#### 閘門指令

*伺服器指令*

| 指令                                      | 等級 | 作用                                   |
| ----------------------------------------- | ---- | -------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3    | 每道閘門、其維度、其範圍，以及是否開啟 |
| `/rdplserver gate check <player>`         | 3    | 玩家通過了哪些閘門                     |
| `/rdplserver gate grant <player> <gate>`  | 3    | 為玩家開啟一道閘門                     |
| `/rdplserver gate revoke <player> <gate>` | 3    | 再將它關上                             |

#### 同步資料指令

*伺服器指令*

`<target>` 為 `world`，或一名玩家：可以是名稱，也可以是挑出一名玩家的選擇器。`<name>` 是該值的名稱。每個指令都會在聊天中回覆，若設定被規則拒絕，聊天與日誌都會說明。

| 指令                                                  | 等級 | 作用                                                                                                                                                        |
| ----------------------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2    | 設定一個已宣告的值，型別與宣告時相同。文字可以含有空白                                                                                                      |
| `/rdplserver data set <target> <name> <type> <value>` | 2    | 設定一個指定型別的值，型別為 `text`、`number` 或 `bool`。沒有檔案的名稱需要指定型別，有檔案的名稱則須使用它自己的型別。布林值為 `true`、`false`、`1` 或 `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2    | 對數字值加上一個數字，從其預設值或 0 開始。不是數字的值會被拒絕                                                                                             |
| `/rdplserver data remove <target> <name>`             | 2    | 移除該值，因此會重新顯示預設值，或什麼都不顯示                                                                                                              |
| `/rdplserver data get <target> <name>`                | 2    | 說明讀取會得到什麼：對玩家是其自己的值，再來是世界的值，最後是預設值；對世界則是其值，再來是預設值                                                          |
| `/rdplserver data list [target]`                      | 2    | 列出目標已設定的值，省略時列出世界的。預設值不列出                                                                                                          |
| `/rdplserver data team <team> set <name> <value>`     | 2    | 為隊伍設定已宣告的值，型別與宣告時相同。不存在的隊伍會被拒絕                                                                                                |

#### 傳送通道指令

*伺服器指令*

| 指令                                                          | 等級 | 作用                                                                                     |
| ------------------------------------------------------------- | ---- | ---------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2    | 玩家清單中的站點                                                                         |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2    | 把該位置的傳送通道加入玩家的清單。不寫維度則取執行者所在維度                             |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2    | 從玩家清單中移除一個站點                                                                 |
| `/rdplserver portway forget <player> all`                     | 2    | 清空玩家的清單                                                                           |
| `/rdplserver portway forget <player> network <name>`          | 2    | 移除某一個網路的站點                                                                     |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2    | 把玩家傳送到該位置的傳送通道，帶上隨行對象、音效、粒子與抵達觸發，不檢查閘門、消耗與冷卻 |
| `/rdplserver portway cooldown <player> <seconds>`             | 2    | 設定玩家下次行程前需要等待的時間，`0` 表示清除                                           |

#### 預先生成指令

*伺服器指令*

| 指令                          | 等級 | 作用                                                                                        |
| ----------------------------- | ---- | ------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3    | 生成執行處周圍該區塊數範圍內的每個區塊。參見[預先生成](07-generating-the-world.md#預先生成) |
| `/rdplserver pregen status`   | 3    | 一次執行進行到哪裡                                                                          |
| `/rdplserver pregen stop`     | 3    | 結束它                                                                                      |

#### 玩家、隊伍與回合

*伺服器指令*

| 指令                                                                                     | 等級 | 作用                                                                                                                                                                                                                                                                                             |
| ---------------------------------------------------------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0    | 讓世界介紹在下次加入時再播放一次，或加上 `now` 立即播放，方式與腳本呼叫 `rdpl.playIntro()` 相同。沒有指定玩家時為你自己，任何玩家都能執行。指定其他玩家需要權限等級 3。`now` 對使用原版用戶端的玩家、正在閱讀介紹的玩家，或沒有對應頁面的玩家不起作用。沒有任何資源包有介紹時會被拒絕            |
| `/rdplserver sneak [on\|off]`                                                            | 0    | 在環境設有 `growth.sneak.toggle` 的地方，為你自己開啟或關閉潛行生長（不帶參數則切換）；其他地方只會提示效果已關閉。任何玩家都可以執行                                                                                                                                                            |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0    | 資源包編組的各方，以及加入與離開它們的方式，只有當資源包編組了各方時才提供，參見[隊伍](08-game-modes.md#隊伍)                                                                                                                                                                                    |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0    | 開始資源包在大廳中保留的回合、重置進行中的回合或發起投票來重置，並在投票中表決，依資源包的計分規則而定，且只有玩家能開始回合；只有當資源包計分時才向玩家提供，參見[計分](08-game-modes.md#計分)                                                                                                  |
| `/rdplserver card <rule> [players]`                                                      | 2    | 依 id 或檔名，向指定的玩家或你自己顯示一條[卡片規則](08-game-modes.md#卡片)。`when`、`repeat` 和 `cooldown` 會被略過                                                                                                                                                                             |
| `/rdplserver card <rule> [players] key=value...`                                         | 2    | 與上方的指令相同，每個 `key=value` 都會取代卡片標題和行中的 `{key}`。緊跟在沒有 `=` 的配對之後的詞，屬於該配對的值                                                                                                                                                                               |
| `/rdplserver talk <number>`                                                              | 0    | 在已開啟的對話中依編號選擇一個回覆。原版用戶端中可點擊的回覆會執行它。[對話](08-game-modes.md#對話)                                                                                                                                                                                              |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2    | 為指定的玩家開啟對話，並以指定的實體作為說話者，對話可依 ID 或檔名指定。說話者必須與玩家在同一世界，且相距不超過 8 格。[對話](08-game-modes.md#對話)                                                                                                                                             |
| `/rdplserver raid <突襲> [玩家 或 x y z]`                                                | 3    | 在指定玩家處、指定位置，或兩者都不填時在你自己處開始指定的[突襲](08-game-modes.md#突襲)，無需村莊。若 `reach` 範圍內已有另一場突襲正在進行則會被拒絕                                                                                                                                             |
| `/rdplserver raid <突襲> base [玩家]`                                                    | 3    | 在某玩家的基地處開始指定的突襲，不填玩家則為你自己的基地，選址方式見[突襲基地與玩家](08-game-modes.md#突襲基地與玩家)。若沒有符合條件的基地，或該玩家基地上已有突襲正在進行，則會被拒絕                                                                                                          |
| `/rdplserver raid <突襲> player <玩家>`                                                  | 3    | 在指定玩家所在之處開始指定的突襲，無論其身在何處。若該玩家已有突襲正在進行則會被拒絕                                                                                                                                                                                                             |
| `/rdplserver season <dimension> [name]`                                                  | 2    | 顯示該維度目前的[季節](06-the-world.md#季節)、其日數與在一年中的位置。指定名稱時，會把該維度的時鐘移到該季節的第一天：使用 `ownDay` 的維度只改變自己的日數，使用 `worldTime` 的維度會移動主世界的日數，因此同一時鐘上的所有維度也會跟著移動，使用 `totalTime` 的維度則會拒絕，因為該時鐘無法移動 |
| `/rdplserver team members [side]`                                                        | 0    | 每一方的玩家，或指定的那一方的玩家，以該方的顏色顯示。無人的一方會說明此事                                                                                                                                                                                                                       |
| `/rdplserver round scores`                                                               | 0    | 本回合每一方的分數，每方一行並以該方的顏色顯示，列出本回合的每個計分目標                                                                                                                                                                                                                         |
| `/rdplserver locks [player]`                                                             | 3    | 顯示玩家可開啟的[物品鎖](04-crafting-loot-and-trade.md#物品鎖)群組，以及[配方鎖](04-crafting-loot-and-trade.md#配方鎖)對其阻擋的配方數量（依名稱列前十個）。未定義任何鎖時會說明此事                                                                                                             |
| `/rdplserver weight [player]`                                                            | 3    | 顯示玩家攜帶的重量、上限、等級與移動速度，或說明物品重量已關閉                                                                                                                                                                                                                                   |
| `/rdplserver weight held`                                                                | 3    | 顯示你主手物品的重量：單個、整組，以及當它是計算內容物的容器時，僅物品本身的重量                                                                                                                                                                                                                 |
| `/rdplserver scriptdata list world`                                                      | 3    | 列出世界的[腳本資料](09-control-1.md#腳本)鍵。資料為空時會說明此事                                                                                                                                                                                                                               |
| `/rdplserver scriptdata list player <player>`                                            | 3    | 列出該在線玩家的腳本資料鍵                                                                                                                                                                                                                                                                       |
| `/rdplserver scriptdata list team <team>`                                                | 3    | 列出該隊伍的腳本資料鍵。該隊伍必須是包所定義的                                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3    | 顯示一個鍵的值：文字、數字或 true 或 false。鍵未設定時會被拒絕                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3    | 移除一個鍵。鍵未設定時會被拒絕                                                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3    | 移除該範圍內的所有鍵                                                                                                                                                                                                                                                                             |
| `/rdplserver diet <player> [get]`                                                        | 3    | 顯示該玩家飲食記憶中不同食物的數量，以及他們吃過的食物總數。若沒有任何資源包定義[飲食](04-crafting-loot-and-trade.md#飲食多樣性)，則拒絕執行                                                                                                                                                     |
| `/rdplserver diet <player> reset`                                                        | 3    | 將該玩家吃過的食物清除回初始狀態，然後顯示新的數量                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> [get]`                                                      | 3    | 顯示該玩家目前的心數與最大生命值                                                                                                                                                                                                                                                                 |
| `/rdplserver hearts <player> reset`                                                      | 3    | 依回合重置的方式，將該玩家的心數計數器恢復為初始心數：損失計數器保留，其餘清除。然後顯示新的心數                                                                                                                                                                                                 |
| `/rdplserver exposure <player> [get]`                                                    | 3    | 顯示每個[曝露](05-creatures-and-hazards.md#曝露設定)與該玩家目前的等級及最高等級。若沒有任何資源包定義曝露，則拒絕執行                                                                                                                                                                           |
| `/rdplserver exposure <player> reset`                                                    | 3    | 清除該玩家的所有曝露等級與傷害計時器。仍站在來源處的玩家會在下次掃描時重新取得等級                                                                                                                                                                                                               |
| `/rdplserver schedule list`                                                              | 3    | 列出每個[排程](05-creatures-and-hazards.md#排程)的 id、它執行的函式，以及下次執行的時機：幾刻後執行，`at` 排程則為每日執行，已執行過的單次排程則不再執行。id 為檔案的 `id`，沒有時則為檔名                                                                                                       |
| `/rdplserver schedule run <id>`                                                          | 3    | 立即以伺服器身分執行該排程的函式，不論其條件為何，且計時器維持原狀                                                                                                                                                                                                                               |
| `/rdplserver portal list <player>`                                                       | 2    | 顯示玩家在每個維度記住的傳送門，以及玩家點亮過的每個已載入維度中的傳送門                                                                                                                                                                                                                         |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2    | 讓玩家忘記該維度記住的傳送門；不帶參數或帶 `all` 時則忘記每個維度的，使下次穿越從頭尋找或建造。玩家必須在線上                                                                                                                                                                                    |
| `/rdplserver portway global list`                                                        | 2    | 所有玩家都知道的站點，即設定了 `global` 的傳送道                                                                                                                                                                                                                                                 |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2    | 從共用的全域清單移除一個站點；`all` 與 `network <name>` 可代替位置使用                                                                                                                                                                                                                           |
| `/rdplserver portway team <name> list`                                                   | 2    | 隊伍共用的傳送站點                                                                                                                                                                                                                                                                               |
| `/rdplserver environment [<dimension> <name>]`                                           | 2    | 把維度切換到它的某個[環境](06-the-world.md#環境)，或以 `default` 恢復它自己的外觀。不帶參數時，列出每個有環境的維度以及它目前使用的環境                                                                                                                                                          |
| `/rdplserver reset`                                                                      | 3    | 讓地圖恢復到一個回合結束時的樣子：所有人被攔住，實體被清掃，分數被清零，執行 `resetRuns`，玩家被送到 `resetSendsTo` 並被釋放，並以起始計數開啟一個回合，如[預先生成](07-generating-the-world.md#預先生成)下的重置設定所述。不會從 `/rdpl` 轉交                                                   |
| `/rdplserver ownership sweep [dimension]`                                                | 3    | 每個 tick 載入一個已儲存的區塊，使已消失陣營的方塊釋放或移除也能觸及無人造訪的區塊。不帶維度時走過所有維度，然後重新統計每個擁有者持有的方塊數，並忘記已消失且一個方塊也不持有的擁有者；帶維度時只走過該維度，且不重新統計。重新啟動後從停止處繼續                                               |
| `/rdplserver ownership status`                                                           | 3    | 掃描進行到哪裡                                                                                                                                                                                                                                                                                   |
| `/rdplserver ownership cancel`                                                           | 3    | 停止掃描                                                                                                                                                                                                                                                                                         |
| `/rdplserver claim`                                                                      | 0    | 按 `claimWho` 的設定，為你的隊伍或你自己宣告你所站的區塊。需要 `methods` 中有 `command`，等級由 `commandLevel` 決定                                                                                                                                                                              |
| `/rdplserver claim <radius>`                                                             | 0    | 以你為中心、該區塊數為半徑的正方形內，宣告每一個空閒區塊，上限為 `commandRadius`。已被佔用的區塊會被略過並在回覆中計數；若正方形會超過上限，則整條指令被拒絕                                                                                                                                     |
| `/rdplserver claim for <team or player>`                                                 | 2    | 為另一支隊伍或玩家宣告你所站的區塊，並略過上限、`mustTouch`、`minDistance` 和 `spawnRadius`。除指令本身的等級外，還需要 `opLevel`                                                                                                                                                                |
| `/rdplserver unclaim`                                                                    | 0    | 若你所站的區塊屬於你，則取消其宣告。管理員可藉此釋放其他擁有者的區塊                                                                                                                                                                                                                             |
| `/rdplserver unclaim <radius>`                                                           | 0    | 釋放以你為中心、該區塊數為半徑的正方形內你的區塊                                                                                                                                                                                                                                                 |
| `/rdplserver unclaim all`                                                                | 0    | 釋放你的隊伍或你本人持有的每一個區塊                                                                                                                                                                                                                                                             |
| `/rdplserver claims`                                                                     | 0    | 按維度和區塊列出你的宣告，合併為連續區段，並附上數量和上限                                                                                                                                                                                                                                       |
| `/rdplserver claims <team or player>`                                                    | 2    | 列出另一擁有者的宣告。需要 `opLevel`                                                                                                                                                                                                                                                             |

#### 前往各處

*伺服器指令*

| 指令                                | 等級                 | 作用                                                                                                                                                                                                      |
| ----------------------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | 資源包以該 `locateAs` 名稱放置的最近的結構                                                                                                                                                                |
| `/rdplserver goto <structure>`      | `gotoLevel`，`3`     | 帶你前往最近一處還沒有人去過的，查找時不會生成沿途的陸地。資源包以 `locateAs` 註冊的地點則是放置的最近一處，無論是否去過。`temple` 指所有零星地物：沙漠神殿與叢林神廟、女巫小屋和冰屋。造陸進行時會被拒絕 |
| `/rdplserver goto <structure> next` | `gotoNextLevel`，`3` | 帶你繼續前往本次工作階段中還沒被帶去過的最近一處，無論之前是否有人造訪過。你八個區塊內的會被略過；對資源包的地點，則是 128 個方塊以外最近的一處                                                           |
| `/rdplserver goto <structure> back` | `gotoBackLevel`，`3` | 帶你前往前一處，沿著本次工作階段送你去過的地方往回走                                                                                                                                                      |
| `/rdplserver goto <biome>`          | `gotoLevel`，`3`     | 帶你前往該生態域中最近的地點，以其 id 指名，如 `minecraft:river`，落在其地表上；`next` 和 `back` 的作用與結構相同。函數或指令方塊可以在等級 2 執行任何 `goto`                                             |

#### 遊戲

*伺服器指令*

| 指令                                                       | 等級     | 作用                                                                                                     |
| ---------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0        | 擲硬幣。正面算 1，反面算 0                                                                               |
| `/rdplserver game die <sides>`                             | 0        | 擲一顆 2 到 1000 面的骰子                                                                                |
| `/rdplserver game die <name>`                              | 0        | 依權重擲一顆[資源包骰子](08-game-modes.md#骰子與牌組)                                                    |
| `/rdplserver game dice <roll>`                             | 0        | 擲最多 100 顆骰子並加總，例如 `2d6`、`d20` 或 `3d8-2`。每顆骰子都會顯示                                  |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0        | 擲兩次，取較高（或較低）的總和。省略時擲骰為 `1d20`                                                      |
| `/rdplserver game pick player`                             | 0        | 隨機挑選一位在線玩家                                                                                     |
| `/rdplserver game pick team [team]`                        | 0        | 隨機挑選一個計分板隊伍，或所指名隊伍中的一位在線成員                                                     |
| `/rdplserver game deck draw <name>`                        | 0        | 從資源包牌組剩下的牌中抽一張牌                                                                           |
| `/rdplserver game deck left <name>`                        | 0        | 牌組還剩幾張牌                                                                                           |
| `/rdplserver game deck shuffle <name>`                     | 2        | 把每張牌放回去                                                                                           |
| `/rdplserver game teamroll [roll]`                         | 0        | 發送者這一方的每個人都擲骰，最高者獲勝，平手則為和局。沒有隊伍時由發送者獨自擲骰                         |
| `/rdplserver game tiebreak [objective]`                    | 2        | 在某個目標上並列最高的各方中抽出一方：所指名的那個，否則是第一個帶有 `tiebreak` 的計分目標，否則是第一個 |
| `/rdplserver game board list`                              | 0        | 世界中的每個棋盤，附其遊戲、位置和狀態                                                                   |
| `/rdplserver game board start <game> <board> [x y z]`      | 2        | 在發送者所站之處或所給的位置架設棋盤，並放置其棋子                                                       |
| `/rdplserver game board end <board>`                       | 2        | 移除棋盤及其棋子                                                                                         |
| `/rdplserver game board show <board>`                      | 0        | 以字母顯示的局面，逐排顯示，附上每一方由誰持有、其時間，以及輪到誰走                                     |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0        | 以格子名稱移動棋子，例如 `e2 e4`，附上升變後所成的棋子                                                   |
| `/rdplserver game board resign <board>`                    | 0        | 認輸                                                                                                     |
| `/rdplserver game board draw <board>`                      | 0        | 提議和棋，或接受對方的提議                                                                               |
| `/rdplserver game board takeback <board>`                  | 0        | 要求悔棋，或同意對方的要求                                                                               |
| `/rdplserver game board ai <board> <side> <level>`         | 2        | 讓電腦以 1 到 4 的等級執行一方，或用 0 交還                                                              |
| `/rdplserver game <roll> store <objective>`                | 該擲骰的 | 把擲骰的數字寫入發送者自己在該目標上的分數                                                               |
| `/rdplserver game <roll> audience <who>`                   | 該擲骰的 | 覆寫資源包對該擲骰的預設受眾，如表格下方所述                                                             |
| `/rdplserver game last [count]`                            | 0        | 最近的擲骰結果，最新的在前：10 筆，或所給的筆數，最多 50                                                 |
| `/rdplserver ender <player> list`                          | 3        | 列出玩家的[終界箱](03-blocks-and-items-1.md#容器)中的格子，無論玩家是否在線上                            |
| `/rdplserver ender <player> give`                          | 3        | 將你主手的物品堆移入玩家的終界箱，先與相同的堆疊合併，空間不足時會說明此事                               |
| `/rdplserver ender <player> take <slot>`                   | 3        | 將該格（從 1 起算）的堆疊移入你的物品欄；放不下的部分留在該格                                            |
| `/rdplserver ender <player> clear [slot]`                  | 3        | 清空該格，不指定格子時則清空整個終界箱                                                                   |
| `/rdplserver game pass`                                    | 0        | 在分數檔案採輪流制之處，提前結束發送者這一方的回合。從指令方塊或主控台執行時，則結束輪到的任何一方的回合 |

任何擲骰都可以以 `store <objective>` 結尾，把結果數字寫入發送者自己在該目標中的分數；也可以以 `audience <who>` 結尾，取代資源包的預設值：`self`、`team`（發送者一方，沒有隊伍時只有發送者）、`all`、`radius <blocks>`（同一世界中該距離內的玩家）或 `silent`，後者只寫入紀錄。`/rdpl game` 會轉交給它。

### 誰可以使用 goto

*指令*

**開放 `goto`。** `/rdplserver` 的每個部分都需要管理員，也就是等級 3，唯獨 `intro`、`team` 和 `round` 例外，任何玩家都可以執行，就像 1.12.2 一樣，以及 `game`，其各部分有[各自的等級](#誰可以使用-game)。三種 `goto` 形式是資源包唯一可決定的部分：每一種都有自己的權限等級，資源包可以將其調低，與另外兩種及指令其餘部分各自獨立。想讓玩家能使用 `reset` 的資源包，可把它放在指令方塊或函數上，那會以等級 3 執行。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` 位於同一設定群組，決定誰可以執行原版的 `/locate`。預設值 `2` 就是原版的等級，因此在資源包設定它之前不會有任何變化。`0` 讓任何玩家都能執行，`3` 只留給管理員，`4` 則限定為 4 級管理員。

| 設定              | 所控制的內容                     |
| ----------------- | -------------------------------- |
| `locateLevel`     | 原版的 `/locate`                 |
| `gotoLevel`       | `goto <structure>`               |
| `gotoNextLevel`   | `goto <structure> next`          |
| `gotoBackLevel`   | `goto <structure> back`          |
| `gotoPlaceLevels` | 某一個指定地點，對三種形式都生效 |

這個值就是發送者所需的權限等級。`3`（管理員）為預設。`2` 也允許指令方塊，因此資源包可以把跳轉放在按鈕或壓力板上，而不必暴露 `/rdplserver` 的其餘部分。`0` 對任何玩家開放。三項設定彼此獨立：例如 `next` 對指令方塊開放以進行村莊巡覽，而 `back` 仍只限管理員。小於 0 的值視為 0，大於 4 的視為 4，且無論設定為何，管理員永遠看得到 `goto` 本身。

`gotoPlaceLevels` 針對單一地點覆寫這三項設定，寫成 `name=level` 項目，如上方範例。名稱就是你在 `goto` 之後會輸入的內容：原版的名稱如 `village` 或 `mansion`，或在 `imprint` 項目上以 `locateAs` 註冊的名稱。比對不分大小寫。等級 `4` 高於管理員，會對所有人關閉該地點，這是在 `goto` 其餘部分開放時隱藏某個地點的方法。傳送通道不是 `goto` 的地點：傳送通道之間的傳送依循傳送通道自身的鍵，`gotoPlaceLevels` 對其不適用。

一個項目會為該地點的三種形式設定同一個等級。未列出的地點會退回上面的三項設定，而未註冊的名稱永遠不會符合。Tab 自動補全遵循同樣的規則，所以在 `goto` 之後，發送者只會看到他們真能被帶去的地點。

這些設定位於 `commands` 群組中，所以設定中的 `control.commands` 決定了資源包是否能設定它們，而該項為 `off` 時，無論資源包要求什麼，一切都維持為管理員等級。

### 誰可以使用 game

*指令*

`game` 的每個部分都有自己的等級：每種擲骰為 0，`deck shuffle`、`tiebreak`、`board start`、`board end` 和 `board ai` 為 2。`gameLevels` 以 `part=level` 項目更改其中任意一個，部分即 `game` 之後的內容。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| 設定         | 所控制的內容                                                                                                                                                                                            |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | `game` 的一個部分：`coin`、`die`、`dice`、`advantage`、`disadvantage`、`pick`、`deck draw`、`deck shuffle`、`deck left`、`teamroll`、`tiebreak`、`last`、`pass`，或 `board` 加其動作，例如 `board move` |

等級刻度與 `goto` 相同，`4` 會對所有人關閉某個部分。Tab 自動補全只提供發送者可以使用的部分。`gameLevels` 與 `goto` 的設定一起位於 `commands` 群組中。

### 資料包指令

*指令*

`<namespace>/commands/*.json`

檔案名稱可自行選擇，多個檔案會疊加。每個檔案新增一條斜線指令，`permission` 允許的任何人都可以輸入。該指令帶有型別化參數，使用時執行一個函式。函式以輸入指令的玩家身分執行，其中的指令使用權限等級 2 且不輸出聊天訊息；若指令來自主控台或指令方塊，則以伺服器身分執行。指令在伺服器註冊指令時加入。

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

以及函式 `mypack/functions/giveruby.mcfunction`：

```
$give $(who) mypack:ruby $(count)
$say Gave $(count) ruby to $(who): $(note)
```

| 鍵                | 必填                                   | 值                   | 預設     | 作用                                                                                                                   |
| ----------------- | -------------------------------------- | -------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------- |
| `name`            | 否                                     | 文字                 | 檔名     | 斜線之後輸入的字：小寫英文字母、數字與底線。其他字元會寫入日誌並忽略該檔案。與另一個指令已使用的名稱重複時也一樣       |
| `runs`            | 三擇一：`runs`、`script`、`scriptFile` | 函式 id              | 無       | 要執行的函式。三者都沒有的檔案會被忽略，日誌會註明。沒有任何資料包提供的函式，每次使用指令時都會寫入日誌               |
| `permission`      | 否                                     | 整數 `0` 至 `4`      | `2`      | 所需的權限等級。`0` 讓每位玩家都能使用，`2` 也允許指令方塊，`3` 為管理員。超出 `0` 至 `4` 的數字會寫入日誌，並改用 `2` |
| `args`            | 否                                     | 物件列表             | 無       | 參數，依輸入的順序排列。見下方                                                                                         |
| `requires`        | 否                                     | 模組 id 列表         | 無       | 除非每一個都已載入，否則略過該檔案。`config:` 與 `file:` 項目的作用與其他地方相同                                      |
| `script`          | 三擇一：`runs`、`script`、`scriptFile` | 文字                 | 無       | 以行內 JavaScript 取代函式來執行                                                                                       |
| `scriptFile`      | 三擇一：`runs`、`script`、`scriptFile` | 路徑                 | 無       | `scripts/` 之下同一命名空間內的路徑，結尾為 `.js`                                                                      |
| `side`            | 否                                     | `server` 或 `client` | `server` | `client` 會建立在玩家自己的遊戲中執行的指令，見下方                                                                    |
| `show`、`hide`    | 否                                     | HUD 檔案 ID 清單     | 無       | 僅限 `side` 為 `client`：要顯示或隱藏的 HUD 元素                                                                       |
| `sound`           | 否                                     | 聲音事件 ID          | 無       | 僅限 `side` 為 `client`：要播放的聲音                                                                                  |
| `volume`、`pitch` | 否                                     | 數字                 | `1.0`    | 僅限 `side` 為 `client`：聲音的播放方式                                                                                |

指令檔必須恰好包含 `runs`、`script` 與 `scriptFile` 其中一個，但帶有 `show`、`hide` 或 `sound` 的用戶端指令則都不需要。三者都沒有的檔案會被忽略，同時包含兩個以上的檔案也會被忽略，日誌都會註明。腳本指令會把每個參數當作同名的變數：`int` 為整數，`number` 為小數，其餘為文字；參數被省略或不是數字時則為空值。參數不能命名為 `rdpl` 或 `sender`，因為腳本也會取得這兩個。`sender.reply(text)` 回覆使用指令的人，`sender.getName()` 為其名稱，`sender.isPlayer()` 判斷是否為玩家，`sender.player()` 為該玩家，若不是玩家則為空。腳本失敗、無法編譯或超過時間限制時，指令會回覆 `The command /<name> failed; the server log names the script`，且該腳本不會被關閉。

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

每個參數：

| 鍵         | 必填 | 值                                          | 預設     | 作用                                                                                                                                                                                                                                      |
| ---------- | ---- | ------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | 是   | 文字                                        |          | 函式使用的名稱，即 `$(name)`，小寫英文字母、數字與底線。沒有可用名稱的參數，或與另一個參數同名的參數，會寫入日誌並排除                                                                                                                    |
| `type`     | 否   | `player`、`int`、`number`、`string`、`text` | `string` | `player` 是目前在線的玩家名稱，可用 Tab 自動補全。`int` 為整數，`number` 為任意數字。`string` 為單一個字。`text` 為該行剩餘的部分，可含空白，且只能是最後一個參數，否則日誌會說明，並改為 `string`。未知的型別會寫入日誌，並改用 `string` |
| `optional` | 否   | 布林值                                      | `false`  | `true`：玩家可以省略此參數。排在選擇性參數之後的必填參數會寫入日誌，並同樣改為選擇性                                                                                                                                                      |
| `default`  | 否   | 文字                                        | 空       | 選擇性參數被省略時，函式取得的值。被省略的 `player` 參數是輸入指令的玩家，若來自主控台則為錯誤用法訊息，且會忽略 `default`                                                                                                                |

輸入的參數過少，或最後一個參數不是 `text` 而輸入過多時，會顯示用法行，例如 `/giveruby [who] [count] [note]`，必填參數用尖括號括起，可選參數用方括號括起。以 `@` 開頭，或包含 `{ } " \` 之一、或換行字元的 `string` 或 `text` 值會被拒絕並顯示用法行，因此玩家無法藉此把選取器或額外的指令文字夾帶進函式。`number` 以純數字的形式傳入。參數是真正的指令參數，因此玩家在輸入時即可看到它們，不合適的值會在函式執行前被拒絕。函式以巨集的形式接收這些參數：使用參數的每一行都要以 `$` 開頭，例如 `$say Welcome $(who)`，`$(who)` 會被替換為對應的值。沒有 `$` 的行照原樣執行，`$(name)` 保持原樣。參數代入後無法解析的函式會記錄日誌，且不執行任何內容。

用戶端指令會在玩家自己的遊戲中執行，因此任何人都可以使用，`permission` 不會限制它。它不能使用 `runs`。與伺服器指令同名的用戶端指令，在重新載入後會從 Tab 補全中消失，直到伺服器重新傳送指令為止。

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

有腳本時，腳本會先執行，在用戶端的腳本物件 `rdpl` 中執行，並帶有 `player` 與參數，因此可以使用 `rdpl.chat(text)`、`rdpl.stage(tag)`、`rdpl.season()` 與 `rdpl.weight()`。結果為 `"cancel"` 時，會略過該檔案的 `show`、`hide` 與 `sound`。伺服器端指令若使用了 `show`、`hide`、`sound`、`volume` 或 `pitch` 中的任何一項，會被記錄並忽略。在 `vanillaClients` 下沒有用戶端指令。

### 指令防護

*指令*

`<namespace>/command_guards/*.json`

檔名由你決定，只會讀取該資料夾，多個檔案會疊加。防護會在某個條件成立時，阻止玩家使用指令，無論指令來自遊戲或其他模組。它在啟動時讀取，並由 `/rdplserver reload` 再次讀取。

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| 鍵        | 必填 | 值           | 預設               | 作用                                                                                                                                               |
| --------- | ---- | ------------ | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | 是   | 指令名稱     |                    | 要阻止的指令，不含斜線，例如 `home` 或 `tp`。指令的別名也算在內。沒有名稱的檔案會被忽略。`rdpl` 與 `rdplserver` 無法設防，該檔案會被忽略並寫入日誌 |
| `when`    | 否   | 物件         | 永遠               | 只有在這些條件成立時，防護才阻止指令。與卡片的 [時機](08-game-modes.md#時機) 相同的鍵                                                              |
| `unless`  | 否   | 物件         | 無                 | 這些條件成立時，防護放行指令，否則阻止。與 `when` 相同的鍵                                                                                         |
| `message` | 否   | 語言鍵或文本 | 原版的未知指令文字 | 顯示給被阻止玩家的紅色文字。不含空格且包含點號的文本會被當作語言鍵讀取，其他內容照原樣顯示                                                         |

符合以下情況時指令會被阻止：`when` 成立或未給定，且 `unless` 不成立或未給定。兩個鍵都沒有的檔案會對所有人阻止該指令，且日誌會發出警告。空的 `when` 或 `unless` 會寫入日誌並忽略。防護只作用於玩家：主控台與指令方塊永遠不會被阻止，日誌會記錄每次阻止，並註明檔案、指令與玩家。第一個阻止指令的防護是唯一會發出訊息的防護。對 `unless` 而言，請填寫玩家使用該指令必須符合的條件；對 `when` 而言，則是指令被關閉時的條件。

## 須知

*值清單*

- KubeJS 和 CraftTweaker 在 RDPL 之後執行，所以它們的更動仍然優先。
- 配方、戰利品表、進度和函數在此都是遊戲自己的資料檔案，所以 `/reload` 會讀取編輯，`/rdpl reload` 會讀取新檔案。配方替換與合成規則與配方一同讀取，所以 `/reload` 也會套用它們的變更。
- 當兩個資源包對同一事物使用相同名稱時，最後的資源包勝出，日誌會寫著 `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`。
- 會取消的 `mod_event` 或 `hook` 腳本項目，會停止其後的項目，與其他腳本事件的做法相同。`scripts` 設定類別中的 `stopOnCancel`：設為 `false` 時會執行全部項目，只要其中任一個取消，就會取消。
- 已經生成的結構會一直保持載入，直到你離開該世界。
- 檔名的大小寫有差。如果你的檔案大小寫與遊戲所請求的不符，RDPL 仍會載入它但會警告你，因為在 Linux 上根本找不到它。
- 在 `rdploader` 中放入一個 `pack.png`，即可為資源包設定圖示。沒有的話會顯示 RDPL 的圖示。
- 資料夾可用 `config/resourcedatapackloader-common.toml` 中的 `rootDirectory` 選項移動或改名。絕對路徑也可以，需要重新啟動。
- 指名某個已完成的原版模型的模型也會繼承原版的材質。像 `cube_all` 和 `cross` 這樣的父模型會從指名它們的模型取得材質，沒有問題。
- 當 `tweaks` 類別中的 `privacy` 為 `true` 時（預設即為 `true`），遊戲的遙測是關閉的：不會傳送或記錄任何遙測事件。`privacy` 為 `false` 時，遊戲會照常傳送遙測。
- 安全聊天警告通知預設會透過 `hiddenToasts` 隱藏，因此加入未強制安全聊天的伺服器時不會顯示任何東西。其 ID `unsecure_server_warning` 會在伺服器的清單送達前出現，所以由每位玩家自己的 `hiddenToasts` 設定決定它。
- 世界會記住被更動的資源包選項；當更動使世界保有的內容變成未註冊時，世界會在再次開啟之前備份到遊戲的 `backups` 資料夾，若該備份失敗則保持關閉。

## 遇到問題時

*值清單*

**首先檢查 `logs/rdpl.log`。** RDPL 所做的一切都記錄在那裡，而不是主紀錄中。進度、戰利品表、配方、函數、結構以及每一項內容都會連同其來源的資源包一併記錄，任何格式有誤的內容都會連同原因一起記錄。

**錯誤會回報給管理員。** 當資源包在載入或執行時造成錯誤（檔案無法解析、腳本執行失敗、配方或戰利品表格式錯誤），每位在線的管理員（權限等級 2 或更高）都會收到一則聊天訊息："<pack> 發生錯誤，詳情請查看 rdpl.log"。離線的管理員會在下次登入時收到。每個資源包在每次重新載入時只回報一次，同樣的訊息也會在伺服器啟動後不久寫入 `logs/latest.log`。訊息說明該查看哪個資源包，`rdpl.log` 則說明錯誤的內容。

**材質和其他資源則不同。** 它們被請求得太頻繁，無法逐一記錄，因此改由 `/rdpl unused` 列出你的資源包中尚無任何內容請求過的檔案。請在遊戲載入完畢後執行。路徑正確的檔案一定會被請求，所以列出的任何檔案通常都是拼寫錯誤，但要記住有些檔案只在需要時才載入，例如你所玩語言之外的其他語言。

**內部沒有 `assets` 或 `data` 目錄的 zip 會被略過，** `rdploader` 中的任何資料夾也一樣，日誌會說明。頂層是一個包住它們的資料夾的 zip 同樣會被略過。

**`/rdpl which minecraft:textures/block/stone.png`** 會確切告訴你是哪個資源包在提供某個檔案，以及它遮蔽了什麼。

**為 1.12.2 編寫的資源包是經過向前移植來讀取的。** 參見[為 1.12.2 編寫的資源包](02-how-packs-work.md#為-1122-編寫的資源包)；日誌會列出它移動、略過或無法移植的每個檔案。

## 額外功能：原版調整

*值清單*

對原版行為的小改動，每一項都在 `tweaks` 設定類別中開關。

| 選項                   | 預設    | 作用                                                                                                                   |
| ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`：失去樹木的樹葉會在一秒內枯萎，而不是等待隨機刻。`false`：樹葉等待隨機刻，與原版相同                            |
| `lenientPaths`         | `true`  | `true`：土徑可以做在方塊下方，上方放置方塊時也會保留。`false`：上方放置方塊時，土徑會變回泥土，與原版相同              |
| `unbreakableSpawners`  | `false` | `true`：生怪磚無法被挖掉或炸毀。創造模式仍能移除它們。需要重新啟動。`false`：生怪磚可以被挖掉與炸毀，與原版相同        |
| `experimentalWarning`  | `false` | `true`：建立或開啟世界時顯示遊戲的實驗性設定警告。`false`：警告會視同你已點選繼續                                      |
| `privacy`              | `true`  | `true`：關閉遊戲的遙測；參見[須知](#須知)。`false`：遙測保持遊戲原本的設定                                             |
| `hideRecipeBookButton` | `false` | `true`：從物品欄與工作台畫面移除配方書按鈕，並讓面板在這些畫面中保持關閉。`false`：按鈕與面板保持遊戲原樣              |
| `darkSplash`           | `true`  | `true`：深色載入畫面，附資源包載入器的標誌；遊戲的單色標誌選項會在下次啟動時設為 `true`。`false`：載入畫面為遊戲自己的 |

另有四項位於 `content` 類別而不是 `tweaks`：

| 選項                         | 預設   | 作用                                                                                                               |
| ---------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------ |
| `cactusMaxHeight`            | `3`    | 原版仙人掌最高能長多高                                                                                             |
| `caneMaxHeight`              | `3`    | 原版甘蔗最高能長多高                                                                                               |
| `fluidRules`                 | `true` | `true`：讀取 `fluid_rules/*.json`，為原版水與岩漿附加反應。`false`：不讀取這些檔案，原版水與岩漿也不會附加任何反應 |
| `fluidReactionsPerChunk`     | `16`   | 一個區塊每個刻可消耗的反應點數。方塊改變消耗 1，函式消耗 4，爆炸消耗 16                                            |
| `fluidReactionsPerDimension` | `256`  | 一個維度每個刻可消耗的反應點數，由其所有區塊共享                                                                   |
| `fluidWatched`               | `4096` | 每個維度最多監視的流體接觸數，用於被預算推遲的反應，或設定為按間隔重新檢查的反應                                   |
| `shovelPaths`                | `true` | `true`：鏟子可將標記為 `behavesAs` path 的方塊變成土徑，潛行時可還原。`false`：鏟子不製作土徑                      |
| `hoeTilling`                 | `true` | `true`：鋤頭可耕標記為 `behavesAs` till 的方塊。`false`：鋤頭不耕這些方塊                                          |

**這些都不會影響資源包。** 這些選項只改變 Minecraft 自己的仙人掌、甘蔗、樹葉和土徑。你的資源包以 `"type": "cane"` 定義的方塊自帶 `growth` 區段，會長到你所指定的任何高度，無論還安裝了什麼。

### 不可破壞的生怪磚

*額外功能：原版調整*

`unbreakableSpawners` 讓生怪磚方塊擁有基岩的數值，即不可破壞的硬度和沒有任何東西能撐過的爆炸抗性。無論鎬子多好，玩家都挖不掉它，苦力怕、TNT 或會 `explodes` 的資源包實體也都炸不掉。創造模式仍能移除它們，就像仍能移除基岩一樣，所以資源包作者永遠不會被鎖在自己的建築之外。它需要重新啟動，因為方塊的數值是在註冊時設定的。

**針對的是方塊，不是生怪磚。** 沒有逐個生怪磚的開關。該選項改變的是 `minecraft:spawner` 本身，因此一次影響世界中的每個生怪磚：放置它的原版結構、任何模組放置的，以及你自己的資源包放置的。位於你的 `.nbt` 範本內、由 `imprint` 項目放置的生怪磚，是帶有自己方塊實體的普通生怪磚方塊，所以 `unbreakableSpawners` 設為 `true` 時就涵蓋了它。

## 未沿用的鍵

*值清單*

1.12.2 資源包可以寫、但此版本不讀取的內容，以及原因。寫了其中一項的資源包仍會載入；該鍵不起任何作用。標示*尚未移植*的列，是在該部分移植之後才加入 1.12.2、仍待移植過來的。其餘每一列在這個引擎上都無法、或無須移植。標示*自 26.3 起*的列，是 26.3 資源包可以寫、但舊格式無法容納的內容，標示*至 26.3 為止*的列，則是舊版資源包可以寫、但 26.3 無法容納的內容，標示*自 26.4.1 起*的列是 26.4.1 資源包可以寫、但 26.3 及更早版本無法容納的內容，而標示*至 26.4.1 為止*的列則是舊版資源包可以寫、但 26.4.1 無法容納的內容；日誌會在每一項被捨棄時指出。此表會隨各條線的進展保持最新。

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| 鍵                                                                                                                                                                  | 位置                                                                                          | 原因                                                                                                                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | 方塊、物品、世界生成、方塊掉落物                                                              | 自從扁平化以來 id 不再帶有中繼資料。移植時會讓每個 `name:meta` 經過遊戲的資料修復器，並丟棄該鍵                                                                                                                                               |
| `oreDict`                                                                                                                                                           | 方塊、物品、熔爐、燃料、實體儲存篩選                                                          | 礦物辭典已不存在。移植時會將它轉成慣例標籤上的 `tags`，而燃料或儲存篩選項目的則轉成 `tag`                                                                                                                                                     |
| `galacticraft`                                                                                                                                                      | 實體變體                                                                                      | 此版本沒有 Galacticraft，所以變體沒有火箭等級、燃料箱、貨物或酬載可設定                                                                                                                                                                       |
| `oreDictionary`                                                                                                                                                     | 設定                                                                                          | 礦物辭典已不存在，所以沒有礦物辭典檔案可關閉。標籤取代了它的工作，移植時會依資源包的 `oreDict` 寫出標籤                                                                                                                                       |
| `modelMeta`                                                                                                                                                         | 方塊                                                                                          | 模型是依變體生成的，所以沒有可據以對應的中繼資料                                                                                                                                                                                              |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                 | 設定                                                                                          | 資料包只要以同名附上一個，就能取代原版配方或進度                                                                                                                                                                                              |
| `#CONSTANT` 物品名稱                                                                                                                                                | 配方                                                                                          | 配方常數存在於 1.12.2 模組的 `_constants.json` 中，沒有任何資源包帶有它，此版本也沒有任何模組有。請直接寫出該常數所代表的物品或標籤                                                                                                           |
| `harvestTool` 不是 `pickaxe`, `axe`, `shovel`, `hoe` 和 `sword` 的值                                                                                                | 屬性覆寫                                                                                      | 在此，工具依方塊標籤挖掘，且只有這五種有標籤。1.12.2 模組自創的工具類別沒有標籤可寫，所以該方塊的工具保持不動，日誌會說明                                                                                                                     |
| `careers`                                                                                                                                                           | 村民                                                                                          | 自 1.14 起就沒有職涯了，所以每個職涯都變成各自的村民檔案                                                                                                                                                                                      |
| `career`                                                                                                                                                            | 交易、實體                                                                                    | 沒有職涯；請直接寫職業本身。指名原版 1.12.2 職業及其職涯的交易，會歸到該職涯變成的職業                                                                                                                                                        |
| `gameLoopFunction`                                                                                                                                                  | 遊戲規則                                                                                      | 該遊戲規則已不存在；`#minecraft:tick` 函數標籤會每刻執行一個函數，移植時會寫出一個                                                                                                                                                            |
| `id`                                                                                                                                                                | 生態域、維度                                                                                  | 生態域與維度以其資源位置識別，絕不用編號                                                                                                                                                                                                      |
| `suffix`, `keepLoaded`                                                                                                                                              | 維度                                                                                          | 存檔資料夾依維度的名稱而定。只有主世界有出生點區塊，所以必須保持載入的維度要使用 `forceload`                                                                                                                                                  |
| `baseHeight`, `heightVariation`                                                                                                                                     | 生態域                                                                                        | 地形高度屬於雜訊設定，不屬於生態域                                                                                                                                                                                                            |
| `placement.villageSpawn`                                                                                                                                            | 生態域                                                                                        | 村民隨村莊結構本身而來                                                                                                                                                                                                                        |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick` | Rubic 世界                                                                                    | Rubic 世界是 1.12.2 突破 256 格高世界的辦法。在此，維度的 `minHeight` 和 `maxHeight` 決定它的大小，由區塊系統串流載入                                                                                                                         |
| `rubicHeightLimit`                                                                                                                                                  | Rubic 世界                                                                                    | Rubic 世界的高度上限隨它一起消失了；改由維度的 `minHeight` 和 `maxHeight` 決定大小，沒有另外可調高的上限                                                                                                                                      |
| `regionCacheLimit`                                                                                                                                                  | Rubic 世界                                                                                    | 它對 Rubic 世界自己開啟的區域檔案的快取隨 Rubic 世界一起消失了；此處的區塊系統自行管理自己的檔案                                                                                                                                              |
| `deepRavines`, `oreVeins`                                                                                                                                           | 深層世界                                                                                      | 引擎自己的地形本來就在 y 0 以下運作，帶有自己的峽谷和大型礦脈                                                                                                                                                                                 |
| 客製化 `generatorOptions` 中編號高於 39 的 `fixedBiome`                                                                                                             | 設定                                                                                          | 它指名了此版本無法對應的生態域                                                                                                                                                                                                                |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                | 設定                                                                                          | 世界類型在此是世界預設組合，世界範本自己指名其類型                                                                                                                                                                                            |
| `lake` 和 `dungeon` 在超平坦文字中                                                                                                                                  | 設定、維度                                                                                    | 遊戲自 1.18 起就沒有水湖了，只有主世界的 waterLakeChance 能把它們帶回來。平坦世界上的地城隨 `decoration` 而來，不會單獨出現                                                                                                                   |
| `inherit` 作為 `flat` 或 `void` 維度的 `biomes` 來源                                                                                                                | 維度                                                                                          | 平坦生成器只含單一生態域，所以這種維度採用其超平坦文字所指名的那個，否則是平原                                                                                                                                                                |
| 另一個模組在 `flatBedrockDimensions` 或 `voidWorldDimensions` 中以程式碼定義的維度                                                                                  | 設定                                                                                          | 基岩與虛空會寫進生成的世界預設組合、資源包自己的維度檔案，以及對於另一個模組在 `data/<namespace>/dimension` 下的維度檔案中定義的維度，寫進對該檔案生成的覆寫。另一個模組以程式碼建立的維度無法觸及：RDPL 會記錄指名它的警告，並保持其地形不動 |
| 模組的世界類型，或 `debug_all_block_states`，用作 `worldType`                                                                                                       | 設定                                                                                          | 世界類型現在是世界預設組合，而塑形後的世界是建立在遊戲自己的預設、巨大生態域、放大化或平坦雜訊之上。除錯世界沒有可塑形的地形                                                                                                                  |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                             | 預先生成                                                                                      | 它們調校的是 1.12.2 的區塊寫入器與重新打光流程。此處的區塊系統在生成陸地時就會打光，並依自己的排程寫入                                                                                                                                        |
| `readCofhWorldFiles`                                                                                                                                                | 設定                                                                                          | 此引擎上沒有 CoFH World 及其自己的檔案格式。如 1.12.2 已建議的，把那些檔案翻譯成資源包，仍是跨過來的辦法                                                                                                                                      |
| `villagePathLamp*` 中的 `name:meta`                                                                                                                                 | 村莊                                                                                          | id 不帶中繼資料，所以燈方塊以方括號中的狀態寫成，而大括號中的方塊資料仍可讀取                                                                                                                                                                 |
| `harvestTool` 指名 `shears` 或模組的工具類別                                                                                                                        | 方塊                                                                                          | 此處的工具讀取方塊標籤，而非類別名稱，所以沒有任何東西會回應類別名稱。請在變體的 `tags` 下寫出該模組工具自己的方塊標籤                                                                                                                        |
| `creativeTab` 中另一個模組的分頁標籤                                                                                                                                | 方塊、物品、流體                                                                              | 分頁現在以其 id 識別，所以單純的標籤會被讀作資源包自己的分頁。請以 id 指名該模組的分頁，例如 `modid:main`                                                                                                                                     |
| `modernChestPlacement`                                                                                                                                              | 原版調整                                                                                      | 自 1.13 起遊戲就這樣配對箱子：箱子只有在兩者朝向相同時才會與旁邊的單一箱子合併，潛行則讓它保持單獨                                                                                                                                            |
| `loadingScreenPercent`                                                                                                                                              | 設定                                                                                          | 遊戲自己的世界載入畫面已經顯示出生點區域準備好了多少                                                                                                                                                                                          |
| `disableOptimizations`                                                                                                                                              | 設定                                                                                          | 它會停用 1.12.2 的預先生成與生成最佳化，這些最佳化是為那個引擎寫的，此處沒有對應物                                                                                                                                                            |
| `fixTinkersModelErrors`                                                                                                                                             | 設定                                                                                          | 它壓下 1.12.2 版 Tinkers' Construct 和 Construct's Armory 為每件工具、零件和盔甲所記錄的模型錯誤。這個修正伸入那些版本內部，因此在此沒有可作用的對象                                                                                          |
| `achievement.` 準則                                                                                                                                                 | 計分、函數                                                                                    | 成就變成了進度，進度不保留可計數的分數。`stat.` 準則會被讀作它變成的統計資料                                                                                                                                                                  |
| `toggledownfall`, `stats`                                                                                                                                           | 函數                                                                                          | 這些指令已不存在。`weather` 指名要設定的天氣，`execute store` 保存指令的結果                                                                                                                                                                  |
| `gamerule gameLoopFunction`，以及資源包自創的遊戲規則                                                                                                               | 函數                                                                                          | 遊戲決定存在哪些遊戲規則。移植時會把遊戲規則檔案的 `gameLoopFunction` 轉成 `#minecraft:tick` 標籤，但設定它的指令行會保留下來，留待你移除                                                                                                     |
| 帶有資料值 `-1` 或 `*`、後來變成多個方塊或物品的名稱                                                                                                                | 函數：`clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | 現在一項測試只指名一個方塊或物品。請指名所指的那一個，或使用標籤如 `#minecraft:wool`                                                                                                                                                          |
| 寫成 `name=value` 配對、但不是該方塊完整 1.12.2 狀態的方塊狀態，以及另一個模組的方塊或物品上的資料值                                                                | 函數                                                                                          | 資料修復器只認得完整的 1.12.2 狀態，而其他模組的中繼資料沒有可對應的扁平化名稱                                                                                                                                                                |
| `footstep` 和 `take` 粒子、`locate Temple`、對多於一個目標的 `spreadplayers`                                                                                        | 函數                                                                                          | 這些粒子已不存在，神殿現在是四種結構，而 `spreadplayers` 只接受一個目標引數                                                                                                                                                                   |
| `debug_functions`                                                                                                                                                   | 雜訊設定，*自 26.3 起*                                                                        | 26.2 及更早版本沒有除錯用密度函數，因此該清單會被捨棄                                                                                                                                                                                         |
| `aquifers` 中的 `exclusion` 和 `surface_level`                                                                                                                      | 雜訊設定，*自 26.3 起*                                                                        | 26.2 及更早版本把兩者都內建了，因此資源包自己的會被捨棄                                                                                                                                                                                       |
| 指明了 `noise_router` 氣候軸以外任何內容的 `spawn_target` 項目                                                                                                      | 雜訊設定，*自 26.3 起*                                                                        | 較早的生成目標只涵蓋五個氣候軸，因此該項目會被捨棄                                                                                                                                                                                            |
| 透過 `material_rule` 放置的礦脈                                                                                                                                     | 雜訊設定，*自 26.3 起*                                                                        | 26.2 無法透過材料規則放置礦脈，因此它們會被捨棄                                                                                                                                                                                               |
| 洞穴雕刻器自己的 `count`、`thickness`、`weird_thickness_bias` 或 `start_vertical_radius_multiplier`                                                                 | 雕刻器，*自 26.3 起*                                                                          | 26.2 無法設定它們，因此使用原版主世界或地獄的洞穴形狀                                                                                                                                                                                         |
| 作為修飾器的 `creature_world_gen_spawn_probability`，以及附加到其維度值上的屬性                                                                                     | 生態域，*自 26.3 起*                                                                          | 26.2 只接受單純的數值：保留預設的生成機率，並由生態域自己的值取代維度的值                                                                                                                                                                     |
| 不相同的 x 和 z 偏移，以及設為 false 的 `normalize`                                                                                                                 | 已放置地物、雜訊，*自 26.3 起*                                                                | 26.2 以同一個量擴散兩個軸，因此兩者都使用 x 偏移，並且總是對雜訊做正規化                                                                                                                                                                      |
| 26.2 沒有的地物類型，或由 26.2 沒有的方塊所建構的 26.3 地物                                                                                                         | 地物、生態域，*自 26.3 起*                                                                    | 這樣的地物不會放置任何東西，而生態域會略去沒有 26.2 對應物的 26.3 已放置地物                                                                                                                                                                  |
| `straw_bed_rule`，以及床規則中的 `destroy_on_leave`                                                                                                                 | 環境屬性，*自 26.3 起*                                                                        | 26.2 兩種規則都沒有，因此兩者都會被捨棄                                                                                                                                                                                                       |
| 陶罐裝飾物中帶數量或組件的物品                                                                                                                                      | 資料檔案、函數，*自 26.3 起*                                                                  | 26.2 讀取的是單純的物品，因此數量與組件會被捨棄                                                                                                                                                                                               |
| `compute`、`posteffect`、`item fill`、`item override` 和 `execute if slots`，以及 `swing` 的動畫                                                                    | 函數，*自 26.3 起*                                                                            | 26.2 沒有這些指令，因此該行會被捨棄；`swing` 行會保留並以一般方式揮動                                                                                                                                                                         |
| 不是 `up` 的 `shade_direction_override`，以及 `trim_overrides`                                                                                                      | 模型、裝備素材，*自 26.3 起*                                                                  | 26.2 對這樣的元素會照常著色，並從盔甲紋飾材料的 `override_armor_assets` 讀取各裝備的紋飾調色盤                                                                                                                                                |
| 釀造出的物品上的組件，以及用於釀造的物品標籤或清單                                                                                                                  | 釀造配方，*自 26.3 起*                                                                        | 26.2 的釀造配方兩者都無法指明：組件會被捨棄，而從標籤或清單釀造的配方則整條捨棄                                                                                                                                                               |
| 26.2 沒有對應形式的數值提供器，以及不為 0 的備用值                                                                                                                  | 戰利品表、謂詞、物品修飾器，*自 26.3 起*                                                      | 該提供器變為 0，缺失的分數或儲存的數字則退回 0                                                                                                                                                                                                |
| 除 `blocks` 和 `state` 之外的方塊條件測試、26.2 只讀取一個的 id 集合、謂詞或物品修飾器的標籤、指向具名結構的探險家地圖                                              | 戰利品表、謂詞、物品修飾器，*自 26.3 起*                                                      | 該測試會被捨棄，只保留第一個 id，標籤會被讀作它所指的那一個 id，而地圖則指向寶藏結構                                                                                                                                                          |
| `saddle` 位於實體裝備謂詞中                                                                                                                                         | 謂詞、進度，*自 26.4.1 起*                                                                    | 26.3 沒有鞍座的槽位測試，因此該鍵會被捨棄，日誌會指出該檔案                                                                                                                                                                                   |
| `split_lines` 在 `minecraft:tooltip_display` 中設為 false                                                                                                           | 物品組件，*自 26.4.1 起*                                                                      | 26.3 一律分行，因此該鍵會被捨棄，日誌會指出它                                                                                                                                                                                                 |
| `minecraft:matching_fluids` 方塊謂詞中的 `state`，當它指名一個流體狀態時                                                                                            | 已放置地物、謂詞，*自 26.4.1 起*                                                              | 26.3 只以流體本身比對，因此狀態會被捨棄，日誌會指出它                                                                                                                                                                                         |
| `from_coordinate` 或 `to_coordinate` 為錨點物件而非純數字的 `minecraft:gradient`                                                                                    | 密度函數，*自 26.4.1 起*                                                                      | 26.3 只讀取數字，因此該錨點會依主世界的邊界解析（最低方塊 -64、高 384、海平面 63），日誌會指出檔案與錨點                                                                                                                                      |
| `trunk_width` 在 `minecraft:straight_trunk_placer` 中不為 1                                                                                                         | 地物，*自 26.4.1 起*                                                                          | 26.3 的樹幹寬度一律為一格，因此該鍵會被捨棄，日誌會指出它                                                                                                                                                                                     |
| 單一、地物或列表池元素中的 `corner_constraint`                                                                                                                      | 拼接池，*自 26.4.1 起*                                                                        | 26.3 沒有角落限制，因此該鍵會被捨棄，日誌會指出它                                                                                                                                                                                             |
| 爆炸效果中遺漏的粒子、聲音變體中遺漏的聲音，或硫立方的 `hit_sound` 或 `push_sound`                                                                                  | 附魔、生物音效變體，*自 26.4.1 起*                                                            | 26.3 需要它們已寫明：遺漏的爆炸粒子會變成原版爆炸粒子，遺漏的聲音則無聲，日誌會逐一指出                                                                                                                                                       |
| `minecraft:dispense_behavior` 組件，以及 `block_sound_set/` 與 `dispense_behavior/` 資料夾                                                                          | 物品組件、資料檔案，*自 26.4.1 起*                                                            | 26.3 沒有它們，因此該組件會被捨棄，日誌會逐一指出各資料夾；資料夾保留在資源包中，26.3 永遠不會讀取它們                                                                                                                                        |
| `minecraft:large_speleothem` 的 `base_block` 不是滴石，`minecraft:speleothem_cluster` 中不是預設值的 `placement_options`，以及 `minecraft:crevasse`                 | 地物，*自 26.4.1 起*                                                                          | 26.3 只建構滴石與預設值，因此多出的部分會被捨棄；裂隙地物會變成不放置任何東西的地物，日誌會逐一指出                                                                                                                                           |
| `swimmable` 流體標籤                                                                                                                                                | 標籤，*自 26.4.1 起*                                                                          | 26.3 不讀取它，因此該檔案在那裡沒有作用，日誌會指出它                                                                                                                                                                                         |
| 硫立方生態檔案中的 `location_based_effects`                                                                                                                         | 生物，*自 26.4.1 起*                                                                          | 26.3 沒有這樣的清單，因此它不為空時會被捨棄                                                                                                                                                                                                   |
| `spawn_target` 中的 `depth` 和 `offset`，以及內嵌寫成、指向某個 `noise_router` 軸的生成目標                                                                         | 雜訊設定，*至 26.3 為止*                                                                      | 26.3 的生成目標兩者都無法容納，因此它們會被捨棄                                                                                                                                                                                               |
| `ore_veins_enabled`，以及 `noise_router` 中的 `vein_toggle`、`vein_ridged` 和 `vein_gap`                                                                            | 雜訊設定，*至 26.3 為止*                                                                      | 26.3 不透過雜訊路由器生成礦脈，因此它們會被捨棄                                                                                                                                                                                               |
| `replaceable` 和 `lava_level`                                                                                                                                       | 雕刻器，*至 26.3 為止*                                                                        | 26.3 將兩者都交給雜訊設定處理，因此雕刻器自己的設定會被捨棄                                                                                                                                                                                   |
| 雜訊沿 y 方向的偏移，以及負的倍頻振幅                                                                                                                               | 密度函數、雜訊，*至 26.3 為止*                                                                | 26.3 的雜訊無法沿 y 方向偏移，並改用振幅的絕對值                                                                                                                                                                                              |
| `override_armor_assets`，以及 `map_color` 色調                                                                                                                      | 盔甲紋飾材料、物品模型，*至 26.3 為止*                                                        | 26.3 從每個裝備素材的 `trim_overrides` 讀取各裝備的紋飾調色盤，並移除了 `map_color`，因此該色調使用其預設顏色                                                                                                                                 |
| `temperature`                                                                                                                                                       | 流體，*至 26.4.1 為止*                                                                        | 26.4.1 的流體沒有溫度，因此該鍵會被捨棄，每種流體各發出一則警告                                                                                                                                                                               |
| `default_block` 在雜訊設定檔中不為石頭時                                                                                                                            | 雜訊設定，*至 26.4.1 為止*                                                                    | 26.4.1 沒有預設方塊，因此該鍵會被移除，改由材料規則決定填滿實心地面的是什麼；日誌會指出該方塊                                                                                                                                                 |
| `viscosity`                                                                                                                                                         | 流體，*至 26.4.1 為止*                                                                        | 26.4.1 的流體沒有自己的黏度；它仍決定流體擴散的速度，除此之外沒有其他作用                                                                                                                                                                     |
| `isWaterLike`                                                                                                                                                       | 流體，*至 26.4.1 為止*                                                                        | 26.4.1 的流體沒有這樣的屬性，因此該鍵不起任何作用                                                                                                                                                                                             |
| `density` 的大小                                                                                                                                                    | 流體，*至 26.4.1 為止*                                                                        | 26.4.1 的流體沒有密度；只保留其正負號，負密度仍會使流體上升                                                                                                                                                                                   |

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](10-other-mods.md)
