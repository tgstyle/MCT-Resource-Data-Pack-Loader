[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-1.md) · [下一頁 →](04-crafting-loot-and-trade.md)

## 物品

*方塊與物品*

`<namespace>/items/*.json`

檔案的路徑就是物品的登錄名稱，所以 `mypack/items/ruby.json` 會登錄 `mypack:ruby`。`variants` 內的鍵為該物品的中繼資料值命名，每一個的模型放在 `models/item/ruby/<key>.json`。

這裡一次列出所有鍵。實際的檔案只寫需要的那些。標示為某個類型的鍵只會被該類型讀取。

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### 物品類型

*物品*

| 類型                | 取得的內容                                                                                                |
| ------------------- | --------------------------------------------------------------------------------------------------------- |
| `basic`             | 一般物品。`type` 缺少時使用                                                                               |
| `food`              | 食用，帶有飢餓值與飽和度                                                                                  |
| `drink`             | 飲用而非食用，會歸還空容器                                                                                |
| `tool`              | 由材料製成的鎬、斧、鏟或劍                                                                                |
| `armor`             | 由材料製成的頭盔、胸甲、護腿或靴子                                                                        |
| `seed`              | 種下你的某種農作物                                                                                        |
| `potion`            | 使用時施加你的藥水效果                                                                                    |
| `portway`           | 前往傳送通道：開啟列出所有站點的選單，或前往已綁定的那個。見[傳送通道](03-blocks-and-items-1.md#傳送通道) |
| `potion_bottle`     | 存放你的藥水類型，並顯示在創造模式分頁中                                                                  |
| `container_upgrade` | 把已放置的容器變成更大的容器，並保留其中的內容。見[升級容器](03-blocks-and-items-1.md#升級容器)           |
| `rocket`            | 在發射台上放置你的 Galacticraft 火箭變體                                                                  |
| `record`            | 放入播放器中播放的音樂唱片。其 `jukebox` 物件見下文                                                       |
| `bow`               | 具有自己的耐久度、修復物品、箭傷害、箭速、拉弓時間與散布的弓。其鍵值見下方                                |

`potion_bottle` 以 `potionTypes` 列出它能存放的內容，這是藥水類型名稱的陣列，例如 `["mypack:ruby_tonic"]`。清單為空的會什麼都不登錄，日誌會說明。

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| 鍵          | 作用                                                                                                      |
| ----------- | --------------------------------------------------------------------------------------------------------- |
| `splash`    | 物品名稱，例如另一個 `potion_bottle` 或 `minecraft:splash_potion`。釀造台中的火藥會把此瓶變成它。預設為無 |
| `lingering` | 龍息會把 `splash` 形式變成的物品名稱，因此需要 `splash`。預設為無                                         |

`rocket` 以 `rocket` 指定它放置的實體變體。它需要 Galacticraft，沒有它或沒有 `rocket` 時什麼都不登錄，日誌會說明。見實體變體下的 Galacticraft 火箭。

`record` 是一張音樂唱片。其 `jukebox` 物件指定歌曲名稱，以及它在播放器中的行為。

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| 鍵                   | 必填 | 值             | 預設             | 作用                                                                                                                                  |
| -------------------- | ---- | -------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | 是   | 音效 id        | 無               | 播放器播放的歌曲。沒有它時會記錄錯誤，且該物品不會登錄                                                                                |
| `jukebox.ticks`      | 否   | 整數，1 或以上 | 歌曲不會自行結束 | 歌曲的長度，以刻為單位。1.12.2 忽略此鍵，因為 1.12.2 的播放器不會自行結束歌曲                                                         |
| `jukebox.comparator` | 否   | 0 到 15        | 見下文           | 比較器從放有此唱片的播放器讀取的等級。省略時，1.12.2 保留原版等級，1.20.1 及之後的版本為 1。超出 0 到 15 的值會記錄於日誌，並視為省略 |

`bow` 是你自己的弓。所有鍵都是選填的，全部不設時即為原版的弓。

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| 鍵           | 必填 | 值                         | 預設   | 作用                                                                                                |
| ------------ | ---- | -------------------------- | ------ | --------------------------------------------------------------------------------------------------- |
| `durability` | 否   | 整數，0 以上               | `384`  | 射出幾次後損壞。`0` 永不磨損                                                                        |
| `repair`     | 否   | 物品 id，或 `#` 加礦石名稱 | 無     | 在鐵砧中修復它的物品。像 `#gemRuby` 這樣的礦石名稱，會接受任何帶有該礦石辭典名稱的物品              |
| `damage`     | 否   | 浮點數，0 以上             | `1.0`  | 乘上箭的基礎傷害。力量附魔照原版加在其上                                                            |
| `velocity`   | 否   | 浮點數，0 以上             | `1.0`  | 乘上箭的速度。箭越快也打得越重，與原版相同                                                          |
| `drawTime`   | 否   | 浮點數，0.05 以上          | `1.0`  | 縮放完整拉弓所需的 20 刻。`0.5` 會在 10 刻內拉滿。拉弓動畫隨之調整，因此模型的 `pull` 值仍為 0 到 1 |
| `inaccuracy` | 否   | 浮點數，0 以上             | `1.0`  | 箭偏離的程度。`0` 為直線飛行                                                                        |
| `ammo`       | 否   | 物品 id 清單               | 任何箭 | 只有這些物品能裝填此弓。非箭物品會發射一般箭，並以一般箭的形式被撿起                                |

套用在其他類型物品上的弓用鍵會被記錄並忽略。模型由你決定：照原版弓的模型那樣，加上常見的 `pull` 和 `pulling` 覆寫。

帶有 `locates` 的一般物品就是定位指南針。右鍵會尋找該名稱最近的地點並讓物品指向那裡，持有者會得知指針停在了哪裡。名稱可以是像 `Village` 這樣的原版結構、像 `minecraft:river` 這樣的生物群系 ID，或用 `locateAs` 註冊的名稱。該物品的堆疊上限為 1，`cooldown` 決定它在多長時間內拒絕再次搜尋。

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

目標儲存在物品堆中，因此物品會一直指向它，直到下一次右鍵，在其他維度則會旋轉。指針由物品自己的模型繪製，使用與原版指南針相同的 `angle` 覆寫，每幀一項：

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

帶有 `sleepingBag` 的一般物品就是睡袋。夜裡對實心方塊的頂面按右鍵，持有者會躺在上方的方塊上。使用條件與床相同：必須是夜晚、所在維度允許睡覺，且八格內沒有敵對生物。所有玩家都入睡時會跳過夜晚，與床一樣。醒來不會改變重生點，睡袋也會留在物品欄中。`cooldown` 可避免它被連續使用。

### 物品檔案鍵

*物品*

`<namespace>/items/*.json`

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

以 `#` 開頭的 `locates` 名稱是標籤，但本版本沒有結構標籤，因此該物品會在沒有 `locates` 的情況下註冊，並在日誌中說明。

| 鍵                    | 必填              | 值                                                           | 預設                 | 作用                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------- | ----------------- | ------------------------------------------------------------ | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | 是                | 變體名稱對應變體的物件                                       |                      | 每個中繼資料值一個項目。鍵在方塊狀態、模型路徑與語言鍵中為該值命名。登錄名稱來自檔案自己的路徑                                                                                                                                                                                                                                                                                                                                  |
| `type`                | 否                | 上述類型之一                                                 | `basic`              | 物品採用的類型                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `creativeTab`         | 否                | 分頁名稱                                                     | 無                   | 它出現的分頁                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `material`            | tool、armor       | 材料名稱                                                     | 無                   | 它由你的哪種材料製成                                                                                                                                                                                                                                                                                                                                                                                                            |
| `toolClass`           | 工具              | `pickaxe`、`axe`、`shovel`、`sword`、`hoe`                   | 無                   | 這是哪種工具。`hoe` 是以該材質製作的原版鋤：它會像遊戲中的鋤一樣耕地，且 `attackSpeed` 不適用於它                                                                                                                                                                                                                                                                                                                               |
| `durability`          | 弓                | 整數，0 以上                                                 | `384`                | 弓損壞前可射的次數。見[物品類型](#物品類型)                                                                                                                                                                                                                                                                                                                                                                                     |
| `repair`              | 弓                | 物品 ID 或 `#` 礦物辭典名稱                                  | 無                   | 可修復弓的物品。見[物品類型](#物品類型)                                                                                                                                                                                                                                                                                                                                                                                         |
| `damage`              | 弓                | 浮點數                                                       | `1.0`                | 乘以箭的傷害。見[物品類型](#物品類型)                                                                                                                                                                                                                                                                                                                                                                                           |
| `velocity`            | 弓                | 浮點數                                                       | `1.0`                | 乘以箭的速度。見[物品類型](#物品類型)                                                                                                                                                                                                                                                                                                                                                                                           |
| `drawTime`            | 弓                | 浮點數                                                       | `1.0`                | 縮放滿拉時間。見[物品類型](#物品類型)                                                                                                                                                                                                                                                                                                                                                                                           |
| `inaccuracy`          | 弓                | 浮點數                                                       | `1.0`                | 箭偏離目標的程度。見[物品類型](#物品類型)                                                                                                                                                                                                                                                                                                                                                                                       |
| `ammo`                | 弓                | 物品 ID 清單                                                 | 任何箭               | 可裝填弓的物品。見[物品類型](#物品類型)                                                                                                                                                                                                                                                                                                                                                                                         |
| `slot`                | armor             | `head`、`chest`、`legs`、`feet`                              | 無                   | 穿戴的位置。`helmet`、`chestplate`、`leggings` 與 `boots` 也可用                                                                                                                                                                                                                                                                                                                                                                |
| `eat`                 | 食物              | 布林值                                                       | `false`              | `true`：使用食用動畫。`false`：沒有食用動畫                                                                                                                                                                                                                                                                                                                                                                                     |
| `alwaysEdible`        | 食物              | 布林值                                                       | `false`              | `true`：飢餓值已滿時也能食用。`false`：只有飢餓時才能食用，與原版相同                                                                                                                                                                                                                                                                                                                                                           |
| `useDuration`         | drink、potion     | 整數，單位為刻                                               | `32`                 | 對 `drink` 與 `potion` 而言，是喝下它所需的時間，單位為刻（20 刻 = 1 秒）。其他類型會忽略它                                                                                                                                                                                                                                                                                                                                     |
| `attackReach`         | 否                | 浮點數，格                                                   | `3.0`                | 用主手物品攻擊時能打到的距離。對生物按右鍵時同樣適用。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                       |
| `sweep`               | 否                | 物件                                                         | 無                   | 同時傷害滿力度一擊周圍的其他生物。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                                           |
| `combo`               | 否                | 物件                                                         | 無                   | 間隔不超過 `window` 刻的連續攻擊依序走過 `steps`。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                           |
| `fireSeconds`         | 否                | 整數，0 或更大                                               | `0`                  | 命中的攻擊會讓目標著火，持續指定的秒數。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                                     |
| `fireSkips`           | 否                | 實體 ID 或種類列表                                           | 無                   | 命中時不會使其著火的生物，例如 `finisher` 已處理的那些。見[武器](#武器)                                                                                                                                                                                                                                                                                                                                                         |
| `finisher`            | 否                | 物件                                                         | 無                   | 對列出的生物追加的一次補刀，在遊戲自身的攻擊之後、刻結束時造成。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                             |
| `chargeLeap`          | 否                | 物件                                                         | 無                   | 按住使用鍵再放開，會把玩家彈射出去。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                                         |
| `landingSlam`         | 否                | 物件                                                         | 無                   | 在空中滯留夠久後落地會造成傷害，並影響附近所有東西。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                         |
| `fallImmune`          | 否                | 布林值                                                       | `false`              | 僅限盔甲。在 `feet` 部位設為 `true`：穿戴者不會受到墜落傷害。其他欄位或其他類型會記錄錯誤，且忽略此鍵                                                                                                                                                                                                                                                                                                                           |
| `explosionResistance` | 否                | 浮點數，0 到 1                                               | `0`                  | 僅限盔甲。扣除的爆炸傷害比例，`0.1` 即百分之十。在所有穿戴的部位上加總，上限為 `1`。在盔甲點數計算之前扣除                                                                                                                                                                                                                                                                                                                      |
| `knockbackResistance` | 否                | 浮點數，0 到 1                                               | `0`                  | 僅限盔甲。穿戴在自身槽位時增加的擊退抗性，`0.6` 即百分之六十，`1` 則完全不擊退。會加到穿戴者原有的一般擊退抗性上，脫下後即失效                                                                                                                                                                                                                                                                                                  |
| `attractItems`        | 否                | 物件                                                         | 無                   | 每刻將掉落物拉向持有者：裝備在身上時拉動護甲，主手持其他物品時拉動該物品。見下文                                                                                                                                                                                                                                                                                                                                                |
| `heldSound`           | 否                | 聲音名稱                                                     | 無                   | 玩家任一隻手拿著物品時為其循環播放的聲音，例如光劍的嗡鳴，換下或收起物品後立即停止。只有持有者聽得到，音量全開且沒有方向。除了指明檔案的項目外，`sounds.json` 不需要其他項目                                                                                                                                                                                                                                                    |
| `onHit`               | 否                | 物件陣列                                                     | 無                   | 每一項都會在攻擊命中時套用藥水效果與/或範圍傷害。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                            |
| `unbreakable`         | 否                | `true` 或 `false`                                            | `false`              | 此物品不會耗損，也不顯示耐久條                                                                                                                                                                                                                                                                                                                                                                                                  |
| `noBlockBreak`        | 否                | `true` 或 `false`                                            | `false`              | 主手持此物品揮動時不會破壞方塊，與創造模式的劍相同                                                                                                                                                                                                                                                                                                                                                                              |
| `attackSpeed`         | 否                | 浮點數                                                       | 依工具類別而定       | 對 `tool` 而言是攻擊速度屬性，劍為 `-2.4`                                                                                                                                                                                                                                                                                                                                                                                       |
| `cooldown`            | 否                | 整數，單位為刻                                               | `0`                  | 對 `food`、`drink` 與 `potion` 而言，是物品被消耗後拒絕再次使用的時間，消耗後才執行 `runs` 與 `script`；對有 `rolls` 的物品而言，是兩次擲出之間的間隔；對有 `runs` 的物品而言，是下一次右鍵前需等待的時間，以原版物品冷卻的扇形掃過顯示                                                                                                                                                                                         |
| `container`           | food, drink       | 物品名稱                                                     | 無                   | 留下的容器，例如瓶子或碗，在堆疊中最後一個物品被消耗時交還給持有者                                                                                                                                                                                                                                                                                                                                                              |
| `crop`                | seed              | 方塊名稱                                                     | 無                   | 它種下的農作物                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `soil`                | seed              | 方塊名稱                                                     | `minecraft:farmland` | 可以種在什麼上面                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`             | portway           | 物件                                                         | 無                   | 傳送物品的設定：適用於一次傳送的[傳送通道鍵](03-blocks-and-items-1.md#傳送通道)，加上 `consume` 與 `bind`。見[傳送物品](03-blocks-and-items-1.md#傳送物品)                                                                                                                                                                                                                                                                      |
| `upgrade`             | container_upgrade | 物件                                                         | 無                   | 容器升級物品的設定：`paths`、`consume` 與 `unopenedLoot`。見[升級容器](03-blocks-and-items-1.md#升級容器)                                                                                                                                                                                                                                                                                                                       |
| `rocket`              | rocket            | `namespace:name`                                             | 無                   | 它放置的實體變體                                                                                                                                                                                                                                                                                                                                                                                                                |
| `rolls`               | 否                | `coin`、`d6`、`2d6+1`、骰子或牌組                            | 無                   | 對一般物品而言，右鍵會像 `/rdplserver game` 一樣擲出，並通知資源包的預設對象。見[骰子與牌組](08-game-modes.md#骰子與牌組)                                                                                                                                                                                                                                                                                                       |
| `rollStore`           | 否                | 目標名稱                                                     | 無                   | 用於帶 `rolls` 的物品：每次使用時，把擲骰總和作為持有者的分數記入這個計分板目標。目標不存在時，擲骰會被拒絕並在聊天中提示一行                                                                                                                                                                                                                                                                                                   |
| `bauble`              | 否                | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | 無                   | 物品可配戴的 Baubles 欄位，適用於任何類型的物品。未安裝 Baubles 時會被忽略                                                                                                                                                                                                                                                                                                                                                      |
| `wornEffects`         | 否                | 效果清單                                                     | 無                   | 物品位於其 Baubles 欄位期間持續作用於配戴者的藥水效果，寫作 `potion`、`amplifier`、`ambient` 與 `showParticles`                                                                                                                                                                                                                                                                                                                 |
| `wornAttributes`      | 否                | 屬性修改清單                                                 | 無                   | 物品位於其 Baubles 欄位期間持續作用於配戴者的屬性修改，寫作 `attribute`、`amount` 與 `operation`                                                                                                                                                                                                                                                                                                                                |
| `locates`             | 否                | `Village`, `minecraft:river`                                 | 無                   | 對一般物品而言，右鍵會尋找該名稱最近的地點，並像指南針一樣讓物品指向那裡。名稱可以是原版結構或生物群系，也可以是用 `locateAs` 註冊的名稱。該物品的堆疊上限為 1。請參閱上方的定位指南針段落                                                                                                                                                                                                                                      |
| `locatesEye`          | 否                | 布林值                                                       | `false`              | `true`：對可以 `locates` 的物品，右鍵找到地點時，還會從持有者處朝該地點拋出一顆末影之眼，飛行方式與原版末影之眼相同                                                                                                                                                                                                                                                                                                             |
| `locatesSound`        | 否                | 音效事件 ID                                                  | 無                   | 對可以 `locates` 的物品，每次右鍵時播放給持有者的聲音，例如 `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                  |
| `locatesRange`        | 否                | 整數，格                                                     | `0`                  | 對於具有 `locates` 功能的物品，地點與持有者之間的水平距離上限。超過此距離的地點會被視為找不到。`0` 代表不設上限                                                                                                                                                                                                                                                                                                                 |
| `passesTurn`          | 否                | 布林值                                                       | `false`              | 對一般物品而言，右鍵會像 `/rdplserver game pass` 一樣跳過持有者的回合。見[輪流行動](08-game-modes.md#輪流行動)                                                                                                                                                                                                                                                                                                                  |
| `sleepingBag`         | 否                | 布林值                                                       | `false`              | `true`：對一般物品而言，右鍵點在方塊頂面上時，持有者會躺下睡覺，像床一樣跳過夜晚。它不會設定重生點，也不會被用掉。只在允許睡覺的地方有效。與 `locates`、`rolls` 或 `passesTurn` 一起設定時會被忽略。`false`：右鍵不會讓持有者躺下                                                                                                                                                                                               |
| `firework`            | 否                | 物件                                                         | 無                   | 對任何類型的物品，右鍵會發射或引爆煙火。見[煙火](#煙火)                                                                                                                                                                                                                                                                                                                                                                         |
| `runs`                | 否                | 函數 ID                                                      | 無                   | 右鍵（空中或方塊上皆可）時，以持有者的身分並在其位置、於伺服器上執行此函數。適用於一般物品；若物品有 `rolls`、`locates`、`passesTurn` 或 `sleepingBag`，則在其固定用途之後執行。工具、護甲與容器物品保留各自的右鍵行為。食物、飲料或藥水物品在被消耗後執行，且傳回 `"cancel"` 的腳本會跳過冷卻。沒有任何整合包提供的函數會記錄於日誌，且不執行任何內容。沒有 `runs` 時，右鍵的行為與以前相同                                    |
| `script`              | 否                | 文字                                                         | 無                   | 右鍵時執行的腳本，見[腳本](09-control-1.md#腳本)。可與 `runs` 同時設定。結果為 `"cancel"` 的腳本會略過物品的冷卻                                                                                                                                                                                                                                                                                                                |
| `needs`               | 否                | 物件                                                         | 無                   | 玩家必須符合的條件，才能使用此物品。不符合的玩家無法以此物品右鍵或攻擊，並會被告知目前還不能使用。鍵為 `advancement` 與閘門 `unlock` 的持久條件鍵：`team`、`notTeam`、`anyTeam`、`tag`、搭配 `scoreAtLeast` 的 `objective`，以及 `scoreOf`。見上方範例                                                                                                                                                                          |
| `scriptFile`          | 否                | 路徑                                                         | 無                   | 同上，但為 `scripts/` 下以 `.js` 結尾的路徑，見[腳本](09-control-1.md#腳本)                                                                                                                                                                                                                                                                                                                                                     |
| `requires`            | 否                | 模組 id 或資源包命名空間清單                                 | 無                   | 除非全部存在，否則略過此檔案                                                                                                                                                                                                                                                                                                                                                                                                    |
| `weight`              | 否                | 0 或更大的數字                                               | 無                   | 該物品（若為方塊則為其物品）的攜帶重量，單位與重量檔案相同。優先於所有重量檔案項目。見[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                                                                                                        |
| `fireResistant`       | 否                | 布林值                                                       | `false`              | `true`：掉落的物品不會在火焰或岩漿中燒毀                                                                                                                                                                                                                                                                                                                                                                                        |
| `rarity`              | 否                | `common`、`uncommon`、`rare`、`epic` 或聊天顏色              | `common`             | 設定物品的稀有度，會影響名稱的顏色。`gold` 或 `dark_purple` 之類的顏色也可以。它優先於所有變體自己的 `rarity`。無法辨識的名稱會記錄錯誤，物品變成 `common`                                                                                                                                                                                                                                                                      |
| `rarityWhen`          | 否                | 物件清單                                                     | 無                   | 依堆疊而定的稀有度。每個項目都有 `rarity`（寫法同上），以及 `nbt`（堆疊的資料必須包含的 SNBT）、`damage`（堆疊的中繼資料），或兩者皆有。第一個符合的項目獲勝，並優先於 `rarity`                                                                                                                                                                                                                                                 |
| `glint`               | 否                | 布林值                                                       | 不變                 | `true`：物品一律顯示附魔光效。`false`：即使有附魔，也一律不顯示                                                                                                                                                                                                                                                                                                                                                                 |
| `enchantability`      | 否                | 整數，0 以上                                                 | 不變                 | 附魔台為此物品提供的附魔品質，適用於任何類型的物品。金為 22                                                                                                                                                                                                                                                                                                                                                                     |
| `full3d`              | 否                | 布林值                                                       | 不變                 | `true`：像工具或劍一樣持握。`false`：像一般物品一樣持握                                                                                                                                                                                                                                                                                                                                                                         |
| `attributes`          | 否                | 物件                                                         | 無                   | 加在物品自身屬性上的屬性修飾符，例如 `{"generic.attackDamage": 4}`。完整格式 `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` 還可以設定 `operation`（`0` 到 `2`）與 `slot`：`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`。沒有指定 `slot` 時，使用物品原本的槽位：盔甲用其盔甲槽位，盾牌用副手，其他用主手。修飾符會加在物品自身的數值上，所以帶有 `+4` 攻擊傷害的鐵劍顯示為 `1 + 5 + 4 = 10` |
| `repair`              | 否                | `false`，或物品 id、`ns:id:meta`、`#ore` 或 `*`              | 無                   | `false` 會拒絕鐵砧修復，但兩個相同的物品仍可以合併。字串是修復此物品的材料，費用與原版相同。`true` 或空字串會記錄錯誤，並保留原本的修復設定。物品自己的 `repair` 優先於任何鐵砧規則檔案，且鐵砧開關關閉時仍然有效。在 `bow` 上，字串仍是弓自己的修復材料，與以前相同                                                                                                                                                            |

`attractItems` 接受 `radius`（單位為格，`4.0`，範圍 0.5 到 32），以及 `strength`（每刻將掉落物推向你的力道，單位為每刻平方格，`0.004`，範圍 0.0001 到 0.2；重力為 0.04）。尚無法撿起的物品不受影響。兩個帶有 `attractItems` 的物品會各自拉動，因此效果疊加。鍵設定的值超出範圍時，日誌會記錄錯誤並使用預設值。

### 煙火

*物品*

任何物品，無論其 `type` 是什麼，只要帶有 `firework` 物件，右鍵就會發射火箭。火箭是原版的，所以它的飛行、原版爆炸與傷害都照常運作，物品自己的粒子爆發則疊加在其上。

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| 鍵           | 必填 | 值                       | 預設值   | 作用                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | ---- | ------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | 否   | 物件                     | 無       | 右鍵使用該物品會發射或引爆煙火                                                                                                                                                                                                                                                                                                                                       |
| `replaceUse` | 否   | 布林值                   | `false`  | `false`：自帶右鍵功能的物品（食物、飲品、工具、`rolls`、`locates` 等）保留原功能，煙火只在潛行時發射。沒有自帶用途的物品，一般點擊即發射。`true`：一般點擊總是發射，物品自帶的用途遺失                                                                                                                                                                               |
| `mode`       | 否   | `launch` 或 `burst`      | `launch` | `launch`：火箭依 `flight` 升空後爆炸。`burst`：火箭在目標處立即爆炸                                                                                                                                                                                                                                                                                                  |
| `on`         | 否   | `block`、`air` 或 `both` | `block`  | `block`：右鍵方塊，火箭像原版那樣立在被點擊的面上。`air`：在空中右鍵，火箭從視線方向 2 格處出發。`both`：兩者皆可                                                                                                                                                                                                                                                    |
| `flight`     | 否   | 整數 `0` 到 `3`          | `1`      | 飛行時間與原版相同，`1` 約為一秒                                                                                                                                                                                                                                                                                                                                     |
| `consume`    | 否   | 布林值                   | `true`   | `true`：每次發射消耗一個物品，創造模式從不消耗。`false`：不消耗物品                                                                                                                                                                                                                                                                                                  |
| `dispense`   | 否   | 布林值                   | `true`   | `true`：發射器把該物品當作火箭發射：`launch` 從它朝向的一側發射，`burst` 在前方方塊處爆炸。`false`：發射器照舊把物品丟出，與沒有 `firework` 時相同                                                                                                                                                                                                                   |
| `explosions` | 否   | 清單                     | 無       | 原版爆炸，每項使用下面的鍵。空清單表示沒有原版爆炸，也沒有原版傷害                                                                                                                                                                                                                                                                                                   |
| `detonate`   | 否   | 函數 id 或物件           | 無       | 每次引爆時在伺服器上、於火箭的位置執行的函數。同一時刻會觸發 `firework_burst` 腳本事件。沒有任何整合包提供的函數會記入日誌，且不執行任何內容。物件形式可接受 `runs`、`script` 或 `scriptFile`、`args` 與 `include`，皆為選填，見[任何定義中的腳本](09-control-1.md#任何定義中的腳本)。先執行函數，再執行腳本，並綁定 `pos`。腳本失敗時會記入日誌，且不會改變任何內容 |
| `burst`      | 否   | 物件或物件清單           | 無       | 物品自己的爆發：火箭引爆時從其位置拋出的物品粒子。單一物件視為只有一項的清單                                                                                                                                                                                                                                                                                         |

**`explosions` 項目的鍵**

| 鍵                 | 必填 | 值                                                       | 預設值                     | 作用                                          |
| ------------------ | ---- | -------------------------------------------------------- | -------------------------- | --------------------------------------------- |
| `shape`            | 否   | `small_ball`、`large_ball`、`star`、`creeper` 或 `burst` | `small_ball`               | 該次爆炸的原版形狀                            |
| `colors`、`fade`   | 否   | 十六進位顏色清單                                         | `colors` 為白色，`fade` 無 | 顏色以及漸變到的顏色，與原版染料相同          |
| `trail`、`twinkle` | 否   | 布林值                                                   | `false`                    | `true`：加入原版的拖尾與閃爍。`false`：都不加 |

**`burst` 項目的鍵**

| 鍵         | 必填                      | 值                                       | 預設值                              | 作用                                                                                                                                                                                                           |
| ---------- | ------------------------- | ---------------------------------------- | ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | 未設 `texture` 時必填     | 物品名稱                                 | 無                                  | 粒子顯示其圖示的物品。未設 `texture` 且缺少此項時，該項目會被略過，並在日誌裡報錯                                                                                                                              |
| `texture`  | 否                        | 材質路徑                                 | 無                                  | 以材質而非物品繪製的粒子：`mypack:particle/popcorn` 即 `assets/mypack/textures/particle/popcorn.png`。客戶端需安裝 RDPL，沒有它的客戶端看不到此項目的粒子。同時設定 `particle` 與 `texture` 時，使用 `texture` |
| `count`    | 否                        | 整數 `1` 到 `200`                        | `40`                                | 粒子數量                                                                                                                                                                                                       |
| `speed`    | 否                        | 浮點數                                   | `0.3`                               | 粒子速度，單位為格每 tick                                                                                                                                                                                      |
| `pattern`  | 否                        | `sphere`、`ring`、`fountain` 或 `points` | `sphere`                            | `sphere`：各個方向。`ring`：水平的平面圓環。`fountain`：向上的錐形。`points`：使用 `points` 清單                                                                                                               |
| `points`   | 使用 `pattern: points` 時 | `[x, y, z]` 的清單                       | 無                                  | 每個點一個粒子，沿該方向拋出，並依 `speed` 縮放。`count` 被忽略。沒有可用的點時該項目會被略過                                                                                                                  |
| `spread`   | 否                        | 浮點數 `0` 到 `1`                        | `0`                                 | 加到每個方向上的隨機抖動                                                                                                                                                                                       |
| `delay`    | 否                        | 整數 `0` 到 `40`                         | `0`                                 | 該項目在引爆後多少 tick 觸發，位置為火箭爆炸處                                                                                                                                                                 |
| `sound`    | 否                        | 音效名稱                                 | `explosions` 為空時為爆炸聲，否則無 | 伺服器在引爆處播放的音效。原版爆炸自帶它自己的音效                                                                                                                                                             |

**任何形狀都是資料。** `points` 圖案採用你寫下的方向，所以愛心、字母或一圈玉米粒都不需要程式碼。形狀需要多少項目就給多少，並用 `delay` 讓它們一個接一個地繪出。

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**製作煙火**

整合包可以把火箭與星星各自定義為合成配方。這些配方是動態的，因此兩者都不會出現在配方書或 JEI 中。合成出的火箭會以其格子中的飛行力與原版爆炸效果發射，而不使用物品 `firework` 物件中的 `flight` 與 `explosions`；其自身的 `burst` 項目仍取自該物件。沒有星星的合成火箭不含原版爆炸效果，也不會加入 `explosions`，與原版相同。

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**煙火火箭配方的鍵**

| 鍵          | 必填 | 值                                       | 預設值                          | 作用                                                                                                   |
| ----------- | ---- | ---------------------------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------ |
| `type`      | 是   | `resourcedatapackloader:firework_rocket` | 無                              | 配方類型                                                                                               |
| `result`    | 否   | 含 `item` 與 `count` 的物件              | `minecraft:fireworks`，數量 `3` | 合成的火箭                                                                                             |
| `paper`     | 否   | 物件                                     | `minecraft:paper`               | 格子中所用的紙，僅限一張                                                                               |
| `powder`    | 否   | 物件                                     | `minecraft:gunpowder`           | 飛行力：格子中火藥的數量，從 `1` 到 `maxPowder`                                                        |
| `star`      | 否   | 物件                                     | `minecraft:firework_charge`     | 格子中每個星星都會依其 `Explosion` 加入原版爆炸效果，沒有 `Explosion` 的星星則不加入任何效果。數量不限 |
| `maxPowder` | 否   | 整數，`1` 到 `3`                         | `3`                             | 格子最多可放的火藥數量                                                                                 |

**煙火之星配方的鍵**

| 鍵                    | 必填 | 值                                                       | 預設值                                                         | 作用                                                                                       |
| --------------------- | ---- | -------------------------------------------------------- | -------------------------------------------------------------- | ------------------------------------------------------------------------------------------ |
| `type`                | 是   | `resourcedatapackloader:firework_star`                   | 無                                                             | 配方類型                                                                                   |
| `result`              | 否   | 含 `item` 與 `count` 的物件                              | `minecraft:firework_charge`，數量 `1`                          | 合成的星星                                                                                 |
| `powder`              | 否   | 物件                                                     | `minecraft:gunpowder`                                          | 格子中恰有一個時會製作新的星星。沒有時，格子會讓結果物品的一顆星星褪色，其染料成為褪色顏色 |
| `shapes`              | 否   | 含 `ingredient` 與 `shape` 的物件列表                    | 火焰彈 `large_ball`、金粒 `star`、頭顱 `creeper`、羽毛 `burst` | 形狀。列出的 `shapes` 會取代原版清單。格子中最多一個形狀物品                               |
| `shapes[].ingredient` | 是   | 物件                                                     | 無                                                             | 提供形狀的物品                                                                             |
| `shapes[].shape`      | 是   | `small_ball`、`large_ball`、`star`、`creeper` 或 `burst` | 無                                                             | 所提供的原版形狀                                                                           |
| `flicker`             | 否   | 物件                                                     | `minecraft:glowstone_dust`                                     | 加入原版的閃爍效果。格子中最多一個                                                         |
| `trail`               | 否   | 物件                                                     | `minecraft:diamond`                                            | 加入原版的尾跡效果。格子中最多一個                                                         |

格子中的染料決定顏色，與原版相同。整合包的星星物品會顯示與原版星星相同的顏色與形狀提示。若某個材料符合兩個鍵，例如同時也是星星的火藥，則會符合最先檢查的那個鍵，因此火藥與星星的材料重疊時不受支援。

**觸發方式是右鍵。** 投擲與攻擊不是觸發方式，因為沒有物品鍵能表示它們。`cooldown` 是一般的物品鍵，在發射後套用。帶 `explosions` 的火箭對附近生物造成的傷害與原版火箭完全相同，清單為空時不造成傷害。鞘翅加速不在涵蓋範圍內。

### 衍生物品

*物品*

`<namespace>/items/*.json`

衍生物品是一個獨立的真正物品，其行為取自另一個物品。用 `item` 指定基礎物品，寫法與實體變體用 `entity` 指定基礎實體相同：該檔案會得到基礎物品的類別和欄位的一份複本，並以自己的登錄名稱登錄。基礎物品保持不變。之後可以用 `set` 修改欄位，用 `returns` 讓方法回傳固定值，並用 `addTo` 把該物品加入模組的某個集合。以方塊物品為基礎時會記錄日誌並略過：請用衍生方塊複製該方塊，見下方。該物品的模型與其他物品一樣，取自 `assets/<ns>/models/item/<name>.json`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| 鍵            | 必填 | 值                                 | 預設值 | 作用                                                                                                      |
| ------------- | ---- | ---------------------------------- | ------ | --------------------------------------------------------------------------------------------------------- |
| `item`        | 是   | `<mod>:<item>`                     |        | 要複製的物品。衍生物品載入時它必須已經登錄，因此對於提供它的模組請使用 `requires`                         |
| `set`         | 否   | 點分欄位路徑到值的物件             | 無     | 寫入複本的欄位。見下方的 `set`                                                                            |
| `returns`     | 否   | 方法名稱到常數的物件               | 無     | 讓複本的方法回傳一個常數。見下方的 `returns`                                                              |
| `calls`       | 否   | 方法名稱到腳本的物件               | 無     | 遊戲呼叫該方法時執行腳本。見下方的 `calls`                                                                |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 無     | 把新物品加入另一個類別的靜態集合。見下方的 `addTo`                                                        |
| `name`        | 否   | 文字                               | 無     | 顯示名稱，與實體變體相同。`returns` 中針對 `getItemStackDisplayName` 的設定優先於它，並會在日誌中給出警告 |
| `creativeTab` | 否   | 分頁名稱                           | 無     | 它出現在哪個分頁中                                                                                        |
| `requires`    | 否   | 模組 ID 的陣列                     | 無     | 列出的模組未載入時，該物品會被略過                                                                        |
| `inherits`    | 否   | 父物品檔案                         | 無     | 繼承父層的鍵。子層的 `set` 會整體取代父層的 `set`，而不是合併                                             |

這些鍵在衍生物品上保持其通常的含義：`bauble`、`wornEffects`、`wornAttributes`、`attackReach`、`sweep`、`combo`、`fireSeconds`、`fireSkips`、`onHit`、`unbreakable`、`noBlockBreak`、`finisher`、`landingSlam`、`cooldown`、`firework`、`runs`、`script`、`scriptFile` 與 `needs`。衍生物品若有 `cooldown`、`firework`、`runs`、`script`、`scriptFile` 或 `needs`，會在基礎物品自身的用途之後，於空中或方塊上右鍵時執行它們；傳回 `"cancel"` 的腳本會跳過冷卻。

以下鍵在衍生物品上不起作用，因為它們屬於複本所沒有的 RDPL 物品類別。每個出現的鍵都會記錄一次日誌並被忽略：`type`、`variants`、`rolls`、`rollStore`、`locates`、`sleepingBag`、`container`、`containerItem`、`upgrade`、`portway`、`eat`、`alwaysEdible`、`useDuration`、`material`、`toolClass`、`slot`、`crop`、`soil`、`potionTypes`、`attackSpeed`、`rocket` 與 `passesTurn`。它們的效果（如果有）已在基礎物品中，或者你可以用 `set` 與 `returns` 自行撰寫。

#### 欄位與方法的命名

欄位和方法使用可讀的原版名稱來撰寫，而不是混淆後的名稱：`maxDamage`、`efficiency`、`getRarity`。系統先在基礎物品的類別中尋找該名稱，然後依序在其上層的每個父類別中尋找，並使用第一個符合的項目。

有多個參數列表的方法，必須在括號中寫明參數型別，使用簡單類別名稱且不加空格：`getItemStackDisplayName(ItemStack)`，兩個參數則寫作 `name(type,type)`。如果只有一個方法使用該名稱，直接寫名稱即可。名稱有歧義時，日誌會列出所有可選項。與任何方法都不符的名稱會記錄日誌，並略過該項目。

#### `set`

`set` 是一個物件，鍵為點分的欄位路徑，值為要寫入的數值。`"maxDamage": 2000` 會在複本上寫入欄位 `maxDamage`。`"toolMaterial.enchantability": 30` 會進入 `toolMaterial` 所持有的物件並在其中寫入。靜態欄位永遠不會被寫入，因為那樣所有物品都會共用這項改動。

| JSON 值            | 欄位型別                                          | 說明                                               |
| ------------------ | ------------------------------------------------- | -------------------------------------------------- |
| 數字               | `int`、`long`、`short`、`byte`、`float`、`double` | 整數型別只接受整數，且值必須在該型別的範圍內       |
| `true`、`false`    | `boolean`                                         |                                                    |
| 字串               | `String`、`char`                                  | `char` 接受只含一個字元的字串                      |
| 字串               | 列舉                                              | 常數名稱，大小寫皆可                               |
| 字串               | `ResourceLocation`                                | `mod:name`                                         |
| 字串               | `ItemStack`                                       | 以資源包其他地方撰寫堆疊的方式來寫。不能為空       |
| 字串               | 登錄項目，如 `Item`、`Block`、`Potion`            | 登錄名稱。必須已經登錄                             |
| 陣列               | 陣列，或 `List`、`Set`、`Collection`              | 每個元素都遵循本表。集合欄位會被整體取代，從不附加 |
| 物件               | 其他任何物件                                      | 巢狀物件，見下文                                   |
| 字串 `<ns>:<item>` | 其他任何物件                                      | 重用該衍生物品在同一路徑上建立的物件，見下文       |

**巢狀物件。** `set` 下的 JSON 物件與檔案本身有相同的三個鍵：`set`、`returns` 和 `addTo`。它修改的是欄位所持物件的一份複本，因此基礎物品以及與之共用該物件的其他一切都保持原樣。這是寫入時複製：只有你所寫路徑上的物件會被複製，其他欄位仍指向與基礎物品相同的物件。

工具材料或盔甲材料會被複製為一個新的列舉常數，並保留修復物品。其他任何列舉作為巢狀物件都會被拒絕，來自 `java.` 套件的物件同樣如此。不會深入陣列和集合：路徑無法穿過它們，集合欄位則由 JSON 陣列整體取代。

在物件的位置上寫入字串 `"<ns>:<item>"`，會重用該衍生物品在同一路徑上的物件。這樣兩個衍生物品可以共用同一種材料，且被指名的那個會先建立。

**建構函式已經複製的內容。** `ItemTool`、`ItemSword` 和 `ItemArmor` 在建構函式中只讀取一次材料，並把數值保存在自己的欄位裡。修改巢狀材料不會改變這些數值。請直接在物品上設定它們：`maxDamage`、`efficiency`、`attackDamage`、`damageReduceAmount`、`toughness`，以及 `toolClasses` 中的採集等級。巢狀材料只會改變之後才讀取的內容：附魔能力、修復物品和工具材料名稱。

#### `returns`

`returns` 是一個物件，鍵為方法名稱，值為該方法現在回傳的常數。複本會覆寫該方法並回傳這個值。數字、布林值和字串直接寫入。列舉寫其常數名稱；物品堆疊或登錄項目則以字串形式寫出其名稱。它們會在所有物品登錄完成後再查找，因此可以指向一個之後才載入的物品。到最後仍未登錄的名稱會記錄日誌，基礎行為保持不變。

當方法是靜態的、final 的、私有的、位於基礎物品套件之外的套件私有方法，或沒有回傳值時，該方法會被拒絕，並略過該項目。型別不符的常數同樣會被拒絕。`returns` 下的巢狀物件僅適用於無參數的方法：它是該方法回傳值的複本，修改方式與巢狀的 `set` 物件相同，而方法回傳的就是這份複本。

#### `calls`

`calls` 會在遊戲呼叫某個方法時執行腳本，而不是回傳一個常數。鍵的寫法與 `returns` 相同，方法有多載時附上參數型別。每個值都是與其他 RDPL 腳本寫法相同的腳本：內嵌程式碼用 `script`，`scripts/` 下的檔案用 `scriptFile`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| 名稱   | 腳本取得的內容                                                             |
| ------ | -------------------------------------------------------------------------- |
| `self` | 物品本身                                                                   |
| `args` | 方法引數的 JavaScript 陣列，依順序排列                                     |
| `rdpl` | 腳本 API。其世界為引數中的世界（若有），否則為主世界；其玩家為引數中的玩家 |

腳本的最後一個值會成為方法的結果，並轉換為回傳型別：數字型別為數字，布林型別為 `true` 或 `false`，正確類別的物件，或物品堆疊、列舉與登錄項目的字串，與 `returns` 讀取的方式相同。腳本以沒有值（`undefined`）結束、失敗，或回傳錯誤型別時，基礎方法會照常執行，並每個方法記錄一次日誌。此處允許沒有回傳值的方法：腳本會代替它執行，只有腳本失敗時才會執行基礎方法。

腳本只在邏輯伺服器上執行。在用戶端呼叫方法時，會執行基礎方法。若方法是靜態的、final 的、私有的，或位於基礎物品套件之外的套件私有方法，該方法會被拒絕，並略過該項目。同一方法若同時列在 `returns` 與 `calls` 中，以 `calls` 為準，並會記錄日誌。

#### `addTo`

`addTo` 的寫法為 `<fully.qualified.Class>.<member>`。成員可以是靜態的 `Collection` 欄位，也可以是不帶參數的靜態 getter，並寫上空括號，例如 `com.example.Registry.items()`。所有物品登錄完成後，若新物品尚未在該集合中，則將其加入；並且只有當集合的元素型別接受該物品時才會加入。當模組自行維護一份物品清單時使用它，這樣複本就會被與原物品同樣對待。

#### 複本不會取得的內容

複本是一個獨立的物件，只複製了基礎物品的欄位，因此以下內容不會被帶過去：

- 同一性檢查，如 `== ModItems.X`，以及 `getClass` 比較。檢測基礎物品的程式碼無法辨識該複本。
- 以基礎物品為鍵的登錄：它的模型、顏色處理器、礦物辭典項目、JEI 子類型和配方。請為複本單獨提供。
- 建構函式的副作用，例如基礎物品建構函式所做的登錄。
- 未在 `set` 中指名的欄位。可變欄位仍與基礎物品共用，因此一方的清單或對應表就是另一方的同一個清單或對應表。

帶子類型的基礎物品會保留它們，並在中繼資料 0 處使用一個模型。如果複本是單一物品，請在 `set` 中設定 `"hasSubtypes": false`。

#### 順序與 requires

以另一個衍生物品為基礎，或重用了另一個衍生物品物件的衍生物品，會在它之後建立。若衍生物品之間形成循環依賴，它們全部都會記錄日誌並被略過。`requires` 不符合的衍生物品會被跳過，因此來自其他模組的基礎物品需要相同的 `requires`。已登錄的物品名稱會被跳過。

有三種情況會整體略過該物品：基礎物品不存在、基礎物品是方塊物品（請改用衍生方塊），或基礎類別是 final 的。由無法存取 RDPL 的類別載入器載入的類別同樣會被略過。

#### 範例：一個把數值存在欄位中的模組物品

有些模組把物品的數值放在一般欄位中，或放在物品持有的材質裡。衍生物品會複製該物品並帶上這些欄位，因此變體不需要任何程式碼。複製物品，並用 `set` 寫入你要的欄位。以下名稱只是範例：`othermod`、`power_blade` 和欄位名稱代表真實模組的名稱。

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| 項目           | 改動內容                                             |
| -------------- | ---------------------------------------------------- |
| `maxDamage`    | 整數欄位                                             |
| `attackDamage` | 小數欄位                                             |
| `toolMaterial` | 持有工具材質的欄位。這是列舉，因此字串為常數名稱     |
| `repairStack`  | `ItemStack` 欄位，寫作 `mod:item` 或 `mod:item:meta` |

基礎物品保留自己的數值。把複本的圖示放在 `assets/mypack/textures/items/power_blade_plus.png`，模型放在 `assets/mypack/models/item/power_blade_plus.json`。複本不會取得基礎物品的配方或礦辭典項目，因此要為它另外提供。

#### 衍生方塊

`<namespace>/blocks/*.json`

衍生方塊是一個獨立的真正方塊，其行為取自另一個方塊。它的運作方式與衍生物品相同，只是以 `block` 取代 `item`：該檔案會得到基礎方塊的類別和欄位的一份複本，並以自己的登錄名稱登錄，基礎方塊保持不變。含有 `block` 鍵的 `blocks/` 檔案會被讀取為衍生方塊。此方塊使用基礎方塊的方塊狀態與模型來繪製；衍生方塊的物品是基礎方塊物品的一份複本，以相同的登錄名稱登錄，並顯示基礎物品的模型。基礎沒有物品時，衍生方塊也沒有物品。

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| 鍵            | 必填 | 值                                 | 預設值 | 作用                                                                              |
| ------------- | ---- | ---------------------------------- | ------ | --------------------------------------------------------------------------------- |
| `block`       | 是   | `<mod>:<block>`                    |        | 要複製的方塊。衍生方塊載入時它必須已經登錄，因此對於提供它的模組請使用 `requires` |
| `set`         | 否   | 點分欄位路徑到值的物件             | 無     | 寫入複本的欄位，寫法與衍生物品上的 `set` 相同                                     |
| `returns`     | 否   | 方法名稱到常數的物件               | 無     | 讓複本的方法回傳常數，寫法與衍生物品上的 `returns` 相同                           |
| `calls`       | 否   | 方法名稱到腳本的物件               | 無     | 遊戲呼叫複本的方法時執行腳本，寫法與衍生物品上的 `calls` 相同                     |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 無     | 將新方塊加入另一個類別的靜態集合，寫法與衍生物品上的 `addTo` 相同                 |
| `name`        | 否   | 文字                               | 無     | 顯示名稱。`returns` 中針對 `getLocalizedName()` 的設定優先於它                    |
| `creativeTab` | 否   | 分頁名稱                           | 無     | 它出現的分頁                                                                      |
| `requires`    | 否   | 模組 ID 的陣列                     | 無     | 列出的模組未載入時，略過此方塊                                                    |
| `inherits`    | 否   | 父方塊檔案                         | 無     | 繼承父方塊的鍵。子項的 `set` 會整個取代父項的 `set`，不會合併                     |

欄位與方法名稱、巢狀物件，以及複本不會取得的內容的規則，與上面的衍生物品相同。方塊名稱若已登錄，則略過。衍生方塊不需要自己的模型檔案，基礎方塊的配方或礦辭典項目也不會被複製。

資源包 `container` 或偵測器方塊的副本，其行為與基礎方塊相同，但容器連結不會被複製，仍保留在基礎方塊上。偵測器副本會觸發基礎方塊的偵測器名稱。日誌會對這兩點發出警告。

`calls` 用在衍生方塊上時，方法名稱採用方塊類別的執行期名稱，有多載時附上參數型別，每個值都是腳本，與衍生物品上完全相同。下面的方塊會在右鍵點擊時回應，並由腳本設定自己的硬度。

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| 名稱   | 腳本取得的內容                                                                                             |
| ------ | ---------------------------------------------------------------------------------------------------------- |
| `self` | 衍生方塊                                                                                                   |
| `args` | 方法引數的 JavaScript 陣列，依順序排列                                                                     |
| `rdpl` | 腳本 API。其世界為引數中的世界（`World`，或是世界的 `IBlockAccess`），若無則為主世界；其玩家為引數中的玩家 |

結果會轉換為方法的回傳型別。腳本回傳 `undefined`、失敗或回傳錯誤型別時，與衍生物品相同，由基礎方法執行。腳本只在邏輯伺服器上執行；在用戶端的呼叫會執行基礎方法。

#### 日誌訊息

`{}` 代表日誌填入的名稱或數值。衍生方塊的 `Derived item {}` 列改為讀取 `Derived block {}`。

| 訊息                                                                                                                      | 含義                                                               |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` 缺漏或不是物品名稱                                          |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` 或 `returns` 不是物件                                        |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 衍生物品上有上表中的某個鍵                                         |
| `An item named {} is already registered, skipping the pack definition`                                                    | 登錄名稱已被佔用                                                   |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 基礎物品不存在，為其模組加上 `requires`                            |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | 基礎物品是方塊物品                                                 |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 基礎類別是 final 的                                                |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | 基礎類別來自 RDPL 無法存取的類別載入器                             |
| `Could not make a class for derived item {}`                                                                              | 複本的類別定義失敗，堆疊追蹤緊接其後                               |
| `Derived item {} could not be made, leaving it out`                                                                       | 其他錯誤導致該物品無法產生，堆疊追蹤緊接其後                       |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 基礎或重用物件形成循環，其中每個物品都被略過                       |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | 同時設定了 `name` 和 `returns` 中的 `getItemStackDisplayName`      |
| `{} has no field named {}`                                                                                                | `set` 中的某個路徑沒有對應欄位                                     |
| `{} has no method named {}`                                                                                               | `returns` 或 `calls` 中的某個名稱與任何方法都不符                  |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 多載方法需要寫成 `name(type,type)`                                 |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | 兩個 `returns` 鍵指向同一個方法                                    |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | 方法被拒絕：它是靜態的、final 的、私有的、套件私有的，或沒有回傳值 |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 常數的型別與方法不符                                               |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns` 中的物品堆疊或登錄項目指向從未登錄的內容                 |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 在帶參數的方法上使用了巢狀物件                                     |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | 沒有可複製的來源物件                                               |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | 方法被拒絕：它是靜態的、final 的、私有的或套件私有的               |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` 的值不是只含一個 `script` 或 `scriptFile` 的物件           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 同一方法同時列在 `returns` 與 `calls` 中，只執行腳本               |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | 兩個 `calls` 鍵指向同一方法                                        |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | 腳本無法編譯或拋出錯誤，每個方法記錄一次                           |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 回傳值無法轉換為方法的回傳型別，每個方法記錄一次                   |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 方法在基礎物品上回傳了 null                                        |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 在基礎物品上呼叫該方法失敗                                         |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | 寫入欄位失敗，原因緊接其後                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 路徑經過一個為 null 的欄位                                         |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 路徑終止於靜態欄位                                                 |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | 巢狀物件所在的欄位為 null                                          |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 值與欄位型別不符，見值表                                           |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 被重用的物件在該路徑上不存在                                       |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 路徑或巢狀物件穿入了陣列或集合                                     |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 作為巢狀物件的、非材料的列舉，或 `java.` 物件                      |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | 巢狀物件中有 `set`、`returns` 和 `addTo` 之外的鍵                  |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | 巢狀的 `set` 或 `returns` 不是物件                                 |
| `Could not make a material named {} for derived item {}`                                                                  | 工具或盔甲材料的複本建立失敗                                       |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` 缺少類別和成員                                             |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | 找不到該成員                                                       |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | 該成員不是集合                                                     |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | 集合的元素型別不接受該物品                                         |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` 失敗，例如類別不存在                                       |
| `Registered {} derived item(s) from packs`                                                                                | 彙總行，含產生的物品數量                                           |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | 基礎方塊不存在，為其模組加上 `requires`                            |
| `A block named {} is already registered, skipping the pack definition`                                                    | 方塊的登錄名稱已被佔用                                             |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | 衍生方塊的登錄名稱已被物品佔用                                     |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 基礎方塊沒有物品，因此衍生方塊也不會有                             |
| `Registered {} derived block(s) from packs`                                                                               | 彙總行，含產生的方塊數量                                           |

### 物品變體鍵

*物品*

| 鍵           | 必填        | 值                                   | 預設     | 作用                                                                                                                                                         |
| ------------ | ----------- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `meta`       | 是          | 0 到 15                              |          | 此變體佔用的中繼資料值                                                                                                                                       |
| `maxSize`    | 否          | 1 到 64                              | `64`     | 堆疊上限                                                                                                                                                     |
| `rarity`     | 否          | `common`、`uncommon`、`rare`、`epic` | `common` | 提示框中的名稱顏色                                                                                                                                           |
| `healAmount` | food, drink | 整數，單位為半根雞腿                 | `0`      | 恢復的飢餓值                                                                                                                                                 |
| `saturation` | food, drink | 浮點數                               | `0.0`    | 恢復的飽和度                                                                                                                                                 |
| `oreDict`    | 否          | 礦物辭典名稱清單                     | 無       | 此變體登錄的礦物辭典名稱                                                                                                                                     |
| `potion`     | food、drink | `potion,duration,amplifier`          | 無       | 變體被食用或飲用時施加的效果。第四段 `true` 會讓它成為環境效果。有益的效果會在提示框中列出名稱                                                               |
| `potions`    | food, drink | 物件列表                             | 無       | 變體被食用或飲用時套用的多個效果，每個效果包含 `potion`（效果名稱）、`duration`（刻，`200`）、`amplifier`（`0`）與 `chance`（百分比，`100`；每一項各自擲骰） |

### 武器

*物品*

物品可以比遊戲預設的 `3.0` 格打得更遠，也可以傷害目標周圍的生物，或者依序走完一套連擊。這些鍵寫在物品檔案裡，放在 `attackSpeed` 旁邊。範例省略了其餘的鍵。

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
    ]
  }
}
```

`attackReach` 是用主手物品攻擊時能打到的距離，單位為格，必須大於 `0` 且不超過 `64`。對生物按右鍵時同樣適用。創造模式額外的觸及距離會疊加在其上，而方塊仍然只能觸及遊戲允許的距離。

當一擊以滿力度命中，也就是超過攻擊冷卻的 90% 時，`sweep` 會傷害目標周圍的其他生物。它有以下鍵：

| 鍵       | 必填 | 值                             | 預設   | 作用                                 |
| -------- | ---- | ------------------------------ | ------ | ------------------------------------ |
| `shape`  | 否   | `box`, `arc`, `line`, `circle` | `box`  | 選取生物的形狀，見下文               |
| `reach`  | 否   | 浮點數，0.1 到 64              | `3.0`  | 形狀延伸多遠，單位為格               |
| `angle`  | 否   | 浮點數，1 到 360               | `90.0` | 對 `arc` 而言，扇形的張角，單位為度  |
| `width`  | 否   | 浮點數，0.1 到 64              | `1.0`  | 對 `line` 而言，條帶的寬度，單位為格 |
| `damage` | 否   | 浮點數，0 到 10                | `0.5`  | 每個生物承受的那一擊傷害的比例       |

- `box` 是遊戲本身的橫掃：目標旁邊、與玩家相距不超過物品 `attackReach` 的生物（沒有則為 `3.0`）。其餘的鍵會被忽略。
- `arc` 是玩家前方的扇形，張角為 `angle` 度，長 `reach` 格，針對與玩家大致等高的生物。
- `line` 是沿玩家視線延伸的條帶，寬 `width` 格，長 `reach` 格。
- `circle` 是與玩家相距不超過 `reach` 格、大致等高的所有生物，無論在前方還是後方。

`combo` 讓間隔不超過 `window` 刻的連續攻擊依序走過 `steps`，每擊一步，走完最後一步後重新開始：

| 鍵       | 必填 | 值                       | 預設 | 作用                               |
| -------- | ---- | ------------------------ | ---- | ---------------------------------- |
| `window` | 否   | 整數，單位為刻，至少為 1 | `30` | 仍算作連擊的兩次攻擊之間的最長間隔 |
| `steps`  | 是   | 步驟清單                 |      | 每擊一步。至少一步                 |

每一步有以下鍵：

| 鍵       | 必填 | 值               | 預設           | 作用                                       |
| -------- | ---- | ---------------- | -------------- | ------------------------------------------ |
| `damage` | 否   | 浮點數，0 到 100 | `1.0`          | 在計算護甲之前，對這一擊的傷害相乘         |
| `sweep`  | 否   | 物件             | 物品的 `sweep` | 僅在這一擊取代物品的 `sweep`，鍵與上文相同 |

只有滿力度的一擊才會推進連擊並觸發橫掃。力度較弱的一擊會重置連擊，既得不到該步的傷害，也不會橫掃。進度依玩家保存在記憶體中，不會寫入存檔。登出、換用其他物品或超過 `window` 都會將其重置。橫掃不會傷害玩家、目標、盟友、旁觀者和標記盔甲座，每個生物承受的是經過該步倍率之後的那一擊乘以 `damage`。基礎傷害不高於目標上一次所受傷害的一擊，會在該步倍率生效之前被傷害冷卻丟棄，因此某一步無法將其提高；這只在攻擊速度為 2 或更高時才有影響。

`fireSeconds` 會讓物品每次命中時，使目標著火指定的秒數，以整數秒計，`0` 或更大。`fireSkips` 列出永遠不會被點燃的生物，依 ID 或種類指定（例如搭配骷髏上的 `finisher` 時，寫作 `"fireSkips": ["#skeleton"]`），並以 `finisher.targets` 的形式撰寫；沒有 `fireSeconds` 時它不起作用，日誌會說明此事。

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` 列出每次命中時都會擲骰的效果。每個條目在每次攻擊時各自擲一次自己的 `chance`。藥水給予目標；若 `radius` 大於 0，它也會給予距目標該格數內的每個生物，但絕不給予玩家、隊友、旁觀者或標記盔甲座。`extraDamage` 加在目標受到的攻擊上，並分別對上述每個生物造成傷害，因此目標不會被打兩次。範圍傷害不會再次觸發此物品。`swept` 也會把藥水給予被 `sweep` 傷害的每個生物。

| 鍵            | 必填 | 值                 | 預設    | 作用                                                                           |
| ------------- | ---- | ------------------ | ------- | ------------------------------------------------------------------------------ |
| `potion`      | 否   | 藥水 id            | 無      | 要套用的效果。只造成傷害時留空；`potion` 與 `extraDamage` 都沒有的條目會被略過 |
| `duration`    | 否   | 整數（刻），1 以上 | `100`   | 效果持續多久                                                                   |
| `amplifier`   | 否   | 整數，0 以上       | `0`     | 效果等級減一                                                                   |
| `chance`      | 否   | 浮點數，0 到 1     | `1.0`   | 每次命中的機率                                                                 |
| `radius`      | 否   | 浮點數，0 到 16    | `0`     | `0` 表示只對目標                                                               |
| `extraDamage` | 否   | 浮點數，0 到 100   | `0`     | 加在攻擊上，並對範圍內的每個生物造成傷害                                       |
| `swept`       | 否   | `true` 或 `false`  | `false` | 也會把藥水給予被 `sweep` 傷害的生物                                            |
| `particles`   | 否   | 粒子名稱           | 無      | 每個受影響生物身上的粒子，每個客戶端都看得到                                   |
| `sound`       | 否   | 聲音 id            | 無      | 在目標處播放一次                                                               |

`unbreakable` 會移除物品的耐久度，因此它永遠不會耗損，也不顯示耐久條。`noBlockBreak` 會在物品握於主手時阻止破壞方塊，生存與創造模式皆然。兩者都適用於 RDPL 物品與衍生物品。

`finisher` 會在遊戲自身的攻擊命中之後追加一次補刀。遊戲的攻擊保持完整：擊退、橫掃和耐久損耗照常發生，擊殺仍計入玩家，因此經驗和玩家擊殺掉落照常。伺服器刻結束時，每個仍存活的目標會清除受傷冷卻，承受 `finisher` 的 `health` 和 `damage`，並被推開。到那時已死亡、已卸載或已被移除的目標會被跳過。

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| 鍵           | 必填 | 值                                       | 預設值    | 作用                                                                                                                        |
| ------------ | ---- | ---------------------------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | 是   | 實體 ID 列表                             |           | 接受補刀的生物。骷髏需要逐一列出 ID；`#monster`、`#creature`、`#ambient`、`#water_creature` 與 `#skeleton` 這類種類也可以用 |
| `health`     | 否   | 大於 0 的小數                            | 無        | 先把目標的生命值設為該值                                                                                                    |
| `damage`     | 否   | 大於 0 的小數                            | 無        | 然後造成這一固定傷害，且無攻擊者                                                                                            |
| `damageType` | 否   | 傷害來源名稱                             | `generic` | 該傷害的來源：`lava`、`in_fire`、`on_fire`、`drown`、`magic`、`wither`、`hot_floor`、`generic`、`fireworks`，或任意其他名稱 |
| `push`       | 否   | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`、`0`  | 隨機的橫向衝量，最大為 `horizontal`（左右任一方向），以及向上的衝量，最大為 `vertical`，各自取值範圍為 0 到 64              |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` 適用於 `tool` 物品。按住使用會蓄力，放開則讓玩家朝所面向的方向躍出，力道依蓄力時間而定（最多到 `maxTicks`）；在 `minTicks` 之前放開則不會有任何作用。蓄力時會減慢行走，就像拉弓一樣。`landingSlam` 適用於任何具有武器鍵的物品：物品於主手持有時會計算滯空時間；在滯空至少 `minAirTicks` 後落地，`radius` 格內的每個生物（玩家、隊友、旁觀者與標記盔甲座除外）都會受到 `damage` 乘以滯空時間除以 `fullAirTicks` 的傷害（最多為 1），獲得藥水效果，並被推開與抬起。一般跳躍的滯空約 12 刻，因此除非每次跳躍都要猛擊，否則請讓 `minAirTicks` 高於此值。這兩個鍵彼此獨立。

| 鍵                         | 必填 | 值                 | 預設   | 作用                                                          |
| -------------------------- | ---- | ------------------ | ------ | ------------------------------------------------------------- |
| `chargeLeap.minTicks`      | 否   | 整數，0 以上       | `10`   | 按住的刻數，放開後才會躍出                                    |
| `chargeLeap.maxTicks`      | 否   | 整數，1 以上       | `40`   | 完整躍出所需的按住刻數；低於 `minTicks` 時會提高為 `minTicks` |
| `chargeLeap.upward`        | 否   | 浮點數，0 到 8     | `1.25` | 滿蓄力時的向上速度                                            |
| `chargeLeap.forward`       | 否   | 浮點數，0 到 8     | `1.0`  | 滿蓄力時的向前速度                                            |
| `chargeLeap.cooldown`      | 否   | 整數（刻），0 以上 | `0`    | 躍出後物品的冷卻時間                                          |
| `chargeLeap.onGround`      | 否   | `true` 或 `false`  | `true` | 只有站在地面上時才能開始蓄力與躍出                            |
| `landingSlam.radius`       | 否   | 浮點數，0.5 到 32  | `6`    | 玩家周圍的格數                                                |
| `landingSlam.damage`       | 否   | 浮點數，0 到 1000  | `0`    | 滿滯空時間時的傷害                                            |
| `landingSlam.minAirTicks`  | 否   | 整數，1 以上       | `5`    | 猛擊所需的滯空時間                                            |
| `landingSlam.fullAirTicks` | 否   | 整數，1 以上       | `35`   | 造成滿傷害所需的滯空時間；低於 `minAirTicks` 時會提高為它     |
| `landingSlam.potion`       | 否   | 藥水 id            | 無     | 給予每個被擊中生物的效果                                      |
| `landingSlam.duration`     | 否   | 整數（刻），1 以上 | `100`  | 效果的持續時間                                                |
| `landingSlam.amplifier`    | 否   | 整數，0 以上       | `0`    | 效果等級減一                                                  |
| `landingSlam.knockback`    | 否   | 浮點數，0 到 16    | `0`    | 將生物推離玩家；擊退抗性會減少此推力                          |
| `landingSlam.lift`         | 否   | 浮點數，0 到 4     | `0`    | 每個生物受到的向上推力                                        |
| `landingSlam.particles`    | 否   | 粒子名稱           | 無     | 玩家腳下的粒子，每個客戶端都看得到                            |
| `landingSlam.sound`        | 否   | 聲音 id            | 無     | 在玩家腳下播放一次                                            |

## 流體

*方塊與物品*

`<namespace>/fluids/*.json`

檔案的路徑就是流體的登錄名稱，除非 `name` 另行指定。

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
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

| 鍵            | 必填 | 值                                   | 預設         | 作用                                                                                                                                                                                                                                                                           |
| ------------- | ---- | ------------------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | 否   | 字串                                 | 檔案名稱     | 流體的登錄名稱                                                                                                                                                                                                                                                                 |
| `still`       | 否   | 材質路徑                             | 原版靜止的水 | 靜止流體的材質                                                                                                                                                                                                                                                                 |
| `flow`        | 否   | 材質路徑                             | 原版流動的水 | 流動流體的材質                                                                                                                                                                                                                                                                 |
| `color`       | 否   | 十六進位色碼                         | 無           | 套用在這些材質上的色調                                                                                                                                                                                                                                                         |
| `bucket`      | 否   | 布林值                               | `true`       | `true`：為它登錄一個桶。`false`：不登錄桶                                                                                                                                                                                                                                      |
| `luminosity`  | 否   | 0 到 15                              | `0`          | 發出的光                                                                                                                                                                                                                                                                       |
| `density`     | 否   | 整數                                 | `1000`       | 負值會像氣體一樣向上浮                                                                                                                                                                                                                                                         |
| `temperature` | 否   | 整數，單位為克耳文                   | `300`        | 水為 300，熔岩為 1300                                                                                                                                                                                                                                                          |
| `viscosity`   | 否   | 整數                                 | `1000`       | 流動有多慢。水為 1000，熔岩為 6000                                                                                                                                                                                                                                             |
| `gaseous`     | 否   | 布林值                               | `false`      | `true`：視為氣體。`false`：不視為氣體                                                                                                                                                                                                                                          |
| `creativeTab` | 否   | 分頁名稱                             | 無           | 桶出現的分頁。流體的方塊會放在同一分頁；此處指定但沒有任何檔案定義的分頁會被建立                                                                                                                                                                                               |
| `rarity`      | 否   | `common`、`uncommon`、`rare`、`epic` | `common`     | 流體的稀有度                                                                                                                                                                                                                                                                   |
| `overlay`     | 否   | 材質路徑                             | 無           | 繪製於流體貼著實心面（如玻璃）的那一側的材質                                                                                                                                                                                                                                   |
| `fillSound`   | 否   | 音效名稱                             | 桶子裝填音效 | 流體被舀起時播放。若音效不存在，會記錄日誌並使用預設值                                                                                                                                                                                                                         |
| `emptySound`  | 否   | 音效名稱                             | 桶子倒空音效 | 流體被倒出時播放，備用方式相同                                                                                                                                                                                                                                                 |
| `isFinite`    | 否   | 布林值                               | `false`      | `true`：世界中的此流體具有固定量，會擴散並變薄，而不是從水源流動。在 `block` 設定中，`potions`、`quantaPerBlock` 與流速會生效，但 [流動](#流動)、[生物](#生物)、[掉落物](03-blocks-and-items-1.md#掉落物) 與 [反應](#反應) 下的其他規則不會作用於它。`false`：一般流體         |
| `block`       | 否   | 物件或 `false`                       |              | `false`：流體在世界中不會有方塊，見下文。物件：流體方塊。`material`（`water`）、`flammability`（`0`）、`fireSpread`（`0`）、`quantaPerBlock`（`0`）、`potions`（無，給予站在其中的任何東西的效果清單，每個寫成 `potion,duration,amplifier`，可選的第四段 `true` 代表環境效果） |
| `requires`    | 否   | 模組 id 或資源包命名空間清單         | 無           | 除非全部存在，否則略過此檔案                                                                                                                                                                                                                                                   |

帶有 `"block": false` 的流體在世界中沒有方塊。它用於儲槽、配方與桶，其桶無法倒出。省略 `block`，或寫成物件，行為與以前相同。

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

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
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| 鍵            | 必填 | 值             | 預設值                | 作用                                                                                                                                                                                                                                                                            |
| ------------- | ---- | -------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | 否   | 整數，1 或更大 | 取自 `viscosity`      | 兩次流動步之間的刻數。僅對流動生效，優先於 `viscosity`                                                                                                                                                                                                                          |
| `spread`      | 否   | 整數，1 到 15  | 取自 `quantaPerBlock` | 源向兩側能到達的方塊數。優先於 `quantaPerBlock`。新版本停在 7 並記錄一則警告                                                                                                                                                                                                    |
| `infinite`    | 否   | 布林值         | `false`               | `true`：流動方塊旁邊有兩個源，且其外側是固體或源時，會生成新的源。`false`：不會發生這種情況                                                                                                                                                                                     |
| `byDimension` | 否   | 列的清單       | 無                    | 第一個 `dimensions` 符合（若有設定 `environments`，則 `environments` 也符合）的列生效。每列必須有 `dimensions`，並可設定 `environments`、`flowTicks`、`spread` 與 `infinite`。省略的鍵會回退到流體的值                                                                          |
| `rain`        | 否   | 物件           | 無（關閉）            | 流動中的此流體方塊在露天、且生物群系會下雨的地方被雨淋時，會變為水源。成員與流體規則檔案中的 `rain` 相同（`biomes`、`dimensions`、`chance`、`maxLevel`、`minHeight`、`maxHeight`、`seaLevel`、`inClaims`），`maxLevel` 最高為 15。適用於 `material` 為 `water` 或 `lava` 的流體 |
| `infiniteIn`  | 否   | 物件           | 無                    | `biomes` 和/或 `dimensions`：流動方塊旁的兩個源，即使 `infinite` 為 `false`，也會在此生成新的源。它是加在 `infinite` 之上，不會取消它                                                                                                                                           |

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
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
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
| `explosion`      | 否   | 物件                                                  | 無       | 爆炸。`power`（大於 0 的浮點數，必填）、`fire`（`false`）、`grief`（`true`）、`at`（`touching` 或 `self`，預設 `touching`）。`grief` 為 `false` 時會傷害實體但不破壞方塊                                                                                                           |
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
  ],
  "infinite": {
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

整合包自己的流體無需此檔案來處理自身接觸。它自己的 `reactions` 已經指定了它所接觸的原版流體。

使用 `rain` 時，雨會把淺水變成源。每當原版在玩家附近已載入的區塊中為雪或煉藥鍋選擇一欄，且該處正在下雨時，該欄頂部暴露在天空下的流動水就可能變成源。若多個檔案都包含 `rain`，則由第一個與該欄相符的檔案決定。

這些規則與 `vanillaClients` 一起運作。它們只是伺服器端狀態，因此一般用戶端不需要整合包中的任何內容。指向伺服器未登錄方塊的規則會連同其錯誤一起被丟棄。

| 鍵                    | 必填 | 值             | 預設值       | 作用                                                                                                                                                         |
| --------------------- | ---- | -------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | 否   | 物件           | 無（原版）   | `fluid` 必須是 `minecraft:water`。流動方塊旁邊的兩個源只會在列出的地點生成第三個源，其他地方永遠不會。省略此鍵則各處都使用原版規則。岩漿檔案會忽略它並報錯。 |
| `infinite.biomes`     | 否   | 文字清單       | 任意生物群系 | 生物群系 ID，或 `#` 加上 BiomeDictionary 類型，例如 `#OCEAN`。                                                                                               |
| `infinite.dimensions` | 否   | 文字清單       | 任意維度     | 與 `byDimension` 的名稱相同。兩個清單都給出時，地點必須同時符合兩者。                                                                                        |
| `rain`                | 否   | 物件           | 無（關閉）   | `fluid` 必須是 `minecraft:water`。在其上方下雨時，把流動的水變成源，如上所述。岩漿檔案會忽略它並報錯，其中未知的鍵會捨棄該項目並報錯。                       |
| `rain.biomes`         | 否   | 文字清單       | 任意生物群系 | 與 `infinite.biomes` 相同。                                                                                                                                  |
| `rain.dimensions`     | 否   | 文字清單       | 任意維度     | 與 `infinite.dimensions` 相同。                                                                                                                              |
| `rain.chance`         | 否   | 整數，1 或更大 | 160          | 每這麼多個被選中的欄中轉換一個。越小越快；1 會轉換每個被選中的欄。                                                                                           |
| `rain.maxLevel`       | 否   | 整數，1 到 7   | 4            | 等級 1 到此等級的流動水會被轉換。等級 1 緊鄰源，7 是最薄的邊緣。下落的水永遠不會被轉換。                                                                     |
| `rain.minHeight`      | 否   | 整數           | 無           | 水方塊可以位於的最低 Y。                                                                                                                                     |
| `rain.maxHeight`      | 否   | 整數           | 無           | 水方塊可以位於的最高 Y。                                                                                                                                     |
| `rain.seaLevel`       | 否   | true 或 false  | false        | `true`：只有位於世界海平面或以下的水會轉換。`false`：任何高度的水都會轉換。                                                                                  |
| `rain.inClaims`       | 否   | true 或 false  | true         | `true`：領地內的水與其他水一樣會轉換。`false`：領地內的水永遠不會轉換。                                                                                      |

### 版本說明

- **作用距離。** 1.12.2 允許的 `spread` 最大為 15。新版本停在 7，並記錄一則警告，因為其流體水位只有 8 個階段。
- **岩漿中的物品。** 在 1.12.2 上，掉落在岩漿材質流體中的物品會燃燒並彈跳，並伴隨燃燒音效。在新版本上它不會彈跳。
- **下沉的物品。** 在 1.12.2 和 26.1.2 上，未設定任何鍵時，掉落物會在流體中下沉。在 1.20.1、1.21.1 和 26.2 上它會緩慢上浮。設定 `buoyancy` 可使所有版本一致。
- **運動鍵。** `drag`、`drift` 和 `buoyancy` 由模組在每個版本上套用，而非由遊戲自身的流體程式碼套用。`push` 在 1.12.2 上也由模組套用，在新版本上則設定流體的流向。使用不同整合包的用戶端會出現回彈，與任何不一致的內容相同。
- **熔岩流體與移動。** 在 1.12.2 上，熔岩流體以熔岩物理移動生物，但一旦有了替代燃燒的生物或物品鍵，則像在陸地上一樣移動。在新版本上，除水以外的任何流體中，生物都以水的物理移動。
- **流體中的視野。** 頭部在流體中時，岩漿材質會把視野霧化到約 1 個方塊，其他材質則約為 20 個方塊。當 `drown` 開啟，或水材質下省略了 `drown` 時，會繪製水下覆蓋層。

## 材料、分頁、音效、礦物辭典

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

| 鍵               | 必填 | 值                      | 預設                    | 作用                                                                                                             |
| ---------------- | ---- | ----------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | 否   | 整數，0 或以上          | `1`                     | 工具等級。0 木、1 石、2 鐵、3 鑽石；更高的等級可挖掘模組或整合包中要求更高等級的方塊                             |
| `durability`     | 否   | 整數                    | `250`                   | 損壞前可使用的次數                                                                                               |
| `efficiency`     | 否   | 浮點數                  | `6.0`                   | 挖掘速度。鑽石為 8                                                                                               |
| `damage`         | 否   | 浮點數                  | `2.0`                   | 攻擊傷害加成                                                                                                     |
| `enchantability` | 否   | 整數                    | `14`                    | 附魔的品質。金為 22                                                                                              |
| `repairItem`     | 否   | 物品名稱，或 `#oreName` | 無                      | 在鐵砧中用來修復的物品。以 `#` 開頭的值是礦物詞典名稱，因此登記在該名稱下的任意物品都可用於修復（`#netherStar`） |
| `reduction`      | 否   | 四個整數的清單          |                         | 護甲值，依序為靴子、護腿、胸甲、頭盔                                                                             |
| `toughness`      | 否   | 浮點數                  | `0.0`                   | 護甲韌性，如同鑽石                                                                                               |
| `equipSound`     | 否   | 音效名稱                | `item.armor.equip_iron` | 穿上盔甲時的音效                                                                                                 |
| `armorTexture`   | 否   | 材質前綴                | 檔案名稱                | 穿戴時的盔甲材質                                                                                                 |
| `requires`       | 否   | 字串列表                | 無                      | 模組 ID、整合包命名空間或 `config:` 選項，須全部存在，否則略過此檔案                                             |

### 創造模式分頁

*材料、分頁、音效、礦物辭典*

`<namespace>/tabs/*.json`

檔案的路徑就是分頁的名稱，除非 `label` 另行指定，方塊、物品與流體在 `creativeTab` 中指定它。

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| 鍵         | 必填 | 值       | 預設     | 作用                                                                                           |
| ---------- | ---- | -------- | -------- | ---------------------------------------------------------------------------------------------- |
| `label`    | 否   | 字串     | 檔案名稱 | 分頁的 id：方塊與物品在 `creativeTab` 中指定它，顯示的名稱則來自語言檔中的 `itemGroup.<label>` |
| `icon`     | 否   | 物品名稱 | 無       | 顯示在分頁上的物品                                                                             |
| `requires` | 否   | 字串列表 | 無       | 模組 ID、整合包命名空間或 `config:` 選項，須全部存在，否則略過此檔案                           |

分頁只在伺服器啟動時讀取一次，因此變更後需要重新啟動。`/rdpl reload` 與 `/rdplserver reload` 都不會重新讀取它們。

### 音效

*材料、分頁、音效、礦物辭典*

`<namespace>/sounds/*.json`

檔案名稱由你決定，只讀取資料夾，而且多個檔案會疊加。

這裡的檔案會登錄一個以檔名命名的音效事件，檔案內容不會被讀取。音訊來自資源包自己的原版格式 `assets/<namespace>/sounds.json`，所以兩者都要附上。

音效只在伺服器啟動時讀取一次，因此變更後需要重新啟動。`/rdpl reload` 與 `/rdplserver reload` 都不會重新讀取它們。

### 礦物辭典

*材料、分頁、音效、礦物辭典*

`<namespace>/oredict/*.json`

檔案名稱由你決定，只讀取資料夾，而且多個檔案會疊加。

為已存在的物品加上礦物辭典名稱。每個鍵是一個礦物辭典名稱，其值是登錄在該名稱下的物品，因此檔案沒有自己固定的鍵。資源包自己的方塊與物品則改在變體的 `oreDict` 中指定它們的名稱。

以 `-` 開頭的鍵表示移除：`"-ingotCopper": ["thermalfoundation:material:128"]` 會把該物品從該名稱上拿掉，而 `["*"]` 會清空該名稱。使用該名稱的配方會立刻不再比對到該物品，這正是目的所在。沒有任何東西登錄的名稱會被拒絕並回報錯誤，名稱底下沒有的物品也一樣。以所有中繼資料登錄的項目（原版對 `plankWood` 就是這樣登錄）會整個被移除，不論你指定哪個中繼資料，日誌會說明；用 `:*` 指定就是直白地表達同一件事。

**依樣式複製。** 含有 `tag` 鍵的檔案不列出名稱，而是把登錄名稱符合某個樣式的每個物品加入同一個礦物辭典名稱，因此整合包可以填滿一個名稱，而不必列出每個成員。該檔案的其他鍵不會被讀作礦物辭典名稱。

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| 鍵         | 必填 | 值           | 預設 | 作用                                                                                                                                                                                                        |
| ---------- | ---- | ------------ | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | 是   | 礦物辭典名稱 |      | 接收物品的名稱。含冒號的名稱，例如 `forge:ingots/copper`，若存在對應的礦物辭典名稱，會轉換為它。否則日誌會說明此版本沒有該礦物辭典名稱，並忽略該檔案                                                        |
| `matches`  | 是   | 正規表示式   |      | Java 樣式，以 `namespace:path` 書寫的登錄名稱為搜尋比對的對象，因此除非以 `^` 開頭或以 `$` 結尾，否則會比對名稱中的任何位置。沒有樣式，或樣式不是有效運算式的檔案會被忽略，且日誌會說明                     |
| `from`     | 否   | 礦物辭典名稱 | 無   | 只從已登錄在此名稱下的物品中複製，並帶上它們在該名稱下的中繼資料。省略時，遊戲中每個物品都會被測試，每個符合的物品都會為每個中繼資料加入 `tag`。`from` 名稱沒有任何成員時，日誌會記錄錯誤，且不複製任何東西 |
| `requires` | 否   | 字串列表     | 無   | 模組 ID、整合包命名空間或 `config:` 選項，須全部存在，否則略過此檔案                                                                                                                                        |

複製在每個模組都登錄完物品，且上面的一般檔案都套用之後執行一次。沒有比對到任何東西的樣式會以警告記錄於日誌，該檔案不做任何事。設定中的 `content.oreDictionary` 會關閉整個資料夾。

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| 鍵                | 必填 | 值           | 預設 | 作用                                                        |
| ----------------- | ---- | ------------ | ---- | ----------------------------------------------------------- |
| 礦物辭典名稱      | 是   | 物品名稱清單 |      | 登錄在該名稱下的物品。中繼資料寫成第三段，`"mypack:ruby:1"` |
| 以 `_` 開頭的名稱 | 否   | 任意值       |      | 會被略過，所以檔案可以給自己留備註                          |

礦物辭典只在伺服器啟動時讀取一次，因此變更後需要重新啟動。`/rdpl reload` 與 `/rdplserver reload` 都不會重新讀取它。

## 屬性覆寫

*方塊與物品*

`<namespace>/overrides/<target>/<name>.json`

路徑指定目標：`overrides/` 之後的一切，就是被更改的方塊、物品或藥水類型的命名空間與名稱。

其他地方，資源包不是取代檔案就是新增檔案。覆寫兩者皆非：它會更改已存在的方塊、物品或藥水類型的屬性，不論是原版還是模組的，而不碰它的任何檔案。路徑指定目標，所以 `overrides/minecraft/stone.json` 會更改 `minecraft:stone`，`overrides/tconstruct/<name>.json` 則以同樣方式更改該模組的方塊。

覆寫檔案可以用選擇器取代路徑：`"items": [...]`、`"blocks": [...]` 或 `"fluids": [...]`。使用選擇器時，路徑不再指定目標，只是檔案的名稱。物品的鍵會套用到所有被選中的物品，方塊的鍵套用到所有被選中的方塊，而[流體鍵](#流體屬性)則套用到所有被選中的流體。選擇器的項目採用物品選擇器的格式：id、`ns:*`、`ns:id:meta`、`#ore` 與 `@tab:<name>`。`effects` 只能用路徑，在選擇器檔案中會被忽略並記錄錯誤。`weight` 以每個物品自己的 id 為準，因此也能配合選擇器使用。

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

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
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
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

| 鍵              | 值                         | 作用                                                                                                                                                                          |
| --------------- | -------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | 浮點數                     | 挖掘時間，與方塊定義所用的數值相同                                                                                                                                            |
| `resistance`    | 浮點數                     | 爆炸抗性                                                                                                                                                                      |
| `slipperiness`  | 浮點數                     | `0.6` 是一般地面，`0.98` 是冰                                                                                                                                                 |
| `light`         | `0` 到 `15`                | 發出的光                                                                                                                                                                      |
| `lightOpacity`  | `0` 到 `255`               | 方塊擋住多少光                                                                                                                                                                |
| `soundType`     | 音效類型之一               | 踩踏、放置與破壞的音效                                                                                                                                                        |
| `harvestTool`   | 工具類別                   | 用什麼挖掘；`harvestToolLevel`（預設 `0`）設定等級                                                                                                                            |
| `flammability`  | 整數                       | 多容易燒盡；`fireSpread`（預設 `5`）則是火多容易蔓延到它                                                                                                                      |
| `blocksSpawns`  | 物件                       | 使該方塊阻止其周圍的自然生成，其 `radius`、`mobs` 與 `entities` 與方塊定義的[生成屏障](03-blocks-and-items-1.md#生成與天氣屏蔽)相同。方塊自身定義設定的屏障會被此處的設定取代 |
| `blocksWeather` | 物件                       | 使該方塊阻擋其周圍的雨與雪，其 `radius` 與方塊定義的[天氣屏障](03-blocks-and-items-1.md#生成與天氣屏蔽)相同。方塊自身定義設定的屏障會被此處的設定取代                         |
| `randomTick`    | 物件                       | 方塊在隨機刻時變成另一個方塊，其 `becomes`、`chance` 與 `sound` 和方塊定義的[`randomTick`](03-blocks-and-items-1.md#檔案鍵)相同。若方塊本身已有隨機刻，仍會先執行該隨機刻     |
| `collision`     | `false` 或六個數字，0 到 1 | 取代實體撞上的範圍，寫法與方塊定義的[`collision`](03-blocks-and-items-1.md#檔案鍵)相同。`false` 讓實體可以穿過。適用於自行建立碰撞箱的方塊，例如柵欄、樓梯與玻璃板            |
| `speedFactor`   | 數字，0 以上               | 實體每一刻停留在方塊上時，速度會乘以此值，與方塊定義的[`speedFactor`](03-blocks-and-items-1.md#檔案鍵)相同                                                                    |
| `jumpFactor`    | 數字，0 以上               | 乘在從方塊起跳的生物或玩家的跳躍高度上，與方塊定義的[`jumpFactor`](03-blocks-and-items-1.md#檔案鍵)相同                                                                       |
| `creativeTab`   | 分頁名稱                   | 將方塊移至該分頁                                                                                                                                                              |

### 物品屬性

*屬性覆寫*

目標是物品時，則適用以下：

| 鍵               | 值                                              | 作用                                                                                                                                                                                                                                                             |
| ---------------- | ----------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` 到 `64`                                     | 堆疊上限                                                                                                                                                                                                                                                         |
| `maxDamage`      | 整數                                            | 耐久度                                                                                                                                                                                                                                                           |
| `containerItem`  | 物品名稱                                        | 留在合成格中，就像桶一樣                                                                                                                                                                                                                                         |
| `food`           | 物件                                            | 讓物品可食用，見下文                                                                                                                                                                                                                                             |
| `weight`         | 0 或更大的數字                                  | 該物品（若為方塊則為其物品）的攜帶重量，單位與重量檔案相同。優先於所有重量檔案項目。見[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                         |
| `fireResistant`  | `true` 或 `false`                               | 掉落的物品不會在火焰或岩漿中燒毀。只取代資源包物品中這個鍵的值                                                                                                                                                                                                   |
| `rarity`         | `common`、`uncommon`、`rare`、`epic` 或聊天顏色 | 只取代資源包物品中 `rarity` 這個鍵的值。它優先於所有變體自己的 `rarity`。無法辨識的名稱會記錄錯誤，物品變成 `common`                                                                                                                                             |
| `rarityWhen`     | 物件清單                                        | 依堆疊的資料或中繼資料決定的稀有度，寫法與[物品檔案](#物品檔案鍵)中的相同。這些項目會先於資源包物品自身的項目被嘗試                                                                                                                                              |
| `glint`          | `true` 或 `false`                               | 強制開啟或關閉附魔光效                                                                                                                                                                                                                                           |
| `full3d`         | `true` 或 `false`                               | 像工具一樣持握（`true`）或像一般物品一樣持握（`false`）                                                                                                                                                                                                          |
| `enchantability` | 整數，0 以上                                    | 附魔台給予此物品的附魔品質，適用於任何物品。金為 22                                                                                                                                                                                                              |
| `creativeTab`    | 分頁名稱                                        | 將物品移至該分頁                                                                                                                                                                                                                                                 |
| `harvestLevels`  | 工具類別對等級的物件                            | 為其列出的每個工具類別設定物品的採集等級，例如 `pickaxe`                                                                                                                                                                                                         |
| `attributes`     | 物件                                            | 只取代資源包物品中 `attributes` 這個鍵的值。格式與物品檔案相同：`{"generic.attackDamage": 4}`，或完整格式，包含 `amount`、`operation`（`0` 到 `2`）與 `slot`（`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`）。沒有指定 `slot` 時，使用物品原本的槽位 |
| `repair`         | `false`，或物品 id、`ns:id:meta`、`#ore` 或 `*` | 只取代資源包物品中 `repair` 這個鍵的值。`false` 會拒絕鐵砧修復。`true` 或空字串會記錄錯誤，並保留原本的修復設定                                                                                                                                                  |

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

在 `overrides/minecraft/planks.json` 中，這會讓木板的破壞速度大約跟泥土一樣快，並讓它們可以食用。`food` 接受 `heal`（`1`）、`saturation`（`0.6`）、`alwaysEdible`（`false`；`true` 允許在飢餓條全滿時食用）與 `effects`，其項目的寫法與藥水類型完全相同。已經是食物的物品會採用新的 `heal`、`saturation` 與 `alwaysEdible`；其上的 `effects` 不受支援，日誌會說明。可食用的物品若會放置方塊，要朝天空瞄準才能食用，因為瞄準方塊會放置它：這是原版的使用順序，不是錯誤。

### 流體屬性

*屬性覆寫*

含有 `fluids` 清單的檔案會變更已存在的流體。清單中放入流體名稱，或 `*` 代表所有流體，且以下鍵僅適用於此類檔案：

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

| 鍵                | 值                                     | 作用                                         |
| ----------------- | -------------------------------------- | -------------------------------------------- |
| `temperature`     | 整數，單位為克耳文                     | 流體的溫度                                   |
| `density`         | 整數                                   | 負值會上浮                                   |
| `viscosity`       | 整數                                   | 流動的緩慢程度                               |
| `luminosity`      | `0` 至 `15`                            | 發出的光照                                   |
| `gaseous`         | `true` 或 `false`                      | 是否視為氣體                                 |
| `color`           | 十六進位顏色                           | 流體的著色                                   |
| `rarity`          | `common`、`uncommon`、`rare` 或 `epic` | 流體的稀有度                                 |
| `unlocalizedName` | 文字                                   | 流體顯示的名稱，從語言鍵 `fluid.<text>` 讀取 |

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

覆寫是即時的。原始值會在第一次更改之前被記住，所以停用資源包並執行 `/rdpl reload` 會讓一切恢復原狀，不必重新啟動；每次進入世界時也一樣。每個目標一個檔案：兩個資源包覆寫同一個東西時，後面那個資源包的檔案會整個取代前面的，日誌會說明。

`randomTick` 也是如此：重新載入新增或移除的規則會立即生效，包括已載入的區塊與新載入的區塊。

兩個值得知道的限制。自己的程式碼會計算某個屬性的方塊或物品會忽略其背後的欄位，所以覆寫雖然套用，卻不會改變任何東西；原版只有階梯的爆炸抗性這樣做，但模組可以在任何地方這樣做。此外，改為可食用的物品只對沒有自己右鍵行為的物品有效：已經在使用時會做某件事的物品，會繼續做那件事。

覆寫需要資源包同時放在用戶端與伺服器上，因為挖掘速度、光與食用都發生在玩家的畫面上，所以不適用於伺服端資源包。`content` 設定類別中的 `overrides` 可以完全關閉該資料夾。

**`/rdplserver reload` 會重新載入的內容。** 以下資料夾會在執行中的世界裡重新讀取：`anvils`、`affixes`、`enchanting`、`sleeping`、`hardness`（指群組，不包括會替換方塊的世界生成階段）、`raids`、`ranks`、`fluids`（原版流體規則）、`orders`、`disabled`（哪些物品與方塊會被隱藏或禁用，已移除的配方不受影響）、`dungeons`、`dungeonthemes`、`structuremaps`、`exposures`、`gates`、`intro`、`weights`，以及生物掉落物。條件只有在整合包變更後才成立的處理器，會在重新載入結束時註冊。清空 `weights` 會讓每個客戶端的重量顯示同時清除。

**需要重新啟動才會生效的內容。** `materials`、`tabs`、`sounds`、`oredict`、容器、portway 與升級方塊及物品檔案、`entities`（實體變體）、交易閘門的資料、世界生成中的硬度方塊替換、已被停用檔案移除的配方與已填充的生成器、`worldgen` 下的所有內容，以及 `celestial`、`dimensions` 與 station 檔案。變更其中任一項並重新載入不會有任何效果，直到伺服器重新啟動為止。

## 硬度群組

*方塊與物品*

`<namespace>/hardness/*.json`

檔案的路徑只用來在日誌中稱呼該群組，沒有其他東西會讀取，所以多個檔案可以疊加。

為一組方塊提供挖掘時間倍率，依每個方塊的位置隨機取值。方塊本身不會被更改：不登錄任何東西，不往世界寫入任何東西，沒有資源包就開啟的世界就是一般的原版。

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### 挖掘與爆破

*硬度群組*

| 鍵                | 必填 | 值                               | 預設    | 作用                                                                                                                                                                                                     |
| ----------------- | ---- | -------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | 是   | 方塊名稱或物件的清單             |         | 該群組。與世界生成 `replace` 的三種形式相同                                                                                                                                                              |
| `except`          | 否   | 方塊名稱或物件的清單             | 無      | 從群組中取回，不論 `blocks` 怎麼寫                                                                                                                                                                       |
| `miningTime`      | 否   | 數字，或含 `min` 與 `max` 的物件 | `1.0`   | 方塊破壞所需的時間是幾倍，對玩家與對 `digs` 生物都一樣                                                                                                                                                   |
| `blastResistance` | 否   | 數字，或含 `min` 與 `max` 的物件 | `1.0`   | 乘上方塊的爆炸抗性                                                                                                                                                                                       |
| `buckets`         | 否   | 1 到 256                         | `10`    | 範圍被分成多少步                                                                                                                                                                                         |
| `minHeight`       | 否   | 整數                             | `0`     | 低於此高度時，隨機值固定為最難的那一級                                                                                                                                                                   |
| `maxHeight`       | 否   | 整數                             | `255`   | 高於此高度時，隨機值固定為最難的那一級                                                                                                                                                                   |
| `unbreakable`     | 否   | 布林值                           | `false` | `true`：無論 `miningTime` 如何設定，生存或冒險模式的玩家與任何 `digs` 生物都無法挖掉該群組的方塊。創造模式仍可挖掉它們，爆炸則仍依 `blastResistance` 判定。`false`：方塊依 `miningTime` 設定的速度被挖掉 |
| `field`           | 否   | 物件                             | 見下文  | 隨機結果聚成的形狀                                                                                                                                                                                       |
| `requires`        | 否   | 模組 id 或資源包命名空間清單     | 無      | 除非全部存在，否則略過此檔案                                                                                                                                                                             |

單一數字會讓群組中的每個方塊有相同倍率，不做任何隨機取值。`min` 與 `max` 則依位置隨機取值：分佈場為空處是 `max`，團塊中央是 `min`，兩者之間的步數由 `buckets` 決定。

### 冒險挖掘與解鎖

*硬度群組*

| 鍵            | 必填 | 值               | 預設    | 作用                                                                                                                                                                                                                                                                                                                 |
| ------------- | ---- | ---------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | 否   | 布林值           | `false` | `true`：方塊被挖空後仍留在原處：掉落物、經驗值、工具磨損與破壞音效都照常發生，方塊仍在原地可再次挖掘，因此該群組是一條不會枯竭的礦脈，速度依 `miningTime` 設定。`block_break` 腳本事件會先於任何掉落物觸發，取消該事件的腳本會讓挖掘中止且不掉落任何東西。創造模式照常會移除它。`false`：方塊照常被挖空              |
| `adventure`   | 否   | 物件             | 無      | 誰可以在冒險模式下破壞該群組，那裡原本什麼都無法破壞。`tools` 列出手上必須持有其中之一的物品，留空則持有任何東西都可以；`teams`、`players` 與 `entities` 指定誰，隊伍用名稱、玩家用名字、生物則用實體 id（供 `digs` 任務使用），三者都留空表示持有該工具的任何人。生存與創造模式不受影響                             |
| `advancement` | 否   | `namespace:path` | 無      | 玩家必須先取得該進度，此群組才對其生效。兩個群組可以指定同一個方塊，一個有進度條件、一個沒有，已解鎖的那個優先；沒有該進度的玩家會得到一般群組，若沒有則是原版。生物沒有進度，所以有進度條件的群組永遠不會用於 `digs` 任務，而爆炸抗性與材質的隨機結果不屬於任何玩家，取自一般群組                                   |
| `becomes`     | 否   | 物件             | 無      | 只要有任何玩家取得 `advancement`，該群組的方塊就會在全世界變成另一種方塊：`{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`。所有已載入的區塊會立刻被掃過，之後載入的區塊會在載入時被掃過，之後生成的區塊則在其礦石放置後立刻被掃過，所以舊方塊會徹底消失。給新方塊自己的群組可以改變它的挖掘方式 |

### 對象與位置

*硬度群組*

| 鍵                                                                                                      | 必填 | 值             | 預設值  | 作用                                                                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------- | ---- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | 否   | 同配方鎖       | 無      | 玩家須具備的身分，群組才會對其生效，檢查方式與配方鎖相同，若同時設定 `advancement`，則需一併符合。生物沒有身分，因此此類群組永遠不會用於 `digs` 任務                                                                             |
| `dimensions`                                                                                            | 否   | 維度名稱列表   | 任何    | 此群組只在這些維度中生效；若 `dimensionsAreBlacklist` 為 `true`，則改為在這些維度以外的所有地方生效。與流體的 `byDimension` 名稱相同，也可以用數字 id。挖掘速度、爆炸抗性與材質抽選都依此判定，在其他地方 `becomes` 不會改動方塊 |
| `dimensionsAreBlacklist`                                                                                | 否   | 布林值         | `false` | `true`：`dimensions` 指定需要避開的維度。`false`：它指定唯一要使用的維度                                                                                                                                                         |
| `environments`                                                                                          | 否   | 環境名稱的清單 | 任意    | 只有在方塊處有其中一個環境啟用時，此群組才會計入。同時設定 `dimensions` 時，兩者都必須符合。挖掘速度、爆炸抗性與材質隨機選取都依此而定                                                                                           |

爆炸抗性與材質隨機選取不屬於任何玩家，因此帶有身分條件的群組永遠不會給予它們。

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

清單是由最軟往前讀，所以最後一項是最軟的一步，第一項是比最硬高一級的。上面的數字加起來是千分之 190，所以大約十個方塊中有八個不會抽到自己的步數，而從最硬的一步開始。`spread` 接著會抬高其中一些，這樣留在最硬一步的略多於十分之七，其餘分散在較軟的各步之中。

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
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft 本來就會依方塊的位置挑選變體，硬度群組則改為把分段交給它，所以材質與倍率永遠一致。

有三件事必須正確，而且錯的時候沒有一件會自己出聲。

**剛好 `buckets` 個項目，權重全都相同。** 分段被當作清單中的位置使用，所以長度不同的清單，或權重不同的清單，會悄悄指向錯誤的材質。

**模型名稱前面不要加 `block/`。** 方塊狀態會自己加上 `block/`，所以 `"model": "mypack:step_stone"` 讀取的是 `models/block/step_stone.json`。寫成 `mypack:block/step_stone` 會去找 `models/block/block/step_stone.json`，那個檔案不存在，該項目就會一聲不響地被丟棄。

**與遊戲查詢相同的鍵。** 方塊狀態檔裡的鍵不一定和方塊屬性的寫法一致。原版石頭把一切都放在 `normal` 之下，而不是 `variant=stone`，所以只寫 `variant=stone` 的覆寫會被合併進去，之後卻從來不會被查看。兩個鍵都寫是安全的，因為合併是逐鍵進行，而且資源包的優先順序高於先前的內容。

`worldgenDebug` 設為 `true` 後，進入世界時會對照烘焙後的模型檢查每個硬度群組，並指出方塊狀態、有多少變體留下、每個變體最後採用什麼材質，以及遊戲為此合併了哪些資源包。這是找出以上三種問題最快的方法，當覆寫共用方塊狀態改變了群組從未指定的狀態時，它也會發出警告。

### 它不涉及的範圍

*硬度群組*

只有玩家自己的挖掘會被改變。破壞方塊的機器直接讀取方塊的硬度，不受影響。玩家放置的方塊和其他方塊一樣隨機取值，因為隨機結果綁定的是位置而不是方塊，被搬到別處的方塊會改用新位置所決定的數值。

## 草種子

*方塊與物品*

`<namespace>/grass_seeds/*.json`

檔案的路徑只在記錄中標示它，其他地方不會讀取，所以多個檔案會疊加。

改變割除高草時可能掉落的種子。資源包可以把自己的種子加入清單，或從清單中拿掉原版的種子。

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| 鍵             | 類型           | 預設值 | 作用                                                                                                              |
| -------------- | -------------- | ------ | ----------------------------------------------------------------------------------------------------------------- |
| `add`          | 清單           | 無     | 要加入的種子。每一項是包含以下鍵的物件。                                                                          |
| `add[].item`   | 物品 id        | 無     | 種子物品，寫成 `命名空間:名稱` 或 `命名空間:名稱:meta`。找不到的物品會記錄一行，包含檔案名稱與 id，該項會被略過。 |
| `add[].weight` | 數字           | `10`   | 此種子在清單中相對於其他種子的機率。原版小麥種子的權重為 10。最低為 1。                                           |
| `remove`       | 物品 id 的清單 | 無     | 要從清單中拿掉的種子物品，包括原版的。沒有符合任何項目的 `remove` 會記錄「沒有符合的項目」。                      |
| `requires`     | 清單           | 無     | 檔案要生效時必須全部載入的資源包 id。                                                                             |

每個檔案的移除會先執行，接著才是每個檔案的新增，所以在一個檔案中移除、在另一個檔案中新增的種子仍會存在。每次重新載入前，清單都會還原成遊戲原本的內容，所以拿掉資源包後會恢復小麥種子。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](03-blocks-and-items-1.md) · [下一頁 →](04-crafting-loot-and-trade.md)
