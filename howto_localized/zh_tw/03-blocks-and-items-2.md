[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-1.md) · [下一頁 →](04-crafting-loot-and-trade.md)

## 流體

*方塊與物品*

`<namespace>/fluids/*.json`

檔案的路徑就是流體方塊的登錄名稱。`name` 指定流體本身、它的桶與語言鍵的名稱，除非檔案另行設定，否則就是檔案的路徑。

```json
{
  "name": "molten_ruby",
  "still": "mypack:block/molten_ruby_still",
  "flow": "mypack:block/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:block/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| 鍵            | 必填 | 值                                                               | 預設             | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ---- | ---------------------------------------------------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | 否   | 字串                                                             | 檔案名稱         | 流體及其桶的登錄名稱（`<name>_bucket`）；方塊則保留檔案的路徑                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `still`       | 否   | 材質路徑                                                         | 原版水的靜止材質 | 靜止流體的材質                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `flow`        | 否   | 材質路徑                                                         | 原版水的流動材質 | 流動流體的材質                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `color`       | 否   | 十六進位顏色                                                     | 無               | 套用在那些材質上的色調。在預設水材質上，它會乘以 1.12.2 水的藍色，所以為 1.12.2 挑選的顏色在這裡看起來一樣                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `bucket`      | 否   | 布林值                                                           | `true`           | `true`：為它登錄一個桶。`false`：不登錄桶                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `luminosity`  | 否   | 0 到 15                                                          | `0`              | 發出的光                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `density`     | 否   | 整數                                                             | `1000`           | 負值會像氣體一樣向上浮                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `temperature` | 否   | 整數，克耳文                                                     | `300`            | 水是 300，熔岩是 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `viscosity`   | 否   | 整數                                                             | `1000`           | 它流動得多慢：流體每 viscosity / 200 刻前進一次。水是 1000，熔岩是 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `gaseous`     | 否   | 布林值                                                           | `false`          | `true`：當作氣體處理。`false`：不是氣體                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `creativeTab` | 否   | 分頁名稱                                                         | 無               | 桶出現的分頁                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `rarity`      | 否   | `common`、`uncommon`、`rare`、`epic` 或聊天顏色名稱，例如 `gold` | `common`         | 流體的稀有度，其他模組會讀取它；桶的名稱不會隨之改變。無法辨識的名稱會記錄 "Unknown rarity"，並使用 `common`                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `overlay`     | 否   | 材質路徑                                                         | 無               | 繪製於流體貼著實心面（如玻璃）的那一側的材質。RDPL 不會為它新增圖集項目：請將它放在 `textures/block/` 下，或在包中把它加入方塊圖集                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fillSound`   | 否   | 音效名稱                                                         | 桶子裝填音效     | 流體被舀起時播放。若音效不存在，會記錄日誌並使用預設值                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `emptySound`  | 否   | 音效名稱                                                         | 桶子倒空音效     | 流體被倒出時播放，備用方式相同                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `isFinite`    | 否   | 布林值                                                           | 無               | 在此版本上沒有作用，並會記錄警告                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `block`       | 否   | 物件                                                             |                  | 流體方塊。`material`（`water`）：`water` 可以游泳與溺水、讓船漂浮、撲滅燃燒中的生物、讓農地保持濕潤，並在地獄倒入時蒸發；`lava` 會點燃站在其中的一切、不能游泳或溺水，並使用熔岩桶的音效；任何其他材料都不做這些事。`flammability`（`0`）與 `fireSpread`（`0`）：火焰燃盡此方塊以及從它蔓延的容易程度。`quantaPerBlock`（`0`，視為 8）：它從水源流出多遠，與 1.12.2 相同，比數字少一格；這裡的流體可到達 1、2、3 或 7 格，所以 4 與 5 流 3 格，6 以上流 7 格。`potions`（無，一份效果清單，給予站在其中的一切，每個寫成 `potion,duration,amplifier`，可選的第四部分 `true` 表示環境效果） |
| `requires`    | 否   | 模組 id 或資源包命名空間清單                                     | 無               | 除非全部存在，否則跳過該檔案                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

### 流動

