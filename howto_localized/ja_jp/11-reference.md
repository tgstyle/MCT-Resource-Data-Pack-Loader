[目次](../../HOWTO.md#日本語) · [← 前へ](10-other-mods.md)

# リファレンス

## 値の一覧

*リファレンス*

これらは、上の表で「マテリアルのどれか」などと書かれている箇所で、パーサーが受け付ける名前です。認識されないものはログに記録され、デフォルトに置き換えられます。

### 使用できる名前

*値の一覧*

**ブロックのマテリアル。** `air`、`grass`、`ground`、`wood`、`rock`、`iron`、`anvil`、`water`、`lava`、`leaves`、`plants`、`vine`、`sponge`、`cloth`、`fire`、`sand`、`circuits`、`carpet`、`glass`、`redstone_light`、`tnt`、`coral`、`ice`、`packed_ice`、`snow`、`crafted_snow`、`cactus`、`clay`、`gourd`、`dragon_egg`、`portal`、`cake`、`web`、`piston`、`barrier`、`structure_void`。

**サウンドタイプ。** `wood`、`ground`、`plant`、`stone`、`metal`、`glass`、`cloth`、`sand`、`snow`、`ladder`、`anvil`、`slime`。

**マップの色。** `air`、`grass`、`sand`、`cloth`、`tnt`、`ice`、`iron`、`foliage`、`snow`、`clay`、`dirt`、`stone`、`water`、`wood`、`quartz`、`adobe`、`magenta`、`light_blue`、`yellow`、`lime`、`pink`、`gray`、`silver`、`cyan`、`purple`、`blue`、`brown`、`green`、`red`、`black`、`gold`、`diamond`、`lapis`、`emerald`、`obsidian`、`netherrack`。

**描画レイヤー。** `solid`、`cutout`、`cutout_mipped`、`translucent`。空にすると、ブロックはその種類に合ったものを選びます。

**レアリティ。** `common`、`uncommon`、`rare`、`epic`。

**松明のパーティクル。** `none`、`flame`、`colored`。`colored`は`particleColor`を使います。

**ツールの種類。** `pickaxe`、`axe`、`shovel`、`sword`。

**防具のスロット。** `head`または`helmet`、`chest`または`chestplate`、`legs`または`leggings`、`feet`または`boots`。

**色合い。** `biome`、`none`、または6桁の16進カラー。定義内のどこでも、色は16進数で、先頭の`#`は付けても付けなくてもかまいません。

**アイテムセレクター。** アイテム名を取るリスト（無効化やロックのファイル、レシピファイルの `inputs`、ツールチップのリスト）では、どこでも `"@tab:<ラベル>"` が、そのラベルのクリエイティブタブにあるすべてのアイテムを表します。例: `"@tab:buildingBlocks"` や `"@tab:tools"`。ラベルは大文字と小文字を区別します。不明なラベルは、セレクターと既知のラベルを並べた1行のエラーをログに出し、何も選びません。

**挙動**（`behavesAs`用）。`till`、`path`、`bush`、`animals`。

**植物の種類**（`plantTypes`用）。`plains`、`desert`、`beach`、`cave`、`water`、`nether`、`crop`。

**構造物**（ワールドテンプレートと、`structures`グループ自身のリスト用）。`villages`、`mineshafts`、`strongholds`、`temples`、`monuments`、`mansions`、`netherbridges`、`endcities`、`caves`、`ravines`、そして`reccomplex`です。`reccomplex`は、Recurrent Complexが自力で生成するものすべて（自然に生成される構造物と、その装飾の代用品）を無効にしますが、すでにワールドにあるものには手を加えません。さらに8つは、構造物ジェネレーターではなく、ポピュレートの段階で配置されるものを指します。`dungeons`、`waterlakes`、`lavalakes`、`netherlava`、`fire`、`glowstone`、`ice`、`animals`です。

**生物の種類**（バイオームのスポーンと頻度用）。`creature`、`monster`、`ambient`、`water_creature`。

**役割**（ワールドテンプレートの`roles`用）。`ocean`、`river`、`beach`、`mushroom`、`swamp`、`hills`、`mountain`、`jungle`、`forest`、`savanna`、`sandy`、`mesa`、`snowy`、`wasteland`、`plains`、`water`。それぞれ、ブロックによってそのバイオームが取り除かれた後に、その役割を埋めるバイオームを指します。

**鉱石の種類**（`oreTypes`用）。`COAL`、`IRON`、`GOLD`、`REDSTONE`、`DIAMOND`、`LAPIS`、`EMERALD`、`QUARTZ`、`DIRT`、`GRAVEL`、`DIORITE`、`GRANITE`、`ANDESITE`、`SILVERFISH`、`CUSTOM`。

### バイオームのリストの項目

*値の一覧*

`biomeNames`、`biomeWhitelist`、`flatBedrockBiomes` の各項目は、素の名前か、次のオブジェクトのどれかです。

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| 形                       | 一致するもの                                                                     |
| ------------------------ | -------------------------------------------------------------------------------- |
| `"name"`                 | わかりやすい名前、完全なレジストリ名、素のパス、または `#` のバイオームの種類    |
| `{"regex": "<pattern>"}` | 完全なレジストリ名（`minecraft:ocean` など）が、パターン全体に一致するバイオーム |
| `{"and": [<項目>]}`      | 中に入れたすべての項目に一致するバイオーム                                       |
| `{"or": [<項目>]}`       | 中に入れた項目の少なくとも1つに一致するバイオーム                                |

### ワールド設定

*値の一覧*

以下の`terrain`のキーは、ワールドテンプレートの`settings`ブロックにまとめて書けます。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| 設定             | 種類                  | デフォルト | 説明                                                                                                                                                                                                       |
| ---------------- | --------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | 文字列                | 空         | ワールド作成画面の名前欄にあらかじめ入力します。セーブフォルダーはそれに従います。名前欄がゲームのデフォルトのままの間だけ入力され、シード値やゲームモードとは異なり、その後に再適用されることはありません |
| `worldSpawn`     | `x,z`または`x,y,z`    | 空         | すべての新しいワールドがスポーンする場所。作成時にのみ適用されます。yがない場合は、ワールドタイプの基準となる地面の高さの地表が使われます                                                                  |
| `worldBorder`    | 整数（ブロック数）    | `0`        | すべての新しいワールドに与えられるボーダーの直径。`/worldborder set`が受け取る値です。`0`ではボーダーに手を加えません                                                                                      |
| `worldTime`      | 整数（ティック）      | `-1`       | オーバーワールドが固定される時刻で、ティック単位、/time set が受け取る値なので、18000は真夜中です。時計は止まったまま動かず、新しいワールドでも既存のワールドでも同じです。`-1` では時間が進み続けます     |
| `weatherCeiling` | `dimension=y`のリスト | なし       | 雨と雪が届く最も高いy座標。数値だけを書くと、すべてのディメンションに適用されます                                                                                                                          |
| `cloudHeight`    | `dimension=y`のリスト | なし       | 雲が描画されるy座標。数値だけを書くと、すべてのディメンションに適用され、空にするとゲーム自身の高さのままです                                                                                              |

**`worldName`**（`terrain`グループ）は、ワールド作成画面の名前欄にあらかじめ入力します。セーブフォルダーは通常どおりそれに従います。名前欄がゲームのデフォルトのままの間だけ入力されるので、プレイヤーが入力した名前が上書きされることはありません。シード値やゲームモードとは異なり、その後に再適用されることはなく、作成時に欄にあったものがそのままワールド名になります。

**`worldSpawn`**（`terrain`グループ）:`x,z`または`x,y,z`です。作成時にのみ適用されます。yがない場合は、ワールドタイプの基準となる地面の高さの地表が使われます。整数でない値はレポートされて無視されます。特にスーパーフラットで意味があります。バニラのスポーン地点の探索は海面の高さで草ブロックを探しますが、層を積み重ねた地形では見つからず、数百ブロックもさまよう場合があります。`worldSpawn`はそれを固定します。

**`worldBorder`**（`terrain`グループ）:ブロック数で表したボーダーの直径で、`/worldborder set`が受け取る値です。作成時に適用され、`0`（デフォルト）ではボーダーに手を加えません。その後もコマンドで移動できます。コンフィグの`worldBorderLimit`は、パックが要求できる上限を定めます。それを超えて要求したパックは、制限値に丸められるのではなく拒否されてログに記録されるため、パックがオペレーターの同意しないボーダーをサーバーに与えることはできません。

**`worldTime`**（`terrain`グループ）:`/time set`が受け取るティック値です（`18000`は真夜中、`6000`は正午）。オーバーワールドの時計を固定します。時刻を読み取るすべてのもの（モブのスポーン、睡眠）が、固定された値を参照します。`-1`（デフォルト）では時間が進み続けます。これはカスタムディメンションの`fixedTime`のオーバーワールド版で、`doDaylightCycle`とは独立しています。

**`cloudHeight`**（`terrain`グループ）:雲が描画されるy座標です。数値だけを書くとすべてのディメンションに適用され、`dimension=y`の行(`0=384`)はディメンションごとに上書きします。高い建物があるパックが、街並みが雲を突き抜けるのではなく雲の下に収まるように設定するものです。Rubicワールドでは絶対y座標なので、引き上げた天井は、雲をその上に置くための場所になります。空（デフォルト）の場合はゲーム自身の高さのままで、オーバーワールドでは128、Rubicワールドでは`terrainOffset`の分だけ上にずれます。

**`weatherCeiling`**（`terrain`グループ）:雨と雪が届く最も高いy座標です。数値だけを書くとすべてのディメンションに適用され、`dimension=y`の行(`0=128`)はディメンションごとに上書きします。それより上では雨は降らず、雪は積もらず、大釜は満たされず、雷は落ちず、降水も描画されません。それより下では天候は変わりません。空（デフォルト）の場合は上限なしです。氷は降水ではなく気温で決まるので、その線より上でも形成されます。

### ワールドの物理

*値の一覧*

**ワールドの物理**:4つの`terrain`キーで、いずれもバニラに対する倍率です（`1.0`は変更なし）。すべてのディメンションへの数値だけの指定か、`dimension=value`の上書きを受け付けます。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| 設定                    | 対象                                                                                                                | 備考                                                                                                                                      |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | プレイヤー、モブ、ドロップしたアイテム、落下するブロック、矢、投げられたエンティティ、TNT、経験値オーブの落下加速度 | `0.17`は月のような重力です。ジャンプの軌道と飛び道具の射程は自動的にそれに従います                                                        |
| `worldFallDamage`       | 落下ダメージ                                                                                                        | 重力の低いディメンションでは、通常はこれも合わせたくなります                                                                              |
| `worldJumpStrength`     | ジャンプの速度                                                                                                      | ジャンプの強さを同じようにスケールします。ジャンプの速度に掛かるため、高さは値より速く伸びます。1.5 でジャンプの高さがおよそ2倍になります |
| `worldTerminalVelocity` | 最大落下速度。バニラの上限に対する割合です                                                                          | エリトラでの飛行には影響しません                                                                                                          |

4つすべてが空（デフォルト）の場合は、バニラの物理のままです。Galacticraftのディメンションでは、重力のキーはGalacticraft自身の重力を拡大縮小します。

### ワールドの継ぎ目

*値の一覧*

**ワールドの継ぎ目**:ディメンションを縦に積み重ねます。ワールドの床または天井から出ると、エンティティは同じxとzで、下または上のディメンションに送られます。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| 設定                | 値                                                                   | デフォルト | 説明                                                                                                                |
| ------------------- | -------------------------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------- |
| `worldBelow`        | `dimension=target`の行、またはすべてのディメンションに適用するIDだけ | なし       | ワールドの床より下に落ちたときに入るディメンション                                                                  |
| `worldAbove`        | 同じ                                                                 | なし       | 生成された最上部より上に上昇したときに入るディメンション。建築限界ではなく、ネザーの天井を指します                  |
| `worldSeamEntities` | 真偽値                                                               | `true`     | `true` の場合、アイテム、モブ、そのほかのエンティティも通過します。`false` の場合、プレイヤーだけが通過します       |
| `worldSeamBedrock`  | 真偽値                                                               | `false`    | `true` の場合、継ぎ目の境界に岩盤を残します。`false` の場合、境界には岩盤が生成されないため、掘って通り抜けられます |

両方のリストが空（デフォルト）の場合は、すべてのワールドが閉じたままです。ワールドの最も外側のブロックの層が、その出入り口になります。最下層に入ると下へ運ばれ、最上層に入ると上へ戻されます。到着地点は出入り口から離れた位置で、下へ向かう場合は3層内側、上へ向かう場合は1層内側になり、すぐに押し戻されることはありません。下へ降りるときは、到着地点の上の層も出入り口まで切り開かれるため、入ってきた道が下から見えるままになり、戻る道としても使えます。

出入り口の層のブロックを壊すと、その向こう側のワールドが透けて見えます。床の下には下のディメンションの空が現れ、天井の上には上のディメンションの空が現れます。これはクライアント側だけで、描画距離の範囲内に描かれ、ワールド自体は何も変わりません。勢いは引き継がれます。

プレイヤーの通過は記憶されます。下へ降りるとその穴に印が付き、その近くで上へ戻ると、前回その穴が置いた場所に着地します。そのため、よく使う縦穴は、新しい場所ではなく、いつも同じ既知の場所に戻してくれます。最初の戻りでは、着地点が決められます。足場があればその場所、なければ継ぎ目から外側へ1段の高さずつ探した最も近い立てる場所、それもなければ穴のすぐ横の縁に切り込んだくぼみです。真下に掘った縦穴には、まだ自前の足場がないからです。自分の穴が近くにない場所で上へ通過すると、そこに新しい着地点が作られます。下から到着したときに、近くのどこにも立てる場所がなければ、その列の地表に着地します。着地点が岩の中なら、足と頭の位置は切り開かれ、そのブロックは正しく壊されてドロップします。コンテナも同様です。

連鎖は、ディメンションごとに独自の行を持たせることで積み重ねられ、騎乗者と乗り物は別々に通過します。

ゲートはプレイヤーに適用されます。移動先を解放していないプレイヤーにはゲートの拒否メッセージが表示され、最後に立っていた地面、または継ぎ目の近くの足場に戻されます。継ぎ目はブロックを設置しないので、鍵のかかった縦穴は、落ちることで荒稼ぎできません。アイテムとモブには独自のゲートがありません。`worldSeamEntities` が `true` なら、誰が落としたかに関係なく通過し、`false` なら、開いた床の下に落ちて、ほかの穴と同じように失われます。`worldSeamBedrock`は代わりに床を封じます。岩盤を残すパックは、通路を自分で用意します。一般的な方法は、`minecraft:bedrock`に正の`hardness`を与える[プロパティのオーバーライド](03-blocks-and-items-2.md#プロパティのオーバーライド)です。継ぎ目より前に生成されたチャンクには、すでにある岩盤が残ります。

**Rubicワールド**:`rubicWorld`、`worldMinHeight`、`worldMaxHeight`、`rubicWorldDimensions`、`rubicWorldDimensionsAreBlacklist`、`terrainOffset`も`terrain`キーです。[Rubicワールド](06-the-world-2.md#rubicワールド)を参照してください。

## キーバインド、HUD、クライアントイベントのキー

*リファレンス*

クライアント側で動く5種類のパックファイルのキーです。各セクションの規則は、[キーバインドファイル](09-control-1.md#キーバインドファイル)、[Mod名のファイル](09-control-1.md#mod名のファイル)、[HUDファイル](09-control-1.md#hudファイル)、[クライアントイベント](09-control-1.md#クライアントイベント)、[JEIビューアーファイル](10-other-mods.md#jeiビューアーファイル)にあります。

### キーバインドのキー

```json
{ "key": "key.keyboard.g", "name": "ギルドの掲示板を開く", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| キー       | 必須   | 値               | デフォルト | 役割                                                           |
| ---------- | ------ | ---------------- | ---------- | -------------------------------------------------------------- |
| `requires` | いいえ | 文字列のリスト   | なし       | 存在しなければならないMod、名前空間、または `config:` の選択肢 |
| `key`      | はい   | キー名           | なし       | 押されるキー（`key.keyboard.g` など）                          |
| `name`     | はい   | テキスト         | なし       | 操作設定画面の表示名。言語キーは翻訳されます                   |
| `category` | いいえ | テキスト         | `RDPL`     | 操作設定画面のグループ                                         |
| `runs`     | いいえ | テキスト         | なし       | 押されたときに、プレイヤーについて開始されます                 |
| `cooldown` | いいえ | 整数（ティック） | `0`        | 2回の押下のあいだの最短時間                                    |
| `command`  | いいえ | 小文字の名前     | なし       | 同じ動作のパックのコマンド。関数の `runs` が必要です           |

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

| 場所     | キー                                  | 値                                                                                                 | デフォルト           | 役割                                                   |
| -------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------ |
| ファイル | `requires`                            | 文字列のリスト                                                                                     | なし                 | Mod、名前空間、または `config:` の選択肢               |
| ファイル | `anchor`                              | `top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom`、`bottom_right` | `top_left`           | 行が画面に置かれる場所                                 |
| ファイル | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | アンカーから行を動かします（ピクセル単位）             |
| ファイル | `show`                                | オブジェクト                                                                                       | 常に表示             | 行をいつ表示するか                                     |
| ファイル | `parts`                               | リスト                                                                                             | なし                 | パーツで、左から右に描かれます                         |
| show     | `synced`                              | 同期値の名前                                                                                       | なし                 | 下のキーが確認する同期値                               |
| show     | `is`、`isNot`                         | テキスト、数値、または true/false                                                                  | なし                 | 等しい、または等しくない                               |
| show     | `atLeast`、`atMost`、`above`、`below` | 数値                                                                                               | なし                 | 数値の範囲。`above` と `below` は等しい値を含みません  |
| show     | `set`                                 | 真偽値                                                                                             | `true`               | `false` は、値が設定されていない間だけ表示します       |
| show     | `data`                                | 1つの確認、またはリスト                                                                            | なし                 | 同期データのとおりの確認                               |
| show     | `stage`、`notStage`                   | ステージ名またはリスト                                                                             | なし                 | これらのステージがあるとき、またはないときに表示します |
| show     | `holds`                               | アイテムID、`#` のタグ、または `*`                                                                 | なし                 | どちらかの手に一致するものを持っている間だけ表示します |
| show     | `screen`                              | `none`、`any`、または画面のクラス名                                                                | any                  | どの画面が開いていてよいか                             |
| part     | `type`                                | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line`                                     | なし                 | 描くパーツ                                             |
| part     | `text`                                | `{name}` を含むテキスト                                                                            | 空                   | テキストパーツの文字                                   |
| part     | `texture`                             | `namespace:path`                                                                                   | なし                 | アイコンまたは矩形の画像                               |
| part     | `item`                                | アイテムID                                                                                         | なし                 | アイテムパーツのアイテム                               |
| part     | `value`、`max`                        | 数値または `{name}`                                                                                | `0`、`100`           | バーの充填量（`max` に対する値）                       |
| part     | `color`                               | 16進数の色                                                                                         | `#FFFFFF`            | バーの塗り、矩形または線の色                           |
| part     | `back`                                | 16進数の色                                                                                         | `#000000`            | バーの背景                                             |
| part     | `from`、`to`                          | グラデーションの16進数の色                                                                         | `#FFFFFF`、`#000000` | グラデーションの始点と終点                             |
| part     | `to`                                  | 線の場合は `[x, y]`                                                                                | なし                 | 線の終点（パーツからの相対位置）                       |
| part     | `direction`                           | `vertical` または `horizontal`                                                                     | `vertical`           | グラデーションの向き                                   |
| part     | `width`、`height`                     | 整数のピクセル                                                                                     | 種類ごと             | パーツの大きさ                                         |
| part     | `x`、`y`、`alpha`                     | 整数のピクセル。0から1                                                                             | `0`、`1`             | 位置の微調整と不透明度                                 |

### クライアントイベントのキー

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| キー         | 必須                    | 値                                                                                                                                                     | デフォルト | 役割                                                      |
| ------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------- | --------------------------------------------------------- |
| `requires`   | いいえ                  | 文字列のリスト                                                                                                                                         | なし       | Mod、名前空間、または `config:` の選択肢                  |
| `event`      | はい                    | `client_start`、`client_login`、`client_logout`、`client_tick`、`debug_text`、`block_highlight`、`tooltip`、`screen_open`、`key_press`、`client_event` | なし       | 種類                                                      |
| `every`      | いいえ                  | 整数（ティック）、1以上                                                                                                                                | `20`       | `client_tick` のみ                                        |
| `filter`     | いいえ                  | `dimension`、`tooltip` では `item`、`block_highlight` では `block` と `item`                                                                           | すべて     | どのイベントを数えるか                                    |
| `when`       | いいえ                  | オブジェクト                                                                                                                                           | なし       | クライアントが確認できる条件。ほかは項目を拒否します      |
| `show`       | いいえ                  | HUDファイルのIDのリスト                                                                                                                                | なし       | 表示するHUD要素                                           |
| `hide`       | いいえ                  | HUDファイルのIDのリスト                                                                                                                                | なし       | 隠すHUD要素                                               |
| `sound`      | いいえ                  | サウンドイベントのID                                                                                                                                   | なし       | 鳴らすサウンド                                            |
| `volume`     | いいえ                  | 数値                                                                                                                                                   | `1.0`      | サウンドの音量                                            |
| `pitch`      | いいえ                  | 数値                                                                                                                                                   | `1.0`      | サウンドの音程                                            |
| `line`       | `debug_text` では必須   | `{name}` を含むテキスト                                                                                                                                | なし       | 追加されるF3の行                                          |
| `side`       | いいえ                  | `left` または `right`                                                                                                                                  | `left`     | F3の行が入る列                                            |
| `color`      | いいえ                  | 16進数の色                                                                                                                                             | `#000000`  | `block_highlight` の箱の色                                |
| `alpha`      | いいえ                  | 0から1                                                                                                                                                 | `0.4`      | `block_highlight` の箱の不透明度                          |
| `script`     | いいえ                  | テキスト                                                                                                                                               | なし       | インラインのJavaScript。`scriptFile` と一緒には使えません |
| `scriptFile` | いいえ                  | `scripts/` 以下のパス（`.js` で終わる）                                                                                                                | なし       | 同じ名前空間のスクリプトファイル                          |
| `key`        | `key_press` では必須    | キーバインドのID                                                                                                                                       | なし       | 項目が聞き取るキーバインド                                |
| `class`      | `client_event` では必須 | 完全なイベントクラス名                                                                                                                                 | なし       | 聞き取るイベントクラス                                    |
| `bus`        | いいえ                  | `forge`、`terrain_gen`、`ore_gen`                                                                                                                      | `forge`    | クラスのバス。`client_event` のみ                         |
| `subclasses` | いいえ                  | 真偽値                                                                                                                                                 | `false`    | `class` を継承するクラスについても実行                    |

クライアントイベントの `when` のキーのうち、クライアントが読めないもの（`environments`、`season`、`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`、チーム、スコア、食事のキー）は項目を拒否します。`script` を持つ `when` も拒否されます。`hud_draw` は独自の種類ではなく、`script` 型のHUDファイルのパーツです。`screen_close` は読み込み時に拒否されます。スクリプトについては [クライアントイベント](09-control-1.md#クライアントイベント) を参照してください。

### ビューアーのキー

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| キー               | 必須   | 値                                                 | デフォルト | 役割                                                                                 |
| ------------------ | ------ | -------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------ |
| `requires`         | いいえ | 文字列のリスト                                     | なし       | 存在しなければならないMod、名前空間、または `config:` の選択肢                       |
| `info`             | いいえ | `items` と `text` を持つオブジェクトのリスト       | なし       | 挙げたアイテムのJEIの説明ページ。`text` は言語キー                                   |
| `hide_recipes`     | いいえ | レシピセレクター。加えて `types` はJEIのカテゴリID | なし       | セレクターが選ぶクラフトレシピと、`types` のすべてのカテゴリを隠す                   |
| `add_items`        | いいえ | アイテムIDのリスト。`{nbt}` 可                     | なし       | JEIのアイテム一覧に追加するアイテムスタック。NBTだけが異なるものは `subtypes` が必要 |
| `hide_items`       | いいえ | ブロックとアイテム名のリスト。`#鉱石名` 可         | なし       | JEIのアイテム一覧から隠すアイテム                                                    |
| `hide_fluids`      | いいえ | 液体名のリスト                                     | なし       | JEIの材料一覧から隠す液体                                                            |
| `subtypes`         | いいえ | オブジェクト。アイテムIDからNBTキーのリストへ      | なし       | そのNBTキーが異なるアイテムのスタックを、別のエントリとして扱う                      |
| `catalysts`        | いいえ | `category` と `items` を持つオブジェクトのリスト   | なし       | JEIのカテゴリの触媒として表示するアイテム                                            |
| `remove_catalysts` | いいえ | `category` と `items` を持つオブジェクトのリスト   | なし       | JEIのカテゴリの触媒から外すアイテム。ほかのModが追加したものも含む                   |
| `hide_info`        | いいえ | ブロックとアイテム名のリスト。`#鉱石名` 可         | なし       | 挙げたアイテムを載せるJEIの説明ページをすべて隠す                                    |
| `category_order`   | いいえ | JEIのカテゴリIDのリスト                            | なし       | 挙げたカテゴリをその順番で先頭に置き、挙げなかったものは従来の順番で後に続く         |
| `add_fluids`       | いいえ | 液体名のリスト                                     | なし       | JEIの材料一覧に追加する液体。1つにつき1000ミリバケツ                                 |
| `add_ingredients`  | いいえ | `type` と `entries` を持つオブジェクトのリスト     | なし       | JEIの別の材料の種類（ガス、アスペクト、エンチャント）の材料を戻す                    |
| `hide_ingredients` | いいえ | `type` と `entries` を持つオブジェクトのリスト     | なし       | JEIの別の材料の種類の材料を隠す                                                      |
| `groups`           | いいえ | オブジェクトのリスト                               | なし       | JEIが対応していないため、ログに一度記録され、表示されません                          |

## レシピブリッジ

*リファレンス*

RDPL が同梱するレシピブリッジ、各ブリッジの `add` 呼び出しが取る引数、ブリッジが対象外にする機械、そしてブリッジが書くログの行です。パックがブリッジをどう使うかは[機械のレシピ](04-crafting-loot-and-trade.md#機械のレシピ)にあります。

### 同梱のブリッジ

*レシピブリッジ*

Immersive Engineering、Mekanism、そして以下のModのブリッジです。それぞれ `machine_recipes` ファイルでIDにより指定され、その引数名は `add` エントリーのキーです。`?` の付いた名前は省略可能です。

| ブリッジID                                    | Mod                   | add の引数                                                                                                                                                                                                           |
| --------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ie:alloy_furnace`                            | Immersive Engineering | `output`, `input0`, `input1`, `time`                                                                                                                                                                                 |
| `ie:diesel_fuel`                              | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                                                   |
| `ie:drill_fuel`                               | Immersive Engineering | `fuel`                                                                                                                                                                                                               |
| `ie:thermoelectric`                           | Immersive Engineering | `source`, `kelvin`                                                                                                                                                                                                   |
| `ie:thermoelectric_item`                      | Immersive Engineering | `source` (`item` を持つオブジェクト), `kelvin`                                                                                                                                                                       |
| `ie:arc_furnace`                              | Immersive Engineering | `output`, `input`, `slag`, `time`, `energy`, `additives`, `specialRecipeType?`                                                                                                                                       |
| `ie:blast_fuel`                               | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                                                   |
| `ie:blast_furnace`                            | Immersive Engineering | `output`, `input`, `time`, `slag`                                                                                                                                                                                    |
| `ie:blueprint`                                | Immersive Engineering | `category`, `output`, `inputs`                                                                                                                                                                                       |
| `ie:bottling_machine`                         | Immersive Engineering | `output`, `input`, `fluid`                                                                                                                                                                                           |
| `ie:coke_oven`                                | Immersive Engineering | `output`, `input`, `time`, `creosote`                                                                                                                                                                                |
| `ie:crusher`                                  | Immersive Engineering | `output`, `input`, `energy`                                                                                                                                                                                          |
| `ie:excavator`                                | Immersive Engineering | `name`, `weight`, `failChance`, `ores`, `chances`, `whitelist?`, `blacklist?`                                                                                                                                        |
| `ie:fermenter`                                | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                                                       |
| `ie:metal_press`                              | Immersive Engineering | `output`, `input`, `mold`, `energy`, `inputSize?`                                                                                                                                                                    |
| `ie:mixer`                                    | Immersive Engineering | `fluidOutput`, `fluidInput`, `itemInputs`, `energy`                                                                                                                                                                  |
| `ie:refinery`                                 | Immersive Engineering | `output`, `input0`, `input1`, `energy`                                                                                                                                                                               |
| `ie:squeezer`                                 | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                                                       |
| `mekanism:chemical_infuser`                   | Mekanism              | `left`, `right`, `output`                                                                                                                                                                                            |
| `mekanism:combiner`                           | Mekanism              | `input`, `extra?`, `output`                                                                                                                                                                                          |
| `mekanism:gas_conversion`                     | Mekanism              | `item?`, `ore?`, `gas`, `amount`                                                                                                                                                                                     |
| `mekanism:crusher`                            | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:crystallizer`                       | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:dissolution`                        | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:enrichment`                         | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:injection`                          | Mekanism              | `input`, `gas`, `output`                                                                                                                                                                                             |
| `mekanism:metallurgic_infuser`                | Mekanism              | `infuse`, `amount`, `input`, `output`                                                                                                                                                                                |
| `mekanism:osmium_compressor`                  | Mekanism              | `input`, `gas?`, `output`                                                                                                                                                                                            |
| `mekanism:oxidizer`                           | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:prc`                                | Mekanism              | `solid`, `fluid`, `gas`, `outSolid`, `outGas`, `energy`, `ticks`                                                                                                                                                     |
| `mekanism:purification`                       | Mekanism              | `input`, `gas?`, `output`                                                                                                                                                                                            |
| `mekanism:sawmill`                            | Mekanism              | `input`, `primary`, `secondary?`, `chance?`                                                                                                                                                                          |
| `mekanism:separator`                          | Mekanism              | `fluid`, `energy`, `left`, `right`                                                                                                                                                                                   |
| `mekanism:smelter`                            | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:solar_neutron`                      | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:thermal_evaporation`                | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `mekanism:washer`                             | Mekanism              | `input`, `output`                                                                                                                                                                                                    |
| `actuallyadditions:atomic_reconstructor`      | Actually Additions    | `input`, `output`, `energyUse`                                                                                                                                                                                       |
| `actuallyadditions:ball_of_fur`               | Actually Additions    | `output`, `chance`                                                                                                                                                                                                   |
| `actuallyadditions:compost`                   | Actually Additions    | `input`, `inputDisplay`, `output`, `outputDisplay`                                                                                                                                                                   |
| `actuallyadditions:crusher`                   | Actually Additions    | `input`, `outputOne`, `outputTwo`, `outputTwoChance`                                                                                                                                                                 |
| `actuallyadditions:empowerer`                 | Actually Additions    | `input`, `output`, `modifier1`, `modifier2`, `modifier3`, `modifier4`, `energyPerStand`, `time`, `particleColor?`                                                                                                    |
| `actuallyadditions:nether_lens`               | Actually Additions    | `output`, `weight`                                                                                                                                                                                                   |
| `actuallyadditions:oil_generator`             | Actually Additions    | `fluidName`, `genAmount`, `genTime`                                                                                                                                                                                  |
| `actuallyadditions:stone_lens`                | Actually Additions    | `output`, `weight`                                                                                                                                                                                                   |
| `actuallyadditions:treasure_chest`            | Actually Additions    | `output`, `chance`, `minAmount`, `maxAmount`                                                                                                                                                                         |
| `immersivepetroleum:distillation`             | Immersive Petroleum   | `fluidOutputs`, `itemOutputs`, `input`, `energy`, `time`, `chances`                                                                                                                                                  |
| `immersivepetroleum:lubricant`                | Immersive Petroleum   | `lubricant`, `amount`                                                                                                                                                                                                |
| `immersivepetroleum:motorboat_fuel`           | Immersive Petroleum   | `fuel`, `mbPerTick`                                                                                                                                                                                                  |
| `immersivepetroleum:portable_generator_fuel`  | Immersive Petroleum   | `fuel`, `fluxPerTick`, `mbPerTick`                                                                                                                                                                                   |
| `immersivepetroleum:reservoir`                | Immersive Petroleum   | `name`, `fluid`, `minSize`, `maxSize`, `replenishRate`, `weight`, `dimensionWhitelist?`, `dimensionBlacklist?`, `biomeWhitelist?`, `biomeBlacklist?`                                                                 |
| `immersivetech:boiler_liquid`                 | Immersive Technology  | `fluidInput`, `time`, `heatPerTick`, `targetHeat`                                                                                                                                                                    |
| `immersivetech:boiler_solid`                  | Immersive Technology  | `itemInput`, `heatPerTick`, `targetHeat`                                                                                                                                                                             |
| `immersivetech:boiler_tank`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredHeat`                                                                                                                                                                  |
| `immersivetech:cooling_tower`                 | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `fluidInput0`, `fluidInput1`, `time`                                                                                                                                 |
| `immersivetech:distiller`                     | Immersive Technology  | `fluidOutput`, `fluidInput`, `itemOutput`, `energy`, `time`, `chance`                                                                                                                                                |
| `immersivetech:electrolytic_crucible_battery` | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `itemOutput`, `fluidInput0`, `energy`, `time`                                                                                                                        |
| `immersivetech:gas_turbine`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `immersivetech:heat_exchanger`                | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidInput0`, `fluidInput1`, `energy`, `time`                                                                                                                                       |
| `immersivetech:high_pressure_steam_turbine`   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `immersivetech:melting_crucible`              | Immersive Technology  | `fluidOutput`, `itemInput`, `time`, `requiredTemp?`                                                                                                                                                                  |
| `immersivetech:pressurized_fluid`             | Immersive Technology  | `fluid`                                                                                                                                                                                                              |
| `immersivetech:radiator`                      | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`                                                                                                                                                                                  |
| `immersivetech:solar_tower`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredTemp?`                                                                                                                                                                 |
| `immersivetech:steam_turbine`                 | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                                                       |
| `tconstruct:alloy`                            | Tinkers' Construct    | `result`, `inputs`                                                                                                                                                                                                   |
| `tconstruct:casting_basin`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                                                     |
| `tconstruct:casting_table`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                                                     |
| `tconstruct:drying`                           | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                                            |
| `tconstruct:drying_ore`                       | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                                            |
| `tconstruct:entity_melting`                   | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                                                    |
| `tconstruct:entity_melting_key`               | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                                                    |
| `tconstruct:melting`                          | Tinkers' Construct    | `input`, `fluid`, `amount`, `temperature?`                                                                                                                                                                           |
| `tconstruct:melting_ore`                      | Tinkers' Construct    | `input`, `fluid`, `amount`, `temperature?`                                                                                                                                                                           |
| `tconstruct:smeltery_fuel`                    | Tinkers' Construct    | `fluid`, `duration`                                                                                                                                                                                                  |
| `industrialforegoing:bioreactor`              | Industrial Foregoing  | `input`, `nbt?`                                                                                                                                                                                                      |
| `industrialforegoing:extractor`               | Industrial Foregoing  | `input`, `output`, `breakChance?`                                                                                                                                                                                    |
| `industrialforegoing:fluid_dictionary`        | Industrial Foregoing  | `input`, `output`, `ratio`                                                                                                                                                                                           |
| `industrialforegoing:ore_fermenter`           | Industrial Foregoing  | `input`, `output`                                                                                                                                                                                                    |
| `industrialforegoing:ore_sieve`               | Industrial Foregoing  | `input`, `output`, `sieveItem`                                                                                                                                                                                       |
| `industrialforegoing:ore_washer`              | Industrial Foregoing  | `ore`, `input`, `output`                                                                                                                                                                                             |
| `industrialforegoing:protein_reactor`         | Industrial Foregoing  | `input`, `nbt?`                                                                                                                                                                                                      |
| `industrialforegoing:sludge_refiner`          | Industrial Foregoing  | `output`, `weight`                                                                                                                                                                                                   |
| `industrialforegoing:straw`                   | Industrial Foregoing  | `fluid`, `name`, `potion`, `duration`, `amplifier`                                                                                                                                                                   |
| `industrialforegoing:laser_drill`             | Industrial Foregoing  | `output`, `lens`, `weight`, `minY`, `maxY`, `whitelist?`, `blacklist?`                                                                                                                                               |
| `chisel:carving`                              | Chisel                | `group`, `output?`, `order?`, `sound?`                                                                                                                                                                               |
| `draconicevolution:fusion`                    | Draconic Evolution    | `output`, `catalyst`, `ingredients`, `energy`, `tier?`                                                                                                                                                               |
| `draconicevolution:energy_core`               | Draconic Evolution    | `tier`, `inner?`, `outer?`                                                                                                                                                                                           |
| `appliedenergistics2:charger`                 | Applied Energistics 2 | `item`, `rate`                                                                                                                                                                                                       |
| `appliedenergistics2:grinder`                 | Applied Energistics 2 | `input`, `output`, `turns?`, `optional?`, `optional_chance?`, `second_optional?`, `second_chance?`                                                                                                                   |
| `appliedenergistics2:inscriber`               | Applied Energistics 2 | `type`, `input`, `output`, `top?`, `bottom?`                                                                                                                                                                         |
| `forestry:bee_mutation`                       | Forestry              | `output`, `first`, `second`, `chance`, `secret?`, `temperature?`, `maxTemperature?`, `humidity?`, `maxHumidity?`, `time?`                                                                                            |
| `forestry:bee_product`                        | Forestry              | `species`, `output`, `chance`                                                                                                                                                                                        |
| `forestry:bee_specialty`                      | Forestry              | `species`, `output`, `chance`                                                                                                                                                                                        |
| `appliedenergistics2:attunement`              | Applied Energistics 2 | `item` or `mod` or `capability`, `tunnel`                                                                                                                                                                            |
| `appliedenergistics2:cannon`                  | Applied Energistics 2 | `item`, `weight`                                                                                                                                                                                                     |
| `appliedenergistics2:spatial`                 | Applied Energistics 2 | `class`                                                                                                                                                                                                              |
| `forestry:bronze_engine_fuel`                 | Forestry              | `fluid`, `powerPerCycle`, `burnDuration`, `dissipationMultiplier`                                                                                                                                                    |
| `forestry:carpenter`                          | Forestry              | `packagingTime`, `liquid?`, `box`, `product`, `materials`                                                                                                                                                            |
| `forestry:centrifuge`                         | Forestry              | `timePerItem`, `resource`, `products`                                                                                                                                                                                |
| `forestry:charcoal_wall`                      | Forestry              | `block`, `amount`                                                                                                                                                                                                    |
| `forestry:charcoal_wall_state`                | Forestry              | `state`, `amount`                                                                                                                                                                                                    |
| `forestry:copper_engine_fuel`                 | Forestry              | `fuel`, `powerPerCycle`, `burnDuration`                                                                                                                                                                              |
| `forestry:fabricator`                         | Forestry              | `plan`, `molten`, `result`, `pattern`                                                                                                                                                                                |
| `forestry:fabricator_smelting`                | Forestry              | `resource`, `molten`, `meltingPoint`                                                                                                                                                                                 |
| `forestry:fermenter`                          | Forestry              | `resource`, `fermentationValue`, `modifier`, `output`, `liquid?`                                                                                                                                                     |
| `forestry:fermenter_fuel`                     | Forestry              | `item`, `fermentPerCycle`, `burnDuration`                                                                                                                                                                            |
| `forestry:generator_fuel`                     | Forestry              | `fuel`, `eu`, `rate`                                                                                                                                                                                                 |
| `forestry:hygroregulator`                     | Forestry              | `resource`, `transferTime`, `tempChange`, `humidChange`                                                                                                                                                              |
| `forestry:moistener`                          | Forestry              | `resource`, `product`, `timePerItem`                                                                                                                                                                                 |
| `forestry:moistener_resource`                 | Forestry              | `item`, `product`, `stage`, `moistenerValue`                                                                                                                                                                         |
| `forestry:rain_substrate`                     | Forestry              | `item`, `duration?`, `speed`                                                                                                                                                                                         |
| `forestry:squeezer`                           | Forestry              | `timePerItem`, `resources`, `liquid`, `remnants?`, `chance?`                                                                                                                                                         |
| `forestry:squeezer_container`                 | Forestry              | `container`, `time`, `remnants`, `chance`                                                                                                                                                                            |
| `forestry:still`                              | Forestry              | `timePerUnit`, `input`, `output`                                                                                                                                                                                     |
| `ic2:macerator`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:extractor`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:compressor`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:centrifuge`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:block_cutter`                            | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:blast_furnace`                           | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_extruding`                  | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_cutting`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:metal_former_rolling`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:ore_washing`                             | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                                            |
| `ic2:canner_bottle`                           | IndustrialCraft 2     | `container`, `fill`, `output`                                                                                                                                                                                        |
| `ic2:canner_enrich`                           | IndustrialCraft 2     | `fluid`, `additive`, `output`                                                                                                                                                                                        |
| `ic2:fermenter`                               | IndustrialCraft 2     | `input`, `inputAmount`, `heat`, `output`, `outputAmount`                                                                                                                                                             |
| `ic2:electrolyzer`                            | IndustrialCraft 2     | `input`, `inputAmount`, `euPerTick`, `ticksNeeded`, `outputs`                                                                                                                                                        |
| `ic2:semi_fluid_generator`                    | IndustrialCraft 2     | `fluidName`, `energyPerMb`, `energyPerTick`                                                                                                                                                                          |
| `ic2:fluid_heat_generator`                    | IndustrialCraft 2     | `fluidName`, `amount`, `heat`                                                                                                                                                                                        |
| `ic2:liquid_heatup`                           | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                                                |
| `ic2:liquid_cooldown`                         | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                                                |
| `ic2:matter_amplifier`                        | IndustrialCraft 2     | `input`, `amplification`, `metadata`, `replace`                                                                                                                                                                      |
| `ic2:recycler_blacklist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                                              |
| `ic2:recycler_whitelist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                                              |
| `ic2:scrapbox_drops`                          | IndustrialCraft 2     | `drop`, `weight`                                                                                                                                                                                                     |
| `ic2classic:macerator`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                                              |
| `ic2classic:compressor`                       | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                                              |
| `ic2classic:extractor`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                                              |
| `ic2classic:sawmill`                          | IC2 Classic           | `id`, `input`, `output`, `xp?`                                                                                                                                                                                       |
| `ic2classic:massfab_amplifier`                | IC2 Classic           | `input`, `amplification`, `id`                                                                                                                                                                                       |
| `ic2classic:recycler`                         | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                                              |
| `ic2classic:electrolyzer_charge`              | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:electrolyzer_discharge`           | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:electrolyzer_both`                | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                                                    |
| `ic2classic:fluid_generator`                  | IC2 Classic           | `fluid`, `burnTicks`, `euPerTick`                                                                                                                                                                                    |
| `ic2classic:rare_earth`                       | IC2 Classic           | `value`, `items`                                                                                                                                                                                                     |
| `ic2classic:scrapbox`                         | IC2 Classic           | `drop`, `chance`                                                                                                                                                                                                     |
| `ic2classic:canner`                           | IC2 Classic           | `container`, `input`, `output`, `amount?`                                                                                                                                                                            |
| `ic2classic:canner_effect`                    | IC2 Classic           | `item`, `effect`                                                                                                                                                                                                     |
| `ic2classic:canner_fuel`                      | IC2 Classic           | `item`, `amount?`, `multiplier?`                                                                                                                                                                                     |
| `extrautils2:furnace`                         | Extra Utilities 2     | `input`, `output`, `energy?`, `time?`                                                                                                                                                                                |
| `extrautils2:crusher`                         | Extra Utilities 2     | `input`, `output`, `secondary?`, `chance?`, `energy?`, `time?`                                                                                                                                                       |
| `extrautils2:enchanter`                       | Extra Utilities 2     | `input`, `output`, `lapis`, `energy`, `gem`, `time?`                                                                                                                                                                 |
| `extrautils2:resonator`                       | Extra Utilities 2     | `input`, `output`, `energy`, `ownerTag`, `requirementText?`, `rainbow?`                                                                                                                                              |
| `extrautils2:generator_tnt`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_pink`                  | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_netherstar`            | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_ender`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_dragon`                | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_ice`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_death`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                                            |
| `extrautils2:generator_lava`                  | Extra Utilities 2     | `energy`, `rate`, `fluid`, `amount`                                                                                                                                                                                  |
| `extrautils2:generator_redstone`              | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `fluid`, `amount`                                                                                                                                                                 |
| `extrautils2:generator_slime`                 | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `item2`                                                                                                                                                                           |
| `extrautils2:grid_power`                      | Extra Utilities 2     | `generator`, `multiplier`, `scaling`, `basePower`                                                                                                                                                                    |
| `botania:apothecary`                          | Botania               | `output`, `inputs`                                                                                                                                                                                                   |
| `botania:brew`                                | Botania               | `brew`（`incense?` と `bloodPendant?` を中に含む）                                                                                                                                                                   |
| `botania:brew_recipe`                         | Botania               | `brew`, `inputs`                                                                                                                                                                                                     |
| `botania:elven_trade`                         | Botania               | `outputs`, `inputs`                                                                                                                                                                                                  |
| `botania:flower_menu`                         | Botania               | `key`                                                                                                                                                                                                                |
| `botania:flowers`                             | Botania               | `key`, `class`, `mod?`, `mini?`                                                                                                                                                                                      |
| `botania:knowledge`                           | Botania               | `id`, `color`, `autoUnlock`                                                                                                                                                                                          |
| `botania:lexicon_category`                    | Botania               | `name`, `icon`, `priority`                                                                                                                                                                                           |
| `botania:lexicon_entry`                       | Botania               | `name`, `category`, `icon?`, `priority?`, `knowledge?`                                                                                                                                                               |
| `botania:lexicon_page`                        | Botania               | `entry`, `type`, `name`, `index?`, `resource?`, `recipe?`, `output?`, `brew?`, `bottom?`                                                                                                                             |
| `botania:lexicon_mapping`                     | Botania               | `stack`, `entry`, `page`                                                                                                                                                                                             |
| `botania:magnet_block`                        | Botania               | `block`, `meta`                                                                                                                                                                                                      |
| `botania:magnet_item`                         | Botania               | `item`                                                                                                                                                                                                               |
| `botania:mana_alchemy`                        | Botania               | `output`, `input`, `mana`                                                                                                                                                                                            |
| `botania:mana_conjuration`                    | Botania               | `output`, `input`, `mana`                                                                                                                                                                                            |
| `botania:mana_infusion`                       | Botania               | `output`, `input`, `mana`, `catalyst?`                                                                                                                                                                               |
| `botania:orechid`                             | Botania               | `ore`, `weight`                                                                                                                                                                                                      |
| `botania:orechid_ignem`                       | Botania               | `ore`, `weight`                                                                                                                                                                                                      |
| `botania:pure_daisy`                          | Botania               | `input`, `output`, `time?`                                                                                                                                                                                           |
| `botania:rune_altar`                          | Botania               | `output`, `mana`, `inputs`                                                                                                                                                                                           |
| `botaniatweaks:agglomeration_multiblock`      | Botania Tweaks        | `inputs`, `output`, `mana?`, `colorStart?`, `colorEnd?`, `center?`, `edge?`, `corner?`, `all?`, `checker?`, `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?`, `allReplacement?`, `checkerReplacement?` |
| `botaniatweaks:agglomeration_page`            | Botania Tweaks        | `entry`, `name`, `index?`、および `agglomeration_multiblock` と同じキー                                                                                                                                              |
| `astralsorcery:altar`                         | Astral Sorcery        | `tier`, `id`, `output`, `rows`, `key`, `starlight?`, `constellation?`, `outer?`, `attunement_slots`, `constellation_slots`, `trait_slots`                                                                            |
| `astralsorcery:chalice_interaction`           | Astral Sorcery        | `probability`, `fluid1`, `fluid2`, `action`                                                                                                                                                                          |
| `astralsorcery:fountain`                      | Astral Sorcery        | `fluid`, `rarity`, `guaranteedAmount`, `additionalRandomAmount`                                                                                                                                                      |
| `astralsorcery:grindstone`                    | Astral Sorcery        | `recipe` (`input?`, `inputOre?`, `output`, `chance`, `doubleChance`)                                                                                                                                                 |
| `astralsorcery:infusion`                      | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                                                 |
| `astralsorcery:infusion_low`                  | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                                                 |
| `astralsorcery:light_transmutation`           | Astral Sorcery        | `transmutation`, `constellation?`                                                                                                                                                                                    |
| `astralsorcery:lightwell`                     | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`, `color`                                                                                                                                            |
| `astralsorcery:constellation_map_effect`      | Astral Sorcery        | `constellation`, `enchantments`, `potions`                                                                                                                                                                           |
| `astralsorcery:aevitas_ore_perk`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:mineralis_ritual`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:treasure_shrine`               | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:perk_void_trash_replacement`   | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                                                      |
| `astralsorcery:research`                      | Astral Sorcery        | `op?`, `name`, `tab`, `x`, `z`, `icon?`, `texture?`, `pages`, `connections?`, `from`, `to`                                                                                                                           |
| `astralsorcery:constellation`                 | Astral Sorcery        | `type`, `name`, `color?`, `stars?`, `connections`, `phases?`, `signature?`, `constellation`                                                                                                                          |
| `astralsorcery:perk_tree`                     | Astral Sorcery        | `op`, `perk`, `x`, `y`, `to`, `connect`, `modifiers`, `multiplier`, `cap?`, `xp?`                                                                                                                                    |
| `astralsorcery:stage_level_cap`               | Astral Sorcery        | `stage`, `levelCap`                                                                                                                                                                                                  |
| `astralsorcery:stage_constellation`           | Astral Sorcery        | `stage`, `constellation`                                                                                                                                                                                             |
| `armorplus:workbench`                         | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:high_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:ulti_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:champion_bench`                    | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `armorplus:lava_infuser`                      | ArmorPlus             | `input`, `output`, `xp?`                                                                                                                                                                                             |
| `avaritia:extreme_crafting`                   | Avaritia              | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `avaritia:compressor`                         | Avaritia              | `name`, `output`, `cost`, `absolute?`, `ingredients`                                                                                                                                                                 |
| `extendedcrafting:table`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `tier?`                                                                                                                                                      |
| `extendedcrafting:ender`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `time?`                                                                                                                                                      |
| `extendedcrafting:compression`                | Extended Crafting     | `output`, `input`, `inputCount`, `catalyst`, `consumeCatalyst?`, `powerCost`, `powerRate?`                                                                                                                           |
| `extendedcrafting:combination`                | Extended Crafting     | `output`, `cost`, `perTick?`, `input`, `pedestals`                                                                                                                                                                   |
| `betterwithmods:anvil`                        | Better With Mods      | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                                               |
| `pyrotech:campfire`                           | Pyrotech              | `name`, `output`, `input`, `ticks`                                                                                                                                                                                   |
| `pyrotech:anvil`                              | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tier`, `inherit?`                                                                                                                                                        |
| `pyrotech:barrel`                             | Pyrotech              | `name`, `output`, `inputs`, `fluid`, `time`                                                                                                                                                                          |
| `pyrotech:chopping_block`                     | Pyrotech              | `name`, `output`, `input`, `chops?`, `quantities?`, `inherit?`                                                                                                                                                       |
| `pyrotech:compacting_bin`                     | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses?`, `inherit?`                                                                                                                                                         |
| `pyrotech:compost_bin`                        | Pyrotech              | `name`, `output`, `input`, `value?`                                                                                                                                                                                  |
| `pyrotech:crude_drying_rack`                  | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:drying_rack`                        | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:pit_kiln`                           | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                                                       |
| `pyrotech:soaking_pot`                        | Pyrotech              | `name`, `output`, `input`, `fluid`, `campfire`, `time`                                                                                                                                                               |
| `pyrotech:tanning_rack`                       | Pyrotech              | `name`, `output`, `input`, `rainFailureItem?`, `time`                                                                                                                                                                |
| `pyrotech:stone_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                                                       |
| `pyrotech:brick_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`                                                                                                                                                   |
| `pyrotech:stone_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`, `inherit?`                                                                                                                                                                       |
| `pyrotech:brick_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`                                                                                                                                                                                   |
| `pyrotech:stone_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                                                        |
| `pyrotech:brick_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`                                                                                                                                                                                    |
| `pyrotech:stone_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`, `inherit?`                                                                                                                                                  |
| `pyrotech:brick_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`                                                                                                                                                              |
| `pyrotech:worktable`                          | Pyrotech              | `name`, `recipe`, `tool?`, `toolDamage?`, `stages?`                                                                                                                                                                  |
| `pyrotech:worktable_blacklist`                | Pyrotech              | `recipe`                                                                                                                                                                                                             |
| `pyrotech:worktable_whitelist`                | Pyrotech              | `recipe`                                                                                                                                                                                                             |
| `pyrotech:pit_burn`                           | Pyrotech              | `name`, `output`, `inputMatcher`, `burnStages`, `totalBurnTimeTicks`, `fluidProduced?`, `failureChance`, `failureItems`, `requiresRefractoryBlocks`, `fluidLevelAffectsFailureChance`                                |
| `pyrotech:bloomery`                           | Pyrotech              | `name`, `output`, `input`, `burnTimeTicks?`, `experience?`, `failureChance?`, `bloomYieldMin?`, `bloomYieldMax?`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers`, `langKey?`, `bloom?`, `inherit?`            |
| `pyrotech:wither_forge`                       | Pyrotech              | `pyrotech:bloomery` と同じキー                                                                                                                                                                                       |
| `pyrotech:bloomery_anvil`                     | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                                                   |
| `pyrotech:wither_forge_anvil`                 | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                                                   |
| `pyrotech:mechanical_compacting_bin`          | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses`                                                                                                                                                                      |
| `pyrotech:stages`                             | Pyrotech              | `target`, デバイス名; `stages`, ステージ名、または `and`、`or`、`not` のツリー                                                                                                                                       |
| `pyrotech:lists`                              | Pyrotech              | `target`, 8つのリスト名のいずれか; `item`                                                                                                                                                                            |
| `pyrotech:biome_speed`                        | Pyrotech              | `target`, `drying_rack` or `crude_drying_rack`; `biome`; `speed`                                                                                                                                                     |
| `pyrotech:fuel_modifier`                      | Pyrotech              | `target`, `bloomery` or `wither_forge`; `fuel`; `value`                                                                                                                                                              |
| `advancedmortars:mortar`                      | Advanced Mortars      | `types`, `output`, `duration`, `secondaryOutput?`, `secondaryChance?`, `inputs`                                                                                                                                      |
| `advancedrocketry:arc_furnace`                | Advanced Rocketry     | `inputs?`, `fluidInputs?`, `outputs?`, `fluidOutputs?`, `time`, `power`, `outputSize?`                                                                                                                               |
| `advancedrocketry:centrifuge`                 | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:chemical_reactor`           | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:crystallizer`               | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:cutting_machine`            | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:electrolyser`               | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:laser_etcher`               | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:lathe`                      | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:plate_press`                | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:precision_assembler`        | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `advancedrocketry:rolling_machine`            | Advanced Rocketry     | `advancedrocketry:arc_furnace` と同じキー                                                                                                                                                                            |
| `aether:accessory`                            | The Aether            | `item`, `type`                                                                                                                                                                                                       |
| `aether:enchanter`                            | The Aether            | `input`, `output`, `time`                                                                                                                                                                                            |
| `aether:enchanter_fuel`                       | The Aether            | `fuel`, `time`                                                                                                                                                                                                       |
| `aether:freezer`                              | The Aether            | `input`, `output`, `time`                                                                                                                                                                                            |
| `aether:freezer_fuel`                         | The Aether            | `fuel`, `time`                                                                                                                                                                                                       |
| `alchemistry:atomizer`                        | Alchemistry           | `reversible?`, `input`, `output`                                                                                                                                                                                     |
| `alchemistry:combiner`                        | Alchemistry           | `output`, `inputs`, `gamestage?`                                                                                                                                                                                     |
| `alchemistry:dissolver`                       | Alchemistry           | `input`, `reversible?`, `outputs`                                                                                                                                                                                    |
| `alchemistry:electrolyzer`                    | Alchemistry           | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?`                                                                                                                                                       |
| `alchemistry:evaporator`                      | Alchemistry           | `input`, `output`                                                                                                                                                                                                    |
| `alchemistry:liquifier`                       | Alchemistry           | `input`, `output`                                                                                                                                                                                                    |
| `arcanearchives:gem_cutting_table`            | Arcane Archives       | `recipe`（`name`、`result`、`ingredients` を持つオブジェクト。`ingredients` は `stack` を持つオブジェクトのリスト）、アイテムまたは `#ore` 名（任意の `* 数量` 付き）                                                |
| `arcaneworld:ritual_arena`                    | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_command`                  | Arcane World          | `name`, `key`, `commands`, `ingredients`; 追加専用                                                                                                                                                                   |
| `arcaneworld:ritual_create_item`              | Arcane World          | `name`, `key`, `result`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_dragon_breath`            | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                                                         |
| `arcaneworld:ritual_dungeon`                  | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                                                         |
| `arcaneworld:ritual_summon`                   | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                                               |
| `arcaneworld:ritual_time`                     | Arcane World          | `name`, `key`, `time`, `ingredients`                                                                                                                                                                                 |
| `arcaneworld:ritual_weather`                  | Arcane World          | `name`, `key`, `weather`, `ingredients`                                                                                                                                                                              |
| `atum:kiln`                                   | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                                              |
| `atum:kiln_ore`                               | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                                              |
| `atum:quern`                                  | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:quern_ore`                              | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:spinning_wheel`                         | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `atum:spinning_wheel_ore`                     | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                                               |
| `betterwithaddons:drying_box`                 | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:fire_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `betterwithaddons:infuser`                    | Better With Addons    | `recipe`, `spirits`                                                                                                                                                                                                  |
| `betterwithaddons:lure_tree`                  | Better With Addons    | `stack`, `amount`                                                                                                                                                                                                    |
| `betterwithaddons:packing`                    | Better With Addons    | `output`, `jeiOutput?`, `input`; Better With Mods の CondensedOutputs モジュールが必要                                                                                                                               |
| `betterwithaddons:rotting`                    | Better With Addons    | `match`, `time`, `baseName`, `rotted`                                                                                                                                                                                |
| `betterwithaddons:sand_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `betterwithaddons:soaking_box`                | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:spindle`                    | Better With Addons    | `outputs`, `input`, `consumesSpindle`; Better With Mods の CondensedOutputs モジュールが必要                                                                                                                         |
| `betterwithaddons:tatara`                     | Better With Addons    | `input`, `output`                                                                                                                                                                                                    |
| `betterwithaddons:transmutation`              | Better With Addons    | `input`, `spirits`, `output`                                                                                                                                                                                         |
| `betterwithaddons:water_net`                  | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                                          |
| `thebetweenlands:animator`                    | The Betweenlands      | `input`, `fuel`, `life`, `result`                                                                                                                                                                                    |
| `thebetweenlands:compost`                     | The Betweenlands      | `amount`, `time`, `input`                                                                                                                                                                                            |
| `thebetweenlands:crab_pot_bubbler`            | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:crab_pot_silt`               | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:druid_altar`                 | The Betweenlands      | `input1`, `input2`, `input3`, `input4`, `output`                                                                                                                                                                     |
| `thebetweenlands:pestle_mortar`               | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:purifier`                    | The Betweenlands      | `output`, `input`                                                                                                                                                                                                    |
| `thebetweenlands:smoking_rack`                | The Betweenlands      | `output`, `time`, `input`                                                                                                                                                                                            |
| `thebetweenlands:steeping_pot`                | The Betweenlands      | `output`, `fluid`, `input`                                                                                                                                                                                           |
| `quarryplus:workbench`                        | Quarry Plus           | `name`, `output`, `energy`, `inputs`                                                                                                                                                                                 |
| `astralsorcery:light_transmutation_block`     | Astral Sorcery        | `input`, `output`, `inputDisplay`, `outputDisplay?`, `cost`, `constellation?`                                                                                                                                        |
| `astralsorcery:lightwell_nocolor`             | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`                                                                                                                                                     |
| `betterwithaddons:lure_tree_blacklist`        | Better With Addons    | `entity`                                                                                                                                                                                                             |
| `betterwithmods:cauldron`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                                               |
| `betterwithmods:crucible`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                                               |
| `betterwithmods:heat`                         | Better With Mods      | `input`, `heat`                                                                                                                                                                                                      |
| `betterwithmods:hopper`                       | Better With Mods      | `name`, `input`, `output?`, `inWorldItemOutput?`                                                                                                                                                                     |
| `betterwithmods:hopper_filters`               | Better With Mods      | `name`, `filter`, `filtered?`                                                                                                                                                                                        |
| `betterwithmods:kiln`                         | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`                                                                                                                                                                            |
| `betterwithmods:mill`                         | Better With Mods      | `input`, `output`, `sound?`, `ticks?`, `priority?`                                                                                                                                                                   |
| `betterwithmods:saw`                          | Better With Mods      | `input`, `output`                                                                                                                                                                                                    |
| `betterwithmods:turntable`                    | Better With Mods      | `input`, `output?`, `outputBlock?`, `rotations?`                                                                                                                                                                     |
| `bloodmagic:alchemy_array_catalyst`           | Blood Magic           | なし（削除のみ）                                                                                                                                                                                                     |
| `bloodmagic:tranquility_block`                | Blood Magic           | `block`, `tranquility`                                                                                                                                                                                               |
| `enderio:sagmill_grinding`                    | Ender IO              | `input`, `duration`, `chance?`, `power?`, `grinding?`                                                                                                                                                                |
| `forestry:fermenter_ore`                      | Forestry              | `resource`, `fermentationValue?`, `modifier?`, `output`, `liquid?`                                                                                                                                                   |
| `ic2classic:canner_repair`                    | IC2 Classic           | `item`, `meta?`, `input`, `amount?`, `effect`                                                                                                                                                                        |
| `inspirations:anvil_breaking`                 | Inspirations          | 追加なし                                                                                                                                                                                                             |
| `inspirations:anvil_smashing`                 | Inspirations          | `input`, `output`                                                                                                                                                                                                    |
| `inspirations:anvil_smashing_blocks`          | Inspirations          | `input`, `output`                                                                                                                                                                                                    |
| `inspirations:cauldron_brewing`               | Inspirations          | `inputPotion`, `input`, `outputPotion`                                                                                                                                                                               |
| `inspirations:cauldron_dye`                   | Inspirations          | `input`, `dye`, `output`, `levels`                                                                                                                                                                                   |
| `inspirations:cauldron_fill`                  | Inspirations          | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound`                                                                                                                                                       |
| `inspirations:cauldron_mix`                   | Inspirations          | `fluidInput`, `secondFluidInput`, `output`                                                                                                                                                                           |
| `inspirations:cauldron_potion`                | Inspirations          | `input`, `inputPotion`, `output`, `levels`, `boiling?`                                                                                                                                                               |
| `inspirations:cauldron_standard`              | Inspirations          | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound`                                                                                                                                                       |
| `inspirations:cauldron_transform`             | Inspirations          | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`                                                                                                                                                           |
| `integrateddynamics:drying_basin`             | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                                                 |
| `integrateddynamics:mechanical_drying_basin`  | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                                                 |
| `integrateddynamics:mechanical_squeezer`      | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                                                                                                                                |
| `integrateddynamics:squeezer`                 | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`                                                                                                                                                                             |
| `lazyae2:aggregator`                          | LazyAE2               | `inputs`, `output`                                                                                                                                                                                                   |
| `lazyae2:centrifuge`                          | LazyAE2               | `input`, `output`                                                                                                                                                                                                    |
| `lazyae2:energizer`                           | LazyAE2               | `input`, `output`, `energy`                                                                                                                                                                                          |
| `lazyae2:etcher`                              | LazyAE2               | `input`, `top?`, `bottom?`, `output`                                                                                                                                                                                 |
| `lightningcraft:crusher`                      | LightningCraft        | `input`, `output`                                                                                                                                                                                                    |
| `lightningcraft:infusion`                     | LightningCraft        | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?`                                                                                                                                                               |
| `lightningcraft:transformation`               | LightningCraft        | `inputs`, `output`                                                                                                                                                                                                   |
| `magneticraft:crushing_table`                 | Magneticraft          | `input`, `output`                                                                                                                                                                                                    |
| `magneticraft:gasification_unit`              | Magneticraft          | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`                                                                                                                                                    |
| `magneticraft:grinder`                        | Magneticraft          | `input`, `output`, `secondary?`, `chance?`, `ticks`                                                                                                                                                                  |
| `magneticraft:hydraulic_press`                | Magneticraft          | `input`, `output`, `ticks`, `mode?`                                                                                                                                                                                  |
| `magneticraft:oil_heater`                     | Magneticraft          | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                                                                                                                                                           |
| `magneticraft:refinery`                       | Magneticraft          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration`                                                                                                                                            |
| `magneticraft:sieve`                          | Magneticraft          | `input`, `outputs`, `duration`                                                                                                                                                                                       |
| `magneticraft:sluice_box`                     | Magneticraft          | `input`, `outputs`                                                                                                                                                                                                   |
| `magneticraft:thermopile`                     | Magneticraft          | `state`, `temperature?`, `conductivity?`                                                                                                                                                                             |
| `mysticalagriculture:reprocessor`             | Mystical Agriculture  | `output`, `input`                                                                                                                                                                                                    |
| `naturesaura:altar`                           | Nature's Aura         | `name?`, `input`, `output`, `catalyst?`, `aura`, `time`                                                                                                                                                              |
| `naturesaura:offering`                        | Nature's Aura         | `name?`, `input`, `catalyst`, `output`                                                                                                                                                                               |
| `naturesaura:ritual`                          | Nature's Aura         | `name?`, `sapling`, `output`, `time`, `input`                                                                                                                                                                        |
| `naturesaura:spawning`                        | Nature's Aura         | `name?`, `entity`, `aura`, `time`, `input`                                                                                                                                                                           |
| `pneumaticcraft:amadron_periodic`             | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                                                 |
| `pneumaticcraft:amadron_static`               | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                                                 |
| `pneumaticcraft:assembly_drill`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:assembly_laser`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:explosion`                    | PneumaticCraft        | `input`, `output`, `loss_rate?`                                                                                                                                                                                      |
| `pneumaticcraft:heat_frame_cooling`           | PneumaticCraft        | `input`, `output`                                                                                                                                                                                                    |
| `pneumaticcraft:liquid_fuel`                  | PneumaticCraft        | `fluid_input`, `pressure`                                                                                                                                                                                            |
| `pneumaticcraft:plastic_mixer`                | PneumaticCraft        | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?`                                                                                                        |
| `pneumaticcraft:pressure_chamber`             | PneumaticCraft        | `inputs`, `pressure`, `outputs`                                                                                                                                                                                      |
| `pneumaticcraft:refinery`                     | PneumaticCraft        | `temperature?`, `input`, `outputs`                                                                                                                                                                                   |
| `pneumaticcraft:thermopneumatic`              | PneumaticCraft        | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                                                                                                                        |
| `pneumaticcraft:xp_fluid`                     | PneumaticCraft        | `fluid_input`, `ratio`                                                                                                                                                                                               |
| `primaltech:clay_kiln`                        | Primal Tech           | `input`, `output`, `cookTime?`                                                                                                                                                                                       |
| `primaltech:stone_anvil`                      | Primal Tech           | `input`, `output`                                                                                                                                                                                                    |
| `primaltech:water_saw`                        | Primal Tech           | `input`, `output`, `choppingTime?`                                                                                                                                                                                   |
| `primaltech:wooden_basin`                     | Primal Tech           | `inputs`, `fluid`, `amount?`, `output`                                                                                                                                                                               |
| `prodigytech:atomic_reshaper`                 | ProdigyTech           | `input`, `outputs`, `weights?`, `time?`, `primordium`                                                                                                                                                                |
| `prodigytech:dampener`                        | ProdigyTech           | `input`, `power`                                                                                                                                                                                                     |
| `prodigytech:explosion_furnace`               | ProdigyTech           | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?`                                                                                                                                                         |
| `prodigytech:explosive`                       | ProdigyTech           | `input`, `power`                                                                                                                                                                                                     |
| `prodigytech:heat_sawmill`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                                                  |
| `prodigytech:magnetic_reassembler`            | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                                           |
| `prodigytech:ore_refinery`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                                                  |
| `prodigytech:primordialis_reactor`            | ProdigyTech           | `input`                                                                                                                                                                                                              |
| `prodigytech:rotary_grinder`                  | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                                           |
| `prodigytech:solderer`                        | ProdigyTech           | `pattern`, `input?`, `output`, `gold`, `time?`                                                                                                                                                                       |
| `prodigytech:zorra_bow`                       | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                                               |
| `prodigytech:zorra_sword`                     | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                                               |
| `projecte:entity_randomizer_mobs`             | ProjectE              | `entity`                                                                                                                                                                                                             |
| `projecte:entity_randomizer_peacefuls`        | ProjectE              | `entity`                                                                                                                                                                                                             |
| `projecte:world_transmutation`                | ProjectE              | `input`, `output`, `alt?`                                                                                                                                                                                            |
| `randomthings:anvil`                          | Random Things         | `first`, `second`, `output`, `cost`                                                                                                                                                                                  |
| `randomthings:imbuing`                        | Random Things         | `main`, `inputs`, `output`                                                                                                                                                                                           |
| `roots:animal_harvest`                        | Roots                 | `name?`, `entity`                                                                                                                                                                                                    |
| `roots:animal_harvest_fish`                   | Roots                 | `name?`, `output`, `weight`                                                                                                                                                                                          |
| `roots:bark_carving`                          | Roots                 | `name?`, `input`, `output`                                                                                                                                                                                           |
| `roots:chrysopoeia`                           | Roots                 | `name?`, `input`, `output`                                                                                                                                                                                           |
| `roots:fey_crafter`                           | Roots                 | `name?`, `output`, `xp?`, `inputs`                                                                                                                                                                                   |
| `roots:flower_generation`                     | Roots                 | `name?`, `flower`, `allowedSoils?`                                                                                                                                                                                   |
| `roots:life_essence`                          | Roots                 | `entity`                                                                                                                                                                                                             |
| `roots:modifiers`                             | Roots                 | `modifier?`, `spell?`, `disable_all?`                                                                                                                                                                                |
| `roots:mortar`                                | Roots                 | `name?`, `output`, `inputs`, `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?`, `generate?`                                                                                                                 |
| `roots:moss`                                  | Roots                 | `input`, `output`                                                                                                                                                                                                    |
| `roots:pacifist`                              | Roots                 | `name?`, `entity`                                                                                                                                                                                                    |
| `roots:pyre`                                  | Roots                 | `name?`, `output`, `xp?`, `inputs`, `burnTime?`                                                                                                                                                                      |
| `roots:rituals`                               | Roots                 | `ritual?`, `recipe?`, `disabled?`, `properties?`, `disable_all?`                                                                                                                                                     |
| `roots:runic_shear_block`                     | Roots                 | `name?`, `state`, `replacement`, `output`, `display?`                                                                                                                                                                |
| `roots:runic_shear_entity`                    | Roots                 | `name?`, `entity`, `output`, `cooldown?`                                                                                                                                                                             |
| `roots:spells`                                | Roots                 | `spell?`, `recipe?`, `disabled?`, `properties?`, `sound?`, `costs?`, `clear_costs?`, `disable_all?`                                                                                                                  |
| `roots:summon_creature`                       | Roots                 | `name?`, `entity`, `inputs`                                                                                                                                                                                          |
| `roots:transmutation`                         | Roots                 | `name?`, `start`, `state?`, `output?`, `condition?`                                                                                                                                                                  |
| `rustic:alchemy`                              | Rustic                | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?`                                                                                                                    |
| `rustic:brewing_barrel`                       | Rustic                | `output`, `input`                                                                                                                                                                                                    |
| `rustic:crushing_tub`                         | Rustic                | `input`, `fluid`, `amount`, `byproduct?`                                                                                                                                                                             |
| `rustic:evaporating_basin`                    | Rustic                | `fluid`, `amount`, `output`, `time?`                                                                                                                                                                                 |
| `silentgems:chaos_altar`                      | Silent's Gems         | `output`, `cost`, `catalyst?`, `input`                                                                                                                                                                               |
| `tcomplement:high_oven`                       | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                                                 |
| `tcomplement:high_oven_fuel`                  | Tinkers' Complement   | `input`, `time?`, `rate?`                                                                                                                                                                                            |
| `tcomplement:high_oven_heating`               | Tinkers' Complement   | `input`, `output`, `temperature?`, `time?`                                                                                                                                                                           |
| `tcomplement:high_oven_mixing`                | Tinkers' Complement   | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?`                                         |
| `tcomplement:melter`                          | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                                                 |
| `tcomplement:melter_blacklist`                | Tinkers' Complement   | `input`                                                                                                                                                                                                              |
| `techreborn:alloy_smelter`                    | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:assembling_machine`               | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:blast_furnace`                    | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                                                                                                                                |
| `techreborn:centrifuge`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:chemical_reactor`                 | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:compressor`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:distillation_tower`               | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                                   |
| `techreborn:extractor`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:fluid_replicator`                 | Tech Reborn           | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                                                                                                                        |
| `techreborn:fuel_diesel_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_gas_turbine`                 | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_plasma_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_semi_fluid_generator`        | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fuel_thermal_generator`           | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                                                    |
| `techreborn:fusion_reactor`                   | Tech Reborn           | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                                                                                                                            |
| `techreborn:grinder`                          | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:implosion_compressor`             | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                                               |
| `techreborn:industrial_electrolyzer`          | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                                   |
| `techreborn:industrial_grinder`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                     |
| `techreborn:industrial_sawmill`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                                                     |
| `techreborn:plate_bending_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:rolling_machine`                  | Tech Reborn           | `pattern?`, `key?`, `ingredients?`, `output`, `mirrored?`                                                                                                                                                            |
| `techreborn:scrapbox`                         | Tech Reborn           | `output`, `time?`, `perTick?`                                                                                                                                                                                        |
| `techreborn:solid_canning_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `techreborn:vacuum_freezer`                   | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                                               |
| `techreborn:wire_mill`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                                                 |
| `thaumcraft:arcane_shaped`                    | Thaumcraft            | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                                                      |
| `thaumcraft:arcane_shapeless`                 | Thaumcraft            | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                                                                            |
| `thaumcraft:aspect`                           | Thaumcraft            | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                                                                                                                               |
| `thaumcraft:crucible`                         | Thaumcraft            | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                                                                                                                                |
| `thaumcraft:dust_trigger_block`               | Thaumcraft            | `research`, `block`, `output`                                                                                                                                                                                        |
| `thaumcraft:dust_trigger_ore`                 | Thaumcraft            | `research`, `ore`, `output`                                                                                                                                                                                          |
| `thaumcraft:entity_aspects`                   | Thaumcraft            | `entity`, `strip?`, `aspects?`                                                                                                                                                                                       |
| `thaumcraft:infusion`                         | Thaumcraft            | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                                                                                                                                         |
| `thaumcraft:loot_bag_common`                  | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:loot_bag_rare`                    | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:loot_bag_uncommon`                | Thaumcraft            | `item`, `weight`                                                                                                                                                                                                     |
| `thaumcraft:object_aspects`                   | Thaumcraft            | `object`, `strip?`, `aspects?`                                                                                                                                                                                       |
| `thaumcraft:research_category`                | Thaumcraft            | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                                                                                                                                 |
| `thaumcraft:scannable`                        | Thaumcraft            | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?`                                                                                                              |
| `thaumcraft:smelting_bonus`                   | Thaumcraft            | `input`, `output`, `chance?`                                                                                                                                                                                         |
| `thaumcraft:warp`                             | Thaumcraft            | `item`, `amount`                                                                                                                                                                                                     |
| `theaurorian:moonlight_forge`                 | The Aurorian          | `input1`, `input2`, `output`                                                                                                                                                                                         |
| `theaurorian:scrapper`                        | The Aurorian          | `input`, `output`                                                                                                                                                                                                    |
| `thebetweenlands:steeping_pot_accepted`       | The Betweenlands      | `stack`                                                                                                                                                                                                              |
| `thebetweenlands:steeping_pot_fluid`          | The Betweenlands      | `fluidOutput`, `meta?`, `fluid`, `input`                                                                                                                                                                             |
| `thermalexpansion:arcana`                     | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:bio_fuel`                   | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:brewer`                     | Thermal Expansion     | `energy?`, `input`, `inputFluid`, `outputFluid`                                                                                                                                                                      |
| `thermalexpansion:centrifuge`                 | Thermal Expansion     | `energy?`, `input`, `output`, `chance`, `fluid?`                                                                                                                                                                     |
| `thermalexpansion:centrifuge_mobs`            | Thermal Expansion     | `entity`, `xp?`, `energy?`, `output`, `chance`, `fluid?`, or `input`, `output`, `chance`, `energy?`, `fluid?`                                                                                                        |
| `thermalexpansion:charger`                    | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:compactor_all`              | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_coin`             | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_gear`             | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:compactor_plate`            | Thermal Expansion     | `input`, `output`, `energy?`, `mode?`                                                                                                                                                                                |
| `thermalexpansion:crucible`                   | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:enchanter`                  | Thermal Expansion     | `energy?`, `primaryInput`, `secondaryInput`, `output`, `experience?`, `type?`                                                                                                                                        |
| `thermalexpansion:factorizer`                 | Thermal Expansion     | `input`, `output`, `reverse?`                                                                                                                                                                                        |
| `thermalexpansion:factorizer_reverse`         | Thermal Expansion     | `input`, `output`, `reverse?`                                                                                                                                                                                        |
| `thermalexpansion:fertilizer`                 | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:flux`                       | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:food`                       | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:fossil_fuel`                | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:furnace`                    | Thermal Expansion     | `energy?`, `input`, `output`                                                                                                                                                                                         |
| `thermalexpansion:furnace_pyrolysis`          | Thermal Expansion     | `energy?`, `input`, `output`, `creosote?`                                                                                                                                                                            |
| `thermalexpansion:insolator`                  | Thermal Expansion     | `energy?`, `primary`, `secondary`, `output`, `water?`, `byproduct?`, `chance?`, `type?`                                                                                                                              |
| `thermalexpansion:pulverizer`                 | Thermal Expansion     | `energy?`, `input`, `output`, `secondary?`, `chance?`                                                                                                                                                                |
| `thermalexpansion:reactant`                   | Thermal Expansion     | `reactant`, `fluid`, `energy?`                                                                                                                                                                                       |
| `thermalexpansion:reactant_elemental`         | Thermal Expansion     | `reactant`, `fluid`, `energy`                                                                                                                                                                                        |
| `thermalexpansion:reactant_fluid_elemental`   | Thermal Expansion     | `input`                                                                                                                                                                                                              |
| `thermalexpansion:refinery`                   | Thermal Expansion     | `energy?`, `input`, `output`, `item?`, `chance?`                                                                                                                                                                     |
| `thermalexpansion:refinery_potion`            | Thermal Expansion     | `energy?`, `input`, `output`, `item?`, `chance?`                                                                                                                                                                     |
| `thermalexpansion:sawmill`                    | Thermal Expansion     | `energy?`, `input`, `output`, `secondary?`, `chance?`                                                                                                                                                                |
| `thermalexpansion:smelter`                    | Thermal Expansion     | `energy?`, `primaryInput`, `secondaryInput`, `primaryOutput`, `secondaryOutput?`, `secondaryChance?`                                                                                                                 |
| `thermalexpansion:transposer_extract`         | Thermal Expansion     | `energy?`, `input`, `output?`, `fluid`, `chance?`, `reversible?`                                                                                                                                                     |
| `thermalexpansion:transposer_fill`            | Thermal Expansion     | `energy?`, `input`, `output?`, `fluid`, `chance?`, `reversible?`                                                                                                                                                     |
| `woot:anvil`                                  | Woot                  | `output`, `base`, `inputs`, `preserveBase?`                                                                                                                                                                          |
| `woot:drops`                                  | Woot                  | `name`, `tag?`, `output`, `chance`, `size`                                                                                                                                                                           |
| `woot:mob_config`                             | Woot                  | `name`, `tag?`, `value`, `key`                                                                                                                                                                                       |
| `woot:policy`                                 | Woot                  | `list`, `value`, `tag?`                                                                                                                                                                                              |
| `woot:spawning`                               | Woot                  | `name`, `tag?`, `items?`, `fluids?`                                                                                                                                                                                  |

bloomery と wither forge のレシピには、同じ `name` を持つ2つ目のエントリーを `pyrotech:bloomery_anvil` か `pyrotech:wither_forge_anvil` に入れる必要があります。入れなければ、ブルームを金床で叩けません。取り除くときは両方のブリッジから取り除いてください。`inherit: true` の bloomery のエントリーは、wither forge のレシピとその金床のレシピも追加します。そうでなければ何もコピーされません。`fluidProduced` と `langKey` は常に書きます。流体かテキストを書くか、なければ `null` を書きます（`langKey` を `null` にすると、キーは入力から取られます）。Worktable のブリッジは道具なしでレシピを追加します。また、`mirrored: false` は、シェイプのレシピが左右反転した形に一致しないようにします。

`inherit` の項目は、設定しないかぎり `false` で、次の段階のテーブルにもレシピを追加します。これは CraftTweaker の `inherit` と同じです。コピーの名前は `<namespace>:<source machine>/<name>` の形になるので、乾燥棚のレシピ `rdpl:x` は、石のかまどでは `rdpl:drying_rack/x`、レンガのかまどでは `rdpl:stone_oven/drying_rack/x` になります。花崗岩の金床のレシピだけが（アイアンクラッドとオブシディアンへ）渡され、アイアンクラッドのレシピはオブシディアンへだけ渡されます。bloomery のレシピは、Pyrotech の設定にある叩く回数を使った wither forge の金床のレシピも得ます。チョッピングブロックのレシピは、刃の段階ごとに1つずつ、計4つの石の製材機のレシピになります。名前は `pyrotech:chopping_block/<name>_tier_0` から `_tier_3` で、それぞれレンガの製材機にもコピーされます。同じパスのチョッピングブロックのレシピを2つのパックが追加すると衝突します。その段階の Pyrotech モジュールがオフなら、その段階は飛ばされます。

`ic2:` のブリッジは実験版の IndustrialCraft 2 でだけ、`ic2classic:` のブリッジは IndustrialCraft 2 Classic でだけ読み込まれます。どちらも MODのID `ic2` を使い、各ブリッジは自分のビルドにしかないクラスを指定するためです（[パックのオプション](02-how-packs-work.md#パックのオプション) を参照）。`ic2:scrapbox_drops` のスクラップボックスの中身にはリフレッシュがなく、削除した後も残りの中身は古い確率の範囲を保ちます。`extrautils2:furnace` の組み込みのレシピはバニラの製錬を映したものなので、そのブリッジでの `remove` は一致しません。それらはバニラの製錬で削除し、このブリッジはかまど専用のレシピを追加するときだけ使ってください。

### 対象外

*レシピブリッジ*

これらの機械にはブリッジがありません。理由は次のとおりです。

| 系統                                                                                                       | ブリッジがない理由                                                                                              |
| ---------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| Immersive Engineering の電線とクラフトテーブルのレシピ                                                     | バニラのクラフトレジストリにあるため、ブリッジは不要                                                            |
| Mekanism の環境ガス                                                                                        | 入力はディメンションIDなので、アイテムもガスも指定できない                                                      |
| IndustrialCraft 2 のリサイクラーのレシピ                                                                   | 機械はレシピを持たず、ブリッジのある2つの一覧だけを持つ                                                         |
| IndustrialCraft 2 の流体容器の空化と充填                                                                   | IndustrialCraft 2 にはそれらの保存先がなく、機械が計算する                                                      |
| IndustrialCraft 2 のかまど                                                                                 | バニラのかまどのレシピを読むため、ブリッジは不要                                                                |
| IndustrialCraft 2 の上級クラフト                                                                           | バニラのクラフトレジストリにあるクラフトテーブルのレシピのため                                                  |
| IndustrialCraft 2 Classic のかまど                                                                         | バニラのかまどのレシピを読むため、ブリッジは不要                                                                |
| IndustrialCraft 2 Classic の上級クラフト                                                                   | バニラのクラフトレジストリにあるクラフトテーブルのレシピのため                                                  |
| IndustrialCraft 2 Classic の新しい缶詰の効果                                                               | 効果はコードのため、ブリッジは既存の効果 ID をアイテムに与えることしかできません                                |
| IndustrialCraft 2 Classic の鉱石とテレポーターのレジストリ                                                 | スキャナーの値の表とタイルクラスの一覧で、機械のレシピではない                                                  |
| Ender IO のエンチャンターのカスタム本とラピス                                                              | レシピは決まった本とラピスを確認するもので、RDPL にはそれを変えるためのコンパイル済みの Ender IO のクラスがない |
| Extra Utilities 2 のかまど、サバイバリスト、オーバークロック                                               | Forge の燃料ハンドラーで変わるバニラの燃焼時間を使うため                                                        |
| Extra Utilities 2 のポーション、エンチャント、料理の発電機                                                 | それぞれスタックから出力を計算するため、一覧になるものがない                                                    |
| Ice and Fire の雷の鍛造炉                                                                                  | Ice and Fire 1.12.2 にはそのレシピ一覧がない                                                                    |
| Arcane World のカスタム儀式                                                                                | 儀式はデータではなくコードである                                                                                |
| Industrial Foregoing のストロー                                                                            | 各ストローのハンドラーはコードである                                                                            |
| Roots の修飾子のコスト                                                                                     | コストは平らなJSON形式を持たないCostTypeオブジェクトである                                                      |
| Botania Lexicon の知識の種類の名前                                                                         | 名前は、パックの言語ファイルが設定するクライアントの言語キー `botania.knowledge.<id>` である                    |
| 記録を持たない ModTweaker の Lexicon のページの種類（Botania Lexicon の `addPageCrafting` 形式の補助関数） | `botania:lexicon_page` で既に対応しており、個別のブリッジはない                                                 |
| CraftTweaker の `consumeCenter`、`consumeEdge`、`consumeCorner`                                            | 置き換えに `minecraft:air` を与えると同じになる                                                                 |
| GroovyScript のクロージャー：Roots の `functionMap`、Roots の述語、スクリプトで組み立てるワールド条件      | クロージャーはコードであり、リスト、ステート、`above`/`below` の形式で、データで表せる内容はカバーされます      |
| JEI の `add_ingredients` で、JEI が登録していないガスやアスペクトなどの種類                                | テキストからそのような材料を組み立てる汎用の方法はありません。`hide_ingredients` はすべての種類を扱えます       |

### ブリッジのログ行

*レシピブリッジ*

各行は、それが指すファイルまたはブリッジを名指しします。ほとんどは、その行が挙げたエントリー、呼び出し、またはブリッジをRDPLが無視したことを意味します。info と付いた行は情報のみです。

| ログの行                                                                                                                                | 意味                                                                                                                                                                    |
| --------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Recipe bridge <id> needs an id like ie:crusher, ignoring it`                                                                           | ブリッジファイルに `id` がない                                                                                                                                          |
| `<file> needs class, add and list, ignoring it`                                                                                         | ブリッジファイルに必須の3つのキーのいずれかがない                                                                                                                       |
| `<file> sets machine without an adapter, ignoring it`                                                                                   | `adapter` なしで `machine` キーが指定されている                                                                                                                         |
| `<file> sets adapter with class, add, list, refresh or inherit, ignoring it`                                                            | `adapter` のブリッジが `class`、`add`、`list`、`refresh`、`inherit` も指定している                                                                                      |
| `<file> names the adapter <name>, which this RDPL does not have or whose mod is not loaded, ignoring it`                                | 指定されたアダプターの名前が不明か、そのMODが読み込まれていない                                                                                                         |
| `<file> names an adapter and needs machine, ignoring it`                                                                                | `adapter` のブリッジに `machine` がない                                                                                                                                 |
| `The enderio_xml adapter has no machine <machine>, it knows <list>`                                                                     | `machine` が `alloying`、`sagmilling`、`enchanting`、`slicing`、`fermenting`、`grinding`、`soulbinding`、`tanking`、`fuel`、`coolant` のいずれでもない                  |
| `Recipe bridge machine <machine> (enderio_xml): could not <what>: <cause>`                                                              | Ender IO がリスト、削除、または追加したレシピを拒否した。そのエントリーはスキップされます                                                                               |
| `Machine recipes <file>: <reason>, skipping it`                                                                                         | `enderio_xml` のエントリーの個数が誤っている、アイテムやエンチャントが不明、鉱石名が空、または chance が不正                                                            |
| `Recipe bridge <id>: the class <class> was not found, ignoring it`                                                                      | `class` が読み込まれたModにない                                                                                                                                         |
| `Recipe bridge <id>: the class <class> cannot be used on this side, it needs <mod>`                                                     | クラスには、この側にないModが必要                                                                                                                                       |
| `<file> needs list.field, ignoring it`                                                                                                  | `list` に `field` がない                                                                                                                                                |
| `<file>: <part> needs exactly one of method and new, ignoring it`                                                                       | 呼び出しが `method` と `new` の両方、またはどちらも挙げていない                                                                                                         |
| `<file>: then needs a method, ignoring the bridge's <part>`                                                                             | `then` のエントリーに `method` がない、または `new` がある                                                                                                              |
| `<file>: argument <n> '<text>' is not name:kind, ignoring the bridge's <part>`                                                          | `args` のエントリーが `name:kind` ではない                                                                                                                              |
| `<file>: <arg> is <value>, which is not <kind>, skipping it`                                                                            | 機械のエントリーの値が引数の種類に合わない                                                                                                                              |
| `Recipe bridge <id>: adding entry <n> of <file> failed: <message>`                                                                      | そのエントリーを追加中に add の呼び出しが例外を投げた                                                                                                                   |
| `Recipe bridge <id>: refresh failed: <message>`                                                                                         | `refresh` の呼び出しが例外を投げた                                                                                                                                      |
| `Recipe bridge <id>: list path <field> stops at <get> (no such method), ignoring it`                                                    | フィールドに `get` メソッドがない                                                                                                                                       |
| `Recipe bridge <id>: list.field resolves to <class>, which is not a List, Map, Multimap or array, ignoring it`                          | フィールドが、RDPL が読めない種類の一覧である                                                                                                                           |
| `Recipe bridge <id>: a map store with new needs list.key, ignoring it`                                                                  | `new` で追加するマップの保存先に `key` がない                                                                                                                           |
| `Recipe bridge <id>: an array store cannot grow, ignoring the add`                                                                      | 配列の保存先がいっぱいで、追加はスキップされる                                                                                                                          |
| `Recipe bridge <id>: an array store cannot shrink, ignoring the removal`                                                                | 削除すると配列の保存先が縮んでしまう                                                                                                                                    |
| `Recipe bridge <id>: cannot read <class> at <path>, so it is never matched`                                                             | エントリーの入力または出力のパスが読めないため、一致しない                                                                                                              |
| `<file> has a remove object with no usable input or output text, ignoring it`                                                           | `remove` のオブジェクトに、一致に使えるテキストがない                                                                                                                   |
| `Machine recipes <file> needs a bridge id like ie:crusher, ignoring it`                                                                 | `machine_recipes` ファイルに `bridge` がない                                                                                                                            |
| `Machine recipes <file> skipped, bridge <id> needs <mod>`                                                                               | 情報のみ: ブリッジの `requires` のModがない                                                                                                                             |
| `Machine recipes <file> name the bridge <id>, which no pack or loaded mod provides, ignoring it`                                        | そのブリッジを提供するパックも読み込まれたModもない                                                                                                                     |
| `Machine recipes <file>: a remove entry names no input, output or shape, skipping it`                                                   | `remove` のエントリーが `input` も `output` も `shape` も挙げていない                                                                                                   |
| `Recipe bridge <id> in <file> is already defined by <file>, ignoring it`                                                                | 2つのパックが同じブリッジIDを定義している                                                                                                                               |
| `Parsing error in shipped recipe bridge <id>, ignoring it: <message>`                                                                   | RDPL に同梱されたブリッジファイルが解析できない                                                                                                                         |
| `Could not read the recipe bridges shipped with RDPL: <message>`                                                                        | 同梱のブリッジを読めなかった                                                                                                                                            |
| `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`                                      | 情報のみ: 入れ替えが、ブリッジのエントリーの鉱石名を変えずに残した                                                                                                      |
| `Recipe bridge <id>: list.by key needs list.field to resolve to a Map, but it resolves to <class>, ignoring it`                         | `list.by` が設定されているが、フィールドがマップに解決されない                                                                                                          |
| `Recipe bridge <id>: list.kind forge_registry needs list.field to resolve to a Forge registry, but it resolves to <class>, ignoring it` | `list.kind` が設定されているが、フィールドが Forge レジストリーに解決されない                                                                                           |
| `Recipe bridge <id>: the Forge registry has no names, ids and owners tables this RDPL can edit, ignoring it`                            | レジストリーの内部のテーブルが見つからず、編集できない                                                                                                                  |
| `Recipe bridge <id>: registering <entry> in the Forge registry failed: <message>`                                                       | 追加されたオブジェクトが、レジストリーに拒否された                                                                                                                      |
| `Recipe bridge <id>: putting <name> back into the Forge registry failed: <message>`                                                     | リロードで、取り除かれたレジストリーのエントリーを戻せなかった                                                                                                          |
| `Recipe bridge <id>: list.sort needs a List store, ignoring it`                                                                         | `list.sort` が、リストではない保存先に設定されている                                                                                                                    |
| `Recipe bridge <id>: list.sort path <path> does not give a number on <class>, ignoring the sort`                                        | 並べ替えのパスが数値ではないものに行き着くため、順序はそのまま                                                                                                          |
| `Recipe bridge list.entries class <class> was not found, reading every entry`                                                           | `entries` のクラスが読み込まれていないため、ブリッジは保存先のすべてのエントリーを読みます                                                                              |
| `<file> sets list.by with list.kind, ignoring it`                                                                                       | `list` が `by` と `kind` の両方を設定している                                                                                                                           |
| `<file> sets refresh_with without refresh, ignoring it`                                                                                 | 持っていない refresh の呼び出しに値を渡そうとしている                                                                                                                   |
| `Machine recipes <file>: remove all does not work on the adapter bridge <id>, ignoring it`                                              | アダプターのあるブリッジで `{ "all": true }` が使われた                                                                                                                 |
| `The <adapter> adapter has no machine <machine>, it knows [<list>]`                                                                     | `appliedenergistics2_native`、`chisel_native`、`draconicevolution_native`、`industrialforegoing_native`、`ic2classic_native`、`extrautils2_native` で、`machine` が不明 |
| `Recipe bridge machine <machine> (<adapter>): could not <what>: <cause>`                                                                | `enderio_xml` と同じ行で、どのアダプターでも、MODが拒否したか呼び出しが失敗したときに書かれる                                                                           |
| `<where>: <why>, skipping it`                                                                                                           | Applied Energistics 2、Chisel、Draconic Evolution、Industrial Foregoing のアダプターの項目が拒否された。重複や不正な高さなど                                            |
| `Tinkers material in <file> needs a lowercase id with no spaces, got '<id>', skipping it`                                               | `tinker_materials` のエントリーの `id` が不正                                                                                                                           |
| `Tinkers material <id> in <file> already exists, skipping it`                                                                           | Tinkers がすでに同じIDの素材を持っている                                                                                                                                |
| `Tinkers material <id> in <file> names the fluid <fluid>, which is not registered, skipping the material`                               | 素材の `fluid` が登録されていない流体                                                                                                                                   |
| `Tinkers refused material <id> from <file>, see the Tinkers log`                                                                        | Tinkers が素材を受け付けなかった                                                                                                                                        |
| `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`                                                   | `traits` の名前が Tinkers の特性ではない。ほかの特性はそのまま適用される                                                                                                |
| `Mekanism infusion type in <file> needs a name and a texture, skipping it`                                                              | `infusion_types` のエントリーに `name` か `texture` がない                                                                                                              |
| `Mekanism infusion type <name> in <file> already exists, skipping it`                                                                   | Mekanism がすでに同じ名前の種類を持っている                                                                                                                             |
| `Mekanism infusion type <name> in <file>: could not register it: <cause>`                                                               | Mekanism が種類を受け付けなかった                                                                                                                                       |
| `Mekanism infusion type <name> in <file> has an item without a known item or an amount of 1 or more, skipping it`                       | `items` のエントリーに不明なアイテムか不正な `amount` がある。種類自体は登録される                                                                                      |
| `Mekanism infusion types: Mekanism has no class <class>, so no infusion type is registered`                                             | この側の Mekanism に注入 API のクラスがない                                                                                                                             |

## フォルダー一覧

*リファレンス*

すべてのフォルダーの完全なパスと、それを説明するセクションへのリンクは、[ファイルの置き場所](01-getting-started.md#ファイルの置き場所)にあります。

## コマンド

*リファレンス*

### 独自のコマンド

*コマンド*

`/rdpl`はお使いのマシン上で動作し、操作の対象はすべて自分のものなので、権限は必要ありません。リロードは、自分のフォルダーを再スキャンし、[プロパティのオーバーライド](03-blocks-and-items-2.md#プロパティのオーバーライド)を自分のブロックとアイテムのコピーに再適用し、自分のリソースを更新します。サーバーには作用しないため、サーバー側のコピーのリロードには、代わりに`/rdplserver reload`を使います。シングルプレイでは両者は同じマシンなので、`/rdpl reload`は、バニラのリロードと同様に、統合サーバーのルートテーブル、進捗、ファンクションもリロードします。サーバーがこのModを導入しているかどうかに関係なく、どのサーバーでも動作します。

| コマンド                                                                                      | レベル           | 説明                                                                                                                                                                                                                  |
| --------------------------------------------------------------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | なし             | ロードされているすべてのパック、その優先順位、および含まれる内容。パックをクリックすると、その中のファイルを調べられます                                                                                              |
| `/rdpl which <namespace:path>`                                                                | なし             | 指定したファイルを提供しているパックと、それによって隠されているパック                                                                                                                                                |
| `/rdpl reload`                                                                                | なし             | フォルダーを再スキャンし、独自のプロパティ上書きを再適用して、自分のリソースを更新します。サーバーには届かないため、サーバー側のコピーは `/rdplserver reload` で再読み込みします。レシピは再起動が必要です            |
| `/rdpl reload <group>`                                                                        | なし             | `textures`、`models`、`languages`、`sounds`、`shaders`のうち、1種類だけをリロードします                                                                                                                               |
| `/rdpl unused`                                                                                | なし             | パックにあるファイルのうち、まだ何からも要求されていないもの。たいていはパスの誤字です                                                                                                                                |
| `/rdpl config unused`                                                                         | なし             | `rdploader/config`にある、導入済みのどのパックももう定義していないオプションファイル                                                                                                                                  |
| `/rdpl config prune`                                                                          | なし             | それらのファイルを削除します                                                                                                                                                                                          |
| `/rdpl pixelmap <namespace:path>`                                                             | なし             | [ピクセルマップ](03-blocks-and-items-1.md#ピクセルマップで書くテクスチャ)が、1文字ずつどのように変換されたか                                                                                                          |
| `/rdpl biome list`                                                                            | なし             | 生成可能なすべてのバイオームと、そのID                                                                                                                                                                                |
| `/rdpl biome list all`                                                                        | なし             | 同じ内容に、何も生成できないバイオームも含めたもの                                                                                                                                                                    |
| `/rdpl biome here`                                                                            | なし             | 現在立っているバイオーム                                                                                                                                                                                              |
| `/rdpl dumpregistry`                                                                          | サーバー側の設定 | リンクされています。すべてのブロックとアイテムのIDを、メタ値とデフォルトのNBTとともにサーバーのフォルダーの`rdpl-registry.txt`に書き出します                                                                          |
| `/rdpl biome find <name>`                                                                     | サーバー側の設定 | リンクされています。シード値を知っている唯一の側である`/rdplserver biome find`に渡されます                                                                                                                            |
| `/rdpl team`                                                                                  | なし             | パックが編成したサイド、それぞれの色、自分がどのサイドにいるか、各サイドのリーダー                                                                                                                                    |
| `/rdpl team join [name]`                                                                      | なし             | サイドに参加します。パックが開放しているサイドだけが選べます。モブのサイドには歩いて入ることはできません。名前を省略すると、`balance`でプレイヤーを受け入れるサイドのうち、最もプレイヤーが少ないサイドに入れられます |
| `/rdpl team leave`                                                                            | なし             | 所属しているサイドを抜けます                                                                                                                                                                                          |
| `/rdpl team vote <player>`                                                                    | なし             | パックが投票でリーダーを選ぶ場合に、自分のサイドのリーダーに投票します。同票の場合は、誰もリーダーになりません                                                                                                        |
| `/rdpl team claim`                                                                            | なし             | パックがリーダーの立候補を認めていて、サイドにまだリーダーがいない場合に、自分のサイドのリーダーになります                                                                                                            |
| `/rdpl round start`                                                                           | なし             | パックがロビーで待機させている場合(`opens.by`)に、ラウンドを開始します。サイドのリーダーかオペレーター向けです                                                                                                        |
| `/rdpl round reset`                                                                           | なし             | 進行中のラウンドをリセットするか、パックの`reset`が許す場合は投票を呼びかけます。サイドのリーダー、投票を呼びかけられるサイドに属するプレイヤー、またはオペレーター向けです                                           |
| `/rdpl round vote yes`、`no`                                                                  | なし             | ラウンドをリセットする進行中の投票に投票します。サイドに属するプレイヤー向けです                                                                                                                                      |
| `/rdpl team members [side]`                                                                   | なし             | サーバーのコマンドと連動。各陣営のプレイヤー、または指定した陣営のプレイヤーを表示します                                                                                                                              |
| `/rdpl team join <side> <player>`                                                             | サーバーの設定   | サーバーのコマンドと連動。プレイヤーを即座に陣営へ入れ、`team_join` を発火させます。オペレーター向けです                                                                                                              |
| `/rdpl round end`                                                                             | サーバーの設定   | サーバーのコマンドと連動。進行中のラウンドを通常の終了処理で終え、`round_end` を発火させます。オペレーター向けです                                                                                                    |
| `/rdpl round scores`                                                                          | なし             | サーバーのコマンドと連動。このラウンドの各陣営のスコアです                                                                                                                                                            |
| `/rdpl intro [player] [now]`                                                                  | なし             | サーバーのコマンドと連動。次の参加時にイントロを再生します。`now` を付けると即座に再生します。他のプレイヤーを指定するにはオペレーター権限が必要です                                                                  |
| `/rdpl oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`game` | サーバー側の設定 | リンクされています。そのまま`/rdplserver`に渡され、そちらが判断するので、下の表を参照してください                                                                                                                     |

**どのサーバーのサブコマンドがリンクされているか、残りがされていない理由。** サーバーのサブコマンドが転送されるのは、クライアントがその名前に独自の意味を持たない場合に限ります。`oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`team`、`game`は、サーバーのものとしてしか意味を持たないため、`/rdpl`がそのまま渡します。クライアントにもある6つ、`reload`、`list`、`which`、`unused`、`config`、`biome`は、自分のパックと自分のクライアントについての独自の意味を保ち、転送するとそれが失われます。`biome find`は、共通の名前の中で唯一サーバーのものです。ワールドのシード値を知っているのはサーバーだけなので、その形式だけが転送され、`biome list`と`biome here`は自分の側にとどまります。これで権限も決まります。サーバー自身のオペレーター確認が判断し、クライアントはそれを不正に通すことも、偽の答えを返されることもありません。

**`/rdpl`はサーバーコマンドにも届きます。** `/rdpl`自身が処理しないもの、つまり`oregen`、`generators`、`gate`、`dimensions`、`pregen`、`intro`、`goto`、`vein`、`team`、`game`は、そのまま`/rdplserver`に渡され、タブ補完にも表示されるので、シングルプレイでは入力するコマンドは1つで済みます。そのまま渡され、サーバーはこれまでどおり権限も含めて判断するため、短い名前を入力しても、何かが開放されることはありません。両方にあるサブコマンド、`reload`、`list`、`which`、`unused`、`biome`、`config`は、`/rdpl`に残り、クライアント自身のパックを意味します。`biome find`は、共通の名前の中での唯一の例外です。ワールドのシード値を知っているのはサーバーだけなので、その形式は転送され、`biome list`と`biome here`は自分のクライアントから答えます。

**日々の編集:** 大規模なModパックでは、`/rdpl reload textures`のほうがF3+Tよりはるかに高速です。F3+Tも引き続き動作し、すべてをリロードします。ファイルを*追加*または*削除*したときは、フォルダーの内容が変わるので、通常の`/rdpl reload`を使ってください。

### サーバーコマンド

*コマンド*

専用サーバーでは、`/rdplserver`が、サーバー自身のフォルダーのコピーに対して同じことを行います。レベル列は、送信者に必要な権限レベルです。`3`はオペレーター、`2`はコマンドブロックも許可、`0`はすべてのプレイヤー、`4`はオペレーターより上で、誰も到達できません。オペレーター未満に開放されているのは、`intro`、`team`、`card`、`data`、そして3つの`goto`の形式だけで、パックが動かせるのは`goto`です。

#### パックとファイル

*サーバーコマンド*

| コマンド                                                                      | レベル | 説明                                                                                                                                                                                                                                                                                                                     |
| ----------------------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver reload`                                                          | 3      | サーバーのフォルダーを再スキャンして、下の表にあるフォルダーを再読み込みします                                                                                                                                                                                                                                           |
| `/rdplserver list`                                                            | 3      | サーバーがロードしたすべてのパック、その優先順位、および含まれる内容                                                                                                                                                                                                                                                     |
| `/rdplserver which <namespace:path>`                                          | 3      | 指定したファイルを提供しているパックと、それによって隠されているパック                                                                                                                                                                                                                                                   |
| `/rdplserver unused`                                                          | 3      | サーバーのパックにあるファイルのうち、何からも要求されていないもの                                                                                                                                                                                                                                                       |
| `/rdplserver config unused`                                                   | 3      | `rdploader/config`にある、導入済みのどのパックももう定義していないオプションファイル                                                                                                                                                                                                                                     |
| `/rdplserver config prune`                                                    | 3      | それらのファイルを削除します                                                                                                                                                                                                                                                                                             |
| `/rdplserver dumpregistry`                                                    | 3      | すべてのブロックとアイテムのIDを、メタ値、バリアント、デフォルトのNBTとともにサーバーのフォルダーの`rdpl-registry.txt`に書き出し、パスと件数を返します                                                                                                                                                                   |
| `/rdplserver weight [player]`                                                 | 3      | プレイヤーの持ち運びの重さ、上限、段階、移動速度を表示します。アイテムの重さがオフならその旨を伝えます                                                                                                                                                                                                                   |
| `/rdplserver weight held`                                                     | 3      | メインハンドのアイテムの重さを表示します。1個ずつの重さ、スタック全体の重さ、そして中身を数えるコンテナの場合はアイテムだけの重さを表示します                                                                                                                                                                            |
| `/rdplserver locks [player]`                                                  | 3      | プレイヤーについて、どの[アイテムロック](04-crafting-loot-and-trade.md#アイテムロック)のグループが開いているか、また[レシピロック](04-crafting-loot-and-trade.md#レシピロック)によって何個のレシピが禁止されているかを表示します（名前順の最初の10個）。ロックが定義されていない場合は、その旨を表示します               |
| `/rdplserver ender <player> list`                                             | 3      | オンラインかどうかにかかわらず、プレイヤーの[エンダーストア](03-blocks-and-items-1.md#コンテナ)のスロットを一覧表示します                                                                                                                                                                                                |
| `/rdplserver ender <player> give`                                             | 3      | メインハンドのアイテムスタックを、プレイヤーのエンダーストアに移します。まず同じアイテムのスタックにまとめ、空きがない場合はその旨を表示します                                                                                                                                                                           |
| `/rdplserver ender <player> take <slot>`                                      | 3      | そのスロット（1から数えます）のスタックをあなたのインベントリに移します。入りきらない分はスロットに残ります                                                                                                                                                                                                              |
| `/rdplserver ender <player> clear [slot]`                                     | 3      | そのスロットを空にします。スロットを指定しない場合はストア全体を空にします                                                                                                                                                                                                                                               |
| `/rdplserver scriptdata list world`                                           | 3      | ワールドの[スクリプトデータ](09-control-1.md#スクリプト)のキーを一覧表示します。空の場合は、その旨を表示します                                                                                                                                                                                                           |
| `/rdplserver scriptdata list player <player>`                                 | 3      | そのオンラインプレイヤーのスクリプトデータのキーを一覧表示します                                                                                                                                                                                                                                                         |
| `/rdplserver scriptdata list team <team>`                                     | 3      | そのチームのスクリプトデータのキーを一覧表示します。チームはパックが定義しているものでなければなりません                                                                                                                                                                                                                 |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3      | 1つのキーの値を表示します。テキスト、数値、または true か false です。キーが設定されていない場合は拒否されます                                                                                                                                                                                                           |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3      | 1つのキーを削除します。キーが設定されていない場合は拒否されます                                                                                                                                                                                                                                                          |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3      | その範囲のすべてのキーを削除します                                                                                                                                                                                                                                                                                       |
| `/rdplserver diet <player> [get]`                                             | 3      | プレイヤーのダイエット記憶にある異なる食べ物の数と、これまでに食べた食べ物の総数を表示します。[ダイエット](04-crafting-loot-and-trade.md#食事のバリエーション)を定義するパックがない場合は拒否されます                                                                                                                   |
| `/rdplserver diet <player> reset`                                             | 3      | プレイヤーの食べた食べ物を開始時の状態に戻し、その後、新しい数を表示します                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> [get]`                                           | 3      | プレイヤーの現在のハートと最大体力を表示します                                                                                                                                                                                                                                                                           |
| `/rdplserver hearts <player> reset`                                           | 3      | ラウンドのリセットと同じように、プレイヤーのハートのカウンターを開始時のハート数に戻します。損失のカウンターは残し、それ以外はクリアします。その後、新しいハート数を表示します                                                                                                                                           |
| `/rdplserver exposure <player> [get]`                                         | 3      | 各[曝露](05-creatures-and-hazards-2.md#曝露)について、プレイヤーの現在のレベルと最高レベルを表示します。曝露を定義するパックがない場合は拒否されます                                                                                                                                                                     |
| `/rdplserver exposure <player> reset`                                         | 3      | プレイヤーのすべての曝露レベルとダメージタイマーをクリアします。まだ発生源の中に立っているプレイヤーは、次のスキャンでレベルを取り戻します                                                                                                                                                                               |
| `/rdplserver schedule list`                                                   | 3      | 各[スケジュール](05-creatures-and-hazards-1.md#スケジュール)を、そのID、実行する関数、次に実行されるタイミングとともに一覧表示します。タイミングは、何ティック後か、`at` のスケジュールなら毎日、または実行済みの一度きりのスケジュールなら二度と実行されないことを示します。IDはファイルの `id`、なければファイル名です |
| `/rdplserver schedule run <id>`                                               | 3      | 条件にかかわらず、そのスケジュールの関数をサーバーとして今すぐ実行し、タイマーはそのままにします                                                                                                                                                                                                                         |

`/rdplserver reload` はまずフォルダーを再スキャンし、次にこの表のフォルダーを再読み込みします。また、[パックコマンド](#パックのコマンド)を追加、削除し、レベルを変更します。それ以外のものはサーバーの起動時に一度だけ読み込まれるため、変更には再起動が必要です。レシピのフォルダーは後者のグループにあります。`recipes`、`recipe_swaps`、`craft_rules`、`recipe_removals` は、起動時にゲームがレシピを構築する間に適用されるため、再読み込みではやり直されません。再読み込みされるレシピフォルダーは `recipe_locks` だけです。

| フォルダー                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | `/rdplserver reload` で再読み込みされるか                                                                                                                                                                                                  |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | はい。ゲーム自体がそのコピーを再読み込みします                                                                                                                                                                                             |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | はい。再スキャン時に読み込まれます                                                                                                                                                                                                         |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `recipe_bridges`, `machine_recipes`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                            | はい。それぞれ再読み込みで改めて読み込まれます                                                                                                                                                                                             |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | はい。それぞれ再スキャンの後に改めて読み込まれます                                                                                                                                                                                         |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | いいえ。これらは起動時に読み込まれるため、再起動が必要です                                                                                                                                                                                 |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | はい。ジェネレーターが再び実行されます。ジェネレーターが書く `items`、`blocks`、`recipes`、`furnace`、`oredict` のファイルを変えた場合は再起動が必要です。[ジェネレーター](04-crafting-loot-and-trade.md#ジェネレーター)を参照してください |

#### ワールドと生成

*サーバーコマンド*

| コマンド                                  | レベル | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3      | 阻止された鉱石生成の、Modと種類ごとの累計                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver generators`                  | 3      | 阻止されたワールドジェネレーターの、Modと種類ごとの累計                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome`                       | 3      | サーバーで生成可能なすべてのバイオーム                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver biome list [all]`            | 3      | 各バイオームのIDを付けた同じ内容。`all`を付けると、何も生成できないバイオームも含まれます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome here`                  | 3      | 立っているバイオームを表示し、次に洞窟地域（または `none`）とそこにある構造物を表示します。コンソールはどこにも立っていないため、代わりにプレイヤーを指定するよう求めます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome here <player>`         | 3      | そのプレイヤーのバイオーム、洞窟地域、構造物を表示します。コンソールやスクリプトが求める形式です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver biome find <name>`           | 3      | チャンクを生成せずに探した、バイオームが生成される最も近い場所                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver dimensions`                  | 3      | パックが追加したものを含むすべてのディメンションを表示します。各ディメンションには2行目があり、その特性（重力、落下ダメージ、矢の重力、1日の長さ、雨、雪）、環境と使用中の環境、季節と日、そのファイルが既存のディメンションを上書きするか、パック独自のディメンションかを示します                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver vein <entry> [radius]`       | 3      | `vein`形式のワールド生成エントリが、実行した場所から指定したチャンク数（1〜64、デフォルトは8）以内のどこに鉱脈を配置するか。近い順で、それらのチャンクがまだ存在するかどうかは問いません。`/rdpl vein`はこれに転送されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3      | `grow` なしでは、その根元または苗木、あるいはその木が置いたブロックの位置で成長中の木を表示します。内容は、規則または苗木、選ばれた形とその回転・反転、現在のステップと全体のステップ数、最終形の高さと幅、フェーズ、モード、次のステップまでの進み具合、経過時間、最後に成長しなかった理由、所有しているブロック数と失ったブロック数、そして幹から離れて落ちている原木の数（健全なら0）です。伐採された木は、まだ放出すべき葉の数を表示します。その座標に木がなければ `no tree at x y z` と表示します。`grow n`（省略時1、最大64）は、苗木の段階を先に含めて n ステップを一度に進めます。確率、明るさ、条件の判定は行いませんが、空間の確認は行われます。`trees` を持ち、まだ木がない一致した苗木では、最初の `grow` で木が始まります |

#### ゲートコマンド

*サーバーコマンド*

| コマンド                                  | レベル | 説明                                 |
| ----------------------------------------- | ------ | ------------------------------------ |
| `/rdplserver gate list`                   | 3      | すべてのゲートと、開いているかどうか |
| `/rdplserver gate check <player>`         | 3      | プレイヤーが通過したゲート           |
| `/rdplserver gate grant <player> <gate>`  | 3      | プレイヤーのためにゲートを開きます   |
| `/rdplserver gate revoke <player> <gate>` | 3      | 再び閉じます                         |

#### 同期データのコマンド

*サーバーコマンド*

`<target>` は `world`、またはプレイヤーです。プレイヤーは名前か、1人のプレイヤーを選ぶセレクターで指定します。`<team>` はスコアボードのチーム名です。`<name>` は値の名前です。各コマンドはチャットで応答し、ルールで拒否された設定は、そのことをチャットとログの両方に表示します。

| コマンド                                                 | 権限レベル | 動作                                                                                                                                                                                 |
| -------------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver data set <target> <name> <value>`           | 2          | 宣言された型で値を設定します。テキストにはスペースを含められます                                                                                                                     |
| `/rdplserver data set <target> <name> <type> <value>`    | 2          | 型名 `text`、`number`、`bool` を指定して値を設定します。ファイルのない名前には型が必要で、ファイルのある名前は宣言された型を指定します。bool の値は `true`、`false`、`1`、`0` です   |
| `/rdplserver data add <target> <name> <amount>`          | 2          | 数値の値に数を加えます。開始点はデフォルト値または0です。数字でない値は拒否されます                                                                                                  |
| `/rdplserver data remove <target> <name>`                | 2          | 値を削除するので、デフォルト値、またはなしが再び表示されます                                                                                                                         |
| `/rdplserver data get <target> <name>`                   | 2          | 読み取りの結果を表示します。プレイヤーの場合は、そのプレイヤー自身の値、次にそのチームの値、次にワールドの値、最後にデフォルト値です。ワールドの場合は、その値、次にデフォルト値です |
| `/rdplserver data list [target]`                         | 2          | 対象に設定された値を一覧にします。省くとワールドです。デフォルト値は一覧に出ません                                                                                                   |
| `/rdplserver data team <team> set <name> <value>`        | 2          | チームに宣言された値を、宣言されたときの型で設定します。存在しないチームは拒否されます                                                                                               |
| `/rdplserver data team <team> set <name> <type> <value>` | 2          | 型を指定してチームの値を設定します。プレイヤーの場合と同じです                                                                                                                       |
| `/rdplserver data team <team> add <name> <amount>`       | 2          | チームの数値に数を加算します。開始値はデフォルト値か0です                                                                                                                            |
| `/rdplserver data team <team> remove <name>`             | 2          | チームの値を削除します。そのため、メンバーにはワールドの値、デフォルト値、または何も表示されなくなります。既に存在しないチームにも使えます                                           |
| `/rdplserver data team <team> get <name>`                | 2          | チーム自身の値を表示し、次にデフォルト値を表示します                                                                                                                                 |
| `/rdplserver data team <team> list`                      | 2          | チームに設定された値を一覧表示します。デフォルト値は一覧に含まれません                                                                                                               |

#### ポートウェイコマンド

*サーバーコマンド*

| コマンド                                                         | レベル | 説明                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                              | 2      | プレイヤーのリストにある地点                                                                                                                                                                                                                             |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2      | その座標のポートウェイを、その `scope` が指定するリストに追加します。グローバルのポートウェイはグローバルリスト、`team` のものはプレイヤーのチームのリスト、それ以外はプレイヤー自身のリストに入ります。ディメンションを省略すると実行者のものになります |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]`    | 2      | プレイヤーのリストから地点を1つ削除します                                                                                                                                                                                                                |
| `/rdplserver portway forget <player> all`                        | 2      | プレイヤーのリストを空にします                                                                                                                                                                                                                           |
| `/rdplserver portway forget <player> network <name>`             | 2      | 1つのネットワークの地点を削除します                                                                                                                                                                                                                      |
| `/rdplserver portway global list`                                | 2      | すべてのプレイヤーが知っている停留点、つまり `global` が設定されたポートウェイを表示します                                                                                                                                                               |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2      | 共有のグローバルリストから1つの停留点を削除します。位置の代わりに `all` や `network <name>` も使えます                                                                                                                                                   |
| `/rdplserver portway team <name> list`                           | 2      | チームが共有する経由地を表示します                                                                                                                                                                                                                       |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2      | チームのリストから経由地を1つ削除します。座標の代わりに `all` や `network <name>` も使えます                                                                                                                                                             |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`      | 2      | プレイヤーをその座標のポートウェイへ送ります。連れて行くもの、音、パーティクル、到着カードは適用され、ゲート、費用、クールダウンは無視されます                                                                                                           |
| `/rdplserver portway cooldown <player> <seconds>`                | 2      | プレイヤーが次の移動までに待つ時間を設定します。`0` で解除します                                                                                                                                                                                         |

#### 事前生成コマンド

*サーバーコマンド*

| コマンド                              | レベル | 説明                                                                                                                                      |
| ------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3      | 実行した場所から指定したチャンク数以内にあるチャンクをすべて生成します。[事前生成](07-generating-the-world.md#事前生成)を参照してください |
| `/rdplserver pregen <radius> relight` | 3      | すでにある地形に対して、ライティングの処理だけを実行します                                                                                |
| `/rdplserver pregen status`           | 3      | 実行の進行状況を表示します                                                                                                                |
| `/rdplserver pregen stop`             | 3      | 実行を終了します                                                                                                                          |

#### プレイヤー、チーム、ラウンド

*サーバーコマンド*

| コマンド                                                                                 | レベル | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0      | 次に参加したときにワールドのイントロをもう一度再生します。`now` を付けると、スクリプト呼び出し `rdpl.playIntro()` と同じように、すぐに再生します。プレイヤーを省略すると自分になり、どのプレイヤーでも実行できます。別のプレイヤーを指定するには権限レベル3が必要です。`now` は、バニラクライアントのプレイヤー、既にイントロを読んでいるプレイヤー、またはそのプレイヤーのページがない場合には何もしません                                                                       |
| `/rdplserver sneak [on\|off]`                                                            | 0      | 自分だけの、しゃがみ成長のオン・オフを切り替えます。環境に `growth.sneak.toggle` がある場合に使えます（引数なしでは切り替わりません）。ほかの環境では、効果がオフであることを伝えるだけです。どのプレイヤーでも実行できます                                                                                                                                                                                                                                                       |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0      | 上の `/rdpl team` の各形式と同じで、そちらから引き渡されます                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver round start`                                                                | 0      | `/rdpl round start` と同じで、そちらから引き渡されます                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0      | 上の `/rdpl round` の各形式と同じで、そちらから引き渡されます                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver card <rule> [players]`                                                      | 2      | [カードルール](08-game-modes.md#カード)を、そのIDまたはファイル名で指定して、名前を挙げたプレイヤーまたは自分に表示します。`when`、`repeat`、`cooldown` は無視されます                                                                                                                                                                                                                                                                                                            |
| `/rdplserver card <rule> [players] key=value...`                                         | 2      | 上のコマンドと同じで、指定した各 `key=value` がカードのタイトルと行の中の `{key}` を置き換えます。`=` のない語は、直前の組の値として扱われます                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver talk <number>`                                                              | 0      | 開いている会話で、選択肢を番号で選びます。バニラのクライアントのクリックできる選択肢がこれを実行します。[会話](08-game-modes.md#会話)                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2      | 指定したプレイヤーに、指定したエンティティを話し相手として会話を開きます。会話は ID またはファイル名で指定します。話し相手は同じワールドにいて、8ブロック以内にいる必要があります。[会話](08-game-modes.md#会話)                                                                                                                                                                                                                                                                  |
| `/rdplserver team members [side]`                                                        | 0      | 各陣営のプレイヤー、または指定した陣営のプレイヤーを、陣営の色で表示します。誰もいない陣営はその旨を表示します。`/rdpl team members` と同じで、そちらに渡されます                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver team join <side> <player>`                                                  | 3      | そのプレイヤーを、プレイヤー自身の `team join` と同じ参加処理を通して、すぐに陣営へ入れ、`team_join` を発火させます。ラウンドの途中でも即座に参加します。不明な陣営や、パックが閉じている陣営は拒否されます                                                                                                                                                                                                                                                                       |
| `/rdplserver team set <player> [side]`                                                   | 3      | `team join <side> <player>` と同じ参加処理を通して、そのプレイヤーをすぐに陣営へ入れます。離れる陣営では `team_leave` が、新しい陣営では `team_join` が発火します。陣営を省略すると、人数の釣り合いが取れる最も少ない陣営へ入ります。不明な陣営や、パックが閉じている陣営は拒否されます                                                                                                                                                                                           |
| `/rdplserver team remove <player>`                                                       | 3      | そのプレイヤーを陣営から外し、`team_leave` を発火させます。プレイヤーがどの陣営にもいない場合はその旨を表示します                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver round end`                                                                  | 3      | 進行中のラウンドを通常の終了処理で終わらせ、得点を配分して結果を表示し、`round_end` を発火させます。ラウンドが進行していないとき、またはロビーにラウンドが残っているときは拒否されます。                                                                                                                                                                                                                                                                                          |
| `/rdplserver round scores`                                                               | 0      | 各陣営のこのラウンドの得点を、陣営の色ごとに1行ずつ表示し、ラウンドにあるすべての得点目標を並べます。`/rdpl round scores` と同じで、このコマンドは `/rdpl round scores` に渡されます。                                                                                                                                                                                                                                                                                            |
| `/rdplserver raid list`                                                                  | 3      | 次元を問わず進行中のすべての襲撃を、襲撃、対象の種類、次元、位置、ウェーブとともに表示します。                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver raid stop [raid\|player]`                                                   | 3      | 引数がなければ進行中の襲撃をすべて停止し、襲撃を指定すればその襲撃だけを、プレイヤーを指定すればそのプレイヤーまたはその拠点に関わる襲撃を停止します。停止された襲撃は勝利にも敗北にもならずに終わります。                                                                                                                                                                                                                                                                        |
| `/rdplserver raid <襲撃> [プレイヤー または x y z]`                                      | 3      | 指定した[襲撃](08-game-modes.md#襲撃)を、プレイヤーの位置、座標、またはどちらもなければ自分の位置で、村なしに開始します。`reach` 以内で別の襲撃が進行中の間は拒否されます                                                                                                                                                                                                                                                                                                         |
| `/rdplserver raid <襲撃> base [プレイヤー]`                                              | 3      | 指定した[襲撃](08-game-modes.md#襲撃)を、プレイヤーの拠点、またはプレイヤーを指定しなければ自分の拠点で開始します。[拠点とプレイヤーへの襲撃](08-game-modes.md#拠点とプレイヤーへの襲撃)のとおりで、条件に合う拠点がない場合、またはそのプレイヤーの拠点で襲撃が既に進行中の場合は拒否されます                                                                                                                                                                                    |
| `/rdplserver raid <襲撃> player <プレイヤー>`                                            | 3      | 指定した[襲撃](08-game-modes.md#襲撃)を、そのプレイヤーがどこにいても、そのプレイヤーに対して開始します。そのプレイヤーに襲撃が既に進行中の場合は拒否されます                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver environment [<ディメンション> <名前>]`                                      | 2      | ディメンションをその[環境](06-the-world-1.md#環境)のひとつに切り替えるか、`default` で元の見た目に戻します。引数なしでは、環境を持つディメンションと、それぞれが今使っている環境を一覧にします                                                                                                                                                                                                                                                                                    |
| `/rdplserver season <dimension> [name]`                                                  | 2      | 次元の現在の[季節](06-the-world-1.md#季節)を、その日と一年の中での位置とともに表示します。名前を指定すると、その次元の時計をその季節の初日に動かします。`ownDay` の次元は自身の日数だけが変わり、`worldTime` の次元はオーバーワールドの日数を動かすため、同じ時計を使うすべての次元も動きます。`totalTime` の次元は、その時間を設定できないため拒否されます。引数なしの `/rdplserver environment` も、各行の末尾に次元の季節と日を表示します。環境の変化は1秒以内に反映されます。 |
| `/rdplserver portal list <player>`                                                       | 2      | プレイヤーが各ディメンションで覚えているポータルと、プレイヤーが点火した、読み込まれている各ディメンションのポータルを表示します                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2      | そのディメンションの覚えているポータル、または引数がないか `all` の場合はすべてのディメンションの覚えているポータルを、プレイヤーに忘れさせます。次に渡ったときは、ポータルをゼロから探すか作り直します。プレイヤーはオンラインでなければなりません                                                                                                                                                                                                                               |
| `/rdplserver reset`                                                                      | 3      | ラウンド終了時と同じ状態にマップを戻します。全員が待機状態になり、エンティティが一掃され、スコアが消去され、`resetRuns` が実行され、プレイヤーが `resetSendsTo` の位置に送られて解放され、開始人数でラウンドが始まります。詳しくは[事前生成](07-generating-the-world.md#事前生成)のリセット設定を参照してください。`/rdpl` からは引き渡されません                                                                                                                                 |
| `/rdplserver ownership sweep [dimension]`                                                | 3      | 保存済みのチャンクをすべて1ティックに1つずつ読み込み、削除されたサイドのブロックの解放や削除が、誰も訪れないチャンクにも届くようにする。ディメンションを指定しないと全ディメンションを順に回り、その後で各所有者のブロック数を数え直し、ブロックを1つも持たない削除済みの所有者を忘れる。ディメンションを指定すると、そのディメンションだけを回り、数え直しは行わない。再起動すると、中断したところから続ける                                                                     |
| `/rdplserver ownership status`                                                           | 3      | スイープがどこまで進んだか                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver ownership cancel`                                                           | 3      | スイープを止める                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claim`                                                                      | 0      | 立っているチャンクを、`claimWho` の設定どおりに自分のチームか自分自身のためにクレームします。`methods` に `command` が必要で、レベルは `commandLevel` です                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claim <radius>`                                                             | 0      | 自分を中心に、指定した数のチャンク四方の正方形にある空いているチャンクをすべてクレームします。上限は `commandRadius` までです。取られているチャンクは飛ばされ、返信に数えられます。正方形が上限を超えるとコマンド全体が拒否されます                                                                                                                                                                                                                                               |
| `/rdplserver claim for <team or player>`                                                 | 2      | 立っているチャンクを、別のチームまたはプレイヤーのためにクレームします。上限、`mustTouch`、`minDistance`、`spawnRadius` は無視されます。コマンドのレベルに加えて `opLevel` も必要です                                                                                                                                                                                                                                                                                             |
| `/rdplserver unclaim`                                                                    | 0      | 立っているチャンクが自分のものであれば、そのクレームを解除します。オペレーターはこの方法で他の所有者のチャンクを解除できます                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver unclaim <radius>`                                                           | 0      | 自分を中心に、指定した数のチャンク四方の正方形にある自分のチャンクを解除します                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver unclaim all`                                                                | 0      | 自分のチーム、または自分が持つチャンクをすべて解除します                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver claims`                                                                     | 0      | 自分のクレームを、ディメンションとチャンクごとに連続した範囲にまとめ、件数と上限とともに一覧表示します                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver claims <team or player>`                                                    | 2      | 別の所有者のクレームを一覧表示します。`opLevel` が必要です                                                                                                                                                                                                                                                                                                                                                                                                                        |

#### 場所への移動

*サーバーコマンド*

| コマンド                            | レベル               | 説明                                                                                                                                                                                                                                            |
| ----------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | まだ誰も行っていない最も近い構造物へ移動します。途中の地形は生成せずに探します                                                                                                                                                                  |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | このセッションでまだ移動していない最も近い構造物へ、訪問済みかどうかに関係なく移動します                                                                                                                                                        |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | 1つ前の構造物へ移動します。このセッションで送られた場所をさかのぼります                                                                                                                                                                         |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | `minecraft:river` のようにIDで指定したバイオームの最も近い場所へ移動し、その地表に降り立ちます。`next` と `back` は構造物の場合と同じように使えます。コマンドブロックとコンソールは、レベルの設定に関係なく、どの `goto` もいつでも実行できます |

#### ゲーム

*サーバーコマンド*

| コマンド                                                   | レベル       | 説明                                                                                                                                        |
| ---------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0            | コインを投げます。表は1、裏は0として数えます                                                                                                |
| `/rdplserver game die <sides>`                             | 0            | 2面から1000面までのサイコロを1個振ります                                                                                                    |
| `/rdplserver game die <name>`                              | 0            | [パックのサイコロ](08-game-modes.md#サイコロとデッキ)を、その重みに従って振ります                                                           |
| `/rdplserver game dice <roll>`                             | 0            | `2d6`、`d20`、`3d8-2` のように、最大100個のサイコロを振って合計します。各サイコロの目も表示されます                                         |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0            | 2回振って、合計の高いほう、または低いほうを採用します。roll を省略すると `1d20` になります                                                  |
| `/rdplserver game pick player`                             | 0            | オンラインのプレイヤーを無作為に1人選びます                                                                                                 |
| `/rdplserver game pick team [team]`                        | 0            | スコアボードのチームを無作為に1つ選びます。チーム名を指定した場合は、そのチームのオンラインのメンバーを1人選びます                          |
| `/rdplserver game deck draw <name>`                        | 0            | パックのデッキの残りからカードを1枚引きます                                                                                                 |
| `/rdplserver game deck left <name>`                        | 0            | デッキに残っているカードの枚数を表示します                                                                                                  |
| `/rdplserver game deck shuffle <name>`                     | 2            | すべてのカードを戻します                                                                                                                    |
| `/rdplserver game teamroll [roll]`                         | 0            | 実行者の側の全員が振り、最も高い人が勝ちます。同点の場合は抽選します。チームがなければ実行者だけが振ります                                  |
| `/rdplserver game tiebreak [objective]`                    | 2            | 目標の最上位で並んだ側の中から1つを抽選します。対象は、指定した目標、なければ `tiebreak` を持つ最初の得点目標、それもなければ最初の目標です |
| `/rdplserver game board list`                              | 0            | ワールド内のすべてのボードを、ゲーム、位置、状態とともに表示します                                                                          |
| `/rdplserver game board start <game> <board> [x y z]`      | 2            | 実行者が立っている場所、または指定した位置にボードを設置し、駒を並べます                                                                    |
| `/rdplserver game board end <board>`                       | 2            | ボードとその駒を取り除きます                                                                                                                |
| `/rdplserver game board show <board>`                      | 0            | 局面を段ごとに文字で表示します。各側の担当者、時間、手番も表示されます                                                                      |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0            | `e2 e4` のようにマスの名前で駒を動かします。プロモーションでは、成る駒も指定します                                                          |
| `/rdplserver game board resign <board>`                    | 0            | 投了します                                                                                                                                  |
| `/rdplserver game board draw <board>`                      | 0            | 引き分けを申し込むか、相手側の申し込みを受け入れます                                                                                        |
| `/rdplserver game board takeback <board>`                  | 0            | 最後の一手の取り消しを求めるか、相手側の求めに同意します                                                                                    |
| `/rdplserver game board ai <board> <side> <level>`         | 2            | コンピューターに、1から4のレベルで一方の側を担当させます。0で人間に戻します                                                                 |
| `/rdplserver game last [count]`                            | 0            | 最新のロールを新しい順に表示します。デフォルトは10件で、count で最大50件まで指定できます                                                    |
| `/rdplserver game pass`                                    | 0            | スコアファイルで順番に進めるゲームで、実行者の側の手番を早めに終えます。コマンドブロックやコンソールからは、現在の手番の側を終えます        |
| `/rdplserver game <roll> store <objective>`                | ロールと同じ | ロールの数値を、その目標にある実行者自身のスコアに書き込みます                                                                              |
| `/rdplserver game <roll> audience <who>`                   | ロールと同じ | ロールを誰に知らせるかを、下に挙げるとおりに上書きします                                                                                    |

どのロールも、末尾に `store <objective>` を付けられます。これはロールの数値を、その目標にある実行者自身のスコアに書き込みます。また `audience <who>` を付けると、パックのデフォルトを上書きできます。指定できるのは、`self`、`team`（実行者の側。チームがない場合は実行者だけ）、`all`、`radius <blocks>`（その距離以内の同じワールドのプレイヤー）、そして保存だけを行う `silent` です。`/rdpl game` はこれに引き渡されます。

### gotoを使える人

*コマンド*

**`goto` を開放します。** `/rdplserver` のすべての部分にはオペレーター、つまりレベル3が必要です。ただし、プレイヤー自身のコマンドである `intro` と `team` は常にレベル0、コマンドブロックからカードを表示できるよう `card` はレベル2、`game` は部分ごとに[独自のレベル](#gameを使える人)を持ちます。パックが決められるのは、3つの `goto` の形式だけです。それぞれが独自の権限レベルを持ち、パックでほかの2つやコマンドの残りの部分とは別に下げることができます。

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

値は、実行者に必要な権限レベルです。デフォルトは `3`（オペレーター）です。`2` ではモデレーターも使え、`0` にすると、どのプレイヤーでも使えます。コマンドブロックとコンソールは、レベルの設定に関係なくいつでも `goto` を実行できるため、`/rdplserver` の残りを公開することなく、ボタンや感圧板にジャンプを設定できます。3つの設定は互いに独立しています。たとえば、村めぐりのために `next` をモデレーターに開放し、`back` はオペレーター専用のままにできます。

`intro` は全員に開放されているため、どのプレイヤーも `/rdplserver` 自体には到達できます。そのため、ほかのサブコマンドはそれぞれ自分でオペレーターかどうかを確認し、満たさなければメッセージを出して拒否します。タブ補完もこれに合わせて動作し、オペレーターでないプレイヤーには `intro`、パックがチームを設けている場合は `team`、レベルによって使えるようになった場合は `goto` も候補に出ます。

`gotoPlaceLevels` は、上の例のように `name=level` の形で、1か所ごとに3つの設定を上書きします。name は `goto` の後ろに入力する名前で、`Village` や `Mansion` のようなバニラのもの、または imprint エントリの `locateAs` で登録した名前です。大文字と小文字は区別されません。レベル `4` はオペレーターよりも上で、その場所を全員に対して閉じます。ほかの `goto` を開放したまま、特定の1か所だけを隠す方法です。ポートウェイは `goto` の対象となる場所ではありません。ポートウェイ間の移動はポートウェイ固有のキーに従い、`gotoPlaceLevels` は適用されません。

エントリは、その場所の3つの形式すべてに1つのレベルを設定します。一覧にない場所は上の3つの設定にフォールバックし、登録されていない名前には一致しません。

タブ補完も同じルールに従うため、`goto` の後ろには、実行者が実際に連れて行ってもらえる場所だけが候補に出ます。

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

ファイル名は自由に決めてよく、複数のファイルが重ねて読み込まれます。1つのファイルは、`permission` で許可された人なら誰でも入力できるスラッシュコマンドを1つ追加し、使われると関数を実行します。関数はコマンドを入力したプレイヤーとして動き、その中のコマンドは権限レベル2・チャット出力なしで実行されます。コマンドがコンソールやコマンドブロックから来た場合は、サーバーとして動きます。コマンドはサーバーの起動時に追加されます。`/rdplserver reload` を使えば、その後も追加・変更・削除が行われるため、新しいファイル、変更したファイル、削除したファイルはリロードだけで反映されます。ファイルがなくなったコマンドには `The command /<name> is no longer defined by any pack` と返ります。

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
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| キー         | 必須                                         | 値                   | デフォルト | 動作                                                                                                                                                                        |
| ------------ | -------------------------------------------- | -------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | いいえ                                       | テキスト             | ファイル名 | スラッシュの後に入力する語です。小文字、数字、アンダースコアを使います。それ以外はログに記録され、ファイルは無視されます。ほかのコマンドがすでに使っている名前も同様です    |
| `runs`       | `runs`、`script`、`scriptFile` のいずれか1つ | 関数ID               | なし       | 実行する関数です。3つのどれもないファイルは無視され、ログにその旨が出ます。どのパックも提供していない関数は、コマンドが使われるたびにログに記録されます                     |
| `permission` | いいえ                                       | 整数 `0` から `4`    | `2`        | 必要な権限レベルです。`0` はすべてのプレイヤーが使えます。`2` はコマンドブロックも許可し、`3` はオペレーターです。`0` から `4` 以外の数字はログに記録され、`2` が使われます |
| `args`       | いいえ                                       | オブジェクトのリスト | なし       | 引数です。入力する順番に並びます。下を参照してください                                                                                                                      |
| `requires`   | いいえ                                       | モッドIDのリスト     | なし       | すべてが読み込まれていなければ、そのファイルは飛ばされます。`config:` と `file:` のエントリは、ほかの場所と同じように働きます                                               |
| `script`     | `runs`、`script`、`scriptFile` のいずれか1つ | テキスト             | なし       | 関数の代わりに実行するインラインのJavaScriptです                                                                                                                            |
| `scriptFile` | `runs`、`script`、`scriptFile` のいずれか1つ | パス                 | なし       | 同じ名前空間の `scripts/` 以下のパスで、`.js` で終わります                                                                                                                  |

コマンドのファイルには、`runs`、`script`、`scriptFile` のうちちょうど1つが必要です。3つのどれもないファイルも、2つ以上あるファイルも無視され、ログにその旨が出ます。スクリプトのコマンドでは、各引数が同じ名前の変数として渡されます。`int` は整数、`number` は小数を含む数、それ以外はテキストです。引数を省いたとき、または数字でないときは何も渡されません。引数に `rdpl` や `sender` という名前は使えません。スクリプトはこの2つも受け取るためです。`sender.reply(text)` はコマンドを使った人に返答し、`sender.getName()` はその名前、`sender.isPlayer()` はプレイヤーかどうか、`sender.player()` はそのプレイヤーを返します。いなければ何も返りません。スクリプトが失敗したり、コンパイルできなかったり、制限時間を超えたりすると、コマンドは `The command /<name> failed; the server log names the script` と返答します。スクリプトがオフになることはありません。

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

引数が少なすぎる場合、または最後の引数が `text` でないのに多すぎる場合は、使い方の行（例: `/giveruby [who] [count] [note]`）が表示されます。必須の引数は山かっこ、省略可能な引数は角かっこで囲まれます。`@` で始まる、または `{ } " \` のいずれかを含む、あるいは改行を含む `string` や `text` の値は、使い方の行とともに拒否されます。そのため、プレイヤーがセレクターや余分なコマンドの文字を関数に紛れ込ませることはできません。`number` は普通の数字で書かれて渡されます。関数が実行される前に、その中のすべての `$(name)` が引数の値に置き換えられます。置き換えは1行ずつ行われ、`$` で始まる行は、その `$` が取り除かれます。コマンドに対応する引数がない `$(name)` はそのまま残り、コマンドの読み込み時にログに名前が出ます。値を入れると解析できなくなる関数は、ログに記録され、何も実行されません。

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

| キー      | 必須   | 値                     | デフォルト         | 動作                                                                                                                                                                                                              |
| --------- | ------ | ---------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | はい   | コマンド名             |                    | 止めるコマンドで、スラッシュなしで書きます。例: `home` や `tp`。コマンドの別名も対象になります。名前のないファイルは無視されます。`rdpl` と `rdplserver` はガードできず、そのファイルはログ行とともに無視されます |
| `when`    | いいえ | オブジェクト           | 常に               | ガードは、これらの条件が成り立っている間だけコマンドを止めます。カードの [実行条件](08-game-modes.md#実行条件) と同じキーです                                                                                     |
| `unless`  | いいえ | オブジェクト           | なし               | ガードは、これらの条件が成り立っている間はコマンドを通し、それ以外のときは止めます。`when` と同じキーです                                                                                                         |
| `message` | いいえ | 言語キーまたはテキスト | バニラの権限エラー | 止められたプレイヤーに赤色で表示されます。空白がなく、ドットを含むテキストは言語キーとして読まれ、それ以外はそのまま表示されます                                                                                  |

コマンドは、`when` が成り立つ（または指定がない）かつ `unless` が成り立たない（または指定がない）ときに止められます。どちらのキーもないファイルは、全員に対してそのコマンドを止め、ログで警告されます。空の `when` や `unless` はログに記録されて無視されます。ガードはプレイヤーにだけ適用されます。コンソールとコマンドブロックは決して止められず、ログには止めるたびにファイル、コマンド、プレイヤーが記録されます。コマンドを止める最初のガードだけがメッセージを表示します。`unless` には、コマンドを使うためにプレイヤーが満たさなければならない条件を、`when` には、コマンドが閉じられる条件を書きます。

## 知っておくと便利なこと

*リファレンス*

- CraftTweaker と GroovyScript は RDPL の後に実行されるため、これらによる変更が優先されます。
- レシピは起動時にしか読み込まれないため、レシピの変更にはリロードではなく再起動が必要です。
- ワールド自身のデータフォルダーに保存されたファンクションは、パックのファンクションより優先されます。そのワールド自身の進捗も同様です。
- すでに生成された構造物は、ワールドを離れるまで読み込まれたままです。
- ファイル名の大文字と小文字は区別されます。ファイルの大文字小文字がゲームの要求と一致しない場合でも、RDPL は読み込みますが、警告を出します。Linux ではまったく見つからないためです。`packs` コンフィグカテゴリの `warnOnCaseMismatch` で、この警告を無効にできます。
- `rdploader` に `pack.png` を置くと、パックのアイコンになります。置かない場合は RDPL のアイコンが表示されます。
- フォルダーは、`config/mct_resourcedatapackloader_mixin.cfg` の `rootDirectory` オプションで移動または名前変更できます。絶対パスも使え、再起動が必要です。
- バニラのモデルをそのまま指定しているブロックステートは、バニラのテクスチャも継承します。`cube_all` や `cross` などの親モデルは、ブロックステートからテクスチャを受け取るので問題ありません。
- `forge_marker: 1` はマルチパートに対応していないため、ツタのブロックステートは、テクスチャをモデルに埋め込んだ、通常のバニラ形式のマルチパートにする必要があります。
- Forge の読み込み画面は暗い色で描画され、Forge のロゴの代わりにこの Mod のロゴが表示されます。`client` コンフィグカテゴリの `darkSplash` で、Forge 本来の色に戻せます。`config/splash.properties` で手動で設定した色は、どちらの場合もそのままです。再起動が必要です。

## うまく動かないとき

*リファレンス*

**まず `logs/rdpl.log` を確認してください。** RDPL の動作はすべて、メインのログではなくここに記録されます。進捗、ルートテーブル、レシピ、ファンクション、構造物など、あらゆるコンテンツが、読み込み元のパックとともに記録され、不正な内容があれば理由とともに記録されます。

**エラーはオペレーターに通知されます。** パックが読み込みまたは実行中にエラーを起こした場合（ファイルが解析できない、スクリプトが失敗する、レシピやルートテーブルが不正である、など）、権限レベル2以上のオンラインのオペレーター全員に、チャットで1行届きます：「<pack> でエラーが発生しました。詳しくは rdpl.log を確認してください」。オフラインのオペレーターは次回ログイン時に受け取ります。各パックは再読み込みごとに1回だけ通知され、同じ行が、サーバー起動直後に `logs/latest.log` にも書き込まれます。この行でどのパックを見ればよいかがわかり、`rdpl.log` に何が問題かが書かれています。

**テクスチャなどのアセットは別です。** 要求される頻度が高すぎて個別に記録できないため、代わりに `/rdpl unused` で、パックの中でどこからも要求されていないファイルを一覧できます。ゲームの読み込みが終わってから実行してください。正しいパスのファイルは必ず要求されるので、一覧に出たものはたいてい誤字ですが、遊んでいる言語以外の言語ファイルのように、必要になるまで読み込まれないファイルもあることに注意してください。

**内部に `assets` ディレクトリがない zip はスキップされます。** `rdploader` 内のフォルダーも同様で、ログにそのことが記録されます。

**`/rdpl which minecraft:textures/blocks/stone.png`** は、そのファイルをどのパックが提供していて、何を覆い隠しているかを正確に教えてくれます。

**各パックが何を提供しているかを確認するには、** `packs` コンフィグカテゴリの `logContents` を `true` にします。すると、ログに、見つかったすべてのパックと、種類ごとのファイル数が記録されます。デフォルトは `false` です。

**名前に `#` を含むファイルが要求される場合は、** たいていモデル内のテクスチャ変数が何にも置き換えられていません。同じカテゴリの `traceUnresolvedVariables` を `true` にすると、最初に要求されたときにスタックトレースを記録し、要求した元を示します。デフォルトは `false` です。

**生成の高速化が原因と思われる場合は、** `worldgen` コンフィグカテゴリの `disableOptimizations` を `true` にすると、事前生成と生成のすべての最適化を停止できます。原因がその中にあるかどうかを確認できます。デフォルトは `false` で、再起動が必要です。

## おまけ：バニラの調整

*リファレンス*

バニラの動作を少し変更するもので、それぞれ `tweaks` コンフィグカテゴリで切り替えます。

| オプション             | デフォルト | 説明                                                                                                                              |
| ---------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`     | `true` の場合、木を失った葉が、ランダムティックを待たずに1秒以内に枯れます。`false` の場合、葉はランダムティックを待ちます        |
| `lenientPaths`         | `true`     | `true` の場合、草の道をブロックの下に作れるようになり、上にブロックを置いても残ります。`false` の場合、バニラの規則が適用されます |
| `unbreakableSpawners`  | `false`    | `true` の場合、モンスタースポナーを採掘したり爆破したりできなくなります。`false` の場合、通常どおり採掘と爆破ができます           |
| `modernChestPlacement` | `true`     | `true` の場合、チェストが1.13以降と同じようにペアになります。`false` の場合、チェストは1.12.2の配置を保ちます                     |

次のものは `tweaks` ではなく `content` カテゴリにあります。

| オプション                   | デフォルト | 説明                                                                                                                                  |
| ---------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`        | バニラのサボテンが育つ高さです                                                                                                        |
| `caneMaxHeight`              | `3`        | バニラのサトウキビが育つ高さです                                                                                                      |
| `fluidRules`                 | `true`     | `true` の場合、`fluid_rules/*.json` を読み込み、バニラの水と溶岩に反応を付けます。`false` の場合、それらのファイルは読み込まれません  |
| `fluidReactionsPerChunk`     | `16`       | チャンクが1ティックに使える反応ポイントです。ブロックの変更は1、関数は4、爆発は16を消費します                                         |
| `fluidReactionsPerDimension` | `256`      | ディメンションが1ティックに使える反応ポイントです。すべてのチャンクを合わせた数です                                                   |
| `fluidWatched`               | `4096`     | ディメンションごとに監視しておく流体の接触の最大数です。予算で見送られた反応や、インターバルごとに再確認する反応のためのものです      |
| `shovelPaths`                | `true`     | `true`：シャベルで、`behavesAs` が path のブロックを草の道に変えられ、スニークすると元に戻ります。`false`：シャベルでは道を作れません |
| `shovelPathBecomes`          | 空         | シャベルがそれらのブロックを変える先のブロック名です。空の場合は草の道になります                                                      |
| `shovelPathReverts`          | 空         | シャベルでスニークしたときに草の道を戻す先のブロック名です。空の場合は土になります                                                    |
| `hoeTilling`                 | `true`     | `true`：クワで、`behavesAs`が till と印を付けられたブロックを耕せます。`false`：クワでは耕せません                                    |
| `hoeTillsInto`               | 空         | クワがそれらのブロックを変える先のブロック名です。空の場合は農地になります                                                            |

ほかの2つは、別のカテゴリにあります。

| オプション              | デフォルト | 説明                                                                                                                                                                                                                                                                                                            |
| ----------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false`    | `client` カテゴリにあります。`true` の場合、インベントリと作業台の画面からレシピブックのボタンを取り除き、開いたままになっていた場合でもレシピブックのパネルを閉じた状態に保ちます。`false` の場合、ボタンは残ります                                                                                            |
| `loadingScreenPercent`  | `true`     | `client` カテゴリにあります。`true` の場合、ワールドの読み込み画面にスポーン地点周辺の進行率を追加し、最初の読み込みが遅いときに、動かない「地形を構築中」ではなく進捗が表示されるようにします。`false` の場合、パーセンテージは表示されません                                                                  |
| `fixTinkersModelErrors` | `false`    | `compat` カテゴリにあります。`true` の場合、Tinkers' Construct と Construct's Armory がツール、パーツ、防具ごとに記録する「Could not load material model」と「Could not load multimodel」のエラーを出さなくします。使用されるモデルは変わらず、再起動が必要です。`false` の場合、エラーは通常どおり記録されます |

**これらは Universal Tweaks に譲ります。** 同じバニラのブロックを変更するためです。具体的な条件は [Universal Tweaks](10-other-mods.md#universal-tweaks) を参照してください。

**パックには何も影響しません。** これらのオプションが変えるのは、Minecraft 本来のサボテン、サトウキビ、葉、道だけです。パックが `"type": "cane"` で定義したブロックは独自の `growth` セクションを持ち、ほかに何が導入されていても、指定した高さまで育ちます。`lenientPaths` は、`behavesAs` を使うパックのブロックにも同じ制限の解除を適用します。こちらは Universal Tweaks が手を加えないため、どちらの場合でも有効のままです。

### 破壊できないスポナー

*おまけ：バニラの調整*

`unbreakableSpawners` は、モンスタースポナーのブロックに岩盤と同じ数値、つまり壊せない硬さと、何も耐えられない爆発耐性を与えます。どんなに良いツルハシでもプレイヤーは採掘できず、クリーパーも TNT も、`explodes` を持つパックのエンティティも、スポナーを破壊できません。クリエイティブモードでは、岩盤を壊せるのと同じように壊せるので、パックの作者が自分の建築から締め出されることはありません。値はゲームの読み込みが終わるときに一度だけ設定されるため、再起動が必要です。

**対象はスポナー個別ではなくブロックです。** スポナーごとのスイッチはありません。このオプションは `minecraft:mob_spawner` 自体を変更するため、ワールド内のすべてのスポナーに一度に影響します。スポナーを置くバニラの4つの構造物、Mod が置くもの、自分のパックが置くものすべてです。

最後のものが、カスタム構造物の答えです。`imprint` エントリで配置する自分の `.nbt` テンプレート内のスポナーは、独自のタイルエンティティを持つ通常のモンスタースポナーブロックなので、オプションが `true` になった時点で対象になります。構造物にスポナーを入れて通常どおり作り、スポーンさせるものをテンプレートのタイルエンティティデータで設定し、`unbreakableSpawners` を `true` にすれば、ダンジョンのスポナーはバニラのものと同じく壊せなくなります。パックに追加で書くことは何もなく、自分のものだけを保護してワールドのほかのスポナーを壊せるままにする方法もありません。

### チェストの配置

*おまけ：バニラの調整*

`modernChestPlacement` は、1.13以降と同じ方法でチェストとトラップチェストを配置します。

- チェストは、真左または真右にある単一のチェストと、同じ向きの場合に限って連結します。別のチェストの前や後ろにあるチェストは連結しません。
- スニークすると新しいチェストは単一のままになります。ただし、単一のチェストの側面をクリックした場合は、そのチェストと連結し、同じ向きになります。
- チェストはラージチェストの隣にも置け、その場合は単一のままです。そのため、壁沿いにチェストを一列に並べることもできます。

それぞれのチェストは相手を記憶しているため、置いたものは再読み込みしてもペアまたは単一のままで、ホッパーやパイプが入れるのは接しているチェストだけであり、片方を壊すともう片方は単一になります。オプションを `true` にする前に置かれたチェストや、ワールド生成や構造物で置かれたチェストは、1.12が常にそうだったようにペアになります。RDPL のないクライアントでは、接している2つの単一チェストが1つのラージチェストのように描画されますが、開くときは別々に開きます。

## おまけ：JEIプラグインの競合の修正

*リファレンス*

一部の Mod は、JEI のレシピレジストリを、それを提供する Mod の初期化が終わる前に参照します。その結果、ログに無害でもうるさいエラーが何百件も出て、その Mod の JEI 連携が気づかないうちに壊れることがあります。RDPL はこれを自動的に検出して、通知の順序を修正します。Just Enough Items と Had Enough Items のどちらでも動作します。どちらも導入されていなければ、何も起こりません。

## おまけ：起動時エラーを減らす

*リファレンス*

- どの Mod にも実際には登録されていないアイテム（多くはMod自身のコンフィグで無効化されたコンテンツ）を参照するレシピは、解析エラーを出さずにスキップされます。件数は一度だけ記録されます。(`skipMissingItems`)
- スクリプトがすでに削除したレシピを報酬とする進捗は、失敗せずに読み込まれます。そのレシピが解除されることはなく、全体は1行にまとめられます。(`tolerateMissingInAdvancements`)

[目次](../../HOWTO.md#日本語) · [← 前へ](10-other-mods.md)
