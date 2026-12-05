[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-2.md) · [下一頁 →](11-reference.md)

# 其他模組

## Blast Plaster 整合

*其他模組*

`<namespace>/blastplaster/*.json`

檔案名稱由你決定，只有資料夾會被讀取，而且多個檔案可以疊加。

Blast Plaster 負責處理爆炸後的行為：逐方塊修復彈坑、考量樹木結構的砍伐、掉落物控制。單獨使用時，它讀取一份全域設定。由資源包驅動時，它會**依維度**作答，由資源包附上決定，而不是要求玩家去編輯設定檔。沒有資源包檔案，或沒有安裝 Blast Plaster，這裡的一切都不起作用，該資料夾會被略過，並在日誌中留下一行。

寫在檔案最上層的鍵會套用到所有地方；`dimensions` 區段則依維度 id 為單一維度覆寫它們。資源包沒有指名的任何項目，都保留 Blast Plaster 自己設定檔所寫的內容，所以資源包只設定它在意的那幾項，其餘不去動。

這裡一次列出所有鍵。實際的檔案只寫需要的那些。

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` 是主要的開關：`HEAL` 會隨時間修復彈坑，`EJECT_DROPS` 會留下坑洞並掉落大約三分之一的方塊（原版行為），`VISUAL_TOSS` 會留下坑洞且什麼都不掉落。由資源包驅動時，預設值是 `EJECT_DROPS`（而不是 Blast Plaster 的 `HEAL`），所以未設定的安裝行為與原版相同。

| 鍵                                                                                                          | 值                                   | 作用                                                                                                                                                                                                                                            |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`、`EJECT_DROPS`、`VISUAL_TOSS` | 爆炸之後會發生什麼                                                                                                                                                                                                                              |
| `healCreepers`、`healNonPlayerTNT`、`healWither`、`healAll`                                                 | true 或 false                        | `true`：這些爆炸會被處理。`false`：它們不予處理                                                                                                                                                                                                 |
| `processPlayerIgnitedTNT`                                                                                   | true 或 false                        | `true`：玩家點燃的 TNT 與其餘的一起處理。`false`：不予處理                                                                                                                                                                                      |
| `customEntitiesToHeal`                                                                                      | 實體名稱清單                         | 來自其他模組的爆炸，寫成 `modid:entity`                                                                                                                                                                                                         |
| `healFullTrees`                                                                                             | true 或 false                        | `true`：被爆炸削到的樹會整棵被取走或復原，而不是被攔腰截斷。`false`：會被攔腰截斷                                                                                                                                                               |
| `maxTreeSize`                                                                                               | 數字                                 | 一棵樹最多可佔用多少方塊，超過就放著不管                                                                                                                                                                                                        |
| `minimumTicksBeforeHeal`、`randomTickVar`                                                                   | 數字                                 | 多久之後才開始修復，以及修復的步調有多不規則                                                                                                                                                                                                    |
| `overrideBlocks`                                                                                            | true 或 false                        | `true`：修復時覆蓋坑洞裡後來蓋上的東西。`false`：修復時不動這些東西                                                                                                                                                                             |
| `enableFakeTossedBlocks`                                                                                    | true 或 false                        | `true`：從爆炸中飛出的碎片。`false`：不會飛出碎片                                                                                                                                                                                               |
| `enableExplosionFlash`                                                                                      | true 或 false                        | `true`：爆炸瞬間的明亮閃光。`false`：沒有閃光                                                                                                                                                                                                   |
| `explosionFlashDuration`、`explosionFlashLightLevel`、`explosionFlashParticleCount`、`explosionFlashPulses` | 數字                                 | 閃光持續多久、燃燒得多亮、噴出多少粒子，以及脈動幾次                                                                                                                                                                                            |
| `enableExplosionSmoke`                                                                                      | true 或 false                        | `true`：事後升起的煙柱。`false`：沒有煙                                                                                                                                                                                                         |
| `explosionSmokeDuration`、`explosionSmokeParticleCount`                                                     | 數字                                 | 煙霧停留多久，以及有多濃                                                                                                                                                                                                                        |
| `playerTNTAlwaysDrops`、`playerTNTDropFullBlocks`                                                           | true 或 false                        | `playerTNTAlwaysDrops` `true`：玩家自己的 TNT 一律掉落真正的物品並移除方塊，不論爆炸模式為何；`false`：依爆炸模式處理。`playerTNTDropFullBlocks` `true`：掉落完整的方塊，如同精準採集；`false`：掉落方塊的一般掉落物                            |
| `enableDropSuppression`、`dtSpecialDrops`                                                                   | true 或 false                        | `enableDropSuppression` `true`：在 `HEAL` 與 `VISUAL_TOSS` 模式中，爆炸不會生成零星物品（種子、木棍、藤蔓）；`false`：可能生成這些物品。`dtSpecialDrops` `true`：Dynamic Trees 方塊只掉落普通原木與木棍；`false`：掉落完整的 Dynamic Trees 物品 |
| `preventMobDrops`                                                                                           | true 或 false                        | `true`：被爆炸炸死的生物不掉落任何物品。`false`：仍會掉落                                                                                                                                                                                       |
| `blockConversions`                                                                                          | 規則清單                             | 被炸到的方塊會變成什麼，而不是照原樣回來，讓建築每炸一次就磨損一級                                                                                                                                                                              |

`blockConversions` 決定被炸到的方塊變成什麼，而不是照原樣回來。一條規則寫成 `<source>=<result>[@chance]`：來源是方塊 id，或前面加 `#` 的方塊標籤；結果是方塊 id，或寫 `nothing` 讓該空間保持空著；機率介於 0.0 到 1.0，預設為 1.0。第一條符合的規則勝出，所以具體的規則要放在寬泛的規則之上，而已經是某條規則結果的方塊永遠不會再被轉換，如此一面牆每次爆炸只會磨損一級，而不會被磨到什麼都不剩。

**完全原版的外觀：** `EJECT_DROPS`，加上 `healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops` 和 `playerTNTAlwaysDrops` 全部設為 `false`。每個鍵都可以依維度設定。

**原版用戶端**看不到任何異樣。閃光是唯一會放置方塊的功能，所以 `vanillaClients` 設為 `true` 時它會被強制關閉；其餘全是原版用戶端看得懂的粒子和物品。

不是資源包鍵的項目：Blast Plaster 的除錯日誌，以及它把原木對應到樹葉的配對（樹木的辨識在整個遊戲中必須只有一個答案）。兩者都留在 Blast Plaster 自己的設定檔中。

---

[目錄](../../HOWTO.md#繁體中文) · [← 上一頁](09-control-2.md) · [下一頁 →](11-reference.md)
