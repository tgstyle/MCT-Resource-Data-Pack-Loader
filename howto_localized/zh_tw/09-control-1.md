[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](08-game-modes.md) · [下一頁 →](09-control-2.md)

# 控制

## 腳本

腳本只有在資源包的 JSON 指定它時才會執行，方式是 `scriptFile`（資源包中的 `.js` 檔案）或 `script`（直接寫在 JSON 裡的 JavaScript）。沒有任何 JSON 指定的 `.js` 檔案永遠不會執行。

腳本採 ES6 等級的 JavaScript，RDPL 使用模組內建的 Rhino 引擎以直譯方式執行。

以下各節先以一個可運作的腳本做導覽，再列出參考內容：事件、`rdpl` 物件、腳本收到的值、可以使用的 JavaScript，以及錯誤會記錄在哪裡。

### 開啟腳本

資源包中只要有一個格式正確的 `scripts/events/*.json` 項目，載入時腳本就會執行，`/rdplserver reload` 會重新載入。

遊戲的設定檔無法關閉事件腳本、物品腳本或 `rdpl`，日誌也不會有「因為腳本功能關閉或不被允許而略過」的記錄。

登錄表腳本是唯一的例外。它們在遊戲載入時執行，因此需要 `content` 分類的 `load` 為開啟（預設），且 `vanillaClients` 為關閉（預設）。任一項改變時，登錄表腳本永遠不會執行，也不會有任何訊息。在 `load` 開啟、`vanillaClients` 關閉的情況下，若沒有任何模組提供項目指定的登錄表，日誌會寫入 `no mod provides the registry '<name>', ignoring it`。