流動鍵位於 `block` 中，與 `material` 並列。省略的鍵保留流體自身的值，因此沒有這些鍵的流體，流動方式與現在相同。

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true }
    ]
  }
}
```

| 鍵            | 必填 | 值             | 預設值                | 作用                                                                                                                                  |
| ------------- | ---- | -------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | 否   | 整數，1 或更大 | 取自 `viscosity`      | 兩次流動步之間的刻數。僅對流動生效，優先於 `viscosity`                                                                                |
| `spread`      | 否   | 整數，1 到 15  | 取自 `quantaPerBlock` | 源向兩側能到達的方塊數。優先於 `quantaPerBlock`。新版本停在 7 並記錄一則警告                                                          |
| `infinite`    | 否   | 布林值         | `false`               | `true`：流動方塊旁邊有兩個源，且其外側是固體或源時，會生成新的源。`false`：不會發生這種情況                                           |
| `infiniteIn`  | 否   | 物件           | 無                    | `biomes` 和/或 `dimensions`：流動方塊旁的兩個源，即使 `infinite` 為 `false`，也會在此生成新的源。它是加在 `infinite` 之上，不會取消它 |
| `byDimension` | 否   | 列資料         | 無                    | 第一個 `dimensions` 符合的列生效。每列必須有 `dimensions`，可設定 `flowTicks`、`spread`、`infinite`。省略的鍵回退到流體的值           |

### 生物

生物鍵位於 `block.creatures` 中，作用於流體內的活體實體。省略的鍵保留流體材質目前的效果。

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| 鍵            | 必填 | 值               | 預設值                        | 作用                                                                                                                                                                                 |
| ------------- | ---- | ---------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `damage`      | 否   | 浮點數           | 無，岩漿材質上為 4            | 每個 `damageEvery` 刻造成的傷害。在岩漿材質上設定 `damage` 或 `fireSeconds` 會關閉內建的岩漿灼燒，此後只由這些鍵決定                                                                 |
| `damageEvery` | 否   | 整數，1 或更大   | `20`                          | 兩次傷害之間的刻數，依實體自身的刻計數                                                                                                                                               |
| `damageType`  | 否   | 字串             | `generic`                     | `lava`、`in_fire`、`on_fire`、`drown`、`magic`、`wither`、`hot_floor` 或 `generic`。1.12.2 上其他名稱會建立同名的傷害來源。新版本接受傷害類型 ID，未知 ID 會記錄錯誤並使用 `generic` |
| `fireSeconds` | 否   | 整數，0 或更大   | `0`，岩漿上為 15              | 使實體著火這麼多秒。免疫火焰的實體會略過                                                                                                                                             |
| `drown`       | 否   | 布林值           | 水上為 `true`，否則為 `false` | `true`：頭部在流體中時空氣會減少，並顯示空氣條。`false`：不會                                                                                                                        |
| `swim`        | 否   | 布林值           | 水上為 `true`，否則為 `false` | `true`：游泳動作，同時像水一樣熄滅火焰並清除墜落距離。`false`：以上都不會發生                                                                                                        |
| `push`        | 否   | 浮點數，0 或更大 | 水上為水流推力，否則關閉      | 依此比例沿流向推動實體。`0` 表示關閉                                                                                                                                                 |
| `drag`        | 否   | 浮點數，0 到 1   | 無                            | 每刻將實體的移動乘以此值。`0.6` 在任何版本上都會帶來類似岩漿的遲緩感                                                                                                                 |

### 掉落物

物品鍵位於 `block.items` 中，作用於躺在流體中的掉落物。省略的鍵保留流體材質目前的效果。

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| 鍵         | 必填 | 值             | 預設值                          | 作用                                                         |
| ---------- | ---- | -------------- | ------------------------------- | ------------------------------------------------------------ |
| `burn`     | 否   | 布林值         | 岩漿上為 `true`，否則為 `false` | `true`：灼燒傷害，直到物品被銷毀。`false`：沒有灼燒傷害      |
| `dissolve` | 否   | 浮點數，0 到 1 | `0`                             | 每次檢查時物品被銷毀的機率。物品每移動一刻檢查一次           |
| `immune`   | 否   | 物品 ID 清單   | 無                              | 燃燒和溶解不影響的物品。漂移和浮力仍會移動它們               |
| `drift`    | 否   | 浮點數         | 無                              | 沿流向的額外推力。靜止的流體沒有流向，因此在那裡漂移不起作用 |
| `buoyancy` | 否   | 浮點數         | 無                              | 每刻加到向上的運動上。`0.05` 可以勝過重力                    |

在 26.1.2 上，未設定任何鍵時，掉落物會在流體中下沉。參見「版本說明」。

### 反應

反應位於 `block.reactions` 中，是一組規則的清單。規則會尋找與流體接觸的方塊或流體，找到後改變某些東西。規則依清單順序嘗試，每次檢查最多觸發一條規則。未通過 `chance` 的規則會把機會交給下一條規則。

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt" },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

這些範例中的方塊 ID 使用的是新版本的名稱。

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| 鍵               | 必填 | 值                                                    | 預設值   | 作用                                                                                                                                                                                                                                                                               |
| ---------------- | ---- | ----------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | 是   | 方塊 ID、流體 ID、`#標籤`，或這些值的清單             | 無       | 規則尋找的方塊或流體。流體 ID 同時符合其源與流動方塊。不指向任何內容的項目會記錄一則錯誤，沒有可用項目的規則會被丟棄                                                                                                                                                               |
| `faces`          | 否   | `down`、`up`、`north`、`south`、`west`、`east` 的清單 | 全部六面 | 流體的哪些面計入。依此順序使用第一個符合的面                                                                                                                                                                                                                                       |
| `chance`         | 否   | 浮點數，0 到 1                                        | `1`      | 每次檢查時擲骰。未通過時，下一條規則會嘗試                                                                                                                                                                                                                                         |
| `interval`       | 否   | 整數，20 或更大                                       | 關閉     | 每隔這麼多刻重新檢查一次持續存在的接觸。沒有它，靜止的水池不會產生任何反應。見下方說明                                                                                                                                                                                             |
| `becomes`        | 否   | 方塊狀態                                              | 無       | 被接觸的方塊變成什麼                                                                                                                                                                                                                                                               |
| `drops`          | 否   | 布林值                                                | `false`  | `true`：當 `becomes` 替換方塊時，被接觸的方塊會掉落物品。`false`：不會掉落                                                                                                                                                                                                         |
| `source`         | 否   | 方塊狀態                                              | 無       | 此位置為源時變成什麼。`minecraft:air` 會消耗流體                                                                                                                                                                                                                                   |
| `flowing`        | 否   | 方塊狀態                                              | 無       | 此位置為流動狀態時變成什麼                                                                                                                                                                                                                                                         |
| `explosion`      | 否   | 物件                                                  | 無       | 爆炸。`power`（大於 0 的浮點數，必填）、`fire`（`false`）、`grief`（`true`）、`at`（`touching` 或 `self`，預設 `touching`）。`grief` 設為 `false` 時會傷害實體但不破壞方塊                                                                                                         |
| `sound`          | 否   | 音效 ID                                               | 無       | 在該位置播放                                                                                                                                                                                                                                                                       |
| `particles`      | 否   | 粒子名稱                                              | 無       | 由伺服器在該位置發送                                                                                                                                                                                                                                                               |
| `function`       | 否   | 函式 ID 或物件                                        | 無       | 在該位置、其所在維度上以權限等級 2 執行，無輸出。物件形式可接受 `runs`、`script` 或 `scriptFile`、`args` 與 `include`，皆為選填。先執行函式，再執行腳本，並綁定 `pos` 與 `state`，見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。腳本失敗時會記入日誌，且不會改變任何內容 |
| `dimensions`     | 否   | 維度名稱列表                                          | 任何     | 規則只會在這些維度中嘗試。名稱與 `byDimension` 相同                                                                                                                                                                                                                                |
| `environments`   | 否   | 環境名稱列表                                          | 任何     | 規則只會在流體所處的環境為其中之一時嘗試。若同時設定 `dimensions`，兩者都必須符合                                                                                                                                                                                                  |
| `respectsClaims` | 否   | 布林值                                                | `false`  | `true`：反應不會在已被領地的區塊中放置任何東西                                                                                                                                                                                                                                     |

沒有 `becomes`、`source`、`flowing`、`explosion`、`sound`、`particles` 或 `function` 中任何一個的規則會被丟棄並記錄錯誤。

除非規則設定了 `interval`，靜止的水池不會產生反應。沒有它時，規則會在流體流動、被放置或鄰居改變時檢查，這對於緊貼水池放置的方塊已經足夠。有了 `interval`，伺服器會透過隨機刻找到持續存在的接觸，並將其加入監視清單，每隔 `interval` 刻重新檢查一次，直到接觸消失。世界載入時已經存在的接觸，平均約在 1365 刻（68 秒）後被找到。隨機刻需要玩家在附近，`randomTickSpeed` 為 0 時查找會停止。監視清單不會被儲存，因此重新啟動後會重新開始查找。

