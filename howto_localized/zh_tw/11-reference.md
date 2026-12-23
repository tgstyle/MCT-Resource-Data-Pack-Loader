[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](10-other-mods.md)

# 參考資料

## 值清單

*值清單*

下方表格中凡是寫著「其中一種材料」之類的地方，解析器都接受以下這些名稱。無法辨識的名稱會記入日誌，並以預設值取代。

### 接受的名稱

*值清單*

**方塊材料。** `air`、`grass`、`ground`、`wood`、`rock`、`iron`、`anvil`、`water`、`lava`、`leaves`、`plants`、`vine`、`sponge`、`cloth`、`fire`、`sand`、`circuits`、`carpet`、`glass`、`redstone_light`、`tnt`、`coral`、`ice`、`packed_ice`、`snow`、`crafted_snow`、`cactus`、`clay`、`gourd`、`dragon_egg`、`portal`、`cake`、`web`、`piston`、`barrier`、`structure_void`。

**音效類型。** `wood`、`ground`、`plant`、`stone`、`metal`、`glass`、`cloth`、`sand`、`snow`、`ladder`、`anvil`、`slime`。

**地圖顏色。** `air`、`grass`、`sand`、`cloth`、`tnt`、`ice`、`iron`、`foliage`、`snow`、`clay`、`dirt`、`stone`、`water`、`wood`、`quartz`、`adobe`、`magenta`、`light_blue`、`yellow`、`lime`、`pink`、`gray`、`silver`、`cyan`、`purple`、`blue`、`brown`、`green`、`red`、`black`、`gold`、`diamond`、`lapis`、`emerald`、`obsidian`、`netherrack`。

**彩現層。** `solid`、`cutout`、`cutout_mipped`、`translucent`。留空時，方塊會依其類型挑選合適的一個。

**稀有度。** `common`、`uncommon`、`rare`、`epic`。

**火把粒子。** `none`、`flame`、`colored`。`colored` 使用 `particleColor`。

**工具類別。** `pickaxe`、`axe`、`shovel`、`sword`。

**盔甲欄位。** `head` 或 `helmet`、`chest` 或 `chestplate`、`legs` 或 `leggings`、`feet` 或 `boots`。

**色調。** `biome`、`none`，或六位數的十六進位顏色。定義中任何地方的顏色都是十六進位，前面可以有或沒有 `#`。

**物品選擇器。** 凡是清單接受物品名稱的地方（停用或鎖定檔案、配方檔案的 `inputs`、工具提示清單），`"@tab:<label>"` 代表創造模式分頁中該標籤的每個物品，例如 `"@tab:buildingBlocks"` 或 `"@tab:tools"`。標籤區分大小寫。無法辨識的標籤會記錄一行錯誤，列出選擇器與已知的標籤，且不選中任何物品。

**行為**，用於 `behavesAs`。`till`、`path`、`bush`、`animals`。

**植物類型**，用於 `plantTypes`。`plains`、`desert`、`beach`、`cave`、`water`、`nether`、`crop`。

**結構**，用於世界範本，以及 `structures` 分組自己的清單。`villages`、`mineshafts`、`strongholds`、`temples`、`monuments`、`mansions`、`netherbridges`、`endcities`、`caves`、`ravines`，還有 `reccomplex`，它會關閉 Recurrent Complex 自行生成的一切，包括它的天然結構和裝飾替身，而世界中已經存在的東西則不受影響。另有八個名稱指的是填充步驟所放置的東西，而不是結構生成器：`dungeons`、`waterlakes`、`lavalakes`、`netherlava`、`fire`、`glowstone`、`ice` 和 `animals`。

**生物類型**，用於生態域的生成與生成率。`creature`、`monster`、`ambient`、`water_creature`。

**角色**，用於世界範本的 `roles`。`ocean`、`river`、`beach`、`mushroom`、`swamp`、`hills`、`mountain`、`jungle`、`forest`、`savanna`、`sandy`、`mesa`、`snowy`、`wasteland`、`plains`、`water`。每一個都指名一個擔任該角色的生態域，在封鎖移除了原本會擔任該角色的生態域之後才補上。

**礦石類型**，用於 `oreTypes`。`COAL`、`IRON`、`GOLD`、`REDSTONE`、`DIAMOND`、`LAPIS`、`EMERALD`、`QUARTZ`、`DIRT`、`GRAVEL`、`DIORITE`、`GRANITE`、`ANDESITE`、`SILVERFISH`、`CUSTOM`。

### 生態域清單項目

*值清單*

`biomeNames`、`biomeWhitelist` 與 `flatBedrockBiomes` 的每個項目都是純名稱或以下其中一種物件。

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| 形式                     | 符合                                                         |
| ------------------------ | ------------------------------------------------------------ |
| `"name"`                 | 友善名稱、完整登錄名稱、裸路徑或 `#` 生態域類型              |
| `{"regex": "<pattern>"}` | 完整登錄名稱（例如 `minecraft:ocean`）與整個模式相符的生態域 |
| `{"and": [<entries>]}`   | 內含的每個項目都符合的生態域                                 |
| `{"or": [<entries>]}`    | 內含的項目至少一個符合的生態域                               |

### 世界設定

*值清單*

下列 `terrain` 鍵，一起寫在世界範本的 `settings` 區段中：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| 設定             | 類型               | 預設 | 作用                                                                                                                                        |
| ---------------- | ------------------ | ---- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | 字串               | 空   | 預先填入建立世界畫面的名稱欄，存檔資料夾隨之而定。只有在欄位仍是遊戲預設值時才會填入，而且不像種子碼和遊戲模式，之後不會再重新套用          |
| `worldSpawn`     | `x,z` 或 `x,y,z`   | 空   | 每個新世界的出生位置，只在建立時套用。沒有寫 y 時，採用該世界類型地面高度處的地表                                                           |
| `worldBorder`    | 整數，單位為格     | `0`  | 每個新世界所獲得的邊界直徑，也就是 `/worldborder set` 所接受的數值。`0` 表示不動邊界                                                        |
| `worldTime`      | 整數，單位為刻     | `-1` | 主世界被鎖定的時間，單位為刻，即 /time set 接受的數值，所以 18000 是午夜。時鐘會停住、永不走動，新世界和既有世界都一樣。`-1` 讓時間照常流動 |
| `weatherCeiling` | `dimension=y` 清單 | 無   | 雨和雪所能到達的最高 y。單獨寫一個數字會涵蓋每個維度                                                                                        |
| `cloudHeight`    | `dimension=y` 清單 | 無   | 雲繪製所在的 y。單獨寫一個數字會涵蓋每個維度，留空則保留遊戲本身的高度                                                                      |

**`worldName`**（`terrain` 分組）預先填入建立世界畫面的名稱欄；存檔資料夾照常隨之而定。只有在欄位仍是遊戲預設值時才會填入，所以玩家輸入的名稱絕不會被覆蓋，而且不像種子碼和遊戲模式，之後不會再重新套用：建立時欄位裡是什麼，名稱就是什麼。

**`worldSpawn`**（`terrain` 分組）：`x,z` 或 `x,y,z`。只在建立時套用。沒有寫 y 時，採用該世界類型地面高度處的地表。非整數的項目會被回報並忽略。對超平坦尤其重要：原版的出生點搜尋會在海平面找草方塊，在圖層堆疊上永遠找不到，可能會漫遊到幾百格之外，`worldSpawn` 可以把它固定住。

**`worldBorder`**（`terrain` 分組）：邊界直徑，單位為格，也就是 `/worldborder set` 所接受的數值。在建立時套用；`0`（預設）表示不動邊界；之後仍然可以用指令移動它。設定檔中的 `worldBorderLimit` 限制資源包可以要求的上限，要求超過的資源包會被拒絕並記入日誌，而不是被截斷，所以資源包無法交給伺服器一個管理員沒有同意的邊界。

**`worldTime`**（`terrain` 分組）：與 `/time set` 所接受的相同的刻數值（`18000` 是午夜，`6000` 是正午）。鎖定主世界的時鐘；所有讀取一天中時間的東西（生物生成、睡覺）看到的都是被鎖定的值。`-1`（預設）讓時間照常流動。它是自訂維度 `fixedTime` 在主世界的對應項，並且獨立於 `doDaylightCycle`。

**`cloudHeight`**（`terrain` 分組）：雲繪製所在的 y。單獨寫一個數字會涵蓋每個維度；`dimension=y` 這幾行（`0=384`）則依維度個別覆寫。擁有高樓的資源包會設定它，讓天際線站在雲下，而不是穿過雲層；在 rubic 世界中它是絕對的 y，所以提高的天花板是把雲放在其上的位置。留空（預設）則保留遊戲本身的高度，在主世界是 128，在 rubic 世界中隨 `terrainOffset` 上移。

**`weatherCeiling`**（`terrain` 分組）：雨和雪所能到達的最高 y。單獨寫一個數字會涵蓋每個維度；`dimension=y` 這幾行（`0=128`）則依維度個別覆寫。在它之上不會下雨，雪不會堆積，鍋爐不會裝水，閃電不會落下，也不會繪製任何降水；在它之下，天氣不變。留空（預設）表示沒有上限。冰取決於溫度而不是降水，所以在這條線之上仍然會結冰。

### 世界物理

*值清單*

**世界物理**，四個 `terrain` 鍵，每個都是原版的倍率（`1.0` 表示不變），每個都可以單獨寫一個值套用於所有維度，或用 `dimension=value` 個別覆寫：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| 設定                    | 縮放的對象                                                                   | 備註                                                                                             |
| ----------------------- | ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ |
| `worldGravity`          | 玩家、生物、掉落物、掉落中的方塊、箭、投擲出的實體、TNT 和經驗球的下墜加速度 | `0.17` 近似月球；跳躍的弧線和拋射物的射程會自動跟著變                                            |
| `worldFallDamage`       | 摔落傷害                                                                     | 低重力維度通常會想讓它跟著調整                                                                   |
| `worldJumpStrength`     | 跳躍速度                                                                     | 以同樣的方式縮放跳躍力度。它乘以的是跳躍的速度，所以高度的增長比數值更快：1.5 大約讓跳躍高度加倍 |
| `worldTerminalVelocity` | 最大下墜速度，以原版上限的比例表示                                           | 鞘翅飛行不受影響                                                                                 |

四個都留空（預設）則保留原版的物理。在 Galacticraft 維度上，重力鍵會縮放 Galacticraft 自己的重力。

### 世界接縫

*值清單*

**世界接縫**，把維度垂直堆疊起來：從世界的底部或頂部離開時，實體會在相同的 x 和 z 被送入下方或上方的維度。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| 設定                | 值                                                       | 預設    | 作用                                                                      |
| ------------------- | -------------------------------------------------------- | ------- | ------------------------------------------------------------------------- |
| `worldBelow`        | `dimension=target` 這幾行，或是涵蓋每個維度的單獨一個 id | 無      | 掉出世界底部時進入的維度                                                  |
| `worldAbove`        | 同上                                                     | 無      | 升出生成的頂部時進入的維度，指的是地獄的頂部，而不是它的建造上限          |
| `worldSeamEntities` | 布林值                                                   | `true`  | `true`：物品、生物和其他實體會穿越。`false`：只有玩家會穿越               |
| `worldSeamBedrock`  | 布林值                                                   | `false` | `true`：在接縫邊界保留基岩。`false`：邊界不會生成基岩，所以通路可以被挖開 |

兩份清單都留空（預設）則讓每個世界都保持封閉。世界最外側的方塊層就是它的門口：進入底層會把你帶往下方，進入頂層則會把你帶回上方。抵達時會落在門口之外，向下移動時落在內側三層，向上移動時落在內側一層，所以不會直接彈回去。往下來時，還會把抵達處上方的各層一路切開到門口，讓入口從下方依然看得見，也能當作回去的路。

打破門口層中的一個方塊，另一側的世界就會透過它顯現出來：下方維度的天空會出現在地板之下，上方維度的天空會出現在天花板之上。這只在用戶端的視距範圍內繪製，對世界本身沒有任何改變。動量會一併帶過去。

玩家的穿越會被記住。往下會標記出洞口，而在它附近往上回來時，會落在上次那個洞讓你落下的位置，所以經常使用的豎井，總是把你帶回同一個已知的位置，而不是某個新的地方。第一次返回時才會算出落點：如果該處地面之下有地面，就用那個位置，否則從接縫處往外逐格依高度尋找最近的可站立空間，再不然就在洞口旁邊的邊緣挖出一處空穴，因為一條直直往下挖的豎井，還沒有屬於自己的壁架。在附近沒有你自己的洞口之處往上穿越，就只會在那裡建立新的落點。從下方抵達、但附近完全沒有可站立之處時，會退回到該列的地表。如果該位置在岩石之中，腳部和頭部會被清出空間，並確實地破壞那些方塊，讓它們掉落，容器也包括在內。

連鎖是透過讓每個維度各有自己的幾行來堆疊的，而騎乘者和坐騎是分別穿越的。

關卡適用於玩家。尚未解鎖目標的玩家會收到關卡的拒絕訊息，並被放回上次站過的地面，或接縫附近的壁架；接縫不會放置任何方塊，所以上了鎖的豎井無法靠掉下去來刷。物品和生物沒有自己的關卡：`worldSeamEntities` 設為 `true` 時，不論是誰弄丟的，它們都會穿越，為 `false` 時，它們會掉過敞開的地板，並像掉進任何洞一樣消失。`worldSeamBedrock` 則會改為封住地板，而保留基岩的資源包要自己提供通路，常見的做法是用[屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)，給 `minecraft:bedrock` 一個正的 `hardness`。在接縫出現之前生成的區塊，保留它們原有的基岩。

