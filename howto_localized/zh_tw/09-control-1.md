[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](08-game-modes.md) · [下一頁 →](09-control-2.md)

# 控制

## 腳本

只有當資源包的 JSON 指定了腳本時才會執行：指定方式是 `scriptFile`（資源包中的 `.js` 檔）或 `script`（直接寫在 JSON 中的 JavaScript）。沒有任何 JSON 指定的 `.js` 檔永遠不會執行。腳本採用 ES6 等級的 JavaScript，RDPL 以模組內建的 Rhino 引擎以直譯方式執行。下文先以一個可運作的腳本示範，接著列出參考內容：事件、`rdpl` 物件、腳本接收到的值、可用的 JavaScript，以及錯誤的記錄位置。

### 開啟腳本

資源包中若有有效的 `scripts/events/*.json` 項目，載入資源包時腳本就會立即執行，`/rdplserver reload` 則會重新載入。遊戲的設定檔不會關閉事件腳本、物品腳本或 `rdpl`，日誌中也不會出現因腳本功能關閉或不被允許而略過腳本的記錄。

登錄表腳本是例外。它們在遊戲載入時執行，因此需要 `content` 類別的 `load` 為開啟（預設值），且 `vanillaClients` 為關閉（預設值）。任一項被改變時，登錄表腳本都不會執行，也不會有任何訊息說明。在 `load` 開啟、`vanillaClients` 關閉的情況下，若某個項目的登錄表沒有任何模組提供，日誌會記錄 `no mod provides the registry '<name>', ignoring it`。