反應使用一個每刻重置的預算。預設每個區塊 16 點、每個維度 256 點，兩者都在設定中指定。方塊改變消耗 1，函式消耗 4，爆炸消耗 16。超出預算的檢查會在下一刻再次嘗試。消耗超過整個預算的反應，會在尚未消耗任何預算的區塊中單獨執行。監視清單已滿（預設每個維度 4096）時，該檢查會被丟棄，並且每個工作階段記錄一則警告。設定可以提高或降低這些上限。

以 `#` 開頭的名稱是標籤。在新版本中，它們符合方塊標籤，例如 `#minecraft:logs`。1.12.2 沒有方塊標籤，因此在那裡 `#` 會被當作礦物辭典名稱來讀取，一張小表會把有對應的原版標籤對應過去，例如 `#minecraft:logs` 對應 `logWood`。未知的 `#` 會記錄錯誤，並且不符合任何東西。

### 水與岩漿的規則

`<namespace>/fluid_rules/*.json`

此檔案在不使用 Mixin 的情況下，為原版水或岩漿附加反應。`fluid` 鍵指定流體（`minecraft:water` 或 `minecraft:lava`），`reactions` 接受與上方反應表相同的清單。原版流體上的規則沒有 `interval`，因為 RDPL 對這些流體沒有可用的計時器。規則在接觸產生或改變時觸發。原版自身的水與岩漿混合先執行，整合包無法阻止。

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ]
}
```

水的檔案也能讓原版水變成無限水。設定 `infinite` 後，流動方塊旁的兩個水源方塊只會在列出的地方生成第三個水源：

```json
{
  "fluid": "minecraft:water",
  "infinite": {
    "biomes": ["minecraft:swamp", "#minecraft:is_jungle"],
    "dimensions": ["minecraft:overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

整合包自己的流體無需此檔案來處理自身接觸。它自己的 `reactions` 已經指定了它所接觸的原版流體。

使用 `rain` 時，雨會把淺水變成水源。每當原版在玩家附近已載入的區塊中為雪或煉藥鍋選取一欄，且該處正在下雨時，該欄頂部露天的流動水就可能變成水源。多個檔案含有 `rain` 時，第一個符合該欄的檔案生效。

這些規則與 `vanillaClients` 一起運作。它們只是伺服器端狀態，因此一般用戶端不需要整合包中的任何內容。指向伺服器未登錄方塊的規則會連同其錯誤一起被丟棄。

| 鍵                    | 必填 | 值             | 預設         | 作用                                                                                                                                                       |
| --------------------- | ---- | -------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | 否   | 物件           | 無（原版）   | `fluid` 必須是 `minecraft:water`。流動方塊旁的兩個水源只在列出的地方生成第三個，其他地方永遠不會。省略此鍵時為原版規則，處處適用。岩漿檔案會忽略它並報錯。 |
| `infinite.biomes`     | 否   | 文字列表       | 任意生物群系 | 生物群系 ID，或 `#` 加上生物群系標籤。                                                                                                                     |
| `infinite.dimensions` | 否   | 文字列表       | 任意維度     | 與 `byDimension` 的名稱相同。兩個列表都給出時，位置必須同時符合兩者。                                                                                      |
| `rain`                | 否   | 物件           | 無（關閉）   | `fluid` 必須是 `minecraft:water`。在其上下雨時，把流動水變成水源，如上所述。岩漿檔案會忽略它並報錯；其中出現未知鍵時，該條目會連同錯誤一起被丟棄。         |
| `rain.biomes`         | 否   | 文字列表       | 任意生物群系 | 與 `infinite.biomes` 相同。                                                                                                                                |
| `rain.dimensions`     | 否   | 文字列表       | 任意維度     | 與 `infinite.dimensions` 相同。                                                                                                                            |
| `rain.chance`         | 否   | 整數，1 或更大 | 160          | 每這麼多個被選中的欄中有一個會轉換。越小越快；1 表示每個被選中的欄都轉換。                                                                                 |
| `rain.maxLevel`       | 否   | 整數，1 到 7   | 4            | 等級從 1 到此等級的流動水會轉換。等級 1 緊鄰水源，7 是最薄的邊緣。下落的水永遠不會轉換。                                                                   |
| `rain.minHeight`      | 否   | 整數           | 無           | 水方塊可以位於的最低 Y。                                                                                                                                   |
| `rain.maxHeight`      | 否   | 整數           | 無           | 水方塊可以位於的最高 Y。                                                                                                                                   |
| `rain.seaLevel`       | 否   | true 或 false  | false        | `true`：只有位於世界海平面或以下的水會轉換。`false`：任何高度的水都會轉換。                                                                                |
| `rain.inClaims`       | 否   | true 或 false  | true         | `true`：領地內的水與其他水一樣會轉換。`false`：領地內的水永遠不會轉換。                                                                                    |

`waterSourceConversion` 遊戲規則仍適用於列表允許的地方。每個相鄰水源都會檢查該位置。

### 版本說明

- **作用距離。** 1.12.2 允許的 `spread` 最大為 15。新版本停在 7，並記錄一則警告，因為其流體水位只有 8 個階段。
- **岩漿中的物品。** 在 1.12.2 上，掉落在岩漿材質流體中的物品會燃燒並彈跳，並伴隨燃燒音效。在新版本上它不會彈跳。
- **下沉的物品。** 在 1.12.2 和 26.1.2 上，未設定任何鍵時，掉落物會在流體中下沉。在 1.20.1、1.21.1 和 26.2 上它會緩慢上浮。設定 `buoyancy` 可使所有版本一致。
- **運動鍵。** `drag`、`drift` 和 `buoyancy` 由模組在每個版本上套用，而非由遊戲自身的流體程式碼套用。`push` 在 1.12.2 上也由模組套用，在新版本上則設定流體的流向。使用不同整合包的用戶端會出現回彈，與任何不一致的內容相同。
- **熔岩流體與移動。** 在 1.12.2 上，熔岩流體以熔岩物理移動生物，但一旦有了替代燃燒的生物或物品鍵，則像在陸地上一樣移動。在新版本上，除水以外的任何流體中，生物都以水的物理移動。
- **流體中的視野。** 頭部在流體中時，岩漿材質會把視野霧化到約 1 個方塊，其他材質則約為 20 個方塊。當 `drown` 為 `true` 時，或在水材質上省略 `drown` 時，會繪製水下覆蓋層。

## 材料、分頁、音效、標籤

*方塊與物品*

`<namespace>/materials/*.json`

檔案的路徑就是材料的名稱，工具或盔甲物品再於 `material` 中指定它。

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| 鍵               | 必填 | 值                | 預設                    | 作用                                                                                                                                |
| ---------------- | ---- | ----------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | 否   | 0 到 4            | `1`                     | 工具等級。0 木、1 石、2 鐵、3 鑽石、4 獄髓                                                                                          |
| `durability`     | 否   | 整數              | `250`                   | 損壞前可使用的次數                                                                                                                  |
| `efficiency`     | 否   | 浮點數            | `6.0`                   | 挖掘速度。鑽石是 8                                                                                                                  |
| `damage`         | 否   | 浮點數            | `2.0`                   | 攻擊傷害加成                                                                                                                        |
| `enchantability` | 否   | 整數              | `14`                    | 附魔的優劣程度。金是 22                                                                                                             |
| `repairItem`     | 否   | 物品名稱或 `#tag` | 無                      | 在鐵砧中修理以它製成之工具的材料。以 `#` 開頭的值是物品標籤，例如 `#forge:nether_stars`。以它製成的盔甲不能這樣修理，與 1.12.2 相同 |
| `reduction`      | 否   | 四個整數的清單    | `[2, 5, 6, 2]`          | 盔甲值，依靴子、護腿、胸甲、頭盔的順序                                                                                              |
| `toughness`      | 否   | 浮點數            | `0.0`                   | 盔甲韌性，如同鑽石所具有的                                                                                                          |
| `equipSound`     | 否   | 音效名稱          | `item.armor.equip_iron` | 穿上盔甲時的聲音                                                                                                                    |
| `armorTexture`   | 否   | 材質前綴          | 檔案名稱                | 穿著時的盔甲材質，從該命名空間下的 `textures/models/armor/<name>_layer_1.png` 與 `_layer_2.png` 讀取                                |

### 創造模式分頁

*材料、分頁、音效、標籤*

`<namespace>/tabs/*.json`

方塊、物品與桶在 `creativeTab` 中指定它們的分頁。完整 id，如 `mypack:rubypack` 或 `minecraft:combat`，會照寫的使用。單獨的名稱則按 1.12.2 讀取分頁標籤的方式處理：`buildingBlocks` 對應 `minecraft:building_blocks`，`decorations` 對應 `minecraft:functional_blocks`，`redstone` 對應 `minecraft:redstone_blocks`，`transportation` 與 `tools` 對應 `minecraft:tools_and_utilities`，`misc` 與 `materials` 對應 `minecraft:ingredients`，`food` 與 `brewing` 對應 `minecraft:food_and_drinks`，`combat` 對應 `minecraft:combat`，其他任何單獨的名稱，則是指定它的檔案所屬命名空間中的分頁 `<namespace>:<name>`。沒有任何檔案宣告的分頁會自動建立，標題取自 `itemGroup.<namespace>.<name>`，並以其中第一個物品作為圖示。分頁檔案的路徑就是分頁的名稱，除非 `label` 另行指定。

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| 鍵         | 必填 | 值       | 預設     | 作用                                                                                                         |
| ---------- | ---- | -------- | -------- | ------------------------------------------------------------------------------------------------------------ |
| `label`    | 否   | 字串     | 檔案名稱 | 分頁的 id：方塊與物品在 `creativeTab` 中指定它，顯示的名稱則來自語言檔案中的 `itemGroup.<namespace>.<label>` |
| `icon`     | 否   | 物品名稱 | 無       | 顯示在分頁上的物品                                                                                           |
| `requires` | 否   | 字串列表 | 無       | 模組 ID、整合包命名空間或 `config:` 選項，須全部存在，否則略過此檔案                                         |

### 音效

*材料、分頁、音效、標籤*

`<namespace>/sounds/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

這裡的檔案會登錄一個以檔名命名的音效事件，檔案內容不會被讀取。音訊來自資源包自己的原版格式 `assets/<namespace>/sounds.json`，所以兩者都要附上，索引放在 `assets` 下，事件放在 `data` 下。

### 標籤

*材料、分頁、音效、標籤*

`<namespace>/tags/<kind>/*.json`

標籤是遊戲自己的格式，放在遊戲自己的資料夾中，資源包像附帶在資料包裡一樣附上它們：`tags/items/ores/ruby.json`（1.21.1：`tags/item/`）內含 `{ "values": ["mypack:ruby_ore"] }`，就把這個礦石放進 `mypack:ores/ruby`，而 `data/forge/tags/items/ores/ruby.json`（1.21.1：`data/c/...`）下的檔案，則是加進每個模組都會讀取的共用慣例標籤。資源包自己的方塊與物品則改在變體的 `tags` 中指定其標籤，檔案會替你寫出；`harvestTool` 與 `harvestToolLevel` 同樣會寫出 `mineable` 與 `needs_*_tool` 標籤。

1.12.2 的礦物辭典就是標籤所取代的東西。它的名稱對應到慣例標籤：`oreRuby` 在 1.20.1 上是 `forge:ores/ruby`，在 1.21.1 上是 `c:ores/ruby`，`ingotCopper` 是 `ingots/copper`，`gemRuby` 是 `gems/ruby`，`dustX` 是 `dusts/x`，`nuggetX` 是 `nuggets/x`，`blockX` 是 `storage_blocks/x`，而 `logWood`、`plankWood` 與 `stickWood` 則是遊戲自己的 `minecraft:logs`、`minecraft:planks` 與慣例的 `rods/wooden`。標籤檔案的 `"remove": [...]` 會從標籤中拿掉單一項目，`"replace": true` 搭配空的 `"values": []` 則將它清空，所以來自較低層資源包或模組的標籤可以被縮減或清除。若要一次把物品從所有標籤中移除，並退出遊戲，請用[停用的方塊與物品](04-crafting-loot-and-trade.md#停用的方塊與物品)。

**依模式複製。** `<namespace>/tag_copies/item/*.json`（物品標籤）或 `<namespace>/tag_copies/block/*.json`（方塊標籤）中的檔案不列出名稱（`tag_copies` 下其他位置的檔案會被略過並記錄一行日誌，檔名可自由選擇）。它把 id 符合某個模式的每個物品或方塊加入同一個標籤，因此資源包無需逐一列出成員即可填滿一個標籤。`tag` 與 `from` 是標籤 id，前面允許加 `#`（`#mypack:rubies`），`from` 不是合法 id 的檔案會被記錄並略過。日誌中會寫 "Tag copy"。

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| 鍵        | 必填 | 值         | 預設值 | 作用                                                                                                                                                                                            |
| --------- | ---- | ---------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`     | 是   | 標籤 id    |        | 接收這些物品或方塊的標籤                                                                                                                                                                        |
| `matches` | 是   | 正規表示式 |        | Java 模式，對每個物品或方塊的 id（寫作 `namespace:path`）進行搜尋比對，因此除非以 `^` 開頭或以 `$` 結尾，否則可比對 id 中的任意位置。沒有模式或模式不是合法運算式的檔案會被忽略，並在日誌中說明 |
| `from`    | 否   | 標籤 id    | 無     | 只從該標籤中已有的成員裡複製。省略時，會測試遊戲中的每個物品或方塊，每個符合項都加入 `tag`。沒有成員的 `from` 標籤會記錄錯誤，且不複製任何內容                                                  |

複製只執行一次，在每個模組都註冊完物品、並且上面的普通檔案都已套用之後進行。比對不到任何內容的模式會記錄為警告，該檔案不做任何事。

## 屬性覆寫

*方塊與物品*

`<namespace>/overrides/<target>/<name>.json`

路徑指定目標：`overrides/` 之後的一切，就是被更改的方塊、物品或藥水類型的命名空間與名稱。

覆寫檔可以用選擇器取代路徑：`"items": [...]`、`"blocks": [...]` 或 `"fluids": [...]`。使用選擇器時，路徑就不再指定目標，只是為檔案命名。之後，物品的鍵會套用到每個被選中的物品，方塊的鍵會套用到每個被選中的方塊，而[流體鍵](#流體屬性)會套用到每個被選中的流體。`items` 與 `blocks` 的項目可以是物品或方塊的名稱、`ns:*`、`#標籤`，以及 `@tab:<name>`；`fluids` 的項目可以是流體 id、路徑，或 `*`。`effects` 只能用路徑，在選擇器檔案中會被忽略並記錄錯誤。`weight` 以每個物品自身的 id 為準，因此在選擇器中同樣有效。

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

其他地方，資源包不是取代檔案就是新增檔案。覆寫兩者皆非：它會更改已存在的方塊、物品或藥水類型的屬性，不論是原版還是模組的，而不碰它的任何檔案。路徑指定目標，所以 `overrides/minecraft/stone.json` 會更改 `minecraft:stone`，`overrides/tconstruct/<name>.json` 則以同樣方式更改該模組的方塊。

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "enchantability": 22,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### 方塊屬性

*屬性覆寫*

每個鍵都是選填，檔案只更改它所指定的，所以位於 `overrides/minecraft/stone.json`、只含 `hardness`、`light` 與 `soundType` 的檔案，會讓石頭幾乎瞬間挖完、會發光，而且聽起來像玻璃。一個檔案可以同時帶有方塊、物品與藥水的鍵。目標是方塊時，以下鍵適用：

| 鍵             | 值                                           | 作用                                                                                                                                                                     |
| -------------- | -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`     | 浮點數                                       | 挖掘時間，與方塊定義所用的數值相同。沒有 `resistance` 時，它也會把爆炸抗性提高到至少同樣的數值，與 1.12.2 相同                                                           |
| `resistance`   | 浮點數                                       | 以 1.12.2 的讀法計算的爆炸抗性：方塊只保留該數值的五分之三，所以 `10` 會得到石頭的 `6`                                                                                   |
| `slipperiness` | 浮點數                                       | `0.6` 是一般地面，`0.98` 是冰                                                                                                                                            |
| `light`        | `0` 到 `15`                                  | 發出的光                                                                                                                                                                 |
| `lightOpacity` | `0` 到 `15`                                  | 方塊擋住多少光                                                                                                                                                           |
| `soundType`    | 音效類型之一                                 | 腳步、放置與破壞的聲音                                                                                                                                                   |
| `harvestTool`  | `pickaxe`、`axe`、`shovel`、`hoe` 或 `sword` | 以什麼快速挖掘，會寫入工具標籤；`harvestToolLevel` 預設為 `0`，決定等級：1 石、2 鐵、3 鑽石、4 以上獄髓。沒有正確工具時方塊會不會掉落，維持方塊原本的設定                |
| `flammability` | 整數                                         | 它多容易燒盡；`fireSpread` 預設為 `5`，是火焰蔓延到它的容易程度                                                                                                          |
| `randomTick`   | 物件                                         | 方塊在隨機刻時變成另一個方塊，使用與方塊定義中 [`randomTick`](03-blocks-and-items-1.md#檔案鍵) 相同的 `becomes`、`chance` 與 `sound`。方塊自己的隨機刻（若有）仍會先執行 |
| `collision`    | `false`，或六個數字，0 到 1                  | 取代實體會撞上的範圍，寫法與方塊定義中的 [`collision`](03-blocks-and-items-1.md#檔案鍵) 相同。`false` 讓實體穿過。適用於自行建構碰撞箱的方塊，例如柵欄、樓梯與玻璃板     |
| `speedFactor`  | 數字，0 以上                                 | 實體每一刻停留在此方塊上時，速度會乘以此值，與方塊定義中的 [`speedFactor`](03-blocks-and-items-1.md#檔案鍵) 相同。取代方塊自己的值，例如靈魂沙                           |
| `jumpFactor`   | 數字，0 以上                                 | 乘在生物或玩家從此方塊起跳的跳躍高度上，與方塊定義中的 [`jumpFactor`](03-blocks-and-items-1.md#檔案鍵) 相同。取代方塊自己的值，例如蜂蜜塊                                |
| `creativeTab`  | 分頁名稱                                     | 將方塊移至該分頁，名稱寫法見[創造模式分頁](#創造模式分頁)                                                                                                                |

### 物品屬性

*屬性覆寫*

`overrides/minecraft/iron_pickaxe.json`，一把鐵鎬，能挖掘鎬類標籤中的任何方塊，速度為 6，並算作這些方塊的正確工具：

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| 鍵               | 值                                                               | 作用                                                                                                                                                                                                                                          |
| ---------------- | ---------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` 到 `64`                                                      | 堆疊上限                                                                                                                                                                                                                                      |
| `maxDamage`      | 整數                                                             | 耐久度                                                                                                                                                                                                                                        |
| `tool`           | 物件                                                             | 讓該物品以設定的速度挖掘某個方塊標籤中的方塊，並算作那些方塊的正確工具：`speed`（大於 0）與 `minesWith`，即方塊標籤，例如 `#minecraft:mineable/pickaxe`。不需要原版工具資料                                                                   |
| `containerItem`  | 物品名稱                                                         | 留在合成格中，就像桶一樣                                                                                                                                                                                                                      |
| `food`           | 物件                                                             | 讓物品可食用，見下文                                                                                                                                                                                                                          |
| `weight`         | 0 或更大的數字                                                   | 該物品（若為方塊則為其物品）的攜帶重量，單位與重量檔案相同。優先於所有重量檔案項目。見[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                      |
| `fireResistant`  | `true` 或 `false`                                                | 掉落的物品不會在火焰或岩漿中燒毀。只對這一個鍵取代物品的值                                                                                                                                                                                    |
| `rarity`         | `common`、`uncommon`、`rare`、`epic` 或聊天顏色名稱，例如 `gold` | 只對這一個鍵取代物品的稀有度。它會覆蓋每個變體自己的 `rarity`。無法辨識的名稱會記錄錯誤，物品改為 `common`                                                                                                                                    |
| `rarityWhen`     | 物件清單                                                         | 依堆疊的資料或中繼資料決定的稀有度。每個項目需有 `rarity`（寫法同上），以及 `nbt`（堆疊的 NBT 必須包含的 SNBT）、`damage`（堆疊的確切損傷值），或兩者皆有。第一個符合的項目獲勝，且這些項目會先於資源包物品自身的項目被嘗試                   |
| `glint`          | `true` 或 `false`                                                | 強制開啟或關閉附魔光效                                                                                                                                                                                                                        |
| `full3d`         | `true` 或 `false`                                                | 在覆寫中不起作用，並會記錄警告。在物品檔案中，它只決定生成模型的父模型，且僅在資源包沒有該物品自己的模型時生效                                                                                                                                |
| `enchantability` | 整數，0 以上                                                     | 附魔台給予任何物品的附魔品質。金為 22。`0` 會移除附魔品質                                                                                                                                                                                     |
| `creativeTab`    | 分頁名稱                                                         | 將物品移至該分頁，名稱寫法見[創造模式分頁](#創造模式分頁)                                                                                                                                                                                     |
| `harvestLevels`  | 工具對等級的物件                                                 | 設定物品在它列出的每個工具上的採集等級：`pickaxe`、`axe`、`shovel`、`hoe` 或 `sword`。等級的計算方式與 `harvestToolLevel` 相同                                                                                                                |
| `attributes`     | 物件                                                             | 只對這一個鍵取代資源包物品的 `attributes`。寫法與物品檔案相同：`{"attackDamage": 4}`，或含 `amount`、`operation`（`0` 到 `2`）與 `slot`（`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`）的完整寫法。未指定欄位時使用物品的自然欄位 |
| `repair`         | `false`，或物品 id、`#tag` 或 `*`                                | 只對這一個鍵取代資源包物品的 `repair`。`false` 會拒絕鐵砧修復。`true` 或空字串會記錄錯誤，並保留原本的修復設定                                                                                                                                |

同時是方塊與物品的名稱（每個可放置方塊的物品都是），可以在一個檔案中同時使用兩組：

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

在 `overrides/minecraft/oak_planks.json` 中，這會讓木板的破壞速度大約跟泥土一樣快，並讓它們可以被吃。`food` 接受 `heal`（`1`）、`saturation`（`0.6`）、`alwaysEdible`（`false`；`true` 允許在飢餓值已滿時食用）與 `effects`，其項目的寫法與藥水類型的完全相同。本來就是食物的物品會採用新的 `heal`、`saturation` 與 `alwaysEdible`；其上的 `effects` 不受支援，日誌會說明。當可食用物品會放置方塊時，請瞄準天空來吃，因為瞄準方塊會放置它：這是原版的使用順序，不是錯誤。

### 流體屬性

*屬性覆寫*

含有 `fluids` 清單的檔案會變更已存在的流體。清單中放入流體 id、路徑，或 `*` 代表所有流體，且以下鍵僅適用於此類檔案：

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| 鍵                | 值                                                               | 作用                                                                                                                                |
| ----------------- | ---------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `temperature`     | 整數，單位為克耳文                                               | 流體的溫度                                                                                                                          |
| `density`         | 整數                                                             | 流體的密度，氣體為負值。它不會使流動向上                                                                                            |
| `viscosity`       | 整數                                                             | 流動的緩慢程度。流速只在其他模組的流體上會改變，每 viscosity / 200 刻一次；在資源包的流體、水或岩漿上，只有其他模組讀取的數值會改變 |
| `luminosity`      | 0 至 15                                                          | 發出的光照。原版水與岩漿的方塊保留它們自己的光照                                                                                    |
| `gaseous`         | `true` 或 `false`                                                | 設定密度的正負號，`true` 時為負                                                                                                     |
| `color`           | 十六進位顏色                                                     | 流體的著色。它不會改變世界中的水或岩漿                                                                                              |
| `rarity`          | `common`、`uncommon`、`rare`、`epic` 或聊天顏色名稱，例如 `gold` | 流體的稀有度，其他模組會讀取它；桶的名稱不會隨之改變。無法辨識的名稱會記錄 "Unknown rarity"，並使用 `common`                        |
| `unlocalizedName` | 文字                                                             | 流體顯示的名稱，從語言鍵 `fluid.<text>` 讀取                                                                                        |

### 藥水類型效果

*屬性覆寫*

檔案頂層的 `effects` 會整個重寫藥水類型的效果清單：

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

在 `overrides/minecraft/swiftness.json` 中，敏捷藥水現在會給予飄浮。每個項目接受 `potion`（必填）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）與 `showParticles`（`true`），與 `potion_types/` 中相同，而且清單不可為空。

### 其他模組、重新載入與限制

*屬性覆寫*

另一個模組擁有的目標，應在 `requires` 中帶上該模組，這樣該模組未安裝時檔案會被靜默略過，而不是被回報為目標不存在：

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

覆寫是即時的。原始數值在第一次更改前就被記住，所以停用資源包並執行 `/rdplserver reload`，就會讓一切恢復原狀，不必重新啟動；每次進入世界時也會發生同樣的事。每個目標一個檔案：兩個資源包覆寫同一個東西時，較後面資源包的檔案會整個取代較前面的，日誌會說明。

這也包括 `randomTick`：重新載入時新增或移除的規則會立即生效，對已載入的區塊與新載入的區塊都適用。

兩個值得知道的限制。自己的程式碼會計算某個屬性的方塊或物品會忽略其背後的欄位，所以覆寫雖然套用，卻不會改變任何東西；原版只有階梯的爆炸抗性這樣做，但模組可以在任何地方這樣做。此外，改為可食用的物品只對沒有自己右鍵行為的物品有效：已經在使用時會做某件事的物品，會繼續做那件事。

覆寫需要資源包同時放在用戶端與伺服器上，因為挖掘速度、光與食用都發生在玩家的畫面上，所以不適用於伺服端資源包。`content` 設定類別中的 `overrides` 可以完全關閉該資料夾。

## 硬度群組

*方塊與物品*

`<namespace>/hardness/*.json`

檔案的路徑只用來在日誌中稱呼該群組，沒有其他東西會讀取，所以多個檔案可以疊加。

為一組方塊提供挖掘時間倍率，依每個方塊的位置隨機取值。方塊本身不會被更改：不登錄任何東西，不往世界寫入任何東西，沒有資源包就開啟的世界就是一般的原版。

```json
{
  "blocks": ["minecraft:stone"],
  "except": [{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": -64,
  "maxHeight": 319,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### 挖掘與爆破

*硬度群組*

| 鍵                | 必填 | 值                               | 預設     | 作用                                                                                                                                                                                                     |
| ----------------- | ---- | -------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | 是   | 方塊名稱或物件的清單             |          | 該群組。與世界生成 `replace` 的形式相同                                                                                                                                                                  |
| `except`          | 否   | 方塊名稱或物件的清單             | 無       | 不論 `blocks` 怎麼寫，都會從群組中拿出                                                                                                                                                                   |
| `miningTime`      | 否   | 數字，或含 `min` 與 `max` 的物件 | `1.0`    | 方塊的破壞要花多少倍時間，對玩家與會 `digs` 的生物一視同仁                                                                                                                                               |
| `blastResistance` | 否   | 數字，或含 `min` 與 `max` 的物件 | `1.0`    | 乘上方塊的爆炸抗性                                                                                                                                                                                       |
| `buckets`         | 否   | 1 到 256                         | `10`     | 範圍被分成多少個步驟                                                                                                                                                                                     |
| `minHeight`       | 否   | 整數                             | 世界底部 | 低於此高度，隨機值固定為最難的那一級                                                                                                                                                                     |
| `maxHeight`       | 否   | 整數                             | 世界頂部 | 高於此高度，隨機值固定為最難的那一級                                                                                                                                                                     |
| `unbreakable`     | 否   | 布林值                           | `false`  | `true`：無論 `miningTime` 如何設定，生存或冒險模式的玩家與任何 `digs` 生物都無法挖掉該群組的方塊。創造模式仍可挖掉它們，爆炸則仍依 `blastResistance` 判定。`false`：方塊依 `miningTime` 設定的速度被挖掉 |
| `field`           | 否   | 物件                             | 見下文   | 隨機結果聚集而成的形狀                                                                                                                                                                                   |
| `requires`        | 否   | 模組 id 或資源包命名空間清單     | 無       | 除非全部存在，否則跳過該檔案                                                                                                                                                                             |

單一數字會讓群組中的每個方塊有相同倍率，不做任何隨機取值。`min` 與 `max` 則依位置隨機取值：分佈場為空處是 `max`，團塊中央是 `min`，兩者之間的步數由 `buckets` 決定。

### 冒險挖掘與解鎖

*硬度群組*

| 鍵            | 必填 | 值               | 預設    | 作用                                                                                                                                                                                                                                                                                                     |
| ------------- | ---- | ---------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | 否   | 布林值           | `false` | `true`：挖掉後方塊仍留在原處：掉落物、經驗值、工具磨損與破壞音效都照常發生，方塊仍在原地可以再次挖掘，因此該群組是一條不會枯竭的礦脈，速度由 `miningTime` 決定。創造模式照常能移除它。`false`：方塊照常被挖掉                                                                                            |
| `adventure`   | 否   | 物件             | 無      | 誰可以在冒險模式下破壞該群組，那裡原本什麼都無法破壞。`tools` 列出手上必須持有其中之一的物品，留空則持有任何東西都可以；`teams`、`players` 與 `entities` 指定誰，隊伍用名稱、玩家用名字、生物則用實體 id（供 `digs` 任務使用），三者都留空表示持有該工具的任何人。生存與創造模式不受影響                 |
| `advancement` | 否   | `namespace:path` | 無      | 玩家必須先取得該進度，此群組才對其生效。兩個群組可以指定同一個方塊，一個有進度條件、一個沒有，已解鎖的那個優先；沒有該進度的玩家會得到一般群組，若沒有則是原版。生物沒有進度，所以有進度條件的群組永遠不會用於 `digs` 任務，而爆炸抗性與材質的隨機結果不屬於任何玩家，取自一般群組                       |
| `becomes`     | 否   | 物件             | 無      | 一旦任何玩家獲得 `advancement`，該群組的方塊就會在整個世界範圍內變成另一種方塊：`{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`。每個已載入的區塊會立刻被掃過一遍，之後載入或生成的區塊也會在進入時被掃過，因此舊方塊就此永遠消失。替新方塊指定一個自己的群組，即可改變它的挖掘方式 |

### 分佈場

*硬度群組*

隨機取值並不是完全獨立地對每個方塊進行，否則硬與軟會變成純粹的雜訊，沒有任何形狀。`field` 決定它採取什麼形狀，而 `type` 在兩種達成方式之間選擇。

```json
{
  "field": { "type": "speckle" }
}
```

| 鍵     | 必填 | 值                    | 預設      | 作用                   |
| ------ | ---- | --------------------- | --------- | ---------------------- |
| `type` | 否   | `speckle` 或 `seeded` | `speckle` | 使用下面兩者中的哪一種 |

#### speckle

*分佈場*

每個方塊各自抽取自己的步數，相隔一個面的方塊可以把較弱的一步傳給它。這會產生密集細碎的斑點，大多是單一方塊，在它們相接處偶爾有較大的一片。它是兩者中比較接近它所借鏡的那個模組中挖掘手感的。

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| 鍵        | 必填 | 值                     | 預設                                   | 作用                                                       |
| --------- | ---- | ---------------------- | -------------------------------------- | ---------------------------------------------------------- |
| `chances` | 否   | 整數清單，單位為千分率 | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | 方塊從每一步開始的頻率，最軟的排最後。剩下的都是最硬的一步 |
| `spread`  | 否   | 0.0 到 1.0             | `0.15`                                 | 一步傳給相鄰方塊的頻率，弱一步或三步                       |

清單依由軟到硬的相反順序讀取：最後一項是最軟的檔位，第一項則比最硬的檔位高一檔。依上面的數值，各檔機率合計為千分之 190，因此每五個方塊中約有四個自身就落在最硬的檔位，鄰近方塊傳來的軟化會讓其中少數變軟，其餘的則散布在各檔之間。

#### seeded

*分佈場*

種子位於由世界與位置算出的格點上，方塊的步數取決於它離最近的種子有多近。這會產生較少、較大、較圓的團塊，彼此相連，還能長出分支。

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| 鍵         | 必填 | 值               | 預設  | 作用                       |
| ---------- | ---- | ---------------- | ----- | -------------------------- |
| `cell`     | 否   | 整數，單位為格   | `8`   | 種子相隔多遠               |
| `seeds`    | 否   | 1 到 4           | `1`   | 每個儲存格中的種子數       |
| `reach`    | 否   | 浮點數，單位為格 | `3.0` | 種子的影響範圍能延伸多遠   |
| `arms`     | 否   | 0 到 6           | `0`   | 從每個種子向外放射的分支數 |
| `armReach` | 否   | 浮點數，單位為格 | `0.0` | 分支能延伸多遠             |

省略 `arms` 時團塊是圓的。給種子加上分支會讓它變成帶有觸鬚的節，相鄰節的分支會互相伸向對方，那就成了礦脈而不是團塊。請讓 `reach` 大於 `cell` 的一半，否則團塊無法相接，你只會得到彼此分開、中間什麼也沒有的球。

### 顯示方式

*硬度群組*

倍率本身是看不見的。要讓玩家看出哪些方塊很硬，請給方塊一個方塊狀態，每個分段一個變體，權重都相同，由最硬的開始列出：

```json
{
  "variants": {
    "": [
      { "model": "mypack:block/stone_step0", "weight": 1 },
      { "model": "mypack:block/stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft 本來就會依方塊的位置挑選變體，而硬度群組把這個挑選的桶子交給它，因此材質與倍率始終一致。範例資源包的紅寶石石頭正是這樣做的。

有三件事必須正確，而且錯的時候沒有一件會自己出聲。

**剛好 `buckets` 個項目，權重全都相同。** 分段被當作清單中的位置使用，所以長度不同的清單，或權重不同的清單，會悄悄指向錯誤的材質。

**模型名稱前面要加 `block/`。** 在這個版本上，方塊狀態要寫出模型檔案的完整名稱，所以 `"model": "mypack:block/stone_step0"` 讀取的是 `models/block/stone_step0.json`；而只寫 `mypack:stone_step0` 會去找並不存在的 `models/stone_step0.json`，該項目會被默默丟棄。

**鍵要與遊戲查詢的鍵一致。** 只有一種狀態的方塊，鍵寫作 `""`，原版石頭就是這樣。帶有屬性的方塊，鍵由它的所有屬性組成，所以覆寫原木時需要 `axis=x`、`axis=y` 和 `axis=z`，各自帶一個清單。

開啟 `worldgenDebug` 後，進入世界時會對照烘焙後的模型檢查每個硬度群組，並指出方塊狀態、有多少變體留下、每個變體最後採用什麼材質，以及遊戲為此合併了哪些資源包。這是找出以上三種問題最快的方法，當覆寫共用方塊狀態改變了群組從未指定的狀態時，它也會發出警告。

### 它不涉及的範圍

*硬度群組*

只有玩家自己的挖掘會被改變。破壞方塊的機器直接讀取方塊的硬度，不受影響。玩家放置的方塊和其他方塊一樣隨機取值，因為隨機結果綁定的是位置而不是方塊，被搬到別處的方塊會改用新位置所決定的數值。

## 可堆肥物

*方塊與物品*

`<namespace>/compostables/*.json`

檔名只會出現在日誌中，沒有其他用途，因此多個檔案會疊加。

改變堆肥桶接受哪些物品，以及每個物品讓堆肥層級提升的機率。資源包可以加入自己的物品，也可以把原版的物品移除。每次讀取資源包時，載入器都會重寫堆肥桶的表，因此堆肥桶與所有放進去的東西都採用結果；移除某個資源包後，原版的表會恢復原狀。

```json
{
  "add": [
    { "item": "mypack:husk", "chance": 0.65 },
    { "item": "#minecraft:flowers", "chance": 0.65 }
  ],
  "remove": ["minecraft:poisonous_potato"],
  "requires": ["mypack"]
}
```

| 鍵             | 類型           | 預設 | 作用                                                                                                                     |
| -------------- | -------------- | ---- | ------------------------------------------------------------------------------------------------------------------------ |
| `add`          | 清單           | 無   | 要加入為可堆肥的物品。每項都是含下列鍵的物件。                                                                           |
| `add[].item`   | 物品 id 或標籤 | 無   | 寫作 `namespace:name` 的物品，或寫作 `#namespace:name` 的物品標籤。未知的物品會記錄一行，寫明檔案與 id，該項目則被略過。 |
| `add[].chance` | 數字           | 無   | 一個物品讓堆肥桶提升一級的機率，為 0 到 1。沒有機率，或機率不在 0 到 1 之間的項目，會記錄一行並略過。                    |
| `remove`       | 物品清單       | 無   | 要從表中移除的物品或 `#` 標籤，包括原版的物品。未知的物品會記錄一行並略過。                                              |
| `requires`     | 清單           | 無   | 檔案要生效，必須全部載入的資源包 id。                                                                                    |

同一個物品在兩個項目中都出現時，後讀取的那一項生效。載入時會記錄 `Loaded N compostable(s) and M compostable removal(s)`。移除檔案時，其項目會在下次讀取資源包時一併移除。

## 從草取得的種子

*方塊與物品*

`<namespace>/grass_seeds/*.json`

檔名只會出現在日誌中，沒有其他用途，因此多個檔案會疊加。

改變破壞草方塊時可掉落的種子。資源包可以把自己的種子加入清單，或把原版的種子移除。載入器會編輯 `minecraft:blocks/grass` 與 `minecraft:blocks/tall_grass` 的戰利品表：原本掉小麥種子的表，現在會從加權清單中挑選一種種子，表本身的機率、時運加成與爆炸規則仍會套用於這次挑選。若世界自己的資料包取代了某個表，該表會保留資料包寫入的內容。

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| 鍵             | 類型         | 預設 | 作用                                                                                        |
| -------------- | ------------ | ---- | ------------------------------------------------------------------------------------------- |
| `add`          | 清單         | 無   | 要加入的種子。每項都是含下列鍵的物件。                                                      |
| `add[].item`   | 物品 id      | 無   | 種子物品，寫作 `namespace:name`。未知的物品會記錄一行，寫明檔案與 id，該項目則被略過。      |
| `add[].weight` | 數字         | `10` | 此種子在清單中相對其他種子被選中的機率。原版小麥種子的權重為 10，最低為 1。                 |
| `remove`       | 物品 id 清單 | 無   | 要從清單中移除的種子物品。清單原本只有小麥種子；`remove` 若沒有任何符合項目，會記錄這件事。 |
| `requires`     | 清單         | 無   | 檔案要生效，必須全部載入的資源包 id。                                                       |

每個檔案的移除會先執行，接著才是每個檔案的加入，因此在一個檔案中移除、在另一個檔案中加入的種子會存在。每次載入時，表都會由遊戲本身重建，因此移除資源包後會恢復小麥種子。載入時會記錄 `Loaded N grass seed(s)`。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-1.md) · [下一頁 →](04-crafting-loot-and-trade.md)
