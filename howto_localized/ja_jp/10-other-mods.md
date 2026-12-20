[目次](../../HOWTO.md#日本語) · [← 前へ](09-control-2.md) · [次へ →](11-reference.md)

# ほかのMod

## Blast Plasterとの連携

*ほかのMod*

`<namespace>/blastplaster/*.json`

ファイル名は自由に決められます。読み込まれるのはフォルダーだけで、複数のファイルを重ねて使えます。

Blast Plasterは、爆発後の挙動を扱います。クレーターをブロックごとに修復し、木を認識して伐採し、ドロップを制御します。単独では1つのグローバルなコンフィグを読みます。パックから動かす場合は**ディメンションごと**に応答し、プレイヤーにコンフィグの編集を求める代わりに、パックが決定を同梱します。パックのファイルがない場合や、Blast Plasterがインストールされていない場合は、ここにあるものは何もせず、フォルダーはログに1行残してスキップされます。

ファイルの最上位に書いたキーはどこにでも適用され、`dimensions`ブロックはIDで指定した1つのディメンションについてそれらを上書きします。パックが名前を挙げないものは、Blast Plaster自身のコンフィグの値のままです。そのため、パックは気にかけるわずかな項目だけを設定し、残りには手を加えません。

すべてのキーを一度に示しています。実際のファイルには必要なものだけを書きます。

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

`explosionMode`は主要なスイッチです。`HEAL`は時間をかけてクレーターを復元し、`EJECT_DROPS`は穴を残して約3分の1のブロックをドロップします（バニラの挙動）。`VISUAL_TOSS`は穴を残し、何もドロップしません。パックから制御する場合のデフォルトは（Blast Plasterの`HEAL`ではなく）`EJECT_DROPS`なので、何も設定していない導入状態はバニラと同じように動作します。

| キー                                                                                                        | 値                                   | 説明                                                                                                                                                                                                                                                                                                               |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `explosionMode`                                                                                             | `HEAL`、`EJECT_DROPS`、`VISUAL_TOSS` | 爆発の後に何が起こるか                                                                                                                                                                                                                                                                                             |
| `healCreepers`、`healNonPlayerTNT`、`healWither`、`healAll`                                                 | true または false                    | `true`：それらの爆発を処理の対象にします。`false`：ゲーム自身の爆風に任せます                                                                                                                                                                                                                                      |
| `processPlayerIgnitedTNT`                                                                                   | true または false                    | `true`：プレイヤーが点火したTNTも、ほかと同じように処理します。`false`：ゲーム自身の爆風に任せます                                                                                                                                                                                                                 |
| `customEntitiesToHeal`                                                                                      | エンティティ名のリスト               | ほかのModによる爆発。`modid:entity`の形で指定します                                                                                                                                                                                                                                                                |
| `healFullTrees`                                                                                             | true または false                    | `true`：爆発でかすめられた木を、貫かれたまま扱うのではなく、丸ごと取り除くか、丸ごと復元します。`false`：かすめられた木は、貫かれたまま扱われます                                                                                                                                                                  |
| `maxTreeSize`                                                                                               | 数値                                 | 1本の木が、手を加えられなくなる前に占有できる最大のブロック数                                                                                                                                                                                                                                                      |
| `minimumTicksBeforeHeal`、`randomTickVar`                                                                   | 数値                                 | 修復が始まるまでの時間と、そのペースのばらつき                                                                                                                                                                                                                                                                     |
| `overrideBlocks`                                                                                            | true または false                    | `true`：穴の中に後から建築されたものを、修復が上書きします。`false`：修復は、そこに後から建築されたものをそのまま残します                                                                                                                                                                                          |
| `enableFakeTossedBlocks`                                                                                    | true または false                    | `true`：爆発から飛び散る破片です。`false`：破片は飛び散りません                                                                                                                                                                                                                                                    |
| `enableExplosionFlash`                                                                                      | true または false                    | `true`：爆発の瞬間の明るい閃光です。`false`：閃光は出ません                                                                                                                                                                                                                                                        |
| `explosionFlashDuration`、`explosionFlashLightLevel`、`explosionFlashParticleCount`、`explosionFlashPulses` | 数値                                 | 閃光が続く時間、その明るさ、放出するパーティクルの数、脈動する回数                                                                                                                                                                                                                                                 |
| `enableExplosionSmoke`                                                                                      | true または false                    | `true`：その後に立ち上る煙の柱です。`false`：煙は出ません                                                                                                                                                                                                                                                          |
| `explosionSmokeDuration`、`explosionSmokeParticleCount`                                                     | 数値                                 | 煙が残る時間と、その濃さ                                                                                                                                                                                                                                                                                           |
| `playerTNTAlwaysDrops`、`playerTNTDropFullBlocks`                                                           | true または false                    | `playerTNTAlwaysDrops` が `true`：プレイヤー自身のTNTは、爆発のモードにかかわらず、実際のアイテムをドロップしてブロックを取り除きます。`false`：モードに従います。`playerTNTDropFullBlocks` が `true`：それらのドロップは、シルクタッチのように完全なブロックになります。`false`：ブロック本来のドロップになります |
| `enableDropSuppression`、`dtSpecialDrops`                                                                   | true または false                    | `enableDropSuppression` が `true`：修復とトスのモードでは、爆発から余分なアイテム（種、棒、ツタ）が出ません。`false`：出ることがあります。`dtSpecialDrops` が `true`：Dynamic Treesのブロックは、木の素のログと棒をドロップします。`false`：Dynamic Trees本来のアイテムがドロップします                            |
| `preventMobDrops`                                                                                           | true または false                    | `true`：爆発で倒されたモブはドロップしません。`false`：バニラのとおり、ドロップします                                                                                                                                                                                                                              |
| `blockConversions`                                                                                          | ルールのリスト                       | 爆発で吹き飛んだブロックが、元のまま戻る代わりに何に変わるか。建物は爆発のたびに1段ずつ崩れていきます                                                                                                                                                                                                              |

`blockConversions`は、吹き飛んだブロックが元のまま戻る代わりに何に変わるかを決めます。ルールは`<source>=<result>[@chance]`の形です。source はブロックID、または先頭に`#`を付けたブロックタグです。result はブロックID、または空きにする`nothing`です。chance は0.0から1.0で、デフォルトは1.0です。最初に一致したルールが優先されるので、具体的なルールを広いルールの上に書きます。すでに何かのルールの結果になっているブロックは、二度と変換されません。そのため、壁は爆発のたびに1段ずつ崩れ、跡形もなく消えることはありません。

**完全にバニラの見た目にする:**`EJECT_DROPS`にし、`healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops`、`playerTNTAlwaysDrops`をすべてオフにします。どのキーもディメンションごとに設定できます。

**バニラのクライアント**には、特に変わったものは見えません。閃光はブロックを設置する唯一の機能なので、`vanillaClients`が`true`の場合は強制的にオフになります。そのほかはすべて、通常のクライアントが理解できるパーティクルとアイテムです。

パックのキーではないもの:Blast Plasterのデバッグログと、原木と葉の対応付けです（木の識別は、ゲーム全体で一つの答えでなければなりません）。どちらもBlast Plaster自身のコンフィグに残ります。

## レシピビューアーファイル

*ほかのMod*

`data/<namespace>/viewer/*.json`（RDPLクライアント）

ファイル名は自由に決められます。読み込まれるのはフォルダーだけで、複数のファイルを重ねて使えます。ビューアーファイルはゲームの動きを変えずに、レシピビューアーの表示を整えます。説明のページを追加し、アイテム、液体、レシピ、カテゴリー全体を隠し、アイテムのスタックを追加し、アイテムのバリアントを区別し、触媒を指定し、アイテムをグループにまとめます。JEI、REI、EMIで動き、どれもなければ何もしません。どのビューアーが何を読むかは、キーの表の後の表に示します。

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| キー               | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mod、名前空間、または `config:` の選択肢で、すべて読み込まれている必要があります。ほかのパックファイルと同じです                                                                                                                                                                                                                                                                                                                                                                          |
| `info`             | 各項目は `items` と `text` を持ちます。`text` は言語キーで、ページを描くときにパックの `assets/<namespace>/lang` から翻訳されます。`#name` と書いたアイテムは、そのアイテムタグのすべてのアイテムです                                                                                                                                                                                                                                                                                     |
| `hide_recipes`     | レシピの選択子のキー（`names`、`namespaces`、`regex`、`inputs`、`outputs`、`groups`、`paths`、`match`）は、クラフトのレシピをIDで隠します。ほかのレシピはカテゴリーで隠されます。`types` には `minecraft:fuel` のようなIDを並べ、それぞれをレシピごと隠します。どの種類のIDをどのビューアーが受け付けるかは、キーの後の表で示します。読み込まれたプラグインが登録していないIDはログに記録され、カテゴリーは従来どおり表示されます                                                         |
| `add_items`        | アイテムリストに追加するアイテムスタック。アイテムIDに、任意で `{nbt}` を付けて書きます（例：`minecraft:diamond_sword{tier:2}`）。NBTはアイテムのデータになり、ゲームに対応するコンポーネントがないキーはカスタムデータとして残ります。JEIはアイテムごとに1つの項目を表示するため、プレーンなアイテムとカスタムデータだけが違うスタックは、そのアイテムの `subtypes` でキーを挙げた場合にのみ表示されます。不明なアイテムはログに記録されてスキップされます                               |
| `hide_items`       | アイテムリストから隠すアイテム。名前は無効化ファイルの `names` と同じように書き、`#name` でアイテムタグを指定します。アイテムはゲームに残ります                                                                                                                                                                                                                                                                                                                                           |
| `hide_fluids`      | JEIから隠す液体。`minecraft:lava` のような液体IDで指定します。名前空間のない名前は `minecraft` として読まれます。登録されていない液体の名前はログに記録されてスキップされます                                                                                                                                                                                                                                                                                                             |
| `subtypes`         | アイテムIDから、トップレベルのカスタムデータキーのリストへの対応を並べたもの。そのアイテムのスタックで、挙げたキーの値が違うものは、JEIで独自の項目と独自のレシピ検索を持ちます                                                                                                                                                                                                                                                                                                           |
| `catalysts`        | 各項目はJEIのカテゴリーIDを `category` に、そのカテゴリーの触媒として表示する `items` を持ちます。そのカテゴリーのレシピページにそれらが表示され、それらを検索するとカテゴリーが見つかります                                                                                                                                                                                                                                                                                              |
| `groups`           | 各項目は `id`、言語キーの `name`、`hide_items` と同じ書き方の `items` を持ちます。REIではアイテム一覧に折りたたみ可能な項目として表示されます。JEIとEMIにはアイテムグループのAPIがないため、グループを挙げたファイルはログに記録され、グループは表示されません                                                                                                                                                                                                                            |
| `remove_catalysts` | 各項目は `category` にJEIのカテゴリーIDを、`items` にそのカテゴリーの触媒から外すものを書きます。`minecraft:smelting` のようなビューアー自身のIDです。どのModが追加した触媒でも外れ、カテゴリーは残ります。名前の書き方は `hide_items` と同じです。どのプラグインも登録していないIDは何にも一致しません                                                                                                                                                                                   |
| `hide_info`        | 書き方は `hide_items` と同じです。挙げたアイテムのいずれかを載せている、JEIの情報カテゴリーの説明ページはすべて隠されます。どのModが追加したかは問いません                                                                                                                                                                                                                                                                                                                                |
| `category_order`   | カテゴリーIDを並べます。`minecraft:smelting` のようなビューアー自身のIDです。挙げたカテゴリーがその順番で先頭に来て、残りは従来の順番でその後ろに続きます。ファイルは読み込み順に重なります                                                                                                                                                                                                                                                                                               |
| `add_fluids`       | 材料一覧に追加する液体を液体IDで指定します。`minecraft:water` のように書き、1つにつき1000mBです。名前空間のない名前は `minecraft` として読まれます。登録されていない液体のIDはログに記録されてスキップされます                                                                                                                                                                                                                                                                            |
| `add_ingredients`  | 各項目は `type` と `entries` を持ちます。`type` はJEIの静的フィールドを `package.Class.FIELD` の形で書きます（例：`mezz.jei.api.constants.VanillaTypes.ITEM_STACK`）。REIやEMIでは `minecraft:item` や `minecraft:fluid` のような種類IDを書きます。`entries` はレジストリIDを並べ、接頭辞の場合は末尾に `*` を付けます。ビューアーのファイルが同じ読み込みで隠したものだけを戻し、ほかのModが隠したものは戻しません。種類もエントリーも見つからない場合はログに記録されてスキップされます |
| `hide_ingredients` | `add_ingredients` と同じ書き方です。一致する材料はビューアーから隠されます。材料はゲームの中に残ります。JEIの液体の種類は `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` で、各液体はそのIDを `minecraft:lava` のように書きます                                                                                                                                                                                                                                                        |

どのビューアーが何を読むかは次の表のとおりです。

| キー               | JEI                                             | REI                                                                                                                                                         | EMI                                                                                                                                      |
| ------------------ | ----------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `info`             | 対応                                            | 対応                                                                                                                                                        | 対応                                                                                                                                     |
| `hide_recipes`     | 対応。`types` にはJEIのカテゴリーIDを指定します | 対応。`types` にはレシピの種類IDまたはREIのカテゴリーIDを指定します。JEIのバニラのID（例：`minecraft:fuel`）は、REIの `minecraft:plugins/fuel` に当たります | 対応。対象はゲームのレシピマネージャーのレシピで、セレクターのキーまたは `types` で選びます。`types` にはEMIのカテゴリーIDも指定できます |
| `add_items`        | 対応                                            | 対応                                                                                                                                                        | 対応                                                                                                                                     |
| `hide_items`       | 対応                                            | 対応                                                                                                                                                        | 対応                                                                                                                                     |
| `hide_fluids`      | 対応                                            | 対応                                                                                                                                                        | 対応                                                                                                                                     |
| `subtypes`         | 対応                                            | 対応                                                                                                                                                        | 対応                                                                                                                                     |
| `catalysts`        | 対応                                            | 対応                                                                                                                                                        | 対応。`category` にはEMIのカテゴリーIDを指定します                                                                                       |
| `groups`           | 非対応                                          | 対応。折りたたみ可能な項目として表示されます                                                                                                                | 非対応。ログに記録されます                                                                                                               |
| `remove_catalysts` | はい                                            | はい                                                                                                                                                        | はい。すべてのプラグインの登録後に適用されるため、後から追加されたワークステーションは残ります                                           |
| `hide_info`        | はい                                            | はい                                                                                                                                                        | はい                                                                                                                                     |
| `category_order`   | はい                                            | はい。セッション中、REIのカテゴリー順の先頭に置かれます。REIが自身の設定へ保存するのは、REIが保存するときだけです                                           | はい                                                                                                                                     |
| `add_fluids`       | はい                                            | はい                                                                                                                                                        | はい                                                                                                                                     |
| `add_ingredients`  | `hide_ingredients` と同じ                       | `hide_ingredients` と同じ。同じエントリーを追加と隠すの両方で挙げた場合は追加が優先されます                                                                 | `hide_ingredients` と同じ                                                                                                                |
| `hide_ingredients` | はい                                            | はい。種類は `minecraft:item` か `minecraft:fluid`、またはREIのエントリー種類ID                                                                             | アイテムと液体ははい。ほかの種類はログに記録されてスキップされます                                                                       |

ファイルは、レシピビューアーの起動のたびに読み込まれるので、変更はビューアーを再起動した後に反映されます。

---

[目次](../../HOWTO.md#日本語) · [← 前へ](09-control-2.md) · [次へ →](11-reference.md)
