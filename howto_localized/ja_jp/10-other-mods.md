[目次](../../HOWTO.md#日本語) · [← 前へ](09-control-2.md) · [次へ →](11-reference.md)

# ほかのMod

## Universal Tweaks

*ほかのMod*

Universal Tweaksは、このModのバニラ調整のいくつかと重複します。重複する部分では、このModが引き下がり（そのたびに、スキップした内容を示すログが出力されます）、2つのModが同じメソッドを編集することを避けます。

| 重複する機能             | このModが引き下がる条件                   |
| ------------------------ | ----------------------------------------- |
| `promptLeafDecay`        | Universal Tweaksで`Fast Leaf Decay`が有効 |
| `lenientPaths`           | Universal Tweaksで`Lenient Paths`が有効   |
| `cactusMaxHeight`        | Universal Tweaksが導入されている          |
| `caneMaxHeight`          | Universal Tweaksが導入されている          |
| ネザーポータルからの帰還 | Universal Tweaksが導入されている          |

最初の2つは、Universal Tweaks自身のスイッチを`config/Universal Tweaks - Tweaks.cfg`から読み取るため、そちらで無効にすると、その役割はこのModに戻ります。高さの2つには読み取れるスイッチがなく、`Cactus Size`と`Sugar Cane Size`があるだけなので、このModはUniversal Tweaksが存在すれば常に引き下がり、高さはそちらで設定します。

**ネザーポータルからの帰還**:このModは、ネザーに入った場所を記録し、バニラの最寄りポータル検索の代わりに、そこへ戻します。Universal Tweaksには独自の処理があるため、導入されている場合はこの処理が完全にスキップされます。

**パックには一切影響しません。** 上記はすべて、Minecraft本来のサボテン、サトウキビ、葉、道、ポータルについての内容です。パックが定義したブロックは独自の挙動を持ち、`portals/*.json`のパックのポータルは、Universal Tweaksが一切認識しない別のシステムです。

## Mo' Villages

*ほかのMod*

Mo' Villagesは村のバイオームを追加し、村の素材を入れ替えます。どちらもパックで設定できます。Universal Tweaksとの重複とは異なり、ここではパックが最終的な決定権を持ちます。

| 重複する機能           | 動作                                                                                                                                                                          |
| ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 村の`structureSpacing` | Mo' Villagesは、このModが要求した後に、`villageDistance`から独自の間隔を設定します。パックが間隔を指定していた場合、このModはその値を元に戻し、ログに一度だけその旨を記します |
| `villageBlocks`        | Mo' Villagesはバイオームごとに村の素材を入れ替え、その入れ替えを最終のものとして扱います。パックのマップはその後に適用されるため、パックが優先されます                        |
| 村の`structureBiomes`  | Mo' Villagesは、ゲーム自身のリストに自分のバイオームを追加します。何が残るかは、引き続きパックのホワイトリストが決めます                                                      |

ここで有効にすべきものはありません。パックが間隔もブロックのマップも指定していなければ、Mo' Villagesは好きなように動作します。

両方が導入されている場合に知っておくべきことが2つあります。Mo' Villagesは`minTownSeparation`も設定しますが、1.12ではこれはまったく何もしません。このフィールドは一度書き込まれるだけで、ゲームもこのModも読み取りません。また、村のブロックは、`villageBlocks`が実行される前に、Mo' Villagesによってバイオームごとに決められます。そのため、元のブロックと、Mo' Villagesが入れ替えた後のブロックの両方をマップすれば、どちらの場合でも村を捕らえられます。たとえば`minecraft:cobblestone=...`と`minecraft:brick_block=...`を併せて指定します。

## CoFH World

*ほかのMod*

CoFH Worldを必要とするModは、これがなくてもロードされ、その要件は自動的に取り除かれます。ただし、そのAPIを実際に呼び出してクラッシュするModは例外です。

その場合、そのModの独自の生成は行われません。CoFH Worldが、そのModの`assets/<modid>/world/*.json`を読み取る役割を担っているからです。パックがそれを補うことが想定されています。

それができない場合は、`readCofhWorldFiles`がそれらのファイルをModのjarから直接読み取り、このModを通じて生成します。デフォルトは `false` で、本物のCoFH Worldが導入されている場合は引き下がり、その場合は通常どおり生成されます。何かを生成するすべてのCoFHのジェネレーターと分布は変換され、上記のシェイプとスプレッドに対応付けられます。シェイプはこのMod独自のジオメトリなので、湖や尖塔はまったく同じ見た目にはなりません。重み付きの構造物リスト、回転と鏡像のテーブル、無視ブロックのリスト、鍾乳石のテーパーはすべて引き継がれます。テーパーは数式ではなく形状で対応付けられるため、尖塔の輪郭は近いものの同一ではありません。

ファイルをパックに変換するのが、サポートされている方法であり、それらが生成する内容を変更する唯一の方法です。

## Lost Cities

*ほかのMod*

Lost Citiesはオーバーワールドのジェネレーターを独自のものに置き換えるため、通常のジェネレーターに組み込まれたものは、そのワールドでは機能しなくなります。Lost Citiesが導入されている場合にのみロードされる互換機能が、次の3つを引き継ぎます。

- `generatorOptions`は、都市の間と下の陸地の形を決めます。Lost Citiesが読み取るのはノイズ設定だけなので、地面の高さ、水面の高さ、洞窟、湖、構造物のスイッチは、Lost Cities独自のプロファイルから決まり、`seaLevel`はそのワールドでは何もしません。ログの要約にもその旨が記されます。`terrainWorldTypes`は、ほかのタイプと同じようにこれを制御し、`lostcities`として照合されます。
- ボイドワールドが機能します。すべてのバイオームを阻止したリストによるものも含みます。都市も陸地もなくなり、足場とスポーン地点はほかの場所と同じように動作します。
- パックのバイオームの`stoneBlock`は、Lost Citiesが持つすべての地形タイプ（通常、浮遊、宇宙、洞窟）で、その下の石を置き換えます。

都市そのものは、このModが変更するものではありません。都市の大きさや頻度、建物の素材、地面と水面の高さなど、すべては`config/lostcities`にあるLost Cities自身のプロファイルファイルで決まり、その建物のJSONも、同じ場所にある独自の`assets`設定を通じて処理されます。Lost Citiesのワールドを配布するパックは、ほかのModのコンフィグを同梱するのと同じように、それらのファイルも同梱します。

`worldType`を`lostcities`に設定すると、`biomesop`や`realistic`の場合と同じように、すべての新しいワールドがLost Citiesのワールドになります。タイプを強制すると、そのワールドが持っていたはずの設定は破棄されるため、ワールドはLost Citiesのデフォルトのプロファイルになります。それがどれかは、`config/lostcities/general.cfg`の`defaultProfile`が指定します。逆に、別のタイプを強制するパックは、Lost Citiesを選んだプレイヤーからそれを奪うことになるため、その選択を開けておきたいパックは、`worldTypeExceptions`に`lostcities`を追加します。

それ以外はもともとジェネレーターを経由せず、どこでも同じように機能します。パックのワールド生成、鉱石とバイオーム生成の阻止、構造物の間隔とスポナー、平らな岩盤、レトロジェン、事前生成、そして2つのチェストルートテーブルが、ほかと同じようにオーバーライドと注入の対象になります。

## Blast Plasterとの連携

*ほかのMod*

`<namespace>/blastplaster/*.json`

ファイル名は自由に付けられ、読み取られるのはフォルダーだけです。複数のファイルは重ね合わされます。

Blast Plaster（このModの依存関係）は、爆発後の挙動を扱います。クレーターをブロックごとに修復する、木を認識して伐採する、ドロップを制御するといったものです。単体では、1つのグローバルなコンフィグを読み取ります。パックから制御すると、**ディメンションごと**に応答し、パックがプレイヤーにコンフィグの編集を求める代わりに、判断そのものを同梱します。村の木の伐採も、その木のジオメトリを再利用するため、新しい道の上にある木は丸ごと倒れます。パックのファイルがなければ、Blast Plasterは単独で導入された場合とまったく同じように動作します。

ファイルの最上位に書いたキーはどこにでも適用され、`dimensions`ブロックはIDで指定した1つのディメンションについてそれらを上書きします。パックが名前を挙げないものは、Blast Plaster自身のコンフィグの値のままです。そのため、パックは気にかけるわずかな項目だけを設定し、残りには手を加えません。

すべてのキーを一度に示します。実際のファイルには、必要なものだけを書きます。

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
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
| `overrideBlocks`                                                                                            | true または false                    | `true`：穴の中に後から建築されたものを、修復が上書きします。`false`：修復は、そこに建築されたものをそのまま残します                                                                                                                                                                                                |
| `enableFakeTossedBlocks`                                                                                    | true または false                    | `true`：爆発から飛び散る破片が出ます。`false`：破片は飛び散りません                                                                                                                                                                                                                                                |
| `enableExplosionFlash`                                                                                      | true または false                    | `true`：爆発の瞬間の明るい閃光です。`false`：閃光は出ません                                                                                                                                                                                                                                                        |
| `explosionFlashDuration`、`explosionFlashLightLevel`、`explosionFlashParticleCount`、`explosionFlashPulses` | 数値                                 | 閃光が続く時間、その明るさ、放出するパーティクルの数、脈動する回数                                                                                                                                                                                                                                                 |
| `enableExplosionSmoke`                                                                                      | true または false                    | `true`：その後に立ち上る煙の柱です。`false`：煙は出ません                                                                                                                                                                                                                                                          |
| `explosionSmokeDuration`、`explosionSmokeParticleCount`                                                     | 数値                                 | 煙が残る時間と、その濃さ                                                                                                                                                                                                                                                                                           |
| `playerTNTAlwaysDrops`、`playerTNTDropFullBlocks`                                                           | true または false                    | `playerTNTAlwaysDrops` が `true`：プレイヤー自身のTNTは、爆発のモードにかかわらず、実際のアイテムをドロップしてブロックを取り除きます。`false`：モードに従います。`playerTNTDropFullBlocks` が `true`：それらのドロップは、シルクタッチのように完全なブロックになります。`false`：ブロック本来のドロップになります |
| `enableDropSuppression`、`dtSpecialDrops`                                                                   | true または false                    | `enableDropSuppression` が `true`：修復とトスのモードでは、爆発から余分なアイテム（種、棒、ツタ）が出ません。`false`：出ることがあります。`dtSpecialDrops` が `true`：Dynamic Treesのブロックは、木の素のログと棒をドロップします。`false`：Dynamic Trees本来のアイテムがドロップします                            |
| `preventMobDrops`                                                                                           | true または false                    | `true`：爆発で倒されたモブはドロップしません。`false`：それでもドロップします                                                                                                                                                                                                                                      |
| `blockConversions`                                                                                          | ルールのリスト                       | 爆発で吹き飛んだブロックが、元のまま戻る代わりに何に変わるか。建物は爆発のたびに1段ずつ崩れていきます                                                                                                                                                                                                              |

`blockConversions`は、爆発で吹き飛んだブロックが、元のまま戻る代わりに何に変わるかを決めます。ルールは`<source>=<result>[@chance]`の形で書きます。sourceはブロックID、メタ値付きのブロックID(`minecraft:log:1`)、または先頭に`#`を付けた鉱石辞書名です。resultはブロックID、メタ値付きのブロックID、または空間を空にする`nothing`です。chanceは0.0から1.0までで、デフォルトは1.0です。最初に一致したルールが優先されるので、具体的なルールを広いルールより上に書きます。すでにいずれかのルールの結果になっているブロックは、二度と変換されません。そのため、壁は爆発のたびに1段ずつ崩れ、完全に消えてしまうことはありません。

**完全にバニラの見た目にする:**`EJECT_DROPS`にし、`healFullTrees`、`enableFakeTossedBlocks`、`enableExplosionFlash`、`enableExplosionSmoke`、`preventMobDrops`、`playerTNTAlwaysDrops`をすべてオフにします。どのキーもディメンションごとに設定できます。

**バニラのクライアント**には、特に変わったものは見えません。閃光はブロックを設置する唯一の機能なので、`vanillaClients`が`true`に設定されている場合は強制的にオフになります。そのほかはすべて、通常のクライアントが理解できるパーティクルとアイテムです。

パックのキーではないもの:Blast Plasterのデバッグログと、原木と葉の対応付けです（木の識別は、ゲーム全体で一つの答えでなければなりません）。どちらもBlast Plaster自身のコンフィグに残ります。

## Tinkers' Construct の素材

*ほかのMod*

`<namespace>/tinker_materials/*.json`

ファイル名は自由に決められます。読まれるのはフォルダーだけで、複数のファイルは重なって読まれます。ファイルは Tinkers' Construct、またはそのAntique版に素材を追加します。Tinkers が読み込みを終える前にスタートアップで読まれるので、パーツ用の鋳型や、素材の流体から Tinkers が作る溶鉱炉のレシピにも含まれます。`requires` が満たされないファイルは読み飛ばされます。

```json
{
  "requires": ["tconstruct"],
  "materials": [
    {
      "id": "ruby",
      "color": "#E0115F",
      "head": { "durability": 300, "speed": 6.0, "attack": 3.0, "level": 2 },
      "handle": { "modifier": 1.1, "durability": 50 },
      "extra": { "durability": 80 },
      "bow": { "drawSpeed": 1.0, "range": 1.0, "damage": 0.0 },
      "traits": ["dense"],
      "ore": "ingotRuby",
      "fluid": "ruby"
    }
  ]
}
```

| キー       | 必須   | 値               | デフォルト | 説明                                                                                                                                        |
| ---------- | ------ | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | いいえ | テキストのリスト | なし       | 存在しなければならないMOD ID、パックの名前空間、または `config:` オプション                                                                 |
| `id`       | はい   | テキスト         | なし       | 素材のID。小文字で、空白を含まないものにします。Tinkers がすでに持つIDは、ログに記録されてスキップされます                                  |
| `color`    | いいえ | `#RRGGBB`        | 白         | ツールの描画での素材の色                                                                                                                    |
| `head`     | いいえ | オブジェクト     | なし       | ヘッドの性能: `durability`（既定値は100）、`speed`（1.0）、`attack`（1.0）、採掘レベルの `level`（0）。省くと、この素材はヘッドを作りません |
| `handle`   | いいえ | オブジェクト     | なし       | 柄の性能: `modifier`（耐久の倍率、1.0）と `durability`（0）。省くと、この素材は柄を作りません                                               |
| `extra`    | いいえ | オブジェクト     | なし       | 追加パーツの性能: `durability`（0）。省くと、この素材は追加パーツを作りません                                                               |
| `bow`      | いいえ | オブジェクト     | なし       | 弓の性能: `drawSpeed`（1.0）、`range`（1.0）、`damage`（0.0）。省くと、この素材は弓のパーツを作りません                                     |
| `traits`   | いいえ | テキストのリスト | なし       | 素材が既定で持つTinkers の特性のID。不明な特性はログに記録されてスキップされ、残りは適用されます                                            |
| `ore`      | いいえ | 鉱石辞書名       | なし       | 素材のインゴットのアイテムで、その表示にも使われます。`ingotRuby` のように完全な名前を書きます                                              |
| `fluid`    | いいえ | 流体名           | なし       | 素材を鋳造できるようにする登録済みの流体。登録されていない流体では、素材全体がスキップされます                                              |

素材の表示名は、パックの言語ファイルが与える言語キー `material.<id>` です。RDPL はインゴットの溶解レシピを追加しません。パーツの鋳造は、Tinkers が流体から直接作ります。流体は RDPL がファイルを読む前に登録されている必要があります。パックの流体はこの条件を満たしますが、まだ実行で確かめられていません。`vanillaClients` が `true` に設定されている場合は、ほかのゲームへの追加と同様に、ここでは何も登録されません。

## Mekanism の注入の種類

*ほかのMod*

`<namespace>/infusion_types/*.json`

ファイル名は自由に決められます。読まれるのはフォルダーだけで、複数のファイルは重なって読まれます。ファイルは Mekanism に注入の種類を追加します。注入の種類は Metallurgic Infuser が受け付ける種類で、アイテムを注入の供給元にすることもできます。種類はスタートアップ時、ブロックのテクスチャーがつなぎ合わされる前に登録されるので、アイコンはパックから特別な手順なしで拾われます。Mod 自身のレシピブリッジは、`infuse` と同じように名前で新しい種類に届きます。

```json
{
  "requires": ["mekanism"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| キー       | 必須   | 値                   | デフォルト | 説明                                                                                                                                                                                                |
| ---------- | ------ | -------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | いいえ | テキストのリスト     | なし       | 存在しなければならないMOD ID、パックの名前空間、または `config:` オプション                                                                                                                         |
| `name`     | はい   | テキスト             | なし       | 種類の名前。Mekanism がすでに持つ名前は、ログに記録されてスキップされます                                                                                                                           |
| `texture`  | はい   | リソースの場所       | なし       | アイコン。`textures/` の下のパスとして書きます。`mypack:blocks/infuse/sapphire` は `assets/mypack/textures/blocks/infuse/sapphire.png` で、縦横16ピクセルの画像です。クライアントだけが必要とします |
| `items`    | いいえ | オブジェクトのリスト | なし       | この注入として数えるアイテム。それぞれ `item`（ほかのパックのフォルダーと同じ書き方）と、1以上の `amount` を持ちます。不正なアイテムや個数はログに記録され、そのアイテムはスキップされます          |

種類の名前はゲーム内で言語キー `infuse.<name>` になり、パックの言語ファイルが与えます。サーバーにもこのファイルが必要です。保存された機械やアイテムは種類の名前を持っていて、Mekanism が読み込み時にその名前を引くためです。1つの種類のエラーはログに記録され、ほかの種類は止まりません。

## 墓Mod

*ほかのMod*

セットアップは不要です。`player_loot`のアイテムは、墓Modが読み取る前に、通常の死亡時ドロップに加えられます。そのため、インベントリとともに墓に入ります。Gravestone、GraveStone Mod、Corail Tombstone、そして死亡時のドロップリストを読み取るそのほかのModで機能します。エントリごとに、`dropLoose`はドロップリストを経由せず、アイテムを墓に入れる代わりに、倒した相手のために地面に置きます。キーと`dropLoose`の注意点は[プレイヤーのルート](04-crafting-loot-and-trade.md#プレイヤーのルート)を参照してください。

## JEIビューアーファイル

*ほかのMod*

`<namespace>/viewer/*.json`（RDPLのクライアント）

ファイル名は自由に決めてよく、読み込まれるのはフォルダーだけで、複数のファイルが重ねて読まれます。ビューアーファイルは、ゲームを変えずにJEIの表示を整えます。説明ページを追加し、アイテム、液体、レシピ、カテゴリ全体を隠し、アイテムスタックを追加し、同じアイテムのバリエーションを見分け、触媒を指定します。JEIがなければ何もしません。Had Enough ItemsはJEIのプラグインを読むため、このファイルも読み込みます。

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ]
}
```

| キー           | 役割                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | すべてのパックファイルと同じく、存在しなければならないMod、名前空間、または `config:` の選択肢                                                                                                                                                                                                                                                                                                                                                      |
| `info`         | 各項目は `items` と `text` を持ちます。`text` は言語キーで、ページを描くときにパックの `assets/<namespace>/lang` から翻訳されます。`#name` と書いたアイテムは、その鉱石辞書名のすべてのアイテムを指します                                                                                                                                                                                                                                           |
| `hide_recipes` | レシピセレクターのキー（`names`、`namespaces`、`regex`、`inputs`、`outputs`、`groups`、`match`）は、IDによってクラフトレシピを隠します。JEIが持つIDはクラフトレシピのものだけなので、ほかのレシピはそのカテゴリによって隠されます。この行の `types` は `minecraft.fuel` のようなJEIのカテゴリIDを並べ、そのカテゴリのレシピをまとめて隠します。読み込み済みのどのプラグインも登録していないIDはログに記録され、そのカテゴリは従来どおり表示されます |
| `add_items`    | アイテムIDと、省略可能な `{nbt}` で書くアイテムスタックです（例：`minecraft:diamond_sword{tier:2}`）。JEIのアイテム一覧に追加されます。JEIはアイテムごとに1つのエントリを表示するため、通常のアイテムとNBTだけが異なるスタックは、そのアイテムに対して `subtypes` がそのNBTキーを挙げている場合にのみ表示されます。不明なアイテムはログに記録され、読み飛ばされます                                                                                 |
| `hide_items`   | アイテム一覧から隠すアイテムです。名前は無効化ファイルの `names` と同じ書き方で、`#name` で鉱石辞書名を指定できます。アイテムはゲームの中に残ります                                                                                                                                                                                                                                                                                                 |
| `hide_fluids`  | JEIから隠す液体を、`lava` のような液体名で指定します。登録されていない液体名はログに記録され、読み飛ばされます                                                                                                                                                                                                                                                                                                                                      |
| `subtypes`     | アイテムIDから、トップレベルのNBTキーのリストへのオブジェクトです。そのアイテムのスタックのうち、挙げたキーの値が異なるものは、それぞれ別のエントリになり、JEIでのレシピ検索も別々に行われます                                                                                                                                                                                                                                                      |
| `catalysts`    | 各項目はJEIのカテゴリIDの `category` と、そのカテゴリの触媒として表示される `items` を指定します。そのカテゴリのレシピページに触媒が表示され、それらのアイテムを検索するとカテゴリが見つかります                                                                                                                                                                                                                                                    |
| `groups`       | JEIにはアイテムグループのAPIがないため、それを並べたファイルは再読み込みごとに一度ログに記録され、グループは表示されません                                                                                                                                                                                                                                                                                                                          |

ファイルは `/rdpl reload` で読み直されます。JEIはリソースの再読み込みのたびに再起動するので、F3+Tでも読み直されます。

---

[目次](../../HOWTO.md#日本語) · [← 前へ](09-control-2.md) · [次へ →](11-reference.md)
