[目次](../../HOWTO.md#日本語) · [← 前へ](10-other-mods.md)

# リファレンス

## 値の一覧

*リファレンス*

### 使用できる名前

*値の一覧*

これらは、上の表で「マテリアルのどれか」などと書かれている箇所で、パーサーが受け付ける名前です。認識されないものはログに記録され、デフォルトに置き換えられます。

**ブロックのマテリアル。** `air`、`grass`、`ground`、`wood`、`rock`、`iron`、`anvil`、`water`、`lava`、`leaves`、`plants`、`vine`、`sponge`、`cloth`、`fire`、`sand`、`circuits`、`carpet`、`glass`、`redstone_light`、`tnt`、`coral`、`ice`、`packed_ice`、`snow`、`crafted_snow`、`cactus`、`clay`、`gourd`、`dragon_egg`、`portal`、`cake`、`web`、`piston`、`barrier`、`structure_void`。ゲーム自身にはもうマテリアルがありません。各名前は、1.12.2でそのマテリアルが担っていたことを行います。マップの色、何かをドロップするのにツールが必要かどうか、ピストンがどう扱うか、溶岩で燃えるか、流れる液体に流されるか、設置したブロックに置き換えられるかを決めます。

**サウンドタイプ。** `wood`、`ground`、`plant`、`stone`、`metal`、`glass`、`cloth`、`sand`、`snow`、`ladder`、`anvil`、`slime`。

**マップの色。** `air`、`grass`、`sand`、`cloth`、`tnt`、`ice`、`iron`、`foliage`、`snow`、`clay`、`dirt`、`stone`、`water`、`wood`、`quartz`、`adobe`、`magenta`、`light_blue`、`yellow`、`lime`、`pink`、`gray`、`silver`、`cyan`、`purple`、`blue`、`brown`、`green`、`red`、`black`、`gold`、`diamond`、`lapis`、`emerald`、`obsidian`、`netherrack`。

**描画レイヤー。** `solid`、`cutout`、`cutout_mipped`、`translucent`。空にすると、ブロックはその種類に合ったものを選びます。

**レアリティ。** `common`、`uncommon`、`rare`、`epic`。

**松明のパーティクル。** `none`、`flame`、`colored`。`colored`は`particleColor`を使います。

**ツールの種類。** `pickaxe`、`axe`、`shovel`、`hoe`、`sword`。

**防具のスロット。** `head`または`helmet`、`chest`または`chestplate`、`legs`または`leggings`、`feet`または`boots`。

**色合い。** `biome`、`none`、または6桁の16進カラー。定義内のどこでも、色は16進数で、先頭の`#`は付けても付けなくてもかまいません。

**アイテムの選択子。** アイテム名を取るリスト（無効化やロックのファイル、レシピファイルの`inputs`、ツールチップのリスト）ではどこでも、`"@tab:<id>"` は、そのIDのクリエイティブタブにあるすべてのアイテムを指します。例：`"@tab:building_blocks"` や `"@tab:minecraft:tools_and_utilities"`。名前空間がなければ `minecraft` です。不明なタブは、選択子の名前と既知のタブを挙げたエラーを1回ログに記録し、何も選びません。

**挙動**（`behavesAs`用）。`till`、`path`、`bush`、`animals`。

`plantTypes`の**植物の種類。** `plains`、`desert`、`beach`、`cave`、`water`、`nether`、`crop`。1.20.1のみです。1.21.1はキーを読み込みますが無視します。

**バイオームタイプ**は、表に「バイオームタイプのリスト」とあるところで、バイオームタグを表す語です。`biomeTypes`、バイオームの`types`、テンプレートの`roles`、`biomes`セクションで使います。`ocean`、`deepocean`、`beach`、`river`、`mountain`、`mesa`、`hills`、`coniferous`、`jungle`、`forest`、`savanna`、`overworld`、`nether`、`end`、`hot`、`cold`、`sparse`、`dense`、`wet`、`dry`、`spooky`、`dead`、`lush`、`mushroom`、`magical`、`rare`、`plateau`、`modified`、`water`、`desert`、`plains`、`swamp`、`sandy`、`snowy`、`wasteland`、`void`。バニラの語は`minecraft:is_*`タグに、残りは慣習のタグ（1.20.1では`forge:is_*`、1.21.1では`c:is_*`）に対応します。`minecraft:is_forest`や`#minecraft:is_forest`のように書き出したタグは、そのまま使われます。大文字と小文字は区別されないので、1.12.2の`FOREST`も引き続き読み込まれます。

ワールドテンプレートの`roles`の**役割**です。上のバイオームタイプの語のどれでも使えます。それぞれ、阻止によって取り除かれたあとの、そのタグを持つバイオームを埋めるバイオームを指定します。たとえば`"ocean": "mypack:ruby_ocean"`なら、海が阻止された場所すべてにルビーの海が置かれます。

ワールドテンプレートの`structures`と、`structures`グループ自身のリストで使う**構造物**です。1.12.2の名前である`villages`、`mineshafts`、`strongholds`、`temples`、`monuments`、`mansions`、`netherbridges`、`endcities`、またはゲームやModが同梱する任意の構造物セット（`pillager_outposts`、`ancient_cities`、`trail_ruins`、`shipwrecks`、`ocean_ruins`、`ruined_portals`、`nether_fossils`、`buried_treasures`、`desert_pyramids`、`jungle_temples`、`igloos`、`swamp_huts`、`woodland_mansions`、`ocean_monuments`、`nether_complexes`、`end_cities`など）を使います。1.12.2の名前は、それが指していたセットとして読まれ、たとえば`temples`は砂漠のピラミッド、ジャングルの神殿、イグルー、スワンプの小屋をまとめたものです。1.12.2のポピュレートの名前も、このバージョンのワールドで対応する部分として読まれます。`caves`は洞窟のカーバー（ノイズ洞窟は`noiseCaves`）、`ravines`は渓谷、`dungeons`はモンスターの部屋、`lavalakes`は溶岩の湖、`netherlava`はネザーのむき出しの溶岩の泉、`fire`はネザーの炎の群れ、`glowstone`はそのグロウストーン、`ice`は凍った最上層、`animals`はチャンクの作成時に置かれる動物です。`waterlakes`は受け付けますが、このバージョンには水の湖がないので何もしません。

バイオームのスポーンと割合の**生き物の種類**です。`creature`、`monster`、`ambient`、`water`。エンティティのバリアントのスポーンには、`water_ambient`や`underground_water_creature`など、このバージョンのほかのリストも名前で指定できます。

`oreTypes`の**鉱石の種類**です。`COAL`、`IRON`、`COPPER`、`GOLD`、`REDSTONE`、`DIAMOND`、`LAPIS`、`EMERALD`、`QUARTZ`、`DIRT`、`GRAVEL`、`DIORITE`、`GRANITE`、`ANDESITE`、`TUFF`、`CLAY`、`SILVERFISH`、ほかの鉱石には`CUSTOM`を使います。

エンティティのバリアントの`immuneTo`の**ダメージの種類**です。大文字と小文字、アンダースコアの有無は問いません。1.12.2の名前で、それぞれ当時カバーしていたものを指します。`inFire`（焚き火も）、`onFire`（誰も撃っていないファイアボールも）、`lava`、`hotFloor`、`inWall`（ワールドボーダーも）、`cramming`、`drown`、`starve`、`cactus`、`fall`、`flyIntoWall`、`outOfWorld`（`/kill`も）、`generic`、`magic`、`indirectMagic`、`wither`、`anvil`、`fallingBlock`、`dragonBreath`、`fireworks`、`lightningBolt`、`thorns`、`arrow`、`fireball`、`thrown`、生き物の攻撃・ラマの唾・シュルカーの弾・ウィザーの頭蓋骨を指す`mob`、プレイヤーの攻撃を指す`player`、ベッドのように誰も起こしていない爆発を指す`explosion`、クリーパーや点火されたTNTのように生き物やプレイヤーが起こした爆発を指す`explosion.player`です。このバージョン独自のダメージにも名前があります。どちらの種類の燃焼も指す`fire`、`lightning`、`void`、`freeze`、`dryOut`、`sweetBerry`です。それ以外は、`minecraft:sonic_boom`やModの独自のものなど、ダメージの種類のIDとして読まれます。

エンティティのバリアントの`sounds`、ロックボックスの`openSound`、ポータルの`sound`の**サウンド名**です。登録されている任意のサウンドイベントで、ゲームのもの、Modのもの、パックが`sounds`で追加したものを使えます。1.12.2の名前は、そのサウンドが現在持つ名前として読まれ、`entity.endermen.scream`は`entity.enderman.scream`を、`block.cloth.step`は`block.wool.step`を、`entity.small_slime.squish`は`entity.slime.squish_small`を、`record.cat`は`music_disc.cat`を再生します。このバージョンで廃止された、エンダーマン、シロクマ、オオカミ、ゾンビピッグリンのオウムの鳴きまね4つは、何も再生しません。

### バイオームのリストの項目

*値の一覧*

`biomeNames`、`biomeWhitelist`、`flatBedrockBiomes` の各項目は、単純な名前か、次のオブジェクトのいずれかです。

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| 形式                     | 一致するもの                                                                                       |
| ------------------------ | -------------------------------------------------------------------------------------------------- |
| `"name"`                 | 分かりやすい名前か、登録名の全体                                                                   |
| `"#tag"`                 | `#minecraft:is_ocean` のようなバイオームタグ、またはバイオーム種別の語である `#ocean` のバイオーム |
| `{"regex": "<pattern>"}` | 登録名の全体（`minecraft:ocean` など）がパターン全体に一致するバイオーム                           |
| `{"and": [<entries>]}`   | 内側のすべてのエントリに一致するバイオーム                                                         |
| `{"or": [<entries>]}`    | 内側のエントリのどれか1つに一致するバイオーム                                                      |

## キーバインド、HUD、クライアントイベントのキー

*リファレンス*

クライアント側で動く5種類のパックファイルのキーです。各セクションの規則は、[キーバインドファイル](09-control-1.md#キーバインドファイル)、[Mod名のファイル](09-control-1.md#mod名のファイル)、[HUDファイル](09-control-1.md#hudファイル)、[クライアントイベント](09-control-1.md#クライアントイベント)、[レシピビューアーファイル](10-other-mods.md#レシピビューアーファイル)にあります。

### キーバインドのキー

```json
{ "key": "key.keyboard.g", "name": "ギルドの掲示板を開く", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| キー       | 必須   | 値               | デフォルト | 役割                                                                                                                                                                                                    |
| ---------- | ------ | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | いいえ | 文字列のリスト   | なし       | 存在しなければならないMod、名前空間、または `config:` の選択肢                                                                                                                                          |
| `key`      | はい   | キー名           | なし       | 押されるキー（`key.keyboard.g` または `key.mouse.left`）                                                                                                                                                |
| `name`     | はい   | テキスト         | なし       | 操作設定画面の表示名。言語キーは翻訳されます                                                                                                                                                            |
| `category` | いいえ | テキスト         | `RDPL`     | 操作設定画面のグループ                                                                                                                                                                                  |
| `runs`     | いいえ | テキスト         | なし       | 押されたときに、プレイヤーについて開始されます                                                                                                                                                          |
| `cooldown` | いいえ | 整数（ティック） | `0`        | 2回の押下のあいだの最短時間                                                                                                                                                                             |
| `command`  | いいえ | 小文字の名前     | なし       | 同じ動作のパックのコマンド。関数の `runs` が必要です。`/reload` の後、または再起動後に現れます                                                                                                          |
| `when`     | いいえ | オブジェクト     | なし       | クライアントが確認できる条件です。満たされない間は、押しても何も送られません。サーバーだけが確認できるキーがあると、ファイル全体が無視されます。カードの[When](08-game-modes.md#実行条件)と同じキーです |

再読み込みすると、変更されたキーやカテゴリーが反映され、プレイヤーが割り当て直したキーは保持されます。新しい、または名前を変えたキーバインドには再起動が必要です。削除された、または名前を変えたキーバインドは、ゲームを再起動するまで操作設定画面に残り、何もしません。その旨はログに一度出力されます。

### Mod名のキー

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| キー          | 必須         | 値             | デフォルト | 役割                                                           |
| ------------- | ------------ | -------------- | ---------- | -------------------------------------------------------------- |
| `requires`    | いいえ       | 文字列のリスト | なし       | 存在しなければならないMod、名前空間、または `config:` の選択肢 |
| `mod`         | はい         | Mod ID         | なし       | 名前を変えるModです。読み込まれていないModは無視されます       |
| `name`        | 2つのうち1つ | テキスト       | なし       | Modリストと、JEIやHWYLAのツールチップの行での新しい名前        |
| `description` | 2つのうち1つ | テキスト       | なし       | Modリストでの新しい説明                                        |

### HUDのキー

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| 場所     | キー                                  | 値                                                                                                 | デフォルト           | 役割                                                                                                                                |
| -------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| ファイル | `requires`                            | 文字列のリスト                                                                                     | なし                 | Mod、名前空間、または `config:` の選択肢                                                                                            |
| ファイル | `anchor`                              | `top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom`、`bottom_right` | `top_left`           | 行が画面に置かれる場所                                                                                                              |
| ファイル | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | アンカーから行を動かします（ピクセル単位）                                                                                          |
| ファイル | `show`                                | オブジェクト                                                                                       | 常に表示             | 行をいつ表示するか                                                                                                                  |
| ファイル | `parts`                               | リスト                                                                                             | なし                 | パーツで、左から右に描かれます                                                                                                      |
| show     | `synced`                              | 同期値の名前                                                                                       | なし                 | 下のキーが確認する同期値                                                                                                            |
| show     | `is`、`isNot`                         | テキスト、数値、または真偽値                                                                       | なし                 | 等しい、または等しくない                                                                                                            |
| show     | `atLeast`、`atMost`、`above`、`below` | 数値                                                                                               | なし                 | 数値の範囲。`above` と `below` は厳密です                                                                                           |
| show     | `set`                                 | 真偽値                                                                                             | `true`               | `false` は、値が設定されていない間だけ表示します                                                                                    |
| show     | `data`                                | 1つの確認、またはリスト                                                                            | なし                 | 同期データのとおりの確認                                                                                                            |
| show     | `stage`、`notStage`                   | ステージ名またはリスト                                                                             | なし                 | これらのステージがあるとき、またはないときに表示します                                                                              |
| show     | `holds`                               | アイテムID、`#` のタグ、または `*`                                                                 | なし                 | どちらかの手が一致するものを持っている間に表示します                                                                                |
| show     | `screen`                              | `none`、`any`、または画面のクラス名                                                                | `any`                | どの画面が開いていてよいか                                                                                                          |
| show     | `when`                                | オブジェクト                                                                                       | なし                 | カードの[When](08-game-modes.md#実行条件)のうち、クライアントが確認できるキーです。サーバーだけのキーはログに記録され、無視されます |
| part     | `type`                                | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line`、`script`                           | なし                 | 描くパーツ                                                                                                                          |
| part     | `script`、`scriptFile`                | JavaScript、または `scripts/` 以下のパス                                                           | なし                 | `script` パーツが実行する内容です。[HUDスクリプト](09-control-1.md#hudスクリプト)を参照                                             |
| part     | `text`                                | `{name}` を含むテキスト                                                                            | 空                   | テキストパーツの文字                                                                                                                |
| part     | `texture`                             | `namespace:path`                                                                                   | なし                 | アイコンまたは矩形の画像                                                                                                            |
| part     | `item`                                | アイテムID                                                                                         | なし                 | アイテムパーツのアイテム                                                                                                            |
| part     | `value`、`max`                        | 数値または `{name}`                                                                                | `0`、`100`           | バーの満たし具合（`max` に対して）                                                                                                  |
| part     | `color`                               | 16進数の色                                                                                         | `#FFFFFF`            | バーの塗り、矩形または線の色                                                                                                        |
| part     | `back`                                | 16進数の色                                                                                         | `#000000`            | バーの背景                                                                                                                          |
| part     | `from`、`to`                          | グラデーションの16進数の色                                                                         | `#FFFFFF`、`#000000` | グラデーションの始点と終点                                                                                                          |
| part     | `to`                                  | 線の場合は `[x, y]`                                                                                | なし                 | 線の終点（パーツからの相対位置）                                                                                                    |
| part     | `direction`                           | `vertical` または `horizontal`                                                                     | `vertical`           | グラデーションの向き                                                                                                                |
| part     | `width`、`height`                     | 整数のピクセル                                                                                     | 種類ごと             | パーツの大きさ                                                                                                                      |
| part     | `x`、`y`、`alpha`                     | 整数のピクセル。0から1                                                                             | `0`、`1`             | 微調整と透け具合                                                                                                                    |

パーツは、これらの組み込みの名前を同期値と同じように読みます：`screen_width`、`screen_height`、`mouse_x`、`mouse_y`、`weight`（所持重量）、`weight_max`、`season`（テキスト）、`day`、`hunger`。同じ名前の同期値が表示されることはなく、`show` の `synced` と `data` の確認は組み込みの値を見ません。

### クライアントイベントのキー

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
```

| キー         | 必須                    | 値                                                                                                                                                     | デフォルト | 役割                                                               |
| ------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------- | ------------------------------------------------------------------ |
| `requires`   | いいえ                  | 文字列のリスト                                                                                                                                         | なし       | Mod、名前空間、または `config:` の選択肢                           |
| `event`      | はい                    | `client_start`、`client_login`、`client_logout`、`client_tick`、`debug_text`、`block_highlight`、`tooltip`、`screen_open`、`key_press`、`client_event` | なし       | 種類                                                               |
| `every`      | いいえ                  | 整数（ティック）、1以上                                                                                                                                | `20`       | `client_tick` のみ                                                 |
| `filter`     | いいえ                  | `dimension`、`tooltip` では `item`、`block_highlight` では `block` と `item`                                                                           | すべて     | どのイベントを数えるか                                             |
| `when`       | いいえ                  | オブジェクト                                                                                                                                           | なし       | クライアントが確認できる条件。ほかは項目を拒否します               |
| `show`       | いいえ                  | HUDファイルのIDのリスト                                                                                                                                | なし       | 表示するHUD要素                                                    |
| `hide`       | いいえ                  | HUDファイルのIDのリスト                                                                                                                                | なし       | 隠すHUD要素                                                        |
| `sound`      | いいえ                  | サウンドイベントのID                                                                                                                                   | なし       | UIカテゴリで、位置なしに鳴らすサウンド                             |
| `volume`     | いいえ                  | 数値                                                                                                                                                   | `1.0`      | サウンドの音量                                                     |
| `pitch`      | いいえ                  | 数値                                                                                                                                                   | `1.0`      | サウンドの音程                                                     |
| `line`       | `debug_text` では必須   | `{name}` を含むテキスト                                                                                                                                | なし       | 追加されるF3の行                                                   |
| `side`       | いいえ                  | `left` または `right`                                                                                                                                  | `left`     | F3の行が入る列                                                     |
| `color`      | いいえ                  | 16進数の色                                                                                                                                             | `#000000`  | `block_highlight` の箱の色                                         |
| `alpha`      | いいえ                  | 0から1                                                                                                                                                 | `0.4`      | `block_highlight` の箱の不透明度                                   |
| `script`     | いいえ                  | テキスト                                                                                                                                               | なし       | インラインのJavaScript。`scriptFile` と一緒には使えません          |
| `scriptFile` | いいえ                  | `scripts/` 以下のパス（`.js` で終わる）                                                                                                                | なし       | 同じ名前空間のスクリプトファイル                                   |
| `key`        | `key_press` では必須    | キーバインドのID                                                                                                                                       | なし       | 項目が聞き取るキーバインド                                         |
| `class`      | `client_event` では必須 | 完全なイベントクラス名                                                                                                                                 | なし       | 聞き取るイベントクラス                                             |
| `bus`        | いいえ                  | `forge` のみ                                                                                                                                           | `forge`    | クラスのバス。`client_event` のみ。受け付けるのは `forge` だけです |
| `subclasses` | いいえ                  | 真偽値                                                                                                                                                 | `false`    | `class` を継承するクラスについても実行                             |
| `priority`   | いいえ                  | `highest`、`high`、`normal`、`low`、`lowest`                                                                                                           | `low`      | リスナーがバス上のどこに置かれるかです。`client_event` のみ        |

クライアントイベントの `when` のキーのうち、クライアントが読めないもの（`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`、スコアと幸運のキー）は項目を拒否します。`script` を持つ `when` も拒否されます。`hud_draw` は独自の種類ではなく、`script` 型のHUDファイルのパーツです。`screen_close` は読み込み時に拒否されます。スクリプトについては [クライアントイベント](09-control-1.md#クライアントイベント) を参照してください。

### ビューアーのキー

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| キー             | 必須   | 値                                                                        | デフォルト | 役割                                                                                                                                                                                                                                                                                               |
| ---------------- | ------ | ------------------------------------------------------------------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | いいえ | 文字列のリスト                                                            | なし       | Mod、名前空間、または `config:` の選択肢。すべて読み込まれている必要があります                                                                                                                                                                                                                     |
| `info`           | いいえ | `items` と `text` を持つオブジェクトのリスト                              | なし       | 挙げたアイテムの JEI の説明ページ。`text` は言語キーです。`items` では `*` は使えません                                                                                                                                                                                                            |
| `hide_recipes`   | いいえ | レシピの選択子に加え、JEI のカテゴリーIDとしての `types` と `anyCategory` | なし       | 選択子が選ぶクラフトのレシピと、`types` のすべてのカテゴリーを隠します。`anyCategory`: `true` にすると、`inputs` と `outputs` をすべての JEI カテゴリーのレシピに適用し、判定はアイテムスタックだけで行います。`names`、`regex`、`namespaces`、`groups` は、引き続きクラフトのレシピだけを選びます |
| `anyCategory`    | いいえ | `true` または `false`、`hide_recipes` の中で指定                          | `false`    | `hide_recipes` を参照                                                                                                                                                                                                                                                                              |
| `add_items`      | いいえ | アイテムIDのリスト。`{nbt}` 可                                            | なし       | JEIのアイテムリストに追加するアイテムスタック。カスタムデータだけが違うものには `subtypes` が必要                                                                                                                                                                                                  |
| `hide_items`     | いいえ | ブロックとアイテムの名前のリスト。`#tag` と `*` が使えます                | なし       | JEI のアイテムリストから隠すアイテム。`*` はすべてのアイテムです                                                                                                                                                                                                                                   |
| `withPlacedForm` | いいえ | `true` または `false`                                                     | `false`    | `true` にすると、`hide_items` の各アイテムについて、それが置かれた形のアイテムも隠します                                                                                                                                                                                                           |
| `hide_fluids`    | いいえ | 液体IDのリスト                                                            | なし       | JEIの材料リストから隠す液体                                                                                                                                                                                                                                                                        |
| `subtypes`       | いいえ | オブジェクト。アイテムIDから、カスタムデータキーのリストへ                | なし       | アイテムのスタックを別の項目として数えるカスタムデータキー                                                                                                                                                                                                                                         |
| `catalysts`      | いいえ | `category` と `items` を持つオブジェクトのリスト                          | なし       | JEIのカテゴリーの触媒として表示するアイテム                                                                                                                                                                                                                                                        |
| `groups`         | いいえ | オブジェクトのリスト                                                      | なし       | JEIでは未対応。ログに1回記録され、表示されない                                                                                                                                                                                                                                                     |
| `drops`          | いいえ | `true` または `false`                                                     | `false`    | `true` にすると、`mob_drops` や `block_drops` ファイルが与える各アイテムに JEI の説明ページを追加し、どこでドロップするかを一覧にします。専用サーバーのプレイヤーは、クライアント側のパックからそのページを見られます                                                                              |
| `categories`     | いいえ | カテゴリオブジェクトのリスト                                              | なし       | 独自のJEIカテゴリを追加します。下を参照                                                                                                                                                                                                                                                            |

独自のカテゴリの例：

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| 場所       | キー        | 必須   | 値                     | 既定値 | 働き                                                                                                                                    |
| ---------- | ----------- | ------ | ---------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------- |
| カテゴリー | `id`        | はい   | テキスト               | なし   | カテゴリーの名前を指定します。JEI では `resourcedatapackloader:viewer_<id>` になります。使えるのは小文字、数字、`/`、`.`、`_`、`-` です |
| category   | `title`     | いいえ | 言語キーまたはテキスト | ID     | タブのタイトルです                                                                                                                      |
| category   | `icon`      | いいえ | アイテムID             | なし   | タブの画像です                                                                                                                          |
| category   | `rows`      | はい   | 行オブジェクトのリスト | なし   | 1行に1つのレシピです                                                                                                                    |
| category   | `catalysts` | いいえ | アイテムIDのリスト     | なし   | カテゴリの触媒として表示されるアイテムです                                                                                              |
| row        | `inputs`    | はい   | 1から9個のアイテムID   | なし   | 入力に入るものです                                                                                                                      |
| row        | `outputs`   | はい   | 1から9個のアイテムID   | なし   | 出力として出てくるものです                                                                                                              |
| row        | `text`      | いいえ | 言語キーまたはテキスト | なし   | レシピと一緒に表示される1行です                                                                                                         |

`id` がないカテゴリ、または使える行がないカテゴリはスキップされます。入力または出力がない行、あるいはどちらかが9個を超える行も同様にスキップされます。その理由はログに記録されます。JEIには、パックが持つワールド内の変換の種類ごとにカテゴリも追加されます。`resourcedatapackloader:item_in_fluid`、`resourcedatapackloader:burn`、`resourcedatapackloader:explosion`、`resourcedatapackloader:piston` で、ビューアーのファイルは不要です。`when` またはスクリプトを持つ変換には「条件付き」と表示されます。

## フォルダー一覧

*リファレンス*

すべてのフォルダーの完全なパスと、それを説明するセクションへのリンクは、[ファイルの置き場所](01-getting-started.md#ファイルの置き場所)にあります。

## コマンド

*リファレンス*

### 独自のコマンド

*コマンド*

`/rdpl`は自分のマシンで動作し、触れるものはすべて自分のものなので、権限は不要です。リロードは自分が所有するフォルダーを再スキャンして自分のリソースを更新します。サーバーには届かないので、サーバー側のコピーは代わりに`/rdplserver reload`で再読み込みします。シングルプレイでは両者は同じマシンなので、`/rdpl reload`は[プロパティのオーバーライド](03-blocks-and-items-2.md#プロパティのオーバーライド)を再適用し、チームを再編成する操作でもあります。

| コマンド                                                                                                   | レベル           | 説明                                                                                                                                                                                                                  |
| ---------------------------------------------------------------------------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | なし             | 読み込まれているすべてのパックと、その優先順位、内容です。パックをクリックすると、その中のファイルを調べられます                                                                                                      |
| `/rdpl which <namespace:path>`                                                                             | なし             | 指定したファイルを提供しているパックと、それに隠されているパックです                                                                                                                                                  |
| `/rdpl reload`                                                                                             | なし             | フォルダーを再スキャンして、すべてを再読み込みします。ゲーム自身のリソースの再読み込みも含みます                                                                                                                      |
| `/rdpl reload <group>`                                                                                     | なし             | `textures`、`models`、`languages`、`sounds`、`shaders`のうち、1種類だけをリロードします                                                                                                                               |
| `/rdpl unused`                                                                                             | なし             | パックの中で、まだ何からも要求されていないファイルです。たいていはパスの誤字です                                                                                                                                      |
| `/rdpl config unused`                                                                                      | なし             | インストールされたどのパックももう定義していない、`rdploader/config`のオプションファイルです                                                                                                                          |
| `/rdpl config prune`                                                                                       | なし             | それらのファイルを削除します                                                                                                                                                                                          |
| `/rdpl pixelmap <namespace:path>`                                                                          | なし             | [ピクセルマップ](03-blocks-and-items-1.md#ピクセルマップで書くテクスチャ)が、文字ごとにどう出力されたかです                                                                                                           |
| `/rdpl biome`、`biome list`、`biome list all`                                                              | なし             | 生成されうるすべてのバイオームとそのID。`all` は何も生成できないものも含みます                                                                                                                                        |
| `/rdpl biome here`                                                                                         | なし             | 今いるバイオームの名前、ID、番号です                                                                                                                                                                                  |
| `/rdpl biome find <name>`                                                                                  | サーバー側       | 連携コマンドです。そのまま`/rdplserver`に渡されて判定されるので、下の表を参照してください                                                                                                                             |
| `/rdpl dumpregistry`                                                                                       | サーバー側       | リンクされています。すべてのブロックとアイテムのIDを、ブロックステートとデフォルトのコンポーネントとともにサーバーのフォルダーの`rdpl-registry.txt`に書き出します                                                     |
| `/rdpl team`                                                                                               | なし             | パックが編成したサイド、それぞれの色、自分がどのサイドにいるか、各サイドのリーダー                                                                                                                                    |
| `/rdpl team join [name]`                                                                                   | なし             | サイドに参加します。パックが開放しているサイドだけが選べます。モブのサイドには歩いて入ることはできません。名前を省略すると、`balance`でプレイヤーを受け入れるサイドのうち、最もプレイヤーが少ないサイドに入れられます |
| `/rdpl team leave`                                                                                         | なし             | 所属しているサイドを抜けます                                                                                                                                                                                          |
| `/rdpl team vote <player>`                                                                                 | なし             | パックが投票でリーダーを選ぶ場合に、自分のサイドのリーダーに投票します。同票の場合は、誰もリーダーになりません                                                                                                        |
| `/rdpl team claim`                                                                                         | なし             | パックがリーダーの立候補を認めていて、サイドにまだリーダーがいない場合に、自分のサイドのリーダーになります                                                                                                            |
| `/rdpl team members [side]`                                                                                | サーバーの設定値 | リンクあり。各サイドのプレイヤー、または指定したサイドのプレイヤーを表示します                                                                                                                                        |
| `/rdpl round end`                                                                                          | サーバーの設定   | サーバーのコマンドと連動。進行中のラウンドを通常の終了処理で終え、`round_end` を発火させます。オペレーター向けです                                                                                                    |
| `/rdpl round scores`                                                                                       | サーバーの設定値 | リンクあり。このラウンドの各サイドの得点です                                                                                                                                                                          |
| `/rdpl intro [player] [now]`                                                                               | サーバーの設定値 | リンクあり。次に参加したときにイントロをもう一度再生します。`now` を付けると、すぐに再生します。ほかのプレイヤーを対象にする場合はオペレーターが必要です                                                              |
| `/rdpl locate`、`goto`、`vein`、`gate`、`pregen`、`intro`、`team`、`round`、`dimensions`、`oregen`、`game` | サーバー側       | 連携コマンドです。そのまま`/rdplserver`に渡されて判定されるので、下の表を参照してください                                                                                                                             |

**連携するサーバーのサブコマンドと、連携しないものの理由。** `locate`、`goto`、`vein`、`gate`、`pregen`、`intro`、`team`、`round`、`dimensions`、`oregen`、`game`は、ワールド、プレイヤー、ラウンドを知っているのがサーバーだけなので、常にサーバーのものを意味しうるだけです。そのため`/rdpl`はこれらを引き渡します。シングルプレイでは、これらのどれかの後ろでのタブ補完は`/rdplserver`と同じ候補を出し、サーバーでは`goto`がバニラの構造物名を候補に出します。`reload`、`list`、`which`、`unused`、`config`、`pixelmap`、`biome`は、自分のパックとクライアントについての元の意味のままです。連携したコマンドはサーバー自身の権限チェックで判定されるので、クライアントがそれをごまかすことも、偽の答えを返されることもありません。

**日々の編集:** F3+Tはテクスチャ、モデル、言語ファイルを、`/reload`はサーバーのデータを再読み込みします。ファイルを*追加*または*削除*したときは、フォルダーの内容が変わるので、`/rdpl reload`を使ってください。

### サーバーコマンド

*コマンド*

専用サーバーでは、`/rdplserver`がサーバー自身のフォルダーのコピーに対して同じことを行います。レベル列は、実行者に必要な権限レベルです。`3`はオペレーター、`2`はコマンドブロックも、`0`はどのプレイヤーでも、`4`はオペレーターより上で、誰にも届きません。

#### パックとファイル

*サーバーコマンド*

| コマンド                                | レベル | 説明                                                                                                                                                            |
| --------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3      | サーバーのフォルダーを再スキャンしてすべてを再読み込みし、そのあとチームと目標を編成し直します                                                                  |
| `/rdplserver list`                      | 3      | サーバーが読み込んだすべてのパックと、その優先順位、内容です                                                                                                    |
| `/rdplserver which <namespace:path>`    | 3      | 指定したファイルを提供しているパックと、それに隠されているパックです                                                                                            |
| `/rdplserver unused`                    | 3      | サーバーのパックの中で、まだ何からも要求されていないファイルです                                                                                                |
| `/rdplserver config unused`             | 3      | インストールされたどのパックももう定義していない、`rdploader/config`のオプションファイルです                                                                    |
| `/rdplserver config prune`              | 3      | それらのファイルを削除します                                                                                                                                    |
| `/rdplserver dumpregistry`              | 3      | すべてのブロックとアイテムのIDを、ブロックステートとデフォルトのコンポーネントとともにサーバーのフォルダーの`rdpl-registry.txt`に書き出し、パスと件数を返します |
| `/rdplserver pixelmap <namespace:path>` | 3      | ピクセルマップがどう出力されたかです                                                                                                                            |

`/rdplserver reload` は、スポーンロックとレシピロックも再読み込みするようになりました。

#### ワールドと生成

*サーバーコマンド*

| コマンド                                  | レベル | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3      | 阻止された鉱石生成の累計を、Modと種類ごとに示します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver generators`                  | 3      | 阻止されたワールドジェネレーターの累計を、Modと種類ごとに示します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver biome list [all]`            | 3      | サーバー上で生成されうるすべてのバイオームを、番号、ID、名前とともに示します。`all`は、何も生成できないものも含みます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome`                       | 3      | 今いるバイオームと、パックがそれをどう扱うかです。ID、番号、名前、`blockBiomes`が`true`かどうか、有効なワールドテンプレート、地面、その下のブロック、y 40の石を示します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome here [player]`         | 3      | 自分（または指定したプレイヤー）が今いるバイオームの名前、ID、番号です。コンソールではプレイヤーを指定します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver biome find <name>`           | 3      | そのIDまたは表示名に一致するバイオームが生成される、6400ブロック以内で最も近い場所の座標と、実行した位置からの距離です。そこまで近い場所がない場合や、名前がどのバイオームにも一致しない場合は、その旨を伝えます。`/rdpl biome find`はこれに転送されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver dimensions`                  | 3      | パックが追加したものも含む、すべてのディメンションです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver vein <entry> [radius]`       | 3      | `vein`の形のワールド生成エントリーの鉱脈が、実行した場所から何チャンク以内（1〜64、デフォルトは8）に配置されるかを、近い順に示します。そのチャンクがまだ存在するかどうかは問いません。`/rdpl vein`はこれに転送されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3      | `grow` なしでは、その根元または苗木、あるいはその木が置いたブロックの位置で成長中の木を表示します。内容は、規則または苗木、選ばれた形とその回転・反転、現在のステップと全体のステップ数、最終形の高さと幅、フェーズ、モード、次のステップまでの進み具合、経過時間、最後に成長しなかった理由、所有しているブロック数と失ったブロック数、そして幹から離れて落ちている原木の数（健全なら0）です。伐採された木は、まだ放出すべき葉の数を表示します。その座標に木がなければ `no tree at x y z` と表示します。`grow n`（省略時1、最大64）は、苗木の段階を先に含めて n ステップを一度に進めます。確率、明るさ、条件の判定は行いませんが、空間の確認は行われます。`trees` を持ち、まだ木がない一致した苗木では、最初の `grow` で木が始まります |

#### ゲートコマンド

*サーバーコマンド*

| コマンド                                  | レベル | 説明                                                               |
| ----------------------------------------- | ------ | ------------------------------------------------------------------ |
| `/rdplserver gate`、`gate list`           | 3      | すべてのゲートと、そのディメンション、範囲、開いているかどうかです |
| `/rdplserver gate check <player>`         | 3      | プレイヤーが通過したゲートです                                     |
| `/rdplserver gate grant <player> <gate>`  | 3      | プレイヤーにゲートを開きます                                       |
| `/rdplserver gate revoke <player> <gate>` | 3      | もう一度閉じます                                                   |

#### 同期データのコマンド

*サーバーコマンド*

`<target>` は `world`、またはプレイヤーです。プレイヤーは名前か、1人のプレイヤーを選ぶセレクターで指定します。`<name>` は値の名前です。各コマンドはチャットで返答し、ルールで拒否された設定は、チャットとログの両方にその旨が出ます。

| コマンド                                              | 権限レベル | 動作                                                                                                                                                                               |
| ----------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2          | 宣言された型で値を設定します。テキストにはスペースを含められます                                                                                                                   |
| `/rdplserver data set <target> <name> <type> <value>` | 2          | 型名 `text`、`number`、`bool` を指定して値を設定します。ファイルのない名前には型が必要で、ファイルのある名前は宣言された型を指定します。bool の値は `true`、`false`、`1`、`0` です |
| `/rdplserver data add <target> <name> <amount>`       | 2          | 数値の値に数を加えます。開始点はデフォルト値または0です。数字でない値は拒否されます                                                                                                |
| `/rdplserver data remove <target> <name>`             | 2          | 値を削除するので、デフォルト値、またはなしが再び表示されます                                                                                                                       |
| `/rdplserver data get <target> <name>`                | 2          | 読み取りの結果を表示します。プレイヤーの場合は、そのプレイヤーの値、次にワールドの値、次にデフォルト値です。ワールドの場合は、その値、次にデフォルト値です                         |
| `/rdplserver data list [target]`                      | 2          | 対象に設定された値を一覧にします。省くとワールドです。デフォルト値は一覧に出ません                                                                                                 |
| `/rdplserver data team <team> set <name> <value>`     | 2          | チームに宣言された値を、宣言されたときの型で設定します。存在しないチームは拒否されます                                                                                             |

#### ポートウェイコマンド

*サーバーコマンド*

| コマンド                                                      | レベル | 説明                                                                                                                                           |
| ------------------------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2      | プレイヤーのリストにある地点                                                                                                                   |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2      | その座標のポートウェイをプレイヤーのリストに追加します。ディメンションを省略すると実行者のものになります                                       |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2      | プレイヤーのリストから地点を1つ削除します                                                                                                      |
| `/rdplserver portway forget <player> all`                     | 2      | プレイヤーのリストを空にします                                                                                                                 |
| `/rdplserver portway forget <player> network <name>`          | 2      | 1つのネットワークの地点を削除します                                                                                                            |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2      | プレイヤーをその座標のポートウェイへ送ります。連れて行くもの、音、パーティクル、到着カードは適用され、ゲート、費用、クールダウンは無視されます |
| `/rdplserver portway cooldown <player> <seconds>`             | 2      | プレイヤーが次の移動までに待つ時間を設定します。`0` で解除します                                                                               |

#### 事前生成コマンド

*サーバーコマンド*

| コマンド                      | レベル | 説明                                                                                                                                |
| ----------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3      | 実行した場所から、そのチャンク数以内のすべてのチャンクを作ります。[事前生成](07-generating-the-world.md#事前生成)を参照してください |
| `/rdplserver pregen status`   | 3      | 実行がどこまで進んだかです                                                                                                          |
| `/rdplserver pregen stop`     | 3      | 実行を終了します                                                                                                                    |

#### プレイヤー、チーム、ラウンド

*サーバーコマンド*

| コマンド                                                                                 | レベル | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0      | 次に参加したときにワールドのイントロをもう一度再生します。`now` を付けると、すぐに再生します。`rdpl.playIntro()` のスクリプト呼び出しと同じ動作です。プレイヤーを指定しない場合は自分になり、どのプレイヤーでも実行できます。ほかのプレイヤーを指定するにはレベル3が必要です。`now` は、バニラのクライアントのプレイヤー、すでにイントロを読んでいるプレイヤー、表示するページがないプレイヤーには効きません。どのパックにもイントロがない場合は拒否されます |
| `/rdplserver sneak [on\|off]`                                                            | 0      | 自分だけの、しゃがみ成長のオン・オフを切り替えます。環境に `growth.sneak.toggle` がある場合に使えます（引数なしでは切り替わりません）。ほかの環境では、効果がオフであることを伝えるだけです。どのプレイヤーでも実行できます                                                                                                                                                                                                                                  |
| `/rdplserver team`、`team join [name]`、`team leave`、`team vote <player>`、`team claim` | 0      | パックが編成したサイドと、それに入る方法および離れる方法です。パックがサイドを編成している間だけ表示されます。[チーム](08-game-modes.md#チーム)を参照してください                                                                                                                                                                                                                                                                                            |
| `/rdplserver round start`、`round reset`、`round vote yes`、`round vote no`              | 0      | ロビーでパックが待機させているラウンドを開始します。実行中のラウンドをリセットするか、そのための投票を呼びかけ、投票もします。パックの得点計算が許す範囲で、開始できるのはプレイヤーだけです。パックが得点を記録している間だけ、プレイヤーに表示されます。[得点計算](08-game-modes.md#得点計算)を参照してください                                                                                                                                            |
| `/rdplserver card <rule> [players]`                                                      | 2      | [カードルール](08-game-modes.md#カード)を、そのIDまたはファイル名で指定して、名前を挙げたプレイヤーまたは自分に表示します。`when`、`repeat`、`cooldown` は無視されます                                                                                                                                                                                                                                                                                       |
| `/rdplserver card <rule> [players] key=value...`                                         | 2      | 上のコマンドと同じで、指定した各 `key=value` がカードのタイトルと行の中の `{key}` を置き換えます。`=` のない語は、直前の組の値として扱われます                                                                                                                                                                                                                                                                                                               |
| `/rdplserver talk <number>`                                                              | 0      | 開いている会話で、選択肢を番号で選びます。バニラのクライアントのクリックできる選択肢がこれを実行します。[会話](08-game-modes.md#会話)                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver talk open <targets> <dialog> <npc>`                                         | 2      | 指定したプレイヤーに、指定したエンティティを話し相手として会話を開きます。会話は ID またはファイル名で指定します。話し相手は同じワールドにいて、8ブロック以内にいる必要があります。[会話](08-game-modes.md#会話)                                                                                                                                                                                                                                             |
| `/rdplserver raid <襲撃> [プレイヤー または x y z]`                                      | 3      | 指定した[襲撃](08-game-modes.md#襲撃)を、プレイヤーの位置、座標、またはどちらもなければ自分の位置で、村なしに開始します。`reach` 以内で別の襲撃が進行中の間は拒否されます                                                                                                                                                                                                                                                                                    |
| `/rdplserver raid <襲撃> base [プレイヤー]`                                              | 3      | 指定した[襲撃](08-game-modes.md#襲撃)を、プレイヤーの拠点、またはプレイヤーを指定しなければ自分の拠点で開始します。[拠点とプレイヤーへの襲撃](08-game-modes.md#拠点とプレイヤーへの襲撃)のとおりで、条件に合う拠点がない場合、またはそのプレイヤーの拠点で襲撃が既に進行中の場合は拒否されます                                                                                                                                                               |
| `/rdplserver raid <襲撃> player <プレイヤー>`                                            | 3      | 指定した[襲撃](08-game-modes.md#襲撃)を、そのプレイヤーがどこにいても、そのプレイヤーに対して開始します。そのプレイヤーに襲撃が既に進行中の場合は拒否されます                                                                                                                                                                                                                                                                                                |
| `/rdplserver season <dimension> [name]`                                                  | 2      | そのディメンションの現在の[季節](06-the-world.md#季節)を、その日と年の中の位置とともに表示します。名前を指定すると、そのディメンションの時計をその季節の最初の日に動かします。`ownDay` のディメンションは自分の日数だけが変わり、`worldTime` のものはオーバーワールドの日数を動かすので、同じ時計のすべてのディメンションが動きます。`totalTime` のディメンションは時計を動かせないため拒否します                                                            |
| `/rdplserver team members [side]`                                                        | 0      | 各サイドのプレイヤー、または指定したサイドのプレイヤーを、そのサイドの色で表示します。誰もいないサイドは、その旨を表示します                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver round scores`                                                               | 0      | このラウンドの各サイドの得点を、サイドごとに1行ずつその色で表示します。ラウンドのすべての得点目標を並べます                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver locks [player]`                                                             | 3      | プレイヤーについて、どの[アイテムロック](04-crafting-loot-and-trade.md#アイテムロック)のグループが開いているか、また[レシピロック](04-crafting-loot-and-trade.md#レシピロック)によって何個のレシピが禁止されているかを表示します（名前順の最初の10個）。ロックが定義されていない場合は、その旨を表示します                                                                                                                                                   |
| `/rdplserver weight [player]`                                                            | 3      | プレイヤーの持ち物の重さ、上限、段階、移動速度を表示します。アイテムの重さが無効になっている場合は、その旨を表示します                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver weight held`                                                                | 3      | メインハンドのアイテムの重さを表示します。1個ずつの重さ、スタック全体の重さ、そして中身を数えるコンテナの場合はアイテムだけの重さを表示します                                                                                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata list world`                                                      | 3      | ワールドの[スクリプトデータ](09-control-1.md#スクリプト)のキーを一覧表示します。空の場合は、その旨を表示します                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver scriptdata list player <player>`                                            | 3      | そのオンラインプレイヤーのスクリプトデータのキーを一覧表示します                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata list team <team>`                                                | 3      | そのチームのスクリプトデータのキーを一覧表示します。チームはパックが定義しているものでなければなりません                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3      | 1つのキーの値を表示します。テキスト、数値、または true か false です。キーが設定されていない場合は拒否されます                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3      | 1つのキーを削除します。キーが設定されていない場合は拒否されます                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3      | その範囲のすべてのキーを削除します                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver diet <player> [get]`                                                        | 3      | プレイヤーのダイエット記憶にある異なる食べ物の数と、これまでに食べた食べ物の総数を表示します。[ダイエット](04-crafting-loot-and-trade.md#食事のバリエーション)を定義するパックがない場合は拒否されます                                                                                                                                                                                                                                                       |
| `/rdplserver diet <player> reset`                                                        | 3      | プレイヤーの食べた食べ物を開始時の状態に戻し、その後、新しい数を表示します                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver hearts <player> [get]`                                                      | 3      | プレイヤーの現在のハートと最大体力を表示します                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> reset`                                                      | 3      | ラウンドのリセットと同じように、プレイヤーのハートのカウンターを開始時のハート数に戻します。損失のカウンターは残し、それ以外はクリアします。その後、新しいハート数を表示します                                                                                                                                                                                                                                                                               |
| `/rdplserver exposure <player> [get]`                                                    | 3      | 各[曝露](05-creatures-and-hazards.md#曝露)について、プレイヤーの現在のレベルと最高レベルを表示します。曝露を定義するパックがない場合は拒否されます                                                                                                                                                                                                                                                                                                           |
| `/rdplserver exposure <player> reset`                                                    | 3      | プレイヤーのすべての曝露レベルとダメージタイマーをクリアします。まだ発生源の中に立っているプレイヤーは、次のスキャンでレベルを取り戻します                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver schedule list`                                                              | 3      | 各[スケジュール](05-creatures-and-hazards.md#スケジュール)を、そのID、実行する関数、次に実行されるタイミングとともに一覧表示します。タイミングは、何ティック後か、`at` のスケジュールなら毎日、または実行済みの一度きりのスケジュールなら二度と実行されないことを示します。IDはファイルの `id`、なければファイル名です                                                                                                                                       |
| `/rdplserver schedule run <id>`                                                          | 3      | 条件にかかわらず、そのスケジュールの関数をサーバーとして今すぐ実行し、タイマーはそのままにします                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver portal list <player>`                                                       | 2      | プレイヤーが各ディメンションで覚えているポータルと、プレイヤーが点火した、読み込まれている各ディメンションのポータルを表示します                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2      | そのディメンションの覚えているポータル、または引数がないか `all` の場合はすべてのディメンションの覚えているポータルを、プレイヤーに忘れさせます。次に渡ったときは、ポータルをゼロから探すか作り直します。プレイヤーはオンラインでなければなりません                                                                                                                                                                                                          |
| `/rdplserver portway global list`                                                        | 2      | すべてのプレイヤーが知っている停留点、つまり `global` が設定されたポートウェイを表示します                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2      | 共有のグローバルリストから1つの停留点を削除します。位置の代わりに `all` や `network <name>` も使えます                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver portway team <name> list`                                                   | 2      | チームが共有する経由地を表示します                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver environment [<ディメンション> <名前>]`                                      | 2      | ディメンションをその[環境](06-the-world.md#環境)のひとつに切り替えるか、`default` で元の見た目に戻します。引数なしでは、環境を持つディメンションと、それぞれが今使っている環境を一覧にします                                                                                                                                                                                                                                                                 |
| `/rdplserver reset`                                                                      | 3      | ラウンド終了時と同じ状態にマップを戻します。全員が待機状態になり、エンティティが一掃され、スコアが消去され、`resetRuns` が実行され、プレイヤーが `resetSendsTo` の位置に送られて解放され、開始人数でラウンドが始まります。詳しくは[事前生成](07-generating-the-world.md#事前生成)のリセット設定を参照してください。`/rdpl` からは引き渡されません                                                                                                            |
| `/rdplserver ownership sweep [dimension]`                                                | 3      | 保存済みのチャンクをすべて1ティックに1つずつ読み込み、削除されたサイドのブロックの解放や削除が、誰も訪れないチャンクにも届くようにする。ディメンションを指定しないと全ディメンションを順に回り、その後で各所有者のブロック数を数え直し、ブロックを1つも持たない削除済みの所有者を忘れる。ディメンションを指定すると、そのディメンションだけを回り、数え直しは行わない。再起動すると、中断したところから続ける                                                |
| `/rdplserver ownership status`                                                           | 3      | スイープがどこまで進んだか                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver ownership cancel`                                                           | 3      | スイープを止める                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver claim`                                                                      | 0      | 立っているチャンクを、`claimWho` の設定どおりに自分のチームか自分自身のためにクレームします。`methods` に `command` が必要で、レベルは `commandLevel` です                                                                                                                                                                                                                                                                                                   |
| `/rdplserver claim <radius>`                                                             | 0      | 自分を中心に、指定した数のチャンク四方の正方形にある空いているチャンクをすべてクレームします。上限は `commandRadius` までです。取られているチャンクは飛ばされ、返信に数えられます。正方形が上限を超えるとコマンド全体が拒否されます                                                                                                                                                                                                                          |
| `/rdplserver claim for <team or player>`                                                 | 2      | 立っているチャンクを、別のチームまたはプレイヤーのためにクレームします。上限、`mustTouch`、`minDistance`、`spawnRadius` は無視されます。コマンドのレベルに加えて `opLevel` も必要です                                                                                                                                                                                                                                                                        |
| `/rdplserver unclaim`                                                                    | 0      | 立っているチャンクが自分のものであれば、そのクレームを解除します。オペレーターはこの方法で他の所有者のチャンクを解除できます                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver unclaim <radius>`                                                           | 0      | 自分を中心に、指定した数のチャンク四方の正方形にある自分のチャンクを解除します                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver unclaim all`                                                                | 0      | 自分のチーム、または自分が持つチャンクをすべて解除します                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver claims`                                                                     | 0      | 自分のクレームを、ディメンションとチャンクごとに連続した範囲にまとめ、件数と上限とともに一覧表示します                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver claims <team or player>`                                                    | 2      | 別の所有者のクレームを一覧表示します。`opLevel` が必要です                                                                                                                                                                                                                                                                                                                                                                                                   |

#### 場所への移動

*サーバーコマンド*

| コマンド                            | レベル               | 説明                                                                                                                                                                                                                                                                                                             |
| ----------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | その`locateAs`の名前でパックが配置した、最も近い構造物です                                                                                                                                                                                                                                                       |
| `/rdplserver goto <structure>`      | `gotoLevel`、`3`     | まだ誰も行っていない最も近いものへ運びます。途中の土地は生成せずに探します。パックが`locateAs`で登録した場所は、訪問済みかどうかにかかわらず、配置された中で最も近いものです。`temple`は、砂漠とジャングルの神殿、ウィッチの小屋、イグルーなど、散在する構造物すべてを指します。土地を作っている間は拒否されます |
| `/rdplserver goto <structure> next` | `gotoNextLevel`、`3` | このセッションでまだ運ばれていない最も近いものへ、続けて運びます。以前に訪問済みかどうかは問いません。自分から8チャンク以内のものは飛ばされます。パックの場所では、128ブロックを超えて離れた最も近いものです                                                                                                     |
| `/rdplserver goto <structure> back` | `gotoBackLevel`、`3` | 1つ前のものへ運び、このセッションで送られた場所を逆にたどります                                                                                                                                                                                                                                                  |
| `/rdplserver goto <biome>`          | `gotoLevel`、`3`     | そのバイオームの最も近い場所へ運びます。`minecraft:river`のようにIDで指定し、地表に着地します。`next`と`back`は構造物の場合と同じように使えます。ファンクションやコマンドブロックは、レベル2で任意の`goto`を実行できます                                                                                         |

#### ゲーム

*サーバーコマンド*

| コマンド                                                   | レベル     | 説明                                                                                                                                           |
| ---------------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0          | コインを投げます。表は1、裏は0として数えます                                                                                                   |
| `/rdplserver game die <sides>`                             | 0          | 2〜1000面のサイコロを1つ振ります                                                                                                               |
| `/rdplserver game die <name>`                              | 0          | [パックのサイコロ](08-game-modes.md#サイコロとデッキ)を、その重みに従って振ります                                                              |
| `/rdplserver game dice <roll>`                             | 0          | 最大100個のサイコロを振って合計します（`2d6`、`d20`、`3d8-2`など）。それぞれの目が表示されます                                                 |
| `/rdplserver game advantage [roll]`、`disadvantage [roll]` | 0          | 2回振って、高いほう、または低いほうの合計を採用します。ロールを省略すると`1d20`です                                                            |
| `/rdplserver game pick player`                             | 0          | オンラインのプレイヤーを1人ランダムに選びます                                                                                                  |
| `/rdplserver game pick team [team]`                        | 0          | スコアボードのチームを1つランダムに選ぶか、指定したチームのオンラインのメンバーを1人選びます                                                   |
| `/rdplserver game deck draw <name>`                        | 0          | パックのデッキの残りからカードを1枚引きます                                                                                                    |
| `/rdplserver game deck left <name>`                        | 0          | デッキに残っているカードの枚数です                                                                                                             |
| `/rdplserver game deck shuffle <name>`                     | 2          | すべてのカードを戻します                                                                                                                       |
| `/rdplserver game teamroll [roll]`                         | 0          | 実行者のサイドの全員が振り、最も高い人が勝ちます。同点は引き分けです。チームがない場合は、実行者だけが振ります                                 |
| `/rdplserver game tiebreak [objective]`                    | 2          | 目標の最上位で並んだサイドの中から1つを引きます。指定した目標、なければ`tiebreak`を持つ最初の得点の目標、それもなければ最初の目標です          |
| `/rdplserver game board list`                              | 0          | ワールドにあるすべての盤面を、ゲーム、位置、状態とともに示します                                                                               |
| `/rdplserver game board start <game> <board> [x y z]`      | 2          | 実行者の立つ位置、または指定した位置に盤面を設置し、駒を並べます                                                                               |
| `/rdplserver game board end <board>`                       | 2          | 盤面とその駒を取り除きます                                                                                                                     |
| `/rdplserver game board show <board>`                      | 0          | 局面を、ランクごとの文字で、各サイドの持ち主、持ち時間、手番とともに示します                                                                   |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0          | `e2 e4`のようにマスの名前で駒を動かします。プロモーションでなる駒も指定します                                                                  |
| `/rdplserver game board resign <board>`                    | 0          | ゲームを投了します                                                                                                                             |
| `/rdplserver game board draw <board>`                      | 0          | 引き分けを申し出るか、相手の申し出を受け入れます                                                                                               |
| `/rdplserver game board takeback <board>`                  | 0          | 直前の一手を取り消すよう求めるか、相手の求めに同意します                                                                                       |
| `/rdplserver game board ai <board> <side> <level>`         | 2          | コンピューターに、1〜4のレベルで一方のサイドを指させます。0で人間に戻します                                                                    |
| `/rdplserver game <roll> store <objective>`                | ロールごと | ロールの数値を、その目標にある実行者自身のスコアに書き込みます                                                                                 |
| `/rdplserver game <roll> audience <who>`                   | ロールごと | 表の下で説明するとおり、そのロールについて、パックのデフォルトの対象を上書きします                                                             |
| `/rdplserver game last [count]`                            | 0          | 最新のロールを新しい順に示します。10件、または指定した件数で最大50件です                                                                       |
| `/rdplserver ender <player> list`                          | 3          | オンラインかどうかにかかわらず、プレイヤーの[エンダーストア](03-blocks-and-items-1.md#コンテナ)のスロットを一覧表示します                      |
| `/rdplserver ender <player> give`                          | 3          | メインハンドのアイテムスタックを、プレイヤーのエンダーストアに移します。まず同じアイテムのスタックにまとめ、空きがない場合はその旨を表示します |
| `/rdplserver ender <player> take <slot>`                   | 3          | そのスロット（1から数えます）のスタックをあなたのインベントリに移します。入りきらない分はスロットに残ります                                    |
| `/rdplserver ender <player> clear [slot]`                  | 3          | そのスロットを空にします。スロットを指定しない場合はストア全体を空にします                                                                     |
| `/rdplserver game pass`                                    | 0          | スコアファイルが手番制の場合に、実行者のサイドの手番を早めに終えます。コマンドブロックやコンソールからは、今の手番の人の手番を終えます         |

どのロールも、末尾に `store <objective>` を付けられます。これはロールの数値を、その目標にある実行者自身のスコアに書き込みます。また `audience <who>` を付けると、パックのデフォルトを上書きできます。指定できるのは、`self`、`team`（実行者の側。チームがない場合は実行者だけ）、`all`、`radius <blocks>`（その距離以内の同じワールドのプレイヤー）、そして保存だけを行う `silent` です。`/rdpl game` はこれに引き渡されます。

### gotoを使える人

*コマンド*

**`goto`を開放します。** `/rdplserver`のすべての部分にはオペレーター（レベル3）が必要です。ただし、`intro`、`team`、`round`は1.12.2と同じく、どのプレイヤーでも実行でき、`game`の各部分は[独自のレベル](#gameを使える人)を持ちます。パックが決められるのは、3つの`goto`の形式だけです。それぞれが独自の権限レベルを持ち、パックで下げられ、ほかの2つとも、コマンドのそれ以外の部分とも別になっています。プレイヤーが`reset`を使えるようにしたいパックは、レベル3で動くコマンドブロックかファンクションにそれを置きます。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` は同じグループにあり、バニラの `/locate` を実行できる人を決めます。デフォルトの `2` はバニラ本来の値なので、パックが設定するまでは何も変わりません。`0` ならどのプレイヤーでも実行でき、`3` ならオペレーターのみ、`4` ならレベル4のオペレーターに限られます。

| 設定              | 対象                                             |
| ----------------- | ------------------------------------------------ |
| `locateLevel`     | バニラの `/locate`                               |
| `gotoLevel`       | `goto <structure>`                               |
| `gotoNextLevel`   | `goto <structure> next`                          |
| `gotoBackLevel`   | `goto <structure> back`                          |
| `gotoPlaceLevels` | 名前を挙げた1か所。3つの形式すべてに適用されます |

値は、実行者に必要な権限レベルです。`3`（オペレーター）がデフォルトです。`2`はコマンドブロックも許可するので、パックは`/rdplserver`の残りを公開せずに、ボタンや感圧板でジャンプを使えます。`0`はどのプレイヤーにも開放します。3つの設定は独立しています。たとえば、村めぐりのために`next`をコマンドブロックに開放しつつ、`back`はオペレーター専用のままにできます。0未満の値は0、4を超える値は4として扱われ、設定にかかわらず、オペレーターには常に`goto`自体が候補に出ます。

`gotoPlaceLevels`は、上の例のように`name=level`の形のエントリーで、個別の場所について3つの設定を上書きします。名前は`goto`の後ろに入力するものです。`village`や`mansion`のようなバニラのもの、または`imprint`エントリーの`locateAs`で登録した名前です。大文字と小文字は区別されません。レベル`4`はオペレーターより上で、その場所を全員に対して閉じます。`goto`のほかの部分を開けたまま、1か所だけを隠す方法です。ポートウェイは`goto`の対象となる場所ではありません。ポートウェイ間の移動はポートウェイ固有のキーに従い、`gotoPlaceLevels`は適用されません。

エントリーは、その場所の3つの形式すべてに1つのレベルを設定します。リストにない場所は、上の3つの設定にフォールバックし、登録されていない名前は一致しません。タブ補完も同じ規則に従うので、`goto`の後ろでは、実際に運ばれてよい場所だけが実行者に候補として出ます。

これらは `commands` グループにあるため、パックがこれらを設定できるかどうかはコンフィグの `control.commands` で決まります。そこが `off` なら、パックが何を求めても、すべてオペレーターのままです。

### gameを使える人

*コマンド*

`game` の各部分には、それぞれ独自のレベルがあります。ロールはすべて0で、`deck shuffle`、`tiebreak`、`board start`、`board end`、`board ai` は2です。`gameLevels` でこれらのどれでも変更でき、`part=level` の形で書きます。part は `game` の後ろに続くものです。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| 設定         | 対象                                                                                                                                                                                                                       |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | `game` の1つの部分。`coin`、`die`、`dice`、`advantage`、`disadvantage`、`pick`、`deck draw`、`deck shuffle`、`deck left`、`teamroll`、`tiebreak`、`last`、`pass`、または `board` とそのアクション（`board move` など）です |

段階は `goto` が使うものと同じで、`4` にするとその部分は全員に対して閉じます。タブ補完には、実行者が実行できる部分だけが候補に出ます。`gameLevels` は、`goto` の設定と同じ `commands` グループにあります。

### パックのコマンド

*コマンド*

`<namespace>/commands/*.json`

ファイル名は自由に決められ、複数のファイルは重ねられます。ファイル1つにつきスラッシュコマンドが1つ追加されます。これは `permission` で許可された人なら誰でも、型付きの引数を付けて入力でき、使われると関数を実行します。関数は、コマンドを入力したプレイヤーとして、その中のコマンドには権限レベル2で、チャットへの出力なしで実行されます。コマンドがコンソールやコマンドブロックから来た場合は、サーバーとして実行されます。コマンドは、サーバーがコマンドを登録するときに追加されます。

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

および関数 `mypack/functions/giveruby.mcfunction`:

```
$give $(who) mypack:ruby $(count)
$say Gave $(count) ruby to $(who): $(note)
```

| キー              | 必須                                         | 値                       | デフォルト | 動作                                                                                                                                                                        |
| ----------------- | -------------------------------------------- | ------------------------ | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | いいえ                                       | テキスト                 | ファイル名 | スラッシュの後に入力する語です。小文字、数字、アンダースコアを使います。それ以外はログに記録され、ファイルは無視されます。ほかのコマンドがすでに使っている名前も同様です    |
| `runs`            | `runs`、`script`、`scriptFile` のいずれか1つ | 関数ID                   | なし       | 実行する関数です。3つのどれもないファイルは無視され、ログにその旨が出ます。どのパックも提供していない関数は、コマンドが使われるたびにログに記録されます                     |
| `permission`      | いいえ                                       | 整数 `0` から `4`        | `2`        | 必要な権限レベルです。`0` はすべてのプレイヤーが使えます。`2` はコマンドブロックも許可し、`3` はオペレーターです。`0` から `4` 以外の数字はログに記録され、`2` が使われます |
| `args`            | いいえ                                       | オブジェクトのリスト     | なし       | 引数です。入力する順番に並びます。下を参照してください                                                                                                                      |
| `requires`        | いいえ                                       | モッドIDのリスト         | なし       | すべてが読み込まれていなければ、そのファイルは飛ばされます。`config:` と `file:` のエントリは、ほかの場所と同じように働きます                                               |
| `script`          | `runs`、`script`、`scriptFile` のいずれか1つ | テキスト                 | なし       | 関数の代わりに実行するインラインのJavaScriptです                                                                                                                            |
| `scriptFile`      | `runs`、`script`、`scriptFile` のいずれか1つ | パス                     | なし       | 同じ名前空間の `scripts/` 以下のパスで、`.js` で終わります                                                                                                                  |
| `side`            | いいえ                                       | `server` または `client` | `server`   | `client` にすると、プレイヤー自身のゲームで動くコマンドになります。下を参照                                                                                                 |
| `show`、`hide`    | いいえ                                       | HUDファイルIDのリスト    | なし       | `side` が `client` の場合のみ：表示または非表示にするHUD要素です                                                                                                            |
| `sound`           | いいえ                                       | サウンドイベントID       | なし       | `side` が `client` の場合のみ：再生するサウンドです                                                                                                                         |
| `volume`、`pitch` | いいえ                                       | 数値                     | `1.0`      | `side` が `client` の場合のみ：サウンドの再生方法です                                                                                                                       |

コマンドのファイルには、`runs`、`script`、`scriptFile` のうちちょうど1つが必要です。ただし、`show`、`hide`、`sound` を持つクライアントのコマンドは、どれも必要ありません。3つのどれもないファイルも、2つ以上あるファイルも無視され、ログにその旨が出ます。スクリプトのコマンドでは、各引数が同じ名前の変数として渡されます。`int` は整数、`number` は小数を含む数、それ以外はテキストです。引数を省いたとき、または数字でないときは何も渡されません。引数に `rdpl` や `sender` という名前は使えません。スクリプトはこの2つも受け取るためです。`sender.reply(text)` はコマンドを使った人に返答し、`sender.getName()` はその名前、`sender.isPlayer()` はプレイヤーかどうか、`sender.player()` はそのプレイヤーを返します。いなければ何も返りません。スクリプトが失敗したり、コンパイルできなかったり、制限時間を超えたりすると、コマンドは `The command /<name> failed; the server log names the script` と返答します。スクリプトがオフになることはありません。

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

各引数:

| キー       | 必須   | 値                                          | デフォルト | 動作                                                                                                                                                                                                                                                                                                |
| ---------- | ------ | ------------------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | はい   | テキスト                                    |            | 関数が `$(name)` の形で使う名前です。小文字、数字、アンダースコアを使います。使えない名前の引数、または同じ名前の2つ目の引数は、ログに記録されて外されます                                                                                                                                          |
| `type`     | いいえ | `player`、`int`、`number`、`string`、`text` | `string`   | `player` はオンラインのプレイヤーの名前で、タブ補完されます。`int` は整数、`number` は任意の数です。`string` は1語です。`text` は行の残りすべて（スペースを含む）で、最後の引数にしか使えません。そうでなければログに記録され、`string` になります。不明な型はログに記録され、`string` が使われます |
| `optional` | いいえ | true または false                           | `false`    | `true` のとき、プレイヤーは省略できます。省略可能な引数の後ろに書かれた必須の引数は、ログに記録され、同じく省略可能になります                                                                                                                                                                       |
| `default`  | いいえ | テキスト                                    | 空         | 省略可能な引数が省かれたとき、関数が受け取る値です。省かれた `player` 引数は、コマンドを入力したプレイヤーになります。コンソールからの場合は使い方の誤りメッセージになり、`default` は無視されます                                                                                                  |

引数が足りないとき、または最後の引数が `text` でないのに多すぎるときは、`/giveruby [who] [count] [note]` のような使い方の行が表示されます。必須の引数は山括弧で、任意の引数は角括弧で示されます。`@` で始まる、または `{ } " \` のいずれかや改行を含む `string` または `text` の値は、使い方の行とともに拒否されます。そのため、プレイヤーはセレクターや余分なコマンドの文字列を関数に滑り込ませられません。`number` は、普通の数字で書いた形で渡されます。引数は本物のコマンドの引数なので、プレイヤーは入力中にそれを確認でき、合わない値は関数が実行される前に拒否されます。関数はそれらをマクロとして受け取ります。マクロを使う行は先頭に `$` を付けて書きます（例：`$say Welcome $(who)`）。`$(who)` は値に置き換えられます。`$` のない行はそのまま実行され、`$(name)` は書いたとおり残ります。値が入ったあとで解析できなくなった関数は、ログに記録され、何も実行されません。

クライアントコマンドはプレイヤー自身のゲームで動くため、誰でも使え、`permission` では制限されません。`runs` は使えません。サーバーコマンドと同じ名前のものは、再読み込み後にサーバーがコマンドを送り直すまで、タブ補完から外れます。

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

スクリプトがある場合は、まずスクリプトが、クライアントのスクリプトオブジェクト `rdpl` で `player` と引数を使って実行されるので、`rdpl.chat(text)`、`rdpl.stage(tag)`、`rdpl.season()`、`rdpl.weight()` を使えます。`"cancel"` を返すと、そのファイルの `show`、`hide`、`sound` は実行されません。`show`、`hide`、`sound`、`volume`、`pitch` のいずれかを使うサーバーのコマンドは、記録されて無視されます。`vanillaClients` のもとではクライアントのコマンドはありません。

### コマンドのガード

*コマンド*

`<namespace>/command_guards/*.json`

ファイル名は自由に決めてよく、フォルダーだけが読み込まれ、複数のファイルが重ねて読まれます。ガードは、条件が成り立っている間、プレイヤーがゲームや別のModからでもコマンドを使うのを止めます。起動時に読み込まれ、`/rdplserver reload` でも読み直されます。

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| キー      | 必須   | 値                     | デフォルト                       | 動作                                                                                                                                                                                                              |
| --------- | ------ | ---------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | はい   | コマンド名             |                                  | 止めるコマンドで、スラッシュなしで書きます。例: `home` や `tp`。コマンドの別名も対象になります。名前のないファイルは無視されます。`rdpl` と `rdplserver` はガードできず、そのファイルはログ行とともに無視されます |
| `when`    | いいえ | オブジェクト           | 常に                             | ガードは、これらの条件が成り立っている間だけコマンドを止めます。カードの [実行条件](08-game-modes.md#実行条件) と同じキーです                                                                                     |
| `unless`  | いいえ | オブジェクト           | なし                             | ガードは、これらの条件が成り立っている間はコマンドを通し、それ以外のときは止めます。`when` と同じキーです                                                                                                         |
| `message` | いいえ | 言語キーまたはテキスト | バニラの不明なコマンドのテキスト | 止められたプレイヤーに赤で表示されます。空白を含まず、ドットを含むテキストは言語キーとして読まれ、ほかのものはそのまま表示されます                                                                                |

コマンドは、`when` が成り立つ（または指定がない）かつ `unless` が成り立たない（または指定がない）ときに止められます。どちらのキーもないファイルは、全員に対してそのコマンドを止め、ログで警告されます。空の `when` や `unless` はログに記録されて無視されます。ガードはプレイヤーにだけ適用されます。コンソールとコマンドブロックは決して止められず、ログには止めるたびにファイル、コマンド、プレイヤーが記録されます。コマンドを止める最初のガードだけがメッセージを表示します。`unless` には、コマンドを使うためにプレイヤーが満たさなければならない条件を、`when` には、コマンドが閉じられる条件を書きます。

## 知っておくと便利なこと

*リファレンス*

- KubeJSとCraftTweakerはRDPLのあとに実行されるので、それらの変更が引き続き優先されます。
- レシピ、ルートテーブル、進捗、ファンクションはここではゲーム自身のデータファイルなので、`/reload`は編集を、`/rdpl reload`は新しいファイルを反映します。レシピの入れ替えとクラフトルールは、レシピと一緒に読み込まれるため、`/reload`で変更が反映されます。
- 2つのパックが同じ名前で何かを定義している場合は、後のパックが優先され、ログには `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins` と記録されます。
- `mod_event` または `hook` のスクリプト項目がキャンセルすると、それ以降の項目は止まります。ほかのすべてのスクリプトのイベントと同じです。`scripts` 設定カテゴリの `stopOnCancel`: `false` にするとすべて実行し、いずれかがキャンセルした場合にキャンセルします。
- すでに生成された構造物は、ワールドを離れるまで読み込まれたままです。
- ファイル名の大文字と小文字は区別されます。ファイルの大文字小文字が、ゲームが要求したものと一致しなくても、RDPLは読み込みますが、Linuxではまったく見つからなくなるため、警告を出します。
- `rdploader` に `pack.png` を置くと、パックのアイコンになります。置かない場合は RDPL のアイコンが表示されます。
- フォルダーは、`config/resourcedatapackloader-common.toml`の`rootDirectory`オプションで移動や名前の変更ができます。絶対パスも使え、再起動が必要です。
- 完成したバニラのモデルを指定したモデルは、バニラのテクスチャも継承します。`cube_all`や`cross`のような親モデルは、それを指定したモデルからテクスチャを取るので、問題ありません。
- `tweaks`カテゴリの`privacy`が`true`の間（デフォルトで`true`）、ゲームのテレメトリーはオフです。テレメトリーのイベントは送信もログ記録もされません。`privacy`が`false`の間は、ゲームは通常どおりテレメトリーを送信します。
- 安全なチャットを強制しないサーバーに参加しても警告のトーストは出ません。安全なチャットの警告のトーストは`hiddenToasts`によってデフォルトで非表示になっています。そのIDである`unsecure_server_warning`はサーバーのリストが届く前に表示されるので、そのトーストはプレイヤー自身の`hiddenToasts`の設定で決まります。
- パックのオプションを変更すると、その変更はワールドに記憶されます。変更によってワールドが持つコンテンツが未登録になる場合は、再び開く前にワールドがゲームの`backups`フォルダーにバックアップされ、バックアップに失敗すると閉じたままになります。

## うまく動かないとき

*リファレンス*

**まず `logs/rdpl.log` を確認してください。** RDPL の動作はすべて、メインのログではなくここに記録されます。進捗、ルートテーブル、レシピ、ファンクション、構造物など、あらゆるコンテンツが、読み込み元のパックとともに記録され、不正な内容があれば理由とともに記録されます。

**エラーはオペレーターに通知されます。** パックが読み込みまたは実行中にエラーを起こした場合（ファイルが解析できない、スクリプトが失敗する、レシピやルートテーブルが不正である、など）、権限レベル2以上のオンラインのオペレーター全員に、チャットで1行届きます：「<pack> でエラーが発生しました。詳しくは rdpl.log を確認してください」。オフラインのオペレーターは次回ログイン時に受け取ります。各パックは再読み込みごとに1回だけ通知され、同じ行が、サーバー起動直後に `logs/latest.log` にも書き込まれます。この行でどのパックを見ればよいかがわかり、`rdpl.log` に何が問題かが書かれています。

**テクスチャなどのアセットは別です。** 要求される頻度が高すぎて個別に記録できないため、代わりに `/rdpl unused` で、パックの中でどこからも要求されていないファイルを一覧できます。ゲームの読み込みが終わってから実行してください。正しいパスのファイルは必ず要求されるので、一覧に出たものはたいてい誤字ですが、遊んでいる言語以外の言語ファイルのように、必要になるまで読み込まれないファイルもあることに注意してください。

**内側に`assets`または`data`ディレクトリがないzipはスキップされます。** `rdploader`の中のフォルダーも同様で、ログにその旨が記録されます。最上位が1つのフォルダーでそれらを包んでいるzipも、同じようにスキップされます。

**`/rdpl which minecraft:textures/block/stone.png`**は、どのパックがそのファイルを提供していて、何を隠しているかを正確に教えてくれます。

**1.12.2向けに書かれたパックは、フォワードポートを通して読み込まれます。** [1.12.2向けのパック](02-how-packs-work.md#1122向けのパック)を参照してください。ログには、移動した、除外した、引き継げなかったすべてのファイルが記録されます。

## おまけ：バニラの調整

*リファレンス*

バニラの動作を少し変更するもので、それぞれ `tweaks` コンフィグカテゴリで切り替えます。

| オプション             | デフォルト | 説明                                                                                                                                                                                |
| ---------------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`     | `true`：木を失った葉が、ランダムティックを待たずに1秒以内に枯れます。`false`：葉はランダムティックを待ちます                                                                        |
| `lenientPaths`         | `true`     | `true`：ブロックの下に道を作ることができ、その上にブロックを置いても道が残ります。`false`：その上にブロックを置くと、道は残りません                                                 |
| `unbreakableSpawners`  | `false`    | `true`：モンスタースポナーを採掘することも爆破することもできなくなります。クリエイティブモードでは、引き続き取り除けます。再起動が必要です。`false`：スポナーは採掘も爆破もできます |
| `experimentalWarning`  | `false`    | `true`：ワールドを作るとき、または開くときに、ゲームの実験的設定の警告を表示します。`false`：「続行」をクリックしたものとして扱われます                                             |
| `privacy`              | `true`     | `true`：ゲームのテレメトリーをオフにします。[知っておくと便利なこと](#知っておくと便利なこと)を参照してください。`false`：テレメトリーはゲームの設定のままです                      |
| `hideRecipeBookButton` | `false`    | `true`：インベントリと作業台の画面からレシピブックのボタンを取り除き、パネルを閉じたままにします。`false`：ボタンとパネルはゲームのとおり残ります                                   |
| `darkSplash`           | `true`     | `true`：パックローダーのロゴを付けた暗い読み込み画面です。ゲームの「モノクロのロゴ」オプションが、次の起動のために`true`になります。`false`：読み込み画面はゲーム自身のものです     |

`tweaks`ではなく`content`カテゴリにある、さらに4つです。

| オプション                   | デフォルト | 説明                                                                                                                                                   |
| ---------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cactusMaxHeight`            | `3`        | バニラのサボテンが育つ高さです                                                                                                                         |
| `caneMaxHeight`              | `3`        | バニラのサトウキビが育つ高さです                                                                                                                       |
| `fluidRules`                 | `true`     | `true`：`fluid_rules/*.json` を読み込み、バニラの水と溶岩に反応を付けます。`false`：それらのファイルは読み込まれず、バニラの水と溶岩に反応は付きません |
| `fluidReactionsPerChunk`     | `16`       | チャンクが1ティックに使える反応ポイントです。ブロックの変更は1、関数は4、爆発は16を消費します                                                          |
| `fluidReactionsPerDimension` | `256`      | ディメンションが1ティックに使える反応ポイントです。すべてのチャンクを合わせた数です                                                                    |
| `fluidWatched`               | `4096`     | ディメンションごとに監視しておく流体の接触の最大数です。予算で見送られた反応や、インターバルごとに再確認する反応のためのものです                       |
| `shovelPaths`                | `true`     | `true`：シャベルで、`behavesAs` が path のブロックを草の道に変えられ、スニークすると元に戻ります。`false`：シャベルでは道を作りません                  |
| `hoeTilling`                 | `true`     | `true`：クワで、`behavesAs`が till と印を付けられたブロックを耕せます。`false`：クワでは耕せません                                                     |

**これはどれもパックには及びません。** これらのオプションが変えるのは、Minecraft自身のサボテン、サトウキビ、葉、道だけです。パックが`"type": "cane"`で定義したブロックは、自身の`growth`セクションを持ち、ほかに何がインストールされていても、指定した高さまで育ちます。

### 破壊できないスポナー

*おまけ：バニラの調整*

`unbreakableSpawners`は、モンスタースポナーのブロックに岩盤と同じ値を与えます。壊せない硬さと、何も耐えられない爆発耐性です。どれだけ良いツルハシでもプレイヤーは採掘できず、クリーパーもTNTも、`explodes`するパックのエンティティも、スポナーを取り除けません。クリエイティブモードでは、岩盤を取り除けるのと同じように引き続き取り除けるので、パックの作者が自分の建築から締め出されることはありません。ブロックの値は登録時に設定されるため、再起動が必要です。

**スポナーではなく、ブロックです。** スポナーごとのスイッチはありません。このオプションは`minecraft:spawner`自体を変えるので、ワールドのすべてのスポナーに一度に及びます。スポナーを置くバニラの構造物、Modが置くもの、自分のパックが置くものすべてです。`imprint`エントリーで置かれる自分の`.nbt`テンプレートの中のスポナーは、自身のブロックエンティティを持つ普通のスポナーブロックなので、`unbreakableSpawners` を `true` にした時点で対象になります。

## 引き継がれなかったキー

*リファレンス*

1.12.2のパックが書けるのに、このバージョンが読み取らないものと、その理由です。そうしたキーを書いたパックも読み込まれますが、キーは何もしません。*まだ引き継いでいない*と書かれた行は、その部分が移植された後に1.12.2へ追加されたもので、これから引き継がれます。それ以外の行は、このエンジンでは引き継げないか、引き継ぐ必要がありません。*26.3から*と記された行は、26.3のパックが書けても古い形式が保持できないもの、*26.3へ*と記された行は、古いパックが書けても26.3が保持できないもの、*26.4.1から*と記された行は、26.4.1のパックが書けても26.3以前が保持できないもの、*26.4.1へ*と記された行は、古いパックが書けても26.4.1が保持できないもので、ログに捨てられるたびに1つずつ出ます。この表は、各ラインが動くのに合わせて最新に保たれます。

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| キー                                                                                                                                                                | 対象                                                                                                    | 理由                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `meta`                                                                                                                                                              | ブロック、アイテム、ワールド生成、ブロックのドロップ                                                    | フラット化以降、IDにメタデータはありません。移植では、すべての`name:meta`をゲームのデータフィクサーに通し、キーを削除します                                                                                                                                                                                                                                        |
| `oreDict`                                                                                                                                                           | ブロック、アイテム、かまど、燃料、エンティティの収納フィルター                                          | 鉱石辞書はなくなりました。移植では、これを慣習のタグの`tags`に変換し、燃料や収納フィルターのエントリーのものは`tag`に変換します                                                                                                                                                                                                                                    |
| `galacticraft`                                                                                                                                                      | エンティティのバリアント                                                                                | このバージョンにはGalacticraftがないので、バリアントにはロケットの段階、燃料タンク、貨物、ペイロードを設定する対象がありません                                                                                                                                                                                                                                     |
| `oreDictionary`                                                                                                                                                     | 設定                                                                                                    | 鉱石辞書はなくなったので、オフにする鉱石辞書ファイルは残っていません。その役目はタグが担い、移植ではパックの`oreDict`からタグを書き出します                                                                                                                                                                                                                        |
| `modelMeta`                                                                                                                                                         | ブロック                                                                                                | モデルはバリアントごとに生成されるので、対応づけるメタデータがありません                                                                                                                                                                                                                                                                                           |
| `disableOverrides`、`tolerateMissingInAdvancements`                                                                                                                 | 設定                                                                                                    | データパックは、同じ名前でレシピや進捗を同梱することで、バニラのものを置き換えます                                                                                                                                                                                                                                                                                 |
| `#CONSTANT`のアイテム名                                                                                                                                             | レシピ                                                                                                  | レシピの定数は1.12.2のModの`_constants.json`にありました。どのパックにもなく、このバージョンのModにもありません。定数が表していたアイテムまたはタグを指定してください                                                                                                                                                                                              |
| `pickaxe`、`axe`、`shovel`、`hoe`、`sword`以外の`harvestTool`                                                                                                       | プロパティのオーバーライド                                                                              | ここではツールはブロックタグで採掘し、タグがあるのはこの5つだけです。1.12.2のModが作ったツールの種類には書くタグがないので、そのブロックのツールには手を加えず、ログにその旨が記録されます                                                                                                                                                                         |
| `careers`                                                                                                                                                           | 村人                                                                                                    | 1.14以降、職歴はなくなったので、それぞれの職歴が独立した村人のファイルになります                                                                                                                                                                                                                                                                                   |
| `career`                                                                                                                                                            | 取引、エンティティ                                                                                      | 職歴はありません。職業そのものを指定してください。バニラの1.12.2の職業を職歴とともに指定した取引は、その職歴が変わった先の職業になります                                                                                                                                                                                                                           |
| `gameLoopFunction`                                                                                                                                                  | ゲームルール                                                                                            | このゲームルールはなくなりました。`#minecraft:tick`のファンクションタグが毎ティックファンクションを実行し、移植ではそれを書き出します                                                                                                                                                                                                                              |
| `id`                                                                                                                                                                | バイオーム、ディメンション                                                                              | バイオームとディメンションは番号ではなく、リソースロケーションで識別されます                                                                                                                                                                                                                                                                                       |
| `suffix`、`keepLoaded`                                                                                                                                              | ディメンション                                                                                          | セーブフォルダーはディメンションの名前に従います。スポーンチャンクを持つのはオーバーワールドだけなので、読み込んだままにしたいディメンションには`forceload`を使います                                                                                                                                                                                              |
| `baseHeight`、`heightVariation`                                                                                                                                     | バイオーム                                                                                              | 地形の高さはバイオームではなく、ノイズ設定に属します                                                                                                                                                                                                                                                                                                               |
| `placement.villageSpawn`                                                                                                                                            | バイオーム                                                                                              | 村人は村の構造物自体に付いてきます                                                                                                                                                                                                                                                                                                                                 |
| `rubicWorld`、`rubicWorldDimensions`、`rubicWorldDimensionsAreBlacklist`、`verticalCubeLoadDistance`、`cubeGCInterval`、`cubeGenMillisPerRound`、`cubesSentPerTick` | ルービックワールド                                                                                      | ルービックワールドは、256ブロックを超えるワールドを作る1.12.2での方法でした。ここではディメンションの`minHeight`と`maxHeight`が大きさを決め、チャンクシステムがそれをストリーミングします                                                                                                                                                                          |
| `rubicHeightLimit`                                                                                                                                                  | ルービックワールド                                                                                      | ルービックワールドの高さの上限は、それとともになくなりました。代わりにディメンションの`minHeight`と`maxHeight`が大きさを決め、上げるべき別の上限はありません                                                                                                                                                                                                       |
| `regionCacheLimit`                                                                                                                                                  | ルービックワールド                                                                                      | ルービックワールド自身の、開いているリージョンファイルのキャッシュは、ルービックワールドとともになくなりました。ここのチャンクシステムは自分のファイルを自分で管理します                                                                                                                                                                                           |
| `deepRavines`、`oreVeins`                                                                                                                                           | 深層ワールド                                                                                            | エンジン自身の地形がすでにy 0より下でも動作し、独自の渓谷と大きな鉱脈を持っています                                                                                                                                                                                                                                                                                |
| カスタマイズされた`generatorOptions`の、39を超える番号の`fixedBiome`                                                                                                | 設定                                                                                                    | このバージョンが対応づけられないバイオームを指しています                                                                                                                                                                                                                                                                                                           |
| `terrainWorldTypes`、`terrainWorldTypesAreBlacklist`                                                                                                                | 設定                                                                                                    | ワールドタイプはここではワールドプリセットで、ワールドテンプレートが自分のものを指定します                                                                                                                                                                                                                                                                         |
| `lake`と`dungeon`（スーパーフラットのテキスト内）                                                                                                                   | 設定、ディメンション                                                                                    | ゲームには1.18以降、水の湖がなく、それを戻すのはオーバーワールドの waterLakeChance だけです。フラットワールドのダンジョンは`decoration`とともに現れ、単独では現れません                                                                                                                                                                                            |
| `flat`または`void`のディメンションの`biomes`の元としての`inherit`                                                                                                   | ディメンション                                                                                          | フラットジェネレーターは単一のバイオームを持つので、そのようなディメンションは、スーパーフラットのテキストが指すバイオーム、または平原を使います                                                                                                                                                                                                                   |
| `flatBedrockDimensions`または`voidWorldDimensions`にある、ほかのModがコードで定義したディメンション                                                                 | 設定                                                                                                    | 岩盤とボイドは、生成されたワールドプリセット、パック独自のディメンションファイル、そして`data/<namespace>/dimension`のディメンションファイルでほかのModが定義したディメンションについては、そのファイルの生成されたオーバーライドに書き込まれます。ほかのModがコードで作ったディメンションには届かず、RDPLはそれを挙げた警告をログに記録して、地形に手を加えません |
| Modのワールドタイプ、または`worldType`としての`debug_all_block_states`                                                                                              | 設定                                                                                                    | ワールドタイプはいまやワールドプリセットで、形を整えたワールドは、ゲーム自身の default、大規模バイオーム、amplified、flat のノイズの上に作られます。デバッグワールドには形を整える地形がありません                                                                                                                                                                 |
| `pregenKeepLoaded`、`pregenPauseAbove`、`pregenMillisPerRound`、`pregenRelightSays`、`hurryWritesAbove`                                                             | 事前生成                                                                                                | これらは1.12.2のチャンクの書き込みと再照明の処理を調整するものでした。ここのチャンクシステムは、土地を作りながら明るさを計算し、自分のスケジュールで書き込みます                                                                                                                                                                                                   |
| `readCofhWorldFiles`                                                                                                                                                | 設定                                                                                                    | CoFH Worldとその独自のファイル形式は、このエンジンには存在しません。1.12.2がすでに勧めていたように、それらのファイルをパックに変換する方法が、引き続き移行の道です                                                                                                                                                                                                 |
| `villagePathLamp*`の`name:meta`                                                                                                                                     | 村                                                                                                      | IDにメタデータはないので、街灯のブロックは括弧でステートを付けて書き、波括弧のブロックデータは引き続き読み込まれます                                                                                                                                                                                                                                               |
| `shears`またはModのツールの種類を指定した`harvestTool`                                                                                                              | ブロック                                                                                                | ここではツールはクラスの名前ではなくブロックタグを読むので、それに応答するものは何もありません。Modのツール自身のブロックタグを、バリアントの`tags`の下に指定してください                                                                                                                                                                                          |
| `creativeTab`にあるほかのModのタブのラベル                                                                                                                          | ブロック、アイテム、流体                                                                                | タブは今やIDで識別されるので、ラベルだけではパック自身のタブとして読まれます。`modid:main`のように、ModのタブをIDで指定してください                                                                                                                                                                                                                                |
| `modernChestPlacement`                                                                                                                                              | バニラの調整                                                                                            | ゲームは1.13以降、チェストをこの方法で組み合わせます。チェストは、両方が同じ向きの場合にだけ隣の単独のチェストとつながり、スニークすると単独のままになります                                                                                                                                                                                                       |
| `loadingScreenPercent`                                                                                                                                              | 設定                                                                                                    | ゲーム自身のワールドの読み込み画面が、スポーン地点周辺がどこまで準備できたかをすでに表示します                                                                                                                                                                                                                                                                     |
| `disableOptimizations`                                                                                                                                              | 設定                                                                                                    | 1.12.2の事前生成と生成の最適化を止めるものでした。それらはそのエンジン向けに書かれたもので、ここには対応するものがありません                                                                                                                                                                                                                                       |
| `fixTinkersModelErrors`                                                                                                                                             | 設定                                                                                                    | 1.12.2版のTinkers' ConstructとConstruct's Armoryが、すべてのツール、パーツ、防具ごとにログに出したモデルのエラーを黙らせるものでした。この修正はそれらのリリースに踏み込んでいたので、ここで作用する対象はありません                                                                                                                                               |
| `achievement.`の条件                                                                                                                                                | 得点計算、ファンクション                                                                                | 実績は進捗になり、数える得点を持ちません。`stat.`の条件は、それが変わった先の統計として読まれます                                                                                                                                                                                                                                                                  |
| `toggledownfall`、`stats`                                                                                                                                           | ファンクション                                                                                          | これらのコマンドはなくなりました。`weather`が設定する天候を指定し、`execute store`がコマンドの結果を保持します                                                                                                                                                                                                                                                     |
| `gamerule gameLoopFunction`、およびパックが独自に作ったゲームルール                                                                                                 | ファンクション                                                                                          | どのゲームルールが存在するかはゲームが決めます。移植では、ゲームルールファイルの`gameLoopFunction`を`#minecraft:tick`タグに変換しますが、それを設定するコマンド行は、削除できるようそのまま残されます                                                                                                                                                              |
| データ値`-1`または`*`の名前で、複数のブロックまたはアイテムになったもの                                                                                             | ファンクション: `clear`、`testforblock`、`execute ... detect`、`fill ... replace`、`clone ... filtered` | 今は1つのテストが1つのブロックまたはアイテムを指定します。意図したものを指定するか、`#minecraft:wool`のようなタグを使ってください                                                                                                                                                                                                                                  |
| `name=value`の組で書かれたブロックステートで、そのブロックの1.12.2の完全なステートではないもの、およびほかのModのブロックやアイテムのデータ値                       | ファンクション                                                                                          | データフィクサーが知っているのは1.12.2の完全なステートだけで、ほかのModのメタデータには、フラット化後の名前がありません                                                                                                                                                                                                                                            |
| `footstep`と`take`のパーティクル、`locate Temple`、複数の対象を指定した`spreadplayers`                                                                              | ファンクション                                                                                          | パーティクルはなくなり、神殿は今は4つの構造物であり、`spreadplayers`は対象の引数を1つだけ受け取ります                                                                                                                                                                                                                                                              |
| `debug_functions`                                                                                                                                                   | ノイズ設定、*26.3から*                                                                                  | 26.2以前にはデバッグ用の密度関数がないので、リストは捨てられます                                                                                                                                                                                                                                                                                                   |
| `aquifers` の `exclusion` と `surface_level`                                                                                                                        | ノイズ設定、*26.3から*                                                                                  | 26.2以前はどちらも組み込まれているので、パック自身のものは捨てられます                                                                                                                                                                                                                                                                                             |
| `noise_router` の気候軸以外を指す `spawn_target` エントリ                                                                                                           | ノイズ設定、*26.3から*                                                                                  | 古いスポーン対象は5つの気候軸だけを扱うので、そのエントリは捨てられます                                                                                                                                                                                                                                                                                            |
| `material_rule` を通して置かれる鉱脈                                                                                                                                | ノイズ設定、*26.3から*                                                                                  | 26.2は素材ルールを通して鉱脈を置けないので、捨てられます                                                                                                                                                                                                                                                                                                           |
| 洞窟カーバー独自の `count`、`thickness`、`weird_thickness_bias`、`start_vertical_radius_multiplier`                                                                 | カーバー、*26.3から*                                                                                    | 26.2はそれらを設定できないので、バニラのオーバーワールドまたはネザーの洞窟の形が使われます                                                                                                                                                                                                                                                                         |
| 修飾子としての `creature_world_gen_spawn_probability`、およびディメンションの値に加える属性                                                                         | バイオーム、*26.3から*                                                                                  | 26.2は単純な値を取ります。デフォルトのスポーン確率は残り、バイオーム自身の値がディメンションの値に置き換わります                                                                                                                                                                                                                                                   |
| 異なるxとzのオフセット、および `false` に設定された `normalize`                                                                                                     | 配置されたフィーチャー、ノイズ、*26.3から*                                                              | 26.2は両軸を同じ量で広げるので、どちらもxのオフセットを使い、ノイズは常に正規化されます                                                                                                                                                                                                                                                                            |
| 26.2にないフィーチャーの種類、または26.2にないブロックで作られた26.3のフィーチャー                                                                                  | フィーチャー、バイオーム、*26.3から*                                                                    | そうしたフィーチャーは何も置かず、バイオームは26.2に対応するものがない26.3の配置されたフィーチャーを外します                                                                                                                                                                                                                                                       |
| `straw_bed_rule`、およびベッドルールの `destroy_on_leave`                                                                                                           | 環境属性、*26.3から*                                                                                    | 26.2にはどちらのルールもないので、両方とも捨てられます                                                                                                                                                                                                                                                                                                             |
| 壺の飾りの中の、個数またはコンポーネントを持つアイテム                                                                                                              | データファイル、ファンクション、*26.3から*                                                              | 26.2は単純なアイテムを読み取るので、個数とコンポーネントは捨てられます                                                                                                                                                                                                                                                                                             |
| `compute`、`posteffect`、`item fill`、`item override`、`execute if slots`、および `swing` のアニメーション                                                          | ファンクション、*26.3から*                                                                              | 26.2にはこれらのコマンドがないので、その行は捨てられます。`swing` の行は残り、単純に振られます                                                                                                                                                                                                                                                                     |
| `up` 以外の `shade_direction_override`、および `trim_overrides`                                                                                                     | モデル、装備アセット、*26.3から*                                                                        | 26.2はそのような要素を通常どおり陰影付けし、装備ごとの装飾パレットは装飾素材の `override_armor_assets` から読み取ります                                                                                                                                                                                                                                            |
| 醸造されたアイテムのコンポーネント、および醸造元のアイテムのタグまたはリスト                                                                                        | 醸造レシピ、*26.3から*                                                                                  | 26.2の醸造レシピはどちらも指定できません。コンポーネントは捨てられ、タグまたはリストから醸造するレシピは丸ごと捨てられます                                                                                                                                                                                                                                         |
| 26.2に形がない数値プロバイダー、および0以外のフォールバック                                                                                                         | ルートテーブル、述語、アイテム修飾子、*26.3から*                                                        | プロバイダーは0になり、存在しないスコアや保存された数値は0にフォールバックします                                                                                                                                                                                                                                                                                   |
| `blocks` と `state` 以外のブロック条件テスト、26.2が1つだけ読む場所に置かれたIDの集合、述語またはアイテム修飾子のタグ、名前付き構造物への探検家の地図               | ルートテーブル、述語、アイテム修飾子、*26.3から*                                                        | テストは捨てられ、最初のIDだけが残り、タグはそれが指す1つのIDとして読まれ、地図は宝の構造物へ導きます                                                                                                                                                                                                                                                              |
| `saddle`、エンティティの装備述語にあるもの                                                                                                                          | 述語、進捗、*26.4.1から*                                                                                | 26.3にはサドルのスロットのテストがないため、そのキーは捨てられ、ログにファイル名が出ます                                                                                                                                                                                                                                                                           |
| `minecraft:tooltip_display` の `split_lines` を false にしたもの                                                                                                    | アイテムのコンポーネント、*26.4.1から*                                                                  | 26.3は常に行を分けるので、そのキーは捨てられ、ログに名前が出ます                                                                                                                                                                                                                                                                                                   |
| `minecraft:matching_fluids` ブロック述語の `state`（流体のステートを指す場合）                                                                                      | 配置されたフィーチャー、述語、*26.4.1から*                                                              | 26.3は流体だけで一致させるので、ステートは捨てられ、ログに名前が出ます                                                                                                                                                                                                                                                                                             |
| `from_coordinate` または `to_coordinate` がただの数値ではなくアンカーオブジェクトである `minecraft:gradient`                                                        | 密度関数、*26.4.1から*                                                                                  | 26.3は数値しか読まないため、アンカーはオーバーワールドの範囲（最下部 -64、高さ 384、海面 63）に合わせて解決され、ログにファイル名とアンカーが出ます                                                                                                                                                                                                                |
| `minecraft:straight_trunk_placer` の `trunk_width`（1以外）                                                                                                         | フィーチャー、*26.4.1から*                                                                              | 26.3の幹は常に幅1ブロックなので、そのキーは捨てられ、ログに名前が出ます                                                                                                                                                                                                                                                                                            |
| 単一、フィーチャー、リストのプール要素にある `corner_constraint`                                                                                                    | ジグソープール、*26.4.1から*                                                                            | 26.3には角の制約がないので、そのキーは捨てられ、ログに名前が出ます                                                                                                                                                                                                                                                                                                 |
| エンチャントの爆発エフェクトから抜けたパーティクル、モブのサウンドバリアントから抜けたサウンド、スルファキューブの `hit_sound` または `push_sound`                  | エンチャント、モブのサウンドバリアント、*26.4.1から*                                                    | 26.3では書かれている必要があり、爆発パーティクルがない場合はバニラの爆発パーティクルになり、サウンドがない場合は無音になります。ログにそれぞれの名前が出ます                                                                                                                                                                                                       |
| `minecraft:dispense_behavior` コンポーネント、および `block_sound_set/` と `dispense_behavior/` のデータフォルダー                                                  | アイテムのコンポーネント、データファイル、*26.4.1から*                                                  | 26.3にはないので、そのコンポーネントは捨てられ、ログにフォルダーごとの名前が出ます。フォルダーはパックに残りますが、26.3は読みません                                                                                                                                                                                                                               |
| `base_block` がドリップストーン以外の `minecraft:large_speleothem`、`minecraft:speleothem_cluster` の既定でない `placement_options`、および `minecraft:crevasse`    | フィーチャー、*26.4.1から*                                                                              | 26.3はドリップストーンと既定値だけを作るので、余分なものは捨てられます。クレバスのフィーチャーは何も置かないものになり、ログにそれぞれの名前が出ます                                                                                                                                                                                                               |
| `swimmable` の流体タグ                                                                                                                                              | タグ、*26.4.1から*                                                                                      | 26.3はそれを読まないので、そのファイルは効果がなく、ログに名前が出ます                                                                                                                                                                                                                                                                                             |
| スルファキューブのアーキタイプの `location_based_effects`                                                                                                           | モブ、*26.4.1から*                                                                                      | 26.3にはそのリストがないので、空でない場合は捨てられます                                                                                                                                                                                                                                                                                                           |
| `spawn_target` の `depth` と `offset`、および `noise_router` の軸をインラインで指すスポーン対象                                                                     | ノイズ設定、*26.3へ*                                                                                    | 26.3のスポーン対象はどちらも保持できないので、捨てられます                                                                                                                                                                                                                                                                                                         |
| `ore_veins_enabled`、および `noise_router` の `vein_toggle`、`vein_ridged`、`vein_gap`                                                                              | ノイズ設定、*26.3へ*                                                                                    | 26.3はノイズルーターで鉱脈を作らないので、捨てられます                                                                                                                                                                                                                                                                                                             |
| `replaceable` と `lava_level`                                                                                                                                       | カーバー、*26.3へ*                                                                                      | 26.3はどちらもノイズ設定に任せるので、カーバー自身のものは捨てられます                                                                                                                                                                                                                                                                                             |
| ノイズのy方向のずれ、および負のオクターブ振幅                                                                                                                       | 密度関数、ノイズ、*26.3へ*                                                                              | 26.3のノイズはy方向にずらせず、代わりに振幅の大きさを使います                                                                                                                                                                                                                                                                                                      |
| `override_armor_assets`、および `map_color` の色合い                                                                                                                | 装飾素材、アイテムモデル、*26.3へ*                                                                      | 26.3は装備ごとの装飾パレットを各装備アセットの `trim_overrides` から読み取り、`map_color` は削除されたので、その色合いはデフォルトの色になります                                                                                                                                                                                                                   |
| `temperature`                                                                                                                                                       | 流体、*26.4.1へ*                                                                                        | 26.4.1の流体には温度がないので、そのキーは流体ごとに1回だけ警告を出して捨てられます                                                                                                                                                                                                                                                                                |
| `default_block`（ノイズ設定ファイルで石でない場合）                                                                                                                 | ノイズ設定、*26.4.1へ*                                                                                  | 26.4.1には既定のブロックがないので、そのキーは削除され、マテリアルルールが固い地面を埋めるものを決めます。ログにブロックの名前が出ます                                                                                                                                                                                                                             |
| `viscosity`                                                                                                                                                         | 流体、*26.4.1へ*                                                                                        | 26.4.1の流体には独自の粘度がないので、そのキーは流体が広がる速さだけを決め、ほかには読まれません                                                                                                                                                                                                                                                                   |
| `isWaterLike`                                                                                                                                                       | 流体、*26.4.1へ*                                                                                        | 26.4.1の流体にはそのような性質がないので、そのキーは何もしません                                                                                                                                                                                                                                                                                                   |
| `density` の大きさ                                                                                                                                                  | 流体、*26.4.1へ*                                                                                        | 26.4.1の流体には密度がなく、残るのは符号だけです。負の密度でも流体は上昇します                                                                                                                                                                                                                                                                                     |

[目次](../../HOWTO.md#日本語) · [← 前へ](10-other-mods.md)
