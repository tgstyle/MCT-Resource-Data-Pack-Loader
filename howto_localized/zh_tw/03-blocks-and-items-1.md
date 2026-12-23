[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](02-how-packs-work.md) · [下一頁 →](03-blocks-and-items-2.md)

# 方塊與物品

## 方塊

*方塊與物品*

`<namespace>/blocks/*.json`

檔案的路徑就是方塊的登錄名稱，因此 `mypack/blocks/ruby_ore.json` 會註冊 `mypack:ruby_ore`。`variants` 內的鍵是為該方塊的中繼資料值命名；它們本身並不是方塊。

所有的鍵一次全部列出。實際的檔案只需寫出需要的那些。標示為適用於某一類型的鍵，只有該類型才會讀取。

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### 類型

*方塊*

| 類型         | 你會得到什麼                                                                                                                                       |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | 一般的方塊。`type` 缺少時即使用此類型                                                                                                              |
| `ore`        | 掉落自身以外的東西，並支援幸運與絲綢之觸                                                                                                           |
| `falling`    | 像沙子或礫石一樣掉落                                                                                                                               |
| `slab`       | 下半、上半與雙層，兩個可在手中合併                                                                                                                 |
| `stairs`     | 自動處理轉角與斜坡                                                                                                                                 |
| `fence`      | 與鄰近方塊相連，也會與其他模組的柵欄相連                                                                                                           |
| `pane`       | 像玻璃片一樣相連                                                                                                                                   |
| `wall`       | 像鵝卵石牆一樣相連，並帶有牆柱形狀                                                                                                                 |
| `door`       | 兩格高，可用手開啟，也能對紅石作出反應。使用一個變體，因為其餘的中繼資料負責存放鉸鏈、朝向以及是否開啟                                             |
| `trapdoor`   | 位於方塊上方或下方的鉸接活板，可用手或紅石開啟。一個變體，中繼資料存放朝向、上下半部以及是否開啟                                                   |
| `fence_gate` | 柵欄線上的一道門，可用手或紅石開啟，遇到牆時會降低。一個變體                                                                                       |
| `banner`     | 立在柱子上或靠牆的旗幟，有十六種站立旋轉角度，可帶有你自己的圖案。會另外註冊一個名為 `<name>_wall` 的方塊，作為懸掛的那一種                        |
| `ladder`     | 可攀爬，靠牆放置                                                                                                                                   |
| `torch`      | 可放在牆上與地面，並帶有粒子                                                                                                                       |
| `portway`    | 會把自己加入使用者的站點清單，並開啟一個選單，可前往其中任一站點，包括其他維度。方塊實體只儲存名稱                                                 |
| `bell`       | 一座像 1.14 起村莊所擁有的鐘：從側面使用、以紅石或被拋射物擊中時會鳴響，會在框架中擺盪，並使附近的突襲者發光。一個變體，中繼資料存放朝向與懸掛方式 |
| `log`        | 會旋轉到你放置時所靠的那一面，並在礦物辭典中註冊為 `logWood`，因此伐木與 Blast Plaster 會將其視為樹幹                                              |
| `pillar`     | 和 `log` 一樣會朝向放置時所對的面旋轉，但不會註冊到礦物辭典，因此砍樹功能與 Blast Plaster 不會處理它                                               |
| `carpet`     | 和原版地毯一樣的薄層，高度為方塊的十六分之一。不能放在空氣上，下方方塊消失時會破碎並掉落物品                                                       |
| `leaves`     | 會腐朽、可用剪刀剪取、可染色並掉落樹苗，且在礦物辭典中註冊為 `treeLeaves`                                                                          |
| `sapling`    | 長成一棵樹，或長成你自己的某個結構                                                                                                                 |
| `crop`       | 經過多個階段生長，掉落種子與收成物品；有 `tall` 時為多格高                                                                                         |
| `flower`     | 站在土壤上的單格植物；有 `tall` 時為多格高，整株一次放置                                                                                           |
| `cane`       | 像甘蔗或仙人掌一樣向上成柱生長                                                                                                                     |
| `vine`       | 攀附並垂掛在方塊的側面                                                                                                                             |
| `portal`     | 將走進去的任何東西送往另一個維度                                                                                                                   |
| `container`  | 存放玩家可打開的物品欄，大小不限，且第一次被打開時可從戰利品表自行填充。可繪製成一般方塊或箱子，依資源包的要求而定                                 |

### 檔案鍵

*方塊*

