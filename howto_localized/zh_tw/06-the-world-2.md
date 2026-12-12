[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](06-the-world-1.md) · [下一頁 →](07-generating-the-world.md)

## 傳送門與閘門

*世界*

`<namespace>/blocks/*.json`

傳送門就是一般的方塊定義，因此適用同樣的路徑規則：檔案路徑即方塊的註冊名稱。

`portal` 方塊帶有一個 `portal` 區段：

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": 12,
    "returnDimension": 0,
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": true,
    "allow": "team",
    "entities": ["minecraft:pig"]
  },
  "variants": { "ruby_portal": { "meta": 0, "hardness": -1, "light": 11 } }
}
```

| 鍵                | 必填 | 值                              | 預設       | 作用                                                                                                                                                                                                                                 |
| ----------------- | ---- | ------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`       | 是   | 整數                            |            | 傳送到的維度                                                                                                                                                                                                                         |
| `returnDimension` | 否   | 整數                            | `0`        | 返回時傳送到的維度，或在 `returnTo` 為 `origin` 而出發地已不存在時作為備用維度                                                                                                                                                       |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`    | `fixed` 總是把你送回 `returnDimension`。`origin` 把你送回來時的維度，地獄與終界也算在內                                                                                                                                              |
| `gate`            | 否   | 閘門名稱                        | 無         | 必須處於開啟狀態才能通過的閘門                                                                                                                                                                                                       |
| `cooldown`        | 否   | 整數，單位為刻                  | `60`       | 同一名玩家再次使用前的冷卻時間                                                                                                                                                                                                       |
| `landing`         | 否   | `surface` 或 `same`             | `surface`  | `surface` 落在最高的實心方塊上。`same` 落在離開時的同一高度（距離按維度縮放的方式換算），落在傳送門周圍挖出的一間帶地板的房間裡                                                                                                      |
| `sameHeight`      | no   | `absolute` or `window`          | `absolute` | 搭配 `landing` `same` 時：`absolute` 會保留你離開時的高度，並限制在抵達世界的地板與天花板之內。`window` 會另外加上抵達世界的地形偏移，適用於陸地比你離開的世界更高或更低的 Rubic 世界                                                |
| `avoidStructures` | no   | boolean                         | `false`    | `true`：抵達點會遠離可重生的結構與地牢位置。`false`：可能落在其中。無論如何，抵達點都不會覆蓋箱子、刷怪方塊或無法破壞的方塊，並且在其傳送門框架會被覆蓋時移開                                                                        |
| `torches`         | 否   | 布林值                          | `false`    | `landing` 為 `same` 且 `platform` 為 `true` 時，兩支火把放在落腳房間的角落。`false`：不放火把                                                                                                                                        |
| `useRange`        | 否   | 整數，單位為格                  | `0`        | 大於 0 時，玩家必須站在傳送門的高度附近，且在這麼多格之內才能使用。`0` 關閉此規則                                                                                                                                                    |
| `mounted`         | 否   | 布林值                          | `true`     | `true`：騎乘著東西的玩家能使用它。`false`：騎乘著東西的玩家不能使用它                                                                                                                                                                |
| `platform`        | 否   | 布林值                          | `true`     | `true`：抵達時建造一個落腳平台。若 `landing` 為 `same`，它就是著陸室的地板。`false`：抵達時不建造平台                                                                                                                                |
| `platformBlock`   | 否   | 方塊名稱                        | 石頭       | 該平台的組成方塊                                                                                                                                                                                                                     |
| `sound`           | 否   | 音效名稱                        | 無         | 通過時播放                                                                                                                                                                                                                           |
| `owned`           | 否   | 布林值                          | `true`     | `true`：只有點燃或建造它的人可以破壞它，且免疫爆炸。`false`：任何人都可以破壞它，且不免疫爆炸                                                                                                                                        |
| `walkIn`          | 否   | 布林值                          | `false`    | 走進方塊即可傳送，就像地獄傳送門那樣。`true`：走進方塊即可傳送，就像地獄傳送門那樣。`false`：需用手使用                                                                                                                              |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone` | 誰可以使用。`owner`：只有點燃或建造它的玩家。`team`：擁有者以及擁有者計分板隊伍中的玩家。`everyone`：任何玩家。沒有記錄擁有者的傳送門，例如以流體點燃的，允許所有人使用。被拒絕的玩家會看到「This portal belongs to another player」 |
| `entities`        | 否   | `players`、`all` 或實體名稱清單 | `players`  | 可以走入的對象。`players`：只有玩家。`all`：所有實體。像 `["minecraft:pig"]` 這樣的清單：玩家與這些實體。玩家以外的實體會忽略 `allow`、`gate` 與騎乘訊息，並在再次通過前等待 `cooldown`                                              |

### 傳送門框架

*傳送門與閘門*

`<namespace>/portalframes/*.json`

檔案路徑即框架的註冊名稱，維度隨後在 `frames` 中引用它。

框架只是玩家需要搭建的圖樣，僅此而已：它說明哪些方塊構成邊緣、洞口在哪裡，卻不說明傳送門通往何處。這是刻意的設計，因為維度是認領框架而非擁有框架，兩個維度可以認領同一個框架。

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| 鍵          | 必填 | 值                                 | 預設       | 作用                                                         |
| ----------- | ---- | ---------------------------------- | ---------- | ------------------------------------------------------------ |
| `name`      | 否   | 字串                               | 檔名       | 日誌中使用的名稱                                             |
| `axis`      | 否   | `vertical`、`horizontal` 或 `both` | `vertical` | 是像地獄傳送門那樣豎立、像終界傳送門那樣平放，還是兩者皆可   |
| `legend`    | 是   | 單一字元對應方塊的物件             | 無         | 各列可以使用的方塊。帶狀態的方塊名稱與其他地方的讀取方式相同 |
| `rows`      | 是   | 字串清單                           | 無         | 圖樣，從最上面一列開始繪製                                   |
| `maxWidth`  | 否   | 整數                               | `21`       | `*` 最寬可拉伸出的洞口寬度                                   |
| `maxHeight` | 否   | 整數                               | `21`       | `*` 最高可拉伸出的洞口高度                                   |

有三個字元不是方塊。`.` 是傳送門所在的洞口，沒有洞口的框架會被拒絕。空格表示框架不在意的格子，因此要畫 L 形的邊框，把角落留空即可。`*` 表示重複：只有 `*` 的一列會依玩家實際搭建的數量重複其上一列，列內的 `*` 則以同樣方式重複它前面的字元。它也可以重複零次，所以把所有 `*` 劃掉後讀到的圖樣就是能夠點亮的最小形態，而上表的最大值則是最大形態。不含 `*` 的圖樣是精確的，玩家必須照樣搭建，不能多也不能少。

豎立的框架不論沿哪條水平軸、朝哪個方向搭建都能被辨識，所以建造者面朝哪個方向都無所謂。平放的框架則四個旋轉方向都能辨識。

**框架能有多大由資源包決定。** `maxWidth` 和 `maxHeight` 是 `*` 能拉伸到的最大洞口，小於它、直到下限之間的任何尺寸都會被接受，因此資源包可以決定它的傳送門最大是原版的 21，還是只有 4。下限是一名玩家的大小：豎立的框架要求洞口至少寬 1、高 2，平放的至少 1 乘 1，永遠達不到這個尺寸的圖樣會在載入時被拒絕並在日誌中留下一行，而不會變成一個沒人能走過去的框架。

**框架能拉伸得越多，尋找的成本就越高。** 列 `*` 與欄 `*` 同時存在，代表要嘗試兩個最大值之內的所有組合，所以兩個方向都能拉伸到 21 的框架就是 441 種圖樣。搜尋會放棄而不是當掉，並在日誌中說明，這就是該調低某個最大值或去掉一處拉伸的訊號。