所以，裝了卻沒有反應的腳本，並不是被關掉了。請檢查資源包 JSON 與日誌（見[錯誤會記錄在哪裡](#錯誤會記錄在哪裡)）。

### 你的第一個腳本

這個資源包會回報箱子裡有什麼。玩家破壞箱子時，動作列會顯示箱子裡原本有幾個金錠。資源包是 `rdploader/` 中的一個 zip，結構如下：

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` 是一般的寫法：

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` 指定事件、把篩選範圍限定在箱子，並指向腳本檔案：

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`：

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

因為 `block_break` 會交出 `pos` 與 `rdpl`（見事件種類表），所以腳本可以取得這兩者。`rdpl.world.scanAt` 計算該位置容器中的金錠數量，`rdpl.actionbar` 則把文字顯示給破壞方塊的玩家。

要試用的話：

1. 把 zip 放進 `rdploader/`，然後啟動世界；或在已經執行中的世界執行 `/rdplserver reload`。
2. 放置一個箱子，在裡面放幾個金錠，然後破壞它。
3. 動作列會顯示 `Chest held 3 gold ingots, item handler: true`，數字為你放入的數量。

如果沒有反應，請打開遊戲資料夾中的 `logs/rdpl.log`。鍵拼錯、事件不存在，或 `scriptFile` 不是以 `scripts/` 開頭並以 `.js` 結尾的項目，都會在日誌中記錄檔案名稱並略過。失敗的腳本會以 `Script shrine:scripts/chest_broken.js failed: ...` 的形式記錄，並附上行號。

### 更多範例

以下範例都在 RDPLExampleScripts 資源包的 `data/shrine/` 下，最後兩個除外。

行內 `script` 會把短腳本直接放在 JSON 中，不需要 `.js` 檔案。最後的值決定結果：若最後是文字 `'cancel'`，就會取消事件。下面這個項目會拒絕玩家用棒子擊中綿羊，並讓棒子進入兩秒冷卻：

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

每次執行都從全新的變數開始，所以需要記住事情的腳本要用 `rdpl.data()` 把資料存起來。`scripts/login.js` 由 `player_login` 項目執行，用來計算玩家的造訪次數：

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

`rdpl.memory()` 是另一處可在多次執行之間保留內容的地方，也是腳本之間唯一共用的地方。它回傳一個供整台伺服器使用的對照表，每個腳本都用 `get(key)`、`set(key, value)`、`has(key)`、`remove(key)` 與 `keys()` 讀寫它。與 `rdpl.data()` 不同，它可以保存任何值，包括函式，因此一個腳本可以存放輔助函式，由另一個腳本呼叫。它從不存檔：`/rdplserver reload` 與伺服器停止都會將其清空，因此腳本發現某個鍵遺失時，應重新設定它。

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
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

| 鍵                 | 類型   | 預設值  | 意義                                                                                                                                                                                                                                                                                                |
| ------------------ | ------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 布林值 | `false` | `true`：發放物品前先清空玩家的物品欄                                                                                                                                                                                                                                                                |
| `items`            | 清單   | 無      | 要發放的物品堆。每項包含一個 `item`（例如 `minecraft:bread`，可附帶額外資料，寫法與其他地方相同）、一個 `count`（1 以上，預設為 1），以及可選的 `slot`：0 到 40 之間的數字，或 `head`、`chest`、`legs`、`feet` 或 `offhand`。已被占用的欄位會退回一般發放，而錯誤的值會記錄錯誤並使用第一個空的欄位 |
| `once`             | 布林值 | `true`  | `true`：檔案出現後，每位玩家在第一次登入時拿到物品，之後不再發放。`false`：每次登入都發放                                                                                                                                                                                                           |

`once` 旗標依玩家與資源包及檔案名稱分別保存，因此之後才加入的檔案，會把物品發給已經加入過的玩家。放不進背包的物品會掉在玩家腳邊。沒有物品或物品未知的項目，會連同檔案名稱與該項目一起記錄在日誌中，然後略過。

`rdpl.schedule` 可以延後執行函式。`scripts/altar_placed.js` 會在玩家於主世界放置金塊時執行，使用世界的資料、玩家的資料與隊伍的資料，生成一隻綿羊，並在五秒後顯示第二則動作列訊息：

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

`loot_drop` 腳本透過 `drops` 改變生物的掉落物。這個範例會從殭屍的掉落物中拿掉腐肉，並加入一顆綠寶石：

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

`loot_roll` 腳本作用於任何戰利品表的結果，不只限於生物。這個範例會對資源包的箱子表 `data/shrine/loot_tables/chests/vault.json` 的每一次擲骰加入一顆綠寶石，腳本為 `data/shrine/scripts/vault_roll.js`：

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

迴圈從後往前數，這樣移除堆疊時才不會影響尚未檢查的堆疊。

登錄表腳本會在遊戲載入時加入物品。它的項目放在 `scripts/registries/`，而不是 `scripts/events/`：

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

名稱必須位於資源包自己的命名空間，這裡是 `shrine`。物品要在遊戲中正確顯示，仍需要模型、材質與語言條目。

### 哪些 JavaScript 可以用

引擎是 Rhino，設定為 ES6 語言等級，以直譯模式執行。以下可以使用：

- `var`、`let` 與 `const`，其中 `let` 與 `const` 的作用範圍限於所在區塊
- 箭頭函式、預設參數，以及展開與其餘參數 `...`
- 樣板字串，例如 `` `Visit ${visits}` ``
- 陣列與物件的解構，可用於宣告與參數中
- `for...of`、以 `function*` 寫的產生器，以及 `Symbol`
- `Map`、`Set`、`WeakMap` 與 `WeakSet`
- `JSON.parse` 與 `JSON.stringify`，以及 `Math`（包括 `**` 運算子）
- `??`、`??=` 與 `?.`
- 字串方法如 `includes`、`startsWith`、`repeat` 與 `at`，陣列方法如 `includes`、`at` 與 `flatMap`，以及 `Object.assign` 與 `Object.fromEntries`

以下無法使用：

- `class`。它是解析器會拒絕的保留字，使用它的腳本無法編譯。請改用函式與物件。
- `async` 與 `await`，以及 `import` 與 `export`。
- 任何腳本中的 `Packages`。請改用 `java(className)`（見[腳本能接觸的內容](#腳本能接觸的內容)）。
- 瀏覽器與 Node 的名稱，例如 `console`、`setTimeout` 與 `require`。腳本不會取得它們。等待請改用 `rdpl.schedule`，不要用 `setTimeout`。

每次執行都從一組全新的變數開始：一次執行中設定的 `var` 在下次執行時就不存在了。需要保留的內容請放在 `rdpl.data()` 中。

一次執行在約 50 毫秒後停止（見[限制](#限制)），呼叫堆疊超過 200 層則會失敗。

### 腳本取得的值

每個事件都會交給腳本自己的值（見事件種類表）。這些是遊戲本身的物件，因此腳本呼叫的是遊戲的 Mojang 方法名稱，例如 `pos.getX()` 與 `player.getScoreboardName()`。RDPL 會對應遊戲中混淆過的成員名稱。

下表列出常用的方法，但任何有 Mojang 名稱的方法都能使用。例外是以遊戲型別作為參數的方法（例如 `DamageSource`），事件腳本無法呼叫它，因為腳本無法建立這種物件。

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`（方塊位置）：

| 成員                                     | 提供的內容           |
| ---------------------------------------- | -------------------- |
| `getX()`, `getY()`, `getZ()`             | 座標，為數字         |
| `above()`, `below()`                     | 上方或下方一格的位置 |
| `north()`, `south()`, `east()`, `west()` | 相鄰一格的位置       |
| `offset(x, y, z)`                        | 移動指定距離後的位置 |

`state`（方塊狀態）：

| 成員                            | 提供的內容                                                   |
| ------------------------------- | ------------------------------------------------------------ |
| `getBlock()`                    | 方塊                                                         |
| `String(state.getBlock())`      | `Block{...}` 中的方塊 id，例如 `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | 方塊的翻譯鍵，例如 `block.minecraft.gold_block`              |
| `isAir()`                       | 若為空氣方塊則為真                                           |

`entity` 與 `player`（玩家是多了更多成員的實體）：

| 成員                                            | 提供的內容                                            |
| ----------------------------------------------- | ----------------------------------------------------- |
| `getName()`                                     | 名稱，為文字元件；對它呼叫 `getString()` 可取得純文字 |
| `getScoreboardName()`                           | 玩家的純文字名稱，即計分板使用的名稱                  |
| `getId()`, `getUUID()`                          | 數字 id，以及 UUID（對它呼叫 `toString()`）           |
| `blockPosition()`                               | 它所站立的方塊位置                                    |
| `getX()`, `getY()`, `getZ()`                    | 精確座標，為數字                                      |
| `isRemoved()`                                   | 已被移除時為真                                        |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | 它的狀態                                              |
| `getHealth()`, `getMaxHealth()`                 | 生物（包括怪物或玩家）的生命值                        |
| `setHealth(value)`                              | 設定生物的生命值                                      |
| `getMainHandItem()`                             | 主手中的堆疊                                          |
| `level()`                                       | 它所在的世界                                          |
| `getDisplayName()`                              | 聊天中顯示的名稱，為文字元件                          |
| `getFoodData().getFoodLevel()`（玩家）          | 玩家的飽食度                                          |
| `isCreative()`（玩家）                          | 在創造模式時為真                                      |
| `giveExperienceLevels(n)`（玩家）               | 給予等級                                              |
| `getTags()`                                     | 實體上的標籤，包括 `addStage` 在玩家身上設定的標籤    |

物品堆疊（例如 `player.getMainHandItem()` 或 `drops.stack(0)`）具有這些方法：

- `getCount()` 回傳堆疊中的物品數量。
- `isEmpty()` 在堆疊中沒有物品時回傳真。
- `getItem().getDescriptionId()` 回傳物品的翻譯鍵，例如 `item.minecraft.rotten_flesh`。
- `getHoverName()` 以文字元件形式回傳堆疊的名稱。

一般值：

| 名稱         | 出現的事件                          | 內容                                                                                                                                                                                |
| ------------ | ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`、`loot_drop`          | 造成傷害的實體；若為摔落、火焰等則為空。使用前請先檢查                                                                                                                              |
| `damageType` | `entity_hurt`、`loot_drop`          | 文字，為傷害類型的訊息 id，例如 `player`、`mob`、`fall`、`lava` 或 `drown`                                                                                                          |
| `amount`     | `entity_hurt`                       | 傷害值，為數字                                                                                                                                                                      |
| `from`, `to` | `dimension_change`、`entity_travel` | 維度名稱，例如 `minecraft:overworld` 與 `minecraft:the_nether`                                                                                                                      |
| `tick`       | `server_tick`、`entity_tick`        | 世界時間，`server_tick` 取主世界的時間                                                                                                                                              |
| `event`      | `mod_event`                         | `class` 所指定類別的事件物件；其可讀方法可以使用                                                                                                                                    |
| `drops`      | `loot_drop`、`loot_roll`            | 掉落物清單，見事件種類表之後的說明                                                                                                                                                  |
| `dimension`  | `entity_tick`                       | 實體所在的維度 ID，例如 `minecraft:overworld`                                                                                                                                       |
| `shooter`    | `projectile_hit`                    | 射出拋射物的實體，沒有時為 `null`                                                                                                                                                   |
| `target`     | `projectile_hit`                    | 拋射物擊中的實體，擊中方塊時為 `null`                                                                                                                                               |
| `hit`        | `projectile_hit`                    | `"entity"` 或 `"block"`，拋射物擊中的是什麼                                                                                                                                         |
| `table`      | `loot_roll`                         | 被擲骰的戰利品表 id，例如 `minecraft:chests/simple_dungeon`                                                                                                                         |
| `targetType` | `loot_roll`                         | 此表是為何而設，取自其路徑開頭，見下文                                                                                                                                              |
| `hurt`       | `entity_hurt`                       | 傷害物件。`hurt.getAmount()` 是傷害，`hurt.setAmount(value)` 將其替換為零或以上的數字。兩者都是護甲之前的傷害，因此護甲與附魔仍會減少實體最終承受的傷害；設為零則取消該次攻擊的傷害 |
| `swept`      | `map_reset`                         | 重置時移除的實體數量                                                                                                                                                                |
| `board`      | `board_move`、`board_end`           | 棋盤名稱，即 `game board start` 所設定的名稱                                                                                                                                        |
| `game`       | `board_move`、`board_end`           | 遊戲檔案名稱，例如 `chess`                                                                                                                                                          |
| `side`       | `board_move`                        | 移動的一方的名稱                                                                                                                                                                    |
| `piece`      | `board_move`                        | 移動的棋子名稱                                                                                                                                                                      |
| `winner`     | `board_end`                         | 獲勝一方的名稱，或 `draw`                                                                                                                                                           |
| `reason`     | `board_end`                         | 遊戲結束的方式，例如 `checkmate`、`resign` 或 `time`                                                                                                                                |
| `card`       | `card_show`                         | 卡牌規則的鍵                                                                                                                                                                        |
| `facing`     | `block_interact`、物品腳本          | 以文字表示的面向：`down`、`up`、`north`、`south`、`west` 或 `east`                                                                                                                  |

`rdpl.level` 是伺服器世界。`rdpl.level.getBlockState(pos)` 回傳方塊狀態，`rdpl.level.getGameTime()` 回傳遊戲時間。

### 錯誤會記錄在哪裡

所有腳本訊息都會寫入遊戲資料夾中的 `logs/rdpl.log`。腳本失敗不會讓遊戲當機，也不會停止其他腳本。日誌中的名稱，檔案為 `<namespace>:<path>`，例如 `shrine:scripts/chest_broken.js`；行內腳本則為 `<entry file id>#<number>`。

| 情況                      | 日誌行                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 指定了檔案但找不到        | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| 編譯錯誤（拼錯、`class`） | `Script <name> did not compile: <message>`，該腳本在下次重新載入前略過                                                                                                                                                                                                                                                                                                                                                                                      |
| 執行時錯誤                | `Script <name> failed: <message>`，接著是附有行號的腳本堆疊                                                                                                                                                                                                                                                                                                                                                                                                 |
| 超過時間上限              | `Script <name> took longer than 50 ms, stopped`，預設為 50 毫秒，除非 `timeLimitMs` 另有設定                                                                                                                                                                                                                                                                                                                                                                |
| 已關閉                    | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`，在腳本連續失敗或逾時三次時寫入，一次正常執行會重新計算次數。`<side>` 為 `server` 或 `client`。在伺服器端，`disableOnError` 設定決定哪些類型會這樣處理：留空時為除了 `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn` 與 `player_login` 以外的所有類型。用戶端腳本一律會這樣處理，且只記錄於日誌 |
| 缺少 Java 類別            | `Script <name> failed: The class <name> was not found`，當 `java(className)` 指定的類別不存在時                                                                                                                                                                                                                                                                                                                                                             |
| 類別在此端無法使用        | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`，當該類別需要專用伺服器沒有的另一個類別時                                                                                                                                                                                                                                                                                                         |
| 不是介面                  | `Script <name> failed: rdpl.implement: <interface> is not an interface`，當 `rdpl.implement` 指定的類別不是介面時                                                                                                                                                                                                                                                                                                                                           |
| 缺少介面                  | `Script <name> failed: rdpl.implement: the interface <interface> was not found`，當 `rdpl.implement` 指定的類別不存在時                                                                                                                                                                                                                                                                                                                                     |
| 方法沒有函式              | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`，當呼叫到表中沒有的方法，且該介面沒有預設方法時                                                                                                                                                                                                                                                                                       |
| 方法不在伺服器執行緒上    | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`，呼叫回傳零值                                                                                                                                                                                                                                                                                                                              |
| 方法回傳錯誤型別          | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`，呼叫回傳零值                                                                                                                                                                                                                                                                                                                                 |
| 排程函式失敗              | `Script scheduled function took longer than 50 ms, stopped`，或 `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                               |
| `when` 腳本失敗或逾時     | `Entry <id> is held back: its when script <name> failed`（配方規則），或 `The when script <name> failed, so the entry it gates is held back`（卡片、區域與事件）。該項目會被略過，資源包其餘部分照常執行                                                                                                                                                                                                                                                    |
| 項目無法載入              | `<file id>: <reason>, ignoring it`，原因列於事件與登錄表表格之下                                                                                                                                                                                                                                                                                                                                                                                            |
| 排程函式過多              | `Script scheduler: too many scheduled script functions, dropped`，只寫入一次；之後 `rdpl.schedule` 會直接丟棄後續函式且不再寫入日誌，直到重新載入為止                                                                                                                                                                                                                                                                                                       |
| 單一腳本的排程函數過多    | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`，每個腳本在佇列清空前只記錄一次。`N` 為 `maxScheduledPerScript`，之後的函數會被丟棄，且不再記錄                                                                                                                                                                                                                                                                                 |
| 超出每刻預算              | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`，每刻記錄一次。`N` 為 `tickBudgetMs`。在此之後才會開始的腳本執行會略過，直到下一刻，到期的排程函數則留在佇列中等待                                                                                                                                                                                                                                                           |
| 超過 `errorLogLimit`      | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`，每個腳本記錄一次，於第一個超過 `N` 的錯誤時寫入。`N` 為 `errorLogLimit`                                                                                                                                                                                                                                                                                       |

未能編譯的腳本會一直保持失敗，直到 `/rdplserver reload`；修正檔案後重新載入即可。

在腳本中使用 `Packages` 不會被拒絕：該名稱根本不存在，日誌會以 `Script <name> failed:` 加上相關的參照錯誤來記錄。

### 腳本事件

`data/<namespace>/scripts/events/*.json`

檔案名稱由你決定，只會讀取資料夾，多個檔案會疊加生效。每個檔案是一個項目：要監聽的事件、一個可選的篩選器，以及事件觸發時要執行的腳本。

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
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
| `filter`      | 否                            | 物件                                                 | 全部                                        | 把事件限定為符合的事件。在腳本執行之前檢查，見下方的篩選鍵                                                                                                                                                                                                                                  |
| `script`      | 否                            | 文字                                                 | 無                                          | 要執行的內嵌 JavaScript                                                                                                                                                                                                                                                                     |
| `scriptFile`  | 否                            | 路徑                                                 | 無                                          | `scripts/` 下同一命名空間中、以 `.js` 結尾的路徑                                                                                                                                                                                                                                            |
| `class`       | 僅限 `mod_event`              | 文字                                                 | 無                                          | `mod_event` 項目所監聽的事件類別完整名稱，見下方                                                                                                                                                                                                                                            |
| `bus`         | 僅限 `mod_event`              | 文字                                                 | `forge`                                     | 類別所發佈的事件匯流排，此版本只接受 `forge`                                                                                                                                                                                                                                                |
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

| 鍵            | 值                                                         | 符合                                                                                                       |
| ------------- | ---------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `dimension`   | 維度 ID，或其清單                                          | 事件發生的維度                                                                                             |
| `block`       | 方塊 ID，或 `#` 形式                                       | 被放置或破壞的方塊                                                                                         |
| `detector`    | 偵測器名稱，或其清單                                       | 發生變化的方塊之 `detector` 名稱                                                                           |
| `entity`      | 實體 ID                                                    | 事件所涉及的實體                                                                                           |
| `item`        | 物品 ID，或 `#` 形式                                       | 玩家、攻擊者或放置者主手中的物品，見下文                                                                   |
| `biomes`      | 生態域名稱，或其清單                                       | 事件位置的生態域，寫法與卡片規則的 `biomes` 相同                                                           |
| `raid`        | 襲擊 ID，或其清單                                          | 事件所涉及的襲擊，用於 `raid_start`、`raid_wave` 與 `raid_end`。沒有命名空間的名稱採用資料包檔案的命名空間 |
| `caveRegions` | 洞穴區域鍵，或其清單                                       | 事件位置的洞穴區域。沒有命名空間的鍵採用資料包檔案的命名空間                                               |
| `rank`        | 等級鍵，或其清單                                           | 事件所涉及實體帶有的等級，見下文。沒有命名空間的鍵採用資料包檔案的命名空間                                 |
| `gate`        | 閘門名稱，或其清單                                         | 事件所涉及的閘門，用於 `gate_` 開頭的事件                                                                  |
| `portal`      | 傳送門名稱，或其清單                                       | 事件所涉及的傳送門，用於 `portal_lit` 與 `portal_travel`                                                   |
| `portway`     | 傳送通道名稱，或其清單                                     | 事件所涉及的傳送通道，用於 `portway_` 開頭的事件                                                           |
| `container`   | 容器名稱，或其清單                                         | 事件所涉及的資料包容器，用於 `container_open` 與 `container_close`                                         |
| `game`        | 遊戲檔名，或其清單                                         | 事件所涉及的桌上遊戲，用於 `board_move` 與 `board_end`，寫法與遊戲檔相同，例如 `chess`                     |
| `command`     | 指令名稱                                                   | 指令名稱，用於 `command_run`                                                                               |
| `advancement` | 進度 ID                                                    | 進度 ID，用於 `advancement`                                                                                |
| `button`      | `left` 或 `right`                                          | 滑鼠按鍵，用於 `block_click`                                                                               |
| `keybind`     | 按鍵綁定 ID，例如 `mypack:board`                           | 被按下的按鍵綁定，用於 `key_press`。見按鍵綁定檔                                                           |
| `stage`       | 階段名稱，或清單                                           | 發生變化的階段，用於 `stage_change`                                                                        |
| `change`      | `added` 或 `removed`                                       | 階段是被加入還是被移除，用於 `stage_change`                                                                |
| `food`        | `true`                                                     | 物品為任何食物。可用於 `item` 能用的任何地方                                                               |
| `kinds`       | `living`、`projectile`、`arrow` 或 `nonliving`，或其清單   | 實體的類型，僅用於 `entity_spawn`。未設定時只會符合 `living`，資料包生物也視為 living                      |
| `team`        | 隊伍名稱，或其清單                                         | 事件相關玩家或實體所屬的隊伍                                                                               |
| `claim`       | 玩家或隊伍名稱，或其清單                                   | 事件位置上領地的擁有者                                                                                     |
| `structure`   | 結構名稱，或其清單                                         | 事件位置上的結構                                                                                           |
| `season`      | 季節名稱，或其清單                                         | 目前的季節                                                                                                 |
| `network`     | 網路名稱，或其清單                                         | 網路，用於 `portway_refused` 與 `portway_arrive`                                                           |
| `table`       | 戰利品表 ID，或其清單                                      | 戰利品表，用於 `loot_roll`                                                                                 |
| `targetType`  | `chest`、`block`、`entity`、`fishing` 或 `other`，或其清單 | 戰利品表的類型，用於 `loot_roll`                                                                           |
| `zone`        | 區域名稱，或其清單                                         | 區域，用於 `zone_denied`                                                                                   |
| `lock`        | 鎖名稱，或其清單                                           | 物品鎖，用於 `item_lock_hit`                                                                               |
| `group`       | 轉次群組名稱，或其清單                                     | 轉次群組，用於 `turn_start` 與 `turn_end`                                                                  |
| `data`        | 資料鍵，或其清單                                           | 已改變的資料，用於 `data_change`                                                                           |

沒有方塊的事件永遠不會符合 `block` 篩選器。因此，帶有 `block` 鍵的 `entity_hurt`、`entity_spawn`、`entity_despawn` 或 `player_login` 項目永遠不會執行。

`item` 篩選器會檢查以下的手：

- `entity_hurt` 與 `loot_drop`：攻擊者的主手，攻擊者可以是生物
- `block_break`、`player_login`、`block_harvest` 與 `weight_tier`：玩家的主手
- `block_place`：玩家放置方塊所用的那隻手；放置者不是玩家時，為放置者的主手
- `item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss` 與 `trade`：事件所涉及的物品堆疊，即被使用、合成、拾取、丟出或交易得到的那一組

每種事件都會取得 `pos`、`entity`、`player` 與 `item`，除了下方的值之外，因此腳本不必知道自己是為哪個事件執行。`pos` 是事件的位置（`server_tick` 與 `map_reset` 為世界原點）。`entity` 是事件所涉及的實體，否則為 `null`。`player` 若該實體是玩家即為該實體，否則為事件背後的玩家，例如攻擊者或擊殺者，若都沒有則為 `null`。`item` 是 `item` 篩選器所檢查的物品堆疊，沒有時為空。下方的值是事件自行加入或命名的值。`mod_event` 會從其事件取得同樣的四項。

事件種類：

| 事件                 | 觸發時機                                                                                                                                                                                   | 腳本取得的值                                                                                                            | `"cancel"` 是否有效    |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------- | ---------------------- |
| `block_place`        | 方塊被放置                                                                                                                                                                                 | `rdpl`、`pos`、`state`、`entity`（放置者）                                                                              | 是                     |
| `block_break`        | 玩家破壞方塊                                                                                                                                                                               | `rdpl`、`pos`、`state`、`player`                                                                                        | 是                     |
| `entity_hurt`        | 任何生物（包括玩家）即將受到傷害；對該傷害無敵、已死亡，或對火焰傷害有抗性的實體除外                                                                                                       | `rdpl`、`entity`、`attacker`、`damageType`、`amount`、`hurt`                                                            | 是                     |
| `entity_spawn`       | 生物第一次進入世界（不含玩家）                                                                                                                                                             | `rdpl`、`entity`                                                                                                        | 是，且該實體不會出現   |
| `entity_despawn`     | 生物消失，或實體變體的計時移除結束                                                                                                                                                         | `rdpl`、`entity`                                                                                                        | 是                     |
| `entity_tick`        | 每 `every` 刻（20 刻）為每個已載入的非玩家實體觸發一次。篩選：`entity`、`dimension`、`biomes`、`caveRegions`                                                                               | `rdpl`、`entity`、`pos`、`tick`、`dimension`                                                                            | 否                     |
| `projectile_hit`     | 箭矢、火球或投擲物擊中實體或方塊。`entity` 是拋射物本身，因此 `entity` 篩選鍵會指定它，例如 `minecraft:arrow`。篩選：`entity`、`dimension`、`biomes`                                       | `rdpl`、`entity`（拋射物）、`shooter`、`target`、`hit`（`"entity"` 或 `"block"`）、`pos`、`player`（由玩家射出時）      | 是，且撞擊停止         |
| `player_login`       | 玩家加入                                                                                                                                                                                   | `rdpl`、`player`                                                                                                        | 否                     |
| `player_tick`        | 每 `every` 刻一次，對每位玩家，於該刻之後                                                                                                                                                  | `rdpl`、`player`、`pos`                                                                                                 | 否                     |
| `server_tick`        | 每 `every` 刻一次，對伺服器執行一次，於該刻之後                                                                                                                                            | `rdpl`（主世界）、`tick`（世界時間）                                                                                    | 否                     |
| `dimension_change`   | 玩家已抵達另一個維度                                                                                                                                                                       | `rdpl`、`player`、`from`、`to`（維度名稱，例如 `minecraft:the_nether`）                                                 | 否                     |
| `loot_drop`          | 生物已死亡，其掉落物即將出現（`"cancel"` 會清除它們）                                                                                                                                      | `rdpl`、`entity`、`attacker`、`damageType`（傷害類型的訊息 id）、`drops`                                                | 是                     |
| `loot_roll`          | 戰利品表被擲骰、其掉落物即將出現時，適用於箱子、方塊、生物、釣魚收穫、禮物、交易或挖掘。回傳 `"cancel"` 會清除掉落物                                                                       | `rdpl`、`pos`、`entity`、`player`、`drops`、`table`、`targetType`                                                       | 是，並會清除掉落物     |
| `entity_travel`      | 實體即將前往另一個維度                                                                                                                                                                     | `rdpl`、`entity`、`from`、`to`（維度名稱，例如 `minecraft:the_nether`）                                                 | 是，實體留在原地       |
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
| `sleep_start`        | 玩家嘗試使用床，發生在遊戲自身檢查之前，因此即使遊戲隨後拒絕睡眠，該事件仍會觸發                                                                                                           | `rdpl`, `player`                                                                                                        | 否                     |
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

最終值為文字 `"cancel"` 的腳本，會在表中註明 `"cancel"` 有效的事件上取消該事件。`item_consume` 與 `item_pickup` 為例外：每個都會觸發兩次，透過 `phase` 區分。帶有 `cancel` 或 `denyCancels` 的條目在 `start` 或 `before` 時執行，其他條目在 `finish` 或 `after` 時執行，因此只回傳 `"cancel"` 的腳本無法取消這兩個事件。已被區域規則或其他模組取消的事件永遠不會到達腳本。`entity_despawn` 不會因擊殺、區塊卸載或 `/kill` 而觸發，Peaceful 移除生物時也不會。

凡有篩選鍵的事件都會讀取 `dimension`、`biomes`、`caveRegions`、`structure`、`season` 與 `claim`，若涉及玩家或實體，也會讀取 `team` 與 `rank`。有兩個例外：

- `level_tick`、`environment_change` 與 `season_change` 只讀取 `dimension` 與 `season`。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end` 與 `pack:` 事件都不讀取任何鍵。

新增的種類只讀取部分過濾鍵：

- `player_tick`、`dimension_change`、`chat` 與 `inventory_change` 讀取 `dimension`、`item`、`biomes` 與 `caveRegions`。
- `loot_drop`、`entity_travel`、`map_reset`、`pregen_done`、`card_show`、`order_done`、`dialog_pick`、`dialog_end`、`hearts_change`、`player_downed`、`player_revived`、`exposure_level`、`player_logout`、`player_respawn`、`player_death`、`entity_death`、`entity_phase`、`entity_interact`、`item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss`、`trade`、`weight_tier`、`team_join`、`team_leave`、`intro_done`、`dice_roll`、`claim_enter`、`claim_leave`、`claim_denied`、`carry_pickup`、`carry_putdown`、`soulbound_keep`、`sleep_start`、`sleep_end`、`biome_enter`、`structure_enter`、`cave_region_enter`、`first_join` 與 `craft_denied` 讀取 `dimension`、`entity`、`item`、`rank`、`biomes` 與 `caveRegions`。
- `gate_spent` 讀取 `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` 與 `gate`。`zone_denied` 讀取相同的鍵，另加 `zone`；`item_lock_hit` 另加 `lock`；`data_change` 另加 `data`；`portway_refused` 與 `portway_arrive` 另加 `portway` 與 `network`。
- `turn_start` 與 `turn_end` 讀取 `dimension` 與 `group`；`season_change` 讀取 `dimension` 與 `season`。
- `loot_roll` 讀取 `dimension`、`entity`、`table` 與 `targetType`。
- `block_interact`、`block_harvest`、`block_place`、`block_break`、`entity_hurt`、`entity_spawn` 與 `entity_despawn` 讀取所有鍵。
- `block_click` 讀取 `dimension`、`block`、`item`、`biomes`、`caveRegions` 與 `button`。
- `block_random_tick`、`block_fall_start` 與 `block_fall_end` 讀取 `dimension`、`block`、`biomes` 與 `caveRegions`；`block_pick` 讀取 `dimension`、`block`、`item` 與 `biomes`。
- `bell_ring` 讀取 `dimension` 與 `block`。
- `entity_tick` 與 `explosion` 讀取 `dimension`、`entity`、`biomes` 與 `caveRegions`；`projectile_hit` 讀取 `dimension`、`entity` 與 `biomes`，其中 `entity` 指的是拋射物。
- `structure_place`、`structure_respawn` 與 `firework_burst` 讀取 `dimension`、`biomes` 與 `caveRegions`；`environment_change` 與 `level_tick` 讀取 `dimension`。
- `raid_start`、`raid_wave` 與 `raid_end` 讀取 `dimension` 與 `raid`。
- `gate_open`、`gate_unlock` 與 `gate_refused` 讀取 `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` 與 `gate`。`portal_lit` 與 `portal_travel` 讀取相同的鍵，另加 `portal`；`portway_activate` 與 `portway_travel` 另加 `portway`；`container_open` 另加 `container`。`container_close` 只讀取 `container`。
- `board_move` 與 `board_end` 讀取 `dimension` 與 `game`；`command_run` 讀取 `dimension` 與 `command`；`advancement` 讀取 `dimension` 與 `advancement`。
- `mod_event` 讀取 `dimension` 與 `rank`。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end` 與資料包自行命名的腳本事件不讀取任何篩選鍵。
- `key_press` 讀取 `dimension` 與 `keybind`。
- `stage_change` 會讀取 `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions`、`stage` 與 `change`。
- `air_click` 會讀取 `dimension`、`item`、`biomes` 與 `caveRegions`。

`rank` 接受等級定義的鍵，或鍵的清單，事件所涉及的實體帶有其中任一等級時即符合。沒有命名空間的鍵採用篩選器所在資料包檔案的命名空間。沒有等級的實體所觸發的事件永遠不會符合含 `rank` 的篩選器。`rdpl.rank(entity)` 會以文字形式給腳本相同的鍵，對沒有等級的實體則為空字串。

事件未讀取的過濾鍵會跳過該條目，日誌寫著 `the <event> event does not read the filter key '<key>', skipping the entry`。

篩選鍵與時機的補充說明：

- `entity` 接受 id、類別 `#monster`、`#creature`、`#ambient` 和 `#water_creature`，以及帶命名空間的生物類型標籤，例如 `#minecraft:skeletons`。
- 在 `loot_drop` 中，`entity` 是死亡的生物，`item` 是其擊殺者手持的物品；在 `entity_travel` 中，`entity` 是旅行者。
- `loot_roll` 會在每次擲骰戰利品表時觸發一次，時機是在停用物品的掉落物與被戰利品移除剔除的項目都已消失之後。它會對透過遊戲的戰利品表呼叫擲骰的每個表觸發，包括生物死亡的表，因此生物死亡會同時觸發 `loot_drop` 與 `loot_roll`。`entity` 是該表所屬的生物，箱子則為空。`player` 是擊殺生物或開啟箱子的玩家，若沒有玩家引起這次擲骰則為空。`pos` 是生物的位置，否則是玩家的位置，否則是世界原點。
- `table` 與 `targetType` 接受一個值或一個清單。`table` 可匹配完整 id（`shrine:chests/vault`），也可匹配去掉命名空間的 id（`chests/vault`）。
- `loot_roll` 腳本不會因為自己的指令造成的擲骰而再次觸發。
- 除非 `every` 另有設定，`player_tick` 和 `server_tick` 每 20 刻執行一次。
- 被取消的 `projectile_hit` 會讓拋射物繼續飛行：它不會被移除、不造成傷害，也不會插入目標。事件會針對拋射物穿過的每一個實體或方塊各執行一次；同一目標內之後的 tick 會被取消，且不會再次執行。厚牆會針對拋射物穿越的每一個方塊各執行一次。
- `server_tick` 以伺服器身分、按主世界的時鐘執行一次，沒有玩家。
- `detector_change` 在世界 tick 結束時觸發，即方塊的 `powered` 狀態改變之後。`state` 是翻轉後偵測器的狀態，`powered` 是新值。它沒有玩家，也無法取消，因此 `runs` 中的卡片或對話需要 `runsFor` 為 `everyone`、`dimension` 或 `claim`。放在既有動力旁邊的偵測器，不會因為它原本就有的動力而觸發。

新種類（`player_tick`、`server_tick`、`dimension_change`、`loot_drop`、`entity_travel`、`mod_event`）的腳本若失敗或超過時間限制，會被關閉直到下次重新載入，日誌會顯示 `Script <name> is turned off until the next reload`。舊種類的腳本則照常執行。

在 `loot_drop` 中，`drops` 是生物掉落物的清單：

- `drops.size()` 回傳堆疊的數量。
- `drops.stack(index)` 回傳該索引處的物品堆疊。
- `drops.remove(index)` 移除該索引處的堆疊。
- `drops.clear()` 移除所有堆疊。
- `drops.add(item, count)` 新增一個堆疊，該堆疊會出現在生物死亡的位置。

每次死亡，腳本最多可新增 32 個堆疊。超過時會拋出錯誤，訊息為 `A loot_drop script can add at most 32 stacks`。未知的物品或小於 1 的數量同樣會拋出錯誤，訊息為 `Unknown item`。兩者都會像其他腳本錯誤一樣停止腳本。

`loot_roll` 中的 `drops` 是該表擲出的清單，方法相同。32 個堆疊的上限是每次擲骰各自計算，錯誤訊息為 `A loot_roll script can add at most 32 stacks`。

`targetType` 為 `chest`、`block`、`entity`、`fishing`、`gift`、`barter` 或 `archaeology`，取自被擲出之戰利品表路徑的開頭。路徑為其他者，類型為 `other`。

`mod_event` 讓腳本以類別名稱監聽其他模組或遊戲本身的事件。將完整類別名稱填入 `class`。下列情況下，RDPL 會記錄問題並忽略該項目：

- 缺少 `class`：`a mod_event needs a class`
- 類別不存在：`the class <name> was not found`
- 該類別不是可監聽的 Forge 事件：`the class <name> is not a Forge event`
- `bus` 指定了未知的匯流排：`the bus <bus> is not known, use one of forge, ignoring it`
- 類別為抽象類別且 `subclasses` 不是 `true`：`the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`

腳本能監聽的每個事件都發佈在 `forge` 匯流排上。發佈在模組匯流排上的類別（即實作 `IModBusEvent` 者，例如 `ModConfigEvent$Loading`）會在遊戲載入時、讀取資源包之前觸發，因此日誌會警告 `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`。每個保留的項目都會記錄一行 `mod_event hears <name> on the forge bus`，讓日誌顯示各項目所監聽的對象。

只有該確切的類別才算數，除非 `subclasses` 為 `true`。設定後，延伸 `class` 的任何類別之事件也會觸發腳本，且日誌行的結尾會加上 `, and every event that extends it`。

腳本只在伺服器執行緒上執行，位於事件實體或世界所在的世界中；若事件兩者皆無，則在主世界中執行。由腳本本身引發的同類別事件不會再次執行它。

腳本會取得 `rdpl`、`event`（事件物件）與 `player`（事件相關的玩家，若無則為空）。`every` 與其他鍵的作用與任何事件相同。事件可以取消時，`"cancel"` 的結果會取消該事件。

#### 載入器匯流排之外的 hook

有些模組保有自己的事件匯流排，從不向 Forge 發佈事件。`mod_event` 項目若使用 `hook` 而非 `class`，會透過該模組提供的方法，在其匯流排上註冊一個監聽器，每當模組呼叫該監聽器時就執行腳本。

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| 鍵       | 必填 | 值   | 作用                                                                                                         |
| -------- | ---- | ---- | ------------------------------------------------------------------------------------------------------------ |
| `class`  | 是   | 文字 | 持有該方法的類別全名，或持有 `field` 的類別                                                                  |
| `field`  | 否   | 文字 | `class` 中的靜態欄位，其值是要呼叫該方法的物件。若方法是靜態的則省略                                         |
| `method` | 是   | 文字 | 接受監聽器的方法。它必須恰好接受一個參數，且該參數必須是介面。若有多個多載，以 `register(Type)` 指定其中一個 |

項目只能使用 `hook` 或 `class` 其中之一，且 `hook` 只在 `mod_event` 中讀取。`every`、含 `dimension` 與 `rank` 的 `filter`，以及其他鍵，與任何 `mod_event` 相同。腳本會取得 `args`（模組傳給監聽器的引數清單）與 `rdpl`；若其中一個引數是玩家，還會取得 `player`。只有當監聽器方法回傳布林值時，`"cancel"` 結果才會回傳給模組。

模組在伺服器執行緒上呼叫監聽器時，腳本會立即執行。從客戶端主執行緒發出的呼叫會被丟棄。伺服器執行中，從其他執行緒發出的呼叫會放入一個容量為 256 的佇列，由下一個伺服器刻開始執行，而模組會立即取得零值。佇列滿時，新的呼叫會被丟棄。沒有伺服器執行時，呼叫會被丟棄。

伺服器啟動前尚未載入的類別，或尚無值的欄位，不是錯誤：該項目會等待，並在伺服器啟動後再試一次。伺服器啟動後的重新載入若遇到同樣的情況，會立即被拒絕。重新載入時，已有監聽器的 hook 不會再註冊第二個監聽器。

| 情況                          | 日誌行                                                                                                       |
| ----------------------------- | ------------------------------------------------------------------------------------------------------------ |
| 伺服器啟動前尚未就緒          | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                      |
| 首次註冊一個監聽器            | `<id>: mod_event hook registered one listener through <key>`                                                 |
| 每次載入項目                  | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                 |
| 類別遺失                      | `<id>: hook class <class> was not found, ignoring it`                                                        |
| 欄位遺失                      | `<id>: hook field <field> was not found in <class>, ignoring it`                                             |
| 欄位無法讀取                  | `<id>: hook field <field> could not be read: <error>, ignoring it`                                           |
| 欄位沒有值                    | `<id>: hook field <field> of <class> has no value, ignoring it`                                              |
| 方法遺失                      | `<id>: hook method <method> was not found in <class>, ignoring it`                                           |
| 多載                          | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`           |
| 非靜態且未指定欄位            | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                          |
| 參數數量錯誤                  | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                      |
| 參數不是介面                  | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                  |
| 模組呼叫失敗                  | `<id>: the mod_event hook call <key> failed: <error>`                                                        |
| 在其他類型的事件上使用 `hook` | `<id>: hook is only read for a mod_event, ignoring the entry`                                                |
| 同時使用 `hook` 與 `class`    | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                           |
| 缺少 `class` 或 `method`      | `<id>: a hook needs a class and a method, ignoring it`                                                       |
| 佇列已滿                      | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`，每次爆發記錄一次 |

在這些日誌行中，`<id>` 是資源包的命名空間與項目檔案，`<key>` 是類別、欄位（若有）與方法，寫成 `class.field#method`，例如 `mymod.api.MyBus.INSTANCE#register`。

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

`data/<namespace>/keybinds/*.json`（RDPL 用戶端）

檔名由你決定，只會讀取該資料夾，多個檔案會疊加。每個檔案宣告一個按鍵。用戶端會把它加進控制設定畫面，並歸入其 `category` 分組。

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

按下按鍵時，用戶端只會把按鍵綁定的 ID 送到伺服器。伺服器接著為該玩家開始 `runs`（若有設定），並觸發該按鍵綁定的所有 `key_press` 腳本項目。兩者都會等待 `cooldown`，以刻計算，並在用戶端與伺服器上各自檢查。用戶端只會回報按下了哪一個已宣告的按鍵，因此按鍵綁定不需要用戶端腳本，也不用列出可接受的值。

按鍵綁定的 ID 是其命名空間加上不含 `.json` 的檔名，例如 `mypack:board`。`key_press` 項目用 `keybind` 篩選鍵指定它。

`command` 讓原版用戶端也能透過資源包指令做同一件事：執行它等同於按下按鍵，具有相同的冷卻、相同的函式與相同的 `key_press` 項目。該指令在 `/reload` 或重新啟動後出現，單獨的 `/rdplserver reload` 不會出現。

按鍵綁定是 RDPL 用戶端的功能，和材質一樣，因此原版用戶端不會有這個按鍵。在遊戲執行期間新增或移除按鍵綁定檔，需要重新啟動。

| 鍵         | 必填 | 值           | 預設   | 作用                                                                                                                                                          |
| ---------- | ---- | ------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | 是   | 原版按鍵名稱 | 無     | 原版按鍵名稱，例如 `key.keyboard.g` 或 `key.mouse.left`；滑鼠按鍵也可以。無法識別的名稱會寫入日誌，且不註冊該按鍵                                             |
| `name`     | 是   | 文字         | 無     | 控制設定畫面中的標籤。`key.mypack.board` 這類語言鍵會在該處翻譯，一般文字照原樣顯示。含冒號的名稱，或已被另一個按鍵綁定使用的名稱，會寫入日誌，且該檔案被忽略 |
| `category` | 否   | 文字         | `RDPL` | 按鍵在控制設定畫面中所屬的分組                                                                                                                                |
| `runs`     | 否   | 文字         | 無     | 按下時為玩家開始，寫法與腳本事件的 `runs` 相同：函式、`card:<id>`、`dialog:<id>` 或 `command:<line>`                                                          |
| `cooldown` | 否   | 整數，刻     | `0`    | 同一按鍵兩次按下之間的最短時間。小於 `0` 的值視為 `0`                                                                                                         |
| `command`  | 否   | 小寫名稱     | 無     | 指令的名稱，由小寫字母、數字與底線組成。需要 `runs` 為函式，否則指令會寫入日誌並捨棄，按鍵綁定仍可使用                                                        |
| `when`     | 否   | 物件         | 無     | 與其他檔案相同的條件，如同對話的 `when`，在送出按鍵前於用戶端檢查。也可接受 `script` 或 `scriptFile`，並以真值結果為準                                        |
| `requires` | 否   | 字串清單     | 無     | 必須存在的模組 ID、資源包命名空間或 `config:` 選項，與任何定義相同                                                                                            |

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

`data/<namespace>/hud/*.json`（RDPL 用戶端）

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

| 鍵         | 必填 | 值                            | 預設   | 作用                                                                                                                      |
| ---------- | ---- | ----------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | 否   | 同步值名稱                    | 無     | 下方各鍵所測試的同步值。沒有 `synced` 時，下方各鍵不測試任何東西                                                          |
| `is`       | 否   | 文字、數字或真假值            | 無     | 搭配 `synced`：值必須等於此值                                                                                             |
| `isNot`    | 否   | 文字、數字或真假值            | 無     | 搭配 `synced`：值不可等於此值                                                                                             |
| `atLeast`  | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且等於或大於此值                                                                             |
| `atMost`   | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且等於或小於此值                                                                             |
| `above`    | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且大於此值（不含相等）                                                                       |
| `below`    | 否   | 數字                          | 無     | 搭配 `synced`：值必須是數字，且小於此值（不含相等）                                                                       |
| `set`      | 否   | 布林值                        | `true` | 搭配 `synced`：`true` 需要該值已設定，包括由預設值設定。`false` 只在該值未設定時顯示此列                                  |
| `data`     | 否   | 一項檢查或其清單              | 無     | 檢查寫法與同步資料一節相同，每一項都必須成立                                                                              |
| `stage`    | 否   | 階段名稱，或清單              | 無     | 只在用戶端持有所列的每個階段時顯示                                                                                        |
| `notStage` | 否   | 階段名稱，或清單              | 無     | 用戶端持有任一所列階段時隱藏                                                                                              |
| `holds`    | 否   | 物品 ID、`#` 標籤或 `*`       | 無     | 只在主手或副手持有符合的物品時顯示                                                                                        |
| `screen`   | 否   | `none`、`any`，或畫面類別名稱 | `any`  | `none` 只在沒有開啟任何畫面時顯示，`any` 只在有開啟畫面時顯示。類別名稱（例如 `InventoryScreen`）會比對該畫面，不分大小寫 |
| `when`     | 否   | 物件                          | 無     | 條件與[用戶端事件](#用戶端事件)相同。僅限伺服器的鍵會記錄一則錯誤並被忽略，其他鍵仍會計入                                 |

部件鍵。每個部件都接受 `type`（必填）、`x`、`y`（整數，預設 `0`）與 `alpha`（0 到 1，預設 `1`）：

| 鍵          | 用於                             | 值                                                                         | 預設                                                                          | 作用                                                                                                  |
| ----------- | -------------------------------- | -------------------------------------------------------------------------- | ----------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `type`      | 每個部件                         | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line` 或 `script` | 無                                                                            | 要繪製的部件。其他值會寫入日誌，且略過該部件。類型為 `script` 的部件另外接受 `script` 或 `scriptFile` |
| `text`      | `text`                           | 含 `{name}` 或 `{name\|fallback}` 的文字                                   | 空                                                                            | 繪製的文字。其寬度依文字量測                                                                          |
| `texture`   | `icon` 必填，`rectangle` 選填    | 材質路徑，`namespace:path`                                                 | 無                                                                            | 繪製的圖片。沒有材質的 `icon` 會寫入日誌並略過。`rectangle` 若有材質，會繪製該圖片而非其顏色          |
| `item`      | `item` 必填                      | 物品 ID                                                                    | 無                                                                            | 繪製的物品。沒有物品的 `item` 會寫入日誌並略過                                                        |
| `value`     | `bar`                            | 數字，或 `{name}` 表示同步數字                                             | `0`                                                                           | 進度條的填滿程度，相對於 `max`                                                                        |
| `max`       | `bar`                            | 數字，或 `{name}` 表示同步數字                                             | `100`                                                                         | 使進度條填滿的值                                                                                      |
| `color`     | `bar`、`rectangle`、`line`       | 十六進位顏色                                                               | `#FFFFFF`                                                                     | 進度條的填色、矩形的顏色，或線條的顏色                                                                |
| `back`      | `bar`                            | 十六進位顏色                                                               | `#000000`                                                                     | 進度條後方的底色                                                                                      |
| `from`      | `gradient`                       | 十六進位顏色                                                               | `#FFFFFF`                                                                     | 漸層的起始顏色                                                                                        |
| `to`        | `gradient`；`line` 必填          | 漸層為十六進位顏色；線條為 `[x, y]`                                        | 漸層為 `#000000`                                                              | 線條的終點，相對於部件的位置                                                                          |
| `direction` | `gradient`                       | `vertical` 或 `horizontal`                                                 | `vertical`                                                                    | 漸層的方向。其他值一律視為 `vertical`                                                                 |
| `width`     | 除 `text` 外的每個部件           | 整數像素                                                                   | `bar` 為 `80`；`icon`、`item`、`rectangle`、`gradient` 為 `16`；`line` 為 `1` | 部件的寬度                                                                                            |
| `height`    | 除 `text` 與 `line` 外的每個部件 | 整數像素                                                                   | `bar` 為 `8`；其他為 `16`                                                     | 部件的高度                                                                                            |

十六進位顏色的寫法與定義中其他地方相同，有無開頭的 `#` 皆可。

### 用戶端事件

`data/<namespace>/scripts/client/*.json`（RDPL 用戶端）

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
```

| 種類              | 觸發時機                                                                                       |
| ----------------- | ---------------------------------------------------------------------------------------------- |
| `client_start`    | 遊戲開始後的第一個用戶端刻，只一次。沒有玩家，因此帶有 `when` 的項目永遠不會執行               |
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

| 鍵           | 必填                | 值                                             | 預設      | 作用                                                                                                    |
| ------------ | ------------------- | ---------------------------------------------- | --------- | ------------------------------------------------------------------------------------------------------- |
| `requires`   | 否                  | 字串清單                                       | 無        | 必須存在的模組 ID、資源包命名空間或 `config:` 選項                                                      |
| `event`      | 是                  | 上表十種事件種類之一                           | 無        | 事件種類。未知或缺少的種類會寫入日誌，且該項目被忽略                                                    |
| `every`      | 否                  | 整數刻，至少為 1                               | `20`      | 用戶端刻之間的執行間隔，只用於 `client_tick`                                                            |
| `filter`     | 否                  | 物件                                           | 全部      | 上述的篩選鍵                                                                                            |
| `when`       | 否                  | 物件                                           | 無        | 用戶端可測試的條件。用戶端無法讀取的鍵會拒絕該項目，日誌會寫出此鍵（見下方）                            |
| `show`       | 否                  | HUD 檔 ID 清單                                 | 無        | 再次顯示這些 HUD 元素，例如 `mypack:mana`                                                               |
| `hide`       | 否                  | HUD 檔 ID 清單                                 | 無        | 隱藏這些 HUD 元素，直到同一 ID 的 `show` 執行為止                                                       |
| `sound`      | 否                  | 音效事件 ID                                    | 無        | 在 UI 類別中播放此音效，不帶位置。未註冊的 ID 會寫入日誌一次，且不播放任何聲音                          |
| `volume`     | 否                  | 數字                                           | `1.0`     | 音效的音量                                                                                              |
| `pitch`      | 否                  | 數字                                           | `1.0`     | 音效的音調                                                                                              |
| `line`       | `debug_text` 必填   | 含 `{name}` 佔位符的文字                       | 無        | 加入 F3 畫面的行。只能用於 `debug_text`，且該種類必須設定                                               |
| `side`       | 否                  | `left` 或 `right`                              | `left`    | 這行放在 F3 畫面的哪一欄。只用於 `debug_text`                                                           |
| `color`      | 否                  | 十六進位顏色                                   | `#000000` | 方框的顏色。只用於 `block_highlight`                                                                    |
| `alpha`      | 否                  | 0 到 1 的數字                                  | `0.4`     | 方框的透明度。只用於 `block_highlight`                                                                  |
| `script`     | 否                  | 文字                                           | 無        | 要執行的行內 JavaScript，見 [用戶端腳本](#用戶端腳本)。不可與 `scriptFile` 同時使用                     |
| `scriptFile` | 否                  | 路徑                                           | 無        | `scripts/` 下同一命名空間中的路徑，以 `.js` 結尾                                                        |
| `key`        | `key_press` 必要    | 按鍵綁定 ID                                    | 無        | 項目所監聽的按鍵綁定，例如 `mypack:board`。只用於 `key_press`                                           |
| `class`      | `client_event` 必要 | 文字                                           | 無        | 要監聽的事件類別完整名稱，與 `mod_event` 相同。只用於 `client_event`                                    |
| `priority`   | 否                  | `highest`、`high`、`normal`、`low` 或 `lowest` | `low`     | 監聽此事件時所用的優先順序。僅用於 `client_event`                                                       |
| `bus`        | 否                  | `forge`                                        | `forge`   | 該類別發出所在的事件匯流排，只接受 `forge`；其他匯流排會寫入日誌，且該項目被忽略。只用於 `client_event` |
| `subclasses` | 否                  | 布林值                                         | `false`   | `true` 時，也會對所有繼承 `class` 的事件類別執行該項目。只用於 `client_event`                           |

用戶端可以測試 biomes、dimension、時鐘鍵、season、environments、advancement、gameMode、worn、holds、data、階段標籤、team、notTeam、anyTeam 與 dietAtLeast。它無法測試 structures、caveRegions、gate、portway、network、via，以及搭配 scoreAtLeast、luckAtLeast 或 luckAtMost 的 objective；使用其中任何一項的項目都會被略過並報錯。此類項目會記錄為：`when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`。其餘的 `when` 鍵與伺服器端相同。帶有 `script` 的 `when` 同樣會被拒絕：`a client event cannot use a when script, ignoring the entry`。

#### 用戶端腳本

帶有 `script` 或 `scriptFile` 的用戶端項目，會在每次事件觸發時於用戶端執行緒上執行，且須先通過項目的 `filter` 與 `when`。腳本會取得用戶端的 [rdpl 物件](#用戶端-rdpl-物件)、`player`（註明之處為 `null`），以及該種類的值：

| 種類                                                           | 腳本另外取得                                                                                                             | 回傳 `"cancel"` 的結果                               |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- |
| `client_start`、`client_login`、`client_logout`、`client_tick` | 沒有其他內容。`client_start` 與 `client_logout` 沒有玩家，因此 `player` 為 `null`                                        | 略過項目自己的 `show`、`hide` 與 `sound`             |
| `tooltip`                                                      | `item`（物品堆疊）、`lines`（提示行的清單，腳本會原地編輯）、`advanced`（按下 F3+H 時為 true）。`filter.item` 會挑選物品 | 無                                                   |
| `screen_open`                                                  | `screen`（新畫面的簡單類別名稱，例如 `InventoryScreen`）與 `title`（畫面的標題，即 `getTitle()` 的文字，可能為空）       | 畫面不會開啟，後續的項目也不會執行                   |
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

`data/<namespace>/scripts/registries/*.json`

檔案名稱可自行選擇，只讀取資料夾，多個檔案會疊加生效。登錄表腳本會在遊戲載入時向遊戲內建的登錄表加入物件，這是資源包單靠其他方式無法做到的。它需要 `content` 分類中的 `load` 開啟、`vanillaClients` 關閉，與方塊和物品相同。

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| 鍵           | 必填   | 值         | 預設 | 作用                                                                                     |
| ------------ | ------ | ---------- | ---- | ---------------------------------------------------------------------------------------- |
| `registry`   | 是     | 登錄表名稱 | 無   | 要加入的登錄表，例如 `minecraft:item` 或 `minecraft:block`。只能加入遊戲自帶的內建登錄表 |
| `script`     | 二擇一 | 文字       | 無   | 要執行的行內 JavaScript                                                                  |
| `scriptFile` | 二擇一 | 路徑       | 無   | `scripts/` 之下同一命名空間內的路徑，結尾為 `.js`                                        |

腳本會在登錄表開放註冊時執行一次，那時每個模組都已完成自己的註冊。它會取得以下兩樣東西：

- `registry` 只有一個方法 `register(name, object)`，會以 `name` 加入 `object`。
- `java(className)` 會以完整名稱回傳一個 Java 類別，讓腳本建立物件。每種腳本都能取得它，不只登錄表腳本。類別不存在則以 `The class <name> was not found` 失敗。

腳本不會取得 `rdpl`，因為此時還沒有世界。

`register` 在以下情況下會拒絕並記錄日誌，腳本繼續執行：

- 物件不是該登錄表所持有的種類：`is not a <type>, not registering it`
- 名稱不是合法的 id：`could not be registered: not a valid name`
- 名稱不在資源包自己的命名空間中：`is not in the pack namespace <namespace>, not registering it`
- 名稱已被佔用：`is already registered in <registry>, skipping it`
- 登錄表自身拒絕該物件：`could not be registered`

成功時記錄 `Script <name> registered <id> in <registry>`。

條目在以下情況下，RDPL 會記錄日誌並忽略：

- 缺少 `registry`：`needs a registry`
- 條目沒有腳本：`needs script or scriptFile`
- 腳本無法加入該登錄表：`the registry '<name>' is not a registry that scripts can add to, ignoring it`
- 沒有任何模組提供該登錄表：`no mod provides the registry '<name>', ignoring it`

腳本失敗或超過時間限制後，會被關閉直到下次重新載入。

以這種方式註冊的物件只擁有腳本賦予它的內容。方塊或物品仍需要自己的模型、材質和語言條目。

### 任何定義中的腳本

許多定義會在函式鍵旁邊接受腳本，且每次都使用相同的四個腳本鍵：

- `script`：以文字寫成的內嵌腳本。
- `scriptFile`：`scripts/` 下 `.js` 檔案的路徑，例如 `"scriptFile": "scripts/greet.js"`。`script` 與 `scriptFile` 只能給其中一個。
- `args`：一個物件，其值由腳本以 `args` 讀取。一個腳本可以服務許多項目，每項各自有自己的值。
- `include`：要先執行的 `.js` 路徑清單，與腳本位於同一範圍，因此其中的函式可供腳本使用。缺少的檔案會記錄一次 `Script <id> not found`。

這些鍵有兩種形式。在物件形式中，接受函式 id 的鍵也接受帶有 `runs` 與腳本鍵的物件：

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

在扁平形式中，物件本身已有函式鍵 `runs`（對於閘門到期則是 `function`），四個腳本鍵就與它並列於同一物件中：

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
| 工作訂單         | `wins`                                  | 物件 |
| 世界範本設定     | `pregenRuns`、`resetRuns`               | 物件 |
| 突襲             | `starts`、`onWave`、`wins`、`loses`     | 物件 |
| 隊伍             | `leadRuns`                              | 物件 |
| 棋盤遊戲結果     | `wins`、`loses`、`draws`                | 物件 |
| 牌組，每張卡一項 | `runs`                                  | 物件 |
| 曝露             | `onClear`，以及等級的 `onEnter`         | 物件 |
| 流體反應         | `function`                              | 物件 |
| 區域規則         | `enter`、`leave`                        | 物件 |
| 煙火             | `detonate`                              | 物件 |
| 生物等級檔       | `runs`                                  | 扁平 |
| 傷害規則檔       | `runs`                                  | 扁平 |
| 生成替換檔       | `runs`                                  | 扁平 |
| 排程檔           | `runs`                                  | 扁平 |
| 食物多樣性階層   | `runs`                                  | 扁平 |
| 實體階段進入     | `runs` 與 `leaveRuns`，兩者共用一個腳本 | 扁平 |
| 卡片             | `runs`                                  | 扁平 |
| 對話回覆         | `runs`                                  | 扁平 |
| 方塊掉落規則     | `runs`                                  | 扁平 |
| 生物掉落項目     | `runs`                                  | 扁平 |
| 閘門到期         | `function`，位於 `onExpire` 內          | 扁平 |
| 指令包           | `runs`                                  | 扁平 |

當函式與腳本都有給定時，先執行函式，再執行腳本。卡片、對話回覆與閘門到期是例外：此時先執行腳本，若其回傳 `"cancel"`，則不執行函式。

卡片、閘門、區域、合成規則、對話開始或回覆、方塊掉落、生物掉落或玩家戰利品的 `when`，也可以在其 JSON 鍵旁加上 `script` 成員。腳本回傳 true 或 false，只有回傳 true 時條件才成立。對於生物掉落，`when` 判斷的是生物，腳本會以 `entity` 看到它。

腳本回傳 `"cancel"` 時，會取消其觸發器可被取消的事件：傷害規則（不造成傷害）、閘門到期（玩家在該次停留期間留下）、卡片、對話回覆（拒絕，並重新繪製該節點）、方塊或生物掉落腳本（清除掉落物），以及合成規則（拒絕合成）。

腳本失敗視為沒有改變，因此出錯的腳本不會破壞其周圍的定義。每次失敗都會記錄一則錯誤，包含腳本的堆疊追蹤，直到模組設定中的 `errorLogLimit` 為止；之後直到下次重新載入前，都不再記錄該腳本的錯誤。重新載入會同時清除 `memory`、排程函式與已編譯的腳本。

### 腳本檔案的存放位置

所有腳本都位於資源包的 `scripts/` 資料夾下。事件項目放在 `scripts/events/` 中。`.js` 檔案可以放在 `scripts/` 下的任何位置，而 `scriptFile` 的值是它在命名空間資料夾內的路徑，因此 `"scriptFile": "scripts/trophy_altar.js"` 讀取的是 `<namespace>/scripts/trophy_altar.js`。

以下幾處同樣以 `script` 或 `scriptFile` 指定腳本：

- 物品（見[物品](03-blocks-and-items-1.md#物品)）
- 配方改寫檔（見[配方替換](04-crafting-loot-and-trade.md#配方替換)）
- 資料包指令（見[資料包指令](11-reference.md#資料包指令)）

物品腳本會在玩家用該物品右鍵時於伺服器上執行。它會取得 `rdpl`、`item`（該手中的堆疊）與 `hand`（字串 `MAIN_HAND` 或 `OFF_HAND`）。結果為 `"cancel"` 時，只會略過該物品的 `cooldown`，右鍵動作本身不會被取消。

指令腳本會取得 `rdpl`、`sender`（其方法見[資料包指令](11-reference.md#資料包指令)），以及每個參數各一個變數。

用戶端腳本項目放在 `scripts/client/`，其 `.js` 檔與其他檔案一樣位於 `scripts/` 下，並以 `scriptFile` 以相同方式指定。它們由用戶端而非伺服器讀取，屬於[用戶端事件](#用戶端事件)的一部分。HUD 檔也可以為某個部件指定腳本，見 [HUD 腳本](#hud-腳本)。F3+T 會重新載入它們：重新掃描資源包、清除已編譯的腳本、失敗計數、用戶端的 `memory()` 與排程函數，並重新讀取檔案。

### rdpl 物件

腳本透過 `rdpl` 與遊戲互動。它的成員如下：

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| 成員                                                 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `player`                                             | 玩家；事件沒有玩家時為空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `level`                                              | 世界                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `runCommand(command)`                                | 以玩家身分執行指令；沒有玩家時，在世界出生點執行，權限等級為 2。成功時回傳 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `give(item, count)`                                  | 給予玩家指定數量的物品                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `actionbar(text)`                                    | 在玩家的動作列上顯示文字。沒有玩家時不做任何事                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `cooldown(item, time)`                               | 讓該玩家的此物品進入冷卻，持續指定的時間，可以是刻數，或如 `"500ms"`、`"1.5s"` 的文字（見 `schedule`）。沒有玩家時不做任何事；未知的物品，或時間既不是數字也不是此類文字，無論有無玩家都會拋出腳本錯誤                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `card(id, "key=value", ...)`                         | 以其參數向玩家顯示一張卡片。卡片 id 未知或沒有玩家時回傳 false，否則回傳 true。不是 `key=value` 格式的參數會被忽略                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `schedule(time, function)`                           | 在指定時間之後執行該函式，且至少晚 1 刻。時間可以是刻數，或帶有 `ms` 或 `s` 的數字文字，例如 `"500ms"` 或 `"0.3s"`，數字可以是小數。文字以每秒 20 刻計算並無條件進位，因此 `"3s"` 為 60 刻、`"500ms"` 為 10 刻、`"0.3s"` 為 6 刻、`"1ms"` 為 1 刻。其他文字，例如 `"junk"`，會是腳本錯誤 `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`，且不會排定任何東西。最多同時等待 1000 個函式，超出的會被丟棄。重新載入或伺服器停止時佇列會被清空。由帶有玩家的事件所排定的函式，若到期時該玩家已離線，則會被丟棄                   |
| `data()`, `data(player)`, `teamData(name)`           | 已儲存的資料儲存庫，具有 `get`、`set`、`has` 與 `remove`。可存放文字、數字、真／假值、物件、陣列、物品堆疊與 NBT 複合標籤，並保存在世界存檔中。`get` 會回傳物件或陣列的新副本，因此修改後需再 `set` 一次才會保留變更；物品堆疊則以物品堆疊的形式回傳。`set` 在值包含函式或其他 Java 物件、含有鍵 `rdpl_type` 的物件、包含自身的物件、超過 16 層巢狀，或存檔後超過 64 KB 時，會拋出腳本錯誤，指出該鍵並保留舊值。數字以數字形式儲存，絕不會存成位元組。`data()` 為世界的，`data(player)` 為玩家的，`teamData(name)` 為隊伍的。世界沒有儲存空間時，`data()` 與 `teamData` 回傳 `null`。沒有玩家時，`data(player)` 會拋出腳本錯誤 |
| `clearData(scope)`                                   | 清空已儲存的資料。範圍為 `"world"`、`"player"`（腳本為其執行的玩家）或 `"team:<name>"`。其他範圍會拋出腳本錯誤                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `stack(item, count)`, `stack(saved)`                 | 由如 `minecraft:diamond` 的物品 id 與數量建立物品堆疊，或由已儲存的物品堆疊複合標籤（例如以 `data()` 儲存的 NBT 複合標籤）建立。未知的物品、數量小於 1，或空的已儲存複合標籤，會拋出腳本錯誤。此版本沒有 `stack(item, count, meta)`，因為物品沒有中繼資料：請直接指定物品本身，例如 `minecraft:white_wool`。該堆疊具有物品堆疊的所有方法                                                                                                                                                                                                                                                                                       |
| `sync(name, value)`                                  | 為玩家設定同步值；若事件沒有玩家，則設定世界的值。值必須是文字、數字或真假值，其他型別的值會拋出腳本錯誤。設定成功時回傳 true，被同步規則拒絕時回傳 false（日誌會說明原因）                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `syncTo(player, name, value)`                        | 對另一名玩家做相同的事                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `syncAll(name, value)`                               | 對世界做相同的事                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `unsync(name)`                                       | 移除玩家的值；若事件沒有玩家，則移除世界的值。原本有值時回傳 true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `synced(name)`                                       | 讀取得到的值：先是玩家自己的值，再來是世界的值，最後是預設值；若事件沒有玩家，則為世界的值與預設值。都沒有設定時回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | 檢查、新增或移除階段：GameStages 的階段，或玩家身上的標籤，由資源包的階段提供者決定（見[資源包選項](02-how-packs-work.md#資源包選項)）。沒有玩家時，`hasStage` 回傳 false，其餘兩者不做任何事。資源包設定的標籤在死亡後保留                                                                                                                                                                                                                                                                                                                                                                                                    |
| `teamMembers()`                                      | 玩家所在隊伍中在線上玩家的唯讀清單。沒有玩家時為空                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `score(objective)`, `setScore(objective, value)`     | 讀取或設定玩家在某計分板目標上的分數。沒有玩家時，`score` 回傳 0，`setScore` 不做任何事。未知的目標無論有無玩家，`setScore` 都會拋出腳本錯誤                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `addScore(objective, points)`                        | 為玩家在資料包 `scores` 檔案的某個計分目標上加入分數，方式與擊殺或卡片相同，因此 `individuals`、`teamTotals`、`ends` 與規則的維度都會套用，達到分數的回合會結束。對沒有資料包計分的目標、回合已結束或沒有玩家時，不做任何事                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hasAdvancement(id)`                                 | 玩家擁有該進度時為真                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `rank(entity)`                                       | 實體所擲得的生物等級鍵，如 `mypack:elite`；沒有等級時為空字串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hearts()`                                           | 依愛心規則計算的玩家愛心數，如 `10`；沒有玩家時為 `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight(player)`                                     | 依物品重量規則計算的玩家負重，與重量條所顯示的數值相同。未定義重量時為 0；對於規則不計算的玩家（例如創造模式中的玩家，除非設定了 `creative`）同樣為 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.scan(player, match)`                          | 統計玩家物品欄及其中潛影盒內符合的物品數量。`match` 為物品 ID、`#` 形式，或一個接收每個堆疊的函式                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.scanAt(x, y, z, match)`                       | 同上，針對該位置的容器方塊                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.scanAt(who, match)`                           | 同上，但針對實體的物品儲存空間。`who` 為實體或其 UUID 文字。實體未載入或沒有儲存空間時回傳 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.capability(x, y, z, type)`                    | 該位置方塊對於 `"items"`、`"fluids"` 或 `"energy"` 的處理器。會先詢問不指定面的方塊，再依序詢問六個面。`"items"` 也適用於任何一般的物品欄方塊。區塊未載入、方塊沒有該處理器，或 `type` 為其他值時，回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.biome(x, y, z)`                               | 該位置的生態域 ID，例如 `minecraft:plains`。位置未載入時回傳 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.nearest(kind, x, y, z)`                       | 該類型最近的結構，以含 `x`、`y`、`z` 的物件表示，或 `null`。`kind` 是 RDPL 已放置之結構的名稱，與 `/rdpl goto` 接受的名稱相同。它只讀取 RDPL 已記錄的位置，因此從不搜尋世界；原版結構請用 `/locate` 尋找                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.dimension()`                                  | 世界維度特徵的唯讀檢視，包含 `beds`、`respawn`、`respawnDimension`、`spawning`、`nether`、`dayLength`、`environments`（目前啟用的環境名稱）與 `season`（季節名稱，或 `null`）。沒有定義的維度會回報原版數值                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environment(dimension)`                             | 維度 ID 目前啟用的環境名稱，例如 `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `season(dimension)`                                  | 維度 ID 目前的季節名稱；沒有季節時為 `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `claimAt(pos)`                                       | 該位置領地擁有者的名稱，否則為空字串                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.placeStructure(template, x, y, z)`            | 在該位置放置一個結構範本。沒有該範本時回傳 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.summon(id, x, y, z, nbt)`                     | 在該位置生成一個實體，可帶可選的 NBT。NBT 有誤會拋出腳本錯誤（`Bad entity NBT`）。無法建立實體時回傳 false。NBT 為空時，生物也會取得與 `/summon` 指令相同的生成設定                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `run(kind, id, args)`                                | 為玩家啟動一張卡片、對話、閘門、指令、回合或區域。`args` 是一個物件，內含卡片會取得的 `key` 與 `value` 配對；其他種類會忽略它。套件沒有該 id，或需要玩家而玩家不存在時，回傳 false 並記錄原因。其他種類會記錄 `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`，且不啟動任何東西                                                                                                                                                                                                                                                                                |
| `loot(table)`                                        | 在玩家位置擲出該 id 的戰利品表，例如 `minecraft:chests/simple_dungeon`（沒有玩家時為世界出生點），並以清單形式回傳堆疊                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `def(kind, id)`                                      | 回傳該種類定義的已載入 JSON，例如 `cards` 或 `dialogs`，唯讀。物件已凍結，因此請修改副本。種類未知、檔案遺失或無效，或沒有腳本執行時，回傳 `undefined` 並記錄原因                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `emit(name, values)`                                 | 為 `scripts/events` 中指名的項目觸發腳本事件 `pack:<name>`，並以 `values` 作為其綁定。其中任一項取消時回傳 true，否則回傳 false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

#### 用戶端 rdpl 物件

用戶端腳本取得的 `rdpl` 較小。伺服器端的成員 `data`、`runCommand`、`give`、`summon` 與 `sync`，以及上表其餘的成員，在用戶端都不存在；呼叫其中任何一個都會導致腳本錯誤，且錯誤訊息會指出該成員名稱。

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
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

### 腳本能接觸的內容

事件腳本、物品腳本與排程函式除 `java` 外，還能取得以下內容：

- `rdpl` 物件
- 事件交給它們的值（見事件種類表）
- 這些物件的方法所回傳的任何內容

每個腳本都會取得 `java(className)`：事件腳本、物品腳本、指令執行的函式腳本、排程函式、登錄表腳本與 `calls` 腳本皆然。它會回傳完整名稱對應的類別，例如 `net.minecraft.world.item.Item`，讓腳本可以呼叫其靜態方法，或以 `new` 建立物件。它可以載入遊戲類別路徑上的任何類別，沒有允許清單，任何類別都不會被拒絕，包括 `java.lang.Runtime` 與反射物件。若類別尚未載入，此呼叫會載入並初始化它。名稱不是類別時會以 `The class <name> was not found` 失敗。若類別需要本端沒有的類別，例如伺服器使用了只含用戶端型別的類別，則會以 `The class <name> cannot be used on this side` 失敗，並指出缺少的類別，伺服器仍會繼續執行。`Packages` 不存在於任何腳本中。

`rdpl.implement(interfaceName, methods)` 會回傳一個 Java 物件，實作以完整名稱指定的介面，讓腳本可以把監聽器交給需要它的 Java 類別。`methods` 是一個物件，其函式屬性即為介面的方法，例如 `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`。對該物件的呼叫會在伺服器執行緒上執行對應的函式，並受與其他腳本執行相同的時間限制與刻預算所約束。引數以腳本值的形式傳給函式，其結果會轉換為方法的回傳型別。物件缺少的方法若介面有預設方法，則執行該預設方法；否則回傳其回傳型別的零值（0、false 或 null），並記錄一行日誌。`equals`、`hashCode` 與 `toString` 作用於物件本身。從伺服器執行緒以外的任何執行緒呼叫時，不會執行腳本，會回傳零值並記錄一行日誌。拋出錯誤的函式會像其他腳本失敗一樣被記錄，且呼叫回傳零值。

### 限制

- 一次執行在 50 毫秒後停止，日誌中的錯誤會指出該腳本。引擎每 10000 條指令檢查一次時鐘，因此一次執行可能略微超過此限制。
- `try`/`catch` 無法讓一次執行在超過該限制後繼續。
- 錯誤會以腳本的資源包路徑記錄於日誌，絕不會使遊戲當機。
- `every` 與篩選器會在腳本執行前檢查，因此不符合的項目幾乎不耗費任何成本。
- 腳本只編譯一次，並快取至 `/rdplserver reload` 為止。
- 用戶端腳本每次執行限時 5 毫秒。它沒有對應的設定，同樣套用每 10000 個指令檢查一次時間的機制，因此可能會稍微超過。
- 連續三次失敗或逾時的腳本會被關閉，直到下次重新載入。一次正常執行會重新計算次數，而失敗會計入該腳本，因此每次懸停都失敗的 `tooltip` 腳本在三次懸停後即會被關閉。在伺服器端，`disableOnError` 決定哪些類型會如此處理。
- 被關閉或失敗的用戶端腳本只會記錄在用戶端執行資料夾的 `logs/rdpl.log` 中，不會在聊天中通知任何人。
- 以 `rdpl.send` 送出的訊息，JSON 最多 2048 位元組，名稱最多 96 個字元，伺服器每位玩家每 `every` 刻接受一則。見[來自用戶端的訊息](#來自用戶端的訊息)。

這些限制設定於設定檔的 `scripts` 分類：

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| 設定                    | 類型                    | 預設    | 作用                                                                                                                                                                                                                                             |
| ----------------------- | ----------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `disableOnError`        | 事件種類清單，或 `none` | 空      | 腳本執行失敗或執行過久時，會在下次重新載入前停用的事件種類。留空時使用預設值：除 `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn` 與 `player_login` 以外的所有種類。`none` 不停用任何腳本。列出清單時會取代預設集合 |
| `errorLogLimit`         | 整數，`0` 表示無上限    | `0`     | 日誌為一個腳本記錄的錯誤數量。達到上限時，會有一行說明該腳本已記錄那麼多錯誤，之後的錯誤在下次重新載入前不再記錄                                                                                                                                 |
| `timeLimitMs`           | 毫秒，至少 1            | `50`    | 一次腳本執行在被停止前可用的時間                                                                                                                                                                                                                 |
| `tickBudgetMs`          | 毫秒，`0` 表示無上限    | `0`     | 所有腳本在一個伺服器刻中合計可用的時間上限。超過時，將開始的腳本執行會等到下一刻，到期的排程函式則在佇列中等候                                                                                                                                   |
| `maxScheduledPerScript` | 整數，`0` 表示無上限    | `0`     | 一個腳本同時可等候的排程函式數量。超出的會被丟棄                                                                                                                                                                                                 |
| `respectClaims`         | `true` 或 `false`       | `false` | `true`：`placeStructure`、`summon`，以及 `capability` 與 `scanAt` 的位置形式，會拒絕位於腳本玩家不得建造之領地內的地點。沒有玩家時，任何領地都會拒絕。`false` 忽略領地                                                                           |
| `stopOnCancel`          | `true` 或 `false`       | `true`  | `true`：`mod_event` 或 hook 項目會在第一次取消時停止其事件。`false`：其餘項目仍會執行。其他所有事件一律在第一次取消時停止                                                                                                                        |

## 控制層

*控制*

所有會阻止或改變生成的項目都被分組，每個群組在設定的 `control` 類別中有一個鍵，可設為三個值：

| 值        | 意義                                               |
| --------- | -------------------------------------------------- |
| `default` | 由資源包決定。本模組自己的預設值補上它未指定的部分 |
| `global`  | 資源包的設定會被忽略，改用本模組自己的預設值       |
| `off`     | 該群組完全停用，任何資源包都無法啟用               |

這些群組是 `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` 和 `server`。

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

某群組的 control 為 `default` 時，這些設定生效；為 `global` 時被忽略，改用預設值；為 `off` 時，無論任何資源包怎麼寫，整個群組都不起作用。範本中寫了但沒有任何東西讀取的鍵，會在日誌中警告一次，`biomes` 區段中不屬於村莊設定的鍵也一樣。

設定檔是 `config/resourcedatapackloader-common.toml`。下面每個標註為 **僅限設定檔** 的鍵，在其中都使用相同的名稱，位於各自的類別下，清單寫成遊戲設定格式所用的 TOML 清單。

## 各群組的作用

*控制*

下面的每項設定都透過其所在的群組讀取，因此該群組的 `control` 鍵決定是否讀取資源包的值。資源包可以設定的項目，會以相同的名稱出現在世界範本的 `settings` 區段中；標註為 **僅限設定檔** 的項目只從設定檔中讀取，資源包寫了會被警告並忽略。

### 礦石

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

此群組由 `control.ores` 控制。依模組和礦石類型阻止礦石生成。

| 設定                             | 類型            | 預設            | 作用                                                                                                                                                                                                                                                                                                                                  |
| -------------------------------- | --------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | 布林值          | `false`         | `true`：阻止所有模組以及 Minecraft 本身生成礦石。只有 oreWhitelist 中的模組仍會生成。礦石是指建立在遊戲的礦石或散佈礦石地物上的放置地物，也就是 1.12.2 為其觸發礦石事件的那些，涵蓋 Minecraft 和大多數模組的礦石、泥土、礫石和各種石頭。資源包自己的世界生成項目絕不會被阻止，無論是 blockOres 還是 oreTypes。`false`：不阻止任何礦石 |
| `logBlockedOres`                 | 布林值          | `true`          | `true`：每個模組和礦石類型第一次被阻止時記入日誌。`false`：不記錄任何內容                                                                                                                                                                                                                                                             |
| `oreWhitelist`                   | 模組 id 清單    | `["minecraft"]` | `blockOres` 為 `true` 時仍允許生成礦石的模組                                                                                                                                                                                                                                                                                          |
| `prospectItems`                  | 清單            | 空              | 用來探勘礦脈狀世界生成項目的物品，潛行的玩家用其破壞方塊時觸發，寫作 item=entry\|entry[,以區塊計的半徑] 或 item=*[,半徑]，例如 minecraft:compass=iron_vein\|coal_seam 或 mypack:rod=*,12。讀數會給出礦石名稱和一個羅盤方位                                                                                                            |
| `prospectItemsAreBlacklist`      | 布林值          | `false`         | `true`：每個物品的清單是它不讀取的項目。`false`：每個物品的清單是它讀取的項目                                                                                                                                                                                                                                                         |
| `prospectDrops`                  | 布林值          | `false`         | `true`：在探勘模式下破壞的方塊仍會掉落並給予經驗值。`false`：樣本被消耗掉                                                                                                                                                                                                                                                             |
| `prospectSlow`                   | 整數，1 到 100  | `2`             | 手持帶標記物品的潛行玩家破壞一個方塊要花多少倍的時間。`1` 為正常速度                                                                                                                                                                                                                                                                  |
| `prospectWear`                   | 整數，2 到 1000 | `2`             | 一次探勘破壞對工具造成正常磨損的多少倍。`2`，即兩倍，是允許的最小值，沒有耐久度的物品不付出代價                                                                                                                                                                                                                                       |
| `oreTypes`                       | 清單            | 空              | 本設定適用的礦石類型，無論由誰生成、白名單如何規定。已知類型：COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH，其他任何礦石用 CUSTOM                                                                                                            |
| `oreTypesAreBlacklist`           | 布林值          | `true`          | `true`：`oreTypes` 中的類型被阻止。`false`：只有這些類型會生成                                                                                                                                                                                                                                                                        |
| `blockOreDimensions`             | 清單            | 空              | 礦石阻止適用的維度，留空表示所有維度。範圍之外的維度完全不受影響，因此主世界仍被阻止時，其他模組的礦石仍會在那裡生成                                                                                                                                                                                                                  |
| `blockOreDimensionsAreBlacklist` | 布林值          | `false`         | `true`：所列的維度不受礦石阻止影響。`false`：只有所列的維度受影響                                                                                                                                                                                                                                                                     |

### 生態域

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

此群組由 `control.biomes` 控制。依模組和名稱阻止生態域，以及用什麼來取代它們。

| 設定                               | 類型         | 預設                      | 作用                                                                                                                                                                                                                                                                 |
| ---------------------------------- | ------------ | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | 布林值       | `true`                    | `true`：依模組統計並記錄哪些生態域被阻止。`false`：不記錄任何內容                                                                                                                                                                                                    |
| `blockBiomes`                      | 布林值       | `false`                   | `true`：阻止除 biomeWhitelist 中的模組之外的所有生態域生成。被阻止的生態域變成虛空生態域，或世界範本的 roles 和 fallback 所指定的生態域。當世界範本為虛空、沒有 roles 且預設為虛空時，阻止所有生態域會使 voidWorldDimensions 成為虛空世界。`false`：不阻止任何生態域 |
| `biomeWhitelist`                   | 模組 id 清單 | `["minecraft"]`           | `blockBiomes` 為 `true` 時，其生態域仍會生成的模組。資源包的生態域使用該資源包的命名空間                                                                                                                                                                             |
| `biomeNames`                       | 清單         | 空                        | 本設定適用的生態域，依 id（如 minecraft:birch_forest）或依遊戲顯示的名稱（如 Birch Forest）。作為黑名單時，無論歸誰所有都會被阻止。作為白名單時，所列生態域在 `blockBiomes` 為 `true` 時仍需要它的模組位於 biomeWhitelist 中                                         |
| `biomeNamesAreBlacklist`           | 布林值       | `true`                    | `true`：`biomeNames` 中的名稱被阻止。`false`：只有這些名稱會生成                                                                                                                                                                                                     |
| `blockBiomeDimensions`             | 清單         | `["minecraft:overworld"]` | 生態域阻止適用的維度。留空表示所有維度                                                                                                                                                                                                                               |
| `blockBiomeDimensionsAreBlacklist` | 布林值       | `false`                   | `true`：阻止會略過所列維度。`false`：只對它們生效                                                                                                                                                                                                                    |

`biomeNames`、`biomeWhitelist` 與 `flatBedrockBiomes` 除了純名稱外，也接受模式與組合項目。以下範例會阻止荒原，以及登錄名稱以 `ocean` 結尾的所有生態域，還有名稱含 `ocean` 且為深海或寒冷海洋的生態域：

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| 項目                     | 符合                                                                                                                               |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | 友善名稱或完整的登錄名稱，不分大小寫                                                                                               |
| `"#tag"`                 | 生態域標籤中的生態域，例如 `#minecraft:is_ocean`，或生態域類型詞，例如 `#ocean`。不用於 `biomeWhitelist`                           |
| `{"regex": "<pattern>"}` | 完整登錄名稱（如 `minecraft:deep_ocean`）整個與該模式相符的生態域。在 `biomeWhitelist` 中，該項目比對的是生態域本身，而非其模組 id |
| `{"and": [<entries>]}`   | 內部每個項目都符合的生態域                                                                                                         |
| `{"or": [<entries>]}`    | 內部至少一個項目符合的生態域                                                                                                       |

`and` 或 `or` 之內的項目可以是單純名稱，也可以是另一個物件。不是有效正規表示式的模式會連同檔案、清單與模式一併記錄，該項目則被忽略。不符合任何已登錄生態域的模式也會被記錄。完整表格參見參考頁面。

#### 依生態域的地物與湖泊

*各群組的作用*

**生態域項目可以移除世界地物，並加入湖泊。** `settings` 中的 `biomes` 物件，為每個生態域取一個項目，以其 id 或友善名稱指定。`remove_features` 列出在該項目所指生態域中停止生成的地物。`lakes` 則在其中加入以指定方塊構成的湖泊。

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| 鍵                | 類型       | 預設 | 作用                                                                                                                                                   |
| ----------------- | ---------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | 清單（id） | 無   | 在項目所指生態域中停止生成的已放置地物，以 id 指定，例如 `minecraft:trees_plains`。遊戲、模組或資源包中沒有任何已放置地物對應的 id，會被記錄一次並忽略 |
| `lakes`           | 物件       | 無   | 在項目所指生態域中，以 `block` 加入一座湖泊，作為獨立的已放置地物。岩漿湖位於地下，其他方塊的湖則位於地表                                              |
| `lakes.block`     | 方塊 id    | 無   | 湖泊所填入的方塊，`minecraft:water`、`minecraft:lava` 或其他任何方塊。必填                                                                             |
| `lakes.chance`    | 整數       | `4`  | 每這麼多個區塊中有一個會生成湖泊。`1` 表示每個區塊都有。不是 1 以上整數的值會被記錄，並改用 `4`                                                        |

### 生成器

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

此群組由 `control.generators` 控制。依模組及其生成的內容，阻止其他模組的世界生成。生成器是一個放置地物，歸其 id 的命名空間所有；Minecraft 自己的地物、本模組的地物以及資源包的世界生成項目絕不會被阻止。

| 設定                                   | 類型                     | 預設                      | 作用                                                                                                                                                                                                                               |
| -------------------------------------- | ------------------------ | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | 布林值                   | `false`                   | `true`：阻止所有模組透過其自己的放置地物進行生成，模組就是這樣新增史萊姆島、洞穴水晶之類的東西。只有 generatorWhitelist 中的模組仍會生成。`false`：不阻止任何生成器                                                                |
| `generatorWhitelist`                   | 模組 id 清單             | `["minecraft"]`           | `blockWorldGenerators` 為 `true` 時仍允許生成的模組                                                                                                                                                                                |
| `blockedGenerators`                    | 模組 id 或 id 片段的清單 | 空                        | 直接被阻止的個別生成器，無論白名單如何規定，依模組 id 或放置地物 id 的一部分指定                                                                                                                                                   |
| `blockGeneratorDimensions`             | 清單                     | `["minecraft:overworld"]` | 生成器阻止適用的維度。留空表示所有維度                                                                                                                                                                                             |
| `blockGeneratorDimensionsAreBlacklist` | 布林值                   | `false`                   | `true`：阻止會略過所列維度。`false`：只對它們生效                                                                                                                                                                                  |
| `generatorTypes`                       | 清單                     | 空                        | 本設定適用的類型，無論生成器歸誰所有、白名單如何規定：`ores`, `structures`, `flora`, `lakes`, `terrain`，或 `unknown` 表示沒有任何詞匹配的生成器。類型取自地物 id 中的詞，因此 `crystal_ore` 是 ores，`slime_island` 是 structures |
| `generatorTypesAreBlacklist`           | 布林值                   | `true`                    | `true`：`generatorTypes` 中的類型被阻止。`false`：只有這些類型會生成                                                                                                                                                               |
| `generatorTypeMap`                     | `pattern=type` 的清單    | 空                        | 為 id 無法說明其類型的生成器指定類型，pattern 是模組 id 或地物 id 的一部分，例如 mymod=ores。對應項目會先於內建的詞檢查，因此它們也能糾正內建詞語判斷錯誤的生成器                                                                  |
| `logBlockedGenerators`                 | 布林值                   | `true`                    | `true`：每個生成器第一次被阻止時，連同賦予它的類型一起記入日誌。`/rdplserver generators` 依模組和類型顯示累計總數。`false`：不為它寫入日誌行                                                                                       |

### 取代

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

此群組由 `control.replacements` 控制。對已經存在的區塊進行方塊替換。

| 設定                                     | 類型                | 預設    | 作用                                                                                                                                                                                                    |
| ---------------------------------------- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | 清單                | 空      | 區塊載入時被換出的方塊，寫作 block=block，兩側都可帶選填的狀態，例如 minecraft:andesite=minecraft:stone 或 minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]。每個區塊只處理一次，新區塊也包括在內 |
| `blockReplacementDimensions`             | 清單                | 空      | 本設定適用的維度。留空表示所有維度                                                                                                                                                                      |
| `blockReplacementDimensionsAreBlacklist` | 布林值              | `false` | `true`：替換會略過所列維度。`false`：只對它們生效                                                                                                                                                       |
| `blockReplacementMinHeight`              | 整數，-2032 到 2031 | `-64`   | 尋找的最低 y                                                                                                                                                                                            |
| `blockReplacementMaxHeight`              | 整數，-2032 到 2031 | `319`   | 尋找的最高 y                                                                                                                                                                                            |
| `blockReplacementKey`                    | 字串                | `0000`  | 變更它，每個區塊都會重新經歷一次替換                                                                                                                                                                    |
| `logBlockReplacements`                   | 布林值              | `true`  | `true`：每次替換第一次發生時記入日誌，世界追上進度時再記一個總數。`false`：不記錄任何內容                                                                                                               |

### 村莊與城市

*各群組的作用*

此群組由 `control.villages` 控制。資源包所鋪設的城市和村莊街道：它們的形狀、裝飾、橋梁、隧道、鐵軌、地塊和廣場。

#### 村莊道路

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**混合方塊。** 有些方塊設定接受一個混合，而不是單一方塊：方塊之間用逗號隔開，每個方塊後面跟一個空格和一個權重，如 `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`。沒有權重的方塊計一次。每放置一個方塊，都會根據世界種子碼和它所在的位置對混合進行抽取，因此同一個世界總會建出相同的圖案。接受混合的設定有 `villagePathVergeBlock`、`villagePathVergeWaterBlock`、`villagePathTunnelBlock`、`villagePathBridgeFrameBlock`、`villagePathBridgeFrameTopBlock`、`villageRailTunnelBlock`、`villageRailDeckBlock`、`villageRailSupportBlock`、`villageRailBarrierBlock`、`villageRailBridgeFrameBlock`、`villageRailBridgeFrameTopBlock`、`villageSubwayTunnelBlock`、`villageSubwayPlatformBlock`、`villageSubwayRailingBlock`、`villageSubwayBenchEndBlock` 和 `villageSewerMossBlock`。其他所有方塊設定在各處都只使用混合中的第一個方塊。

| 設定                       | 類型                 | 預設                   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------------------- | -------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | 文字                 | 空                     | terrainAdaptation 鋪設城市道路時的路面。留空則保留生態域本來會使用的方塊：沙子上用砂岩，惡地上用陶土，泥土上用土徑                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathExtraWidth`    | 整數，0 或更大       | `0`                    | terrainAdaptation 鋪設道路時，每側在通常的 3 格之外額外增加的道路寬度。這會加寬街道本身，因此街道之間的街廓會從寬路旁退後                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageBlockSizes`        | `size=weight` 的清單 | 空                     | 城市平行街道之間的街廓有多深，根據廣場位置為每個街區抽取一次。留空則把每個街廓都設為資源包所帶最大地塊的大小                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageCitySpacing`       | 整數，0 到 256       | `16`                   | 城市街區之間的排定間隔，以街區為單位，街區的大小由地塊決定（最大地塊的兩倍，加上一個廣場和兩側各一條街道，向上取整到 16 格，至少 96）：每個這麼多街區組成的方格中有一個帶有城市，為 1 時每個街區都是城市，即一個中心有水井的廣場，以及從中伸出、與下一個街區的街道相接的街道。0 表示不排定任何城市。資源包沒有設定它時，由 `structureSpacing` 的 villages=chunks 來設定，至少 9 個區塊。每個方格把城市建在它最平坦的街區上，高低差不超過 10 格，位於村莊生態域中（由 `structureBiomes` 的 villages= 選擇），且不在林地府邸可能起始之處；`structureSeparation`、`structureMinDistanceFromSpawn` 和 `structureMost` 的 villages= 讓城市彼此保持距離，就像它們對村莊所做的那樣，`structureAt` 的 villages=x,z 則只在它所固定的位置建立城市。城市只會向其第一口水井附近範圍內、地面起伏不超過 6 格且高於水位線的街區擴展，地塊和水井合計不超過兩個的城市不會被建造 |
| `villagePathAlleyBlock`    | 方塊                 | 空                     | 小巷的路面，小巷是窄到無法容納線條和人行道的道路。小巷穿行於其所連接街道的人行道之間，自身沒有人行道，且在與街道相接處不會畫出行人穿越道。留空則用道路方塊鋪設小巷                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathAlleyChance`   | 整數，0 或更大       | `0`                    | 一條街道被鋪成小巷而不是全寬的百分比機率。0 表示不鋪設小巷                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathMinimumWidth`  | 整數，0 或更大       | `0`                    | 允許的最窄街道。會被鋪得比這更窄的街道根本不鋪，街區圍繞這個缺口佈局。0 表示從不拒絕                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathFlatRun`       | 整數，0 或更大       | `6`                    | 街道每保持一個坡度至少這麼多格才升降一級，以世界座標為錨，使各段之間保持一致。0 或 1 允許街道每格升降一次                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePlotsLeast`        | 整數，0 或更大       | `0`                    | 城市要擴展到多少個地塊：圍繞其中心一圈一圈地新增街區，直到它們至少容納這麼多個，但絕不超過 villagePlotsMost。0 表示只鋪設中心街區                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePlotsMost`         | 整數，0 或更大       | `0`                    | 城市最多可以容納多少個地塊：擴展會在將超過它的那個街區之前停止，任何街區都不會再安置更多，而達到該數目的街區會省去沒有地塊正對著的小巷。0 表示不設上限                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePlotsBackRow`      | 布林值               | `true`                 | `true`：村莊擴展完成後，第二輪會在每個正對著街道的地塊正後方安置一個地塊，朝向它，使用相同的抽取和相同的空間測試，這樣兩條街道之間街廓的內部會被蓋滿，而不是空著。`false`：兩條街道之間街廓的內部保持空著                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageTieStreets`        | 布林值               | `true`                 | `true`：無法把街道擴展到既有村莊的街區，會鋪設一條筆直的連接街道，通向與它對齊的最近的街道。`false`：這樣的街區會被拆回                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageLayout`            | 文字                 | 空                     | 取代街區規劃而鋪設的城市地圖，命名形如 mypack:downtown，從該資源包的 citymaps 資料夾讀取。留空則照常規劃街區                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathCenterBlock`   | 方塊                 | 空                     | 道路正中的一條中線。留空則不畫                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathCenterDash`    | 整數，0 或更大       | `0`                    | 讓該線呈虛線：N 格線，然後 1 格路面。以世界座標為錨，因此一段道路的虛線會延續到下一段。`0` 表示保持實線                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathLineBlock`     | 方塊                 | 空                     | 道路與人行道之間的邊線。留空則不畫                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathSidewalkBlock` | 方塊                 | 空                     | 人行道，與道路齊平，鋪在邊線之外。留空則不鋪                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathSidewalkWidth` | 整數，0 或更大       | `2`                    | 每條人行道多寬，在設定了 `villagePathSidewalkBlock` 之後生效                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampBlock`     | 文字                 | `minecraft:oak_fence`  | 街邊燈柱所用的方塊，在路緣上堆疊 villagePathLampHeight 高。街道或小巷的每一端各立一根，另一條街道與之相接處立一根，其間每隔 7 到 12 格立一根，立在較低的一側，只有較低一側沒有空間時才立在另一側，盡頭路的邊緣則圍成一圈。橋上、隧道中以及距門兩格以內都不立。留空則不立燈柱                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampHeight`    | 整數，1 或更大       | `3`                    | 燈柱在燈頭之前有幾格高                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampTopBlock`  | 方塊                 | `minecraft:black_wool` | 柱頂的燈頭。留空則讓它光禿禿的                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampSideBlock` | 方塊                 | `minecraft:torch`      | 掛在燈頭兩側、朝外的光源。留空則不掛                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampStructure` | 文字                 | 空                     | 作為整根燈柱放置的結構檔案，取代堆疊那三種燈柱方塊，命名形如 `mypack:street_lamp`，從該資源包的 `structures` 資料夾讀取。它以燈位為中心，最低一層位於路緣上，它所放置的方塊被鎖定，不會被其他東西覆蓋。留空則堆疊方塊                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageWellStructure`     | 清單                 | 空                     | 作為每個廣場中心裝飾放置的結構檔案，每行一個帶權重的項目，寫作 name=weight，如 mypack:plaza_spire=3，每個廣場抽取一次。它以一個六格見方、清理並以 villagePathBlock 鋪平的區域為中心，其最低一層位於該地面上。留空、空份額，或結構無法載入時，會在那裡建造遊戲自己的水井。不是 name=weight 寫法的項目會被略過                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathDeadEnds`      | 清單                 | 空                     | 斷頭街道如何封口，每行一個項目，依每個盡頭分別抽取：sidewalk 用人行道方塊鋪滿盡頭那一排，barrier 沿它立起 villagePathBridgeBarrierBlock，高 villagePathBridgeBarrierHeight；其他任何項目都被略過。它們只封沒有長出盡頭路的盡頭，沒有設定方塊的樣式會退出抽取，小巷的盡頭只採用 barrier。留空則讓這類盡頭敞開                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathIntersects`    | 清單                 | 空                     | 畫在路口的設計，依註冊表鍵命名，取自資源包的 `<namespace>/pathintersects/`。一個項目讓每個路口都畫得一樣；多個項目則依權重為每個路口挑選                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

**路口設計。** `villagePathIntersects` 指定資源包附帶的檔案，每個檔案都是一幅小圖，描繪道路相交處要畫什麼，以單一字元組成的行來繪製，一個字元對應一個方塊。

`<namespace>/pathintersects/*.json`

檔案的路徑就是該設計的登錄鍵，`villagePathIntersects` 隨後用它來指定設計。

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| 鍵       | 值                     | 預設     | 作用                                                                                                                               |
| -------- | ---------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | 字串                   | 檔案名稱 | 設計的標籤，不影響它的繪製方式                                                                                                     |
| `weight` | 整數，1 及以上         | `1`      | 列出多個設計時，該設計在路口中所佔的份額                                                                                           |
| `legend` | 單一字元對應方塊的物件 | 無       | 行中除下列角色字元之外還可使用的字元。已經是角色字元的字元會被拒絕，並記入一行日誌                                                 |
| `mouth`  | 字串清單               | 無       | 畫在每個入口上的行，位於相交道路之外。第一行最靠近路口，其餘的向外延伸。字元沿道路橫向排列，若某行比道路寬度短則重複               |
| `corner` | 字串清單               | 無       | 畫在路口內部的行。第一行最靠近相交道路的邊緣，而在一行之中，第一個字元最靠近道路自身的邊緣，向內依序排列。圖案未涵蓋的格子保持不變 |

有五個字元是角色而不是方塊，因此它們會跟隨道路已有的裝飾：`r` 是路面，`l` 是邊線，`s` 是人行道，`.` 讓方塊完全保持原樣，`c` 為保留字元，畫成路面。資源包從未設定其方塊的角色會退回為路面，而任何其他字元都會在 `legend` 中尋找，同樣退回為路面。既沒有 `mouth` 也沒有 `corner` 的設計會被丟棄，並記入一行日誌。

路口採用哪個設計，由世界種子碼和路口自身的位置算出，因此同一個世界總是畫出相同的路口。設計只在三條或更多街道相交處繪製，即路口或水井廣場；兩條街道相交只會呈現為一個普通的彎角。

#### 村莊橋梁與碼頭

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| 設定                             | 類型           | 預設                                       | 作用                                                                                                                                                                                                                                                               |
| -------------------------------- | -------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathSupportBlock`        | 文字           | 空                                         | 地面為裸露岩石之處的路面本身，以及水上街道之下的橋墩和橋腳。留空則保留原版的礫石，沙漠城市用砂岩                                                                                                                                                                   |
| `villagePathBridgeBlock`         | 文字           | 空                                         | 街道或碼頭跨水所用的方塊。留空則用村莊木材的木板鋪面：莽原村莊用金合歡，針葉林村莊用雲杉，其他地方用橡木                                                                                                                                                           |
| `villagePathBridgeSidewalkBlock` | 方塊           | 空                                         | 道路跨水處人行道的橋面鋪裝。留空則讓一般的人行道方塊延伸過去                                                                                                                                                                                                       |
| `villagePathBridgeBarrierBlock`  | 方塊           | 空                                         | 沿橋面兩側邊緣堆疊的護欄。橋面落在地面上之處不設。留空則不建                                                                                                                                                                                                       |
| `villagePathBridgeBarrierHeight` | 整數，1 或更大 | `1`                                        | 這些護欄有幾格高                                                                                                                                                                                                                                                   |
| `villagePathBridgeDrop`          | 整數，0 或更大 | `0`                                        | 道路的坡面必須離地多高，其下的落差才會被架橋跨過，而不是被填實。`0` 讓道路貼著地面：它們只跨水，別的不跨。`3` 是鐵路棧橋所遵循的規則。這會改變坡面，而不只是裝飾                                                                                                   |
| `villagePathVergeBlock`          | 文字           | 空                                         | 城市必須造地之處，街道旁和地塊下的地面所填的方塊：地塊之間的溝槽，以及跨越缺口通向街道的填土，該處的街道若是橋，則改用 villagePathBridgeBlock 鋪面。留空則跟隨其所在的地面：沙子、陶土、礫石，或在本來會是泥土之處用頂部帶草的泥土                                 |
| `villagePathVergeWaterBlock`     | 方塊           | `minecraft:oak_planks`                     | 該填土位於水上時變成什麼，這樣延伸到湖上的路肩就不會是一根泥土柱。它也會裝飾留在水上的石質門階                                                                                                                                                                     |
| `villagePathBridgeFrameBlock`    | 方塊           | 空                                         | 長橋上方的框架：橋面每側一根立柱，頂上一根橫樑。每個框架都帶有一個向下通到橋面下地面的橋墩，其所在那一排不豎燈柱。留空則不建                                                                                                                                       |
| `villagePathBridgeFrameTopBlock` | 方塊           | 空                                         | 該框架頂上的橫樑。留空則使用 `villagePathBridgeFrameBlock`                                                                                                                                                                                                         |
| `villagePathBridgeFrameHeight`   | 整數，1 或更大 | `4`                                        | 框架在橋面上方留出多少格淨空，橫樑位於其上一格                                                                                                                                                                                                                     |
| `villagePathBridgeFrameRun`      | 整數，1 或更大 | `24`                                       | 橋長到足以容納多個框架時，框架間隔多少排。它們圍繞橋跨段的中點對稱分佈                                                                                                                                                                                             |
| `villagePathBridgeFrameLeast`    | 整數，1 或更大 | `24`                                       | 能得到框架的最短橋跨段。更短的橋保持樸素                                                                                                                                                                                                                           |
| `villagePathPiers`               | 清單           | 空                                         | 在水上斷頭的街道所用的碼頭樣式：架橋的尾段變成碼頭，而不是一座通向虛無的橋。樣式有 railed、pilings 和 boardwalk；多個項目則每個碼頭抽取一個。留空則讓這樣的尾段保持為普通橋                                                                                        |
| `villagePathPierCargo`           | 清單           | 空                                         | 擺在碼頭欄杆內側的貨物，寫作 block=weight 項目，block=weight,height 表示堆疊，或 empty=weight 表示留空的份額。方塊可以在方括號中帶上狀態，帶朝向的方塊會轉向碼頭的中間。不在 1 到 8 之間的高度按一格堆放。其餘每一排在每一側都對清單進行抽取。留空則讓碼頭光禿禿的 |
| `villagePathPierLoot`            | 文字           | `resourcedatapackloader:chests/pier_cargo` | 有物品欄的貨物方塊用來填充的戰利品表，在第一次被開啟時抽取。資源包可以在該名稱下提供自己的戰利品表來取代內建的那張。留空則讓它們保持為空                                                                                                                           |

#### 村莊隧道

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| 設定                          | 類型           | 預設 | 作用                                                                                                                                                                                                                 |
| ----------------------------- | -------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | 文字           | 空   | 街道穿山而過、而不是把山劈開之處，用來襯砌街道的方塊：隧道兩側的牆以及其上的頂。留空則不鑿隧道，讓街道爬上山去                                                                                                       |
| `villagePathTunnelDepth`      | 整數，1 或更大 | `10` | 路面之上要有多厚的土層，一段路才會被鑿穿而不是劈開。埋得這麼深、持續十二排或更多的隆起會被保持水平並鑿穿，其較淺的引道則被劈開；較短的土包仍像以前一樣被劈開。只有在 `villagePathTunnelBlock` 指定了方塊之後才起作用 |
| `villagePathTunnelLightBlock` | 方塊           | 空   | 沿隧道頂部中線嵌入的光源。留空則不設光                                                                                                                                                                               |
| `villagePathTunnelLightRun`   | 整數，1 或更大 | `8`  | 這些光源相隔多少格。以世界座標為錨，因此一段道路的光源會延續到下一段；短得搆不到其中某個位置的隧道，只在正中點亮一次                                                                                                 |

#### 村莊下水道

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| 設定                       | 類型           | 預設              | 作用                                                                                                                                                                                                                                                            |
| -------------------------- | -------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | 方塊名稱       | 空                | 村莊街道和小巷之下的下水道所用的襯砌方塊：它的地面、兩側的牆和頂。留空則不挖下水道                                                                                                                                                                              |
| `villageSewerDepth`        | 整數，4 或更大 | `8`               | 下水道地面位於街道自身路面之下多深。下水道跟隨它所在的街道，因此爬升的街道帶著爬升的下水道。需要 `villageSewerBlock`                                                                                                                                            |
| `villageSewerHeight`       | 整數，2 或更大 | `3`               | 步道上方有多少格淨空                                                                                                                                                                                                                                            |
| `villageSewerWidth`        | 整數，3 或更大 | `5`               | 下水道有多寬，橫向計算，包括兩側的牆。偶數會被向上取整，使水道保持居中                                                                                                                                                                                          |
| `villageSewerWaterBlock`   | 方塊名稱       | `minecraft:water` | 填滿中間水道的東西。留空則讓水道保持乾燥                                                                                                                                                                                                                        |
| `villageSewerWalkBlock`    | 方塊名稱       | 空                | 水道兩側步道的鋪面。留空則在襯砌方塊上行走                                                                                                                                                                                                                      |
| `villageSewerLightBlock`   | 方塊名稱       | 空                | 作為光源嵌入水道上方頂部的方塊。留空則不設光                                                                                                                                                                                                                    |
| `villageSewerLightRun`     | 整數，1 或更大 | `8`               | 這些光源相隔多少格。以世界座標為錨，因此一段道路的光源會延續到下一段                                                                                                                                                                                            |
| `villageSewerLadderBlock`  | 文字           | 空                | 檢修孔豎井用來攀爬的方塊，從街道沿豎井一路設置到下水道頂部。留空則讓豎井敞開                                                                                                                                                                                    |
| `villageSewerCoverBlock`   | 方塊名稱       | 空                | 蓋住檢修孔的方塊，與東西向街道的路面齊平設置，設在街道或小巷與之相接之處，以及該街道穿過下水道環路的廣場上。通常選用木頭地板門：鐵地板門接受紅石訊號而玩家無法徒手開啟，這會把下水道對他們關閉。留空則讓井口敞開                                                |
| `villageSewerMossBlock`    | 方塊名稱       | 空                | 在襯砌中這裡那裡混入的第二種方塊，例如在普通石頭中混入青苔石。留空則全程只用一種方塊襯砌下水道                                                                                                                                                                  |
| `villageSewerMossChance`   | 0 到 100       | `25`              | 襯砌方塊中有百分之幾會變成那第二種方塊。根據世界種子碼對每個方塊位置抽取，因此同一條下水道總會得到相同的結果                                                                                                                                                    |
| `villageSewerVineBlock`    | 方塊名稱       | 空                | 這裡那裡掛在下水道牆壁內側的方塊，例如藤蔓。它會附著在它所靠的那面牆上。留空則什麼也不掛                                                                                                                                                                        |
| `villageSewerVineChance`   | 0 到 100       | `20`              | 牆邊的格子中有百分之幾掛有它。根據世界種子碼對每個方塊位置抽取，因此同一條下水道總會掛出相同的樣子                                                                                                                                                              |
| `villageSewerWellEntrance` | 布林值         | `true`            | `true`：在水井周圍的廣場環下方建一圈下水道環路，每條街道的下水道都穿過它，並在東西向街道穿過環路的每一側，於廣場上各設一個檢修孔通向環路，這樣各條下水道便成為一個相連的系統，並在城鎮中心有一個入口。`false`：每條街道的下水道止於水井處，廣場上沒有下去的通道 |

**下水道。** 指定 `villageSewerBlock` 後，會在每條街道和小巷之下挖一條下水道，位於該街道自身路面之下 `villageSewerDepth` 格。它不是獨立的網路：它跟隨街道，街道通向哪裡它就通向哪裡，街道爬升它也爬升，十字路口下的兩條下水道相遇，因為它們上方的街道相遇；街道或小巷在另一條街道處終止時，它的下水道會繼續延伸到那條街道之下與之相接。盡頭路和架在橋上的路段沒有下水道。其剖面為襯砌的地面，中間一條填滿 `villageSewerWaterBlock` 的水道，兩側各一條以 `villageSewerWalkBlock` 鋪面的步道，`villageSewerHeight` 格的淨空和襯砌的頂，寬 `villageSewerWidth`（包括兩側的牆），並且 `villageSewerLightBlock` 每隔 `villageSewerLightRun` 格在水道上方的頂部嵌入一個光源。地鐵隧道從下水道的深度範圍穿過時，無論在街道之下還是它旁邊，下水道會在那裡整面封死，那裡的任何軌道則保持不動。`villageSewerWellEntrance` 為 `true` 時，街道的下水道止於水井周圍的環路，為 `false` 時則止於水井本身。下水道絕不會上升到干擾其上街道的程度，街道與世界底部之間沒有空間的路段會被略過，而不是被硬擠進去。

#### 村莊鐵路

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| 設定                             | 類型                 | 預設   | 作用                                                                                                                                                                                                                            |
| -------------------------------- | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 整數，0 或更大       | `0`    | 一座城市有多少條鐵路線穿過，在任何街道之前鋪設，讓城鎮圍繞它們成長，每條都貫穿整座城市的長度。villageCitySpacing 為 1 時每個街區都是一座城市，各自帶有自己的鐵路線。0 表示不鋪設                                                |
| `villageRailSpacing`             | 整數，1 或更大       | `48`   | 同一座城市中，一條鐵路線的路基與下一條之間至少要有多少格空地。1 讓它們相隔一格，資源包就是這樣建出平行線路的調車場的                                                                                                            |
| `villageRailDirection`           | 文字                 | `any`  | 線路的走向：`ew` 為東西向，`ns` 為南北向，`any` 為每座城市隨機抽取。`e`, `w`, `n` 和 `s` 的讀法相同                                                                                                                             |
| `villageRailWidth`               | 整數，3 或更大       | `3`    | 路基的最小寬度。`3` 在正中承載一條軌道，`5` 承載兩條；要求的軌道數超過其容量的路基，會加寬以容納它們                                                                                                                            |
| `villageRailBlock`               | 方塊                 | 空     | 軌道。留空則鋪設原版鐵軌，礦車可在其上行駛；任何其他方塊都會原樣鋪設                                                                                                                                                            |
| `villageRailTrackSeat`           | `auto`、`on` 或 `in` | `auto` | 軌道的位置。`auto` 把鐵軌方塊放在路基上，而把任何其他方塊與路基表面齊平地嵌入；`on` 一律鋪在路基上；`in` 一律嵌入路基。資源包若要用鐵塊或半磚做出鐵軌的樣子，而不是礦車鐵軌，就把軌道嵌入路基，這樣平交道會與路面齊平地穿過路面 |
| `villageRailBedBlock`            | 方塊                 | 空     | 軌道底下的路基。留空則鋪礫石                                                                                                                                                                                                    |
| `villageRailTieBlock`            | 文字                 | 空     | 每隔 villageRailTieRun 排橫鋪在路基上的枕木。留空則鋪橡木材                                                                                                                                                                     |
| `villageRailTieRun`              | 整數，1 或更大       | `2`    | 枕木相隔多少排                                                                                                                                                                                                                  |
| `villageRailTracks`              | 整數，0 或更大       | `0`    | 同一個路基承載多少條軌道，並排且相距 `villageRailTrackGap`。**路基會加寬以容納它們全部**，因此三條軌道共用一個路基，而不是變成三條線路。`0` 在不足五格寬的路基上鋪一條軌道，在更寬的路基上鋪兩條                                |
| `villageRailTrackGap`            | 整數，2 或更大       | `2`    | 一個路基上的軌道相隔多少格，中心到中心。`2` 是允許的最小值，在它們之間留一格路基，這能防止它們像相鄰鐵軌那樣彼此彎向對方                                                                                                        |
| `villageRailShoulderBlock`       | 方塊                 | 空     | 裝飾路基最外側的幾欄，是軌道旁的維護小路，相當於鐵路版的道路人行道。留空則不鋪                                                                                                                                                  |
| `villageRailShoulderWidth`       | 整數，0 或更大       | `1`    | 該路肩每側有多少列寬，加在 `villageRailWidth` 之外。需要 `villageRailShoulderBlock`                                                                                                                                             |
| `villageRailPowerBlock`          | 方塊                 | 空     | 每隔 `villageRailPowerRun` 列嵌入線路的動力軌道。留空則使用原版動力鐵軌；不是鐵軌的方塊則直接鋪在那裡                                                                                                                           |
| `villageRailPowerBase`           | 方塊                 | 空     | 動力軌道底下用來供能的方塊。留空則使用紅石方塊                                                                                                                                                                                  |
| `villageRailPowerRun`            | 整數，0 或更大       | `0`    | 每隔這麼多排，在原版鐵軌線路中嵌入一根位於紅石方塊之上的動力鐵軌，讓礦車保持滾動。`0` 表示不供能，除原版鐵軌之外的任何軌道都會忽略它                                                                                            |
| `villageRailClimb`               | 整數，1 或更大       | `8`    | 線路每爬升或下降一格，要保持水平行進多少排。`1` 讓它的坡度和道路一樣陡                                                                                                                                                          |
| `villageRailTail`                | 整數，0 或更大       | `48`   | 鐵路線越過城市最後一個街區，向兩端繼續延伸多遠                                                                                                                                                                                  |
| `villageRailSupportBlock`        | 文字                 | 空     | 線路跨越水面或落差處，棧橋下的立柱方塊。留空則使用橡木原木                                                                                                                                                                      |
| `villageRailDeckBlock`           | 文字                 | 空     | 棧橋承載路基的橋面。留空則使用橡木材                                                                                                                                                                                            |
| `villageRailBarrierBlock`        | 方塊                 | 空     | 沿棧橋橋面兩側邊緣的護欄。留空則不立                                                                                                                                                                                            |
| `villageRailBridgeFrameBlock`    | 方塊                 | 空     | 長棧橋上方的框架：橋面兩側各立一根柱子，頂部橫一根梁。每個帶框架的列，其支撐柱也一路通到路基。留空則不建                                                                                                                        |
| `villageRailBridgeFrameTopBlock` | 方塊                 | 空     | 該框架頂部的橫梁。留空則使用 `villageRailBridgeFrameBlock`                                                                                                                                                                      |
| `villageRailBridgeFrameHeight`   | 整數，2 或更大       | `4`    | 框架在橋面上方留出多少格淨空，橫樑位於其上一格                                                                                                                                                                                  |
| `villageRailBridgeFrameRun`      | 整數，2 或更大       | `24`   | 棧橋長到足以容納多個框架時，框架間隔多少排                                                                                                                                                                                      |
| `villageRailBridgeFrameLeast`    | 整數，2 或更大       | `24`   | 能得到框架的最短棧橋。更短的棧橋保持樸素                                                                                                                                                                                        |
| `villageRailTunnelBlock`         | 文字                 | 空     | 鐵路線穿山而過、而不是爬上山去之處，用來襯砌線路的方塊。留空則不鑿隧道                                                                                                                                                          |
| `villageRailTunnelDepth`         | 整數，1 或更大       | `6`    | 路基之上要有多厚的土層，一段路才會被鑿穿而不是劈開。需要 `villageRailTunnelBlock`                                                                                                                                               |
| `villageRailTunnelLightBlock`    | 方塊                 | 空     | 沿鐵路隧道頂板中心線嵌入的光源。留空則不設燈                                                                                                                                                                                    |
| `villageRailTunnelLightRun`      | 整數，1 或更大       | `8`    | 這些隧道光源相隔多少格，以世界座標為錨，使各段保持一致                                                                                                                                                                          |

**線路的走向。** 線路相互平行，沿 `villageRailDirection` 指定的軸，從城市的第一口水井開始依序向外分佈，先一側再另一側，每條的路基與下一條之間至少保留 `villageRailSpacing` 格的地面。鐵路起點避開廣場及其周圍的地塊，凡是會順著街道鋪設之處就滑向一旁；地鐵則從水井所在的那一排起步，滑向 `villageSubwaySpacing` 之內最近的街道，因此它從道路之下穿行。線路在地塊之前鋪設，因此沒有地塊立在露天軌道上，它貫穿整座城市，並在兩端越過最後一個街區再延伸 `villageRailTail`，在距離擋路的其他任何城市還有七格處停下。它所經過的每個街區都鋪設自己的那一段，無論城市是否在那裡成長。

**坡度。** 鐵路不像街道那樣爬坡。它的路基跟隨被長距離抹平的地面，且每隔至少 `villageRailClimb` 排才變化一格高度；地鐵跟隨其下方 `villageSubwayDepth` 處的地面，若某條線路沿線任何地方都無法保持這個深度，在其襯砌所需的、位於世界底部之上的六格空間之內，則根本不鋪設。地面落差超過三格或被水覆蓋之處，線路走在棧橋上：一個以 `villageRailDeckBlock` 鋪成的橋面，軌道在其上或嵌入其中，沒有枕木或路肩，橋面兩側邊緣之下每四排立 `villageRailSupportBlock` 立柱，每根立柱向下抵達堅實地面，最多 24 格。地面抬升之處，線路被劈開，或者一旦路基之上的土層連續十二排或更多達到 `villageRailTunnelDepth` 深，就用 `villageRailTunnelBlock` 鑿穿；只要仍有一格土層作頂，鑿穿就繼續進行。水在三格之內的露天劈開路段，會用隧道襯砌砌牆，一直砌到水面，路基旁邊的地面則在塌落處被墊起。整條線路沿線在路基之上保持四格淨空。棧橋從頭到尾處於同一高度，其兩側的路基以坡道與該高度相接；在保持棧橋水平與爬升速率相衝突之處，以水平為準，其旁邊的坡道可能比 `villageRailClimb` 所說的更早一級一級變化。長度達到 `villageRailBridgeFrameLeast` 排或更多的棧橋，一旦 `villageRailBridgeFrameBlock` 指定了方塊，就帶有頂部框架，相隔 `villageRailBridgeFrameRun` 排，圍繞棧橋中點對稱分佈，每個帶有框架的那一排也帶有其支撐立柱。街道與線路交叉的那一排不設框架。

**交叉口。** 街道筆直穿過線路。在交叉口，線路在街道上以及兩側各多一排的範圍內保持水平，街道向線路看齊地調整坡度，絕不會反過來，並以其自身的坡度升降到那個高度。路面保持原貌，軌道則高出一格橫穿過去，或者在 `villageRailTrackSeat` 把軌道設在路基裡時與路面齊平，這樣礦車可以穿過街道，村民可以穿過軌道。在高出六格或更多的街道之下鑿穿的線路根本不交叉：街道保持它自己的坡度，從隧道上方經過。該高度是依據街道的地面讀取的，這個地面被抹平成每排最多爬升一格，先於任何交叉口、水井或鐵路對它的約束。

**門階。** 地面塌落處，每個地塊的每扇門前的台階會被用土墊起，而留在水上的石質台階則用 `villagePathVergeWaterBlock` 裝飾。

**軌道。** `villageRailBlock` 為空時，軌道是順著線路方向轉好的原版鐵軌，`villageRailPowerRun` 每隔若干排在一個紅石方塊之上設置一根已通電的動力鐵軌，讓礦車能一路行駛完整條線路；嵌入路基的軌道不帶動力鐵軌。想要鐵磚塊、鐵柵欄或其他任何東西的資源包，直接指定它們即可：帶軸的方塊，例如原木，會順著線路方向轉向，其他方塊則依原樣鋪設。每個鐵路、地鐵、車站和下水道方塊都可以在方括號中攜帶其狀態，上面的「混合方塊」列出了依方塊逐個抽取加權混合的那些設定。

#### 村莊地鐵

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| 設定                            | 類型           | 預設   | 作用                                                                                                                                                                                                                     |
| ------------------------------- | -------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayLines`            | 整數，0 或更大 | `0`    | 一座城市挖多少條地下鐵路線。0 表示不挖，也不抽取任何東西，因此城市的佈局與沒有它們時完全一樣                                                                                                                             |
| `villageSubwayDepth`            | 整數，6 或更大 | `24`   | 路基位於地表之下多深。線路依據其上方的地面確定坡度，因此它在該深度跟隨地勢起伏，而不是水平延伸                                                                                                                           |
| `villageSubwaySpacing`          | 整數，1 或更大 | `64`   | 一座城市的地鐵線路彼此保持多遠                                                                                                                                                                                           |
| `villageSubwayDirection`        | 文字           | `any`  | 地鐵線路的走向：ew 為東西向，ns 為南北向，any 為每座城市隨機抽取                                                                                                                                                         |
| `villageSubwayWidth`            | 整數，3 或更大 | `3`    | 路基有多寬，不含路肩                                                                                                                                                                                                     |
| `villageSubwayBlock`            | 方塊           | 空     | 軌道方塊。留空則鋪原版鐵軌                                                                                                                                                                                               |
| `villageSubwayTrackSeat`        | 字串           | `auto` | 軌道是放在路基上、嵌入路基中，還是用 `auto` 由方塊自己決定                                                                                                                                                               |
| `villageSubwayBedBlock`         | 方塊           | 空     | 路基所用的方塊。留空則使用礫石                                                                                                                                                                                           |
| `villageSubwayTieBlock`         | 方塊           | 空     | 橫鋪在路基上作為枕木的方塊。留空則使用木板                                                                                                                                                                               |
| `villageSubwayTieRun`           | 整數，1 或更大 | `2`    | 枕木相隔多少格                                                                                                                                                                                                           |
| `villageSubwayTracks`           | 整數，0 或更大 | `0`    | 路基承載多少條平行軌道。0 表示在寬度允許的範圍內盡可能多                                                                                                                                                                 |
| `villageSubwayTrackGap`         | 整數，2 或更大 | `2`    | 平行軌道相距多遠                                                                                                                                                                                                         |
| `villageSubwayShoulderBlock`    | 方塊           | 空     | 路基兩側的方塊。留空則沒有路肩                                                                                                                                                                                           |
| `villageSubwayShoulderWidth`    | 整數，0 或更大 | `1`    | 該路肩有多寬                                                                                                                                                                                                             |
| `villageSubwayPowerBlock`       | 方塊           | 空     | 動力鐵軌方塊。留空則使用原版動力鐵軌                                                                                                                                                                                     |
| `villageSubwayPowerBase`        | 方塊           | 空     | 放在動力鐵軌下用來驅動它的方塊。留空則使用紅石方塊                                                                                                                                                                       |
| `villageSubwayPowerRun`         | 整數，0 或更大 | `0`    | 動力鐵軌相隔多少格。0 表示不鋪                                                                                                                                                                                           |
| `villageSubwayTunnelBlock`      | 文字           | 空     | 襯砌隧道的方塊：兩側的牆和其上的頂。留空則挖出隧道及其車站而不襯砌                                                                                                                                                       |
| `villageSubwayTunnelLightBlock` | 方塊           | 空     | 作為光源嵌入隧道頂部的方塊。留空則不設光                                                                                                                                                                                 |
| `villageSubwayTunnelLightRun`   | 整數，1 或更大 | `8`    | 這些光源相隔多少格，以世界座標為錨，使各段保持一致                                                                                                                                                                       |
| `villageSubwayClimb`            | 整數，1 或更大 | `8`    | 線路行進多少格後才可以升降一格                                                                                                                                                                                           |
| `villageSubwayTail`             | 整數，0 或更大 | `48`   | 線路越過城市自身的部件後再延伸多遠才停止                                                                                                                                                                                 |
| `villageSubwaySurfaces`         | 整數，0 到 100 | `25`   | 一條地鐵線路在某一端爬升到地表，並從那裡作為普通鐵路繼續延伸的百分之幾機率，身後是隧道，前方是露天軌道。爬升每升一格需要 villageSubwayClimb 排，所以深處的線路要花很長一段才能升上來。0 讓每條地鐵在整個長度上都埋在地下 |

**爬出地面。** `villageSubwaySurfaces` 是一條線路不從頭到尾保持埋於地下，而是在某一端爬升到地表並從那裡作為普通鐵路繼續延伸的百分之幾機率：身後是隧道，前方是露天軌道。爬升遵循 `villageSubwayClimb`，每隔那麼多排升一格，因此深 `villageSubwayDepth` 的線路僅坡道就要花 depth 乘以 climb 排，且在它之外還需要相當長的一段，才配得上這個名稱；沒有空間容納兩者的線路則只是留在地下。爬升的起點不會比線路所穿行街道的遠端更近，因此它是從城市街道的另一頭冒出來，而不是從街道中間穿出，在升起的那一段上的地塊會為它讓路。車站在爬升確定之後才被佔用，並避開坡道。`villageSubwayTunnelBlock` 為空時，隧道及其車站和樓梯都不襯砌地開挖。

#### 地鐵站

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| 設定                         | 類型           | 預設                   | 作用                                                                                                                                                                                                                                                                                                 |
| ---------------------------- | -------------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | 整數，0 或更大 | `0`                    | 車站站廳的長度（以方塊計），以路線最靠近水井的那一排為中心。0 表示完全不建車站                                                                                                                                                                                                                       |
| `villageSubwayStationRun`    | 整數，0 或更大 | `0`                    | 沿路線，除了離城市第一口水井最近的那一座之外，其餘車站彼此相隔多少方塊。0 表示只在水井處建那一座                                                                                                                                                                                                     |
| `villageSubwayPlatformWidth` | 整數，0 或更大 | `3`                    | 站廳在路基兩側各向外拓寬多遠，用來做出月台                                                                                                                                                                                                                                                           |
| `villageSubwayPlatformBlock` | 方塊           | 空                     | 月台地面所鋪的方塊。留空則以隧道襯砌鋪地                                                                                                                                                                                                                                                             |
| `villageSubwayRailingBlock`  | 方塊           | `minecraft:iron_bars`  | 圍在車站樓梯口、通往街道處的欄杆方塊，免得有人走進水井。留空則樓梯口不設欄杆                                                                                                                                                                                                                         |
| `villageSubwayBenchBlock`    | 方塊           | `minecraft:oak_stairs` | 設在車站月台上及樓梯口旁的長椅座面。樓梯方塊會轉為背向路線，看起來就像長椅；任何方塊皆可。留空則不設長椅                                                                                                                                                                                             |
| `villageSubwayBenchEndBlock` | 方塊           | `minecraft:oak_log`    | 車站長椅兩端的扶手。留空則座面兩端都光禿禿的                                                                                                                                                                                                                                                         |
| `villageSubwayBenchLength`   | 整數，0 到 32  | `5`                    | 車站長椅的長度，含扶手。`0` 表示不設長椅                                                                                                                                                                                                                                                             |
| `villageSubwayStation`       | 文字           | 空                     | 取自資源包 structures 資料夾、用作車站的結構：它的豎井、樓梯，以及從街道進入的通道。在世界中手工建造一個，用結構方塊儲存，再把檔案複製到資源包中：其實心格會被鋪設，空氣格會被挖空，所以形狀就是建築本身，而不是對它的描述。留空則完全不建車站，無法載入的名稱會在日誌中記錄一則錯誤，且不建任何車站 |
| `villageSubwayStationFoot`   | 整數，0 到 64  | `4`                    | 車站建築底部有多少層只鋪設一次，位於重複的部分之前。地板和通往月台的門洞就在這裡                                                                                                                                                                                                                     |
| `villageSubwayStationRepeat` | 整數，0 到 64  | `12`                   | 車站建築有多少層會重複，使同一座建築能適用於任何深度：豎井以這一段的整份複本向上增長，走廊則吸收剩下的部分。它必須恰好是樓梯轉一整圈的高度，否則各段樓梯無法銜接。`0` 表示建築絕不增長                                                                                                               |

**車站。** 只有當 `villageSubwayStation` 指定了一個能載入的建築時，地鐵路線才會有車站：留空時沒有站廳、沒有樓梯，也沒有入口，而無法載入的名稱會在日誌中記錄一則錯誤，且不建任何車站。指定建築之後，只要設定了 `villageSubwayStationLength` 和 `villageSubwayPlatformWidth`，路線就會在城市第一口水井所在的那一排設一座車站，並沿路線每隔 `villageSubwayStationRun` 個方塊再設一座。每座車站最多向兩側各滑動 48 個方塊，為其建築尋找位置：緊鄰一條在該位置的整個長度上都與路線並行的街道，避開所有街道、水井和廣場，且與已佔用的車站至少相距車站長度再加七個方塊；站在該位置上的地塊會讓出空間，找不到這種位置的車站會被捨去。不設車站的路線不開站廳，因此絕不會有一個沒有入口的站廳。站廳沿其長度保持水平：路基向兩側各拓寬 `villageSubwayPlatformWidth`，以 `villageSubwayPlatformBlock` 鋪地，以隧道襯砌砌牆並加頂，由隧道自己的 `villageSubwayTunnelLightBlock` 和 `villageSubwayTunnelLightRun` 照明，並在兩端將隧道橫向封死。從月台起有一條走廊通往車站建築，建築爬升到道路旁的街道，絕不在其下方；建築升到八個方塊內最近街道的坡度，也就是該街道在地面上保持的坡度，而不是架在其上的任何橋面或坡道，在沒有街道之處則升到地面的高度；當城市建造時該高度比月台高出不到三個方塊、建築即使增長也無法完成爬升，或通往月台的走廊會延伸超過 32 個方塊時，該車站會被捨去，日誌會說明原因。那條街道與建築之間的地面會調整到同一高度，低陷處填平，頭頂清空，這樣人就能從道路走進車站。一張以 `villageSubwayBenchEndBlock` 為扶手、長 `villageSubwayBenchLength` 的 `villageSubwayBenchBlock` 長椅立在月台上。

**手工建造車站。** `villageSubwayStation` 指定一個用作車站的結構檔案，資源包就是這樣提供某人親手建造的形狀，而不是在設定中描述出來的形狀。在世界中建好它，用結構方塊儲存（大小要涵蓋整座車站，包括其中的空氣，並勾選「包含實體」），把檔案從世界的 `generated/<namespace>/structures/` 資料夾複製到資源包的 `<namespace>/structures/` 資料夾，並隨資源包放置。車站敞開之處請使用空氣，不要用結構空位：其方塊按所建的樣子鋪設，海綿格變成隧道襯砌，空氣格被挖空，站在其中的任何東西，如礦車或盔甲座，也會隨之而來。它從車站所佔位置的角落安置。同一座建築能適用於任何深度，是因為它的中間部分會重複：底部先鋪一次 `villageSubwayStationFoot` 層，帶有地板和通往月台的門洞，然後接下來 `villageSubwayStationRepeat` 層的整份複本向上堆疊，直到建築抵達街道。那一段必須恰好是樓梯轉一整圈的高度，否則兩份複本相接之處，各段樓梯無法銜接。一條兩格高的走廊從門洞通往月台，在落差太長、無法直行之處沿站廳折返；建築頭頂的地面向上清空八格，街道層的開口周圍圍一圈 `villageSubwayRailingBlock` 欄杆，旁邊立一張長椅。無法載入的建築會讓任何地方都不建車站，並在日誌中記錄一則錯誤；其建築無法升到街道的車站，在城市規劃時被捨去，沒有站廳，並記錄原因。建築自帶通往街道的出口。

#### 鐵路連結

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| 設定                           | 類型           | 預設    | 作用                                                                                                                                                                        |
| ------------------------------ | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false     | `false` | `true`：連接相鄰的城市，這些城市的第一條路線隔著一道接縫彼此相對。需要 `villageRailLines`，或在沒有地面路線的資源包中需要 `villageSubwayLines`。`false`：不在接縫處建立連接 |
| `villageRailLinkLeast`         | 整數，0 或更大 | `128`   | 鋪設的最短連結，支線加幹線再加支線，以方塊計                                                                                                                                |
| `villageRailLinkMost`          | 整數，0 或更大 | `1024`  | 鋪設的最長連結，支線加幹線再加支線，以方塊計                                                                                                                                |
| `villageRailLinkBridgeMost`    | 整數，0 或更大 | `96`    | 一條連結可能需要的最長橋梁。需要跨越更寬的水面或更深落差的連結不會被鋪設                                                                                                    |
| `villageRailLinkTunnelMost`    | 整數，0 或更大 | `192`   | 在 `villageRailTunnelBlock` 開鑿隧道之處，一條連結可能需要的最長隧道。需要鑿得更長的連結不會被鋪設                                                                          |
| `villageRailLinkStation`       | 文字           | `both`  | 每條支線在接入幹線之前的車站：`both` 在路線兩側各鋪一個月台，`one` 在駛向幹線的列車左側鋪單一月台，`none` 則不建                                                            |
| `villageRailLinkStationLength` | 整數，0 或更大 | `16`    | 車站月台有多少排長。`0` 表示不建車站                                                                                                                                        |
| `villageRailLinkPlatformWidth` | 整數，0 或更大 | `3`     | 每個月台有多少方塊寬                                                                                                                                                        |
| `villageRailLinkPlatformBlock` | 方塊           | 空      | 月台所用的建材方塊。留空則使用石磚                                                                                                                                          |

**什麼是連結。** 鐵路連結把相鄰的城市連成一個網路。城市依城市網格（`villageCitySpacing`）每格一座地建立，連結沿著兩個格子之間的接縫延伸：每座城市的第一條路線越過其尾段，作為支線筆直伸向接縫，並與沿接縫垂直鋪設的幹線相接。幹線從一條支線延伸到另一條，絕不越過任何一條。它需要 `villageRailLines`，或在沒有地面路線的資源包中需要 `villageSubwayLines`，並且預設為 `false`。

**哪些城市會連結。** 兩座城市只有在位於相鄰的格子中、其第一條路線沿跨越兩者之間接縫的軸線延伸，且整條連結沿軌道從水井到水井量得的長度介於 `villageRailLinkLeast` 和 `villageRailLinkMost` 個方塊之間時才會連結。判定的每個環節都由種子碼和兩座城市的選址算出，因此無論先生成哪座城市或哪個區塊，結果都相同。無法完整建成的連結根本不會鋪設，絕不會只建一半：包括需要比設定所允許的更長的橋或隧道、越過世界邊界、撞上林地府邸、讓兩座城市靠得比 `structureSeparation` 所允許的更近，或使接合處離格子的角落太近的那些。幹線只會朝著真正建立起來的城市鋪設：當 `structureMost` 之類的上限擋住了鄰居，或它長得太小而保不住時，幹線的兩半和越過該城市自身尾段的支線都不會建造。固定位置的城市以同樣方式連結，每格一座；含有兩個固定點的格子則兩邊都不連。其他城市在成長時會避開連結的支線和幹線，就像它們彼此避開一樣。

**坡度。** 支線和幹線都是鐵路路線，其坡度、架橋、開鑿隧道和交叉的處理與城市路線完全相同，使用的是 `villageRailClimb` 以及上面的棧橋和隧道設定。支線與幹線相接之處，兩者都保持水平，旁邊的車站也是如此。

**交匯處。** 支線只與幹線靠近的那條軌道相接。該軌道在支線中線與之相遇處斷開，支線的左軌道向左彎入，右軌道向右彎入，而遠側的軌道筆直穿過。以兩條軌道、幹線在上方、支線從下方而來為例：

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` 是路基，`o` 是軌道。兩條支線會在幾個方塊之內先後抵達之處，第二座城市的第一條路線會移過去與第一條對齊，兩者改在一個十字路口相會：每條支線只匯入它自己的近側軌道，與上述完全相同，幹線的兩條軌道都在支線中心被截斷，且沒有任何鐵軌穿越另一條：

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

單軌幹線沒有第二條軌道可以給另一條支線，因此支線會在單軌上迎頭相遇的連結不會鋪設。在單軌的情況下，支線的軌道向左彎入幹線軌道，而彎道之外的幹線軌道則止於其上。這些彎道的形狀是固定設定的，因此原版鐵軌只在繪製的交匯處轉彎，別處不會。

**車站。** 支線在交匯處之前的最後幾列是車站：由 `villageRailLinkPlatformBlock` 製成、與鐵軌齊平的月台，外側邊緣圍以 `villageSubwayRailingBlock` 欄杆，每個月台的中段設一張 `villageSubwayBenchBlock` 長椅。

**地鐵。** 在只有地鐵路線的資源包中，連結承載的是城市的第一條地鐵路線。路線從地下爬向幹線，坡道長 `villageSubwayDepth` 乘以 `villageSubwayClimb` 排，在地表抵達車站和交匯處；這種城市只在一側連結，也就是連結較短的那一側，幹線是依據 `villageRail` 設定建成的地面鐵路。支線沒有空間容納那段坡道及其車站之處，幹線改為下到地鐵：整條連結，支線和幹線，都留在 `villageSubwayDepth` 的地下，依據 `villageSubway` 設定建成，並在同樣的交匯處相會，不設車站。

#### 村莊裝飾

*村莊與城市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 設定                  | 類型          | 預設 | 作用                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | 清單          | 空   | 散布在城市街道旁的裝飾，寫成 name=weight 配對，名稱指向資源包提供的世界生成，如 mypack:street_flowers=2。名稱 empty 表示留空位置所佔的比例，不是 name=weight 寫法的項目會被忽略。街道每側路肩上每隔 villageDecorSpacing 個方塊（預設三個）就對清單抽取一次，落在該處的地面上，無論它多高，但不會出現在隧道中、地塊下、廣場上，或距門兩個方塊以內。留空則什麼也不散布 |
| `villageDecorSpacing` | 整數，1 到 16 | `3`  | 沿街道每一側的裝飾位置之間的間隔，以方塊計。限制在 1 到 16 之間。比間隔更寬的範本可能會擠到相鄰的範本                                                                                                                                                                                                                                                                |

### 結構

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures` 決定這個分組。原版結構的停用、間距、間隔、出生點距離、生態域、生成物、固定位置與地形適應。

| 設定                            | 類型                                               | 預設                                                 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------- | -------------------------------------------------- | ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureSpacing`              | 清單                                               | 空                                                   | 原版結構的排定間距（以區塊計），寫成 structure=chunks 項目：可用 1.12.2 的名稱 temples、monuments、mansions、mineshafts、strongholds、netherbridges、endcities 和 villages，或任何結構集 id，例如 pillager_outposts。對 mineshafts 而言，該數字表示每這麼多個區塊出現一個；對 strongholds 則是環的間距。地獄要塞沿用自己的網格，netherbridges 間距對它無效                                                                                                                                                                                                         |
| `structureSeparation`           | 清單                                               | 空                                                   | 同種結構的兩個實例之間允許的最小距離（以區塊計），寫成 structure=chunks 項目；對 strongholds 則是環的分布範圍。Temples、mineshafts 和 netherbridges 沿用自己的間隔，此項對它們無效。對 monuments 而言，若間隔大到等於間距，會被降為間距減一，日誌中會註明                                                                                                                                                                                                                                                                                                          |
| `structureMost`                 | 清單                                               | 空                                                   | 一個維度最多可容納的村莊數量，寫成 villages=count（例如 villages=100）；其他結構不設上限：一旦已建立這麼多個，就不會再有區塊建立新的，以 structureAt 固定的區塊除外。0 或沒有該項目表示不設上限                                                                                                                                                                                                                                                                                                                                                                    |
| `structureSpawners`             | 清單，內容為 `structure=entity`                    | 空                                                   | 原版結構內的生怪磚會生成什麼，以逗號分隔則每個生怪磚隨機挑一個。會放置生怪磚的有四種：dungeons、mineshafts、地獄要塞和 strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureMinDistanceFromSpawn` | 清單                                               | 空                                                   | 結構的起點距世界出生點至少多遠，以方塊計，寫成 structure=blocks 項目。從世界出生點量起；新世界仍在選擇出生點時，若資源包設定了 worldSpawn 則從它量起，否則從世界原點量起                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureBiomes`               | 清單                                               | 空                                                   | 結構可以在哪裡生成，寫成 structure=biome,biome 項目，可填生態域 id、遊戲中顯示的名稱（如 Birch Forest）、不帶命名空間的原版名稱（如 desert），或生態域類型（如 SANDY）                                                                                                                                                                                                                                                                                                                                                                                             |
| `structureBiomesAreBlacklist`   | 清單，內容為 `structure=true` 或 `structure=false` | 空                                                   | 每個結構的生態域清單的方向                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `structureSpawns`               | 清單                                               | 空                                                   | 無論生態域如何規定，結構都會生成的生物，寫成 structure=namespace:entity:weight:least:most 項目，以逗號分隔。該清單會整個取代結構自帶的生物清單，不論其中每種生物屬於哪一類；= 之後為空清單則什麼都不生成                                                                                                                                                                                                                                                                                                                                                           |
| `structureAt`                   | 清單，內容為 `structure=x,z`                       | 空                                                   | 將結構固定在精確的位置。參見[位於精確位置的結構](07-generating-the-world.md#位於精確位置的結構)                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureAdaptation`           | 清單                                               | mansions 為 `beard_thin`；其他結構保持其原版適應方式 | 地形如何適應結構，寫成 structure=mode 項目，模式有 none、bury、beard_thin、beard_box 和 encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `terrainAdaptation`             | 布林值                                             | `false`                                              | `true`：鋪設 RDPL 自己的城市街道，使其嵌入地形，而不是在每處凹陷上方架在支柱上，並同時讀取 villagePath 和 villageRail 選項。這會改變地形，因此設為 `true` 時建立的世界與設為 `false` 時不同。城市依 villageCitySpacing 的設定排定，設為 0 則沒有城市。`false`：RDPL 不鋪設自己的城市街道                                                                                                                                                                                                                                                                           |
| `villagePieces`                 | 清單                                               | 空                                                   | 在此指定的村莊地塊，每行一個，可寫 villages 檔案的完整 id（如 mypack:smithy）、其簡短名稱，或範本地塊所建造的結構名稱。當 `villagePiecesAreBlacklist` 為 `true` 時，此處列出的結構在遊戲載入它的任何地方也會被留空，包括遊戲自帶的村莊房屋，例如 minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                              |
| `villagePiecesAreBlacklist`     | 布林值                                             | `true`                                               | `true`：villagePieces 中的地塊被禁止建造。`false`：只建造這些地塊                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageBlocks`                 | 清單                                               | 空                                                   | 建造村莊地塊所用的方塊，寫成 original=replacement 配對，如 minecraft:cobblestone=mypack:ruby_brick。兩側都可以帶方括號中的狀態，此時原方塊必須與之完全相符。一組配對還可以加上百分比機率，如 minecraft:cobblestone=minecraft:mossy_cobblestone,20，機率依該方塊放置處的世界種子碼計算；at=block 表示僅在該方塊所在處生效，under=block 表示僅在其上方生效。沒有機率或條件的配對最先套用，因此帶條件的配對可以對它們的結果做風化處理。它作用於農場與城市所建造的遊戲自帶村莊房屋；街道、水井、燈以及你的範本地塊中的結構永遠不受影響。留空則每個方塊保持放置時的樣子 |

### 生成

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning` 決定這個分組。生物生成上限、敵對生物的生成速率與光照上限。

| 設定                          | 類型                        | 預設   | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------------------- | --------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | 數字，0.0 到 4.0            | `1.0`  | 白天地表敵對生物生成的倍率，`1.0` 即原版，因此可以關閉白天地表的生成而不影響洞穴                                                                                                                                                                                                                                                                                                                                                                                                        |
| `surfaceNightMonsterRate`     | 數字，0.0 到 4.0            | `1.0`  | 同上，針對夜晚的地表                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `undergroundDayMonsterRate`   | 數字，0.0 到 4.0            | `1.0`  | 同上，針對白天的地下                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `undergroundNightMonsterRate` | 數字，0.0 到 4.0            | `1.0`  | 同上，針對夜晚的地下                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `monsterCap`                  | 整數，-1 到 1000            | `-1`   | 同時可載入的敵對生物數量。原版為 70，`-1` 表示不更動                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `creatureCap`                 | 整數，-1 到 1000            | `-1`   | 同上，針對被動動物。原版為 10                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `ambientCap`                  | 整數，-1 到 1000            | `-1`   | 同上，針對蝙蝠之類。原版為 15                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `waterCreatureCap`            | 整數，-1 到 1000            | `-1`   | 同上，針對魷魚。原版為 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `monsterSpawnLight`           | 整數，-1 到 15              | `-1`   | 在原版檢查之外，敵對生物仍可生成的最高方塊光照。-1 表示只保留原版規則。生怪磚不受影響                                                                                                                                                                                                                                                                                                                                                                                                   |
| `skyAnimals`                  | 布林值                      | `true` | `true`：怪物以外的生物會在原版地形上方的天空陸地上自然生成，尤其是空島。`false` 讓動物、蝙蝠以及其他所有非怪物的生物留在下方地面。生怪磚不受影響                                                                                                                                                                                                                                                                                                                                        |
| `threatItems`                 | 清單                        | 空     | 會提高玩家威脅等級的物品，寫成 item=level,count 項目，結尾可選擇加上 ,each 或 ,batch，例如 minecraft:diamond_sword=5,1 或 minecraft:diamond=1,16,batch。預設的 each 對持有的每一個都加上該等級，最多計入 count 個；batch 則每持有 count 個加一次該等級。超過物品堆疊上限的 count 會被截為堆疊上限。每個持有物品的已載入實體都是攜帶者：玩家的主物品欄、盔甲和副手，掉落的物品堆，任何帶有物品欄的實體（如載箱騾或儲物箱礦車），以及其他生物手持的物品和穿戴的盔甲。留空則關閉威脅等級。 |
| `threatLevels`                | 清單                        | 空     | 進入各個等級帶所需的分數，遞增排列，因此 `10, 25, 50` 構成三個等級帶。留空則關閉威脅等級                                                                                                                                                                                                                                                                                                                                                                                                |
| `threatMost`                  | 整數，-1 到 100000          | `-1`   | 為分數設定上限。`-1` 表示不設上限                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `threatSpawnRate`             | 數字，0.0 到 8.0            | `1.0`  | 在處於最高等級帶的攜帶者 128 個方塊範圍內，於其他倍率之外再調整敵對生物的生成，較低的等級帶按比例分得一部分                                                                                                                                                                                                                                                                                                                                                                             |
| `threatNotice`                | 數字，0.0 到 64.0           | `0.0`  | 敵對生物（包括原版生物）能多出幾個方塊的距離發現處於最高等級帶的攜帶者，同樣分配給較低的等級帶                                                                                                                                                                                                                                                                                                                                                                                          |
| `threatSays`                  | 清單，內容為 `band=message` | 空     | 當玩家自己所在的等級帶改變時以黃色顯示的文字，等級帶 `0` 是回落到第一個等級帶以下時的文字                                                                                                                                                                                                                                                                                                                                                                                               |

### 基岩

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock` 決定這個分組。平坦基岩及其維度與生態域清單。

| 設定                                | 類型                           | 預設                                                                                     | 作用                                                                                                                                                                     |
| ----------------------------------- | ------------------------------ | ---------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `flatBedrock`                       | 布林值                         | `false`                                                                                  | `true`：將世界底部參差不齊的基岩替換為平坦的層。僅對新區塊生效，除非 `flatBedrockRetrogen` 為 `true`。`false`：基岩保持參差不齊                                          |
| `flatBedrockDimensions`             | 清單                           | `["minecraft:overworld"]`                                                                | 要平整的維度，依 id。留空表示所有維度。其他模組在維度檔案中定義的維度同樣依 id 生效；在程式碼中建立的維度會記錄一則警告，並保持原樣                                      |
| `flatBedrockDimensionsAreBlacklist` | 布林值                         | `false`                                                                                  | `true`：平整會跳過所列的維度。`false`：只對它們生效                                                                                                                      |
| `bedrockLayers`                     | 整數，1 到 5                   | `1`                                                                                      | 保留多少層基岩                                                                                                                                                           |
| `flatBedrockBiomes`                 | 清單，內容為生態域名稱         | 空                                                                                       | 要平整的生態域，可用易讀名稱或註冊名稱。留空表示所有生態域                                                                                                               |
| `flatBedrockBiomesAreBlacklist`     | 布林值                         | `false`                                                                                  | `true`：平整會跳過所列的生態域。`false`：只對它們生效                                                                                                                    |
| `flatBedrockRoof`                   | 布林值                         | `false`                                                                                  | `true`：在維度有基岩頂蓋之處（如地獄頂部）也將其平整。`false`：基岩頂蓋保持參差不齊                                                                                      |
| `flatBedrockFiller`                 | 方塊                           | 空                                                                                       | 替換被移除基岩的方塊。留空則依維度挑選：石頭、地獄石、終界石                                                                                                             |
| `flatBedrockFillers`                | 清單，內容為 `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | 依維度指定的填充方塊，對所列的維度覆寫 `flatBedrockFiller`                                                                                                               |
| `flatBedrockBiomeTypes`             | 清單                           | 空                                                                                       | 要平整基岩的生態域類型，與 flatBedrockBiomes 並用，可用生態域標籤（如 minecraft:is_ocean）或 1.12.2 的類型名稱（如 OCEAN）。flatBedrockBiomesAreBlacklist 同樣適用於它們 |
| `flatBedrockRetrogen`               | 布林值                         | `false`                                                                                  | `true`：也平整已存在區塊中的基岩。每個區塊只處理一次並記住這一點，且無法復原：原本的形態沒有記錄在任何地方。`false`：已存在的區塊保留其基岩                              |
| `flatBedrockRetrogenKey`            | 文字                           | `0000`                                                                                   | 修改它可使每個區塊再次有資格進行基岩平整                                                                                                                                 |

### 遠處緩慢更新刻

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

`control.entities` 決定這個分組。遠離所有玩家的實體以較慢的步調更新。

| 設定                  | 類型             | 預設                      | 作用                                                                                                                                                                                                                                                 |
| --------------------- | ---------------- | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | 布林值           | `true`                    | `true`：對遠離所有玩家的實體降低更新刻的頻率。任何東西都不會完全停止更新，只是步調變慢。`false`：每個實體都以全速更新                                                                                                                                |
| `slowedKinds`         | 清單             | `["items", "experience"]` | 哪些種類會減少更新刻：items、experience、projectiles，最後一項指箭、三叉戟、投擲的雪球、雞蛋、藥水、經驗瓶和終界珍珠，以及駱馬的口水。凡是能自行思考的實體一律會被減慢，無需在此列出：它們選擇下一步行動的頻率降低，但仍每刻移動。機器永遠不會被減慢 |
| `slowDistance`        | 整數，64 到 4096 | `192`                     | 區塊距最近玩家多遠（以方塊計）才會被減慢。遊戲在 64 個方塊外就不再向玩家通報大多數實體，因此不要低於這個值                                                                                                                                           |
| `slowRate`            | 整數，1 到 20    | `4`                       | 被減慢的區塊每這麼多刻獲得一刻更新。1 表示完全不減慢，20 表示每秒一次                                                                                                                                                                                |
| `neverSlowed`         | 清單             | 空                        | 無論多遠都不受影響的實體，寫成 namespace:name                                                                                                                                                                                                        |
| `slowRecheck`         | 整數，1 到 100   | `20`                      | 每隔多少刻重新計算一次到最近玩家的距離。每位玩家各自獨立計算，因此獨自待在遠處的人周圍依然有屬於自己的安靜空間                                                                                                                                       |

### 造陸、停留與模組的提示

*各群組的作用*

`control.chunks` 決定這個分組。出生點區塊半徑、預先生成、回溯生成與重置、歡迎文字、提示卡片，以及遊戲的彈出通知。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| 設定                          | 類型               | 預設                                     | 作用                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------- | ------------------ | ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | 布林值             | `false`                                  | `true`：讓已存在的區塊補上帶有 \"retrogen\": true 的世界生成項目。`false`：已存在的區塊保持不變。無論設定為何，區塊在生成時都會被標記，因此之後再設為 `true` 只會影響比資源包更早的區塊                                                                                                                                                                                                                              |
| `adoptExistingChunks`         | 布林值             | `false`                                  | `true`：將已存在的區塊視為由此資源包生成，直接加上標記，而不是留給回溯生成處理。替換一個已生成同樣礦石的模組時設為 `true`，這樣回溯生成就不會讓礦石翻倍。之後新增的世界生成項目仍會回溯生成到這些區塊中。`false`：已存在的區塊留給回溯生成處理                                                                                                                                                                       |
| `saysCard`                    | 布林值             | `false`                                  | `true`：將此模組說的話，即歡迎語、中途加入的玩家收到的造陸說明、運行結束的提示（運行進度仍顯示在動作列），以及威脅提示，顯示為右下角的卡片，而不是聊天訊息。卡片滑入，停留八秒後淡出，開啟畫面時也會顯示在其上方。`false`：這些話以聊天訊息顯示                                                                                                                                                                      |
| `saysIcon`                    | 文字               | 空                                       | 繪製在卡片上的物品，例如 minecraft:compass。留空則不繪製                                                                                                                                                                                                                                                                                                                                                             |
| `saysColor`                   | 文字               | 空                                       | 卡片的背景顏色，十六進位，例如 1E2630。留空則使用深石板色                                                                                                                                                                                                                                                                                                                                                            |
| `saysImage`                   | 文字               | 空                                       | 來自資源包用戶端資源的 PNG，拉伸後作為卡片背景，例如 rubyworld:textures/gui/card.png，繪製在顏色之上。留空則不繪製                                                                                                                                                                                                                                                                                                   |
| `saysBackground`              | 布林值             | `true`                                   | `true`：繪製卡片的面板、邊框和彩色條紋，以及歡迎與停留提示後方的深色背景。`false`：只剩文字（保留其陰影），若設定了 saysImage 則還有該圖片                                                                                                                                                                                                                                                                           |
| `saysFont`                    | 文字               | 空                                       | 卡片文字所用的字型，寫成 namespace:name，例如 rubyworld:runes 對應資源包的 assets/rubyworld/font/runes.json。留空則使用 RDPL 字型                                                                                                                                                                                                                                                                                    |
| `toasts`                      | 布林值             | `false`                                  | `true`：顯示遊戲的彈出通知，即右上角用於進度、解鎖配方、教學提示和系統通知的彈出視窗，其他模組的彈出通知也包括在內。`false`：一律不顯示。在下一次加入世界或伺服器時生效。世界範本可以改為列出要顯示的種類                                                                                                                                                                                                            |
| `hiddenToasts`                | 清單               | `["unsecure_server_warning"]`            | 永不顯示的彈出通知，即使 `toasts` 已顯示其種類也一樣。系統彈出通知以其小寫 ID 命名，其他彈出通知以完整類別名稱命名，包括其他模組的。伺服器的清單會在每位玩家加入時送達，而 `unsecure_server_warning` 會在清單送達前出現，因此由每位玩家自己的清單決定它。在下一次加入世界或伺服器時生效。世界範本會設定同一份 `hiddenToasts` 清單                                                                                    |
| `pregenOnNewWorld`            | 整數，0 到 8192    | `0`                                      | 在任何人開始遊玩之前，新世界在出生點周圍多大範圍內（以區塊計）完成造陸。遊戲自己會在出生點周圍生成 12 個區塊，因此 12 是下限，0 表示這個下限而不是什麼都不做：遊戲本來就要生成的地面會在一次有組織的流程中被接手並完成光照，而不是零零散散地陸續出現。調高它可以比遊戲涵蓋得更遠                                                                                                                                     |
| `pregenToBorder`              | 布林值             | `false`                                  | `true`：新世界將陸地一直生成到世界邊界，而不是固定的區塊數，並以邊界而非出生點為中心。邊界從未向內收縮過的世界沒有可抵達的邊界，會被跳過。`false`：陸地以出生點為中心，生成固定數量的區塊                                                                                                                                                                                                                            |
| `pregenAllDimensions`         | 布林值             | `false`                                  | `true`：為伺服器擁有的每個維度（包括模組維度）造陸，先主世界，其餘依 id 順序，而不是只處理 pregenDimensions 中的維度。在 pregenDimensionsWhenEntered 中列出的維度仍留給第一位造訪者。`false`：只有 pregenDimensions 中的維度會被造陸                                                                                                                                                                                 |
| `pregenResume`                | 布林值             | `false`                                  | `true`：被停止或中途中斷的執行，下次載入世界時從中斷處繼續，而不是重新開始。`false`：重新開始                                                                                                                                                                                                                                                                                                                        |
| `pregenChunksInFlight`        | 整數，1 到 512     | `32`                                     | 一次造陸執行同時向遊戲請求多少個區塊。更多會讓生成執行緒更忙，而伺服器對被留在原地觀看的人回應更慢                                                                                                                                                                                                                                                                                                                   |
| `pregenBackup`                | 布林值             | `false`                                  | `true`：預先生成完成後、玩家仍被留在原地時，將世界複製為一份原始備份。重置時還原的就是這份副本；資源包已不相符的副本會被丟棄並重新保留。`false`：不製作備份                                                                                                                                                                                                                                                          |
| `resetClearsEntities`         | 布林值             | `true`                                   | `true`：地圖重置時移除所有非玩家的實體。`false`：實體保留原位                                                                                                                                                                                                                                                                                                                                                        |
| `resetClearsScores`           | 布林值             | `true`                                   | `true`：地圖重置時將資源包保存的每個目標歸零，讓新的一場比賽從零開始。隊伍本身會保留。`false`：分數保持原樣                                                                                                                                                                                                                                                                                                          |
| `resetClearsInventory`        | 布林值             | `false`                                  | `true`：地圖重置時清空每位玩家的物品欄，包括盔甲和副手。`false`：保留物品欄                                                                                                                                                                                                                                                                                                                                          |
| `resetClearsExperience`       | 布林值             | `false`                                  | `true`：地圖重置時將每位玩家的經驗設回零級。`false`：保留經驗                                                                                                                                                                                                                                                                                                                                                        |
| `spawnChunkRadius`            | 整數，0 到 1024    | `128`                                    | 距出生點多遠（以方塊計）的區塊會一直保持載入，無論玩家是否在那裡，按每個方向 (方塊數 + 8) / 16 取整到整區塊，因此 128 表示每個方向保持 8 個區塊。世界啟動時，主世界會在伺服器就緒之前向每個方向多準備 4 個區塊的方形範圍，128 時即 25 乘 25 個區塊。0 表示不準備也不保持任何區塊，出生點區域會像其他地方一樣卸載。RDPL 用自己的票證保持這些區塊，因此在 1.21.1 上，只要此鍵生效，spawnChunkRadius 遊戲規則就不起作用 |
| `spawnChunkRadii`             | 清單               | 空                                       | 為主世界寫成 dimension=blocks 的半徑，如 minecraft:overworld=64，覆寫 spawnChunkRadius。只有主世界有出生點區塊，因此其他維度的項目不會改變任何東西                                                                                                                                                                                                                                                                   |
| `welcomeSays`                 | 清單               | `[WELCOME]`                              | 歡迎語，每次登入和預先生成之後以綠色顯示。單獨寫的項目是適用於所有地方的文字；dimension=message 項目會為該維度覆寫它，並且在每次抵達該維度時也問候玩家，例如 minecraft:the_nether=Welcome to the Nether!。= 之後的訊息為空會讓該維度靜音；空清單則什麼都不顯示。保持此預設值時，會使用每位玩家各自的語言                                                                                                             |
| `pregenBorderLimit`           | 整數，1 到 1875000 | `8192`                                   | 在拒絕向邊界造陸之前，邊界允許延伸的最遠距離，每個方向以區塊計。它的用途是防止一個失誤執行數週，而不是用來調高的，資源包也無法設定它。邊長 8192 的正方形含有 2.68 億個區塊 **僅限設定。**                                                                                                                                                                                                                            |
| `pregenDimensions`            | 清單               | `["minecraft:overworld"]`                | 新世界在哪些維度中造陸，依 id，按給定順序逐個進行                                                                                                                                                                                                                                                                                                                                                                    |
| `pregenDimensionsWhenEntered` | 清單               | 空                                       | 不在一開始、而是在有人首次踏入時才造陸的維度，範圍相同，同樣會留住所有人直到完成。同時列在這裡和 pregenDimensions 中的維度，直接在一開始完成                                                                                                                                                                                                                                                                         |
| `pregenRunningSays`           | 文字               | `World pregeneration running, %d%% done` | 世界生成期間玩家看到的進度訊息，其中 %d 是百分比，第二個 %s 是維度。留空則不告知玩家任何內容。保持此預設值時，會使用每位玩家各自的語言                                                                                                                                                                                                                                                                               |
| `pregenFinishedSays`          | 文字               | `World pregeneration finished`           | 生成完成時玩家看到的訊息。留空則不告知玩家任何內容。保持此預設值時，會使用每位玩家各自的語言                                                                                                                                                                                                                                                                                                                         |
| `pregenStoppedSays`           | 文字               | `World pregeneration stopped`            | 生成被提前停止時玩家看到的訊息。留空則不告知玩家任何內容。保持此預設值時，會使用每位玩家各自的語言                                                                                                                                                                                                                                                                                                                   |
| `pregenSpectatingSays`        | 文字               | `Spectating until the world is ready`    | 世界生成期間玩家被留在旁觀者模式時看到的螢幕中央訊息。留空則不顯示。保持此預設值時，會使用每位玩家各自的語言                                                                                                                                                                                                                                                                                                         |
| `pregenLogo`                  | 文字               | `center`                                 | 預先生成完成時標誌所在的位置：left、center 或 right，位於螢幕中央文字上方。它一律會顯示；未知的詞會按 center 處理                                                                                                                                                                                                                                                                                                    |
| `pregenBackupSays`            | 文字               | `Pack requested world backup`            | 複製該備份期間玩家看到的螢幕中央訊息。留空則不顯示                                                                                                                                                                                                                                                                                                                                                                   |
| `resetSays`                   | 文字               | `Pack requested map reset`               | /rdpl reset 還原地圖期間向玩家顯示的螢幕中央文字。留空則靜默重置                                                                                                                                                                                                                                                                                                                                                     |
| `resetSendsTo`                | 文字               | `spawn`                                  | 重置後玩家被送到哪裡：spawn、形如 x,y,z 的座標，或用 dimension:x,y,z 將他們送入另一個世界                                                                                                                                                                                                                                                                                                                            |
| `resetRuns`                   | 文字               | 空                                       | 重置清空地圖之後執行的函數，寫成 namespace:path。留空則不執行任何內容                                                                                                                                                                                                                                                                                                                                                |

### 虛空世界

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld` 決定這個分組。虛空世界的生成及其平台。

| 設定                              | 類型                | 預設                      | 作用                                                                                                                                                                                                                                                                                                         |
| --------------------------------- | ------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `voidWorld`                       | 布林值              | `false`                   | `true`：將所列的維度生成為空無一物的空間，在出生點設一個平台，且沒有任何生物：原版的三個維度經由生成的預設組合處理，資源包自己的維度檔案則經由該檔案處理；所列的其他任何維度在造陸時會被清空。此選擇會在世界建立時隨世界保存，因此之後設為 `true` 或 `false` 不會改動既有的世界。`false`：所列的維度照常生成 |
| `voidWorldDimensions`             | 清單                | `["minecraft:overworld"]` | 哪些維度會變成虛空，依 id。留空表示沒有，或在 `voidWorldDimensionsAreBlacklist` 為 `true` 時表示所有維度。其他模組在維度檔案中定義的維度同樣依 id 生效，透過對該檔案生成的覆寫；在程式碼中建立的維度會記錄一則警告，並保持原樣                                                                               |
| `voidWorldDimensionsAreBlacklist` | 布林值              | `false`                   | `true`：所列的維度是保持原樣的那些。`false`：只有所列的維度受影響                                                                                                                                                                                                                                            |
| `voidPlatformBlock`               | 方塊                | `minecraft:stone`         | 平台的組成方塊                                                                                                                                                                                                                                                                                               |
| `voidPlatformHeight`              | 整數，-2032 到 2031 | `64`                      | 虛空世界平台所在的 y                                                                                                                                                                                                                                                                                         |
| `voidPlatformSize`                | 整數，1 或更大      | `9`                       | 平台的寬度，向下取整為奇數，使其以出生點為中心                                                                                                                                                                                                                                                               |
| `voidWorld`                       | 文字                | `default`                 | 虛空世界的生成及其平台 [default\|global\|off]                                                                                                                                                                                                                                                                |

### 終界龍

*各群組的作用*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| 設定          | 類型   | 預設   | 作用                                                                                                                                              |
| ------------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | 布林值 | `true` | `true`：整件事都會發生：終界龍、它的血條、終界水晶、它所站立的噴泉，以及玩家用終界水晶發起的重生。`false`：以上都不會發生。屬於 `structures` 分組 |

`dragonFight` 屬於 `structures` 分組，決定整件事是否發生：終界龍、它的血條、終界水晶、它所站立的噴泉，以及玩家用終界水晶發起的重生。被清空的終界除非資源包要求，否則不含這些，而一般的終界除非資源包另有規定，否則就有這些，所以不論哪種情況，`dragonFight` 都值得設定。

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](08-game-modes.md) · [下一頁 →](09-control-2.md)