| 鍵                           | 必填                                | 值                                                | 預設                                                                                             | 作用                                                                                                                                                                                                                                                                                                                      |
| ---------------------------- | ----------------------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | 是，除非 `compressable` 指定了 `of` | 由變體名稱對應到變體的物件                        |                                                                                                  | 每個中繼資料值一個項目。鍵在方塊狀態、模型路徑與語言鍵中為該值命名。登錄名稱則來自檔案自己的路徑                                                                                                                                                                                                                          |
| `type`                       | 否                                  | 上述其中一種類型                                  | `basic`                                                                                          | 方塊採用哪種形態                                                                                                                                                                                                                                                                                                          |
| `material`                   | 否                                  | [方塊材料](11-reference.md#值清單)之一            | `rock`; `banner`: `wood`                                                                         | 挖掘行為、活塞、火與液體                                                                                                                                                                                                                                                                                                  |
| `soundType`                  | 否                                  | [音效類型](11-reference.md#值清單)之一            | `stone`；`log` 為 `wood`，`leaves` 與 `crop` 為 `plant`，`stairs` 與 `wall` 則取 `modelBlock` 的 | 腳步聲、破壞與放置                                                                                                                                                                                                                                                                                                        |
| `mapColor`                   | 否                                  | [地圖顏色](11-reference.md#值清單)之一            | 取自材料                                                                                         | 在地圖上的外觀                                                                                                                                                                                                                                                                                                            |
| `harvestTool`                | 否                                  | `pickaxe`、`axe`、`shovel`                        | `pickaxe`                                                                                        | 以哪種工具採集                                                                                                                                                                                                                                                                                                            |
| `harvestToolLevel`           | 否                                  | 整數，0 以上                                      | `0`                                                                                              | 0 為木、1 為石、2 為鐵、3 為鑽石，更高的值則用於材質 `harvestLevel` 較高的工具                                                                                                                                                                                                                                            |
| `silkHarvest`                | 否                                  | 布林值                                            | `true`                                                                                           | `true`：絲綢之觸會取回方塊本身。`false`：不會取回方塊本身                                                                                                                                                                                                                                                                 |
| `opensWith`                  | 否                                  | 物品 id                                           | 無                                                                                               | 讓方塊成為上鎖箱：破壞它會掉落方塊本身，以指定物品右鍵點擊則會消耗一個、播放方塊的破壞音效、發出該變體的 `drops` 清單並移除方塊。任何其他點擊都會顯示來自語言檔案的動作列文字 `tile.<pack>:<block>.<variant>.locked`                                                                                                      |
| `openSound`                  | 否                                  | 音效名稱                                          | 破壞音效                                                                                         | 上鎖箱開啟時播放的聲音，取代其破壞音效                                                                                                                                                                                                                                                                                    |
| `expDrop`                    | 否                                  | 帶有 `min` 與 `max` 的物件                        | 無                                                                                               | 不使用絲綢之觸破壞時掉落的經驗值                                                                                                                                                                                                                                                                                          |
| `creativeTab`                | 否                                  | 分頁名稱                                          | 無                                                                                               | 它出現的分頁                                                                                                                                                                                                                                                                                                              |
| `renderLayer`                | 否                                  | `solid`、`cutout`、`cutout_mipped`、`translucent` | 依類型而定                                                                                       | 繪製方式。預設值：`pane` 以及 `leaves` 為 `cutout_mipped`，`sapling`、`flower`、`cane`、`vine`、`ladder`、`torch`、`door`、`trapdoor`、`bell` 為 `cutout`，`portal` 為 `translucent`，其餘為 `solid`（`opaque` 為 false 時為 `cutout`）。自行提供的模型同樣適用；你設定的值優先                                           |
| `opaque`                     | 否                                  | 布林值                                            | `true`                                                                                           | `true`：完全阻擋視線與光線。`false`：視線與光線會穿過它；`sapling`、`flower`、`crop`、`cane`、`vine` 預設為 `false`                                                                                                                                                                                                       |
| `fullCube`                   | 否                                  | 布林值                                            | 與 `opaque` 相同                                                                                 | `true`：填滿它的整個空間。`false`：不填滿                                                                                                                                                                                                                                                                                 |
| `lightOpacity`               | 否                                  | 0 到 255                                          | 不透明時為 `255`，否則為 `0`                                                                     | 吸收多少光線                                                                                                                                                                                                                                                                                                              |
| `slipperiness`               | 否                                  | 小數                                              | `0.6`                                                                                            | 冰是 `0.98`                                                                                                                                                                                                                                                                                                               |
| `flammability`               | 否                                  | 整數                                              | `0`                                                                                              | 火焰燒毀它的容易程度                                                                                                                                                                                                                                                                                                      |
| `fireSpread`                 | 否                                  | 整數                                              | `0`                                                                                              | 火焰從它蔓延的容易程度                                                                                                                                                                                                                                                                                                    |
| `enchantPower`               | 否                                  | 數字，0 到 15                                     | `0`                                                                                              | 此方塊站在附魔台周圍的環上時，會增加附魔台的力量，和書架一樣。書架為 `1`，附魔台總共最多讀取 15 點力量                                                                                                                                                                                                                    |
| `explosionResistanceDivisor` | 否                                  | 小數                                              | `1.0`                                                                                            | 用來除每個變體對爆炸的 `resistance`                                                                                                                                                                                                                                                                                       |
| `modelBlock`                 | 否                                  | 方塊名稱                                          | `minecraft:stone`                                                                                | 當你的方塊沒有模型時，借用其模型的方塊                                                                                                                                                                                                                                                                                    |
| `modelMeta`                  | 否                                  | 整數                                              | `0`                                                                                              | 該模型的哪一個變體                                                                                                                                                                                                                                                                                                        |
| `itemModel`                  | 否                                  | `state`、`item`                                   | `state`                                                                                          | `state` 跟隨方塊狀態，`item` 則尋找自己的檔案                                                                                                                                                                                                                                                                             |
| `tint`                       | 否                                  | `biome`、`none` 或十六進位顏色                    | 無                                                                                               | 模型中需要有 `tintindex` 才會顯示                                                                                                                                                                                                                                                                                         |
| `plantTypes`                 | 否                                  | [植物類型](11-reference.md#值清單)清單            | 無                                                                                               | 可以種植在它上面的東西                                                                                                                                                                                                                                                                                                    |
| `behavesAs`                  | 否                                  | `till`、`path`、`bush`、`animals` 的清單          | 無                                                                                               | 要沿用的原版行為                                                                                                                                                                                                                                                                                                          |
| `blocksSpawns`               | 否                                  | 包含 `radius`、`mobs`、`entities` 的物件          | 無                                                                                               | 阻止此方塊 `radius` 範圍內的自然生成怪物。參見 [生成與天氣屏蔽](#生成與天氣屏蔽)                                                                                                                                                                                                                                          |
| `blocksWeather`              | 否                                  | 包含 `radius` 的物件                              | 無                                                                                               | 此方塊 `radius` 範圍內的柱子中，雨和雪會停止落下。參見 [生成與天氣屏蔽](#生成與天氣屏蔽)                                                                                                                                                                                                                                  |
| `bounds`                     | 否                                  | 六個數字的清單，0 到 1                            | 完整方塊                                                                                         | 玩家瞄準時看到的外框，寫成 `[x1, y1, z1, x2, y2, z2]`；除非 `collision` 另外設定，碰撞箱也用同一組值                                                                                                                                                                                                                      |
| `collision`                  | 否                                  | `false`，或六個數字的清單，0 到 1                 | 方塊自身的碰撞箱                                                                                 | 實體撞上與站立的範圍，寫成 `[x1, y1, z1, x2, y2, z2]`。`false` 表示實體直接穿過。無效的箱體或數值會寫入日誌並忽略                                                                                                                                                                                                         |
| `speedFactor`                | 否                                  | 數字，0 以上                                      | `1`                                                                                              | 實體每一刻停留在此方塊上時，速度會乘以此值。小於 `1` 會減速，大於 `1` 會加速                                                                                                                                                                                                                                              |
| `jumpFactor`                 | 否                                  | 數字，0 以上                                      | `1`                                                                                              | 從此方塊起跳的生物或玩家，其跳躍高度會乘上此值。`0` 會停止跳躍。史萊姆與騎乘的馬不受影響                                                                                                                                                                                                                                  |
| `requires`                   | 否                                  | 模組 id 或資源包命名空間清單                      | 無                                                                                               | 除非全部存在，否則該檔案會被跳過                                                                                                                                                                                                                                                                                          |
| `particle`                   | 僅限火把                            | `none`、`flame`、`colored`                        | `flame`                                                                                          | 火把上方的粒子；若要任何方塊上的粒子，請參閱 `particles`                                                                                                                                                                                                                                                                  |
| `particleColor`              | 僅限火把                            | 十六進位顏色                                      | `FFFFFF`                                                                                         | 當 `particle` 為 `colored` 時使用                                                                                                                                                                                                                                                                                         |
| `smoke`                      | 僅限火把                            | 布林值                                            | `true`                                                                                           | `true`：冒煙。`false`：不冒煙                                                                                                                                                                                                                                                                                             |
| `contactDamage`              | 否                                  | 物件                                              | 無                                                                                               | 傷害站在方塊上的東西。見[接觸傷害與粒子](#接觸傷害與粒子)                                                                                                                                                                                                                                                                 |
| `particles`                  | 否                                  | 物件清單                                          | 無                                                                                               | 方塊自行散發的粒子，適用於任何類型。見[接觸傷害與粒子](#接觸傷害與粒子)                                                                                                                                                                                                                                                   |
| `randomTick`                 | 否                                  | 物件                                              | 無                                                                                               | 方塊在自身的隨機刻時變成另一個方塊。`becomes` 是變成的方塊狀態（必填），`chance` 是每次隨機刻的機率（`0` 到 `1`，預設 `1`），`sound` 是變化時在方塊處播放的聲音（預設無）。世界的 `randomTickSpeed` 必須大於 0。適用於一般方塊及以其為基礎的類型，不適用於植物、流體或其他有自身刻的類型。帶 `spreadsOnto` 的方塊照舊蔓延 |
| `detector`                   | 否                                  | 名稱，例如 `gate_sensor`                          | 無                                                                                               | 使方塊回報紅石變化。它會取得 `powered` 方塊狀態，隨紅石能量到達與離開而開啟及關閉，並觸發 `detector_change` 事件。僅適用於 `basic`、`ore` 與 `container` 方塊，且最多 8 個變體（meta 0 到 7）。否則 RDPL 會記錄錯誤並忽略 `detector`，同時保留變體                                                                        |
| `detectorOnPlace`            | 否                                  | 布林值                                            | `false`                                                                                          | 僅適用於 `detector`。`true`：放置方塊時也會觸發 `detector_change`，無論是否供電。`false`：僅在之後供電狀態改變時才觸發                                                                                                                                                                                                    |
| `leafSapling`                | 僅限樹葉                            | 方塊名稱                                          | 無                                                                                               | 它們掉落的樹苗                                                                                                                                                                                                                                                                                                            |
| `leafSaplingChance`          | 僅限樹葉                            | 整數                                              | `5`                                                                                              | 被破壞的樹葉掉落樹苗的百分比機率，0 到 100。越高掉落得越頻繁，每一級幸運再增加 2                                                                                                                                                                                                                                          |
| `seed`                       | 僅限作物                            | 物品名稱                                          | `minecraft:wheat_seeds`                                                                          | 種植它的物品，以及未成熟作物掉落的東西                                                                                                                                                                                                                                                                                    |
| `produce`                    | 僅限作物                            | 物品名稱                                          | `minecraft:wheat`                                                                                | 收成時得到的東西                                                                                                                                                                                                                                                                                                          |
| `maxAge`                     | 僅限作物                            | 整數                                              | `7`                                                                                              | 有多少個生長階段                                                                                                                                                                                                                                                                                                          |
| `growth`                     | 僅限植物                            | 物件                                              | 無                                                                                               | 見[生長](#生長)                                                                                                                                                                                                                                                                                                           |
| `tall`                       | crop、flower                        | 物件                                              | 無                                                                                               | 多格高。見[高大植物](#高大植物)                                                                                                                                                                                                                                                                                           |
| `sapling`                    | 僅限樹苗                            | 物件                                              | 無                                                                                               | 見[樹苗](#樹苗)                                                                                                                                                                                                                                                                                                           |
| `needsOxygen`                | 作物、花、樹苗、樹葉                | 布林值                                            | `true`                                                                                           | `true`：使用 GalaxySpace 時，`crop`、`flower`、`sapling` 或 `leaves` 在沒有氧氣的地方會枯萎。`false`：不會因缺氧而枯萎。見[氧氣](#氧氣)                                                                                                                                                                                   |
| `portal`                     | 僅限傳送門                          | 物件                                              | 無                                                                                               | 見[傳送門與閘門](06-the-world-2.md#傳送門與閘門)                                                                                                                                                                                                                                                                          |
| `container`                  | 僅限容器                            | 物件                                              | 無                                                                                               | 見[容器](#容器)                                                                                                                                                                                                                                                                                                           |
| `portway`                    | 僅限傳送通道                        | 物件                                              | 無                                                                                               | 見[傳送通道](#傳送通道)                                                                                                                                                                                                                                                                                                   |
| `bell`                       | 僅限鐘                              | 物件                                              | 無                                                                                               | 見[鐘](#鐘)                                                                                                                                                                                                                                                                                                               |
| `tagged`                     | 否                                  | `true` 或 `false`                                 | `true`                                                                                           | 僅用於 `log`：設為 `false` 時，方塊不會加入礦物辭典名稱 `logWood`，`pillar` 就是這樣做的                                                                                                                                                                                                                                  |
| `weight`                     | 否                                  | 0 或更大的數字                                    | 無                                                                                               | 方塊物品的攜帶重量，單位與重量檔案相同。優先於所有重量檔案項目。見[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                      |

使用 `detector` 的方塊會把紅石變化回報給腳本，即[`detector_change` 事件](09-control-1.md#腳本事件)。它的 `powered` 狀態會隨世界儲存，因此重新啟動不會遺失任何東西。兩種狀態都以方塊狀態檔已指定的變體繪製，且兩者使用同一個模型，所以方塊狀態檔不需要 `powered` 變體。放在已供電處的偵測器會記錄為供電狀態，但不會觸發事件，除非 `detectorOnPlace` 為 `true`。對已放置的方塊新增 `detector`，會以未供電的狀態載入，並在下一次鄰近更新時回報。若偵測器在供電時從包中移除 `detector`，該方塊會以無名稱的佔位變體載入，因此移除鍵之前，請先讓偵測器斷電。

### 接觸傷害與粒子

*方塊*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

所有方塊類型都能使用這兩個鍵，流體除外（流體請改用其 `creatures` 鍵）。`contactDamage` 會傷害站在方塊上的活生物，與原版岩漿相同：每隔 `every` 刻，每個生物就會受到 `amount` 點的 `damageType` 傷害。潛行的玩家同樣會受傷，除非 `sneakSafe` 為 `true`；預設值與岩漿的行為一致。物品與其他非生命實體不會受傷。`particles` 會在方塊附近的每個用戶端上，每秒繪製數次其中的每一項：以指定的 `chance` 機率，在方塊頂面上、距方塊中心 `spread` 格內的隨機位置，生成 `count` 個 `type` 粒子。變體自己的 `contactDamage` 或 `particles` 會取代檔案的設定。壓縮層兩者皆不會複製。

| 鍵                              | 必填 | 值                | 預設        | 說明                                                                                                           |
| ------------------------------- | ---- | ----------------- | ----------- | -------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | 否   | 浮點數，0 到 1000 | `1.0`       | 每次傷害量；`0` 表示無                                                                                         |
| `contactDamage.damageType`      | 否   | 文字              | `hot_floor` | 傷害來源：`hot_floor`、`in_fire`、`on_fire`、`lava`、`drown`、`magic`、`wither`、`generic`，或你自己命名的名稱 |
| `contactDamage.every`           | 否   | 整數刻，1 以上    | `20`        | 每次傷害之間的刻數                                                                                             |
| `contactDamage.skipsFireImmune` | 否   | `true` 或 `false` | `true`      | `true`：防火生物不會受傷                                                                                       |
| `contactDamage.sneakSafe`       | 否   | `true` 或 `false` | `false`     | `true`：潛行的玩家不會受傷                                                                                     |
| `particles[].type`              | 是   | 粒子名稱          |             | 粒子，使用心形樣式的 `particle` 鍵所接受的名稱；需要引數的粒子會被略過                                         |
| `particles[].chance`            | 否   | 浮點數，0 到 1    | `0.2`       | 遊戲每次為方塊播放動畫時，出現一團粒子的機率                                                                   |
| `particles[].count`             | 否   | 整數，1 到 16     | `1`         | 每一團出現的粒子數                                                                                             |
| `particles[].spread`            | 否   | 浮點數，0 到 4    | `0.5`       | 粒子距中心多遠，以及距頂面多高出現                                                                             |

### 壓縮層

*方塊*

`compressable` 會在方塊檔案中中繼資料最低的變體之上堆疊層。該變體為第 0 層，每個檔案只產生一組層。第 1 到 16 層使用 `<name>_compressed` 的中繼資料 0 到 15，第 17 到 20 層使用 `<name>_compressed_2` 的中繼資料。硬度與爆炸抗性隨層數增加，每一層都掉落自身，工具與音效取自基底方塊。

每一層還會取得礦物辭典名稱 `compressed<Name><n>x`，其材質比低一層暗，並帶有逐層加大的邊框。會燃燒的基底方塊讓每一層的燃燒時間是低一層的十倍。

方塊的 `container` 或帶有 `detector` 的方塊不能作為基底，因為壓縮層是沒有這兩者的一般方塊。RDPL 會記錄錯誤，且不會為其建立壓縮層。

沒有自己方塊的檔案可以改用 `item` 壓縮一個物品。此時第 0 層是 RDPL 產生的方塊：用九個該物品合成它，它也可以合成回九個。它使用 `<name>_compressed` 的中繼資料 0，因此這個方塊保存第 0 到 15 層，`<name>_compressed_2` 保存其餘層。它的材質是物品本身的材質，背景使用物品的顏色並加深。與 Additional Compression 相同，第 0 層硬度為 6，燃燒時間是單個物品的十倍；第 0 層的礦物辭典名稱從 `compressed<Name>1x` 開始，因此以物品命名的檔案會得到與 Additional Compression 相同的名稱。

要自己繪製各層，請在 RDPL 原本會繪製的位置放入一張 PNG：`assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`，其中 `<namespace>` 是檔案的命名空間，`<n>` 是層編號。RDPL 只繪製資源包中沒有提供的層，因此你可以替換一層或全部層。若想保留 RDPL 的變暗效果與邊框，但以另一張圖為起點，請改為給檔案設定 `texture`，每一層都會由它產生。

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| 鍵        | 必填                         | 值                                     | 預設           | 作用                                                                                                                                                                                                                                                   |
| --------- | ---------------------------- | -------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `layers`  | 是，有 `item` 時可省略       | 1 到 20                                |                | 在第 0 層之上建立的層數。有 `item` 時，省略它只得到 X 的方塊。之後調低不會移除已放置的方塊，它們的中繼資料會縮到剩下的最高層                                                                                                                           |
| `of`      | 僅無 `variants` 和 `item` 時 | `id` 或 `id:meta`，中繼資料 0 到 15    | 無             | 沒有 `variants` 的檔案中要壓縮的方塊，可以是其他模組或原版方塊，也可以是資源包定義的方塊                                                                                                                                                               |
| `item`    | 僅無 `variants` 和 `of` 時   | `id` 或 `id:meta`，中繼資料 0 到 32766 | 無             | 沒有 `variants` 的檔案中要壓縮的物品，可以是其他模組或原版物品。第 0 層，即 X 的方塊，是 RDPL 用其中九個產生的普通方塊，它是壓縮層所依託的底層，正如圓石之於 `of`，且不計入 `layers`                                                                   |
| `texture` | 否                           | 材質路徑                               | 基底模型的材質 | 用來建立各層的基底材質，取代 RDPL 從基底方塊或物品模型讀取的材質。`item` 的中繼資料非 0 時需要                                                                                                                                                         |
| `recipes` | 否                           | 布林值                                 | `true`         | `true`：新增合成配方 `<name>_compress_<n>` 與 `<name>_decompress_<n>`：第 n-1 層的 9 個以 3x3 排列合成第 n 層的 1 個，反向則 1 個合成 9 個。對於 `item`，`_compress_0` 與 `_decompress_0` 將 9 個物品合成第 0 層，反向亦然。`false`：兩者都不新增      |
| `weight`  | 否                           | `none` 或 `scaled`                     | `none`         | `scaled` 會依壓縮等級，讓每一層的重量為基礎重量乘以九，也就是它所代表的九個物品的重量；再下一層則是這個重量的九倍。基礎重量是 [重量系統](04-crafting-loot-and-trade.md#物品重量) 給基礎方塊或物品的重量，包括預設重量在內。`none` 會讓各層維持預設重量 |

### 變體鍵

*方塊*

| 鍵              | 必填 | 值                                   | 預設       | 作用                                                                              |
| --------------- | ---- | ------------------------------------ | ---------- | --------------------------------------------------------------------------------- |
| `meta`          | 是   | 0 到 15                              |            | 此變體佔用的中繼資料值                                                            |
| `hardness`      | 否   | 浮點數                               | `1.0`      | 破壞所需的時間。黑曜石為 `50`，`-1` 表示無法破壞                                  |
| `resistance`    | 否   | 浮點數                               | `5.0`      | 爆炸抗性                                                                          |
| `light`         | 否   | 0 到 15                              | `0`        | 發出的光                                                                          |
| `harvestLevel`  | 否   | 整數，0 以上                         | `0`        | 覆寫此變體的工具等級。高於 3 時，只有材質的 `harvestLevel` 同樣高的工具才能挖掘它 |
| `rarity`        | 否   | `common`、`uncommon`、`rare`、`epic` | `common`   | 提示框中的名稱顏色                                                                |
| `maxSize`       | 否   | 1 到 64                              | `64`       | 堆疊上限                                                                          |
| `oreDict`       | 否   | 礦物辭典名稱清單                     | 無         | 此變體登錄的礦物辭典名稱                                                          |
| `drops`         | 否   | 掉落物清單                           | 掉落自身   | 破壞後得到的東西                                                                  |
| `contactDamage` | 否   | 物件                                 | 檔案的     | 取代此變體的檔案 `contactDamage`；`{ "amount": 0 }` 會將它關閉                    |
| `particles`     | 否   | 物件清單                             | 檔案的設定 | 為此變體取代檔案的 `particles`；`[]` 會關閉粒子                                   |
| `container`     | 否   | 含 `rows` 與 `columns` 的物件        | 檔案的值   | 用於容器方塊，該變體自己的大小。參見[容器](#容器)                                 |

**中繼資料是永久的。** 變體所佔用的數字會寫入每個包含它的存檔世界。之後重新編號或重新排序變體，會讓已放置的方塊變成別的東西。請把新變體加在最後，而且絕不重複使用數字。

`basic` 方塊可容納十六個變體；`slab` 八個；`log` 與 `leaves` 四個，因為軸向與腐朽旗標需要各自的位元；單一狀態的類型只有一個。

### 掉落物

*方塊*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| 鍵            | 必填   | 值             | 預設                                    | 作用                                                                                                                                                                               |
| ------------- | ------ | -------------- | --------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 二選一 | 方塊或物品名稱 |                                         | 掉落的內容                                                                                                                                                                         |
| `entity`      | 二選一 | 實體名稱       |                                         | 方塊破壞時放出的實體，用來取代物品                                                                                                                                                 |
| `meta`        | 否     | 整數           | `0`                                     | 它的哪個變體                                                                                                                                                                       |
| `amount`      | 否     | 整數或範圍     | `1`                                     | 數量                                                                                                                                                                               |
| `chance`      | 否     | 0 到 100       | `100`，`guaranteed` 為 `false` 時為 `0` | 掉落到底會不會發生的機率                                                                                                                                                           |
| `weight`      | 否     | 整數           | `0`                                     | 大於零時，此項目加入一個只會掉出一個東西的池。見下文                                                                                                                               |
| `bonusChance` | 否     | 整數清單       | 無                                      | 百分比機率清單，每個幸運等級一個，從沒有幸運開始。每個值是該掉落物再出現一次（同樣數量）的機率，與 `chance` 用同一次判定，所以最多只會多出一份。最後一個項目也適用於更高的幸運等級 |
| `guaranteed`  | 否     | 布林值         | `true`                                  | `chance` 的舊式簡寫。`true` 為 `100`，`false` 為 `0`                                                                                                                               |

每個沒有 `weight` 的項目都是各自獨立判定，所以有三個這類項目的方塊可能三個全掉，也可能一個都不掉。給項目加上 `weight` 後，它們就不再獨立：會組成一個池，方塊每次破壞時恰好從中選出一個，機率與權重成正比。上例中，鑽石與綠寶石以一比四共用一個池，因此兩者之一必定掉出，其中綠寶石佔五分之四；紅寶石與煤炭則各自單獨判定，蠹魚又是另一回事。物品與實體分開入池，所以有權重的物品和有權重的實體不會互相競爭。

指定 `entity` 的項目會在方塊原本的位置放出一隻實體，朝向隨機；生物會依當地難度套用一般的生成處理，因此出現時會帶著它原本該有的裝備與效果。`amount` 決定數量，`chance` 決定頻率，`weight` 則讓它進入實體池。它在方塊破壞時發生，不論是怎麼破壞的，所以爆炸或活塞放出它們的效果與鎬子相同。`meta`、`bonusChance` 與幸運對實體沒有意義，會被忽略。

同時指定 `block` 與 `entity` 的掉落項目會使用實體，並在日誌中說明。

### 生長

*方塊*

適用於 `crop`、`flower`、`cane` 與 `vine`。

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| 鍵                | 必填 | 值                                | 預設    | 作用                                                                                                                                                                                                             |
| ----------------- | ---- | --------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | 否   | 整數                              | `16`    | 完成前的生長階段數                                                                                                                                                                                               |
| `spread`          | 否   | 整數                              | `0`     | 僅限 `vine`。`0` 或 `1` 會關閉向側面的蔓延。高於此值時，只有當側面兩格、上下一格範圍內（含它自己）同種藤蔓的數量少於這個數，藤蔓才會向側面蔓延一格，所以數字越大，它長得越密。它永遠不會蔓延到比下一格更遠的地方 |
| `maxHeight`       | 否   | 整數                              | `3`     | 僅限 cane。柱體長到多高                                                                                                                                                                                          |
| `drop`            | 否   | 物品名稱                          | 無      | 破壞時掉落的東西                                                                                                                                                                                                 |
| `dropCount`       | 否   | 整數                              | `1`     | 數量                                                                                                                                                                                                             |
| `chance`          | 否   | 整數，1 以上                      | `1`     | 僅適用於作物。隨機刻只有在這個數值的次數中，才會有一次進入原版自己的生長判定，因此它是乘上該判定，而不是取代它。`4` 會讓作物生長的速度約為未設定時的四分之一。小於 1 的值視為 1。骨粉會忽略此鍵                  |
| `produceCount`    | 否   | 整數，或 `{ "min": 0, "max": 2 }` | `1`     | 僅限作物。完全長成的作物每次收成時掉落的作物數量，每次收成時各自擲骰。`min` 為 0 時可能什麼都不掉。種子不變。搭配 `tall` 與 `produceFrom: all` 時，每個成熟的部件也各自擲骰                                      |
| `needsSky`        | 否   | 布林值                            | `false` | `true`：只在看得見天空處生長。`false`：不需要天空                                                                                                                                                                |
| `needsWater`      | 否   | 布林值                            | `false` | `true`：只在水附近生長。`false`：不需要水                                                                                                                                                                        |
| `waterRange`      | 否   | 整數                              | `1`     | 那片水可以離多遠                                                                                                                                                                                                 |
| `damage`          | 否   | 布林值                            | `false` | `true`：傷害碰到它的東西。`false`：不造成傷害                                                                                                                                                                    |
| `damageAmount`    | 否   | 浮點數，單位為半顆心              | `1.0`   | 傷害多少                                                                                                                                                                                                         |
| `breaksNeighbors` | 否   | 布林值                            | `false` | `true`：會破壞放在它旁邊的方塊，就像仙人掌。`false`：不會                                                                                                                                                        |

### 高大植物

*方塊*

`tall` 物件可以讓農作物或花朵長成多格高。農作物會隨著年齡增長逐格向上長出各個部件，花朵則像原版的雙格植物那樣整株一次放置。

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| 鍵            | 必填 | 值                                                         | 預設值                                     | 作用                                                                                                                                                                                                                                                       |
| ------------- | ---- | ---------------------------------------------------------- | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | 否   | 物件                                                       | 無                                         | 存在：長成後植物有 `parts` 格高。不存在：只有一格                                                                                                                                                                                                          |
| `parts`       | 否   | 整數 `2` 到 `4`                                            | `3`                                        | 總共幾格高。除基礎方塊外，還會註冊 `<name>_part1` 到 `<name>_part<parts - 1>`。超出範圍的值會被截到範圍內                                                                                                                                                  |
| `rise`        | 否   | `parts - 1` 個整數的清單，每個為 `1` 到 `maxAge`，嚴格遞增 | 第 `n` 個部件為 `ceil(maxAge * n / parts)` | 僅限農作物。第 `n` 個部件出現時基礎方塊的年齡。清單不合法時日誌會報錯，並使用預設值                                                                                                                                                                        |
| `produceFrom` | 否   | `base` 或 `all`                                            | `base`                                     | 僅限農作物。`base`：只有基礎方塊掉落收成與種子，部件什麼都不掉。`all`：每個已完全長成的部件也各掉落一個收成                                                                                                                                                |
| `regrow`      | 否   | 布林值                                                     | `false`                                    | 僅限農作物。`false`：破壞任一部件會毀掉整株植物。`true`：破壞基礎方塊之上的第 `n` 個部件，會移除第 `n` 個及以上的部件，並把基礎方塊的年齡設為 `rise[n-1] - 1`，讓它們重新長出。砍斷絕不會破壞基礎方塊，所以要搭配 `produceFrom: all`，否則砍斷不會得到收成 |

`opaque: false` 是必填的，因為沒有它的內容農作物會自己掉落，而且各個部件讀取的是同一個方塊檔案。`seed` 與 `produce` 含義不變，基礎方塊站在什麼上面仍由 `growth.soil` 與種子物品的 `soil` 決定。部件不需要土壤與光照。

**每種類型對 `tall` 的反應各不相同。**

| 類型                      | 帶 `tall` 時                                                                                                                                                       |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `crop`                    | 各個部件隨基礎方塊的年齡升起，年齡由 `rise` 給出                                                                                                                   |
| `flower`                  | 所有部件一次放置，`rise`、`regrow` 與 `produceFrom` 會被忽略，並在日誌裡給出警告。放置時上方需要有空位，與原版雙格植物相同，否則放置失敗。基礎方塊的物品只掉落一次 |
| `cane`、`vine`、`sapling` | 不支援：`tall` 會被忽略並給出警告。甘蔗與藤蔓本來就會長成一列，高度到 `growth.maxHeight`，樹苗則長成樹                                                             |

**農作物如何生長。** 只有基礎方塊會 tick，它的光照、土壤與生長條件與沒有 `tall` 時一樣取自環境。年齡變化時，無論來自 tick 還是骨粉，都會在第一個上方方塊被佔用的部件之前停下，並在之後的 tick 裡再試。基礎方塊的年齡一達到某個部件的 `rise` 年齡，該部件就會被設置或放置。因區塊邊緣或指令而遺失的部件，會在基礎方塊的下一次 tick 時回來。由世界生成或指令放置、年齡已長成的基礎方塊，也以同樣方式得到它的部件。

**如何破壞。** 部件只能站在基礎方塊或其下方的部件上。無論原因為何，破壞部件下方的任何東西都會使它掉落，每個部件按各自的規則只掉落一次。`regrow` 設為 `false` 時，玩家破壞某個部件也會破壞基礎方塊；以其他方式遺失的部件由基礎方塊重新長出。創造模式破壞不掉落任何東西。對任一部件使用骨粉，作用於基礎方塊。

**碰撞箱與外觀。** 部件沒有碰撞。基礎方塊在第一個 `rise` 年齡之前保持原版依年齡變化的作物碰撞箱，之後是完整方塊，而部件是向內縮進兩像素的完整方塊。對部件使用中鍵取得方塊會得到種子，花朵則得到基礎方塊的物品。每個部件都有自己的方塊狀態與模型，見[依類型區分的方塊狀態](#依類型區分的方塊狀態)；莖畫在基礎方塊與中間部件上，穗畫在頂端。

### 蔓延

*方塊*

適用於 `basic` 與 `ore` 方塊。指定了可蔓延到哪些方塊的方塊，行為就像草蔓延到泥土上。

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| 鍵            | 必填 | 值           | 預設 | 作用                                   |
| ------------- | ---- | ------------ | ---- | -------------------------------------- |
| `spreadsOnto` | 否   | 方塊名稱清單 | 無   | 它蔓延到的方塊。第一個是它變回去的方塊 |

此方塊會接收隨機刻，行為與原版的草相同。上方光照為 9 以上時，它每刻會嘗試四次，位置隨機選在左右各一格內、下方三格到上方一格之間。若該位置是列出的方塊、該位置上方光照為 4 以上，且其上方方塊遮擋的光不超過 2，該位置就會變成此方塊。上方光照低於 4 且上方方塊遮擋的光超過 2 時，它會變回列出的第一個方塊。`minecraft:dirt` 僅指一般泥土；中繼資料寫在第三段，所以 `minecraft:dirt:1` 是粗泥土。

### 樹苗

*方塊*

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

`structure` 會用你的某個範本取代生成的樹，這是建造生成器做不到之物的方法，方塊中其餘部分都不必再寫。改在 `structures` 下列出多個，樹苗每次長大時會從中挑一個，這樣一片樹林就不會一再是同一棵樹：

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| 鍵           | 必填 | 值               | 預設               | 作用                                                                                                                                          |
| ------------ | ---- | ---------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | 否   | 方塊名稱清單     | 無                 | 它能生長在什麼之上                                                                                                                            |
| `stages`     | 否   | 整數             | `2`                | 長成樹之前的生長階段數                                                                                                                        |
| `chance`     | 否   | 整數             | `7`                | 每個隨機刻 N 分之一                                                                                                                           |
| `light`      | 否   | 0 到 15          | `9`                | 所需的光照等級                                                                                                                                |
| `log`        | 否   | 方塊名稱         | `minecraft:log`    | 樹幹方塊                                                                                                                                      |
| `leaves`     | 否   | 方塊名稱         | `minecraft:leaves` | 樹葉方塊                                                                                                                                      |
| `height`     | 否   | 整數             | `4`                | 樹幹高度                                                                                                                                      |
| `structure`  | 否   | `namespace:name` | 無                 | 長成此範本，而不是生成的樹                                                                                                                    |
| `structures` | 否   | 清單             | 無                 | 可長成的多個範本，每次生長時挑選其一。每個項目寫成 `{ "structure": "namespace:name", "weight": 3 }`，或只寫名稱，機率均等。會覆寫 `structure` |

**逐步長成樹。** 給樹苗一個 `trees` 清單，它就不會再一次整棵掉落。完成自己的階段後，它會開始長出一棵樹，每次長幾格，直到你列出的最終形狀。下面每個鍵都是選填的；沒有 `trees` 時，這些鍵都不會被讀取，樹苗的運作與上面所述相同。有 `trees` 時，`structure` 與 `structures` 會被忽略，載入時日誌寫入一條警告。

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| 鍵               | 必填                      | 值                      | 預設                                             | 作用                                                                                                                                                                                                                        |
| ---------------- | ------------------------- | ----------------------- | ------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trees`          | 否                        | 樹木項目清單            | 無                                               | 樹苗能長成的最終形狀，每個可選填 `weight`（整數，1 以上，預設 1）。樹開始生長時隨機選定一個。見下方的樹木項目                                                                                                               |
| `steps`          | 否                        | `0`，或 4 到 64         | `0`                                              | 樹從開始到完整大小所需的步數。`0` 會依選定形狀的高度與寬度推算，範圍限於 4 到 64。其他超出 4 到 64 的值會被夾到範圍內，並寫入一條警告。`stages` 是樹開始前樹苗自己的階段，`steps` 則是之後樹的生長                          |
| `blocked`        | 否                        | `wait`、`reset`、`drop` | `wait`                                           | 某一步沒有空間放置原木時會發生什麼。`wait` 會在下一次機會再試。`reset` 會移除樹已放置的所有方塊，並把樹苗設回階段 0。`drop` 會移除所有方塊，並將樹苗以物品掉落                                                              |
| `growBy`         | 否                        | `chance`、`time`        | `chance`                                         | `chance` 每當生長刻通過 `chance` 且條件成立時前進一步。`time` 在條件成立期間，每隔 `stepTicks` 刻的遊戲時間前進一步                                                                                                         |
| `stepTicks`      | `growBy` 為 `time` 時必填 | 整數，1 以上            | 無                                               | 計時模式下每步的刻數。樹苗自己的階段也計算在內，所以從種下到完整大樹的時間是 `stepTicks` 乘以階段數，再加上 `steps`。`growBy` 為 `time` 卻缺少此鍵時，樹苗改以機率生長，並寫入一條錯誤日誌                                  |
| `catchUp`        | 否                        | `world`、`pause`        | `world`                                          | 計時模式下區塊未載入時的處理。`world` 會在區塊再次載入時補上那段時間，並依載入當下的條件判定。`pause` 則不補                                                                                                                |
| `catchUpLimit`   | 否                        | 整數，0 以上            | `0`（無上限）                                    | 一次區塊載入最多補上的步數。超出的已累積時間會被捨棄                                                                                                                                                                        |
| `bonemeal`       | 否                        | `step`、`time`、`off`   | 樹苗：照舊每次使用長一個階段；生長中的樹：`step` | `step` 每次使用給一步，可以是樹苗的一個階段或樹的一步，且不做機率判定。`time` 會把 `bonemealTicks` 加進時鐘；在機率模式下它等同於 `step`。`off` 讓骨粉沒有作用，也不會被消耗，樹苗與樹都適用。Sneak grow 的骨粉模式跟隨此鍵 |
| `bonemealTicks`  | 否                        | 整數，0 以上            | `0`                                              | `bonemeal` 為 `time` 時，每次使用加進的刻數                                                                                                                                                                                 |
| `bonemealChecks` | 否                        | 布林值                  | `false`                                          | `true`：骨粉步也需要條件成立，空間一律也會檢查。`false`：不需要，只檢查空間                                                                                                                                                 |
| `biomes`         | 否                        | 生態域 ID 清單          | 任何生態域                                       | 樹只在這些生態域中生長                                                                                                                                                                                                      |
| `needsSky`       | 否                        | 布林值                  | `false`                                          | 與植物相同。`true`：生長的頂端必須看得到天空。`false`：不需要天空                                                                                                                                                           |
| `needsWater`     | 否                        | 布林值                  | `false`                                          | 與植物相同。`true`：基座附近必須有水。`false`：不需要水                                                                                                                                                                     |
| `waterRange`     | 否                        | 整數                    | `1`                                              | 從基座往外找水的距離                                                                                                                                                                                                        |

`light`、`biomes`、`needsSky` 與 `needsWater` 是條件，兩種模式都適用。`chance` 只在 `growBy` 為 `chance` 時讀取；用在樹苗上時，它保留原本的「N 分之一」意義，每一步生長與一個階段的機率相同，都是 N 分之一。水與生態域在樹的基座檢查。光照與天空在生長的頂端讀取，因此樹自己的樹冠不會遮住它。樹苗方塊原本的水源規則，在它仍是樹苗時依然適用。

在計時模式下，被卸載的樹會在其區塊載入時補上它錯過的時間，並依載入當下的條件判定。卸載期間發生的夜晚或乾旱，不會另外扣除。以 `time` 模式生長的樹，在 randomTickSpeed 為 0 時仍會繼續生長；但世界生成或結構放置的樹苗，只會從隨機刻開始，所以 randomTickSpeed 為 0 時它會等待。

`structure` 範本的樹幹必須立在它的中心柱上，中心柱位於範本寬度與深度的中間，向下取整。樹會繞著這根柱旋轉與鏡像，所以樹幹在每次旋轉後都留在樹苗原本的位置。範本中若沒有原木在中心柱一格之內，就會整棵立即放置；完全沒有原木的範本也一樣。

骨粉對樹幹的任何一根原木都有效，2x2 樹幹的每一根柱子與其上的每根原木也都有效，不只基座。它遵循 `bonemeal` 設定，樹會長一步。

計時模式下的 2x2 樹苗會長成一棵樹：方塊中第一株到達時間的樹苗會長成巨型樹，其餘三株會被它消耗掉。

若你編輯範本或 `trees` 清單，或移除樹苗，從它已經長出的樹會停止生長；方塊留在原處，日誌會說明原因。在兩次檢查之間，若 `/setblock` 等指令在樹的位置放入樹自己種類的方塊，該方塊算作樹的一部分。

形狀超過 4096 個方塊，或超出以起點為中心、寬 48 格、高 64 格、深 48 格的方框時，會整棵立即長出，並寫入一行日誌。該方框往左右各延伸 24 格，往下 16 格，往上 47 格。

每個樹木項目是 `structure`、`vanilla` 或 `own` 之一：

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| 欄位               | 值                                              | 預設                                                                                                        | 作用                                                                                                          |
| ------------------ | ----------------------------------------------- | ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` 範本的名稱                     | 無                                                                                                          | 最終形狀就是該範本，以樹苗為中心放置，與上面的 `structure` 相同，然後繞其中心柱鏡像與旋轉。樹幹必須立在該柱上 |
| `turns`、`mirrors` | 清單，與 `imprint` 的 `turns` 和 `mirrors` 相同 | 只有 `none`                                                                                                 | 在樹開始生長時選定一次。只有 `structure` 項目會讀取它們；其他項目會寫入一條警告                               |
| `vanilla`          | `minecraft:sapling:<meta>`                      | 無                                                                                                          | 最終形狀是原版該樹苗在此處會長出的樹，採用原版自己的機率與 2x2 規則。來自其他模組的 ID 會出錯，該項目會被丟棄 |
| `own`              | `true`                                          | 無                                                                                                          | 最終形狀是所對應樹苗自己長出的樹。你的方塊使用它生成的樹；原版樹苗則使用自己的樹，與 `vanilla` 相同           |
| `inSteps`          | 布林值                                          | `structure`、`vanilla` 為 `true`，`own` 在原版或 RDPL 樹苗上也是 `true`；`own` 在其他模組的樹苗上為 `false` | `true` 以步進方式長樹。`false` 會在樹開始時整棵放置形狀，所以模組的樹會照模組繪製的樣子生長，除非你選擇開啟   |
| `weight`           | 整數，1 以上                                    | `1`                                                                                                         | 它在挑選中佔的比例                                                                                            |

### 氧氣

*方塊*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

把 GalaxySpace 的 `enableOxygenForPlantsAndFoods` 設為 `true` 後，在沒有氧氣的世界裡，`crop`、`flower` 或 `sapling` 會枯萎成枯死的灌木或消失，`leaves` 則會乾枯。凡是周圍沒有密封房間或氧氣泡維持空氣的地方都會如此，在極熱或極冷的世界裡，沒有溫控的地方也一樣；`"needsOxygen": false` 會讓該方塊不受影響，使它在那裡像在主世界一樣存活。

## 容器

*方塊與物品*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

攜帶的容器物品可以依其變體改變大小，使用變體自己的 `container` 物件：

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

資源包可以用 `blacklist` 讓某些物品無法放入容器，並以 `uses` 設定攜帶的容器可以開啟幾次：

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| 設定              | 類型         | 預設     | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | ------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 整數         | `3`      | 槽位有幾列，1 到 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `columns`         | 整數         | `9`      | 每列有幾個槽位，1 到 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `lootTable`       | 文字         | 空       | 第一次有任何東西接觸其內容物時，包含玩家開啟、漏斗、比較器或將其破壞，就會對方塊擲出一張戰利品表，與地城箱子的填入方式完全相同。玩家放置的容器不會擲出。留空則一開始是空的                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `chestModel`      | 布林值或文字 | `false`  | `true`：畫成蓋子可開啟的箱子，使用原版箱子的圖樣；材質名稱如 `mypack:blocks/strongbox_chest` 則改用你自己的箱子材質圖，放置的方塊與物品都適用。請將方塊狀態的模型設為 `resourcedatapackloader:pack_chest`，並在 `texture` 下寫相同的名稱，這樣你手中的物品也會是箱子的形狀。使用箱子模型的方塊也會像原版箱子一樣把 `opaque` 預設為 `false`，因此光線不會在方塊處被截斷，箱子也不會被畫得偏暗。`false`：畫成你自己模型的一般方塊。                                                                                                                                                                                                                                          |
| `facing`          | 布林值       | `false`  | `true`：放置的方塊會將正面（模型的北面）朝向玩家。在 1.12.2 上，你的 blockstate 檔案必須寫出各個變體，例如 `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`；在之後的版本上，由產生的 blockstate 旋轉模型，你自己的 blockstate 檔案也可以寫 `facing`。結構旋轉時它也會隨之旋轉。僅用於方塊；用在物品上，或與 `chestModel`、`shulkerModel` 一起使用時，會輸出一行錯誤訊息                                                                                                                                                                                                                                                              |
| `shulkerModel`    | 布林值或文字 | `false`  | `true`：繪製成界伏盒，蓋子會在開啟時抬起並轉動，並使用原版界伏盒的開啟與關閉音效，以及原版的紫色貼圖；填入材質名稱（例如 `minecraft:entity/shulker/shulker_red`），或你自己依原版版面排列的貼圖，則會改為繪製該貼圖，放置的方塊與物品都適用。界伏盒會面向放置時所貼靠的那一面，與原版相同，因此在地板上會直立、在天花板上會倒掛，靠在牆上則會側躺；以其他方式放下的（例如指令或結構），會直立。在方塊狀態中指定模型 `resourcedatapackloader:pack_shulker`，並在 `texture` 下填入相同的名稱，手上的物品也會呈箱形。與 `chestModel` 相同，預設 `opaque` 為 `false`。兩者都設定時會繪製成箱子並忽略 `shulkerModel`，同時輸出一行錯誤訊息。`false`：依 `chestModel` 的設定繪製 |
| `guiTexture`      | 文字         | 空       | 介面使用你自己的背景圖片。留空則依列數與欄數所需的大小，以原版箱子介面繪製一張                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `guiWidth`        | 整數         | 無       | 該圖片的寬度，使用 `guiTexture` 時必填                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `guiHeight`       | 整數         | 無       | 該圖片的高度，使用 `guiTexture` 時必填                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `keepContents`    | 布林值       | `false`  | `true`：破壞方塊時，它會以單一物品掉落，並保留裡面的所有內容，就像界伏盒一樣；放置該物品後，內容會原封不動放回。不論用什麼工具破壞，或是被爆炸摧毀，掉落的都是方塊本身而不是 `drops` 清單，鐵砧取的名字也會保留，且無法堆疊；創造模式玩家破壞空的方塊時不會掉落任何東西。物品的提示框會顯示裡面裝有幾組物品。它不能放進其他由包定義的容器或隨身攜帶的容器，漏斗也無法把它送進帶有 `keepContents` 的方塊，因此不會形成巢狀；原本已在裡面的容器物品會在方塊被破壞時掉出來。僅適用於方塊；`false`：內容物照舊散落一地                                                                                                                                                         |
| `ender`           | 布林值       | `false`  | `true`：在容器自身的格子位置打開玩家專屬的儲存，如同終界箱。所有設定了 `ender` 的容器，不論是方塊或物品，不論拿在手上或裝在 Baubles 槽位中，打開的都是同一份儲存，而每位玩家放入的東西只屬於他自己，除非 `enderOwner` 指定另一份儲存。儲存隨世界保存，每位玩家在所有維度中各一份，死亡後依然保留；最多可容納 108 格，容器顯示其中前 `rows` × `columns` 格，因此較小的容器會把其餘格子藏起來但不會遺失。該容器上的 `lootTable` 和 `keepContents` 會被忽略，並會輸出一行錯誤訊息。除非 `enderAutomation` 為 `true`，否則漏斗或管線無法向其中放入物品。`false`：容器使用自己的格子                                                                                            |
| `contentsLine`    | 布林值       | `false`  | 僅適用於物品：`true` 會在物品上加一行提示框文字 `Holds 3 stacks`，計算它裝了幾組，和已設定 `keepContents` 的方塊做法相同。`false` 則不在物品上顯示這行                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enderChest`      | 布林值       | `false`  | `true`：在設有 `ender`、最多 27 格、`enderOwner` 為 `player` 且沒有 `enderAutomation` 的容器上，擁有者在線時開啟其原版終界箱，而不是玩家自己的儲存。其他容器上會記錄日誌並忽略。`false`：開啟玩家自己的儲存                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enderAutomation` | 布林值       | `false`  | `true`：僅對帶有 `ender` 的方塊有效。此時漏斗、管線和比較器會使用放置該方塊的玩家的儲存進行運作，不論該玩家是否在線：它們會向其中放入物品、取出物品，並讀取其在前 `rows` × `columns` 格中的填充程度。打開該方塊的人仍然只看到自己的儲存。由非玩家放置的方塊，或在舊版本中於啟用此選項之前放置的方塊，沒有擁有者，在被破壞並重新放置之前，對自動化保持關閉。若未設定 `ender`，則會被忽略並輸出一行錯誤訊息。`false`：漏斗、管線和比較器無法存取該儲存                                                                                                                                                                                                                       |
| `enderOwner`      | 文字         | `player` | 在設有 `ender` 的容器上，決定開啟哪一份儲存。`player`：開啟者本人的儲存。`team`：開啟者所屬隊伍共用的一份儲存。`placer`：放置方塊的玩家的儲存，所有人皆然。若無隊伍，或沒有放置者（例如隨身攜帶的物品），則開啟開啟者自己的儲存。在沒有 `ender` 的容器上會記錄日誌並忽略                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tooltip`         | 布林值       | `false`  | `true`：物品會獲得關於該容器的灰色工具提示行：它開啟的是誰的終界儲存、它放置為或清洗成什麼、剩餘使用次數，以及 Baubles 槽位，每一項僅在適用時顯示。`false`：沒有此類行                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `bauble`          | 文字         | 空       | 僅限物品：可佩戴它的 Baubles 槽位，為 `amulet`、`ring`、`belt`、`trinket`、`head`、`body` 或 `charm`。背包通常使用 `body` 或 `charm`。未安裝 Baubles 時會被忽略，物品的其他功能仍正常運作。每個名稱對應 Baubles 分頁中的一個格子，所以要求 `body` 的物品只適合那個格子；`ring` 是兩個戒指格，`trinket` 則適合所有格子。Baubles 是軟相依：它存在時本模組會在其之後載入，不存在時照常執行，因此指定槽位的資源包在從未聽過 Baubles 的伺服器上也很安全。                                                                                                                                                                                                                       |
| `blacklist`       | 文字清單     | 無       | 不能放入的物品，寫成物品名稱（可附帶可選的 meta）或 `#` 礦物辭典名稱。點擊、Shift 點擊與漏斗都會拒絕它們。本身是容器的物品，以及會保留內容的界伏盒類方塊，原本就一律被拒絕。                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `uses`            | 整數         | `0`      | 用於攜帶的容器物品時，代表可以開啟的次數。每次開啟用掉一次；達到上限後，它會留在物品欄中，並拒絕開啟。以一條進度列顯示剩餘次數。`0` 表示無限。方塊會忽略此鍵，並輸出一行錯誤訊息                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `wornOut`         | 文字         | `keep`   | 攜帶的容器在 `uses` 用完時的行為：`keep` 會保留下來並拒絕開啟，`break` 則在最後一次開啟時用完消失。終界儲存空間的內容永遠不會遺失                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

在物品上，變體可以攜帶自己的 `container` 物件。變體的鍵會取代物品的鍵；變體沒有寫的部分，則沿用物品設定的值。大小、模型、`ender` 等設定都會依每個堆疊的變體讀取，因此同一個物品可以以多種大小販售。沒有 `container` 的變體會使用物品的設定。儲存的物品以堆疊資料中的格位編號保存，因此改為較大變體的堆疊會保留其內容。

放置的容器方塊可以依變體改變大小。這裡方塊為 3×9，`big` 變體為 6×9，`wide` 變體為 3×12：

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| 鍵        | 類型 | 預設     | 作用                                                              |
| --------- | ---- | -------- | ----------------------------------------------------------------- |
| `rows`    | int  | 方塊的值 | 放置時該變體的列數，1 到 9；超出的值會被截到此範圍並輸出一行錯誤  |
| `columns` | int  | 方塊的值 | 放置時該變體的欄數，1 到 12；超出的值會被截到此範圍並輸出一行錯誤 |

方塊變體只能改變大小；其他鍵會被回報為未知。沒有 `container` 的變體沿用方塊的大小，沒有 `container` 的方塊會忽略它並輸出一行錯誤。大小在容器被放置、開啟、升級或由攜帶的物品放下時讀取，因此攜帶容器的 `placesAs` 必須與方塊的至少一個變體大小相同，而且只有大小相符的變體才會由該物品放置。如果變體比被升級的容器小，則拒絕升級到該變體。

**九列乘十二欄是上限**，這是 Iron Chest 提供的最大尺寸，也是一個畫面所能容納的最多。要求更多的資源包會被截到此上限，並輸出一行說明的錯誤。關於最高的尺寸有一點要注意：九列的畫面高 276 像素，而 1080 顯示器在 GUI 縮放 `auto` 下只有 270，所以上下各被裁掉三像素，縮放設為 3 就能完整顯示。Iron Chest 能放下九列，是因為它自帶更緊湊的圖樣；想要相同效果的資源包可以設定 `guiTexture` 並自行繪製。

**介面是繪製出來的，不是隨附的。** 九欄以內、六列以內的容器直接使用原版箱子介面，看起來與該大小的箱子完全相同。更大的則在繪製時以同一張圖組合而成：頂端邊緣、依需要重複的一列槽位，以及帶有玩家自己物品欄的底部，所以資源包可以要求原版介面沒有涵蓋的大小，而不必自帶圖片。`guiTexture` 會在資源包想要自己外觀時覆寫以上全部，此時 `guiWidth` 與 `guiHeight` 必須指出圖片大小，否則會改用繪製的版本，並輸出一行說明的錯誤。

**方塊的行為。** 它在存檔與重新載入後會保留內容，破壞時會掉出內容，會依裝滿程度回應比較器，也可以像箱子一樣在鐵砧中改名。`chestModel` 還會賦予它箱子的開啟音效與蓋子動畫，`shulkerModel` 則賦予界伏盒的音效與會抬起的蓋子；兩者都不設定時，方塊會依你自己的 `modelBlock` 所指定的模型繪製，因此板條箱、木桶或櫃子都可以。

**界伏容器每位玩家只有一個儲存空間。** 對已裝有物品的容器把 `ender` 設為 `true`，那些物品會留在原處：物品會把它們藏起來，`ender` 為 `false` 時重新顯示；方塊則在被破壞時掉落它們。儲存空間中的內容不會隨物品移動，因此界伏背包可以丟棄、遺失或交易，而其中的內容不會跟著走。沒有 `enderAutomation` 時，漏斗仍可以取出方塊在 `ender` 設為 `true` 之前所裝的東西，比較器讀取的是這些殘留物，而不是儲存空間。`enderAutomation` 為 `true` 時，方塊會記住放置它的玩家，漏斗或管線移動的一切都會進出該玩家的儲存空間，也就是他的袋子和其他界伏方塊所打開的同一個儲存空間。

**為箱子上色。** 箱子材質圖是一般的材質，所以像素圖不必畫任何像素就能替原版的重新上色：`extends` 它並給一個 `tint`，然後把該像素圖的名稱寫在 `chestModel` 以及模型的 `texture` 中。

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

放置的方塊與你手中的物品讀取的是同一個名稱，所以兩者一致。只在其中一處寫上，另一處就仍是原版的棕色。

**界伏盒上色。** 每種原版顏色已經各有一張貼圖，即 `minecraft:entity/shulker/shulker_<color>`，對應十六種染料名稱（`light_blue`，淺灰色則為 `silver`），因此十六種顏色就是十六個容器檔案，每個檔案都在 `shulkerModel` 中指定自己的貼圖，並作為模型的 `texture`。原版沒有的顏色，則是一張像素對應圖，以 `tint` 由 `extends` `minecraft:textures/entity/shulker/shulker_white` 而來，與箱子重新上色的方式相同。貼圖屬於整個方塊，而不是其中某個 `variants`。界伏盒在存檔、重新載入與容器升級後，仍會保留它面向的那一面；破壞後再放回，會以新的方向面向，與原版相同。

**容器物品可以佩戴。** 給它 `bauble`，在安裝了 Baubles 的情況下，它會放進該槽位，並且不必脫下就能按鍵開啟：預設是 `V`，可在控制設定的 Resource Data Pack Loader 下重新綁定。`B` 是 Baubles 為自己的分頁所綁定的按鍵，因此兩者不共用按鍵。已開啟一個佩戴中的容器時再按一次，會移到下一個你佩戴的容器並循環，所以同時佩戴多個時都能開啟。此按鍵只在有 Baubles 時才出現，而物品的其他部分，包括右鍵與它的物品欄，不論有沒有 Baubles 都能運作。Baubles 沒有專屬的背包槽位；`body` 與 `charm` 是背包通常使用的兩個。

**攜帶物品的額外功能。** 帶有 `container` 的物品也可以清洗、放下成方塊、改名，並繪製在配戴者身上。每項設定都是選用的，沒有這些設定的物品，行為與以前相同。這四項都只適用於物品；放在方塊上會被忽略，並輸出一行錯誤訊息。

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| 設定        | 類型   | 預設    | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------- | ------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | 文字   | 空      | 手持此物品右鍵點擊盛有水的煉藥鍋，它會變成此處指定的物品（`modid:item` 或 `modid:item:meta`），並保留其內容、名稱及其他儲存在上面的所有資料。煉藥鍋的水會減少一格，與皮革盔甲相同，即使在創造模式下也一樣。兩個物品都需要相同的 `rows`、`columns` 與 `ender`，否則會輸出一行錯誤訊息，且不會進行清洗。潛行時會跳過此步驟。留空：煉藥鍋不會有任何作用                                                                                                                                                                                                                                                                                   |
| `placesAs`  | 文字   | 空      | 潛行並以此物品右鍵點擊方塊，會將它放下成此處指定的容器方塊（`modid:block`），內容與名稱都保留，物品則會被消耗。堆疊自身的 meta 會選出相同編號的方塊變體。該方塊需要 `keepContents`（或 `ender`，此時物品也需要 `ender`），並需要相同的 `rows` 與 `columns`，否則會輸出一行錯誤訊息，且不會放置此物品。破壞該方塊時，會以原本的內容將此物品掉落回來，取代方塊自身的物品。物品的損耗（`uses`）會保留在放置的方塊上，並隨掉落的物品一同返回：每次開啟方塊消耗一次使用次數（創造模式不消耗），達到上限時依 `wornOut` 處理，其中 `break` 會移除方塊且不掉落物品，只掉落其中存放的內容。不潛行時，物品仍像以前一樣開啟。留空：此物品無法放置 |
| `rename`    | 布林值 | `false` | `true`：物品的畫面標題列會出現一個小小的 `Aa` 按鈕。點擊後會開啟文字畫面；按「完成」會為物品命名（最多 35 個字元，與鐵砧相同），並重新開啟畫面，標題會顯示新名稱；名稱留空則會清除。手持、配戴在 Baubles 欄位中或放在 `ender` 中的物品都可使用。用戶端需安裝此模組；沒有安裝的用戶端看不到按鈕。`false`：沒有按鈕                                                                                                                                                                                                                                                                                                                      |
| `wornModel` | 布林值 | `false` | `true`，並設定 `bauble`：物品在 Baubles 欄位中配戴時，會以其自身的物品模型繪製在配戴者背上，所有玩家都會看到，包括第三人稱視角中的自己。只會繪製配戴的第一件此類物品，配戴者隱形時則完全不繪製。用戶端需安裝此模組；沒有安裝的用戶端在背上看不到任何東西，其他不變。`false`：不繪製                                                                                                                                                                                                                                                                                                                                                    |

**戰利品表在第一次使用時填入**，不是在放置方塊時，這正是它在結構中好用的原因：誰先開啟誰就得到那次抽取的結果，而漏斗或比較器先接觸到它時同樣會抽取。同一張表也可用於印記形狀或村莊地塊上的 `lootTable`，因此資源包可以透過世界生成放置這些容器，並以同樣方式補充物品。

**任何物品都可以配戴。** `bauble` 不只是容器的鍵，也是物品的鍵，所以戒指、護身符或掛飾不需要容器。物品會放進該 Baubles 欄位，在欄位中的期間，`wornEffects` 與 `wornAttributes` 會作用於配戴者。盔甲類物品完全不需要 `bauble`：在其自身的盔甲欄位配戴時，同樣的兩個鍵也會生效，而且即使沒有安裝 Baubles 也能運作。

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

`wornEffects` 的每一項接受 `potion`、`amplifier`、`ambient` 與 `showParticles`，其中 `showParticles` 在這裡為 `false`。它沒有 `duration`：效果會在物品配戴期間持續維持，摘下後 1 到 2 秒內消失。`wornAttributes` 的每一項接受 `attribute`、`amount` 與 `operation`，其中 `0` 為相加，`1` 為乘以基礎值，`2` 為乘以總值，修改會隨物品摘下而移除。沒有 `uuid`：修改依物品命名，所以同時配戴兩件相同的物品時會共用同一個修改，不會疊加。效果每秒讀取一次，Baubles 欄位中的屬性也是如此；`armor` 物品上的 `attribute` 會在穿上的瞬間套用、摘下的瞬間移除，並像任何盔甲屬性一樣顯示在工具提示中。兩者都不會儲存到玩家身上。手持的盔甲物品，或以指令放入錯誤欄位的盔甲物品，不會有任何作用。穿著盔甲的生物會獲得屬性，但不會獲得效果。摘下生命值加成後，配戴者的生命值會降到新的上限。現代版資源包可以加入的 Curios 欄位類型在這裡沒有對應項，因為 Baubles 的欄位是固定的，所以這個版本不會讀取 `curioslots` 資料夾。

### 升級容器

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

攜帶的容器物品會依物品名稱的路徑升級：

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| 設定           | 類型     | 預設     | 作用                                                                                                                                         |
| -------------- | -------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | 物件清單 | 無       | 此物品可以進行的變更，每項由一個 `fromBlock` 與一個 `toBlock` 組成。使用第一個 `fromBlock` 相符的項目                                        |
| `fromBlock`    | 文字     | 無       | 物品作用的容器方塊                                                                                                                           |
| `toBlock`      | 文字     | 無       | 變成的容器方塊。槽位數不能少於原容器                                                                                                         |
| `fromItem`     | 文字     | 無       | 此路徑作用的攜帶容器物品，寫成物品名稱（可附帶可選的 meta），例如 `mypack:backpack:0`。與 `toItem` 搭配使用，而不是 `fromBlock` 與 `toBlock` |
| `toItem`       | 文字     | 無       | 它變成的容器物品，寫法相同。槽位數至少要與原容器相同                                                                                         |
| `consume`      | 布林值   | `true`   | `true`：每次升級消耗一個物品，`false`：不消耗。創造模式的玩家不會消耗                                                                        |
| `unopenedLoot` | 文字     | `refuse` | 如何處理戰利品尚未擲出的容器。`refuse` 會請玩家先開啟它；`carry` 會把等待中的戰利品表一併移過去，於是在較大的容器第一次被開啟時擲出          |

`paths` 中的每一項還可以設定下列內容，它們決定內容如何移動。

| 路徑設定      | 類型     | 預設        | 作用                                                                                                                                                                                                                                                                         |
| ------------- | -------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement` | 文字     | 空          | 玩家必須已獲得的進度，才能使用此路徑。沒有該進度時，動作列會提示，且保留物品                                                                                                                                                                                                 |
| `gate`        | 閘門名稱 | 空          | 玩家使用此路徑時必須開啟的[閘門](06-the-world-2.md#閘門)。閘門關閉時會拒絕，並保留該物品                                                                                                                                                                                     |
| `contents`    | 文字     | `container` | 路徑移動什麼。`container` 是此載入器兩個容器之間的變更；`slots` 透過物品欄移動物品，因此適用於任何模組的任何儲存方塊；`nbt` 原樣保留方塊實體儲存的資料，適用於儲存方式相同的兩個方塊。`toBlock` 的槽位規則對 `container` 生效，對 `slots` 也生效，除非 `fewerSlots` 為 `fit` |
| `linked`      | 文字     | `refuse`    | 在 `slots` 路徑上，如何處理雙箱或與另一個方塊共用儲存的方塊。`refuse` 會拒絕；`half` 只升級被點擊的那個方塊。`nbt` 路徑一律拒絕                                                                                                                                              |
| `fewerSlots`  | 文字     | `refuse`    | 在 `slots` 路徑上，是否允許槽位比舊方塊所顯示的更少的目標。`refuse` 會拒絕；`fit` 把物品放進現有的槽位，如果放不下仍會拒絕                                                                                                                                                   |
| `strict`      | 布林值   | `true`      | 在 `slots` 路徑上，`true` 拒絕無法精確移動的內容：流體（包括方塊僅儲存在資料中的燃料），以及槽位顯示的物品與其儲存的物品不一致的方塊。`false` 則移動槽位所顯示的任何內容                                                                                                     |
| `state`       | 文字     | `carry`     | 在 `slots` 或 `nbt` 路徑上，新方塊的狀態。`carry` 在新方塊擁有對應屬性時保留舊方塊的朝向、軸、旋轉與含水狀態；`named` 使用 `toBlock` 中寫明的狀態，名稱後的數字即中繼資料，如 `mypack:iron_chest:2`。帶數字的 `toBlock` 一律照所寫的使用                                     |

**保留的內容。** 每個物品都留在原來的槽位編號中，朝向、自訂名稱與鎖也一併保留。欄數更多的目標會以不同的排列顯示同樣的物品，因為槽位是由左到右、由上到下計數。對已有內容的容器，目標上設定的戰利品表會被忽略。

**如何手持。** 將物品拿在主手，對容器按右鍵。副手中的物品只有在潛行且主手為空時才有效。

**升級攜帶的容器。** `fromItem` 與 `toItem` 為攜帶的容器物品（而非放置的方塊）建立路徑，寫成物品名稱加上可選的 meta，例如 `mypack:backpack:1`。將升級物品拿在主手、容器物品拿在副手，或配戴在 Baubles 欄位中，然後右鍵點擊。請朝向任何容器方塊以外的方向，因為容器方塊會優先接收點擊。升級冷卻期間，副手中的容器會改為開啟。物品會原地改變，並保留其內容、名稱與附魔。若目標的格數較少，或容器正被開啟，則會拒絕升級。路徑必須設定 `fromBlock` 與 `toBlock`，或 `fromItem` 與 `toItem` 其中一組。

合成格可以在不寫程式碼的情況下做出相同的升級：以舊容器與套件組成的有序配方可製作出新容器，而該配方上的 transfer 會把舊堆疊的資料（包括其內容）保留到產物上：

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**何時拒絕。** 物品會保留，並由動作列說明原因：容器不對、目標更小、有別人正開著它、戰利品尚未擲出，或是玩家無權更動的位置。原版箱子與其他模組的儲存照常開啟。

**其他儲存。** `slots` 路徑透過物品欄取出物品，再放入新方塊，所以舊方塊可以是原版箱子、木桶或其他模組的儲存，新方塊也一樣。`nbt` 路徑把儲存的資料原樣帶過去。這只在儲存方式相同的兩個方塊之間才安全，因此升級會先試一下新方塊，如果它留不住所給的內容就會拒絕。在某條路徑上不起作用的鍵會寫進日誌：`container` 路徑上的 `linked`、`fewerSlots`、`strict` 與 `state`，`nbt` 路徑上的 `linked` 與 `fewerSlots`。

**玩家會看到什麼。** 拒絕會顯示在動作列，物品會保留：「有人正在使用該容器」「兩個方塊共用此儲存空間」（用於沒有 `linked: half` 的雙箱）與「裡面有無法移動的物品」。最後一條用於嚴格路徑遇到流體、方塊裡的內容無法全部取出或放回，以及目標裝不下原有內容的情況。戰利品尚未擲出的容器在任何路徑上都會被拒絕，除非 `unopenedLoot` 為 `carry`。帶走等待中的戰利品表，要求目標同樣儲存戰利品表，並且在 `slots` 路徑上，該方塊裡還不能有物品。

**日誌會說什麼。** 載入物品時，日誌會指出永遠無法生效的路徑：不是容器的 `fromBlock` 或 `toBlock`（在 `container` 路徑上）、變成自身的方塊、槽位更少的 `toBlock`（在此載入器自己的容器之間）、不儲存任何內容的方塊、由兩個方塊組成因而永遠無法生效的方塊，以及未知的方塊（該條目會被略過）。沒有 `fromBlock` 或沒有 `toBlock` 的路徑會被略過。

## 鐘

*方塊*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

以及它的方塊狀態，`assets/mypack/blockstates/village_bell.json`：

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| 設定            | 類型     | 預設                         | 作用                                                                                                          |
| --------------- | -------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `swing`         | 布林值   | `true`                       | `true`：從專屬的模型檔案繪製擺動的部分，並在鐘響時讓它擺動。`false`：由方塊狀態的模型繪製整個鐘，沒有任何動畫 |
| `sound`         | 音效名稱 | `minecraft:block.note.bell`  | 鐘響時播放。留空則無聲                                                                                        |
| `resonateSound` | 音效名稱 | `minecraft:block.note.chime` | 因附近有突襲者而使鐘共鳴時播放。留空則共鳴時無聲                                                              |

**它的懸掛方式與遊戲自 1.14 起的鐘相同。** 放在方塊頂部時立在地面上，朝向你面對的方向；放在方塊下方時從天花板懸掛；靠著牆時掛在那面牆上，若另一側也是實心方塊則掛在兩面牆之間。支撐它的東西消失時它會掉落，而兩牆之間的鐘在其中一面牆消失時會變成單牆鐘。四種情況的碰撞箱都與原版相同，因此不會讀取 `bounds`。

**什麼會敲響它。** 對鐘身的側面使用，位置在橫樑以下：地面鐘是橫樑橫跨的兩個面，牆上的鐘是緊鄰牆的兩個面，天花板鐘則是任何一側。頂部、底部以及鐘身以上的任何位置都沒有作用。紅石訊號在接通時敲響一次，箭、雪球或任何其他拋射物擊中手能碰到的一側時也會敲響。鐘身會朝遠離被擊中那一側的方向擺動兩秒半；紅石則讓它沿鐘所面對的方向擺動。

**敲響之後會發生什麼。** 32 格內的村民聽到後會進入室內十五秒，前往其村莊所知最近的門。32 格內有突襲者時，鐘會在敲響後四分之一秒產生共鳴，兩秒後 48 格內的每個突襲者都會發光三秒，並在鐘旁各自所在的一側出現彩色粒子。突襲者指的是[突襲](08-game-modes.md#突襲)派出的任何生物，以及遊戲本身的災厄村民與女巫。這種類型的鐘對每場突襲來說都是村莊之鐘：每一波到來時它都會響，不必在該突襲的 `bell` 中指定。

**模型。** 鐘沒有 `blocks` 屬性，所以它的方塊狀態以 `facing` 與 `attachment` 為鍵。`swing` 為 `true` 時，這些模型只繪製框架，擺動的部分則是另一個名為 `body` 的項目，在其靜止位置的方塊空間中建模；它繞著向內半格、向上四分之三格的那一點傾斜，與原版相同。`inventory` 項目是物品，框架與鐘身合在一起。`swing` 為 `false` 時沒有 `body` 項目，四個框架模型也會把鐘畫出來。

**擺動由用戶端繪製。** 鐘響會以方塊事件傳達給玩家，因此專用伺服器會讓所有安裝本模組的人看到鐘在擺動，沒有本模組的玩家則只能聽到鐘聲。音效、共鳴與發光都在伺服器上發生。

## 傳送通道

*方塊*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["北門", "舊磨坊", "蕨谷"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| 設定               | 類型         | 預設                              | 作用                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------ | ------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | 音效名稱     | `minecraft:block.beacon.activate` | 玩家把它加入清單時，在傳送通道處播放。留空則不播放                                                                                                                                                                                                                                                                                                                                                                 |
| `travelSound`      | 音效名稱     | `minecraft:block.portal.travel`   | 玩家傳送時，在兩端播放。留空則不播放                                                                                                                                                                                                                                                                                                                                                                               |
| `names`            | 文字清單     | 空                                | 已放置傳送通道的名稱。每個傳送通道依自己的位置從清單中取一個名稱，每次都相同，除非它以別的方式命名。清單只有一項時，所有傳送通道同名                                                                                                                                                                                                                                                                               |
| `allow`            | 維度 ID 清單 | 空                                | 此傳送通道僅在這些維度中生效，並只列出這些維度的傳送通道。留空表示允許所有維度                                                                                                                                                                                                                                                                                                                                     |
| `deny`             | 維度 ID 清單 | 空                                | 此傳送通道在這些維度中不生效，也不列出這些維度的傳送通道。優先於 `allow`                                                                                                                                                                                                                                                                                                                                           |
| `crossDimension`   | 真或假       | `true`                            | `true`：選單列出每個維度的傳送通道。`false`：選單只列出同一維度的傳送通道                                                                                                                                                                                                                                                                                                                                          |
| `gate`             | 閘門名稱     | 空                                | 玩家啟動此傳送通道、開啟它的選單並前往它，需要先開啟的[閘門](06-the-world-2.md#閘門)。閘門未開啟時，站點顯示為已鎖定。為同一網路的所有傳送通道指定同一個閘門，就能把整個網路一起鎖上。留空表示不需要                                                                                                                                                                                                               |
| `network`          | 文字         | 空                                | 此傳送通道所屬的群組。傳送通道只列出並只能前往自己網路中的傳送通道，其餘的選單不會列出。留空表示共用的預設網路                                                                                                                                                                                                                                                                                                     |
| `global`           | 真、假或文字 | `false`                           | 設為 `true` 時，每位玩家不必啟動就能在選單中看到此傳送通道。設為 `"toggle"` 時，它保留自己的 `scope`，放置者或管理員可以在選單中把它切換為全域，再切換回來，參見切換範圍。否則玩家只能看到自己啟動過的                                                                                                                                                                                                             |
| `scope`            | 文字         | `player`                          | 決定誰共享站點：`player` 每位玩家各有一份清單，`team` 讓隊伍全員共享任一成員啟動的站點（隊伍指資料包 `<namespace>/teams` 資料夾中的一方；玩家可透過列在該方的 `players` 中、使用 `/rdpl team join <名稱>`（該方將 `joinable` 設為 false 時除外）、單獨使用 `/rdpl team join` 加入 `balance` 中人數最少的一方，或經 `picks` 抽取加入，見 [隊伍](08-game-modes.md#誰會加入)），`global` 同上。沒有隊伍時使用個人清單 |
| `tall`             | 真或假       | `false`                           | `true`：像門一樣高兩格。`false`：只有一格高。見[高度與朝向](#高度與朝向)                                                                                                                                                                                                                                                                                                                                           |
| `facing`           | 真或假       | `false`                           | `true`：朝向放置它的玩家，抵達的旅行者出現在它朝向的那一側。`false`：不轉向，旅行者抵達時不理會它的朝向。見[高度與朝向](#高度與朝向)                                                                                                                                                                                                                                                                               |
| `activateParticle` | 粒子名稱     | 空                                | 玩家把它加入清單時，在傳送通道處顯示的粒子，例如 `minecraft:portal`。留空則不顯示                                                                                                                                                                                                                                                                                                                                  |
| `travelParticle`   | 粒子名稱     | 空                                | 在玩家出發處與抵達處顯示的粒子。留空則不顯示                                                                                                                                                                                                                                                                                                                                                                       |
| `carry`            | 物件         | 無                                | 隨玩家一同前往的東西。見[隨行](#隨行)                                                                                                                                                                                                                                                                                                                                                                              |
| `cost`             | 物件         | 免費                              | 一次傳送的費用，見下方表格                                                                                                                                                                                                                                                                                                                                                                                         |
| `menu`             | 物件         | 見[選單](#選單)                   | 傳送選單的初始排序方式和按鈕圖示，見下方的選單表格                                                                                                                                                                                                                                                                                                                                                                 |

### 費用

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

`cost` 物件為每種費用設一個項目，全部可省略。全部省略則傳送免費。

| 部分       | 扣除內容                                       | 玩家不足時             |
| ---------- | ---------------------------------------------- | ---------------------- |
| `xp`       | 經驗等級，設了 `points` 則為經驗點數           | 拒絕傳送               |
| `item`     | 由 `id` 指定的物品，取自主物品欄               | 拒絕傳送               |
| `health`   | 半顆心，不會讓玩家的生命低於 1                 | 扣除剩餘部分，從不拒絕 |
| `hunger`   | 飽食度點數                                     | 扣除剩餘部分，從不拒絕 |
| `cooldown` | 兩次傳送之間的秒數，直接填數字，依玩家分別計算 | 時間未到之前拒絕傳送   |

| 鍵          | 類型     | 預設        | 作用                                                                                                |
| ----------- | -------- | ----------- | --------------------------------------------------------------------------------------------------- |
| `amount`    | 整數     | `0`         | 每次傳送的固定費用                                                                                  |
| `perBlocks` | 整數     | `0`         | 距離每滿（含不足）`perBlocks` 格就加 1。`0` 表示不加。跨維度傳送的距離以 `0` 計算                   |
| `dimension` | 整數     | `0`         | 傳送跨越維度時加上                                                                                  |
| `max`       | 整數     | `0`         | 該部分的最高費用。`0` 表示不設上限                                                                  |
| `points`    | 真或假   | `false`     | 僅用於 `xp`。`true`：以經驗點數計價。`false`：以等級計價                                            |
| `id`        | 物品名稱 | 空          | 僅用於 `item`。用來支付的物品的註冊名稱                                                             |
| `from`      | 文字     | `inventory` | 僅限 `item`。`inventory` 從主物品欄取用。`ender` 還會從玩家的終界箱，以及其擁有的終界儲存方塊中取用 |

**冷卻。** 冷卻從玩家抵達時開始。它以允許下一次傳送的遊戲時刻儲存在玩家身上，因此重新啟動後依然有效，每個站點的提示框會顯示剩餘秒數。`/rdplserver portway cooldown` 可以設定或清除它。

### 使用傳送通道

**使用。** 對傳送通道按右鍵，會把這個站點（維度與位置）加入該玩家自己的清單。清單儲存在玩家身上。已經記錄過的站點會有提示。接著開啟傳送選單。尚未開啟該傳送通道 `gate` 的玩家，或身處傳送通道所排除維度中的玩家，會收到提示，選單不會開啟。

**切換範圍。** 對於 `"global": "toggle"` 的傳送通道，選單底部的範圍按鈕會讓這一個傳送通道在自己的 `scope`（`player` 或 `team`）與全域之間切換。只有放置它的玩家和管理員能看到這個按鈕；沒有玩家放置的傳送通道（例如世界生成、結構範本或 `/setblock` 生成的）只對管理員生效。伺服器會檢查每一次點擊。切換免費，沒有冷卻。清單保留已經學到的內容，既不複製也不清空，切回時會把該傳送通道從全域清單中移除。`allow`、`deny` 和 `crossDimension` 限制、`network`、閘門和費用照舊適用於該站點。這個選擇儲存在傳送通道的方塊實體中，不隨掉落的物品帶走。在傳送通道物品上，以及 `scope` 已經是 `global` 的傳送通道上，`"toggle"` 會被忽略並給出警告。

### 站點名稱

**名稱。** 傳送通道會顯示它擁有的第一項：自己的名稱、`names` 中的名稱，或者它的維度與位置。它在放置前物品曾在鐵砧上改名，或者結構範本或 `/setblock` 給它的方塊實體寫入了字串 `Name` 時，才有自己的名稱。取自 `names` 的名稱從不儲存，所以修改清單會讓已放置的傳送通道改名。沒有改名介面。

**佔位符與同名站點。** `names` 中的名稱可以包含 `{biome}`，它會變成傳送通道所在生態域的名稱，例如 `Dark Forest`。玩家選單中兩個站點同名時，每個名稱後面會附上各自的位置，例如 `北門 (12, 64, -30)`，維度不同時還會附上維度。

### 選單

**選單。** 列出該玩家的站點：自己的、全域的和團隊的站點合併為一個列表，依玩家用排序按鈕選定的順序排列：依距離（目前維度在前，由近到遠，然後其他維度依 ID）、依名稱從 A 到 Z（沒有名稱的站點排在最後，依位置）或依最新發現（在此版本之前發現的站點排在最後）。被 `allow`、`deny` 或 `crossDimension` 排除的站點不會出現，屬於其他 `network` 的站點也不會出現。其 `gate` 或其維度被玩家尚未開啟的[閘門](06-the-world-2.md#閘門)封住的站點，會顯示為標有已鎖定的屏障，選擇它會給出拒絕提示。每個站點的提示框會列出這次傳送對該玩家的費用和剩餘的冷卻秒數。

**分頁與遺忘。** 每頁顯示 45 個站點。最下一列依次是上一頁箭頭、排序按鈕、頁碼、下一頁箭頭，以及在 `"global": "toggle"` 的傳送通道上的範圍按鈕，各自所在的欄位由 `slots` 決定。點擊排序按鈕會切換到下一種排序；它的提示框顯示目前的排序，以及點擊後會選到的排序。玩家的選擇儲存在玩家身上，重新登入、死亡和切換維度後仍然保留；在他選擇之前，由選單的 `order` 決定。按住 Shift 點擊玩家自己的站點，玩家就會忘掉它。全域站點和玩家目前所在的傳送通道不受影響。站點數量沒有上限，選單會依需要增加頁數。

**搜尋。** 選單右上角的輸入框會隨玩家輸入過濾列表，依站點名稱；沒有名稱的站點則依維度和位置，不區分大小寫。輸入框為空時顯示所有站點。新的搜尋會回到第一頁，並保留所選排序。右鍵點擊輸入框可清空。搜尋內容不會被儲存。

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| 鍵       | 類型     | 預設                  | 作用                                                                                                                    |
| -------- | -------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| order    | 文字     | `nearest`             | 玩家選定之前看到的排序方式：`nearest`、`name` 或 `newest`                                                               |
| previous | 物品名稱 | `minecraft:arrow`     | 上一頁按鈕的圖示                                                                                                        |
| next     | 物品名稱 | `minecraft:arrow`     | 下一頁按鈕的圖示                                                                                                        |
| page     | 物品名稱 | `minecraft:paper`     | 頁碼的圖示                                                                                                              |
| sort     | 物品名稱 | `minecraft:compass`   | 排序按鈕的圖示                                                                                                          |
| locked   | 物品名稱 | `minecraft:barrier`   | 玩家尚未開啟的站點的圖示                                                                                                |
| scope    | 物品名稱 | `minecraft:ender_eye` | 範圍按鈕的圖示，只顯示在 `"global": "toggle"` 的傳送通道上                                                              |
| slots    | 物件     | 見下文                | 底部一列中每個按鈕所在的欄位，取值 0 到 8，鍵為 `previous`、`sort`、`page`、`next` 和 `scope`。預設值為 0、2、4、8 和 6 |

任何物品都可以，包括包內自帶的物品。不是物品的 ID 只會記錄一次日誌，並顯示預設值。選單會從開啟它的傳送通道或移動物品取得這些值。

**欄位。** 每個按鈕在每一頁都保持自己的欄位，暫時無法使用的按鈕（例如第一頁上的上一頁箭頭）會讓它的欄位留空。不是 0 到 8 之間整數的欄位會被記錄日誌，並使用該按鈕的預設值。按鈕依 previous、sort、page、next、scope 的順序占用欄位。當某個按鈕的欄位已被占用時，若它的預設欄位空著，就移到預設欄位；否則移到從左數第一個空著的欄位，並記錄日誌。範圍按鈕只在 `"global": "toggle"` 的傳送通道上計入。

**傳送。** 選擇一個站點後，玩家會被傳送到目標傳送通道旁一處兩格高的空位：如果設了 `facing`，先試它朝向的那一側，再試其他側面，然後是頂部（`tall` 時在兩格以上），最後取最近的空位。騎乘者會下坐騎，玩家抵達時沒有累積的墜落距離與動量。出發與抵達兩處都會播放傳送音效並顯示 `travelParticle`。費用在傳送前檢查，玩家抵達後才會扣除。創造模式與旁觀模式的玩家不付費，也不必等待。如果目標方塊已不存在、不再是傳送通道，或其所在維度已不存在，該站點會從清單中移除，並告知玩家。

**在結構中。** 傳送通道的方塊實體保存名稱；對於 `"toggle"` 的傳送通道，還保存切換後的範圍（`Global`）和放置者（`Placer`）。因此儲存在結構 `.nbt` 範本中（結構地圖、村莊部件、已放置的結構）的傳送通道與玩家放置的傳送通道運作方式相同。從範本放置的傳送通道會保留儲存的範圍，但不保留放置者，因此只有管理員能切換它。全域傳送通道會在載入或被啟動時加入共用清單，被破壞時移出。

### 隨行

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| 鍵               | 類型   | 預設    | 作用                                                                                     |
| ---------------- | ------ | ------- | ---------------------------------------------------------------------------------------- |
| `mount`          | 真或假 | `false` | `true`：玩家操控的坐騎一同前往，玩家會重新騎上它。`false`：坐騎留下，玩家獨自抵達        |
| `leashed`        | 真或假 | `false` | `true`：10 格內被拴在玩家身上的生物一同前往，並重新被拴住。`false`：被拴住的生物留在原地 |
| `pets`           | 真或假 | `false` | `true`：玩家馴服的、沒有坐下也沒有被拴住的寵物一同前往。`false`：寵物留在原地            |
| `crossDimension` | 真或假 | `true`  | `true`：跨維度時也會帶走所攜帶的東西。`false`：跨維度不帶任何東西                        |

每次傳送都會讓玩家下坐騎，騎在玩家身上的其他東西則會留下。

### 高度與朝向

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` 會讓傳送通道像門一樣高兩格。放置時上方需要有空間，上下兩半會一起放下，破壞任意一半都會同時移除兩半，並只掉落一個傳送通道。站點是下半部分，使用上半部分與使用下半部分相同。`facing` 會讓它朝向放置它的玩家，隨結構範本旋轉與鏡像，抵達的旅行者出現在它朝向的那一側，並面朝同一個方向。

方塊把朝向和上下半部分存在中繼資料裡，所以只要設定了其中任何一個，它就只用一個變體，`variants` 中的其他變體會被忽略。它的方塊狀態照常由 `blocks` 指定，有朝向時再加上 `facing`（`north`、`east`、`south`、`west`），是高方塊時再加上 `half`（`lower`、`upper`）。結構範本會像儲存門一樣儲存高傳送通道的兩半。如果資源包為高傳送通道自帶方塊狀態，就還要在其中為物品加上變體 `inventory`，因為物品使用的正是這個變體，而 RDPL 不會從資源包的方塊狀態推導物品模型。

### 傳送物品

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| 鍵        | 類型   | 預設    | 作用                                                                    |
| --------- | ------ | ------- | ----------------------------------------------------------------------- |
| `consume` | 真或假 | `false` | `true`：玩家抵達後消耗一個該物品。創造模式不會消耗。`false`：物品保留   |
| `bind`    | 真或假 | `false` | `true`：物品綁定到某一個傳送通道，而不是開啟選單。`false`：物品開啟選單 |

`portway` 物件也接受傳送通道方塊中適用於一次傳送的鍵：`network`、`crossDimension`、`allow`、`deny`、`gate`、`cost`、`menu`、`carry`、`travelSound` 和 `travelParticle`。沒有 `bind` 時，使用該物品會開啟列出其網路所有站點的選單。由於玩家不在任何傳送通道旁，不會有「此處」的標記，距離從玩家算起。物品離開那隻手時選單會關閉。有 `bind` 時，潛行使用該物品點擊其網路中玩家已知的傳送通道，或點擊玩家已開啟其 `gate` 的全域傳送通道，就會綁定，提示框會顯示它的名稱。之後在空中使用該物品，會經過選單所做的全部檢查，然後前往已綁定的傳送通道。未綁定的物品會提示這一點。如果已綁定的傳送通道不存在了，綁定會被清除，該站點也會被遺忘。

## 模型、方塊狀態與材質

*方塊與物品*

定義方塊或物品就會登錄它。它*看起來*如何，仍然是一組一般的資源檔案，放在 Minecraft 已在使用的相同資料夾、相同格式中，位於你自己的命名空間之下。

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### 為變體命名

*模型、方塊狀態與材質*

每個擁有多個變體的方塊都會取得一個名為 `blocks` 的屬性，其值就是定義中的變體名稱。因此登錄 `ruby_ore` 與 `deep_ruby_ore` 的方塊檔案，需要有這兩個變體的方塊狀態：

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

只有單一變體的方塊同樣保有 `blocks` 屬性，所以它的鍵仍是 `blocks=<name>`，但僅限確實有該屬性的類型。有十二種類型把全部中繼資料都用在形狀上，只有一個變體，也沒有 `blocks` 屬性，因此只以自己的屬性為鍵。[依類型區分的方塊狀態](#依類型區分的方塊狀態)說明了哪些是哪些。

方塊若有自己的屬性，會依狀態列出的順序以逗號連接，例如 `blocks=ruby_log,axis=y`、`blocks=ruby_slab,half=bottom`、`blocks=ruby_wall,up=true,north=true`。階梯方塊沒有 `blocks` 屬性，所以只以 `facing=east,half=bottom,shape=straight` 為鍵。有兩個屬性是刻意省略的：牆自己的變體屬性，以及樹葉方塊的 `check_decay` 與 `decayable`，所以樹葉只需要 `blocks=ruby_leaves`。旗幟完全沒有變體屬性，站立時以 `rotation=0` 到 `15` 為鍵，掛在牆上時以 `facing=north` 為鍵，詳見[旗幟](#旗幟)。

### 依類型區分的方塊狀態

*模型、方塊狀態與材質*

方塊狀態檔案必須包含什麼，取決於兩件事：該類型是否帶有 `blocks` 屬性，以及它自己有哪些屬性。

| 類型                      | 登錄內容                                         | 方塊狀態屬性                                                                                                    | 變體數 |
| ------------------------- | ------------------------------------------------ | --------------------------------------------------------------------------------------------------------------- | ------ |
| `basic`、`ore`、`falling` | 一個方塊                                         | `blocks`                                                                                                        | 16     |
| `container`               | 一個方塊                                         | `blocks`                                                                                                        | 16     |
| `flower`                  | 一個方塊                                         | `blocks`                                                                                                        | 16     |
| `portal`                  | 一個方塊                                         | `blocks`                                                                                                        | 16     |
| `portway`                 | 一個方塊                                         | `blocks`，若方塊設定了 `facing` 則加上 `facing`，若設定了 `tall` 則加上 `half`（`lower`、`upper`）              | 1      |
| `fence`、`pane`           | 一個方塊                                         | `blocks`、`north`、`east`、`south`、`west`                                                                      | 16     |
| `wall`                    | 一個方塊                                         | `blocks`、`up`、`north`、`east`、`south`、`west`                                                                | 16     |
| `slab`                    | 兩個，`<name>` 與 `<name>_double`                | 半磚是 `blocks` 與 `half`；雙層磚只有 `blocks`                                                                  | 8      |
| `log`, `pillar`           | 一個方塊                                         | `blocks`、`axis`，其值為 `x`、`y`、`z` 或 `none`                                                                | 4      |
| `carpet`                  | 一個方塊                                         | `blocks`；模型為原版的 `block/carpet`，紋理以 `wool` 傳入                                                       | 16     |
| `leaves`                  | 一個方塊                                         | `blocks`                                                                                                        | 4      |
| `stairs`                  | 一個方塊                                         | `facing`、`half`、`shape`                                                                                       | 1      |
| `door`                    | 一個方塊                                         | `facing`、`half`、`hinge`、`open`                                                                               | 1      |
| `trapdoor`                | 一個方塊                                         | `facing`、`half`、`open`                                                                                        | 1      |
| `fence_gate`              | 一個方塊                                         | `facing`、`in_wall`、`open`                                                                                     | 1      |
| `banner`                  | 兩個，`<name>` 與 `<name>_wall`                  | 站立的是 `rotation`，`0` 到 `15`；牆上的是 `facing`                                                             | 1      |
| `ladder`、`torch`         | 一個方塊                                         | `facing`，火把另外為四面牆加上 `up`                                                                             | 1      |
| `bell`                    | 一個方塊                                         | `facing` 與 `attachment`，其值為 `floor`、`ceiling`、`single_wall` 或 `double_wall`，另加擺動部分的 `body` 項目 | 1      |
| `crop`                    | 一個方塊                                         | `age`，一律為 `0` 到 `7`，不論 `maxAge` 為何                                                                    | 1      |
| 帶 `tall` 的 `crop`       | `<name>` 與 `<name>_part1` 到 `_part<parts - 1>` | 每個方塊都是 `age`，一律為 `0` 到 `7`                                                                           | 1      |
| 帶 `tall` 的 `flower`     | `<name>` 與 `<name>_part1` 到 `_part<parts - 1>` | 每個方塊都是 `blocks`                                                                                           | 16     |
| `cane`                    | 一個方塊                                         | `age`，`0` 到 `15`                                                                                              | 1      |
| `sapling`                 | 一個方塊                                         | `stage`，`0` 到比 `stages` 少一                                                                                 | 1      |
| `vine`                    | 一個方塊                                         | `up`、`north`、`east`、`south`、`west`，且僅限 multipart                                                        | 1      |

有四個屬性會替你去掉，所以寫鍵時不要加上它們：門與柵欄門上的 `powered`、牆上的 `variant`，以及樹葉上的 `check_decay` 與 `decayable`。

不論 `maxAge` 為何，農作物都保有原版的八個 `age` 值，因為 `maxAge` 只決定它能長到多大，所以它的方塊狀態一律寫 `age=0` 到 `age=7`。高大農作物的部件方塊遵循同一規則：每個 `<name>_part1`、`<name>_part2` 等都有自己的方塊狀態，寫 `age=0` 到 `age=7`，模型命名為 `<name>_part<n>_stage<age>`。見[高大植物](#高大植物)。

有兩種類型會登錄第二個方塊。半磚的 `<name>_double` 需要自己的方塊狀態，以 `blocks` 為鍵、不帶 `half`，而且永遠不會有自己的物品。旗幟的 `<name>_wall` 見[旗幟](#旗幟)。

**藤蔓是唯一不能使用 Forge 格式的類型**，因為 `forge_marker` 不支援 multipart，所以它的方塊狀態是一般的原版 `multipart` 清單，材質直接寫進模型裡。

**Forge 格式比較短，範例資源包用的就是它。** 原版方塊狀態把每種組合都寫成各自的鍵，階梯就有四十個。使用 `"forge_marker": 1` 時，檔案只需把每個屬性列出一次，由遊戲自行組合，因此同樣的四十個狀態只要十一個項目：

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` 會合併進每個項目，像 `stairs` 這樣的單純模型名稱表示 `minecraft:block/stairs`，而 `inventory` 是你手中物品所用的模型。三個階梯父模型 `stairs`、`inner_stairs` 與 `outer_stairs` 接受 `bottom`、`top` 與 `side` 材質。

**連接型的類型為每一側加上一個子模型。** 柵欄、玻璃片或牆的每個方向都有一個布林值，`true` 會把另一個模型接在立柱上，而不是取代它：

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

父模型有：帶 `texture` 的 `fence_post` 與 `fence_side`；帶 `wall` 的 `wall_post` 與 `wall_side`，無立柱的情況再加 `block`；以及帶 `pane` 與 `edge` 的 `pane_post`、`pane_side`、`pane_side_alt`、`pane_noside` 與 `pane_noside_alt`。每一個都需要 `"uvlock": true`。

其餘類型只用一個父模型。`cube_all` 接受 `all`，是 `basic`、`ore`、`falling` 或 `leaves` 方塊所需要的。`cube_column` 接受 `end` 與 `side`，用於 `log`，並依 `axis` 旋轉。`cross` 接受 `cross`，是 `flower`、`cane` 或 `sapling` 所需要的；`crop` 則使用它自己各階段的模型。半磚需要兩個自己的模型，下半與上半，因為它是畫成形狀而不是立方體。

**範例資源包就是實際可用的參考。** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) 為上表中的每種類型都附帶定義、方塊狀態與模型，原版格式與 Forge 格式各一份，所以遇到不明顯的形狀，直接複製比自己摸索更快。

### 物品模型

*模型、方塊狀態與材質*

預設情況下，物品使用方塊狀態為該變體提供的模型，因此不需要再做什麼。在方塊上設定 `"itemModel": "item"`，會讓它改為尋找自己的檔案，位於 `models/item/<block>/<variant>.json`。

物品則一律採用後一種方式，因為每個資源包物品都有子類型：

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

路徑是物品的登錄名稱，後面接變體名稱。

流體完全不需要模型，會依 `still` 與 `flow` 材質自動產生一個。

### 門、地板門與柵欄門

*模型、方塊狀態與材質*

這三種都把全部中繼資料用在它們採用的形狀上，所以各自都是單一變體，在寫檔案之前有幾件事值得先知道。

**它們沒有 `blocks` 屬性**，所以它們的方塊狀態只以形狀為鍵：門是 `facing=east,half=lower,hinge=left,open=false`，地板門是 `facing=north,half=bottom,open=false`，柵欄門是 `facing=south,in_wall=false,open=false`。合計 32 個鍵，16 個加 16 個。

**門與柵欄門省略了 `powered`。** 兩者其實都有這個屬性，否則它們的方塊狀態會因為一個看不出任何變化的軸而加倍。它會替你去掉，就像遊戲對自己的門和柵欄門所做的那樣，所以寫鍵時不要加上。地板門從來沒有這個屬性。

**讓模型指向會接受材質的父模型**，而不是已完成的原版模型：

| 類型         | 父模型                                                                                               |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`、`block/door_bottom_rh`、`block/door_top`、`block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`、`block/trapdoor_top`、`block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`、`block/fence_gate_open`、`block/wall_gate_closed`、`block/wall_gate_open` |

門接受兩種材質，`bottom` 與 `top`；另外兩種接受一種，`texture`。兩個門上半部的模型都會用 `bottom` 貼上它們的上緣，所以四個檔案都要宣告兩者，即使上半部的看起來只需要一個。柵欄門的變體需要 `"uvlock": true`，與遊戲自己的一樣。

**它們的材質會用到每一個像素，這一點最容易讓人踩到。** 門的寬面對應 `[0, 0, 16, 16]`，也就是整張圖，而窄邊與頂面、底面取自同一個正方形：側面取第 0 到 3 欄，頂面與底面取第 13 到 16 欄。地板門也一樣，平面取整張圖，四個邊框取自第 13 到 16 列。

所以不要留空白邊。如果以為形狀比檔案窄，就清掉一邊的幾欄，會在面的正中間切出一道縫，並完全失去頂面與底面。應該把門框或門梃畫進這些邊緣像素，它們看起來就像方塊自身邊緣的飾邊。

**它們的物品依類型而不同。** 門的物品是平面精靈圖，即 `item/generated` 套在它自己的 `textures/items/<name>.png` 上，因為手中的門是畫成圖片而不是形狀。地板門與柵欄門的物品則以方塊模型為父模型，分別是下半部與關閉的門，這也是遊戲對自己的同類物品的做法。

三者都接受你給的任何 `material`。柵欄門建立在一個會把自己固定為木質的方塊上，所以本模組在登錄時把材料設回你指定的，這樣石製柵欄門就會像它自稱的石頭一樣用鎬挖掘。

### 旗幟

*模型、方塊狀態與材質*

旗幟是唯一一種方塊的形狀與模型部件的形狀各走各路的類型，所以值得完整說明。

**它會登錄兩個方塊。** 一個定義會給你以自己名稱命名的站立旗幟，以及另一個名為 `<name>_wall` 的方塊，用於懸掛的旗幟。兩者都需要方塊狀態；只有站立的那個有物品，由該物品決定放置哪一個：點擊方塊頂部時放站立的，點擊側面時放牆上的。你永遠不會直接放置牆上的方塊，它也不需要自己的物品。

**站立的需要 Forge 方塊狀態。** 它的屬性是 `rotation`，範圍 `0` 到 `15`，因為旗幟是以十六分之一而不是四分之一圈轉動。原版方塊狀態無法表達：它的 `y` 會經過 `ModelRotation`，而後者只接受 0、90、180 與 270，遇到其他值就會擲出例外。Forge 的格式接受任何角度，所以這十六個項目寫成變換：

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

……依此類推到 `15`，每一個再多轉 `-22.5` 度。正負號與遊戲自己的旗幟一致，它們依旋轉值的負數轉動。請把模型做成朝南，因為玩家面朝南放置旗幟時，旗幟最後指向的就是那裡。牆上的方塊是一般的原版方塊狀態，有常規的四個 `facing` 項目，分別為 0、90、180 與 270，因為它沒有任何小數角度。

**從現代版移植過來的資源包會自動寫入這些內容。** 當現代版的旗幟沒有 1.12.2 方塊狀態時，移植會產生上方所示含十六個 `rotation` 項目的站立方塊狀態、含四個 `facing` 項目的 `<name>_wall` 方塊狀態，以及由旗幟材質產生的平面物品模型，並在移植日誌中記錄。你自己附上的方塊狀態則保持不變。

**模型幾乎有兩個方塊高。** 旗幟在放置與碰撞上只佔一個方塊，但繪製範圍遠超出它，止於自身方塊頂部的模型看起來會矮小。原版的比例以十六分之一方塊為單位，值得原樣照抄：

| 部件     | 起點   | 終點    |
| -------- | ------ | ------- |
| 旗桿     | `0`    | `28`    |
| 橫桿     | `28`   | `29.33` |
| 旗布     | `2.67` | `29.33` |
| 旗布寬度 | `1.33` | `14.67` |
| 牆上旗布 | `-13`  | `13.67` |

所以站立的旗幟一路延伸到 `29.33`，接近兩個方塊，而牆上的旗幟則垂在承載它的方塊*下方*十三個十六分之一處。模型元素的範圍可從 `-16` 到 `32`，所以兩者都放得下。牆上的形式沒有旗桿或橫桿，只有旗布。

**旗布的高度是寬度的兩倍，你的材質也必須如此。** 該面是 `13.33` 乘 `26.67`。把正方形材質貼上去，圖案會被壓成一半高。方塊材質本身不能是寬度兩倍高，因為任何非正方形都會被當成動畫讀取，所以變通的辦法是使用較大的正方形材質圖，把旗布放在其中一部分：一個 32×32 的檔案，把旗布放在 16×32 的區域，以 `"uv": [0, 0, 8, 16]` 定址，旁邊的空間放旗桿與橫桿的長條。UV 座標不論檔案解析度為何都是 0 到 16，所以同樣的數字在任何大小都適用。

**它的物品需要自己的模型。** 繼承這麼高的模型的物品，在一般的方塊縮放下會衝出它的格子，所以請在 `models/item/<name>.json` 加上自己的 `display` 區段，把縮放調小，並把整體平移回畫面內。

**它沒有顏色或圖案。** 資源包旗幟沒有方塊實體，所以沒有任何東西承載原版旗幟存放在方塊實體中的圖層清單。圖案就是材質，就像門的外觀就是它的材質，一個定義就是一面旗幟。替它染色並疊上圖案，是資源包做不到的。

**它採用你給的 `material`。** 它所建立的方塊會把自己固定為木質，所以本模組在登錄時把材料設回你指定的，這樣石製旗幟就會像它自稱的石頭一樣用鎬挖掘。

### 以像素圖編寫的材質

*模型、方塊狀態與材質*

材質可以是 JSON 檔案而不是 PNG。把它放在 PNG 原本該在的位置，並在整個名稱後面加上 `.json`，這樣 `textures/blocks/panel.png.json` 就會回應所有對 `textures/blocks/panel.png` 的請求。其他都不變：模型仍像往常一樣指向 `mypack:blocks/panel`，材質圖集、mipmap 與動畫 `.mcmeta` 都能運作，因為遊戲收到的仍是 PNG。壓縮層是 RDPL 在記憶體中根據基底材質產生的像素圖，資源包中位於該層材質路徑的 PNG 會取代產生的圖。

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| 鍵        | 必填       | 值                       | 預設 | 作用                                                 |
| --------- | ---------- | ------------------------ | ---- | ---------------------------------------------------- |
| `size`    | 是，或繼承 | `widthxheight`           |      | 橫向與縱向各有多少像素                               |
| `rows`    | 是，或繼承 | 文字清單                 |      | 每列像素一個字串，每個像素一個字元，由上往下         |
| `palette` | 是，或繼承 | 物件                     |      | 字元對應到顏色，`#RRGGBB` 或 `#AARRGGBB`             |
| `extends` | 否         | 另一個像素圖             |      | 本像素圖所延伸的起點                                 |
| `tint`    | 否         | 含 `from` 與 `to` 的物件 |      | 沿兩種顏色之間的色階，為所有繼承來的內容重新上色     |
| `notes`   | 否         | 物件                     |      | 字元對應到說明其用途的一行文字，會被繼承，永遠不繪製 |

**不需要宣告名稱。** 檔案自己的路徑就是它的名稱，與 PNG 完全一樣，所以位於 `assets/mypack/textures/blocks/panel.png.json` 的像素圖在模型中是 `mypack:blocks/panel`，位於 `assets/mypack/textures/items/gem.png.json` 的像素圖在物品模型中是 `mypack:items/gem`。沒有任何東西特別指向像素圖；方塊或物品照常指定它的材質，永遠不會知道拿到的是兩者中的哪一種。這也表示方塊與物品資料夾仍然分開，就像 PNG 一樣：`textures/blocks/gem.png.json` 與 `textures/items/gem.png.json` 是兩張不同的材質，並快取成兩個不同的檔案。

**大小隨你決定**，每邊最大 4096，兩邊不必相同。`16x16` 是一般的方塊面，`16x32` 則是門的一半或動畫會用到的那種高長條。大小是經過檢查而不是猜的：每列像素給一行、每個像素給一個字元，否則該像素圖會被拒絕，日誌會指出是哪一列以及發現了什麼。調色盤中沒有顏色的字元會保持透明，所以 `.` 或空格就是一個洞。

**範本才是重點。** `extends` 指定另一個像素圖，寫成 `namespace:path`，或同一資源包內的單純路徑，延伸它的檔案會繼承其 `size`、`rows` 與 `palette`。它自己寫出的內容優先，而且不必全部寫出，所以一個完整的變體可以只是幾種顏色：

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

這就是一張完整的第二種材質：同樣的形狀，換成紫珀色，而且如果範本中的形狀日後被重畫，所有變體都會跟著更新。變體也可以改為給出自己的 `rows` 並保留範本的調色盤，這是反過來的做法，即相同的顏色配上不同的圖案。繼承最多八層，迴圈會被偵測並回報，而指定了無人提供的範本的像素圖會被回報，而不是畫成空白。

**兩張材質中哪一張是範本**，取決於哪一張包含更多區別，而不是哪一張先畫。變體為每個字元給一種顏色，所以範本中稱為同一字元的每個像素，在變體中都是同一種顏色。因此畫在石頭上的礦石無法繼承石頭的 `rows`：石頭把斑點位置都稱為一般石頭，而變體無論怎麼寫都無法把一個字元拆成兩個。反過來就行得通。讓礦石當範本，石頭色調與礦石色調就各自有自己的字元，第二種礦石只要四種顏色：

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

真的想要不同圖案的變體，會像上面那樣給出自己的 `rows`，然後只繼承調色盤。當顏色才是重點、形狀無關緊要時，這樣做值得；當形狀才是重點時，就把形狀放進範本，讓變體去指定顏色。

**範本完全不必是一張材質。** 像素圖只有在路徑以 `.png` 結尾時才會提供給遊戲，所以位於 `textures/blocks/ore_template.json` 的範本對遊戲是看不到的，只為被延伸而存在，而位於 `textures/blocks/ore_template.png.json` 的則也會回應對 `ore_template.png` 的請求。共用的形狀命名時不要加 `.png`，就不會有東西意外地請求它。

**範本也可以是真正的圖片而不是像素圖。** 把 `extends` 指向任何資源包或遊戲本身提供的 PNG，調色盤的意義就變了：鍵變成該圖片中已有的顏色，值則是要換上的顏色。不做任何描繪，也不寫 `rows`，所以資源包可以就地替原版或模組的材質重新上色：

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

這就是用原版自己的石頭做成的紅寶石礦：四種斑點色調被換掉，其他每個像素維持原樣。圖片中不存在的顏色只是永遠比對不到，大小取自圖片，除非你自己指定，而指定的大小必須與之相符。

`extends` 優先採用像素圖：它先在該路徑找像素圖，只有在沒有資源包提供時才退而使用圖片。兩者都不是的名稱會被回報，而不是畫成空白。以圖片為基礎的建構是用戶端的工作，因為讀取的是遊戲自己的資源，所以專用伺服器從不執行。

**範本可以上色而不必重畫。** `tint` 給出兩種顏色，並沿兩者之間的色階為像素圖所繼承的一切重新上色。每個繼承來的顏色，其亮度就是它在該色階上的位置，所以黑色落在 `from`，白色落在 `to`，兩者之間的每個色調依比例混合。透明度維持不變。因此一張灰階範本加兩種顏色就是一個完整的變體：

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` 可以省略，此時它是黑色，上色就變成一般的相乘，與繪製時的 `tintindex` 形式相同。差別在於這種上色是一次畫進 PNG 並快取的，所以每幀零成本，而且能作用在沒有任何東西上色的材質上，但它也無法像 `grass` 或 `foliage` 那樣隨生態域變化。

範本仍是一張一般的像素圖：打開來看，它畫出來就是它本來的灰色。兩種顏色都接受 `#RRGGBB`、`#AARRGGBB` 或開頭為 `0x` 的形式，兩者都不是的值會讓該像素圖不被繪製，而不是畫成錯誤的顏色。上色與其他內容一樣會被繼承，沿繼承鏈往下第一個出現的生效，所以變體自己的上色優先於它所延伸的那個。它也適用於圖片範本，此時在調色盤的顏色替換之後執行。

**上色是兩種顏色之間的色階**，所以只適合色調落在同一條色階上的材質。有兩個不相關區域的形狀，例如礦石的石頭與斑點，就不屬於此類，需要把調色盤完整寫出來。

**知道範本的字元代表什麼**是延伸範本時最麻煩的部分，這就是上面 `notes` 區段的用途：字元對應到一行簡短說明，與調色盤一樣被繼承，且永遠不繪製。替範本的字元加上標籤，延伸它的人就知道該覆寫哪些。

`/rdpl pixelmap <namespace:path>` 會回報一個像素圖實際的結果，這是不必打開鏈上每個檔案就能寫出變體的可靠方法：

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  礦石本體，每個礦塊的大部分
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  礦石陰影，最暗的色調
  a  #747474  86 pixel(s)  set by gem_ore.png.json   石頭，最常見的色調
```

每個字元都會列出它的顏色、涵蓋多少像素、鏈上哪個檔案設定了它，以及該檔案說明它的用途。路徑可以用簡短的寫法 `mypack:blocks/panel`，也可以寫完整。顯示 0 個像素的字元，是調色盤中有列出但 `rows` 從未使用的，通常是某一列打錯字所致。

**繪製好的圖片會存在磁碟上**，位於 `rdploader/pixelmap-cache`，每個命名空間一個資料夾，檔名為材質名稱後面加上其來源的雜湊值。雜湊涵蓋整條鏈，包括像素圖本身與它上面的每個範本，所以編輯範本會改變每個繼承它的變體的戳記，它們都會被重畫。像素圖重畫時，舊的檔案會被清掉。

每次掃描資源包時也會巡視該資料夾，凡是沒有任何資源包再提供其像素圖的圖片都會被刪除，連同留下的空資料夾。重新命名材質、移除資源包、刪除像素圖，其快取的圖片也會跟著消失，而不是永遠留在那裡。刪除整個資料夾只會多花重畫它們的時間，而且掃描資源包時會略過它，所以它絕不會被誤認為資源包。

PNG 永遠優先。如果 `panel.png` 與 `panel.png.json` 同時存在，就會提供 PNG，像素圖不會被繪製，所以日後可以用手繪的材質取代產生的材質，而不必更動任何指向它的東西。

**沒有人必須手寫這些檔案。** 儲存庫附有完整往返流程的指令碼，位於 [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap)：`png_to_pixelmap.py` 把一個 PNG 轉成像素圖，`convert_pack.py` 對資源包內的每個材質執行轉換，`verify_pack.py` 則繪製已轉換資源包的像素圖並與其來源 PNG 比較，因此可以在把原檔收起來之前信任這次轉換。

### 值得留意的陷阱

*模型、方塊狀態與材質*

**指向單純原版模型的方塊狀態也會繼承原版的材質。** `normal_torch`、`ladder`、`wooden_door_*` 與 `wheat_stage*` 都帶有自己的材質，所以指向它們的方塊不論你在方塊狀態中寫什麼，都會是原版的外觀。`cube_all`、`cross` 與 `block/crop` 這類父模型的材質取自方塊狀態，行為正常，[門、地板門與柵欄門](#門地板門與柵欄門)下列出的門、地板門與柵欄門父模型也是如此。

**`forge_marker: 1` 不支援 multipart。** 藤蔓的方塊狀態必須是單純的原版 multipart，材質直接寫進模型，而不是傳入。

**名稱來自語言檔案，而且一個方塊需要兩個。** 方塊或物品會顯示原始鍵，直到 `lang/en_us.lang` 為它提供名稱。你手持並放置的物品，其鍵是方塊的登錄名稱後面接變體，`tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`，這是多數資源包記得寫的那個。方塊本身的鍵只有登錄名稱，`tile.mypack:ruby_ore.name=Ruby Ore`，任何向已放置的方塊詢問名稱的東西都讀取這個，包括容器畫面的標題列。兩個都要寫，否則物品在你手中顯示正確，而它開啟的畫面標題卻是空白。

**單一變體的類型名稱要寫兩次。** 可容納多個變體的方塊，鍵只有登錄名稱，如上所述。把全部中繼資料都用在形狀上的方塊，則在後面再加上變體名稱，所以定義在 `blocks/my_door.json`、只有一個名為 `my_door` 的變體的門，鍵是 `tile.mypack:my_door.my_door.name=My Door`。這涵蓋 `door`、`trapdoor`、`fence_gate`、`banner`、`stairs`、`ladder`、`torch`、`crop`、`cane`、`sapling` 與 `vine`。這類類型若有自己的物品，如門與旗幟，同樣的鍵要在 `item.` 而不是 `tile.` 之下再寫一次。

## 讓原版正確對待你的方塊

*方塊與物品*

原版在十幾個地方是以身分檢查自己的方塊，所以明明該能運作的資源包方塊常常不行。兩個鍵可以解決。

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** 列出你的方塊支援的 Forge 植物類型，讓樹苗、農作物與花可以種在上面。

**`behavesAs`** 讓原版把你的方塊當成它自己的某種方塊：

| 值        | 作用                                                                                |
| --------- | ----------------------------------------------------------------------------------- |
| `till`    | 鋤頭可以把它變成耕地                                                                |
| `path`    | 鏟子可以把它變成土徑                                                                |
| `bush`    | 花、草與樹苗可以種在上面並留在上面，就像泥土一樣。等同於 `plantTypes` 中的 `plains` |
| `animals` | 動物在光照下會在上面生成，就像在草方塊上一樣                                        |

### 生成與天氣屏蔽

方塊可以阻止周圍的怪物自然生成，阻止天氣落到周圍的地面上，或兩者兼用。

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** 會在方塊周圍的立方體範圍內阻止自然生成，向各個方向延伸 `radius` 格，包括上方和下方。刷怪籠、刷怪蛋、命令和繁殖仍然有效。放置方塊後立即生效，破壞後停止。

| 鍵         | 值                          | 預設      | 作用                                                         |
| ---------- | --------------------------- | --------- | ------------------------------------------------------------ |
| `radius`   | 1 到 128                    | 32        | 方塊的作用距離                                               |
| `mobs`     | `hostile`、`passive`、`all` | `hostile` | 阻止哪些生物：怪物、其他生物，或全部                         |
| `entities` | 實體 ID 清單                | 無        | 只阻止這些，仍受 `mobs` 限制。無法辨識的 ID 會記入日誌並忽略 |

**`blocksWeather`** 會阻止雨和雪落到 `radius` 格水平範圍內的每一根柱子上，不論高度。那裡不會積雪（包括季節性雪），水不會結冰，鍋爐不會被注滿，閃電也不會劈中。安裝了 RDPL 的玩家在那裡看不到下雨或下雪，也聽不到雨聲。地面上已有的雪仍會融化。擁有自己天氣渲染器的維度仍會在那裡繪製雨。

| 鍵       | 值       | 預設 | 作用               |
| -------- | -------- | ---- | ------------------ |
| `radius` | 1 到 128 | 32   | 水平方向覆蓋的格數 |

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](02-how-packs-work.md) · [下一頁 →](03-blocks-and-items-2.md)