**沒有任何機制阻止框架使用以打火石點燃的黑曜石，但框架會優先生效。** 框架的偵測發生在物品執行自身作用之前，所以這樣的框架會在原本應出現地獄傳送門的位置開啟資源包的維度。若想保留原版傳送門，請換一種方塊或另一種點火器。

### 用框架開啟維度

*傳送門與閘門*

`<namespace>/dimensions/*.json`

維度透過攜帶 `portal` 區段來經由框架開啟。框架與點燃它的物品共同決定維度，所以同一種框架形狀會因點燃方式不同而通往不同的地方。

```json
{
  "id": 12,
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "ignitedByFluid": "minecraft:water",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "lightGate": "mypack:ruby_gate",
    "allow": "team",
    "entities": "all",
    "cooldown": 60,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "platform": true,
    "sound": "block.portal.travel"
  }
}
```

| 鍵                | 必填 | 值                              | 預設                        | 作用                                                                                                                                            |
| ----------------- | ---- | ------------------------------- | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | 是   | 框架名稱清單                    | 無                          | 開啟該維度的框架                                                                                                                                |
| `ignitedBy`       | 否   | 物品名稱                        | `minecraft:flint_and_steel` | 玩家手持何物來點燃框架                                                                                                                          |
| `ignitedByFluid`  | 否   | 流體方塊名稱                    | 無                          | 流進或停留在框架開口中的流體方塊會點亮傳送門。同時設定 `ignitedBy` 時，兩者任一皆可點亮。省略 `ignitedBy` 時，只有流體能點亮                    |
| `color`           | 否   | 十六進位色碼                    | 白色                        | 傳送門繪製所用的顏色                                                                                                                            |
| `return`          | 否   | `built`、`player` 或 `none`     | `built`                     | 是否提供返程：自動建造、由玩家建造，或完全不提供                                                                                                |
| `returnDimension` | 否   | 整數                            | `0`                         | 返回時傳送到的維度，或出發地已不存在時的備用維度                                                                                                |
| `returnTo`        | 否   | `fixed` 或 `origin`             | `fixed`                     | `origin` 把你送回來時的維度，地獄與終界也算在內                                                                                                 |
| `gate`            | 否   | 閘門名稱                        | 無                          | 必須處於開啟狀態才能通過的閘門                                                                                                                  |
| `lightGate`       | no   | gate name                       | none                        | 點燃框架的玩家必須能打開此閘門，否則框架不會點燃。設有 `lightGate` 的維度無法由 `ignitedByFluid` 點燃，因為流體沒有可供檢查的玩家               |
| `cooldown`        | 否   | 整數，單位為刻                  | `60`                        | 同一名玩家再次通過前的冷卻時間                                                                                                                  |
| `landing`         | 否   | `surface` 或 `same`             | `surface`                   | `same` 落在離開時的高度，位於帶地板的房間裡                                                                                                     |
| `sameHeight`      | 否   | `absolute` 或 `window`          | `absolute`                  | 搭配 `landing` 的 `same`：`absolute` 會保持離開時的高度，並限制在抵達世界的地板與天花板之間。`window` 還會加上其地形偏移                        |
| `avoidStructures` | 否   | 布林值                          | `false`                     | `true`：抵達點會遠離會重生的結構與地城地點。抵達的框架絕不會覆蓋箱子、刷怪箱或不可破壞的方塊，而是會移開                                        |
| `torches`         | 否   | 布林值                          | `false`                     | `landing` 為 `same` 且 `platform` 為 `true` 時，房間裡放兩支火把。`false`：房間裡不放火把                                                       |
| `useRange`        | 否   | 整數，單位為格                  | `0`                         | 大於 0 時，玩家必須站在傳送門高度附近才能使用                                                                                                   |
| `mounted`         | 否   | 布林值                          | `true`                      | `true`：騎乘著東西的玩家能使用它。`false`：騎乘著東西的玩家不能使用它                                                                           |
| `platform`        | 否   | 布林值                          | `true`                      | `true`：抵達時建造著陸平台。`false`：抵達時不建造平台                                                                                           |
| `platformBlock`   | 否   | 方塊名稱                        | 石頭                        | 該平台的組成方塊                                                                                                                                |
| `sound`           | 否   | 音效名稱                        | 無                          | 通過時播放                                                                                                                                      |
| `owned`           | 否   | 布林值                          | `false`                     | `true`：只有點燃它的人可以破壞它，且免疫爆炸。`false`：任何人都可以破壞它                                                                       |
| `allow`           | 否   | `owner`、`team` 或 `everyone`   | `everyone`                  | 誰可以使用。`owner`：只有點燃它的玩家。`team`：擁有者以及擁有者計分板隊伍中的玩家。`everyone`：任何玩家。沒有記錄擁有者的傳送門允許所有人使用   |
| `entities`        | 否   | `players`、`all` 或實體名稱清單 | `players`                   | 可以走入的對象。`players`：只有玩家。`all`：所有實體。像 `["minecraft:pig"]` 這樣的清單：玩家與這些實體。玩家以外的實體會忽略 `allow` 與 `gate` |