因此，已安裝卻沒有作用的腳本並不是被關閉了：請改查資源包的 JSON 與日誌（見[錯誤記錄在哪裡](#錯誤記錄在哪裡)）。

### 你的第一個腳本

這個資源包會回報箱子裡放了什麼。玩家破壞箱子時，動作列會顯示箱子裡有幾個金錠。資源包是 `rdploader/` 中的一個 zip，結構如下：

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` 是一般的寫法：

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` 指定事件、將其篩選為箱子，並指向腳本檔：

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`：

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

`block_break` 會交出 `pos` 與 `rdpl`，如事件種類表所列，因此腳本可以取得這兩者。`rdpl.world.scanAt` 會計算該位置容器中的金錠數量，`rdpl.actionbar` 則會把文字顯示給破壞方塊的玩家。

測試方法：

1. 把 zip 放入 `rdploader/` 並開啟一個世界，或在已經運行中的世界執行 `/rdplserver reload`。
2. 放置一個箱子，在裡面放幾個金錠，然後破壞它。
3. 動作列會顯示 `Chest held 3 gold ingots, item handler: true`，數字為你放入的數量。

若沒有任何反應，請開啟遊戲資料夾中的 `logs/rdpl.log`。若項目中某個鍵打錯、事件不存在，或 `scriptFile` 不是以 `scripts/` 開頭並以 `.js` 結尾，都會連同檔名記錄在那裡，且該項目會被略過。執行失敗的腳本會記錄為 `Script shrine:scripts/chest_broken.js failed: ...` 並附上行號。

### 更多範例

以下範例都在 RDPLExampleScripts 資源包的 `assets/shrine/` 之下，最後兩個除外。

行內 `script` 可以把短腳本直接寫在 JSON 中，不需要 `.js` 檔。腳本的最後一個值會決定結果：若為文字 `'cancel'`，就會取消事件。這個項目在玩家手持木棍時拒絕對羊的攻擊，並讓木棍進入兩秒的冷卻：

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

每次執行都以全新的變數開始，因此需要記住內容的腳本要用 `rdpl.data()` 儲存。由 `player_login` 項目執行的 `scripts/login.js` 會計算玩家的造訪次數：

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` 是另一個能在多次執行之間保留資料的地方，也是腳本之間唯一能共用資料的地方。它回傳一個供整台伺服器使用的對照表，每個腳本都用 `get(key)`、`set(key, value)`、`has(key)`、`remove(key)` 與 `keys()` 讀寫它。與 `rdpl.data()` 不同，它可以保存任何值，包括函數，因此一個腳本可以存放輔助函數，由另一個腳本呼叫。它不會存檔：`/rdplserver reload` 與伺服器停止都會將其清空，因此腳本發現某個鍵遺失時，應重新設定它。

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

只想在玩家加入時發放物品的資源包不需要事件項目。`starting_items/` 中的檔案會在玩家登入時發放其物品：

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| 鍵                 | 類型   | 預設值  | 意義                                                                                                                                                                                                                                                                                                  |
| ------------------ | ------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 布林值 | `false` | `true`：發放物品前先清空玩家的物品欄                                                                                                                                                                                                                                                                  |
| `items`            | 清單   | 無      | 要發放的物品堆。每項包含一個 `item`（例如 `minecraft:bread`，可附帶 meta 或 NBT，寫法與其他地方相同）、一個 `count`（1 以上，預設為 1），以及可選的 `slot`：0 至 40 的數字，或 `head`、`chest`、`legs`、`feet` 或 `offhand`。欄位已被佔用時會改用一般發放方式，錯誤的值會記錄錯誤並使用第一個空的欄位 |
| `once`             | 布林值 | `true`  | `true`：檔案出現後，每位玩家在第一次登入時拿到物品，之後不再發放。`false`：每次登入都發放                                                                                                                                                                                                             |

一次性旗標依資源包與檔案名稱記錄在每位玩家身上，因此之後新增的檔案會發給已經加入過的玩家。放不進物品欄的部分會掉落在玩家腳邊。沒有 item 或 item 無法辨識的項目會記錄檔案名稱與該項目，並略過。

`rdpl.schedule` 可以延後執行函數。`scripts/altar_placed.js` 會在玩家於主世界放置金塊時執行，使用世界的資料、玩家的資料與隊伍的資料，生成一隻羊，並在五秒後顯示第二則動作列訊息：

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

`loot_drop` 腳本會透過 `drops` 改變生物的掉落物。這個範例會從殭屍的掉落物中移除腐肉，並加入一個綠寶石：

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

迴圈由後往前計數，這樣移除某個堆疊時，不會讓還沒檢查的堆疊位置往前移動。

`loot_roll` 腳本適用於任何戰利品表的擲出結果，不限於生物。這個範例會在資源包的箱子戰利品表每次擲出時加入一個綠寶石：

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

登錄表腳本會在遊戲載入時新增一個物品。它的項目放在 `scripts/registries/`，而非 `scripts/events/`：

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

名稱必須位於資源包自己的命名空間中，此例為 `shrine`。該物品若要在遊戲中正確顯示，仍需要模型、材質與語言項目。

### 哪些 JavaScript 可以用

引擎為 Rhino，語言等級設為 ES6，以直譯模式執行。以下可以使用：

- `var`、`let` 與 `const`，其中 `let` 與 `const` 的作用範圍限於所在的區塊
- 箭頭函數、預設參數，以及展開與其餘參數 `...`
- 樣板字串，例如 `` `Visit ${visits}` ``
- 陣列與物件的解構，可用於宣告與參數中
- `for...of`、以 `function*` 寫成的產生器，以及 `Symbol`
- `Map`、`Set`、`WeakMap` 與 `WeakSet`
- `JSON.parse` 與 `JSON.stringify`，以及 `Math`，包括 `**` 運算子
- `??`、`??=` 與 `?.`
- 字串方法如 `includes`、`startsWith`、`repeat` 與 `at`，陣列方法如 `includes`、`at` 與 `flatMap`，以及 `Object.assign` 與 `Object.fromEntries`

以下無法使用：

- `class`。它是解析器會拒絕的保留字，使用它的腳本無法編譯。請改用函數與物件。
- `async` 與 `await`，以及 `import` 與 `export`。
- 所有腳本中的 `Packages`。請改用 `java(className)`（見[腳本能觸及什麼](#腳本能觸及什麼)）。
- 瀏覽器與 Node 的名稱，例如 `console`、`setTimeout` 與 `require`。腳本不會取得這些。要等待請用 `rdpl.schedule`，要回報請用日誌。

每次執行都以全新的變數集合開始：某次執行中設定的 `var` 在下次執行時就消失了。需要保留的內容請存入 `rdpl.data()`。一次執行大約在 50 毫秒後停止（見[限制](#限制)），呼叫堆疊深度超過 200 層則會失敗。

### 腳本取得的值

每個事件都會交給腳本自己的值（見事件種類表）。這些是遊戲原本的物件，因此腳本要呼叫 1.12.2 的 MCP 方法名稱，例如 `pos.getX()` 與 `player.getName()`。RDPL 會為遊戲中經過混淆的成員對應可讀的名稱；下表未列出的方法，只要有可讀的 MCP 名稱即可使用。以遊戲型別作為引數的方法，例如 `DamageSource`，無法在事件腳本中呼叫，因為腳本無法建立該型別的物件。

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`（方塊位置）：

| 成員                                     | 作用                 |
| ---------------------------------------- | -------------------- |
| `getX()`, `getY()`, `getZ()`             | 座標，為數字         |
| `up()`, `down()`                         | 上方或下方一格的位置 |
| `north()`, `south()`, `east()`, `west()` | 相鄰一格的位置       |
| `add(x, y, z)`                           | 依該距離移動後的位置 |

`state`（方塊狀態）：

| 成員                           | 作用                                   |
| ------------------------------ | -------------------------------------- |
| `getBlock()`                   | 方塊                                   |
| `getBlock().getRegistryName()` | 方塊的 ID，例如 `minecraft:gold_block` |
| `getMaterial()`                | 方塊的材料                             |
| `isFullCube()`                 | 為完整方塊時為真                       |

`entity` 與 `player`（玩家是擁有更多成員的實體）：

| 成員                                         | 作用                                        |
| -------------------------------------------- | ------------------------------------------- |
| `getName()`                                  | 名稱；玩家的名稱，或生物的名稱              |
| `getEntityId()`, `getUniqueID()`             | 數字 ID，以及 UUID（對它呼叫 `toString()`） |
| `getPosition()`                              | 所站立的方塊位置                            |
| `posX`, `posY`, `posZ`                       | 精確位置，為欄位                            |
| `isDead`                                     | 已被移除時為真                              |
| `isBurning()`, `isSneaking()`, `isInWater()` | 在著火、潛行或水中時為真                    |
| `getHealth()`, `getMaxHealth()`              | 活體實體（生物或玩家）的生命值              |
| `setHealth(value)`                           | 設定活體實體的生命值                        |
| `getHeldItemMainhand()`                      | 主手中的堆疊                                |
| `getEntityWorld()`                           | 所在的世界                                  |
| `getDisplayName()`（玩家）                   | 聊天中顯示的名稱                            |
| `getFoodStats().getFoodLevel()`（玩家）      | 玩家的飢餓值                                |
| `isCreative()`（玩家）                       | 創造模式時為真                              |
| `addExperienceLevel(n)`（玩家）              | 給予玩家 n 個經驗等級                       |
| `getTags()`（玩家）                          | 玩家身上的標籤，包括 `addStage` 設定的標籤  |

物品堆疊，例如 `player.getHeldItemMainhand()` 或 `drops.stack(0)`，具有以下方法：`getCount()` 回傳物品數量，`isEmpty()` 在堆疊為空時為真，`getItem().getRegistryName()` 回傳物品 ID，`getDisplayName()` 回傳其名稱。

一般值：

| 名稱         | 於事件中                                              | 內容                                                                                                                       |
| ------------ | ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`、`loot_drop`                            | 造成傷害的實體；若是摔落、火焰等，則為空。使用前先檢查                                                                     |
| `damageType` | `entity_hurt`、`loot_drop`                            | 文字，例如 `player`、`mob`、`fall`、`lava` 或 `drown`                                                                      |
| `amount`     | `entity_hurt`                                         | 傷害值，為數字                                                                                                             |
| `from`, `to` | `dimension_change`、`entity_travel`、`portway_travel` | 維度編號，主世界為 `0`，地獄為 `-1`，終界為 `1`。對 `portway_travel` 而言，兩者為傳送通道的方塊 ID，物品傳送時 `from` 為空 |
| `from`, `to` | `entity_phase`                                        | 階段編號，`0` 為基礎階段，`1` 為第一階段                                                                                   |
| `tick`       | `server_tick`、`entity_tick`                          | 世界時間，`server_tick` 取主世界的時間                                                                                     |
| `event`      | `mod_event`                                           | 由 `class` 指定之類別的事件物件；其可讀方法可以使用                                                                        |
| `drops`      | `loot_drop`、`loot_roll`、`block_break`               | 掉落物清單，見事件種類表下方                                                                                               |
| `hurt`       | `entity_hurt`                                         | 傷害物件，見事件種類表下方                                                                                                 |
| `swept`      | `map_reset`                                           | 重置時移除的實體數量                                                                                                       |
| `gate`       | `gate_open`、`gate_unlock`、`gate_refused`            | 閘門的鍵                                                                                                                   |
| `portal`     | `portal_lit`、`portal_travel`                         | 傳送門方塊的 ID                                                                                                            |
| `portway`    | `portway_activate`、`portway_travel`                  | 傳送通道的方塊 ID                                                                                                          |
| `network`    | `portway_activate`、`portway_travel`                  | 傳送通道所屬的網路                                                                                                         |
| `container`  | `container_open`                                      | 容器的方塊 ID                                                                                                              |
| `board`      | `board_move`、`board_end`                             | 棋盤名稱，即 `game board start` 所設定的名稱                                                                               |
| `game`       | `board_move`、`board_end`                             | 遊戲檔案名稱，例如 `chess`                                                                                                 |
| `side`       | `board_move`                                          | 移動的一方的名稱                                                                                                           |
| `piece`      | `board_move`                                          | 移動的棋子名稱                                                                                                             |
| `winner`     | `board_end`                                           | 獲勝一方的名稱，或 `draw`                                                                                                  |
| `reason`     | `board_end`                                           | 遊戲結束的方式，例如 `checkmate`、`resign` 或 `time`                                                                       |
| `table`      | `loot_roll`                                           | 被擲出的戰利品表 ID，例如 `minecraft:chests/simple_dungeon`                                                                |
| `targetType` | `loot_roll`                                           | 戰利品表的用途：`chest`、`block`、`entity`、`fishing` 或 `other`，依路徑開頭決定                                           |
| `card`       | `card_show`                                           | 卡牌規則的鍵                                                                                                               |
| `dimension`  | `entity_tick`                                         | 實體所在的維度編號，`0` 為主世界                                                                                           |
| `shooter`    | `projectile_hit`                                      | 射出拋射物的實體，沒有時為 `null`                                                                                          |
| `target`     | `projectile_hit`                                      | 拋射物擊中的實體，擊中方塊時為 `null`                                                                                      |
| `hit`        | `projectile_hit`                                      | `"entity"` 或 `"block"`，拋射物擊中的是什麼                                                                                |
| `facing`     | `block_interact`、物品腳本                            | 以文字表示的面向：`down`、`up`、`north`、`south`、`west` 或 `east`                                                         |

`rdpl.level` 是伺服器的世界。`rdpl.level.getBlockState(pos)` 會取得方塊狀態，`rdpl.level.getTotalWorldTime()` 會取得世界時間，`rdpl.level.getMoonPhase()` 會取得月相，值為 0 到 7，`0` 為滿月，`4` 為新月，與生成條件中 `moonPhases` 所用的數字相同。

### 錯誤記錄在哪裡

所有腳本訊息都會寫入遊戲資料夾中的 `logs/rdpl.log`。腳本失敗永遠不會讓遊戲當機，也不會停止其他腳本。日誌中的名稱，檔案為 `<namespace>:<path>`，例如 `shrine:scripts/chest_broken.js`；行內腳本則為 `<entry file id>#<number>`。

| 情況                           | 日誌行                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 指定的檔案不存在               | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| 編譯錯誤（打字錯誤、`class`）  | `Script <name> did not compile: <message>`，該腳本在下次重新載入前會被略過                                                                                                                                                                                                                                                                                                                                                                                  |
| 執行期錯誤                     | `Script <name> failed: <message>`，接著列出附有行號的腳本堆疊                                                                                                                                                                                                                                                                                                                                                                                               |
| 超過時間上限                   | `Script <name> took longer than 50 ms, stopped`，預設為 50 毫秒，除非 `timeLimitMs` 另有設定                                                                                                                                                                                                                                                                                                                                                                |
| 已關閉                         | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`，在腳本連續失敗或逾時三次時寫入，一次正常執行會重新計算次數。`<side>` 為 `server` 或 `client`。在伺服器端，`disableOnError` 設定決定哪些類型會這樣處理：留空時為除了 `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn` 與 `player_login` 以外的所有類型。用戶端腳本一律會這樣處理，且只記錄於日誌 |
| 缺少 Java 類別                 | `Script <name> failed: The class <name> was not found`，當 `java(className)` 指定的類別不存在時                                                                                                                                                                                                                                                                                                                                                             |
| 類別在此端不可用               | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`，當該類別指定的另一個類別是專用伺服器所沒有的（例如僅限用戶端的程式碼）時                                                                                                                                                                                                                                                                         |
| 不是介面                       | `Script <name> failed: rdpl.implement: <interface> is not an interface`，當 `rdpl.implement` 指定的類別不是介面時                                                                                                                                                                                                                                                                                                                                           |
| 找不到介面                     | `Script <name> failed: rdpl.implement: the interface <interface> was not found`，當 `rdpl.implement` 指定的類別不存在時                                                                                                                                                                                                                                                                                                                                     |
| 已實作的方法沒有函數           | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`，當呼叫到表格中沒有的方法，且該介面沒有預設值時                                                                                                                                                                                                                                                                                       |
| 已實作的方法不在伺服器執行緒上 | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`，呼叫回傳零值                                                                                                                                                                                                                                                                                                                              |
| 已實作的方法回傳錯誤型別       | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`，呼叫回傳零值                                                                                                                                                                                                                                                                                                                                 |
| 排程函數失敗                   | `Script scheduled function of <name> took longer than 50 ms, stopped`，或 `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                           |
| 排程函數過多                   | `Script scheduler: too many scheduled script functions, dropped`，只記錄一次。之後 `rdpl.schedule` 會丟棄更多函數，且不再記錄，直到佇列清空為止                                                                                                                                                                                                                                                                                                             |
| 單一腳本的排程函數過多         | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`，每個腳本在佇列清空前只記錄一次。`N` 為 `maxScheduledPerScript`，之後的函數會被丟棄，且不再記錄                                                                                                                                                                                                                                                                                 |
| 超出每刻預算                   | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`，每刻記錄一次。`N` 為 `tickBudgetMs`。在此之後才會開始的腳本執行會略過，直到下一刻，到期的排程函數則留在佇列中等待                                                                                                                                                                                                                                                           |
| 超過 `errorLogLimit`           | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`，每個腳本記錄一次，於第一個超過 `N` 的錯誤時寫入。`N` 為 `errorLogLimit`                                                                                                                                                                                                                                                                                       |
| `when` 腳本失敗或逾時          | `Entry <id> is held back: its when script <name> failed`（配方規則），或 `The when script <name> failed, so the entry it gates is held back`（卡片、區域與事件）。該項目會被略過，資源包其餘部分照常執行                                                                                                                                                                                                                                                    |
| 項目無法載入                   | `<file id>: <reason>, ignoring it`，原因列於事件與登錄表表格下方                                                                                                                                                                                                                                                                                                                                                                                            |

未能編譯的腳本會維持失敗狀態，直到 `/rdplserver reload`；請修正檔案後重新載入。腳本中的 `Packages` 不算拒絕：這些名稱根本不存在，日誌會顯示 `Script <name> failed:` 並附上關於它的參照錯誤。

### 腳本事件

`<namespace>/scripts/events/*.json`

檔案名稱由你決定，只會讀取資料夾，多個檔案會疊加。每個檔案是一個項目：要監聽的事件、一個可選的篩選器，以及事件觸發時要執行的腳本。

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| 鍵            | 必需                          | 值                                                   | 預設值                                      | 作用                                                                                                                                                                                                                                                                                        |
| ------------- | ----------------------------- | ---------------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | 否                            | 字串清單                                             | 無                                          | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與任何定義中的寫法相同                                                                                                                                                                                                                  |
| `event`       | 是                            | 事件種類                                             | 無                                          | 要監聽的事件，見下表                                                                                                                                                                                                                                                                        |
| `every`       | 否                            | 整數，刻                                             | `1`；`player_tick` 與 `server_tick` 為 `20` | 只在世界時間為此數值倍數的刻執行。在腳本執行前檢查。小於 1 時會寫入日誌並略過該項目                                                                                                                                                                                                         |
| `filter`      | 否                            | 物件                                                 | 全部                                        | 把事件限定於符合的事件。在腳本執行前檢查，見下方的篩選鍵                                                                                                                                                                                                                                    |
| `script`      | 否                            | 文字                                                 | 無                                          | 要執行的內嵌 JavaScript                                                                                                                                                                                                                                                                     |
| `scriptFile`  | 否                            | 路徑                                                 | 無                                          | `scripts/` 下同一命名空間中的路徑，以 `.js` 結尾                                                                                                                                                                                                                                            |
| `class`       | 僅限 `mod_event`              | 文字                                                 | 無                                          | `mod_event` 項目所監聽的事件類別完整名稱，見下方                                                                                                                                                                                                                                            |
| `bus`         | 僅限 `mod_event`              | 文字                                                 | `forge`                                     | 類別所發佈的事件匯流排：`forge`、`terrain_gen` 或 `ore_gen`，見下方                                                                                                                                                                                                                         |
| `subclasses`  | 僅限 `mod_event`              | 布林值                                               | `false`                                     | `true` 時，項目也會為每個延伸 `class` 的事件類別執行                                                                                                                                                                                                                                        |
| `hook`        | 僅限 `mod_event`              | 物件                                                 | 無                                          | 透過其他模組的方法而非 Forge 事件進行監聽，取代 `class`，見下方「載入器匯流排之外的 hook」                                                                                                                                                                                                  |
| `when`        | 否                            | 物件                                                 | 無                                          | 其他檔案所採用的條件，與對話的 `when` 相同：`advancement`、`dimension`、搭配 `objective` 的 `scoreAtLeast`、`team`、`data`、`gate` 等。檢查的是事件的玩家；沒有玩家的事件永遠不會通過 `when`                                                                                                |
| `runs`        | 否                            | 文字                                                 | 無                                          | 為玩家啟動：`mypack:name` 執行函式，`card:<id>` 顯示卡片，`dialog:<id>` 開啟對話，`command:<line>` 執行指令（包括資料包指令）。`runsFor` 與 `runsAs` 會改變為誰啟動。沒有玩家時，函式會在事件位置執行；除非 `runsFor` 為 `everyone`、`dimension` 或 `claim`，否則卡片或對話會在載入時被拒絕 |
| `runsFor`     | 否                            | `player`、`team`、`dimension`、`everyone` 或 `claim` | `player`                                    | 為誰啟動 `runs`。需要有效的 `runs`；值錯誤或缺少 `runs` 時會略過該項。沒有玩家的事件若要顯示卡片或對話，需要 `everyone`、`dimension` 或 `claim`，不能是 `team`。沒有隊伍的玩家視為一人隊伍                                                                                                  |
| `runsAs`      | 否                            | `player` 或 `entity`                                 | `player`                                    | 以什麼身分啟動 `runs`。需要有效的 `runs`；值錯誤或缺少 `runs` 時會略過該項                                                                                                                                                                                                                  |
| `cancel`      | 否                            | 布林值                                               | `false`                                     | 在可以阻止的地方停止事件。各事件是否支援見下表；對無法阻止的事件，會寫入日誌並忽略                                                                                                                                                                                                          |
| `deny`        | 否                            | 文字                                                 | 無                                          | 當 `when` 不通過時顯示給玩家，以訊息列的一行顯示，或以 `card:<id>` 的形式顯示為卡片。每個項目最多每兩秒顯示一次                                                                                                                                                                             |
| `denyCancels` | 否                            | 布林值                                               | `false`                                     | `when` 不通過時會取消事件。需要 `when` 與可被取消的事件                                                                                                                                                                                                                                     |
| `saveHealth`  | 否                            | 大於 `0` 的數字                                      | 無                                          | 在 `entity_death` 搭配 `cancel` 或 `denyCancels` 時，被保存的實體所保留的生命值                                                                                                                                                                                                             |
| `priority`    | 僅搭配 `class` 的 `mod_event` | `highest`、`high`、`normal`、`low` 或 `lowest`       | `low`                                       | 監聽此事件時所用的優先順序                                                                                                                                                                                                                                                                  |

同時有 `script` 與 `scriptFile` 的項目會被跳過，並記錄為錯誤。項目至少需要 `runs`、`cancel` 與腳本其中之一，否則會被跳過並記錄。`when` 不通過時，`runs`、`cancel` 與腳本都會被略過，而帶有 `denyCancels` 的項目會取消事件。`when` 腳本若失敗、逾時或無法編譯，同樣視為不通過，因此該項目以相同方式被略過，日誌也會記下其名稱。

`detector_change` 項目，位於 `assets/<namespace>/scripts/events/` 中：

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

篩選鍵：

| 鍵            | 值                                                         | 比對                                                                                                         |
| ------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `dimension`   | 維度 ID，或其清單                                          | 事件發生的維度                                                                                               |
| `block`       | 方塊 ID，或 `#` 形式                                       | 被放置或被破壞的方塊                                                                                         |
| `detector`    | 偵測器名稱，或其清單                                       | 發生變化的方塊之 `detector` 名稱                                                                             |
| `entity`      | 實體 ID                                                    | 事件涉及的實體                                                                                               |
| `item`        | 物品 ID，或 `#` 形式                                       | 玩家、攻擊者或放置者主手中的物品，見下方                                                                     |
| `biomes`      | 生態域名稱，或其清單                                       | 事件位置的生態域，名稱寫法與卡牌規則的 `biomes` 相同                                                         |
| `raid`        | 襲擊 ID，或其清單                                          | 事件所涉及的襲擊，用於 `raid_start`、`raid_wave` 與 `raid_end`。沒有命名空間的名稱會採用資源包檔案的命名空間 |
| `caveRegions` | 洞穴區域的鍵，或其清單                                     | 事件位置所在的洞穴區域。沒有命名空間的鍵會採用資源包檔案的命名空間                                           |
| `game`        | 遊戲檔名，或其清單                                         | 事件所涉及的桌上遊戲，用於 `board_move` 與 `board_end`，寫法與遊戲檔相同，例如 `chess`                       |
| `command`     | 指令名稱                                                   | 指令名稱，用於 `command_run`                                                                                 |
| `advancement` | 進度 ID                                                    | 進度 ID，用於 `advancement`                                                                                  |
| `button`      | `left` 或 `right`                                          | 滑鼠按鍵，用於 `block_click`                                                                                 |
| `keybind`     | 按鍵綁定 ID，例如 `mypack:board`                           | 被按下的按鍵綁定，用於 `key_press`。見按鍵綁定檔                                                             |
| `stage`       | 階段名稱，或清單                                           | 發生變化的階段，用於 `stage_change`                                                                          |
| `change`      | `added` 或 `removed`                                       | 階段是被加入還是被移除，用於 `stage_change`                                                                  |
| `food`        | `true`                                                     | 物品為任何食物。可用於 `item` 能用的任何地方                                                                 |
| `kinds`       | `living`、`projectile`、`arrow` 或 `nonliving`，或其清單   | 實體的類型，僅用於 `entity_spawn`。未設定時只會符合 `living`，資料包生物也視為 living                        |
| `team`        | 隊伍名稱，或其清單                                         | 事件相關玩家或實體所屬的隊伍                                                                                 |
| `claim`       | 玩家或隊伍名稱，或其清單                                   | 事件位置上領地的擁有者                                                                                       |
| `structure`   | 結構名稱，或其清單                                         | 事件位置上的結構                                                                                             |
| `season`      | 季節名稱，或其清單                                         | 目前的季節                                                                                                   |
| `gate`        | 閘門鍵，或其清單                                           | 閘門，用於 `gate_` 事件                                                                                      |
| `portal`      | 方塊 ID，或其清單                                          | 傳送門方塊，用於 `portal_lit` 與 `portal_travel`                                                             |
| `portway`     | 方塊 ID，或其清單                                          | portway 方塊，用於 `portway_` 事件                                                                           |
| `network`     | 網路名稱，或其清單                                         | 網路，用於 `portway_refused` 與 `portway_arrive`                                                             |
| `container`   | 方塊 ID，或其清單                                          | 容器方塊，用於 `container_open` 與 `container_close`                                                         |
| `table`       | 戰利品表 ID，或其清單                                      | 戰利品表，用於 `loot_roll`                                                                                   |
| `targetType`  | `chest`、`block`、`entity`、`fishing` 或 `other`，或其清單 | 戰利品表的類型，用於 `loot_roll`                                                                             |
| `zone`        | 區域名稱，或其清單                                         | 區域，用於 `zone_denied`                                                                                     |
| `lock`        | 鎖名稱，或其清單                                           | 物品鎖，用於 `item_lock_hit`                                                                                 |
| `group`       | 轉次群組名稱，或其清單                                     | 轉次群組，用於 `turn_start` 與 `turn_end`                                                                    |
| `data`        | 資料鍵，或其清單                                           | 已改變的資料，用於 `data_change`                                                                             |

沒有方塊的事件永遠不會符合 `block` 篩選器，因此帶有 `block` 鍵的 `entity_hurt`、`entity_spawn`、`entity_despawn` 或 `player_login` 項目永遠不會執行。

`item` 篩選器會檢查以下的手：

- `entity_hurt`：攻擊者的主手，攻擊者可以是生物。
- `block_break` 與 `player_login`：玩家的主手。
- `block_place`：玩家放置方塊所用的手。若放置者不是玩家，則為放置者的主手。
- `item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss` 與 `trade`：該事件所涉及的物品堆，即被使用、合成、拾取、丟出或在交易中收到的那一組。`block_harvest` 與 `weight_tier`：玩家的主手。

每種事件都會取得 `pos`、`entity`、`player` 與 `item`，除下列數值外，因此腳本不需要知道自己是為哪一種事件執行。`pos` 為事件的位置（`server_tick` 與 `map_reset` 則為世界原點）。`entity` 為事件所涉及的實體，或 `null`。`player` 若該實體是玩家，即為該實體；否則為事件背後的玩家，例如攻擊者或擊殺者，或為 `null`。`item` 為 `item` 篩選條件所檢查的物品堆，沒有時為空。下表為事件自行加入或命名的數值。`mod_event` 會從其事件取得同樣的四個值。

事件種類：

| 事件                 | 何時觸發                                                                                                                                                                                   | 腳本接收的額外值                                                                                                        | `"cancel"` 能否使用    |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------- | ---------------------- |
| `block_place`        | 方塊被放置                                                                                                                                                                                 | `rdpl`、`pos`、`state`、`entity`（放置者）                                                                              | 是                     |
| `block_break`        | 玩家破壞方塊                                                                                                                                                                               | `rdpl`、`pos`、`state`、`player`                                                                                        | 是                     |
| `entity_hurt`        | 活體（包括玩家）即將受到傷害。對該傷害無敵、已死亡，或對火焰傷害有抗性的實體不會觸發                                                                                                       | `rdpl`、`entity`、`attacker`、`damageType`、`amount`                                                                    | 是                     |
| `entity_spawn`       | 生物第一次進入世界（不含玩家）                                                                                                                                                             | `rdpl`、`entity`                                                                                                        | 是，且該實體永不出現   |
| `entity_despawn`     | 生物消失，或實體變體的計時移除結束                                                                                                                                                         | `rdpl`、`entity`                                                                                                        | 是                     |
| `player_login`       | 玩家加入                                                                                                                                                                                   | `rdpl`、`player`                                                                                                        | 否                     |
| `player_tick`        | 每 `every` 刻一次，對每位玩家，於該刻之後                                                                                                                                                  | `rdpl`、`player`、`pos`                                                                                                 | 否                     |
| `server_tick`        | 每 `every` 刻一次，對伺服器執行一次，於該刻之後                                                                                                                                            | `rdpl`（主世界）、`tick`（世界時間）                                                                                    | 否                     |
| `dimension_change`   | 玩家已抵達另一個維度                                                                                                                                                                       | `rdpl`、`player`、`from`、`to`（維度編號）                                                                              | 否                     |
| `loot_drop`          | 生物已死亡，掉落物即將出現（`"cancel"` 會清除掉落物）                                                                                                                                      | `rdpl`、`entity`、`attacker`、`damageType`、`drops`                                                                     | 是                     |
| `entity_travel`      | 實體即將前往另一個維度                                                                                                                                                                     | `rdpl`、`entity`、`from`、`to`（維度編號）                                                                              | 是，且該實體留在原地   |
| `rocket_launch`      | 火箭（Galacticraft、Extra Planets 或 GalaxySpace）起飛前往太空：由發射控制器在通過閘門與等級檢查後起飛（`"cancel"` 會讓火箭折返），或前往行星地圖（`to` 為其目前所在的維度，忽略 cancel）  | `rdpl`、`entity`（火箭）、`rocket`（同上）、`player`（乘客，無人駕駛的火箭則為空）、`from`、`to`                        | 是，且火箭會折返       |
| `rocket_land`        | 火箭（Galacticraft、ExtraPlanets 或 GalaxySpace）飛行後已降落於著陸台                                                                                                                      | `rdpl`、`entity`（火箭）、`player`（乘客，無人駕駛則為空）、`to`（降落的維度）                                          | 否                     |
| `mod_event`          | 由 `class` 指定的事件在伺服器上觸發                                                                                                                                                        | `rdpl`、`event`、`player`                                                                                               | 是，當該事件可以取消時 |
| `pregen_done`        | 預先生成已完成。被中止的預先生成不會觸發此事件                                                                                                                                             | `rdpl`                                                                                                                  | 否                     |
| `map_reset`          | 地圖重置已完成                                                                                                                                                                             | `rdpl`、`swept`                                                                                                         | 否                     |
| `firework_burst`     | 帶有 `firework` 的物品所發射的煙火火箭引爆                                                                                                                                                 | `rdpl`、`firework`、`pos`                                                                                               | 否                     |
| `bell_ring`          | 包內的鐘方塊即將響起，來源可以是點擊、拋射物或紅石（`"cancel"` 會使其停止響起）                                                                                                            | `rdpl`、`pos`、`state`、`player`（沒有玩家觸發時為空）                                                                  | 是，且鐘保持無聲       |
| `portal_lit`         | 維度傳送門框架被點燃，由點火器或流體點燃                                                                                                                                                   | `rdpl`、`pos`（第一個傳送門方塊）、`player`（流體點燃時為空）、`portal`                                                 | 否                     |
| `portal_travel`      | 玩家穿過維度傳送門方塊                                                                                                                                                                     | `rdpl`、`pos`、`player`、`portal`                                                                                       | 否                     |
| `gate_unlock`        | 閘門為玩家開啟，與 `gate_open` 同時發生                                                                                                                                                    | `rdpl`、`player`、`gate`                                                                                                | 否                     |
| `gate_refused`       | 閘門將玩家擋回                                                                                                                                                                             | `rdpl`、`player`、`gate`                                                                                                | 否                     |
| `portway_activate`   | 玩家以右鍵點擊傳送通道以啟用它                                                                                                                                                             | `rdpl`、`pos`、`player`、`portway`、`network`                                                                           | 否                     |
| `portway_travel`     | 傳送通道的傳送已通過所有檢查，即將發生                                                                                                                                                     | `rdpl`、`player`、`from`（離開的傳送通道，物品傳送時為空）、`to`（目標）、`portway`（目標）、`network`                  | 是，傳送會被拒絕       |
| `board_move`         | 棋盤遊戲中已下出一步，由玩家或電腦下出                                                                                                                                                     | `rdpl`、`pos`、`player`（移動一方在線上的第一位持有者，電腦移動時為空）、`board`、`game`、`side`、`from`、`to`、`piece` | 否                     |
| `board_end`          | 棋局因分出勝負、認輸、雙方同意或時間到而結束。用 `game board end` 結束棋盤不會觸發此事件                                                                                                   | `rdpl`、`pos`、`board`、`game`、`winner`（陣營名稱，或 `draw`）、`reason`                                               | 否                     |
| `container_open`     | 玩家打開資料包的容器方塊                                                                                                                                                                   | `rdpl`、`pos`、`player`、`container`                                                                                    | 是                     |
| `gate_open`          | 閘門為玩家開啟                                                                                                                                                                             | `rdpl`、`player`、`gate`                                                                                                | 否                     |
| `card_show`          | 卡片規則已向玩家展示其卡片                                                                                                                                                                 | `rdpl`、`player`、`card`                                                                                                | 否                     |
| `hearts_change`      | 玩家被給予愛心獎勵或愛心損失                                                                                                                                                               | `rdpl`、`player`、`reward`（條目的 `id`）、`loss`                                                                       | 否                     |
| `player_downed`      | 玩家倒地而非死亡，見倒地                                                                                                                                                                   | `rdpl`、`player`、`by`（造成最後一擊的實體，或為空）                                                                    | 否                     |
| `player_revived`     | 倒地的玩家被隊友救起                                                                                                                                                                       | `rdpl`、`player`、`by`（救起者）                                                                                        | 否                     |
| `exposure_level`     | 玩家在某項危害中的等級上升或下降                                                                                                                                                           | `rdpl`、`player`、`hazard`、`from`、`to`                                                                                | 否                     |
| `order_done`         | 工單已完成，每位獲得獎勵的玩家各觸發一次                                                                                                                                                   | `rdpl`、`player`、`sign`（工單的 `sign` 字詞）                                                                          | 否                     |
| `round_start`        | 回合開始，在隊伍分配之後                                                                                                                                                                   | `rdpl`                                                                                                                  | 否                     |
| `round_end`          | 回合結束，可能因時間、分數、勝者或重置                                                                                                                                                     | `rdpl`、`objective`（結束的目標）、`winner`（獲勝隊伍或玩家的顯示名稱，若無則為空）                                     | 否                     |
| `team_join`          | 玩家透過指令、卡片、挑選或抽籤加入隊伍                                                                                                                                                     | `rdpl`、`player`、`team`（隊伍名稱）、`teamName`（其顯示名稱）                                                          | 否                     |
| `team_leave`         | 玩家離開隊伍，包括移到另一個隊伍                                                                                                                                                           | `rdpl`、`player`、`team`（隊伍名稱）、`teamName`（其顯示名稱）                                                          | 否                     |
| `intro_done`         | 玩家已完成世界開場介紹                                                                                                                                                                     | `rdpl`、`player`                                                                                                        | 否                     |
| `player_logout`      | 玩家離開                                                                                                                                                                                   | `rdpl`、`player`                                                                                                        | 否                     |
| `player_respawn`     | 玩家已重生                                                                                                                                                                                 | `rdpl`、`player`                                                                                                        | 否                     |
| `player_death`       | 玩家正在死亡                                                                                                                                                                               | `rdpl`、`entity`、`attacker`、`damageType`                                                                              | 否                     |
| `entity_death`       | 玩家以外的活體實體正在死亡                                                                                                                                                                 | `rdpl`、`entity`、`attacker`、`damageType`                                                                              | 是                     |
| `entity_phase`       | 實體變體進入另一個生命階段或回到基礎，見階段。不會為玩家觸發                                                                                                                               | `rdpl`、`entity`、`from`、`to`（階段編號，基礎為 `0`）                                                                  | 否                     |
| `entity_tick`        | 每 `every` 刻（20 刻）為每個已載入的非玩家實體觸發一次。篩選：`entity`、`dimension`、`biomes`、`caveRegions`                                                                               | `rdpl`、`entity`、`pos`、`tick`、`dimension`                                                                            | 否                     |
| `projectile_hit`     | 箭矢、火球或投擲物擊中實體或方塊。`entity` 是拋射物本身，因此 `entity` 篩選鍵會指定它，例如 `minecraft:arrow`。篩選：`entity`、`dimension`、`biomes`                                       | `rdpl`、`entity`（拋射物）、`shooter`、`target`、`hit`（`"entity"` 或 `"block"`）、`pos`、`player`（由玩家射出時）      | 是，且撞擊停止         |
| `block_interact`     | 玩家右鍵點擊方塊                                                                                                                                                                           | `rdpl`、`pos`、`state`、`player`、`facing`、`hand`                                                                      | 是                     |
| `item_use`           | 玩家手持物品在空中或對方塊右鍵使用。點擊方塊時，可能先為方塊觸發一次，再為物品觸發一次                                                                                                     | `rdpl`、`pos`（空中點擊時為 `null`）、`player`、`item`、`hand`，點擊方塊時另有 `state`                                  | 是                     |
| `block_click`        | 玩家左鍵或右鍵點擊方塊（`"cancel"` 會阻止點擊）                                                                                                                                            | `rdpl`、`pos`、`state`、`player`、`hand`、`button`                                                                      | 是                     |
| `entity_interact`    | 玩家右鍵點擊實體（`"cancel"` 會阻止點擊）                                                                                                                                                  | `rdpl`、`entity`、`player`、`hand`                                                                                      | 是                     |
| `chat`               | 玩家發送聊天訊息。腳本若回傳文字 `"cancel"`，會取消該訊息；回傳其他文字則會取代該訊息                                                                                                      | `rdpl`、`player`、`message`                                                                                             | 是                     |
| `command_run`        | 指令即將執行（`"cancel"` 會讓其停止）                                                                                                                                                      | `rdpl`、`command`、`args`、`sender`、`player`（由玩家發出時）                                                           | 是                     |
| `explosion`          | 爆炸即將破壞方塊。`"cancel"` 會保留方塊，實體仍會受到傷害                                                                                                                                  | `rdpl`、`pos`、`blocks`、`entity`                                                                                       | 是                     |
| `advancement`        | 玩家獲得進度                                                                                                                                                                               | `rdpl`、`player`、`id`                                                                                                  | 否                     |
| `container_close`    | 玩家關閉資料包的容器方塊                                                                                                                                                                   | `rdpl`、`pos`、`player`、`container`                                                                                    | 否                     |
| `inventory_change`   | 玩家物品欄的某個格子發生變化。開啟箱子等視窗時，變化會在視窗關閉時回報                                                                                                                     | `rdpl`、`player`、`slot`、`item`                                                                                        | 否                     |
| `server_started`     | 伺服器已啟動                                                                                                                                                                               | `rdpl`（主世界）                                                                                                        | 否                     |
| `server_stopping`    | 伺服器即將停止                                                                                                                                                                             | `rdpl`（主世界）                                                                                                        | 否                     |
| `level_tick`         | 每 `every` 刻（20）一次，於每個維度                                                                                                                                                        | `rdpl`、`tick`、`dimension`                                                                                             | 否                     |
| `block_random_tick`  | 方塊獲得一次隨機刻                                                                                                                                                                         | `rdpl`、`pos`、`state`                                                                                                  | 否                     |
| `detector_change`    | 帶有 `detector` 鍵的包方塊，其紅石供電開啟或關閉時觸發。篩選鍵：`detector`、`dimension`、`block`、`biomes`、`caveRegions`                                                                  | `rdpl`、`pos`、`state`、`detector`、`powered`                                                                           | 否                     |
| `block_fall_start`   | 方塊開始掉落                                                                                                                                                                               | `rdpl`、`pos`、`state`、`entity`                                                                                        | 否                     |
| `block_fall_end`     | 掉落的方塊落地，並放置在其落點。方塊改為破壞時不會觸發                                                                                                                                     | `rdpl`、`pos`、`state`、`entity`                                                                                        | 否                     |
| `block_pick`         | 創造模式的玩家以中鍵選取方塊                                                                                                                                                               | `rdpl`、`pos`、`state`、`item`、`player`                                                                                | 否                     |
| `loot_roll`          | 戰利品表已被擲出，掉落物即將出現：箱子、方塊、生物或釣魚收獲。`"cancel"` 會清除掉落物                                                                                                      | `rdpl`、`pos`、`entity`、`player`、`drops`、`table`、`targetType`                                                       | 是，並清除掉落物       |
| `item_consume`       | 玩家使用物品完成，例如吃或喝                                                                                                                                                               | `rdpl`、`player`、`item`、`phase`（`"start"` 或 `"finish"`）                                                            | 是，於 `start`         |
| `item_craft`         | 玩家從合成格或熔爐取出合成或熔煉的物品                                                                                                                                                     | `rdpl`、`player`、`item`、`source`（`"craft"` 或 `"smelt"`）                                                            | 否                     |
| `item_pickup`        | 玩家撿起掉落的物品                                                                                                                                                                         | `rdpl`、`player`、`item`、`phase`（`"before"` 或 `"after"`）                                                            | 是，於 `before`        |
| `item_toss`          | 玩家丟出物品                                                                                                                                                                               | `rdpl`、`player`、`item`                                                                                                | 是                     |
| `block_harvest`      | 玩家以右鍵收穫成熟的作物，見右鍵收穫                                                                                                                                                       | `rdpl`、`pos`、`state`（收穫前的作物）、`player`、`fortune`、`replant`                                                  | 否                     |
| `trade`              | 玩家完成與村民的交易                                                                                                                                                                       | `rdpl`、`entity`（村民）、`player`、`item`（玩家獲得的物品）、`bought`、`boughtSecond`、`sold`（交易的物品堆疊）        | 否                     |
| `weight_tier`        | 玩家的負重移入物品重量規則的另一個等級，或移出所有等級                                                                                                                                     | `rdpl`、`player`、`from`、`to`（等級編號從 `0` 起算，`-1` 表示無等級）                                                  | 否                     |
| `structure_place`    | 資料包中的結構被寫入世界：結構地圖、地下城或村莊地塊。每個結構在其原點所在的區塊中各觸發一次，並在世界生成時執行                                                                           | `rdpl`、`pos`（結構的原點）、`id`（結構的鍵）、`dimension`                                                              | 否                     |
| `structure_respawn`  | 可重生的結構已重置（其 `respawn` 規則已執行）                                                                                                                                              | `rdpl`、`pos`（結構的原點）、`id`（結構的鍵）、`dimension`                                                              | 否                     |
| `raid_start`         | 突襲開始，沒有玩家                                                                                                                                                                         | `rdpl`、`raid`（突襲 ID）、`waves`（共有幾波）                                                                          | 否                     |
| `raid_wave`          | 突襲的一波抵達，沒有玩家                                                                                                                                                                   | `rdpl`、`raid`、`wave`（抵達的那一波）、`waves`                                                                         | 否                     |
| `raid_end`           | 突襲結束，勝或敗，沒有玩家                                                                                                                                                                 | `rdpl`、`raid`、`wave`、`waves`、`won`（獲勝時為 `true`）                                                               | 否                     |
| `dialog_pick`        | 玩家選擇一則回覆，在其 `sets`、`runs`、`card` 與 `loot` 執行之後，對話移到下一個節點之前                                                                                                   | `rdpl`、`dialog`、`node`、`reply`（所選的編號）、`text`（回覆的文字）                                                   | 否                     |
| `dialog_end`         | 對話結束，在其 `closes` 函式執行之後                                                                                                                                                       | `rdpl`、`dialog`、`node`                                                                                                | 否                     |
| `environment_change` | 某維度中的環境因指令或季節而開啟或關閉。載入已儲存的世界不會觸發此事件                                                                                                                     | `rdpl`、`dimension`、`environment`（第一個開啟的環境，或為空）、`entered` 與 `left`（名稱清單）、`pos`（維度的出生點）  | 否                     |
| `dice_roll`          | `/rdplserver game` 或具有 `rolls` 的物品所擲出的結果會被公布，在其卡片規則之後                                                                                                             | `rdpl`、`pos`、`player`（主控台或指令方塊時為空）、`what`、`total`                                                      | 否                     |
| `key_press`          | 玩家按下資源包的按鍵綁定，於該綁定的 `runs` 開始之後。按鍵綁定的 `cooldown` 先套用，因此冷卻時間內的按下不會觸發任何事件。見按鍵綁定檔                                                     | `rdpl`、`player`、`keybind`（按鍵綁定的 ID）                                                                            | 否                     |
| `stage_change`       | 階段被加入玩家身上或從玩家身上移除，來源可以是指令、腳本或其他模組，針對資源包的標籤階段，或在 GameStages 存在時針對其階段。每次真正的變化只觸發一次：加入玩家已持有的階段不會觸發任何事件 | `rdpl`、`player`、`stage`（階段名稱）、`change`（`"added"` 或 `"removed"`）、`added`（加入階段時為 `true`）             | 否                     |
| `air_click`          | 玩家左鍵點擊空處：手臂揮動，但沒有擊中方塊或實體。只針對主手觸發；同一刻擊中實體或方塊時不觸發，伺服器在玩家觸及範圍內找到方塊時不觸發，旁觀者也永遠不觸發                                 | `rdpl`、`player`、`hand`、`button`（`"left"`）                                                                          | 否                     |
| `claim_enter`        | 玩家進入領地                                                                                                                                                                               | `rdpl`、`player`、`claim`                                                                                               | 否                     |
| `claim_leave`        | 玩家離開領地                                                                                                                                                                               | `rdpl`、`player`、`claim`                                                                                               | 否                     |
| `claim_denied`       | 領地阻止了玩家                                                                                                                                                                             | `rdpl`、`player`、`claim`                                                                                               | 否                     |
| `zone_denied`        | 區域規則阻止了玩家。篩選鍵：`zone`                                                                                                                                                         | `rdpl`、`player`、`zone`                                                                                                | 否                     |
| `item_lock_hit`      | 物品鎖阻止了玩家。篩選鍵：`lock`                                                                                                                                                           | `rdpl`、`player`、`lock`、`item`（被鎖定的物品堆）                                                                      | 否                     |
| `carry_pickup`       | 玩家拿起方塊以搬運                                                                                                                                                                         | `rdpl`、`player`、`item`（該方塊）                                                                                      | 否                     |
| `carry_putdown`      | 玩家放下搬運中的方塊                                                                                                                                                                       | `rdpl`、`player`、`item`（該方塊）                                                                                      | 否                     |
| `soulbound_keep`     | 玩家保留了靈魂綁定的物品                                                                                                                                                                   | `rdpl`、`player`、`slot`、`item`                                                                                        | 否                     |
| `sleep_start`        | 玩家入睡                                                                                                                                                                                   | `rdpl`、`player`                                                                                                        | 否                     |
| `sleep_end`          | 玩家醒來                                                                                                                                                                                   | `rdpl`、`player`                                                                                                        | 否                     |
| `first_join`         | 玩家首次加入                                                                                                                                                                               | `rdpl`、`player`                                                                                                        | 否                     |
| `data_change`        | 資料值改變。篩選鍵：`data`                                                                                                                                                                 | `rdpl`、`player`、`data`                                                                                                | 否                     |
| `gate_spent`         | 閘門被消耗。篩選鍵：`gate`                                                                                                                                                                 | `rdpl`、`player`、`gate`                                                                                                | 否                     |
| `biome_enter`        | 玩家進入生態域                                                                                                                                                                             | `rdpl`、`player`、`biome`                                                                                               | 否                     |
| `structure_enter`    | 玩家進入結構                                                                                                                                                                               | `rdpl`、`player`、`structure`                                                                                           | 否                     |
| `cave_region_enter`  | 玩家進入洞穴區域                                                                                                                                                                           | `rdpl`、`player`、`region`                                                                                              | 否                     |
| `portway_refused`    | 傳送通道的旅程被拒絕。篩選鍵：`portway`、`network`                                                                                                                                         | `rdpl`、`player`、`portway`、`network`、`reason`                                                                        | 否                     |
| `portway_arrive`     | 玩家經由傳送通道抵達。篩選鍵：`portway`、`network`                                                                                                                                         | `rdpl`、`player`、`portway`、`network`、`reason`                                                                        | 否                     |
| `turn_start`         | 轉次開始，無玩家。篩選鍵：`group`                                                                                                                                                          | `rdpl`、`group`                                                                                                         | 否                     |
| `turn_end`           | 轉次結束，無玩家。篩選鍵：`group`                                                                                                                                                          | `rdpl`、`group`                                                                                                         | 否                     |
| `season_change`      | 季節改變，無玩家                                                                                                                                                                           | `rdpl`、`season`、`from`、`to`                                                                                          | 否                     |
| `craft_denied`       | 玩家的合成被阻止                                                                                                                                                                           | `rdpl`、`player`、`rule`、`output`                                                                                      | 否                     |

最後一個值為文字 `"cancel"` 的腳本，會在上表標示的事件中取消該事件。`item_consume` 與 `item_pickup` 是例外：這兩個事件各會觸發兩次，以 `phase` 區分。帶有 `cancel` 或 `denyCancels` 的項目會在 `start` 或 `before` 時執行，其他項目則在 `finish` 或 `after` 時執行，因此只回傳 `"cancel"` 的腳本不會取消這兩個事件。若區域規則或其他模組已取消事件，任何腳本都不會看到該事件。`entity_despawn` 不會因擊殺、區塊卸載或 `/kill` 而觸發。

凡有篩選鍵的事件都會讀取 `dimension`、`biomes`、`caveRegions`、`structure`、`season` 與 `claim`，若涉及玩家或實體，也會讀取 `team` 與 `rank`。有兩個例外：

- `level_tick`、`environment_change` 與 `season_change` 只讀取 `dimension` 與 `season`。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end` 與 `pack:` 事件都不讀取任何鍵。

`rank` 接受一個等級定義的鍵，或一份鍵的清單，當事件所關於的實體帶有其中之一時即符合。沒有命名空間的鍵會採用篩選條件所在資料包檔案的命名空間。沒有等級的實體所產生的事件，永遠不會符合使用 `rank` 的篩選條件。`rdpl.rank(entity)` 會以文字形式給出腳本使用的相同鍵，若實體沒有等級則為空字串。生物的等級在加入世界時擲定，而 `entity_spawn` 在那之後執行，因此 `rdpl.rank(entity)` 在 `entity_spawn` 腳本中已能取得結果。

篩選條件含有事件不讀取的鍵時，該項目會被略過，日誌會顯示 `the <event> event does not read the filter key '<key>', skipping the entry`。

更多關於這些事件的說明：

- `entity` 接受 ID，以及 `#monster`、`#creature`、`#ambient`、`#water_creature` 與 `#skeleton` 這些種類。
- 在 `loot_drop` 中，`entity` 是死亡的生物，`item` 是擊殺者手持的物品。在 `entity_travel` 中，`entity` 是旅行的實體。
- `loot_roll` 在戰利品表每次被擲出時觸發一次，且在停用物品的掉落被移除之後。它會對每張戰利品表觸發，包括生物死亡的表，因此生物死亡時 `loot_drop` 與 `loot_roll` 都會觸發。`entity` 是該表所屬的生物，箱子的情況則為空。`player` 是擊殺生物或開啟箱子的玩家；若擲出不是由玩家引起（例如漏斗或指令），則為空。`pos` 為生物的位置，否則為玩家的位置，再否則為世界原點。
- `table` 與 `targetType` 可接受一個值或一個清單。`table` 比對完整 ID（`shrine:chests/vault`）或省略命名空間的 ID（`chests/vault`）。`targetType` 在路徑以 `chests/` 開頭時為 `chest`，`blocks/` 為 `block`，`entities/` 為 `entity`，`gameplay/fishing` 為 `fishing`，其他路徑為 `other`。
- 由 `loot_roll` 腳本自身的指令所引起的擲出，不會再次觸發該腳本。
- 除非 `every` 另有設定，`player_tick` 與 `server_tick` 每 20 刻執行一次。
- `server_tick` 對伺服器執行一次，以主世界的時鐘為準，且沒有玩家。
- `detector_change` 在世界刻結束時觸發，即方塊的 `powered` 狀態改變之後。`state` 是翻轉後偵測器的狀態，`powered` 是新的值。它沒有玩家，也無法取消，因此 `runs` 中的卡片或對話需要 `runsFor` 為 `everyone`、`dimension` 或 `claim`。放置在已有供電處旁邊的偵測器，不會為它原本已有的供電而觸發。

新增事件種類的腳本若失敗或超過時間限制，會被關閉直到下次重新載入，日誌會顯示 `Script <name> is turned off until the next reload`。其他事件的腳本則照常執行。

新增的種類如下：

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` 在主世界的地圖重置完成時觸發一次；`swept` 是重置移除的實體數量。它沒有 `entity` 或 `player`。
- `gate_open` 在閘門為玩家開啟時觸發，卡片或指令開啟閘門時也會觸發；`gate` 是閘門的鍵。`gate_unlock` 在同一時刻觸發；`gate_refused` 在閘門將玩家擋回時觸發，無論是來自傳送門、傳送通道或容器升級。
- `portal_lit` 與 `portal_travel` 在 `portal` 中指出傳送門方塊；`portway_activate` 與 `portway_travel` 在 `portway` 中指出傳送通道方塊及其 `network`，`portway_travel` 另將 `from` 設為離開的傳送通道（物品為空），並將 `to` 設為前往的傳送通道；`container_open` 在 `container` 中指出容器方塊。每一個都會讀取 `dimension`、`entity`、`item`、`rank`、`biomes` 與 `caveRegions` 篩選鍵，外加其自身名稱的鍵：`gate_open`、`gate_unlock` 與 `gate_refused` 為 `gate`，其餘為 `portal`、`portway` 或 `container`。其值可以是 ID、如 `ember_portal` 的純路徑，或是它們的清單。

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` 在帶有 `firework` 的物品所發射的煙火火箭引爆時觸發；`firework` 是物品名稱，`pos` 是爆炸的方塊位置。它沒有 `player`。
- `card_show` 在卡片規則向玩家展示卡片之後觸發；`card` 是規則的鍵。
- `board_move` 在走完一步棋後、結束該局的遊戲關閉之前觸發；`from` 與 `to` 是文字形式的格子，如 `e2`；`player` 是走棋一方中第一位上線的玩家，若由電腦走棋則為空。`board_end` 在設定結果時觸發；它沒有 `player`。兩者都將 `pos` 設為棋盤的起始位置。
- `bell_ring` 在伺服器上、資料包的鐘方塊響起之前觸發，無論是玩家點擊、拋射物擊中，或紅石供電。`pos` 與 `state` 是鐘的；`player` 是點擊的玩家，若為拋射物或紅石則為空；`"cancel"` 會讓鐘保持靜音。除了 `dimension` 之外，它也會讀取 `block` 篩選鍵。
- 被取消的 `projectile_hit` 會讓拋射物繼續飛行：它不會被移除、不造成傷害，也不會插入目標。事件會針對拋射物穿過的每一個實體或方塊各執行一次；同一目標內之後的 tick 會被取消，且不會再次執行。厚牆會針對拋射物穿越的每一個方塊各執行一次。

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` 在愛心獎勵或損失已授予並套用愛心之後觸發；`reward` 是條目的 `id`，`loss` 在損失時為 `true`。它會讀取 `dimension`、`entity`、`item`、`rank`、`biomes` 與 `caveRegions` 篩選鍵，`player_downed`、`player_revived` 與 `exposure_level` 也是如此。
- `player_downed` 在倒地玩家的卡片規則之後觸發；`by` 是造成最後一擊的實體，若無則為空。`player_revived` 在隊友救起玩家之後觸發；`by` 是救起者。
- `exposure_level` 在玩家某項危害的等級改變時、卡片之後觸發；`hazard` 是危害的檔案名稱，`from` 與 `to` 是舊的與新的等級，`0` 表示未暴露。玩家加入後的第一次讀數不會觸發。
- `round_start` 在主世界中回合開始時觸發一次，早於 `round_start` 卡片。`round_end` 在主世界中回合的目標結束時觸發一次，早於 `round_end` 卡片；`objective` 是目標的名稱，`winner` 是勝者的顯示名稱，若回合沒有勝者則為空。兩者都沒有 `entity` 或 `player`，也都不讀取篩選鍵。
- `team_join` 與 `team_leave` 在 `team_joined` 與 `team_left` 卡片之後觸發，對象是上線的玩家；`team` 是隊伍名稱，`teamName` 是其顯示名稱。從一個隊伍移到另一個隊伍時，先觸發 `team_leave`，再觸發 `team_join`。`intro_done` 在玩家完成世界開場介紹後觸發，每次展示觸發一次。這三者都讀取 `dimension`、`entity`、`item`、`rank`、`biomes` 與 `caveRegions` 篩選鍵。

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` 會為每一個指出擲出內容的擲骰觸發：`coin`、如 `2d6` 的記法、資料包的骰子或牌組。`what` 是該名稱，記法依 `roll` 卡片鍵的寫法完整寫出；`total` 是擲出的結果數字（牌組則給出抽到的牌在牌組中的位置，從 1 起算）。選出玩家、隊伍或平手勝者的擲骰不會觸發任何事件。它讀取 `dimension`、`entity`、`item` 與 `rank`。
- `order_done` 在工單完成時觸發，每位獲得獎勵的玩家各一次，於工單自身的獎勵之後；`sign` 是工單的 `sign` 字詞，若無則為空。
- `player_logout` 在玩家離開伺服器時觸發。`player_respawn` 在玩家重生或從終界回來後觸發。
- `player_death` 在玩家死亡時觸發，`entity_death` 在其他任何活體實體死亡時觸發，兩者都在掉落物之前。它們與 `entity_hurt` 一樣具有 `attacker` 與 `damageType`。`"cancel"` 會阻止 `entity_death`，並由 `saveHealth` 設定實體保留的生命值，對 `player_death` 則不起作用。`entity` 是死亡的那一個。
- `block_interact` 在玩家右鍵點擊方塊時於伺服器上觸發，每隻手各一次。它具有 `state`、`facing`（以文字表示的被點擊面）與 `hand`，`"cancel"` 會阻止點擊。除了 `dimension`、`entity` 與 `item` 之外，它也會讀取 `block` 篩選鍵。
- `entity_hurt` 也會取得 `hurt`。`hurt.getAmount()` 是傷害，`hurt.setAmount(value)` 將其替換為零或以上的數字。兩者都是護甲之前的傷害，因此護甲與附魔仍會減少實體最終承受的傷害；設為零則取消該次攻擊的傷害。
- `loot_drop` 在腳本回傳 `"cancel"` 時，清除生物的所有掉落物。
- `block_break` 會取得 `drops`，這是一個物件，具有 `drops.clear()`（移除方塊的所有掉落物）與 `drops.add(item, count)`（每次破壞時加入一組至多 32 個的堆疊）。只有當方塊會掉落物品且破壞未被取消時，才會變更掉落物。

在 `loot_drop` 中，`drops` 是生物掉落物的清單。`drops.size()` 計算數量，`drops.stack(index)` 為某個索引的物品堆疊，`drops.remove(index)` 取出其中一個，`drops.clear()` 全部取出，`drops.add(item, count)` 新增一個堆疊，該堆疊會出現在生物死亡的位置。每次死亡，腳本最多可新增 32 個堆疊。超過時會以 `A loot_drop script can add at most 32 stacks` 停止腳本；未知的物品或小於 1 的數量則以 `Unknown item` 停止，與任何腳本錯誤相同。

在 `loot_roll` 中，`drops` 是該戰利品表擲出的清單，具有相同的方法。32 個堆疊的上限以每次擲出計算，錯誤訊息為 `A loot_roll script can add at most 32 stacks`。

`mod_event` 讓腳本以類別名稱監聽其他模組或遊戲本身的事件。將完整類別名稱填入 `class`。以下情況下，項目會被忽略，日誌會說明原因：

- 缺少 `class`：`a mod_event needs a class`。
- 類別不存在：`the class <name> was not found`。
- 類別不是可監聽的 Forge 事件：`the class <name> is not a Forge event`。
- `bus` 指定了未知的匯流排：`the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`。
- 類別為抽象類別且 `subclasses` 不是 `true`：`the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`。

Forge 大多數事件都發佈在預設的 `forge` 匯流排上。部分位於 `net.minecraftforge.event.terraingen` 下的世界生成事件有各自的匯流排。在 `terrain_gen` 上的有：`InitNoiseGensEvent`、`InitMapGenEvent`、`PopulateChunkEvent$Populate`、`DecorateBiomeEvent$Decorate`、`SaplingGrowTreeEvent`、`WorldTypeEvent$BiomeSize`、`WorldTypeEvent$InitBiomeGens`、`BiomeEvent$GetVillageBlockID` 與 `BiomeEvent$CreateDecorator`。在 `ore_gen` 上的有：`OreGenEvent$Pre`、`OreGenEvent$Post` 與 `OreGenEvent$GenerateMinable`。同一套件中的其他事件，例如 `PopulateChunkEvent$Pre` 與 `DecorateBiomeEvent$Post`，仍留在 `forge` 上。若項目的類別所發佈的匯流排與其 `bus` 不同，該項目會被保留，日誌會警告 `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`。每個保留的項目都會記錄一行 `mod_event hears <name> on the <bus> bus`，讓日誌顯示各項目所監聽的匯流排。

只有該確切的類別才算數，除非 `subclasses` 為 `true`。設定後，延伸 `class` 的任何類別之事件也會觸發腳本，且日誌行的結尾會加上 `, and every event that extends it`。腳本只在伺服器執行緒上執行，位於事件實體或世界所在的世界中；若事件兩者皆無，則在主世界中執行。由腳本本身引發的同類別事件不會再次執行它。腳本會取得 `rdpl`、`event`（事件物件）與 `player`（事件相關的玩家，若無則為 `null`）。對於鐵砧更新（`net.minecraftforge.event.AnvilUpdateEvent`），`player` 是鐵砧旁的玩家，腳本在該玩家所在的維度執行。對於附魔等級事件（`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`），腳本在附魔台所在的維度執行，`pos` 是附魔台，`player` 是距離附魔台 8 格內最近的玩家，若無則為 `null`。`mod_event` 的 `filter` 接受 `dimension`，以及事件所關於實體的 `rank`。`every` 與其他鍵的作用與任何事件相同。`"cancel"` 的結果會取消該事件（若該事件可以取消）。

#### 載入器匯流排之外的 hook

有些模組保有自己的事件匯流排，從不向 Forge 發佈事件。`mod_event` 項目若使用 `hook` 而非 `class`，會透過該模組提供的方法，在其匯流排上註冊一個監聽器，每當模組呼叫該監聽器時就執行腳本。

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| 鍵       | 必填 | 值   | 作用                                                                                               |
| -------- | ---- | ---- | -------------------------------------------------------------------------------------------------- |
| `class`  | 是   | 文字 | 持有該方法的類別完整名稱，或持有 `field` 的類別                                                    |
| `field`  | 否   | 文字 | `class` 中的靜態欄位，其值為呼叫方法的物件。若方法是靜態的，省略此項                               |
| `method` | 是   | 文字 | 接收監聽器的方法。必須恰好接受一個參數，且該參數必須是介面。多載時以 `register(Type)` 指定其中一個 |

項目只能使用 `hook` 或 `class` 其中之一，且 `hook` 只會在 `mod_event` 上讀取。`every`、含 `dimension` 與 `rank` 的 `filter`，以及其他鍵，與任何 `mod_event` 相同。腳本會取得 `args`（模組傳給監聽器的引數清單）與 `rdpl`；若其中一個引數是玩家，也會取得 `player`。只有當監聽器方法回傳布林值時，`"cancel"` 的結果才會回傳給模組。

當模組在伺服器執行緒上呼叫監聽器時，腳本會立即執行。從用戶端主執行緒的呼叫會被丟棄。從其他任何執行緒、且伺服器正在執行時的呼叫，會排入容量為 256 的佇列，由下一個伺服器刻開始執行，模組會立即拿到零值。佇列滿了之後，新的呼叫會被丟棄。沒有伺服器執行時，呼叫會被丟棄。

伺服器啟動前尚未載入的類別，或尚無值的欄位，不是錯誤：該項目會等待，並在伺服器啟動後再試一次。伺服器啟動後的重新載入若遇到同樣的情況，會立即被拒絕。重新載入時，已有監聽器的 hook 不會再註冊第二個監聽器。

| 情況                          | 日誌行                                                                                                         |
| ----------------------------- | -------------------------------------------------------------------------------------------------------------- |
| 伺服器啟動前尚未就緒          | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                        |
| 首次註冊一個監聽器            | `<id>: mod_event hook registered one listener through <key>`                                                   |
| 每次載入項目                  | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                   |
| 找不到類別                    | `<id>: hook class <class> was not found, ignoring it`                                                          |
| 找不到欄位                    | `<id>: hook field <field> was not found in <class>, ignoring it`                                               |
| 欄位無法讀取                  | `<id>: hook field <field> could not be read: <error>, ignoring it`                                             |
| 欄位沒有值                    | `<id>: hook field <field> of <class> has no value, ignoring it`                                                |
| 找不到方法                    | `<id>: hook method <method> was not found in <class>, ignoring it`                                             |
| 多載                          | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`             |
| 非靜態且未指定欄位            | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                            |
| 參數數量錯誤                  | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                        |
| 參數不是介面                  | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                    |
| 模組的呼叫失敗                | `<id>: the mod_event hook call <key> failed: <error>`                                                          |
| 在其他類型的事件上使用 `hook` | `<id>: hook is only read for a mod_event, ignoring the entry`                                                  |
| 同時使用 `hook` 與 `class`    | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                             |
| 缺少 `class` 或 `method`      | `<id>: a hook needs a class and a method, ignoring it`                                                         |
| 佇列已滿                      | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`，每次湧入只記錄一次 |

這些日誌行中，`<id>` 為資源包命名空間與項目檔案，`<key>` 為類別、欄位（若有）與方法，以 `class.field#method` 的形式寫出，例如 `mymod.api.MyBus.INSTANCE#register`。

#### 來自用戶端的訊息

用戶端腳本使用 `rdpl.send(name, values)` 向伺服器傳送訊息，名稱為 `pack:<name>` 且帶有 `"from": "client"` 的腳本事件項目會接收它。伺服器只會聽取項目接受的內容。

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

在用戶端上，`rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` 即可送出訊息。名稱為小寫的 `<namespace>:<path>`，項目的 `event` 則為 `pack:` 加上該名稱。

| 鍵        | 必填                  | 值                   | 預設     | 作用                                                                                                                                                                                                                                                                     |
| --------- | --------------------- | -------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`    | 否                    | `server` 或 `client` | `server` | `client` 讓項目只聽取來自用戶端的訊息，伺服器腳本送出的 `pack:` 事件不會到達它。只有 `pack:` 事件會讀取此欄。其他值會被記錄，且該項目被忽略                                                                                                                              |
| `accepts` | `from` 為 `client` 時 | 物件                 | 無       | 訊息可包含的值，每個名稱一條規則。列表為允許的文字或數字。`{ "min": 1, "max": 5 }` 表示該範圍內的數字。`{ "length": 40 }` 表示最多該字數的文字。每個具名的值都必須存在，任何其他值都會使整則訊息被丟棄。只有 `from` 為 `client` 的項目會讀取此欄，沒有它時該項目會被忽略 |
| `every`   | 否                    | 整數刻               | `1`      | 對 `from` 為 `client` 的項目而言，同一玩家送出同名兩則訊息之間的最短時間。更早送出的訊息會被丟棄，且不記錄日誌                                                                                                                                                           |

項目的腳本會在伺服器上為送出訊息的玩家執行。它會取得 `rdpl`、`player`、`pos`（玩家所站的方塊）與 `message`，其中 `message` 是一個包含已檢查值的物件。這些值不會展開到其他名稱中，因此用戶端無法覆寫 `rdpl` 或 `player`。項目的 `runs`、`when`、`cancel` 與 `deny` 的運作方式與其他任何項目相同。

訊息是一個扁平物件，內含文字、數字，以及 `true` 或 `false`，JSON 最多 2048 位元組，名稱最多 96 個字元。`rdpl.send` 遇到不良名稱、巢狀值或文字過多時，會以腳本錯誤拒絕，且不送出任何內容。伺服器會丟棄沒有對應項目的訊息、未通過 `accepts` 規則的訊息，以及格式錯誤或過大的訊息。每個名稱與原因在下次重新載入前只記錄一次丟棄：

`Client message '<name>' from <player> dropped: <reason>`

其中原因為 `no entry`、`not accepted` 或 `malformed`。`from` 未知的項目、`from` 為 `client` 卻沒有 `accepts` 的項目、名稱不是 `pack:` 開頭的項目，或非 `from` 為 `client` 的項目卻有 `accepts`，都會被記錄並忽略。`accepts` 中的錯誤規則同樣會使該項目被忽略。

### 按鍵綁定檔

`<namespace>/keybinds/*.json`（RDPL 用戶端）

檔名由你決定，只會讀取該資料夾，多個檔案會疊加。每個檔案宣告一個按鍵。用戶端會把它加入控制設定畫面，歸在其 `category` 之下。

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

按下按鍵時，用戶端只會把按鍵綁定的 ID 送到伺服器。伺服器接著為該玩家開始 `runs`（若有設定），並觸發該按鍵綁定的所有 `key_press` 腳本項目。兩者都會等待 `cooldown`，以刻計算，並在用戶端與伺服器上各自檢查。用戶端只能回報哪一個已宣告的按鍵被按下，因此按鍵綁定不需要用戶端腳本，也不需要列出可接受的值。

按鍵綁定的 ID 是其命名空間加上不含 `.json` 的檔名，例如 `mypack:board`。`key_press` 項目用 `keybind` 篩選鍵指定它。

`command` 讓原版用戶端也能透過資源包指令做同一件事：執行它等同於按下按鍵，冷卻、函式與 `key_press` 項目都相同。

按鍵綁定是 RDPL 用戶端的功能，和材質一樣，因此原版用戶端不會有這個按鍵。在 1.12.2 上，資源重新載入新增的按鍵綁定無需重新啟動即可出現。

| 鍵         | 必填 | 值       | 預設   | 作用                                                                                                                                                          |
| ---------- | ---- | -------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | 是   | 按鍵名稱 | 無     | 遊戲認得的按鍵，例如 `key.keyboard.g`。無法識別的名稱會寫入日誌，且不註冊該按鍵                                                                               |
| `name`     | 是   | 文字     | 無     | 控制設定畫面中的標籤。`key.mypack.board` 這類語言鍵會在該處翻譯，一般文字照原樣顯示。含冒號的名稱，或已被另一個按鍵綁定使用的名稱，會寫入日誌，且該檔案被忽略 |
| `category` | 否   | 文字     | `RDPL` | 按鍵在控制設定畫面中所屬的分組                                                                                                                                |
| `runs`     | 否   | 文字     | 無     | 按下時為玩家開始，寫法與腳本事件的 `runs` 相同：函式、`card:<id>`、`dialog:<id>` 或 `command:<line>`                                                          |
| `cooldown` | 否   | 整數，刻 | `0`    | 同一按鍵兩次按下之間的最短時間。小於 `0` 的值視為 `0`                                                                                                         |
| `command`  | 否   | 小寫名稱 | 無     | 指令的名稱，由小寫字母、數字與底線組成。需要 `runs` 為函式，否則指令會寫入日誌並捨棄，按鍵綁定仍可使用                                                        |
| `when`     | 否   | 物件     | 無     | 與其他檔案相同的條件，如同對話的 `when`，在送出按鍵前於用戶端檢查。也可接受 `script` 或 `scriptFile`，並以真值結果為準                                        |
| `requires` | 否   | 字串清單 | 無     | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與任何定義相同                                                                                            |

沒有 `key` 或沒有 `name` 的檔案會寫入日誌並被忽略。

`when`，或回傳假值的 `script`，會在送出按鍵前於用戶端檢查，未達成時不會送出任何東西。`when` 含有僅限伺服器的鍵時，整個檔案會被忽略。重新載入時若預設按鍵或類別已改變，玩家自行設定的按鍵仍會保留。被重新命名或移除的按鍵綁定仍會列出，但在重新啟動前不會有任何作用。重複的 `name` 會被拒絕並報錯。

### 模組名稱檔

`<namespace>/mod_names/*.json`（RDPL 用戶端）

檔名由你決定，只會讀取該資料夾，多個檔案會疊加。每個檔案為一個已載入的模組更名：更名的是 Forge 模組清單中的名稱，以及 JEI 與 HWYLA 在物品提示框中顯示的模組名稱列，兩者讀取的是同一個名稱。

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| 鍵            | 必填   | 值       | 預設 | 作用                                                               |
| ------------- | ------ | -------- | ---- | ------------------------------------------------------------------ |
| `mod`         | 是     | 模組 ID  | 無   | 要更名的模組。沒有 `mod` 的檔案會寫入日誌並被忽略                  |
| `name`        | 二選一 | 文字     | 無   | 模組的新名稱                                                       |
| `description` | 二選一 | 文字     | 無   | 模組清單中該模組的新描述                                           |
| `requires`    | 否     | 字串清單 | 無   | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與任何定義相同 |

檔案至少需要 `name` 與 `description` 其中之一。未載入的模組會被忽略並寫入日誌；當兩個檔案為同一模組更名時，後面的檔案會取代前面的。模組名稱檔是 RDPL 用戶端的功能，因此伺服器設定的 `vanillaClients` 選項開啟時，它們會被關閉。

### HUD 檔

`<namespace>/hud/*.json`（RDPL 用戶端）

檔名由你決定，只會讀取該資料夾，多個檔案會疊加。每個檔案在遊戲畫面的 HUD 上繪製一列部件。用戶端根據伺服器送來的同步值繪製，因此伺服器腳本設定同步值就會移動進度條。除非某個部件的類型為 `script`，否則用戶端不會為此執行任何腳本，見 [HUD 腳本](#hud-腳本)。

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

部件在一列中由左至右排列，部件之間留有少量間距。`line` 不佔用列中的空間。每個部件的 `x` 與 `y` 會使其偏離原位。檔案的 `offset` 會使整列偏離其錨點。不可用的部件會寫入日誌並略過；沒有任何可用部件的檔案會寫入日誌並被忽略。

在 `value` 與 `max` 中，整個值為 `{name}` 時會讀取該名稱的同步數字。在 `text` 中，`{name}` 會被替換為同步值，而 `{name|fallback}` 在未設定任何值時顯示備用文字。

這些值是內建的，部件可像同步值一樣在 `value`、`max` 與 `text` 中依名稱讀取它們。檔案的 `show` 檢查看不到這些值：

| 名稱            | 值                                                                                  |
| --------------- | ----------------------------------------------------------------------------------- |
| `weight`        | 攜帶的重量，依物品重量規則計算，即重量條所計算的數值                                |
| `weight_max`    | 玩家的重量上限，含加成                                                              |
| `season`        | 目前季節的名稱，為文字                                                              |
| `day`           | 世界的天數                                                                          |
| `hunger`        | 玩家的飽食度，從 0 到 20                                                            |
| `screen_width`  | 螢幕的寬度，以 GUI 縮放後的像素計                                                   |
| `screen_height` | 螢幕的高度，以 GUI 縮放後的像素計                                                   |
| `mouse_x`       | 滑鼠的水平位置，以 GUI 縮放後的像素計。沒有畫面開啟時，滑鼠讀取為螢幕中央           |
| `mouse_y`       | 滑鼠的垂直位置，以 GUI 縮放後的像素計，從頂端起算。沒有畫面開啟時，它讀取為螢幕中央 |

同名的同步值永遠不會顯示：內建值優先。

檔案鍵：

| 鍵         | 必填 | 值                                                                                                   | 預設       | 作用                                                             |
| ---------- | ---- | ---------------------------------------------------------------------------------------------------- | ---------- | ---------------------------------------------------------------- |
| `requires` | 否   | 字串清單                                                                                             | 無         | 必須存在的模組 ID、資源包命名空間或 `config:` 選項               |
| `anchor`   | 否   | `top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom` 或 `bottom_right` | `top_left` | 整列在螢幕上的位置。其他值會寫入日誌，且該檔案被忽略             |
| `offset`   | 否   | `[x, y]`，兩個整數                                                                                   | `[0, 0]`   | 使整列從錨點偏移，單位為像素。其他數量會寫入日誌，且該檔案被忽略 |
| `show`     | 否   | 物件                                                                                                 | 永遠顯示   | 何時顯示此列，使用下方的顯示鍵                                   |
| `parts`    | 是   | 物件清單                                                                                             | 無         | 部件，由左至右繪製。見下方的部件鍵                               |

顯示鍵。沒有 `show` 時此列永遠顯示，繪製時會檢查每個鍵：

| 鍵         | 必填 | 值                            | 預設   | 作用                                                                                                                   |
| ---------- | ---- | ----------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------- |
| `synced`   | 否   | 同步值名稱                    | 無     | 下方各鍵所測試的同步值。沒有 `synced` 時，下方各鍵不測試任何東西                                                       |
| `is`       | 否   | 文字、數字或真假值            | 無     | 搭配 `synced`：值必須等於此值                                                                                          |
| `isNot`    | 否   | 文字、數字或真假值            | 無     | 搭配 `synced`：值不可等於此值                                                                                          |
| `atLeast`  | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且等於或大於此值                                                                          |
| `atMost`   | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且等於或小於此值                                                                          |
| `above`    | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且嚴格大於此值                                                                            |
| `below`    | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且嚴格小於此值                                                                            |
| `set`      | 否   | 布林值                        | `true` | 搭配 `synced`：`true` 需要該值已設定，包括由預設值設定。`false` 只在該值未設定時顯示此列                               |
| `data`     | 否   | 一項檢查或其清單              | 無     | 檢查寫法與同步資料一節相同，每一項都必須成立                                                                           |
| `stage`    | 否   | 階段名稱，或清單              | 無     | 只在用戶端持有所列的每個階段時顯示                                                                                     |
| `notStage` | 否   | 階段名稱，或清單              | 無     | 用戶端持有任一所列階段時隱藏                                                                                           |
| `holds`    | 否   | 物品 ID、`#` 標籤或 `*`       | 無     | 只在主手或副手持有符合的物品時顯示                                                                                     |
| `screen`   | 否   | `none`、`any`，或畫面類別名稱 | `any`  | `none` 只在沒有開啟任何畫面時顯示，`any` 只在有開啟畫面時顯示。類別名稱（例如 `GuiInventory`）會比對該畫面，不分大小寫 |
| `when`     | 否   | 物件                          | 無     | 條件與[用戶端事件](#用戶端事件)相同。僅限伺服器的鍵會記錄一則錯誤並被忽略，其他鍵仍會計入                              |

部件鍵。每個部件都接受 `type`（必要）、`x`、`y`（整數，預設 `0`）與 `alpha`（0 到 1，預設 `1`）：

| 鍵          | 用於                          | 值                                                                         | 預設                                                              | 作用                                                                                                  |
| ----------- | ----------------------------- | -------------------------------------------------------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `type`      | 每個部件                      | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line` 或 `script` | 無                                                                | 要繪製的部件。其他值會寫入日誌，且略過該部件。類型為 `script` 的部件另外接受 `script` 或 `scriptFile` |
| `text`      | `text`                        | 含 `{name}` 或 `{name\|fallback}` 的文字                                   | 空                                                                | 繪製的文字。其寬度依文字量測                                                                          |
| `texture`   | `icon` 必要，`rectangle` 可選 | 材質路徑，`namespace:path`                                                 | 無                                                                | 繪製的圖片。沒有材質的 `icon` 會寫入日誌並略過。`rectangle` 若有材質，會繪製該圖片而非其顏色          |
| `item`      | `item` 必要                   | 物品 ID                                                                    | 無                                                                | 繪製的物品。沒有物品的 `item` 會寫入日誌並略過                                                        |
| `value`     | `bar`                         | 數字，或 `{name}` 表示同步數字                                             | `0`                                                               | 進度條的填滿程度，相對於 `max`                                                                        |
| `max`       | `bar`                         | 數字，或 `{name}` 表示同步數字                                             | `100`                                                             | 使進度條填滿的值                                                                                      |
| `color`     | `bar`、`rectangle`、`line`    | 十六進位顏色                                                               | `#FFFFFF`                                                         | 進度條的填色、矩形的顏色，或線條的顏色                                                                |
| `back`      | `bar`                         | 十六進位顏色                                                               | `#000000`                                                         | 進度條後方的底色                                                                                      |
| `from`      | `gradient`                    | 十六進位顏色                                                               | `#FFFFFF`                                                         | 漸層的起始顏色                                                                                        |
| `to`        | `gradient`；`line` 必要       | 漸層為十六進位顏色；線條為 `[x, y]`                                        | 漸層為 `#000000`                                                  | 線條的終點，相對於部件的位置                                                                          |
| `direction` | `gradient`                    | `vertical` 或 `horizontal`                                                 | `vertical`                                                        | 漸層的方向。其他值一律視為 `vertical`                                                                 |
| `width`     | 除 text 外的每個部件          | 整數像素                                                                   | 進度條 `80`；icon、item、rectangle、gradient 為 `16`；line 為 `1` | 部件的寬度                                                                                            |
| `height`    | 除 text 與 line 外的每個部件  | 整數像素                                                                   | 進度條 `8`；其他為 `16`                                           | 部件的高度                                                                                            |

十六進位顏色的寫法與定義中其他地方相同，有無開頭的 `#` 皆可。

### 用戶端事件

`assets/<namespace>/scripts/client/*.json`（RDPL 用戶端）

檔名由你決定，只會讀取該資料夾，多個檔案會疊加。用戶端事件在用戶端上執行。每個項目指定一種事件種類，以及至少一個動作：顯示或隱藏 HUD 元素、播放音效、新增除錯行、設定方塊高亮的顏色，或執行腳本。沒有任何這些動作的項目會寫入日誌並被忽略。用戶端事件不會傳送任何資料到伺服器，也沒有 `runs` 與 `cooldown`；按下按鍵請用按鍵綁定，訊息則用用戶端腳本的 `rdpl.send`。

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| 種類              | 觸發時機                                                                                       |
| ----------------- | ---------------------------------------------------------------------------------------------- |
| `client_start`    | 遊戲開始後的第一個用戶端刻，只觸發一次。沒有玩家，因此帶有 `when` 的項目永遠不會執行           |
| `client_login`    | 用戶端每次加入世界時                                                                           |
| `client_logout`   | 用戶端離開世界時。沒有玩家，因此帶有 `when` 的項目永遠不會執行                                 |
| `client_tick`     | 每 `every` 個用戶端刻，針對該玩家。`every` 預設為 `20`，且至少為 `1`                           |
| `debug_text`      | 每次建立 F3 畫面時，於顯示除錯資訊期間。其 `line` 會加在左側，或在 `side` 指定為右側時加在右側 |
| `block_highlight` | 每次即將繪製方塊的外框時。該項目以其 `color` 與 `alpha` 繪製一個方框，取代原版外框             |
| `tooltip`         | 每次建立物品提示框時，於包內自己的提示行之後。只執行其腳本                                     |
| `screen_open`     | 畫面開啟前，關閉畫面時不會觸發。`"cancel"` 會阻止畫面開啟                                      |
| `key_press`       | 按下按鍵綁定檔的按鍵時（以伺服器所接收的為準）。項目在 `key` 中指定按鍵綁定                    |
| `client_event`    | 用戶端上發出 `class` 中指定之類別的 Forge 事件時，且此時有玩家在場                             |

`hud_draw` 不是獨立的種類：它是 HUD 檔中的腳本部件，見 [HUD 腳本](#hud-腳本)。`screen_close` 在載入時會以 `not available on this version yet` 被拒絕。

用戶端事件可接受 `filter`，其中有 `dimension`。`tooltip` 另可用 `item` 與 `food`，`block_highlight` 另可用 `block`、`item` 與 `food`。`every` 只在 `client_tick` 上計算；用在其他種類時會寫入日誌並忽略。

用戶端事件的鍵：

| 鍵           | 必填                | 值                                             | 預設      | 作用                                                                                |
| ------------ | ------------------- | ---------------------------------------------- | --------- | ----------------------------------------------------------------------------------- |
| `requires`   | 否                  | 字串清單                                       | 無        | 必須存在的模組 ID、資源包命名空間或 `config:` 選項                                  |
| `event`      | 是                  | 上表十種事件種類之一                           | 無        | 事件種類。未知或缺少的種類會寫入日誌，且該項目被忽略                                |
| `every`      | 否                  | 整數刻，至少為 1                               | `20`      | 用戶端刻之間的執行間隔，只用於 `client_tick`                                        |
| `filter`     | 否                  | 物件                                           | 全部      | 上述的篩選鍵                                                                        |
| `when`       | 否                  | 物件                                           | 無        | 用戶端可測試的條件。用戶端無法讀取的鍵會拒絕該項目，日誌會寫出此鍵（見下方）        |
| `show`       | 否                  | HUD 檔 ID 清單                                 | 無        | 再次顯示這些 HUD 元素，例如 `mypack:mana`                                           |
| `hide`       | 否                  | HUD 檔 ID 清單                                 | 無        | 隱藏這些 HUD 元素，直到同一 ID 的 `show` 執行為止                                   |
| `sound`      | 否                  | 音效事件 ID                                    | 無        | 播放此音效。未註冊的 ID 會寫入日誌一次，且不播放任何聲音                            |
| `volume`     | 否                  | 數字                                           | `1.0`     | 音效的音量                                                                          |
| `pitch`      | 否                  | 數字                                           | `1.0`     | 音效的音調                                                                          |
| `line`       | `debug_text` 必要   | 含 `{name}` 佔位符的文字                       | 無        | 加入 F3 畫面的行。只允許用於 `debug_text`，且在該種類中必要                         |
| `side`       | 否                  | `left` 或 `right`                              | `left`    | 這行放在 F3 畫面的哪一欄。只用於 `debug_text`                                       |
| `color`      | 否                  | 十六進位顏色                                   | `#000000` | 方框的顏色。只用於 `block_highlight`                                                |
| `alpha`      | 否                  | 0 到 1 的數字                                  | `0.4`     | 方框的透明度。只用於 `block_highlight`                                              |
| `script`     | 否                  | 文字                                           | 無        | 要執行的行內 JavaScript，見 [用戶端腳本](#用戶端腳本)。不可與 `scriptFile` 同時使用 |
| `scriptFile` | 否                  | 路徑                                           | 無        | `scripts/` 下同一命名空間中的路徑，以 `.js` 結尾                                    |
| `key`        | `key_press` 必要    | 按鍵綁定 ID                                    | 無        | 項目所監聽的按鍵綁定，例如 `mypack:board`。只用於 `key_press`                       |
| `class`      | `client_event` 必要 | 文字                                           | 無        | 要監聽的 Forge 事件類別完整名稱，與 `mod_event` 相同。只用於 `client_event`         |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low` 或 `lowest` | `low`     | 監聽此事件時所用的優先順序。僅用於 `client_event`                                   |
| `bus`        | 否                  | `forge`、`terrain_gen` 或 `ore_gen`            | `forge`   | 該類別發出所在的事件匯流排。只用於 `client_event`                                   |
| `subclasses` | 否                  | 布林值                                         | `false`   | `true` 時，也會對所有繼承 `class` 的事件類別執行該項目。只用於 `client_event`       |

用戶端可以測試 biomes、dimension、時鐘鍵、season、environments、advancement、gameMode、worn、holds、data、階段標籤、team、notTeam、anyTeam 與 dietAtLeast。它無法測試 structures、caveRegions、gate、portway、network、via，以及搭配 scoreAtLeast、luckAtLeast 或 luckAtMost 的 objective；使用其中任何一項的項目都會被略過並報錯。此類項目會記錄為：`when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`。其餘的 `when` 鍵與伺服器端相同。帶有 `script` 的 `when` 同樣會被拒絕：`a client event cannot use a when script, ignoring the entry`。

#### 用戶端腳本

帶有 `script` 或 `scriptFile` 的用戶端項目，會在每次事件觸發時於用戶端執行緒上執行，且須先通過項目的 `filter` 與 `when`。腳本會取得用戶端的 [rdpl 物件](#用戶端-rdpl-物件)、`player`（註明之處為 `null`），以及該種類的值：

| 種類                                                           | 腳本另外取得                                                                                                             | 回傳 `"cancel"` 的結果                               |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- |
| `client_start`、`client_login`、`client_logout`、`client_tick` | 沒有其他內容。`client_start` 與 `client_logout` 沒有玩家，因此 `player` 為 `null`                                        | 略過項目自己的 `show`、`hide` 與 `sound`             |
| `tooltip`                                                      | `item`（物品堆疊）、`lines`（提示行的清單，腳本會原地編輯）、`advanced`（按下 F3+H 時為 true）。`filter.item` 會挑選物品 | 無                                                   |
| `screen_open`                                                  | `screen`（新畫面的簡單類別名稱，例如 `GuiInventory`）與 `title`（容器畫面的容器名稱，否則為空）                          | 畫面不會開啟，後續的項目也不會執行                   |
| `key_press`                                                    | `key`（按鍵綁定 ID）                                                                                                     | 略過項目自己的 `show`、`hide` 與 `sound`             |
| `debug_text`                                                   | `left` 與 `right`，即包內加入 F3 各欄的行清單。清單中只有包內自己的行，`line` 列在最前，BetterF3 下亦然                  | 無                                                   |
| `block_highlight`                                              | 所看向方塊的 `pos` 與 `state`                                                                                            | 隱藏方框。若沒有此結果，項目原本會繪製的方框仍會保留 |
| `client_event`                                                 | `event`（事件物件）。沒有玩家時會略過該項目                                                                              | 若該事件可以取消，則取消事件                         |

項目自己的 `show`、`hide` 或 `sound` 會先執行，除非腳本回傳 `"cancel"`，否則這些動作接著執行。

#### HUD 腳本

類型為 `script` 的 HUD 檔部件會以程式碼繪製。該列的 `show` 仍決定是否繪製，而 `script` 部件不佔用列中的空間。

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

`script` 部件接受 `script` 或 `scriptFile`。`scripts/client` 中的 `hud_draw` 項目會在載入時被拒絕。腳本會取得 `width` 與 `height`（畫面大小）以及 `draw`。`draw` 只在該次執行期間有效，執行結束後使用即為腳本錯誤：

| 呼叫                                                     | 繪製內容                                                                |
| -------------------------------------------------------- | ----------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | 在該位置以十六進位顏色繪製文字                                          |
| `draw.bar(x, y, width, height, value, max, color, back)` | 以 `color` 繪製填入 `value`（相對於 `max`）的進度條，並以 `back` 為背景 |
| `draw.icon(texture, x, y, width, height)`                | 繪製材質路徑 `namespace:path` 的圖片                                    |
| `draw.item(item, x, y)`                                  | 繪製該 ID 的物品，16 像素                                               |
| `draw.rect(x, y, width, height, color, alpha)`           | 填滿的矩形，`alpha` 為 0 到 1                                           |

呼叫依序執行，因此較後的呼叫會蓋過較前的。`x` 與 `y` 是從畫面左上角算起的像素，不是從檔案的 `anchor` 算起。

### 登錄表腳本

`<namespace>/scripts/registries/*.json`

檔名由你決定，只讀取該資料夾，多個檔案會疊加。登錄表腳本會在遊戲載入時把物件加入遊戲登錄表，這是資源包本身做不到的。它需要 `content` 類別的 `load` 開啟、`vanillaClients` 關閉，與方塊和物品相同。

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| 鍵           | 必填   | 值         | 預設 | 作用                                                                            |
| ------------ | ------ | ---------- | ---- | ------------------------------------------------------------------------------- |
| `requires`   | 否     | 字串清單   | 無   | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與任何定義中的寫法相同      |
| `registry`   | 是     | 登錄表名稱 | 無   | 要加入的登錄表，名稱與 Forge 相同，例如 `minecraft:items` 或 `minecraft:blocks` |
| `script`     | 二擇一 | 文字       | 無   | 要執行的行內 JavaScript                                                         |
| `scriptFile` | 二擇一 | 路徑       | 無   | `scripts/` 之下同一命名空間內的路徑，結尾為 `.js`                               |

腳本會在登錄表開放註冊時執行一次，那時每個模組都已完成自己的註冊。它會取得兩樣東西：

- `registry` 只有一個方法 `register(name, object)`，會以 `name` 加入 `object`。
- `java(className)` 依完整類別名稱回傳一個 Java 類別，讓腳本建立物件；每種腳本都可使用，不只登錄表腳本。類別不存在則以 `The class <name> was not found` 失敗。

腳本不會取得 `rdpl`，因為此時還沒有世界。

以下情況下，`register` 會拒絕該物件並寫入日誌，腳本則繼續執行：

- 物件不是登錄表所要的種類：`is not a <type>, not registering it`。
- 名稱不在資源包自己的命名空間中：`is not in the pack namespace <namespace>, not registering it`。
- 名稱已被佔用：`is already registered in <registry>, skipping it`。
- 登錄表本身拒絕該物件：`could not be registered`。

成功時日誌會寫入 `Script <name> registered <id> in <registry>`。

以下情況下，項目本身會被寫入日誌並忽略：

- 缺少 `registry`：`needs a registry`。
- 沒有腳本：`needs script or scriptFile`。
- 沒有模組提供該登錄表：`no mod provides the registry '<name>', ignoring it`。

登錄表腳本若失敗或超過時間限制，會被關閉直到下次重新載入。以此方式註冊的物件只具備腳本給它的內容，因此方塊或物品仍需要自己的模型、材質與語言項目。

### 任何定義中的腳本

許多定義會在其函式鍵旁接受一個腳本，且每次都使用相同的四個腳本鍵：

- `script`：以文字寫成的腳本，直接內嵌。
- `scriptFile`：`scripts/` 下 `.js` 檔的路徑，例如 `"scriptFile": "scripts/greet.js"`。`script` 與 `scriptFile` 二擇一，不可兩者都給。
- `args`：一個物件，內含腳本以 `args` 讀取的值。一支腳本可服務多個項目，各自帶有自己的值。
- `include`：先執行的 `.js` 路徑清單，與腳本位於同一範圍，因此其函式可供腳本使用。缺少的檔案會記錄一次 `Script <id> not found`。

這些鍵有兩種形式。物件形式中，接受函式 ID 的鍵也接受一個含有 `runs` 與腳本鍵的物件：

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

扁平形式中，物件本身已具有其函式鍵 `runs`（閘門到期則為 `function`），四個腳本鍵便與它並列於同一個物件中：

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| 位置             | 鍵                                      | 形式 |
| ---------------- | --------------------------------------- | ---- |
| 對話             | `opens`、`closes`                       | 物件 |
| 工單             | `wins`                                  | 物件 |
| 世界範本設定     | `pregenRuns`、`resetRuns`               | 物件 |
| 突襲             | `starts`、`onWave`、`wins`、`loses`     | 物件 |
| 隊伍             | `leadRuns`                              | 物件 |
| 棋類遊戲結果     | `wins`、`loses`、`draws`                | 物件 |
| 牌組，每張牌一項 | `runs`                                  | 物件 |
| 曝露             | `onClear`，以及關卡的 `onEnter`         | 物件 |
| 流體反應         | `function`                              | 物件 |
| 區域規則         | `enter`、`leave`                        | 物件 |
| 煙火             | `detonate`                              | 物件 |
| 生物等級檔       | `runs`                                  | 扁平 |
| 受傷規則檔       | `runs`                                  | 扁平 |
| 生成替換檔       | `runs`                                  | 扁平 |
| 排程檔           | `runs`                                  | 扁平 |
| 食物多樣性等級   | `runs`                                  | 扁平 |
| 實體階段項目     | `runs` 與 `leaveRuns`，兩者共用一支腳本 | 扁平 |
| 卡片             | `runs`                                  | 扁平 |
| 對話回覆         | `runs`                                  | 扁平 |
| 方塊掉落規則     | `runs`                                  | 扁平 |
| 生物掉落項目     | `runs`                                  | 扁平 |
| 閘門到期         | `function`，位於 `onExpire` 內          | 扁平 |
| 資料包指令       | `runs`                                  | 扁平 |

同時給定函式與腳本時，先執行函式，再執行腳本。卡片、對話回覆與閘門到期是例外：此處腳本先執行，若回傳 `"cancel"`，函式便不會執行。

卡片、閘門、區域、合成規則、對話起始或回覆、方塊掉落、生物掉落或玩家戰利品的 `when` 同樣可以在其 JSON 鍵旁帶一個 `script` 成員。腳本回傳 true 或 false，條件只有在回傳 true 時才成立。對於生物掉落，`when` 判斷的是該生物，腳本會以 `entity` 看到它。

腳本回傳 `"cancel"` 時，會在其觸發可被取消之處取消該事件：受傷規則（不造成傷害）、閘門到期（玩家在該次停留的剩餘時間內留下）、卡片、對話回覆（拒絕，並重新繪製該節點）、方塊或生物掉落腳本（掉落物被清除），以及合成規則（拒絕合成）。

腳本失敗視同沒有變動，因此壞掉的腳本不會破壞其周圍的定義。每次失敗都會記錄一則附有腳本堆疊追蹤的錯誤，直到模組設定中的 `errorLogLimit`；之後在下次重新載入前，不再記錄該腳本的錯誤。重新載入會一併清除 `memory`、排程函式與已編譯的腳本。

### 腳本檔放在哪裡

所有腳本都位於資源包的 `scripts/` 資料夾下。事件項目放在 `scripts/events/`。`.js` 檔可以放在 `scripts/` 下的任何位置，`scriptFile` 以其資源包路徑指定它，因此 `"scriptFile": "scripts/trophy_altar.js"` 會讀取 `<namespace>/scripts/trophy_altar.js`。物品同樣以 `script` 或 `scriptFile` 指定腳本（見[物品](03-blocks-and-items-2.md#物品)），資源包指令也是如此（見[資料包指令](11-reference.md#資料包指令)）。

物品腳本會在玩家用該物品右鍵點擊時於伺服器上執行。它會取得 `rdpl`、`item`（點擊所用手中的堆疊）、`hand`（文字 `MAIN_HAND` 或 `OFF_HAND`）、`player`、`pos`（被點擊的方塊，若為空中點擊則為玩家所站的方塊）與 `facing`（被點擊的面，或空中點擊時玩家所看的方向，以文字表示，如 `north` 或 `up`）。結果為 `"cancel"` 時，只會略過該物品的 `cooldown`，右鍵動作仍會發生。

指令腳本會取得 `rdpl`、`sender`（其方法見[資料包指令](11-reference.md#資料包指令)）以及每個引數各一個變數。

用戶端腳本項目放在 `scripts/client/`，其 `.js` 檔與其他檔案一樣位於 `scripts/` 下，並以 `scriptFile` 以相同方式指定。它們由用戶端而非伺服器讀取，屬於[用戶端事件](#用戶端事件)的一部分。HUD 檔也可以為某個部件指定腳本，見 [HUD 腳本](#hud-腳本)。F3+T 會重新載入它們：重新掃描資源包、清除已編譯的腳本、失敗計數、用戶端的 `memory()` 與排程函數，並重新讀取檔案。

### rdpl 物件

腳本透過 `rdpl` 與遊戲互動。它的成員如下：

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| 成員                                                             | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | 玩家；事件沒有玩家時為空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `level`                                                          | 世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `runCommand(command)`                                            | 以玩家身分執行指令；沒有玩家時以世界出生點的身分執行，權限等級為設定檔中的 `scriptLevel`（預設為 2）。成功時回傳 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `give(item, count)`                                              | 給予玩家指定數量的物品                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `actionbar(text)`                                                | 在玩家的動作列上顯示文字，沒有玩家時不做任何事                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `cooldown(item, time)`                                           | 讓該玩家的此物品進入冷卻，持續指定的時間，可以是刻數，或如 `"500ms"`、`"1.5s"` 的文字（見 `schedule`）。沒有玩家時不做任何事；未知的物品，或時間既不是數字也不是此類文字，不論有無玩家，都會拋出腳本錯誤                                                                                                                                                                                                                                                                                                                                                                                                      |
| `card(id, "key=value", ...)`                                     | 以給定的參數顯示一張卡片。ID 未知或沒有玩家時回傳 false，其餘情況回傳 true。不是 `key=value` 的引數會被忽略                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `schedule(time, function)`                                       | 在指定的時間後執行函數，且至少等 1 刻。時間可以是刻數，或帶有 `ms` 或 `s` 的數字文字，例如 `"500ms"` 或 `"0.3s"`，數字可以是小數。文字以每秒 20 刻計算並無條件進位，因此 `"3s"` 為 60 刻，`"500ms"` 為 10 刻，`"0.3s"` 為 6 刻，`"1ms"` 為 1 刻。其他文字（例如 `"junk"`）是腳本錯誤，`Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`，且不會排定任何函數。同時最多等待 1000 個函數，多出的會被丟棄。重新載入或主世界卸載時會清空佇列。由有玩家的事件排定的函數，若到期時該玩家已離線，會被丟棄             |
| `data()`, `data(player)`, `teamData(name)`                       | 可儲存的資料，具有 `get`、`set`、`has` 與 `remove`。可存放文字、數字、真假值、物件、陣列、物品堆疊與 NBT 複合標籤，並保存於世界存檔中。`get` 取得物件或陣列時是新的複本，修改後須再用 `set` 寫回才會生效；物品堆疊則以物品堆疊的形式取回。`set` 若值含有函數或其他 Java 物件、含有鍵 `rdpl_type` 的物件、包含自身的物件、巢狀超過 16 層，或存檔後超過 64 KB，會拋出腳本錯誤、指出鍵名，並保留舊值。數字以數字形式存檔，不會存成位元組。`data()` 為世界的，`data(player)` 為玩家的，`teamData(name)` 為隊伍的。`data()` 與 `teamData` 在世界沒有儲存空間時回傳 `null`，`data(player)` 在沒有玩家時拋出腳本錯誤 |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | 由如 `minecraft:diamond` 的物品 ID 與數量建立物品堆疊，第三個引數可給中繼資料值；或由堆疊的 `save()` 回傳的複合標籤建立。未知的物品、數量小於 1，或空的已存複合標籤，都會拋出腳本錯誤。此堆疊具有物品堆疊的所有方法，其自身的 `save()` 會回傳其 NBT 複合標籤，`stack(saved)` 可將它還原為相同的堆疊                                                                                                                                                                                                                                                                                                           |
| `clearData(scope)`                                               | 清空已儲存的資料。範圍為 `"world"`、`"player"`（腳本為其執行的玩家）或 `"team:<name>"`。其他範圍會拋出腳本錯誤                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sync(name, value)`                                              | 為玩家設定同步值；若事件沒有玩家，則設定世界的值。值可以是文字、數字或真假值。設定成功時回傳 true，被規則拒絕時回傳 false，日誌會說明原因。其他型別的值會拋出腳本錯誤                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `syncTo(player, name, value)`                                    | 對另一名玩家做與 `sync` 相同的事                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `syncAll(name, value)`                                           | 對世界做與 `sync` 相同的事                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `unsync(name)`                                                   | 移除玩家的值；若事件沒有玩家，則移除世界的值。原本有值時回傳 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `unsyncFor(player, name)`                                        | 與 `unsync` 相同，但作用於其他玩家。若有值可移除則回傳 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `unsyncAll(name)`                                                | 與 `unsync` 相同，但作用於整個世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `syncedFor(player, name)`                                        | 與 `synced` 相同，但作用於其他玩家：先是其自己的值，再是其隊伍的值，然後是世界的值，最後是預設值。都沒有設定時回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `synced(name)`                                                   | 依讀取時所見的值回傳：先是玩家自己的值，再是玩家隊伍的值，然後是世界的值，最後是預設值。事件沒有玩家時，為世界的值，然後是預設值。都沒有設定時回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | 檢查、新增或移除階段：GameStages 的階段，或玩家身上的標籤，由資源包的階段提供者決定（見[資源包選項](02-how-packs-work.md#資源包選項)）。沒有玩家時，`hasStage` 回傳 false，另外兩個不做任何事。資源包設定的標籤會在死亡後保留（安裝 GameStages 時，它會保留自己的標籤）                                                                                                                                                                                                                                                                                                                                       |
| `score(objective)`, `setScore(objective, value)`                 | 讀取或設定玩家在計分板目標上的分數。沒有玩家時，`score` 回傳 0，`setScore` 不做任何事。`setScore` 對未知的目標會拋出腳本錯誤，不論有無玩家                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `team()`                                                         | 玩家所在隊伍的名稱；玩家沒有隊伍或沒有玩家時為空字串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `teamMembers()`                                                  | 玩家所在隊伍中在線上玩家的唯讀清單。沒有玩家時為空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `joinTeam(name)`                                                 | 將玩家加入資料包中該名稱的隊伍，與隊伍自身的加入方式相同，因此會觸發 `team_joined` 與 `team_left` 卡片，以及 `team_join` 與 `team_leave` 事件。若資料包未定義該名稱或沒有玩家則回傳 false，否則回傳 true                                                                                                                                                                                                                                                                                                                                                                                                      |
| `teamScore(objective)`                                           | 玩家所在隊伍在某個計分目標上的分數。目標未知、玩家沒有隊伍或沒有玩家時回傳 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `addScore(objective, points)`                                    | 為玩家在資料包 `scores` 檔案的某個計分目標上加入分數，方式與擊殺或卡片相同，因此 `individuals`、`teamTotals`、`ends` 與規則的維度都會套用，達到分數的回合會結束。對沒有資料包計分的目標、回合已結束或沒有玩家時，不做任何事                                                                                                                                                                                                                                                                                                                                                                                   |
| `roundRunning()`                                                 | 回合進行中且會結束並鎖定隊伍時為 true；回合之間及沒有此類回合時為 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `rank(entity)`                                                   | 實體所擲得的生物等級鍵，如 `mypack:elite`；沒有等級時為空字串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dialog(id)`                                                     | 為玩家開啟具有該 ID 的對話，沒有說話者。對話 ID 未知或沒有玩家時回傳 false，否則回傳 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `run(kind, id, args)`                                            | 為玩家啟動卡片、對話、閘門、指令、回合或區域。`args` 是 `key` 與 `value` 配對的物件，由卡片取得；其他種類會忽略它。若資源包沒有該 ID，或需要玩家而玩家不存在，則回傳 false 並記錄原因。其他任何種類都會記錄 `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                   |
| `loot(table)`                                                    | 在玩家的位置（沒有玩家時為世界出生點）擲出該 ID 的戰利品表，例如 `minecraft:chests/simple_dungeon`，並以清單形式回傳堆疊                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `def(kind, id)`                                                  | 該種類定義的已載入 JSON，例如 `cards` 或 `dialogs`，唯讀。物件已凍結，因此請修改副本。未知種類、檔案缺失或無效，或沒有腳本在執行時，會回傳 `undefined` 並記錄原因                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `emit(name, values)`                                             | 為 `scripts/events` 中指名 `pack:<name>` 的項目觸發腳本事件，並以 `values` 作為其繫結值。其中之一取消時回傳 true，否則回傳 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `isDisabled(itemId)`                                             | 腳本執行的維度中，當 [停用的方塊與物品](04-crafting-loot-and-trade.md#停用的方塊與物品) 停用該物品時為 true。接受如 `minecraft:wool` 或 `minecraft:wool:5` 的 ID；沒有任何物品使用的 ID 會被記錄，並回傳 false                                                                                                                                                                                                                                                                                                                                                                                                |
| `hearts()`                                                       | 依愛心規則計算的玩家愛心數，如 `10`；沒有玩家時為 `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `grantHearts(id)`                                                | 授予玩家具有該 `id` 的愛心獎勵或損失，忽略其 `when`。授予成功時為 true；若沒有該條目、該條目為 `while_met`，或已達上限，則為 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gate(name)`                                                     | 具有該鍵或檔案名稱的閘門，若沒有則為腳本錯誤。其 `open()` 在閘門允許事件的玩家時為 true；`grant(player)` 為玩家開啟閘門，`revoke(player)` 則再將其關閉，與 `/rdplserver gate grant` 和 `revoke` 相同。對隊伍閘門，若玩家沒有隊伍，`grant` 回傳 false                                                                                                                                                                                                                                                                                                                                                          |
| `hasAdvancement(id)`                                             | 玩家擁有該進度時為真                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight(player)`                                                 | 依物品重量規則計算的玩家負重，與重量條所顯示的數值相同。未定義重量時為 0；對於規則不計算的玩家（例如創造模式中的玩家，除非設定了 `creative`）同樣為 0                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weightLimit(player)`                                            | 玩家的負重上限，包含加成。未定義重量時為 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.scan(player, match)`                                      | 計算玩家物品欄及其中潛影盒內符合的物品數量。`match` 為物品 ID、`#` 形式，或會逐一接收每個堆疊的函數                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.scanAt(x, y, z, match)`                                   | 同上，但針對該位置的容器方塊。在玩家無權建造的領地內且 `respectClaims` 開啟時為 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.capability(x, y, z, type)`                                | 在該位置為方塊取得 `type` 指定的處理器，`type` 可為 `"items"`、`"fluids"` 或 `"energy"`。先不指定方向詢問方塊，再依序詢問六個面。`"items"` 也接受任何一般的物品欄方塊。方塊未載入、沒有該處理器、位於玩家無權建造的領地內（且 `respectClaims` 開啟），或 `type` 為其他值時，回傳 `null`                                                                                                                                                                                                                                                                                                                       |
| `world.scanAt(who, match)`                                       | 同上，但針對實體的物品儲存空間。`who` 為實體或其 UUID 文字。實體未載入或沒有儲存空間時回傳 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.capability(who, type)`                                    | 與位置形式相同，但針對實體的儲存空間：`who` 為實體或其 UUID 文字，`type` 為 `"items"`、`"fluids"` 或 `"energy"`。實體未載入或沒有該種儲存空間時回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.biome(x, y, z)`                                           | 該位置的生態域 ID，例如 `minecraft:plains`。位置未載入時回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.caveRegion(x, y, z)`                                      | 該位置所在洞穴區域的鍵，例如 `mypack:crystal`。不在任何洞穴區域內或位置未載入時回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `claimAt(pos)`                                                   | 該位置領地擁有者的名稱，否則為空字串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.nearest(kind, x, y, z)`                                   | 該類型最近的結構，以含 `x`、`y`、`z` 的物件表示，或 `null`。`kind` 是 RDPL 已放置之結構的名稱，與 `/rdpl goto` 接受的名稱相同。它只讀取 RDPL 已記錄的位置，因此從不搜尋世界；原版結構請用 `/locate` 尋找                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.inStructure(x, y, z, id)`                                 | 位置位於該結構內，或距離已放置的結構 32 格以內時為 true。`id` 為原版結構名稱或已放置的結構名稱                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.dimension()`                                              | 世界維度特徵的唯讀檢視，包含 `beds`、`respawn`、`respawnDimension`、`spawning`、`nether`、`dayLength`、`environments`（目前啟用的環境名稱）與 `season`（季節名稱，或 `null`）。沒有定義的維度會回報原版數值                                                                                                                                                                                                                                                                                                                                                                                                   |
| `playIntro()`                                                    | 為玩家播放世界介紹，會使用 `when` 與 `requires` 對其成立的檔案，即使是他已看過、設有 `once` 的檔案也一樣。開始播放時回傳 true。沒有玩家、玩家正在閱讀另一段介紹、在原版用戶端上，或沒有適用的檔案時，回傳 false                                                                                                                                                                                                                                                                                                                                                                                               |
| `environment(dimension)`                                         | 維度 ID 目前啟用的環境名稱，例如 `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `season(dimension)`                                              | 維度 ID 目前的季節名稱；沒有季節時為 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.placeStructure(template, x, y, z)`                        | 在該位置放置結構範本。沒有該範本時回傳 false；若 `respectClaims` 開啟，且結構的任何部分位於玩家無權建造的領地內，同樣回傳 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.summon(id, x, y, z, nbt)`                                 | 在該位置生成實體，可附帶 NBT。NBT 有誤會拋出腳本錯誤（`Bad entity NBT`）；實體無法建立時，或在 `respectClaims` 開啟且該位置位於玩家無權建造的領地內時，回傳 false。NBT 為空時，生物也會得到與自然生成相同的初始生成設定                                                                                                                                                                                                                                                                                                                                                                                       |

#### 用戶端 rdpl 物件

用戶端腳本取得的 `rdpl` 較小。伺服器端的成員 `data`、`runCommand`、`give`、`summon` 與 `sync`，以及上表其餘的成員，在用戶端都不存在；呼叫其中任何一個都會導致腳本錯誤，且錯誤訊息會指出該成員名稱。

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| 成員                                | 作用                                                                                                              |
| ----------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| `player`、`level`                   | 用戶端自己的玩家與世界，僅供讀取。`client_start` 與 `client_logout` 的 `player` 為 `null`                         |
| `synced(name)`                      | 伺服器送給此用戶端的同步值，未設定時為 `null`                                                                     |
| `memory()`                          | 為整個用戶端保留的一張映射表，所有用戶端腳本共用。重新載入與離開世界時會清空                                      |
| `chat(text)`                        | 在聊天中印出一行，只有此玩家看得到                                                                                |
| `stage(tag)`                        | 用戶端持有該階段時為 true，否則為 false                                                                           |
| `season()`                          | 伺服器最後傳送給此用戶端的季節名稱                                                                                |
| `weight()`                          | 伺服器最後傳送給此用戶端的攜帶重量                                                                                |
| `keyDown(key)`                      | 該鍵被按住時為 true，名稱使用按鍵綁定檔所用的形式，例如 `key.keyboard.left.shift`。未知名稱會回傳 false           |
| `actionbar(text)`                   | 在動作列上顯示文字                                                                                                |
| `toast(title, text)`                | 以該標題與文字顯示 toast                                                                                          |
| `sound(id)`                         | 以最大音量與正常音調播放該音效事件。未註冊的 ID 會寫入日誌，且不播放任何聲音                                      |
| `send(name, values)`                | 向伺服器傳送訊息，見[來自用戶端的訊息](#來自用戶端的訊息)                                                         |
| `schedule(ticks, function)`         | 在該數量的用戶端刻之後執行函數，且不早於 1 刻。接受的時間與伺服器的 `schedule` 相同。重新載入與離開世界會清空佇列 |
| `implement(interfaceName, methods)` | 與伺服器相同，用於需要監聽器的 Java 類別。呼叫在用戶端執行緒上執行，並受 5 毫秒的上限約束                         |

`java(className)` 同樣可用，與伺服器相同。繪製相關的呼叫不在 `rdpl` 上：HUD 腳本會以 `draw` 取得它們，見 [HUD 腳本](#hud-腳本)。

### 腳本能觸及什麼

每個腳本都會取得 `java(className)`：事件腳本、物品腳本、指令執行的函數腳本、排程函數、登錄表腳本與 `calls` 腳本皆然。它會回傳完整類別名稱所對應的類別，例如 `net.minecraft.item.ItemFood`，讓腳本可以呼叫其靜態方法，或以 `new` 建立物件。它可以載入遊戲類別路徑上的任何類別，沒有允許清單，也不會拒絕任何類別，包括 `java.lang.Runtime` 與反射物件。若該類別尚未載入，呼叫會將其載入並初始化。名稱若不是類別，會以 `The class <name> was not found` 失敗。若類別需要此端沒有的類別（例如伺服器使用了方法含有僅限用戶端型別的類別），會以 `The class <name> cannot be used on this side` 失敗，並指出缺少的類別，伺服器會繼續運作。`Packages` 在所有腳本中都不存在。

`rdpl.implement(interfaceName, methods)` 會回傳一個 Java 物件，實作以完整名稱指定的介面，讓腳本可以把監聽器交給需要它的 Java 類別。`methods` 是一個物件，其函數屬性即為介面的方法，例如 `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`。呼叫該物件時，會在伺服器執行緒上執行對應的函數，並套用與其他腳本執行相同的時間上限與刻數預算。引數以腳本值的形式傳給函數，其結果會轉換為該方法的回傳型別。若物件缺少某個方法，且介面有預設方法，則執行預設方法；否則回傳該回傳型別的零值（0、false 或 null），並記錄一行日誌。`equals`、`hashCode` 與 `toString` 作用於物件本身。從伺服器執行緒以外的任何執行緒呼叫，不會執行腳本，回傳零值，並記錄一行日誌。擲出例外的函數會像其他腳本失敗一樣被記錄，且呼叫回傳零值。

### 限制

- 每次執行在 50 毫秒後停止，日誌中的錯誤會指出該腳本。引擎每 10000 個指令檢查一次時間，因此執行可能會稍微超過該限制。
- `try`/`catch` 無法讓執行在超過該限制後繼續。
- 錯誤會以腳本的資源包路徑記錄，永遠不會使遊戲崩潰。
- `every` 與篩選器會在腳本執行前檢查，以降低成本。
- 腳本會被編譯一次並快取，直到 `/rdplserver reload`。
- 用戶端腳本每次執行限時 5 毫秒。它沒有對應的設定，同樣套用每 10000 個指令檢查一次時間的機制，因此可能會稍微超過。
- 連續三次失敗或逾時的腳本會被關閉，直到下次重新載入。一次正常執行會重新計算次數，而失敗會計入該腳本，因此每次懸停都失敗的 `tooltip` 腳本在三次懸停後即會被關閉。在伺服器端，`disableOnError` 決定哪些類型會如此處理。
- 被關閉或失敗的用戶端腳本只會記錄在用戶端執行資料夾的 `logs/rdpl.log` 中，不會在聊天中通知任何人。
- 以 `rdpl.send` 送出的訊息，JSON 最多 2048 位元組，名稱最多 96 個字元，伺服器每位玩家每 `every` 刻接受一則。見[來自用戶端的訊息](#來自用戶端的訊息)。

### 腳本設定

*scripts*

這些設定位於設定檔的 `scripts` 分類，`scriptLevel` 則位於 `commands`。`commandLevels` 不在設定檔中，它放在[世界範本](06-the-world-1.md#世界範本)的 `settings` 中。

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| 鍵                      | 值                      | 預設值  | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------------- | ----------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | 事件種類清單，或 `none` | 空      | 腳本執行失敗或執行過久時，會在下次重新載入前停用的事件種類。留空時使用預設值：除 `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn` 與 `player_login` 以外的所有種類。`none` 不停用任何腳本。列出清單時會取代預設集合                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `errorLogLimit`         | 整數，`0` 表示無上限    | `0`     | 日誌為一個腳本記錄的錯誤數量。達到上限時，會有一行說明該腳本已記錄那麼多錯誤，之後的錯誤在下次重新載入前不再記錄                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `timeLimitMs`           | 毫秒，至少 1            | `50`    | 一次腳本執行在被停止前可用的時間                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `tickBudgetMs`          | 毫秒，`0` 表示無上限    | `0`     | 所有腳本在一個伺服器刻中合計可用的時間上限。超過時，將開始的腳本執行會等到下一刻，到期的排程函式則在佇列中等候                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `maxScheduledPerScript` | 整數，`0` 表示無上限    | `0`     | 一個腳本同時可等候的排程函式數量。超出的會被丟棄                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `respectClaims`         | `true` 或 `false`       | `false` | `true`：`placeStructure`、`summon`，以及 `capability` 與 `scanAt` 的位置形式，會拒絕位於腳本玩家不得建造之領地內的地點。沒有玩家時，任何領地都會拒絕。`false` 忽略領地                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `stopOnCancel`          | `true` 或 `false`       | `true`  | `true`：`mod_event` 或 hook 項目會在第一次取消時停止其事件。`false`：其餘項目仍會執行。其他所有事件一律在第一次取消時停止                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `commands.scriptLevel`  | `0` 到 `4`              | `2`     | `rdpl.runCommand` 執行其指令時所用的權限等級。`2` 允許它執行指令方塊能執行的指令，`4` 則允許任何指令                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `commandLevels`         | `name=level` 清單       | 空      | 在世界範本的 `settings` 中設定，例如 `["gate=3", "weight own=0", "talk open=2"]`。`/rdplserver` 各部分的權限等級，每個部分一項 `name=level`，等級採用 `goto` 所用的刻度：`4` 讓所有人都無法使用該部分，`3` 為管理員，`2` 包含指令方塊，`0` 為任何人。未列出的部分保留自己的等級：`card`、`data`、`portway`、`environment`、`season`、`portal` 與 `talk open` 為 `2`；`intro`、`team`、`round`、`game`、`sneak`、`talk` 與 `weight own`（即讀取自己負重的 `/rdplserver weight`）為 `0`；`claim`、`unclaim` 與 `claims` 採用領地的 `commandLevel` 設定的等級；其他所有部分為 `3`。`goto` 與 `game` 保留 `gotoLevel` 與 `gameLevels`。Tab 補全只會列出發送者可以執行的部分 |

## 控制層

*控制*

所有會阻止或改變生成的項目都被分組，每個群組在設定的 `control` 類別中有一個鍵，可設為三個值：

| 值        | 意義                                               |
| --------- | -------------------------------------------------- |
| `default` | 由資源包決定。本模組自己的預設值補上它未指定的部分 |
| `global`  | 資源包的設定會被忽略，改用本模組自己的預設值       |
| `off`     | 該群組完全停用，任何資源包都無法啟用               |

這些群組為 `ores`、`biomes`、`generators`、`structures`、`spawning`、`bedrock`、`voidWorld`、`recipes`、`terrain`、`replacements`、`villages`、`entities`、`chunks`、`blastPlaster`、`ownership`、`claims`、`commands` 和 `server`。

設定依 **生態域 → 世界範本 → 預設值** 的順序解析。設定檔只決定誰勝出，設定本身放在世界範本的 `settings` 區段中。舊版也會從設定檔讀取它們：留在那裡的值會被忽略，因此請把它移到世界範本：

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

群組的控制為 `default` 時這些設定優先，為 `global` 時會被忽略並改用預設值，為 `off` 時則不論任何資源包怎麼說，整個群組都不起作用。

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](08-game-modes.md) · [下一頁 →](09-control-2.md)
