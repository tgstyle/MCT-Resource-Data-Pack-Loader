[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](02-how-packs-work.md) · [下一頁 →](03-blocks-and-items-2.md)

# 方塊與物品

## 方塊

*方塊與物品*

`<namespace>/blocks/*.json`

`variants` 內的每個鍵都是一個方塊，登錄在資源包的命名空間之下：同時含有 `ruby_ore` 與 `deep_ruby_ore` 的檔案，會登錄 `mypack:ruby_ore` 與 `mypack:deep_ruby_ore`，並共用檔案在 `variants` 之外寫的每一項設定。檔案本身的名稱只是分組。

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
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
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
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### 類型

*方塊*

| 類型         | 你會得到什麼                                                                                                                                                  |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | 一般的方塊。缺少 `type` 時使用                                                                                                                                |
| `ore`        | 掉落自身以外的東西，受幸運與絲綢之觸影響                                                                                                                      |
| `falling`    | 像沙子或礫石一樣掉落                                                                                                                                          |
| `slab`       | 下半、上半與雙層，兩個可在手中合併                                                                                                                            |
| `stairs`     | 轉角與斜坡自動處理                                                                                                                                            |
| `fence`      | 與鄰近方塊連接，也與其他模組的柵欄連接                                                                                                                        |
| `pane`       | 像玻璃片一樣連接                                                                                                                                              |
| `wall`       | 像鵝卵石牆一樣連接，帶有牆柱形狀                                                                                                                              |
| `door`       | 兩個方塊高，可用手開啟，也會對紅石作出反應                                                                                                                    |
| `trapdoor`   | 裝在方塊頂部或底部的鉸鏈翻板，可用手或紅石開啟                                                                                                                |
| `fence_gate` | 柵欄線中的一道門，可用手或紅石開啟，遇到牆時會降低                                                                                                            |
| `banner`     | 立在柱上或掛在牆上的旗幟，有十六種站立旋轉，帶有你自己的圖案                                                                                                  |
| `ladder`     | 可攀爬，靠牆放置                                                                                                                                              |
| `torch`      | 可放在牆上與地面，帶有粒子。依所寫的原樣發出該變體的 `light`，所以 `0` 的火把不會發光                                                                         |
| `portway`    | 會把自己加入使用者的站點清單，並開啟一個選單，可前往其中任一站點，可設定限制、消耗與閘門。高度為一格或兩格，可朝向玩家。帶有方塊實體                          |
| `bell`       | 像遊戲中村莊裡那種鐘：從側面使用、被紅石觸發或被拋射物擊中時會響，在框架內擺動，並讓附近的突襲者發光。其方塊狀態帶有朝向與懸掛方式                            |
| `log`        | 朝你放置時所貼的那一面旋轉，並帶有 `minecraft:logs` 標籤，讓砍樹與 Blast Plaster 把它當成樹幹                                                                 |
| `pillar`     | 朝你放置的那一面旋轉，與 `log` 相同，但不帶 `minecraft:logs` 標籤，所以砍樹與 Blast Plaster 不會處理它                                                        |
| `carpet`     | 厚度為一格的十六分之一的薄層，與原版地毯相同。不能放在空氣上方，下方方塊消失時它會被破壞並掉落                                                                |
| `leaves`     | 會枯萎、可用剪刀剪下、會染色並掉落樹苗，並帶有 `minecraft:leaves` 標籤。保持 `opaque` 時會畫成實心，像快速樹葉；設為 `"opaque": false` 即可透視               |
| `sapling`    | 長成一棵樹，或長成你的某個結構                                                                                                                                |
| `crop`       | 經歷多個階段生長，掉落種子與作物產物；檔案沒寫的那一項，就用小麥種子與小麥；有 `tall` 時為多格高                                                              |
| `flower`     | 站在土壤上的單格植物；有 `tall` 時為多格高，整株一次放置                                                                                                      |
| `cane`       | 像甘蔗或仙人掌一樣向上成柱生長                                                                                                                                |
| `vine`       | 攀爬並掛在方塊側面。有 `growth` 時會向下長到 `maxHeight`，有 `spread` 時還會向側面延伸到相鄰的牆；沒有時則維持放置時的樣子                                    |
| `portal`     | 把走進去的一切送到另一個維度                                                                                                                                  |
| `container`  | 容納玩家可開啟的物品欄，大小不限，並可在第一次開啟時從戰利品表自行填滿。繪製成一般方塊或箱子，視資源包的要求而定。沒有 `container` 物件時，容納三列、每列九格 |

### 檔案鍵

*方塊*

