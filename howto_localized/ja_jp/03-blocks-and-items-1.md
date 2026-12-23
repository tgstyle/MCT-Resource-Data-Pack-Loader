[目次](../../HOWTO.md#日本語) · [← 前へ](02-how-packs-work.md) · [次へ →](03-blocks-and-items-2.md)

# ブロックとアイテム

## ブロック

*ブロックとアイテム*

`<namespace>/blocks/*.json`

`variants` 内の各キーが、パックの名前空間で登録される1つのブロックです。`ruby_ore` と `deep_ruby_ore` を含むファイルは `mypack:ruby_ore` と `mypack:deep_ruby_ore` を登録し、`variants` の外にファイルが書くすべての設定を共有します。ファイル自身の名前はグループ分けにすぎません。

すべてのキーを一度に示します。実際のファイルには必要なものだけを書きます。特定の種類向けと記されたキーは、その種類だけが読みます。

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

### 種類

*ブロック*

| 種類         | 得られるもの                                                                                                                                                                                                                   |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`      | 通常のブロック。`type` がないときに使われます                                                                                                                                                                                  |
| `ore`        | 自分自身ではないものをドロップし、幸運とシルクタッチに対応します                                                                                                                                                               |
| `falling`    | 砂や砂利のように落下します                                                                                                                                                                                                     |
| `slab`       | 下側、上側、ダブルがあり、手に持ったまま2つを重ねると合わさります                                                                                                                                                              |
| `stairs`     | 角や斜面を自動で処理します                                                                                                                                                                                                     |
| `fence`      | 隣のブロックや、ほかのModのフェンスと接続します                                                                                                                                                                                |
| `pane`       | ガラス板のように接続します                                                                                                                                                                                                     |
| `wall`       | 丸石の壁のように接続し、柱の形があります                                                                                                                                                                                       |
| `door`       | 高さ2ブロックで、手でも開閉でき、レッドストーンにも反応します                                                                                                                                                                  |
| `trapdoor`   | ブロックの上側または下側に付くヒンジ付きの扉で、手でもレッドストーンでも開閉します                                                                                                                                             |
| `fence_gate` | フェンスの列に置くゲートで、手でもレッドストーンでも開閉し、壁に接する所では低くなります                                                                                                                                       |
| `banner`     | 支柱に立てる、または壁に掛ける旗。立てた向きは16方向で、自作のデザインを描けます                                                                                                                                               |
| `ladder`     | 登れるブロックで、壁に設置します                                                                                                                                                                                               |
| `torch`      | 壁と床に設置でき、パーティクルが出ます。バリアントの `light` をそのまま放つので、`0` の松明は光りません                                                                                                                        |
| `portway`    | 使ったプレイヤーの地点リストに自分を追加し、その中のどこへでも移動できるメニューを開くブロック。制限、コスト、ゲートを設定できる。高さは1または2ブロックで、プレイヤーのほうを向かせることもできる。ブロックエンティティを持つ |
| `bell`       | ゲームの村にある鐘と同じ鐘です。側面を使う、レッドストーン、飛び道具の命中のいずれかで鳴り、枠の中で揺れて、近くの襲撃者を発光させます。ブロックステートに向きと吊り下げ方を持ちます                                           |
| `log`        | 設置した面に合わせて回転し、`minecraft:logs` タグを持つので、木の伐採やBlast Plasterが幹として扱います                                                                                                                         |
| `pillar`     | `log` と同じく設置した面に合わせて回転しますが、`minecraft:logs` タグは持たないので、木の伐採やBlast Plasterは対象にしません                                                                                                   |
| `carpet`     | 1ブロックの16分の1の高さの薄い層で、通常のカーペットと同じです。空中には置けず、下のブロックがなくなると壊れてドロップします                                                                                                   |
| `leaves`     | 枯れ、ハサミで刈れ、色が付き、苗木をドロップし、`minecraft:leaves` タグを持ちます。`opaque` のままだと、高速描画の葉のように不透明に描かれます。透けて見せるには `"opaque": false` を設定します                                |
| `sapling`    | 木、または自作の構造物に成長します                                                                                                                                                                                             |
| `crop`       | 段階を踏んで成長し、種と収穫物をドロップします。ファイルで指定しなかったほうは、小麦の種か小麦になります。`tall` を付けると、複数ブロックの高さになります                                                                      |
| `flower`     | 土の上に立つ、1ブロックの植物。`tall` を付けると、複数ブロックの高さになり、丸ごと設置されます                                                                                                                                 |
| `cane`       | サトウキビやサボテンのように、柱状に上へ伸びます                                                                                                                                                                               |
| `vine`       | ブロックの側面を登ったり垂れ下がったりします。`growth` があれば `maxHeight` まで下へ伸び、`spread` があれば隣の壁へ横に広がります。なければ置いたままです                                                                      |
| `portal`     | 入ったものを別のディメンションへ送ります                                                                                                                                                                                       |
| `container`  | プレイヤーが開ける任意の大きさのインベントリを持ち、初めて開いたときに戦利品テーブルから中身を満たせます。通常のブロックとしても、チェストとしても描画でき、パックが選べます。`container` の指定がなければ、9列3行です         |

### ファイルのキー

*ブロック*

| キー                            | 必須                                                | 値                                                         | デフォルト                                                                                         | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------- | --------------------------------------------------- | ---------------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | はい（`compressable` が `of` を指定する場合を除く） | バリアント名からバリアントへのオブジェクト                 |                                                                                                    | エントリごとに1つのブロック。キーがそのレジストリ名で、ブロックステート、モデル、テクスチャ、言語キーの名前にもなります                                                                                                                                                                                                                                                                                                                                           |
| `type`                          | いいえ                                              | 上記の種類のいずれか                                       | `basic`                                                                                            | ブロックがどの形になるか                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `material`                      | いいえ                                              | [ブロックのマテリアル](11-reference.md#値の一覧)のいずれか | `rock`; `banner`: `wood`                                                                           | ブロックは、そのマテリアルが1.12.2で行っていた動作をします。素手で壊したときに何かをドロップするか、ピストンがどう扱うか、溶岩で燃えるか、流れる液体に押し流されるか、置いたブロックに置き換えられるか、などです。`log` は常に `wood`、`leaves` は常に `leaves`、`vine` は `vine`、`torch` と `ladder` は `circuits`、`crop` は `plants` で、`stairs` と `wall` は `modelBlock` と同じように動作します                                                            |
| `soundType`                     | いいえ                                              | [サウンドタイプ](11-reference.md#値の一覧)のいずれか       | `stone`。`log` は `wood`、`leaves` と `crop` は `plant`、`stairs` と `wall` は `modelBlock` のもの | 足音、破壊、設置                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `mapColor`                      | いいえ                                              | [マップの色](11-reference.md#値の一覧)のいずれか           | マテリアルによる                                                                                   | マップ上での見え方                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `harvestTool`                   | いいえ                                              | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                 | `pickaxe`                                                                                          | 採掘できるツール。ゲームの `mineable` タグに自動で書き込まれます。`sword` は `resourcedatapackloader:mineable/sword` に入り、パック独自の `sword` ツールがこれを採掘します。ドロップについては、ツールを必要とするマテリアルでのみ意味を持ちます。1.12.2と同じく、ツルハシは `rock`、`iron`、`anvil` も、斧は `wood`、`plants`、`vine` も全速力で採掘します。`shears` など、それ以外の名前はログに記録され、除外されます                                          |
| `harvestToolLevel`              | いいえ                                              | 0〜4                                                       | `0`                                                                                                | 0は木、1は石、2は鉄、3はダイヤモンド、4はネザライトで、`needs_*_tool` タグに自動で書き込まれます。`basic`、`ore`、`container`、`portal`、`fence`、`pane`、`log`、`falling`、`slab`、`wall` のブロックはこれを無視し、1.12.2と同じようにバリアントの `harvestLevel` を取ります                                                                                                                                                                                     |
| `silkHarvest`                   | いいえ                                              | 真偽値                                                     | `true`                                                                                             | `true` のとき、シルクタッチでブロック自体が手に入ります。`false` のときは、シルクタッチなしと同じようにドロップします                                                                                                                                                                                                                                                                                                                                             |
| `opensWith`                     | いいえ                                              | アイテムID                                                 | なし                                                                                               | ブロックを鍵付きの箱にします。壊すとブロック自体をドロップし、指定したアイテムで右クリックすると、1つ消費してそのブロックの破壊サウンドを鳴らし、バリアントの `drops` リストを払い出してブロックを取り除きます。ほかのクリックでは、アクションバーに言語ファイルの `block.<pack>.<block>.locked` の1行が表示されます                                                                                                                                              |
| `openSound`                     | いいえ                                              | サウンド名                                                 | 破壊サウンド                                                                                       | 鍵付きの箱が、開いたときに破壊サウンドの代わりに鳴らすサウンド。1.12.2の名前も引き続き読めます。[サウンド名](11-reference.md#値の一覧)を参照                                                                                                                                                                                                                                                                                                                      |
| `expDrop`                       | いいえ                                              | `min` と `max` を持つオブジェクト                          | なし                                                                                               | プレイヤーがブロックを壊したとき、または経験値を集めるパックのモブが掘ったときに落ちる経験値。ピストン、水、爆発では落ちません。シルクタッチで取り除かれるのは、`silkHarvest` が `true` の場合だけです                                                                                                                                                                                                                                                            |
| `creativeTab`                   | いいえ                                              | タブ名                                                     | なし                                                                                               | 表示されるタブ。[クリエイティブタブ](03-blocks-and-items-2.md#クリエイティブタブ)を参照                                                                                                                                                                                                                                                                                                                                                                           |
| `renderLayer`                   | いいえ                                              | `solid`, `cutout`, `cutout_mipped`, `translucent`          | 種類に応じる                                                                                       | 描画のしかた。デフォルトは、`pane` と `leaves` が `cutout_mipped`、`sapling`、`flower`、`crop`、`cane`、`vine`、`ladder`、`torch`、`door`、`trapdoor`、`bell` が `cutout`、`portal` が `translucent`、それ以外は `solid` です（`opaque` が false なら `cutout`）。自分で用意したモデルにも適用され、指定した値が優先されます                                                                                                                                      |
| `opaque`                        | いいえ                                              | 真偽値                                                     | `true`                                                                                             | `true` のとき視線と光を完全に遮り、`false` のときは遮りません。チェストモデルのコンテナではデフォルトが `false` です。`sapling`、`flower`、`crop`、`cane`、`vine` も同様です                                                                                                                                                                                                                                                                                      |
| `fullCube`                      | いいえ                                              | 真偽値                                                     | `opaque` と同じ                                                                                    | `true` のとき空間全体を満たし、`false` のときは満たしません                                                                                                                                                                                                                                                                                                                                                                                                       |
| `lightOpacity`                  | いいえ                                              | 0〜255                                                     | 不透明なら `255`、それ以外は `0`                                                                   | 吸収する光の量。15以上ですべてを止め、`0` なら日光がそのまま通ります。`slab` はゲーム本来の値を保ち、チェストモデルのコンテナは光を通します                                                                                                                                                                                                                                                                                                                       |
| `slipperiness`                  | いいえ                                              | 小数                                                       | `0.6`                                                                                              | 氷は `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `flammability`                  | いいえ                                              | 整数                                                       | `0`                                                                                                | 火にどれだけ燃やされやすいか                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fireSpread`                    | いいえ                                              | 整数                                                       | `0`                                                                                                | 火がそこからどれだけ広がりやすいか                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enchantPower`                  | いいえ                                              | 0〜15                                                      | `0`                                                                                                | このブロックが、本棚と同じようにエンチャントテーブルの周囲の輪に置かれたときに、テーブルの力にどれだけ加わるか。本棚は `1` です。テーブルが読み取る力は全部で最大15です                                                                                                                                                                                                                                                                                           |
| `explosionResistanceDivisor`    | いいえ                                              | 小数                                                       | `1.0`                                                                                              | 爆発に対する各バリアントの `resistance` を割る値                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `modelBlock`                    | いいえ                                              | ブロック名                                                 | `minecraft:stone`                                                                                  | 自分のテクスチャもモデルも同梱しないときに、モデルを借りるブロック                                                                                                                                                                                                                                                                                                                                                                                                |
| `itemModel`                     | いいえ                                              | `state`, `item`                                            | `state`                                                                                            | `state` はブロックステートに従い、`item` は自分のファイル `models/item/<name>.json` を探します                                                                                                                                                                                                                                                                                                                                                                    |
| `tint`                          | いいえ                                              | `biome`, `none`、または16進カラー                          | なし                                                                                               | 表示するには、モデルに `tintindex` が必要です                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `plantTypes`                    | いいえ                                              | [植物の種類](11-reference.md#値の一覧)のリスト             | なし                                                                                               | その上に植えられるもの                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `needsOxygen`                   | いいえ                                              | `true`, `false`                                            | `true`                                                                                             | デフォルトは true。false にすると、酸素のない Ad Astra の惑星でもこのブロックが枯れずに残る                                                                                                                                                                                                                                                                                                                                                                       |
| `behavesAs`                     | いいえ                                              | `till`, `path`, `bush`, `animals` のリスト                 | なし                                                                                               | 身に付けるバニラの動作                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `blocksSpawns`                  | いいえ                                              | `radius`、`mobs`、`entities` を持つオブジェクト            | なし                                                                                               | このブロックから `radius` 以内で自然発生するモブを止めます。[スポーンと天候の防護](#スポーンと天候の防護) を参照                                                                                                                                                                                                                                                                                                                                                  |
| `blocksWeather`                 | いいえ                                              | `radius` を持つオブジェクト                                | なし                                                                                               | このブロックから `radius` 以内の柱の上で雨と雪を止めます。[スポーンと天候の防護](#スポーンと天候の防護) を参照                                                                                                                                                                                                                                                                                                                                                    |
| `bounds`                        | いいえ                                              | 0〜1の数値6つのリスト                                      | フルブロック                                                                                       | `[x1, y1, z1, x2, y2, z2]` の形で、狙ったときの輪郭になり、`collision` が独自に指定しない限り当たり判定の箱にもなります                                                                                                                                                                                                                                                                                                                                           |
| `collision`                     | いいえ                                              | `false`、または0から1の6つの数値のリスト                   | ブロック自身の形                                                                                   | エンティティがぶつかって立つ範囲で、`[x1, y1, z1, x2, y2, z2]` と書きます。`false` のときはすり抜けます。不正なボックスや値はログに残り、無視されます                                                                                                                                                                                                                                                                                                             |
| `speedFactor`                   | いいえ                                              | 0以上の数値                                                | `1`                                                                                                | エンティティがブロック上にいる間、毎ティックの速度にこの値を掛けます。`1` より小さいと遅くなり、大きいと速くなります                                                                                                                                                                                                                                                                                                                                              |
| `jumpFactor`                    | いいえ                                              | 0以上の数値                                                | `1`                                                                                                | このブロックから跳ぶモブやプレイヤーのジャンプ力に掛けます。`0` でジャンプできなくなります。スライムと乗馬の馬は影響を受けません                                                                                                                                                                                                                                                                                                                                  |
| `requires`                      | いいえ                                              | Mod IDまたはパックの名前空間のリスト                       | なし                                                                                               | すべてが揃っていない場合、ファイルはスキップされます                                                                                                                                                                                                                                                                                                                                                                                                              |
| `particle`                      | 松明のみ                                            | `none`, `flame`, `colored`                                 | `flame`                                                                                            | 松明の上に出るパーティクル                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `particleColor`                 | 松明のみ                                            | 16進カラー                                                 | `FFFFFF`                                                                                           | `particle` が `colored` のときに使われます                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `smoke`                         | 松明のみ                                            | 真偽値                                                     | `true`                                                                                             | `true` のとき煙を出し、`false` のときは出しません                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `leafSapling`                   | 葉のみ                                              | ブロック名                                                 | なし                                                                                               | 葉がドロップする苗木                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `leafSaplingChance`             | 葉のみ                                              | 整数                                                       | `5`                                                                                                | 葉を壊したときに苗木をドロップする確率（パーセント、0〜100）。高いほど頻繁にドロップし、幸運のレベルごとに2加わります                                                                                                                                                                                                                                                                                                                                             |
| `seed`                          | 作物のみ                                            | アイテム名                                                 | `minecraft:wheat_seeds`                                                                            | それを植えるアイテム、および未熟な作物がドロップするもの                                                                                                                                                                                                                                                                                                                                                                                                          |
| `produce`                       | 作物のみ                                            | アイテム名                                                 | `minecraft:wheat`                                                                                  | 収穫で得られるもの                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `maxAge`                        | 作物のみ                                            | 整数                                                       | `7`                                                                                                | 成長段階の数                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `growth`                        | 植物のみ                                            | オブジェクト                                               | なし                                                                                               | [成長](#成長)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tall`                          | 作物、花                                            | オブジェクト                                               | なし                                                                                               | 複数ブロックの高さになります。[背の高い植物](#背の高い植物)を参照                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sapling`                       | 苗木のみ                                            | オブジェクト                                               | なし                                                                                               | [苗木](#苗木)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `portal`                        | ポータルのみ                                        | オブジェクト                                               | なし                                                                                               | [ポータルとゲート](06-the-world-1.md#ポータルとゲート)を参照                                                                                                                                                                                                                                                                                                                                                                                                      |
| `container`                     | コンテナのみ                                        | オブジェクト                                               | なし                                                                                               | [コンテナ](#コンテナ)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portway`                       | ポートウェイのみ                                    | オブジェクト                                               | なし                                                                                               | [ポートウェイ](#ポートウェイ)を参照                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `bell`                          | 鐘のみ                                              | オブジェクト                                               | なし                                                                                               | [鐘](#鐘)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tagged`                        | いいえ                                              | `true` または `false`                                      | `true`                                                                                             | `log` 専用です。`false` にすると、そのブロックは `minecraft:logs` タグに入りません。`pillar` がこの状態です                                                                                                                                                                                                                                                                                                                                                       |
| `weight`                        | いいえ                                              | 0以上の数値                                                | なし                                                                                               | ブロックのアイテムの持ち運びの重さ。単位は重さのファイルのものです。すべての重さのファイルのエントリより優先されます。[アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)を参照                                                                                                                                                                                                                                                                        |
| `contactDamage`                 | いいえ                                              | オブジェクト                                               | なし                                                                                               | 普通のマグマと同じく、ブロックの上に立つ生き物にダメージを与えます。`every` tick ごと（`20`、1以上）に、`damageType`（`hot_floor`）で `amount` のダメージ（`1.0`、0以上）を与えます。液体は代わりに `creatures` のキーを使います                                                                                                                                                                                                                                  |
| `contactDamage.skipsFireImmune` | いいえ                                              | 真偽値                                                     | `true`                                                                                             | `true` なら火に耐性のある生き物はダメージを受けません。`false` なら受けます                                                                                                                                                                                                                                                                                                                                                                                       |
| `contactDamage.sneakSafe`       | いいえ                                              | 真偽値                                                     | `false`                                                                                            | `true` ならスニーク中のプレイヤーはダメージを受けません。`false` なら受けます                                                                                                                                                                                                                                                                                                                                                                                     |
| `randomTick`                    | いいえ                                              | オブジェクト                                               | なし                                                                                               | ブロックが自身のランダムティックで別のブロックに変わります。`becomes` は変わった後のブロック状態（必須）、`chance` はランダムティックごとの確率（`0`〜`1`、デフォルト `1`）、`sound` は変わるときにブロックで鳴る音（デフォルトはなし）です。ワールドの `randomTickSpeed` は 0 より大きい必要があります。普通のブロックとそれを元にした種類に効き、植物、流体、独自のティックを持つほかの種類には効きません。`spreadsOnto` のあるブロックは今までどおり広がります |
| `detector`                      | いいえ                                              | 名前（例 `gate_sensor`）                                   | なし                                                                                               | ブロックがレッドストーンの変化を報告するようにします。`powered` ブロックステートを持ち、レッドストーンの電力が届いたり離れたりするたびにオンとオフが切り替わり、`detector_change` イベントを発火します。`basic`、`ore`、`container` のブロックにだけ効きます。それ以外では RDPL がエラーをログに残し、`detector` を無視します                                                                                                                                     |
| `detectorOnPlace`               | いいえ                                              | 真偽値                                                     | `false`                                                                                            | `detector` があるときのみ。`true`：ブロックを置いたとき、電力の有無にかかわらず `detector_change` も発火します。`false`：あとで電力が変化したときのみ発火します                                                                                                                                                                                                                                                                                                   |

`detector` を持つブロックは、レッドストーンの変化をスクリプトに報告し、[`detector_change` イベント](09-control-1.md#スクリプトイベント)として届けます。その `powered` ブロックステートはワールドと一緒に保存されるため、再起動しても失われません。どちらの状態も、ブロックステートファイルがすでに指定しているバリアントで描画され、モデルは両方で同じなので、ブロックステートに `powered` のバリアントは必要ありません。ブロックの隣でレッドストーンの電力が来ている場合は、`detectorOnPlace` が `true` でない限り、発火せずに powered として記録されます。すでに置かれているブロックに `detector` を足すと、電力なしで読み込まれ、次の隣接ブロックの更新で報告します。パックから `detector` を取り除くと、すべての検出器は `powered` ブロックステートを持たない普通のブロックとして読み込まれます。

### 圧縮レイヤー

*ブロック*

`compressable` は、ブロックファイルの最初のバリアントの上にレイヤーを積み重ねます。そのバリアントがレイヤー 0 になり、1 つのファイルにつき 1 セットだけ作られます。レイヤー n は、それ自身のブロック `<name>_compressed_<n>` になります（n は 1〜20）。硬度と爆発耐性はレイヤーごとに増え、各レイヤーは自身をドロップし、ツールと音は元のブロックから受け継ぎます。

各レイヤーには、アイテムとブロックのタグ `c:compressed/<name>/<n>x` も付き、ひとつ下のレイヤーより暗く、枠が大きくなるテクスチャを使います。燃えるベースのブロックでは、各レイヤーの燃焼時間が下のレイヤーの 10 倍になります。燃焼時間は 2147483647 で止まります。

`container` のブロック、または `detector` を持つブロックは、レイヤーがどちらも持たない普通のブロックなので、ベースにはできません。RDPLはエラーをログに記録し、そのブロックのレイヤーは作りません。

ブロックを持たないファイルは、代わりに `item` を使ってアイテムを圧縮できます。その場合、レイヤー 0 は RDPL が作るブロック `<name>_compressed_0` になり、アイテム 9 個でクラフトでき、9 個にクラフトし直せます。テクスチャはそのアイテム自身のもので、アイテムの色の背景の上に暗くして描かれます。Additional Compression と同じく、レイヤー 0 の硬度は 6 で、燃焼時間はアイテム 1 個の 10 倍になり、タグはレイヤー 0 で `1x` から始まります。

レイヤーを自分で描くには、RDPL が描く場所に PNG を置きます: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`。`<namespace>` はファイルの名前空間、`<n>` はレイヤー番号です。RDPL が描くのは、パックに含まれないレイヤーだけなので、1 つのレイヤーだけでも全部でも差し替えられます。RDPL の暗くする処理と枠はそのままに別の画像から始めたい場合は、代わりにファイルに `texture` を指定してください。すべてのレイヤーがそこから作られます。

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

| キー      | 必須                                | 値                                  | デフォルト                 | 説明                                                                                                                                                                                                                                                                                                                        |
| --------- | ----------------------------------- | ----------------------------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | はい                                | 1〜20                               |                            | レイヤー 0 の上に作るレイヤーの数。後で減らしても、配置済みのブロックは残ります。削除されたレイヤーの ID は、残っている最上位のレイヤーとして読まれます                                                                                                                                                                     |
| `of`      | `variants` と `item` がない場合のみ | `id`（例: `minecraft:cobblestone`） | なし                       | `variants` のないファイルで圧縮するブロック。他の Mod のブロック、バニラのブロック、またはパックが定義するブロックです                                                                                                                                                                                                      |
| `item`    | `variants` と `of` がない場合のみ   | `id`（例: `minecraft:flint`）       | なし                       | `variants` のないファイルで圧縮するアイテム。他の Mod のアイテムやバニラのアイテムです。レイヤー 0 は、そのアイテム 9 個から作られる RDPL のブロックです                                                                                                                                                                    |
| `texture` | いいえ                              | テクスチャのパス                    | ベースのモデルのテクスチャ | レイヤーを作る元になるテクスチャ。ベースまたはアイテムのモデルから RDPL が読むテクスチャの代わりに使われます                                                                                                                                                                                                                |
| `recipes` | いいえ                              | 真偽値                              | `true`                     | `true` のとき、レシピ `<name>_compress_<n>` と `<name>_decompress_<n>` を追加します。レイヤー n-1 の 9 個を 3x3 に並べるとレイヤー n の 1 個になり、その逆もできます。`item` の場合は `_compress_0` と `_decompress_0` が、アイテム 9 個をレイヤー 0 に変換し、その逆も行います。`false` のときは、どちらの組も追加しません |

### バリアントのキー

*ブロック*

| キー            | 必須         | 値                                     | デフォルト         | 説明                                                                                                                                                                                                      |
| --------------- | ------------ | -------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | いいえ       | 小数                                   | `1.0`              | 壊すのにかかる時間。黒曜石は `50`、`-1` は破壊不可                                                                                                                                                        |
| `resistance`    | いいえ       | 小数                                   | `5.0`              | 1.12.2が読むとおりの爆風耐性。ブロックは値の5分の3を保つので、`10` で石の `6` になります                                                                                                                  |
| `light`         | いいえ       | 0〜15                                  | `0`                | 放つ光                                                                                                                                                                                                    |
| `harvestLevel`  | いいえ       | 0〜4                                   | `0`                | `basic`、`ore`、`container`、`portal`、`fence`、`pane`、`log`、`falling`、`slab`、`wall` のブロックのツールの段階で、ファイルの `harvestToolLevel` の代わりになります。ほかの種類はファイルの値に従います |
| `rarity`        | いいえ       | `common`, `uncommon`, `rare`, `epic`   | `common`           | ツールチップでの名前の色                                                                                                                                                                                  |
| `maxSize`       | いいえ       | 1〜64                                  | `64`               | スタックサイズ                                                                                                                                                                                            |
| `tags`          | いいえ       | タグIDのリスト                         | なし               | このバリアントが書き込まれるブロックタグとアイテムタグ。1.20.1では `forge:ores/ruby`、1.21.1では `c:ores/ruby` のようなものです。タグファイルは自動で生成されます                                         |
| `drops`         | いいえ       | ドロップのリスト                       | 自分自身をドロップ | 壊したときに得られるもの                                                                                                                                                                                  |
| `contactDamage` | いいえ       | オブジェクト                           | ファイルのもの     | このバリアントでファイルの `contactDamage` を置き換えます。`{ "amount": 0 }` で無効になります                                                                                                             |
| `container`     | いいえ       | `rows` と `columns` を持つオブジェクト | ファイルの値       | コンテナブロックで、このバリアント自身のサイズ。[コンテナ](#コンテナ)を参照                                                                                                                               |
| `portal`        | ポータルのみ | オブジェクト                           | ファイルのもの     | このバリアント独自のポータルで、ファイルのものの代わりになります。[ポータルとゲート](06-the-world-1.md#ポータルとゲート)と同じ書き方です。ファイル自身にも1つ必要です                                     |

**名前は変更できません。** バリアントのキーは、それを含むすべてのセーブ済みワールドに書き込まれます。あとで名前を変えると、[レジストリ名の変更](02-how-packs-work.md#レジストリ名の変更)が旧名を新名に対応させていない限り、置かれたブロックは空気になります。1つのファイルに好きなだけバリアントを入れられ、それぞれが独立したブロックです。1.12.2のパックの `meta` キーは、ログに注記を残して無視されます。

### ドロップ

*ブロック*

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

| キー          | 必須         | 値                         | デフォルト                                  | 説明                                                                                                                                                                                                                                               |
| ------------- | ------------ | -------------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | どちらか一方 | ブロック名またはアイテム名 |                                             | ドロップするもの                                                                                                                                                                                                                                   |
| `entity`      | どちらか一方 | エンティティ名             |                                             | ブロックが壊れたとき、アイテムの代わりに放たれるエンティティ                                                                                                                                                                                       |
| `amount`      | いいえ       | 整数または範囲             | `1`                                         | 個数                                                                                                                                                                                                                                               |
| `chance`      | いいえ       | 0〜100                     | `100`。`guaranteed` が `false` の場合は `0` | ドロップが発生する確率                                                                                                                                                                                                                             |
| `weight`      | いいえ       | 整数                       | `0`                                         | 0より大きいと、ちょうど1つだけをドロップするプールに加わります。詳しくは下記を参照                                                                                                                                                                 |
| `bonusChance` | いいえ       | 整数のリスト               | なし                                        | 幸運のレベルごとのパーセント確率のリスト。幸運なしから始めて、レベルごとに1要素。それぞれは、ドロップがもう一度、同じ量だけ出る確率で、`chance`と同じ抽選で判定されるため、追加は1回までです。最後の要素は、それより高い幸運のレベルにも使われます |
| `guaranteed`  | いいえ       | 真偽値                     | `true`                                      | `chance` の旧式の省略形。`true` なら `100`、`false` なら `0`                                                                                                                                                                                       |

`weight` のないエントリはそれぞれ単独で判定されるため、3つあるブロックは、3つともドロップすることも、1つもドロップしないこともあります。エントリに `weight` を付けると独立ではなくなり、1つのプールを作ります。ブロックが壊れるたびにプールからちょうど1つが選ばれ、確率は重みの比に比例します。上の例ではダイヤモンドとエメラルドが1対4でプールを共有しているため、どちらか一方は必ず出て、5回に4回はエメラルドです。ルビーと石炭は個別に判定され、シルバーフィッシュはさらに別扱いです。アイテムとエンティティは別々のプールになるので、重み付きのアイテムと重み付きのエンティティは競合しません。

`entity` を指定したエントリは、ブロックのあった場所でランダムな向きにそのエンティティを放ちます。モブにはその場の難易度に応じた通常のスポーン処理が適用されるので、本来持つはずの装備と効果を付けて現れます。`amount` が数、`chance` が頻度を決め、`weight` でエンティティのプールに入れます。ブロックが壊れるときは、壊れ方を問わず起こるので、爆発やピストンでも、ツルハシと同じようにエンティティが放たれます。`bonusChance` と幸運はエンティティには意味がなく、無視されます。

`block` と `entity` の両方を指定したドロップはエンティティが使われ、その旨がログに記録されます。

ドロップは、パックの名前空間の下に生成される戦利品テーブル `loot_tables/blocks/<name>.json` に書き込まれます。ただし、パックがそのパスに自分の戦利品テーブルを同梱している場合は、そのファイルがブロックに使われ、`drops` は読まれません。

### 成長

*ブロック*

`crop`、`flower`、`cane`、`vine` 向けです。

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

| キー              | 必須   | 値                                    | デフォルト           | 説明                                                                                                                                                                                                                                                              |
| ----------------- | ------ | ------------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | いいえ | 整数、または `{ "min": 0, "max": 2 }` | `1`                  | 作物専用。完全に育った作物が落とす作物アイテムの数。収穫のたびに抽選されます。`min` が0なら何も落とさないこともあります。シードは変わりません。`tall` と `produceFrom: all` のときは、実ったパーツそれぞれがこの抽選を行います                                    |
| `stages`          | いいえ | 整数                                  | `16`                 | 完成するまでの成長段階。ツタは、この数のうち1回のランダムティックで成長を試みます                                                                                                                                                                                 |
| `spread`          | いいえ | 整数                                  | `0`                  | ツタ専用。`0`または`1`で横への広がりが止まります。それより大きい場合、ツタが横へ1ブロック広がるのは、自身を含む同じツタが、横に2ブロック以内、上下に1ブロック以内に、この数に満たないときだけです。数値が大きいほど密に育ちます。次のブロックより先には届きません |
| `maxHeight`       | いいえ | 整数                                  | `3`                  | サトウキビとツタ。柱が成長する高さ、またはツタが垂れ下がる距離。`1` のツタは成長も拡散もしません                                                                                                                                                                  |
| `soil`            | いいえ | ブロック名のリスト                    | 種類ごとの通常のもの | その下に立つもの                                                                                                                                                                                                                                                  |
| `drop`            | いいえ | アイテム名                            | なし                 | サトウキビとツタ。壊したときにドロップするもの。花は自分自身をドロップします                                                                                                                                                                                      |
| `dropCount`       | いいえ | 整数                                  | `1`                  | サトウキビとツタ。ドロップする個数                                                                                                                                                                                                                                |
| `needsSky`        | いいえ | 真偽値                                | `false`              | `true` のとき、空が見える場所でのみ成長します。`false` のときは空は必要ありません                                                                                                                                                                                 |
| `needsWater`      | いいえ | 真偽値                                | `false`              | `true` のとき、水の近くでのみ成長します。`false` のときは水は必要ありません                                                                                                                                                                                       |
| `waterRange`      | いいえ | 整数                                  | `1`                  | その水がどれだけ離れていてよいか                                                                                                                                                                                                                                  |
| `damage`          | いいえ | 真偽値                                | `false`              | `true` のとき、触れたものにダメージを与えます。`false` のときは与えません                                                                                                                                                                                         |
| `damageAmount`    | いいえ | 小数、ハート半個分                    | `1.0`                | どれだけダメージを与えるか                                                                                                                                                                                                                                        |
| `breaksNeighbors` | いいえ | 真偽値                                | `false`              | `true` のとき、サボテンのように、隣に置かれたブロックを壊します。`false` のときは壊しません                                                                                                                                                                       |

### 背の高い植物

*ブロック*

`tall` オブジェクトを付けると、作物や花が複数ブロックの高さになります。作物は成長に合わせて上へ伸びていき、花はバニラの2ブロックの植物のように、丸ごと設置されます。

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

| キー          | 必須   | 値                                                                      | デフォルト                                     | 内容                                                                                                                                                                                                                                                                                           |
| ------------- | ------ | ----------------------------------------------------------------------- | ---------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | いいえ | オブジェクト                                                            | なし                                           | あれば、育ち切った植物は `parts` ブロックの高さになります。なければ1ブロックです                                                                                                                                                                                                               |
| `parts`       | いいえ | `2`〜`4` の整数                                                         | `3`                                            | 高さ（ブロック数）。ベースのほかに、`<name>_part1` から `<name>_part<parts - 1>` までを登録します。範囲外の値は範囲内に丸められます                                                                                                                                                            |
| `rise`        | いいえ | `parts - 1` 個の整数のリスト。各値は `1` から `maxAge` まで、狭義の昇順 | パーツ `n` について `ceil(maxAge * n / parts)` | 作物のみ。パーツ `n` が現れるベースの age。不正なリストはログにエラーを出し、デフォルトを使います                                                                                                                                                                                              |
| `produceFrom` | いいえ | `base` または `all`                                                     | `base`                                         | 作物のみ。`base`：収穫物と種をドロップするのはベースだけで、パーツは何もドロップしません。`all`：十分に育ったパーツもそれぞれ収穫物を1つドロップします                                                                                                                                         |
| `regrow`      | いいえ | 真偽値                                                                  | `false`                                        | 作物のみ。`false`：どのパーツを壊しても植物全体が壊れます。`true`：ベースより上のパーツ `n` を壊すと、パーツ `n` 以上が取り除かれ、ベースの age が `rise[n-1] - 1` に戻り、再び育ちます。切り取ってもベースは壊れないので、`produceFrom: all` と組み合わせないと、切り取っても収穫物が出ません |

`opaque: false` は必須です。これがない独自の作物はひとりでに外れてしまううえ、パーツも同じブロックファイルを読むためです。`seed` と `produce` の意味は変わらず、ベースが立つ土は引き続き `growth.soil` と種アイテムの `soil` で決まります。パーツに土や光は不要です。

**種類ごとに `tall` への反応が違います。**

| 種類                      | `tall` を付けたとき                                                                                                                                                                                                                        |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `crop`                    | パーツがベースの age に合わせて、`rise` の age で伸びていきます                                                                                                                                                                            |
| `flower`                  | すべてのパーツが一度に設置されます。`rise`、`regrow`、`produceFrom` は警告をログに出して無視されます。設置にはバニラの2ブロックの植物と同様に上の空きブロックが必要で、足りなければ設置できません。ベースのアイテムは1つだけドロップします |
| `cane`、`vine`、`sapling` | 非対応：`tall` は警告を出して無視されます。サトウキビとツタはすでに `growth.maxHeight` まで柱状に伸び、苗木は木に成長するためです                                                                                                          |

**作物の育ち方。** ティックを受け、環境から光、土、成長を取り込むのはベースだけで、`tall` がない場合と同じです。ティックや骨粉でその age が変わると、上のブロックが埋まっている最初のパーツの手前で止まり、以降のティックで再び試みます。各パーツは、ベースが `rise` の age に達した時点で、ベースの age を使って設定または設置されます。チャンクの端やコマンドで失われたパーツは、ベースの次のティックで戻ります。ワールド生成やコマンドで育ち切った age で置かれたベースにも、同じ方法でパーツが付きます。

**壊れ方。** パーツはベースか、その下のパーツの上にしか立てません。パーツの下にあるものが何であれ壊れるとパーツはドロップし、原因は問いません。各パーツは自分の規則で1回だけドロップします。`regrow` が `false` のとき、プレイヤーがパーツを壊すとベースも壊れます。それ以外の理由で失われたパーツは、ベースが育て直します。クリエイティブで壊してもドロップしません。どのパーツに骨粉を使っても、ベースに効きます。

**当たり判定と見た目。** どのパーツにも当たり判定はありません。ベースは最初の `rise` の age まではバニラの作物の age ごとの形状で、それ以降はフルブロックになり、パーツは四方を2ピクセルずつ内側に縮めたフルブロックです。パーツでのピックブロックは種を、花ではベースのアイテムを返します。パーツはそれぞれ独立したブロックで、そのブロックステートとモデルは[モデル、ブロックステート、テクスチャ](#モデルブロックステートテクスチャ)で挙げたテクスチャから生成されます。作物は `age` ごとに描く `<name>_part<n>_stage<age>`、花は `<name>_part<n>` で、どちらもなければベースのテクスチャが使われます。茎はベースと中間のパーツに、穂は最上部に描きます。

### 拡散

*ブロック*

`basic` ブロックと `ore` ブロック向けです。広がる先のブロックを指定したブロックは、草が土に広がるように動作します。

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| キー          | 必須   | 値                 | デフォルト | 説明                                                               |
| ------------- | ------ | ------------------ | ---------- | ------------------------------------------------------------------ |
| `spreadsOnto` | いいえ | ブロック名のリスト | なし       | 広がる先のブロック。先頭のものが、元に戻るときのブロックになります |

このブロックはランダムティックを受け、バニラの草に従います。上の明るさが9以上の場所で、1ティックにつき4回、左右に最大1ブロック、下に3ブロックから上に1ブロックまでのランダムな地点で試行します。その地点が、リストにあるブロックで、その地点の上の明るさが4以上で、その上のブロックが遮る光が2以下なら、その地点はこのブロックに変わります。上の明るさが4未満で、その上のブロックが遮る光が2を超える場所では、リストの最初のブロックに戻ります。`minecraft:dirt` は通常の土だけ、`minecraft:coarse_dirt` は粗い土だけを指します。

### 苗木

*ブロック*

すべてのキーを一度に示しています。実際のファイルには必要なものだけを書きます。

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

`structure` を指定すると、生成される木の代わりに自作のテンプレートが使われます。ジェネレーターでは作れないものを作る方法で、ブロックのほかの項目を書く必要はありません。代わりに `structures` に複数を指定すると、苗木が成長するたびに1つが選ばれるため、森が同じ木ばかりにはなりません。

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

| キー         | 必須   | 値                 | デフォルト             | 説明                                                                                                                                                                                                 |
| ------------ | ------ | ------------------ | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | いいえ | ブロック名のリスト | なし                   | 育つ場所                                                                                                                                                                                             |
| `stages`     | いいえ | 整数               | `2`                    | 木になるまでの成長段階                                                                                                                                                                               |
| `chance`     | いいえ | 整数               | `7`                    | ランダムティックごとにN分の1                                                                                                                                                                         |
| `light`      | いいえ | 0〜15              | `9`                    | 必要な明るさ                                                                                                                                                                                         |
| `log`        | いいえ | ブロック名         | `minecraft:oak_log`    | 幹のブロック                                                                                                                                                                                         |
| `leaves`     | いいえ | ブロック名         | `minecraft:oak_leaves` | 葉のブロック                                                                                                                                                                                         |
| `height`     | いいえ | 整数               | `4`                    | 幹の高さ                                                                                                                                                                                             |
| `vines`      | いいえ | 真偽値             | `false`                | `true` のとき、葉からツタを垂らします。`false` のときはツタを垂らしません                                                                                                                            |
| `structure`  | いいえ | `namespace:name`   | なし                   | 生成される木の代わりに、このテンプレートに成長します                                                                                                                                                 |
| `structures` | いいえ | リスト             | なし                   | 成長先になる複数のテンプレートで、成長のたびに1つが選ばれます。各エントリは `{ "structure": "namespace:name", "weight": 3 }`、または確率を均等にする素の名前で書きます。`structure` より優先されます |

**段階的に成長する木。** 苗木に `trees` リストを与えると、木が一度にまとめて落とされることはなくなります。苗木自身の段階を終えると、指定した最終形に向けて数ブロックずつ育つ木を始めます。以下のキーはすべて省略できます。`trees` がなければどのキーも読まれないため、苗木は上で説明したとおりに動きます。`trees` があるときは `structure` と `structures` は無視され、読み込み時に警告が1回出ます。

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

| キー             | 必須                          | 値                      | デフォルト                                             | 説明                                                                                                                                                                                                                                                                                                         |
| ---------------- | ----------------------------- | ----------------------- | ------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | いいえ                        | 木のエントリのリスト    | なし                                                   | 苗木が育ちうる最終形。それぞれ省略可能な `weight`（整数、1以上、デフォルト1）を持ちます。木が始まるときに1つが選ばれます。下の木のエントリを参照してください                                                                                                                                                 |
| `steps`          | いいえ                        | `0`、または4〜64        | `0`                                                    | 木が始まってから全体の大きさになるまでのステップ数。`0` の場合は、選ばれた形の高さと幅から決め、4〜64の範囲に収まります。4〜64以外の値は範囲内に丸められ、警告が1回出ます。`stages` は木が始まる前の苗木自身の段階で、`steps` はその後の木の成長です                                                         |
| `blocked`        | いいえ                        | `wait`、`reset`、`drop` | `wait`                                                 | ステップで幹を置く場所がないときの動作。`wait` は次の機会にもう一度試します。`reset` は木が置いたものをすべて取り除き、苗木を段階0に戻します。`drop` はすべて取り除き、苗木をアイテムとして落とします                                                                                                        |
| `growBy`         | いいえ                        | `chance`、`time`        | `chance`                                               | `chance` は成長ティックが `chance` を通過し、条件を満たすたびに1ステップ進みます。`time` は条件を満たしている間、ゲーム時間の `stepTicks` ティックごとに1ステップ進みます                                                                                                                                    |
| `stepTicks`      | `growBy` が `time` のとき必須 | 整数、1以上             | なし                                                   | 時間制での1ステップあたりのティック数。苗木自身の段階も数えるため、植えてから完全な木になるまでは、段階数に `stepTicks` を掛けたものに `steps` を足した時間になります。`growBy` が `time` なのに省略されている場合、苗木は確率で育ち、読み込み時にエラーが1回出ます                                          |
| `catchUp`        | いいえ                        | `world`、`pause`        | `world`                                                | 時間制で、チャンクが読み込まれていないときの扱い。`world` は、チャンクが読み込み直されたときにその時間を加算し、判定はその時点の条件で行います。`pause` は加算しません                                                                                                                                       |
| `catchUpLimit`   | いいえ                        | 整数、0以上             | `0`（上限なし）                                        | 1回のチャンク読み込みで取り戻せるステップの最大数。残りの経過時間は捨てられます                                                                                                                                                                                                                              |
| `bonemeal`       | いいえ                        | `step`、`time`、`off`   | 苗木: 従来どおり使用1回につき1段階。成長中の木: `step` | `step` は使用1回につき、苗木の段階または成長のステップを1つ進め、確率の判定はありません。`time` は `bonemealTicks` をクロックに加えます。確率モードでは `step` と同じ動作になります。`off` は骨粉を何もせず、消費もしないようにします。苗木と木の両方に効きます。Sneak grow の骨粉モードもこのキーに従います |
| `bonemealTicks`  | いいえ                        | 整数、0以上             | `0`                                                    | `bonemeal` が `time` のとき、1回の使用で加算されるティック数                                                                                                                                                                                                                                                 |
| `bonemealChecks` | いいえ                        | 真偽値                  | `false`                                                | `true` のとき、骨粉による成長ステップにも条件が必要で、空間の確認も常に行われます。`false` のときは条件は必要なく、空間の確認だけが行われます                                                                                                                                                                |
| `biomes`         | いいえ                        | バイオームIDのリスト    | どのバイオームでも                                     | 木はこれらのバイオームでのみ育ちます                                                                                                                                                                                                                                                                         |
| `needsSky`       | いいえ                        | 真偽値                  | `false`                                                | 植物と同じく、`true` のとき成長の先端が空を見ている必要があります。`false` のときは必要ありません                                                                                                                                                                                                            |
| `needsWater`     | いいえ                        | 真偽値                  | `false`                                                | 植物と同じく、`true` のとき根元の近くに水が必要です。`false` のときは必要ありません                                                                                                                                                                                                                          |
| `waterRange`     | いいえ                        | 整数                    | `1`                                                    | 根元から水を探す範囲                                                                                                                                                                                                                                                                                         |

`light`、`biomes`、`needsSky`、`needsWater` は、両方のモードで共通の条件です。`chance` は `growBy` が `chance` のときだけ読まれます。苗木では N分の1 の意味を保ち、成長のステップは段階と同じ N分の1 の確率で通ります。水とバイオームは木の根元で確認されます。明るさと空は成長の先端で読まれるため、木自身の樹冠が日を遮ることはありません。苗木のブロックが持つ水のルールは、苗木のあいだも引き続き適用されます。

時間制では、アンロードされていた木は、チャンクが読み込まれたときに取りこぼした時間を加算されます。判定はその時点の条件で行います。アンロード中に起きた夜や乾燥が、別途差し引かれることはありません。`time` モードで育った木は randomTickSpeed 0 でも育ち続けますが、ワールド生成や構造物が置いた苗木はランダムティックからしか始まらないため、randomTickSpeed 0 では待機します。

`structure` テンプレートの幹は、中心の列の上に立っている必要があります。中心の列とは、テンプレートの幅と奥行きの中央で、小数点以下を切り捨てた位置です。木はその列を軸に回転と反転をするため、どの向きでも幹は苗木のあった場所に残ります。中心の列から1ブロック以内に原木がないテンプレートは、すぐに全体が配置されます。原木が1つもないテンプレートも同じです。

骨粉は幹のどの原木にも効き、2x2の幹なら4列すべてと、その上のすべての原木に効きます。根元だけに限りません。骨粉の扱いは `bonemeal` に従い、木は1ステップ育ちます。

2x2に並んだ時間制の苗木は1本の木になります。正方形の中で最初に時間に達した苗木がメガツリーを育て、残りの3本はそれに使われて消えます。

テンプレートや `trees` リストを編集したり、苗木を取り除いたりすると、そこから育っている木は成長を止めます。ブロックはそのまま残り、ログにその理由が出ます。2回の確認のあいだに、`/setblock` などのコマンドで木と同じ種類のブロックが木の場所に置かれた場合は、その木の一部として扱われます。

4096ブロックを超える形、または始点の周りで幅48・高さ64・奥行き48ブロックの箱の外に出る形は、ログを1行出して一度に全体が育ちます。その箱は左右に各24ブロック、下に16ブロック、上に47ブロック届きます。

木のエントリは `structure`、`vanilla`、`own` のいずれかです。

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| フィールド         | 値                                                 | デフォルト                                                                                         | 説明                                                                                                                                                                  |
| ------------------ | -------------------------------------------------- | -------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` のテンプレート                    | なし                                                                                               | 最終形はテンプレートで、上の `structure` と同じように苗木を中心に置き、中心の列を軸に反転と回転をします。幹はその列の上に立っている必要があります                     |
| `turns`、`mirrors` | リスト。インプリントの `turns` と `mirrors` と同じ | `none` のみ                                                                                        | 木が始まるときに1回選ばれます。`structure` のエントリだけが読み、ほかでは警告が1回出ます                                                                              |
| `vanilla`          | `minecraft:<name>_sapling`                         | なし                                                                                               | 最終形は、その場所でバニラの苗木が育てる木で、バニラの確率と2x2のルールに従います。他のModのIDはエラーになり、そのエントリは捨てられます                              |
| `own`              | `true`                                             | なし                                                                                               | 最終形は、一致した苗木が自分で育てる木です。自分のブロックは生成された木を使い、バニラの苗木は `vanilla` と同じく自分の木を使います                                   |
| `inSteps`          | 真偽値                                             | `structure`、`vanilla`、バニラまたはRDPLの苗木の `own` は `true`。他のModの苗木の `own` は `false` | `true` は木を段階的に育てます。`false` は木が始まるときに形を一度に配置するため、Modの木はそのModが描いたとおりに生えます。段階的に育てたい場合は `true` を指定します |
| `weight`           | 整数、1以上                                        | `1`                                                                                                | 選ばれる割合                                                                                                                                                          |

## コンテナ

*ブロックとアイテム*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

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

| 設定              | 種類               | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ------------------ | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 整数               | `3`        | スロットの行数、1〜9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `columns`         | 整数               | `9`        | 1行のスロット数、1〜12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `lootTable`       | 文字列             | 空         | 何かが初めて中身に触れたとき、つまりプレイヤーが開く、ホッパーやコンパレーターが触れる、壊すといったときに、ブロックに抽選される戦利品テーブル。ダンジョンのチェストが満たされるのとまったく同じです。プレイヤーが設置したコンテナは、決して抽選しません。空にすると、空の状態から始まります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `chestModel`      | 真偽値または文字列 | `false`    | `true` のときは蓋が開くチェストとして描画し、バニラのチェストの絵を使います。`false` のときは自分のテクスチャを使った通常のブロックとして描画します。`mypack:entity/chest/strongbox` のようなテクスチャ名なら、設置されたブロックでもアイテムでも、代わりに自分のチェストシートを使います。チェストモデルのブロックは `opaque` のデフォルトも、バニラのチェストと同じ `false` になるので、ブロックの所で光が遮られず、チェストも暗く描かれません                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `facing`          | 真偽値             | `false`    | `true` のとき、置いたブロックは正面（モデルの北側）をプレイヤーに向けます。1.12.2 では blockstate ファイルに `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}` のようなバリアントを書く必要があります。以降のバージョンでは生成された blockstate がモデルを回転させ、自分の blockstate ファイルに `facing` を書くこともできます。構造物の回転にも従います。ブロック専用で、アイテムに指定した場合や `chestModel`、`shulkerModel` と併用した場合はエラーがログに出ます                                                                                                                                                                                                                                                                                                                                                                         |
| `shulkerModel`    | 真偽値または文字列 | `false`    | `true` のときは、開くと蓋が持ち上がって回転するシュルカーボックスとして描画し、バニラのシュルカーボックスの開閉音と紫のバニラの絵を使います。`minecraft:entity/shulker/shulker_red` のようなテクスチャ名、またはバニラと同じ配置の自分のシートを指定すると、代わりにそれを描画します。置かれたブロックもアイテムも同じです。箱は、置かれたブロックの面を向きます。バニラのシュルカーボックスと同じく、床では立ち、天井からは下がり、壁に横づけすると横倒しになります。`chestModel` と同じく、`opaque` のデフォルト値は `false` です。両方を設定すると、チェストとして描画されて `shulkerModel` は無視され、そのことを伝えるエラー行が出ます。`false` のときは `chestModel` の設定どおりに描画されます                                                                                                                                                                             |
| `guiTexture`      | 文字列             | 空         | 画面用の自分の背景画像。空のままだと、行と列に必要な大きさで、バニラのチェスト画面から描きます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiWidth`        | 整数               | なし       | 画面の幅。256×256のシートとして読んだ画像の左上から描かれ、`guiTexture` と一緒に指定する必要があります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `guiHeight`       | 整数               | なし       | 画面の高さ。`guiTexture` と一緒に指定する必要があります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `keepContents`    | 真偽値             | `false`    | `true` のときは、壊すと、中身をすべて入れたまま 1 つのアイテムとしてドロップし、シュルカーボックスと同じように、そのアイテムを設置すると中身が元に戻ります。どの道具で壊しても、爆発でも、`drops` のリストの代わりにブロックそのものがドロップし、金床で付けた名前も残り、スタックはしません。クリエイティブモードのプレイヤーが空のものを壊した場合は何もドロップしません。アイテムのツールチップには、入っているスタック数が表示されます。パックの別のコンテナや持ち運ぶコンテナには入れられず、ホッパーでも `keepContents` のブロックには入らないため、入れ子にはなりません。すでに中にあったコンテナのアイテムは、ブロックを壊したときに外へ落ちます。ブロック専用です。`false` のときは、これまでどおり中身が散らばります                                                                                                                                                    |
| `ender`           | 真偽値             | `false`    | `true` のとき、エンダーチェストと同じように、コンテナ自身のスロットの代わりにプレイヤー自身の保管庫を開きます。`ender` を設定したコンテナは、ブロックでもアイテムでも、手に持っていても Curios スロットに装備していても、すべて同じ保管庫を開きます。各プレイヤーが入れたものは、`enderOwner` が別の保管庫を選ぶ場合を除き、そのプレイヤーだけのものです。保管庫はワールドと一緒に保存され、プレイヤーごとに、すべてのディメンションにまたがって 1 つずつあり、死亡後も残ります。最大 108 スロットを持ち、コンテナは先頭の `rows` × `columns` 個を表示するので、小さいものは残りを見えないところに置きますが、失うことはありません。`lootTable` と `keepContents` はこれでは無視され、そのことを示すエラー行が出ます。ホッパーやパイプは、`enderAutomation` が `true` のときだけアイテムを入れられます。`false`：コンテナ自身のスロットを保ちます                                 |
| `enderAutomation` | 真偽値             | `false`    | `ender` を設定したブロックのみ。ホッパー、パイプ、コンパレーターは、そのブロックを置いたプレイヤーの保管庫を使います。そのプレイヤーがオンラインかどうかは問いません。アイテムを入れ、取り出し、どれだけ埋まっているかを、先頭の `rows` × `columns` スロットに対して読み取ります。ブロックを開いた人は、引き続き自分の保管庫を見ます。プレイヤー以外が置いたブロック、または以前のバージョンで、`enderAutomation` を `true` にする前に置かれたブロックには所有者がいないため、壊して置き直すまで自動化からは閉じたままです。`ender` なしで `true` にすると、エラー行を出して無視されます。`false` のときは、ホッパー、パイプ、コンパレーターは保管庫に届きません                                                                                                                                                                                                                  |
| `contentsLine`    | 真偽値             | `false`    | アイテムのみ。`true` のとき、アイテムに `Holds 3 stacks` のようなツールチップの行を加え、入っているスタック数を数えます。`keepContents` を持つブロックがすでにそうしているのと同じです。`false` のときは、アイテムにそのような行は出ません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `enderChest`      | 真偽値             | `false`    | `true`：`ender` があり、27スロット以下で、`enderOwner` が `player`、かつ `enderAutomation` のないコンテナで、持ち主がオンラインの間、プレイヤー自身の保管庫の代わりに持ち主のバニラのエンダーチェストを開きます。ほかのコンテナではログに記録して無視します。`false`：プレイヤー自身の保管庫を開きます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enderOwner`      | テキスト           | `player`   | `ender` のあるコンテナで、どの保管庫を開くかを決めます。`player`：開いた人自身の保管庫。`team`：開いた人のチームが共有する1つの保管庫。`placer`：ブロックを置いたプレイヤーの保管庫で、全員が同じものを開きます。チームがない場合、または持ち運ばれたアイテムのように置いた人がいない場合は、開いた人自身の保管庫を開きます。`ender` のないコンテナでは、ログに記録して無視します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `tooltip`         | 真偽値             | `false`    | `true` のとき、アイテムにはコンテナについての灰色のツールチップ行が付きます。開くエンダー保管庫の持ち主、設置された形や洗浄後の形、残りの使用回数、Curios スロットについての行で、該当する場合だけ表示されます。`vanillaClients` がオンのときは、どれも表示されません。`false` のときは、そのような行は出ません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `blacklist`       | 文字列のリスト     | なし       | 入れられないアイテム。アイテムIDか、`#` で始まるアイテムタグで書きます。クリック、Shiftクリック、ホッパーはそれらを拒否します。コンテナのアイテムと、中身を保つシュルカーボックス型のものは、すでに常に拒否されています                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `uses`            | 整数               | `0`        | 持ち運ぶコンテナアイテムについて、開ける回数。開くたびに1回使い、上限に達するとインベントリに残り、開けなくなります。バーで残りの回数を示します。`0` は無制限です。ブロックでは無視され、その旨のエラーがログに出ます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `wornOut`         | 文字列             | `keep`     | 持ち歩いているコンテナの `uses` が尽きたときの動作。`keep` は残ったまま開けなくなります。`break` は最後に開いたときに使い切られます。エンダーの保管庫の中身は失われません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `washesTo`        | 文字列             | 空         | 水の入った大釜に、このアイテムを持って右クリックすると、ここに書いた `modid:item` のアイテムに変わります。中身、名前、そのほか保存されているものはすべて保たれます。大釜の水は、革の防具のときと同じく1段階減ります。クリエイティブモードでも同じです。両方のアイテムに同じ `rows`、`columns`、`ender` が必要で、違うとエラー行が出て、何も洗われません。スニーク中は行われません。空のときは、大釜は何もしません                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `placesAs`        | テキスト           | 空         | このアイテムを持ってブロックをスニーク右クリックすると、ここで指定したコンテナブロック `modid:block` として、中身と名前を保ったまま置かれ、アイテムは使い切られます。スタックのメタは、同じ番号のブロックのバリアントを選びます。そのブロックには `keepContents`（または `ender` の場合はアイテムにも `ender` が必要）と、同じ `rows` と `columns` が必要です。そうでなければエラーがログに出て、アイテムは置かれません。そのブロックを壊すと、ブロック自身のアイテムの代わりに、中身付きでこのアイテムが戻ります。アイテムの消耗（`uses`）は置いたブロックに引き継がれ、落ちたアイテムとともに戻ります。ブロックを開くたびに 1 回分を消費し（クリエイティブでは消費しません）、上限に達すると `wornOut` に従います。`break` ではブロックが消え、アイテムは落ちず、入っていた中身だけが落ちます。スニークしない場合、アイテムは以前どおり開きます。空の場合、アイテムは置けません |
| `rename`          | 真偽値             | `false`    | `true` のとき、アイテムの画面のタイトルバーに小さな `Aa` ボタンが付きます。押すと文字入力の画面が開き、「完了」で（金床と同じく35文字まで）名前を付けて、新しい名前をタイトルに入れて画面を開き直します。空の名前にすると消えます。持っているとき、Curiosのスロットに身に着けているとき、`ender` のものに使えます。クライアントにこのMODが必要で、ないクライアントにはボタンが見えません。`false` のときはボタンがありません                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `wornModel`       | 真偽値             | `false`    | `true` で、`curioSlot` を設定したとき。アイテムがCuriosのスロットに身に着けられている間、それ自身のアイテムモデルで着用者の背中に描かれます。全プレイヤーに対して、三人称視点の自分も含めて描かれます。身に着けた中で最初の1つだけが描かれ、着用者が透明化している間は何も描かれません。クライアントにこのMODが必要で、ないクライアントは背中に何も見えず、ほかは変わりません。`false` のときは何も描かれません                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `curioSlot`       | 文字列             | 空         | アイテムのみ。身に着けられるCuriosのスロットで、`back`、`belt`、`body`、`charm`、`head`、`necklace`、`ring`、または別のModが追加する任意のスロット。バックパックには通常 `back` を使います。Curiosが導入されていない場合は無視されますが、アイテムのそのほかの機能は動作します。1.12.2のキー `bauble` はこのキーとして読まれ、Baublesの名前を取ります。`amulet` は `necklace` に、`ring` は2つの指輪スロットになり、`belt`、`head`、`body`、`charm` は名前が変わらず、`trinket` はそれらすべてのスロットに合います。それ以外の名前は、エラーの行を出して、アイテムを身に着けられない状態にします                                                                                                                                                                                                                                                                                  |

設置したコンテナブロックは、バリアントごとにサイズを変えられます。ここではブロックが 3×9、`big` バリアントが 6×9、`wide` バリアントが 3×12 です：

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

| キー      | 型  | デフォルト   | 動作                                                                                      |
| --------- | --- | ------------ | ----------------------------------------------------------------------------------------- |
| `rows`    | int | ブロックの値 | 設置したときのこのバリアントの行数、1〜9。範囲外はエラー行を出してこの範囲に丸められます  |
| `columns` | int | ブロックの値 | 設置したときのこのバリアントの列数、1〜12。範囲外はエラー行を出してこの範囲に丸められます |

ブロックのバリアントで変えられるのはサイズだけで、ほかのキーは不明なキーとして報告されます。`container` のないバリアントはブロックのサイズのままで、`container` のないブロックはエラー行を出してこれを無視します。サイズはコンテナの設置、開くとき、アップグレード、持ち運んだアイテムからの設置のときに読まれます。そのため持ち運びコンテナの `placesAs` はブロックの少なくとも 1 つのバリアントと同じサイズである必要があり、サイズが合うバリアントだけがそのアイテムで設置されます。アップグレード元のコンテナより小さいバリアントへのアップグレードは拒否されます。

**9行×12列が上限です。** 画面が表示できる最大です。それを超える要求は、その旨のエラー行とともに上限に切り詰められます。最も高いものには注意が1つあります。9行の画面は276ピクセルありますが、1080のディスプレイでGUIスケールが `auto` だと270になるので、上下が3ピクセルずつ切れます。スケール3なら全体が表示されます。

**画面は描画されるもので、同梱するものではありません。** 9列以下かつ6行以下のコンテナは、バニラのチェスト画面をそのまま使うので、その大きさのチェストとまったく同じに見えます。それより大きいものは、同じ画像から描画時に組み立てられます。上の縁、必要なだけ繰り返される1行分のスロット、プレイヤー自身のインベントリを含む下の部分です。そのため、バニラの画面にない大きさも、自前の画像を同梱せずに指定できます。`guiTexture` は、パックが独自の見た目を求める場合にこれらをすべて上書きします。そのときは `guiWidth` と `guiHeight` でその大きさを指定する必要があり、指定がないと組み立てられたほうが使われて、エラー行でその旨が出ます。

**ブロックの動作。** 内容物はセーブとリロードを経ても保たれ、壊すとドロップし、どれだけ満たされているかでコンパレーターに反応し、作られたときの行数と列数を保ちます。そのため、あとからパックでそれらを変更しても、すでにワールドにあるコンテナはそのままです。コンテナのアイテムやコンテナのブロックを、コンテナの中に入れることはできません。`chestModel` はチェストの開く音と蓋のアニメーションも与えます。オフのままなら、ほかのブロックと同じように自身のテクスチャで描かれるので、木箱、樽、キャビネットなどが作れます。

**エンダーコンテナは、プレイヤーごとに 1 つの保管庫です。** すでに中身のあるコンテナで `ender` を `true` にしても、中身はそのまま残ります。アイテムの場合は見えなくなり、`ender` が `false` に戻ると再び現れます。ブロックの場合は、壊すと中身をドロップします。保管庫の中身はアイテムに乗って移動しないので、エンダーバックパックは中身を失わずに落としたり、なくしたり、交換したりできます。`enderAutomation` がない場合、ホッパーは `ender` を `true` にする前にブロックが保持していたものを引き出すことができ、コンパレーターは保管庫ではなく、その残り物を読み取ります。このオプションがあると、ブロックは置いたプレイヤーを覚えていて、ホッパーやパイプが動かすものはすべて、そのプレイヤーの保管庫へ出入りします。それは、そのプレイヤーの袋や他のエンダーブロックが開くのと同じ保管庫です。

**チェストに色を付けます。** チェストのシートは通常のテクスチャなので、ピクセルマップを使えば、1ピクセルも描かずにバニラのものの色を変えられます。それを `extends` して `tint` を指定し、そのマップの名前を `chestModel` に書きます。

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**コンテナのアイテムはポーチです。** `container` の種類のアイテムが、`rows` と `columns` を持つ同じ `container` ブロックを持つもので、右クリックで開き、持ち主が替わっても中身を保ちます。`container` オブジェクトがなければ、9個の1行だけを持ちます。`curioSlot` を指定し、Curiosが導入されていれば、そのスロットに入り、外さなくてもキーで開けます。デフォルトは `V` で、操作設定のResource Data Pack Loaderで変更できます。身に着けたコンテナがすでに開いているときにもう一度押すと、身に着けている次のコンテナに移り、最後まで行くと最初に戻るので、同時に複数を身に着けていても、すべてに届きます。キーが表示されるのはCuriosがあるときだけで、アイテムのほかの動作、右クリックとインベントリは、それがあってもなくても機能します。ポーチを身に着けられることは、そのスロットのCuriosタグに自動で書き込まれます。

**戦利品テーブルは初回使用時に満たされます。** ブロックの設置時ではありません。そのため構造物の中で役立ちます。最初に開いた人が抽選を受けますし、ホッパーやコンパレーターが先に触れた場合も同じように抽選されます。同じテーブルは、インプリントシェイプや村の区画の `lootTable` でも使えるので、パックはワールド生成でこれらを配置し、同じ方法で中身を満たせます。

**どのアイテムも身に着けられます。** `curioSlot` はコンテナ用だけでなくアイテムのキーでもあるので、指輪やネックレス、チャームにコンテナは要りません。アイテムはそのCuriosスロットに入り、入っている間は `wornEffects` と `wornAttributes` が身に着けている人に適用されます。1.12.2のキー `bauble` は `curioSlot` として読み込まれます。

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

`wornEffects` の各エントリーは `potion`、`amplifier`、`ambient`、`showParticles` を取ります。`showParticles` はここでは `false` です。`duration` はありません。効果はアイテムを身に着けている間維持され、外してから1～2秒ほどで消えます。`wornAttributes` の各エントリーは `attribute`、`amount`、`operation` を取り、`0` は加算、`1` は基本値への乗算、`2` は合計への乗算で、変更はアイテムを外すと取り除かれます。`uuid` はありません。変更にはアイテムにちなんだ名前が付くので、同じアイテムを2つ身に着けても変更は1つを共有し、重なりません。どちらも1秒に1回読み取られ、プレイヤーとともに保存されることはありません。

### コンテナのアップグレード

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

| 設定           | 種類                 | デフォルト | 説明                                                                                                                                                                                        |
| -------------- | -------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | オブジェクトのリスト | なし       | このアイテムで行える変更。それぞれ `fromBlock` と `toBlock` を持ちます。`fromBlock` が一致する最初の項目が使われます                                                                        |
| `fromBlock`    | 文字列               | なし       | アイテムが作用するコンテナブロック                                                                                                                                                          |
| `fromItem`     | 文字列               | なし       | パスが作用する、持ち運ぶコンテナアイテム。`mypack:backpack` のようなアイテムIDで書きます。`fromBlock` と `toBlock` の代わりに、`toItem` と一緒に使います                                    |
| `toItem`       | 文字列               | なし       | 変化後のコンテナアイテム。同じ書き方です。スロット数が同じかそれ以上である必要があります                                                                                                    |
| `toBlock`      | 文字列               | なし       | 変化後のコンテナブロック。スロット数が同じかそれ以上である必要があります                                                                                                                    |
| `consume`      | 真偽値               | `true`     | `true` のとき、アップグレードごとにアイテムを1つ消費します。`false` のときはアイテムを消費しません。クリエイティブモードのプレイヤーは消費しません                                          |
| `unopenedLoot` | 文字列               | `refuse`   | 戦利品テーブルがまだ抽選されていないコンテナの扱い。`refuse` はプレイヤーに先に開くよう求めます。`carry` は待機中の戦利品テーブルを引き継ぎ、大きいコンテナを最初に開いたときに抽選されます |

`paths` の各項目では、次の設定もでき、中身の移し方を決めます。

| パスの設定    | 種類     | デフォルト  | 説明                                                                                                                                                                                                                                                                                                                                                                                |
| ------------- | -------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`    | 文字列   | `container` | パスが何を移すか。`container` はこのローダーの2つのコンテナ間の変更です。`slots` はインベントリ経由でアイテムを移すので、どのMODのどの収納ブロックにも使えます。`nbt` はブロックエンティティの保存データをそのまま残し、同じ形式で保存する2つのブロック向けです。`toBlock` のスロット数の決まりは `container` で適用され、`fewerSlots` が `fit` でない限り `slots` でも適用されます |
| `linked`      | 文字列   | `refuse`    | `slots` パスで、ラージチェストや、他のブロックと収納を共有するブロックをどう扱うか。`refuse` は断ります。`half` はクリックしたブロックだけをアップグレードします。`nbt` パスは常に断ります                                                                                                                                                                                          |
| `fewerSlots`  | 文字列   | `refuse`    | `slots` パスで、元のブロックが示すより少ないスロットの変更先を認めるか。`refuse` は断ります。`fit` は使えるスロットにアイテムを収め、すべては入らない場合はやはり断ります                                                                                                                                                                                                           |
| `strict`      | 真偽値   | `true`      | `true` のとき、`slots` パスで正確に移せないものを断ります。流体（ブロックが保存データの中だけに持つ燃料を含む）や、スロットの表示と保存内容のアイテムが食い違うブロックが対象です。`false` のときは、スロットに見えるものを移します                                                                                                                                                 |
| `state`       | 文字列   | `carry`     | `slots` または `nbt` パスで、新しいブロックの状態。`carry` は新しいブロックにある範囲で、元のブロックの向き、軸、回転、水没状態を引き継ぎます。`named` は `toBlock` に書かれた状態を与え、名前の後ろの角かっこがプロパティです（`mypack:iron_chest[facing=north]` など）。角かっこ付きの `toBlock` は常に書かれたとおりに使われます                                                 |
| `advancement` | テキスト | 空          | このパスを使うためにプレイヤーが獲得している必要がある進捗。ない場合、アクションバーにその旨が表示され、アイテムは残ります                                                                                                                                                                                                                                                          |
| `gate`        | ゲート名 | 空          | プレイヤーがこのパスを使うために開いている必要がある[ゲート](06-the-world-1.md#ゲート)。閉じたゲートはそれを拒み、アイテムは残ります                                                                                                                                                                                                                                                |

**引き継がれるもの。** すべてのアイテムは、向き、カスタム名、ロックとともに同じスロット番号に残ります。列数の多い変更先では、スロットが左から右、上から下の順に数えられるため、同じアイテムが別の並びで表示されます。変更先に設定された戦利品テーブルは、すでに中身があるコンテナでは無視されます。パスはブロックIDだけで一致し、メタデータは使われません。変更先は初期状態になり、向きだけが引き継がれます。

**持ち方。** アイテムをメインハンドに持ち、コンテナを右クリックします。オフハンドのアイテムは、メインハンドが空の状態でスニークしているときだけ使えます。アドベンチャーモードでは、コンテナの画面が開き、キットは残り、入れ替えは行われません。

**拒否される場合。** アイテムは消費されず、アクションバーに理由が表示されます。対象外のコンテナ、スロット数の少ない変更先、他の誰かが開いている、戦利品テーブルが未抽選、プレイヤーが変更できない場所、のいずれかです。バニラのチェストや他のModのストレージは通常どおり開きます。

**ほかの収納。** `slots` パスはインベントリ経由でアイテムを取り出して新しいブロックに入れるので、元のブロックはバニラのチェストやバレル、ほかのMODの収納でもよく、新しいブロックも同じです。`nbt` パスは保存データをそのまま移します。これは同じ形式で保存する2つのブロックの間でしか安全ではないため、アップグレードは先に新しいブロックを試し、渡された内容を保てない場合は断ります。パスで効果のないキーはログに出ます。`container` パスの `linked`、`fewerSlots`、`strict`、`state`、`nbt` パスの `linked` と `fewerSlots` です。

**プレイヤーに見えるもの。** 断られるとアクションバーに表示され、アイテムは消費されません。「だれかがそのコンテナを開いています」、`linked: half` のないラージチェストでは「2つのブロックがこの収納を共有しています」、そして「中に移動できないものがあります」です。最後のものは、`strict` のパスが流体に当たった場合、ブロックの中身をすべては取り出せない、または戻せない場合、変更先が元の中身を保てない場合に出ます。戦利品テーブルがまだ抽選されていないコンテナは、`unopenedLoot` が `carry` でない限り、どのパスでも断られます。待機中のテーブルを引き継ぐには、変更先も戦利品テーブルを持てる必要があり、`slots` パスではブロックにまだアイテムが入っていないことも必要です。

**ログに出ること。** アイテムの読み込み時に、決して動かないパスがログに出ます。コンテナではない `fromBlock` や `toBlock`（`container` パスの場合）、自分自身への変更、スロットが少ない `toBlock`（このローダーのコンテナ同士の場合）、何も保存しないブロック、2つのブロックでできていて決して動かないブロック、そして不明なブロックで、この場合はその項目が飛ばされます。`fromBlock` または `toBlock` のないパスは飛ばされます。

## Curiosスロットの種類

*アイテム*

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

ここにファイルを置くと、Curiosのスロットの種類を追加できます。Curiosがすでに持っている種類を作り変えることもでき、アイテムは `curioSlot` でその名前を指定します。ファイル名がスロットのidなので、`gem.json` は `gem` スロットです。プレイヤーに見える名前は langキー `curios.identifier.gem` から、空きマスのアイコンは `assets/<namespace>/textures/slot/<name>.png` のテクスチャです。1.12.2版にはこのフォルダーがありません。Baublesのスロットは固定だからです。

| キー           | 必須   | 値                                                 | デフォルト         | 説明                                                                                          |
| -------------- | ------ | -------------------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------- |
| `size`         | いいえ | 整数                                               | `1`                | スロットのマス数                                                                              |
| `order`        | いいえ | 整数                                               | Curiosのデフォルト | Curios画面でのスロットの位置。小さいほど先                                                    |
| `icon`         | いいえ | `namespace:name`                                   | なし               | 空きマスのアイコン。その名前空間の `textures/slot/<name>.png`                                 |
| `cosmetic`     | いいえ | 真偽値                                             | `false`            | `true` のとき、スロットのマスごとに見た目用のマスを追加します。`false` のときは追加しません   |
| `dropRule`     | いいえ | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | Curiosのデフォルト | 身に着けている人が死んだとき、中のアイテムがどうなるか                                        |
| `renderToggle` | いいえ | 真偽値                                             | Curiosのデフォルト | `true` のとき、スロットに身に着けているものを隠すボタンがあります。`false` のときはありません |
| `entities`     | いいえ | エンティティidのリスト                             | `minecraft:player` | スロットを受け取るエンティティ                                                                |

## 鐘

*ブロック*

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

そして、`attachment` と `facing` をキーにしたブロックステート `assets/mypack/blockstates/village_bell.json` です：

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

| 設定            | 種類       | デフォルト                         | 説明                                                                                                                                                                          |
| --------------- | ---------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | 真偽値     | `true`                             | `true` のとき、揺れる部分を専用のモデルファイルから描画し、鐘が鳴るとそれを揺らします。`false` だと、ブロックステートのモデルから鐘全体を描き、アニメーションは一切ありません |
| `sound`         | サウンド名 | `minecraft:block.note_block.bell`  | 鐘が鳴ったときに鳴らすサウンド。空にすると無音で鳴ります                                                                                                                      |
| `resonateSound` | サウンド名 | `minecraft:block.note_block.chime` | 襲撃者が近くにいて鐘が共鳴したときに鳴らすサウンド。空にすると無音で共鳴します                                                                                                |

**ゲーム本来の鐘と同じように吊り下がります。** ブロックの上に置くと、向いている方向に合わせて床に立ち、ブロックの下に置くと天井から吊り下がり、壁に置くとその壁から吊り下がり、反対側も固いブロックなら2つの壁の間に吊り下がります。支えているものがなくなるとドロップし、2つの壁の間の鐘は、片方の壁がなくなると片壁の鐘になります。当たり判定は、4つそれぞれでバニラのものに従うので、`bounds` は読まれません。

**何で鳴るか。** 本体の側面を使うと鳴ります。ビームより下の部分が対象で、床の鐘ではビームが渡る2つの面、壁の鐘では壁に沿った2つの面、天井の鐘ではどの側面でも鳴ります。上面、下面、本体より上の部分では何も起こりません。レッドストーン信号は、オンになった瞬間に1回鳴らします。矢、雪玉などの飛び道具は、手で届く側面に当たったときに鳴らします。本体は、叩かれた側から離れる方向に2.5秒間揺れ、レッドストーンの場合は鐘が向いている方向に沿って揺れます。

**鳴らしたときの動作。** 32ブロック以内の村人がそれを聞き、ゲーム本来の鐘と同じように、15秒間家に走って隠れます。32ブロック以内に襲撃者がいると、鐘は鳴らしてから4分の1秒後に共鳴し、その2秒後に48ブロック以内のすべての襲撃者が3秒間発光します。鐘の脇には、それぞれが立つ側に色付きのパーティクルが出ます。襲撃者とは、[襲撃](08-game-modes.md#襲撃)が送り込んだもの、およびゲーム本来のイリジャーとウィッチのことです。この種類の鐘は、すべての襲撃にとっての村の鐘になります。襲撃の `bell` で名前を指定しなくても、ウェーブが到着するたびに鳴ります。

**モデル。** 鐘は `attachment` と `facing` をキーとし、全部で16のステートがあり、`powered` はキーから除かれます。`swing` が `true` のとき、それらのモデルは枠だけを描画し、揺れる部分は専用のモデルファイル `<namespace>:block/<name>_body` です。Modがそのパスで読み込み、レンダラーが描画するので、名前は自由に選べず、ブロックステートにも登場しません。本体が収まる位置のブロック空間でモデル化され、バニラのものと同じように、奥に半ブロック、上に4分の3ブロックの点を中心に傾きます。`swing` が `false` のときは本体のモデルがなく、16の枠のモデルが鐘全体を描画します。手に持つために書かれたアイテムモデルは枠と本体を一緒に描画するので、鐘は手に持っても全体が表示されます。ほかの描き方にするには `models/item/<name>.json` を同梱してください。

**揺れはクライアントが描画します。** 鳴らした情報はブロックイベントとしてプレイヤーに届くため、専用サーバーでは、このModを導入しているすべてのプレイヤーに対して鐘が揺れます。導入していないプレイヤーには音だけが聞こえます。サウンド、共鳴、発光はすべてサーバー側で行われます。

## ポートウェイ

*ブロック*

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
    "names": ["北門", "古い水車小屋", "シダの谷"],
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

| 設定               | 種類                     | デフォルト                        | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------ | ------------------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | サウンド名               | `minecraft:block.beacon.activate` | プレイヤーが地点リストに追加したとき、ポートウェイの位置で再生されます。空にすると何も再生されません                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `travelSound`      | サウンド名               | `minecraft:block.portal.travel`   | プレイヤーが移動するとき、出発点と到着点の両方で再生されます。空にすると何も再生されません                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `names`            | テキストのリスト         | 空                                | 設置されたポートウェイの名前です。それぞれ位置に応じてリストから名前を1つ取り、他の方法で名前が付いていない限り毎回同じ名前になります。1つだけなら全部が同じ名前になります                                                                                                                                                                                                                                                                                                                                                      |
| `allow`            | ディメンションIDのリスト | 空                                | このポートウェイが機能し、そのポートウェイを一覧に出すディメンションを、これだけに限ります。空ならすべてのディメンションを許可します                                                                                                                                                                                                                                                                                                                                                                                            |
| `deny`             | ディメンションIDのリスト | 空                                | このポートウェイが機能せず、そのポートウェイも一覧に出さないディメンションです。`allow` より優先されます                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `crossDimension`   | 真偽値                   | `true`                            | `true` のとき、メニューはすべてのディメンションのポートウェイを並べます。`false` にすると、メニューには同じディメンションのポートウェイだけが並びます                                                                                                                                                                                                                                                                                                                                                                           |
| `gate`             | ゲート名                 | 空                                | このポートウェイを有効にし、メニューを開き、そこへ移動するためにプレイヤーが開いておく必要がある[ゲート](06-the-world-1.md#ゲート)です。開いていないと地点はロック表示になります。ネットワークの全ポートウェイに同じゲートを指定すると、ネットワーク全体をロックできます。空なら不要です                                                                                                                                                                                                                                        |
| `network`          | テキスト                 | 空                                | このポートウェイが属するグループです。ポートウェイは自分のネットワークのポートウェイだけを一覧に出し、そこへだけ移動でき、ほかはメニューに出ません。空なら共有のデフォルトネットワークです                                                                                                                                                                                                                                                                                                                                      |
| `global`           | 真偽値またはテキスト     | `false`                           | `true` にすると、全プレイヤーが有効にしなくてもメニューでこのポートウェイを見られます。`"toggle"` にすると、ポートウェイは自分の `scope` を保ち、設置したプレイヤーまたはオペレーターがメニューからグローバルへ切り替えたり戻したりできます(「範囲の切り替え」を参照)。そうでなければ、有効にしたものだけが見えます                                                                                                                                                                                                             |
| `scope`            | テキスト                 | `player`                          | 停留所を共有する範囲です。`player` はプレイヤーごとに一覧を持ち、`team` はメンバーの誰かが有効にしたものをチーム全員で共有し (チームとは、パックの `<namespace>/teams` フォルダーにある陣営で、`players` に載る、`joinable` を false にしていなければ `/rdplserver team join <name>` を使う、`/rdplserver team join` だけで `balance` が有効な最小の陣営に入る、`picks` の抽選で選ばれる、のいずれかで参加できます。[チーム](08-game-modes.md#参加者)を参照)、`global` は上記のとおりです。チームがなければ個人の一覧を使います |
| `tall`             | 真偽値                   | `false`                           | `true` のとき、扉のように高さ2ブロックになります。`false` のときは高さ1ブロックです。[高さと向き](#高さと向き)を参照してください                                                                                                                                                                                                                                                                                                                                                                                                |
| `facing`           | 真偽値                   | `false`                           | `true` のとき、設置したプレイヤーのほうを向き、移動してきたプレイヤーはその側に到着します。`false` のときは設置したプレイヤーに向けられず、移動してきたプレイヤーがその側に到着することはありません。[高さと向き](#高さと向き)を参照してください                                                                                                                                                                                                                                                                                |
| `activateParticle` | パーティクル名           | 空                                | プレイヤーが地点リストに追加したとき、ポートウェイに表示するパーティクルです。例: `minecraft:portal`。空なら表示しません                                                                                                                                                                                                                                                                                                                                                                                                        |
| `travelParticle`   | パーティクル名           | 空                                | プレイヤーが出発する場所と到着する場所に表示するパーティクルです。空なら表示しません                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `carry`            | オブジェクト             | なし                              | プレイヤーと一緒に連れていくものです。[連れて行く](#連れて行く)を参照してください                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `cost`             | オブジェクト             | 無料                              | 移動にかかる費用です。下の表を参照してください                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `menu`             | オブジェクト             | [メニュー](#メニュー)を参照       | 移動メニューの最初の並び順と、ボタンのアイコンです。下のメニューの表を参照してください                                                                                                                                                                                                                                                                                                                                                                                                                                          |

### 費用

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "cooldown": 30
  }
}
```

`cost` オブジェクトには、費用の種類ごとに項目が1つあり、どれも省略できます。すべて省略すると移動は無料です。

| 項目       | 取るもの                                              | プレイヤーが足りないとき         |
| ---------- | ----------------------------------------------------- | -------------------------------- |
| `xp`       | 経験値レベル。`points` ありなら経験値ポイント         | 移動を断ります                   |
| `item`     | `id` で指定したアイテム(メインインベントリから)       | 移動を断ります                   |
| `health`   | ハーフハート。プレイヤーを1より下げることはありません | 残っている分だけ取り、断りません |
| `hunger`   | 満腹度のポイント                                      | 残っている分だけ取り、断りません |
| `cooldown` | 移動と移動の間の秒数を表す数値。プレイヤーごと        | 時間が経つまで移動を断ります     |

| キー        | 種類       | デフォルト | 説明                                                                                                                                             |
| ----------- | ---------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `amount`    | 整数       | `0`        | 移動ごとの固定費用                                                                                                                               |
| `perBlocks` | 整数       | `0`        | 距離が `perBlocks` ブロックに達するごとに(端数も1回と数えて)1を加えます。`0` なら何も加えません。ディメンション間の移動では距離を `0` と数えます |
| `dimension` | 整数       | `0`        | 移動がディメンションをまたぐときに加わります                                                                                                     |
| `max`       | 整数       | `0`        | この項目の最高額です。`0` は上限なしです                                                                                                         |
| `points`    | 真偽値     | `false`    | `xp` のみ。`true` のとき経験値ポイントで値段を決め、`false` のときはレベルで決めます                                                             |
| `id`        | アイテム名 | 空         | `item` のみ。支払いに使うアイテムのレジストリ名です                                                                                              |

**クールダウン。** クールダウンはプレイヤーが到着した時点から始まります。次の移動が許可されるゲーム内の時刻としてプレイヤーに保存されるため、再起動をまたいで残り、各地点のツールチップには残り秒数が表示されます。`/rdplserver portway cooldown` で設定または解除できます。

### ポートウェイを使う

**使い方。** ポートウェイを右クリックすると、そのディメンションと座標が、そのプレイヤー自身の地点リストに追加されます。リストはプレイヤーに保存されます。すでに登録済みの地点は、その旨が表示されます。そのあと移動メニューが開きます。ポートウェイの `gate` を開いていないプレイヤーや、ポートウェイが除外するディメンションにいるプレイヤーには、その旨が表示され、メニューは開きません。

**範囲の切り替え。** `"global": "toggle"` のポートウェイでは、メニュー下部の範囲ボタンで、そのポートウェイだけを自分の `scope`(`player` または `team`)とグローバルの間で切り替えられます。このボタンが見えるのは、設置したプレイヤーとオペレーターだけです。ワールド生成、構造物のテンプレート、`/setblock` で置かれたなど、どのプレイヤーも設置していないポートウェイは、オペレーターだけが操作できます。サーバーはクリックのたびに確認します。切り替えは無料で、クールダウンもありません。リストは学習済みの地点を保ち、コピーも消去もされず、元に戻すとそのポートウェイはグローバルの一覧から外れます。`allow`、`deny`、`crossDimension` の制限、`network`、ゲート、費用は、地点に対して従来どおり適用されます。選択はポートウェイのブロックエンティティに保存され、壊れて落ちたアイテムには引き継がれません。`"toggle"` は、ポートウェイのアイテムや、`scope` がすでに `global` のポートウェイでは、警告を出して無視されます。

### 地点の名前

**名前。** ポートウェイは、持っているもののうち次の順で最初のものを表示します。自分の名前、`names` の名前、ディメンションと座標の順です。自分の名前を持つのは、設置前にアイテムを金床で名前変更した場合、または構造物テンプレートか `/setblock` がブロックエンティティに文字列 `Name` を与えた場合です。`names` から取った名前は保存されないため、リストを編集すると設置済みのポートウェイも名前が変わります。名前を変更する画面はありません。

**トークンと双子の地点。** `names` の名前には `{biome}` を含めることができ、ポートウェイがあるバイオームの名前(例: `Dark Forest`)に置き換わります。プレイヤーのメニューで2つの地点が同じ名前になる場合は、それぞれの名前の後ろに座標が付き(例: `北門 (12, 64, -30)`)、ディメンションが違うときはディメンションも付きます。

### メニュー

**メニュー。** プレイヤーの地点を一覧表示します。自分の地点、グローバルの地点、チームの地点を1つの一覧にして、プレイヤーが並び替えボタンで選んだ順に並べます。順番は、近い順(現在のディメンションの地点が先に、近い順で、そのあとほかのディメンションをIDの順)、名前の A から Z 順(名前のない地点は最後に、位置の順)、新しく見つけた順(このバージョンより前に見つけた地点が最後)のいずれかです。`allow`、`deny`、`crossDimension` で除外される地点と、別の `network` の地点は表示されません。`gate`、またはディメンションが、プレイヤーがまだ開いていない[ゲート](06-the-world-1.md#ゲート)で閉ざされている地点は、ロック表示のバリアとして並び、選ぶと断りのメッセージが出ます。各地点のツールチップには、そのプレイヤーにとっての移動費用と、残りのクールダウン秒数が表示されます。

**ページと削除。** 1ページに45か所の地点が並びます。一番下の段には、前のページの矢印、並び替えボタン、ページ番号、次のページの矢印、そして `"global": "toggle"` のポートウェイでは範囲ボタンが、`slots` で指定された列に置かれます。並び替えボタンをクリックすると次の順番に切り替わり、そのツールチップには今の順番と、クリックしたときに選ばれる順番が表示されます。プレイヤーの選択はプレイヤーに保存され、再ログイン、死亡、ディメンションの移動をまたいでも残ります。選ぶまでは、メニューの `order` の設定が使われます。プレイヤー自身の地点を Shift+クリックすると、その地点を削除(忘れる)できます。グローバルの地点と、いま立っているポートウェイには効きません。地点の数に上限はなく、メニューは必要に応じてページを増やします。

**検索。** メニューの右上にある入力欄は、プレイヤーが入力するたびに一覧を絞り込みます。対象は地点の名前で、名前のない地点の場合はディメンションと座標です。大文字と小文字は区別しません。入力欄が空のときは全部の地点を表示します。新しく検索すると最初のページに戻りますが、選んだ並び順は保たれます。入力欄を右クリックすると検索語が消えます。検索は保存されません。

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| キー     | 型           | デフォルト            | 説明                                                                                                                               |
| -------- | ------------ | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| order    | テキスト     | `nearest`             | プレイヤーが選ぶまでに見える並び順です。`nearest`、`name`、`newest` のいずれか                                                     |
| previous | アイテム名   | `minecraft:arrow`     | 前のページボタンのアイコンです                                                                                                     |
| next     | アイテム名   | `minecraft:arrow`     | 次のページボタンのアイコンです                                                                                                     |
| page     | アイテム名   | `minecraft:paper`     | ページ番号のアイコンです                                                                                                           |
| sort     | アイテム名   | `minecraft:compass`   | 並び替えボタンのアイコンです                                                                                                       |
| locked   | アイテム名   | `minecraft:barrier`   | プレイヤーがまだ開いていない地点のアイコンです                                                                                     |
| scope    | アイテム名   | `minecraft:ender_eye` | 範囲ボタンのアイコンです。`"global": "toggle"` のポートウェイでだけ表示されます                                                    |
| slots    | オブジェクト | 下を参照              | 下の段の各ボタンの列(0から8)です。キー `previous`、`sort`、`page`、`next`、`scope` で指定します。デフォルト値は 0、2、4、8、6 です |

どのアイテムでも使えます。パックの独自アイテムも含みます。アイテムではないIDは一度だけログに記録され、デフォルト値が表示されます。メニューは、それを開いたポートウェイまたは移動アイテムからこれらの値を受け取ります。

**スロット。** 各ボタンは全ページで自分の列を保ち、その時点で使えないボタン(たとえば1ページ目の前のページの矢印)は列を空けたままにします。0から8の整数でない列はログに記録され、そのボタンのデフォルト値が使われます。ボタンは previous、sort、page、next、scope の順に列を取ります。ボタンの列がすでに埋まっている場合、自分のデフォルトの列が空いていればそこへ移り、そうでなければ左から最初の空いている列へ移ります。移動はログに記録されます。範囲ボタンは `"global": "toggle"` のポートウェイでのみ数えられます。

**移動。** 地点を選ぶと、移動先のポートウェイの横にある、高さ2ブロックの空きスペースにプレイヤーがテレポートします。探す順は、`facing` があれば向いている側の側面、ほかの側面、上(`tall` なら2ブロック上)、最も近い空きの場所です。乗り物に乗っていれば降り、落下距離と勢いは持ち越されません。移動音と `travelParticle` は両端で再生・表示されます。費用は移動の前に確認され、プレイヤーが到着してから初めて引かれます。クリエイティブモードやスペクテイターモードのプレイヤーは何も払わず、待つ必要もありません。移動先のブロックがなくなっているか、ポートウェイでなくなっているか、そのディメンションが存在しなくなっている場合、その地点はリストから削除され、プレイヤーに通知されます。

**構造物の中で。** ポートウェイのブロックエンティティは名前を保持し、`"toggle"` のポートウェイでは切り替えた範囲(`Global`)と設置したプレイヤー(`Placer`)も保持するため、構造物の `.nbt` テンプレート(構造物マップ、村のパーツ、設置された構造物)に保存されたポートウェイも、プレイヤーが置いたものと同じように動作します。テンプレートから設置されたポートウェイは保存された範囲を保ちますが、設置したプレイヤーは保たないため、オペレーターだけが切り替えられます。グローバルのポートウェイは、読み込まれたとき、または有効にされたときに共有リストへ加わり、壊されると外れます。

### 連れて行く

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| キー             | 型     | デフォルト | 説明                                                                                                                                                          |
| ---------------- | ------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | 真偽値 | `false`    | `true` のとき、プレイヤーが操作している乗り物も一緒に移動し、プレイヤーはそこに乗り直します。`false` のときは、乗り物は残り、プレイヤーだけが到着します       |
| `leashed`        | 真偽値 | `false`    | `true` のとき、プレイヤーにリードでつながれた10ブロック以内のモブも一緒に移動し、つなぎ直されます。`false` のときは、リードでつながれたモブはそのまま残ります |
| `pets`           | 真偽値 | `false`    | `true` のとき、おすわり中でもリードでつながれてもいない、プレイヤーのなつかせたペットが一緒に移動します。`false` のときペットは残ります                       |
| `crossDimension` | 真偽値 | `true`     | `true` のとき、上のキーで運ばれるものは別のディメンションにも一緒に行きます。`false` にすると、ディメンションをまたぐときは何も連れていきません               |

移動すると必ずプレイヤーは乗り物から降り、プレイヤーに乗っているほかのものは置いていかれます。

### 高さと向き

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` にすると、ポートウェイは扉のように高さ2ブロックになります。設置には上に空きが必要で、上下両方の半分が置かれ、どちらを壊しても両方が消えてポートウェイが1つだけドロップします。地点は下半分で、上半分を使うのは下半分を使うのと同じです。`facing` にすると、設置したプレイヤーのほうを向き、構造物テンプレートに合わせて回転・反転し、移動してきたプレイヤーはポートウェイが向いている側に、同じ向きを見て到着します。

ブロックステートは、向きがある場合は `facing`(`north`、`east`、`south`、`west`)、高さがある場合は `half`(`lower`、`upper`)をこの順にコンマでつなぎ、たとえば `facing=north,half=lower` のように指定します。パックにブロックステートがなければ、RDPL が代わりに書きます。構造物テンプレートは、扉と同じように、高いポートウェイの上下両方の半分を保持します。パックが高いポートウェイ用に独自のブロックステートを用意する場合は、アイテム用の `models/item/<name>.json` も用意してください。RDPL はパックのブロックステートからアイテムモデルを導き出さないためです。

### 移動アイテム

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

| キー      | 型     | デフォルト | 説明                                                                                                                                         |
| --------- | ------ | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `consume` | 真偽値 | `false`    | `true` のとき、プレイヤーが到着したあとにアイテムを1つ消費します。クリエイティブモードでは消費されません。`false` のときはアイテムは残ります |
| `bind`    | 真偽値 | `false`    | `true` のとき、メニューを開く代わりに、アイテムを1つのポートウェイに結び付けます。`false` のときは、アイテムを使うとメニューが開きます       |

`portway` オブジェクトには、移動に関係するポートウェイブロックのキーも指定できます: `network`、`crossDimension`、`allow`、`deny`、`gate`、`cost`、`menu`、`carry`、`travelSound`、`travelParticle`。`bind` がない場合、アイテムを使うと、そのネットワークのすべての地点が並んだメニューが開きます。立っているポートウェイはないので、現在地の表示は出ず、距離はプレイヤーから数えます。アイテムがその手から離れると、メニューは閉じます。`bind` がある場合は、そのネットワークのポートウェイでプレイヤーが知っているもの、またはグローバルのもので、`gate` を開いているものに対してスニークしながらアイテムを使うと結び付けられ、ツールチップに名前が表示されます。その後、空中でアイテムを使うと、メニューと同じ確認をすべて行ったうえで、結び付けたポートウェイへ移動します。結び付けていないアイテムは、その旨を知らせます。結び付けたポートウェイがなくなっていた場合は、結び付けが解除され、その地点は削除されます。

## モデル、ブロックステート、テクスチャ

*ブロックとアイテム*

ブロックやアイテムを定義すると、それが登録されます。*見た目*は、ゲームが使うのと同じフォルダー、同じ形式で、自分の名前空間の下に置くアセットファイルの集まりで、このバージョンではそのほとんどが自動で書かれます。

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**テクスチャを同梱すれば、残りは生成されます。** パックがブロックステートを同梱していないブロックはすべて、Modが、その種類に必要なブロックステートとモデルを書き、`<name>` をバリアントのキーとする `textures/block/<name>.png` を指します。`models/item/<name>.json` のないアイテムでは、`textures/item/<name>.png` を指すアイテムモデルを書きます。テクスチャも独自のモデルもないブロックは、`modelBlock`（デフォルトは石）の見た目を借りるので、紫と黒の四角形で描画されることは決してありません。自分の `blockstates/<name>.json` を同梱すれば、Modはそのブロックには何も生成せず、パックのものを使います。`models/item/<name>.json` も同じです。

| 種類                                                              | 探すテクスチャファイル                                                                           | 生成元                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                              | `<name>`。上面と下面には、パックが同梱していれば `<name>_top` と `<name>_bottom`                 | `cube_all`。上面か下面のテクスチャがあれば `cube_bottom_top`                                                                                                                                                                              |
| `flower`, `sapling`, `cane`, `leaves`、チェストなしの `container` | `<name>`                                                                                         | `cube_all`、`cross`、`leaves`                                                                                                                                                                                                             |
| `log`, `pillar`                                                   | 側面は `<name>`、両端は `<name>_top`                                                             | `cube_column`                                                                                                                                                                                                                             |
| `carpet`                                                          | `<name>`                                                                                         | ゲーム本来の `carpet`。テクスチャは `wool` に使い、完全な立方体にはしません                                                                                                                                                               |
| `slab`                                                            | `<name>`                                                                                         | `slab`、`slab_top`、`cube_all` のダブル                                                                                                                                                                                                   |
| `stairs`                                                          | `<name>`                                                                                         | `stairs`、`inner_stairs`、`outer_stairs`。40のステートすべてを書き出します                                                                                                                                                                |
| `fence`                                                           | `<name>`                                                                                         | マルチパートの `fence_post` と `fence_side`、手に持つ用の `fence_inventory`                                                                                                                                                               |
| `wall`                                                            | `<name>`                                                                                         | マルチパートの壁の柱と側面のテンプレート、手に持つ用の `wall_inventory`                                                                                                                                                                   |
| `pane`                                                            | 板は `<name>`、縁は `<name>_top`                                                                 | マルチパートの5つのガラス板テンプレート                                                                                                                                                                                                   |
| `door`                                                            | `<name>_top` と `<name>_bottom`、または両方を兼ねる `<name>`                                     | 8つのドアモデルと、その32のステート                                                                                                                                                                                                       |
| `trapdoor`                                                        | `<name>`                                                                                         | 向きを選べる3つのトラップドアモデル                                                                                                                                                                                                       |
| `fence_gate`                                                      | `<name>`                                                                                         | 閉じた状態と開いた状態、壁の中と外の、4つのゲートモデル                                                                                                                                                                                   |
| `ladder`, `vine`, `torch`                                         | `<name>`                                                                                         | ゲーム本来の、それぞれのテンプレート                                                                                                                                                                                                      |
| `bell`                                                            | `<name>`                                                                                         | ゲーム本来の鐘の枠を `<name>_floor`、`<name>_ceiling`、`<name>_wall`、`<name>_between_walls` として、Modの `pack_bell_body` を `<name>_body` として使い、その上に16の `attachment` と `facing` のステートを持つブロックステートを置きます |
| `crop`                                                            | `<name>_stage0` から `<name>_stage<maxAge>` まで、またはすべてを兼ねる `<name>`                  | 段階ごとに1つの `crop` モデルで、`age=0` から `7` までを対応させます                                                                                                                                                                      |
| `crop`（`tall` あり）                                             | パーツごとに `<name>_part<n>_stage0` から `<name>_part<n>_stage7` まで、またはベースのテクスチャ | パーツのブロックすべてに age ごとに1つの `crop` モデルで、`age=0` から `7` までを対応させます                                                                                                                                             |
| `flower`（`tall` あり）                                           | `<name>_part<n>`、またはベースのテクスチャ                                                       | パーツのブロックすべてに `cross` モデルを1つ                                                                                                                                                                                              |
| `portal`                                                          | `<name>`、またはネザーポータルのもの                                                             | `fullCube` のブロックには `cube_all`（1.12.2のポータルブロックと同じ）。そうでないもの、たとえばディメンションのフレームポータルには、軸ごとに1つのポータルのハーフブロック3つ                                                            |
| `banner`                                                          | 専用のシート。[旗](#旗)を参照                                                                    | ゲーム本来の旗のモデル                                                                                                                                                                                                                    |
| `container`（`chestModel` あり）                                  | `chestModel` で指定したチェストシート                                                            | Modの `pack_chest` モデル                                                                                                                                                                                                                 |

テクスチャはすべて `textures/block/` の下で探され、名前はバリアントのキーなので、`ruby_ore` として登録したブロックは `textures/block/ruby_ore.png` を求めるだけで、ほかに書くものはありません。ドア、はしご、松明、苗木、花、サトウキビ、ツタ、板のように、アイテムが平らに描かれるブロックは、手に持つときに `textures/item/<name>.png` があればそれを使い、なければブロックのテクスチャを使います。

**アイテム**は `textures/item/<name>.png` と、生成される `item/generated` モデルを使い、道具なら `item/handheld` を使います。ほかの描き方にするには `models/item/<name>.json` を同梱してください。

**流体**にモデルはまったく不要です。`still` と `flow` のテクスチャから生成されます。

**複数のバリアントを持つブロックは、複数のブロックです。** `variants` の各キーはそれぞれ登録されるので、それぞれがキーにちなんだ名前の、独自のブロックステート、モデル、テクスチャを持ちます。`blocks` プロパティを持つ共有のブロックステートはなく、ブロックステートの中にどのバリアントかを書く必要もありません。`blockstates/ruby_ore.json` はルビー鉱石のもので、`blockstates/deep_ruby_ore.json` は深層のもののブロックステートです。

### 自作する

*モデル、ブロックステート、テクスチャ*

生成されるものはすべて置き換えられます。パックが同梱するブロックステートは、ゲーム本来の形式のまま使われます。ブロックのプロパティをキーにしたバニラの `variants`、または `multipart` です。プロパティは、種類ごとのゲーム本来のものです。原木は `axis`、ハーフブロックは `type`、階段は `facing`、`half`、`shape`、ドアは `facing`、`half`、`hinge`、`open`、トラップドアは `facing`、`half`、`open`、ゲートは `facing`、`in_wall`、`open`、作物とサトウキビは `age`、苗木は `stage`、フェンスと板は `north`、`east`、`south`、`west` で、壁とツタには `up` が加わります。立てた旗は `rotation`、壁掛けの旗は `facing`、ポータルは `axis`、portway は `facing`（`facing` を設定したもの）と `half`（`tall` を設定したもの）、鐘は `attachment` と `facing` で、`powered` はキーから除かれます。`basic`、`ore`、`falling`、`leaves`、`flower`、`container` のブロック、または `facing` も `tall` も設定しない portway は、`""` をキーとする1つのステートを持ちます。

モデルは、完成したバニラのモデルではなく、テクスチャを受け取る親を指してください。`cube_all` は `all` を、`cube_column` は `end` と `side` を、`cross` は `cross` を、階段の親は `bottom`、`top`、`side` を、`fence_post` と `fence_side` は `texture` を、`template_wall_post` と `template_wall_side` は `wall` を、ガラス板のテンプレートは `pane` と `edge` を、ドアの親は `top` と `bottom` を、`template_orientable_trapdoor_*` と `template_fence_gate*` は `texture` を、`template_torch` は `torch` を、`crop` は `crop` を、`vine` と `ladder` はそれぞれ自分の名前を受け取ります。`oak_door_bottom_left` のように完成したバニラのモデルを指定したモデルは、ブロックステートに何が書かれていても、バニラのテクスチャも一緒に継承します。

### 旗

*モデル、ブロックステート、テクスチャ*

旗は、ブロックの形状とモデルの部品の形状が食い違う唯一の種類なので、詳しく説明します。

**ブロックが2つ登録されます。** 1つの定義から、自分の名前の立て旗と、壁掛け用の `<name>_wall` という名前の2つ目のブロックができます。どちらにもブロックステートが必要です。アイテムが付くのは立て旗だけで、そのアイテムが、ブロックの上面をクリックしたときは立て旗、側面をクリックしたときは壁掛けのどちらを置くかを決めます。壁掛けのブロックを直接置くことはなく、専用のアイテムも要りません。

**立てた旗は16分の1ずつ回転します。** プロパティは `rotation` で `0` から `15` までです。旗は4分の1ではなく16分の1ずつ回転するためです。ブロックステート自身の `y` は0、90、180、270しか受け付けないので、各回転は、自作の旗のモデルを親にして `transform` で回転させる、小さな専用のモデルを指します：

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

……そして `15` まで、1つずつ `-22.5` 度ずつ回していきます。符号は、回転の逆向きに回るゲーム本来の旗に合わせています。旗は南を向いたプレイヤーが置くと南を向くので、モデルは南向きに作ってください。壁掛けのブロックは、0、90、180、270の通常の4つの `facing` を持つ普通のブロックステートです。端数の回転がないためです。1.12.2のパックのForgeのブロックステートは、パックの変換時にまさにこの形に変えられます。

**モデルの高さはほぼ2ブロック分です。** 旗は配置と衝突判定では1ブロックを占めますが、描画はその外側へ大きくはみ出します。自身のブロックの上端で終わるモデルは、寸詰まりに見えます。バニラの比率は、ブロックの16分の1を単位として、そのままコピーする価値があります。

| 部位       | 開始   | 終了    |
| ---------- | ------ | ------- |
| 支柱       | `0`    | `28`    |
| 横木       | `28`   | `29.33` |
| 布         | `2.67` | `29.33` |
| 布の幅     | `1.33` | `14.67` |
| 壁掛けの布 | `-13`  | `13.67` |

つまり立て旗は `29.33` まで届き、ほぼ2ブロック分で、壁掛けの旗は、それを支えるブロックの16分の13だけ*下*に垂れます。モデルの要素は `-16` から `32` まで置けるので、どちらも収まります。壁掛けの形には支柱も横木もなく、布だけです。

**布は幅の2倍の高さがあり、テクスチャもそうする必要があります。** その面は `13.33` × `26.67` です。正方形のテクスチャをマップすると、デザインが半分の高さに潰れます。ブロックのテクスチャは、正方形でないものがアニメーションとして読み取られるため、幅の2倍の高さにすることはできません。そこで、より大きい正方形のシートの一部に布を入れる方法を使います。たとえば32×32のファイルに、布を16×32の領域として配置して `"uv": [0, 0, 8, 16]` で指定し、その隣の空きに支柱と横木の帯を置きます。UV座標はファイルの解像度にかかわらず常に0〜16なので、どのサイズでも同じ数値が使えます。

**アイテムには専用のモデルが必要です。** これほど高いモデルを継承したアイテムは、通常のブロックのスケールではスロットからはみ出してしまいます。そのため `models/item/<name>.json` に専用の `display` ブロックを書き、スケールを下げて、全体を枠の中に戻すよう平行移動してください。

**ブロックステートがなければ、シートから描かれます。** パックがブロックステートを同梱していない旗には、生成されたものが付き、ゲームの旗のレンダラーが、`textures/entity/banner/<name>.png` のシートから、バニラの旗の形で描画します。シートはバニラの旗と同じ配置です。これはこのバージョンでの追加で、立てた旗と壁掛けの旗は、それぞれのブロックステートごとにこれを決めます。

**色もパターンもありません。** パックの旗には、バニラの旗のようなレイヤーのリストがありません。デザインはテクスチャそのもので、ドアの見た目がそのテクスチャであるのと同じです。1つの定義が1つの旗です。染色やパターンの重ね付けは、パックからは手が届きません。

**指定した `material` が使われます。** 石の旗は、石と名乗るとおり、ツルハシで採掘します。

### ピクセルマップで書くテクスチャ

*モデル、ブロックステート、テクスチャ*

テクスチャは、PNGの代わりにJSONファイルにできます。PNGを置く場所に、名前全体の末尾に `.json` を付けて置きます。`textures/block/panel.png.json` は、`textures/block/panel.png` へのあらゆる要求に応えます。ほかには何も変わりません。モデルはこれまでどおり `mypack:block/panel` を指し、アトラス、ミップマップ、アニメーションの `.mcmeta` もすべて機能します。ゲームが受け取るのは、あくまでPNGだからです。サンプルのパックにはPNGが1枚もなく、すべてのテクスチャがマップです。圧縮レイヤーは、ベースのテクスチャから RDPL がメモリ上で作るピクセルマップです。レイヤーのテクスチャパスにパック内の PNG があれば、生成されたものの代わりにそれが使われます。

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

| キー      | 必須             | 値                                | デフォルト | 説明                                                                      |
| --------- | ---------------- | --------------------------------- | ---------- | ------------------------------------------------------------------------- |
| `size`    | はい、または継承 | `widthxheight`                    |            | 横と縦のピクセル数                                                        |
| `rows`    | はい、または継承 | 文字列のリスト                    |            | ピクセルの行ごとに1つの文字列。1ピクセルにつき1文字で、上から順に並べます |
| `palette` | はい、または継承 | オブジェクト                      |            | 文字から色への対応。`#RRGGBB` または `#AARRGGBB`                          |
| `extends` | いいえ           | 別のピクセルマップ                |            | このマップが出発点とするマップ                                            |
| `tint`    | いいえ           | `from` と `to` を持つオブジェクト |            | 継承したすべてを、2色の間のグラデーションに沿って色変えします             |
| `notes`   | いいえ           | オブジェクト                      |            | 文字から、その用途を説明する1行への対応。継承され、描画はされません       |

**宣言する名前はありません。** ファイル自身のパスが名前で、PNGの場合とまったく同じです。そのため `assets/mypack/textures/block/panel.png.json` にあるマップはモデルでは `mypack:block/panel` になり、`assets/mypack/textures/item/gem.png.json` にあるマップはアイテムモデルでは `mypack:item/gem` になります。ピクセルマップだけを特別に指すものはありません。ブロックもアイテムも、これまでどおりテクスチャを指定し、どちらが渡されたかを知ることはありません。つまり、PNGと同じようにブロックとアイテムのフォルダーも別々のままです。`textures/block/gem.png.json` と `textures/item/gem.png.json` は2つの異なるテクスチャで、別々の2つのファイルとしてキャッシュされます。

**好きなサイズにできます。** 1辺は最大4096までで、縦横が一致する必要もありません。`16x16` は通常のブロックの面、`16x32` はドアの半分やアニメーションに使う縦長の帯のようなサイズです。サイズは推測ではなく検証されます。ピクセルの行ごとに1行、横方向には1ピクセルにつき1文字を書いてください。そうでないとマップは拒否され、ログに該当する行と実際に見つかった内容が出力されます。パレットに色のない文字は透明のままになるので、`.` や空白は穴になります。

**テンプレートこそがこの機能の要点です。** `extends` は別のピクセルマップを `namespace:path` の形か、同じパック内なら素のパスで指定し、それを継承したファイルは `size`、`rows`、`palette` を引き継ぎます。自分で指定したものが優先され、すべてを指定する必要もないので、バリエーション1つが数色だけで済むこともあります。

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

これで完全な2つ目のテクスチャになります。形は同じで色がプルプァのものになり、テンプレートの形をあとで描き直せば、すべてのバリエーションがそれに従います。バリエーションが独自の `rows` を持ち、テンプレートのパレットを使うこともできます。これは逆の使い方で、同じ色で別の模様になります。継承は最大8段までで、ループは検出されて報告され、存在しないテンプレートを指定したマップは、空白で描画されるのではなく報告されます。

**2つのテクスチャのどちらがテンプレートになるか**は、どちらが先に描かれたかではなく、どちらがより多くの区別を持っているかで決まります。バリエーションは各文字に1色を与えるので、テンプレートが同じ文字と呼ぶピクセルは、バリエーションでもすべて同じ色になります。そのため、石の上に描いた鉱石は、石の `rows` を継承できません。石では粒の位置も普通の石と呼ばれ、バリエーションに何を書いても1つの文字を2つに分けることはできないからです。逆にすると動きます。鉱石をテンプレートにすれば、石の色調と鉱石の色調がそれぞれ別の文字を持つので、2つ目の鉱石は4色だけで済みます。

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

本当に別のパターンが欲しいバリエーションは、上のように独自の `rows` を書き、パレットだけを継承します。色が主役で形が二の次なら、そうする価値があります。形が主役なら、形をテンプレートに置き、バリエーションには色を指定させましょう。

**テンプレートは、テクスチャである必要すらありません。** マップがゲームに提供されるのは、パスが `.png` で終わるときだけです。そのため `textures/block/ore_template.json` にあるテンプレートはゲームには見えず、拡張されるためだけに存在します。一方 `textures/block/ore_template.png.json` にあるものは、`ore_template.png` への要求にも応えてしまいます。共有する形には `.png` を付けずに名前を付ければ、うっかり誰かがそれを要求することはありません。

**テンプレートはマップではなく、実際の画像にもできます。** `extends` で、どのパックでもゲーム自身でも提供している PNG を指すと、パレットの意味が変わります。キーはその画像にすでにある色、値はその代わりに置く色になります。何かをなぞったり `rows` を書いたりする必要はなく、パックはバニラやModのテクスチャを、その場で色変えできます。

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

これはバニラ本来の石に入ったルビー鉱石です。4つの粒の色が置き換えられ、ほかのピクセルはそのままです。画像に含まれない色は単に一致しないだけで、サイズは、指定しない限り画像から取られます。指定する場合は画像と一致している必要があります。

`extends` はピクセルマップを優先します。まずそのパスにあるマップを探し、どのパックも提供していない場合にだけ画像に切り替えます。どちらでもない名前は、空白で描画されるのではなく報告されます。画像をもとにした作成は、ゲーム自身のリソースを読み込むため、クライアント側の処理です。そのため専用サーバーでは行われません。

**テンプレートは、描き直すのではなく色付けもできます。** `tint` は2色を指定し、マップが継承したすべてを、その2色の間のグラデーションに沿って色変えします。継承した各色の明るさがグラデーション上の位置になるので、黒は `from` に、白は `to` になり、その間の色調は割合に応じて混ぜられます。透明度はそのままです。そのため、グレースケールのテンプレートと2色で、完全なバリエーションになります。

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` は省略でき、その場合は黒になって、`tint` は通常の乗算になります。描画時の `tintindex` と同じ形です。違いは、こちらは PNG に1回だけ描き込まれてキャッシュされるため、フレームごとのコストがなく、何も色付けしないテクスチャにも適用できることです。ただし、`grass` や `foliage` のようにバイオームに追従することはできません。

テンプレートは通常のマップのままです。開いて見ても、そのままのグレーで描画されます。2色とも `#RRGGBB`、`#AARRGGBB`、先頭が `0x` の形式を取り、そのどれでもない値の場合は、間違った色で描画するのではなく、マップを描画しません。`tint` はほかのものと同様に継承され、継承の連鎖の中で最初に見つかったものが優先されるので、バリエーション自身の `tint` は、継承元のものより優先されます。画像のテンプレートでも機能し、その場合はパレットの色の置き換えのあとに実行されます。

**`tint` は2色の間のグラデーションです。** そのため、色調がそのグラデーション上にあるテクスチャにしか向きません。鉱石の石と粒のように、無関係な2つの領域を持つ形はそうではないので、代わりにパレットを書き出す必要があります。

**テンプレートの文字が何を意味するかを知ること**は、テンプレートを拡張するときに厄介な部分で、上の `notes` ブロックはそのためにあります。文字から短い説明への対応で、パレットと同じように継承され、描画はされません。テンプレートの文字にラベルを付けておけば、それを拡張する人は、どれを上書きすればよいかが分かります。

`/rdpl pixelmap <namespace:path>` は、マップが最終的にどうなったかを報告します。連鎖上のファイルを1つずつ開かなくてもバリエーションを書けるので、確実な方法です。

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  鉱石の本体、どの塊でもほとんどを占める
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  鉱石の影、最も暗い色調
  a  #747474  86 pixel(s)  set by gem_ore.png.json   石、最も多い色調
```

すべての文字が、その色、覆うピクセル数、連鎖のどのファイルがそれを設定したか、そのファイルがそれを何の用途だと言っているか、とともに一覧されます。パスは `mypack:block/panel` のような短い形でも、完全な形でも指定できます。ピクセル数が0と出る文字は、パレットで名前が挙がっているのに、`rows` で一度も使われていないもので、多くは行のタイプミスです。

**描画された画像はディスクに保存されます。** 保存先は `rdploader/pixelmap-cache` で、名前空間ごとのフォルダーに、テクスチャ名の末尾にソースのハッシュを付けた名前で置かれます。ハッシュはマップ自身とその上のすべてのテンプレートを含む連鎖全体にかかるため、テンプレートを編集すると、それを継承するすべてのバリエーションのスタンプが変わり、すべて描き直されます。マップが描き直されると、古いファイルは削除されます。

このフォルダーは、パックをスキャンするたびにも走査され、どのパックももう提供していないマップの画像は、空になったフォルダーとともに削除されます。テクスチャの名前を変えたり、パックを外したり、マップを削除したりすると、そのキャッシュ画像もいつまでも残らず一緒に消えます。フォルダー全体を削除しても、再描画の時間がかかるだけで、ほかにコストはありません。パックのスキャンでは読み飛ばされるため、パックと間違われることもありません。

PNG が常に優先されます。`panel.png` と `panel.png.json` の両方がある場合は PNG が使われ、マップは描画されません。そのため、生成したテクスチャをあとから手描きのものに差し替えても、それを指すものは何も変更する必要がありません。

**これらのファイルを手で書く必要は、誰にもありません。** リポジトリには、`pixelmap/` に一連の流れのスクリプトが同梱されています。`png_to_pixelmap.py` は1枚のPNGをマップに変換し、`convert_pack.py` はパックが持つすべてのテクスチャを変換し、`verify_pack.py` は変換したパックのマップを描画して、もとのPNGと比較するので、元のファイルを脇に置く前に変換を信頼できます。

### 知っておきたい落とし穴

*モデル、ブロックステート、テクスチャ*

**完成したバニラのモデルを指すモデルは、バニラのテクスチャも継承します。** `torch`、`ladder`、`oak_door_bottom_left`、`wheat_stage0` はすべて自分のテクスチャを持っているので、それを指すモデルは、横に何を置いてもバニラの見た目になります。`cube_all`、`cross`、`crop` のような親モデルは、それを指定するモデルからテクスチャを受け取り、正しく動作します。ドア、トラップドア、ゲートのテンプレートも同じです。

**名前は言語ファイルから取られます。** ブロックやアイテムは、`lang/en_us.json` が名前を与えるまで、生のキーが表示されます。キーはゲーム本来のものです。ブロックと、それを設置するアイテムには `block.mypack.ruby_ore`、アイテムには `item.mypack.ruby`、クリエイティブタブには `itemGroup.mypack.tab`、流体には `fluid_type.mypack.molten_ruby` と `fluid.mypack.molten_ruby`、ポーション効果には `effect.mypack.ruby_sight`、エンティティのバリアントには `entity.mypack.angry_cow`、バイオームには `biome.mypack.ruby_forest` です。名前はそれぞれ1つで、このバージョンで同じキーを2回書く必要のあるものはありません。

## バニラにブロックを正しく扱わせる

*ブロックとアイテム*

バニラは、自分のブロックかどうかを十数か所で同一性によって調べるため、パックのブロックが当然動くはずの場面で動かないことがよくあります。2つのキーで解決できます。

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** は、ブロックが対応する植物の種類を列挙し、苗木、作物、花をその上に植えられるようにします。`plains`、`desert`、`beach`、`cave`、`water`、`nether`、`crop` です。**1.21.1** には植物の種類がまったくありません。そちらでは `behavesAs` の `bush` が `plains` と同じことをし、残りは植物自身の土のリストが決め、このキーは読まれて無視されます。

**`behavesAs`** は、バニラがそのブロックを自前のブロックの1つとして扱うようにします。

| 値        | 説明                                                                                                   |
| --------- | ------------------------------------------------------------------------------------------------------ |
| `till`    | クワがこれを耕地に変えます。コンフィグの `hoeTillsInto` で名前を指定した場合は、そのブロックに変えます |
| `path`    | シャベルがこれを土の道に変えます。`shovelPathBecomes` で名前を指定した場合は、そのブロックに変えます   |
| `bush`    | 土と同じように、花、草、苗木を植えることができ、そのまま残ります。`plantTypes` の `plains` と同じです  |
| `animals` | 草ブロックと同じように、明るい場所で動物がスポーンします                                               |

### スポーンと天候の防護

ブロックは、周囲のモブのスポーンを防いだり、周囲の地面に天候が届かないようにしたり、その両方を行ったりできます。

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** は、ブロックを中心とした立方体の範囲で自然スポーンを止めます。範囲は上下も含めて全方向に `radius` ブロックです。スポナー、スポーンエッグ、コマンド、繁殖はそのまま使えます。ブロックを置いた時点で有効になり、壊すと止まります。

| キー       | 値                           | デフォルト | 説明                                                                                                                                                                    |
| ---------- | ---------------------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1〜128                       | 32         | ブロックが届く範囲                                                                                                                                                      |
| `mobs`     | `hostile`、`passive`、`all`  | `hostile`  | 止めるモブ: モンスター、それ以外、または両方                                                                                                                            |
| `entities` | エンティティIDか種類のリスト | なし       | これらだけを止めます。範囲は `mobs` の内側のままです。不明なIDはログに記録され、無視されます。`#monster` のような種類を書くと、その種類のエンティティをすべて止めます。 |

**`blocksWeather`** は、ブロックから横に `radius` ブロック以内の、どの高さの柱にも雨と雪が届かないようにします。その場所では雪が積もらず（季節の雪も含む）、水は凍らず、大釜は満たされず、雷も落ちません。RDPLを入れたプレイヤーには、そこに降る雨や雪は見えず、雨の音も聞こえません。地面にすでにある雪は溶けます。独自の天候描画を持つディメンションでは、そこでも雨が描かれます。

| キー     | 値     | デフォルト | 説明                   |
| -------- | ------ | ---------- | ---------------------- |
| `radius` | 1〜128 | 32         | 横方向に届くブロック数 |

## アイテム

*ブロックとアイテム*

`<namespace>/items/*.json`

`variants` 内の各キーが、パックの名前空間で登録される1つのアイテムです。`ruby_apple` と `dried_ruby_apple` を含むファイルは `mypack:ruby_apple` と `mypack:dried_ruby_apple` を登録します。ファイル自身の名前はグループ分けにすぎません。それぞれのモデルは、パックが `models/item/<name>.json` を同梱していない限り、`textures/item/<name>.png` から生成されます。

すべてのキーを一度に示します。実際のファイルには必要なものだけを書きます。特定の種類向けと記されたキーは、その種類だけが読みます。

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

### アイテムの種類

*アイテム*

| 種類            | 得られるもの                                                                                                                      |
| --------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `basic`         | 通常のアイテム。`type` がないときに使われます                                                                                     |
| `food`          | 食べられ、満腹度と隠し満腹度を持ちます                                                                                            |
| `drink`         | 食べるのではなく飲み、空の容器を返します                                                                                          |
| `tool`          | マテリアルから作るツルハシ、斧、シャベル、クワ、剣                                                                                |
| `armor`         | マテリアルから作るヘルメット、チェストプレート、レギンス、ブーツ                                                                  |
| `seed`          | 自作の作物を植えます                                                                                                              |
| `potion`        | 使うと自作のポーション効果を与えます                                                                                              |
| `potion_bottle` | 自作のポーションの種類を保持し、クリエイティブタブに表示します                                                                    |
| `portway`       | ポートウェイへ移動します。すべての地点のメニューを開くか、結び付けたポートウェイへ向かいます。[ポートウェイ](#ポートウェイ)を参照 |
| `container`     | ポーチ。手に持つ、または身に着けるインベントリです。[コンテナ](#コンテナ)を参照                                                   |
| `bow`           | 独自の耐久値、修理用のアイテム、矢のダメージ、矢の速度、引き時間、拡散を持つ弓。そのキーは下に書きます                            |

`potion_bottle` は、保持できるものを `potionTypes` に列挙します。`["mypack:ruby_tonic"]` のような、ポーションの種類名の配列です。リストが空のものは何も登録されず、ログにその旨が記録されます。

```json
{
 "type": "potion_bottle",
 "potionTypes": ["mypack:ruby_tonic"],
 "splash": "mypack:splash_bottle",
 "lingering": "mypack:lingering_bottle"
}
```

| キー        | 意味                                                                                                                                    |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | `potion_bottle` や `minecraft:splash_potion` のような別のアイテム名。醸造台のガンパウダーで、この瓶がそれに変わります。デフォルト値なし |
| `lingering` | ドラゴンズブレスが `splash` の形を変えるアイテム名。そのため `splash` が必要です。デフォルト値なし                                      |

`locates` を持つ通常のアイテムはロケーターコンパスになります。右クリックでその名前に該当する最も近い場所を探してアイテムをそこへ向け、針がどこに定まったかが持ち主に伝えられます。名前は `Village` のようなバニラのストラクチャー、`minecraft:river` のようなバイオームID、または `locateAs` で登録した名前です。スタックは1個までで、`cooldown` は次の検索を受け付けない時間を決めます。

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

`locates` の名前が `#` で始まるときは構造物タグです。アイテムはそのタグに含まれる最も近い構造物を探します。

目標はスタックに保存されるため、次に右クリックするまでアイテムは目標を指し続け、ほかのディメンションでは針が回り続けます。針はアイテム自身のモデルが描き、バニラのコンパスと同じ `angle` オーバーライドを使って、1フレームにつき1項目を並べます。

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

`sleepingBag` を持つ通常のアイテムは寝袋になります。夜に頑丈なブロックの上面を右クリックすると、持ち主はその上のブロックに横になります。使える条件はベッドと同じで、夜であること、睡眠が許可されたディメンションであること、8ブロック以内に敵対的なモブがいないことです。すべてのプレイヤーが眠ると、ベッドの場合と同様に夜が明けます。起きてもリスポーン地点は変わらず、寝袋はインベントリに残ります。`cooldown` で、続けて使えないようにできます。

### 音楽ディスク

*アイテム*

```json
{
 "type": "record",
 "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| キー                 | 種類         | デフォルト | 説明                                                                                                     |
| -------------------- | ------------ | ---------- | -------------------------------------------------------------------------------------------------------- |
| `jukebox`            | オブジェクト | なし       | `record` アイテムには必須です。これがない、または `jukebox.sound` がないと、アイテムは何も登録されません |
| `jukebox.sound`      | サウンド名   | なし       | ジュークボックスが再生する曲                                                                             |
| `jukebox.ticks`      | 整数、1以上  | なし       | 曲の長さ（tick）。省略すると、曲は自然には終わりません                                                   |
| `jukebox.comparator` | 整数、-1〜15 | `-1`       | ディスクの再生中に、ジュークボックスが出すレッドストーンの強さ。`-1` は強さ1を出します                   |

### アイテムファイルのキー

*アイテム*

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

| キー                  | 必須          | 値                                                       | デフォルト             | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| --------------------- | ------------- | -------------------------------------------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | はい          | バリアント名からバリアントへのオブジェクト               |                        | エントリごとに1つのアイテム。キーがそのレジストリ名で、モデル、テクスチャ、言語キーの名前にもなります                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `type`                | いいえ        | 上記の種類のいずれか                                     | `basic`                | アイテムがどの種類になるか                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `creativeTab`         | いいえ        | タブ名                                                   | なし                   | 表示されるタブ。[クリエイティブタブ](03-blocks-and-items-2.md#クリエイティブタブ)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `material`            | ツール、防具  | マテリアル名                                             | なし                   | 自作のどのマテリアルから作られるか                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `toolClass`           | ツール        | `pickaxe`, `axe`, `shovel`, `sword`                      | なし                   | どのツールか。`sword` はバニラの剣ではなく1.12.2のツールで、3にマテリアルの `damage` を足したダメージを与え、`harvestTool` が `sword` のブロックを採掘し、採掘用のエンチャントを受け付け、薙ぎ払いも蜘蛛の巣を切ることもしません                                                                                                                                                                                                                                                                                           |
| `slot`                | 防具          | `head`, `chest`, `legs`, `feet`                          | なし                   | 身に着ける場所。`helmet`、`chestplate`、`leggings`、`boots` も使えます                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `eat`                 | 食べ物        | 真偽値                                                   | `false`                | `true` のとき、食べるアニメーションを使います。`false` のときは使いません                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `alwaysEdible`        | 食べ物        | 真偽値                                                   | `false`                | `true` のとき、満腹度が満タンでも食べられます。`false` のときは空腹のときだけ食べられ、バニラと同じです                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `useDuration`         | drink, potion | 整数、ティック                                           | `32`                   | `drink`と`potion`用：飲むのにかかる時間（ティック。20ティック＝1秒）。ほかのタイプでは無視されます                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `attackReach`         | いいえ        | 小数、ブロック                                           | `3.0`                  | メインハンドのアイテムでの一撃が届く距離。モブへの右クリックにも適用されます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `sweep`               | いいえ        | オブジェクト                                             | なし                   | フルパワーの一撃の周りにいるほかのモブにも傷を負わせます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `combo`               | いいえ        | オブジェクト                                             | なし                   | `window` ティック以内に続けた攻撃が `steps` を順に進みます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `fireSeconds`         | いいえ        | 整数、0 以上                                             | `0`                    | 当てたモブを、この秒数だけ炎上させます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `fireSkips`           | いいえ        | エンティティIDまたは種類のリスト                         | なし                   | 命中しても燃えさせないモブ。`finisher` ですでに扱うものなど。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `finisher`            | いいえ        | オブジェクト                                             | なし                   | `targets` にあるモブに、ゲームの攻撃のあとで加える止めの一撃。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `chargeLeap`          | いいえ        | オブジェクト                                             | なし                   | 使用を押し続けて離すと、プレイヤーを打ち上げます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `landingSlam`         | いいえ        | オブジェクト                                             | なし                   | 十分な滞空時間のあとの着地はダメージを与え、周囲のものすべてに影響します。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `onHit`               | いいえ        | オブジェクトの配列                                       | なし                   | 各エントリーは、攻撃が当たったときにポーション効果や範囲ダメージを与えます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `unbreakable`         | いいえ        | `true` または `false`                                    | `false`                | アイテムは損耗せず、耐久値のバーも表示されません                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `noBlockBreak`        | いいえ        | 真偽値                                                   | `false`                | メインハンドのアイテムで振っても、ブロックは壊れません（クリエイティブモードの剣と同じです）                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `attackSpeed`         | いいえ        | 小数                                                     | ツールの種類に応じます | `tool` の攻撃速度の属性。剣なら `-2.4` のようになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `cooldown`            | いいえ        | 整数、ティック                                           | `0`                    | `food`、`drink`、`potion` では、消費したあとにそのアイテムが再使用を拒む時間。`rolls` するアイテムでは、振る間隔。`runs` するアイテムでは、次に右クリックできるまでの時間で、バニラのアイテムのクールダウンの表示と同じように示されます                                                                                                                                                                                                                                                                                    |
| `container`           | 飲み物        | アイテム名                                               | なし                   | あとに残るもの。たとえば瓶。`container` のアイテムでは、このキーは代わりにポーチ自身の設定になります。[コンテナ](#コンテナ)を参照                                                                                                                                                                                                                                                                                                                                                                                          |
| `crop`                | 種            | ブロック名                                               | なし                   | 植える作物                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `soil`                | 種            | ブロック名                                               | `minecraft:farmland`   | 植えられる土台                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `rolls`               | いいえ        | `coin`, `d6`, `2d6+1`、サイコロまたはデッキ              | なし                   | 通常のアイテムで、右クリックすると `/rdplserver game` と同じように振り、パックのデフォルトの対象に知らせます。[サイコロとデッキ](08-game-modes.md#サイコロとデッキ)を参照                                                                                                                                                                                                                                                                                                                                                  |
| `rollStore`           | いいえ        | 目標の名前                                               | なし                   | `rolls` を持つアイテムで、使うたびに出目の合計を持ち主のスコアとして書き込むスコアボードの目標。存在しない目標を指定すると、チャットに一行出してロールを断ります                                                                                                                                                                                                                                                                                                                                                           |
| `portway`             | portway用     | オブジェクト                                             | なし                   | 移動アイテムの設定: 移動に関係する[ポートウェイのキー](#ポートウェイ)と、`consume`、`bind`。[移動アイテム](#移動アイテム)を参照                                                                                                                                                                                                                                                                                                                                                                                            |
| `locatesEye`          | いいえ        | 真偽値                                                   | `false`                | `true` のとき、`locates` を持つアイテムで、右クリックして場所が見つかると、持ち主から目標に向けてエンダーアイを投げ、バニラのエンダーアイと同じように飛ばします                                                                                                                                                                                                                                                                                                                                                            |
| `locatesSound`        | いいえ        | サウンドイベントID                                       | なし                   | `locates` を持つアイテムで、右クリックのたびに持ち主へ再生されるサウンド。`minecraft:entity.ender_eye.launch` のようなものです                                                                                                                                                                                                                                                                                                                                                                                             |
| `locatesRange`        | いいえ        | 整数、ブロック                                           | `0`                    | `locates` を持つアイテムで、場所が持ち主からどれだけ離れていてよいか。持ち主から水平に測ります。これより遠い場所は見つからなかったものとして扱われます。`0` は制限なしです                                                                                                                                                                                                                                                                                                                                                 |
| `curioSlot`           | いいえ        | Curiosのスロット名                                       | なし                   | アイテムを身に着けられるCuriosのスロット。アイテムの種類は問いません。Curiosが入っていなければ無視されます                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornEffects`         | いいえ        | エフェクトのリスト                                       | なし                   | アイテムがCuriosのスロットに入っている間、身に着けている人に維持されるポーションエフェクト。`potion`、`amplifier`、`ambient`、`showParticles` で書きます                                                                                                                                                                                                                                                                                                                                                                   |
| `wornAttributes`      | いいえ        | 属性変更のリスト                                         | なし                   | アイテムがCuriosのスロットに入っている間、身に着けている人に維持される属性の変更。`attribute`、`amount`、`operation` で書きます                                                                                                                                                                                                                                                                                                                                                                                            |
| `firework`            | いいえ        | オブジェクト                                             | なし                   | 右クリックで花火を打ち上げる、または炸裂させます。どの種類のアイテムでも使えます。[花火](#花火)を参照                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `locates`             | いいえ        | `Village`, `minecraft:river`                             | なし                   | 通常のアイテムでは、右クリックでその名前に該当する最も近い場所を探し、コンパスのようにアイテムをそこへ向けます。名前はバニラのストラクチャーまたはバイオーム、あるいは `locateAs` で登録した名前です。スタックは1個までです。上のロケーターコンパスの段落を参照してください                                                                                                                                                                                                                                                |
| `passesTurn`          | いいえ        | 真偽値                                                   | `false`                | `true` のとき、通常のアイテムで、右クリックすると `/rdplserver game pass` と同じように持ち主の順番をパスします。`false` のときは何もしません。[順番の交代](08-game-modes.md#順番の交代)を参照                                                                                                                                                                                                                                                                                                                              |
| `needs`               | いいえ        | オブジェクト                                             | なし                   | プレイヤーがアイテムを使うために満たす必要のあるもの。満たさないプレイヤーはアイテムで右クリックも攻撃もできず、まだ使えないと伝えられます。キーは `advancement` と、ゲートの `unlock` にある常時のキーです。`team`、`notTeam`、`anyTeam`、`tag`、`objective`（`scoreAtLeast` と共に）、`scoreOf` です                                                                                                                                                                                                                     |
| `fallImmune`          | いいえ        | 真偽値                                                   | `false`                | 防具のみ。`feet` の部位で `true` にすると、身に着けた人は落下ダメージを受けません。ほかの部位やほかの種類ではエラーがログに出て、キーは無視されます                                                                                                                                                                                                                                                                                                                                                                        |
| `explosionResistance` | いいえ        | 小数、0〜1                                               | `0`                    | 防具のみ。爆発ダメージから差し引かれる割合で、`0.1` は10%です。身に着けている部位の合計で、`1` を上限とします。防具ポイントを数える前に差し引かれます                                                                                                                                                                                                                                                                                                                                                                      |
| `knockbackResistance` | いいえ        | 小数、0〜1                                               | `0`                    | 防具のみ。身につけている間、その部位のスロットで追加されるノックバックへの耐性です。`0.6` は60パーセント、`1` は完全に無効になります。着用者の通常のノックバック耐性に加算され、外すと消えます                                                                                                                                                                                                                                                                                                                             |
| `attractItems`        | いいえ        | オブジェクト                                             | なし                   | 身に着けている間は防具、メインハンドにある間はほかのアイテムについて、落ちたアイテムを毎tick持ち主へ引き寄せます                                                                                                                                                                                                                                                                                                                                                                                                           |
| `heldSound`           | いいえ        | 音の名前                                                 | なし                   | アイテムをどちらかの手に持っているプレイヤーにループ再生される音。ライトセーバーのうなりのような音で、持ち替えるかしまうとすぐに止まります。持っている本人だけに、最大音量で方向なしに聞こえます。`sounds.json` には、ファイルを指す項目のほかに何も要りません                                                                                                                                                                                                                                                             |
| `sleepingBag`         | いいえ        | 真偽値                                                   | `false`                | `true` のとき、通常のアイテムで、ブロックの上面を右クリックすると持ち主が横になり、ベッドと同様に夜を飛ばします。リスポーン地点は変えず、消費もされません。睡眠できる場所でのみ有効で、`locates`、`rolls`、`passesTurn` があれば無視されます。`false` のときは持ち主は横になりません                                                                                                                                                                                                                                       |
| `runs`                | いいえ        | 関数ID                                                   | なし                   | 通常のアイテムでは、空中でもブロックの上でも、右クリックすると、持ち主として、サーバー上で関数を実行します。`rolls`、`locates`、`passesTurn`、`sleepingBag` の固定の動作がある場合は、そのあとに実行されます。どのパックも提供しない関数はログに記録され、何も実行されません。このキーがなければ、右クリックは以前と同じ動作をします                                                                                                                                                                                       |
| `script`              | いいえ        | テキスト                                                 | なし                   | 右クリックで実行するスクリプト。[スクリプト](09-control-1.md#スクリプト)を参照。`runs` と一緒に設定することもできます。結果が `"cancel"` のスクリプトは、アイテムのクールダウンを飛ばします                                                                                                                                                                                                                                                                                                                                |
| `scriptFile`          | いいえ        | パス                                                     | なし                   | 同じ内容を、`scripts/` の下にあり `.js` で終わるパスで指定します。[スクリプト](09-control-1.md#スクリプト)を参照                                                                                                                                                                                                                                                                                                                                                                                                           |
| `requires`            | いいえ        | Mod IDまたはパックの名前空間のリスト                     | なし                   | すべてが揃っていない場合、ファイルはスキップされます                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `weight`              | いいえ        | 0以上の数値                                              | なし                   | このアイテム（ブロックの場合はそのアイテム）の持ち運びの重さ。単位は重さのファイルのものです。すべての重さのファイルのエントリより優先されます。[アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)を参照                                                                                                                                                                                                                                                                                                       |
| `fireResistant`       | いいえ        | 真偽値                                                   | `false`                | `true` のとき、落としたアイテムは火やマグマで燃えません                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rarity`              | いいえ        | `common`、`uncommon`、`rare`、`epic`、またはチャットの色 | `common`               | 名前の色を決めるレアリティを設定します。`gold` や `dark_purple` のような色も使えます。バリアントごとの `rarity` より優先されます。不明な名前はエラーをログに出し、アイテムは `common` になります                                                                                                                                                                                                                                                                                                                           |
| `rarityWhen`          | いいえ        | オブジェクトのリスト                                     | なし                   | スタックによって変わるレアリティです。各項目は、上と同じ形で書いた `rarity` と、`nbt`（スタックの `minecraft:custom_data` に含まれているべきSNBT）、`damage`（スタックのダメージ値）のどちらか一方、または両方を持ちます。一致した最初の項目が `rarity` より優先されます。`minecraft:rarity` コンポーネントを独自に持つスタックは、そのまま残ります                                                                                                                                                                        |
| `glint`               | いいえ        | 真偽値                                                   | 変更なし               | `true`：アイテムは常にエンチャントの輝きを表示します。`false`：エンチャントされていても、決して表示しません                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enchantability`      | いいえ        | 0以上の整数                                              | 変更なし               | テーブルがそのアイテムに与えるエンチャントの良さです。どの種類のアイテムにも使えます。金は22です。アイテムをエンチャント可能にするものではありません。テーブルが受け付けるのは、耐久値があって積み重ねられないアイテム、またはエンチャントのルールが許すアイテムだけで、アイテムに合うエンチャントのみを提示します                                                                                                                                                                                                         |
| `full3d`              | いいえ        | 真偽値                                                   | `type` による          | `true`：ツールや剣のように持ちます。`false`：普通のアイテムのように持ちます。生成されるモデルの親を決めるため、パックが独自のアイテムモデルを持つ場合は何もしません                                                                                                                                                                                                                                                                                                                                                        |
| `attributes`          | いいえ        | オブジェクト                                             | なし                   | アイテム自身の属性修飾子に追加する修飾子です。例は `{"attackDamage": 4}`。長い形式の `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` では、`operation`（`0` は加算、`1` は基礎値に掛ける、`2` は合計に掛ける）と、`slot`（`mainhand`、`offhand`、`feet`、`legs`、`chest`、`head`）も指定できます。スロットを省略すると、アイテムの自然なスロットが使われます。防具なら部位のスロット、それ以外は主手です。修飾子はアイテム自身のものに加算され、すでに独自の属性修飾子を持つスタックには何もしません |
| `repair`              | いいえ        | `false`、またはアイテム ID、`#タグ`、`*`                 | なし                   | `false` で金床での修理を拒否します（同じアイテム2つの結合は可能）。文字列はアイテムを修理する素材で、バニラと同じコストになります。`true` や空の文字列はエラーをログに出し、修理は変更されません。アイテム自身の `repair` は金床のルールファイルより優先されます。`bow` では文字列がこれまでどおり弓自身の修理素材になります                                                                                                                                                                                               |

### 花火

*アイテム*

どの `type` のアイテムでも、`firework` オブジェクトを付けると、右クリックでロケットを打ち上げます。ロケットはバニラのものなので、飛行、バニラの炸裂、ダメージは通常どおり働き、その上にアイテム独自のパーティクルの炸裂が加わります。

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

| キー         | 必須   | 値                                       | デフォルト | 内容                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | ------ | ---------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | いいえ | オブジェクト                             | なし       | アイテムを右クリックすると、花火を打ち上げる、または炸裂させます                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `replaceUse` | いいえ | 真偽値                                   | `false`    | `false`：独自の右クリック動作を持つアイテム（食べ物、飲み物、ツール、`rolls`、`locates` など）はそれを保ち、花火はスニーク中だけ発射されます。独自の使い方がないアイテムは、通常のクリックで発射されます。`true`：通常のクリックで常に発射され、アイテム本来の使い方は失われます                                                                                                                                                                                                            |
| `mode`       | いいえ | `launch` または `burst`                  | `launch`   | `launch`：ロケットが `flight` の間上昇して炸裂します。`burst`：ロケットが対象の位置で即座に炸裂します                                                                                                                                                                                                                                                                                                                                                                                       |
| `on`         | いいえ | `block`、`air`、`both`                   | `block`    | `block`：ブロックを右クリックし、ロケットはバニラと同様にクリックした面に立ちます。`air`：空中で右クリックし、視線の方向に2ブロック進んだ位置から始まります。`both`：どちらでも                                                                                                                                                                                                                                                                                                             |
| `flight`     | いいえ | `0`〜`3` の整数                          | `1`        | バニラと同じ飛行時間で、`1` がおよそ1秒です                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `consume`    | いいえ | 真偽値                                   | `true`     | `true` のとき、1回の打ち上げでアイテムを1つ消費します。`false` のときは消費しません。クリエイティブでは消費しません                                                                                                                                                                                                                                                                                                                                                                         |
| `dispense`   | いいえ | 真偽値                                   | `true`     | `true` のとき、ディスペンサーがアイテムをロケットとして発射します。`launch` は向いている側へ、`burst` は正面のブロックで炸裂します。`false`：ディスペンサーは `firework` がない場合と同じようにアイテムをドロップします                                                                                                                                                                                                                                                                     |
| `explosions` | いいえ | リスト                                   | なし       | バニラの炸裂で、それぞれ下のキーを持ちます。空のリストは、バニラの炸裂もバニラのダメージもなしを意味します                                                                                                                                                                                                                                                                                                                                                                                  |
| `detonate`   | いいえ | 関数IDまたはオブジェクト                 | なし       | ロケットが爆発するたびに、サーバーでロケットの位置で実行される関数。同じ瞬間に `firework_burst` のスクリプトイベントも発火します。どのパックも提供しない関数はログに出て、何も実行されません。オブジェクトの形では `runs`、`script` または `scriptFile`、`args`、`include` を取り、すべて省略できます（[定義内のスクリプト](09-control-1.md#定義内のスクリプト) と同じ）。関数が先に、続いてスクリプトが `pos` を束縛して実行されます。失敗したスクリプトはログに出るだけで、何も変えません |
| `burst`      | いいえ | オブジェクト、またはオブジェクトのリスト | なし       | アイテム独自の炸裂：爆発時にロケットの位置から飛び散る、アイテムのパーティクルです。単一のオブジェクトは、要素1つのリストとして扱われます                                                                                                                                                                                                                                                                                                                                                   |

**`explosions` エントリのキー**

| キー               | 必須   | 値                                                     | デフォルト                   | 内容                                                                                    |
| ------------------ | ------ | ------------------------------------------------------ | ---------------------------- | --------------------------------------------------------------------------------------- |
| `shape`            | いいえ | `small_ball`、`large_ball`、`star`、`creeper`、`burst` | `small_ball`                 | その炸裂のバニラの形                                                                    |
| `colors`、`fade`   | いいえ | 16進カラーのリスト                                     | `colors` は白、`fade` はなし | 色と、その色から変わっていく色。バニラの染料と同じです                                  |
| `trail`、`twinkle` | いいえ | 真偽値                                                 | `false`                      | `true` のとき、バニラの尾を引く効果と点滅を加えます。`false` のときはどちらも加えません |

**`burst` エントリのキー**

| キー       | 必須                     | 値                                     | デフォルト                                      | 内容                                                                                                                                                                                                                                                                                      |
| ---------- | ------------------------ | -------------------------------------- | ----------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | はい                     | アイテム名                             | なし                                            | パーティクルがアイコンを表示するアイテム。ないとそのエントリはログにエラーを出して除外されます                                                                                                                                                                                            |
| `texture`  | いいえ                   | テクスチャのパス                       | なし                                            | アイテムの代わりにテクスチャから描かれるパーティクル。`mypack:particle/popcorn` は `assets/mypack/textures/particle/popcorn.png` です。クライアントにRDPLが必要で、ない場合はこのエントリのパーティクルは表示されません。`particle` と `texture` の両方がある場合は、`texture` を使います |
| `count`    | いいえ                   | `1`〜`200` の整数                      | `40`                                            | パーティクルの数                                                                                                                                                                                                                                                                          |
| `speed`    | いいえ                   | 浮動小数点数                           | `0.3`                                           | パーティクルの速さ（ブロック/ティック）                                                                                                                                                                                                                                                   |
| `pattern`  | いいえ                   | `sphere`、`ring`、`fountain`、`points` | `sphere`                                        | `sphere`：全方向。`ring`：水平な平たい円。`fountain`：上向きの円錐。`points`：`points` のリスト                                                                                                                                                                                           |
| `points`   | `pattern: points` のとき | `[x, y, z]` のリスト                   | なし                                            | 点ごとにパーティクルを1つ、その方向へ `speed` に合わせた速さで飛ばします。`count` は無視されます。使える点がないとそのエントリは除外されます                                                                                                                                              |
| `spread`   | いいえ                   | `0`〜`1` の浮動小数点数                | `0`                                             | 各方向に加えるランダムなぶれ                                                                                                                                                                                                                                                              |
| `delay`    | いいえ                   | `0`〜`40` の整数                       | `0`                                             | 爆発の何ティック後にこのエントリが、ロケットが炸裂した位置から発動するか                                                                                                                                                                                                                  |
| `sound`    | いいえ                   | サウンド名                             | `explosions` が空なら炸裂音、そうでなければなし | 爆発時にサーバーが鳴らすサウンド。バニラの炸裂は自前の音を鳴らします                                                                                                                                                                                                                      |

**どんな形もデータで決まります。** `points` パターンは書いた方向をそのまま使うので、ハートや文字、コーンの輪にもコードは要りません。形に必要なだけエントリを並べ、`delay` を使えば順番に描けます。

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

**花火のクラフト**

パックはロケットと星を、それぞれ独自のレシピとしてクラフトできます。レシピは動的なので、どちらもレシピブックにもJEIにも表示されません。クラフトしたロケットは、グリッドのフライトとバニラの爆発で打ち上げられ、アイテムの `firework` オブジェクトの `flight` と `explosions` は使われません。その独自の `burst` のエントリーは、引き続きそのオブジェクトから来ます。星のないクラフトしたロケットはバニラの爆発を持たず、バニラと同じく `explosions` は追加されません。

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

**花火ロケットのレシピのキー**

| キー        | 必須   | 値                                           | デフォルト                            | 内容                                                                                                                          |
| ----------- | ------ | -------------------------------------------- | ------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `type`      | はい   | `resourcedatapackloader:firework_rocket`     | なし                                  | レシピの種類                                                                                                                  |
| `result`    | いいえ | `id` と `count` を持つアイテムのオブジェクト | `minecraft:firework_rocket`、個数 `3` | クラフトされたロケット                                                                                                        |
| `paper`     | いいえ | アイテムのオブジェクト                       | `minecraft:paper`                     | グリッドが受け取る紙1枚                                                                                                       |
| `powder`    | いいえ | アイテムのオブジェクト                       | `minecraft:gunpowder`                 | 飛行: グリッド内の火薬の数。`1` から `maxPowder` まで                                                                         |
| `star`      | いいえ | アイテムのオブジェクト                       | `minecraft:firework_star`             | グリッド内の星ごとに、その `Explosion` からバニラの爆発を追加します。爆発のない星は何も追加しません。星の数に制限はありません |
| `maxPowder` | いいえ | 整数 `1` から `3`                            | `3`                                   | グリッドが受け取る火薬の上限                                                                                                  |

**花火の星のレシピのキー**

| キー                  | 必須   | 値                                                                | デフォルト                                                                                       | 内容                                                                                                                                       |
| --------------------- | ------ | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`                | はい   | `resourcedatapackloader:firework_star`                            | なし                                                                                             | レシピの種類                                                                                                                               |
| `result`              | いいえ | `id` と `count` を持つアイテムのオブジェクト                      | `minecraft:firework_star`、個数 `1`                                                              | クラフトされた星                                                                                                                           |
| `powder`              | いいえ | アイテムのオブジェクト                                            | `minecraft:gunpowder`                                                                            | グリッド内にちょうど1つあると新しい星を作ります。ない場合、グリッドは結果のアイテムの星を1つフェードさせ、その染料がフェードの色になります |
| `shapes`              | いいえ | `ingredient` と `shape` を持つオブジェクトのリスト                | ファイアチャージは `large_ball`、金ナゲットは `star`、クリーパーの頭は `creeper`、羽根は `burst` | 形。指定した `shapes` はバニラのリストを置き換えます。グリッド内の形のアイテムは最大1つです                                                |
| `shapes[].ingredient` | はい   | アイテムのオブジェクト                                            | なし                                                                                             | 形を与えるアイテム                                                                                                                         |
| `shapes[].shape`      | はい   | `small_ball`、`large_ball`、`star`、`creeper`、`burst` のいずれか | なし                                                                                             | 与えるバニラの形                                                                                                                           |
| `flicker`             | いいえ | アイテムのオブジェクト                                            | `minecraft:glowstone_dust`                                                                       | バニラのフリッカーを追加します。グリッド内に最大1つ                                                                                        |
| `trail`               | いいえ | アイテムのオブジェクト                                            | `minecraft:diamond`                                                                              | バニラの軌跡を追加します。グリッド内に最大1つ                                                                                              |

グリッド内の染料がバニラと同じく色を決めます。パックの星のアイテムは、バニラの星と同じ色と形のツールチップを表示します。粉と星の両方に当てはまる材料（たとえば星でもある火薬）は、先にチェックされたキーに一致します。そのため、粉と星の材料が重なる場合はサポートされていません。

**きっかけは右クリックです。** 投げる、殴るはきっかけになりません。それらを表すアイテムキーがないためです。`cooldown` は通常のアイテムキーで、打ち上げのあとに適用されます。`explosions` があるロケットは、バニラのロケットとまったく同じように近くの生き物を傷つけ、空のリストならダメージを与えません。エリトラのブーストは対象外です。

### アイテムバリアントのキー

*アイテム*

| キー         | 必須            | 値                                   | デフォルト | 説明                                                                                                                                                                                                                                                               |
| ------------ | --------------- | ------------------------------------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `maxSize`    | いいえ          | 1〜64                                | `64`       | スタックサイズ                                                                                                                                                                                                                                                     |
| `rarity`     | いいえ          | `common`, `uncommon`, `rare`, `epic` | `common`   | ツールチップでの名前の色                                                                                                                                                                                                                                           |
| `healAmount` | 食べ物          | 整数、骨付き肉半個分                 | `0`        | 回復する満腹度                                                                                                                                                                                                                                                     |
| `saturation` | 食べ物          | 小数                                 | `0.0`      | 回復する隠し満腹度                                                                                                                                                                                                                                                 |
| `tags`       | いいえ          | タグIDのリスト                       | なし       | このバリアントが書き込まれるアイテムタグ。タグファイルは自動で生成されます                                                                                                                                                                                         |
| `potion`     | 食べ物、飲み物  | `potion,duration,amplifier`          | なし       | バリアントを食べたり飲んだりしたときに与えられる効果。4つ目の部分 `true` で環境効果にできます。有益な効果はツールチップに緑で名前が出て、0より大きいと増幅値がローマ数字で続き、与える効果ではパーティクルが出ません                                               |
| `potions`    | food用、drink用 | オブジェクトのリスト                 | なし       | バリアントを食べたり飲んだりしたときに適用される複数の効果。各エントリーは `potion`（効果名）、`duration`（ティック、デフォルト値 `200`）、`amplifier`（デフォルト値 `0`）、`chance`（パーセント、デフォルト値 `100`。各エントリーは個別に抽選されます）を持ちます |

### 武器

*アイテム*

アイテムは、ゲーム標準の `3.0` ブロックより遠くまで届かせたり、標的の周りのモブにも傷を負わせたり、連続攻撃の段階を順に進めたりできます。キーはアイテムファイルの `attackSpeed` の隣に書きます。例では、ほかのキーを省いています。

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

`attackReach` は、メインハンドに持ったアイテムでの一撃が届く距離です。単位はブロックで、`0` より大きく `64` 以下にします。モブへの右クリックにも適用されます。クリエイティブモードの追加の間合いはそのまま上乗せされ、ブロックにはゲームが許す距離までしか届きません。

`sweep` は、一撃がフルパワー、つまり攻撃クールダウンの 90% を超えて当たったときに、標的の周りにいるほかのモブにも傷を負わせます。キーは次のとおりです。

| キー     | 必須   | 値                             | デフォルト | 説明                                       |
| -------- | ------ | ------------------------------ | ---------- | ------------------------------------------ |
| `shape`  | いいえ | `box`, `arc`, `line`, `circle` | `box`      | モブを選ぶ形。下を参照                     |
| `reach`  | いいえ | 小数、0.1 から 64              | `3.0`      | 形が届く距離（ブロック）                   |
| `angle`  | いいえ | 小数、1 から 360               | `90.0`     | `arc` では扇の広がり（度）                 |
| `width`  | いいえ | 小数、0.1 から 64              | `1.0`      | `line` では帯の幅（ブロック）              |
| `damage` | いいえ | 小数、0 から 10                | `0.5`      | 各モブが受ける、一撃のダメージに対する割合 |

- `box` はゲーム本来のなぎ払いです。標的の隣にいて、プレイヤーからアイテムの `attackReach` 以内（なければ `3.0`）のモブが対象です。ほかのキーは無視されます。
- `arc` はプレイヤーの前方に広がる扇で、幅が `angle` 度、長さが `reach` ブロックです。プレイヤーとほぼ同じ高さのモブが対象です。
- `line` はプレイヤーの視線に沿った、幅 `width` ブロック、長さ `reach` ブロックの帯です。
- `circle` はプレイヤーから `reach` ブロック以内にいる、ほぼ同じ高さのすべてのモブで、前でも後ろでも対象になります。

`combo` は、`window` ティック以内に続けて当てた攻撃を、一撃ごとに `steps` の段階として順に進め、最後まで進むと最初に戻します。

| キー     | 必須   | 値                     | デフォルト | 説明                                     |
| -------- | ------ | ---------------------- | ---------- | ---------------------------------------- |
| `window` | いいえ | 整数、ティック、1 以上 | `30`       | 連続と見なされる、2 回の攻撃の間隔の上限 |
| `steps`  | はい   | 段階のリスト           |            | 一撃につき 1 段階。少なくとも 1 つ       |

各段階のキーは次のとおりです。

| キー     | 必須   | 値               | デフォルト         | 説明                                                                  |
| -------- | ------ | ---------------- | ------------------ | --------------------------------------------------------------------- |
| `damage` | いいえ | 小数、0 から 100 | `1.0`              | 防具による軽減の前に、一撃のダメージへ掛ける倍率                      |
| `sweep`  | いいえ | オブジェクト     | アイテムの `sweep` | この一撃に限り、アイテムの `sweep` を置き換えます。キーは上と同じです |

コンボが進み、なぎ払いが起きるのは、フルパワーの一撃だけです。それより弱い一撃はコンボをリセットし、段階のダメージもなぎ払いも受けません。進行状況はプレイヤーごとにメモリ上で保持され、保存されることはありません。ログアウト、別のアイテムへの持ち替え、`window` の経過でリセットされます。なぎ払いは、プレイヤー、標的、味方、スペクテイター、マーカーのアーマースタンドには当たりません。各モブは、段階の倍率を掛けたあとの一撃の `damage` 倍を受けます。基本ダメージが標的の直前のダメージを上回らない一撃は、段階の倍率がかかる前にダメージ無敵時間で破棄されるため、段階で引き上げることはできません。影響するのは攻撃速度が 2 以上の場合だけです。

`fireSeconds` は、アイテムの一撃が当たるたびに、命中した対象を、その秒数（整数の秒、`0` 以上）のあいだ燃やします。`fireSkips` は、決して火をつけない生き物をIDか種類で並べます（スケルトンに `finisher` を付けた `"fireSkips": ["#skeleton"]` の例のように）。書き方は `finisher.targets` と同じです。`fireSeconds` がないと何もせず、その旨がログに出ます。

`finisher` は、同じティックの終わりに、ゲームの攻撃が完全に当たったあとで 2 撃目を加えます。ノックバック、なぎ払い、耐久の消耗も含まれます。その時点でまだ生きている標的にだけ作用し、しかも `targets` に挙げられたモブに限られます。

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

| キー         | 必須   | 値                                   | デフォルト | 説明                                                                                                                         |
| ------------ | ------ | ------------------------------------ | ---------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | はい   | エンティティ ID のリスト             |            | 止めの一撃を受けるモブ。モブはすべて ID で挙げます。種類の `#monster`、`#creature`、`#ambient`、`#water_creature` も使えます |
| `health`     | いいえ | 0 より大きい小数                     | なし       | 最初に、標的の体力をこの値に設定します                                                                                       |
| `damage`     | いいえ | 0 より大きい小数                     | なし       | そのあと、攻撃者なしでこの量のダメージを与えます                                                                             |
| `damageType` | いいえ | ダメージの種類の名前                 | `generic`  | そのダメージの種類です。名前空間のない名前は `minecraft:` になるので、パック独自のダメージの種類も使えます                   |
| `push`       | いいえ | `{ "horizontal": 0, "vertical": 0 }` | なし       | 横方向は左右どちらへも `horizontal` まで、上方向は `vertical` まで、どちらも 0 から 100 の範囲でランダムに押します           |

プレイヤー自身の一撃はそのまま残るので、止めの一撃によるキルもプレイヤーのものとして扱われます。経験値とプレイヤーキルのドロップが得られ、[モブのドロップ](04-crafting-loot-and-trade.md#モブのドロップ)の `damageTypes` の項目は止めの一撃のダメージの種類を見ます。ティックの終わりまでに死んだり、ワールドから消えたりした標的はスキップされます。

```json
{
 "onHit": [
 { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
 ]
}
```

`onHit` は、命中のたびに判定される効果を並べます。各エントリーは、一撃ごとに自分の `chance` で一度判定されます。ポーションは標的に与えられ、`radius` が 0 より大きいと、標的から指定ブロック数以内のすべてのモブにも与えられます。プレイヤー、味方、スペクテイター、マーカーのアーマースタンドには決して与えません。`extraDamage` は標的への一撃に加えられ、範囲内のそれぞれのモブには別に与えられるので、標的が2回攻撃されることはありません。範囲のダメージでアイテムが再び発動することはありません。`swept` は、`sweep` でダメージを受けたすべてのモブにもポーションを与えます。

| キー          | 必須   | 値                    | デフォルト | 説明                                                                                           |
| ------------- | ------ | --------------------- | ---------- | ---------------------------------------------------------------------------------------------- |
| `potion`      | いいえ | ポーションID          | なし       | 与える効果。ダメージだけなら省きます。`potion` も `extraDamage` もないエントリーは飛ばされます |
| `duration`    | いいえ | 整数、ティック、1以上 | `100`      | 効果の持続時間                                                                                 |
| `amplifier`   | いいえ | 整数、0以上           | `0`        | 効果のレベルから1を引いた値                                                                    |
| `chance`      | いいえ | 小数、0から1          | `1.0`      | 一撃が当たるごとの確率                                                                         |
| `radius`      | いいえ | 小数、0から16         | `0`        | `0` なら標的だけ                                                                               |
| `extraDamage` | いいえ | 小数、0から100        | `0`        | 一撃に加えられ、範囲内の各モブにも与えられる                                                   |
| `swept`       | いいえ | `true` または `false` | `false`    | `sweep` でダメージを受けたモブにもポーションを与える                                           |
| `particles`   | いいえ | パーティクル名        | なし       | 影響を受けた各モブに出るパーティクル。すべてのクライアントに見えます                           |
| `sound`       | いいえ | サウンドID            | なし       | 標的で一度だけ鳴ります                                                                         |

`unbreakable` はアイテムの耐久値を取り除くので、損耗せず、バーも表示されません。`noBlockBreak` は、アイテムをメインハンドに持っている間、サバイバーとクリエイティブの両方でブロックが壊れないようにします。どちらもRDPLのアイテムと派生アイテムで動作します。

```json
{
 "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
 "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` は `tool` のアイテムで働きます。使用を押し続けて離すと、プレイヤーは向いている方向へ、押していた時間に応じて（`maxTicks` まで）飛ばされます。`minTicks` より前に離すと何も起きません。弓を引くときと同じく、チャージ中は歩く速さが落ちます。`landingSlam` は武器のキーを持つどのアイテムでも働きます。アイテムがメインハンドにある間、空中にいた時間が数えられ、`minAirTicks` 以上の空中から着地すると、プレイヤー、味方、スペクテイター、マーカーのアーマースタンドを除き、`radius` ブロック以内のすべてのモブが、空中時間を `fullAirTicks`（最大1）で割った値に `damage` を掛けたダメージを受け、ポーションを得て、押しのけられて持ち上げられます。通常のジャンプは空中に約12ティックいるので、すべてのジャンプで叩きつけたいのでなければ、`minAirTicks` はそれより大きくしてください。2つのキーは互いに独立しています。

| キー                       | 必須   | 値                      | デフォルト | 説明                                                                                    |
| -------------------------- | ------ | ----------------------- | ---------- | --------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | いいえ | 整数、0以上             | `10`       | 離すと飛ぶまでに押し続けるティック数                                                    |
| `chargeLeap.maxTicks`      | いいえ | 整数、1以上             | `40`       | 最大の飛びに必要なティック数。`minTicks` より小さいと `minTicks` に引き上げられます     |
| `chargeLeap.upward`        | いいえ | 小数、0から8            | `1.25`     | フルチャージ時の上向きの速さ                                                            |
| `chargeLeap.forward`       | いいえ | 小数、0から8            | `1.0`      | フルチャージ時の前向きの速さ                                                            |
| `chargeLeap.cooldown`      | いいえ | 整数（ティック）、0以上 | `0`        | 飛んだあと、アイテムに入るクールダウン                                                  |
| `chargeLeap.onGround`      | いいえ | `true` または `false`   | `true`     | 地面に立っているときだけ、チャージが始まり飛びます                                      |
| `landingSlam.radius`       | いいえ | 小数、0.5から32         | `6`        | プレイヤーの周囲のブロック数                                                            |
| `landingSlam.damage`       | いいえ | 小数、0から1000         | `0`        | 空中時間が最大のときのダメージ                                                          |
| `landingSlam.minAirTicks`  | いいえ | 整数、1以上             | `5`        | 叩きつけに必要な空中時間                                                                |
| `landingSlam.fullAirTicks` | いいえ | 整数、1以上             | `35`       | 最大ダメージになる空中時間。`minAirTicks` より小さいと `minAirTicks` に引き上げられます |
| `landingSlam.potion`       | いいえ | ポーションID            | なし       | 打たれたモブごとに与える効果                                                            |
| `landingSlam.duration`     | いいえ | 整数（ティック）、1以上 | `100`      | 効果の長さ                                                                              |
| `landingSlam.amplifier`    | いいえ | 整数、0以上             | `0`        | 効果のレベルから1を引いた値                                                             |
| `landingSlam.knockback`    | いいえ | 小数、0から16           | `0`        | プレイヤーから遠ざける押し出し。ノックバック耐性で減ります                              |
| `landingSlam.lift`         | いいえ | 小数、0から4            | `0`        | 各モブを上へ押し上げる量                                                                |
| `landingSlam.particles`    | いいえ | パーティクル名          | なし       | プレイヤーの足元に出るパーティクル。すべてのクライアントに見えます                      |
| `landingSlam.sound`        | いいえ | サウンドID              | なし       | プレイヤーの足元で一度だけ鳴ります                                                      |

`bow` は、独自の弓です。キーはすべて省略でき、どれも書かなければバニラの弓になります。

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

| キー         | 必須   | 値                                      | デフォルト | 説明                                                                                                                                                             |
| ------------ | ------ | --------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | いいえ | 整数、0以上                             | `384`      | 壊れるまでの射撃数。`0` なら摩耗しません                                                                                                                         |
| `repair`     | いいえ | アイテムID、または `#` とその後の鉱石名 | なし       | 金床で修理する素材。`#gemRuby` のような鉱石名は、その鉱石辞書名を持つどのアイテムでも修理に使えます                                                              |
| `damage`     | いいえ | 小数、0以上                             | `1.0`      | 矢の基本ダメージに掛ける倍率。威力はバニラと同じく、その上に加わります                                                                                           |
| `velocity`   | いいえ | 小数、0以上                             | `1.0`      | 矢の速さに掛ける倍率。速い矢は、バニラと同じくより強く当たります                                                                                                 |
| `drawTime`   | いいえ | 小数、0.05以上                          | `1.0`      | 完全に引くまでの20ティックに掛ける倍率。`0.5` なら10ティックで引けます。引くアニメーションもこれに従うので、モデルの `pull` の値は引き続き0から1の範囲で動きます |
| `inaccuracy` | いいえ | 小数、0以上                             | `1.0`      | 矢がどれだけ外れるか。`0` なら真っ直ぐ飛びます                                                                                                                   |
| `ammo`       | いいえ | アイテムIDのリスト                      | どの矢でも | このアイテムだけが弓に装填されます。矢のアイテムでないものは普通の矢として発射され、普通の矢として拾われます                                                     |

ほかの種類のアイテムに書いた弓のキーは、ログに記録されて無視されます。モデルは自分のものです。バニラの弓のモデルと同じく、通常の `pull` と `pulling` の上書きを与えてください。

### 派生アイテム

*アイテム*

`<namespace>/items/*.json`

派生アイテムは、ほかのアイテムの動作をもとに動く独立したアイテムです。エンティティのバリアントが `entity` で元を指定するのと同じように、`item` で元のアイテムを指定します。ファイルには元のアイテムのクラスとフィールドのコピーが入り、そのコピーは独自のレジストリ名で登録されます。元のアイテムは変更されません。そこから `components` でアイテムの能力値を変え、`set` でフィールドを変え、`returns` でメソッドが固定値を返すようにし、`addTo` でアイテムをModのコレクションに加えられます。対象はアイテムだけです。元がブロックアイテムの場合はログに記録されて除外され、派生ブロックはありません。アイテムのモデルは、ほかのアイテムと同じく `assets/<ns>/models/item/<name>.json` から読み込まれます。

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

| キー          | 必須   | 値                                   | デフォルト | 動作                                                                                                                                    |
| ------------- | ------ | ------------------------------------ | ---------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | はい   | `<mod>:<item>`                       |            | コピー元のアイテムです。派生アイテムの読み込み時に登録されている必要があるため、そのアイテムを提供するModには `requires` を使います     |
| `components`  | いいえ | コンポーネント名と値のオブジェクト   | なし       | アイテムの能力値を変えます。下の `components` を参照してください                                                                        |
| `set`         | いいえ | フィールドパスと値のオブジェクト     | なし       | コピーの実際のフィールドを書き換えます。下の `set` を参照してください                                                                   |
| `returns`     | いいえ | メソッド名と定数のオブジェクト       | なし       | コピーのメソッドが定数を返すようにします。下の `returns` を参照してください                                                             |
| `calls`       | いいえ | メソッド名とスクリプトのオブジェクト | なし       | メソッドが呼ばれたときにスクリプトを実行します。下の `calls` を参照してください                                                         |
| `addTo`       | いいえ | `<fully.qualified.Class>.<member>`   | なし       | 新しいアイテムを別のクラスの静的コレクションに加えます。下の `addTo` を参照してください                                                 |
| `name`        | いいえ | テキスト                             | なし       | 表示名です。`minecraft:item_name` コンポーネントとして設定されます。`returns` の `getName` があるとそちらが優先され、ログに警告が出ます |
| `creativeTab` | いいえ | タブ名                               | なし       | アイテムが表示されるタブです                                                                                                            |
| `requires`    | いいえ | Mod ID の配列                        | なし       | 列挙したModのどれかが読み込まれていない場合、アイテムを除外します                                                                       |
| `inherits`    | いいえ | 親のアイテムファイル                 | なし       | 親のキーを引き継ぎます。子の `components`、`set`、`returns` は親のものを丸ごと置き換えるもので、マージはされません                      |

派生アイテムでも、次のキーは通常どおりの意味を保ちます: `curioSlot`（および `bauble`）、`wornEffects`、`wornAttributes`、`weight`、`attackReach`、`sweep`、`combo`、`fireSeconds`、`fireSkips`、`onHit`、`unbreakable`、`noBlockBreak`、`finisher`、`landingSlam`、`cooldown`、`firework`、`runs`、`script`、`scriptFile`、`needs`。`cooldown`、`firework`、`runs`、`script`、`scriptFile`、`needs` のいずれかを持つ派生アイテムは、右クリックで、空中でもブロックの上でも、基本アイテム自身の使用のあとにそれらを実行します。`"cancel"` を返すスクリプトは、クールダウンを飛ばします。

次のキーは派生アイテムでは何もしません。これらはRDPLのアイテムクラスに属しており、コピーはそのクラスを持たないためです。含まれているものは、それぞれ一度だけログに記録されて無視されます: `type`、`variants`、`runs`、`script`、`cooldown`、`rolls`、`rollStore`、`locates`、`locator`、`sleepingBag`、`firework`、`container`、`upgrade`、`portway`、`eat`、`alwaysEdible`、`useDuration`、`material`、`toolClass`、`slot`、`crop`、`soil`、`potionTypes`、`attackSpeed`、`rocket`、`passesTurn`、`record`、`seasonClock`、`holds`。効果がある場合、その効果はすでに元のアイテムのコンポーネントにあるか、`components`、`set`、`returns` で書き加えます。

#### フィールドとメソッドの名前

フィールドとメソッドは、`tier`、`isFoil`、`getEnchantmentValue` のようにバニラの名前で書きます。名前はまず元のアイテムのクラスから探し、そのあと上位の各スーパークラスを順に探して、最初に見つかったものを使います。メソッドの場合は、インターフェースのデフォルトメソッドを最後に探します。

引数の並びが違う複数のメソッドがある場合は、括弧の中に引数の型を書いて名前を指定します。クラス名は単純名を使い、空白は入れません: `getName(ItemStack)`、引数が2つなら `name(type,type)`。そのメソッドが1つしかない場合は、名前だけで足ります。名前があいまいな場合、ログに候補が並びます。どれにも一致しない名前はログに記録され、その項目は飛ばされます。

以前のバージョン向けに書かれたパックも読めるように、次の古い名前は別名として受け付けます:

| 場所      | 別名                    | 読み替え先                            |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | 段階の中の `enchantmentValue`         |
| `set`     | `maxUses`               | 段階の中の `uses`                     |
| `set`     | `efficiency`            | 段階の中の `speed`                    |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

このバージョンでアイテムの振る舞いを決めるものの多くは、フィールドではなくデータコンポーネントです。ツールが受けるダメージ、レア度、エンチャントの光沢、エンチャントのしやすさ、ツールが採掘できるものなどがそれにあたります。`components` は、コンポーネント名と値のオブジェクトです。各値はそのコンポーネント自身のコーデックで読み込まれるため、`/give` コマンドやデータパックのアイテムと同じ形式で、JSONとして書きます。`"minecraft:max_damage": 2000` はツールが受けるダメージを設定し、`"minecraft:tool": { ... }` はルールを含むツールコンポーネント全体を書きます。コンポーネント名は登録されたものを使い、Modが追加したものも含みます。

コピーのコンポーネントは元のアイテムのものから始まり、ここに書いた各項目がそれぞれを置き換えます。値に `null` を書くと、そのコンポーネントをコピーから取り除きます。たとえば `"minecraft:tool": null` は、素手と同じ速さでしか採掘できないツルハシになります。コーデックを持つコンポーネントではない名前や、コーデックが受け付けない値は、コーデックのメッセージとともにログに記録され、その項目だけが除外されます。残りの項目は引き続き適用されます。

ツールと防具の能力は、アイテムを作るときにコンポーネントへ読み込まれます。そのため `tier` オブジェクトを変えても能力は変わりません。`minecraft:max_damage`、`minecraft:tool`、`minecraft:attribute_modifiers` などは、代わりに `components` に書いてください。

#### `set`

`set` は、ドットで区切ったフィールドパスと値のオブジェクトです。`"tier": ...` はコピーの `tier` フィールドを書き換えます。`"tier.enchantmentValue": 30` は `tier` が持つオブジェクトの中へ進み、そこに書き込みます。静的フィールドには書き込みません。すべてのアイテムが同じ値を共有してしまうためです。コンポーネントに当たるものは、ここではなく `components` に書きます。

| JSON の値            | フィールドの型                                     | 補足                                                                                                         |
| -------------------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| 数値                 | `int`、`long`、`short`、`byte`、`float`、`double`  | 整数型では整数だけを書けます。値は型の範囲に収まる必要があります                                             |
| `true`、`false`      | `boolean`                                          |                                                                                                              |
| 文字列               | `String`、`char`                                   | `char` は1文字の文字列を取ります                                                                             |
| 文字列               | 列挙型                                             | 定数名です。大文字でも小文字でも構いません                                                                   |
| 文字列               | 段階（tier）                                       | バニラの段階名。コロンを含まない名前で、`wood`、`stone`、`iron`、`gold`、`diamond`、`netherite` のいずれか   |
| 文字列               | `ResourceLocation`                                 | `mod:name`                                                                                                   |
| 文字列               | `Component`                                        | プレーンテキストを、書かれたとおりに表示します                                                               |
| 文字列               | `ItemStack`                                        | パックファイルでほかの場所のスタックを書くときと同じ形式です。空になってはいけません                         |
| 文字列               | `Item`、`Block`、`Potion` などのレジストリエントリ | レジストリ名です。登録されている必要があります。これらの `Holder<T>` と `Supplier<T>` のフィールドも使えます |
| 配列                 | 配列、または `List`、`Set`、`Collection`           | 各要素はこの表に従います。コレクションのフィールドは追加されず、丸ごと置き換えられます                       |
| オブジェクト         | そのほかのオブジェクト                             | ネストしたオブジェクトです。下を参照してください                                                             |
| 文字列 `<ns>:<item>` | そのほかのオブジェクト                             | 同じ場所で別の派生アイテムが作ったオブジェクトを再利用します。下を参照してください                           |
| 文字列 `#<ns>:<tag>` | `TagKey` のフィールド                              | フィールドのレジストリのタグです。アイテムタグなら `#c:ingots/iron` のように書きます                         |

文字列で名前を書けるレジストリは、アイテム、ブロック、流体、エンティティの種類、モブ効果、ポーション、サウンド、属性、防具の素材、楽器、パーティクルの種類、エンチャントです。エンチャントは、ワールドが動き出してから探されます。

**ネストしたオブジェクト。** `set` の下にある JSON オブジェクトは、ファイル全体と同じ3つのキー、`set`、`returns`、`addTo` を持てます。フィールドが持つオブジェクトのコピーを変更するため、元のアイテムや同じオブジェクトを共有するほかのものは元のままです。これは書き込み時コピーで、書き込む経路上のオブジェクトだけがコピーされ、ほかのフィールドは元と同じオブジェクトを指し続けます。

段階（tier）は、修理素材を保ったまま新しい段階としてコピーされます。そのフィールドは `uses`、`speed`、`attackDamageBonus`、`enchantmentValue` です。段階のフィールドには段階の名前だけを書くこともでき、`"tier": "netherite"` は、コピーせずにそのまま設定します。段階をオブジェクトで書くのは、新しい数値が欲しいときだけにしてください。ほかの列挙型をネストしたオブジェクトとして指定すると拒否され、`java.` パッケージのオブジェクトも同様です。配列やコレクションの中には入りません。経路がそれを通ることはできず、コレクションのフィールドは JSON 配列から丸ごと置き換えられます。

レコードはオブジェクトとしてコピーされませんが、ドットで区切った経路はレコードの中を通れます。レコードは新しい値で組み直されて戻されます。`"set": { "someRecord.size": 3 }` がその例です。レコードのフィールドにない名前はログに記録されます。

オブジェクトの代わりに文字列 `"<ns>:<item>"` を書くと、同じ場所にあるその派生アイテムのオブジェクトを再利用します。この方法で2つの派生アイテムが1つの段階を共有でき、名前を指定された側が先に作られます。

#### `returns`

`returns` は、メソッド名と、そのメソッドが今後返す定数のオブジェクトです。コピーはメソッドを上書きして、その値を返します。数値、真偽値、文字列はそのまま書きます。`Component` はプレーンテキストを取り、列挙型は定数名を取り、アイテムスタックやレジストリエントリは名前を文字列で取ります。これらは全アイテムの登録後に探されるため、あとで読み込まれるアイテムの名前も指定できます。最後まで登録されていない名前はログに記録され、元の動作が残ります。

メソッドが静的、final、private、元のパッケージの外からのパッケージプライベート、または戻り値なしの場合は、拒否されてその項目は除外されます。型の違う定数も拒否されます。`returns` の下にあるネストしたオブジェクトは、引数のないメソッドにだけ使えます。メソッドが返すもののコピーで、ネストした `set` のオブジェクトと同じようにパッチされ、そのコピーをメソッドが返すようになります。

#### `calls`

`calls` は、定数を返す代わりに、ゲームがメソッドを呼んだときにスクリプトを実行します。キーは `returns` と同じようにメソッド名を指し、名前が多重定義されている場合は引数の型を付けます。各値は、ほかのRDPLスクリプトと同じように書くスクリプトです。インラインのコードには `script`、`scripts/` の下のファイルには `scriptFile` を使います。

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

| 名前   | スクリプトが受け取るもの                                                                                                                      |
| ------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | アイテム自身                                                                                                                                  |
| `args` | メソッドの引数を順番に並べたJavaScriptの配列                                                                                                  |
| `rdpl` | スクリプトのAPIです。その世界は、引数にあればその中の世界、なければオーバーワールドです。そのプレイヤーは、引数にあればその中のプレイヤーです |

スクリプトが最後に返した値が、メソッドの結果になり、戻り値の型に変換されます。数値型なら数値、真偽値なら `true` または `false`、正しいクラスのオブジェクト、アイテムスタック、列挙型、レジストリエントリなら文字列になります。`returns` が値を読むのと同じです。値がない（`undefined`）、失敗する、または型の違う値を返すスクリプトは、元のメソッドを実行したままにし、ログにはメソッドごとに1回だけ記録されます。戻り値のないメソッドもここでは使えます。その場合はスクリプトがメソッドの代わりに実行され、元のメソッドは、スクリプトが失敗したときにだけ実行されます。

スクリプトはサーバーの論理サイドでだけ実行されます。クライアントでメソッドが呼ばれた場合は、元のメソッドが実行されます。静的、final、private、または元のパッケージの外からのパッケージプライベートのメソッドは拒否され、その項目は除外されます。1つのメソッドが `returns` と `calls` の両方に書かれている場合は `calls` が優先され、ログにそのことが記録されます。

#### `addTo`

`addTo` は `<fully.qualified.Class>.<member>` の形で書きます。メンバーは静的な `Collection` フィールドか、`com.example.Registry.items()` のように空の括弧を付けた、引数のない静的ゲッターです。すべての登録が終わると、新しいアイテムがそのコレクションにまだ入っていなければ加えられます。ただし、コレクションの要素型がそのアイテムを受け入れる場合に限ります。独自のアイテム一覧を持つModに使い、コピーを元のアイテムと同じように扱わせます。ネストした `set` のオブジェクトの中では、同じキーでそのオブジェクト（段階など）をコレクションに加えます。

#### コピーが引き継がないもの

コピーは、元のフィールドをコピーした別のオブジェクトです。そのため、次のものは引き継がれません:

- `== Items.IRON_PICKAXE` のような同一性チェックや、`getClass` の比較。元のアイテムを判定するコードは、コピーを認識しません。
- 元のアイテムをキーにした登録。そのモデル、カラーハンドラ、タグ、JEI の項目、レシピです。コピーには独自のものを用意してください。
- コンストラクタの副作用。たとえば、元のコンストラクタが行った登録です。
- `set` で指定されていないフィールド。変更可能なものは元と共有されたままなので、一方のリストやマップは、もう一方と同じリストやマップになります。

#### 順序と requires

元が別の派生アイテムである、または別の派生アイテムのオブジェクトを再利用する派生アイテムは、その後に作られます。派生アイテム同士が循環して依存している場合は、そのすべてがログに記録され、除外されます。`requires` の条件を満たさない派生アイテムは飛ばされるため、別のModの元アイテムには同じ `requires` が必要です。すでに登録されているアイテム名は飛ばされます。

次の3つの場合は、アイテム全体が除外されます。元のアイテムがない、元がブロックアイテムである、または元のクラスが final である場合です。

#### 例: 独自のドリルヘッド

Immersive Engineering は、ドリルヘッドの数値をすべて、ヘッドのアイテムが持つ `perms` という1つのオブジェクトにまとめています。派生アイテムは書き込む前にそのオブジェクトをコピーするため、独自のヘッドを作るのにコードもスクリプトも必要ありません。IE の鋼のドリルヘッドをコピーして、欲しい数値を設定します。ドリルはドリルヘッドであるアイテムなら何でも受け付けるため、新しいヘッドも IE 純正のヘッドと同じようにドリルに入ります。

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

パックには、アイテムのファイルのほかに、テクスチャのファイルが2つ必要です。どちらも IE のテクスチャを再着色するため、パックに PNG は含めません。

`assets/mypack/textures/item/drillhead_tungsten.png.json` はヘッドのアイコンです。アイテムは、パックのほかのアイテムと同じように、モデルをこのテクスチャから得ます。

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` は、ドリルがヘッドに描くテクスチャです。

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

各項目の働き:

| 項目                   | 変わるもの                                                                                           |
| ---------------------- | ---------------------------------------------------------------------------------------------------- |
| `perms.drillSize`      | 掘削する範囲の幅と高さ（ブロック数）                                                                 |
| `perms.drillDepth`     | 掘り進む深さ（ブロック数）                                                                           |
| `perms.drillSpeed`     | 採掘速度                                                                                             |
| `perms.drillAttack`    | 攻撃ダメージ                                                                                         |
| `perms.maxDamage`      | 壊れるまでに受けられる摩耗量                                                                         |
| `perms.texture`        | ドリルがこのヘッドに描くテクスチャ。`textures/` の下の `mod:path` で、フォルダと `.png` は含めません |
| `perms.repairMaterial` | ヘッドを修理するアイテム。`#` で始まる文字列はアイテムタグです                                       |
| `perms.drillLevel`     | 採掘レベル。バニラの段階名（`wood`、`stone`、`iron`、`gold`、`diamond`、`netherite`）                |

`perms` はヘッドアイテムのフィールドなので、`set` はその中に入り、最初にコピーします。IE の鋼のヘッドは元の数値を保ちます。

ヘッドの説明文には 5x5x2、Netherite、速度 14、攻撃 9、耐久 20000 と表示され、ドリルは新しいテクスチャを描きます。レベルそのものを変えるには、段階の名前だけを書きます。`perms.drillLevel` の下にオブジェクトを書くと、自分の数値を持つ段階のコピーが作られますが、説明文には元になった段階の名前（Diamond など）が表示されます。

ヘッドと、それを持つドリルを自分に渡すには:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

コピーは IE の鋼のヘッドのレシピを引き継がないため、新しいヘッドには独自のレシピを用意してください。

#### 派生ブロック

`<namespace>/blocks/*.json`

派生ブロックは、ほかのブロックの動作をもとに動く独立したブロックです。派生アイテムと同じように働きますが、`item` の代わりに `block` を使います。ファイルには元のブロックのクラスとフィールドのコピーが入り、そのコピーは独自のレジストリ名で登録されます。元のブロックは変わりません。`blocks/` の中で `block` キーを持つファイルは、派生ブロックとして読まれます。コピーは独自のブロックステートを持ち、元と同じプロパティと同じ初期状態を持ちます。元が戦利品テーブル名を指定していない限り、独自の戦利品テーブル名も持ちます。さらに、生成されるブロックステート、アイテムモデル、戦利品テーブルも持つため、元のブロックと同じように描画され、自分自身をドロップします。

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| キー          | 必須   | 値                                   | デフォルト | 説明                                                                                                                                                                                            |
| ------------- | ------ | ------------------------------------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | はい   | `<mod>:<block>`                      |            | コピー元のブロックです。派生ブロックの読み込み時に登録されている必要があるため、それを用意するModには `requires` を使ってください                                                               |
| `set`         | いいえ | フィールドパスと値のオブジェクト     | なし       | コピーのフィールドを書き換えます。派生アイテムの `set` と同じように書き、ブロックステートを作る前に適用されます                                                                                 |
| `returns`     | いいえ | メソッド名と定数のオブジェクト       | なし       | コピーのメソッドが定数を返すようにします。派生アイテムの `returns` と同じように書きます                                                                                                         |
| `calls`       | いいえ | メソッド名とスクリプトのオブジェクト | なし       | ゲームがコピーのメソッドを呼んだときにスクリプトを実行します。派生アイテムの `calls` と同じように書きます。例は `useWithoutItem` です。何も返さないスクリプトは、元の動作を実行したままにします |
| `name`        | いいえ | テキスト                             | なし       | ブロックとそのアイテムの表示名です。`returns` の `getName` があると、ブロックではそちらが優先されます                                                                                           |
| `creativeTab` | いいえ | タブ名                               | なし       | ブロックのアイテムを一覧に載せるクリエイティブタブです                                                                                                                                          |
| `addTo`       | いいえ | `<fully.qualified.Class>.<member>`   | なし       | 新しいブロックを別のクラスの静的コレクションに加えます。派生アイテムの `addTo` と同じように書きます                                                                                             |
| `requires`    | いいえ | ModのIDのリスト                      | なし       | 列挙したModのどれかが読み込まれていない場合、ブロックを除外します                                                                                                                               |
| `inherits`    | いいえ | 親のブロックファイル                 | なし       | 親のキーを引き継ぎます。子の `set` は親のものを丸ごと置き換えるもので、マージはされません                                                                                                       |

フィールドとメソッドの名前、ネストしたオブジェクト、コピーが引き継がないものに関する規則は、上の派生アイテムと同じです。同じレジストリ名のブロックがすでにある場合は、そのブロックは飛ばされます。派生ブロックの場合、`Derived item {}` と書かれている下のログの行は、`Derived block {}` と読みます。

パックの `container` ブロックや検出器ブロックのコピーは、ベースと同じように動作しますが、コンテナのリンクは引き継がれず、ベースに残ります。検出器のコピーはベースの検出器名を発火します。ログには両方について警告が出ます。

#### ログのメッセージ

`{}` は、ログが埋める名前または値を表します。

| メッセージ                                                                                                                | 意味                                                                                         |
| ------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` がない、またはアイテム名ではない                                                      |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`、`returns`、`calls`、`components` のいずれかがオブジェクトではない                     |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 上のリストにあるキーが派生アイテムに含まれている                                             |
| `An item named {} is already registered, skipping the pack definition`                                                    | レジストリ名がすでに使われている                                                             |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 元のアイテムが存在しない。そのModの `requires` を追加する                                    |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | 元がブロックアイテムである                                                                   |
| `A block named {} is already registered, skipping the pack definition`                                                    | 派生ブロックのレジストリ名がすでに使われている                                               |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | ブロックのアイテムのレジストリ名がすでに使われているため、ブロックは独自のアイテムを持たない |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 元のブロックにコピーするアイテムがないため、派生ブロックもアイテムを持たない                 |
| `Derived block {} could not make its item, leaving it out`                                                                | エラーでブロックのアイテムが作れなかった。スタックトレースが続く                             |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | 元のブロックのブロックステートファイルを読めなかった                                         |
| `Registered {} derived block(s) from packs`                                                                               | 作られた派生ブロックの数を含む、まとめの行                                                   |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 元のクラスが final である                                                                    |
| `Could not make a class for derived item {}`                                                                              | コピーのクラスの定義に失敗した。スタックトレースが続く                                       |
| `Derived item {} could not be made, leaving it out`                                                                       | 別のエラーでアイテムが止まった。スタックトレースが続く                                       |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 元や再利用オブジェクトをたどる循環。その中のすべてのアイテムが除外される                     |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` と、`returns` の `getName` の両方が設定されている                                     |
| `Derived item {} could not take its components, the base components stay: {}`                                             | `components` の適用に失敗した。原因が続く。元のコンポーネントは残る                          |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | `components` の名前が登録されたコンポーネントではないか、コーデックがない                    |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | コンポーネントのコーデックが値を拒否した。そのメッセージが続く                               |
| `{} has no field named {}`                                                                                                | `set` の経路が、どのフィールドにも一致しない                                                 |
| `{} has no method named {}`                                                                                               | `returns` または `calls` の名前に一致するメソッドがない                                      |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 多重定義されたメソッドには `name(type,type)` が必要                                          |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | `returns` の2つのキーが同じメソッドを指している                                              |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | メソッドが拒否された。静的、final、private、パッケージプライベート、または戻り値なし         |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 定数の型がメソッドに合わない                                                                 |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns` のスタックかレジストリエントリが、登録されていないものを指している                 |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 引数のあるメソッドにネストしたオブジェクトを指定した                                         |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | コピー元のオブジェクトがない                                                                 |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 元のアイテムでメソッドが null を返した                                                       |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | メソッドが拒否された。静的、final、private、またはパッケージプライベート                     |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` の値が、`script` か `scriptFile` のどちらか1つを持つオブジェクトではない             |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 1つのメソッドが `returns` と `calls` の両方に書かれており、実行されるのはスクリプトだけ      |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | `calls` の2つのキーが同じメソッドを指している                                                |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | スクリプトがコンパイルできないか、エラーを投げた。メソッドごとに1回記録される                |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 返された値をメソッドの戻り値の型に変換できない。メソッドごとに1回記録される                  |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 元のアイテムでメソッドの呼び出しに失敗した                                                   |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | フィールドへの書き込みに失敗した。原因が続く                                                 |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 経路が null のフィールドを通っている                                                         |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 経路が静的フィールドで終わっている                                                           |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | null のフィールドにネストしたオブジェクトを指定した                                          |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 値がフィールドの型に合わない。値の表を参照                                                   |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 再利用するオブジェクトが、その場所に存在しない                                               |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 経路またはネストしたオブジェクトが、配列またはコレクションの中に入っている                   |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 列挙型、レコード、または `java.` のオブジェクトをネストしたオブジェクトとして指定した        |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | レコードを通る経路が、レコードにないフィールドを指している                                   |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | 経路が、レコードを持たないレコードフィールドに入っている                                     |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | ネストしたオブジェクトに `set`、`returns`、`addTo` 以外のキーがある                          |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | ネストした `set` または `returns` がオブジェクトではない                                     |
| `Could not make a material named {} for derived item {}`                                                                  | 段階のコピーに失敗した                                                                       |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` にクラスとメンバーがない                                                             |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | メンバーが見つからない                                                                       |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | メンバーがコレクションではない                                                               |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | コレクションの要素型がそのアイテムを受け入れない                                             |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` が失敗した。たとえばクラスが存在しない                                               |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | タグフィールドの `#` が、レジストリで作れるタグを指していない                                |
| `Registered {} derived item(s) from packs`                                                                                | 作られたアイテムの数を含む、まとめの行                                                       |

[目次](../../HOWTO.md#日本語) · [← 前へ](02-how-packs-work.md) · [次へ →](03-blocks-and-items-2.md)
