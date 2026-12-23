[目次](../../HOWTO.md#日本語) · [← 前へ](02-how-packs-work.md) · [次へ →](03-blocks-and-items-2.md)

# ブロックとアイテム

## ブロック

*ブロックとアイテム*

`<namespace>/blocks/*.json`

ファイルのパスがそのままブロックのレジストリ名になるので、`mypack/blocks/ruby_ore.json` は `mypack:ruby_ore` を登録します。`variants` の中のキーは、その1つのブロックのメタデータの値を指す名前で、独立したブロックではありません。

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

### 種類

*ブロック*

| 種類         | 得られるもの                                                                                                                                                                                                    |
| ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | 通常のブロック。`type` がない場合に使われます                                                                                                                                                                   |
| `ore`        | 自分自身以外のものをドロップし、幸運とシルクタッチが効きます                                                                                                                                                    |
| `falling`    | 砂や砂利のように落下します                                                                                                                                                                                      |
| `slab`       | 下付き、上付き、ダブルがあり、手に持った2つが合体します                                                                                                                                                         |
| `stairs`     | 角や斜面を自動で処理します                                                                                                                                                                                      |
| `fence`      | 隣のブロックや、他のModのフェンスと接続します                                                                                                                                                                   |
| `pane`       | ガラス板のように接続します                                                                                                                                                                                      |
| `wall`       | 丸石の壁のように接続し、柱の形もあります                                                                                                                                                                        |
| `door`       | 高さ2ブロックで、手で開き、レッドストーンにも反応します。バリアントは1つだけで、残りのメタデータが蝶番、向き、開いているかどうかを保持します                                                                    |
| `trapdoor`   | ブロックの上部または下部につく蝶番付きの板で、手またはレッドストーンで開きます。バリアントは1つで、メタデータが向き、上下の半分、開いているかどうかを保持します                                                 |
| `fence_gate` | フェンスの列にあるゲートで、手またはレッドストーンで開き、壁と接する場所では低くなります。バリアントは1つ                                                                                                       |
| `banner`     | 柱の上、または壁に付く旗で、立てたときの回転は16通り、独自のデザインを持てます。壁に掛けるものとして、`<name>_wall` という2つ目のブロックも登録します                                                           |
| `ladder`     | 登れて、壁に沿って設置します                                                                                                                                                                                    |
| `torch`      | 壁と床への設置に対応し、パーティクルを出します                                                                                                                                                                  |
| `portway`    | 使ったプレイヤーの地点リストに自分を追加し、その中のどこへでも、ディメンションをまたいで移動できるメニューを開くブロック。ブロックエンティティは名前だけを保持する                                              |
| `bell`       | 1.14以降の村にある鐘のようなブロック。側面を使う、レッドストーン、飛び道具が当たるのいずれかで鳴り、フレームの中で揺れ、近くの襲撃者を発光させます。バリアントは1つで、メタデータが向きと吊り下げ方を保持します |
| `log`        | 設置した面に合わせて回転し、鉱石辞書の `logWood` として登録されるので、伐採系の処理やBlast Plasterが幹として扱います                                                                                            |
| `pillar`     | `log` と同じく設置した面に合わせて回転しますが、鉱石辞書には登録されないので、伐採系の処理やBlast Plasterの対象になりません                                                                                     |
| `carpet`     | バニラのカーペットのように、高さがブロックの16分の1しかない薄いブロック。空気の上には置けず、下のブロックがなくなると壊れてドロップします                                                                       |
| `leaves`     | 腐り、ハサミで刈れ、色が付き、苗木をドロップし、鉱石辞書の `treeLeaves` として登録されます                                                                                                                      |
| `sapling`    | 木、または独自の構造物に成長します                                                                                                                                                                              |
| `crop`       | 段階を経て成長し、種と収穫物のアイテムをドロップします。`tall` を付けると、複数ブロックの高さになります                                                                                                         |
| `flower`     | 土の上に立つ1ブロックの植物。`tall` を付けると、複数ブロックの高さになり、丸ごと設置されます                                                                                                                    |
| `cane`       | サトウキビやサボテンのように、縦方向に伸びます                                                                                                                                                                  |
| `vine`       | ブロックの側面に登り、垂れ下がります                                                                                                                                                                            |
| `portal`     | 入ったものを別のディメンションに送ります                                                                                                                                                                        |
| `container`  | プレイヤーが開けるインベントリを持ち、サイズは自由で、初めて開いたときにルートテーブルから中身を自分で満たせます。通常のブロックまたはチェストのどちらか、パックが求めるほうとして描画されます                  |

### ファイルのキー

*ブロック*

| キー                         | 必須                                                | 値                                                         | デフォルト                                                                                         | 動作                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------- | --------------------------------------------------- | ---------------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | はい（`compressable` が `of` を指定する場合を除く） | バリアント名からバリアントへのオブジェクト                 |                                                                                                    | 各メタデータの値につき1エントリ。キーが、ブロックステート、モデルのパス、言語キーでのその値の名前になります。レジストリ名はファイル自身のパスから決まります                                                                                                                                                                                                                                                                                                       |
| `type`                       | いいえ                                              | 上記の種類のいずれか                                       | `basic`                                                                                            | ブロックの形状を決めます                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `material`                   | いいえ                                              | [ブロックのマテリアル](11-reference.md#値の一覧)のいずれか | `rock`; `banner`: `wood`                                                                           | 採掘の挙動、ピストン、火、液体                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `soundType`                  | いいえ                                              | [サウンドタイプ](11-reference.md#値の一覧)のいずれか       | `stone`。`log` は `wood`、`leaves` と `crop` は `plant`、`stairs` と `wall` は `modelBlock` のもの | 足音、破壊、設置のサウンド                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `mapColor`                   | いいえ                                              | [マップの色](11-reference.md#値の一覧)のいずれか           | マテリアルから決まる                                                                               | マップ上での見え方                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `harvestTool`                | いいえ                                              | `pickaxe`、`axe`、`shovel`                                 | `pickaxe`                                                                                          | 採掘に使うツール                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `harvestToolLevel`           | いいえ                                              | 整数、0以上                                                | `0`                                                                                                | 0は木、1は石、2は鉄、3はダイヤモンド。より高い素材の道具では、より大きな `harvestLevel` の値になります                                                                                                                                                                                                                                                                                                                                                            |
| `silkHarvest`                | いいえ                                              | 真偽値                                                     | `true`                                                                                             | `true` のとき、シルクタッチでブロックそのものが手に入ります。`false` のときは手に入りません                                                                                                                                                                                                                                                                                                                                                                       |
| `opensWith`                  | いいえ                                              | アイテムID                                                 | なし                                                                                               | ブロックを金庫にします。壊すとブロックそのものをドロップし、指定したアイテムで右クリックすると1つ消費して、ブロックの破壊サウンドを鳴らし、バリアントの `drops` リストの中身を出して、ブロックを取り除きます。ほかのクリックでは、言語ファイルのアクションバーの行 `tile.<pack>:<block>.<variant>.locked` が表示されます                                                                                                                                          |
| `openSound`                  | いいえ                                              | サウンド名                                                 | 破壊のサウンド                                                                                     | 金庫が開くときに、破壊のサウンドの代わりに鳴らすもの                                                                                                                                                                                                                                                                                                                                                                                                              |
| `expDrop`                    | いいえ                                              | `min` と `max` を持つオブジェクト                          | なし                                                                                               | シルクタッチなしで壊したときにドロップする経験値                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `creativeTab`                | いいえ                                              | タブ名                                                     | なし                                                                                               | 表示されるタブ                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `renderLayer`                | いいえ                                              | `solid`、`cutout`、`cutout_mipped`、`translucent`          | 種類に合わせる                                                                                     | 描画のしかた。デフォルトは、`pane` と `leaves` が `cutout_mipped`、`sapling`、`flower`、`cane`、`vine`、`ladder`、`torch`、`door`、`trapdoor`、`bell` が `cutout`、`portal` が `translucent`、それ以外は `solid` です（`opaque` が false なら `cutout`）。自分で用意したモデルにも適用され、指定した値が優先されます                                                                                                                                              |
| `opaque`                     | いいえ                                              | 真偽値                                                     | `true`                                                                                             | `true` のとき、視線と光を完全に遮ります。`false` のときは視線と光が通ります。`sapling`、`flower`、`crop`、`cane`、`vine` ではデフォルトが `false` です                                                                                                                                                                                                                                                                                                            |
| `fullCube`                   | いいえ                                              | 真偽値                                                     | `opaque` と同じ                                                                                    | `true` のとき、空間全体を満たします。`false` のときは満たしません                                                                                                                                                                                                                                                                                                                                                                                                 |
| `lightOpacity`               | いいえ                                              | 0から255                                                   | 不透明なら `255`、そうでなければ `0`                                                               | 吸収する光の量                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `slipperiness`               | いいえ                                              | 小数                                                       | `0.6`                                                                                              | 氷は `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `flammability`               | いいえ                                              | 整数                                                       | `0`                                                                                                | 火が燃やしやすい度合い                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `fireSpread`                 | いいえ                                              | 整数                                                       | `0`                                                                                                | そこから火が燃え広がりやすい度合い                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enchantPower`               | いいえ                                              | 0〜15                                                      | `0`                                                                                                | このブロックが、本棚と同じようにエンチャントテーブルの周囲の輪に置かれたときに、テーブルの力にどれだけ加わるか。本棚は `1` です。テーブルが読み取る力は全部で最大15です                                                                                                                                                                                                                                                                                           |
| `explosionResistanceDivisor` | いいえ                                              | 小数                                                       | `1.0`                                                                                              | 爆発に対する各バリアントの `resistance` を割ります                                                                                                                                                                                                                                                                                                                                                                                                                |
| `modelBlock`                 | いいえ                                              | ブロック名                                                 | `minecraft:stone`                                                                                  | 自分のモデルがないときに借りるモデルのブロック                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `modelMeta`                  | いいえ                                              | 整数                                                       | `0`                                                                                                | そのモデルのどのバリアントか                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `itemModel`                  | いいえ                                              | `state`、`item`                                            | `state`                                                                                            | `state` はブロックステートに従い、`item` は専用のファイルを探します                                                                                                                                                                                                                                                                                                                                                                                               |
| `tint`                       | いいえ                                              | `biome`、`none`、または16進カラー                          | なし                                                                                               | 表示にはモデルに `tintindex` が必要です                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `plantTypes`                 | いいえ                                              | [植物の種類](11-reference.md#値の一覧)のリスト             | なし                                                                                               | その上に植えられるもの                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `behavesAs`                  | いいえ                                              | `till`、`path`、`bush`、`animals` のリスト                 | なし                                                                                               | 引き継ぐバニラの挙動                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `blocksSpawns`               | いいえ                                              | `radius`、`mobs`、`entities` を持つオブジェクト            | なし                                                                                               | このブロックから `radius` 以内で自然発生するモブを止めます。[スポーンと天候の防護](#スポーンと天候の防護) を参照                                                                                                                                                                                                                                                                                                                                                  |
| `blocksWeather`              | いいえ                                              | `radius` を持つオブジェクト                                | なし                                                                                               | このブロックから `radius` 以内の柱の上で雨と雪を止めます。[スポーンと天候の防護](#スポーンと天候の防護) を参照                                                                                                                                                                                                                                                                                                                                                    |
| `bounds`                     | いいえ                                              | 0から1の6つの数値のリスト                                  | フルブロック                                                                                       | 照準を合わせたときの輪郭で、`[x1, y1, z1, x2, y2, z2]` と書きます。`collision` で別に指定しない限り、当たり判定のボックスにもなります                                                                                                                                                                                                                                                                                                                             |
| `collision`                  | いいえ                                              | `false`、または0から1の6つの数値のリスト                   | ブロック自身の形                                                                                   | エンティティがぶつかって立つ範囲で、`[x1, y1, z1, x2, y2, z2]` と書きます。`false` のときはすり抜けます。不正なボックスや値はログに残り、無視されます                                                                                                                                                                                                                                                                                                             |
| `speedFactor`                | いいえ                                              | 0以上の数値                                                | `1`                                                                                                | エンティティがブロック上にいる間、毎ティックの速度にこの値を掛けます。`1` より小さいと遅くなり、大きいと速くなります                                                                                                                                                                                                                                                                                                                                              |
| `jumpFactor`                 | いいえ                                              | 0以上の数値                                                | `1`                                                                                                | このブロックから跳ぶモブやプレイヤーのジャンプ力に掛けます。`0` でジャンプできなくなります。スライムと乗馬の馬は影響を受けません                                                                                                                                                                                                                                                                                                                                  |
| `requires`                   | いいえ                                              | Mod IDまたはパックの名前空間のリスト                       | なし                                                                                               | すべてが揃っていない場合、ファイルはスキップされます                                                                                                                                                                                                                                                                                                                                                                                                              |
| `particle`                   | 松明のみ                                            | `none`、`flame`、`colored`                                 | `flame`                                                                                            | 松明の上に出るパーティクル。どのブロックのパーティクルかは `particles` を参照してください                                                                                                                                                                                                                                                                                                                                                                         |
| `particleColor`              | 松明のみ                                            | 16進カラー                                                 | `FFFFFF`                                                                                           | `particle` が `colored` のときに使われます                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `smoke`                      | 松明のみ                                            | 真偽値                                                     | `true`                                                                                             | `true` のとき、煙を出します。`false` のときは出しません                                                                                                                                                                                                                                                                                                                                                                                                           |
| `contactDamage`              | いいえ                                              | オブジェクト                                               | なし                                                                                               | ブロックの上に立つものにダメージを与えます。[接触ダメージとパーティクル](#接触ダメージとパーティクル)を参照                                                                                                                                                                                                                                                                                                                                                       |
| `particles`                  | いいえ                                              | オブジェクトのリスト                                       | なし                                                                                               | ブロックが自分で出すパーティクル。どの種類にも使えます。[接触ダメージとパーティクル](#接触ダメージとパーティクル)を参照                                                                                                                                                                                                                                                                                                                                           |
| `randomTick`                 | いいえ                                              | オブジェクト                                               | なし                                                                                               | ブロックが自身のランダムティックで別のブロックに変わります。`becomes` は変わった後のブロック状態（必須）、`chance` はランダムティックごとの確率（`0`〜`1`、デフォルト `1`）、`sound` は変わるときにブロックで鳴る音（デフォルトはなし）です。ワールドの `randomTickSpeed` は 0 より大きい必要があります。普通のブロックとそれを元にした種類に効き、植物、流体、独自のティックを持つほかの種類には効きません。`spreadsOnto` のあるブロックは今までどおり広がります |
| `detector`                   | いいえ                                              | 名前（例 `gate_sensor`）                                   | なし                                                                                               | ブロックがレッドストーンの変化を報告するようにします。`powered` ブロックステートを持ち、レッドストーンの電力が届いたり離れたりするたびにオンとオフが切り替わり、`detector_change` イベントを発火します。`basic`、`ore`、`container` のブロックにだけ効き、バリアントは最大8つ（メタ 0〜7）です。それ以外では RDPL がエラーをログに残し、`detector` を無視して、バリアントはそのまま残します                                                                       |
| `detectorOnPlace`            | いいえ                                              | 真偽値                                                     | `false`                                                                                            | `detector` があるときのみ。`true`：ブロックを置いたとき、電力の有無にかかわらず `detector_change` も発火します。`false`：あとで電力が変化したときのみ発火します                                                                                                                                                                                                                                                                                                   |
| `leafSapling`                | 葉のみ                                              | ブロック名                                                 | なし                                                                                               | ドロップする苗木                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `leafSaplingChance`          | 葉のみ                                              | 整数                                                       | `5`                                                                                                | 壊した葉が苗木をドロップする確率（パーセント、0〜100）。高いほどドロップしやすくなり、幸運1レベルごとに2加算されます                                                                                                                                                                                                                                                                                                                                              |
| `seed`                       | 作物のみ                                            | アイテム名                                                 | `minecraft:wheat_seeds`                                                                            | 植えるアイテムであり、未熟な作物がドロップするもの                                                                                                                                                                                                                                                                                                                                                                                                                |
| `produce`                    | 作物のみ                                            | アイテム名                                                 | `minecraft:wheat`                                                                                  | 収穫で得られるもの                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `maxAge`                     | 作物のみ                                            | 整数                                                       | `7`                                                                                                | 成長段階の数                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `growth`                     | 植物のみ                                            | オブジェクト                                               | なし                                                                                               | [成長](#成長)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tall`                       | 作物、花                                            | オブジェクト                                               | なし                                                                                               | 複数ブロックの高さになります。[背の高い植物](#背の高い植物)を参照                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sapling`                    | 苗木のみ                                            | オブジェクト                                               | なし                                                                                               | [苗木](#苗木)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `needsOxygen`                | 作物、花、苗木、葉                                  | 真偽値                                                     | `true`                                                                                             | `true` のとき、GalaxySpace 使用時に、`crop`、`flower`、`sapling`、`leaves` が酸素のない場所で枯れます。`false` のときは酸素不足で枯れることはありません。[酸素](#酸素)を参照                                                                                                                                                                                                                                                                                      |
| `portal`                     | ポータルのみ                                        | オブジェクト                                               | なし                                                                                               | [ポータルとゲート](06-the-world-2.md#ポータルとゲート)を参照                                                                                                                                                                                                                                                                                                                                                                                                      |
| `container`                  | コンテナのみ                                        | オブジェクト                                               | なし                                                                                               | [コンテナ](#コンテナ)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portway`                    | ポートウェイのみ                                    | オブジェクト                                               | なし                                                                                               | [ポートウェイ](#ポートウェイ)を参照                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `bell`                       | 鐘のみ                                              | オブジェクト                                               | なし                                                                                               | [鐘](#鐘)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tagged`                     | いいえ                                              | `true` または `false`                                      | `true`                                                                                             | `log` 専用。`false` にすると、`pillar` と同じく、鉱石辞書の `logWood` にブロックが入りません                                                                                                                                                                                                                                                                                                                                                                      |
| `weight`                     | いいえ                                              | 0以上の数値                                                | なし                                                                                               | ブロックのアイテムの持ち運びの重さ。単位は重さのファイルのものです。すべての重さのファイルのエントリより優先されます。[アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)を参照                                                                                                                                                                                                                                                                        |

`detector` を持つブロックは、レッドストーンの変化をスクリプトに報告し、[`detector_change` イベント](09-control-1.md#スクリプトイベント)として届けます。その `powered` の状態はワールドと一緒に保存されるため、再起動しても失われません。どちらの状態も、ブロックステートファイルがすでに指定しているバリアントで描画され、モデルは両方で同じなので、ブロックステートに `powered` のバリアントは必要ありません。電力が来ている場所の隣に置かれた検出器は、`detectorOnPlace` が `true` でない限り、発火せずに powered として記録されます。すでに置かれているブロックに `detector` を足すと、電力なしで読み込まれ、次の隣接ブロックの更新で報告します。検出器に電力が入っている状態でパックから `detector` を取り除くと、そのブロックは名前のない代替バリアントとして読み込まれるので、キーを消す前に検出器の電力を切ってください。

### 接触ダメージとパーティクル

*ブロック*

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

流体以外のどのブロックタイプも両方のキーを使えます（流体は `creatures` のキーを使います）。`contactDamage` は、バニラのマグマと同じように、ブロックの上に立つ生き物にダメージを与えます。`every` ティックごとに、それぞれが `damageType` のダメージを `amount` 受けます。スニークしているプレイヤーも、`sneakSafe` が `true` でない限りダメージを受けます。これはマグマと同じ動作です。アイテムやそのほかの生き物でないエンティティはダメージを受けません。`particles` は、各エントリーを、ブロックの近くのすべてのクライアントで1秒に数回描画します。指定した `chance` の確率で、ブロックの中心から `spread` ブロック以内のランダムな位置に、上面に沿って `type` のパーティクルを `count` 個出します。バリアントが独自に持つ `contactDamage` や `particles` は、ファイルの設定を置き換えます。圧縮レイヤーはどちらもコピーしません。

| キー                            | 必須   | 値                      | デフォルト  | 内容                                                                                                               |
| ------------------------------- | ------ | ----------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------ |
| `contactDamage.amount`          | いいえ | 小数、0から1000         | `1.0`       | 1回のダメージ量。`0` はダメージなし                                                                                |
| `contactDamage.damageType`      | いいえ | テキスト                | `hot_floor` | ダメージの種類: `hot_floor`、`in_fire`、`on_fire`、`lava`、`drown`、`magic`、`wither`、`generic`、または独自の名前 |
| `contactDamage.every`           | いいえ | 整数（ティック）、1以上 | `20`        | 攻撃の間隔（ティック）                                                                                             |
| `contactDamage.skipsFireImmune` | いいえ | `true` または `false`   | `true`      | `true`: 火に耐性のある生き物はダメージを受けません                                                                 |
| `contactDamage.sneakSafe`       | いいえ | `true` または `false`   | `false`     | `true`: スニークしているプレイヤーはダメージを受けません                                                           |
| `particles[].type`              | はい   | パーティクル名          |             | パーティクル。ハートのスタイルの `particle` キーが受け付ける名前で指定します。引数が必要なものは無視されます       |
| `particles[].chance`            | いいえ | 小数、0から1            | `0.2`       | ゲームがブロックを更新するたびに、パーティクルが出る確率                                                           |
| `particles[].count`             | いいえ | 整数、1から16           | `1`         | 1回に出るパーティクルの数                                                                                          |
| `particles[].spread`            | いいえ | 小数、0から4            | `0.5`       | 中心からどれだけ離れ、上面からどれだけ上に出るか                                                                   |

### 圧縮レイヤー

*ブロック*

`compressable` は、ブロックファイルで最も小さいメタ値のバリアントの上にレイヤーを積み重ねます。そのバリアントがレイヤー 0 になり、1 つのファイルにつき 1 セットだけ作られます。レイヤー 1〜16 はメタ 0〜15 の `<name>_compressed` になり、レイヤー 17〜20 は `<name>_compressed_2` のメタになります。硬度と爆発耐性はレイヤーごとに増え、各レイヤーは自身をドロップし、ツールと音は元のブロックから受け継ぎます。

各レイヤーには鉱石辞書名 `compressed<Name><n>x` も付き、ひとつ下のレイヤーより暗く、枠が大きくなるテクスチャを使います。燃えるベースのブロックでは、各レイヤーの燃焼時間が下のレイヤーの 10 倍になります。

`container` のブロック、または `detector` を持つブロックは、レイヤーがどちらも持たない普通のブロックなので、ベースにはできません。RDPLはエラーをログに記録し、そのブロックのレイヤーは作りません。

独自のブロックを持たないファイルでは、代わりに `item` を使ってアイテムを圧縮できます。その場合、レイヤー 0 は RDPL が作るブロックになります。アイテム 9 個からそのブロックが作られ、ブロックからはアイテム 9 個に戻せます。`<name>_compressed` のメタ 0 を使うため、このブロックがレイヤー 0〜15 を持ち、`<name>_compressed_2` が残りを持ちます。テクスチャはアイテム自身のもので、アイテムの色の背景の上で暗くしたものです。Additional Compression と同じく、レイヤー 0 の硬度は 6 で、燃焼時間はアイテム 1 個の 10 倍です。鉱石辞書名はレイヤー 0 で `compressed<Name>1x` から始まるため、アイテム名のファイルは Additional Compression と同じ名前になります。

レイヤーを自分で描くには、RDPL が描く場所に PNG を置きます: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`。`<namespace>` はファイルの名前空間、`<n>` はレイヤー番号です。RDPL が描くのは、パックに含まれないレイヤーだけなので、1 つのレイヤーだけでも全部でも差し替えられます。RDPL の暗くする処理と枠はそのままに別の画像から始めたい場合は、代わりにファイルに `texture` を指定してください。すべてのレイヤーがそこから作られます。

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

| キー      | 必須                                | 値                                     | デフォルト                 | 説明                                                                                                                                                                                                                                                                                                                                                            |
| --------- | ----------------------------------- | -------------------------------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | はい（`item` があれば省略可）       | 1〜20                                  |                            | レイヤー 0 の上に作るレイヤーの数。`item` を使う場合、省略すると X のブロックだけになります。後で減らしても、配置済みのブロックは残ります。そのメタは残っている最上位のレイヤーまで縮みます                                                                                                                                                                     |
| `of`      | `variants` と `item` がない場合のみ | `id` または `id:meta`（メタ 0〜15）    | なし                       | `variants` のないファイルで圧縮するブロック。他の Mod のブロック、バニラのブロック、またはパックが定義するブロックです                                                                                                                                                                                                                                          |
| `item`    | `variants` と `of` がない場合のみ   | `id` または `id:meta`（メタ 0〜32766） | なし                       | `variants` のないファイルで圧縮するアイテム。他の Mod のアイテムやバニラのアイテムです。レイヤー 0（X のブロック）は、このアイテム 9 個から RDPL が作る普通のブロックで、`of` の丸石と同じく圧縮されたレイヤーの土台になります。`layers` には数えません                                                                                                         |
| `texture` | いいえ                              | テクスチャのパス                       | ベースのモデルのテクスチャ | レイヤーを作る元になるテクスチャ。ベースまたはアイテムのモデルから RDPL が読むテクスチャの代わりに使われます。メタが 0 以外の `item` では必要です                                                                                                                                                                                                               |
| `recipes` | いいえ                              | 真偽値                                 | `true`                     | `true` のとき、レシピ `<name>_compress_<n>` と `<name>_decompress_<n>` を追加します。レイヤー n-1 の 9 個を 3x3 に並べるとレイヤー n の 1 個になり、その逆もできます。`item` の場合は `_compress_0` と `_decompress_0` が、アイテム 9 個をレイヤー 0 に変換し、その逆も行います。`false` のときは、どちらの組も追加しません                                     |
| `weight`  | いいえ                              | `none` または `scaled`                 | `none`                     | `scaled` は、圧縮の段階ごとに、ベースの重さの9倍を各レイヤーに与えます。これはそのレイヤーが表す9個のアイテムの重さで、次のレイヤーではさらにその9倍です。ベースの重さは、[重さのシステム](04-crafting-loot-and-trade.md#アイテムの重さ)がベースのブロックやアイテムに与える値で、デフォルトの重さも含みます。`none` はレイヤーをデフォルトの重さのままにします |

### バリアントのキー

*ブロック*

| キー            | 必須   | 値                                     | デフォルト     | 説明                                                                                                                        |
| --------------- | ------ | -------------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `meta`          | はい   | 0〜15                                  |                | このバリアントが使うメタデータ値                                                                                            |
| `hardness`      | いいえ | 小数                                   | `1.0`          | 壊すのにかかる時間。黒曜石は `50`、`-1` は破壊不可                                                                          |
| `resistance`    | いいえ | 小数                                   | `5.0`          | 爆発耐性                                                                                                                    |
| `light`         | いいえ | 0〜15                                  | `0`            | 放つ光の強さ                                                                                                                |
| `harvestLevel`  | いいえ | 整数、0以上                            | `0`            | このバリアントの道具のランクを上書きします。3より上の場合は、素材の `harvestLevel` が同じかそれ以上の道具だけが採掘できます |
| `rarity`        | いいえ | `common`、`uncommon`、`rare`、`epic`   | `common`       | ツールチップでの名前の色                                                                                                    |
| `maxSize`       | いいえ | 1〜64                                  | `64`           | スタックサイズ                                                                                                              |
| `oreDict`       | いいえ | 鉱石辞書名のリスト                     | なし           | このバリアントを登録する鉱石辞書名                                                                                          |
| `drops`         | いいえ | ドロップのリスト                       | 自身をドロップ | 壊したときに得られるもの                                                                                                    |
| `contactDamage` | いいえ | オブジェクト                           | ファイルのもの | このバリアントでファイルの `contactDamage` を置き換えます。`{ "amount": 0 }` で無効になります                               |
| `particles`     | いいえ | オブジェクトのリスト                   | ファイルの設定 | このバリアントについて、ファイルの `particles` を置き換えます。`[]` で無効にします                                          |
| `container`     | いいえ | `rows` と `columns` を持つオブジェクト | ファイルの値   | コンテナブロックで、このバリアント自身のサイズ。[コンテナ](#コンテナ)を参照                                                 |

**メタデータは永続的です。** バリアントが使う番号は、それを含むすべての保存済みワールドに書き込まれます。あとから番号を振り直したり順序を入れ替えたりすると、設置済みのブロックが別のものに変わってしまいます。新しいバリアントは末尾に追加し、使用済みの番号は再利用しないでください。

`basic` ブロックは16個のバリアントを持てます。`slab` は8個、`log` と `leaves` は4個です。軸と葉の消滅のフラグに専用のビットが必要なためです。単一状態の種類は1個だけです。

### ドロップ

*ブロック*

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

| キー          | 必須         | 値                         | デフォルト                                  | 説明                                                                                                                                                                                                                                              |
| ------------- | ------------ | -------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | どちらか一方 | ブロック名またはアイテム名 |                                             | ドロップするもの                                                                                                                                                                                                                                  |
| `entity`      | どちらか一方 | エンティティ名             |                                             | ブロックが壊れたとき、アイテムの代わりに放たれるエンティティ                                                                                                                                                                                      |
| `meta`        | いいえ       | 整数                       | `0`                                         | そのどのバリアントか                                                                                                                                                                                                                              |
| `amount`      | いいえ       | 整数または範囲             | `1`                                         | 個数                                                                                                                                                                                                                                              |
| `chance`      | いいえ       | 0〜100                     | `100`。`guaranteed` が `false` の場合は `0` | ドロップが発生する確率                                                                                                                                                                                                                            |
| `weight`      | いいえ       | 整数                       | `0`                                         | 0より大きいと、ちょうど1つだけをドロップするプールに加わります。詳しくは下記を参照                                                                                                                                                                |
| `bonusChance` | いいえ       | 整数のリスト               | なし                                        | パーセントの確率のリストで、幸運なしから始めて幸運のレベルごとに1つ。それぞれ、ドロップがもう一度同じ量だけ出る確率で、`chance` と同じ抽選で判定されるため、追加されるのは最大でも1回分です。最後の要素は、それより高い幸運のレベルにも使われます |
| `guaranteed`  | いいえ       | 真偽値                     | `true`                                      | `chance` の旧式の省略形。`true` なら `100`、`false` なら `0`                                                                                                                                                                                      |

`weight` のないエントリはそれぞれ単独で判定されるため、3つあるブロックは、3つともドロップすることも、1つもドロップしないこともあります。エントリに `weight` を付けると独立ではなくなり、1つのプールを作ります。ブロックが壊れるたびにプールからちょうど1つが選ばれ、確率は重みの比に比例します。上の例ではダイヤモンドとエメラルドが1対4でプールを共有しているため、どちらか一方は必ず出て、5回に4回はエメラルドです。ルビーと石炭は個別に判定され、シルバーフィッシュはさらに別扱いです。アイテムとエンティティは別々のプールになるので、重み付きのアイテムと重み付きのエンティティは競合しません。

`entity` を指定したエントリは、ブロックがあった場所にエンティティをランダムな向きで放ちます。モブにはその地域の難易度に応じた通常のスポーン処理が適用されるため、本来の装備や効果を持って現れます。`amount` が数、`chance` が確率を決め、`weight` を付けるとエンティティのプールに入ります。ブロックが壊れるときは壊れ方を問わず発生するので、爆発やピストンでもつるはしと同じようにエンティティが放たれます。`meta`、`bonusChance`、幸運はエンティティには意味がなく、無視されます。

`block` と `entity` の両方を指定したドロップはエンティティが使われ、その旨がログに記録されます。

### 成長

*ブロック*

`crop`、`flower`、`cane`、`vine` 向けです。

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

| キー              | 必須   | 値                                    | デフォルト | 説明                                                                                                                                                                                                                                                     |
| ----------------- | ------ | ------------------------------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | いいえ | 整数                                  | `16`       | 成長が完了するまでの段階数                                                                                                                                                                                                                               |
| `spread`          | いいえ | 整数                                  | `0`        | `vine` のみ。`0` または `1` で横への広がりが止まります。それより大きいと、同じ `vine`（自身を含む）が、横に2ブロック、上下に1ブロック以内にこの数より少ない間だけ、横へ1ブロック広がります。数が大きいほど密に育ちます。次のブロックより先には届きません |
| `maxHeight`       | いいえ | 整数                                  | `3`        | `cane` のみ。柱がどこまで高く育つか                                                                                                                                                                                                                      |
| `drop`            | いいえ | アイテム名                            | なし       | 壊したときにドロップするもの                                                                                                                                                                                                                             |
| `dropCount`       | いいえ | 整数                                  | `1`        | 個数                                                                                                                                                                                                                                                     |
| `chance`          | いいえ | 整数、1以上                           | `1`        | 作物のみ。ランダムティックがバニラ自身の成長判定に進むのは、この回数に1回だけです。判定を置き換えるのではなく掛け算します。`4` を指定すると、作物は指定がない場合のおよそ4分の1の速さで育ちます。1未満の値は1として扱われます。骨粉では無視されます      |
| `produceCount`    | いいえ | 整数、または `{ "min": 0, "max": 2 }` | `1`        | 作物専用。完全に育った作物が落とす作物アイテムの数。収穫のたびに抽選されます。`min` が0なら何も落とさないこともあります。シードは変わりません。`tall` と `produceFrom: all` のときは、実ったパーツそれぞれがこの抽選を行います                           |
| `needsSky`        | いいえ | 真偽値                                | `false`    | `true` のとき、空が見える場所でのみ成長します。`false` のときは空は必要ありません                                                                                                                                                                        |
| `needsWater`      | いいえ | 真偽値                                | `false`    | `true` のとき、水の近くでのみ成長します。`false` のときは水は必要ありません                                                                                                                                                                              |
| `waterRange`      | いいえ | 整数                                  | `1`        | その水がどこまで離れていてよいか                                                                                                                                                                                                                         |
| `damage`          | いいえ | 真偽値                                | `false`    | `true` のとき、触れたものにダメージを与えます。`false` のときは与えません                                                                                                                                                                                |
| `damageAmount`    | いいえ | 小数、ハート半分単位                  | `1.0`      | ダメージの大きさ                                                                                                                                                                                                                                         |
| `breaksNeighbors` | いいえ | 真偽値                                | `false`    | `true` のとき、サボテンのように、隣に置かれたブロックを壊します。`false` のときは壊しません                                                                                                                                                              |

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

**当たり判定と見た目。** どのパーツにも当たり判定はありません。ベースは最初の `rise` の age まではバニラの作物の age ごとの形状で、それ以降はフルブロックになり、パーツは四方を2ピクセルずつ内側に縮めたフルブロックです。パーツでのピックブロックは種を、花ではベースのアイテムを返します。どのパーツにも専用のブロックステートとモデルがあります。[種類別のブロックステート](#種類別のブロックステート)を参照してください。茎はベースと中間のパーツに、穂は最上部に描きます。

### 拡散

*ブロック*

`basic` ブロックと `ore` ブロック向けです。広がる先のブロックを指定したブロックは、草が土に広がるように動作します。

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| キー          | 必須   | 値                 | デフォルト | 説明                                                               |
| ------------- | ------ | ------------------ | ---------- | ------------------------------------------------------------------ |
| `spreadsOnto` | いいえ | ブロック名のリスト | なし       | 広がる先のブロック。先頭のものが、元に戻るときのブロックになります |

このブロックはランダムティックを受け、バニラの草ブロックと同じ動作をします。真上の明るさが9以上の場所では、1ティックにつき4回、左右1ブロック以内、下3ブロックから上1ブロックまでの範囲のランダムな地点を試します。その地点が一覧にあるブロックで、地点の真上の明るさが4以上、かつその上のブロックが遮る光が2以下であれば、その地点はこのブロックに変わります。真上の明るさが4未満で、かつその上のブロックが遮る光が2を超える場合は、一覧の先頭のブロックに戻ります。`minecraft:dirt` は通常の土だけを指します。メタデータは3番目の要素で指定するため、`minecraft:dirt:1` は粗い土です。

### 苗木

*ブロック*

すべてのキーを一度に示しています。実際のファイルには必要なものだけを書きます。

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

`structure` を指定すると、生成される木の代わりに自作のテンプレートが使われます。ジェネレーターでは作れないものを作る方法で、ブロックのほかの項目を書く必要はありません。代わりに `structures` に複数を指定すると、苗木が成長するたびに1つが選ばれるため、森が同じ木ばかりにはなりません。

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

| キー         | 必須   | 値                 | デフォルト         | 説明                                                                                                                                                                                            |
| ------------ | ------ | ------------------ | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | いいえ | ブロック名のリスト | なし               | 育つ地面                                                                                                                                                                                        |
| `stages`     | いいえ | 整数               | `2`                | 木になるまでの成長段階数                                                                                                                                                                        |
| `chance`     | いいえ | 整数               | `7`                | ランダムティックごとのN分の1                                                                                                                                                                    |
| `light`      | いいえ | 0〜15              | `9`                | 必要な明るさ                                                                                                                                                                                    |
| `log`        | いいえ | ブロック名         | `minecraft:log`    | 幹のブロック                                                                                                                                                                                    |
| `leaves`     | いいえ | ブロック名         | `minecraft:leaves` | 葉のブロック                                                                                                                                                                                    |
| `height`     | いいえ | 整数               | `4`                | 幹の高さ                                                                                                                                                                                        |
| `structure`  | いいえ | `namespace:name`   | なし               | 生成される木の代わりに、このテンプレートに成長します                                                                                                                                            |
| `structures` | いいえ | リスト             | なし               | 成長先となる複数のテンプレート。成長のたびに1つが選ばれます。各要素は `{ "structure": "namespace:name", "weight": 3 }` の形で、名前だけを書くと同じ確率になります。`structure` より優先されます |

**段階的に成長する木。** 苗木に `trees` リストを与えると、木が一度にまとめて落とされることはなくなります。苗木自身の段階を終えると、指定した最終形に向けて数ブロックずつ育つ木を始めます。以下のキーはすべて省略できます。`trees` がなければどのキーも読まれないため、苗木は上で説明したとおりに動きます。`trees` があるときは `structure` と `structures` は無視され、読み込み時に警告が1回出ます。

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
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| フィールド         | 値                                                 | デフォルト                                                                                         | 説明                                                                                                                                                                  |
| ------------------ | -------------------------------------------------- | -------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` のテンプレート                    | なし                                                                                               | 最終形はテンプレートで、上の `structure` と同じように苗木を中心に置き、中心の列を軸に反転と回転をします。幹はその列の上に立っている必要があります                     |
| `turns`、`mirrors` | リスト。インプリントの `turns` と `mirrors` と同じ | `none` のみ                                                                                        | 木が始まるときに1回選ばれます。`structure` のエントリだけが読み、ほかでは警告が1回出ます                                                                              |
| `vanilla`          | `minecraft:sapling:<meta>`                         | なし                                                                                               | 最終形は、その場所でバニラの苗木が育てる木で、バニラの確率と2x2のルールに従います。他のModのIDはエラーになり、そのエントリは捨てられます                              |
| `own`              | `true`                                             | なし                                                                                               | 最終形は、一致した苗木が自分で育てる木です。自分のブロックは生成された木を使い、バニラの苗木は `vanilla` と同じく自分の木を使います                                   |
| `inSteps`          | 真偽値                                             | `structure`、`vanilla`、バニラまたはRDPLの苗木の `own` は `true`。他のModの苗木の `own` は `false` | `true` は木を段階的に育てます。`false` は木が始まるときに形を一度に配置するため、Modの木はそのModが描いたとおりに生えます。段階的に育てたい場合は `true` を指定します |
| `weight`           | 整数、1以上                                        | `1`                                                                                                | 選ばれる割合                                                                                                                                                          |

### 酸素

*ブロック*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

GalaxySpace の `enableOxygenForPlantsAndFoods` が `true` の場合、酸素のないワールドでは、`crop`、`flower`、`sapling` は枯れ木になるか消え、`leaves` は枯れます。これは、周囲に空気を保つ密閉された部屋や酸素バブルがない場所で起こり、非常に暑い、または寒いワールドでは温度制御のない場所でも起こります。`"needsOxygen": false` を指定するとそのブロックは影響を受けず、オーバーワールドと同じようにそこで育ちます。

## コンテナ

*ブロックとアイテム*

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

持ち運ぶコンテナアイテムは、バリアント自身の `container` オブジェクトで、バリアントごとにサイズを変えられます:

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

パックは `blacklist` でコンテナに入れられないアイテムを指定でき、`uses` で持ち運ぶコンテナを開ける回数を設定できます:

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

| 設定              | 種類                 | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------- | -------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 整数                 | `3`        | スロットの行数。1〜9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `columns`         | 整数                 | `9`        | 1行あたりのスロット数。1〜12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `lootTable`       | 文字列               | 空         | 中身に初めて何かが触れたとき、ブロックに対してルートテーブルが抽選されます。プレイヤーが開いたとき、ホッパーやコンパレーターが触れたとき、壊したときが該当し、ダンジョンのチェストと同じように中身が満たされます。プレイヤーが設置したコンテナでは抽選されません。空の場合は、最初から空のままです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `chestModel`      | 真偽値または文字列   | `false`    | `true` のとき、蓋が開くチェストとして描画します。バニラのチェストの絵柄を使います。`mypack:blocks/strongbox_chest` のようなテクスチャ名を指定すると、設置したブロックでもアイテムでも、自作のチェストシートが使われます。手に持ったアイテムもチェストの形になるよう、ブロックステートのモデルには `resourcedatapackloader:pack_chest` を指定し、`texture` にも同じ名前を指定してください。チェストモデルのブロックは `opaque` も `false` がデフォルトになります。バニラのチェストと同じで、ブロックのところで光が遮られず、チェストが暗く描画されることもありません。`false` のときは、自作のモデルから通常のブロックとして描画します                                                                                                                                                                                                                                                          |
| `facing`          | 真偽値               | `false`    | `true` のとき、置いたブロックは正面（モデルの北側）をプレイヤーに向けます。1.12.2 では blockstate ファイルに `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}` のようなバリアントを書く必要があります。以降のバージョンでは生成された blockstate がモデルを回転させ、自分の blockstate ファイルに `facing` を書くこともできます。構造物の回転にも従います。ブロック専用で、アイテムに指定した場合や `chestModel`、`shulkerModel` と併用した場合はエラーがログに出ます                                                                                                                                                                                                                                                                                                                                                                                      |
| `shulkerModel`    | 真偽値またはテキスト | `false`    | `true`: バニラのシュルカーボックスの開閉音と紫のバニラのイラストを使い、開くと蓋が持ち上がって回転するシュルカーボックスとして描画します。`minecraft:entity/shulker/shulker_red` のようなテクスチャ名、またはバニラと同じ配置の独自のシートを指定すると、代わりにそれで描画します。設置されたブロックもアイテムも同様です。バニラのシュルカーボックスと同じく、箱は設置された面の側を向くので、床に置くと立ち、天井からは逆さに下がり、壁に対しては横になります。コマンドや構造物など、それ以外の方法で置かれたものは立ちます。手に持つアイテムも箱の形にするには、ブロックステートにモデル `resourcedatapackloader:pack_shulker` を与え、`texture` に同じ名前を指定します。`chestModel` と同じく、`opaque` はデフォルトで `false` になります。両方を設定するとチェストとして描画され、`shulkerModel` は無視され、その旨のエラーがログに出ます。`false`: `chestModel` の設定どおりに描画します |
| `guiTexture`      | 文字列               | 空         | 画面用の独自の背景画像。空の場合は、行数と列数に必要な大きさで、バニラのチェスト画面から画像を作って描画します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `guiWidth`        | 整数                 | なし       | その画像の幅。`guiTexture` を使う場合は必須                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiHeight`       | 整数                 | なし       | その画像の高さ。`guiTexture` を使う場合は必須                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `keepContents`    | 真偽値               | `false`    | `true` のときは、壊すと、中身をすべて入れたまま 1 つのアイテムとしてドロップし、シュルカーボックスと同じように、そのアイテムを設置すると中身が元に戻ります。どの道具で壊しても、爆発でも、`drops` のリストの代わりにブロックそのものがドロップし、金床で付けた名前も残り、スタックはしません。クリエイティブモードのプレイヤーが空のものを壊した場合は何もドロップしません。アイテムのツールチップには、入っているスタック数が表示されます。パックの別のコンテナや持ち運ぶコンテナには入れられず、ホッパーでも `keepContents` のブロックには入らないため、入れ子にはなりません。すでに中にあったコンテナのアイテムは、ブロックを壊したときに外へ落ちます。ブロック専用です。`false` のときは、これまでどおり中身が散らばります                                                                                                                                                                 |
| `ender`           | 真偽値               | `false`    | `true` のとき、プレイヤー専用の保管庫を、コンテナ自身のスロットの代わりに開きます。エンダーチェストと同じです。`ender` を設定したコンテナは、ブロックでもアイテムでも、手に持っていても Baubles のスロットに装着していても、すべて同じ保管庫を開きます。ただし `enderOwner` で別の保管庫を選ばない限り、各プレイヤーが入れたものはそのプレイヤーだけのものになります。保管庫はワールドとともに保存され、すべてのディメンションでプレイヤーごとに1つあり、死亡後も保持されます。最大 108 スロットで、コンテナは先頭の `rows` × `columns` スロットを表示するので、小さいものは残りを見えないところに置きますが、失われることはありません。このコンテナでは `lootTable` と `keepContents` は無視され、その旨のエラー行が出ます。`enderAutomation` が `true` でない限り、ホッパーやパイプではこのコンテナにアイテムを入れられません。`false` のときは、コンテナ自身のスロットを使います            |
| `contentsLine`    | 真偽値               | `false`    | アイテムのみ。`true` のとき、アイテムに `Holds 3 stacks` のようなツールチップの行を加え、入っているスタック数を数えます。`keepContents` を持つブロックがすでにそうしているのと同じです。`false` のときは、アイテムにそのような行は出ません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enderChest`      | 真偽値               | `false`    | `true`：`ender` があり、27スロット以下で、`enderOwner` が `player`、かつ `enderAutomation` のないコンテナで、持ち主がオンラインの間、プレイヤー自身の保管庫の代わりに持ち主のバニラのエンダーチェストを開きます。ほかのコンテナではログに記録して無視します。`false`：プレイヤー自身の保管庫を開きます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `enderAutomation` | 真偽値               | `false`    | `true` のとき、`ender` を持つブロックにのみ有効です。その場合、ホッパー、パイプ、コンパレーターは、ブロックを設置したプレイヤーの保管庫で動作します。そのプレイヤーがオンラインかどうかは関係ありません。先頭の `rows` × `columns` スロットに対して、アイテムを入れ、取り出し、満杯具合を読み取ります。ブロックを開いた人は、引き続き自分の保管庫を見ます。プレイヤー以外が設置したブロック、またはこの設定をオンにする前の古いバージョンで設置されたブロックには所有者がなく、壊して置き直すまで自動化から閉じられたままです。`ender` なしで設定すると、エラー行とともに無視されます。`false` のときは、ホッパー、パイプ、コンパレーターは保管庫に届きません                                                                                                                                                                                                                                  |
| `enderOwner`      | text                 | `player`   | `ender` のあるコンテナで、どの保管庫を開くかを決めます。`player`：開いた人自身の保管庫。`team`：開いた人のチームが共有する1つの保管庫。`placer`：ブロックを置いたプレイヤーの保管庫で、全員が同じものを開きます。チームがない場合、または持ち運ばれたアイテムのように置いた人がいない場合は、開いた人自身の保管庫を開きます。`ender` のないコンテナでは、ログに記録して無視します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `tooltip`         | 真偽値               | `false`    | `true`：アイテムに、コンテナに関する灰色のツールチップ行が付きます。開く保管庫の持ち主、設置される形や洗浄後の形、残りの使用回数、Baublesスロットを、それぞれ該当する場合のみ表示します。`false`：そのような行は付きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `bauble`          | 文字列               | 空         | アイテム専用。装着できる Baubles のスロットで、`amulet`、`ring`、`belt`、`trinket`、`head`、`body`、`charm` のいずれか。バックパックは通常 `body` か `charm` を使います。Baubles が導入されていない場合は無視されますが、アイテムのほかの機能はすべて動作します。名前は Baubles タブの1つのマスに対応し、`body` を指定したアイテムはそのマスにだけ入ります。`ring` は2つの指輪マスのどちらにも入り、`trinket` はどのマスにも入ります。Baubles はソフト依存です。導入されていれば、このModはそのあとに読み込まれ、なければ単独で動作するため、Baubles を知らないサーバーでも、スロットを指定したパックを安全に使えます                                                                                                                                                                                                                                                                          |
| `blacklist`       | テキストのリスト     | なし       | 入れられないアイテム。任意のメタ付きのアイテム名、または `#` の鉱石辞書名で指定します。クリック、シフトクリック、ホッパーは受け付けません。中身を保つコンテナアイテムやシュルカーボックス型のものは、もともと常に受け付けられません。                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `uses`            | 整数                 | `0`        | 持ち運ぶコンテナアイテムについて、開ける回数。開くたびに1回使い、上限に達するとインベントリに残り、開けなくなります。バーで残りの回数を示します。`0` は無制限です。ブロックでは無視され、その旨のエラーがログに出ます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `wornOut`         | 文字列               | `keep`     | 持ち歩いているコンテナの `uses` が尽きたときの動作。`keep` は残ったまま開けなくなります。`break` は最後に開いたときに使い切られます。エンダーの保管庫の中身は失われません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

アイテムでは、バリアントが独自の `container` オブジェクトを持てます。バリアントのキーはアイテムのキーを置き換えます。省いたものはアイテムの設定のままです。サイズ、モデル、`ender` などは、スタックごとにバリアントから読み取られるので、1つのアイテムを複数のサイズで売ることができます。`container` がないバリアントはアイテムのものを使います。中身はスタックのデータにスロット番号で保存されるので、より大きなバリアントに変えたスタックも中身を保ちます。

設置したコンテナブロックは、バリアントごとにサイズを変えられます。ここではブロックが 3×9、`big` バリアントが 6×9、`wide` バリアントが 3×12 です：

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

| キー      | 型  | デフォルト   | 動作                                                                                      |
| --------- | --- | ------------ | ----------------------------------------------------------------------------------------- |
| `rows`    | int | ブロックの値 | 設置したときのこのバリアントの行数、1〜9。範囲外はエラー行を出してこの範囲に丸められます  |
| `columns` | int | ブロックの値 | 設置したときのこのバリアントの列数、1〜12。範囲外はエラー行を出してこの範囲に丸められます |

ブロックのバリアントで変えられるのはサイズだけで、ほかのキーは不明なキーとして報告されます。`container` のないバリアントはブロックのサイズのままで、`container` のないブロックはエラー行を出してこれを無視します。サイズはコンテナの設置、開くとき、アップグレード、持ち運んだアイテムからの設置のときに読まれます。そのため持ち運びコンテナの `placesAs` はブロックの少なくとも 1 つのバリアントと同じサイズである必要があり、サイズが合うバリアントだけがそのアイテムで設置されます。アップグレード元のコンテナより小さいバリアントへのアップグレードは拒否されます。

**9行×12列が上限です。** これは Iron Chest が提供する最大サイズで、画面に表示できる最大でもあります。それ以上を求めたパックは、その旨のエラー行とともに上限に切り詰められます。最も大きいサイズについての注意点が1つあります。9行の画面は高さが276ピクセルですが、1080pのディスプレイでGUIスケールを `auto` にすると270ピクセルになり、上下が3ピクセルずつ切れます。スケール3なら全体が表示されます。Iron Chest は、より詰めた独自の絵柄を同梱しているため9行に収まります。同じことをしたいパックは `guiTexture` を設定し、自分で絵を描くことができます。

**画面は同梱ではなく描画されます。** 9列以下かつ6行以下のコンテナは、バニラのチェスト画面をそのまま使うため、そのサイズのチェストとまったく同じ見た目になります。それより大きい場合は、同じ画像から描画時に組み立てます。上端、必要な数だけ繰り返したスロットの行、プレイヤー自身のインベントリを含む下端の順です。そのため、独自の画像を同梱しなくても、バニラの画面にないサイズを指定できます。パックが独自の見た目を望む場合は `guiTexture` で全体を上書きできます。その場合は `guiWidth` と `guiHeight` で画像の大きさを指定する必要があります。指定しないと描画された画面が使われ、その旨のエラー行が出力されます。

**ブロックの動作。** 中身はセーブとリロードを経ても保持され、壊すとドロップし、コンパレーターには満たされ具合を返し、チェストと同じように金床で名前を変更できます。`chestModel` を指定すると、チェストの開く音と蓋のアニメーションも付きます。`shulkerModel` を指定すると、シュルカーボックスの音と持ち上がる蓋が付きます。両方を指定しない場合、ブロックは `modelBlock` で指定した自作のモデルで描画されるので、木箱、樽、キャビネットなどがすべて使えます。

**エンダーコンテナは、プレイヤーごとに 1 つの保管庫です。** すでに中身のあるコンテナで `ender` を `true` にしても、中身はそのまま残ります。アイテムの場合は見えなくなり、`ender` が `false` に戻ると再び現れます。ブロックの場合は、壊すと中身をドロップします。保管庫の中身はアイテムに乗って移動しないので、エンダーバックパックは中身を失わずに落としたり、なくしたり、交換したりできます。`enderAutomation` がない場合、ホッパーは `ender` を `true` にする前にブロックが保持していたものを引き出すことができ、コンパレーターは保管庫ではなく、その残り物を読み取ります。このオプションがあると、ブロックは置いたプレイヤーを覚えていて、ホッパーやパイプが動かすものはすべて、そのプレイヤーの保管庫へ出入りします。それは、そのプレイヤーの袋や他のエンダーブロックが開くのと同じ保管庫です。

**チェストの色付け。** チェストのシートは通常のテクスチャなので、ピクセルマップを使えば、1ピクセルも描かずにバニラのチェストの色を変えられます。それを `extends` し、`tint` を指定したうえで、そのマップの名前を `chestModel` と、モデルの `texture` に指定します。

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

設置したブロックと手に持ったアイテムはこの1つの名前を読むので、見た目が一致します。2つのうち片方にしか指定しないと、もう片方はバニラの茶色のままになります。

**シュルカーボックスの色付け。** バニラの各色はすでにシートとして用意されています。`minecraft:entity/shulker/shulker_<color>` で、16種類の染料名（`light_blue`、薄い灰色は `silver`）を使います。そのため16色は16個のコンテナファイルになり、それぞれが `shulkerModel` とモデルの `texture` でシートを指定します。バニラにない色は、`tint` を付けて `minecraft:textures/entity/shulker/shulker_white` を `extends` するピクセルマップにします。チェストの色変えと同じ方法です。シートはブロック全体に属し、その `variants` の1つには属しません。シュルカーボックスは、向いている側をセーブ、リロード、コンテナのアップグレードを経ても保ちます。壊してもう一度置くと、バニラと同じく新しい向きになります。

**コンテナアイテムは装備できます。** `bauble` を指定すると、Baubles が導入されている場合はそのスロットに入り、外さなくてもキーで開けます。デフォルトは `V` で、操作設定の Resource Data Pack Loader の項目で変更できます。`B` は Baubles が自身のタブ用に割り当てているキーなので、この2つはキーを共有しません。コンテナを装備して開いた状態でもう一度押すと、装備している次のコンテナに移り、最後まで行くと最初に戻ります。そのため、複数を同時に装備していても、すべてに手が届きます。このキーは Baubles がある場合にだけ現れ、アイテムのほかの機能である右クリックやインベントリは、Baubles の有無にかかわらず動作します。Baubles には専用のバックパックスロットがなく、バックパックが通常使うのは `body` と `charm` の2つです。

**持ち運ぶアイテムの追加機能。** `container` を持つアイテムは、洗う、ブロックとして置く、名前を変える、着用者に描画する、こともできます。どの設定も任意で、ないアイテムは以前どおり動作します。4つすべてはアイテム用で、ブロックに指定するとエラーがログに出て無視されます。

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

| 設定        | 種類     | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------- | -------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | テキスト | 空         | 水の入った大釜をこのアイテムで右クリックすると、ここで指定した `modid:item` または `modid:item:meta` のアイテムに変わります。中身、名前、そのほか保存されているものはそのまま残ります。大釜の水は、革の防具のときと同じく1段階減り、クリエイティブでも同じです。両方のアイテムで `rows`、`columns`、`ender` が同じである必要があり、そうでなければエラーがログに出て、何も洗われません。スニークしていると行いません。空の場合、大釜は何もしません                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `placesAs`  | テキスト | 空         | このアイテムを持ってブロックをスニーク右クリックすると、ここで指定したコンテナブロック `modid:block` として、中身と名前を保ったまま置かれ、アイテムは使い切られます。スタックのメタは、同じ番号のブロックのバリアントを選びます。そのブロックには `keepContents`（または `ender` の場合はアイテムにも `ender` が必要）と、同じ `rows` と `columns` が必要です。そうでなければエラーがログに出て、アイテムは置かれません。そのブロックを壊すと、ブロック自身のアイテムの代わりに、中身付きでこのアイテムが戻ります。アイテムの消耗（`uses`）は置いたブロックに引き継がれ、落ちたアイテムとともに戻ります。ブロックを開くたびに 1 回分を消費し（クリエイティブでは消費しません）、上限に達すると `wornOut` に従います。`break` ではブロックが消え、アイテムは落ちず、入っていた中身だけが落ちます。スニークしない場合、アイテムは以前どおり開きます。空の場合、アイテムは置けません |
| `rename`    | 真偽値   | `false`    | `true`: アイテムの画面のタイトルバーに小さな `Aa` ボタンが付きます。押すと文字入力の画面が開きます。完了を押すとアイテムに名前が付き（金床と同じく35文字まで）、タイトルに新しい名前が入った画面が開き直されます。空の名前にすると名前は消えます。手に持っている、Baublesのスロットに身に着けている、または `ender` にあるアイテムで使えます。このModがクライアントに必要です。ない場合はボタンが表示されません。`false`: ボタンなし                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornModel` | 真偽値   | `false`    | `true`（`bauble` を設定した場合）: アイテムがBaublesのスロットに身に着けられている間、そのアイテム自身のモデルで着用者の背中に描画されます。すべてのプレイヤーに対して描画され、三人称視点の自分も含みます。身に着けた最初のそのようなアイテムだけが描画され、着用者が透明の間は何も描画されません。このModがクライアントに必要です。ない場合は背中に何も見えず、ほかは変わりません。`false`: 何も描画しません                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

**ルートテーブルは初回使用時に満たされます。** ブロックの設置時ではありません。そのため構造物の中で役立ちます。最初に開いた人が抽選を受けますし、ホッパーやコンパレーターが先に触れた場合も同じように抽選されます。同じテーブルは、インプリントシェイプや村の区画の `lootTable` でも使えるので、パックはワールド生成でこれらを配置し、同じ方法で中身を満たせます。

**どのアイテムも身に着けられます。** `bauble` はコンテナ用だけでなくアイテムのキーでもあるので、指輪やアミュレット、チャームにコンテナは要りません。アイテムはそのBaublesスロットに入り、入っている間は `wornEffects` と `wornAttributes` が身に着けている人に適用されます。防具のアイテムには `bauble` は一切要りません。同じ2つのキーが、防具自身のスロットに身に着けている間に適用され、Baublesを導入していなくても動作します。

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

`wornEffects` の各エントリーは `potion`、`amplifier`、`ambient`、`showParticles` を取ります。`showParticles` はここでは `false` です。`duration` はありません。効果はアイテムを身に着けている間維持され、外してから1～2秒ほどで消えます。`wornAttributes` の各エントリーは `attribute`、`amount`、`operation` を取ります。`operation` の `0` は加算、`1` は基本値への乗算、`2` は合計への乗算で、変更はアイテムを外すと取り除かれます。`uuid` はありません。変更にはアイテムにちなんだ名前が付くので、同じアイテムを2つ身に着けても変更は1つを共有し、重なりません。効果は1秒に1回読み取られ、Baublesのスロットからのアトリビュートも同様です。`armor` アイテムのアトリビュートは、身に着けた瞬間に適用され、外した瞬間に取り除かれ、バニラの防具のアトリビュートと同じくツールチップに表示されます。どちらもプレイヤーとともに保存されることはありません。防具を手に持っている場合、またはコマンドで間違ったスロットに入れた場合は何もしません。防具を着けたモブはアトリビュートを得ますが、効果は得ません。体力のボーナスを外すと、着用者の体力は新しい最大値まで下がります。モダン版のパックが追加できるCuriosのスロットの種類には、ここに対応するものがありません。Baublesのスロットは固定だからで、このバージョンでは `curioslots` フォルダーは読み込まれません。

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

持ち運ぶコンテナアイテムは、アイテム名のパスでアップグレードします:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| 設定           | 種類                 | デフォルト | 説明                                                                                                                                                                                        |
| -------------- | -------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | オブジェクトのリスト | なし       | このアイテムで行える変更。それぞれ `fromBlock` と `toBlock` を持ちます。`fromBlock` が一致する最初の項目が使われます                                                                        |
| `fromBlock`    | 文字列               | なし       | アイテムが作用するコンテナブロック                                                                                                                                                          |
| `toBlock`      | 文字列               | なし       | 変化後のコンテナブロック。スロット数が同じかそれ以上である必要があります                                                                                                                    |
| `fromItem`     | テキスト             | なし       | パスが扱う、持ち運ぶコンテナアイテム。任意のメタ付きのアイテム名で書きます（例: `mypack:backpack:0`）。`fromBlock` と `toBlock` の代わりに、`toItem` と組み合わせて使います                 |
| `toItem`       | 文字列               | なし       | 変化後のコンテナアイテム。同じ書き方です。スロット数が同じかそれ以上である必要があります                                                                                                    |
| `consume`      | 真偽値               | `true`     | `true` のとき、アップグレードごとにアイテムを1つ消費します。`false` のときは消費しません。クリエイティブモードのプレイヤーは消費しません                                                    |
| `unopenedLoot` | 文字列               | `refuse`   | ルートテーブルがまだ抽選されていないコンテナの扱い。`refuse` はプレイヤーに先に開くよう求めます。`carry` は待機中のルートテーブルを引き継ぎ、大きいコンテナを最初に開いたときに抽選されます |

`paths` の各項目では、次の設定もでき、中身の移し方を決めます。

| パスの設定    | 種類     | デフォルト  | 説明                                                                                                                                                                                                                                                                                                                                                                                |
| ------------- | -------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement` | テキスト | 空          | このパスを使うためにプレイヤーが獲得している必要がある進捗。ない場合、アクションバーにその旨が表示され、アイテムは残ります                                                                                                                                                                                                                                                          |
| `gate`        | ゲート名 | 空          | プレイヤーがこのパスを使うために開いている必要がある[ゲート](06-the-world-2.md#ゲート)。閉じたゲートはそれを拒み、アイテムは残ります                                                                                                                                                                                                                                                |
| `contents`    | 文字列   | `container` | パスが何を移すか。`container` はこのローダーの2つのコンテナ間の変更です。`slots` はインベントリ経由でアイテムを移すので、どのMODのどの収納ブロックにも使えます。`nbt` はブロックエンティティの保存データをそのまま残し、同じ形式で保存する2つのブロック向けです。`toBlock` のスロット数の決まりは `container` で適用され、`fewerSlots` が `fit` でない限り `slots` でも適用されます |
| `linked`      | 文字列   | `refuse`    | `slots` パスで、ラージチェストや、他のブロックと収納を共有するブロックをどう扱うか。`refuse` は断ります。`half` はクリックしたブロックだけをアップグレードします。`nbt` パスは常に断ります                                                                                                                                                                                          |
| `fewerSlots`  | 文字列   | `refuse`    | `slots` パスで、元のブロックが示すより少ないスロットの変更先を認めるか。`refuse` は断ります。`fit` は使えるスロットにアイテムを収め、すべては入らない場合はやはり断ります                                                                                                                                                                                                           |
| `strict`      | 真偽値   | `true`      | `slots` パスで、`true` のとき、正確に移せないものを断ります。流体（ブロックが保存データの中だけに持つ燃料を含む）や、スロットの表示と保存内容のアイテムが食い違うブロックが対象です。`false` のときは、スロットに見えるものを移します                                                                                                                                               |
| `state`       | 文字列   | `carry`     | `slots` または `nbt` パスで、新しいブロックの状態。`carry` は新しいブロックにある範囲で、元のブロックの向き、軸、回転、水没状態を引き継ぎます。`named` は `toBlock` に書かれた状態を与え、名前の後ろの数字がメタデータです(`mypack:iron_chest:2` など)。数字付きの `toBlock` は常に書かれたとおりに使われます                                                                       |

**引き継がれるもの。** すべてのアイテムは、向き、カスタム名、ロックとともに同じスロット番号に残ります。列数の多い変更先では、スロットが左から右、上から下の順に数えられるため、同じアイテムが別の並びで表示されます。変更先に設定されたルートテーブルは、すでに中身があるコンテナでは無視されます。

**持ち方。** アイテムをメインハンドに持ち、コンテナを右クリックします。オフハンドのアイテムは、メインハンドが空の状態でスニークしているときだけ使えます。

**持ち運ぶコンテナのアップグレード。** `fromItem` と `toItem` は、設置されたブロックの代わりに、持ち運ぶコンテナアイテムのパスを作ります。アイテム名と任意のメタで書きます（例: `mypack:backpack:1`）。アップグレードアイテムをメインハンドに、コンテナアイテムをオフハンドに持つか、Baublesのスロットに身に着けた状態で右クリックします。コンテナブロックには向けないでください。コンテナブロックはクリックを自分で受け取ります。アップグレードのクールダウン中は、代わりにオフハンドのコンテナが開きます。アイテムはその場で変わり、中身、名前、エンチャントを保ちます。対象のスロットが少ない場合やコンテナが開いている場合は拒否されます。パスには `fromBlock` と `toBlock`、または `fromItem` と `toItem` のどちらかを設定します。

クラフトグリッドでも、コードなしで同じアップグレードができます。古いコンテナとキットの整形レシピで新しいものが作られ、そのレシピの転送で、古いスタックのデータ（中身を含む）が結果に引き継がれます:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**拒否される場合。** アイテムは消費されず、アクションバーに理由が表示されます。対象外のコンテナ、スロット数の少ない変更先、他の誰かが開いている、ルートテーブルが未抽選、プレイヤーが変更できない場所、のいずれかです。バニラのチェストや他のModのストレージは通常どおり開きます。

**ほかの収納。** `slots` パスはインベントリ経由でアイテムを取り出して新しいブロックに入れるので、元のブロックはバニラのチェストやバレル、ほかのMODの収納でもよく、新しいブロックも同じです。`nbt` パスは保存データをそのまま移します。これは同じ形式で保存する2つのブロックの間でしか安全ではないため、アップグレードは先に新しいブロックを試し、渡された内容を保てない場合は断ります。パスで効果のないキーはログに出ます。`container` パスの `linked`、`fewerSlots`、`strict`、`state`、`nbt` パスの `linked` と `fewerSlots` です。

**プレイヤーに見えるもの。** 断られるとアクションバーに表示され、アイテムは消費されません。「だれかがそのコンテナを開いています」、`linked: half` のないラージチェストでは「2つのブロックがこの収納を共有しています」、そして「中に移動できないものがあります」です。最後のものは、strict なパスが流体に当たった場合、ブロックの中身をすべては取り出せない、または戻せない場合、変更先が元の中身を保てない場合に出ます。ルートテーブルがまだ抽選されていないコンテナは、`unopenedLoot` が `carry` でない限り、どのパスでも断られます。待機中のテーブルを引き継ぐには、変更先もルートテーブルを持てる必要があり、`slots` パスではブロックにまだアイテムが入っていないことも必要です。

**ログに出ること。** アイテムの読み込み時に、決して動かないパスがログに出ます。コンテナではない `fromBlock` や `toBlock`(`container` パスの場合)、自分自身への変更、スロットが少ない `toBlock`(このローダーのコンテナ同士の場合)、何も保存しないブロック、2つのブロックでできていて決して動かないブロック、そして不明なブロックで、この場合はその項目が飛ばされます。`fromBlock` または `toBlock` のないパスは飛ばされます。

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
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

そのブロックステート `assets/mypack/blockstates/village_bell.json` は次のとおりです。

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

| 設定            | 種類       | デフォルト                   | 説明                                                                                                                                                                          |
| --------------- | ---------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | 真偽値     | `true`                       | `true` のとき、揺れる部分を専用のモデルファイルから描画し、鐘が鳴るとそれを揺らします。`false` だと、ブロックステートのモデルから鐘全体を描き、アニメーションは一切ありません |
| `sound`         | サウンド名 | `minecraft:block.note.bell`  | 鐘が鳴るときに再生されます。空にすると無音で鳴ります                                                                                                                          |
| `resonateSound` | サウンド名 | `minecraft:block.note.chime` | 近くに襲撃者がいて鐘が共鳴するときに再生されます。空にすると無音で共鳴します                                                                                                  |

**1.14以降のゲーム本来の鐘と同じ形で吊り下がります。** ブロックの上に置くと床に立ち、向いている方向を向きます。ブロックの下に置くと天井から吊り下がり、壁に向けて置くとその壁から吊り下がります。反対側も固体の場合は、2つの壁の間に吊り下がります。支えているものがなくなるとドロップし、2つの壁の間にある鐘は、片方の壁がなくなると片壁の鐘になります。当たり判定はこの4つそれぞれでバニラのものに従うため、`bounds` は読み込まれません。

**何で鳴るか。** 本体の側面を使うと鳴ります。ビームより下の部分が対象で、床の鐘ではビームが渡る2つの面、壁の鐘では壁に沿った2つの面、天井の鐘ではどの側面でも鳴ります。上面、下面、本体より上の部分では何も起こりません。レッドストーン信号は、オンになった瞬間に1回鳴らします。矢、雪玉などの飛び道具は、手で届く側面に当たったときに鳴らします。本体は、叩かれた側から離れる方向に2.5秒間揺れ、レッドストーンの場合は鐘が向いている方向に沿って揺れます。

**鳴らしたときの効果。** 32ブロック以内の村人はその音を聞き、村が把握している最も近いドアまで行って、15秒間屋内に入ります。32ブロック以内に襲撃者がいる場合、鐘は鳴らしてから4分の1秒後に共鳴し、その2秒後に、48ブロック以内のすべての襲撃者が3秒間光ります。鐘の横の、それぞれの襲撃者がいる側に色付きのパーティクルが出ます。襲撃者とは、[襲撃](08-game-modes.md#襲撃)が送り込んだものと、ゲーム本来のイリジャーおよびウィッチのことです。この種類の鐘は、すべての襲撃にとって村の鐘として扱われます。襲撃の `bell` で指定しなくても、各ウェーブの到着時に鳴ります。

**モデル。** 鐘には `blocks` プロパティがないため、ブロックステートは `facing` と `attachment` をキーにします。`swing` を `true` にすると、これらのモデルは枠だけを描画し、揺れる部分は `body` という名前のもう1つのエントリで、静止時の位置にあるブロック空間でモデル化します。バニラと同じく、中に半ブロック、上に4分の3ブロックの点を中心に傾きます。`inventory` エントリはアイテムで、枠と本体の両方を含みます。`swing` が `false` の場合は `body` エントリはなく、4つの枠のモデルが鐘も描画します。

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

| 設定               | 種類                     | デフォルト                        | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ------------------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | サウンド名               | `minecraft:block.beacon.activate` | プレイヤーが地点リストに追加したとき、ポートウェイの位置で再生されます。空にすると何も再生されません                                                                                                                                                                                                                                                                                                                                                                                                                |
| `travelSound`      | サウンド名               | `minecraft:block.portal.travel`   | プレイヤーが移動するとき、出発点と到着点の両方で再生されます。空にすると何も再生されません                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `names`            | テキストのリスト         | 空                                | 設置されたポートウェイの名前です。それぞれ位置に応じてリストから名前を1つ取り、他の方法で名前が付いていない限り毎回同じ名前になります。1つだけなら全部が同じ名前になります                                                                                                                                                                                                                                                                                                                                          |
| `allow`            | ディメンションIDのリスト | 空                                | このポートウェイが機能し、そのポートウェイを一覧に出すディメンションを、これだけに限ります。空ならすべてのディメンションを許可します                                                                                                                                                                                                                                                                                                                                                                                |
| `deny`             | ディメンションIDのリスト | 空                                | このポートウェイが機能せず、そのポートウェイも一覧に出さないディメンションです。`allow` より優先されます                                                                                                                                                                                                                                                                                                                                                                                                            |
| `crossDimension`   | 真偽値                   | `true`                            | `true` のとき、メニューはすべてのディメンションのポートウェイを並べます。`false` にすると、メニューには同じディメンションのポートウェイだけが並びます                                                                                                                                                                                                                                                                                                                                                               |
| `gate`             | ゲート名                 | 空                                | このポートウェイを有効にし、メニューを開き、そこへ移動するためにプレイヤーが開いておく必要がある[ゲート](06-the-world-2.md#ゲート)です。開いていないと地点はロック表示になります。ネットワークの全ポートウェイに同じゲートを指定すると、ネットワーク全体をロックできます。空なら不要です                                                                                                                                                                                                                            |
| `network`          | テキスト                 | 空                                | このポートウェイが属するグループです。ポートウェイは自分のネットワークのポートウェイだけを一覧に出し、そこへだけ移動でき、ほかはメニューに出ません。空なら共有のデフォルトネットワークです                                                                                                                                                                                                                                                                                                                          |
| `global`           | 真偽値またはテキスト     | `false`                           | `true` にすると、全プレイヤーが有効にしなくてもメニューでこのポートウェイを見られます。`"toggle"` にすると、ポートウェイは自分の `scope` を保ち、設置したプレイヤーまたはオペレーターがメニューからグローバルへ切り替えたり戻したりできます(「範囲の切り替え」を参照)。そうでなければ、有効にしたものだけが見えます                                                                                                                                                                                                 |
| `scope`            | テキスト                 | `player`                          | 停留所を共有する範囲です。`player` はプレイヤーごとに一覧を持ち、`team` はメンバーの誰かが有効にしたものをチーム全員で共有し (チームとは、パックの `<namespace>/teams` フォルダーにある陣営で、`players` に載る、`joinable` を false にしていなければ `/rdpl team join <name>` を使う、`/rdpl team join` だけで `balance` が有効な最小の陣営に入る、`picks` の抽選で選ばれる、のいずれかで参加できます。[チーム](08-game-modes.md#参加者)を参照)、`global` は上記のとおりです。チームがなければ個人の一覧を使います |
| `tall`             | 真偽値                   | `false`                           | `true` のとき、扉のように高さ2ブロックになります。`false` のときは高さ1ブロックです。[高さと向き](#高さと向き)を参照してください                                                                                                                                                                                                                                                                                                                                                                                    |
| `facing`           | 真偽値                   | `false`                           | `true` のとき、設置したプレイヤーのほうを向き、移動してきたプレイヤーはその側に到着します。`false` のときは向きを変えず、移動してきたプレイヤーは向きに関係なく到着します。[高さと向き](#高さと向き)を参照してください                                                                                                                                                                                                                                                                                              |
| `activateParticle` | パーティクル名           | 空                                | プレイヤーが地点リストに追加したとき、ポートウェイに表示するパーティクルです。例: `minecraft:portal`。空なら表示しません                                                                                                                                                                                                                                                                                                                                                                                            |
| `travelParticle`   | パーティクル名           | 空                                | プレイヤーが出発する場所と到着する場所に表示するパーティクルです。空なら表示しません                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `carry`            | オブジェクト             | なし                              | プレイヤーと一緒に連れていくものです。[連れて行く](#連れて行く)を参照してください                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cost`             | オブジェクト             | 無料                              | 移動にかかる費用です。下の表を参照してください                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `menu`             | オブジェクト             | [メニュー](#メニュー)を参照       | 移動メニューの最初の並び順と、ボタンのアイコンです。下のメニューの表を参照してください                                                                                                                                                                                                                                                                                                                                                                                                                              |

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

`cost` オブジェクトには、費用の種類ごとに項目が1つあり、どれも省略できます。すべて省略すると移動は無料です。

| 項目       | 取るもの                                              | プレイヤーが足りないとき         |
| ---------- | ----------------------------------------------------- | -------------------------------- |
| `xp`       | 経験値レベル。`points` ありなら経験値ポイント         | 移動を断ります                   |
| `item`     | `id` で指定したアイテム(メインインベントリから)       | 移動を断ります                   |
| `health`   | ハーフハート。プレイヤーを1より下げることはありません | 残っている分だけ取り、断りません |
| `hunger`   | 満腹度のポイント                                      | 残っている分だけ取り、断りません |
| `cooldown` | 移動と移動の間の秒数を表す数値。プレイヤーごと        | 時間が経つまで移動を断ります     |

| キー        | 種類       | デフォルト  | 説明                                                                                                                                                                    |
| ----------- | ---------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | 整数       | `0`         | 移動ごとの固定費用                                                                                                                                                      |
| `perBlocks` | 整数       | `0`         | 距離が `perBlocks` ブロックに達するごとに(端数も1回と数えて)1を加えます。`0` なら何も加えません。ディメンション間の移動では距離を `0` と数えます                        |
| `dimension` | 整数       | `0`         | 移動がディメンションをまたぐときに加わります                                                                                                                            |
| `max`       | 整数       | `0`         | この項目の最高額です。`0` は上限なしです                                                                                                                                |
| `points`    | 真偽値     | `false`     | `xp` のみ。`true` のとき経験値ポイントで値段を決め、`false` のときはレベルで決めます                                                                                    |
| `id`        | アイテム名 | 空          | `item` のみ。支払いに使うアイテムのレジストリ名です                                                                                                                     |
| `from`      | テキスト   | `inventory` | `item` のみ。`inventory` はメインのインベントリから取ります。`ender` はプレイヤーのエンダーチェストと、そのプレイヤーが所有するエンダーストレージブロックからも取ります |

**クールダウン。** クールダウンはプレイヤーが到着した時点から始まります。次の移動が許可されるゲーム内の時刻としてプレイヤーに保存されるため、再起動をまたいで残り、各地点のツールチップには残り秒数が表示されます。`/rdplserver portway cooldown` で設定または解除できます。

### ポートウェイを使う

**使い方。** ポートウェイを右クリックすると、そのディメンションと座標が、そのプレイヤー自身の地点リストに追加されます。リストはプレイヤーに保存されます。すでに登録済みの地点は、その旨が表示されます。そのあと移動メニューが開きます。ポートウェイの `gate` を開いていないプレイヤーや、ポートウェイが除外するディメンションにいるプレイヤーには、その旨が表示され、メニューは開きません。

**範囲の切り替え。** `"global": "toggle"` のポートウェイでは、メニュー下部の範囲ボタンで、そのポートウェイだけを自分の `scope`(`player` または `team`)とグローバルの間で切り替えられます。このボタンが見えるのは、設置したプレイヤーとオペレーターだけです。ワールド生成、構造物のテンプレート、`/setblock` で置かれたなど、どのプレイヤーも設置していないポートウェイは、オペレーターだけが操作できます。サーバーはクリックのたびに確認します。切り替えは無料で、クールダウンもありません。リストは学習済みの地点を保ち、コピーも消去もされず、元に戻すとそのポートウェイはグローバルの一覧から外れます。`allow`、`deny`、`crossDimension` の制限、`network`、ゲート、費用は、地点に対して従来どおり適用されます。選択はポートウェイのブロックエンティティに保存され、壊れて落ちたアイテムには引き継がれません。`"toggle"` は、ポートウェイのアイテムや、`scope` がすでに `global` のポートウェイでは、警告を出して無視されます。

### 地点の名前

**名前。** ポートウェイは、持っているもののうち次の順で最初のものを表示します。自分の名前、`names` の名前、ディメンションと座標の順です。自分の名前を持つのは、設置前にアイテムを金床で名前変更した場合、または構造物テンプレートか `/setblock` がブロックエンティティに文字列 `Name` を与えた場合です。`names` から取った名前は保存されないため、リストを編集すると設置済みのポートウェイも名前が変わります。名前を変更する画面はありません。

**トークンと双子の地点。** `names` の名前には `{biome}` を含めることができ、ポートウェイがあるバイオームの名前(例: `Dark Forest`)に置き換わります。プレイヤーのメニューで2つの地点が同じ名前になる場合は、それぞれの名前の後ろに座標が付き(例: `北門 (12, 64, -30)`)、ディメンションが違うときはディメンションも付きます。

### メニュー

**メニュー。** プレイヤーの地点を一覧表示します。自分の地点、グローバルの地点、チームの地点を1つの一覧にして、プレイヤーが並び替えボタンで選んだ順に並べます。順番は、近い順(現在のディメンションの地点が先に、近い順で、そのあとほかのディメンションをIDの順)、名前の A から Z 順(名前のない地点は最後に、位置の順)、新しく見つけた順(このバージョンより前に見つけた地点が最後)のいずれかです。`allow`、`deny`、`crossDimension` で除外される地点と、別の `network` の地点は表示されません。`gate`、またはディメンションが、プレイヤーがまだ開いていない[ゲート](06-the-world-2.md#ゲート)で閉ざされている地点は、ロック表示のバリアとして並び、選ぶと断りのメッセージが出ます。各地点のツールチップには、そのプレイヤーにとっての移動費用と、残りのクールダウン秒数が表示されます。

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
| `crossDimension` | 真偽値 | `true`     | `true` のとき、連れていくものはディメンションをまたいでも一緒に移動します。`false` のときは、ディメンションをまたぐときに何も連れていきません                 |

移動すると必ずプレイヤーは乗り物から降り、プレイヤーに乗っているほかのものは置いていかれます。

### 高さと向き

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` にすると、ポートウェイは扉のように高さ2ブロックになります。設置には上に空きが必要で、上下両方の半分が置かれ、どちらを壊しても両方が消えてポートウェイが1つだけドロップします。地点は下半分で、上半分を使うのは下半分を使うのと同じです。`facing` にすると、設置したプレイヤーのほうを向き、構造物テンプレートに合わせて回転・反転し、移動してきたプレイヤーはポートウェイが向いている側に、同じ向きを見て到着します。

ブロックは向きと半分をメタデータに保持するため、どちらかを設定するとバリアントは1つだけ使われ、`variants` のほかのものは無視されます。ブロックステートは通常どおり `blocks` で指定し、向きがある場合は `facing`(`north`、`east`、`south`、`west`)、高さがある場合は `half`(`lower`、`upper`)も使います。構造物テンプレートは、扉と同じように、高いポートウェイの上下両方の半分を保持します。パックが高いポートウェイ用に独自のブロックステートを用意する場合は、アイテム用にそこへバリアント `inventory` も加えてください。アイテムはこのバリアントを使い、RDPL はパックのブロックステートからアイテムモデルを導き出さないためです。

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
| `bind`    | 真偽値 | `false`    | `true` のとき、メニューを開く代わりに、アイテムを1つのポートウェイに結び付けます。`false` のときは、アイテムはメニューを開きます             |

`portway` オブジェクトには、移動に関係するポートウェイブロックのキーも指定できます: `network`、`crossDimension`、`allow`、`deny`、`gate`、`cost`、`menu`、`carry`、`travelSound`、`travelParticle`。`bind` がない場合、アイテムを使うと、そのネットワークのすべての地点が並んだメニューが開きます。立っているポートウェイはないので、現在地の表示は出ず、距離はプレイヤーから数えます。アイテムがその手から離れると、メニューは閉じます。`bind` がある場合は、そのネットワークのポートウェイでプレイヤーが知っているもの、またはグローバルのもので、`gate` を開いているものに対してスニークしながらアイテムを使うと結び付けられ、ツールチップに名前が表示されます。その後、空中でアイテムを使うと、メニューと同じ確認をすべて行ったうえで、結び付けたポートウェイへ移動します。結び付けていないアイテムは、その旨を知らせます。結び付けたポートウェイがなくなっていた場合は、結び付けが解除され、その地点は削除されます。

## モデル、ブロックステート、テクスチャ

*ブロックとアイテム*

ブロックやアイテムを定義すると、それが登録されます。見た目は、あくまで通常のアセットファイルの集まりで、Minecraft がすでに使っているのと同じフォルダーと形式で、自分の名前空間の下に置きます。

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### バリアントの命名

*モデル、ブロックステート、テクスチャ*

バリアントが複数あるブロックにはすべて `blocks` というプロパティが付き、その値は定義にあるバリアント名です。たとえば `ruby_ore` と `deep_ruby_ore` を登録するブロックファイルには、その2つのバリアントを持つブロックステートが必要です。

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

バリアントが1つのブロックにも `blocks` プロパティは付くので、キーは今までどおり `blocks=<name>` です。ただし、このプロパティを持つ種類に限ります。12種類は、メタデータのすべてを自身の形状に使い、バリアントを1つしか持たず、`blocks` プロパティも持たないため、自身のプロパティだけをキーにします。どちらにあたるかは[種類別のブロックステート](#種類別のブロックステート)に載っています。

ブロックが独自のプロパティを持つ場合は、ステートに並んでいる順にカンマで連結します。たとえば `blocks=ruby_log,axis=y`、`blocks=ruby_slab,half=bottom`、`blocks=ruby_wall,up=true,north=true` です。階段には `blocks` プロパティがないため、キーは `facing=east,half=bottom,shape=straight` だけになります。2つのプロパティは意図的に除外されています。壁のバリアントプロパティと、葉ブロックの `check_decay` および `decayable` で、そのため葉は `blocks=ruby_leaves` だけで済みます。旗にはバリアントプロパティがまったくなく、地面に立てた場合は `rotation=0` から `15`、壁に掛けた場合は `facing=north` をキーにします。詳しくは[旗](#旗)を参照してください。

### 種類別のブロックステート

*モデル、ブロックステート、テクスチャ*

ブロックステートファイルに何を書く必要があるかは、2つのことで決まります。その種類が `blocks` プロパティを持つかどうかと、独自のプロパティに何があるかです。

| 種類                      | 登録されるもの                                           | ブロックステートのプロパティ                                                                                            | バリアント |
| ------------------------- | -------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------- | ---------- |
| `basic`、`ore`、`falling` | ブロック1つ                                              | `blocks`                                                                                                                | 16         |
| `container`               | ブロック1つ                                              | `blocks`                                                                                                                | 16         |
| `flower`                  | ブロック1つ                                              | `blocks`                                                                                                                | 16         |
| `portal`                  | ブロック1つ                                              | `blocks`                                                                                                                | 16         |
| `portway`                 | ブロック1つ                                              | `blocks`、`facing` は `facing` を設定している場合のみ、`half`（`lower`、`upper`）は `tall` を設定している場合のみ       | 1          |
| `fence`、`pane`           | ブロック1つ                                              | `blocks`、`north`、`east`、`south`、`west`                                                                              | 16         |
| `wall`                    | ブロック1つ                                              | `blocks`、`up`、`north`、`east`、`south`、`west`                                                                        | 16         |
| `slab`                    | 2つ。`<name>` と `<name>_double`                         | ハーフスラブは `blocks` と `half`、ダブルは `blocks` のみ                                                               | 8          |
| `log`, `pillar`           | ブロック1つ                                              | `blocks`、`axis`。値は `x`、`y`、`z`、`none`                                                                            | 4          |
| `carpet`                  | ブロック1つ                                              | `blocks`。モデルはバニラの `block/carpet` で、テクスチャは `wool` として渡されます                                      | 16         |
| `leaves`                  | ブロック1つ                                              | `blocks`                                                                                                                | 4          |
| `stairs`                  | ブロック1つ                                              | `facing`、`half`、`shape`                                                                                               | 1          |
| `door`                    | ブロック1つ                                              | `facing`、`half`、`hinge`、`open`                                                                                       | 1          |
| `trapdoor`                | ブロック1つ                                              | `facing`、`half`、`open`                                                                                                | 1          |
| `fence_gate`              | ブロック1つ                                              | `facing`、`in_wall`、`open`                                                                                             | 1          |
| `banner`                  | 2つ。`<name>` と `<name>_wall`                           | 地面に立てるものは `rotation`（`0`〜`15`）、壁掛けは `facing`                                                           | 1          |
| `ladder`、`torch`         | ブロック1つ                                              | `facing`。松明は四方の壁に加えて `up` も持ちます                                                                        | 1          |
| `bell`                    | ブロック1つ                                              | `facing` と `attachment`（値は `floor`、`ceiling`、`single_wall`、`double_wall`）、さらに揺れる部分用の `body` エントリ | 1          |
| `crop`                    | ブロック1つ                                              | `age`。`maxAge` の値にかかわらず常に `0`〜`7`                                                                           | 1          |
| `crop`（`tall` あり）     | `<name>` と、`<name>_part1` から `_part<parts - 1>` まで | `age`。すべてのブロックで常に `0`〜`7`                                                                                  | 1          |
| `flower`（`tall` あり）   | `<name>` と、`<name>_part1` から `_part<parts - 1>` まで | すべてのブロックに `blocks`                                                                                             | 16         |
| `cane`                    | ブロック1つ                                              | `age`。`0`〜`15`                                                                                                        | 1          |
| `sapling`                 | ブロック1つ                                              | `stage`。`0` から `stages` より1小さい値まで                                                                            | 1          |
| `vine`                    | ブロック1つ                                              | `up`、`north`、`east`、`south`、`west`。マルチパートのみ                                                                | 1          |

4つのプロパティは自動的に除外されるため、キーにはそれらを書かないでください。ドアとゲートの `powered`、壁の `variant`、葉の `check_decay` と `decayable` です。

作物は `maxAge` の値にかかわらず、バニラの8つの `age` 値を維持します。`maxAge` はどこまで育つかを決めるだけなので、ブロックステートには常に `age=0` から `age=7` までを書きます。背の高い作物のパーツブロックも同じ決まりに従います。`<name>_part1`、`<name>_part2` などにそれぞれ専用のブロックステートがあり、`age=0` から `age=7` までと、`<name>_part<n>_stage<age>` という名前のモデルを持ちます。[背の高い植物](#背の高い植物)を参照してください。

2つの種類は、2つ目のブロックも登録します。ハーフブロックの `<name>_double` には専用のブロックステートが必要で、`half` を持たない `blocks` をキーにします。専用のアイテムは作られません。旗の `<name>_wall` については、[旗](#旗)で説明します。

**ツタは Forge 形式を使えない唯一の種類です。** `forge_marker` はマルチパートに対応していないためで、そのブロックステートは、モデルにテクスチャを埋め込んだ通常のバニラの `multipart` リストになります。

**Forge 形式のほうが短く、サンプルパックで使われているのもこちらです。** バニラのブロックステートは、すべての組み合わせを個別のキーとして書き出すため、階段なら40個になります。`"forge_marker": 1` を指定すると、ファイルには各プロパティを1回ずつ書くだけで、ゲームが組み合わせてくれるので、同じ40個のステートが11個のエントリで済みます。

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

`defaults` はすべてのエントリにマージされます。`stairs` のような名前だけのモデル名は `minecraft:block/stairs` を意味し、`inventory` は手に持ったアイテムが使うモデルです。3つの階段の親モデル `stairs`、`inner_stairs`、`outer_stairs` は、`bottom`、`top`、`side` のテクスチャを取ります。

**接続する種類は、辺ごとにサブモデルを追加します。** フェンス、板ガラス、壁には方角ごとに1つの真偽値があり、`true` のときは、支柱を置き換えるのではなく、別のモデルを支柱に貼り付けます。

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

親モデルは、`texture` を取る `fence_post` と `fence_side`、`wall` を取る `wall_post` と `wall_side`（支柱がない場合は `block` も使用）、そして `pane` と `edge` を取る `pane_post`、`pane_side`、`pane_side_alt`、`pane_noside`、`pane_noside_alt` です。どれも `"uvlock": true` が必要です。

残りの種類は、親モデルが1つだけです。`cube_all` は `all` を取り、`basic`、`ore`、`falling`、`leaves` のブロックが使うものです。`cube_column` は `end` と `side` を取り、`axis` に合わせて回転する `log` が使います。`cross` は `cross` を取り、`flower`、`cane`、`sapling` が使うものです。`crop` は段階ごとの専用モデルを使います。ハーフブロックは立方体ではなく形状として描画されるため、下半分と上半分の2つの専用モデルが必要です。

**サンプルパックが実際の手本です。** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) には、上の表のすべての種類について、定義、ブロックステート、モデルが、バニラ形式と Forge 形式の両方で収録されています。分かりにくい形状は、自力で考えるよりコピーするほうが早いでしょう。

### アイテムモデル

*モデル、ブロックステート、テクスチャ*

デフォルトでは、アイテムはそのバリアントについてブロックステートが与えるものを使うため、ほかには何も要りません。ブロックに `"itemModel": "item"` を指定すると、代わりに専用のファイル `models/item/<block>/<variant>.json` を探すようになります。

アイテムは、すべてのパックアイテムにサブタイプがあるため、常にこの後者の方式です。

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

パスは、アイテムのレジストリ名のあとにバリアント名を続けたものです。

流体にモデルは不要で、`still` と `flow` のテクスチャから自動生成されます。

### ドア、トラップドア、フェンスゲート

*モデル、ブロックステート、テクスチャ*

3つとも、メタデータのすべてを自身の形状に使うため、それぞれバリアントは1つです。ファイルを書く前に知っておくとよい点がいくつかあります。

**`blocks` プロパティを持たない**ため、ブロックステートは形状だけをキーにします。ドアは `facing=east,half=lower,hinge=left,open=false`、トラップドアは `facing=north,half=bottom,open=false`、ゲートは `facing=south,in_wall=false,open=false` です。キーは32個で、ドアが16、ゲートが16です。

**ドアとゲートでは `powered` を省きます。** どちらにも実際には存在しますが、見た目が変わらない軸のためにブロックステートの数が倍になってしまいます。ゲーム本来のドアやゲートと同じように自動で除外されるので、キーにはこれを書かないでください。トラップドアには最初からありません。

**テクスチャを受け取る親モデルを指定します。** 完成済みのバニラのモデルではありません。

| 種類         | 親モデル                                                                                             |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`、`block/door_bottom_rh`、`block/door_top`、`block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`、`block/trapdoor_top`、`block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`、`block/fence_gate_open`、`block/wall_gate_closed`、`block/wall_gate_open` |

ドアは `bottom` と `top` の2つのテクスチャを取り、残りの2つは `texture` を1つだけ取ります。ドアの上部モデルはどちらも、上端の面に `bottom` を使うので、上部のモデルは1つで足りそうに見えても、4つのファイルすべてで両方を宣言してください。ゲートのバリアントには、ゲーム本来のものと同じく `"uvlock": true` が必要です。

**テクスチャはすべてのピクセルを使います。これは特につまずきやすい点です。** ドアの広い面は `[0, 0, 16, 16]`、つまり画像全体にマップされ、細い縁と上下の面は同じ正方形から切り出されます。側面は0〜3列目、上下の面は13〜16列目です。トラップドアも同じで、平らな面は画像全体、4つの縁は13〜16行目から取られます。

そのため、余白を空けないでください。形がファイルより細いと考えて片側の端を数列空けると、面の真ん中を一直線に切り抜いてしまい、上下の面も完全に失われます。代わりに、枠や縦枠をその端のピクセルに描くと、ブロック自体の縁の装飾として見えます。

**アイテムは種類によって異なります。** ドアのアイテムは平面のスプライトで、専用の `textures/items/<name>.png` を使う `item/generated` です。手に持ったドアは形状ではなく絵として描画されるためです。トラップドアとゲートは、ゲーム本来のものと同じく、ブロックモデルを親にします。トラップドアは下半分、ゲートは閉じた状態です。

3つとも、指定した `material` をそのまま使います。ゲートは木材に固定されるブロックを土台にしているため、このModは登録時にマテリアルを指定したものに戻します。そのため、石のゲートは、その名前どおり石と同じようにつるはしで採掘します。

### 旗

*モデル、ブロックステート、テクスチャ*

旗は、ブロックの形状とモデルの部品の形状が食い違う唯一の種類なので、詳しく説明します。

**ブロックが2つ登録されます。** 1つの定義から、自分の名前の立て旗と、壁掛け用の `<name>_wall` という名前の2つ目のブロックができます。どちらにもブロックステートが必要です。アイテムが付くのは立て旗だけで、そのアイテムが、ブロックの上面をクリックしたときは立て旗、側面をクリックしたときは壁掛けのどちらを置くかを決めます。壁掛けのブロックを直接置くことはなく、専用のアイテムも要りません。

**立て旗には Forge のブロックステートが必要です。** プロパティは `rotation` で `0` から `15` まであります。旗は4分の1ではなく16分の1ずつ回転するためです。バニラのブロックステートではこれを表現できません。その `y` は `ModelRotation` を通り、0、90、180、270しか受け付けず、それ以外では例外が発生します。Forge の形式は任意の角度を受け付けるため、16個のエントリを変換として書きます。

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

……このように `15` まで続き、各エントリは `-22.5` 度ずつさらに回します。符号はゲーム本来の旗に合わせたもので、旗は回転の値にマイナスを掛けた角度で回ります。モデルは南向きに作ってください。南を向いたプレイヤーが置いた旗が向く方向がそちらだからです。壁掛けのブロックは通常のバニラのブロックステートで、0、90、180、270の `facing` エントリが通常どおり4つあります。端数の角度がないためです。

**モダン版の系統から移植したパックには、これらが自動で書き加えられます。** モダン版の系統の旗に1.12.2のブロックステートがない場合、移植で、上に示した16個の `rotation` のエントリーを持つ立てた旗のブロックステートが生成されます。4つの `facing` エントリーを持つ `<name>_wall` のブロックステートと、旗のテクスチャから作る平らなアイテムモデルも生成し、移植のログに記録されます。自分で同梱したブロックステートはそのまま残ります。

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

**色やパターンはありません。** パックの旗にはタイルエンティティがないため、バニラの旗がそこに保持するレイヤー一覧を持つものがありません。デザインはテクスチャそのもので、ドアの見た目がそのテクスチャであるのと同じです。1つの定義が1つの旗になります。染色やパターンの重ね掛けは、パックでは扱えません。

**指定した `material` が使われます。** 土台となるブロックは木材に固定されるため、このModは登録時にマテリアルを指定したものに戻します。そのため、石の旗は、その名前どおり石と同じようにつるはしで採掘します。

### ピクセルマップで書くテクスチャ

*モデル、ブロックステート、テクスチャ*

テクスチャは、PNG の代わりに JSON ファイルにできます。PNG が置かれるはずの場所に、名前全体の末尾に `.json` を付けて置きます。たとえば `textures/blocks/panel.png.json` は、`textures/blocks/panel.png` へのすべてのリクエストに応えます。ほかは何も変わりません。モデルはこれまでどおり `mypack:blocks/panel` を指し、アトラス、ミップマップ、アニメーションの `.mcmeta` もすべて動作します。ゲームが受け取るのは、あくまで PNG だからです。圧縮レイヤーは、ベースのテクスチャから RDPL がメモリ上で作るピクセルマップです。レイヤーのテクスチャパスにパック内の PNG があれば、生成されたものの代わりにそれが使われます。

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

| キー      | 必須             | 値                                | デフォルト | 説明                                                                      |
| --------- | ---------------- | --------------------------------- | ---------- | ------------------------------------------------------------------------- |
| `size`    | はい、または継承 | `widthxheight`                    |            | 横と縦のピクセル数                                                        |
| `rows`    | はい、または継承 | 文字列のリスト                    |            | ピクセルの行ごとに1つの文字列。1ピクセルにつき1文字で、上から順に並べます |
| `palette` | はい、または継承 | オブジェクト                      |            | 文字から色への対応。`#RRGGBB` または `#AARRGGBB`                          |
| `extends` | いいえ           | 別のピクセルマップ                |            | このマップが出発点とするマップ                                            |
| `tint`    | いいえ           | `from` と `to` を持つオブジェクト |            | 継承したすべてを、2色の間のグラデーションに沿って色変えします             |
| `notes`   | いいえ           | オブジェクト                      |            | 文字から、その用途を説明する1行への対応。継承され、描画はされません       |

**宣言する名前はありません。** ファイルのパスそのものが名前で、PNG と同じです。つまり `assets/mypack/textures/blocks/panel.png.json` にあるマップは、モデルでは `mypack:blocks/panel` になり、`assets/mypack/textures/items/gem.png.json` にあるマップは、アイテムモデルでは `mypack:items/gem` になります。ピクセルマップを特別に指すものはありません。ブロックやアイテムは今までどおりテクスチャ名を指定するだけで、どちらを受け取ったかを知る必要はありません。また、PNG と同じくブロック用とアイテム用のフォルダーは別々のままです。`textures/blocks/gem.png.json` と `textures/items/gem.png.json` は別のテクスチャで、別々のファイルとしてキャッシュされます。

**好きなサイズにできます。** 1辺は最大4096までで、縦横が一致する必要もありません。`16x16` は通常のブロックの面、`16x32` はドアの半分やアニメーションに使う縦長の帯のようなサイズです。サイズは推測ではなく検証されます。ピクセルの行ごとに1行、横方向には1ピクセルにつき1文字を書いてください。そうでないとマップは拒否され、ログに該当する行と実際に見つかった内容が出力されます。パレットに色のない文字は透明のままになるので、`.` や空白は穴になります。

**テンプレートこそがこの機能の要点です。** `extends` は別のピクセルマップを `namespace:path` の形か、同じパック内なら素のパスで指定し、それを継承したファイルは `size`、`rows`、`palette` を引き継ぎます。自分で指定したものが優先され、すべてを指定する必要もないので、バリエーション1つが数色だけで済むこともあります。

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

これで完全な2つ目のテクスチャになります。形は同じで色がプルプァのものになり、テンプレートの形をあとで描き直せば、すべてのバリエーションがそれに従います。バリエーションが独自の `rows` を持ち、テンプレートのパレットを使うこともできます。これは逆の使い方で、同じ色で別の模様になります。継承は最大8段までで、ループは検出されて報告され、存在しないテンプレートを指定したマップは、空白で描画されるのではなく報告されます。

**2つのテクスチャのどちらがテンプレートになるか**は、どちらが先に描かれたかではなく、どちらがより多くの区別を持っているかで決まります。バリエーションは各文字に1色を与えるので、テンプレートが同じ文字と呼ぶピクセルは、バリエーションでもすべて同じ色になります。そのため、石の上に描いた鉱石は、石の `rows` を継承できません。石では粒の位置も普通の石と呼ばれ、バリエーションに何を書いても1つの文字を2つに分けることはできないからです。逆にすると動きます。鉱石をテンプレートにすれば、石の色調と鉱石の色調がそれぞれ別の文字を持つので、2つ目の鉱石は4色だけで済みます。

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

本当に別のパターンが欲しいバリエーションは、上のように独自の `rows` を書き、パレットだけを継承します。色が主役で形が二の次なら、そうする価値があります。形が主役なら、形をテンプレートに置き、バリエーションには色を指定させましょう。

**テンプレートはテクスチャである必要がまったくありません。** マップがゲームに提供されるのは、パスが `.png` で終わる場合だけです。そのため `textures/blocks/ore_template.json` にあるテンプレートはゲームからは見えず、継承されるためだけに存在します。一方 `textures/blocks/ore_template.png.json` にあるものは、`ore_template.png` へのリクエストにも応えてしまいます。共有する形には `.png` を付けずに名前を付ければ、誤って参照されることはありません。

**テンプレートはマップではなく、実際の画像にもできます。** `extends` で、どのパックでもゲーム自身でも提供している PNG を指すと、パレットの意味が変わります。キーはその画像にすでにある色、値はその代わりに置く色になります。何かをなぞったり `rows` を書いたりする必要はなく、パックはバニラやModのテクスチャを、その場で色変えできます。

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

これはバニラ本来の石に入ったルビー鉱石です。4つの粒の色が置き換えられ、ほかのピクセルはそのままです。画像に含まれない色は単に一致しないだけで、サイズは、指定しない限り画像から取られます。指定する場合は画像と一致している必要があります。

`extends` はピクセルマップを優先します。まずそのパスにあるマップを探し、どのパックも提供していない場合にだけ画像に切り替えます。どちらでもない名前は、空白で描画されるのではなく報告されます。画像をもとにした作成は、ゲーム自身のリソースを読み込むため、クライアント側の処理です。そのため専用サーバーでは行われません。

**テンプレートは、描き直すのではなく色付けもできます。** `tint` は2色を指定し、マップが継承したすべてを、その2色の間のグラデーションに沿って色変えします。継承した各色の明るさがグラデーション上の位置になるので、黒は `from` に、白は `to` になり、その間の色調は割合に応じて混ぜられます。透明度はそのままです。そのため、グレースケールのテンプレートと2色で、完全なバリエーションになります。

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` は省略でき、その場合は黒になって、`tint` は通常の乗算になります。描画時の `tintindex` と同じ形です。違いは、こちらは PNG に1回だけ描き込まれてキャッシュされるため、フレームごとのコストがなく、何も色付けしないテクスチャにも適用できることです。ただし、`grass` や `foliage` のようにバイオームに追従することはできません。

テンプレートは通常のマップのままです。開いて見ても、そのままのグレーで描画されます。2色とも `#RRGGBB`、`#AARRGGBB`、先頭が `0x` の形式を取り、そのどれでもない値の場合は、間違った色で描画するのではなく、マップを描画しません。`tint` はほかのものと同様に継承され、継承の連鎖の中で最初に見つかったものが優先されるので、バリエーション自身の `tint` は、継承元のものより優先されます。画像のテンプレートでも機能し、その場合はパレットの色の置き換えのあとに実行されます。

**`tint` は2色の間のグラデーションです。** そのため、色調がそのグラデーション上にあるテクスチャにしか向きません。鉱石の石と粒のように、無関係な2つの領域を持つ形はそうではないので、代わりにパレットを書き出す必要があります。

**テンプレートの文字が何を意味するかを知ること**は、テンプレートを拡張するときに厄介な部分で、上の `notes` ブロックはそのためにあります。文字から短い説明への対応で、パレットと同じように継承され、描画はされません。テンプレートの文字にラベルを付けておけば、それを拡張する人は、どれを上書きすればよいかが分かります。

`/rdpl pixelmap <namespace:path>` は、マップが最終的にどうなったかを報告します。連鎖上のファイルを1つずつ開かなくてもバリエーションを書けるので、確実な方法です。

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  鉱石の本体、どの塊でもほとんどを占める
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  鉱石の影、最も暗い色調
  a  #747474  86 pixel(s)  set by gem_ore.png.json   石、最も多い色調
```

各文字について、その色、覆うピクセル数、連鎖のどのファイルがそれを設定したか、そのファイルが何のための文字だと説明しているかが一覧になります。パスは `mypack:blocks/panel` のような短い形でも、完全な形でも指定できます。ピクセル数が0と表示される文字は、パレットには書かれているのに、rows のどこでも使われていない文字で、多くの場合は行の打ち間違いです。

**描画された画像はディスクに保存されます。** 保存先は `rdploader/pixelmap-cache` で、名前空間ごとのフォルダーに、テクスチャ名の末尾にソースのハッシュを付けた名前で置かれます。ハッシュはマップ自身とその上のすべてのテンプレートを含む連鎖全体にかかるため、テンプレートを編集すると、それを継承するすべてのバリエーションのスタンプが変わり、すべて描き直されます。マップが描き直されると、古いファイルは削除されます。

このフォルダーは、パックをスキャンするたびにも走査され、どのパックももう提供していないマップの画像は、空になったフォルダーとともに削除されます。テクスチャの名前を変えたり、パックを外したり、マップを削除したりすると、そのキャッシュ画像もいつまでも残らず一緒に消えます。フォルダー全体を削除しても、再描画の時間がかかるだけで、ほかにコストはありません。パックのスキャンでは読み飛ばされるため、パックと間違われることもありません。

PNG が常に優先されます。`panel.png` と `panel.png.json` の両方がある場合は PNG が使われ、マップは描画されません。そのため、生成したテクスチャをあとから手描きのものに差し替えても、それを指すものは何も変更する必要がありません。

**これらのファイルを手で書く必要はありません。** リポジトリの [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap) に、一連の変換作業用のスクリプトが入っています。`png_to_pixelmap.py` は1つの PNG をマップに変換し、`convert_pack.py` はパックが持つすべてのテクスチャに対してそれを行い、`verify_pack.py` は変換したパックのマップを描画して元の PNG と比較します。そのため、元のファイルを脇に置く前に、変換結果を信頼できます。

### 知っておきたい落とし穴

*モデル、ブロックステート、テクスチャ*

**バニラのモデルをそのまま指定したブロックステートは、バニラのテクスチャも継承します。** `normal_torch`、`ladder`、`wooden_door_*`、`wheat_stage*` はいずれも専用のテクスチャを持つため、これらを指すブロックは、ブロックステートに何を書いてもバニラの見た目になります。`cube_all`、`cross`、`block/crop` などの親モデルは、ブロックステートからテクスチャを受け取り、意図どおりに動作します。[ドア、トラップドア、フェンスゲート](#ドアトラップドアフェンスゲート)に挙げたドア、トラップドア、ゲートの親モデルも同様です。

**`forge_marker: 1` はマルチパートに対応していません。** ツタのブロックステートは、テクスチャを渡すのではなくモデルに埋め込んだ、通常のバニラのマルチパートにする必要があります。

**名前は言語ファイルから取得され、ブロックには名前が2つ必要です。** ブロックやアイテムは、`lang/en_us.lang` で名前を与えるまで、生のキーのまま表示されます。手に持って設置するアイテムのキーは、ブロックのレジストリ名にバリアントを続けたもので、`tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore` です。多くのパックが覚えているのはこちらです。ブロック自体のキーはレジストリ名だけで、`tile.mypack:ruby_ore.name=Ruby Ore` です。設置済みのブロックに名前を尋ねるものはこちらを読みます。コンテナの画面のタイトルバーもその1つです。両方を書いてください。そうしないと、アイテムは手に持ったときは正しく表示されるのに、それが開く画面のタイトルが空白になります。

**バリアントが1つの種類は、名前を2回書きます。** 複数のバリアントを持てるブロックのキーは、上記のとおりレジストリ名だけです。メタデータのすべてを形状に使うブロックは、その後ろにバリアント名が付きます。たとえば `blocks/my_door.json` で定義した、`my_door` という名前のバリアントが1つのドアは、`tile.mypack:my_door.my_door.name=My Door` になります。これに当てはまるのは、`door`、`trapdoor`、`fence_gate`、`banner`、`stairs`、`ladder`、`torch`、`crop`、`cane`、`sapling`、`vine` です。ドアや旗のように、そうした種類に専用のアイテムがある場合は、同じキーが `tile.` ではなく `item.` の下にもう一度必要です。

## バニラにブロックを正しく扱わせる

*ブロックとアイテム*

バニラは、自分のブロックかどうかを十数か所で同一性によって調べるため、パックのブロックが当然動くはずの場面で動かないことがよくあります。2つのキーで解決できます。

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** は、ブロックが対応する Forge の植物タイプを列挙します。これにより、苗木、作物、花をその上に植えられるようになります。

**`behavesAs`** は、バニラがそのブロックを自前のブロックの1つとして扱うようにします。

| 値        | 説明                                                                                                  |
| --------- | ----------------------------------------------------------------------------------------------------- |
| `till`    | クワで耕地にできます                                                                                  |
| `path`    | シャベルで土の道にできます                                                                            |
| `bush`    | 土と同じように、花、草、苗木を植えることができ、そのまま残ります。`plantTypes` の `plains` と同じです |
| `animals` | 草ブロックと同じように、明るい場所で動物がスポーンします                                              |

### スポーンと天候の防護

ブロックは、周囲のモブのスポーンを防いだり、周囲の地面に天候が届かないようにしたり、その両方を行ったりできます。

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** は、ブロックを中心とした立方体の範囲で自然スポーンを止めます。範囲は上下も含めて全方向に `radius` ブロックです。スポナー、スポーンエッグ、コマンド、繁殖はそのまま使えます。ブロックを置いた時点で有効になり、壊すと止まります。

| キー       | 値                          | デフォルト | 説明                                                                                         |
| ---------- | --------------------------- | ---------- | -------------------------------------------------------------------------------------------- |
| `radius`   | 1〜128                      | 32         | ブロックが届く範囲                                                                           |
| `mobs`     | `hostile`、`passive`、`all` | `hostile`  | 止めるモブ: モンスター、それ以外、または両方                                                 |
| `entities` | エンティティIDのリスト      | なし       | これらだけを止めます。範囲は `mobs` の内側のままです。不明なIDはログに記録され、無視されます |

**`blocksWeather`** は、ブロックから横に `radius` ブロック以内の、どの高さの柱にも雨と雪が届かないようにします。その場所では雪が積もらず（季節の雪も含む）、水は凍らず、大釜は満たされず、雷も落ちません。RDPLを入れたプレイヤーには、そこに降る雨や雪は見えず、雨の音も聞こえません。地面にすでにある雪は溶けます。独自の天候描画を持つディメンションでは、そこでも雨が描かれます。

| キー     | 値     | デフォルト | 説明                   |
| -------- | ------ | ---------- | ---------------------- |
| `radius` | 1〜128 | 32         | 横方向に届くブロック数 |

[目次](../../HOWTO.md#日本語) · [← 前へ](02-how-packs-work.md) · [次へ →](03-blocks-and-items-2.md)