洞口中的方塊不必由資源包編寫。帶有 `portal` 區段的維度會獲得一個專屬方塊，名為 `<namespace>:portal_<dimension>`，使用遊戲內建的傳送門材質並依 `color` 著色，走進去即可傳送而無須手動使用，且無法破壞。顏色會與材質相乘，原理與 `tintindex` 相同，所以 `#C77DFF` 保留了地獄的紫色，而 `#4CFFB0` 會讓它變成毒綠色。若想要完全不是原版材質的傳送門，請自行編寫一個一般的 `portal` 方塊，搭配自己的模型，以及用[像素圖](03-blocks-and-items-1.md#以像素圖編寫的材質)繪製的材質，其中 `tint` 可以在兩種顏色之間漸變。

`return` 決定另一側會發生什麼。`built` 會依玩家搭建的尺寸立起同樣的框架並將其點亮，這與原版的行為一致。`player` 不會建造任何東西，但允許在那邊點亮同樣的框架，因此回家的路需要自己去找並自己搭。`none` 則完全拒絕在該維度中點亮該框架，這趟旅程只能單程。

**一個框架，多個維度。** 框架與點燃它的物品這一組合決定了維度，所以同一個 `standing_gate`，用打火石點燃與用資源包自己的點火器點燃，會開啟兩個不同的地方，各有各的顏色。`ignitedByFluid` 也適用同樣的規則：兩個維度不能以相同的液體認領同一個框架。兩個維度認領同一個框架*且*同一個物品是資源包的錯誤：第二個會被拒絕並在日誌中說明，而不是悄悄讓其中一個勝出。

破壞框架的任何一個方塊都會使傳送門熄滅，與原版一樣。

### 閘門

*傳送門與閘門*

`<namespace>/gates/*.json`

檔案路徑即閘門的註冊名稱，傳送門隨後在 `gate` 中引用它。

沒有 `dimension` 的閘門也能隱藏天體，而在 1.12.2 中，閘門之後的星球會在 Galacticraft 的星球地圖上被拒絕。

此處一次列出所有鍵。實際的檔案只寫需要的鍵。

```json
{
  "dimension": 12,
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "holdIn": "contents",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "unmanned": "global",
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "environments": ["mypack:ruby_calm"],
  "seasons": ["summer", "autumn"],
  "seasonsIn": "mypack:ruby_realm",
  "stations": true,
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

沒有人搭乘的火箭送往發射控制器時，包括貨運火箭，會以 `unmanned` 判定；有玩家搭乘的火箭則以該玩家判定。

| 鍵                | 必填 | 值                             | 預設                             | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ---- | ------------------------------ | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | 否   | 整數                           | 無                               | 它守衛的維度。沒有該鍵的閘門不守衛任何維度，只鎖住指定它的[傳送通道](03-blocks-and-items-1.md#傳送通道)                                                                                                                                                                                                                                                                                                                                               |
| `name`            | 否   | 字串                           | 檔名                             | 顯示給玩家                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `scope`           | 否   | `player`、`global`、`team`     | `player`                         | 一次針對一名玩家、針對整個世界，還是針對開啟者的整個隊伍（隊伍指資料包 `<namespace>/teams` 資料夾中的一方；玩家可透過列在該方的 `players` 中、使用 `/rdpl team join <名稱>`（該方將 `joinable` 設為 false 時除外）、單獨使用 `/rdpl team join` 加入 `balance` 中人數最少的一方，或經 `picks` 抽取加入，見 [隊伍](08-game-modes.md#誰會加入)）                                                                                                         |
| `teamless`        | 否   | `player`、`refuse`             | `player`                         | 範圍為 `team` 時，不屬於任何隊伍的玩家如何處理：單獨為其解鎖，或拒絕通過                                                                                                                                                                                                                                                                                                                                                                              |
| `open`            | 否   | 布林值                         | `false`                          | `true`：一開始就處於開啟狀態。`false`：一開始處於關閉狀態                                                                                                                                                                                                                                                                                                                                                                                             |
| `unlock`          | 否   | 物件                           |                                  | 用什麼來開啟。見下文                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `unlockedMessage` | 否   | 字串                           | `%dim% is now open`              | 開啟時顯示                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `blockedMessage`  | 否   | 字串                           | `You need %item% to enter %dim%` | 拒絕時顯示                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `safeReturn`      | 否   | 布林值                         | `false`                          | `true`：被擋下的返程仍會降落在安全的地方，而不是被拒絕。`false`：被擋下的返程會被拒絕                                                                                                                                                                                                                                                                                                                                                                 |
| `unmanned`        | 否   | `allow`、`refuse`、`global`    | `allow`                          | 沒有玩家搭乘的火箭飛入此閘門的 `dimension` 時會得到的結果：`allow` 允許其通過，`refuse` 一律將其送回，`global` 會將其送回，除非閘門對整個世界開放（`open`，或以範圍 `global` 開啟；在 `player` 或 `team` 閘門上，等同於 `open`）。被送回的火箭與有人搭乘的火箭一樣會遺失。Galacticraft、Extra Planets 與 GalaxySpace 的火箭（第 6 階、多座位與自訂貨運火箭）都以此方式判定。請見 [Galacticraft 火箭](05-creatures-and-hazards-1.md#galacticraft-火箭) |
| `requires`        | 否   | 模組 id 或資源包命名空間的清單 | 無                               | 除非全部存在，否則略過此閘門                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `portalBlocks`    | 否   | 方塊名稱清單                   | 所有傳送門                       | 將閘門限定於這些傳送門方塊，讓一個維度可以同時有受守衛的門與開放的門                                                                                                                                                                                                                                                                                                                                                                                  |
| `stayMinutes`     | 否   | 整數                           | 無                               | 在閘門的 `dimension` 中可停留的時間，以分鐘計。玩家在該維度中時逐秒倒數，並隨玩家保存於登出與重新啟動之間。用盡後玩家會被送出，且在額度恢復之前（見 `stayReset`），再次進入該維度的嘗試會被擋回。需要 `dimension`；沒有 `dimension`，或值為 0 以下，日誌會說明，且該閘門沒有額度                                                                                                                                                                      |
| `stayReset`       | 否   | `never`、`day`、`visit`        | `never`                          | 已用時間何時恢復。`never`：不恢復。`day`：每個新的主世界日開始時。`visit`：每次玩家離開該維度後，因此每次造訪都以完整額度開始。其他任何字都會寫入日誌，並改用 `never`                                                                                                                                                                                                                                                                                 |
| `stayMessage`     | 否   | 字串                           | `%dim%: %time% left`             | 額度減少時顯示在動作列上。`%dim%` 為閘門的 `name`，`%time%` 為剩餘的分與秒，例如 `0:30`                                                                                                                                                                                                                                                                                                                                                               |
| `stayWarn`        | 否   | 整數列表                       | `[60, 30, 10, 5, 4, 3, 2, 1]`    | 剩餘秒數達到這些值時顯示 `stayMessage`。空列表表示永不顯示。不是數字的項目會被略過                                                                                                                                                                                                                                                                                                                                                                    |
| `onExpire`        | 否   | 物件                           | 無                               | 額度用盡時會發生什麼。見下方                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments`    | 否   | 環境名稱清單                   | 無                               | 除非玩家所在位置有其中一個 [環境](06-the-world-1.md#環境) 生效，否則閘門會拒絕通過。每次檢查閘門時都會讀取。空白或不存在：不檢查。在玩家所在的維度中讀取                                                                                                                                                                                                                                                                                              |
| `seasons`         | 否   | 季節名稱清單                   | 無                               | 除非目前季節是其中之一，否則閘門會拒絕通過。空白或不存在：不檢查。在玩家所在的維度中讀取，或在 `seasonsIn` 指定的維度中讀取                                                                                                                                                                                                                                                                                                                           |
| `seasonsIn`       | no   | dimension name                 | the player's dimension           | 僅與 `seasons` 搭配使用：讀取季節時鐘的資料包維度，例如 `mypack:ruby_realm`。環境一律依玩家所站之處讀取                                                                                                                                                                                                                                                                                                                                               |
| `stations`        | 否   | 布林值                         | `false`                          | `true`：閘門也會守護其 `dimension` 的[太空站](06-the-world-1.md#太空站)，其維度 id 會在建造太空站時產生。`false`：只守護其自身的維度。需要 `dimension` 與 Galacticraft                                                                                                                                                                                                                                                                                |
| `dropOnLeave`     | 否   | `true` 或物件                  | 無                               | 標記玩家在該維度中取得的物品，並在其離開時丟棄。`true` 採用下方所有預設值。需要 `dimension`；沒有 `dimension` 時日誌會說明，且不標記任何東西                                                                                                                                                                                                                                                                                                          |
| `when`            | 否   | 物件                           | 無                               | 與卡片 `when` 相同寫法的條件，於玩家嘗試通過時檢查。其 `script` 成員（`script` 或 `scriptFile`，搭配 `args` 與 `include`）在腳本回傳假值時拒絕玩家通過。執行失敗的腳本不會拒絕任何人                                                                                                                                                                                                                                                                  |

`unlock` 接受：`hold`（必須持有的物品）、`holdIn`（`inventory`，即預設值，或 `contents`：設為 `contents` 時，即使物品位於玩家所攜帶的背包或其他容器物品內，而不只是散放在物品欄中，也會計算在內）、`consume` 搭配 `consumeCount`（`1`）、`craft`（必須已合成過的物品）、`smelt`（從熔爐中取出的物品）、`pickup`（從地上撿起的物品）、`use`（在空中或方塊上右鍵使用的物品）、`advancement`，以及 `killed`（實體名稱，或 `#monster` 這類種類、`team:<team>` 或 `tag:<tag>`，例如 `"killed": "tag:boss"`；誰擊殺了其中一個，閘門就為誰開啟，因此頭目可以掌握通往一個世界的鑰匙），搭配 `killedCount`（`1`，一隻不夠時使用），依範圍設定按每名玩家或整個世界累計。`killedRank`（生物等級名稱）只計入該等級生物的擊殺；單獨使用（不搭配 `killed`）時，則計入該等級任何生物的擊殺。加上 `killedDrops`（物品名稱）後，計入的擊殺會讓該物品掉在擊殺者腳邊，而不是開啟閘門，並且重新開始計數，因此鑰匙可以再次取得，並交給從未參與戰鬥的人；對同一物品設定 `hold` 或 `consume` 即可讓它成為鑰匙。`%item%`、`%mob%` 與 `%dim%` 會自動填入。生物掉落的鑰匙在這裡不需要特別處理：讓生物掉落該物品，並以 `hold` 或 `consume` 設定條件即可。`team`，以及搭配 `scoreAtLeast` 的 `objective`，會為屬於該計分板隊伍，且在該目標中的分數至少達到該值的玩家開啟閘門，與卡片 `when` 的條件相同；兩者也可單獨使用。`notTeam`、`anyTeam`、`tag` 與 `scoreOf` 在這裡同樣可用，如同配方鎖：`team` 可以是一個名稱或清單，`notTeam` 指定玩家不得加入的隊伍，`anyTeam`（`true`）要求玩家必須屬於某個隊伍，`tag` 要求具備所有給定的計分板標籤，而 `scoreOf` 設為 `team` 時會讀取玩家所在隊伍的列。這些條件會在玩家通過時檢查，然後閘門會依其範圍如其他解鎖方式般開啟。範圍為 `team` 時，解鎖歸開啟者的隊伍所有：隊伍中的每個人都能通過，包括之後才加入的玩家；不屬於任何隊伍的玩家只會為自己解鎖。`teamAndScore` 決定這兩項如何計算：`alone`（預設）讓它們可以單獨開啟閘門，而 `with` 則將它們變成額外條件，使閘門只有在另一個解鎖鍵達成，且玩家同時屬於該隊伍並達到該分數後才會開啟。`killedTally` 設為 `team` 時，擊殺者所屬隊伍的每次擊殺都會共同計入 `killedCount`，而不是各自計算（`player`，預設）；不屬於任何隊伍的擊殺者仍會單獨計算。`teamless` 設為 `refuse` 時，範圍為 `team` 的閘門會拒絕不屬於任何隊伍的玩家，而不是讓其只為自己解鎖（`player`，預設）。

`unlock` 也接受 `worn`，即玩家必須穿著的物品名稱：在護甲欄中，或安裝了 Baubles 時在任何 Baubles 欄位中。不帶 metadata 的名稱表示 metadata 0。帶有 metadata 的名稱（例如 `"mypack:ruby_ring:1"`）需要該 metadata，`:*` 則接受任何 metadata。玩家穿著時，閘門即為其開啟。預設情況下，穿著該物品通過傳送門或傳送通道，也會像其他解鎖一樣，為其在範圍內永久開啟閘門。把 `unlock` 中的 `each` 設為 `true` 可關閉此行為：每次都必須穿著該物品，不會記住任何東西，脫下後閘門會再次關閉。當 `worn` 是閘門唯一的條件時，`blockedMessage` 中的 `%item%` 會顯示該物品的名稱。不存在的物品名稱會寫入日誌，此時穿著它無法開啟閘門。沒有 `worn` 的 `each` 會寫入日誌，且不起任何作用。

```json
{
  "dimension": 12,
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` 也接受 `data`，即一個同步值檢查或其列表，寫法與[同步資料](05-creatures-and-hazards-1.md#同步資料)相同。它不會開啟閘門：它是每次玩家嘗試通過時都會再次檢查的額外條件，因此即使閘門已開啟，或玩家已經解鎖，只要檢查失敗，仍會以 `blockedMessage` 把玩家擋回。

**時間額度。** `onExpire` 接受以下的鍵。其腳本成員的用法與[任何定義中的腳本](09-control-1.md#任何定義中的腳本)相同。

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| 鍵           | 必填 | 值                              | 預設                       | 作用                                                                                                                                                                                                               |
| ------------ | ---- | ------------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `exit`       | 否   | 布林值                          | `true`                     | `true`：把玩家送回其床邊，或主世界的世界出生點。玩家會先下載具，載具箱子中的物品也會一起帶走。`false`：不移動玩家。移動失敗時日誌會發出警告                                                                        |
| `function`   | 否   | 函式 ID                         | 無                         | 在訊息之後，以該玩家身分執行此函式                                                                                                                                                                                 |
| `script`     | 否   | JavaScript 文字                 | 無                         | 行內腳本，於時間額度用盡時以該玩家身分執行，在訊息與 `function` 之前。回傳 `"cancel"` 的腳本會讓玩家留在該次停留的剩餘時間內：不會被送出，訊息與 `function` 都不會執行。執行失敗的腳本會寫入日誌，且不產生任何改變 |
| `scriptFile` | 否   | 位於 `scripts/` 下的 `.js` 檔案 | 無                         | 與 `script` 相同地執行，但來源是資源包中的檔案。`script` 與 `scriptFile` 二擇一，不可兩者都給                                                                                                                      |
| `args`       | 否   | 物件                            | 無                         | 以 `args` 傳給腳本                                                                                                                                                                                                 |
| `include`    | 否   | 檔案或檔案清單                  | 無                         | 位於 `scripts/` 下的 `.js` 檔案，先於腳本執行，與腳本位於同一範圍                                                                                                                                                  |
| `message`    | 否   | 字串                            | `Your time in %dim% is up` | 時間額度用盡時顯示在動作列上，玩家在額度用盡時每次嘗試進入也會再次顯示。`%dim%` 為閘門的 `name`。留空則不顯示任何東西                                                                                              |

**留下的戰利品。** 使用 `dropOnLeave` 時，玩家在該維度中撿起、合成、熔煉或從容器取出的物品會被標記。玩家離開該維度時，身上每件被標記的物品都會掉在其站立的位置，之後有短暫延遲才能再次撿起，並顯示 `message`。放在界伏盒或其他物品容器中的被標記物品也會計入，而運載被標記物品的船或礦車無法離開。被標記的物品在被丟棄之前帶有一個標籤，因此不會與未標記的物品堆疊。死亡時若開啟了 `keepInventory`，玩家身上被標記的物品會掉在死亡的位置。玩家攜帶的物品指物品欄、護甲與雙手，以及其所騎載具上的箱子；安裝了 Baubles 時，還包括 Baubles 所佔用的欄位。`dropOnLeave` 接受以下的鍵。

| 鍵           | 必填 | 值           | 預設                           | 作用                                                                                                                     |
| ------------ | ---- | ------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------ |
| `keep`       | 否   | 物品名稱清單 | 無                             | 永遠不會被標記的物品，寫成 `modid:name`，且不論損耗值都會比對該物品。不是已知物品或沒有 `modid:` 的名稱會寫入日誌並忽略  |
| `enderChest` | 否   | 布林值       | `true`                         | `true`：離開時，玩家終界箱中被標記的物品也會被丟棄。`false`：它們留在箱中。開啟 `keepInventory` 的死亡永遠不會丟棄終界箱 |
| `message`    | 否   | 字串         | `Loot from %dim% stays behind` | 至少丟棄一件物品時顯示在動作列上。`%dim%` 為閘門的 `name`，`%count%` 為物品數量。留空則不顯示任何東西                    |

**傳送通道用的閘門。** [傳送通道](03-blocks-and-items-1.md#傳送通道)在 `gate` 中指定一個閘門，在該閘門對玩家開啟之前一直對其鎖定，範圍、解鎖規則與訊息和傳送門相同。為同一網路的所有傳送通道指定同一個閘門，就能把整個網路當作一體鎖上。要透過在傳送通道處消耗物品來開啟閘門，請把該傳送通道方塊列入 `portalBlocks`，並給閘門設定 `consume` 物品。下面這個閘門沒有 `dimension`，傳送通道方塊用 `"gate": "mypack:northgate_network"` 指定它：

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` 對沒有維度的閘門顯示 `-`。

## Rubic 世界

*世界*

`terrain` 設定中的 `rubicWorld` 會把維度的世界重建為 16×16×16 的立方體，而不是 256 格高的區塊柱，因此它的底部和頂部可以位於資源包指定的任何位置。地形生成本身沒有改變：原版的生成器和其他模組的世界生成照常運作，產生相同的陸地，只是在它的上方和下方多了世界。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "worldMinHeight": -1024,
    "worldMaxHeight": 1024,
    "rubicWorldDimensions": [0, -1],
    "rubicWorldDimensionsAreBlacklist": false,
    "terrainOffset": 0
  }
}
```

所有鍵都在 `terrain` 群組中，與其他設定一樣寫在世界範本的 `settings` 區塊內：

| 鍵                                 | 值                  | 預設    | 作用                                                                                                                                                              |
| ---------------------------------- | ------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rubicWorld`                       | 布林值              | `false` | `true`：使用 Rubic 世界。`false`：不使用                                                                                                                          |
| `worldMinHeight`                   | 整數，16 的倍數     | `-64`   | 世界底部                                                                                                                                                          |
| `worldMaxHeight`                   | 整數，16 的倍數     | `320`   | 世界頂部                                                                                                                                                          |
| `rubicWorldDimensions`             | 整數清單            | 空      | 哪些維度成為 Rubic 維度。留空代表所有維度                                                                                                                         |
| `rubicWorldDimensionsAreBlacklist` | 布林值              | `false` | `true`：把清單視為要排除的維度。`false`：清單列出的維度會使用 Rubic 世界                                                                                          |
| `terrainOffset`                    | 整數，16 的非負倍數 | `0`     | 將整個原版地形視窗向上平移。適用於一般的分層預設組合：設為 `272` 的平坦世界，其地表約在 y 275，高於原版的世界頂部。預設組合要求的裝飾與結構仍會在未平移的高度生成 |

**高度。** `worldMinHeight` 必須低於 `worldMaxHeight`，兩者都必須是 16 的倍數，並且都要在設定中 `rubicHeightLimit` 允許的範圍內（預設上下各 `4096` 格；僅限設定，絕不是資源包的鍵）。否則會被拒絕並在日誌中留下一行，世界將以 `-64` 到 `320` 建立。高度是有代價的：每 16 格就是每根區塊柱中多出的一個立方體，所以記憶體、磁碟和預先生成時間都隨之增加，`rubicHeightLimit` 的設定註解中列出了具體數字。

**地形視窗。** 維度自身的生成器保有自己的高度，主世界為 256 格，而 `terrainOffset` 平移的正是這個視窗。`worldMinHeight` 和 `worldMaxHeight` 只會在視窗的周圍增加空間，絕不會在視窗內部。抬高頂部並不會抬高陸地，只是增加天空；降低底部也不會加深生成器挖出的洞穴，只是增加深層世界。海平面同樣位於視窗之內，所以它會隨 `terrainOffset` 一起移動，並且由世界類型決定，而不是由任何 Rubic 鍵決定。要讓地表在世界中更高，請提高 `terrainOffset`。要在其上方或下方留出更多空間，請調整高度。視窗之外的每個立方體仍然會在每根區塊柱中生成並計算光照，所以更高的頂部無論上面有沒有東西填充，都要花費預先生成時間，而一旦 `skyStone` 填充了它，還要額外占用記憶體和磁碟。

**平移後的視窗對其他模組的影響。** 人口生成（population）是以區塊柱為單位執行，因此模組註冊的每個生成器仍然是每個區塊執行一次，座標不會被轉換。改變的是它自己的運算落在哪裡。向世界詢問地面在哪裡的生成器，不論是透過最高的實心方塊還是降水高度，都會跟隨平移後的地形：兩者皆能辨識 Rubic，涵蓋樹木、花朵和大部分裝飾。計算絕對高度的生成器，例如常見的「y 小於 64 的隨機高度」礦石模式，仍會在該高度寫入，而平移之後，那裡是遠在陸地之下的填充層或深層世界。海平面同樣不會被平移，所以以它為判斷依據的生成器讀到的是未平移的數字。這些寫入也會落在人口生成所載入的立方體之外，並在區塊柱生成人口時帶入它們自己的立方體。較大的 `terrainOffset` 適合自行描述生成的資源包，而不是疊加在另一個資源包的世界生成之上。若只是要多一些空間，往深處擴展的成本較低：視窗之下有一個完整的生成器，擁有自己的石頭、洞穴、礦脈、含水層和地城，並讓地表維持在其他所有生成器假設的高度，而視窗之上的空間是資源包必須自行布置的景觀。

**Galacticraft 著陸。**在 rubic 世界中，Galacticraft 著陸器、降落傘與降落箱抵達的高度（900、250 與 220 格）會由 `terrainOffset` 提高，而這些高度以及維度自身的 `landingHeight` 都會保持在世界頂部以下 8 格，因此玩家絕不會落在世界上方或偏移的地形範圍之內。

**每個存檔決定一次。** 維度是否為 Rubic 維度及其高度，會在第一次載入時寫入存檔，並從此固定：Rubic 世界即使移除資源包仍然是 Rubic 世界，其高度之後也無法更改。主世界以外的維度沿用主世界的高度。既有的 Anvil 陸地不會被轉換，Rubic 將陸地存放在它自己的 `region2d`/`region3d` 檔案中，所以已經以 Anvil 格式生成過的維度會重新開始生成地形。請只對新世界啟用。

**排除維度。** 未列在 `rubicWorldDimensions` 的維度會在同一個存檔中保持一般的 Anvil 世界，Rubic 與 Anvil 維度可以自由混用。對於生成器直接寫入區塊內部、而不經過一般人口生成流程的維度，這是正確的做法。不論清單為何，伺服器類別被其他模組取代的世界會被略過，並在日誌中留下一行說明。

**視窗之外的空間。** 生成器自身的範圍保持其一般的形態，Rubic 世界在其周圍增加的空間，會用該範圍終止處的方塊填充：主世界下方是石頭，上方是空氣。頂部以基岩封住的維度，尤其是地獄，被視為封閉，所以它上方的空間保持為空，而不是塞滿屋頂之下的地獄石。屋頂本身不受影響。`deepStone` 指定視窗下方空間的方塊，`skyStone` 指定視窗上方空間的方塊。

**CubicChunks。** 不支援同時執行兩者。安裝了 CubicChunks 而資源包要求 `rubicWorld` 時，載入會停止並顯示訊息：請移除 CubicChunks，或從資源包中拿掉 `rubicWorld`，讓 CubicChunks 來建立世界。

### 將世界遷移到 CubicChunks 及遷回

*Rubic 世界*

**檔名。** Rubic 世界把它的區塊柱存放在 `region2d/<x>.<z>.2rdr`，把它的立方體存放在 `region3d/<x>.<y>.<z>.3rdr`。超出區域檔案容量的項目會放進旁邊的資料夾，名稱為檔名加上 `.ext`。在這些名稱出現之前建立的世界使用 `.2dr` 和 `.3dr`：維度載入時，模組會自行重新命名這些檔案和資料夾，每個維度留下一行日誌，所以較舊的世界不需要手動處理。

**開啟的區域檔案。** `chunks` 設定類別中的 `regionCacheLimit` 限制 Rubic 世界同時保持開啟的區域檔案數量，最大 `8192`。每個開啟的檔案大約占用 16 kB 記憶體和一個檔案控制代碼，而玩家在一般視距下會用到約三十個，因此繁忙的世界需要數百個。模組會在 64 與該上限之間自行調節：堆積記憶體寬裕時多保持一些，吃緊時就放掉一些檔案，並且從不會要求超過機器所允許的開啟檔案上限的四分之一。預設值 `0` 把上限交給模組決定。

**開啟 CubicChunks 世界。** 當資源包要求 `rubicWorld`，而正在開啟的世界被標記為 CubicChunks 世界時，模組會在動手之前先詢問，方式與 Forge 詢問缺少的註冊項目相同：單人遊戲中是確認畫面，專用伺服器上是主控台訊息，以 `/fml confirm` 或 `/fml cancel` 回答，或事先以 `-Dfml.queryResult=confirm` 指定。選擇是，Forge 的世界備份會以 zip 寫入 saves 資料夾，世界就地轉換為 Rubic 世界，然後繼續載入。選擇否，載入會停止，世界不會有任何更動。

**轉換器。** 同樣的轉換及其反向轉換，也可以在遊戲之外執行。儲存庫附有 [`scripts/convert_rubic_world.py`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/scripts)，可將 Rubic 世界轉成 CubicChunks 世界，或將 CubicChunks 世界轉成 Rubic 世界。它需要 Python 3，除此之外不需要任何東西。請先關閉遊戲並備份世界，再看過試跑結果之後才正式執行。

```
python3 scripts/convert_rubic_world.py to-cubic "saves/My World" --dry-run
python3 scripts/convert_rubic_world.py to-cubic "saves/My World"
```

| 引數             | 作用                                    |
| ---------------- | --------------------------------------- |
| `to-cubic`       | Rubic 世界變成 CubicChunks 世界         |
| `to-rubic`       | CubicChunks 世界變成 Rubic 世界         |
| `<world folder>` | 存檔資料夾，即包含 `level.dat` 的那一個 |
| `--dry-run`      | 列出每項變更，但不做任何變更            |

**它會變更什麼。** 在每個維度中，區域檔案及其 `.ext` 資料夾改用另一方的名稱（Rubic 用 `.2rdr` 和 `.3rdr`，CubicChunks 用 `.2dr` 和 `.3dr`），`data/rdplRubicData.dat` 變成 `data/cubicChunksData.dat`，或反過來，高度保持不變，儲存格式和相容性生成器則改為另一個模組所用的名稱。最後，`level.dat` 和 `level.dat_old` 中的標記會在 `isRubicWorld` 與 `isCubicWorld` 之間互換。立方體和區塊柱本身不會被重寫。

**它會拒絕什麼。** `level.dat` 標記與所要求方向不符的世界、另一個模組沒有的儲存格式或相容性生成器，以及目標已存在的重新命名。拒絕不會變更任何東西，被中斷的執行可以重複進行。

**什麼不會被帶過去。** 轉換後的世界只保留兩個模組都能理解的內容。資源包定義的方塊和維度在純 CubicChunks 下並不存在，而且兩個模組都會為對方儲存的立方體重新計算光照。

### 立方體串流載入

*Rubic 世界*

**立方體串流載入。** 五個 `chunks` 鍵決定立方體如何送達玩家，以及何時再次釋放。它們只在 Rubic 世界中起作用，預設值就是該子系統調校時所用的數值，所以不去動它們的資源包不會付出任何代價。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "verticalCubeLoadDistance": 8,
    "cubesSentPerTick": 649,
    "cubeGenMillisPerRound": 50,
    "cubeGCInterval": 200,
    "forcedColumnCubeRange": [-4, 12]
  }
}
```

| 鍵                         | 值                     | 預設   | 作用                                                                                                                                                                                          |
| -------------------------- | ---------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `verticalCubeLoadDistance` | 整數，單位為立方體     | `8`    | 區塊載入票證在玩家上方和下方各保持載入多少個立方體。同名的視訊設定滑桿是用戶端自己的視距，由遊玩的人而不是資源包設定                                                                          |
| `cubesSentPerTick`         | 整數，單位為立方體     | `649`  | 一個刻內最多可以傳送給玩家多少個立方體。調高它能更快填滿視野範圍，但會讓每個刻的封包變大；封包仍會在 1024 個立方體或 512 KB 時拆分，以先到者為準                                              |
| `cubeGenMillisPerRound`    | 整數，單位為毫秒       | `50`   | 一個刻最多可以花多久生成玩家正在等待的立方體                                                                                                                                                  |
| `cubeGCInterval`           | 整數，單位為刻         | `200`  | 無人觀看的立方體多久釋放一次                                                                                                                                                                  |
| `forcedColumnCubeRange`    | 兩個整數，單位為立方體 | 未設定 | 區塊載入票證為某一列強制載入時，在沒有玩家觀看該列期間保持的最低和最高立方體 Y 值，例如伺服器重啟後或其擁有者不在時的 FTB 區塊載入器。未設定時該處不保持任何立方體。每個票證最多 400 個立方體 |

**用戶端。** 視訊設定新增一個垂直彩現距離滑桿，是彩現距離的垂直版本（設定中的 `verticalCubeLoadDistance`，屬於遊玩的人）。`terrain` 群組中的其他一切，包括預先生成、世界物理、出生點和邊界，對 Rubic 世界一律照常適用。

## 深層世界

*世界*

另外九個 `terrain` 鍵會用現代風格的生成來填充 Rubic 世界在原版地形視窗周圍開闢出的空間。它們只在 Rubic 世界中起作用：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "worldMinHeight": -64,
    "worldMaxHeight": 1024,
    "deepStone": "mypack:slate",
    "skyStone": "minecraft:end_stone",
    "skyShape": "islands",
    "skyIslands": 0.05,
    "skyThickness": 3.0,
    "skyHeights": [400, 800],
    "noiseCaves": "world",
    "deepRavines": true,
    "oreVeins": ["minecraft:iron_ore,,mypack:slate@1,-56,20"]
  }
}
```

| 鍵             | 值                                             | 預設      | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------- | ---------------------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `deepStone`    | `namespace:block`，中繼值寫成 `@meta`          | 無        | 視窗下方的世界所用的方塊，例如資源包自己的深板岩。它會在視窗最低的八層中融入視窗的石頭，就像現代版本融合深板岩的方式                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `skyStone`     | `namespace:block`，中繼值寫成 `@meta`          | 無        | 視窗上方的世界在其表面之下所用的方塊，由與雕刻下方深層世界相同的雜訊塑造成浮空陸地，所以下面是洞穴的地方，上面就是島嶼。留空則讓視窗上方的空間保持為空，一如既往。陸地帶有區塊柱自己的地表，頂層方塊及其下三層取自生態域，所以主世界的島嶼讀起來是草方塊覆在泥土上，再覆在這個方塊上。生態域或洞穴區域可以指定自己的 `skyStone`、`skyIslands` 和 `skyThickness`，所以一個高度帶或一個區域可以擁有自己的島嶼，逐區塊柱解析，區域優先於高度帶，高度帶優先於生態域。這些島嶼本身也會被裝飾：視窗上方的每個立方體都會針對該立方體內的表面執行生態域自己的地物，所以樹木、草、花、蘑菇、甘蔗和各種斑塊落在島嶼上，而不是像原版那樣散布在整根區塊柱上，而上方的生態域高度帶會以自己的數量進行裝飾。生態域自己的附加內容也會在那裡執行，而不只是共用的那些：沙漠水井、叢林西瓜、黑森林濃密的樹冠和蘑菇、針葉林巨石、冰原生態域上的冰刺，以及每個生態域放置的高花和高草。島嶼從不由會掉落的方塊構成：生態域的表面若會是沙子或礫石，島嶼就改用砂岩，其他情況則用它自己的 `skyStone`，因為在半空中沒有東西能撐住會掉落的方塊。牲畜群以同樣方式逐立方體放置，所以動物在陸地生成時就出現在島嶼上。表面深度隨雜訊在一到四層填充方塊之間變化，所以島嶼邊緣不是均勻的硬殼，而且硬殼沿著坡度測量而不是垂直向下，所以陡峭的面能保住泥土，而不會薄到消失。表面跟隨天空本身回報的生態域，先是洞穴區域，再是依高度分帶的生態域，最後是下方的區塊柱，所以在天空區域中指定 `minecraft:mesa`，就會在任何高度產生條帶狀硬化黏土的島嶼，與地面上相同的條帶，指定沙漠則會得到它的沙子，並因為沒有東西能撐住會掉落的方塊而轉為砂岩。動物會在上面棲息，可用 `spawning` 群組中的 `skyAnimals` 關閉。天空有多少變成陸地由 `skyIslands` 決定，其預設值 0.5 是群島：在生成的世界中，視窗上方大約八個立方體有七個是空的，最滿的一層約占三分之一，所以天空是用來飛越，而不是用來行走。把它調低到接近 0.2，這一帶就會閉合成起伏的天花板，上面立著丘陵，中間約五分之四是實心，可以在上面建造，但已不再是島嶼。島嶼在 `worldMaxHeight` 之下八格處停止，所以頂部不會被平切在世界頂部上，樹木和植物上方也有空間；`caves` 則如先前一樣填到世界頂部。每個 Rubic 維度都有自己的視窗，所以這會填充每個視窗的上方：在視窗高 128 的地獄，那就是基岩屋頂上方的空間，而打開頂部的接縫會把屋頂本身清除 |
| `skyShape`     | `islands` 或 `caves`                           | `islands` | 視窗上方的世界被塑造成什麼。`islands` 是浮空陸地。`caves` 是被洞穴貫穿的實心岩石，即深層世界自己的處理方式翻轉到上方，成品約 86% 是實心，與深層世界相同的岩石與洞穴比例。兩種方式都不會淹水，因為視窗上方不會查詢含水層。僅在 `skyStone` 指定了方塊時才會讀取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `skyIslands`   | 數字，`-1` 到 `1`                              | `0.5`     | 天空聚成島嶼的容易程度。越低，島嶼散布在越多的天空中，其下的陰影也越深；越高，則島嶼越少越小。預設值讓大約八個立方體有七個是空的，並在約三分之一處達到高峰；約 `0.2` 時，這一帶閉合成帶有丘陵的天花板，中間約五分之四是實心。僅在 `skyStone` 指定了方塊且 `skyShape` 為 `islands` 時才會讀取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `skyThickness` | 數字，`0` 到 `8`                               | `2.0`     | 島嶼有多實心。越高，島嶼越飽滿；越低，島嶼越中空，邊緣也逐漸薄到消失。僅在 `skyStone` 指定了方塊且 `skyShape` 為 `islands` 時才會讀取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `skyHeights`   | 兩個整數，先最低後最高                         | 無        | 島嶼可到達的最低和最高方塊，與 `oreVeins` 的高度一樣，從視窗底部起算。留空則填滿視窗上方的整個世界，在高聳的世界中那是大片的天空。僅在 `skyStone` 指定了方塊時才會讀取                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `noiseCaves`   | `off`、`deep`、`world`                         | `off`     | 現代風格的雜訊洞穴：奶酪洞窟、義大利麵隧道、靠近地表的洞口，以及大型空間中的石柱。`deep` 只在視窗下方雕刻，`world` 則雕刻整個世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `deepRavines`  | 布林值                                         | `false`   | `true`：在視窗下方的世界中切出原版風格的峽谷，也就是長而陡峭的大峽谷。峽谷穿過深層世界自己的流體時會沿用它們，在熔岩線之下充滿熔岩，在其上則保留含水層的水或其壓力牆，所以它絕不會把所切開的地方排乾。現代版本只在視窗內雕刻峽谷，所以除非設為 `true`，深層世界沒有峽谷。`false`：視窗下方不切出任何峽谷                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `oreVeins`     | 清單，內容為 `ore,extra,filler,lowest,highest` | 無        | 大型條帶狀礦脈，大部分是 `filler` 方塊，其中散布著 `ore`，並有少見的機率出現 `extra`，後者可以留空。高度從視窗底部起算，所以負數可到達深層世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

水與熔岩在那裡各有表現。大量熔岩填滿最低的幾層，而上方的洞穴帶有局部含水層，採用與現代版本相同的取樣點與壓力機制，由 26.1.2 移植而來，所以靜止的水池位於各自的水位，而在兩個水位相遇或水與熔岩相遇之處，會有由雜訊塑造的深層石頭牆。在海洋之下，洞穴會向海平面淹水，就像現代版本把含水層與地表連結的方式。

**依維度設定。** `deepStone`、`noiseCaves`、`skyStone`、`skyShape`、`deepRavines` 和 `oreVeins` 各自接受單一值或清單，清單項目寫成 `dimension=value` 即僅適用於該維度。只要有任何項目指名了維度，這些項目就會直接決定該維度，未指名維度的項目在那裡會被忽略，所以單獨一個 `"1="` 後面不接任何內容，即可對該維度關閉這個鍵。沒有指名維度的值會作用於所有 Rubic 維度，唯獨終界除外，除非資源包指名它，否則終界保持虛空：填滿終界等於終結終界，而且填滿的終界還會讓原版的閘道搜尋失明，它會從 1024 格處往回走，只要持續遇到含有方塊的區塊就不會停。指名它，你就會得到你所要求的。

`noiseCaves` 開啟時，深層世界還會產生現代風格的怪物房間：視窗下方每根區塊柱約嘗試四次，且離世界底部不到六格的範圍不會出現，所以地城生怪磚及其箱子戰利品會像現代版本那樣出現在深層洞穴中。

`world` 範圍還會淘汰兩項會與重做後的洞穴衝突的原版遺留機制。原版在 y 10 以下的洞穴中傾倒的熔岩改由含水層判定，所以舊的熔岩視窗不復存在，而原版埋在地下的水湖，包括地表池塘，也會停止生成，就像現代版本捨棄它們一樣；取而代之的是含水層自己的水池。

`deep` 範圍則保持原版的高度帶不變，包括熔岩視窗，只封住兩者相接的接縫。視窗最底層的熔岩或水，若其正下方有深層洞穴開口，就會變成深層石頭，因此視窗不會排進下方的洞穴。

## 洞穴區域

*世界*

`<namespace>/caveregions/*.json`

檔案路徑即區域的名稱，世界生成項目隨後在 `caveRegions` 中引用它。那裡的單純名稱會採用該項目自己的命名空間。

在地下鋪上具名的區域，是現代洞穴生態域在資源包中的對應機制。地下被劃分為圓角的儲存格，寬度為 `caveRegionCells` 格、高度為 `caveRegionCellsY` 格，兩者都是 `terrain` 鍵，每個儲存格依權重擲出一個區域，或是不擲出任何區域。區域所做的一切都由種子碼決定性地產生，所以區塊之間彼此一致，而不必寫入跨越邊界的內容。

### 區域檔案

*洞穴區域*

此處一次列出所有鍵。實際的檔案只寫需要的鍵。

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "dimensions": [0],
  "biome": "minecraft:mushroom_island",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "waterLevel": -24,
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "mypack:chests/cave_shrine",
  "skyStone": "minecraft:sandstone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "dripWater",
  "particleChance": 0.002
}
```

| 鍵                  | 值               | 預設               | 作用                                                                                                                                                                                                                                                                                          |
| ------------------- | ---------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | 整數             | `1`                | 此區域贏得的儲存格比例。`0` 會將其關閉                                                                                                                                                                                                                                                        |
| `minHeight`         | 整數             | 世界底部           | 區域存在的高度帶的底部                                                                                                                                                                                                                                                                        |
| `maxHeight`         | 整數             | `48`               | 該高度帶的頂部。中心位於高度帶之外的儲存格絕不會選中此區域                                                                                                                                                                                                                                    |
| `dimensions`        | id 或名稱清單    | 全部               | 區域出現在哪些維度，依 id 或包內維度檔案的 `namespace:name` 指定                                                                                                                                                                                                                              |
| `floorCover`        | 方塊             | 無                 | 取代區域內洞穴地面的頂層方塊                                                                                                                                                                                                                                                                  |
| `floorChance`       | 0.0 到 1.0       | `1.0`              | 地面有多少被覆蓋                                                                                                                                                                                                                                                                              |
| `ceilingCover`      | 方塊             | 無                 | 取代區域內洞穴天花板的方塊                                                                                                                                                                                                                                                                    |
| `ceilingChance`     | 0.0 到 1.0       | `1.0`              | 天花板有多少被覆蓋                                                                                                                                                                                                                                                                            |
| `coverReplace`      | 方塊清單         | 任何類似石頭的方塊 | 覆蓋物可以取代什麼                                                                                                                                                                                                                                                                            |
| `waterLevel`        | 整數             | 無                 | 固定區域內每個含水層取樣點的水位，使其洞穴淹水到這個高度。水位會被限制在熔岩地面之上兩格到海平面之下一格之間（y 62，再加上任何 `terrainOffset`），所以更高的值淹得也不會比這更高。區域與乾燥洞穴相接處的牆，由與現代含水層相同的壓力雜訊塑造，而且水絕不會碰到熔岩地面。需要開啟 `noiseCaves` |
| `spawns`            | 清單             | 無                 | 在區域內生成的生物，與生態域的 `spawns` 接受的項目相同：`entity`、`type`（monster、creature、ambient 或 water）、`weight`，以及表示群體大小的 `min` 和 `max`。在地形視窗之下，看得見天空的位置交給生態域處理，覆蓋物也是如此；在視窗之上，唯一的陸地是天空生成的陸地，清單在開闊處同樣適用    |
| `keepDefaultSpawns` | 布林值           | `false`            | `true`：在區域自己的清單之外，保留生態域原有的生成清單。`false`：區域的清單在區域內完全取代它                                                                                                                                                                                                 |
| `structures`        | 清單             | 無                 | 每個區域儲存格放置一次的結構，位於儲存格的中心，並貼合到洞穴地面，就像現代版本讓洞穴生態域擁有自己的地標那樣。項目是 `namespace:name` 範本，或是 `{ "structure": "...", "weight": 3 }`，用於在多個之間做選擇                                                                                  |
| `structureChance`   | 0.0 到 1.0       | `1.0`              | 區域的每個儲存格實際得到結構的機率                                                                                                                                                                                                                                                            |
| `structureLoot`     | `namespace:path` | 無                 | 已放置結構內每個箱子第一次被開啟時，所填入戰利品的戰利品表                                                                                                                                                                                                                                    |
| `respawn`           | 物件             | 無                 | 玩家清空後，把已放置的結構恢復回來。[重生結構](07-generating-the-world.md#重生結構)                                                                                                                                                                                                           |
| `biome`             | 生態域名稱       | 無                 | 區域在其體積內回報的生態域，以 3D 生態域的形式寫入立方體。賦予區域自己的植被、草和水的顏色、音樂與環境音效，並讓原版的生成權重讀取它。上方的地表不受影響，因為只會寫入區域所占據的儲存格                                                                                                      |
| `skyStone`          | 方塊             | 世界設定           | 此區域內的天空島嶼在其表面之下所用的方塊，所以一個區域可以擁有自己的島嶼                                                                                                                                                                                                                      |
| `skyIslands`        | `-1` 到 `1`      | 世界設定           | 區域內的島嶼門檻。越低，聚集的陸地越多                                                                                                                                                                                                                                                        |
| `skyThickness`      | `0` 到 `8`       | 世界設定           | 區域的島嶼有多實心                                                                                                                                                                                                                                                                            |
| `ambientSound`      | 音效名稱         | 無                 | 不時對站在區域內的玩家播放的音效，就像現代生態域加入它們自己的洞穴音效那樣。由伺服器只傳送給該名玩家                                                                                                                                                                                          |
| `soundChance`       | 0.0 到 1.0       | `0.0111`           | 每個刻播放 `ambientSound` 的機率                                                                                                                                                                                                                                                              |
| `particle`          | 粒子名稱         | 無                 | 在區域內玩家周圍顯示的粒子，為遊戲的粒子名稱之一，例如 `dripWater`、`happyVillager` 或 `depthsuspend`。只有區域內的空氣會顯示它                                                                                                                                                               |
| `particleChance`    | 0.0 到 1.0       | `0.00625`          | 現代生態域的粒子密度：每個刻在 16 格內約 667 個位置，按每 10 刻一步統計，其中這一比例的位置會顯示粒子。統計數量上限為每 10 刻 200 個位置，所以高於約 0.03 的值不會再有差別                                                                                                                    |

### 儲存格

*洞穴區域*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| 設定                    | 類型           | 預設  | 作用                                                                                                                                |
| ----------------------- | -------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | 整數，單位為格 | `128` | 區域儲存格的寬度                                                                                                                    |
| `caveRegionCellsY`      | 整數，單位為格 | `64`  | 區域儲存格的高度                                                                                                                    |
| `caveRegionPlainWeight` | 整數           | `4`   | 每個儲存格擲骰時，單純、無區域的地下所占的權重。越高，越多地下沒有任何區域：在只有一個權重為 1 的區域時，約五分之一的儲存格會得到它 |

地下有多少保持單純，由 `caveRegionPlainWeight` 這個 `terrain` 鍵決定，預設為 `4`：在只有一個權重為 1 的區域時，約五分之一的儲存格會得到該區域。覆蓋物在頂部有遮蔽時才會套用，所以延伸到地面以上的區域絕不會在地表顯示；在地形視窗之上，它們也會在開闊處套用，因為那裡的一切都是天空生成所造出的陸地。覆蓋物在每個洞穴中都能運作，不論是哪個生成器挖出的；`waterLevel` 是唯一需要雜訊洞穴的鍵，因為淹水是在洞穴雕刻時放置的。

### 區域內的地物

*洞穴區域*

地物透過一般[世界生成項目](07-generating-the-world.md#世界生成項目)上的兩個鍵與之連結。`caveRegions` 列出項目可以生成的區域，在放置的位置上檢查，所以蘑菇、水晶或其他任何東西只會出現在它們的區域內。`snap` 會先把每次嘗試垂直移到最近的洞穴表面：站立的東西用 `floor`，懸掛的東西用 `ceiling`。類似滴水石的區域不需要新的形狀：

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

`minecraft:air` 的 `replace` 很重要：已放置的形狀所覆寫的內容會對照 `replace` 檢查，其預設為石頭，所以任何建在開放洞穴空間中的東西都需要列出空氣。同一個項目搭配 `"snap": "floor"` 並且不設 `hanging`，即可長出對應的石筍。區域篩選適用於每一種已放置的形狀；`belt` 和 `field` 依自己的規則放置，會忽略它。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](06-the-world-1.md) · [下一頁 →](07-generating-the-world.md)