**Rubic 世界**：`rubicWorld`、`worldMinHeight`、`worldMaxHeight`、`rubicWorldDimensions`、`rubicWorldDimensionsAreBlacklist` 和 `terrainOffset` 也都是 `terrain` 鍵：請見 [Rubic 世界](06-the-world-2.md#rubic-世界)。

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
| `key`      | 是   | 按鍵名稱 | 無     | 按下的按鍵，例如 `key.keyboard.g`                                                                                                                       |
| `name`     | 是   | 文字     | 無     | 控制設定畫面中的標籤；語言鍵會被翻譯                                                                                                                    |
| `category` | 否   | 文字     | `RDPL` | 控制設定畫面中的分組                                                                                                                                    |
| `runs`     | 否   | 文字     | 無     | 按下時為玩家開始                                                                                                                                        |
| `cooldown` | 否   | 整數，刻 | `0`    | 兩次按下之間的最短時間                                                                                                                                  |
| `command`  | 否   | 小寫名稱 | 無     | 執行相同動作的資源包指令；需要函式形式的 `runs`                                                                                                         |
| `when`     | 否   | 物件     | 無     | 用戶端可以測試的條件；條件未達成時，按下按鍵不會送出任何東西。只有伺服器能測試的鍵會讓整個檔案被忽略。與卡片的[When](08-game-modes.md#時機)所用的鍵相同 |

重新載入時會套用已改變的按鍵或類別，並保留玩家已重新綁定的按鍵。新的按鍵綁定會立即出現。被移除或重新命名的按鍵綁定會留在控制選項畫面中，直到遊戲重新啟動為止，且沒有作用；日誌會記錄一次此情況。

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
| 顯示 | `screen`                              | `none`、`any`，或畫面類別名稱                                                                      | any                  | 開啟哪個畫面時顯示                                                                        |
| show | `when`                                | 物件                                                                                               | 無                   | 卡片的[When](08-game-modes.md#時機)鍵中用戶端可以測試的部分；只限伺服器的鍵會被記錄並忽略 |
| 部件 | `type`                                | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line`、`script`                           | 無                   | 要繪製的部件                                                                              |
| 部件 | `script`、`scriptFile`                | JavaScript，或 `scripts/` 下的路徑                                                                 | 無                   | `script` 部件所執行的內容，見[HUD 腳本](09-control-1.md#hud-腳本)                         |
| 部件 | `text`                                | 含 `{name}` 的文字                                                                                 | 空                   | 文字部件的內容                                                                            |
| 部件 | `texture`                             | `namespace:path`                                                                                   | 無                   | icon 或 rectangle 部件的圖片                                                              |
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
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| 鍵           | 必填                | 值                                                                                                                                                     | 預設      | 作用                                              |
| ------------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | ------------------------------------------------- |
| `requires`   | 否                  | 字串清單                                                                                                                                               | 無        | 必須存在的模組、命名空間或 `config:` 選項         |
| `event`      | 是                  | `client_start`、`client_login`、`client_logout`、`client_tick`、`debug_text`、`block_highlight`、`tooltip`、`screen_open`、`key_press`、`client_event` | 無        | 事件種類                                          |
| `every`      | 否                  | 整數刻，至少為 1                                                                                                                                       | `20`      | 只用於 `client_tick`                              |
| `filter`     | 否                  | `dimension`；`tooltip` 另可用 `item`，`block_highlight` 另可用 `block` 與 `item`                                                                       | 全部      | 套用於哪些事件                                    |
| `when`       | 否                  | 物件                                                                                                                                                   | 無        | 用戶端可測試的條件；其他的會拒絕該項目            |
| `show`       | 否                  | HUD 檔 ID 清單                                                                                                                                         | 無        | 要顯示的 HUD 元素                                 |
| `hide`       | 否                  | HUD 檔 ID 清單                                                                                                                                         | 無        | 要隱藏的 HUD 元素                                 |
| `sound`      | 否                  | 音效事件 ID                                                                                                                                            | 無        | 要播放的音效                                      |
| `volume`     | 否                  | 數字                                                                                                                                                   | `1.0`     | 音效的音量                                        |
| `pitch`      | 否                  | 數字                                                                                                                                                   | `1.0`     | 音效的音調                                        |
| `line`       | `debug_text` 必要   | 含 `{name}` 的文字                                                                                                                                     | 無        | 加入的 F3 行                                      |
| `side`       | 否                  | `left` 或 `right`                                                                                                                                      | `left`    | 這行放在 F3 畫面的哪一欄                          |
| `color`      | 否                  | 十六進位顏色                                                                                                                                           | `#000000` | `block_highlight` 的方框顏色                      |
| `alpha`      | 否                  | 0 到 1                                                                                                                                                 | `0.4`     | `block_highlight` 方框的透明度                    |
| `script`     | 否                  | 文字                                                                                                                                                   | 無        | 行內 JavaScript，不可與 `scriptFile` 同用         |
| `scriptFile` | 否                  | `scripts/` 下的路徑，以 `.js` 結尾                                                                                                                     | 無        | 同一命名空間的腳本檔                              |
| `key`        | `key_press` 必要    | 按鍵綁定 ID                                                                                                                                            | 無        | 項目監聽的按鍵綁定                                |
| `class`      | `client_event` 必要 | 事件類別完整名稱                                                                                                                                       | 無        | 要監聽的事件類別                                  |
| `bus`        | 否                  | `forge`、`terrain_gen`、`ore_gen`                                                                                                                      | `forge`   | 類別所在的匯流排，只用於 `client_event`           |
| `subclasses` | 否                  | 布林值                                                                                                                                                 | `false`   | 也對繼承 `class` 的類別執行                       |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low`、`lowest`                                                                                                           | `low`     | 監聽器在事件匯流排上的位置，僅用於 `client_event` |

用戶端無法讀取的 `when` 鍵會拒絕該項目：`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`，以及計分與幸運的鍵。帶有 `script` 的 `when` 同樣會被拒絕。`hud_draw` 是類型為 `script` 的 HUD 檔部件，並非此處的種類；`screen_close` 在載入時會被拒絕。腳本：[用戶端事件](09-control-1.md#用戶端事件)。

### 檢視檔的鍵

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| 鍵                 | 必填 | 值                                                             | 預設    | 作用                                                                                                                                                                                           |
| ------------------ | ---- | -------------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | 否   | 字串清單                                                       | 無      | 必須存在的模組、命名空間或 `config:` 選項                                                                                                                                                      |
| `info`             | 否   | 含 `items` 與 `text` 的物件清單                                | 無      | 為列出的物品在 JEI 中顯示的說明頁；`text` 是語言鍵                                                                                                                                             |
| `hide_recipes`     | 否   | 配方選擇器，另加以 JEI 分類 ID 表示的 `types` 與 `anyCategory` | 無      | 隱藏選擇器挑出的合成配方，以及 `types` 中的每個分類。`anyCategory`：`true` 時會將 `inputs` 與 `outputs` 套用到每個 JEI 分類的配方；`names`、`regex`、`namespaces` 與 `groups` 仍只挑選合成配方 |
| `anyCategory`      | 否   | `true` 或 `false`，位於 `hide_recipes` 之內                    | `false` | 見 `hide_recipes`                                                                                                                                                                              |
| `add_items`        | 否   | 物品 id 清單，允許 `{nbt}`                                     | 無      | 加入 JEI 物品清單的物品堆；只因 NBT 而不同的物品堆需要 `subtypes`                                                                                                                              |
| `hide_items`       | 否   | 方塊與物品名稱清單，允許 `#ore` 與 `*`                         | 無      | 從 JEI 物品清單中隱藏的物品；`*` 代表所有物品                                                                                                                                                  |
| `withPlacedForm`   | 否   | `true` 或 `false`                                              | `false` | `true` 時，也會為 `hide_items` 中的每個物品隱藏它所放置的形式                                                                                                                                  |
| `hide_fluids`      | 否   | 流體名稱清單                                                   | 無      | 從 JEI 成分清單中隱藏的流體                                                                                                                                                                    |
| `subtypes`         | 否   | 物件，物品 id 對應到 NBT 鍵的清單                              | 無      | 用來區分同一物品不同項目的 NBT 鍵                                                                                                                                                              |
| `catalysts`        | 否   | 含 `category` 與 `items` 的物件清單                            | 無      | 作為 JEI 分類催化劑顯示的物品                                                                                                                                                                  |
| `remove_catalysts` | 否   | 含 `category` 與 `items` 的物件清單                            | 無      | 從 JEI 分類的催化劑中移除的物品，包括其他模組加入的                                                                                                                                            |
| `hide_info`        | 否   | 方塊與物品名稱清單，允許 `#ore`                                | 無      | 隱藏每一個列出其中物品的 JEI 說明頁                                                                                                                                                            |
| `category_order`   | 否   | JEI 分類 id 清單                                               | 無      | 把列出的分類依此順序排在最前面；未列出的依原順序接在後面                                                                                                                                       |
| `add_fluids`       | 否   | 流體名稱清單                                                   | 無      | 加入 JEI 成分清單的流體，每種 1000 mB                                                                                                                                                          |
| `add_ingredients`  | 否   | 含 `type` 與 `entries` 的物件清單                              | 無      | 帶回其他 JEI 成分類型（氣體、象徵、附魔）的成分                                                                                                                                                |
| `hide_ingredients` | 否   | 含 `type` 與 `entries` 的物件清單                              | 無      | 隱藏其他 JEI 成分類型的成分                                                                                                                                                                    |
| `groups`           | 否   | 物件清單                                                       | 無      | JEI 不支援：寫入一次日誌，不顯示                                                                                                                                                               |
| `drops`            | 否   | `true` 或 `false`                                              | `false` | `true` 時，會為 `mob_drops` 或 `block_drops` 檔案所給出的每個物品加入一個 JEI 資訊頁，列出它的掉落來源                                                                                         |
| `categories`       | 否   | 分類物件清單                                                   | 無      | 加入你自己的 JEI 分類，見下方                                                                                                                                                                  |

你自己的分類：

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| 位置 | 鍵          | 必填 | 值               | 預設  | 作用                                                             |
| ---- | ----------- | ---- | ---------------- | ----- | ---------------------------------------------------------------- |
| 分類 | `id`        | 是   | 文字             | 無    | 為分類命名，在 JEI 中會成為 `resourcedatapackloader:viewer_<id>` |
| 分類 | `title`     | 否   | 語言鍵或文字     | 同 id | 頁籤的標題                                                       |
| 分類 | `icon`      | 否   | 物品 ID          | 無    | 頁籤的圖示                                                       |
| 分類 | `rows`      | 是   | 列物件清單       | 無    | 每列一個配方                                                     |
| 分類 | `catalysts` | 否   | 物品 ID 清單     | 無    | 顯示為該分類催化劑的物品                                         |
| 列   | `inputs`    | 是   | 1 至 9 個物品 ID | 無    | 放入的物品                                                       |
| 列   | `outputs`   | 是   | 1 至 9 個物品 ID | 無    | 產出的物品                                                       |
| 列   | `text`      | 否   | 語言鍵或文字     | 無    | 與配方一同顯示的一行文字                                         |

沒有 `id` 或沒有可用列的分類會被略過；缺少 `inputs` 或 `outputs` 的列，或其中任一超過 9 個的列也會被略過，日誌會記錄原因。JEI 也會為資源包擁有的每種世界內轉換各取得一個分類：`resourcedatapackloader:item_in_fluid`、`resourcedatapackloader:burn`、`resourcedatapackloader:explosion` 與 `resourcedatapackloader:piston`，不需要檢視檔。帶有 `when` 或腳本的轉換會被標示為 Conditional。

## 配方橋接

*參考資料*

RDPL 內建的配方橋接、每個橋接的 `add` 呼叫接受的參數、它未涵蓋的機器，以及橋接可能寫出的日誌行。整合包如何使用橋接，見[機器配方](04-crafting-loot-and-trade.md#機器配方)。

### 已內建的橋接

*配方橋接*

下列為 Immersive Engineering、Mekanism 以及其他模組的橋接。每個橋接都以 id 在 `machine_recipes` 檔案中指名，其參數名稱即 `add` 項目的鍵。帶有 `?` 的名稱為選填。

| 橋接 id                                       | 模組                  | add 參數                                                                                                                                                                                                             |
| --------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ie:alloy_furnace`                            | Immersive Engineering | `output`, `input0`, `input1`, `time`                                                                                                                                                                                 |
| `ie:diesel_fuel`                              | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                                                   |
| `ie:drill_fuel`                               | Immersive Engineering | `fuel`                                                                                                                                                                                                               |
| `ie:thermoelectric`                           | Immersive Engineering | `source`, `kelvin`                                                                                                                                                                                                   |
| `ie:thermoelectric_item`                      | Immersive Engineering | `source`（含 `item` 的物件）, `kelvin`                                                                                                                                                                               |
| `ie:arc_furnace`                              | Immersive Engineering | `output`, `input`, `slag`, `time`, `energy`, `additives`, `specialRecipeType?`                                                                                                                                       |
| `ie:blast_fuel`                               | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                                                   |
| `ie:blast_furnace`                            | Immersive Engineering | `output`, `input`, `time`, `slag`                                                                                                                                                                                    |
| `ie:blueprint`                                | Immersive Engineering | `category`, `output`, `inputs`                                                                                                                                                                                       |
| `ie:bottling_machine`                         | Immersive Engineering | `output`, `input`, `fluid`                                                                                                                                                                                           |
| `ie:coke_oven`                                | Immersive Engineering | `output`, `input`, `time`, `creosote`                                                                                                                                                                                |
| `ie:crusher`                                  | Immersive Engineering | `output`, `input`, `energy`                                                                                                                                                                                          |
| `ie:excavator`                                | Immersive Engineering | `name`, `weight`, `failChance`, `ores`, `chances`, `whitelist?`, `blacklist?`                                                                                                                                        |
| `ie:fermenter`                                | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                                                       |
| `ie:metal_press`                              | Immersive Engineering | `output`, `input`, `mold`, `energy`, `inputSize?`                                                                                                                                                                    |
| `ie:mixer`                                    | Immersive Engineering | `fluidOutput`, `fluidInput`, `itemInputs`, `energy`                                                                                                                                                                  |
| `ie:refinery`                                 | Immersive Engineering | `output`, `input0`, `input1`, `energy`                                                                                                                                                                               |
| `ie:squeezer`                                 | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                                                       |
| `mekanism:chemical_infuser`                   | Mekanism              | `left`, `right`, `output`                                                                                                                                                                                            |
| `mekanism:combiner`                           | Mekanism              | `input`, `extra?`, `output`                                                                                                                                                                                          |
| `mekanism:gas_conversion`                     | Mekanism              | `item?`, `ore?`, `gas`, `amount`                                                                                                                                                                                     |
| `mekanism:crusher`                            | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:crystallizer`                       | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:dissolution`                        | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:enrichment`                         | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:injection`                          | Mekanism              | `input`, `gas`, `output`                                                                                                                                                                                             |
| `mekanism:metallurgic_infuser`                | Mekanism              | `infuse`, `amount`, `input`, `output`                                                                                                                                                                                |
| `mekanism:osmium_compressor`                  | Mekanism              | `input`, `gas?`, `output`                                                                                                                                                                                            |
| `mekanism:oxidizer`                           | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:prc`                                | Mekanism              | `solid`, `fluid`, `gas`, `outSolid`, `outGas`, `energy`, `ticks`                                                                                                                                                     |
| `mekanism:purification`                       | Mekanism              | `input`, `gas?`, `output`                                                                                                                                                                                            |
| `mekanism:sawmill`                            | Mekanism              | `input`, `primary`, `secondary?`, `chance?`                                                                                                                                                                          |
| `mekanism:separator`                          | Mekanism              | `fluid`, `energy`, `left`, `right`                                                                                                                                                                                   |
| `mekanism:smelter`                            | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:solar_neutron`                      | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:thermal_evaporation`                | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:washer`                             | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `actuallyadditions:atomic_reconstructor`      | Actually Additions    | `input`, `output`, `energyUse`                                                                                                                                                                                       |
| `actuallyadditions:ball_of_fur`               | Actually Additions    | `output`, `chance`                                                                                                                                                                                                   |
| `actuallyadditions:compost`                   | Actually Additions    | `input`, `inputDisplay`, `output`, `outputDisplay`                                                                                                                                                                   |
| `actuallyadditions:crusher`                   | Actually Additions    | `input`, `outputOne`, `outputTwo`, `outputTwoChance`                                                                                                                                                                 |
| `actuallyadditions:empowerer`                 | Actually Additions    | `input`, `output`, `modifier1`, `modifier2`, `modifier3`, `modifier4`, `energyPerStand`, `time`, `particleColor?`                                                                                                    |
| `actuallyadditions:nether_lens`               | Actually Additions    | `output`, `weight`                                                                                                                                                                                                   |
| `actuallyadditions:oil_generator`             | Actually Additions    | `fluidName`, `genAmount`, `genTime`                                                                                                                                                                                  |
| `actuallyadditions:stone_lens`                | Actually Additions    | `output`, `weight`                                                                                                                                                                                                   |
| `actuallyadditions:treasure_chest`            | Actually Additions    | `output`, `chance`, `minAmount`, `maxAmount`                                                                                                                                                                         |
| `immersivepetroleum:distillation`             | Immersive Petroleum   | `fluidOutputs`, `itemOutputs`, `input`, `energy`, `time`, `chances`                                                                                                                                                  |
| `immersivepetroleum:lubricant`                | Immersive Petroleum   | `lubricant`, `amount`                                                                                                                                                                                                |
| `immersivepetroleum:motorboat_fuel`           | Immersive Petroleum   | `fuel`, `mbPerTick`                                                                                                                                                                                                  |
| `immersivepetroleum:portable_generator_fuel`  | Immersive Petroleum   | `fuel`, `fluxPerTick`, `mbPerTick`                                                                                                                                                                                   |
| `immersivepetroleum:reservoir`                | Immersive Petroleum   | `name`, `fluid`, `minSize`, `maxSize`, `replenishRate`, `weight`, `dimensionWhitelist?`, `dimensionBlacklist?`, `biomeWhitelist?`, `biomeBlacklist?`                                                                 |
| `immersivetech:boiler_liquid`                 | Immersive Technology  | `fluidInput`, `time`, `heatPerTick`, `targetHeat`                                                                                                                                                                    |
| `immersivetech:boiler_solid`                  | Immersive Technology  | `itemInput`, `heatPerTick`, `targetHeat`                                                                                                                                                                             |
| `immersivetech:boiler_tank`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredHeat`                                                                                                                                                                  |
| `immersivetech:cooling_tower`                 | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `fluidInput0`, `fluidInput1`, `time`                                                                                                                                 |
| `immersivetech:distiller`                     | Immersive Technology  | `fluidOutput`, `fluidInput`, `itemOutput`, `energy`, `time`, `chance`                                                                                                                                                |
| `immersivetech:electrolytic_crucible_battery` | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `itemOutput`, `fluidInput0`, `energy`, `time`                                                                                                                        |
| `immersivetech:gas_turbine`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `immersivetech:heat_exchanger`                | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidInput0`, `fluidInput1`, `energy`, `time`                                                                                                                                       |
| `immersivetech:high_pressure_steam_turbine`   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `immersivetech:melting_crucible`              | Immersive Technology  | `fluidOutput`, `itemInput`, `time`, `requiredTemp?`                                                                                                                                                                  |
| `immersivetech:pressurized_fluid`             | Immersive Technology  | `fluid`                                                                                                                                                                                                              |
| `immersivetech:radiator`                      | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`                                                                                                                                                                                  |
| `immersivetech:solar_tower`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredTemp?`                                                                                                                                                                 |
| `immersivetech:steam_turbine`                 | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `tconstruct:alloy`                            | Tinkers' Construct    | `result`, `inputs`                                                                                                                                                                                                   |
| `tconstruct:casting_basin`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                                                     |
| `tconstruct:casting_table`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                                                     |
| `tconstruct:drying`                           | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                                            |
| `tconstruct:drying_ore`                       | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                                            |
| `tconstruct:entity_melting`                   | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                                                    |
| `tconstruct:entity_melting_key`               | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                                                    |
| `tconstruct:melting`                          | Tinkers' Construct    | `input`, `fluid`, `amount`, `temperature?`                                                                                                                                                                           |
| `tconstruct:melting_ore`                      | Tinkers' Construct    | `input`, `fluid`, `amount`, `temperature?`                                                                                                                                                                           |
| `tconstruct:smeltery_fuel`                    | Tinkers' Construct    | `fluid`, `duration`                                                                                                                                                                                                  |
| `industrialforegoing:bioreactor`              | Industrial Foregoing  | `input`, `nbt?`                                                                                                                                                                                                      |
| `industrialforegoing:extractor`               | Industrial Foregoing  | `input`, `output`, `breakChance?`                                                                                                                                                                                    |
| `industrialforegoing:fluid_dictionary`        | Industrial Foregoing  | `input`, `output`, `ratio`                                                                                                                                                                                           |
| `industrialforegoing:ore_fermenter`           | Industrial Foregoing  | `input`, `output`                                                                                                                                                                                                    |
| `industrialforegoing:ore_sieve`               | Industrial Foregoing  | `input`, `output`, `sieveItem`                                                                                                                                                                                       |
| `industrialforegoing:ore_washer`              | Industrial Foregoing  | `ore`, `input`, `output`                                                                                                                                                                                             |
| `industrialforegoing:protein_reactor`         | Industrial Foregoing  | `input`, `nbt?`                                                                                                                                                                                                      |
| `industrialforegoing:sludge_refiner`          | Industrial Foregoing  | `output`, `weight`                                                                                                                                                                                                   |
| `industrialforegoing:straw`                   | Industrial Foregoing  | `fluid`, `name`, `potion`, `duration`, `amplifier`                                                                                                                                                                   |
| `industrialforegoing:laser_drill`             | Industrial Foregoing  | `output`, `lens`, `weight`, `minY`, `maxY`, `whitelist?`, `blacklist?`                                                                                                                                               |
| `chisel:carving`                              | Chisel                | `group`, `output?`, `order?`, `sound?`                                                                                                                                                                               |
| `draconicevolution:fusion`                    | Draconic Evolution    | `output`, `catalyst`, `ingredients`, `energy`, `tier?`                                                                                                                                                               |
| `draconicevolution:energy_core`               | Draconic Evolution    | `tier`, `inner?`, `outer?`                                                                                                                                                                                           |
| `appliedenergistics2:charger`                 | Applied Energistics 2 | `item`, `rate`                                                                                                                                                                                                       |
| `appliedenergistics2:grinder`                 | Applied Energistics 2 | `input`, `output`, `turns?`, `optional?`, `optional_chance?`, `second_optional?`, `second_chance?`                                                                                                                   |
| `appliedenergistics2:inscriber`               | Applied Energistics 2 | `type`, `input`, `output`, `top?`, `bottom?`                                                                                                                                                                         |
| `forestry:bee_mutation`                       | Forestry              | `output`, `first`, `second`, `chance`, `secret?`, `temperature?`, `maxTemperature?`, `humidity?`, `maxHumidity?`, `time?`                                                                                            |
| `forestry:bee_product`                        | Forestry              | `species`, `output`, `chance`                                                                                                                                                                                        |
| `forestry:bee_specialty`                      | Forestry              | `species`, `output`, `chance`                                                                                                                                                                                        |
| `appliedenergistics2:attunement`              | Applied Energistics 2 | `item` or `mod` or `capability`, `tunnel`                                                                                                                                                                            |
| `appliedenergistics2:cannon`                  | Applied Energistics 2 | `item`, `weight`                                                                                                                                                                                                     |
| `appliedenergistics2:spatial`                 | Applied Energistics 2 | `class`                                                                                                                                                                                                              |
| `forestry:bronze_engine_fuel`                 | Forestry              | `fluid`, `powerPerCycle`, `burnDuration`, `dissipationMultiplier`                                                                                                                                                    |
| `forestry:carpenter`                          | Forestry              | `packagingTime`, `liquid?`, `box`, `product`, `materials`                                                                                                                                                            |
| `forestry:centrifuge`                         | Forestry              | `timePerItem`, `resource`, `products`                                                                                                                                                                                |
| `forestry:charcoal_wall`                      | Forestry              | `block`, `amount`                                                                                                                                                                                                    |
| `forestry:charcoal_wall_state`                | Forestry              | `state`, `amount`                                                                                                                                                                                                    |
| `forestry:copper_engine_fuel`                 | Forestry              | `fuel`, `powerPerCycle`, `burnDuration`                                                                                                                                                                              |
| `forestry:fabricator`                         | Forestry              | `plan`, `molten`, `result`, `pattern`                                                                                                                                                                                |
| `forestry:fabricator_smelting`                | Forestry              | `resource`, `molten`, `meltingPoint`                                                                                                                                                                                 |
| `forestry:fermenter`                          | Forestry              | `resource`, `fermentationValue`, `modifier`, `output`, `liquid?`                                                                                                                                                     |
| `forestry:fermenter_fuel`                     | Forestry              | `item`, `fermentPerCycle`, `burnDuration`                                                                                                                                                                            |
| `forestry:generator_fuel`                     | Forestry              | `fuel`, `eu`, `rate`                                                                                                                                                                                                 |
| `forestry:hygroregulator`                     | Forestry              | `resource`, `transferTime`, `tempChange`, `humidChange`                                                                                                                                                              |
| `forestry:moistener`                          | Forestry              | `resource`, `product`, `timePerItem`                                                                                                                                                                                 |
| `forestry:moistener_resource`                 | Forestry              | `item`, `product`, `stage`, `moistenerValue`                                                                                                                                                                         |
| `forestry:rain_substrate`                     | Forestry              | `item`, `duration?`, `speed`                                                                                                                                                                                         |
| `forestry:squeezer`                           | Forestry              | `timePerItem`, `resources`, `liquid`, `remnants?`, `chance?`                                                                                                                                                         |
| `forestry:squeezer_container`                 | Forestry              | `container`, `time`, `remnants`, `chance`                                                                                                                                                                            |
| `forestry:still`                              | Forestry              | `timePerUnit`, `input`, `output`                                                                                                                                                                                     |
| `ic2:macerator`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:extractor`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:compressor`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:centrifuge`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:block_cutter`                            | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:blast_furnace`                           | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_extruding`                  | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_cutting`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_rolling`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:ore_washing`                             | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:canner_bottle`                           | IndustrialCraft 2     | `container`, `fill`, `output`                                                                                                                                                                                        |
| `ic2:canner_enrich`                           | IndustrialCraft 2     | `fluid`, `additive`, `output`                                                                                                                                                                                        |
| `ic2:fermenter`                               | IndustrialCraft 2     | `input`, `inputAmount`, `heat`, `output`, `outputAmount`                                                                                                                                                             |
| `ic2:electrolyzer`                            | IndustrialCraft 2     | `input`, `inputAmount`, `euPerTick`, `ticksNeeded`, `outputs`                                                                                                                                                        |
| `ic2:semi_fluid_generator`                    | IndustrialCraft 2     | `fluidName`, `energyPerMb`, `energyPerTick`                                                                                                                                                                          |
| `ic2:fluid_heat_generator`                    | IndustrialCraft 2     | `fluidName`, `amount`, `heat`                                                                                                                                                                                        |
| `ic2:liquid_heatup`                           | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                                                |
| `ic2:liquid_cooldown`                         | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                                                |
| `ic2:matter_amplifier`                        | IndustrialCraft 2     | `input`, `amplification`, `metadata`, `replace`                                                                                                                                                                      |
| `ic2:recycler_blacklist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                                              |
| `ic2:recycler_whitelist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                                              |
| `ic2:scrapbox_drops`                          | IndustrialCraft 2     | `drop`, `weight`                                                                                                                                                                                                     |
| `ic2classic:macerator`                        | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:compressor`                       | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:extractor`                        | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:sawmill`                          | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:massfab_amplifier`                | IC2 Classic           | `input`, `amplification`, `id`                                                                                                                                                                                       |
| `ic2classic:recycler`                         | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                                              |
| `ic2classic:electrolyzer_charge`              | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:electrolyzer_both`                | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:electrolyzer_discharge`           | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:fluid_generator`                  | IC2 Classic           | `fluid`, `burnTicks`, `euPerTick`                                                                                                                                                                                    |
| `ic2classic:rare_earth`                       | IC2 Classic           | `value`, `items`                                                                                                                                                                                                     |
| `ic2classic:scrapbox`                         | IC2 Classic           | `drop`, `chance`                                                                                                                                                                                                     |
| `ic2classic:canner`                           | IC2 Classic           | `container`, `input`, `output`, `amount?`                                                                                                                                                                            |
| `ic2classic:canner_effect`                    | IC2 Classic           | `item`, `effect`                                                                                                                                                                                                     |
| `ic2classic:canner_fuel`                      | IC2 Classic           | `item`, `amount`, `multiplier?`                                                                                                                                                                                      |
| `extrautils2:furnace`                         | Extra Utilities 2     | `input`, `output`, `energy?`, `time?`                                                                                                                                                                                |
| `extrautils2:crusher`                         | Extra Utilities 2     | `input`, `output`, `secondary?`, `chance?`, `energy?`, `time?`                                                                                                                                                       |
| `extrautils2:enchanter`                       | Extra Utilities 2     | `input`, `output`, `lapis`, `energy`, `gem`, `time?`                                                                                                                                                                 |
| `extrautils2:resonator`                       | Extra Utilities 2     | `input`, `output`, `energy`, `ownerTag`, `requirementText?`, `rainbow?`                                                                                                                                              |
| `extrautils2:generator_tnt`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_pink`                  | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_netherstar`            | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_ender`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_dragon`                | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_ice`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_death`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_lava`                  | Extra Utilities 2     | `energy`, `rate`, `fluid`, `amount`                                                                                                                                                                                  |
| `extrautils2:generator_redstone`              | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `fluid`, `amount`                                                                                                                                                                 |
| `extrautils2:generator_slime`                 | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `item2`                                                                                                                                                                           |
| `extrautils2:grid_power`                      | Extra Utilities 2     | `generator`, `multiplier`, `scaling`, `basePower`                                                                                                                                                                    |
| `botania:apothecary`                          | Botania               | `output`, `inputs`                                                                                                                                                                                                   |
| `botania:brew`                                | Botania               | `brew`（內含 `incense?` 與 `bloodPendant?`）                                                                                                                                                                         |
| `botania:brew_recipe`                         | Botania               | `brew`, `inputs`                                                                                                                                                                                                     |
| `botania:elven_trade`                         | Botania               | `outputs`, `inputs`                                                                                                                                                                                                  |
| `botania:flower_menu`                         | Botania               | `key`                                                                                                                                                                                                                |
| `botania:flowers`                             | Botania               | `key`, `class`, `mod?`, `mini?`                                                                                                                                                                                      |
| `botania:knowledge`                           | Botania               | `id`, `color`, `autoUnlock`                                                                                                                                                                                          |
| `botania:lexicon_category`                    | Botania               | `name`, `icon`, `priority`                                                                                                                                                                                           |
| `botania:lexicon_entry`                       | Botania               | `name`, `category`, `icon?`, `priority?`, `knowledge?`                                                                                                                                                               |
| `botania:lexicon_page`                        | Botania               | `entry`, `type`, `name`, `index?`, `resource?`, `recipe?`, `output?`, `brew?`, `bottom?`                                                                                                                             |
| `botania:lexicon_mapping`                     | Botania               | `stack`, `entry`, `page`                                                                                                                                                                                             |
| `botania:magnet_block`                        | Botania               | `block`, `meta`                                                                                                                                                                                                      |
| `botania:magnet_item`                         | Botania               | `item`                                                                                                                                                                                                               |
| `botania:mana_alchemy`                        | Botania               | `output`, `input`, `mana`                                                                                                                                                                                            |
| `botania:mana_conjuration`                    | Botania               | `output`, `input`, `mana`                                                                                                                                                                                            |
| `botania:mana_infusion`                       | Botania               | `output`, `input`, `mana`, `catalyst?`                                                                                                                                                                               |
| `botania:orechid`                             | Botania               | `ore`, `weight`                                                                                                                                                                                                      |
| `botania:orechid_ignem`                       | Botania               | `ore`, `weight`                                                                                                                                                                                                      |
| `botania:pure_daisy`                          | Botania               | `input`, `output`, `time?`                                                                                                                                                                                           |
| `botania:rune_altar`                          | Botania               | `output`, `mana`, `inputs`                                                                                                                                                                                           |
| `botaniatweaks:agglomeration_multiblock`      | Botania Tweaks        | `inputs`, `output`, `mana?`, `colorStart?`, `colorEnd?`, `center?`, `edge?`, `corner?`, `all?`, `checker?`, `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?`, `allReplacement?`, `checkerReplacement?` |
| `botaniatweaks:agglomeration_page`            | Botania Tweaks        | `entry`、`name`、`index?`，以及 `agglomeration_multiblock` 的鍵                                                                                                                                                      |
| `astralsorcery:altar`                         | Astral Sorcery        | `tier`, `id`, `output`, `rows`, `key`, `starlight?`, `constellation?`, `outer?`, `attunement_slots`, `constellation_slots`, `trait_slots`                                                                            |
| `astralsorcery:chalice_interaction`           | Astral Sorcery        | `probability`, `fluid1`, `fluid2`, `action`                                                                                                                                                                          |
| `astralsorcery:fountain`                      | Astral Sorcery        | `fluid`, `rarity`, `guaranteedAmount`, `additionalRandomAmount`                                                                                                                                                      |
| `astralsorcery:grindstone`                    | Astral Sorcery        | `recipe` (`input?`, `inputOre?`, `output`, `chance`, `doubleChance`)                                                                                                                                                 |
| `astralsorcery:infusion`                      | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                                                 |
| `astralsorcery:infusion_low`                  | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                                                 |
| `astralsorcery:light_transmutation`           | Astral Sorcery        | `transmutation`, `constellation?`                                                                                                                                                                                    |
| `astralsorcery:lightwell`                     | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`, `color`                                                                                                                                            |
| `astralsorcery:constellation_map_effect`      | Astral Sorcery        | `constellation`, `enchantments`, `potions`                                                                                                                                                                           |
| `astralsorcery:aevitas_ore_perk`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:mineralis_ritual`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:treasure_shrine`               | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:perk_void_trash_replacement`   | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:research`                      | Astral Sorcery        | `op?`, `name`, `tab`, `x`, `z`, `icon?`, `texture?`, `pages`, `connections?`, `from`, `to`                                                                                                                           |
| `astralsorcery:constellation`                 | Astral Sorcery        | `type`, `name`, `color?`, `stars?`, `connections`, `phases?`, `signature?`, `constellation`                                                                                                                          |
| `astralsorcery:perk_tree`                     | Astral Sorcery        | `op`, `perk`, `x`, `y`, `to`, `connect`, `modifiers`, `multiplier`, `cap?`, `xp?`                                                                                                                                    |
| `astralsorcery:stage_level_cap`               | Astral Sorcery        | `stage`, `levelCap`                                                                                                                                                                                                  |
| `astralsorcery:stage_constellation`           | Astral Sorcery        | `stage`, `constellation`                                                                                                                                                                                             |
| `armorplus:workbench`                         | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:high_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:ulti_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:champion_bench`                    | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:lava_infuser`                      | ArmorPlus             | `input`, `output`, `xp?`                                                                                                                                                                                             |
| `avaritia:extreme_crafting`                   | Avaritia              | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `avaritia:compressor`                         | Avaritia              | `name`, `output`, `cost`, `absolute?`, `ingredients`                                                                                                                                                                 |
| `extendedcrafting:table`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `tier?`                                                                                                                                                      |
| `extendedcrafting:ender`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `time?`                                                                                                                                                      |
| `extendedcrafting:compression`                | Extended Crafting     | `output`, `input`, `inputCount`, `catalyst`, `consumeCatalyst?`, `powerCost`, `powerRate?`                                                                                                                           |
| `extendedcrafting:combination`                | Extended Crafting     | `output`, `cost`, `perTick?`, `input`, `pedestals`                                                                                                                                                                   |
| `betterwithmods:anvil`                        | Better With Mods      | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `pyrotech:campfire`                           | Pyrotech              | `name`, `output`, `input`, `ticks`                                                                                                                                                                                   |
| `pyrotech:anvil`                              | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tier`, `inherit?`                                                                                                                                                        |
| `pyrotech:barrel`                             | Pyrotech              | `name`, `output`, `inputs`, `fluid`, `time`                                                                                                                                                                          |
| `pyrotech:chopping_block`                     | Pyrotech              | `name`, `output`, `input`, `chops?`, `quantities?`, `inherit?`                                                                                                                                                       |
| `pyrotech:compacting_bin`                     | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses?`, `inherit?`                                                                                                                                                         |
| `pyrotech:compost_bin`                        | Pyrotech              | `name`, `output`, `input`, `value?`                                                                                                                                                                                  |
| `pyrotech:crude_drying_rack`                  | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:drying_rack`                        | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:pit_kiln`                           | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                                                       |
| `pyrotech:soaking_pot`                        | Pyrotech              | `name`, `output`, `input`, `fluid`, `campfire`, `time`                                                                                                                                                               |
| `pyrotech:tanning_rack`                       | Pyrotech              | `name`, `output`, `input`, `rainFailureItem?`, `time`                                                                                                                                                                |
| `pyrotech:stone_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                                                       |
| `pyrotech:brick_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`                                                                                                                                                   |
| `pyrotech:stone_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`, `inherit?`                                                                                                                                                                       |
| `pyrotech:brick_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`                                                                                                                                                                                   |
| `pyrotech:stone_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:brick_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`                                                                                                                                                                                    |
| `pyrotech:stone_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`, `inherit?`                                                                                                                                                  |
| `pyrotech:brick_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`                                                                                                                                                              |
| `pyrotech:worktable`                          | Pyrotech              | `name`, `recipe`, `tool?`, `toolDamage?`, `stages?`                                                                                                                                                                  |
| `pyrotech:worktable_blacklist`                | Pyrotech              | `recipe`                                                                                                                                                                                                             |
| `pyrotech:worktable_whitelist`                | Pyrotech              | `recipe`                                                                                                                                                                                                             |
| `pyrotech:pit_burn`                           | Pyrotech              | `name`, `output`, `inputMatcher`, `burnStages`, `totalBurnTimeTicks`, `fluidProduced?`, `failureChance`, `failureItems`, `requiresRefractoryBlocks`, `fluidLevelAffectsFailureChance`                                |
| `pyrotech:bloomery`                           | Pyrotech              | `name`, `output`, `input`, `burnTimeTicks?`, `experience?`, `failureChance?`, `bloomYieldMin?`, `bloomYieldMax?`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers`, `langKey?`, `bloom?`, `inherit?`            |
| `pyrotech:wither_forge`                       | Pyrotech              | 與 `pyrotech:bloomery` 相同的鍵                                                                                                                                                                                      |
| `pyrotech:bloomery_anvil`                     | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                                                   |
| `pyrotech:wither_forge_anvil`                 | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                                                   |
| `pyrotech:mechanical_compacting_bin`          | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses`                                                                                                                                                                      |
| `pyrotech:stages`                             | Pyrotech              | `target`，裝置名稱；`stages`，階段名稱或 `and`、`or`、`not` 組成的樹                                                                                                                                                 |
| `pyrotech:lists`                              | Pyrotech              | `target`，八種清單名稱之一；`item`                                                                                                                                                                                   |
| `pyrotech:biome_speed`                        | Pyrotech              | `target`，`drying_rack` 或 `crude_drying_rack`；`biome`；`speed`                                                                                                                                                     |
| `pyrotech:fuel_modifier`                      | Pyrotech              | `target`，`bloomery` 或 `wither_forge`；`fuel`；`value`                                                                                                                                                              |
| `advancedmortars:mortar`                      | Advanced Mortars      | `types`, `output`, `duration`, `secondaryOutput?`, `secondaryChance?`, `inputs`                                                                                                                                      |
| `advancedrocketry:arc_furnace`                | Advanced Rocketry     | `inputs?`, `fluidInputs?`, `outputs?`, `fluidOutputs?`, `time`, `power`, `outputSize?`                                                                                                                               |
| `advancedrocketry:centrifuge`                 | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:chemical_reactor`           | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:crystallizer`               | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:cutting_machine`            | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:electrolyser`               | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:laser_etcher`               | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:lathe`                      | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:plate_press`                | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:precision_assembler`        | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `advancedrocketry:rolling_machine`            | Advanced Rocketry     | 與 `advancedrocketry:arc_furnace` 相同的鍵                                                                                                                                                                           |
| `aether:accessory`                            | The Aether            | `item`, `type`                                                                                                                                                                                                       |
| `aether:enchanter`                            | The Aether            | `input`, `output`, `time`                                                                                                                                                                                            |
| `aether:enchanter_fuel`                       | The Aether            | `fuel`, `time`                                                                                                                                                                                                       |
| `aether:freezer`                              | The Aether            | `input`, `output`, `time`                                                                                                                                                                                            |
| `aether:freezer_fuel`                         | The Aether            | `fuel`, `time`                                                                                                                                                                                                       |
| `alchemistry:atomizer`                        | Alchemistry           | `reversible?`, `input`, `output`                                                                                                                                                                                     |
| `alchemistry:combiner`                        | Alchemistry           | `output`, `inputs`, `gamestage?`                                                                                                                                                                                     |
| `alchemistry:dissolver`                       | Alchemistry           | `input`, `reversible?`, `outputs`                                                                                                                                                                                    |
| `alchemistry:electrolyzer`                    | Alchemistry           | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?`                                                                                                                                                       |
| `alchemistry:evaporator`                      | Alchemistry           | `input`, `output`                                                                                                                                                                                                    |
| `alchemistry:liquifier`                       | Alchemistry           | `input`, `output`                                                                                                                                                                                                    |
| `arcanearchives:gem_cutting_table`            | Arcane Archives       | `recipe`，含有 `name`、`result` 與 `ingredients` 的物件，`ingredients` 為含有 `stack` 的物件清單，`stack` 可以是物品或 `#ore` 名稱，後接可選的 `* amount`（數量）                                                    |
| `arcaneworld:ritual_arena`                    | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_command`                  | Arcane World          | `name`, `key`, `commands`, `ingredients`；只能新增                                                                                                                                                                   |
| `arcaneworld:ritual_create_item`              | Arcane World          | `name`, `key`, `result`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_dragon_breath`            | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                                                         |
| `arcaneworld:ritual_dungeon`                  | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                                                         |
| `arcaneworld:ritual_summon`                   | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_time`                     | Arcane World          | `name`, `key`, `time`, `ingredients`                                                                                                                                                                                 |
| `arcaneworld:ritual_weather`                  | Arcane World          | `name`, `key`, `weather`, `ingredients`                                                                                                                                                                              |
| `atum:kiln`                                   | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                                              |
| `atum:kiln_ore`                               | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                                              |
| `atum:quern`                                  | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:quern_ore`                              | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:spinning_wheel`                         | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:spinning_wheel_ore`                     | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `betterwithaddons:drying_box`                 | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:fire_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `betterwithaddons:infuser`                    | Better With Addons    | `recipe`, `spirits`                                                                                                                                                                                                  |
| `betterwithaddons:lure_tree`                  | Better With Addons    | `stack`, `amount`                                                                                                                                                                                                    |
| `betterwithaddons:packing`                    | Better With Addons    | `output`, `jeiOutput?`, `input`；需要 Better With Mods 的 CondensedOutputs 模組                                                                                                                                      |
| `betterwithaddons:rotting`                    | Better With Addons    | `match`, `time`, `baseName`, `rotted`                                                                                                                                                                                |
| `betterwithaddons:sand_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `betterwithaddons:soaking_box`                | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:spindle`                    | Better With Addons    | `outputs`, `input`, `consumesSpindle`；需要 Better With Mods 的 CondensedOutputs 模組                                                                                                                                |
| `betterwithaddons:tatara`                     | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:transmutation`              | Better With Addons    | `input`, `spirits`, `output`                                                                                                                                                                                         |
| `betterwithaddons:water_net`                  | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `thebetweenlands:animator`                    | The Betweenlands      | `input`, `fuel`, `life`, `result`                                                                                                                                                                                    |
| `thebetweenlands:compost`                     | The Betweenlands      | `amount`, `time`, `input`                                                                                                                                                                                            |
| `thebetweenlands:crab_pot_bubbler`            | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:crab_pot_silt`               | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:druid_altar`                 | The Betweenlands      | `input1`, `input2`, `input3`, `input4`, `output`                                                                                                                                                                     |
| `thebetweenlands:pestle_mortar`               | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:purifier`                    | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:smoking_rack`                | The Betweenlands      | `output`, `time`, `input`                                                                                                                                                                                            |
| `thebetweenlands:steeping_pot`                | The Betweenlands      | `output`, `fluid`, `input`                                                                                                                                                                                           |
| `quarryplus:workbench`                        | Quarry Plus           | `name`, `output`, `energy`, `inputs`                                                                                                                                                                                 |
| `astralsorcery:light_transmutation_block`     | Astral Sorcery        | `input`, `output`, `inputDisplay`, `outputDisplay?`, `cost`, `constellation?`                                                                                                                                        |
| `astralsorcery:lightwell_nocolor`             | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`                                                                                                                                                     |
| `betterwithaddons:lure_tree_blacklist`        | Better With Addons    | `entity`                                                                                                                                                                                                             |
| `betterwithmods:cauldron`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                                               |
| `betterwithmods:crucible`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                                               |
| `betterwithmods:heat`                         | Better With Mods      | `input`, `heat`                                                                                                                                                                                                      |
| `betterwithmods:hopper`                       | Better With Mods      | `name`, `input`, `output?`, `inWorldItemOutput?`                                                                                                                                                                     |
| `betterwithmods:hopper_filters`               | Better With Mods      | `name`, `filter`, `filtered?`                                                                                                                                                                                        |
| `betterwithmods:kiln`                         | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`                                                                                                                                                                            |
| `betterwithmods:mill`                         | Better With Mods      | `input`, `output`, `sound?`, `ticks?`, `priority?`                                                                                                                                                                   |
| `betterwithmods:saw`                          | Better With Mods      | `input`, `output`                                                                                                                                                                                                    |
| `betterwithmods:turntable`                    | Better With Mods      | `input`, `output?`, `outputBlock?`, `rotations?`                                                                                                                                                                     |
| `bloodmagic:alchemy_array_catalyst`           | Blood Magic           | 無（僅可移除）                                                                                                                                                                                                       |
| `bloodmagic:tranquility_block`                | Blood Magic           | `block`, `tranquility`                                                                                                                                                                                               |
| `enderio:sagmill_grinding`                    | Ender IO              | `input`, `duration`, `chance?`, `power?`, `grinding?`                                                                                                                                                                |
| `forestry:fermenter_ore`                      | Forestry              | `resource`, `fermentationValue?`, `modifier?`, `output`, `liquid?`                                                                                                                                                   |
| `ic2classic:canner_repair`                    | IC2 Classic           | `item`, `meta?`, `input`, `amount?`, `effect`                                                                                                                                                                        |
| `inspirations:anvil_breaking`                 | Inspirations          | 不可新增                                                                                                                                                                                                             |
| `inspirations:anvil_smashing`                 | Inspirations          | `input`, `output`                                                                                                                                                                                                    |
| `inspirations:anvil_smashing_blocks`          | Inspirations          | `input`, `output`                                                                                                                                                                                                    |
| `inspirations:cauldron_brewing`               | Inspirations          | `inputPotion`, `input`, `outputPotion`                                                                                                                                                                               |
| `inspirations:cauldron_dye`                   | Inspirations          | `input`, `dye`, `output`, `levels`                                                                                                                                                                                   |
| `inspirations:cauldron_fill`                  | Inspirations          | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound`                                                                                                                                                       |
| `inspirations:cauldron_mix`                   | Inspirations          | `fluidInput`, `secondFluidInput`, `output`                                                                                                                                                                           |
| `inspirations:cauldron_potion`                | Inspirations          | `input`, `inputPotion`, `output`, `levels`, `boiling?`                                                                                                                                                               |
| `inspirations:cauldron_standard`              | Inspirations          | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound`                                                                                                                                                       |
| `inspirations:cauldron_transform`             | Inspirations          | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`                                                                                                                                                           |
| `integrateddynamics:drying_basin`             | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                                                 |
| `integrateddynamics:mechanical_drying_basin`  | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                                                 |
| `integrateddynamics:mechanical_squeezer`      | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                                                                                                                                |
| `integrateddynamics:squeezer`                 | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`                                                                                                                                                                             |
| `lazyae2:aggregator`                          | LazyAE2               | `inputs`, `output`                                                                                                                                                                                                   |
| `lazyae2:centrifuge`                          | LazyAE2               | `input`, `output`                                                                                                                                                                                                    |
| `lazyae2:energizer`                           | LazyAE2               | `input`, `output`, `energy`                                                                                                                                                                                          |
| `lazyae2:etcher`                              | LazyAE2               | `input`, `top?`, `bottom?`, `output`                                                                                                                                                                                 |
| `lightningcraft:crusher`                      | LightningCraft        | `input`, `output`                                                                                                                                                                                                    |
| `lightningcraft:infusion`                     | LightningCraft        | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?`                                                                                                                                                               |
| `lightningcraft:transformation`               | LightningCraft        | `inputs`, `output`                                                                                                                                                                                                   |
| `magneticraft:crushing_table`                 | Magneticraft          | `input`, `output`                                                                                                                                                                                                    |
| `magneticraft:gasification_unit`              | Magneticraft          | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`                                                                                                                                                    |
| `magneticraft:grinder`                        | Magneticraft          | `input`, `output`, `secondary?`, `chance?`, `ticks`                                                                                                                                                                  |
| `magneticraft:hydraulic_press`                | Magneticraft          | `input`, `output`, `ticks`, `mode?`                                                                                                                                                                                  |
| `magneticraft:oil_heater`                     | Magneticraft          | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                                                                                                                                                           |
| `magneticraft:refinery`                       | Magneticraft          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration`                                                                                                                                            |
| `magneticraft:sieve`                          | Magneticraft          | `input`, `outputs`, `duration`                                                                                                                                                                                       |
| `magneticraft:sluice_box`                     | Magneticraft          | `input`, `outputs`                                                                                                                                                                                                   |
| `magneticraft:thermopile`                     | Magneticraft          | `state`, `temperature?`, `conductivity?`                                                                                                                                                                             |
| `mysticalagriculture:reprocessor`             | Mystical Agriculture  | `output`, `input`                                                                                                                                                                                                    |
| `naturesaura:altar`                           | Nature's Aura         | `name?`, `input`, `output`, `catalyst?`, `aura`, `time`                                                                                                                                                              |
| `naturesaura:offering`                        | Nature's Aura         | `name?`, `input`, `catalyst`, `output`                                                                                                                                                                               |
| `naturesaura:ritual`                          | Nature's Aura         | `name?`, `sapling`, `output`, `time`, `input`                                                                                                                                                                        |
| `naturesaura:spawning`                        | Nature's Aura         | `name?`, `entity`, `aura`, `time`, `input`                                                                                                                                                                           |
| `pneumaticcraft:amadron_periodic`             | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                                                 |
| `pneumaticcraft:amadron_static`               | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                                                 |
| `pneumaticcraft:assembly_drill`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:assembly_laser`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:explosion`                    | PneumaticCraft        | `input`, `output`, `loss_rate?`                                                                                                                                                                                      |
| `pneumaticcraft:heat_frame_cooling`           | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:liquid_fuel`                  | PneumaticCraft        | `fluid_input`, `pressure`                                                                                                                                                                                            |
| `pneumaticcraft:plastic_mixer`                | PneumaticCraft        | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?`                                                                                                        |
| `pneumaticcraft:pressure_chamber`             | PneumaticCraft        | `inputs`, `pressure`, `outputs`                                                                                                                                                                                      |
| `pneumaticcraft:refinery`                     | PneumaticCraft        | `temperature?`, `input`, `outputs`                                                                                                                                                                                   |
| `pneumaticcraft:thermopneumatic`              | PneumaticCraft        | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                                                                                                                        |
| `pneumaticcraft:xp_fluid`                     | PneumaticCraft        | `fluid_input`, `ratio`                                                                                                                                                                                               |
| `primaltech:clay_kiln`                        | Primal Tech           | `input`, `output`, `cookTime?`                                                                                                                                                                                       |
| `primaltech:stone_anvil`                      | Primal Tech           | `input`, `output`                                                                                                                                                                                                    |
| `primaltech:water_saw`                        | Primal Tech           | `input`, `output`, `choppingTime?`                                                                                                                                                                                   |
| `primaltech:wooden_basin`                     | Primal Tech           | `inputs`, `fluid`, `amount?`, `output`                                                                                                                                                                               |
| `prodigytech:atomic_reshaper`                 | ProdigyTech           | `input`, `outputs`, `weights?`, `time?`, `primordium`                                                                                                                                                                |
| `prodigytech:dampener`                        | ProdigyTech           | `input`, `power`                                                                                                                                                                                                     |
| `prodigytech:explosion_furnace`               | ProdigyTech           | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?`                                                                                                                                                         |
| `prodigytech:explosive`                       | ProdigyTech           | `input`, `power`                                                                                                                                                                                                     |
| `prodigytech:heat_sawmill`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                                                  |
| `prodigytech:magnetic_reassembler`            | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                                           |
| `prodigytech:ore_refinery`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                                                  |
| `prodigytech:primordialis_reactor`            | ProdigyTech           | `input`                                                                                                                                                                                                              |
| `prodigytech:rotary_grinder`                  | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                                           |
| `prodigytech:solderer`                        | ProdigyTech           | `pattern`, `input?`, `output`, `gold`, `time?`                                                                                                                                                                       |
| `prodigytech:zorra_bow`                       | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                                               |
| `prodigytech:zorra_sword`                     | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                                               |
| `projecte:entity_randomizer_mobs`             | ProjectE              | `entity`                                                                                                                                                                                                             |
| `projecte:entity_randomizer_peacefuls`        | ProjectE              | `entity`                                                                                                                                                                                                             |
| `projecte:world_transmutation`                | ProjectE              | `input`, `output`, `alt?`                                                                                                                                                                                            |
| `randomthings:anvil`                          | Random Things         | `first`, `second`, `output`, `cost`                                                                                                                                                                                  |
| `randomthings:imbuing`                        | Random Things         | `main`, `inputs`, `output`                                                                                                                                                                                           |
| `roots:animal_harvest`                        | Roots                 | `name?`, `entity`                                                                                                                                                                                                    |
| `roots:animal_harvest_fish`                   | Roots                 | `name?`, `output`, `weight`                                                                                                                                                                                          |
| `roots:bark_carving`                          | Roots                 | `name?`, `input`, `output`                                                                                                                                                                                           |
| `roots:chrysopoeia`                           | Roots                 | `name?`, `input`, `output`                                                                                                                                                                                           |
| `roots:fey_crafter`                           | Roots                 | `name?`, `output`, `xp?`, `inputs`                                                                                                                                                                                   |
| `roots:flower_generation`                     | Roots                 | `name?`, `flower`, `allowedSoils?`                                                                                                                                                                                   |
| `roots:life_essence`                          | Roots                 | `entity`                                                                                                                                                                                                             |
| `roots:modifiers`                             | Roots                 | `modifier?`, `spell?`, `disable_all?`                                                                                                                                                                                |
| `roots:mortar`                                | Roots                 | `name?`, `output`, `inputs`, `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?`, `generate?`                                                                                                                 |
| `roots:moss`                                  | Roots                 | `input`, `output`                                                                                                                                                                                                    |
| `roots:pacifist`                              | Roots                 | `name?`, `entity`                                                                                                                                                                                                    |
| `roots:pyre`                                  | Roots                 | `name?`, `output`, `xp?`, `inputs`, `burnTime?`                                                                                                                                                                      |
| `roots:rituals`                               | Roots                 | `ritual?`, `recipe?`, `disabled?`, `properties?`, `disable_all?`                                                                                                                                                     |
| `roots:runic_shear_block`                     | Roots                 | `name?`, `state`, `replacement`, `output`, `display?`                                                                                                                                                                |
| `roots:runic_shear_entity`                    | Roots                 | `name?`, `entity`, `output`, `cooldown?`                                                                                                                                                                             |
| `roots:spells`                                | Roots                 | `spell?`, `recipe?`, `disabled?`, `properties?`, `sound?`, `costs?`, `clear_costs?`, `disable_all?`                                                                                                                  |
| `roots:summon_creature`                       | Roots                 | `name?`, `entity`, `inputs`                                                                                                                                                                                          |
| `roots:transmutation`                         | Roots                 | `name?`, `start`, `state?`, `output?`, `condition?`                                                                                                                                                                  |
| `rustic:alchemy`                              | Rustic                | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?`                                                                                                                    |
| `rustic:brewing_barrel`                       | Rustic                | `output`, `input`                                                                                                                                                                                                    |
| `rustic:crushing_tub`                         | Rustic                | `input`, `fluid`, `amount`, `byproduct?`                                                                                                                                                                             |
| `rustic:evaporating_basin`                    | Rustic                | `fluid`, `amount`, `output`, `time?`                                                                                                                                                                                 |
| `silentgems:chaos_altar`                      | Silent's Gems         | `output`, `cost`, `catalyst?`, `input`                                                                                                                                                                               |
| `tcomplement:high_oven`                       | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                                                 |
| `tcomplement:high_oven_fuel`                  | Tinkers' Complement   | `input`, `time?`, `rate?`                                                                                                                                                                                            |
| `tcomplement:high_oven_heating`               | Tinkers' Complement   | `input`, `output`, `temperature?`, `time?`                                                                                                                                                                           |
| `tcomplement:high_oven_mixing`                | Tinkers' Complement   | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?`                                         |
| `tcomplement:melter`                          | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                                                 |
| `tcomplement:melter_blacklist`                | Tinkers' Complement   | `input`                                                                                                                                                                                                              |
| `techreborn:alloy_smelter`                    | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:assembling_machine`               | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:blast_furnace`                    | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                                                                                                                                |
| `techreborn:centrifuge`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:chemical_reactor`                 | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:compressor`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:distillation_tower`               | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                                   |
| `techreborn:extractor`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:fluid_replicator`                 | Tech Reborn           | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                                                                                                                        |
| `techreborn:fuel_diesel_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_gas_turbine`                 | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_plasma_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_semi_fluid_generator`        | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_thermal_generator`           | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fusion_reactor`                   | Tech Reborn           | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                                                                                                                            |
| `techreborn:grinder`                          | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:implosion_compressor`             | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                                               |
| `techreborn:industrial_electrolyzer`          | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                                   |
| `techreborn:industrial_grinder`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                     |
| `techreborn:industrial_sawmill`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                     |
| `techreborn:plate_bending_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:rolling_machine`                  | Tech Reborn           | `pattern?`, `key?`, `ingredients?`, `output`, `mirrored?`                                                                                                                                                            |
| `techreborn:scrapbox`                         | Tech Reborn           | `output`, `time?`, `perTick?`                                                                                                                                                                                        |
| `techreborn:solid_canning_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:vacuum_freezer`                   | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                                               |
| `techreborn:wire_mill`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `thaumcraft:arcane_shaped`                    | Thaumcraft            | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                                                      |
| `thaumcraft:arcane_shapeless`                 | Thaumcraft            | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                                                                            |
| `thaumcraft:aspect`                           | Thaumcraft            | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                                                                                                                               |
| `thaumcraft:crucible`                         | Thaumcraft            | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                                                                                                                                |
| `thaumcraft:dust_trigger_block`               | Thaumcraft            | `research`, `block`, `output`                                                                                                                                                                                        |
| `thaumcraft:dust_trigger_ore`                 | Thaumcraft            | `research`, `ore`, `output`                                                                                                                                                                                          |
| `thaumcraft:entity_aspects`                   | Thaumcraft            | `entity`, `strip?`, `aspects?`                                                                                                                                                                                       |
| `thaumcraft:infusion`                         | Thaumcraft            | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                                                                                                                                         |
| `thaumcraft:loot_bag_common`                  | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:loot_bag_rare`                    | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:loot_bag_uncommon`                | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:object_aspects`                   | Thaumcraft            | `object`, `strip?`, `aspects?`                                                                                                                                                                                       |
| `thaumcraft:research_category`                | Thaumcraft            | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                                                                                                                                 |
| `thaumcraft:scannable`                        | Thaumcraft            | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?`                                                                                                              |
| `thaumcraft:smelting_bonus`                   | Thaumcraft            | `input`, `output`, `chance?`                                                                                                                                                                                         |
| `thaumcraft:warp`                             | Thaumcraft            | `item`, `amount`                                                                                                                                                                                                     |
| `theaurorian:moonlight_forge`                 | The Aurorian          | `input1`, `input2`, `output`                                                                                                                                                                                         |
| `theaurorian:scrapper`                        | The Aurorian          | `input`, `output`                                                                                                                                                                                                    |
| `thebetweenlands:steeping_pot_accepted`       | The Betweenlands      | `stack`                                                                                                                                                                                                              |
| `thebetweenlands:steeping_pot_fluid`          | The Betweenlands      | `fluidOutput`, `meta?`, `fluid`, `input`                                                                                                                                                                             |
| `thermalexpansion:arcana`                     | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:bio_fuel`                   | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:brewer`                     | Thermal Expansion     | `energy?`, `input`, `inputFluid`, `outputFluid`                                                                                                                                                                      |
| `thermalexpansion:centrifuge`                 | Thermal Expansion     | `energy?`, `input`, `output`, `chance`, `fluid?`                                                                                                                                                                     |
| `thermalexpansion:centrifuge_mobs`            | Thermal Expansion     | `entity`, `xp?`, `energy?`, `output`, `chance`, `fluid?`, or `input`, `output`, `chance`, `energy?`, `fluid?`                                                                                                        |
| `thermalexpansion:charger`                    | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:compactor_all`              | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_coin`             | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_gear`             | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_plate`            | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:crucible`                   | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:enchanter`                  | Thermal Expansion     | `energy?`, `primaryInput`, `secondaryInput`, `output`, `experience?`, `type?`                                                                                                                                        |
| `thermalexpansion:factorizer`                 | Thermal Expansion     | `input`, `output`, `reverse?`                                                                                                                                                                                        |
| `thermalexpansion:factorizer_reverse`         | Thermal Expansion     | `input`, `output`, `reverse?`                                                                                                                                                                                        |
| `thermalexpansion:fertilizer`                 | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:flux`                       | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:food`                       | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:fossil_fuel`                | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:furnace`                    | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:furnace_pyrolysis`          | Thermal Expansion     | `energy?`, `input`, `output`, `creosote?`                                                                                                                                                                            |
| `thermalexpansion:insolator`                  | Thermal Expansion     | `energy?`, `primary`, `secondary`, `output`, `water?`, `byproduct?`, `chance?`, `type?`                                                                                                                              |
| `thermalexpansion:pulverizer`                 | Thermal Expansion     | `energy?`, `input`, `output`, `secondary?`, `chance?`                                                                                                                                                                |
| `thermalexpansion:reactant`                   | Thermal Expansion     | `reactant`, `fluid`, `energy?`                                                                                                                                                                                       |
| `thermalexpansion:reactant_elemental`         | Thermal Expansion     | `reactant`, `fluid`, `energy`                                                                                                                                                                                        |
| `thermalexpansion:reactant_fluid_elemental`   | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:refinery`                   | Thermal Expansion     | `energy?`, `input`, `output`, `item?`, `chance?`                                                                                                                                                                     |
| `thermalexpansion:refinery_potion`            | Thermal Expansion     | `energy?`, `input`, `output`, `item?`, `chance?`                                                                                                                                                                     |
| `thermalexpansion:sawmill`                    | Thermal Expansion     | `energy?`, `input`, `output`, `secondary?`, `chance?`                                                                                                                                                                |
| `thermalexpansion:smelter`                    | Thermal Expansion     | `energy?`, `primaryInput`, `secondaryInput`, `primaryOutput`, `secondaryOutput?`, `secondaryChance?`                                                                                                                 |
| `thermalexpansion:transposer_extract`         | Thermal Expansion     | `energy?`, `input`, `output?`, `fluid`, `chance?`, `reversible?`                                                                                                                                                     |
| `thermalexpansion:transposer_fill`            | Thermal Expansion     | `energy?`, `input`, `output?`, `fluid`, `chance?`, `reversible?`                                                                                                                                                     |
| `woot:anvil`                                  | Woot                  | `output`, `base`, `inputs`, `preserveBase?`                                                                                                                                                                          |
| `woot:drops`                                  | Woot                  | `name`, `tag?`, `output`, `chance`, `size`                                                                                                                                                                           |
| `woot:mob_config`                             | Woot                  | `name`, `tag?`, `value`, `key`                                                                                                                                                                                       |
| `woot:policy`                                 | Woot                  | `list`, `value`, `tag?`                                                                                                                                                                                              |
| `woot:spawning`                               | Woot                  | `name`, `tag?`, `items?`, `fluids?`                                                                                                                                                                                  |

bloomery 或 wither forge 的配方需要在 `pyrotech:bloomery_anvil` 或 `pyrotech:wither_forge_anvil` 中另有一筆具有相同 `name` 的項目，否則其 bloom 無法被鍛打。移除配方時要從兩個橋接都移除。設定 `inherit: true` 的 bloomery 項目，也會加入 wither forge 配方及其鐵砧配方；否則不會複製任何內容。`fluidProduced` 與 `langKey` 一律會寫出：流體或文字，或以 `null` 表示無（`langKey` 為 `null` 時，會從輸入取得鍵）。Worktable 橋接新增的配方不需要工具，`mirrored: false` 會讓有形配方不符合其鏡像。

`inherit` 欄位預設為 `false`，設定後會把配方加入後續的等級，與 CraftTweaker 的 `inherit` 相同。複製出的配方名稱為 `<namespace>:<source machine>/<name>`，因此乾燥架配方 `rdpl:x` 會在石窯變成 `rdpl:drying_rack/x`，在磚窯變成 `rdpl:stone_oven/drying_rack/x`。只有花崗岩鐵砧的配方會往下傳（傳給堅鐵與黑曜石），堅鐵的配方只傳給黑曜石。bloomery 配方也會取得其 wither forge 鐵砧配方，鍛打次數取自 Pyrotech 設定。切菜板配方會變成四個石鋸木廠配方，每個刀具等級一個，名稱為 `pyrotech:chopping_block/<name>_tier_0` 至 `_tier_3`，每個都複製到磚鋸木廠；兩個資源包若新增同路徑的切菜板配方會互相衝突。Pyrotech 模組關閉的等級會被略過。

`ic2:` 橋接只在實驗版 IndustrialCraft 2 下載入，`ic2classic:` 橋接只在 IndustrialCraft 2 Classic 下載入。兩者都使用模組 id `ic2`，而每個橋接指名的類別只有其中一個版本才有（見 [資源包選項](02-how-packs-work.md#資源包選項)）。`ic2:scrapbox_drops` 的廢料箱掉落物沒有 refresh：移除後，剩餘的掉落物保留其舊的機率上下限。`extrautils2:furnace` 內建的配方仿照原版冶煉，因此該橋接上的 `remove` 永遠不會比對到它們；請透過原版冶煉移除，橋接只用來新增僅限熔爐的配方。

### 未提供橋接的機器

*配方橋接*

以下機器沒有橋接，原因如下。

| 類別                                                                                                   | 沒有橋接的原因                                                         |
| ------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- |
| Immersive Engineering 電線與合成台配方                                                                 | 它們位於原版合成註冊表中，因此不需要橋接                               |
| Mekanism 環境氣體                                                                                      | 輸入是維度 id，因此沒有可指名的物品或氣體                              |
| IndustrialCraft 2 回收機配方                                                                           | 機器本身不持有配方，只有兩份有橋接的清單                               |
| IndustrialCraft 2 流體容器的清空與裝填                                                                 | IndustrialCraft 2 沒有儲存這些內容，由機器自行計算                     |
| IndustrialCraft 2 熔爐                                                                                 | 它讀取原版熔爐配方，因此不需要橋接                                     |
| IndustrialCraft 2 進階合成                                                                             | 它們是原版合成註冊表中的工作台配方                                     |
| IndustrialCraft 2 Classic 熔爐                                                                         | 它讀取原版熔爐配方，因此不需要橋接                                     |
| IndustrialCraft 2 Classic 進階合成                                                                     | 它們是原版合成註冊表中的工作台配方                                     |
| IndustrialCraft 2 Classic 罐裝機新效果                                                                 | 效果本身是程式碼，橋接只能把已存在的效果 id 指派給物品                 |
| IndustrialCraft 2 Classic 礦石與傳送器登錄表                                                           | 掃描值表與方塊實體類別清單，不是機器配方                               |
| Ender IO 附魔機的自訂書與青金石                                                                        | 該配方檢查固定的書與青金石，而 RDPL 沒有可供修改的編譯後 Ender IO 類別 |
| Extra Utilities 2 熔爐、生存與超頻發電機                                                               | 它們燃燒原版燃料時間，該時間由 Forge 燃料處理器變更                    |
| Extra Utilities 2 藥水、附魔與烹飪發電機                                                               | 各自依物品堆計算輸出，因此沒有可變更的清單                             |
| Ice and Fire 閃電鍛造爐                                                                                | Ice and Fire 1.12.2 沒有為它保留配方清單                               |
| Arcane World 自訂儀式                                                                                  | 儀式是程式碼，不是資料                                                 |
| Industrial Foregoing 稻草                                                                              | 每個稻草處理器都是程式碼                                               |
| Roots 修飾符成本                                                                                       | 成本是沒有扁平 JSON 形式的 CostType 物件                               |
| Botania Lexicon 知識類型名稱                                                                           | 名稱是客戶端語言鍵 `botania.knowledge.<id>`，由包的語言檔設定          |
| ModTweaker 的 Lexicon 頁面類型（沒有配方儲存的，例如 Botania Lexicon 的 `addPageCrafting` 類輔助函式） | 已由 `botania:lexicon_page` 涵蓋，不需要另外的橋接                     |
| CraftTweaker 的 `consumeCenter`、`consumeEdge`、`consumeCorner`                                        | 替換為 `minecraft:air` 的效果相同                                      |
| GroovyScript 的閉包：Roots `functionMap`、Roots 謂詞，或在腳本中建立的世界條件                         | 閉包是程式碼；清單、狀態與 `above`/`below` 形式已涵蓋資料能表達的部分  |
| JEI `add_ingredients` 中氣體、象徵或 JEI 未註冊的其他類型                                              | 沒有通用方式能從文字建立這類成分；`hide_ingredients` 涵蓋所有類型      |

### 橋接日誌行

*配方橋接*

每行都會指出它所涉及的檔案或橋接。多數表示 RDPL 忽略了該行所指名的項目、呼叫或橋接；標示為資訊的行僅供參考。

| 日誌行                                                                                                                                  | 意義                                                                                                                                                                    |
| --------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Recipe bridge <id> needs an id like ie:crusher, ignoring it`                                                                           | 橋接檔案沒有 `id`                                                                                                                                                       |
| `<file> needs class, add and list, ignoring it`                                                                                         | 橋接檔案缺少三個必要鍵之一                                                                                                                                              |
| `<file> sets machine without an adapter, ignoring it`                                                                                   | 給了 `machine` 鍵，卻沒有 `adapter`                                                                                                                                     |
| `<file> sets adapter with class, add, list, refresh or inherit, ignoring it`                                                            | `adapter` 橋接同時給了 `class`、`add`、`list`、`refresh` 或 `inherit`                                                                                                   |
| `<file> names the adapter <name>, which this RDPL does not have or whose mod is not loaded, ignoring it`                                | 轉接器名稱未知，或其模組未載入                                                                                                                                          |
| `<file> names an adapter and needs machine, ignoring it`                                                                                | `adapter` 橋接沒有 `machine`                                                                                                                                            |
| `The enderio_xml adapter has no machine <machine>, it knows <list>`                                                                     | `machine` 不是 `alloying`、`sagmilling`、`enchanting`、`slicing`、`fermenting`、`grinding`、`soulbinding`、`tanking`、`fuel` 或 `coolant` 其中之一                      |
| `Recipe bridge machine <machine> (enderio_xml): could not <what>: <cause>`                                                              | Ender IO 拒絕了清單、移除或新增的配方；該項目被略過                                                                                                                     |
| `Machine recipes <file>: <reason>, skipping it`                                                                                         | `enderio_xml` 項目的數量錯誤、物品或附魔不存在、礦物辭典名稱為空，或機率錯誤                                                                                            |
| `Recipe bridge <id>: the class <class> was not found, ignoring it`                                                                      | `class` 不在已載入的模組中                                                                                                                                              |
| `Recipe bridge <id>: the class <class> cannot be used on this side, it needs <mod>`                                                     | 此類別需要的模組不在此端                                                                                                                                                |
| `<file> needs list.field, ignoring it`                                                                                                  | `list` 沒有 `field`                                                                                                                                                     |
| `<file>: <part> needs exactly one of method and new, ignoring it`                                                                       | 呼叫同時指定 `method` 與 `new`，或兩者都沒有                                                                                                                            |
| `<file>: then needs a method, ignoring the bridge's <part>`                                                                             | `then` 項目沒有 `method`，或其為 `new`                                                                                                                                  |
| `<file>: argument <n> '<text>' is not name:kind, ignoring the bridge's <part>`                                                          | `args` 項目不是 `名稱:種類`                                                                                                                                             |
| `<file>: <arg> is <value>, which is not <kind>, skipping it`                                                                            | 機器項目的值與參數種類不符                                                                                                                                              |
| `Recipe bridge <id>: adding entry <n> of <file> failed: <message>`                                                                      | 新增該項目時，新增呼叫拋出例外                                                                                                                                          |
| `Recipe bridge <id>: refresh failed: <message>`                                                                                         | `refresh` 呼叫拋出例外                                                                                                                                                  |
| `Recipe bridge <id>: list path <field> stops at <get> (no such method), ignoring it`                                                    | 欄位上不存在 `get` 方法                                                                                                                                                 |
| `Recipe bridge <id>: list.field resolves to <class>, which is not a List, Map, Multimap or array, ignoring it`                          | 該欄位不是 RDPL 能讀取的清單類型                                                                                                                                        |
| `Recipe bridge <id>: a map store with new needs list.key, ignoring it`                                                                  | 地圖儲存以 `new` 新增，卻沒有 `key`                                                                                                                                     |
| `Recipe bridge <id>: an array store cannot grow, ignoring the add`                                                                      | 陣列儲存已滿，因此略過該次新增                                                                                                                                          |
| `Recipe bridge <id>: an array store cannot shrink, ignoring the removal`                                                                | 移除會讓陣列儲存縮小，因此略過                                                                                                                                          |
| `Recipe bridge <id>: cannot read <class> at <path>, so it is never matched`                                                             | 無法讀取該項目的輸入或輸出路徑，因此它永遠不會符合                                                                                                                      |
| `<file> has a remove object with no usable input or output text, ignoring it`                                                           | `remove` 物件沒有可用於比對的輸入或輸出文字                                                                                                                             |
| `Machine recipes <file> needs a bridge id like ie:crusher, ignoring it`                                                                 | `machine_recipes` 檔案沒有 `bridge`                                                                                                                                     |
| `Machine recipes <file> skipped, bridge <id> needs <mod>`                                                                               | 資訊：橋接的 `requires` 模組不存在                                                                                                                                      |
| `Machine recipes <file> name the bridge <id>, which no pack or loaded mod provides, ignoring it`                                        | 沒有任何包或已載入的模組提供此橋接                                                                                                                                      |
| `Machine recipes <file>: a remove entry names no input, output or shape, skipping it`                                                   | `remove` 項目沒有指名 `input`、`output` 或 `shape`                                                                                                                      |
| `Recipe bridge <id> in <file> is already defined by <file>, ignoring it`                                                                | 兩個包定義了同一個橋接 id                                                                                                                                               |
| `Parsing error in shipped recipe bridge <id>, ignoring it: <message>`                                                                   | RDPL 內建的橋接檔案無法解析                                                                                                                                             |
| `Could not read the recipe bridges shipped with RDPL: <message>`                                                                        | 無法讀取 RDPL 內建的橋接                                                                                                                                                |
| `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`                                      | 資訊：替換時，橋接中指名礦物名稱的項目保持不變                                                                                                                          |
| `Recipe bridge <id>: list.by key needs list.field to resolve to a Map, but it resolves to <class>, ignoring it`                         | `list.by` 設在不是地圖的欄位上                                                                                                                                          |
| `Recipe bridge <id>: list.kind forge_registry needs list.field to resolve to a Forge registry, but it resolves to <class>, ignoring it` | `list.kind` 設在不是 Forge 註冊表的欄位上                                                                                                                               |
| `Recipe bridge <id>: the Forge registry has no names, ids and owners tables this RDPL can edit, ignoring it`                            | 找不到此 RDPL 可以編輯的註冊表 names、ids 與 owners 表，因此無法編輯                                                                                                    |
| `Recipe bridge <id>: registering <entry> in the Forge registry failed: <message>`                                                       | 註冊表拒絕了新增的物件                                                                                                                                                  |
| `Recipe bridge <id>: putting <name> back into the Forge registry failed: <message>`                                                     | 重載時無法把被移除的註冊表項目放回                                                                                                                                      |
| `Recipe bridge <id>: list.sort needs a List store, ignoring it`                                                                         | `list.sort` 設在不是清單的儲存上                                                                                                                                        |
| `Recipe bridge <id>: list.sort path <path> does not give a number on <class>, ignoring the sort`                                        | 排序路徑最後指到的不是數字，因此維持原順序                                                                                                                              |
| `Recipe bridge list.entries class <class> was not found, reading every entry`                                                           | 未載入 `entries` 類別，因此橋接會讀取儲存中的每一筆項目                                                                                                                 |
| `<file> sets list.by with list.kind, ignoring it`                                                                                       | `list` 同時設了 `by` 與 `kind`                                                                                                                                          |
| `<file> sets refresh_with without refresh, ignoring it`                                                                                 | 橋接為不存在的 `refresh` 呼叫給了 `refresh_with` 的值                                                                                                                   |
| `Machine recipes <file>: remove all does not work on the adapter bridge <id>, ignoring it`                                              | 在帶有 `adapter` 的橋接上使用了 `{ "all": true }`                                                                                                                       |
| `The <adapter> adapter has no machine <machine>, it knows [<list>]`                                                                     | 對 `appliedenergistics2_native`、`chisel_native`、`draconicevolution_native`、`industrialforegoing_native`、`ic2classic_native` 或 `extrautils2_native`，`machine` 不明 |
| `Recipe bridge machine <machine> (<adapter>): could not <what>: <cause>`                                                                | 與 `enderio_xml` 的行相同，由每個轉接器在模組拒絕或呼叫失敗時寫出                                                                                                       |
| `<where>: <why>, skipping it`                                                                                                           | Chisel、Draconic Evolution 或 Industrial Foregoing 轉接器的項目被拒絕，例如群組已存在或高度錯誤                                                                         |
| `Tinkers material in <file> needs a lowercase id with no spaces, got '<id>', skipping it`                                               | `tinker_materials` 項目的 `id` 錯誤                                                                                                                                     |
| `Tinkers material <id> in <file> already exists, skipping it`                                                                           | Tinkers 已有此 id 的材料                                                                                                                                                |
| `Tinkers material <id> in <file> names the fluid <fluid>, which is not registered, skipping the material`                               | 材料的 `fluid` 不是已註冊的流體                                                                                                                                         |
| `Tinkers refused material <id> from <file>, see the Tinkers log`                                                                        | Tinkers 未接受此材料                                                                                                                                                    |
| `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`                                                   | `traits` 中的名稱不是 Tinkers 特性；其餘特性照常套用                                                                                                                    |
| `Mekanism infusion type in <file> needs a name and a texture, skipping it`                                                              | `infusion_types` 項目缺少 `name` 或 `texture`                                                                                                                           |
| `Mekanism infusion type <name> in <file> already exists, skipping it`                                                                   | Mekanism 已有此名稱的類型                                                                                                                                               |
| `Mekanism infusion type <name> in <file>: could not register it: <cause>`                                                               | Mekanism 拒絕了此類型                                                                                                                                                   |
| `Mekanism infusion type <name> in <file> has an item without a known item or an amount of 1 or more, skipping it`                       | `items` 的某個項目物品不明或 `amount` 不是 1 以上；類型本身仍會註冊                                                                                                     |
| `Mekanism infusion types: Mekanism has no class <class>, so no infusion type is registered`                                             | 此端的 Mekanism 缺少注入 API 類別，因此沒有注入類型被註冊                                                                                                               |

## 資料夾清單

*參考資料*

每個資料夾，連同它的完整路徑，以及指向描述它的那一節的連結，都在[檔案放在哪裡](01-getting-started.md#檔案放在哪裡)中。

## 指令

*參考資料*

### 你自己的指令

*指令*

`/rdpl` 在你自己的機器上執行，不需要任何權限，因為它所碰觸的一切都是你自己的。重新載入會重新掃描你擁有的資料夾，把你的[屬性覆寫](03-blocks-and-items-2.md#屬性覆寫)重新套用到你自己那份方塊和物品上，並更新你自己的資源；它不會觸及任何伺服器，所以伺服器那份副本要用 `/rdplserver reload` 重新載入。在單人遊戲中，兩者是同一台機器，所以 `/rdpl reload` 也會重新載入整合伺服器的戰利品表、進度和函數，與原版自己的重新載入相同。它在任何伺服器上都能運作，不論伺服器有沒有安裝本模組。

| 指令                                                                                          | 等級       | 作用                                                                                                                                           |
| --------------------------------------------------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | 無         | 每個已載入的資源包、它的優先順序，以及它包含的內容。點一下資源包，就能查詢其中的檔案                                                           |
| `/rdpl which <namespace:path>`                                                                | 無         | 哪個資源包提供了指定的檔案，以及它遮蔽了哪些資源包                                                                                             |
| `/rdpl reload`                                                                                | 無         | 重新掃描資料夾、重新套用你的屬性覆寫並更新你自己的資源。它不會連到伺服器，伺服器的副本要用 `/rdplserver reload` 重新載入；它不會重新執行配方檔 |
| `/rdpl reload <group>`                                                                        | 無         | 只重新載入其中一類：`textures`、`models`、`languages`、`sounds` 或 `shaders`                                                                   |
| `/rdpl unused`                                                                                | 無         | 你的資源包中目前沒有任何東西要求過的檔案，通常是路徑打錯了                                                                                     |
| `/rdpl config unused`                                                                         | 無         | `rdploader/config` 中，已沒有任何已安裝資源包定義的選項檔案                                                                                    |
| `/rdpl config prune`                                                                          | 無         | 刪除那些檔案                                                                                                                                   |
| `/rdpl pixelmap <namespace:path>`                                                             | 無         | [像素圖](03-blocks-and-items-1.md#以像素圖編寫的材質)最後呈現出來的樣子，逐個字元顯示                                                          |
| `/rdpl biome list`                                                                            | 無         | 每個可以生成的生態域，以及它的 id                                                                                                              |
| `/rdpl biome list all`                                                                        | 無         | 同上，但包括沒有任何東西能生成的生態域                                                                                                         |
| `/rdpl biome here`                                                                            | 無         | 你所站立的生態域                                                                                                                               |
| `/rdpl dumpregistry`                                                                          | 依伺服器   | 已連結。將每個方塊和物品的 ID 連同元資料與預設 NBT 寫入伺服器資料夾中的 `rdpl-registry.txt`                                                    |
| `/rdpl biome find <name>`                                                                     | 依伺服器   | 已連結。轉交給 `/rdplserver biome find`，這是唯一知道種子碼的一方                                                                              |
| `/rdpl team`                                                                                  | 無         | 資源包派出的各陣營，每個以自己的顏色顯示，你在哪一邊，以及各自由誰領導                                                                         |
| `/rdpl team join [name]`                                                                      | 無         | 加入一個陣營。只會提供資源包保持開放的陣營；由生物組成的陣營不是你能走進去的。省略名稱則會被放進依 `balance` 接受玩家的陣營中玩家最少的那一邊  |
| `/rdpl team leave`                                                                            | 無         | 離開你所在的陣營                                                                                                                               |
| `/rdpl team vote <player>`                                                                    | 無         | 在資源包以投票決定領導者之處，為你這一邊的領導者投票。平手時沒有人領導                                                                         |
| `/rdpl team claim`                                                                            | 無         | 在資源包允許認領、且你這一邊沒有人擔任領導者之處，接下領導者的位置                                                                             |
| `/rdpl round start`                                                                           | 無         | 開始回合，適用於資源包把回合留在大廳等待的情況（`opens.by`）。限陣營領導者或管理員使用                                                         |
| `/rdpl round reset`                                                                           | 無         | 重設進行中的回合，或依資源包的 `reset` 所允許的方式，發起投票來重設。限陣營領導者、資源包允許發起投票的陣營中的玩家，或管理員使用              |
| `/rdpl round vote yes`、`no`                                                                  | 無         | 在進行中的重設回合投票中投票。限陣營中的玩家使用                                                                                               |
| `/rdpl team members [side]`                                                                   | 無         | 與伺服器指令連動。各陣營的玩家，或指定陣營的玩家                                                                                               |
| `/rdpl team join <side> <player>`                                                             | 伺服器設定 | 與伺服器指令連動。立即將玩家放入陣營，並觸發 `team_join`。需要管理員權限                                                                       |
| `/rdpl round end`                                                                             | 伺服器設定 | 與伺服器指令連動。以正常的結束流程結束進行中的回合，並觸發 `round_end`。需要管理員權限                                                         |
| `/rdpl round scores`                                                                          | 無         | 與伺服器指令連動。各陣營在本回合的分數                                                                                                         |
| `/rdpl intro [player] [now]`                                                                  | 無         | 與伺服器指令連動。下次加入時重播介紹，或加上 `now` 立即播放。為其他玩家播放需要管理員權限                                                      |
| `/rdpl oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`game` | 依伺服器   | 已連結。逐字轉交給 `/rdplserver`，由它決定，所以請見下方的表格                                                                                 |

**哪些伺服器子指令有連結，以及其餘為什麼沒有。** 只有在用戶端對該名稱沒有自己的意義時，伺服器子指令才會得到轉交：`oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`team` 和 `game` 只可能是伺服器的意思，所以 `/rdpl` 把它們交過去。用戶端也有的那六個，`reload`、`list`、`which`、`unused`、`config` 和 `biome`，維持它們針對你的資源包和你的用戶端的原本意義，轉交它們會使這個意義消失。`biome find` 是共用名稱中唯一本來就屬於伺服器的部分，因為只有伺服器知道世界種子碼，所以只有這一種形式會被轉交，而 `biome list` 和 `biome here` 仍留在你這邊。這也決定了權限：由伺服器自己的管理員檢查來裁定，用戶端既無法作弊，也不會被告知偽造的答案。

**`/rdpl` 也能到達伺服器指令。** 任何 `/rdpl` 自己不處理的指令，也就是 `oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`team` 和 `game`，都會直接轉交給 `/rdplserver`，並提供在按 Tab 補全中，所以在單人遊戲中只需要輸入一個指令。它們逐字轉交，伺服器照常決定，權限等一切都不變，所以輸入較短的名稱不會多開放任何東西。兩者都有的子指令，`reload`、`list`、`which`、`unused`、`biome` 和 `config`，留給 `/rdpl`，意思是用戶端自己的資源包。`biome find` 是共用名稱中的唯一例外：只有伺服器知道世界種子碼，所以這個形式會被轉交，而 `biome list` 和 `biome here` 則由你自己的用戶端回答。

**日常編輯：** 在大型模組包中，`/rdpl reload textures` 比 F3+T 快得多。F3+T 仍然有效，會重新載入所有內容。當你*新增*或*刪除*檔案時，請用一般的 `/rdpl reload`，因為這會改變資料夾的內容。

### 伺服器指令

*指令*

在專用伺服器上，`/rdplserver` 對伺服器自己那份資料夾做同樣的事。「等級」欄是傳送者所需的權限等級：`3` 是管理員，`2` 也允許指令方塊，`0` 是任何玩家，而 `4` 高於管理員，沒有人達得到。只有 `intro`、`team`、`card`、`data` 和三種 `goto` 形式對管理員以下開放，其中 `goto` 是資源包可以調整的那一個。

#### 資源包與檔案

*伺服器指令*

| 指令                                                                          | 等級 | 作用                                                                                                                                                                                         |
| ----------------------------------------------------------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3    | 重新掃描伺服器的資料夾，並重新載入下表中的資料夾                                                                                                                                             |
| `/rdplserver list`                                                            | 3    | 伺服器載入的每個資源包、它的優先順序，以及它包含的內容                                                                                                                                       |
| `/rdplserver which <namespace:path>`                                          | 3    | 哪個資源包提供了指定的檔案，以及它遮蔽了哪些資源包                                                                                                                                           |
| `/rdplserver unused`                                                          | 3    | 伺服器的資源包中，目前沒有任何東西要求過的檔案                                                                                                                                               |
| `/rdplserver config unused`                                                   | 3    | `rdploader/config` 中，已沒有任何已安裝資源包定義的選項檔案                                                                                                                                  |
| `/rdplserver config prune`                                                    | 3    | 刪除那些檔案                                                                                                                                                                                 |
| `/rdplserver dumpregistry`                                                    | 3    | 將每個方塊和物品的 ID 連同元資料、變體與預設 NBT 寫入伺服器資料夾中的 `rdpl-registry.txt`，並回覆路徑和數量                                                                                  |
| `/rdplserver weight [player]`                                                 | 3    | 列印玩家攜帶的重量、上限、階段和移動速度，或說明物品重量已關閉                                                                                                                               |
| `/rdplserver weight held`                                                     | 3    | 顯示你主手物品的重量：單個、整組，以及當它是計算內容物的容器時，僅物品本身的重量                                                                                                             |
| `/rdplserver locks [player]`                                                  | 3    | 顯示玩家可開啟的[物品鎖](04-crafting-loot-and-trade.md#物品鎖)群組，以及[配方鎖](04-crafting-loot-and-trade.md#配方鎖)對其阻擋的配方數量（依名稱列前十個）。未定義任何鎖時會說明此事         |
| `/rdplserver ender <player> list`                                             | 3    | 列出玩家的[終界箱](03-blocks-and-items-1.md#容器)中的格子，無論玩家是否在線上                                                                                                                |
| `/rdplserver ender <player> give`                                             | 3    | 將你主手的物品堆移入玩家的終界箱，先與相同的堆疊合併，空間不足時會說明此事                                                                                                                   |
| `/rdplserver ender <player> take <slot>`                                      | 3    | 將該格（從 1 起算）的堆疊移入你的物品欄；放不下的部分留在該格                                                                                                                                |
| `/rdplserver ender <player> clear [slot]`                                     | 3    | 清空該格，不指定格子時則清空整個終界箱                                                                                                                                                       |
| `/rdplserver scriptdata list world`                                           | 3    | 列出世界的[腳本資料](09-control-1.md#腳本)鍵。資料為空時會說明此事                                                                                                                           |
| `/rdplserver scriptdata list player <player>`                                 | 3    | 列出該在線玩家的腳本資料鍵                                                                                                                                                                   |
| `/rdplserver scriptdata list team <team>`                                     | 3    | 列出該隊伍的腳本資料鍵。該隊伍必須是包所定義的                                                                                                                                               |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3    | 顯示一個鍵的值：文字、數字或 true 或 false。鍵未設定時會被拒絕                                                                                                                               |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3    | 移除一個鍵。鍵未設定時會被拒絕                                                                                                                                                               |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3    | 移除該範圍內的所有鍵                                                                                                                                                                         |
| `/rdplserver diet <player> [get]`                                             | 3    | 顯示該玩家飲食記憶中不同食物的數量，以及他們吃過的食物總數。若沒有任何資源包定義[飲食](04-crafting-loot-and-trade.md#飲食多樣性)，則拒絕執行                                                 |
| `/rdplserver diet <player> reset`                                             | 3    | 將該玩家吃過的食物清除回初始狀態，然後顯示新的數量                                                                                                                                           |
| `/rdplserver hearts <player> [get]`                                           | 3    | 顯示該玩家目前的心數與最大生命值                                                                                                                                                             |
| `/rdplserver hearts <player> reset`                                           | 3    | 依回合重置的方式，將該玩家的心數計數器恢復為初始心數：損失計數器保留，其餘清除。然後顯示新的心數                                                                                             |
| `/rdplserver exposure <player> [get]`                                         | 3    | 顯示每個[曝露](05-creatures-and-hazards-2.md#曝露設定)與該玩家目前的等級及最高等級。若沒有任何資源包定義曝露，則拒絕執行                                                                     |
| `/rdplserver exposure <player> reset`                                         | 3    | 清除該玩家的所有曝露等級與傷害計時器。仍站在來源處的玩家會在下次掃描時重新取得等級                                                                                                           |
| `/rdplserver schedule list`                                                   | 3    | 列出每個[排程](05-creatures-and-hazards-1.md#排程)的 id、它執行的函式，以及下次執行的時機：幾刻後執行，`at` 排程則為每日執行，已執行過的單次排程則不再執行。id 為檔案的 `id`，沒有時則為檔名 |
| `/rdplserver schedule run <id>`                                               | 3    | 立即以伺服器身分執行該排程的函式，不論其條件為何，且計時器維持原狀                                                                                                                           |

`/rdplserver reload` 會先重新掃描資料夾，接著重新載入本表中的資料夾，並新增、移除及重新設定[資料包指令](#資料包指令)的權限等級。其餘內容都在伺服器啟動時讀取一次，因此變更後需要重新啟動。配方檔案在遊戲啟動、建立配方時套用。將設定類別 `reload` 中的 `recipes` 設為 `true` 時，`/rdplserver reload` 也會重新執行合成配方、熔爐與礦石字典的編輯，並保留其他模組或腳本新增的配方；伺服器上的玩家需要重新登入，才能在配方書與 JEI 中看到變更。預設為 `false`，此時只會重新讀取 `recipe_locks`、`recipe_bridges`，以及啟動時已有 `craft_rules` 的配方所使用的 `craft_rules`。其他任何重新載入，包括 `/reload` 與 `/rdpl reload`，都不會重新執行配方檔案。

| 資料夾                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | 於 `/rdplserver reload` 時重新載入                                                                                                                                 |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 是，遊戲會重新載入自己的副本                                                                                                                                       |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | 是，於重新掃描時讀取                                                                                                                                               |
| `teams`、`scoring`、`dice`、`games`、`cards`、`dialogs`、`hearts`、`diets`、`scripts`、`syncdata`、`zones`、`hurt_rules`、`schedules`、`spawn_locks`、`spawn_swaps`、`item_locks`、`recipe_locks`、`recipe_bridges`、`machine_recipes`、`weights`、`overrides`、`entity_overrides`、`brewing`、`commands`                                                                                                                                                                                                                                                                                                                                                 | 是，重新載入時每一項都會再次載入                                                                                                                                   |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 是，重新掃描後每一項都會再次讀取                                                                                                                                   |
| `blocks`、`items`、`fluids`、`fluid_rules`、`materials`、`tabs`、`sounds`、`potions`、`potion_types`、`enchantments`、`fuels`、`functions`、`worldgen`、`worldtemplates`、`gates`、`exposures`、`caveregions`、`dimensions`、`celestial`、`portalframes`、`worldintro`、`structures`、`villages`、`structuremaps`、`citymaps`、`pathintersects`、`dungeons`、`dungeonthemes`、`blastplaster`、`gamerules`、`raids`、`biomes`、`entities`、`villagers`、`trades`、`tooltips`、`langgates`、`registry_remap`、`disabled`、`hardness`、`mob_drops`、`anvils`、`affixes`、`gems`、`enchanting`、`sleeping`、`leaf_decay`、`orders`、`ranks`、`command_guards` | 否，這些在啟動時讀取，需要重新啟動                                                                                                                                 |
| `recipes`、`recipe_swaps`、`craft_rules`、`recipe_removals`、`furnace`、`oredict`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | 僅在 `reload` 設定類別中的 `recipes` 為 `true` 時；否則需要重新啟動，但啟動時已有 `craft_rules` 的配方，其 `craft_rules` 除外                                      |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 是，生成器會再次執行。它們寫入的 `items`、`blocks`、`recipes`、`furnace` 或 `oredict` 檔案若有變更，需要重新啟動；見[生成器](04-crafting-loot-and-trade.md#生成器) |

#### 世界與生成

*伺服器指令*

| 指令                                      | 等級 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver oregen`                      | 3    | 被封鎖的礦石生成的累計數量，依模組和類型分列                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver generators`                  | 3    | 被封鎖的世界生成器的累計數量，依模組和類型分列                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome`                       | 3    | 伺服器上每個可以生成的生態域                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome list [all]`            | 3    | 同上，並附上每個生態域的 id，而 `all` 會包括沒有任何東西能生成的那些                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver biome here`                  | 3    | 你所站立的生態域，接著是洞穴區域（或 `none`）與該處的結構。主控台沒有站在任何地方，因此從那裡執行時會改為要求指定玩家                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver biome here <player>`         | 3    | 該玩家所在的生態域、洞穴區域與結構，這是主控台和腳本所需的形式                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome find <name>`           | 3    | 離你最近、有該生態域生成的地方，不必為了尋找而生成區塊                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver dimensions`                  | 3    | 每個維度，包括資源包新增的維度，每個維度附帶第二行的特徵（重力、摔落傷害、箭矢重力、白晝長度、降雨、降雪）、其環境與目前使用的環境、季節與日數，以及其檔案是覆蓋既有維度，還是該維度為資源包自有                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver vein <entry> [radius]`       | 3    | `vein` 形狀的世界生成項目，在執行處周圍這麼多個區塊（1 到 64，預設 8）範圍內，其礦脈種在何處，由近到遠排列，不論那些區塊是否已經存在。`/rdpl vein` 會轉交給它                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3    | 不加 `grow` 時，印出該基座或樹苗位置的生長中樹木，或它所放置的任一方塊：其規則或樹苗、已選定的形狀及其旋轉與鏡像、目前的步數與最終形狀的總步數、最終形狀的高度與寬度、所處階段、模式、距離下一步的進度、年齡、最近一次未生長的原因、它擁有與已失去的方塊數，以及有多少原木脫離樹幹（完好時為 0）。被砍倒的樹會說明還要釋放多少樹葉。該位置沒有樹時會說 `no tree at x y z`。`grow n`（預設 1，最多 64）一次執行 n 步，樹苗階段優先，不做機率、光照或條件判定；空間仍會檢查。在有 `trees` 且尚未長出樹的對應樹苗上，第一次 `grow` 會將其啟動 |

#### 閘門指令

*伺服器指令*

| 指令                                      | 等級 | 作用                     |
| ----------------------------------------- | ---- | ------------------------ |
| `/rdplserver gate list`                   | 3    | 每個閘門，以及它是否開啟 |
| `/rdplserver gate check <player>`         | 3    | 玩家通過了哪些閘門       |
| `/rdplserver gate grant <player> <gate>`  | 3    | 為玩家開啟一個閘門       |
| `/rdplserver gate revoke <player> <gate>` | 3    | 再把它關上               |

#### 同步資料指令

*伺服器指令*

`<target>` 為 `world`，或一名玩家：可以是名稱，也可以是挑出一名玩家的選擇器。`<team>` 為計分板隊伍名稱。`<name>` 為該值的名稱。每個指令都會在聊天中回覆，若設定被規則拒絕，聊天與日誌都會說明。

| 指令                                                     | 等級 | 作用                                                                                                                                                        |
| -------------------------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2    | 設定一個已宣告的值，型別與宣告時相同。文字可以含有空白                                                                                                      |
| `/rdplserver data set <target> <name> <type> <value>`    | 2    | 設定一個指定型別的值，型別為 `text`、`number` 或 `bool`。沒有檔案的名稱需要指定型別，有檔案的名稱則須使用它自己的型別。布林值為 `true`、`false`、`1` 或 `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2    | 對數字值加上一個數字，從其預設值或 0 開始。不是數字的值會被拒絕                                                                                             |
| `/rdplserver data remove <target> <name>`                | 2    | 移除該值，因此會重新顯示預設值，或什麼都不顯示                                                                                                              |
| `/rdplserver data get <target> <name>`                   | 2    | 說明讀取會得到什麼：對玩家是其自己的值，然後是其隊伍的值、世界的值，最後是預設值；對世界則是其值，然後是預設值                                              |
| `/rdplserver data list [target]`                         | 2    | 列出目標已設定的值，省略時列出世界的。預設值不列出                                                                                                          |
| `/rdplserver data team <team> set <name> <value>`        | 2    | 為隊伍設定已宣告的值，型別與宣告時相同。不存在的隊伍會被拒絕                                                                                                |
| `/rdplserver data team <team> set <name> <type> <value>` | 2    | 設定隊伍值並指定其型別，與玩家的寫法相同                                                                                                                    |
| `/rdplserver data team <team> add <name> <amount>`       | 2    | 將數字加到隊伍的數值上，從其預設值或 0 開始計算                                                                                                             |
| `/rdplserver data team <team> remove <name>`             | 2    | 移除隊伍的值，讓其成員改為顯示世界的值、預設值，或什麼都不顯示。對已不存在的隊伍也能使用                                                                    |
| `/rdplserver data team <team> get <name>`                | 2    | 說明隊伍自己的值，然後是預設值                                                                                                                              |
| `/rdplserver data team <team> list`                      | 2    | 列出為隊伍設定的值，不列出預設值                                                                                                                            |

#### 傳送通道指令

*伺服器指令*

| 指令                                                             | 等級 | 作用                                                                                                                                                                 |
| ---------------------------------------------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                              | 2    | 玩家清單中的站點                                                                                                                                                     |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2    | 將該位置的傳送通道加入其 `scope` 所指定的清單：全域傳送通道加入全域清單，`team` 傳送通道加入玩家的隊伍清單，其餘則加入玩家自己的清單。省略維度時使用發送者所在的維度 |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]`    | 2    | 從玩家的清單中移除一個站點                                                                                                                                           |
| `/rdplserver portway forget <player> all`                        | 2    | 清空玩家的清單                                                                                                                                                       |
| `/rdplserver portway forget <player> network <name>`             | 2    | 移除某個網路的站點                                                                                                                                                   |
| `/rdplserver portway global list`                                | 2    | 所有玩家都知道的站點，即設定了 `global` 的傳送道                                                                                                                     |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2    | 從共用的全域清單移除一個站點；`all` 與 `network <name>` 可代替位置使用                                                                                               |
| `/rdplserver portway team <name> list`                           | 2    | 隊伍共用的傳送站點                                                                                                                                                   |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2    | 從隊伍的清單中移除一個站點；可用 `all` 或 `network <name>` 代替位置                                                                                                  |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`      | 2    | 把玩家送到該位置的傳送通道，帶上隨行內容、音效、粒子與抵達卡片，不檢查閘門、費用與冷卻                                                                               |
| `/rdplserver portway cooldown <player> <seconds>`                | 2    | 設定玩家在下一次傳送前必須等待的時間。`0` 表示清除                                                                                                                   |

#### 預先生成指令

*伺服器指令*

| 指令                                  | 等級 | 作用                                                                                            |
| ------------------------------------- | ---- | ----------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3    | 生成執行指令處周圍該區塊數範圍內的每個區塊。參見[預先生成](07-generating-the-world.md#預先生成) |
| `/rdplserver pregen <radius> relight` | 3    | 僅對已存在的陸地執行光照處理                                                                    |
| `/rdplserver pregen status`           | 3    | 一次執行的進度                                                                                  |
| `/rdplserver pregen stop`             | 3    | 結束它                                                                                          |

#### 玩家、隊伍與回合

*伺服器指令*

| 指令                                                                                     | 等級 | 作用                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0    | 讓世界介紹在下次加入時再次播放，或加上 `now` 時立即播放，與腳本呼叫 `rdpl.playIntro()` 的效果相同。未指定玩家時為你自己，任何玩家都可以執行。指定其他玩家需要等級 3。`now` 對原版客戶端上的玩家、正在閱讀介紹的玩家，或沒有對應頁面的玩家沒有作用                                                                                                                                                           |
| `/rdplserver sneak [on\|off]`                                                            | 0    | 在環境設有 `growth.sneak.toggle` 的地方，為你自己開啟或關閉潛行生長（不帶參數則切換）；其他地方只會提示效果已關閉。任何玩家都可以執行                                                                                                                                                                                                                                                                       |
| `/rdplserver team`、`team join [name]`、`team leave`、`team vote <player>`、`team claim` | 0    | 與上文的 `/rdpl team` 各形式相同，那些指令會轉交到這裡                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver round start`                                                                | 0    | 與 `/rdpl round start` 相同，該指令會轉交到這裡                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver round reset`、`round vote yes`、`round vote no`                             | 0    | 與上文的 `/rdpl round` 各形式相同，那些指令會轉交到這裡                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver card <rule> [players]`                                                      | 2    | 依 id 或檔名，向指定的玩家或你自己顯示一條[卡片規則](08-game-modes.md#卡片)。`when`、`repeat` 和 `cooldown` 會被略過                                                                                                                                                                                                                                                                                        |
| `/rdplserver card <rule> [players] key=value...`                                         | 2    | 與上方的指令相同，每個 `key=value` 都會取代卡片標題和行中的 `{key}`。緊跟在沒有 `=` 的配對之後的詞，屬於該配對的值                                                                                                                                                                                                                                                                                          |
| `/rdplserver talk <number>`                                                              | 0    | 在已開啟的對話中依編號選擇一個回覆。原版用戶端中可點擊的回覆會執行它。[對話](08-game-modes.md#對話)                                                                                                                                                                                                                                                                                                         |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2    | 為指定的玩家開啟對話，並以指定的實體作為說話者，對話可依 ID 或檔名指定。說話者必須與玩家在同一世界，且相距不超過 8 格。[對話](08-game-modes.md#對話)                                                                                                                                                                                                                                                        |
| `/rdplserver team members [side]`                                                        | 0    | 各陣營的玩家，或指定陣營的玩家，以該陣營的顏色顯示。沒有人的陣營會註明。與 `/rdpl team members` 相同，並會轉交給它                                                                                                                                                                                                                                                                                          |
| `/rdplserver team join <side> <player>`                                                  | 3    | 立即將該玩家放入陣營，走的是玩家自己 `team join` 所用的同一套加入流程，因此會觸發 `team_join`。即使回合進行中也會立即加入。陣營不存在，或資源包將其保持關閉時拒絕執行                                                                                                                                                                                                                                       |
| `/rdplserver team set <player> [side]`                                                   | 3    | 立即將該玩家放入陣營，與 `team join <side> <player>` 使用相同的加入流程，因此會為其離開的陣營觸發 `team_leave`，為新陣營觸發 `team_join`。未指定陣營時，玩家會被放入能使人數平衡的最小陣營。陣營不存在，或資源包將其保持關閉時拒絕執行                                                                                                                                                                      |
| `/rdplserver team remove <player>`                                                       | 3    | 將該玩家移出其陣營，並觸發 `team_leave`。玩家不在任何陣營時會說明                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver round end`                                                                  | 3    | 以正常的結束流程結束進行中的回合，因此會發放分數、顯示結果並觸發 `round_end`。沒有進行中的回合，或大廳正持有一回合時拒絕執行                                                                                                                                                                                                                                                                                |
| `/rdplserver round scores`                                                               | 0    | 本回合每一方的分數，每方一行並以其顏色顯示，列出本回合的每個計分項目。與 `/rdpl round scores` 相同，會轉交給該指令執行                                                                                                                                                                                                                                                                                      |
| `/rdplserver raid list`                                                                  | 3    | 所有維度中進行中的每場突襲：其突襲名稱、目標種類、維度、位置與波次                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver raid stop [raid\|player]`                                                   | 3    | 停止進行中的突襲。未指定時停止全部；指定突襲時只停止該突襲；指定玩家時停止該玩家或其基地上的突襲。被停止的突襲不算勝利或失敗，直接結束                                                                                                                                                                                                                                                                      |
| `/rdplserver raid <突襲> [玩家 或 x y z]`                                                | 3    | 在指定玩家處、指定位置，或兩者都不填時在你自己處開始指定的[突襲](08-game-modes.md#突襲)，無需村莊。若 `reach` 範圍內已有另一場突襲正在進行則會被拒絕                                                                                                                                                                                                                                                        |
| `/rdplserver raid <突襲> base [玩家]`                                                    | 3    | 在某玩家的基地處開始指定的突襲，不填玩家則為你自己的基地，選址方式見[突襲基地與玩家](08-game-modes.md#突襲基地與玩家)。若沒有符合條件的基地，或該玩家基地上已有突襲正在進行，則會被拒絕                                                                                                                                                                                                                     |
| `/rdplserver raid <突襲> player <玩家>`                                                  | 3    | 在指定玩家所在之處開始指定的突襲，無論其身在何處。若該玩家已有突襲正在進行則會被拒絕                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver environment [<dimension> <name>]`                                           | 2    | 把維度切換到它的某個[環境](06-the-world-1.md#環境)，或以 `default` 恢復它自己的外觀。不帶參數時，列出每個有環境的維度以及它目前使用的環境                                                                                                                                                                                                                                                                   |
| `/rdplserver season <dimension> [name]`                                                  | 2    | 顯示該維度目前的[季節](06-the-world-1.md#季節)，以及其當日與在一年中的位置。指定名稱時，會把該維度的時鐘移到該季節的第一天：使用 `ownDay` 的維度只改變自己的天數；使用 `worldTime` 的維度會移動主世界的天數，因此同一時鐘上的所有維度也會跟著移動；使用 `totalTime` 的維度會拒絕執行，因為該時間無法設定。不帶參數的 `/rdplserver environment` 也會在每行結尾附上該維度的季節與天數。環境變化會在一秒內生效 |
| `/rdplserver portal list <player>`                                                       | 2    | 顯示玩家在每個維度記住的傳送門，以及玩家點亮過的每個已載入維度中的傳送門                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2    | 讓玩家忘記該維度記住的傳送門；不帶參數或帶 `all` 時則忘記每個維度的，使下次穿越從頭尋找或建造。玩家必須在線上                                                                                                                                                                                                                                                                                               |
| `/rdplserver reset`                                                                      | 3    | 讓地圖恢復到一個回合結束時的樣子：所有人被攔住，實體被清掃，分數被清零，執行 `resetRuns`，玩家被送到 `resetSendsTo` 並被釋放，並以起始計數開啟一個回合，如[預先生成](07-generating-the-world.md#預先生成)下的重置設定所述。不會從 `/rdpl` 轉交                                                                                                                                                              |
| `/rdplserver ownership sweep [dimension]`                                                | 3    | 每個 tick 載入一個已儲存的區塊，使已消失陣營的方塊釋放或移除也能觸及無人造訪的區塊。不帶維度時走過所有維度，然後重新統計每個擁有者持有的方塊數，並忘記已消失且一個方塊也不持有的擁有者；帶維度時只走過該維度，且不重新統計。重新啟動後從停止處繼續                                                                                                                                                          |
| `/rdplserver ownership status`                                                           | 3    | 掃描進行到哪裡                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver ownership cancel`                                                           | 3    | 停止掃描                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver claim`                                                                      | 0    | 按 `claimWho` 的設定，為你的隊伍或你自己宣告你所站的區塊。需要 `methods` 中有 `command`，等級由 `commandLevel` 決定                                                                                                                                                                                                                                                                                         |
| `/rdplserver claim <radius>`                                                             | 0    | 以你為中心、該區塊數為半徑的正方形內，宣告每一個空閒區塊，上限為 `commandRadius`。已被佔用的區塊會被略過並在回覆中計數；若正方形會超過上限，則整條指令被拒絕                                                                                                                                                                                                                                                |
| `/rdplserver claim for <team or player>`                                                 | 2    | 為另一支隊伍或玩家宣告你所站的區塊，並略過上限、`mustTouch`、`minDistance` 和 `spawnRadius`。除指令本身的等級外，還需要 `opLevel`                                                                                                                                                                                                                                                                           |
| `/rdplserver unclaim`                                                                    | 0    | 若你所站的區塊屬於你，則取消其宣告。管理員可藉此釋放其他擁有者的區塊                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver unclaim <radius>`                                                           | 0    | 釋放以你為中心、該區塊數為半徑的正方形內你的區塊                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim all`                                                                | 0    | 釋放你的隊伍或你本人持有的每一個區塊                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claims`                                                                     | 0    | 按維度和區塊列出你的宣告，合併為連續區段，並附上數量和上限                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claims <team or player>`                                                    | 2    | 列出另一擁有者的宣告。需要 `opLevel`                                                                                                                                                                                                                                                                                                                                                                        |

#### 前往各處

*伺服器指令*

| 指令                                | 等級                 | 作用                                                                                                                                                                           |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver goto <structure>`      | `gotoLevel`、`3`     | 帶你前往最近一個還沒有人去過的該結構，尋找時不會在途中生成陸地                                                                                                                 |
| `/rdplserver goto <structure> next` | `gotoNextLevel`、`3` | 帶你繼續前往你在本次工作階段中尚未被帶去過的最近一個，無論它之前是否有人去過                                                                                                   |
| `/rdplserver goto <structure> back` | `gotoBackLevel`、`3` | 帶你前往它之前的那一個，沿著本次工作階段把你送去過的地方往回退                                                                                                                 |
| `/rdplserver goto <biome>`          | `gotoLevel`、`3`     | 帶你前往該生態域最近的地點，以 id 指定，例如 `minecraft:river`，並落在其地表；`next` 與 `back` 的用法與結構相同。指令方塊或主控台無論權限等級如何設定，一律可以執行任何 `goto` |

#### 遊戲

*伺服器指令*

| 指令                                                       | 等級     | 作用                                                                                                       |
| ---------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0        | 擲一枚硬幣。正面計為 1，反面計為 0                                                                         |
| `/rdplserver game die <sides>`                             | 0        | 擲一顆 2 到 1000 面的骰子                                                                                  |
| `/rdplserver game die <name>`                              | 0        | 依權重擲一顆[資源包骰子](08-game-modes.md#骰子與牌組)                                                      |
| `/rdplserver game dice <roll>`                             | 0        | 擲最多 100 顆骰子並加總，如 `2d6`、`d20` 或 `3d8-2`。每顆骰子都會顯示                                      |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0        | 擲兩次，取較大的總數或較小的總數。未指定時為 `1d20`                                                        |
| `/rdplserver game pick player`                             | 0        | 隨機選一名線上玩家                                                                                         |
| `/rdplserver game pick team [team]`                        | 0        | 隨機選一支計分板隊伍，或所指定隊伍的一名線上成員                                                           |
| `/rdplserver game deck draw <name>`                        | 0        | 從資源包牌組的剩餘牌中抽一張                                                                               |
| `/rdplserver game deck left <name>`                        | 0        | 牌組還剩多少張牌                                                                                           |
| `/rdplserver game deck shuffle <name>`                     | 2        | 把所有牌放回                                                                                               |
| `/rdplserver game teamroll [roll]`                         | 0        | 發送者一方的每個人各擲一次，最高者獲勝，平手則抽籤決定。沒有隊伍時只有發送者自己擲                         |
| `/rdplserver game tiebreak [objective]`                    | 2        | 從某個目標並列第一的各方中抽出一方：指定的目標，否則是第一個帶 `tiebreak` 的計分目標，再否則是第一個       |
| `/rdplserver game board list`                              | 0        | 世界中的每副棋盤，及其遊戲、位置和狀態                                                                     |
| `/rdplserver game board start <game> <board> [x y z]`      | 2        | 在發送者所站的位置或給定的位置擺出一副棋盤，並擺好棋子                                                     |
| `/rdplserver game board end <board>`                       | 2        | 移除一副棋盤及其棋子                                                                                       |
| `/rdplserver game board show <board>`                      | 0        | 以字母逐行顯示局面，以及每一方的執掌者、其用時和輪到誰走                                                   |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0        | 依格子名稱走子，例如 `e2 e4`，並給出升變成的棋子                                                           |
| `/rdplserver game board resign <board>`                    | 0        | 認輸                                                                                                       |
| `/rdplserver game board draw <board>`                      | 0        | 提出和棋，或接受對方的提議                                                                                 |
| `/rdplserver game board takeback <board>`                  | 0        | 請求悔棋上一步，或同意對方的請求                                                                           |
| `/rdplserver game board ai <board> <side> <level>`         | 2        | 讓電腦以 1 到 4 級執掌一方，或用 0 交還                                                                    |
| `/rdplserver game last [count]`                            | 0        | 最近的擲骰，最新的在前：10 次，或給定的次數，最多 50                                                       |
| `/rdplserver game pass`                                    | 0        | 當計分檔案設定了輪流行動時，提前結束發送者所在陣營的回合。從指令方塊或主控台執行時，結束目前正在行動的陣營 |
| `/rdplserver game <roll> store <objective>`                | 同該擲骰 | 把擲骰結果寫入發送者自己在該計分項上的分數                                                                 |
| `/rdplserver game <roll> audience <who>`                   | 同該擲骰 | 改變誰會得知這次擲骰，取值見下文                                                                           |

任何擲骰都可以以 `store <objective>` 結尾，把結果數字寫入發送者自己在該目標中的分數；也可以以 `audience <who>` 結尾，取代資源包的預設值：`self`、`team`（發送者一方，沒有隊伍時只有發送者）、`all`、`radius <blocks>`（同一世界中該距離內的玩家）或 `silent`，後者只寫入紀錄。`/rdpl game` 會轉交給它。

### 誰可以使用 goto

*指令*

**開放 `goto`。** `/rdplserver` 的每一部分都需要管理員，即 3 級，只有 `intro` 和 `team` 除外，它們是玩家自己的指令，一律為 0 級；還有 `card`，它是 2 級，這樣指令方塊就能顯示卡片；`game` 的各部分則有[各自的等級](#誰可以使用-game)。三種 `goto` 形式是資源包唯一可以決定的部分：每種都帶有自己的權限等級，資源包可以將其調低，彼此之間以及與指令的其餘部分之間互不影響。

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

該值是發送者所需的權限等級。預設為 `3`（管理員）。`2` 還允許協管員，`0` 則對任何玩家開放。無論等級如何設定，指令方塊或主控台一律可以執行 `goto`，因此資源包可以把傳送放在按鈕或壓力板上，而不會暴露 `/rdplserver` 的其餘部分。這三項設定相互獨立：例如，可以讓 `next` 對協管員開放以便進行村莊巡遊，而 `back` 仍僅限管理員。

由於 `intro` 對所有人開放，任何玩家都能使用 `/rdplserver` 本身，所以其他每個子指令都會自行檢查是否為管理員，並以訊息拒絕。Tab 自動補全與此一致：非管理員會看到 `intro`，在資源包設定了陣營時看到 `team`，一旦某個等級允許他們使用，還會看到 `goto`。

`gotoPlaceLevels` 以 `name=level` 項目為單一地點覆寫這三項設定，如上例所示。名稱就是你在 `goto` 之後輸入的內容：可以是原版的名稱，如 `Village` 或 `Mansion`，也可以是在 imprint 項目上以 `locateAs` 註冊的名稱。比對時忽略大小寫。等級 `4` 高於管理員，會對所有人關閉該地點，這是在其餘 `goto` 開放的同時隱藏某一個地點的辦法。傳送通道不是 `goto` 的地點：傳送通道之間的傳送依循傳送通道自身的鍵，`gotoPlaceLevels` 對其不適用。

一個項目為該地點的三種形式設定同一個等級。未列出的地點退回到上面的三項設定，未註冊的名稱則永遠不會符合。

Tab 自動補全遵循相同的規則，因此在 `goto` 之後，發送者只會看到他們實際可以被帶去的地點。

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

| 設定         | 管轄什麼                                                                                                                                                                                                |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | `game` 的一個部分：`coin`、`die`、`dice`、`advantage`、`disadvantage`、`pick`、`deck draw`、`deck shuffle`、`deck left`、`teamroll`、`tiebreak`、`last`、`pass`，或 `board` 加其動作，例如 `board move` |

等級刻度與 `goto` 相同，`4` 會對所有人關閉某個部分。Tab 自動補全只提供發送者可以使用的部分。`gameLevels` 與 `goto` 的設定一起位於 `commands` 群組中。

### 資料包指令

*指令*

`<namespace>/commands/*.json`

檔名由你決定，多個檔案會疊加。每個檔案新增一個斜線指令，任何符合 `permission` 的人都能輸入，指令可帶有型別化的參數，使用時執行一個函式。函式以輸入指令的玩家身分執行，其中的指令使用權限等級 2 且沒有聊天輸出；若指令來自主控台或指令方塊，則以伺服器身分執行。指令在伺服器啟動時加入，之後 `/rdplserver reload` 會新增、變更並移除指令，因此新增、變更或刪除檔案時只需重新載入。檔案已不存在的指令會回覆 `The command /<name> is no longer defined by any pack`。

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
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| 鍵                | 必填                                  | 值                   | 預設     | 作用                                                                                                                   |
| ----------------- | ------------------------------------- | -------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------- |
| `name`            | 否                                    | 文字                 | 檔名     | 斜線之後輸入的字：小寫英文字母、數字與底線。其他字元會寫入日誌並忽略該檔案。與另一個指令已使用的名稱重複時也一樣       |
| `runs`            | `runs`、`script`、`scriptFile` 三擇一 | 函式 id              | 無       | 要執行的函式。三者都沒有的檔案會被忽略，日誌會註明。沒有任何資料包提供的函式，每次使用指令時都會寫入日誌               |
| `permission`      | 否                                    | 整數 `0` 至 `4`      | `2`      | 所需的權限等級。`0` 讓每位玩家都能使用，`2` 也允許指令方塊，`3` 為管理員。超出 `0` 至 `4` 的數字會寫入日誌，並改用 `2` |
| `args`            | 否                                    | 物件列表             | 無       | 參數，依輸入的順序排列。見下方                                                                                         |
| `requires`        | 否                                    | 模組 id 列表         | 無       | 除非每一個都已載入，否則略過該檔案。`config:` 與 `file:` 項目的作用與其他地方相同                                      |
| `script`          | `runs`、`script`、`scriptFile` 三擇一 | 文字                 | 無       | 以行內 JavaScript 取代函式來執行。                                                                                     |
| `scriptFile`      | `runs`、`script`、`scriptFile` 三擇一 | 路徑                 | 無       | `scripts/` 之下同一命名空間內的路徑，結尾為 `.js`。                                                                    |
| `side`            | 否                                    | `server` 或 `client` | `server` | `client` 會建立在玩家自己的遊戲中執行的指令，見下方                                                                    |
| `show`、`hide`    | 否                                    | HUD 檔案 ID 清單     | 無       | 僅限 `side` 為 `client`：要顯示或隱藏的 HUD 元素                                                                       |
| `sound`           | 否                                    | 聲音事件 ID          | 無       | 僅限 `side` 為 `client`：要播放的聲音                                                                                  |
| `volume`、`pitch` | 否                                    | 數字                 | `1.0`    | 僅限 `side` 為 `client`：聲音的播放方式                                                                                |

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

參數給得太少，或最後一個參數不是 `text` 而給得太多時，會顯示用法行，例如 `/giveruby [who] [count] [note]`，必填參數用尖括號、選擇性參數用方括號。以 `@` 開頭，或含有 `{ } " \` 或換行的 `string` 或 `text` 值會被拒絕並顯示用法行，因此玩家無法把選擇器或額外的指令文字塞進函式。`number` 以純數字的形式傳入。函式執行前，其中每個 `$(name)` 會逐行被替換為參數的值，以 `$` 開頭的行會去掉該 `$`。指令沒有對應參數的 `$(name)` 保持原樣，且指令載入時日誌會列出它。代入值後無法解析的函式會寫入日誌，且不執行任何東西。

用戶端指令在玩家自己的遊戲中執行，因此任何人都可以使用，`permission` 也不會限制它。它不能使用 `runs`。

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note.pling" }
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

| 鍵        | 必填 | 值           | 預設         | 作用                                                                                                                                               |
| --------- | ---- | ------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | 是   | 指令名稱     |              | 要阻止的指令，不含斜線，例如 `home` 或 `tp`。指令的別名也算在內。沒有名稱的檔案會被忽略。`rdpl` 與 `rdplserver` 無法設防，該檔案會被忽略並寫入日誌 |
| `when`    | 否   | 物件         | 永遠         | 只有在這些條件成立時，防護才阻止指令。與卡片的 [時機](08-game-modes.md#時機) 相同的鍵                                                              |
| `unless`  | 否   | 物件         | 無           | 這些條件成立時，防護放行指令，否則阻止。與 `when` 相同的鍵                                                                                         |
| `message` | 否   | 語言鍵或文字 | 原版權限錯誤 | 以紅色顯示給被阻止的玩家。不含空格且含有點號的文字會被視為語言鍵，其他一律照原樣顯示                                                               |

符合以下情況時指令會被阻止：`when` 成立或未給定，且 `unless` 不成立或未給定。兩個鍵都沒有的檔案會對所有人阻止該指令，且日誌會發出警告。空的 `when` 或 `unless` 會寫入日誌並忽略。防護只作用於玩家：主控台與指令方塊永遠不會被阻止，日誌會記錄每次阻止，並註明檔案、指令與玩家。第一個阻止指令的防護是唯一會發出訊息的防護。對 `unless` 而言，請填寫玩家使用該指令必須符合的條件；對 `when` 而言，則是指令被關閉時的條件。

## 須知

*參考資料*

- CraftTweaker 和 GroovyScript 在 RDPL 之後執行，因此它們的改動仍然優先。
- 配方只在啟動時載入，因此修改配方需要重新啟動，除非 `reload` 設定類別中的 `recipes` 為 `true` 且使用 `/rdplserver reload`。`/reload` 與 `/rdpl reload` 絕不會重新執行配方檔。
- 當兩個資源包對同一事物使用相同名稱時，最後的資源包勝出，日誌會寫著 `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`。
- 會取消的 `mod_event` 或 `hook` 腳本項目，會停止其後的項目，與其他腳本事件的做法相同。`scripts` 設定類別中的 `stopOnCancel`：設為 `false` 時會執行全部項目，只要其中任一個取消，就會取消。
- 儲存在世界自身的資料夾中的函數仍然優先於資源包中的函數，該世界自己的進度也是如此。
- 已經生成的結構會一直保持載入，直到你離開該世界。
- 檔名區分大小寫。如果你檔案的大小寫與遊戲請求的不一致，RDPL 仍會載入它，但會發出警告，因為在 Linux 上它根本找不到。設定的 `packs` 類別中的 `warnOnCaseMismatch` 可關閉這個警告。
- 在 `rdploader` 中放入一個 `pack.png`，即可為資源包設定圖示。沒有的話會顯示 RDPL 的圖示。
- 可以透過 `config/mct_resourcedatapackloader_mixin.cfg` 中的 `rootDirectory` 選項移動或重新命名該資料夾。也可以使用絕對路徑，需要重新啟動。
- 引用裸原版模型的方塊狀態也會繼承原版的材質。`cube_all` 和 `cross` 這類父模型從方塊狀態取得材質，沒有問題。
- `forge_marker: 1` 不支援 multipart，所以藤蔓的方塊狀態必須是普通的原版 multipart，並把材質寫在模型裡。
- Forge 載入畫面以深色繪製，並以本模組的標誌取代 Forge 的標誌。`client` 設定類別中的 `darkSplash` 可恢復 Forge 自己的顏色；無論如何，在 `config/splash.properties` 中手動設定的顏色都不會被改動，且需要重新啟動。

## 遇到問題時

*參考資料*

**首先檢查 `logs/rdpl.log`。** RDPL 所做的一切都記錄在那裡，而不是主紀錄中。進度、戰利品表、配方、函數、結構以及每一項內容都會連同其來源的資源包一併記錄，任何格式有誤的內容都會連同原因一起記錄。

**錯誤會回報給管理員。** 當資源包在載入或執行時造成錯誤（檔案無法解析、腳本執行失敗、配方或戰利品表格式錯誤），每位在線的管理員（權限等級 2 或更高）都會收到一則聊天訊息："<pack> 發生錯誤，詳情請查看 rdpl.log"。離線的管理員會在下次登入時收到。每個資源包在每次重新載入時只回報一次，同樣的訊息也會在伺服器啟動後不久寫入 `logs/latest.log`。訊息說明該查看哪個資源包，`rdpl.log` 則說明錯誤的內容。

**材質和其他資源則不同。** 它們被請求得太頻繁，無法逐一記錄，因此改由 `/rdpl unused` 列出你的資源包中尚無任何內容請求過的檔案。請在遊戲載入完畢後執行。路徑正確的檔案一定會被請求，所以列出的任何檔案通常都是拼寫錯誤，但要記住有些檔案只在需要時才載入，例如你所玩語言之外的其他語言。

**內部沒有 `assets` 目錄的 zip 會被略過，** `rdploader` 中的任何資料夾也一樣，紀錄會對此作出說明。

**`/rdpl which minecraft:textures/blocks/stone.png`** 會準確告訴你是哪個資源包在提供某個檔案，以及它覆蓋了什麼。

**想看每個資源包提供了什麼，** 可在設定的 `packs` 類別中把 `logContents` 設為 `true`。紀錄隨後會列出找到的每個資源包，以及它提供的各類檔案數量。預設為 `false`。

**請求名稱裡帶 `#` 的檔案**，通常意味著模型裡有一個沒人填入的材質變數。同一類別中的 `traceUnresolvedVariables` 會在首次出現這種請求時記錄一份堆疊追蹤，並指出是誰發出的請求。預設為 `false`。

**如果你懷疑是世界生成的加速最佳化在作怪，** 設定 `worldgen` 類別中的 `disableOptimizations` 會停用所有預先生成和生成最佳化，讓你確認其中是否有一項是原因。預設為 `false`，需要重新啟動。

## 額外功能：原版調整

*參考資料*

對原版行為的小改動，每一項都在 `tweaks` 設定類別中開關。

| 選項                   | 預設    | 作用                                                                                      |
| ---------------------- | ------- | ----------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`：失去樹幹的樹葉會在一秒內凋零，而不是等待隨機刻。`false`：樹葉等待隨機刻           |
| `lenientPaths`         | `true`  | `true`：可以在方塊下方製作土徑，並且在其上方放置方塊時土徑仍會保留。`false`：沿用原版規則 |
| `unbreakableSpawners`  | `false` | `true`：生怪磚無法被挖掘或炸毀。`false`：可以如常被挖掘和炸毀                             |
| `modernChestPlacement` | `true`  | `true`：儲物箱的並排方式與 1.13 及之後相同。`false`：儲物箱保持 1.12.2 的擺放方式         |

另外一些位於 `content` 類別而不是 `tweaks`：

| 選項                         | 預設   | 作用                                                                                                  |
| ---------------------------- | ------ | ----------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`    | 原版仙人掌最高能長多高                                                                                |
| `caneMaxHeight`              | `3`    | 原版甘蔗最高能長多高                                                                                  |
| `fluidRules`                 | `true` | `true`：讀取 `fluid_rules/*.json`，為原版水與岩漿附加反應。`false`：不讀取這些檔案                    |
| `fluidReactionsPerChunk`     | `16`   | 一個區塊每個刻可消耗的反應點數。方塊改變消耗 1，函式消耗 4，爆炸消耗 16                               |
| `fluidReactionsPerDimension` | `256`  | 一個維度每個刻可消耗的反應點數，由其所有區塊共享                                                      |
| `fluidWatched`               | `4096` | 每個維度最多監視的流體接觸數，用於被預算推遲的反應，或設定為按間隔重新檢查的反應                      |
| `shovelPaths`                | `true` | `true`：鏟子可將標記為 `behavesAs` path 的方塊變成土徑，潛行時可還原。`false`：鏟子不會從它們製作土徑 |
| `shovelPathBecomes`          | 空     | 鏟子把這些方塊變成什麼，填方塊名稱。留空則為土徑                                                      |
| `shovelPathReverts`          | 空     | 潛行用鏟子時把土徑還原成什麼，填方塊名稱。留空則為泥土                                                |
| `hoeTilling`                 | `true` | `true`：鋤頭可耕標記為 `behavesAs` till 的方塊。`false`：鋤頭不耕它們                                 |
| `hoeTillsInto`               | 空     | 鋤頭把這些方塊變成什麼，填方塊名稱。留空則為農地                                                      |

另有兩項位於其他類別：

| 選項                    | 預設    | 作用                                                                                                                                                                                                         |
| ----------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hideRecipeBookButton`  | `false` | 位於 `client` 類別。`true`：移除物品欄與工作台畫面上的配方書按鈕，並讓配方書面板保持關閉，即使它先前是開啟的。`false`：按鈕保留                                                                              |
| `loadingScreenPercent`  | `true`  | 位於 `client` 類別。`true`：在世界載入畫面顯示出生區域的百分比，這樣首次載入較慢時會顯示進度，而不是一直停在「Building terrain」。`false`：不顯示百分比                                                      |
| `fixTinkersModelErrors` | `false` | 位於 `compat` 類別。`true`：屏蔽 Tinkers' Construct 和 Construct's Armory 為每件工具、部件和護甲輸出的「Could not load material model」與「Could not load multimodel」錯誤。不會改變所用的模型，需要重新啟動 |

**這些會讓位於 Universal Tweaks**，因為它修改的是相同的原版方塊。具體何時讓位，參見 [Universal Tweaks](10-other-mods.md#universal-tweaks)。

**這一切都不會影響資源包。** 這些選項只改變 Minecraft 自己的仙人掌、甘蔗、樹葉和土徑。你的資源包以 `"type": "cane"` 定義的方塊帶有自己的 `growth` 部分，無論安裝了什麼其他內容，它都會長到你設定的高度。`lenientPaths` 還會為使用 `behavesAs` 的資源包方塊解除同樣的限制，Universal Tweaks 不會觸及這一點，因此這一半無論如何都維持開啟。

### 不可破壞的生怪磚

*額外功能：原版調整*

`unbreakableSpawners` 讓生怪磚方塊擁有基岩的數值：不可破壞的硬度，以及無物能夠倖免的爆炸抗性。無論鎬子多好，玩家都無法挖掘它，苦力怕、TNT 或會 `explodes` 的資源包實體也無法將其炸毀。創造模式仍然可以移除它們，正如仍可移除基岩一樣，因此資源包作者永遠不會被鎖在自己的建築之外。它需要重新啟動，因為這些數值是在遊戲完成載入時一次性設定的。

**它針對的是方塊，而不是生怪磚本身。** 沒有針對單一生怪磚的開關。該選項改變的是 `minecraft:mob_spawner` 本身，因此會一次性影響世界中的每一個生怪磚：放置生怪磚的四種原版結構、任何模組放置的生怪磚，以及你自己的資源包放置的生怪磚。

最後一點就是自訂結構的答案。位於你某個 `.nbt` 範本中、由 `imprint` 項目放置的生怪磚，是帶有自己的方塊實體的普通生怪磚方塊，所以選項設為 `true` 時它就被涵蓋了。照常在結構裡放置一個生怪磚，在範本的方塊實體資料中設定它生成什麼，再把 `unbreakableSpawners` 設為 `true`，你地城裡的那一個就和原版的一樣不可破壞。資源包裡無需為此加入任何內容，也沒有辦法只保護你自己的，而讓世界中其餘的維持可破壞。

### 箱子放置

*額外功能：原版調整*

`modernChestPlacement` 讓儲物箱和陷阱儲物箱的放置方式與 1.13 及之後相同。

- 儲物箱只會與其正左側或正右側的單個儲物箱相連，並且只有兩者朝向相同時才會如此。位於另一個儲物箱前方或後方的儲物箱絕不會與其相連。
- 潛行可使新儲物箱維持單個，除非點擊的是單個儲物箱的側面：這時它會與該儲物箱相連，並轉向與其相同的朝向。
- 儲物箱可以緊挨著大型儲物箱放置，並維持為單個，因此可以沿牆擺出一排儲物箱。

每個儲物箱都會記住它的搭檔，所以已放置的儲物箱在重新載入後仍維持成對或單個，漏斗或管道只會填充它所接觸的那個儲物箱，破壞其中一半會使另一半變為單個。在該選項設為 `true` 之前放置的儲物箱，或由世界生成和結構放置的儲物箱，仍像 1.12 一直以來那樣配對。沒有安裝 RDPL 的用戶端仍會把兩個相接的單個儲物箱繪製成一個大型儲物箱，不過開啟時它們是分開的。

## 額外功能：修正 JEI 外掛程式衝突

*參考資料*

有些模組會在提供配方的模組完成初始化之前就查詢 JEI 的配方登錄表，這會使紀錄裡充斥著數以百計無害但惱人的錯誤，並可能悄悄破壞某個模組的 JEI 整合。RDPL 會自動偵測到這種情況並修正通知順序。它適用於 Just Enough Items 和 Had Enough Items。如果兩者都沒有安裝，則什麼也不會發生。

## 額外功能：減少啟動錯誤

*參考資料*

- 引用了沒有任何模組實際註冊過的物品的配方，通常是在模組自己的設定中被停用的內容，會被略過，而不是擲出解析錯誤。數量只會記錄一次。（`skipMissingItems`）
- 獎勵某個後來被腳本移除的配方的進度仍會載入，而不是失敗。它們只是永遠不會解鎖該配方，整組情況會彙總成一行。（`tolerateMissingInAdvancements`）

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](10-other-mods.md)