| 鍵                              | 必填                                | 值                                                | 預設                                                                                               | 作用                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------- | ----------------------------------- | ------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | 是，除非 `compressable` 指定了 `of` | 變體名稱對應到變體的物件                          |                                                                                                    | 每個項目一個方塊。鍵是它的登錄名稱，並決定它的方塊狀態、模型、材質與語言鍵的名稱                                                                                                                                                                                                                                                                  |
| `type`                          | 否                                  | 上列類型之一                                      | `basic`                                                                                            | 方塊採用哪種形態                                                                                                                                                                                                                                                                                                                                  |
| `material`                      | 否                                  | [方塊材料](11-reference.md#值清單)之一            | `rock`; `banner`: `wood`                                                                           | 方塊的行為與它在 1.12.2 上的材料相同：徒手破壞時會不會掉落東西、活塞如何對待它、熔岩會不會點燃它、流動的液體會不會沖走它，以及放置的方塊會不會取代它。`log` 一律是 `wood`，`leaves` 一律是 `leaves`，`vine` 是 `vine`，`torch` 或 `ladder` 是 `circuits`，`crop` 是 `plants`，而 `stairs` 與 `wall` 的行為與其 `modelBlock` 相同                  |
| `soundType`                     | 否                                  | [音效類型](11-reference.md#值清單)之一            | `stone`；`log` 為 `wood`，`leaves` 與 `crop` 為 `plant`，`stairs` 與 `wall` 則採用 `modelBlock` 的 | 腳步聲、破壞與放置的聲音                                                                                                                                                                                                                                                                                                                          |
| `mapColor`                      | 否                                  | [地圖顏色](11-reference.md#值清單)之一            | 取自材料                                                                                           | 它在地圖上的樣子                                                                                                                                                                                                                                                                                                                                  |
| `harvestTool`                   | 否                                  | `pickaxe`、`axe`、`shovel`、`hoe`、`sword`        | `pickaxe`                                                                                          | 由哪種工具採集，會自動寫入遊戲的 `mineable` 標籤；`sword` 會寫進 `resourcedatapackloader:mineable/sword`，由資源包自己的 `sword` 工具挖掘。對掉落物而言，只有在需要工具的材料上才有影響。與 1.12.2 相同，鎬子也能全速挖掘 `rock`、`iron` 與 `anvil`，斧頭則能全速挖掘 `wood`、`plants` 與 `vine`。其他任何名稱，例如 `shears`，會被記入日誌並略過 |
| `harvestToolLevel`              | 否                                  | 0 到 4                                            | `0`                                                                                                | 0 木、1 石、2 鐵、3 鑽石、4 獄髓，會自動寫入 `needs_*_tool` 標籤。`basic`、`ore`、`container`、`portal`、`fence`、`pane`、`log`、`falling`、`slab` 或 `wall` 方塊會忽略它，改採變體的 `harvestLevel`，與 1.12.2 相同                                                                                                                              |
| `silkHarvest`                   | 否                                  | 布林值                                            | `true`                                                                                             | `true`：絲綢之觸會回傳方塊本身。`false`：絲綢之觸不會回傳方塊本身，方塊會像沒有絲綢之觸時一樣掉落                                                                                                                                                                                                                                                 |
| `opensWith`                     | 否                                  | 物品 id                                           | 無                                                                                                 | 讓方塊成為上鎖的箱子：破壞它會掉落方塊本身，而用指定物品右鍵會消耗一個、播放方塊的破壞音效、發放變體的 `drops` 清單並移除方塊。任何其他點擊會顯示語言檔案中的動作列文字 `block.<pack>.<block>.locked`                                                                                                                                             |
| `openSound`                     | 否                                  | 音效名稱                                          | 破壞音效                                                                                           | 上鎖箱子開啟時播放的聲音，取代破壞音效。1.12.2 的名稱仍可讀取，見[音效名稱](11-reference.md#值清單)                                                                                                                                                                                                                                               |
| `expDrop`                       | 否                                  | 含 `min` 與 `max` 的物件                          | 無                                                                                                 | 玩家破壞方塊，或會收集經驗的資源包生物挖掉它時掉落的經驗值；活塞、水與爆炸不會掉落。只有在 `silkHarvest` 為 `true` 時，絲綢之觸才會拿走它                                                                                                                                                                                                         |
| `creativeTab`                   | 否                                  | 分頁名稱                                          | 無                                                                                                 | 它出現在哪個分頁，見[創造模式分頁](03-blocks-and-items-2.md#創造模式分頁)                                                                                                                                                                                                                                                                         |
| `renderLayer`                   | 否                                  | `solid`、`cutout`、`cutout_mipped`、`translucent` | 依類型而定                                                                                         | 如何繪製。預設值：`pane` 以及 `leaves` 為 `cutout_mipped`，`sapling`、`flower`、`crop`、`cane`、`vine`、`ladder`、`torch`、`door`、`trapdoor`、`bell` 為 `cutout`，`portal` 為 `translucent`，其餘為 `solid`（`opaque` 為 false 時為 `cutout`）。自行提供的模型同樣適用；你設定的值優先                                                           |
| `opaque`                        | 否                                  | 布林值                                            | `true`                                                                                             | `true`：完全擋住視線與光線。`false`：不擋。帶箱子模型的容器預設為 `false`；`sapling`、`flower`、`crop`、`cane`、`vine` 也預設為 `false`                                                                                                                                                                                                           |
| `fullCube`                      | 否                                  | 布林值                                            | 與 `opaque` 相同                                                                                   | `true`：填滿它的整個空間。`false`：不填滿                                                                                                                                                                                                                                                                                                         |
| `lightOpacity`                  | 否                                  | 0 到 255                                          | 不透明時為 `255`，否則為 `0`                                                                       | 吸收多少光：15 以上會完全擋住，`0` 則讓陽光直接穿過。`slab` 沿用遊戲自己的值，而箱子模型的容器會讓光穿過                                                                                                                                                                                                                                          |
| `slipperiness`                  | 否                                  | 浮點數                                            | `0.6`                                                                                              | 冰是 `0.98`                                                                                                                                                                                                                                                                                                                                       |
| `flammability`                  | 否                                  | 整數                                              | `0`                                                                                                | 火焰燒毀它的容易程度                                                                                                                                                                                                                                                                                                                              |
| `fireSpread`                    | 否                                  | 整數                                              | `0`                                                                                                | 火焰從它蔓延的容易程度                                                                                                                                                                                                                                                                                                                            |
| `enchantPower`                  | 否                                  | 數字，0 到 15                                     | `0`                                                                                                | 此方塊站在附魔台周圍的環上時，會增加附魔台的力量，和書架一樣。書架為 `1`，附魔台總共最多讀取 15 點力量                                                                                                                                                                                                                                            |
| `explosionResistanceDivisor`    | 否                                  | 浮點數                                            | `1.0`                                                                                              | 用來除每個變體對爆炸的 `resistance`                                                                                                                                                                                                                                                                                                               |
| `modelBlock`                    | 否                                  | 方塊名稱                                          | `minecraft:stone`                                                                                  | 當你的方塊沒有附帶材質也沒有自己的模型時，借用其模型的方塊                                                                                                                                                                                                                                                                                        |
| `itemModel`                     | 否                                  | `state`、`item`                                   | `state`                                                                                            | `state` 跟隨方塊狀態，`item` 尋找自己的檔案 `models/item/<name>.json`                                                                                                                                                                                                                                                                             |
| `tint`                          | 否                                  | `biome`、`none`，或十六進位顏色                   | 無                                                                                                 | 需要模型中的 `tintindex` 才會顯示                                                                                                                                                                                                                                                                                                                 |
| `plantTypes`                    | 否                                  | [植物類型](11-reference.md#值清單)清單            | 無                                                                                                 | 可以種在它上面的東西                                                                                                                                                                                                                                                                                                                              |
| `needsOxygen`                   | 否                                  | `true`, `false`                                   | `true`                                                                                             | 預設為 true；false 可讓此方塊在沒有氧氣的 Ad Astra 星球上繼續存活                                                                                                                                                                                                                                                                                 |
| `behavesAs`                     | 否                                  | `till`、`path`、`bush`、`animals` 的清單          | 無                                                                                                 | 要沿用的原版行為                                                                                                                                                                                                                                                                                                                                  |
| `blocksSpawns`                  | 否                                  | 包含 `radius`、`mobs`、`entities` 的物件          | 無                                                                                                 | 阻止此方塊 `radius` 範圍內的自然生成怪物。參見 [生成與天氣屏蔽](#生成與天氣屏蔽)                                                                                                                                                                                                                                                                  |
| `blocksWeather`                 | 否                                  | 包含 `radius` 的物件                              | 無                                                                                                 | 此方塊 `radius` 範圍內的柱子中，雨和雪會停止落下。參見 [生成與天氣屏蔽](#生成與天氣屏蔽)                                                                                                                                                                                                                                                          |
| `bounds`                        | 否                                  | 六個數字的清單，0 到 1                            | 完整方塊                                                                                           | 瞄準時的外框，寫成 `[x1, y1, z1, x2, y2, z2]`，碰撞箱也相同，除非 `collision` 另行設定                                                                                                                                                                                                                                                            |
| `collision`                     | 否                                  | `false`，或六個數字的清單，0 到 1                 | 方塊自身的碰撞箱                                                                                   | 實體會撞上並站在其上的範圍，寫成 `[x1, y1, z1, x2, y2, z2]`。`false`：實體直接穿過。無效的碰撞箱或數值會記錄到日誌並忽略                                                                                                                                                                                                                          |
| `speedFactor`                   | 否                                  | 數字，0 以上                                      | `1`                                                                                                | 實體每一刻停留在此方塊上時，速度會乘以此值。小於 `1` 會減速，大於 `1` 會加速                                                                                                                                                                                                                                                                      |
| `jumpFactor`                    | 否                                  | 數字，0 以上                                      | `1`                                                                                                | 乘在生物或玩家從此方塊起跳的跳躍高度上。`0` 則無法起跳                                                                                                                                                                                                                                                                                            |
| `requires`                      | 否                                  | 模組 id 或資源包命名空間清單                      | 無                                                                                                 | 除非全部存在，否則跳過該檔案                                                                                                                                                                                                                                                                                                                      |
| `particle`                      | 僅限 torch                          | `none`、`flame`、`colored`                        | `flame`                                                                                            | 火把上方的粒子                                                                                                                                                                                                                                                                                                                                    |
| `particleColor`                 | 僅限 torch                          | 十六進位顏色                                      | `FFFFFF`                                                                                           | 當 `particle` 為 `colored` 時使用                                                                                                                                                                                                                                                                                                                 |
| `smoke`                         | 僅限 torch                          | 布林值                                            | `true`                                                                                             | `true`：會冒煙。`false`：不冒煙                                                                                                                                                                                                                                                                                                                   |
| `leafSapling`                   | 僅限 leaves                         | 方塊名稱                                          | 無                                                                                                 | 它們掉落的樹苗                                                                                                                                                                                                                                                                                                                                    |
| `leafSaplingChance`             | 僅限 leaves                         | 整數                                              | `5`                                                                                                | 樹葉被破壞時掉落樹苗的機率（百分比，0 到 100）。越高掉落得越頻繁，每級幸運增加 2                                                                                                                                                                                                                                                                  |
| `seed`                          | 僅限 crop                           | 物品名稱                                          | `minecraft:wheat_seeds`                                                                            | 種下它的物品，以及未成熟作物掉落的東西                                                                                                                                                                                                                                                                                                            |
| `produce`                       | 僅限 crop                           | 物品名稱                                          | `minecraft:wheat`                                                                                  | 收成得到的東西                                                                                                                                                                                                                                                                                                                                    |
| `maxAge`                        | 僅限 crop                           | 整數                                              | `7`                                                                                                | 有多少生長階段                                                                                                                                                                                                                                                                                                                                    |
| `growth`                        | 僅限植物                            | 物件                                              | 無                                                                                                 | 見[生長](#生長)                                                                                                                                                                                                                                                                                                                                   |
| `tall`                          | crop、flower                        | 物件                                              | 無                                                                                                 | 多格高。見[高大植物](#高大植物)                                                                                                                                                                                                                                                                                                                   |
| `sapling`                       | 僅限 sapling                        | 物件                                              | 無                                                                                                 | 見[樹苗](#樹苗)                                                                                                                                                                                                                                                                                                                                   |
| `portal`                        | 僅限 portal                         | 物件                                              | 無                                                                                                 | 見[傳送門與閘門](06-the-world-1.md#傳送門與閘門)                                                                                                                                                                                                                                                                                                  |
| `container`                     | 僅限 container                      | 物件                                              | 無                                                                                                 | 見[容器](#容器)                                                                                                                                                                                                                                                                                                                                   |
| `portway`                       | 僅限傳送通道                        | 物件                                              | 無                                                                                                 | 見[傳送通道](#傳送通道)                                                                                                                                                                                                                                                                                                                           |
| `bell`                          | 僅限 bell                           | 物件                                              | 無                                                                                                 | 見[鐘](#鐘)                                                                                                                                                                                                                                                                                                                                       |
| `tagged`                        | 否                                  | `true` 或 `false`                                 | `true`                                                                                             | 僅適用於 `log`：設為 `false` 時，該方塊不會進入 `minecraft:logs` 標籤，`pillar` 即是如此                                                                                                                                                                                                                                                          |
| `weight`                        | 否                                  | 0 或更大的數字                                    | 無                                                                                                 | 方塊物品的攜帶重量，單位與重量檔案相同。優先於所有重量檔案項目。見[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                                              |
| `contactDamage`                 | 否                                  | 物件                                              | 無                                                                                                 | 會傷害站在此方塊上的生物，和原版岩漿一樣：每隔 `every` 刻（`20`，至少為 1）造成 `amount` 點（`1.0`，0 以上）的 `damageType`（`hot_floor`）傷害。流體則改用其 `creatures` 鍵                                                                                                                                                                       |
| `contactDamage.skipsFireImmune` | 否                                  | 布林值                                            | `true`                                                                                             | `true` 讓免疫火焰的生物免受傷害。`false` 則連它也會受傷                                                                                                                                                                                                                                                                                           |
| `contactDamage.sneakSafe`       | 否                                  | 布林值                                            | `false`                                                                                            | `true` 讓潛行中的玩家免受傷害。`false` 則連他們也會受傷                                                                                                                                                                                                                                                                                           |
| `randomTick`                    | 否                                  | 物件                                              | 無                                                                                                 | 方塊在自身的隨機刻時變成另一個方塊。`becomes` 是變成的方塊狀態（必填），`chance` 是每次隨機刻的機率（`0` 到 `1`，預設 `1`），`sound` 是變化時在方塊處播放的聲音（預設無）。世界的 `randomTickSpeed` 必須大於 0。適用於一般方塊及以其為基礎的類型，不適用於植物、流體或其他有自身刻的類型。帶 `spreadsOnto` 的方塊照舊蔓延                         |
| `detector`                      | 否                                  | 名稱，例如 `gate_sensor`                          | 無                                                                                                 | 使方塊回報紅石變化。它會取得 `powered` 方塊狀態，隨紅石能量到達與離開而開啟及關閉，並觸發 `detector_change` 事件。僅適用於 `basic`、`ore` 與 `container` 方塊。否則 RDPL 會記錄錯誤並忽略 `detector`                                                                                                                                              |
| `detectorOnPlace`               | 否                                  | 布林值                                            | `false`                                                                                            | 僅適用於 `detector`。`true`：放置方塊時也會觸發 `detector_change`，無論是否供電。`false`：僅在之後供電狀態改變時才觸發                                                                                                                                                                                                                            |

使用 `detector` 的方塊會把紅石變化回報給腳本，即[`detector_change` 事件](09-control-1.md#腳本事件)。它的 `powered` 狀態會隨世界儲存，因此重新啟動不會遺失任何東西。兩種狀態都以方塊狀態檔已指定的變體繪製，且兩者使用同一個模型，所以方塊狀態檔不需要 `powered` 變體。除非 `detectorOnPlace` 為 `true`，否則放在已供電處的偵測器會記錄為供電狀態，但不會觸發事件。對已放置的方塊新增 `detector`，會以未供電的狀態載入，並在下一次鄰近更新時回報。從包中移除 `detector` 後，每個偵測器都會以一般方塊載入，沒有 `powered` 狀態。

### 壓縮層

*方塊*

`compressable` 會在方塊檔案的第一個變體之上堆疊層。該變體為第 0 層，每個檔案只產生一組層。第 n 層是它自己的方塊 `<name>_compressed_<n>`，n 為 1 到 20。硬度與爆炸抗性隨層數增加，每一層都掉落自身，工具與音效取自基底方塊。

每一層還會取得物品與方塊標籤 `c:compressed/<name>/<n>x`，其材質比低一層暗，並帶有逐層加大的邊框。會燃燒的基底方塊讓每一層的燃燒時間是低一層的十倍。燃燒時間上限為 2147483647。

方塊的 `container` 或帶有 `detector` 的方塊不能作為基底，因為壓縮層是沒有這兩者的一般方塊。RDPL 會記錄錯誤，且不會為其建立壓縮層。

沒有自己方塊的檔案可以改用 `item` 壓縮一個物品。此時第 0 層是 RDPL 產生的方塊 `<name>_compressed_0`：九個該物品可以合成它，它也能合成回九個。它的材質是物品自己的材質，襯以物品顏色的底色並加深。與 Additional Compression 一樣，第 0 層的硬度為 6，燃燒時間是一個物品的十倍，標籤從第 0 層的 `1x` 開始。

要自己繪製各層，請在 RDPL 原本會繪製的位置放入一張 PNG：`assets/<namespace>/textures/block/<name>_compressed_<n>.png`，其中 `<namespace>` 是檔案的命名空間，`<n>` 是層編號。RDPL 只繪製資源包中沒有提供的層，因此你可以替換一層或全部層。若想保留 RDPL 的變暗效果與邊框，但以另一張圖為起點，請改為給檔案設定 `texture`，每一層都會由它產生。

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
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| 鍵        | 必填                         | 值                                 | 預設           | 作用                                                                                                                                                                                                                                            |
| --------- | ---------------------------- | ---------------------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | 是                           | 1 到 20                            |                | 在第 0 層之上建立的層數。之後調低不會移除已放置的方塊；被移除層的 ID 會被讀取為剩下的最高層                                                                                                                                                     |
| `of`      | 僅無 `variants` 和 `item` 時 | `id`，例如 `minecraft:cobblestone` | 無             | 沒有 `variants` 的檔案中要壓縮的方塊，可以是其他模組或原版方塊，也可以是資源包定義的方塊                                                                                                                                                        |
| `item`    | 僅無 `variants` 和 `of` 時   | `id`，例如 `minecraft:flint`       | 無             | 沒有 `variants` 的檔案中要壓縮的物品，可以是其他模組或原版物品。第 0 層是由九個該物品製成的 RDPL 方塊                                                                                                                                           |
| `texture` | 否                           | 材質路徑                           | 基底模型的材質 | 用來建立各層的基底材質，取代 RDPL 從基底方塊或物品模型讀取的材質                                                                                                                                                                                |
| `recipes` | 否                           | 布林值                             | `true`         | `true` 新增合成配方 `<name>_compress_<n>` 與 `<name>_decompress_<n>`：第 n-1 層的 9 個以 3x3 排列合成第 n 層的 1 個，反向則 1 個合成 9 個。`item` 的 `_compress_0` 與 `_decompress_0` 則用九個物品合成第 0 層，反向亦然。`false` 則兩組都不新增 |

### 變體鍵

*方塊*

| 鍵              | 必填        | 值                                   | 預設     | 作用                                                                                                                                                           |
| --------------- | ----------- | ------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | 否          | 浮點數                               | `1.0`    | 破壞它要多久。黑曜石是 `50`，`-1` 為無法破壞                                                                                                                   |
| `resistance`    | 否          | 浮點數                               | `5.0`    | 以 1.12.2 的讀法計算的爆炸抗性：方塊只保留該數值的五分之三，所以 `10` 會得到石頭的 `6`                                                                         |
| `light`         | 否          | 0 到 15                              | `0`      | 發出的光                                                                                                                                                       |
| `harvestLevel`  | 否          | 0 到 4                               | `0`      | `basic`、`ore`、`container`、`portal`、`fence`、`pane`、`log`、`falling`、`slab` 或 `wall` 方塊的工具等級，取代檔案的 `harvestToolLevel`。其他類型則依檔案的值 |
| `rarity`        | 否          | `common`、`uncommon`、`rare`、`epic` | `common` | 提示文字中的名稱顏色                                                                                                                                           |
| `maxSize`       | 否          | 1 到 64                              | `64`     | 堆疊數量                                                                                                                                                       |
| `tags`          | 否          | 標籤 id 清單                         | 無       | 此變體會被寫入的方塊與物品標籤，例如 1.20.1 上的 `forge:ores/ruby` 或 1.21.1 上的 `c:ores/ruby`。標籤檔案會自動產生                                            |
| `drops`         | 否          | 掉落物清單                           | 掉落自身 | 破壞它會得到什麼                                                                                                                                               |
| `contactDamage` | 否          | 物件                                 | 檔案的   | 取代此變體的檔案 `contactDamage`；`{ "amount": 0 }` 會將它關閉                                                                                                 |
| `container`     | 否          | 含 `rows` 與 `columns` 的物件        | 檔案的值 | 用於容器方塊，該變體自己的大小。參見[容器](#容器)                                                                                                              |
| `portal`        | 僅限 portal | 物件                                 | 檔案的   | 此變體自己的傳送門，取代檔案的，寫法如[傳送門與閘門](06-the-world-1.md#傳送門與閘門)。檔案仍需要有自己的一個                                                   |

**名稱是永久的。** 變體的鍵會寫進每個包含它的存檔。之後重新命名會讓已放置的方塊變成空氣，除非用[登錄表重新命名](02-how-packs-work.md#登錄表重新命名)把舊名稱對應到新名稱。一個檔案可以放任意多個變體；每個都是獨立的方塊，1.12.2 資源包的 `meta` 鍵會被忽略，並在日誌中留下註記。

### 掉落物

*方塊*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| 鍵            | 必填   | 值             | 預設                                    | 作用                                                                                                                                                                                       |
| ------------- | ------ | -------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`       | 二選一 | 方塊或物品名稱 |                                         | 掉落的內容                                                                                                                                                                                 |
| `entity`      | 二選一 | 實體名稱       |                                         | 方塊破壞時放出的實體，用來取代物品                                                                                                                                                         |
| `amount`      | 否     | 整數或範圍     | `1`                                     | 數量                                                                                                                                                                                       |
| `chance`      | 否     | 0 到 100       | `100`，`guaranteed` 為 `false` 時為 `0` | 掉落到底會不會發生的機率                                                                                                                                                                   |
| `weight`      | 否     | 整數           | `0`                                     | 大於零時，此項目加入一個只會掉出一個東西的池。見下文                                                                                                                                       |
| `bonusChance` | 否     | 整數清單       | 無                                      | 機率（百分比）清單，每個幸運等級一個項目，從沒有幸運開始。每個值是掉落物再多出一次、數量相同的機率，與 `chance` 用同一次骰子判定，所以最多只會多出一份。最後一個項目也適用於更高的幸運等級 |
| `guaranteed`  | 否     | 布林值         | `true`                                  | `chance` 的舊式簡寫。`true` 為 `100`，`false` 為 `0`                                                                                                                                       |

每個沒有 `weight` 的項目都是各自獨立判定，所以有三個這類項目的方塊可能三個全掉，也可能一個都不掉。給項目加上 `weight` 後，它們就不再獨立：會組成一個池，方塊每次破壞時恰好從中選出一個，機率與權重成正比。上例中，鑽石與綠寶石以一比四共用一個池，因此兩者之一必定掉出，其中綠寶石佔五分之四；紅寶石與煤炭則各自單獨判定，蠹魚又是另一回事。物品與實體分開入池，所以有權重的物品和有權重的實體不會互相競爭。

指定 `entity` 的項目，會在方塊原本所在之處放出一個實體，面向隨機方向，而生物會依當地難度獲得其平常的生成處理，因此出現時會帶有它本來會有的裝備與效果。`amount` 決定數量，`chance` 決定頻率，`weight` 則把它放進實體池。它在方塊破壞時發生，不論是怎麼破壞的，所以爆炸或活塞放出它們，與鎬子沒有差別。`bonusChance` 與幸運對實體沒有意義，會被忽略。

同時指定 `block` 與 `entity` 的掉落項目會使用實體，並在日誌中說明。

掉落物會寫進產生的戰利品表，位於資源包命名空間下的 `loot_tables/blocks/<name>.json`，除非資源包在該路徑自帶了一個，此時方塊使用資源包的檔案，`drops` 不會被讀取。

### 生長

*方塊*

適用於 `crop`、`flower`、`cane` 與 `vine`。

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| 鍵                | 必填 | 值                                | 預設           | 作用                                                                                                                                                                                                      |
| ----------------- | ---- | --------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | 否   | 整數，或 `{ "min": 0, "max": 2 }` | `1`            | 僅限作物。完全長成的作物每次收穫時擲骰決定掉落幾個作物物品。`min` 為 0 時可能什麼都不掉落。種子不變。搭配 `tall` 與 `produceFrom: all` 時，每個成熟的部分都會再擲骰一次                                   |
| `stages`          | 否   | 整數                              | `16`           | 完成之前的生長階段數。藤蔓會在這麼多次隨機刻中嘗試生長一次                                                                                                                                                |
| `spread`          | 否   | 整數                              | `0`            | 僅限藤蔓。`0` 或 `1` 會關閉向側面的蔓延。大於這個值時，只有當側面兩格、上下一格範圍內（含它自身）的同種藤蔓少於這個數量時，藤蔓才會向側面蔓延一格，所以數值越大，長得越密。它延伸的範圍不會超過下一個方塊 |
| `maxHeight`       | 否   | 整數                              | `3`            | 甘蔗與藤蔓。柱子長多高，或藤蔓往下垂多遠；`1` 的藤蔓既不生長也不蔓延                                                                                                                                      |
| `soil`            | 否   | 方塊名稱清單                      | 該類型的一般值 | 它所立足的方塊                                                                                                                                                                                            |
| `drop`            | 否   | 物品名稱                          | 無             | 甘蔗與藤蔓。破壞時掉落的東西；花會掉落自身                                                                                                                                                                |
| `dropCount`       | 否   | 整數                              | `1`            | 甘蔗與藤蔓。數量                                                                                                                                                                                          |
| `needsSky`        | 否   | 布林值                            | `false`        | `true`：只在看得見天空處生長。`false`：不需要天空                                                                                                                                                         |
| `needsWater`      | 否   | 布林值                            | `false`        | `true`：只在水附近生長。`false`：不需要水                                                                                                                                                                 |
| `waterRange`      | 否   | 整數                              | `1`            | 那些水可以離多遠                                                                                                                                                                                          |
| `damage`          | 否   | 布林值                            | `false`        | `true`：傷害碰到它的東西。`false`：不造成傷害                                                                                                                                                             |
| `damageAmount`    | 否   | 浮點數，半顆心                    | `1.0`          | 造成多少傷害                                                                                                                                                                                              |
| `breaksNeighbors` | 否   | 布林值                            | `false`        | `true`：會破壞放在它旁邊的方塊，就像仙人掌。`false`：不會                                                                                                                                                 |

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

**如何破壞。** 部件只能站在基礎方塊或其下方的部件上。無論原因為何，破壞部件下方的任何東西都會使它掉落，每個部件按各自的規則只掉落一次。`regrow` 為 `false` 時，玩家破壞某個部件也會破壞基礎方塊；以其他方式遺失的部件由基礎方塊重新長出。創造模式破壞不掉落任何東西。對任一部件使用骨粉，作用於基礎方塊。

**碰撞箱與外觀。** 部件沒有碰撞。基礎方塊在第一個 `rise` 年齡之前保持原版依年齡變化的作物碰撞箱，之後是完整方塊，而部件是向內縮進兩像素的完整方塊。對部件使用中鍵取得方塊會得到種子，花朵則得到基礎方塊的物品。各部件本身就是獨立的方塊，其方塊狀態與模型由[模型、方塊狀態與材質](#模型方塊狀態與材質)中所列的材質生成：作物用 `<name>_part<n>_stage<age>`，依 `age` 繪製；花朵用 `<name>_part<n>`；缺少時都回退到基礎方塊的材質。莖畫在基礎方塊與中間部件上，穗畫在頂端。

### 蔓延

*方塊*

適用於 `basic` 與 `ore` 方塊。指定了可蔓延到哪些方塊的方塊，行為就像草蔓延到泥土上。

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| 鍵            | 必填 | 值           | 預設 | 作用                                   |
| ------------- | ---- | ------------ | ---- | -------------------------------------- |
| `spreadsOnto` | 否   | 方塊名稱清單 | 無   | 它蔓延到的方塊。第一個是它變回去的方塊 |

此方塊會接收隨機刻，並沿用原版草的行為。上方光照為 9 以上時，它每刻會在一個隨機位置嘗試四次，範圍為左右各一格以內、從下方三格到上方一格。若該位置是所列方塊之一、其上方光照為 4 以上，且其上方的方塊遮擋的光不超過 2，該位置就會變成本方塊。當上方光照低於 4 且其上方的方塊遮擋的光超過 2 時，它會變回清單中的第一個方塊。`minecraft:dirt` 僅指普通泥土，`minecraft:coarse_dirt` 則是粗泥土。

### 樹苗

*方塊*

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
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
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| 鍵           | 必填 | 值               | 預設                   | 作用                                                                                                                                          |
| ------------ | ---- | ---------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | 否   | 方塊名稱清單     | 無                     | 它可以在什麼上面生長                                                                                                                          |
| `stages`     | 否   | 整數             | `2`                    | 變成樹之前的生長階段數                                                                                                                        |
| `chance`     | 否   | 整數             | `7`                    | 每次隨機刻有 N 分之一的機率                                                                                                                   |
| `light`      | 否   | 0 到 15          | `9`                    | 需要的光照等級                                                                                                                                |
| `log`        | 否   | 方塊名稱         | `minecraft:oak_log`    | 樹幹方塊                                                                                                                                      |
| `leaves`     | 否   | 方塊名稱         | `minecraft:oak_leaves` | 樹葉方塊                                                                                                                                      |
| `height`     | 否   | 整數             | `4`                    | 樹幹高度                                                                                                                                      |
| `vines`      | 否   | 布林值           | `false`                | `true`：從樹葉上垂下藤蔓。`false`：不垂下                                                                                                     |
| `structure`  | 否   | `namespace:name` | 無                     | 長成這個範本，而不是產生出來的樹                                                                                                              |
| `structures` | 否   | 清單             | 無                     | 要長成的多個範本，每次生長時挑一個。每個項目寫成 `{ "structure": "namespace:name", "weight": 3 }`，或只寫名稱表示機率均等。會取代 `structure` |

**逐步長成樹。** 給樹苗一個 `trees` 清單，它就不會再一次整棵掉落。完成自己的階段後，它會開始長出一棵樹，每次長幾格，直到你列出的最終形狀。下面每個鍵都是選填的；沒有 `trees` 時，這些鍵都不會被讀取，樹苗的運作與上面所述相同。有 `trees` 時，`structure` 與 `structures` 會被忽略，載入時日誌寫入一條警告。

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| 欄位               | 值                                              | 預設                                                                                                        | 作用                                                                                                          |
| ------------------ | ----------------------------------------------- | ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` 範本的名稱                     | 無                                                                                                          | 最終形狀就是該範本，以樹苗為中心放置，與上面的 `structure` 相同，然後繞其中心柱鏡像與旋轉。樹幹必須立在該柱上 |
| `turns`、`mirrors` | 清單，與 `imprint` 的 `turns` 和 `mirrors` 相同 | 只有 `none`                                                                                                 | 在樹開始生長時選定一次。只有 `structure` 項目會讀取它們；其他項目會寫入一條警告                               |
| `vanilla`          | `minecraft:<name>_sapling`                      | 無                                                                                                          | 最終形狀是原版該樹苗在此處會長出的樹，採用原版自己的機率與 2x2 規則。來自其他模組的 ID 會出錯，該項目會被丟棄 |
| `own`              | `true`                                          | 無                                                                                                          | 最終形狀是所對應樹苗自己長出的樹。你的方塊使用它生成的樹；原版樹苗則使用自己的樹，與 `vanilla` 相同           |
| `inSteps`          | 布林值                                          | `structure`、`vanilla` 為 `true`，`own` 在原版或 RDPL 樹苗上也是 `true`；`own` 在其他模組的樹苗上為 `false` | `true` 以步進方式長樹。`false` 會在樹開始時整棵放置形狀，所以模組的樹會照模組繪製的樣子生長，除非你選擇開啟   |
| `weight`           | 整數，1 以上                                    | `1`                                                                                                         | 它在挑選中佔的比例                                                                                            |

## 容器

*方塊與物品*

`<namespace>/blocks/*.json`、`<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| 設定              | 類型         | 預設     | 作用                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------- | ------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 整數         | `3`      | 有幾列格子，1 到 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `columns`         | 整數         | `9`      | 一列有幾個格子，1 到 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `lootTable`       | 文字         | 空       | 第一次有任何東西接觸其內容時（玩家開啟、漏斗、比較器或破壞它）擲入方塊的戰利品表，就像地城箱子被填入一樣。玩家放置的容器永遠不會抽取。空值則讓它一開始是空的                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `chestModel`      | 布林值或文字 | `false`  | `true` 繪製成帶可開啟蓋子的箱子，使用原版箱子圖樣；像 `mypack:entity/chest/strongbox` 這樣的材質名稱則改用你自己的箱子圖樣表，放置的方塊與物品皆然。`false` 則以你自己的材質繪製一般方塊。箱子模型的方塊也會把 `opaque` 預設為 `false`，就像原版箱子，所以光不會在方塊處被切斷，箱子也不會被畫得很暗                                                                                                                                                                                                                                                                                                                                   |
| `facing`          | 布林值       | `false`  | `true`：放置的方塊會將正面（模型的北面）朝向玩家。在 1.12.2 上，你的 blockstate 檔案必須寫出各個變體，例如 `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`；在之後的版本上，由產生的 blockstate 旋轉模型，你自己的 blockstate 檔案也可以寫 `facing`。結構旋轉時它也會隨之旋轉。僅用於方塊；用在物品上，或與 `chestModel`、`shulkerModel` 一起使用時，會輸出一行錯誤訊息                                                                                                                                                                                                                          |
| `shulkerModel`    | 布林值或文字 | `false`  | `true` 會將它繪製成界伏盒，蓋子隨開啟而升起並轉動，開關音效與紫色的原版圖樣都與原版界伏盒相同；像 `minecraft:entity/shulker/shulker_red` 這樣的材質名稱，或是依原版排列的你自己的圖樣表，則改用該材質繪製，適用於放置的方塊與物品。界伏盒會面向放置時所貼的那一面，和原版界伏盒一樣，因此可以立在地上、從天花板垂下，或貼著牆側躺。與 `chestModel` 相同，它把 `opaque` 預設為 `false`。兩者同時設定時會繪製成箱子並忽略 `shulkerModel`，同時留下一行錯誤說明。`false` 則依 `chestModel` 的設定繪製                                                                                                                                     |
| `guiTexture`      | 文字         | 空       | 畫面使用你自己的背景圖片。空值則以原版箱子畫面拼出符合列數與欄數所需大小的畫面                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `guiWidth`        | 整數         | 無       | 畫面寬度，從該圖片的左上角起算，圖片視為 256 乘 256 的圖樣表，使用 `guiTexture` 時必填                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `guiHeight`       | 整數         | 無       | 畫面高度，使用 `guiTexture` 時必填                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `keepContents`    | 布林值       | `false`  | `true`：破壞方塊時，它會以單一物品掉落，並保留裡面的所有內容，就像界伏盒一樣；放置該物品後，內容會原封不動放回。不論用什麼工具破壞，或是被爆炸摧毀，掉落的都是方塊本身而不是 `drops` 清單，鐵砧取的名字也會保留，且無法堆疊；創造模式玩家破壞空的方塊時不會掉落任何東西。物品的提示框會顯示裡面裝有幾組物品。它不能放進其他由包定義的容器或隨身攜帶的容器，漏斗也無法把它送進帶有 `keepContents` 的方塊，因此不會形成巢狀；原本已在裡面的容器物品會在方塊被破壞時掉出來。僅適用於方塊；`false`：內容物照舊散落一地                                                                                                                     |
| `ender`           | 布林值       | `false`  | `true`：打開玩家自己的儲存空間，取代容器自身的格子，就像終界箱一樣。所有設定了 `ender` 的容器，無論是方塊或物品，無論是手持還是裝備在 Curios 欄位中，打開的都是同一個儲存空間，而每位玩家放入的東西只屬於他自己，除非 `enderOwner` 指定了另一個儲存空間。儲存空間隨世界保存，每位玩家在所有維度中各有一個，死亡後仍保留；最多可容納 108 格，容器顯示前 `rows` × `columns` 格，因此較小的容器會把其餘格子藏起來，但不會遺失。`lootTable` 與 `keepContents` 在此會被忽略，並留下一行錯誤說明。只有 `enderAutomation` 為 `true`，漏斗或管線才能將物品放入其中。`false`：容器保留自己的格子                                                |
| `enderAutomation` | 布林值       | `false`  | 僅用於 `ender` 為 `true` 的方塊。`true` 時，漏斗、管線和比較器會使用放置該方塊的玩家的儲存空間，無論該玩家是否在線：它們將物品放入、取出，並讀取其裝滿的程度，作用於前 `rows` × `columns` 格。打開該方塊的人仍只看到自己的儲存空間。由非玩家放置的方塊，或在舊版本中於設為 `true` 之前放置的方塊，沒有擁有者，在被破壞並重新放置之前，都不會接受自動化操作。`ender` 未設為 `true` 時，會被忽略並留下一行錯誤說明。`false`：漏斗、管線與比較器無法接觸該儲存空間                                                                                                                                                                        |
| `contentsLine`    | 布林值       | `false`  | 僅適用於物品：`true` 會在物品上加一行提示框文字 `Holds 3 stacks`，計算它裝了幾組，和已設定 `keepContents` 的方塊做法相同。`false` 則不在物品上顯示這行                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enderChest`      | 布林值       | `false`  | `true`：在設有 `ender`、最多 27 格、`enderOwner` 為 `player` 且沒有 `enderAutomation` 的容器上，擁有者在線時開啟其原版終界箱，而不是玩家自己的儲存。其他容器上會記錄日誌並忽略。`false`：開啟玩家自己的儲存                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enderOwner`      | 文字         | `player` | 在設有 `ender` 的容器上，決定開啟哪一份儲存。`player`：開啟者本人的儲存。`team`：開啟者所屬隊伍共用的一份儲存。`placer`：放置方塊的玩家的儲存，所有人皆然。若無隊伍，或沒有放置者（例如隨身攜帶的物品），則開啟開啟者自己的儲存。在沒有 `ender` 的容器上會記錄日誌並忽略                                                                                                                                                                                                                                                                                                                                                               |
| `tooltip`         | 布林值       | `false`  | `true`：物品會獲得關於該容器的灰色提示文字，包括它打開的是誰的終界儲存空間、它放置為或清洗成的內容、剩餘的使用次數與 Curios 欄位，每項僅在適用時顯示。開啟 `vanillaClients` 時，不會顯示任何一行。`false`：沒有這些提示文字                                                                                                                                                                                                                                                                                                                                                                                                            |
| `blacklist`       | 文字清單     | 無       | 無法放入的物品，寫成物品 id 或 `#` 物品標籤。點擊、Shift 點擊與漏斗都會拒絕它們。會保留內容的容器物品與界伏盒式的盒子，本來就一律被拒絕                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `uses`            | 整數         | `0`      | 用於攜帶的容器物品時，代表可以開啟的次數。每次開啟用掉一次；達到上限後，它會留在物品欄中，並拒絕開啟。以一條進度列顯示剩餘次數。`0` 表示無限。方塊會忽略此鍵，並輸出一行錯誤訊息                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `wornOut`         | 文字         | `keep`   | 攜帶的容器在 `uses` 用完時的行為：`keep` 會保留下來並拒絕開啟，`break` 則在最後一次開啟時用完消失。終界儲存空間的內容永遠不會遺失                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `washesTo`        | 文字         | 空       | 用此物品右鍵一個盛有水的煉藥鍋，它會變成這裡所寫的物品 `modid:item`，並保留內容物、名稱以及其他存在上面的所有資料。煉藥鍋的水會少一格，和皮革盔甲的做法相同，創造模式也一樣。兩個物品都需要相同的 `rows`、`columns` 與 `ender`，否則會留下一行錯誤說明且不清洗。潛行時會略過。空值：煉藥鍋沒有任何作用                                                                                                                                                                                                                                                                                                                                 |
| `placesAs`        | 文字         | 空       | 潛行並以此物品右鍵點擊方塊，會將它放下成此處指定的容器方塊（`modid:block`），內容與名稱都保留，物品則會被消耗。堆疊自身的 meta 會選出相同編號的方塊變體。該方塊需要 `keepContents`（或 `ender`，此時物品也需要 `ender`），並需要相同的 `rows` 與 `columns`，否則會輸出一行錯誤訊息，且不會放置此物品。破壞該方塊時，會以原本的內容將此物品掉落回來，取代方塊自身的物品。物品的損耗（`uses`）會保留在放置的方塊上，並隨掉落的物品一同返回：每次開啟方塊消耗一次使用次數（創造模式不消耗），達到上限時依 `wornOut` 處理，其中 `break` 會移除方塊且不掉落物品，只掉落其中存放的內容。不潛行時，物品仍像以前一樣開啟。留空：此物品無法放置 |
| `rename`          | 布林值       | `false`  | `true`：物品的畫面標題列會多一個小的 `Aa` 按鈕。點擊會開啟文字畫面，按完成即為物品命名（最多 35 個字元，與鐵砧相同），並以新名稱在標題中重新開啟畫面；空名稱則會清除。手持、裝備在 Curios 欄位中或放在 `ender` 中的物品都適用。客戶端需安裝此模組，否則看不到按鈕。`false`：沒有按鈕                                                                                                                                                                                                                                                                                                                                                   |
| `wornModel`       | 布林值       | `false`  | `true`，並設定 `curioSlot` 時：物品裝備在 Curios 欄位中，會以自己的物品模型畫在穿戴者的背上，每位玩家都看得到，包括第三人稱視角中的自己。每位穿戴者只會畫出穿戴的第一件此類物品，穿戴者隱形時則什麼都不畫。客戶端需安裝此模組，否則背上什麼都看不到，其他地方也不會改變。`false`：什麼都不畫                                                                                                                                                                                                                                                                                                                                           |
| `curioSlot`       | 文字         | 空       | 僅限物品：可以配戴它的 Curios 欄位，`back`、`belt`、`body`、`charm`、`head`、`necklace`、`ring`，或其他模組加入的任何欄位。背包通常用 `back`。未安裝 Curios 時會被忽略，而物品的其他一切仍可運作。1.12.2 的鍵 `bauble` 會被當作這個鍵讀取，並採用 Baubles 的名稱：`amulet` 變成 `necklace`，`ring` 給兩個戒指欄位，`belt`、`head`、`body` 與 `charm` 保持原名，而 `trinket` 適用於上述每個欄位。任何其他名稱都會讓物品無法配戴，並留下一行錯誤                                                                                                                                                                                         |

放置的容器方塊可以依變體改變大小。這裡方塊為 3×9，`big` 變體為 6×9，`wide` 變體為 3×12：

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| 鍵        | 類型 | 預設     | 作用                                                              |
| --------- | ---- | -------- | ----------------------------------------------------------------- |
| `rows`    | int  | 方塊的值 | 放置時該變體的列數，1 到 9；超出的值會被截到此範圍並輸出一行錯誤  |
| `columns` | int  | 方塊的值 | 放置時該變體的欄數，1 到 12；超出的值會被截到此範圍並輸出一行錯誤 |

方塊變體只能改變大小；其他鍵會被回報為未知。沒有 `container` 的變體沿用方塊的大小，沒有 `container` 的方塊會忽略它並輸出一行錯誤。大小在容器被放置、開啟、升級或由攜帶的物品放下時讀取，因此攜帶容器的 `placesAs` 必須與方塊的至少一個變體大小相同，而且只有大小相符的變體才會由該物品放置。如果變體比被升級的容器小，則拒絕升級到該變體。

**九列乘十二欄是上限**，這是畫面所能容納的最大值。要求更多的資源包會被削減到這個上限，並留下一行錯誤說明。關於最高的一種有一點要注意：九列的畫面高 276 像素，而 1080 的顯示器在 GUI 縮放 `auto` 下只給 270，所以頂部與底部各會被裁掉三像素；縮放 3 就能完整顯示。

**畫面是繪製出來的，不是附帶的。** 九欄以下、六列以下的容器直接使用原版箱子畫面，所以外觀與該大小的箱子完全相同。更大的則在繪製時由同一張圖片組合而成：上緣、重複到足夠的一列格子，以及帶有玩家自己物品欄的底部，所以資源包可以要求原版畫面沒有涵蓋的大小，而不必附帶自己的圖片。若資源包想要自己的外觀，`guiTexture` 會覆蓋這一切，此時 `guiWidth` 與 `guiHeight` 必須說明它有多大，否則會使用繪製出來的那個，並留下一行錯誤說明。

**方塊會做什麼。** 它的內容會跨存檔與重新載入保留，被破壞時會掉出，會依裝滿程度回應比較器，並保留製作時的列數與欄數，因此之後在資源包中更改它們，不會影響世界中已有的容器。容器物品或容器方塊不能放進容器裡。`chestModel` 也會給它箱子的開啟音效與蓋子動畫；關閉時，方塊如同任何其他方塊從自己的材質繪製，所以板條箱、木桶或櫥櫃都行得通。

**界伏容器每位玩家只有一個儲存空間。** 對已裝有物品的容器把 `ender` 設為 `true`，那些物品會留在原處：物品會把它們藏起來，`ender` 為 `false` 時重新顯示；方塊則在被破壞時掉落它們。儲存空間中的內容不會隨物品移動，因此界伏背包可以丟棄、遺失或交易，而其中的內容不會跟著走。沒有 `enderAutomation` 時，漏斗仍可以取出方塊在 `ender` 設為 `true` 之前所裝的東西，比較器讀取的是這些殘留物，而不是儲存空間。`enderAutomation` 為 `true` 時，方塊會記住放置它的玩家，漏斗或管線移動的一切都會進出該玩家的儲存空間，也就是他的袋子和其他界伏方塊所打開的同一個儲存空間。

**替箱子上色。** 箱子圖樣表就是一般的材質，所以像素圖可以不畫任何像素就重新上色原版的：`extends` 它並給一個 `tint`，然後在 `chestModel` 中指定那張像素圖。

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**容器物品就是小袋**，一種 `container` 類型的物品，帶有同樣的 `container` 區段，內含 `rows` 與 `columns`；以右鍵開啟，換手時會保留內容。沒有 `container` 物件時，它只有一列九格。給它 `curioSlot`，在裝有 Curios 的地方它就會放進那個欄位，並可用按鍵在不脫下的情況下開啟，預設為 `V`，可在控制設定中 Resource Data Pack Loader 之下重新綁定。再按一次，若已開啟一個配戴中的容器，會移到你配戴的下一個並循環，因此同時配戴好幾個都能碰到。這個按鍵只在有 Curios 時才出現，而物品的其他一切，右鍵與它的物品欄，不論有沒有都能運作。小袋的可配戴性會自動寫入該欄位的 Curios 標籤。

**戰利品表在第一次使用時填入**，不是在放置方塊時，這正是它在結構中好用的原因：誰先開啟誰就得到那次抽取的結果，而漏斗或比較器先接觸到它時同樣會抽取。同一張表也可用於印記形狀或村莊地塊上的 `lootTable`，因此資源包可以透過世界生成放置這些容器，並以同樣方式補充物品。

**任何物品都可以配戴。** `curioSlot` 不只是容器的鍵，也是物品的鍵，所以戒指、項鍊或護身符不需要容器。物品會放進該 Curios 欄位，在欄位中的期間，`wornEffects` 與 `wornAttributes` 會作用於配戴者。1.12.2 的鍵 `bauble` 會當作 `curioSlot` 讀取。

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

`wornEffects` 的每一項接受 `potion`、`amplifier`、`ambient` 與 `showParticles`，其中 `showParticles` 在這裡為 `false`。它沒有 `duration`：效果會在物品配戴期間持續維持，摘下後 1 到 2 秒內消失。`wornAttributes` 的每一項接受 `attribute`、`amount` 與 `operation`，其中 `0` 為相加，`1` 為乘以基礎值，`2` 為乘以總值，修改會隨物品摘下而移除。沒有 `uuid`：修改依物品命名，所以同時配戴兩件相同的物品時共用同一個修改，不會疊加。兩者每秒讀取一次，不會隨玩家儲存。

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| 設定           | 類型     | 預設     | 作用                                                                                                                                |
| -------------- | -------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | 物件清單 | 無       | 此物品可以進行的變更，每項由一個 `fromBlock` 與一個 `toBlock` 組成。使用第一個 `fromBlock` 相符的項目                               |
| `fromBlock`    | 文字     | 無       | 物品作用的容器方塊                                                                                                                  |
| `fromItem`     | 文字     | 無       | 此路徑作用的攜帶容器物品，寫成物品 id，例如 `mypack:backpack`。與 `toItem` 併用，取代 `fromBlock` 與 `toBlock`                      |
| `toItem`       | 文字     | 無       | 它變成的容器物品，寫法相同。槽位數至少要與原容器相同                                                                                |
| `toBlock`      | 文字     | 無       | 變成的容器方塊。槽位數不能少於原容器                                                                                                |
| `consume`      | 布林值   | `true`   | `true`：每次升級消耗一個物品。`false`：不消耗物品。創造模式的玩家不會消耗                                                           |
| `unopenedLoot` | 文字     | `refuse` | 如何處理戰利品尚未擲出的容器。`refuse` 會請玩家先開啟它；`carry` 會把等待中的戰利品表一併移過去，於是在較大的容器第一次被開啟時擲出 |

`paths` 中的每一項還可以設定下列內容，它們決定內容如何移動。

| 路徑設定      | 類型     | 預設        | 作用                                                                                                                                                                                                                                                                         |
| ------------- | -------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`    | 文字     | `container` | 路徑移動什麼。`container` 是此載入器兩個容器之間的變更；`slots` 透過物品欄移動物品，因此適用於任何模組的任何儲存方塊；`nbt` 原樣保留方塊實體儲存的資料，適用於儲存方式相同的兩個方塊。`toBlock` 的槽位規則對 `container` 生效，對 `slots` 也生效，除非 `fewerSlots` 為 `fit` |
| `linked`      | 文字     | `refuse`    | 在 `slots` 路徑上，如何處理雙箱或與另一個方塊共用儲存的方塊。`refuse` 會拒絕；`half` 只升級被點擊的那個方塊。`nbt` 路徑一律拒絕                                                                                                                                              |
| `fewerSlots`  | 文字     | `refuse`    | 在 `slots` 路徑上，是否允許槽位比舊方塊所顯示的更少的目標。`refuse` 會拒絕；`fit` 把物品放進現有的槽位，如果放不下仍會拒絕                                                                                                                                                   |
| `strict`      | 布林值   | `true`      | `true`：在 `slots` 路徑上，拒絕無法精確移動的內容：流體（包括方塊僅儲存在資料中的燃料），以及槽位顯示的物品與其儲存的物品不一致的方塊。`false`：移動槽位所顯示的內容                                                                                                         |
| `state`       | 文字     | `carry`     | 在 `slots` 或 `nbt` 路徑上，新方塊的狀態。`carry` 在新方塊擁有對應屬性時保留舊方塊的朝向、軸、旋轉與含水狀態；`named` 使用 `toBlock` 中寫明的狀態，名稱後的方括號即其屬性，如 `mypack:iron_chest[facing=north]`。帶方括號的 `toBlock` 一律照所寫的使用                       |
| `advancement` | 文字     | 空          | 玩家必須已獲得的進度，才能使用此路徑。沒有該進度時，動作列會提示，且保留物品                                                                                                                                                                                                 |
| `gate`        | 閘門名稱 | 空          | 玩家使用此路徑時必須開啟的[閘門](06-the-world-1.md#閘門)。閘門關閉時會拒絕，並保留該物品                                                                                                                                                                                     |

**保留的內容。** 每個物品都留在原來的槽位編號中，朝向、自訂名稱與鎖也一併保留。欄數更多的目標會以不同的排列顯示同樣的物品，因為槽位是由左到右、由上到下計數。對已有內容的容器，目標上設定的戰利品表會被忽略。路徑只依方塊 ID 比對，不看元資料。目標方塊採用預設狀態，並複製朝向。

**如何手持。** 將物品拿在主手，對容器按右鍵。副手中的物品只有在潛行且主手為空時才有效。在冒險模式下會開啟容器畫面，套件保留，不會互換。

**何時拒絕。** 物品會保留，並由動作列說明原因：容器不對、目標更小、有別人正開著它、戰利品尚未擲出，或是玩家無權更動的位置。原版箱子與其他模組的儲存照常開啟。

**其他儲存。** `slots` 路徑透過物品欄取出物品，再放入新方塊，所以舊方塊可以是原版箱子、木桶或其他模組的儲存，新方塊也一樣。`nbt` 路徑把儲存的資料原樣帶過去。這只在儲存方式相同的兩個方塊之間才安全，因此升級會先試一下新方塊，如果它留不住所給的內容就會拒絕。在某條路徑上不起作用的鍵會寫進日誌：`container` 路徑上的 `linked`、`fewerSlots`、`strict` 與 `state`，`nbt` 路徑上的 `linked` 與 `fewerSlots`。

**玩家會看到什麼。** 拒絕會顯示在動作列，物品會保留：「有人正在使用該容器」「兩個方塊共用此儲存空間」（用於沒有 `linked: half` 的雙箱）與「裡面有無法移動的物品」。最後一條用於嚴格路徑遇到流體、方塊裡的內容無法全部取出或放回，以及目標裝不下原有內容的情況。戰利品尚未擲出的容器在任何路徑上都會被拒絕，除非 `unopenedLoot` 為 `carry`。帶走等待中的戰利品表，要求目標同樣儲存戰利品表，並且在 `slots` 路徑上，該方塊裡還不能有物品。

**日誌會說什麼。** 載入物品時，日誌會指出永遠無法生效的路徑：不是容器的 `fromBlock` 或 `toBlock`（在 `container` 路徑上）、變成自身的方塊、槽位更少的 `toBlock`（在此載入器自己的容器之間）、不儲存任何內容的方塊、由兩個方塊組成因而永遠無法生效的方塊，以及未知的方塊（該條目會被略過）。沒有 `fromBlock` 或沒有 `toBlock` 的路徑會被略過。

## Curios 欄位類型

*物品*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

這裡的檔案會新增一種 Curios 欄位類型，或改寫 Curios 已有的類型，物品在 `curioSlot` 中寫它的名稱。檔名就是欄位的 id，所以 `gem.json` 就是 `gem` 欄位。玩家看到的名稱來自 lang 鍵 `curios.identifier.gem`，空欄位圖示是 `assets/<namespace>/textures/slot/<name>.png` 的紋理。1.12.2 版本沒有這個資料夾，因為 Baubles 的欄位是固定的。

| 鍵             | 必填 | 值                                                 | 預設               | 作用                                                      |
| -------------- | ---- | -------------------------------------------------- | ------------------ | --------------------------------------------------------- |
| `size`         | 否   | 整數                                               | `1`                | 欄位有幾格                                                |
| `order`        | 否   | 整數                                               | Curios 預設值      | 欄位在 Curios 畫面中的位置，數值小的在前                  |
| `icon`         | 否   | `namespace:name`                                   | 無                 | 空格圖示，取自該命名空間的 `textures/slot/<name>.png`     |
| `cosmetic`     | 否   | 布林值                                             | `false`            | `true`：為欄位的每一格新增一個外觀格。`false`：不新增     |
| `dropRule`     | 否   | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | Curios 預設值      | 配戴者死亡時其中的物品如何處理                            |
| `renderToggle` | 否   | 布林值                                             | Curios 預設值      | `true`：欄位帶有隱藏所配戴物品的按鈕。`false`：沒有該按鈕 |
| `entities`     | 否   | 實體 id 清單                                       | `minecraft:player` | 哪些實體會獲得該欄位                                      |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

以及它的方塊狀態 `assets/mypack/blockstates/village_bell.json`，以 `attachment` 與 `facing` 為鍵：

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| 設定            | 類型     | 預設                               | 作用                                                                                                          |
| --------------- | -------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `swing`         | 布林值   | `true`                             | `true`：從專屬的模型檔案繪製擺動的部分，並在鐘響時讓它擺動。`false`：由方塊狀態的模型繪製整個鐘，沒有任何動畫 |
| `sound`         | 音效名稱 | `minecraft:block.note_block.bell`  | 鐘響時播放。空值則無聲地響                                                                                    |
| `resonateSound` | 音效名稱 | `minecraft:block.note_block.chime` | 突襲者在附近、鐘產生共鳴時播放。空值則無聲地共鳴                                                              |

**它的懸掛方式與遊戲自己的鐘相同。** 放在方塊頂部時站在地面上，朝向你面對的方向；放在方塊下方時掛在天花板；靠著牆時掛在那面牆上，而當另一側也是實心時，則掛在兩面牆之間。承載它的東西消失時它會掉落，而兩面牆之間的鐘在其中一面消失時，會變成單牆鐘。四種的碰撞箱都沿用原版，所以不讀取 `bounds`。

**什麼會敲響它。** 對鐘身的側面使用，位置在橫樑以下：地面鐘是橫樑橫跨的兩個面，牆上的鐘是緊鄰牆的兩個面，天花板鐘則是任何一側。頂部、底部以及鐘身以上的任何位置都沒有作用。紅石訊號在接通時敲響一次，箭、雪球或任何其他拋射物擊中手能碰到的一側時也會敲響。鐘身會朝遠離被擊中那一側的方向擺動兩秒半；紅石則讓它沿鐘所面對的方向擺動。

**鐘響會發生什麼。** 32 格內的村民會聽到，並跑回家躲十五秒，就像遊戲自己的鐘讓他們做的一樣。當 32 格內有突襲者時，鐘會在鐘響後四分之一秒產生共鳴，兩秒後 48 格內的每個突襲者會發光三秒，並在鐘旁各自站立的那一側出現彩色粒子。突襲者指的是[突襲](08-game-modes.md#突襲)派出的任何生物，以及遊戲自己的災厄村民和女巫。這種類型的鐘對每場突襲來說都是村莊的鐘：每一波到來時它都會響，不必在突襲的 `bell` 中指名。

**模型。** 鐘以 `attachment` 與 `facing` 為鍵，共十六種狀態，`powered` 不在鍵中。`swing` 為 `true` 時，這些模型只繪製框架，擺動的部分是獨立的模型檔案 `<namespace>:block/<name>_body`：本模組以該路徑載入它，由渲染器繪製，所以名稱不由你選，也永遠不會出現在方塊狀態中。它在鐘身所在的方塊空間中建模，並繞著向內半格、向上四分之三格的點傾斜，與原版相同。`swing` 設為 `false` 時沒有鐘身模型，十六個框架模型就繪製完整的鐘。為手持而寫的物品模型會把框架與鐘身一起繪製，所以鐘在手中顯示完整；若要以其他方式繪製，請附上 `models/item/<name>.json`。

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
    "deny": ["minecraft:the_nether"],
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
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| 設定               | 類型         | 預設                              | 作用                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------ | ------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | 音效名稱     | `minecraft:block.beacon.activate` | 玩家把它加入清單時，在傳送通道處播放。留空則不播放                                                                                                                                                                                                                                                                                                                                                                             |
| `travelSound`      | 音效名稱     | `minecraft:block.portal.travel`   | 玩家傳送時，在兩端播放。留空則不播放                                                                                                                                                                                                                                                                                                                                                                                           |
| `names`            | 文字清單     | 空                                | 已放置傳送通道的名稱。每個傳送通道依自己的位置從清單中取一個名稱，每次都相同，除非它以別的方式命名。清單只有一項時，所有傳送通道同名                                                                                                                                                                                                                                                                                           |
| `allow`            | 維度 ID 清單 | 空                                | 此傳送通道僅在這些維度中生效，並只列出這些維度的傳送通道。留空表示允許所有維度                                                                                                                                                                                                                                                                                                                                                 |
| `deny`             | 維度 ID 清單 | 空                                | 此傳送通道在這些維度中不生效，也不列出這些維度的傳送通道。優先於 `allow`                                                                                                                                                                                                                                                                                                                                                       |
| `crossDimension`   | 真或假       | `true`                            | `true`：選單列出每個維度的傳送通道。`false`：選單只列出同一維度的傳送通道                                                                                                                                                                                                                                                                                                                                                      |
| `gate`             | 閘門名稱     | 空                                | 玩家啟動此傳送通道、開啟它的選單並前往它，需要先開啟的[閘門](06-the-world-1.md#閘門)。閘門未開啟時，站點顯示為已鎖定。為同一網路的所有傳送通道指定同一個閘門，就能把整個網路一起鎖上。留空表示不需要                                                                                                                                                                                                                           |
| `network`          | 文字         | 空                                | 此傳送通道所屬的群組。傳送通道只列出並只能前往自己網路中的傳送通道，其餘的選單不會列出。留空表示共用的預設網路                                                                                                                                                                                                                                                                                                                 |
| `global`           | 真、假或文字 | `false`                           | 設為 `true` 時，每位玩家不必啟動就能在選單中看到此傳送通道。設為 `"toggle"` 時，它保留自己的 `scope`，放置者或管理員可以在選單中把它切換為全域，再切換回來，參見切換範圍。否則玩家只能看到自己啟動過的                                                                                                                                                                                                                         |
| `scope`            | 文字         | `player`                          | 決定誰共享站點：`player` 每位玩家各有一份清單，`team` 讓隊伍全員共享任一成員啟動的站點（隊伍指資料包 `<namespace>/teams` 資料夾中的一方；玩家可透過列在該方的 `players` 中、使用 `/rdplserver team join <名稱>`（該方將 `joinable` 設為 false 時除外）、單獨使用 `/rdplserver team join` 加入 `balance` 中人數最少的一方，或經 `picks` 抽取加入，見 [隊伍](08-game-modes.md#誰會加入)），`global` 同上。沒有隊伍時使用個人清單 |
| `tall`             | 真或假       | `false`                           | `true`：像門一樣高兩格。`false`：只有一格高。見[高度與朝向](#高度與朝向)                                                                                                                                                                                                                                                                                                                                                       |
| `facing`           | 真或假       | `false`                           | `true`：朝向放置它的玩家，抵達的旅行者出現在它朝向的那一側。`false`：不朝向放置它的玩家，抵達的旅行者不會出現在它朝向的那一側。見[高度與朝向](#高度與朝向)                                                                                                                                                                                                                                                                     |
| `activateParticle` | 粒子名稱     | 空                                | 玩家把它加入清單時，在傳送通道處顯示的粒子，例如 `minecraft:portal`。留空則不顯示                                                                                                                                                                                                                                                                                                                                              |
| `travelParticle`   | 粒子名稱     | 空                                | 在玩家出發處與抵達處顯示的粒子。留空則不顯示                                                                                                                                                                                                                                                                                                                                                                                   |
| `carry`            | 物件         | 無                                | 隨玩家一同前往的東西。見[隨行](#隨行)                                                                                                                                                                                                                                                                                                                                                                                          |
| `cost`             | 物件         | 免費                              | 一次傳送的費用，見下方表格                                                                                                                                                                                                                                                                                                                                                                                                     |
| `menu`             | 物件         | 見[選單](#選單)                   | 傳送選單的初始排序方式和按鈕圖示，見下方的選單表格                                                                                                                                                                                                                                                                                                                                                                             |

### 費用

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| 鍵          | 類型     | 預設    | 作用                                                                              |
| ----------- | -------- | ------- | --------------------------------------------------------------------------------- |
| `amount`    | 整數     | `0`     | 每次傳送的固定費用                                                                |
| `perBlocks` | 整數     | `0`     | 距離每滿（含不足）`perBlocks` 格就加 1。`0` 表示不加。跨維度傳送的距離以 `0` 計算 |
| `dimension` | 整數     | `0`     | 傳送跨越維度時加上                                                                |
| `max`       | 整數     | `0`     | 該部分的最高費用。`0` 表示不設上限                                                |
| `points`    | 真或假   | `false` | 僅用於 `xp`。`true`：以經驗點數計價。`false`：以等級計價                          |
| `id`        | 物品名稱 | 空      | 僅用於 `item`。用來支付的物品的註冊名稱                                           |

**冷卻。** 冷卻從玩家抵達時開始。它以允許下一次傳送的遊戲時刻儲存在玩家身上，因此重新啟動後依然有效，每個站點的提示框會顯示剩餘秒數。`/rdplserver portway cooldown` 可以設定或清除它。

### 使用傳送通道

**使用。** 對傳送通道按右鍵，會把這個站點（維度與位置）加入該玩家自己的清單。清單儲存在玩家身上。已經記錄過的站點會有提示。接著開啟傳送選單。尚未開啟該傳送通道 `gate` 的玩家，或身處傳送通道所排除維度中的玩家，會收到提示，選單不會開啟。

**切換範圍。** 對於 `"global": "toggle"` 的傳送通道，選單底部的範圍按鈕會讓這一個傳送通道在自己的 `scope`（`player` 或 `team`）與全域之間切換。只有放置它的玩家和管理員能看到這個按鈕；沒有玩家放置的傳送通道（例如世界生成、結構範本或 `/setblock` 生成的）只對管理員生效。伺服器會檢查每一次點擊。切換免費，沒有冷卻。清單保留已經學到的內容，既不複製也不清空，切回時會把該傳送通道從全域清單中移除。`allow`、`deny` 和 `crossDimension` 限制、`network`、閘門和費用照舊適用於該站點。這個選擇儲存在傳送通道的方塊實體中，不隨掉落的物品帶走。在傳送通道物品上，以及 `scope` 已經是 `global` 的傳送通道上，`"toggle"` 會被忽略並給出警告。

### 站點名稱

**名稱。** 傳送通道會顯示它擁有的第一項：自己的名稱、`names` 中的名稱，或者它的維度與位置。它在放置前物品曾在鐵砧上改名，或者結構範本或 `/setblock` 給它的方塊實體寫入了字串 `Name` 時，才有自己的名稱。取自 `names` 的名稱從不儲存，所以修改清單會讓已放置的傳送通道改名。沒有改名介面。

**佔位符與同名站點。** `names` 中的名稱可以包含 `{biome}`，它會變成傳送通道所在生態域的名稱，例如 `Dark Forest`。玩家選單中兩個站點同名時，每個名稱後面會附上各自的位置，例如 `北門 (12, 64, -30)`，維度不同時還會附上維度。

### 選單

**選單。** 列出該玩家的站點：自己的、全域的和團隊的站點合併為一個列表，依玩家用排序按鈕選定的順序排列：依距離（目前維度在前，由近到遠，然後其他維度依 ID）、依名稱從 A 到 Z（沒有名稱的站點排在最後，依位置）或依最新發現（在此版本之前發現的站點排在最後）。被 `allow`、`deny` 或 `crossDimension` 排除的站點不會出現，屬於其他 `network` 的站點也不會出現。其 `gate` 或其維度被玩家尚未開啟的[閘門](06-the-world-1.md#閘門)封住的站點，會顯示為標有已鎖定的屏障，選擇它會給出拒絕提示。每個站點的提示框會列出這次傳送對該玩家的費用和剩餘的冷卻秒數。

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
| `crossDimension` | 真或假 | `true`  | `true`：上面各項所帶的東西也會進入另一個維度。`false`：跨維度時不帶任何東西              |

每次傳送都會讓玩家下坐騎，騎在玩家身上的其他東西則會留下。

### 高度與朝向

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` 會讓傳送通道像門一樣高兩格。放置時上方需要有空間，上下兩半會一起放下，破壞任意一半都會同時移除兩半，並只掉落一個傳送通道。站點是下半部分，使用上半部分與使用下半部分相同。`facing` 會讓它朝向放置它的玩家，隨結構範本旋轉與鏡像，抵達的旅行者出現在它朝向的那一側，並面朝同一個方向。

方塊狀態依 `facing`（`north`、`east`、`south`、`west`，有朝向時）與 `half`（`lower`、`upper`，高的傳送通道時）取值，依此順序以逗號分隔，例如 `facing=north,half=lower`。資源包沒有提供方塊狀態時，RDPL 會代為產生。結構範本會像門一樣儲存高傳送通道的兩半。如果資源包為高傳送通道自帶方塊狀態，就還要為物品提供 `models/item/<name>.json`，因為 RDPL 不會從資源包的方塊狀態推導物品模型。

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

| 鍵        | 類型   | 預設    | 作用                                                                          |
| --------- | ------ | ------- | ----------------------------------------------------------------------------- |
| `consume` | 真或假 | `false` | `true`：玩家抵達後消耗一個該物品。創造模式不會消耗。`false`：物品保留         |
| `bind`    | 真或假 | `false` | `true`：物品綁定到某一個傳送通道，而不是開啟選單。`false`：使用物品會開啟選單 |

`portway` 物件也接受傳送通道方塊中適用於一次傳送的鍵：`network`、`crossDimension`、`allow`、`deny`、`gate`、`cost`、`menu`、`carry`、`travelSound` 和 `travelParticle`。沒有 `bind` 時，使用該物品會開啟列出其網路所有站點的選單。由於玩家不在任何傳送通道旁，不會有「此處」的標記，距離從玩家算起。物品離開那隻手時選單會關閉。有 `bind` 時，潛行使用該物品點擊其網路中玩家已知的傳送通道，或點擊玩家已開啟其 `gate` 的全域傳送通道，就會綁定，提示框會顯示它的名稱。之後在空中使用該物品，會經過選單所做的全部檢查，然後前往已綁定的傳送通道。未綁定的物品會提示這一點。如果已綁定的傳送通道不存在了，綁定會被清除，該站點也會被遺忘。

## 模型、方塊狀態與材質

*方塊與物品*

定義方塊或物品只會登錄它。它*看起來*如何，則是一組資產檔案，放在遊戲所用的相同資料夾與格式中，位於你自己的命名空間下，而在此版本中，其中大部分會替你寫好。

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**附上材質，其餘的自動產生。** 對於資源包沒有附帶方塊狀態的每個方塊，本模組會寫出該類型所需的方塊狀態與模型，指向 `textures/block/<name>.png`，其中 `<name>` 是變體的鍵；對於沒有 `models/item/<name>.json` 的每個物品，則寫出指向 `textures/item/<name>.png` 的物品模型。既沒有材質也沒有自己模型的方塊，會借用 `modelBlock` 的外觀，預設為石頭，所以不會有東西畫成紫黑方塊。附上你自己的 `blockstates/<name>.json`，本模組就不會為該方塊產生任何東西，改用你的；`models/item/<name>.json` 亦同。

| 類型                                                          | 它尋找的材質檔案                                                                | 產生自                                                                                                                                                                                                         |
| ------------------------------------------------------------- | ------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`、`ore`、`falling`、`portway`                          | `<name>`，有附帶時，頂面與底面用 `<name>_top` 與 `<name>_bottom`                | `cube_all`，有頂部或底部材質時為 `cube_bottom_top`                                                                                                                                                             |
| `flower`、`sapling`、`cane`、`leaves`、沒有箱子的 `container` | `<name>`                                                                        | `cube_all`、`cross` 或 `leaves`                                                                                                                                                                                |
| `log`, `pillar`                                               | `<name>` 用於側面，`<name>_top` 用於兩端                                        | `cube_column`                                                                                                                                                                                                  |
| `carpet`                                                      | `<name>`                                                                        | 遊戲原版的 `carpet`，材質使用 `wool`，絕不是完整方塊                                                                                                                                                           |
| `slab`                                                        | `<name>`                                                                        | `slab`、`slab_top` 與 `cube_all` 的雙層                                                                                                                                                                        |
| `stairs`                                                      | `<name>`                                                                        | `stairs`、`inner_stairs`、`outer_stairs`，四十種狀態全部寫出                                                                                                                                                   |
| `fence`                                                       | `<name>`                                                                        | 以 multipart 形式的 `fence_post` 與 `fence_side`，以及供手持的 `fence_inventory`                                                                                                                               |
| `wall`                                                        | `<name>`                                                                        | 以 multipart 形式的牆柱與牆側範本，以及供手持的 `wall_inventory`                                                                                                                                               |
| `pane`                                                        | `<name>` 用於玻璃片，`<name>_top` 用於邊緣                                      | 以 multipart 形式的五個玻璃片範本                                                                                                                                                                              |
| `door`                                                        | `<name>_top` 與 `<name>_bottom`，或用 `<name>` 兼用                             | 八個門模型及其三十二種狀態                                                                                                                                                                                     |
| `trapdoor`                                                    | `<name>`                                                                        | 三個可朝向的地板門模型                                                                                                                                                                                         |
| `fence_gate`                                                  | `<name>`                                                                        | 四個柵欄門模型，關閉與開啟，在牆中與不在牆中                                                                                                                                                                   |
| `ladder`、`vine`、`torch`                                     | `<name>`                                                                        | 各自對應的遊戲自有範本                                                                                                                                                                                         |
| `bell`                                                        | `<name>`                                                                        | 遊戲自己的鐘框架，分別為 `<name>_floor`、`<name>_ceiling`、`<name>_wall` 與 `<name>_between_walls`，本模組的 `pack_bell_body` 作為 `<name>_body`，以及涵蓋這些的十六種 `attachment` 與 `facing` 狀態的方塊狀態 |
| `crop`                                                        | `<name>_stage0` 到 `<name>_stage<maxAge>`，或用 `<name>` 兼用                   | 每個階段一個 `crop` 模型，`age=0` 到 `7` 對應到它們                                                                                                                                                            |
| 帶 `tall` 的 `crop`                                           | 每個部件為 `<name>_part<n>_stage0` 到 `<name>_part<n>_stage7`，或基礎方塊的材質 | 每個部件方塊上每個年齡一個 `crop` 模型，`age=0` 到 `7` 對應到它們                                                                                                                                              |
| 帶 `tall` 的 `flower`                                         | `<name>_part<n>`，或基礎方塊的材質                                              | 每個部件方塊上一個 `cross` 模型                                                                                                                                                                                |
| `portal`                                                      | `<name>`，或地獄傳送門的                                                        | `fullCube` 方塊用 `cube_all`，就像 1.12.2 的傳送門方塊；不是 fullCube 的，例如維度的框架傳送門，則為三個傳送門板，每個軸一個                                                                                   |
| `banner`                                                      | 它自己的圖樣表，見[旗幟](#旗幟)                                                 | 遊戲的旗幟模型                                                                                                                                                                                                 |
| 帶 `chestModel` 的 `container`                                | `chestModel` 中指定的箱子圖樣表                                                 | 本模組的 `pack_chest` 模型                                                                                                                                                                                     |

每個材質都從 `textures/block/` 下尋找，名稱就是變體的鍵，所以登錄為 `ruby_ore` 的方塊需要 `textures/block/ruby_ore.png`，其他什麼都不必寫。物品以平面方式繪製的方塊，也就是門、梯子、火把、樹苗、花、甘蔗、藤蔓或玻璃片，手持時若存在 `textures/item/<name>.png` 就採用它，不存在時則用它的方塊材質。

**物品**採用 `textures/item/<name>.png` 與產生的 `item/generated` 模型，工具則用 `item/handheld`。附上 `models/item/<name>.json` 即可用其他方式繪製。

**流體**完全不需要模型；模型會由 `still` 與 `flow` 材質產生。

**有多個變體的方塊就是多個方塊。** `variants` 下的每個鍵各自登錄，因此各有自己的方塊狀態、模型與材質，以該鍵命名。沒有帶 `blocks` 屬性的共用方塊狀態，方塊狀態中也不需要說明它是哪個變體：`blockstates/ruby_ore.json` 是紅寶石礦的，`blockstates/deep_ruby_ore.json` 則是深層的。

### 編寫你自己的內容

*模型、方塊狀態與材質*

所有產生出來的東西都可以取代。資源包附帶的方塊狀態會原樣使用，採用遊戲自己的格式：以方塊屬性為鍵的原版 `variants`，或 `multipart`。各類型的屬性都是遊戲自己的：原木的 `axis`，半磚的 `type`，樓梯的 `facing`、`half` 與 `shape`，門的 `facing`、`half`、`hinge` 與 `open`，地板門的 `facing`、`half` 與 `open`，柵欄門的 `facing`、`in_wall` 與 `open`，作物與甘蔗的 `age`，樹苗的 `stage`，柵欄或玻璃片的 `north`、`east`、`south`、`west`，牆與藤蔓則再加上 `up`，站立旗幟的 `rotation` 與牆上旗幟的 `facing`，傳送門的 `axis`，portway 設定了 `facing` 的用 `facing`，設定了 `tall` 的用 `half`，鐘的 `attachment` 與 `facing`（其 `powered` 不放進鍵中）。`basic`、`ore`、`falling`、`leaves`、`flower` 或 `container` 方塊，或兩者都不設定的 portway，只有一種狀態，鍵為 `""`。

讓模型指向接受材質的父模型，而不是已完成的原版模型：`cube_all` 接受 `all`；`cube_column` 接受 `end` 與 `side`；`cross` 接受 `cross`；樓梯的父模型接受 `bottom`、`top` 與 `side`；`fence_post` 與 `fence_side` 接受 `texture`；`template_wall_post` 與 `template_wall_side` 接受 `wall`；玻璃片範本接受 `pane` 與 `edge`；門的父模型接受 `top` 與 `bottom`；`template_orientable_trapdoor_*` 與 `template_fence_gate*` 接受 `texture`；`template_torch` 接受 `torch`；`crop` 接受 `crop`；`vine` 與 `ladder` 則接受與自己同名的。指定了已完成的原版模型（如 `oak_door_bottom_left`）的模型，不論方塊狀態怎麼寫，都會連同原版的材質一起繼承。

### 旗幟

*模型、方塊狀態與材質*

旗幟是唯一一種方塊的形狀與模型部件的形狀各走各路的類型，所以值得完整說明。

**它會登錄兩個方塊。** 一個定義會給你以自己名稱命名的站立旗幟，以及另一個名為 `<name>_wall` 的方塊，用於懸掛的旗幟。兩者都需要方塊狀態；只有站立的那個有物品，由該物品決定放置哪一個：點擊方塊頂部時放站立的，點擊側面時放牆上的。你永遠不會直接放置牆上的方塊，它也不需要自己的物品。

**站立的旗幟以十六分之一轉動。** 它的屬性是 `rotation`，範圍 `0` 到 `15`，因為旗幟是以十六分之一而非四分之一轉動。方塊狀態自己的 `y` 只接受 0、90、180 與 270，所以每個旋轉都指向各自的小模型，該模型以你的旗幟模型為父模型，並用 `transform` 轉動它：

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

……一路到 `15`，每個都再多轉 `-22.5` 度。符號與遊戲自己的旗幟一致，它們是依旋轉值的負數轉動。請把模型建成朝南，因為玩家面朝南放置的旗幟最後指向那裡。牆上的方塊是一般的方塊狀態，有 0、90、180 與 270 的常規四個 `facing` 項目，因為它沒有任何分數角度。轉換資源包時，1.12.2 資源包的 Forge 方塊狀態會被轉成完全一樣的樣子。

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

**沒有方塊狀態時，它由圖樣表繪製。** 資源包沒有為其附帶方塊狀態的旗幟，會得到產生的方塊狀態，遊戲的旗幟渲染器會以原版旗幟的形狀，從 `textures/entity/banner/<name>.png` 的圖樣表繪製它，配置方式與原版旗幟相同。這是此版本新增的功能；站立與牆上的方塊各自依自己的方塊狀態決定。

**它上面沒有顏色或圖案。** 資源包旗幟不像原版旗幟那樣帶有圖層清單。圖案就是材質，就像門的外觀就是它的材質，一個定義就是一面旗幟。染色與疊加圖案不是資源包能碰到的。

**它採用你給的 `material`。** 石頭旗幟就像它自稱的石頭一樣，用鎬子挖。

### 以像素圖編寫的材質

*模型、方塊狀態與材質*

材質可以是 JSON 檔案而非 PNG。把它放在 PNG 會放的地方，並在整個名稱後加上 `.json`，所以 `textures/block/panel.png.json` 會回應對 `textures/block/panel.png` 的每個請求。其他一切都不變：模型照舊指向 `mypack:block/panel`，圖集、mipmap 與動畫 `.mcmeta` 全都能用，因為遊戲收到的仍是 PNG。範例資源包連一個 PNG 都沒有附帶；其中的每個材質都是像素圖。壓縮層是 RDPL 在記憶體中根據基底材質產生的像素圖，資源包中位於該層材質路徑的 PNG 會取代產生的圖。

```json
{
  "extends": "mypack:textures/block/panel_template",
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

**不需要宣告名稱。** 檔案自己的路徑就是它的名稱，與 PNG 完全相同，所以位於 `assets/mypack/textures/block/panel.png.json` 的像素圖，在模型中就是 `mypack:block/panel`，位於 `assets/mypack/textures/item/gem.png.json` 的像素圖，在物品模型中就是 `mypack:item/gem`。沒有任何東西特別指向像素圖；方塊或物品照舊指定它的材質，永遠不知道拿到的是兩者中的哪一個。這也表示方塊與物品資料夾保持分開，如同 PNG：`textures/block/gem.png.json` 與 `textures/item/gem.png.json` 是兩個不同的材質，並作為兩個不同的檔案快取。

**大小隨你決定**，每邊最大 4096，兩邊不必相同。`16x16` 是一般的方塊面，`16x32` 則是門的一半或動畫會用到的那種高長條。大小是經過檢查而不是猜的：每列像素給一行、每個像素給一個字元，否則該像素圖會被拒絕，日誌會指出是哪一列以及發現了什麼。調色盤中沒有顏色的字元會保持透明，所以 `.` 或空格就是一個洞。

**範本才是重點。** `extends` 指定另一個像素圖，寫成 `namespace:path`，或同一資源包內的單純路徑，延伸它的檔案會繼承其 `size`、`rows` 與 `palette`。它自己寫出的內容優先，而且不必全部寫出，所以一個完整的變體可以只是幾種顏色：

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

這就是一張完整的第二種材質：同樣的形狀，換成紫珀色，而且如果範本中的形狀日後被重畫，所有變體都會跟著更新。變體也可以改為給出自己的 `rows` 並保留範本的調色盤，這是反過來的做法，即相同的顏色配上不同的圖案。繼承最多八層，迴圈會被偵測並回報，而指定了無人提供的範本的像素圖會被回報，而不是畫成空白。

**兩張材質中哪一張是範本**，取決於哪一張包含更多區別，而不是哪一張先畫。變體為每個字元給一種顏色，所以範本中稱為同一字元的每個像素，在變體中都是同一種顏色。因此畫在石頭上的礦石無法繼承石頭的 `rows`：石頭把斑點位置都稱為一般石頭，而變體無論怎麼寫都無法把一個字元拆成兩個。反過來就行得通。讓礦石當範本，石頭色調與礦石色調就各自有自己的字元，第二種礦石只要四種顏色：

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

真的想要不同圖案的變體，會像上面那樣給出自己的 `rows`，然後只繼承調色盤。當顏色才是重點、形狀無關緊要時，這樣做值得；當形狀才是重點時，就把形狀放進範本，讓變體去指定顏色。

**範本完全不必是材質。** 像素圖只有在其路徑以 `.png` 結尾時才會提供給遊戲，所以位於 `textures/block/ore_template.json` 的範本，遊戲看不到，純粹用來被延伸；而位於 `textures/block/ore_template.png.json` 的則也會回應對 `ore_template.png` 的請求。把共用的形狀命名為不帶 `.png` 的名稱，就不會有東西意外地請求到它。

**範本也可以是真正的圖片而不是像素圖。** 把 `extends` 指向任何資源包或遊戲本身提供的 PNG，調色盤的意義就變了：鍵變成該圖片中已有的顏色，值則是要換上的顏色。不做任何描繪，也不寫 `rows`，所以資源包可以就地替原版或模組的材質重新上色：

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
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
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` 可以省略，此時它是黑色，上色就變成一般的相乘，與繪製時的 `tintindex` 形式相同。差別在於這種上色是一次畫進 PNG 並快取的，所以每幀零成本，而且能作用在沒有任何東西上色的材質上，但它也無法像 `grass` 或 `foliage` 那樣隨生態域變化。

範本仍是一張一般的像素圖：打開來看，它畫出來就是它本來的灰色。兩種顏色都接受 `#RRGGBB`、`#AARRGGBB` 或開頭為 `0x` 的形式，兩者都不是的值會讓該像素圖不被繪製，而不是畫成錯誤的顏色。上色與其他內容一樣會被繼承，沿繼承鏈往下第一個出現的生效，所以變體自己的上色優先於它所延伸的那個。它也適用於圖片範本，此時在調色盤的顏色替換之後執行。

**上色是兩種顏色之間的色階**，所以只適合色調落在同一條色階上的材質。有兩個不相關區域的形狀，例如礦石的石頭與斑點，就不屬於此類，需要把調色盤完整寫出來。

**知道範本的字元代表什麼**是延伸範本時最麻煩的部分，這就是上面 `notes` 區段的用途：字元對應到一行簡短說明，與調色盤一樣被繼承，且永遠不繪製。替範本的字元加上標籤，延伸它的人就知道該覆寫哪些。

`/rdpl pixelmap <namespace:path>` 會回報一個像素圖實際的結果，這是不必打開鏈上每個檔案就能寫出變體的可靠方法：

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  礦石本體，每個礦塊的大部分
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  礦石陰影，最暗的色調
  a  #747474  86 pixel(s)  set by gem_ore.png.json   石頭，最常見的色調
```

每個字元都會與它的顏色、涵蓋多少像素、鏈上哪個檔案設定了它，以及該檔案說它的用途一起列出。路徑可以用簡短寫法 `mypack:block/panel`，也可以寫完整。顯示 0 像素的字元，是調色盤有指名、但列從未使用的字元，通常表示某一列有錯字。

**繪製好的圖片會存在磁碟上**，位於 `rdploader/pixelmap-cache`，每個命名空間一個資料夾，檔名為材質名稱後面加上其來源的雜湊值。雜湊涵蓋整條鏈，包括像素圖本身與它上面的每個範本，所以編輯範本會改變每個繼承它的變體的戳記，它們都會被重畫。像素圖重畫時，舊的檔案會被清掉。

每次掃描資源包時也會巡視該資料夾，凡是沒有任何資源包再提供其像素圖的圖片都會被刪除，連同留下的空資料夾。重新命名材質、移除資源包、刪除像素圖，其快取的圖片也會跟著消失，而不是永遠留在那裡。刪除整個資料夾只會多花重畫它們的時間，而且掃描資源包時會略過它，所以它絕不會被誤認為資源包。

PNG 永遠優先。如果 `panel.png` 與 `panel.png.json` 同時存在，就會提供 PNG，像素圖不會被繪製，所以日後可以用手繪的材質取代產生的材質，而不必更動任何指向它的東西。

**沒有人需要手寫這些檔案。** 儲存庫在 `pixelmap/` 中附帶整個往返流程的腳本：`png_to_pixelmap.py` 把一個 PNG 轉成像素圖，`convert_pack.py` 對資源包中的每個材質這麼做，`verify_pack.py` 則繪製轉換後資源包的像素圖並與它們來源的 PNG 比較，這樣在把原圖收起來之前，轉換結果就可以信任。

### 值得留意的陷阱

*模型、方塊狀態與材質*

**指定了已完成原版模型的模型，也會繼承原版的材質。** `torch`、`ladder`、`oak_door_bottom_left` 與 `wheat_stage0` 全都帶有自己的材質，所以指向其中一個的模型，不論你在旁邊放什麼，都會得到原版的外觀。`cube_all`、`cross` 與 `crop` 這類父模型，其材質取自指定它們的模型，行為正常，門、地板門與柵欄門範本也一樣。

**名稱來自語言檔案。** 方塊或物品在 `lang/en_us.json` 給它名稱之前，會顯示原始鍵，而這些鍵是遊戲自己的：方塊以及放置它的物品用 `block.mypack.ruby_ore`，物品用 `item.mypack.ruby`，創造模式分頁用 `itemGroup.mypack.tab`，流體用 `fluid_type.mypack.molten_ruby` 與 `fluid.mypack.molten_ruby`，藥水效果用 `effect.mypack.ruby_sight`，實體變體用 `entity.mypack.angry_cow`，生態域用 `biome.mypack.ruby_forest`。每個只有一個名稱；在此版本中，沒有任何東西需要把鍵寫兩次。

## 讓原版正確對待你的方塊

*方塊與物品*

原版在十幾個地方是以身分檢查自己的方塊，所以明明該能運作的資源包方塊常常不行。兩個鍵可以解決。

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** 列出你的方塊支援的植物類型，這樣樹苗、作物與花就能種在上面：`plains`、`desert`、`beach`、`cave`、`water`、`nether` 與 `crop`。**1.21.1** 完全沒有植物類型；在那裡，`behavesAs` 中的 `bush` 做的是 `plains` 原本做的事，其餘由植物自己的土壤清單決定，這個鍵會被讀取後忽略。

**`behavesAs`** 讓原版把你的方塊當成它自己的某種方塊：

| 值        | 作用                                                                                |
| --------- | ----------------------------------------------------------------------------------- |
| `till`    | 鋤頭會把它變成耕地，或變成設定中 `hoeTillsInto` 所指定的東西                        |
| `path`    | 鏟子會把它變成土徑，或變成 `shovelPathBecomes` 所指定的東西                         |
| `bush`    | 花、草與樹苗可以種在上面並留在上面，就像泥土一樣。等同於 `plantTypes` 中的 `plains` |
| `animals` | 動物在光照下會在上面生成，就像在草方塊上一樣                                        |

### 生成與天氣屏蔽

方塊可以阻止周圍的怪物自然生成，阻止天氣落到周圍的地面上，或兩者兼用。

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** 會在方塊周圍的立方體範圍內阻止自然生成，向各個方向延伸 `radius` 格，包括上方和下方。刷怪籠、刷怪蛋、命令和繁殖仍然有效。放置方塊後立即生效，破壞後停止。

| 鍵         | 值                          | 預設      | 作用                                                                                           |
| ---------- | --------------------------- | --------- | ---------------------------------------------------------------------------------------------- |
| `radius`   | 1 到 128                    | 32        | 方塊的作用距離                                                                                 |
| `mobs`     | `hostile`、`passive`、`all` | `hostile` | 阻止哪些生物：怪物、其他生物，或全部                                                           |
| `entities` | 實體 ID 或 `#標籤` 的清單   | 無        | 只阻止這些，仍受 `mobs` 限制。無法辨識的 ID 會記入日誌並忽略。`#標籤` 會阻止該標籤中的所有實體 |

**`blocksWeather`** 會阻止雨和雪落到 `radius` 格水平範圍內的每一根柱子上，不論高度。那裡不會積雪（包括季節性雪），水不會結冰，鍋爐不會被注滿，閃電也不會劈中。安裝了 RDPL 的玩家在那裡看不到下雨或下雪，也聽不到雨聲。地面上已有的雪仍會融化。擁有自己天氣渲染器的維度仍會在那裡繪製雨。

| 鍵       | 值       | 預設 | 作用               |
| -------- | -------- | ---- | ------------------ |
| `radius` | 1 到 128 | 32   | 水平方向覆蓋的格數 |

## 物品

*方塊與物品*

`<namespace>/items/*.json`

`variants` 內的每個鍵都是一個物品，登錄在資源包的命名空間之下，所以含有 `ruby_apple` 與 `dried_ruby_apple` 的檔案，會登錄 `mypack:ruby_apple` 與 `mypack:dried_ruby_apple`；檔案本身的名稱只是分組。除非資源包附帶 `models/item/<name>.json`，否則每個物品的模型都由 `textures/item/<name>.png` 產生。

所有的鍵一次全部列出。實際的檔案只需寫出需要的那些。標示為適用於某一類型的鍵，只有該類型才會讀取。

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
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### 物品類型

*物品*

| 類型            | 你會得到什麼                                                                              |
| --------------- | ----------------------------------------------------------------------------------------- |
| `basic`         | 一般的物品。缺少 `type` 時使用                                                            |
| `food`          | 可食用，有飢餓值與飽和度                                                                  |
| `drink`         | 用喝的而不是吃的，並歸還空容器                                                            |
| `tool`          | 由材料製成的鎬子、斧頭、鏟子、鋤頭或劍                                                    |
| `armor`         | 由材料製成的頭盔、胸甲、護腿或靴子                                                        |
| `seed`          | 種下你的某個作物                                                                          |
| `potion`        | 使用時施加你的藥水效果                                                                    |
| `potion_bottle` | 容納你的藥水類型，並在創造模式分頁中顯示                                                  |
| `portway`       | 傳送到傳送通道：開啟列出所有站點的選單，或帶你前往已綁定的那一個，見[傳送通道](#傳送通道) |
| `container`     | 小袋：手持或配戴的物品欄，見[容器](#容器)                                                 |
| `bow`           | 具有自己的耐久度、修復物品、箭傷害、箭速、拉弓時間與散布的弓。其鍵值見下方                |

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

帶有 `locates` 的一般物品就是定位指南針。右鍵會尋找該名稱最近的地點並讓物品指向那裡，持有者會得知指針停在了哪裡。名稱可以是像 `Village` 這樣的原版結構、像 `minecraft:river` 這樣的生物群系 ID，或用 `locateAs` 註冊的名稱。該物品的堆疊上限為 1，`cooldown` 決定它在多長時間內拒絕再次搜尋。

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

以 `#` 開頭的 `locates` 名稱是結構標籤：物品會找到該標籤中最近的結構。

目標儲存在物品堆中，因此物品會一直指向它，直到下一次右鍵，在其他維度則會旋轉。指針由物品自己的模型繪製，使用與原版指南針相同的 `angle` 覆寫，每幀一項：

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

帶有 `sleepingBag` 的一般物品就是睡袋。夜裡對實心方塊的頂面按右鍵，持有者會躺在上方的方塊上。使用條件與床相同：必須是夜晚、所在維度允許睡覺，且八格內沒有敵對生物。所有玩家都入睡時會跳過夜晚，與床一樣。醒來不會改變重生點，睡袋也會留在物品欄中。`cooldown` 可避免它被連續使用。

### 音樂唱片

*物品*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| 鍵                   | 型別           | 預設 | 作用                                                                        |
| -------------------- | -------------- | ---- | --------------------------------------------------------------------------- |
| `jukebox`            | 物件           | 無   | `record` 物品必填。沒有它，或沒有 `jukebox.sound`，此物品就不會登錄任何東西 |
| `jukebox.sound`      | 聲音名稱       | 無   | 點唱機播放的歌曲                                                            |
| `jukebox.ticks`      | 整數，1 以上   | 無   | 歌曲長度（以刻計）。省略時，歌曲不會自行結束                                |
| `jukebox.comparator` | 整數，-1 到 15 | `-1` | 唱片播放時點唱機輸出的紅石訊號強度。`-1` 輸出強度 1                         |

### 物品檔案鍵

*物品*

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
  ],
  "variants": {
    "commlink": {}
  }
}
```

| 鍵                    | 必填          | 值                                              | 預設                 | 作用                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------------- | ------------- | ----------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `variants`            | 是            | 變體名稱對應到變體的物件                        |                      | 每個項目一個物品。鍵是它的登錄名稱，並決定其模型、材質與語言鍵的名稱                                                                                                                                                                                                                                                                                                                                         |
| `type`                | 否            | 上列類型之一                                    | `basic`              | 物品採用哪種類型                                                                                                                                                                                                                                                                                                                                                                                             |
| `creativeTab`         | 否            | 分頁名稱                                        | 無                   | 它出現在哪個分頁，見[創造模式分頁](03-blocks-and-items-2.md#創造模式分頁)                                                                                                                                                                                                                                                                                                                                    |
| `material`            | 工具、盔甲    | 材料名稱                                        | 無                   | 由你的哪個材料製成                                                                                                                                                                                                                                                                                                                                                                                           |
| `toolClass`           | 工具          | `pickaxe`、`axe`、`shovel`、`sword`             | 無                   | 是哪種工具。`sword` 是 1.12.2 的工具，而不是原版的劍：它造成 3 加上材料 `damage` 的傷害，能挖掘 `harvestTool` 為 `sword` 的方塊，接受挖掘類附魔，既不橫掃也不砍蜘蛛網                                                                                                                                                                                                                                        |
| `slot`                | 盔甲          | `head`、`chest`、`legs`、`feet`                 | 無                   | 穿戴的位置。`helmet`、`chestplate`、`leggings` 與 `boots` 也可用                                                                                                                                                                                                                                                                                                                                             |
| `eat`                 | 食物          | 布林值                                          | `false`              | `true`：使用食用動畫。`false`：沒有食用動畫                                                                                                                                                                                                                                                                                                                                                                  |
| `alwaysEdible`        | 食物          | 布林值                                          | `false`              | `true`：飢餓值已滿時也能食用。`false`：只有飢餓時才能食用，與原版相同                                                                                                                                                                                                                                                                                                                                        |
| `useDuration`         | drink, potion | 整數，刻                                        | `32`                 | 用於 `drink` 和 `potion`：喝下它需要多久，單位為刻（20 刻 = 1 秒）。其他類型會忽略它                                                                                                                                                                                                                                                                                                                         |
| `attackReach`         | 否            | 浮點數，格                                      | `3.0`                | 用主手物品攻擊時能打到的距離。對生物按右鍵時同樣適用。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                    |
| `sweep`               | 否            | 物件                                            | 無                   | 同時傷害滿力度一擊周圍的其他生物。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                        |
| `combo`               | 否            | 物件                                            | 無                   | 間隔不超過 `window` 刻的連續攻擊依序走過 `steps`。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                        |
| `fireSeconds`         | 否            | 整數，0 或更大                                  | `0`                  | 使被擊中的生物著火這麼多秒。參見[武器](#武器)                                                                                                                                                                                                                                                                                                                                                                |
| `fireSkips`           | 否            | 實體 ID 或種類的清單                            | 無                   | 擊中時永遠不會使其著火的生物，例如 `finisher` 已處理過的那些。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                            |
| `finisher`            | 否            | 物件                                            | 無                   | 對列出的生物，在遊戲自身的攻擊之後額外施加一次終結打擊。參見[武器](#武器)                                                                                                                                                                                                                                                                                                                                    |
| `chargeLeap`          | 否            | 物件                                            | 無                   | 按住使用鍵再放開，會把玩家彈射出去。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                                      |
| `landingSlam`         | 否            | 物件                                            | 無                   | 在空中滯留夠久後落地會造成傷害，並影響附近所有東西。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                      |
| `onHit`               | 否            | 物件陣列                                        | 無                   | 每一項都會在攻擊命中時套用藥水效果與/或範圍傷害。請參閱[武器](#武器)                                                                                                                                                                                                                                                                                                                                         |
| `unbreakable`         | 否            | `true` 或 `false`                               | `false`              | 此物品不會耗損，也不顯示耐久條                                                                                                                                                                                                                                                                                                                                                                               |
| `noBlockBreak`        | 否            | 布林值                                          | `false`              | 主手持該物品揮擊時不會破壞任何方塊，與創造模式的劍相同                                                                                                                                                                                                                                                                                                                                                       |
| `attackSpeed`         | 否            | 浮點數                                          | 依工具類別而定       | 對 `tool` 而言是攻擊速度屬性，劍的寫法是 `-2.4`                                                                                                                                                                                                                                                                                                                                                              |
| `cooldown`            | 否            | 整數，刻                                        | `0`                  | 對 `food`、`drink` 與 `potion` 而言，物品被消耗後拒絕再次使用的時間；對會 `rolls` 的物品而言，則是兩次擲骰之間的間隔；對會 `runs` 的物品而言，是下一次右鍵前需等待的時間，以原版物品冷卻的扇形掃過顯示                                                                                                                                                                                                       |
| `container`           | 飲品          | 物品名稱                                        | 無                   | 留下的東西，例如瓶子。在 `container` 物品上，這個鍵改為小袋自己的設定，見[容器](#容器)                                                                                                                                                                                                                                                                                                                       |
| `crop`                | 種子          | 方塊名稱                                        | 無                   | 它種下的作物                                                                                                                                                                                                                                                                                                                                                                                                 |
| `soil`                | 種子          | 方塊名稱                                        | `minecraft:farmland` | 可以種在什麼上面                                                                                                                                                                                                                                                                                                                                                                                             |
| `rolls`               | 否            | `coin`、`d6`、`2d6+1`、骰子或牌組               | 無                   | 對一般物品而言，右鍵會像 `/rdplserver game` 那樣擲它，並告知資源包的預設對象。見[骰子與牌組](08-game-modes.md#骰子與牌組)                                                                                                                                                                                                                                                                                    |
| `rollStore`           | 否            | 目標名稱                                        | 無                   | 用於帶 `rolls` 的物品：每次使用時，把擲骰總和作為持有者的分數記入這個計分板目標。目標不存在時，擲骰會被拒絕並在聊天中提示一行                                                                                                                                                                                                                                                                                |
| `locates`             | 否            | `Village`, `minecraft:river`                    | 無                   | 對一般物品而言，右鍵會尋找該名稱最近的地點，並像指南針一樣讓物品指向那裡。名稱可以是原版結構或生物群系，也可以是用 `locateAs` 註冊的名稱。該物品的堆疊上限為 1。請參閱上方的定位指南針段落                                                                                                                                                                                                                   |
| `locatesEye`          | 否            | 布林值                                          | `false`              | `true`：對可以 `locates` 的物品，右鍵找到地點時，還會從持有者處朝該地點拋出一顆末影之眼，飛行方式與原版末影之眼相同                                                                                                                                                                                                                                                                                          |
| `locatesSound`        | 否            | 音效事件 ID                                     | 無                   | 對可以 `locates` 的物品，每次右鍵時播放給持有者的聲音，例如 `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                              |
| `locatesRange`        | 否            | 整數，格                                        | `0`                  | 對可以 `locates` 的物品，地點可以距離持有者多遠，以與持有者的水平距離計算。超出此距離的地點視為未找到。`0` 表示不設限制                                                                                                                                                                                                                                                                                      |
| `passesTurn`          | 否            | 布林值                                          | `false`              | `true`：對一般物品而言，右鍵會像 `/rdplserver game pass` 那樣讓持有者跳過回合。`false`：不會。見[輪流行動](08-game-modes.md#輪流行動)                                                                                                                                                                                                                                                                        |
| `portway`             | portway       | 物件                                            | 無                   | 傳送物品的設定：與行程相關的 [傳送通道鍵](#傳送通道)，加上 `consume` 與 `bind`，見[傳送物品](#傳送物品)                                                                                                                                                                                                                                                                                                      |
| `sleepingBag`         | 否            | 布林值                                          | `false`              | `true`：對一般物品而言，右鍵方塊頂面會讓持有者躺下睡覺，並像床一樣跳過夜晚。不會改變重生點，也不會被消耗。僅在允許睡覺的地方有效。若同時有 `locates`、`rolls` 或 `passesTurn` 則忽略。`false`：不會讓持有者躺下                                                                                                                                                                                              |
| `curioSlot`           | 否            | Curios 欄位名稱                                 | 無                   | 物品可配戴的 Curios 欄位，適用於任何類型的物品。未安裝 Curios 時會被忽略                                                                                                                                                                                                                                                                                                                                     |
| `wornEffects`         | 否            | 效果清單                                        | 無                   | 物品位於其 Curios 欄位期間持續作用於配戴者的藥水效果，寫作 `potion`、`amplifier`、`ambient` 與 `showParticles`                                                                                                                                                                                                                                                                                               |
| `wornAttributes`      | 否            | 屬性修改清單                                    | 無                   | 物品位於其 Curios 欄位期間持續作用於配戴者的屬性修改，寫作 `attribute`、`amount` 與 `operation`                                                                                                                                                                                                                                                                                                              |
| `needs`               | 否            | 物件                                            | 無                   | 玩家必須符合的條件，才能使用此物品。不符合的玩家無法用此物品右鍵或攻擊，並會被告知目前還不能使用。其鍵為 `advancement`，以及閘門 `unlock` 的既有鍵：`team`、`notTeam`、`anyTeam`、`tag`、`objective` 搭配 `scoreAtLeast`，以及 `scoreOf`                                                                                                                                                                     |
| `fallImmune`          | 否            | 布林值                                          | `false`              | 僅限盔甲。在 `feet` 部位設為 `true`：穿戴者不會受到墜落傷害。其他欄位或其他類型會記錄錯誤，且忽略此鍵                                                                                                                                                                                                                                                                                                        |
| `explosionResistance` | 否            | 浮點數，0 到 1                                  | `0`                  | 僅限盔甲。扣除的爆炸傷害比例，`0.1` 即百分之十。在所有穿戴的部位上加總，上限為 `1`。在盔甲點數計算之前扣除                                                                                                                                                                                                                                                                                                   |
| `knockbackResistance` | 否            | 浮點數，0 到 1                                  | `0`                  | 僅限盔甲。穿戴該件時，在其自身欄位中加上的擊退抗性。`0.6` 即百分之六十，`1` 則完全不會被擊退。它會加到穿戴者的一般擊退抗性上，脫下後即消失                                                                                                                                                                                                                                                                   |
| `attractItems`        | 否            | 物件                                            | 無                   | 每刻將掉落物拉向持有者：盔甲在穿戴時生效；其他物品則在主手持有時生效                                                                                                                                                                                                                                                                                                                                         |
| `heldSound`           | 否            | 聲音名稱                                        | 無                   | 玩家任一隻手拿著物品時為其循環播放的聲音，例如光劍的嗡鳴，換下或收起物品後立即停止。只有持有者聽得到，音量全開且沒有方向。除了指明檔案的項目外，`sounds.json` 不需要其他項目                                                                                                                                                                                                                                 |
| `firework`            | 否            | 物件                                            | 無                   | 對任何類型的物品，右鍵會發射或引爆煙火。見[煙火](#煙火)                                                                                                                                                                                                                                                                                                                                                      |
| `runs`                | 否            | 函數 ID                                         | 無                   | 右鍵（空中或方塊上皆可）時，以持有者的身分並在其位置、於伺服器上執行此函數。適用於一般物品；若物品有 `rolls`、`locates`、`passesTurn` 或 `sleepingBag`，則在其固定用途之後執行。沒有任何整合包提供的函數會記錄於日誌，且不執行任何內容。沒有 `runs` 時，右鍵的行為與以前相同                                                                                                                                 |
| `script`              | 否            | 文字                                            | 無                   | 右鍵時執行的腳本，見[腳本](09-control-1.md#腳本)。可與 `runs` 同時設定。結果為 `"cancel"` 的腳本會略過物品的冷卻                                                                                                                                                                                                                                                                                             |
| `scriptFile`          | 否            | 路徑                                            | 無                   | 同上，但為 `scripts/` 下以 `.js` 結尾的路徑，見[腳本](09-control-1.md#腳本)                                                                                                                                                                                                                                                                                                                                  |
| `requires`            | 否            | 模組 id 或資源包命名空間清單                    | 無                   | 除非全部存在，否則跳過該檔案                                                                                                                                                                                                                                                                                                                                                                                 |
| `weight`              | 否            | 0 或更大的數字                                  | 無                   | 該物品（若為方塊則為其物品）的攜帶重量，單位與重量檔案相同。優先於所有重量檔案項目。見[物品重量](04-crafting-loot-and-trade.md#物品重量)                                                                                                                                                                                                                                                                     |
| `fireResistant`       | 否            | 布林值                                          | `false`              | `true`：掉落的物品不會在火焰或岩漿中燒毀                                                                                                                                                                                                                                                                                                                                                                     |
| `rarity`              | 否            | `common`、`uncommon`、`rare`、`epic` 或聊天顏色 | `common`             | 設定物品的稀有度，會影響名稱顏色。`gold` 或 `dark_purple` 之類的顏色也可以。它會覆蓋每個變體自己的 `rarity`。無法辨識的名稱會記錄錯誤，物品改為 `common`                                                                                                                                                                                                                                                     |
| `rarityWhen`          | 否            | 物件清單                                        | 無                   | 依堆疊而定的稀有度。每個項目都有 `rarity`（寫法同上），以及 `nbt`（堆疊的 `minecraft:custom_data` 必須包含的 SNBT）、`damage`（堆疊的損傷值），或兩者皆有。第一個符合的項目獲勝，並優先於 `rarity`。堆疊若自帶 `minecraft:rarity` 元件，則保留該元件                                                                                                                                                         |
| `glint`               | 否            | 布林值                                          | 不變                 | `true`：物品一律顯示附魔光效。`false`：即使有附魔，也一律不顯示                                                                                                                                                                                                                                                                                                                                              |
| `enchantability`      | 否            | 整數，0 以上                                    | 不變                 | 附魔台為此物品提供的附魔品質，適用於任何種類的物品。金為 22。`0` 會讓附魔台不附魔它。附魔台只提供適合該物品的附魔                                                                                                                                                                                                                                                                                            |
| `full3d`              | 否            | 布林值                                          | 依 `type`            | `true`：像工具或劍一樣持握。`false`：像一般物品一樣持握。它決定生成模型的父模型，因此資源包自帶物品模型時不起作用                                                                                                                                                                                                                                                                                            |
| `attributes`          | 否            | 物件                                            | 無                   | 加到物品本身屬性上的屬性修飾器，例如 `{"attackDamage": 4}`。完整寫法 `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` 還可設定 `operation`（`0` 為加算，`1` 乘上基礎值，`2` 乘上總和）與 `slot`：`mainhand`、`offhand`、`feet`、`legs`、`chest` 或 `head`。未指定時使用物品的自然欄位：盔甲用其盔甲欄位，其他則為主手。修飾器加在物品自身的屬性上，已帶有自己屬性修飾器的堆疊則不予變動 |
| `repair`              | 否            | `false`，或物品 id、`#tag` 或 `*`               | 無                   | `false` 會拒絕鐵砧修復，但兩個相同的物品仍可合併。字串為修復此物品的材料，費用為原版費用。`true` 或空字串會記錄錯誤，並保留原本的修復設定。物品自己的 `repair` 優先於任何鐵砧規則檔。`bow` 上的字串仍是弓自己的修復材料，與以前相同                                                                                                                                                                          |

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
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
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
| `consume`    | 否   | 布林值                   | `true`   | `true`：每次發射消耗一個物品。`false`：不消耗物品。創造模式從不消耗                                                                                                                                                                                                                                                                                                  |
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
| `particle` | 是                        | 物品名稱                                 | 無                                  | 粒子顯示其圖示的物品。缺少時該項目會被略過，並在日誌裡報錯                                                                                                                                                     |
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
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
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

| 鍵          | 必填 | 值                                       | 預設值                                | 作用                                                                                                   |
| ----------- | ---- | ---------------------------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------ |
| `type`      | 是   | `resourcedatapackloader:firework_rocket` | 無                                    | 配方類型                                                                                               |
| `result`    | 否   | 含 `id` 與 `count` 的物件                | `minecraft:firework_rocket`，數量 `3` | 合成的火箭                                                                                             |
| `paper`     | 否   | 物件                                     | `minecraft:paper`                     | 格子中所用的紙，僅限一張                                                                               |
| `powder`    | 否   | 物件                                     | `minecraft:gunpowder`                 | 飛行力：格子中火藥的數量，從 `1` 到 `maxPowder`                                                        |
| `star`      | 否   | 物件                                     | `minecraft:firework_star`             | 格子中每個星星都會依其 `Explosion` 加入原版爆炸效果，沒有 `Explosion` 的星星則不加入任何效果。數量不限 |
| `maxPowder` | 否   | 整數，`1` 到 `3`                         | `3`                                   | 格子最多可放的火藥數量                                                                                 |

**煙火之星配方的鍵**

| 鍵                    | 必填 | 值                                                       | 預設值                                                         | 作用                                                                                       |
| --------------------- | ---- | -------------------------------------------------------- | -------------------------------------------------------------- | ------------------------------------------------------------------------------------------ |
| `type`                | 是   | `resourcedatapackloader:firework_star`                   | 無                                                             | 配方類型                                                                                   |
| `result`              | 否   | 含 `id` 與 `count` 的物件                                | `minecraft:firework_star`，數量 `1`                            | 合成的星星                                                                                 |
| `powder`              | 否   | 物件                                                     | `minecraft:gunpowder`                                          | 格子中恰有一個時會製作新的星星。沒有時，格子會讓結果物品的一顆星星褪色，其染料成為褪色顏色 |
| `shapes`              | 否   | 含 `ingredient` 與 `shape` 的物件列表                    | 火焰彈 `large_ball`、金粒 `star`、頭顱 `creeper`、羽毛 `burst` | 形狀。列出的 `shapes` 會取代原版清單。格子中最多一個形狀物品                               |
| `shapes[].ingredient` | 是   | 物件                                                     | 無                                                             | 提供形狀的物品                                                                             |
| `shapes[].shape`      | 是   | `small_ball`、`large_ball`、`star`、`creeper` 或 `burst` | 無                                                             | 所提供的原版形狀                                                                           |
| `flicker`             | 否   | 物件                                                     | `minecraft:glowstone_dust`                                     | 加入原版的閃爍效果。格子中最多一個                                                         |
| `trail`               | 否   | 物件                                                     | `minecraft:diamond`                                            | 加入原版的尾跡效果。格子中最多一個                                                         |

格子中的染料決定顏色，與原版相同。整合包的星星物品會顯示與原版星星相同的顏色與形狀提示。若某個材料符合兩個鍵，例如同時也是星星的火藥，則會符合最先檢查的那個鍵，因此火藥與星星的材料重疊時不受支援。

**觸發方式是右鍵。** 投擲與攻擊不是觸發方式，因為沒有物品鍵能表示它們。`cooldown` 是一般的物品鍵，在發射後套用。帶 `explosions` 的火箭對附近生物造成的傷害與原版火箭完全相同，清單為空時不造成傷害。鞘翅加速不在涵蓋範圍內。

### 物品變體鍵

*物品*

| 鍵           | 必填        | 值                                   | 預設     | 作用                                                                                                                                                                |
| ------------ | ----------- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | 否          | 1 到 64                              | `64`     | 堆疊數量                                                                                                                                                            |
| `rarity`     | 否          | `common`、`uncommon`、`rare`、`epic` | `common` | 提示文字中的名稱顏色                                                                                                                                                |
| `healAmount` | 食物        | 整數，半根雞腿                       | `0`      | 恢復的飢餓值                                                                                                                                                        |
| `saturation` | 食物        | 浮點數                               | `0.0`    | 恢復的飽和度                                                                                                                                                        |
| `tags`       | 否          | 標籤 id 清單                         | 無       | 此變體會被寫入的物品標籤；標籤檔案會自動產生                                                                                                                        |
| `potion`     | 食物、飲品  | `potion,duration,amplifier`          | 無       | 此變體被吃下或喝下時施加的效果。第四個部分 `true` 會讓它變成環境效果。有益效果在提示文字中以綠色命名，等級高於 0 時後面接羅馬數字，並且它給的任何效果都不會顯示粒子 |
| `potions`    | food, drink | 物件列表                             | 無       | 變體被食用或飲用時套用的多個效果，每個效果包含 `potion`（效果名稱）、`duration`（刻，`200`）、`amplifier`（`0`）與 `chance`（百分比，`100`；每一項各自擲骰）        |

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
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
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

`fireSeconds` 讓物品每次命中時使目標燃燒所設的秒數，以整秒計，`0` 或更大。`fireSkips` 依 id 或種類列出永不會被點燃的生物（例如對骷髏使用的 finisher 寫成 `"fireSkips": ["#skeleton"]`），寫在 `finisher.targets` 中；沒有 `fireSeconds` 時它不起作用，日誌會說明此情況。

`finisher` 會在同一刻結束時再施加一次打擊，此時遊戲自身的攻擊已完整命中，包括擊退、橫掃和耐久損耗。它只作用於此時仍然存活的目標，並且僅限於 `targets` 列出的生物：

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| 鍵           | 必填 | 值                                   | 預設值    | 作用                                                                                                             |
| ------------ | ---- | ------------------------------------ | --------- | ---------------------------------------------------------------------------------------------------------------- |
| `targets`    | 是   | 實體 ID 列表                         |           | 接受終結打擊的生物。每個生物都按 ID 列出；種類 `#monster`、`#creature`、`#ambient`、`#water_creature` 也可以使用 |
| `health`     | 否   | 大於 0 的浮點數                      | 無        | 先將目標的生命值設為此值                                                                                         |
| `damage`     | 否   | 大於 0 的浮點數                      | 無        | 然後造成這麼多傷害，沒有攻擊者                                                                                   |
| `damageType` | 否   | 傷害類型名稱                         | `generic` | 該傷害的類型。不帶命名空間的名稱視為 `minecraft:`，因此整合包自訂的傷害類型也可以使用                            |
| `push`       | 否   | `{ "horizontal": 0, "vertical": 0 }` | 無        | 隨機向兩側推動，最多 `horizontal`（任一方向），向上推動最多 `vertical`，兩者的取值範圍都是 0 到 100              |

玩家自己的攻擊保持不變，因此被終結打擊擊殺的生物仍算作玩家擊殺：會給予經驗和玩家擊殺掉落，並且 [生物掉落](04-crafting-loot-and-trade.md#生物掉落) 中的 `damageTypes` 條目會看到終結打擊的傷害類型。在該刻結束前死亡或離開世界的目標會被跳過。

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

### 衍生物品

*物品*

`<namespace>/items/*.json`

衍生物品是一個獨立的真正物品，其行為取自另一個物品。用 `item` 指定基礎物品，寫法與實體變體用 `entity` 指定基礎實體相同：該檔案會得到基礎物品的類別和欄位的一份複本，並以自己的登錄名稱登錄。基礎物品保持不變。之後可以用 `components` 修改物品的資料元件數值，用 `set` 修改真正的欄位，用 `returns` 讓方法回傳固定值，並用 `addTo` 把該物品加入模組的某個集合。它只適用於物品：以方塊物品為基礎時會記錄日誌並略過，沒有衍生方塊。該物品的模型與其他物品一樣，取自 `assets/<ns>/models/item/<name>.json`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| 鍵            | 必填 | 值                                 | 預設值 | 作用                                                                                                             |
| ------------- | ---- | ---------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------- |
| `item`        | 是   | `<mod>:<item>`                     |        | 要複製的物品。衍生物品載入時它必須已經登錄，因此對於提供它的模組請使用 `requires`                                |
| `components`  | 否   | 元件名稱到值的物件                 | 無     | 修改物品的資料元件數值。見下方的 `components`                                                                    |
| `set`         | 否   | 點分欄位路徑到值的物件             | 無     | 寫入複本真正的欄位。見下方的 `set`                                                                               |
| `returns`     | 否   | 方法名稱到常數的物件               | 無     | 讓複本的方法回傳一個常數。見下方的 `returns`                                                                     |
| `calls`       | 否   | 方法名稱到腳本的物件               | 無     | 方法被呼叫時執行一段腳本。見下方的 `calls`                                                                       |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 無     | 把新物品加入另一個類別的靜態集合。見下方的 `addTo`                                                               |
| `name`        | 否   | 文字                               | 無     | 顯示名稱，設為物品的 `minecraft:item_name` 元件。`returns` 中針對 `getName` 的設定優先於它，並會在日誌中給出警告 |
| `creativeTab` | 否   | 分頁名稱                           | 無     | 它出現在哪個分頁中                                                                                               |
| `requires`    | 否   | 模組 ID 的陣列                     | 無     | 列出的模組未載入時，該物品會被略過                                                                               |
| `inherits`    | 否   | 父物品檔案                         | 無     | 繼承父層的鍵。子層的 `components`、`set` 或 `returns` 會整體取代父層的同名內容，而不是合併                       |

這些鍵在衍生物品上保持其通常的含義：`curioSlot`（以及 `bauble`）、`wornEffects`、`wornAttributes`、`weight`、`attackReach`、`sweep`、`combo`、`fireSeconds`、`fireSkips`、`onHit`、`unbreakable`、`noBlockBreak`、`finisher`、`landingSlam`、`cooldown`、`firework`、`runs`、`script`、`scriptFile` 與 `needs`。衍生物品若有 `cooldown`、`firework`、`runs`、`script`、`scriptFile` 或 `needs`，會在基礎物品自身的用途之後，於空中或方塊上右鍵時執行它們；傳回 `"cancel"` 的腳本會跳過冷卻。

以下鍵在衍生物品上不起作用，因為它們屬於複本所沒有的 RDPL 物品類別。每個出現的鍵都會記錄一次日誌並被忽略：`type`、`variants`、`runs`、`script`、`cooldown`、`rolls`、`rollStore`、`locates`、`locator`、`sleepingBag`、`firework`、`container`、`upgrade`、`portway`、`eat`、`alwaysEdible`、`useDuration`、`material`、`toolClass`、`slot`、`crop`、`soil`、`potionTypes`、`attackSpeed`、`rocket`、`passesTurn`、`record`、`seasonClock` 和 `holds`。它們的效果（如果有）已經在基礎物品中，或者你可以用 `components`、`set` 和 `returns` 自行撰寫。

#### 欄位與方法的命名

欄位和方法使用原版名稱來撰寫：`tier`、`isFoil`、`getEnchantmentValue`。系統先在基礎物品的類別中尋找該名稱，然後依序在其上層的每個父類別中尋找，並使用第一個符合的項目。對於方法，會最後才搜尋介面的預設方法。

有多個參數列表的方法，必須在括號中寫明參數型別，使用簡單類別名稱且不加空格：`getName(ItemStack)`，兩個參數則寫作 `name(type,type)`。如果只有一個方法使用該名稱，直接寫名稱即可。名稱有歧義時，日誌會列出所有可選項。與任何方法都不符的名稱會記錄日誌，並略過該項目。

這些舊名稱仍被接受為別名，因此為另一個版本撰寫的資源包依然可以讀取：

| 位置      | 別名                    | 讀取為                                |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | `enchantmentValue`，位於工具等級之內  |
| `set`     | `maxUses`               | `uses`，位於工具等級之內              |
| `set`     | `efficiency`            | `speed`，位於工具等級之內             |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

1.21.1 的物品大部分數值不是欄位，而是資料元件：它會承受多少耐久損耗、稀有度、是否閃光、是否可附魔、工具能採集什麼。`components` 是一個物件，鍵為元件名稱，值為該元件的數值。每個值都由該元件自己的編解碼器（codec）讀取，因此寫法與 `/give` 指令或資料包物品中的元件完全相同，採用 JSON 格式。`"minecraft:max_damage": 2000` 會設定工具的耐久上限，`"minecraft:tool": { ... }` 則寫入一整個含規則的工具元件。元件名稱為已登錄的元件名稱，包括模組登錄的元件。

元件一開始與基礎物品相同，此處的每一項都會取代其中一個元件。值為 `null` 會把該元件從複本中移除，例如 `"minecraft:tool": null` 會做出一個挖掘速度不比徒手快的鎬子。若名稱不是具有編解碼器的元件，或編解碼器拒絕該值，會以編解碼器自己的訊息記錄日誌，並略過該項目，其他項目仍會套用。

工具與盔甲的數值在建立物品時就已讀入元件，因此修改 `tier` 物件不會改變它們。請改在 `components` 中寫入 `minecraft:max_damage`、`minecraft:tool`、`minecraft:attribute_modifiers` 等元件。

#### `set`

`set` 只用於真正的欄位：它是一個物件，鍵為點分的欄位路徑，值為要寫入的數值。`"tier": ...` 會在複本上寫入欄位 `tier`。`"tier.enchantmentValue": 30` 會進入 `tier` 所持有的物件並在其中寫入。靜態欄位永遠不會被寫入，因為那樣所有物品都會共用這項改動。凡屬於元件的內容都應寫在 `components` 中，而不是這裡。

| JSON 值            | 欄位型別                                          | 說明                                                                              |
| ------------------ | ------------------------------------------------- | --------------------------------------------------------------------------------- |
| 數字               | `int`、`long`、`short`、`byte`、`float`、`double` | 整數型別只接受整數，且值必須在該型別的範圍內                                      |
| `true`、`false`    | `boolean`                                         |                                                                                   |
| 字串               | `String`、`char`                                  | `char` 接受只含一個字元的字串                                                     |
| 字串               | 列舉                                              | 常數名稱，大小寫皆可                                                              |
| 字串               | 等級                                              | 不含冒號的原版等級名稱：`wood`、`stone`、`iron`、`gold`、`diamond` 或 `netherite` |
| 字串               | `ResourceLocation`                                | `mod:name`                                                                        |
| 字串               | `Component`                                       | 純文字，以字面形式顯示                                                            |
| 字串               | `ItemStack`                                       | 以資源包其他地方撰寫堆疊的方式來寫。不能為空                                      |
| 字串               | 登錄項目，如 `Item`、`Block`、`Potion`            | 登錄名稱。必須已經登錄。這些型別的 `Holder<T>` 和 `Supplier<T>` 欄位同樣可以使用  |
| 陣列               | 陣列，或 `List`、`Set`、`Collection`              | 每個元素都遵循本表。集合欄位會被整體取代，從不附加                                |
| 物件               | 其他任何物件                                      | 巢狀物件，見下文                                                                  |
| 字串 `<ns>:<item>` | 其他任何物件                                      | 重用該衍生物品在同一路徑上建立的物件，見下文                                      |
| 字串 `#<ns>:<tag>` | `TagKey` 欄位                                     | 該欄位登錄中的標籤，例如物品標籤 `#c:ingots/iron`                                 |

字串可指名的登錄包括物品、方塊、流體、實體類型、生物效果、藥水、音效、屬性、盔甲材料、樂器、粒子類型和附魔。附魔要等到世界運行後才會查找。

**巢狀物件。** `set` 下的 JSON 物件與檔案本身有相同的三個鍵：`set`、`returns` 和 `addTo`。它修改的是欄位所持物件的一份複本，因此基礎物品以及與之共用該物件的其他一切都保持原樣。這是寫入時複製：只有你所寫路徑上的物件會被複製，其他欄位仍指向與基礎物品相同的物件。

等級會被複製為一個新的等級，並保留修復材料，其欄位為 `uses`、`speed`、`attackDamageBonus` 和 `enchantmentValue`。等級欄位也接受純粹的等級名稱，因此 `"tier": "netherite"` 無需複製即可設定它。只有在想要新數值時，才把等級寫成物件。其他任何列舉作為巢狀物件都會被拒絕，來自 `java.` 套件的物件同樣如此。不會深入陣列和集合：路徑無法穿過它們，集合欄位則由 JSON 陣列整體取代。

record（Java 記錄類）本身不會被複製為物件，但點分路徑可以穿過它：該 record 會以新值重新建立並放回原處。`"set": { "someRecord.size": 3 }` 即是如此。若名稱不是該 record 的欄位，會記錄日誌。

在物件的位置上寫入字串 `"<ns>:<item>"`，會重用該衍生物品在同一路徑上的物件。這樣兩個衍生物品可以共用同一種等級，且被指名的那個會先建立。

#### `returns`

`returns` 是一個物件，鍵為方法名稱，值為該方法現在回傳的常數。複本會覆寫該方法並回傳這個值。數字、布林值和字串直接寫入。`Component` 寫純文字，列舉寫其常數名稱；物品堆疊或登錄項目則以字串形式寫出其名稱。它們會在所有物品登錄完成後再查找，因此可以指向一個之後才載入的物品。到最後仍未登錄的名稱會記錄日誌，基礎行為保持不變。

當方法是靜態的、final 的、私有的、位於基礎物品套件之外的套件私有方法，或沒有回傳值時，該方法會被拒絕，並略過該項目。型別不符的常數同樣會被拒絕。`returns` 下的巢狀物件僅適用於無參數的方法：它是該方法回傳值的複本，修改方式與巢狀的 `set` 物件相同，而方法回傳的就是這份複本。

#### `calls`

`calls` 會在遊戲呼叫某個方法時執行一段腳本，而不是回傳常數。鍵的寫法與 `returns` 相同，若名稱有多載，則附上參數型別。每個值都是一段與其他 RDPL 腳本寫法相同的腳本：內嵌程式碼用 `script`，`scripts/` 下的檔案用 `scriptFile`。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| 名稱   | 腳本取得的內容                                                             |
| ------ | -------------------------------------------------------------------------- |
| `self` | 物品本身                                                                   |
| `args` | 方法引數的 JavaScript 陣列，依順序排列                                     |
| `rdpl` | 腳本 API。其世界為引數中的世界（若有），否則為主世界；其玩家為引數中的玩家 |

腳本最後的值會成為方法的結果，並轉換為回傳型別：數字型別為數字，布林型別為 `true` 或 `false`，類別物件為該類別的物件，物品堆疊、列舉或登錄項目則為字串，與 `returns` 的讀取方式相同。腳本若沒有回傳值（`undefined`）、執行失敗，或回傳型別錯誤的值，則讓基礎方法執行，並在日誌中每個方法記錄一次。沒有回傳值的方法也可以使用：腳本代替它執行，只有在腳本失敗時才執行基礎方法。

腳本只在邏輯伺服器上執行。方法在客戶端上被呼叫時，執行基礎方法。若方法是靜態的、final 的、私有的，或位於套件之外的套件私有方法，則會被拒絕，並略過該項目。若同一個方法同時出現在 `returns` 與 `calls` 中，則以 `calls` 為準，並在日誌中說明。

#### `addTo`

`addTo` 的寫法為 `<fully.qualified.Class>.<member>`。成員可以是靜態的 `Collection` 欄位，也可以是不帶參數的靜態 getter，並寫上空括號，例如 `com.example.Registry.items()`。所有物品登錄完成後，若新物品尚未在該集合中，則將其加入；並且只有當集合的元素型別接受該物品時才會加入。當模組自行維護一份物品清單時使用它，這樣複本就會被與原物品同樣對待。在巢狀的 `set` 物件中使用同一個鍵，則會把該物件（例如一個等級）加入集合。

#### 複本不會取得的內容

複本是一個獨立的物件，只複製了基礎物品的欄位，因此以下內容不會被帶過去：

- 同一性檢查，如 `== Items.IRON_PICKAXE`，以及 `getClass` 比較。檢測基礎物品的程式碼無法辨識該複本。
- 以基礎物品為鍵的登錄：它的模型、顏色處理器、標籤、JEI 項目和配方。請為複本單獨提供。
- 建構函式的副作用，例如基礎物品建構函式所做的登錄。
- 未在 `set` 中指名的欄位。可變欄位仍與基礎物品共用，因此一方的清單或對應表就是另一方的同一個清單或對應表。

#### 順序與 requires

以另一個衍生物品為基礎，或重用了另一個衍生物品物件的衍生物品，會在它之後建立。若衍生物品之間形成循環依賴，它們全部都會記錄日誌並被略過。`requires` 不符合的衍生物品會被跳過，因此來自其他模組的基礎物品需要相同的 `requires`。已登錄的物品名稱會被跳過。

有三種情況會整體略過該物品：基礎物品不存在、基礎物品是方塊物品，或基礎類別是 final 的。

#### 範例：自訂鑽頭

Immersive Engineering 把每個鑽頭的數值都放在一個物件 `perms` 中，由鑽頭物品持有。衍生物品在寫入前會先複製該物件，因此自製的鑽頭不需要程式碼或腳本。複製 IE 的鋼鑽頭，再設定你想要的數值即可。鑽具接受任何鑽頭物品，因此新鑽頭和 IE 自帶的鑽頭一樣可以裝進鑽具。

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

除了物品檔案外，資源包還需要兩個材質檔案。兩者都是重新著色 IE 的材質，因此資源包不附帶 PNG。

`assets/mypack/textures/item/drillhead_tungsten.png.json` 是鑽頭的圖示。物品從此材質取得模型，與資源包中其他物品相同。

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` 是鑽具在鑽頭上繪製的材質。

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

各項設定的作用如下：

| 項目                   | 變更內容                                                                            |
| ---------------------- | ----------------------------------------------------------------------------------- |
| `perms.drillSize`      | 鑽頭破壞區域的寬與高，單位為方塊                                                    |
| `perms.drillDepth`     | 向下破壞的深度，單位為方塊                                                          |
| `perms.drillSpeed`     | 挖掘速度                                                                            |
| `perms.drillAttack`    | 攻擊傷害                                                                            |
| `perms.maxDamage`      | 鑽頭損壞前可承受的磨損量                                                            |
| `perms.texture`        | 鑽具為此鑽頭繪製的材質：`textures/` 下的 `mod:path`，不含資料夾與 `.png`            |
| `perms.repairMaterial` | 可修復鑽頭的物品。以 `#` 開頭的字串為物品標籤                                       |
| `perms.drillLevel`     | 挖掘等級，為原版等級名稱：`wood`、`stone`、`iron`、`gold`、`diamond` 或 `netherite` |

`perms` 是鑽頭物品的欄位，因此 `set` 會進入其中並先行複製。IE 的鋼鑽頭仍保有自己的數值。

鑽頭的提示框會顯示 5x5x2、Netherite、速度 14、攻擊 9 與耐久 20000，而鑽具會繪製新的材質。若要更改等級本身，寫入原版等級名稱即可。在 `perms.drillLevel` 下寫入物件，會建立一份附帶你的數值的等級複本，而提示框仍會顯示其來源等級的名稱，例如 Diamond。

取得鑽頭並把它裝進鑽具的指令：

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

複本不會取得 IE 鋼鑽頭的任何配方，因此請為新鑽頭另外提供一個配方。

#### 衍生方塊

`<namespace>/blocks/*.json`

衍生方塊是一個獨立的真正方塊，其行為取自另一個方塊。它與衍生物品的寫法相同，只是用 `block` 代替 `item`：該檔案會得到基礎方塊的類別和欄位的一份複本，並以自己的登錄名稱登錄，基礎方塊保持不變。`blocks/` 中含有 `block` 鍵的檔案會被讀取為衍生方塊。複本有自己的方塊狀態，其屬性與預設狀態都與基礎方塊相同；除非基礎方塊指定了掉落表名稱，否則它有自己的掉落表名稱。同時會產生方塊狀態、物品模型與掉落表，使方塊的外觀與基礎方塊相同，並在挖掘時掉落它自己。

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| 鍵            | 必填 | 值                                 | 預設值 | 作用                                                                                                                       |
| ------------- | ---- | ---------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 是   | `<mod>:<block>`                    |        | 要複製的方塊。衍生方塊載入時它必須已登錄，因此提供它的模組要用 `requires`                                                  |
| `set`         | 否   | 點分欄位路徑到值的物件             | 無     | 寫入複本的欄位，寫法與衍生物品上的 `set` 相同。它在建立方塊狀態之前套用                                                    |
| `returns`     | 否   | 方法名稱到常數的物件               | 無     | 讓複本的方法回傳一個常數，寫法與衍生物品上的 `returns` 相同                                                                |
| `calls`       | 否   | 方法名稱到腳本的物件               | 無     | 複本的方法被呼叫時執行一段腳本，寫法與衍生物品上的 `calls` 相同，例如 `useWithoutItem`。回傳空值的腳本會讓基礎行為繼續執行 |
| `name`        | 否   | 文字                               | 無     | 方塊及其物品的顯示名稱。方塊以 `returns` 中的 `getName` 為準                                                               |
| `creativeTab` | 否   | 分頁名稱                           | 無     | 列出該方塊物品的分頁                                                                                                       |
| `addTo`       | 否   | `<fully.qualified.Class>.<member>` | 無     | 把新方塊加入另一個類別的靜態集合，寫法與衍生物品上的 `addTo` 相同                                                          |
| `requires`    | 否   | 模組 ID 的陣列                     | 無     | 列出的模組未載入時，該方塊會被略過                                                                                         |
| `inherits`    | 否   | 父方塊檔案                         | 無     | 繼承父層的鍵。子層的 `set` 會整體取代父層的同名內容，而不是合併                                                            |

欄位與方法的命名、巢狀物件，以及複本不會取得的內容，規則與上述衍生物品相同。已登錄的方塊名稱會被略過。對於衍生方塊，下方日誌表中寫 `Derived item {}` 的那些列，改讀為 `Derived block {}`。

資源包 `container` 或偵測器方塊的副本，其行為與基礎方塊相同，但容器連結不會被複製，仍保留在基礎方塊上。偵測器副本會觸發基礎方塊的偵測器名稱。日誌會對這兩點發出警告。

#### 日誌訊息

`{}` 代表日誌填入的名稱或數值。

| 訊息                                                                                                                      | 含義                                                               |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` 缺漏或不是物品名稱                                          |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`、`returns`、`calls` 或 `components` 不是物件                 |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 衍生物品上有上表中的某個鍵                                         |
| `An item named {} is already registered, skipping the pack definition`                                                    | 登錄名稱已被佔用                                                   |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 基礎物品不存在，為其模組加上 `requires`                            |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | 基礎物品是方塊物品                                                 |
| `A block named {} is already registered, skipping the pack definition`                                                    | 衍生方塊的登錄名稱已被佔用                                         |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | 方塊物品的登錄名稱已被佔用，因此該方塊沒有自己的物品               |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 基礎方塊沒有可複製的方塊物品，因此衍生方塊也沒有物品               |
| `Derived block {} could not make its item, leaving it out`                                                                | 方塊的物品在建立時發生錯誤，堆疊追蹤緊接其後                       |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | 無法讀取基礎方塊的方塊狀態檔案                                     |
| `Registered {} derived block(s) from packs`                                                                               | 彙總行，含產生的衍生方塊數量                                       |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 基礎類別是 final 的                                                |
| `Could not make a class for derived item {}`                                                                              | 複本的類別定義失敗，堆疊追蹤緊接其後                               |
| `Derived item {} could not be made, leaving it out`                                                                       | 其他錯誤導致該物品無法產生，堆疊追蹤緊接其後                       |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 基礎或重用物件形成循環，其中每個物品都被略過                       |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | 同時設定了 `name` 和 `returns` 中的 `getName`                      |
| `Derived item {} could not take its components, the base components stay: {}`                                             | 套用物品的 `components` 失敗，原因緊接其後                         |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | `components` 中的名稱不是已登錄的元件，或該元件沒有編解碼器        |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | 元件的編解碼器拒絕了該值，其自身的訊息緊接其後                     |
| `{} has no field named {}`                                                                                                | `set` 中的某個路徑沒有對應欄位                                     |
| `{} has no method named {}`                                                                                               | `returns` 或 `calls` 中的某個名稱與任何方法都不符                  |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 多載方法需要寫成 `name(type,type)`                                 |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | 兩個 `returns` 鍵指向同一個方法                                    |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | 方法被拒絕：它是靜態的、final 的、私有的、套件私有的，或沒有回傳值 |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 常數的型別與方法不符                                               |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns` 中的物品堆疊或登錄項目指向從未登錄的內容                 |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 在帶參數的方法上使用了巢狀物件                                     |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | 沒有可複製的來源物件                                               |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 方法在基礎物品上回傳了 null                                        |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | 方法被拒絕：它是靜態的、final 的、私有的或套件私有的               |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` 的值不是只含一個 `script` 或 `scriptFile` 的物件           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 同一方法同時出現在 `returns` 與 `calls` 中，只執行腳本             |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | 兩個 `calls` 鍵指向同一個方法                                      |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | 腳本未能編譯或拋出錯誤，每個方法記錄一次                           |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 回傳值無法轉換為方法的回傳型別，每個方法記錄一次                   |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 在基礎物品上呼叫該方法失敗                                         |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | 寫入欄位失敗，原因緊接其後                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 路徑經過一個為 null 的欄位                                         |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 路徑終止於靜態欄位                                                 |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | 巢狀物件所在的欄位為 null                                          |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 值與欄位型別不符，見值表                                           |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 被重用的物件在該路徑上不存在                                       |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 路徑或巢狀物件穿入了陣列或集合                                     |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 作為巢狀物件的列舉、record，或 `java.` 物件                        |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | 穿過 record 的路徑指向該 record 沒有的欄位                         |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | 路徑穿入了不持有 record 的 record 欄位                             |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | 巢狀物件中有 `set`、`returns` 和 `addTo` 之外的鍵                  |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | 巢狀的 `set` 或 `returns` 不是物件                                 |
| `Could not make a material named {} for derived item {}`                                                                  | 等級的複本建立失敗                                                 |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` 缺少類別和成員                                             |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | 找不到該成員                                                       |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | 該成員不是集合                                                     |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | 集合的元素型別不接受該物品                                         |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` 失敗，例如類別不存在                                       |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | `#` 字串寫在標籤欄位上，但登錄無法建出該標籤                       |
| `Registered {} derived item(s) from packs`                                                                                | 彙總行，含產生的物品數量                                           |

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](02-how-packs-work.md) · [下一頁 →](03-blocks-and-items-2.md)
