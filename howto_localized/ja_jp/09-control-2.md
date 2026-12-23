[目次](../../HOWTO.md#日本語) · [← 前へ](09-control-1.md) · [次へ →](10-other-mods.md)

## 各グループの役割

*制御*

### 鉱石

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| 設定                             | 種類                    | デフォルト      | 説明                                                                                                                                                                                                                                                                                         |
| -------------------------------- | ----------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | 真偽値                  | `false`         | `true` の場合、`oreWhitelist` に挙げたMod以外の、すべてのModとMinecraftによる鉱石の生成を止めます。対象にできるのはForgeの鉱石生成イベントを通る生成だけで、これはMinecraftとほとんどのModが該当しますが、すべてではありません。`false` の場合、鉱石は通常どおり生成され、何も止められません |
| `oreWhitelist`                   | Mod IDのリスト          | `["minecraft"]` | `blockOres` が `true` の間も、引き続き鉱石の生成が許されるMod                                                                                                                                                                                                                                |
| `oreTypes`                       | 鉱石の種類のリスト      | なし            | 阻止を適用する鉱石の種類で、`COAL`、`IRON` のようにForgeの名前で書きます。空の場合はすべての種類が対象です                                                                                                                                                                                   |
| `oreTypesAreBlacklist`           | 真偽値                  | `true`          | `true` のとき、`oreTypes` の種類が阻止されるものになります。`false` のときは、それらの種類だけが生成されます                                                                                                                                                                                 |
| `blockOreDimensions`             | 整数のリスト            | なし            | 鉱石生成の阻止を適用するディメンションです。空の場合はすべてが対象です。範囲外のディメンションにはまったく手を加えないため、オーバーワールドが阻止されたままでも、そこでは他のModの鉱石が生成されます                                                                                        |
| `blockOreDimensionsAreBlacklist` | 真偽値                  | `false`         | `true` のとき、リストにあるディメンションが対象外になります。`false` のときは、リストにあるディメンションだけで阻止されます                                                                                                                                                                  |
| `prospectItems`                  | `item=entries` のリスト | なし            | スニーク中のプレイヤーがそのアイテムを手に持ってブロックを壊したときに、`vein` 形式のワールド生成エントリを探鉱するアイテムです。形式は下の段落にあります                                                                                                                                    |
| `prospectItemsAreBlacklist`      | 真偽値                  | `false`         | `true` のとき、各アイテムのリストは、そのアイテムが読み取らないエントリになります。`false` のときは、そのアイテムが読み取るエントリになります                                                                                                                                                |
| `prospectWear`                   | 整数                    | `2`             | 探鉱のために壊すと、通常の何倍の消耗がツールに加わるかです。`2`（2倍）が許される最小で、耐久値のないアイテムは何も消耗しません                                                                                                                                                               |
| `prospectSlow`                   | 整数                    | `2`             | タグ付きのアイテムを持ってスニークしているプレイヤーが、ブロックを壊すのに通常の何倍の時間がかかるかです。`1` は通常の速度です                                                                                                                                                               |
| `prospectDrops`                  | 真偽値                  | `false`         | `true` のとき、探鉱モードで壊したブロックは、ドロップと経験値が出ます。`false` のときは、サンプルは消費されます                                                                                                                                                                              |

**読み取り結果。** `prospectItems` のエントリは `item=entry|entry[,radius in chunks]` の形式で書き、すべての鉱脈エントリを対象にする場合は `item=*[,radius]` と書きます。半径のデフォルトは8です。そのようなアイテムを持ってスニークしながらブロックを壊すと、読み取った各エントリについて `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>` と通知されます。これは壊したブロックから最も近い、シード済みの鉱脈へ向かう8方位のいずれかで、座標は示されません。ブロックがすでに鉱脈の範囲内にある場合は `at this location`、半径内に何もシードされていない場合は `No sign of anything here` と表示されます。鉱石の名前は、エントリの `prospectAs` があればそれ、なければファイル名になります。読み取りは生成と同じ乱数を再現して行うため、まだ作られていない土地についても正しく、タグ付きのアイテムは何を探鉱するかをツールチップで示します。

### バイオーム

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| 設定                               | 種類                 | デフォルト              | 説明                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------- | -------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | 真偽値               | `false`                 | `true` の場合、`biomeWhitelist` に挙げたModのバイオームを除き、すべてのバイオームの生成を止めます。阻止されたバイオームは完成したバイオームマップ上で置き換えられ、これが海、キノコ島、荒野の亜種、ジャングル、丘、岸に手を加える唯一の方法です。すべてを阻止すると、オーバーワールドは自動的にボイドワールドになります。`false` の場合、バイオームは通常どおり生成されます |
| `biomeWhitelist`                   | Mod IDのリスト       | `minecraft`             | `blockBiomes` が `true` の間も、バイオームの生成を許可するModです。パックのバイオームにはパックの名前空間を使います                                                                                                                                                                                                                                                         |
| `biomeNames`                       | バイオーム名のリスト | なし                    | 所有者やホワイトリストの内容にかかわらず、名前で適用対象にするバイオームです。`Birch Forest` のような通称、レジストリ名の完全形、`mesa` のような名前だけのパス、または `#` 付きのバイオーム辞書の種類を、大文字小文字を問わず書けます                                                                                                                                       |
| `biomeNamesAreBlacklist`           | 真偽値               | `true`                  | `true`：`biomeNames` の名前が阻止されます。`false`：それらの名前だけが生成されます                                                                                                                                                                                                                                                                                          |
| `blockBiomeDimensions`             | 整数のリスト         | `0`（オーバーワールド） | バイオーム生成の阻止を適用するディメンションです。空の場合はすべてが対象です                                                                                                                                                                                                                                                                                                |
| `blockBiomeDimensionsAreBlacklist` | 真偽値               | `false`                 | `true`：リストにあるディメンションでは阻止が行われません。`false`：それらだけに適用されます                                                                                                                                                                                                                                                                                 |

`blockBiomes` と `biomeWhitelist` はMod単位で、`biomeNames` と `biomeNamesAreBlacklist` は名前単位で働きます。阻止されたバイオームは完成したバイオームマップ上で置き換えられます。海、キノコ島、荒野の亜種、ジャングル、丘、岸はModが編集できるリストの外で選ばれるため、これが手を加える唯一の方法です。すべてのバイオームを阻止すると、オーバーワールドは自動的にボイドワールドになります。`blockBiomeDimensions` はこれらすべてを特定のディメンションに限定し（空の場合はすべてが対象です）、`blockBiomeDimensionsAreBlacklist` はそのリストを除外リストに変えます。

`biomeNames`、`biomeWhitelist`、`flatBedrockBiomes` は、通常の名前のほかに、パターンや組み合わせの項目も取れます。次の例は、メサ、`ocean` で終わる名前のすべてのバイオーム、そして名前に `ocean` を含み、かつ寒冷または深海であるすべてのバイオームを止めます。

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| 項目                     | 一致するもの                                                                                                                                                          |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | 完全なレジストリ名（`minecraft:deep_ocean` など）が、パターン全体に一致するバイオーム。`biomeWhitelist` では、この項目はModのIDではなくバイオームそのものを判定します |
| `{"and": [<項目>]}`      | 中に入れたすべての項目に一致するバイオーム                                                                                                                            |
| `{"or": [<項目>]}`       | 中に入れた項目の少なくとも1つに一致するバイオーム                                                                                                                     |

`and` または `or` の中の項目は、通常の名前か、上記の形のいずれかのオブジェクトです。正規表現として不正なパターンは、ファイル、リスト、パターンとともにログに出て、その項目は無視されます。登録されたバイオームに一致しないパターンもログに出ます。完全な表は、リファレンスのページを参照してください。

#### バイオームごとの地物と湖

*各グループの働き*

**バイオームの項目は、ワールドの地物を取り除き、湖を加えられます。** `settings` の中の `biomes` オブジェクトは、バイオームごとに項目を取ります。その項目は、ID、`plains` のような素のパス、わかりやすい名前、または `#SANDY` のような `#` のバイオームの種類で指定します。`remove_features` は、その項目が指定するバイオームで生成を止める地物を並べます。`lakes` は、指定したブロックの湖をそれらのバイオームに加えます。

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| キー              | 型           | デフォルト | 働き                                                                                                                                                                                                |
| ----------------- | ------------ | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | IDのリスト   | なし       | 項目が指定するバイオームで、生成がキャンセルされる地物。下の表にないIDは、既知のIDを並べて一度だけログに出され、無視されます                                                                        |
| `lakes`           | オブジェクト | なし       | 地物の生成が終わったときに、バニラの湖の生成器で、`block` の湖をそれらのバイオームに加えます。村のあるチャンクには作られません（バニラの水の湖と同じです）                                          |
| `lakes.block`     | ブロックID   | なし       | 湖を満たすブロック。`minecraft:water`、`minecraft:lava`、そのほかのブロックです。必須                                                                                                               |
| `lakes.chance`    | 整数         | `4`        | この数のチャンクにつき1つの割合で湖ができます。バニラの `waterLakeChance` と同じです。`1` ならすべてのチャンクに作られます。湖はランダムな場所で1回だけ試みられ、置く余地がなければ何も置かれません |

| 地物のID                      | 生成が止まるもの               |
| ----------------------------- | ------------------------------ |
| `minecraft:tree`              | 木                             |
| `minecraft:flower`            | 花                             |
| `minecraft:grass`             | 背の高い草とシダ               |
| `minecraft:dead_bush`         | 枯れた低木                     |
| `minecraft:mushroom`          | キノコ                         |
| `minecraft:big_mushroom`      | 巨大キノコ                     |
| `minecraft:reed`              | サトウキビ                     |
| `minecraft:cactus`            | サボテン                       |
| `minecraft:sand`              | 砂のパッチ                     |
| `minecraft:gravel`            | 砂利のパッチ                   |
| `minecraft:clay`              | 粘土のパッチ                   |
| `minecraft:lily_pad`          | スイレン                       |
| `minecraft:pumpkin`           | カボチャのパッチ               |
| `minecraft:desert_well`       | 砂漠の井戸                     |
| `minecraft:ice_spike`         | 氷の柱                         |
| `minecraft:fossil`            | 化石                           |
| `minecraft:forest_rock`       | 苔むした岩                     |
| `minecraft:lake_water`        | 水の湖                         |
| `minecraft:lake_lava`         | 溶岩の湖                       |
| `minecraft:dungeon`           | ダンジョン                     |
| `minecraft:animals`           | チャンクと一緒に生成される動物 |
| `minecraft:freeze`            | 地表の氷と雪の層               |
| `minecraft:nether_fire`       | ネザーの炎                     |
| `minecraft:nether_glowstone`  | ネザーのグロウストーンの塊     |
| `minecraft:nether_lava`       | ネザーの溶岩                   |
| `minecraft:nether_lava_small` | 小さなネザーの溶岩だまり       |
| `minecraft:nether_magma`      | ネザーのマグマ                 |

地物は、チャンクを生成する際の1点のバイオームで判定されるため、バイオームの境界にあるチャンクは、その1つのバイオームに丸ごと従います。`minecraft:lake_water` と `minecraft:lake_lava` は、ワールド生成器が自分で作る湖を止めますが、`lakes` が加える湖は残ります。

### ジェネレーター

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| 設定                                   | 種類                                 | デフォルト              | 説明                                                                                                                                                                                                                                                                                               |
| -------------------------------------- | ------------------------------------ | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | 真偽値                               | `false`                 | `true` の場合、他のModが独自のワールドジェネレーターで生成するのを止めます。Modはこの方法で、Forgeのイベントでは見えないもの（スライムの島、洞窟のクリスタルなど）を追加します。このMod自身のパック生成は決して阻止されません。`false` の場合、他のModのワールドジェネレーターは通常どおり動きます |
| `generatorWhitelist`                   | Mod IDのリスト                       | `minecraft`             | 独自のジェネレーターの実行を引き続き許可するModです                                                                                                                                                                                                                                                |
| `blockedGenerators`                    | Mod ID、またはクラス名の一部のリスト | なし                    | ホワイトリストの内容にかかわらず、完全に阻止する個別のジェネレーターです                                                                                                                                                                                                                           |
| `blockGeneratorDimensions`             | 整数のリスト                         | `0`（オーバーワールド） | これを適用するディメンションです。空の場合はすべてが対象です                                                                                                                                                                                                                                       |
| `blockGeneratorDimensionsAreBlacklist` | 真偽値                               | `false`                 | `true`：リストにあるディメンションでは阻止が行われません。`false`：それらだけに適用されます                                                                                                                                                                                                        |
| `generatorTypes`                       | 種類のリスト                         | なし                    | 所有者ではなく、ジェネレーターが何を作るかで阻止します。`ores`、`structures`、`flora`、`lakes`、`terrain`、どれにも当てはまらないものは `unknown` です                                                                                                                                             |
| `generatorTypesAreBlacklist`           | 真偽値                               | `true`                  | `true`：`generatorTypes` の種類が阻止されるものになります。`false`：それらの種類だけが生成されます                                                                                                                                                                                                 |
| `generatorTypeMap`                     | `pattern=type` のリスト              | なし                    | クラス名では判断できないジェネレーターの種類を指定します。パターンにはMod ID、またはジェネレーターのクラス名の一部を使います。マップに挙げたエントリは組み込みの単語より先に確認されるため、単語が誤って読み取ったものを修正することもできます                                                     |
| `logBlockedGenerators`                 | 真偽値                               | `true`                  | `true`：各ジェネレーターを、最初に阻止されたときに、割り当てられた種類とともに記録します。`/rdplserver generators` で、Modと種類ごとの累計を確認できます。`false`：何も記録されません                                                                                                              |

`blockWorldGenerators` は、他のModが独自のワールドジェネレーターで生成するのを止めます。Modはこの方法で、Forgeのイベントでは見えないもの（スライムの島、洞窟のクリスタルなど）を追加します。`generatorWhitelist` は指定したModを残し、`blockedGenerators` は個別のものを名指しし、このMod自身のパック生成は決して阻止されません。`blockGeneratorDimensions` は特定のディメンションに限定し、`blockGeneratorDimensionsAreBlacklist` でそのリストを反転できます。

`generatorTypes` は、どのModが所有しているかではなく、ジェネレーターが何を作るかで阻止します。`ores`、`structures`、`flora`、`lakes`、`terrain`、どれにも当てはまらないものは `unknown` です。`generatorTypesAreBlacklist` が向きを決めます。`true` なら挙げた種類が阻止され、`false` なら挙げた種類だけが生成されます。種類による阻止はホワイトリストの内容にかかわらず効き、`oreTypes` と同じです。そのため、各Modが鉱石を追加するのだけを止め、ダンジョンや木はそのままにできます。

種類は、ジェネレーターのクラス名を、種類ごとの組み込みの単語リストと照合して決まります。これでほとんどのModは正しく判別されます。`NetherOreGenerator` は ores、`SlimeIslandGenerator` は structures になります。ただし、ProjectRedの `SimpleGenHandler` やDraconic Evolutionの `DEWorldGenHandler` のように、特に何も表さない名前のジェネレーターは `unknown` になります。`generatorTypeMap` はそれらを手作業で直すもので、1行に1つの `pattern=type` を書きます。パターンにはMod ID、またはジェネレーターのクラス名の一部を使います。

```
mrtjpcore=ores
deworldgenhandler=structures
```

マップに挙げたエントリは組み込みの単語より先に確認されるため、単語が誤って読み取ったジェネレーターを修正することもできます。`logBlockedGenerators` を `true` にすると、各ジェネレーターが最初に阻止されたときに、割り当てられた種類と一緒にログに記録され、`/rdplserver generators` でModと種類ごとの累計を確認できます。

### 置き換え

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| 設定                                     | 種類                   | デフォルト | 説明                                                                                                                                                                                                     |
| ---------------------------------------- | ---------------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | `block=block` のリスト | なし       | すでに存在するチャンクからブロックを入れ替えます。どちらの側にも省略可能なメタを付けられます。各チャンクは読み込み時に1回だけ処理され、チャンク自身のデータに印が付くため、2回処理されることはありません |
| `blockReplacementDimensions`             | 整数のリスト           | なし       | これを適用するディメンションです。空の場合はすべてが対象です                                                                                                                                             |
| `blockReplacementDimensionsAreBlacklist` | 真偽値                 | `false`    | `true`：置き換えはリストにあるディメンションを飛ばします。`false`：それらだけに適用されます                                                                                                              |
| `blockReplacementMinHeight`              | 整数                   | `0`        | 対象にする最も低い y です                                                                                                                                                                                |
| `blockReplacementMaxHeight`              | 整数                   | `255`      | 対象にする最も高い y です                                                                                                                                                                                |
| `blockReplacementKey`                    | 文字列                 | `0000`     | 変更すると、すべてのチャンクが再び置き換えの処理を通ります                                                                                                                                               |

`blockReplacements` は、すでに存在するチャンクからブロックを入れ替えます。1行に1つの `block=block` を書き、どちらの側にも省略可能なメタを付けられます。

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

各チャンクはディスクから読み込まれるときに1回だけ処理され、チャンク自身のデータに印が付くため、2回処理されることはありません。初めて生成されるチャンクは、すぐにではなく次に読み込まれるときに整理されます。生成中は隣のチャンクがまだそこに書き込んでいるためです。探索済みの土地の端にあるチャンクは整理されますが印は付かないため、周囲の土地ができたあとにもう一度整理されます。`blockReplacementDimensions` と `blockReplacementDimensionsAreBlacklist` が対象の場所を選び、`blockReplacementMinHeight` と `blockReplacementMaxHeight` が調べるワールドの高さの範囲を選びます。`blockReplacementKey` は、変更するとすべてのチャンクが再び処理を通るようにするための文字列です。`retrogen` が `true` かどうかにかかわらず実行されます。整理が必要なワールドには、たいてい新しい鉱脈を追加したくないためです。入れ替えるのはブロックだけです。Modが構造物として生成したものは、置き換えられた地形が記録されていないため、この方法では元に戻せません。

### 村

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| 設定                        | 種類                            | デフォルト | 説明                                                                                                                                                                                                                                                                |
| --------------------------- | ------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | `original=replacement` のリスト | なし       | 村の建物の材料になるブロックで、他のModがすべて処理を終えたあとに適用されます。ペアには確率と条件を付けられ、その場合はルールになります。フィールドは下の表にあります                                                                                               |
| `villagePieces`             | パーツ名のリスト                | なし       | バニラの村のパーツを1行に1つ書いて指定します。`house1`、`house2`、`house3`、`house4garden`、`church`、`woodhut`、`hall`、`field1`、`field2` です。パックの区画はそれ自身のテンプレートで名前が付き、他のModが追加するパーツも同様です                               |
| `villagePiecesAreBlacklist` | 真偽値                          | `true`     | `true` の場合、挙げたパーツが阻止されます。`false` の場合は、それらのパーツだけが生成され、ホワイトリストが取り除くのはバニラ自身のパーツだけです                                                                                                                   |
| `villagePlotsLeast`         | 整数                            | `0`        | 村が最低限建てる区画の数で、家、畑、パックの区画を数え、道路、松明、井戸は数えません。これより小さく配置された村は何度か作り直され、最も大きい配置が採用されます。`0` の場合はバニラのままです                                                                      |
| `villagePlotsBackRow`       | 真偽値                          | `true`     | `true`：村が成長した後、2巡目で、通りに面するすべての区画の真後ろに、それに向けて区画を配置します。抽選も空きの判定も同じで、2本の通りの間のブロックの内側が、空き地のままではなく建てられます。`false`：裏の列は配置されないので、その内側は空き地のままになります |
| `villagePlotsMost`          | 整数                            | `0`        | 区画の最大数です。上限に達すると、それ以上の建物も道路もなく、成長が完全に止まります。`0` の場合はバニラのままです                                                                                                                                                  |
| `villageTieStreets`         | 真偽値                          | `true`     | `true`：既存の村へ通りを伸ばせない地区には、位置がそろう最も近い通りへ、まっすぐな連絡道路が敷かれます。`false`：そのような地区は取り壊されます                                                                                                                     |
| `villageCitySpacing`        | 整数、0から256                  | `0`        | `terrainAdaptation` が `true` のときに `1` にすると、ワールドのすべての地区が町になり、途切れのない都市になります。1.12.2では `1` だけが効果を持ち、`0` とそれ以外の数値では、村は `structureSpacing` によるシードのままです                                        |
| `villageBlockSizes`         | `size=weight` のリスト          | なし       | 都市の平行な通りの間にあるブロックの奥行きで、広場の位置から地区ごとに1回抽選されます。空の場合、すべてのブロックがパックに入っている最大の区画のサイズになります                                                                                                   |
| `villageLayout`             | 文字列                          | 空         | 村を成長させる代わりに、描かれた通りの図面から村を配置する[都市レイアウトマップ](07-generating-the-world.md#都市レイアウトマップ)、またはその重み付きリストを指定します                                                                                             |

村は、他のすべての構造物と同じ `structure=value` のリストを `villages` という名前で使うため、`structureSpacing`、`structureMinDistanceFromSpawn`、`structureBiomes`、`structureBiomesAreBlacklist` はすべて村にも効きます。ブラックリストでない `structureBiomes` のリストは、構造物自身のリストにはなかった指定のバイオームも追加するため、村を山岳に生成させることもできます。その場合はレジストリ名で指定してください。追加できるのはレジストリ名だけです。間隔の下限は9です。バニラが8を引くためです。`villagePieces` は同じグループに属しているため、1つのスイッチで村の位置と建材に関するすべてを扱え、`villages` グループが扱うのはパックが追加した区画だけです。

`villageBlocks` は村の建材を `original=replacement` のペアで置き換えます。例: `minecraft:cobblestone=mypack:ruby_brick`。他のModがすべて処理を終えたあとに適用されるため、バイオームごとに村の素材を入れ替えるModに対しても、常にパックが優先されます。両側とも、ブロック名だけか、ステート付きの名前を指定できます。道路は `villagePathBlock` とその関連設定で別に指定します。

ペアのあとに確率と条件を付けられ、カンマ区切りのフィールドで書きます。その場合は単純な入れ替えではなくルールになります。`minecraft:cobblestone=minecraft:mossy_cobblestone,20` は、村が敷く丸石の5分の1を風化させます。`minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` は、砂の上に家が建っている場所の床だけを変えます。ペアのあとのフィールドは順不同で指定でき、読み取れないフィールドを指定したエントリは、一部だけ適用されることなく、全体が拒否されます。

| フィールド | 値             | デフォルト | 説明                                                           |
| ---------- | -------------- | ---------- | -------------------------------------------------------------- |
| 確率       | 整数、1から100 | `100`      | ルールが100回のうち何回適用されるかです                        |
| `at=`      | ブロック名     | なし       | 建てている場所に、このブロックがすでにあるときだけ適用されます |
| `under=`   | ブロック名     | なし       | その場所のすぐ下に、このブロックがあるときだけ適用されます     |

単純なペアは、パーツが何を材料にして建てるかをゲームに尋ねる時点で適用されるため、そのブロックでできた壁をすべて一度に変えます。ルールはブロックが実際に置かれる場所で1か所ずつ判定されるため、確率と条件に意味があります。ルールが見るのは置かれようとしているブロックで、単純なペアの適用後のものです。確率がどの場所に当たるかはワールドのシード値とその場所から決まるため、何度生成しても、同じワールドでは同じブロックが風化します。

道路にルールは適用されないため、勾配、橋、交差点のデザインは、敷かれた道路をそのまま読み取ります。テンプレートの区画は、ゲーム標準の建て方ではなく自身の `.nbt` ファイルを敷くため、ルールはその内部には及びません。そのブロックはファイルのものです。単純なペアもルールも、`terrainAdaptation` が `true` でも `false` でも動作します。

`villagePieces` はバニラの村のパーツ、`house1`、`house2`、`house3`、`house4garden`、`church`、`woodhut`、`hall`、`field1`、`field2` を指定し、`villagePiecesAreBlacklist` が向きを決めます。そのため、バニラの小麦畑だけを外して家を残すことも、欲しいパーツだけを列挙することもできます。パックの区画は、それ自身のテンプレートの完全な名前 `mypack:big_house` か、単に `big_house`、あるいは区画自身の名前で指定します。パックが10個の区画を同梱していても、ワールドテンプレートで他の9個に触れずに1つだけ外せます。他のModが追加するパーツも同様で、TektopiaやRecurrent Complexの家や区画も含まれます。ホワイトリストが取り除くのはバニラ自身のパーツだけなので、欲しいバニラのパーツを挙げても、他のModのものがひそかに消えることはありません。Modのパーツを外すには、ブラックリストにして `tekhouse2` のように名前を挙げます。

`villagePlotsLeast` と `villagePlotsMost` は、村が建てる区画の数に下限と上限を設けます。数えるのは家、畑、パックの区画で、道路、松明、井戸は数えません。最小数に満たない配置になった村は、より大きなサイズで何度か作り直され、最も大きい配置が採用されるため、狭い地形では要求に届かないこともあります。上限に達すると、村は成長を完全に止め、それ以上の建物も道路もできません。どちらの端でも `0` にすると、そこはバニラの挙動のままです。

`villageTieStreets` は、指定がなければ `true` で、通りを既存の村につなげて伸ばせない地区に連絡通りを敷きます。これは、その地区の通りの端の1つから、つながる最寄りの既存の通りまでの全幅の直線の通りです。その線が道路の幅より長く、112行以下で、どのパーツにも邪魔されず、平行な通りの隣ではなく、トンネルを通らず、歩けるほど平らな場合に敷かれます。これがないと、そのような地区は取り壊されるため、起伏の激しい地形の都市は広場と4本の通りだけにとどまります。これがあれば、地区はつながって成長を続けます。平らな地形の都市ではほとんど必要なく、大きな都市を求めるパックで実際に大きな都市ができるように、デフォルトは `true` です。起伏の激しい地形の都市を小さく保ちたい場合は、`false` にしてください。

`villageBlockSizes` は、都市の平行な通りの間にあるブロックの奥行きを、重み付きの `size=weight` エントリで指定します。`32=3` と `64=1` なら、4つの地区のうち3つが奥行き32のブロック、残りが奥行き64のブロックになります。各地区は広場の位置から一度だけサイズを抽選するため、同じワールドでは常に同じ組み合わせになります。通りは、長さに沿って、ブロックの間隔2つ分に道路の幅を足した間隔ごとに脇道を分岐させます。そのため16の地区は細かい格子に、64の地区は粗い格子になります。平行な2本の通りの間には、その数のブロックと隣の地区のブロックが残るため、32の地区が64の地区の隣にあると、間は96になります。地区の通りに沿って建てられるのは奥行きに収まる区画だけで、収まるものの中では、区画の確率はその重みと幅の積になります。そのため、奥行きのあるブロックはそれを埋める建物が選ばれやすく、幅64の区画が奥行き32のブロックに面することはありません。通りの長さと広場の間隔は、引き続きパックに入っている最大の区画に従い、これですべての地区が都市に届きます。空の場合、すべてのブロックがその最大の区画のサイズになり、通りは端でだけ分岐します。これは従来どおりです。

`villageLayout` は、村を成長させる代わりに、描かれた通りの図面から村を配置する[都市レイアウトマップ](07-generating-the-world.md#都市レイアウトマップ)、またはその重み付きリストを指定します。`mypack:downtown=3,mypack:harbor` のような重み付きリストでは、村ごとに1つのマップを選びます。重みのないエントリの重みは1です。選択は村の位置とワールドのシードから決まるため、同じワールドでは同じ場所に常に同じマップが割り当てられます。空の場合は通常どおり成長します。

#### 村の道路

*村*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

以下はすべて、`terrainAdaptation` が `true` のときだけ働きます。どれもデフォルトは空かゼロで、その場合バニラの道路はそのままです。

**ブロックの混合。** 一部のブロック設定では、1つのブロックの代わりに混合を指定できます。これは、カンマで区切ったブロックのそれぞれに、スペースと重みを続けたもので、`"minecraft:stonebrick 3, minecraft:cobblestone 1"` のように書きます。重みのないブロックは1として数えます。ブロックを置くたびに、ワールドのシード値とその場所から混合を抽選するため、同じワールドでは常に同じ模様になります。混合を取れる設定は、`villagePathVergeBlock`、`villagePathVergeWaterBlock`、`villagePathTunnelBlock`、`villagePathBridgeFrameBlock`、`villagePathBridgeFrameTopBlock`、`villageRailTunnelBlock`、`villageRailDeckBlock`、`villageRailSupportBlock`、`villageRailBarrierBlock`、`villageRailBridgeFrameBlock`、`villageRailBridgeFrameTopBlock`、`villageSubwayTunnelBlock`、`villageSubwayPlatformBlock`、`villageSubwayRailingBlock`、`villageSubwayBenchEndBlock`、`villageSewerMossBlock` です。それ以外のブロック設定では、混合の最初のブロックだけが全体で使われます。

| 設定                         | 種類                               | デフォルト          | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------- | ---------------------------------- | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | ブロック                           | 空                  | 道路の路面です。空の場合、バイオームが使うブロックのままで、砂の上では砂岩、荒野では堅焼き粘土、土の上ではダート・パスになります                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathVergeBlock`      | ブロック                           | 空                  | 村が土地を作らなければならない場所で、道路の脇や区画の下を埋めるブロックです。空の場合は地形に従い、バイオーム自身の充填ブロックを敷き、土になる場所では上に草を載せます                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathVergeWaterBlock` | ブロック                           | `minecraft:planks`  | その充填が水の上に立つ場所で何になるかです。湖に張り出した路肩が土の柱にならないようにします。水の上に残った石の玄関先も、これで整えます                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathCenterBlock`     | ブロック                           | 空                  | 道路の真ん中に引くセンターラインです。空の場合は引きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathCenterDash`      | 数値                               | `0`                 | そのラインを破線にします。N ブロックのラインのあとに1ブロックの道路が続きます。ワールド座標に固定されているため、ある道路パーツの破線は次のパーツへ続きます。`0` の場合は実線のままです                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathLineBlock`       | ブロック                           | 空                  | 道路と歩道の間の端のラインです。空の場合は引きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathSidewalkBlock`   | ブロック                           | 空                  | 端のラインの外側に、道路と同じ高さで敷く歩道です。空の場合は敷きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathSidewalkWidth`   | 数値                               | `2`                 | `villagePathSidewalkBlock` を設定したときの、各歩道の幅です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathExtraWidth`      | 数値                               | `0`                 | バニラの3に加えて、道路の両側に足すブロック数です。道路のパーツ自体が広がるため、広い通りでは家が後ろに下がって建ちます                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathMinimumWidth`    | 数値                               | `0`                 | 敷く価値のある最も狭い道路です。全体を整えられないセグメントは、飾りのない幅3の路地まで落とされ、この幅未満の場合はまったく敷かれず、村はそれを避けて配置されます。`0` の場合は決して拒否しません                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathAlleyBlock`      | ブロック                           | 空                  | 路地の路面です。路地とは、ラインと歩道を載せるには狭すぎる道路のことです。路地は接する通りの歩道の間を走り、自前の歩道は持たず、通りと交わる場所に横断歩道は描かれません。空の場合、路地は道路のブロックで敷かれます                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathAlleyChance`     | 数値                               | `0`                 | 道路が、全幅の通りに広げられる代わりに路地として敷かれる確率（パーセント）です。`0` の場合、全幅の通りが収まらない場所だけが路地になり、実際には混み合った最初の地区だけです。上げると敷かれる道路が変わり、通りのグラフ全体の形が変わります。50で測ったところ、分岐する交差点が7つ増えたので、上げたあとは結果を確認してください                                                                                                                                                                                                                                                  |
| `villagePathFlatRun`         | 数値                               | `6`                 | 段差を付ける前に、道路が同じ高さを何ブロック保つかです。ワールド座標に固定されているため、隣り合うパーツ同士で一致します。`0` の場合、バニラの坂のようにブロックごとに段差が付きます                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathIntersects`      | リスト                             | なし                | 交差点に描くデザインで、パックの `<namespace>/pathintersects/` にあるレジストリキーで指定します。1つ指定すればすべての交差点に同じものを描き、複数指定すると交差点ごとに重みで選ばれます                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathDeadEnds`        | リスト                             | なし                | 行き止まりの道路が、袋小路にならなかった場合にどう塞がれるかを指定します。下に一覧があります。1つ指定すればすべての行き止まりを同じように塞ぎ、複数指定すると端ごとにワールドのシード値から1つ抽選されます。空の場合、行き止まりは開いたままです                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampBlock`       | ブロック、またはデータ付きブロック | `minecraft:fence`   | 道路沿いの街灯の柱を作るブロックで、縁石の上に積み重ねます。空の場合、街灯の柱は立てません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampHeight`      | 数値                               | `3`                 | 灯りの頭の前に、柱が何ブロックの高さで立つかです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampTopBlock`    | ブロック、またはデータ付きブロック | `minecraft:wool:15` | 柱の上に載せる頭です。空の場合はむき出しのままにします                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampSideBlock`   | ブロック、またはデータ付きブロック | `minecraft:torch`   | 頭の両側に外向きに取り付ける灯りです。空の場合は何も取り付けません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampStructure`   | テキスト                           | 空                  | 3つの街灯ブロックを積み重ねる代わりに、街灯全体として置く構造物ファイルで、`mypack:street_lamp` のように名前を付け、そのパックの `structures` フォルダーから読み込みます。街灯の位置を中心に、最下層を縁石に合わせて置かれ、敷いたブロックは他のものに上書きされないよう保持されます。空の場合はブロックを積み重ねます                                                                                                                                                                                                                                                             |
| `villageWellStructure`       | リスト                             | なし                | 井戸の代わりに広場の中心の飾りとして置く構造物ファイルで、`mypack:plaza_spire=3` のような重み付きの `name=weight` エントリで指定し、そのパックの `structures` フォルダーから読み込まれます。井戸ごとにその位置から一度だけ抽選されるため、同じ井戸には常に同じものが選ばれます。`empty=weight` のエントリは、その割合で井戸を残します。選ばれたものは井戸の6×6の敷地の中心に、最下層を広場の床に合わせて置かれ、その下の床は舗装され、敷いたブロックは保持されるため、広場の飾り付けで触れられません。幅の広い構造物は広場のリングに広がります。エントリがない場合は井戸を建てます |

道路は中心から外へ向かって整えられます。センターライン、道路、端のライン、歩道の順です。収まらない幅は、はみ出さずに後退するため、狭いセグメントでは、道路よりも先に歩道がなくなります。

`villagePathBlock` とその関連設定は `villageBlocks` より優先されます。指定した道路ブロックはそのまま使われ、マップが触れるのは、道路が本来自分で選んでいたものだけです。これらを空のままにするとマップが決めるため、パックはバイオームに応じた路面を保ったまま、色だけを変えられます。

**街灯のブロックはデータを持てます。** 3つの街灯ブロックには、ブロック名だけ、メタデータ付きの名前、または波括弧内のブロックエンティティのデータ付きの名前 `minecraft:skull:1{SkullType:3}` を指定できます。波括弧の中はNBTとして読み取られ、ブロックを置いたあとにブロックエンティティへ適用されます。これにより、他のModの街灯が必要な設定を保てます。不正なNBTは報告されて無視され、街灯の建設は止まりません。

**行き止まり。** 袋小路にならなかった行き止まりの道路は、`villagePathDeadEnds` で塞がれ、端ごとにワールドのシード値から1つのスタイルが抽選されます。ブロックが設定されていないスタイルは抽選から外れるため、`barrier` は `villagePathBridgeBarrierBlock` でブロックを指定するまで何も塞がず、路地の端が `sidewalk` を取ることはありません。

| 値         | 説明                                                                              |
| ---------- | --------------------------------------------------------------------------------- |
| `sidewalk` | 端の行を歩道のブロックで舗装します                                                |
| `barrier`  | 端の行に沿って、`villagePathBridgeBarrierHeight` の高さまで柵のブロックを立てます |

**交差点のデザイン。** `villagePathIntersects` は、パックが同梱するファイルを指定します。それぞれが、2本の道路が交わる場所に何をどこに描くかを表す小さな絵で、1文字が1ブロックを表す文字の行で描かれます。

`<namespace>/pathintersects/*.json`

ファイルのパスがそのデザインのレジストリキーで、`villagePathIntersects` はそれを指定します。

```json
{
  "name": "横断歩道",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| キー     | 値                                | デフォルト | 説明                                                                                                                                                                                           |
| -------- | --------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | 文字列                            | ファイル名 | ログで使われる名前です                                                                                                                                                                         |
| `weight` | 整数、1以上                       | `1`        | 複数を挙げたときに、このデザインが交差点を獲得する割合です                                                                                                                                     |
| `legend` | 1文字からブロックへのオブジェクト | なし       | 下の役割に加えて、行で使える文字です。すでに役割になっている文字を指定すると、ログに記録して拒否されます                                                                                       |
| `mouth`  | 文字列のリスト                    | なし       | 交差する道路の外側の、各進入路に描く行です。最初の行が交差点にいちばん近い行で、残りは外側へ向かって続きます。文字は道路を横切る方向に並び、行が道路の幅より短い場合は繰り返されます           |
| `corner` | 文字列のリスト                    | なし       | 交差点そのものの内側に描く行です。最初の行が交差する道路の端にいちばん近い行で、行の中では最初の文字が道路自身の端にいちばん近く、内側へ向かって続きます。絵が届かないセルはそのままにされます |

5つの文字はブロックではなく役割で、道路がすでに使っているものに従います。`r` は路面、`l` は端のライン、`s` は歩道、`.` はブロックをそのままにし、`c` は予約されていて路面を描きます。パックがブロックを設定していない役割は路面にフォールバックし、それ以外の文字は `legend` から探され、これも見つからなければ路面にフォールバックします。

交差点にどのデザインが付くかは、ワールドのシード値とその交差点自身の位置から決まるため、同じワールドでは常に同じ交差点が描かれます。デザインが描かれるのは3本以上の通りが交わる場所、つまり交差点か井戸の広場だけで、2本の通りが交わる場所は単純な曲がり角になります。

#### 村の橋と桟橋

*村*

| 設定                             | 種類     | デフォルト                                 | 説明                                                                                                                                                                                                                                   |
| -------------------------------- | -------- | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | ブロック | 空                                         | 地面がむき出しの岩のときの路面そのもの、および水上の道路の下の橋脚と脚です。空の場合はバニラの砂利で、砂漠の村では砂岩です                                                                                                             |
| `villagePathBridgeBlock`         | ブロック | 空                                         | 道路が水を渡るときに使うものです。空の場合はバニラの板材です                                                                                                                                                                           |
| `villagePathBridgeBarrierBlock`  | ブロック | 空                                         | 橋の路面の両端に沿って積む柵です。空の場合は作りません                                                                                                                                                                                 |
| `villagePathBridgeBarrierHeight` | 数値     | `1`                                        | その柵の高さ（ブロック数）です                                                                                                                                                                                                         |
| `villagePathBridgeSidewalkBlock` | ブロック | 空                                         | 道路が水を渡る場所の歩道の路面です。空の場合は、通常の歩道ブロックをそのまま渡します                                                                                                                                                   |
| `villagePathBridgeDrop`          | 数値     | `0`                                        | 道路の勾配が地面からどれだけ離れると、その下の落差を、固く埋めずに橋で渡すかを指定します。`0` の場合、道路は地面に沿い、水だけを橋で渡して、ほかには架けません。`3` は鉄道の架台が従う規則です。これは見た目だけでなく勾配を動かします |
| `villagePathBridgeFrameBlock`    | ブロック | 空                                         | 長い橋にかける頭上のフレームで、路面の両側に柱を立て、上に梁を渡します。各フレームは路面の下から地面まで橋脚を伸ばし、立っている行には街灯の柱を立てません。空の場合は作りません                                                       |
| `villagePathBridgeFrameTopBlock` | ブロック | 空                                         | そのフレームの上に渡す梁です。空の場合は `villagePathBridgeFrameBlock` を使います                                                                                                                                                      |
| `villagePathBridgeFrameHeight`   | 数値     | `4`                                        | フレームが路面の上に空ける頭上の空間のブロック数で、梁はその1ブロック上に置かれます                                                                                                                                                    |
| `villagePathBridgeFrameRun`      | 数値     | `24`                                       | 橋が複数のフレームを置けるほど長いとき、フレーム同士を何行離すかです                                                                                                                                                                   |
| `villagePathBridgeFrameLeast`    | 数値     | `24`                                       | フレームが付く最も短い橋の区間です。それより短い橋は飾りなしのままです                                                                                                                                                                 |
| `villagePathPiers`               | リスト   | なし                                       | 水上で行き止まりになる道路の桟橋のスタイルで、下に一覧があります。橋になっている末端が桟橋になり、複数のエントリがある場合は桟橋ごとに1つのスタイルが抽選されます。空の場合、そのような橋は普通の橋のままです                          |
| `villagePathPierCargo`           | リスト   | なし                                       | 桟橋の柵の内側に沿って置く荷物で、重み付きのエントリで指定します。下に一覧があります。桟橋のすべての行のうち1行おきに、両側でリストを抽選するため、重みによって桟橋の混み具合が決まります。空の場合、桟橋には何も置きません            |
| `villagePathPierLoot`            | テキスト | `resourcedatapackloader:chests/pier_cargo` | インベントリを持つ荷物に、最初に開かれたときに抽選して中身を入れるルートテーブルです。空の場合、そのような荷物は空のままです                                                                                                           |

**水平な路面。** 橋は両岸の高さがどうであれ、端から端まで同じ高さにあり、両側の道路は坂を上り下りしてそこに合わせます。

**乾いた落差。** 道路は窪みを固く埋め、橋を架けるのは水だけですが、`villagePathBridgeDrop` に高さを指定した場合は例外です。その場合、勾配が地面からその数を超えるブロックだけ離れている行は、代わりに脚の上の路面になり、鉄道の架台が谷を渡るのと同じ形になります。これは見た目ではなく勾配を変えるため、それを使って作られた村は、使わなかった村とは一致しません。

**頭上のフレーム。** `villagePathBridgeFrameLeast` 行以上の橋の区間は、`villagePathBridgeFrameBlock` でブロックを指定すると、路面の上にフレームを持ちます。両側に柱を立て、上に梁を渡し、その下の頭上の空間は `villagePathBridgeFrameHeight` ブロックです。長い橋では複数が立ち、`villagePathBridgeFrameRun` 行ごとに、区間の中央に対して対称に配置されるため、同じ橋には常に同じフレームが付きます。別の道路が橋と交差する行は開けたままにされ、桟橋にはフレームがまったく付きません。桟橋は橋ではないからです。

**桟橋。** 水の上へ伸びて何もないところで終わる道路は、`villagePathPiers` に少なくとも1つスタイルを指定すると、どこにも通じない橋ではなく桟橋になります。複数のエントリがある場合、桟橋ごとにワールドのシード値と桟橋の端から1つのスタイルが抽選されるため、同じワールドでは常に同じ桟橋ができます。どのスタイルでも、桟橋は支持ブロックの杭の上に立ち、路面の両端で4行ごとに下の水底まで打ち込まれます。路面は橋のブロック、柵と柱は柵のブロック、杭は支持ブロックでできています。

| 値          | 説明                                                                         |
| ----------- | ---------------------------------------------------------------------------- |
| `railed`    | 線も歩道の帯もない飾りのない全幅の路面を保ち、奥の端を柵のブロックで塞ぎます |
| `pilings`   | 両側の柵を4行ごとの柱に開き、同じ支柱の上に立てます                          |
| `boardwalk` | 路面を道路の中心部分の幅まで狭めます                                         |

**桟橋の荷物。** `villagePathPierCargo` は桟橋の上に荷物を置きます。1行おきに、両側で1回ずつリストを抽選し、柵から1列内側に置きます。これにより、路面の中央は歩ける状態に保たれ、柵のある端の行は混み合わず、荷物同士が隣り合うこともありません。チェストを2つ隣り合わせに置くと1つのラージチェストになってしまうためです。山は、すべてのブロックが収まる場所にだけ置かれ、同じブロックを異なる高さで2回指定すると、桟橋に大きさの違う山ができます。

| 値                          | 説明                                             |
| --------------------------- | ------------------------------------------------ |
| `<block>=<weight>`          | ブロックとその場所の割合で、1段の高さで置きます  |
| `<block>=<weight>,<height>` | 同じですが、1から8までのその高さまで積み重ねます |
| `empty=<weight>`            | 路面を空けておく割合です                         |

チェストなど、戦利品のインベントリを持つブロックは、バニラのチェストと同じように、プレイヤーが最初に開いたときに抽選され、`villagePathPierLoot` から中身が入ります。組み込みのテーブルは、簡単に集められる海の漂着物です。パックはこれを、`resourcedatapackloader` 名前空間の下に自前の `loot_tables/chests/pier_cargo.json` を同梱するか、独自のテーブルの名前を指定することで置き換えます。

#### 村のトンネル

*村*

| 設定                          | 種類     | デフォルト | 説明                                                                                                                                                                                                                                                                                                                |
| ----------------------------- | -------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | ブロック | 空         | 道路が丘を切り開くのではなく掘り抜く場所で、掘り抜いた穴の両側の壁と、その上の天井の内張りにするブロックです。空の場合、トンネルは掘らず、道路はこれまでどおり丘を切り開いて通ります                                                                                                                                |
| `villagePathTunnelDepth`      | 数値     | `10`       | 区間を切り開かずに掘り抜くために、路面の上にどれだけの地面がなければならないかです。それだけの深さに埋まった隆起が12行以上続く場合、道路は水平に保たれて掘り抜かれ、浅い進入部は切り開かれます。それより短い隆起はこれまでどおり切り開かれます。`villagePathTunnelBlock` でブロックを指定した場合にだけ数えられます |
| `villagePathTunnelLightBlock` | ブロック | 空         | トンネルの天井の中央線に沿って埋め込む明かりです。空の場合は明かりを付けません                                                                                                                                                                                                                                      |
| `villagePathTunnelLightRun`   | 数値     | `8`        | その明かりの間隔（ブロック数）です。ワールド座標に固定されているため、ある道路パーツの明かりは次のパーツへ続き、その位置に届かない短いトンネルは、中央に1つだけ明かりが付きます                                                                                                                                     |

**トンネル。** トンネルのブロックがないと、丘にぶつかった道路は、1行あたり最大1ブロックずつ丘を登り、短い隆起でも2ブロックより深くは切り開きません。`villagePathTunnelBlock` でブロックを指定すると、道路の上に `villagePathTunnelDepth` 以上の高さが少なくとも12行続く隆起は、代わりに掘り抜かれます。道路は隆起の全体を通して高い側の高さを保ち、それだけの地面が上にある行はすべて、高さ4ブロックの穴が掘られて、壁と天井は内張りのブロックになり、出入口の手前の浅い行は進入路として切り開かれます。丘ではなく、上を越えられない山の斜面にぶつかった道路も、登りません。到達した高さを保ったまま反対側を探し、パーツが本来終わるはずだった位置から最大98行先まで進みます。その範囲内で見つかり、間の地面に他のパーツがない場合、パーツは反対側の出入口に出るように延長されるため、トンネルは必ず通り抜けます。見つからなければ、道路は山の麓で止まり、中には入りません。通り全体、つまり車線、ライン、歩道のすべてが通り抜け、天井から `villagePathTunnelLightBlock` が `villagePathTunnelLightRun` ブロックごとに照らし、街灯の柱と路肩の飾りは出入口で止まります。交差点は決して掘り抜かれないため、交差する通りは必ず屋外で道路と出会います。道路が掘り抜く区間に沿って区画は置かれず、通りも分岐しないため、家がトンネルに面することも、トンネルに交差点が切り込まれることもありません。ほかに区画の置き場所が見つからない地区では、そこに敷く通りが少なくなります。

#### 村の下水道

*村*

| 設定                       | 種類       | デフォルト        | 説明                                                                                                                                                                                                                                                                                                                     |
| -------------------------- | ---------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSewerBlock`        | ブロック名 | なし              | 村の通りと路地の下で、下水道の内張りにするブロックです。床、両側の壁、天井に使います。空の場合、下水道は掘りません                                                                                                                                                                                                       |
| `villageSewerDepth`        | 数値       | `8`               | 通り自身の路面の下に、下水道の床がどれだけ下がっているかです。下水道は上の通りに従うため、上り坂の通りの下では下水道も上ります                                                                                                                                                                                           |
| `villageSewerHeight`       | 数値       | `3`               | 通路の上の頭上の空間のブロック数です                                                                                                                                                                                                                                                                                     |
| `villageSewerWidth`        | 数値       | `5`               | 両側の壁を含めた、下水道の横幅です。偶数は切り上げられ、水路が中央を保つようにします                                                                                                                                                                                                                                     |
| `villageSewerWaterBlock`   | ブロック名 | `minecraft:water` | 中央の水路を満たすものです。空の場合、水路は乾いたままです                                                                                                                                                                                                                                                               |
| `villageSewerWalkBlock`    | ブロック名 | なし              | 水路の両側の通路の表面に使うものです。空の場合、内張りのブロックの上を歩きます                                                                                                                                                                                                                                           |
| `villageSewerLightBlock`   | ブロック名 | なし              | 水路の上の天井に埋め込む明かりのブロックです。空の場合は明かりを付けません                                                                                                                                                                                                                                               |
| `villageSewerLightRun`     | 数値       | `8`               | その明かりの間隔（ブロック数）です。ワールド座標に固定されているため、ある道路パーツの明かりは次のパーツへ続きます                                                                                                                                                                                                       |
| `villageSewerLadderBlock`  | ブロック名 | なし              | マンホールの縦穴を登るためのブロックで、通りから下水道の通路まで縦穴に沿って設置します。空の場合、縦穴は何も付けずに開いたままです                                                                                                                                                                                       |
| `villageSewerCoverBlock`   | ブロック名 | なし              | マンホールの蓋になるブロックで、通りや路地が交わる東西の通りに、地面と面一に設置します。その通りが下水道のループと交差する広場にも設置します。木のトラップドアが一般的な選択です。鉄のものはレッドストーン信号を受けつけ、プレイヤーが手で開けられないため、下水道に入れなくなります。空の場合、縦穴の口は開いたままです |
| `villageSewerMossBlock`    | ブロック名 | なし              | 内張りのところどころに混ぜる2つ目のブロックで、たとえば普通の石に混ぜる苔むした石です。空の場合、下水道は全体を1種類のブロックで内張りします                                                                                                                                                                             |
| `villageSewerMossChance`   | 0から100   | `25`              | 内張りのブロックのうち、その2つ目のブロックになる割合（パーセント）です。ワールドのシード値からブロックの位置ごとに抽選されるため、同じ下水道は常に同じ仕上がりになります                                                                                                                                                |
| `villageSewerVineBlock`    | ブロック名 | なし              | 下水道の壁の内側のところどころに掛けるブロックで、たとえばツタです。接している壁にくっつきます。空の場合は何も掛けません                                                                                                                                                                                                 |
| `villageSewerVineChance`   | 0から100   | `20`              | 壁の隣のセルのうち、それが付く割合（パーセント）です。ワールドのシード値からブロックの位置ごとに抽選されるため、同じ下水道は常に同じように掛かります                                                                                                                                                                     |
| `villageSewerWellEntrance` | 真偽値     | `true`            | `true`：井戸の周りの広場の環の下に下水道の環状部が通り、すべての通りの下水道がそこを通り、東西の通りがそれと交わる各側の広場にマンホールがあって環状部へ下りるので、下水道は町の中心に入口のある1つの連結したシステムになります。`false`：各通りの下水道は井戸で終わり、広場から下りる手段はありません                   |

**下水道。** `villageSewerBlock` を指定すると、すべての通りと路地の下、その通り自身の路面から `villageSewerDepth` ブロック下に下水道が掘られます。これは独立したネットワークではなく、道路に従うものです。通りが進む所に下水道も進み、通りが曲がる所で曲がり、通りが上る所で上り、2本の下水道は、上の通りが交わるために、交差点の下で出会います。通りや路地が別の道路に突き当たって終わる所では、その下水道はその道路の下を走り続けて、もう一方の下水道につながります。袋小路の膨らみと、橋にかかった行には下水道はありません。断面は、内張りの床、中央の `villageSewerWaterBlock` で満たした水路、両側の `villageSewerWalkBlock` を表面にした通路、`villageSewerHeight` ブロックの頭上の空間、内張りの天井からなり、両側の壁を含めて幅 `villageSewerWidth` です。`villageSewerLightBlock` は、`villageSewerLightRun` ブロックごとに水路の上の天井に明かりを埋め込みます。下水道は上の通りに影響が出るほど高く上がることはなく、道路とワールドの底の間に余地がない区間は、無理に詰め込まず省かれます。

#### 村の鉄道

*村*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

鉄道の路線は、村全体を1つの軸で横切り、両端で村の最後のパーツを越えてさらに続く、直線の線路です。最初の通りより前に敷かれるため、町はその周りに成長します。路線の上に家は建たず、通りは路線をまっすぐ横切ることだけができ、そこから分岐するものはありません。道路と同様に、`terrainAdaptation` が必要です。`villageRailLines` のデフォルトは `0` で、敷かない設定のため、村は従来のままです。

| 設定                             | 種類               | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                      |
| -------------------------------- | ------------------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 数値               | `0`        | 各村を通る路線の数です。`0` の場合は敷きません                                                                                                                                                                                                                                                                                            |
| `villageRailSpacing`             | 数値               | `48`       | 同じ村の、ある路線の線路敷きと次の路線との間に空けておく、更地のブロック数の最小値です。`1` なら路線を1ブロックの間隔で並べるため、パックはこれで平行な路線の操車場を作ります                                                                                                                                                             |
| `villageRailDirection`           | テキスト           | `any`      | 路線の走る向きです。`ew` は東西、`ns` は南北、`any` は村ごとに抽選します。`e`、`w`、`n`、`s` も同じように読み取られます                                                                                                                                                                                                                   |
| `villageRailWidth`               | 数値               | `3`        | 線路敷きの最小の幅です。`3` なら中央に1本の線路、`5` なら2本を通せます。それより多い線路を求められた線路敷きは、収まるように広がります                                                                                                                                                                                                    |
| `villageRailTracks`              | 数値               | `0`        | 1つの線路敷きが載せる線路の数で、横に並べて `villageRailTrackGap` の間隔で置きます。**線路敷きはそのすべてを収めるように広がる**ため、線路3本は3本の路線にならず、1つの線路敷きを共有します。`0` の場合、幅5未満の線路敷きには1本、それより広いものには2本を敷きます                                                                      |
| `villageRailTrackGap`            | 数値               | `2`        | 線路敷きの上の線路同士の、中心から中心までのブロック数です。許される最小の `2` なら線路敷きが線路の間に1ブロック残るため、隣り合ったレールのように互いにカーブしてつながることがありません                                                                                                                                                |
| `villageRailBlock`               | ブロック           | 空         | 線路です。空の場合、トロッコが走るバニラのレールを敷きます。それ以外のブロックはそのまま敷かれます                                                                                                                                                                                                                                        |
| `villageRailTrackSeat`           | `auto`、`on`、`in` | `auto`     | 線路の据え方です。`auto` はレールのブロックを線路敷きの上に置き、それ以外のブロックは線路敷きの表面に面一に埋め込みます。`on` は常に線路敷きの上に置き、`in` は常に線路敷きに埋め込みます。線路敷きに埋め込むと、パックはトロッコ用のレールではなく、鉄ブロックやハーフブロックで線路の見た目を作れ、その場合、踏切は舗装と面一に通ります |
| `villageRailBedBlock`            | ブロック           | 空         | 線路の下の線路敷きです。空の場合は砂利を敷きます                                                                                                                                                                                                                                                                                          |
| `villageRailTieBlock`            | ブロック           | 空         | `villageRailTieRun` 行ごとに線路敷きを横切って置く枕木です。空の場合は板材を敷きます                                                                                                                                                                                                                                                      |
| `villageRailTieRun`              | 数値               | `2`        | 枕木を何行おきに置くかです                                                                                                                                                                                                                                                                                                                |
| `villageRailShoulderBlock`       | ブロック           | 空         | 線路敷きの最も外側の列を整えるもので、線路の脇の保守用の通路であり、道路の歩道に対する鉄道側の答えです。空の場合は敷きません                                                                                                                                                                                                              |
| `villageRailShoulderWidth`       | 数値               | `1`        | その路肩が各側で何列の幅かで、`villageRailWidth` の外側に加えられます                                                                                                                                                                                                                                                                     |
| `villageRailPowerBlock`          | ブロック           | 空         | `villageRailPowerRun` 行ごとに路線へ組み込む、動力付きの線路です。空の場合はバニラのパワードレールを使い、レールでないブロックは単にそこに置かれます                                                                                                                                                                                      |
| `villageRailPowerBase`           | ブロック           | 空         | 動力付きの線路に動力を供給するため、その下に置くものです。空の場合はレッドストーンブロックを使います                                                                                                                                                                                                                                      |
| `villageRailPowerRun`            | 数値               | `0`        | バニラのレールの線路に、数行おきにレッドストーンブロックの上のパワードレールを組み込み、トロッコが走り続けるようにします。`0` の場合は何も動力を付けず、バニラのレール以外の線路では無視されます                                                                                                                                          |
| `villageRailSupportBlock`        | ブロック           | 空         | 架台の下の柱です。空の場合は原木を使います                                                                                                                                                                                                                                                                                                |
| `villageRailDeckBlock`           | ブロック           | 空         | 架台が線路敷きを載せる床です。空の場合は板材を使います                                                                                                                                                                                                                                                                                    |
| `villageRailBarrierBlock`        | ブロック           | 空         | 架台の床の両端に沿った柵です。空の場合は立てません                                                                                                                                                                                                                                                                                        |
| `villageRailBridgeFrameBlock`    | ブロック           | 空         | 長い架台にかける頭上のフレームで、床の両側に柱を立て、上に梁を渡します。フレームのあるすべての行は、その支柱も線路敷きまで伸ばします。空の場合は作りません                                                                                                                                                                                |
| `villageRailBridgeFrameTopBlock` | ブロック           | 空         | そのフレームの上に渡す梁です。空の場合は `villageRailBridgeFrameBlock` を使います                                                                                                                                                                                                                                                         |
| `villageRailBridgeFrameHeight`   | 数値               | `4`        | フレームが床の上に空ける頭上の空間のブロック数で、梁はその1ブロック上に置かれます                                                                                                                                                                                                                                                         |
| `villageRailBridgeFrameRun`      | 数値               | `24`       | 架台が複数のフレームを置けるほど長いとき、フレーム同士を何行離すかです                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameLeast`    | 数値               | `24`       | フレームが付く最も短い架台です。それより短い架台は飾りなしのままです                                                                                                                                                                                                                                                                      |
| `villageRailTunnelBlock`         | ブロック           | 空         | 路線が丘を掘り抜く場所の、壁と天井の内張りです。空の場合、トンネルは掘らず、どの丘も切り開きます                                                                                                                                                                                                                                          |
| `villageRailTunnelDepth`         | 数値               | `6`        | 区間を切り開かずに掘り抜くために、線路敷きの上にどれだけの地面がなければならないかです。`villageRailTunnelBlock` が必要です                                                                                                                                                                                                               |
| `villageRailTunnelLightBlock`    | ブロック           | 空         | 鉄道トンネルの天井の中央線に沿って埋め込む明かりです。空の場合は明かりを付けません                                                                                                                                                                                                                                                        |
| `villageRailTunnelLightRun`      | 数値               | `8`        | そのトンネルの明かりの間隔（ブロック数）で、ワールド座標に固定されているため、パーツ同士で一致します                                                                                                                                                                                                                                      |
| `villageRailClimb`               | 数値               | `8`        | 路線が1ブロック上り下りするごとに、水平に走る行数です。`1` なら道路と同じ急勾配になります                                                                                                                                                                                                                                                 |
| `villageRailTail`                | 数値               | `48`       | 路線が両端で村の最後のパーツを越えてどこまで続くかです                                                                                                                                                                                                                                                                                    |

**路線の通り方。** 路線は `villageRailDirection` が指定する軸に沿って平行に走り、井戸の広場から順に、最初は片側、次に反対側へと離れて配置され、それぞれが自身の線路敷きと次の路線の線路敷きとの間に、少なくとも `villageRailSpacing` ブロックの更地を保ちます。路線は広場や区画を通ることはなく、最初の通りより前に敷かれるため、村のすべての通りと家はそれを避けて配置され、村が配置し終わったあとに、成長した村に両端の `villageRailTail` を加えた長さまで切り詰められます。

**勾配。** 鉄道は道路のようには登りません。線路敷きは長い区間でならした地面に従い、高さは最大でも `villageRailClimb` 行ごとに1ブロックだけ変わります。地面が3ブロックを超えて落ち込む場所では、路線は架台の上を走り、`villageRailSupportBlock` の柱の上に `villageRailDeckBlock` を4行ごとに載せます。谷の上でも水の上でも同じです。地面が上がる場所では、路線は切り開かれ、または線路敷きの上の地面が12行以上にわたって `villageRailTunnelDepth` の深さになると、`villageRailTunnelBlock` で掘り抜かれます。路線の全長にわたって、線路敷きの上に4ブロックの空間が確保されます。架台は端から端まで同じ高さにあり、その両側の線路敷きは坂を上り下りしてその高さに合わせます。架台を水平に保つことと勾配の進み具合が食い違う場合は、水平が優先され、その隣の坂は `villageRailClimb` の指定より早く段差が付くことがあります。`villageRailBridgeFrameLeast` 行以上の架台は、`villageRailBridgeFrameBlock` でブロックを指定すると頭上のフレームを持ち、`villageRailBridgeFrameRun` 行ごとに、架台の中央に対して対称に配置され、フレームのあるすべての行は、その支柱も線路敷きまで伸ばします。道路が路線と交差する行は開けたままにされます。

**交差。** 通りは路線をまっすぐ横切り、線路敷きの両端から7ブロック以上先まで続きます。路線の上、またはその7ブロック以内で終わるはずだった通りは、勾配が許せば路線の向こうまで続けられ、そうでなければ線路敷きの7ブロック手前で止められます。路線の上で始まる、または路線に沿って走る通りは拒否されます。交差部では、通りが路線に合わせて勾配が付けられ、その逆はありません。通りは、歩ける勾配で両側からその高さまで坂を上り下りします。舗装は路面を保ち、線路はその1ブロック上を横切るため、トロッコは道路を渡り、村人は線路を渡れます。丘を掘り抜いた路線とは交差しません。通りはトンネルの上を通ります。

**玄関先。** `terrainAdaptation` が `true` の場合、村の建物は自身の範囲の外に階段ブロックを敷きません。バニラがドアの前に置く玄関先の階段は省かれます。道路に面した部分と区画の周囲の整地が、地面をドアまで自分でつなぐためです。

**線路。** `villageRailBlock` が空の場合、線路は路線に沿って向きを合わせたバニラのレールで、`villageRailPowerRun` は数行おきにレッドストーンブロックの上のパワードレールを置いて、トロッコが路線全体を走れるようにします。鉄ブロックや鉄格子など別のものを使いたいパックは、それを指定すれば、路線はそのブロックのまま整えられます。

#### 村の地下鉄

*村*

| 設定                            | 種類     | デフォルト | 説明                                                                                                                                                                                          |
| ------------------------------- | -------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | 数値     | `0`        | 村が掘る地下鉄の路線の数です。0の場合は何も掘らず、何も抽選しないため、村は地下鉄がない場合とまったく同じように配置されます                                                                   |
| `villageSubwayDepth`            | 数値     | `24`       | 線路敷きが地表の何ブロック下にあるかです。路線はその上の地面から勾配が付けられるため、水平に走るのではなく、その深さで土地に沿います                                                          |
| `villageSubwaySpacing`          | 数値     | `64`       | 村の地下鉄の路線同士を、どれだけ離しておくかです                                                                                                                                              |
| `villageSubwayDirection`        | 文字列   | `any`      | 地下鉄の路線が走る向きです。`ew` は東西、`ns` は南北、`any` は村ごとに抽選します                                                                                                              |
| `villageSubwayWidth`            | 数値     | `3`        | 路肩を除いた、線路敷きの幅です                                                                                                                                                                |
| `villageSubwayTracks`           | 数値     | `0`        | 線路敷きが載せる平行な線路の本数です。0の場合、幅が許す限りの本数にします                                                                                                                     |
| `villageSubwayTrackGap`         | 数値     | `2`        | 平行な線路同士の間隔です                                                                                                                                                                      |
| `villageSubwayBlock`            | ブロック | 空         | 線路のブロックです。空の場合はバニラのレールを敷きます                                                                                                                                        |
| `villageSubwayTrackSeat`        | 文字列   | `auto`     | 線路を線路敷きの上に置くか、中に埋め込むか、または `auto` でブロックに任せるかを指定します                                                                                                    |
| `villageSubwayBedBlock`         | ブロック | 空         | 線路敷きを作るブロックです。空の場合は砂利を使います                                                                                                                                          |
| `villageSubwayTieBlock`         | ブロック | 空         | 枕木として線路敷きを横切って置くブロックです。空の場合は板材を使います                                                                                                                        |
| `villageSubwayTieRun`           | 数値     | `2`        | 枕木を何ブロックおきに置くかです                                                                                                                                                              |
| `villageSubwayShoulderBlock`    | ブロック | 空         | 線路敷きの両側のブロックです。空の場合、路肩は設けません                                                                                                                                      |
| `villageSubwayShoulderWidth`    | 数値     | `1`        | その路肩の幅です                                                                                                                                                                              |
| `villageSubwayPowerBlock`       | ブロック | 空         | 動力付きの線路のブロックです。空の場合はバニラのパワードレールを使います                                                                                                                      |
| `villageSubwayPowerBase`        | ブロック | 空         | 動力付きの線路を駆動するため、その下に置くブロックです。空の場合はレッドストーンブロックを使います                                                                                            |
| `villageSubwayPowerRun`         | 数値     | `0`        | 動力付きの線路を何ブロックおきに置くかです。0の場合は置きません                                                                                                                               |
| `villageSubwayTunnelBlock`      | ブロック | 空         | 掘り抜いた穴の内張りにするブロックで、両側の壁とその上の天井です。空の場合、穴とその駅は内張りなしで掘られます                                                                                |
| `villageSubwayTunnelLightBlock` | ブロック | 空         | トンネルの天井に埋め込む明かりのブロックです。空の場合は明かりを付けません                                                                                                                    |
| `villageSubwayTunnelLightRun`   | 数値     | `8`        | その明かりの間隔（ブロック数）で、ワールド座標に固定されているため、パーツ同士で一致します                                                                                                    |
| `villageSubwayClimb`            | 数値     | `8`        | 路線が1ブロック上下するまでに、何ブロック走るかです                                                                                                                                           |
| `villageSubwayTail`             | 数値     | `48`       | 路線が止まる前に、村自身のパーツを越えてどこまで走るかです                                                                                                                                    |
| `villageSubwaySurfaces`         | 数値     | `25`       | 地下鉄の路線が片端で地表まで上り、そこから通常の鉄道として続く確率（100分率）で、背後がトンネル、前方が地上の線路になります。`0` の場合、すべての地下鉄が全長にわたって地下に埋まったままです |

**地上への上昇。** `villageSubwaySurfaces` は、路線が端から端まで地下に埋まったままでいる代わりに、片端で地表まで上り、そこから通常の鉄道として続く確率（100分率）で、背後がトンネル、前方が地上の線路になります。上昇は `villageSubwayClimb` に従い、その行数ごとに1ブロックです。そのため、深さ `villageSubwayDepth` の路線は、坂だけで深さ×上昇率の行数を使い、その名に値するには、その先にかなりの長さが必要です。両方の余地がない路線は、単に地下に留まります。駅のある短い路線では、`villageSubwayClimb` を上げれば両方の余地ができます。

#### 地下鉄の駅

*村*

| 設定                         | 種類     | デフォルト             | 説明                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ---------------------------- | -------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | 数値     | `0`                    | 駅のホール（空間）の長さ（ブロック数）で、路線が井戸に最も近い行を中心にします。0の場合、駅は一切作りません                                                                                                                                                                                                                                                                                                                |
| `villageSubwayStationRun`    | 数値     | `0`                    | 井戸の駅に加えて、路線に沿ってさらに駅を何ブロックおきに置くかです。それぞれは、受け入れられる地面を探して少しずつ路線に沿ってずれ、見つからない場所では省かれます。0の場合は、その1つだけを作ります                                                                                                                                                                                                                       |
| `villageSubwayStationRepeat` | 数値     | `12`                   | 駅の構造物の何層分を繰り返すかです。1つの構造物でどの深さにも対応でき、縦穴はこの帯の完全な複製を重ねて伸び、通路が余りを吸収します。階段のちょうど1回転分でなければ、階段がつながりません。`0` の場合、構造物は伸びません                                                                                                                                                                                                 |
| `villageSubwayStationFoot`   | 数値     | `4`                    | 駅の構造物の最下部の何層を、繰り返す部分の前に1回だけ敷くかです。床とホームへの出入口はここに含まれます                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayPlatformWidth` | 数値     | `3`                    | ホームを作るために、線路敷きの両側で空間をどれだけ広げるかです                                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayPlatformBlock` | ブロック | 空                     | ホームの床に使うブロックです。空の場合、トンネルの内張りで床を張ります                                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayStation`       | テキスト | 空                     | すべての駅を作る構造物ファイルで、`mypack:subway_station` のように名前を付け、そのパックの `structures` フォルダーから読み込みます。そのブロックは作ったとおりに敷かれ、スポンジはトンネルの内張りを表し、空気のセルはくり抜かれるため、地下に立つのは説明ではなく構造物そのものです。路線に駅が作られるのは、これが読み込める構造物を指定しているときだけで、空の場合や読み込めない名前の場合は、駅はまったく作られません |
| `villageSubwayRailingBlock`  | ブロック | `minecraft:iron_bars`  | 階段が通りに開く場所で、駅の階段の頭の周りに巡らす手すりのブロックで、誰も井戸に歩いて入らないようにします。空の場合、階段の頭に手すりは付きません                                                                                                                                                                                                                                                                         |
| `villageSubwayBenchBlock`    | ブロック | `minecraft:oak_stairs` | 駅のホームと階段の頭の脇に置くベンチの座面です。階段ブロックは路線と反対側に向けて置かれ、ベンチに見えます。どのブロックでも使えます。空の場合、ベンチは置きません                                                                                                                                                                                                                                                         |
| `villageSubwayBenchEndBlock` | ブロック | `minecraft:log`        | 駅のベンチの両端の肘掛けです。空の場合、座面の両端はむき出しのままです                                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayBenchLength`   | 数値     | `5`                    | 駅のベンチの長さで、肘掛けを含みます。`0` の場合、ベンチは置きません                                                                                                                                                                                                                                                                                                                                                       |

**駅。** 地下鉄の路線は、`villageSubwayStationLength` を設定し、`villageSubwayStation` が読み込める構造物を指定すると、井戸にいちばん近い場所に駅ができ、さらに路線に沿って `villageSubwayStationRun` ブロックごとに駅ができます。それぞれは、地面が受け入れられる場所を探して前後に数ブロックずれ、すでに確保された駅を避け、実現できる場所が近くにない場合は単に省かれるため、入口のない空間が路線にあることはありません。空間は、線路敷きを `villageSubwayPlatformWidth` だけ両側に広げ、床は `villageSubwayPlatformBlock`、壁と天井はトンネルの内張りで作られ、トンネル自身の `villageSubwayTunnelLightBlock` と `villageSubwayTunnelLightRun` で照らされます。ホームから通路が階段室へ伸び、階段室は道路の下ではなく道路の脇で通りまで上り、井戸の広場や家の中を通ることはありません。上りが長すぎてまっすぐ進めない場合は、通路がまず空間に沿って折り返します。通りの高さには `villageSubwayRailingBlock` の手すりが階段の頭を囲み、手前の端は入口として開けてあります。`villageSubwayBenchBlock` のベンチは、`villageSubwayBenchEndBlock` の肘掛けが付き、長さは `villageSubwayBenchLength` で、ホームの上と、階段の頭の脇にも置かれます。

**駅を手作業で作ります。** `villageSubwayStation` は、すべての駅を作る構造物ファイルを指定します。これがないと、駅は作られません。これは、設定で説明した形ではなく、誰かが作った形をパックに同梱するための方法です。ワールドで作り、任意のブロックで構造物に印を付け、書き出して、パックに入れて配置します。そのブロックは作ったとおりに敷かれ、スポンジはトンネルの内張りを表し、空気のセルはくり抜かれます。1つの構造物でどの深さにも対応できるのは、中間が繰り返されるからです。最下部の `villageSubwayStationFoot` 層は1回だけ敷かれ、床とホームへの出入口を含み、そのあと次の `villageSubwayStationRepeat` 層の完全な複製が、構造物が通りに届くまで積み重なります。この帯は階段のちょうど1回転分でなければならず、そうでないと2つの複製の継ぎ目で階段がつながりません。構造物は通りへの自前の開口部を持ちます。

#### 鉄道の接続

*村*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

鉄道の接続は、隣り合う村を1つのネットワークにつなげます。村は村のグリッド（`structureSpacing`）の1マスにつき1つずつ作られ、接続は2つのマスの境目に沿って敷かれます。各村の最初の路線は、末端を越えて支線としてさらに続き、境目までまっすぐ伸びて、境目に沿って直角に敷かれた幹線とつながります。幹線は一方の支線からもう一方の支線までを結び、どちらの先にも伸びません。これには `villageRailLines` が必要です。地上の路線がないパックでは `villageSubwayLines` が必要です。`villageRailLinks` のデフォルトは `false` です。

| 設定                           | 種類       | デフォルト | 説明                                                                                                                                                      |
| ------------------------------ | ---------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false | `false`    | `true` の場合、最初の路線が境目をはさんで向かい合っている、隣り合う村をつなげます。`false` の場合、隣り合う村は鉄道でつながれません                       |
| `villageRailLinkLeast`         | 数値       | `128`      | 敷く接続の最短の長さで、支線と幹線と支線の合計（ブロック数）です                                                                                          |
| `villageRailLinkMost`          | 数値       | `1024`     | 敷く接続の最長の長さで、支線と幹線と支線の合計（ブロック数）です                                                                                          |
| `villageRailLinkBridgeMost`    | 数値       | `96`       | 接続に必要になりうる橋の最大の長さです。それより広い水や深い落差を越える接続は敷かれません                                                                |
| `villageRailLinkTunnelMost`    | 数値       | `192`      | `villageRailTunnelBlock` がトンネルを掘る場合に、接続に必要になりうるトンネルの最大の長さです。それ以上掘ることになる接続は敷かれません                   |
| `villageRailLinkStation`       | テキスト   | `both`     | 幹線の直前の各支線にある駅です。`both` は線路の両側にホームを作り、`one` は幹線へ向かって到着する列車の左側に1つだけホームを作り、`none` は何も作りません |
| `villageRailLinkStationLength` | 数値       | `16`       | 駅のホームの長さ（行数）です。`0` の場合、駅は作りません                                                                                                  |
| `villageRailLinkPlatformWidth` | 数値       | `3`        | 各ホームの幅（ブロック数）です                                                                                                                            |
| `villageRailLinkPlatformBlock` | ブロック   | 空         | ホームを作るブロックです。空の場合は石レンガを使います                                                                                                    |

**どの村がつながるか。** 2つの村がつながるのは、隣り合うマスに立っていて、最初の路線が両者の境目を横切る軸に沿って走っており、井戸から井戸まで線路に沿って測った接続の全長が `villageRailLinkLeast` から `villageRailLinkMost` ブロックの間に収まる場合だけです。判断のすべてはシード値と2つの村の位置から決まるため、どちらの村やチャンクが先に作られても、同じ結果になります。丸ごと建てられない接続は、半分だけ建てられることなく、まったく敷かれません。設定が許すより長い橋やトンネルが必要になる場合、ワールドボーダーを越える場合、森の洋館にぶつかる場合、2つの村が `structureSeparation` で許される距離より近くなる場合、マスの角に近すぎる場所に合流部ができる場合が該当します。幹線は、実際に作られた村に向かってしか敷かれません。`structureMost` などの上限で隣の村が止められたり、小さすぎて残らなかったりした場合は、幹線の半分も、村自身の末端を越える支線も作られません。固定された村も、1マスにつき1つで、同じようにつながります。2つの固定があるマスは、どちらにもつながりません。他の村は、互いに避け合うのと同じように、成長するときに接続の支線と幹線を避けます。

**勾配。** 支線と幹線は鉄道の路線なので、上の `villageRailClimb` と架台とトンネルの設定に従って、村の路線とまったく同じように勾配が付けられ、橋が架けられ、トンネルが掘られ、交差されます。支線が幹線に出会う場所では、両方が水平になり、その隣の駅も水平になります。

**合流部。** 支線は、幹線の手前側の線路にだけつながります。その線路は、支線の中央が出会う場所で途切れ、支線の左の線路は左にカーブして合流し、右の線路は右にカーブして合流し、奥の線路はそのまま通り抜けます。線路が2本の場合、幹線が上に、支線が下から来ると次のようになります。

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` は線路敷き、`o` は線路です。2本の支線が互いに数ブロック以内に到着しそうな場合、2つ目の村の最初の路線は1つ目に合わせて位置をずらし、2本は代わりに十字路で交わります。各支線は、上と同じように自身の手前側の線路にだけ合流し、幹線の線路はどちらも支線の中心で途切れ、他の線路と交差するレールはありません。

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

幹線が単線の場合、もう一方の支線に渡す2本目の線路がないため、支線同士が単線の上で正面からぶつかる接続は敷かれません。単線の場合、支線の線路は左へ幹線の線路にカーブしながらつながり、そのカーブの先の幹線の線路はそこで終わります。カーブの形は固定して設定されるため、バニラのレールは合流部が描かれた場所だけで曲がり、ほかの場所では曲がりません。

**駅。** 合流部の手前の支線の最後の数行は駅です。ホームは `villageRailLinkPlatformBlock` でレールと同じ高さに作られ、外側の端に沿って `villageSubwayRailingBlock` の手すりを巡らし、各ホームの途中に `villageSubwayBenchBlock` のベンチを置きます。

**地下鉄。** 地下鉄の路線だけがあるパックでは、接続は村の最初の地下鉄の路線を使います。路線は地中から幹線へ向けて上り、その坂は `villageSubwayDepth` に `villageSubwayClimb` を掛けた行数の長さになり、地表で駅と合流部に達します。この種類の村は片側だけでつながり、それは接続が短い側で、幹線は `villageRail` の設定で作られた地上の鉄道です。支線にその坂と駅の余地がない場合は、代わりに幹線が地下鉄に降りてきます。接続全体、つまり支線と幹線が `villageSubwayDepth` の地下にとどまり、`villageSubway` の設定で作られ、駅のない同じ合流部で出会います。

#### 村の装飾

*村*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 設定                  | 種類                   | デフォルト | 説明                                                                                                                                                                                    |
| --------------------- | ---------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | `name=weight` のリスト | なし       | このパック自身のワールド生成を、村の道路の路肩に点在させます。名前はワールド生成のレジストリキー、重みはそのエントリが場所に占める割合、`empty=weight` は何も置かずに残す場所の割合です |
| `villageDecorSpacing` | 整数、1から16          | `3`        | 村の道路の各側に沿った、装飾の場所の間隔（ブロック数）です。1から16の範囲に収められます。間隔より幅の広いテンプレートは、隣と詰まることがあります                                       |

`villageDecor` は、パック自身のワールド生成を村の道路の路肩に点在させます。これによって、村が何もない草地に家が立っているだけには見えなくなります。各エントリは `name=weight` で、名前はワールド生成のレジストリキー `mypack:street_flowers`、重みはそのエントリが場所に占める割合です。名前 `empty` は何も置かずに残す場所の割合で、これは正しく指定すべきものです。これがないリストはどの路肩のどの場所も埋めてしまい、村が通りではなく苗木畑のようになってしまいます。

場所は道路の各側に沿って `villageDecorSpacing` ブロックの間隔で並び、デフォルトでは3です。数えるのはワールド座標からなので、間隔は道路のあるパーツから次のパーツへそのまま続きます。間隔より幅の広いテンプレートは、隣と詰まることがあります。場所が村のどのパーツの内側にある場合、道路そのものの上、ドアの前、または地面が固いものの上に立つ空気でない場合は、飛ばされます。場所に何が生えるかは、ワールドのシード値とその場所自身から決まるため、同じワールドでは常に同じように点在します。

名前は `<namespace>/worldgen/*.json` にある通常のワールド生成のエントリを指すため、`decoration`、`tree`、`imprint` のどれでも使え、それぞれが自身のブロック、大きさ、散らばり方を保ちます。ここで使われるのはそのエントリの形だけです。バイオーム、ディメンション、高さ、希少性は、ワールド全体に自身をばらまく方法であり、村はそれらを参照しないため、路肩用のエントリは、ほかの用途を考えずに書くのがいちばんです。路肩は地面の上の空気なので、そのようなエントリは `replace` を `minecraft:air` に設定する必要があります。`replace` を指定しないものは、通常のデフォルトの `minecraft:stone` が使われ、ここでは何も置かれません。

`terrainAdaptation` が `true` の間は、場所に生えたものは村自身の整地から守られるため、路肩に立つ木は、次のチャンクが整えられるときに再び伐採されることはありません。`false` の場合は守る対象となる整地がなく、点在の結果は同じです。

#### バイオーム別の村の設定

*村*

**1つのバイオームだけ違う建て方にできます。** `settings` の中の `biomes` オブジェクトは、名前を付けたバイオーム専用の村の設定を持ちます。そのため、砂漠の村は砂岩の通りを敷き、平原の村はコンクリートを敷くといったことが、別々のパックにしなくてもできます。バイオームはID `minecraft:desert` か、Forgeのバイオームタイプ `SANDY`、`SNOWY`、`MESA`、`JUNGLE` などで指定します。正確なIDはタイプより先に調べられるため、一般的なルールを1つのバイオームだけ上書きできます。セクションの中で指定しなかったものは、すべてその上の通常の設定にフォールバックします。

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

道路、橋、鉄道、地下鉄、駅、下水道が取るすべてのブロック設定がこれに対応し、重み付きの混合の構文もセクションの外と同じように中で使えます。バイオームはパーツが作られるときに読み取られ、地面のバイオームが変わる場所ではブロックが取り直されるため、砂漠から出る道路や鉄道は、境界そのもので素材が変わります。ワールドの読み込み時のログには、パックがいくつのセクションを同梱したかが名前とともに記録され、デバッグがオンのときは、各バイオームがどのセクションを取ったか、またはどれも取らなかった場合は何に対応するはずだったかが記録されます。

### Blast Plaster

*各グループの役割*

爆発のあとに何が起こるかを、`<namespace>/blastplaster/*.json` で指定します。`default` ではパックが決められ、`global` ではパックのファイルは無視されてこのMod自身のデフォルトがBlast Plasterのコンフィグより優先され、`off` ではBlast Plasterを完全にBlast Plaster自身のコンフィグに戻します。

### 構造物

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| 設定                            | 種類                                               | デフォルト | 説明                                                                                                                                                                                                         |
| ------------------------------- | -------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureSpacing`              | `structure=chunks` のリスト                        | バニラ     | 構造物をどれだけ離してシードするかです。神殿、海底神殿、森の洋館、エンドシティ、要塞に効き、`mineshafts` では、バニラの配置方法にならって、その数のチャンクに1つという意味になります                         |
| `structureSeparation`           | `structure=chunks` のリスト                        | バニラ     | 同じ構造物の間に空けておく最小の距離です。海底神殿、森の洋館、エンドシティ、要塞、村に効き、村の場合は、グリッドが許すかどうかにかかわらず、ある村と次の村の間に空けるチャンク数の最小値になります           |
| `structureMinDistanceFromSpawn` | `structure=blocks` のリスト                        | バニラ     | ワールドスポーンからどれだけ離れてから、構造物の生成が始まるかです                                                                                                                                           |
| `structureBiomes`               | `structure=biome,biome` のリスト                   | バニラ     | 構造物が生成されるバイオームで、レジストリ名かバイオーム辞書のタイプで指定します。このバージョンではエンドが1つのバイオームなので、エンドシティを除くすべての構造物に効きます                                |
| `structureBiomesAreBlacklist`   | `structure=true` または `structure=false` のリスト | `false`    | 各構造物のバイオームリストの向きです                                                                                                                                                                         |
| `structureSpawns`               | `structure=entity:weight:least:most` のリスト      | バニラ     | 周囲のバイオームの指定にかかわらず、構造物がスポーンさせるモブです。このようなリストを持つのは神殿、海底神殿、ネザー要塞だけで、等号のあとを空にすると、その構造物は自前のものを何もスポーンさせなくなります |
| `structureSpawners`             | `structure=entity` のリスト                        | バニラ     | バニラの構造物の中のモンスタースポナーが何をスポーンさせるかです。カンマで区切るとスポナーごとにランダムに選ばれます。スポナーを置くのは、ダンジョン、廃坑、ネザー要塞、要塞の4つです                        |
| `structureAt`                   | `structure=x,z` のリスト                           | なし       | 構造物を正確な位置に固定します。[正確な位置の構造物](07-generating-the-world.md#正確な位置の構造物)を参照してください                                                                                        |
| `structureMost`                 | `structure=count` のリスト                         | なし       | ディメンションが持てる構造物の最大数です。村だけがこれを読み取り、`structureAt` で固定した村は、これにかかわらず作られます                                                                                   |

バニラの構造物は、名前を指定してディメンションごとに止められます。配置は、1行に1つの `structure=value` の形で書く4つのリストで制御します。`structureSpacing` はどれだけ離してシードするか、`structureSeparation` は最も近づける距離、`structureMinDistanceFromSpawn` はどれだけ離れてから始まるか、`structureBiomes` と `structureBiomesAreBlacklist` はどこで許されるかです。

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

すべての構造物がすべての設定に対応しているわけではありません。間隔は神殿、海底神殿、森の洋館、エンドシティ、要塞に効きます。`mineshafts` では、バニラの配置方法にならって、グリッドではなく、その数のチャンクに1つという意味になります。間隔の最小値は、海底神殿、森の洋館、エンドシティ、要塞、村に効き、村の場合は、グリッドが許すかどうかにかかわらず、ある村と次の村の間に空けるチャンク数の最小値になります。`structureMost` は、ディメンションが持てる構造物の数に上限を設けます。`villages=100` なら、その数の村が作られた時点で、グリッドがどこに置こうとしても、それ以上は作られませんが、`structureAt` で固定した村は、これにかかわらず作られます。これを読み取るのは村だけです。バイオームは、エンドシティを除くすべての構造物に効きます。このバージョンではエンドが1つのバイオームで、選び分ける対象がないためです。エンドシティは、それでもグリッドの中で自分の位置を選びます。地表が y60に届く外側の島の上にしか立たないため、間隔を広げると数は減りますが、虚空の上に置くことはできません。ネザー要塞は、バニラが公開していない固定のグリッドの上にあるため、バイオームとスポーン距離のリストだけが効きます。村は、`villageSpacing`、`villageBiomes` などの独自の設定を引き続き持ちます。

`structureSpawns` は、周囲のバイオームの指定にかかわらず、構造物がスポーンさせるモブを置き換えます。`structure=namespace:entity:weight:least:most` の形で書き、カンマで区切ります。

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

このバージョンでこのようなリストを持つのは神殿、海底神殿、ネザー要塞だけです。村は村人をパーツ自身から配置し、廃坑、要塞、エンドシティはスポナーと配置済みのモブを使います。上の monuments のように、等号のあとを空にすると、その構造物は自前のものを何もスポーンさせなくなります。

`structureSpawners` は、バニラの構造物の中のモンスタースポナーが何をスポーンさせるかを指定します。`structure=namespace:entity` の形で書き、カンマで区切るとスポナーごとにランダムに選ばれます。

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

スポナーを置くバニラの構造物は4つあります。ダンジョンの部屋、廃坑の坑道、ネザー要塞の玉座、要塞のポータルの部屋です。それぞれは個別に対象になるため、他のModが置いたスポナーには決して触れません。ダンジョンは通常、ModがForge経由で追加したリストから選ぶため、ここで名前を指定すると、その選択も引き継ぎます。

間隔は構造物をどこにシードするかを決めるため、すでにあるワールドで変更すると、既存のものはそのままで、新しいものは別のグリッドに置かれます。

### スポーン

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| 設定                          | 種類                        | デフォルト | 説明                                                                                                                                                                                                                                       |
| ----------------------------- | --------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surfaceDayMonsterRate`       | 小数                        | `1.0`      | 昼間の地表での敵対モブのスポーンにかける倍率で、`1.0` がバニラです。洞窟に手を加えずに、昼間の地表のスポーンだけを止められます                                                                                                             |
| `surfaceNightMonsterRate`     | 小数                        | `1.0`      | 夜間の地表について、同じ倍率です                                                                                                                                                                                                           |
| `undergroundDayMonsterRate`   | 小数                        | `1.0`      | 昼間の地下について、同じ倍率です                                                                                                                                                                                                           |
| `undergroundNightMonsterRate` | 小数                        | `1.0`      | 夜間の地下について、同じ倍率です                                                                                                                                                                                                           |
| `monsterCap`                  | 整数                        | `-1`       | 敵対モブを同時にいくつまで読み込めるかです。バニラは70で、`-1` は変更しません                                                                                                                                                              |
| `creatureCap`                 | 整数                        | `-1`       | 友好的な動物について、同じ上限です。バニラは10です                                                                                                                                                                                         |
| `ambientCap`                  | 整数                        | `-1`       | コウモリなどについて、同じ上限です。バニラは15です                                                                                                                                                                                         |
| `waterCreatureCap`            | 整数                        | `-1`       | イカについて、同じ上限です。バニラは5です                                                                                                                                                                                                  |
| `monsterSpawnLight`           | 整数                        | `-1`       | バニラの判定に加えて、敵対モブのスポーンが許容する最大のブロックの明るさです。`0` は新しいバージョンのルールで、松明が洞窟を完全に守ります。`-1` はバニラの乱数をそのまま使います                                                          |
| `skyAnimals`                  | 真偽値                      | `true`     | Rubicワールドが地形の範囲より上に生成する土地、特に空に浮かぶ島に、友好的なモブが住みつくかどうかです。`true` の場合、友好的なモブが住みつきます。`false` の場合、動物とコウモリは下の地面にとどまります。スポナーは両方を無視します       |
| `threatItems`                 | `item=level,count` のリスト | なし       | 所持者の脅威スコアを上げるアイテムで、省略可能な `,each` か `,batch` を付けられます。`each`（デフォルト）は、`count` を上限として、持っている1つにつきレベルを加算し、`batch` は、持っている数が `count` の整数倍になるごとに1回加算します |
| `threatLevels`                | 整数のリスト                | なし       | 各バンドに入るスコアで、昇順に並べます。`10, 25, 50` なら3つのバンドになります。空の場合、脅威レベルはオフになります                                                                                                                       |
| `threatMost`                  | 整数                        | `-1`       | スコアの上限です。`-1` は上限なしです                                                                                                                                                                                                      |
| `threatSpawnRate`             | 小数                        | `1.0`      | 最上位のバンドにいる所持者から128ブロック以内での敵対モブのスポーンに、他の倍率に加えてかける倍率です。下位のバンドは、それに比例した割合を受け取ります                                                                                    |
| `threatNotice`                | 小数、ブロック              | `0.0`      | 最上位のバンドにいる所持者を、バニラのモブも含めた敵対モブが、何ブロック遠くから見つけるかです。こちらも下位のバンドに分配されます                                                                                                         |
| `threatSays`                  | `band=message` のリスト     | なし       | プレイヤー自身のバンドが変わったときに黄色で表示される行です。バンド `0` は、最初のバンドを下回ったときの行になります                                                                                                                      |

モブのスポーン率と上限をバイオームごとに設定します。敵対モブのスポーンは `surfaceDayMonsterRate`、`surfaceNightMonsterRate`、`undergroundDayMonsterRate`、`undergroundNightMonsterRate` で調整され、それぞれ `1.0` がバニラとなる倍率です。そのため、洞窟に手を加えずに、昼間の地表のスポーンだけを止められます。上限は、`monsterCap`、友好的な動物の `creatureCap`、コウモリなどの `ambientCap`、イカの `waterCreatureCap` で、バニラは70、10、15、5であり、`-1` は変更しません。`monsterSpawnLight` は、バニラの判定に加えて、敵対モブのスポーンが許容するブロックの明るさに上限を設けます。`0` は新しいバージョンのルールで、松明が洞窟を完全に守ります。デフォルトの `-1` は、バニラの乱数をそのまま使います。`skyAnimals` は、Rubicワールドが地形の範囲より上に生成する土地、特に空に浮かぶ島に、友好的なモブが住みつくかどうかを決めます。デフォルトの `true` は、一番上のブロックがどこにあっても、バニラの群れをそのままにし、`false` は動物とコウモリを下の地面にとどめます。スポナーは両方を無視します。

脅威レベルは、各プレイヤーが持ち歩いているものを採点し、ワールドが応じるようにします。`threatItems` は対象になるアイテムを `item=level,count` のエントリで列挙し、末尾に省略可能な `,each` か `,batch` を付けられます。`each`（デフォルト）は持っている1つにつきレベルを加算し、数えるのは最大で `count` 個までです。`batch` は、持っている数が `count` の整数倍になるごとに1回レベルを加算し、整数倍の分だけです。アイテムのスタック上限を超える数は、スタック上限に切り詰められるため、1つのエントリが数えられる最大は満杯のスタックです。アイテムは `minecraft:dye:4` のようにメタデータを持てます。アイテムを持つ読み込み済みのエンティティはすべて所持者になり、プレイヤーだけではありません。プレイヤーのメインインベントリ、防具、オフハンド、ドロップされたスタック、荷運び用のラバやチェスト付きトロッコのようなアイテムのインベントリを持つもの、他のモブの持ち物や防具が含まれるため、そこにあるもの、乗っているもの、歩いているものの周りは危険なままになります。クリエイティブとスペクテイターのプレイヤーは何も採点されません。`threatLevels` は各バンドに入るスコアで、昇順に並べるため、`[10, 25, 50]` なら3つのバンドになり、`threatMost` はスコアの上限で、`-1` は上限なしです。スコアは5秒ごとに取られます。`threatSpawnRate` は、最上位のバンドにいる所持者から128ブロック以内での敵対モブのスポーンに、他の倍率に加えてかける倍率で、下位のバンドは変化のうち比例した割合を受け取ります。`2.0` なら最上位で2倍になり、3つのうち1つ目のバンドでは3分の1が加わります。`threatNotice` は、最上位のバンドにいる所持者を、バニラのモブも含めた敵対モブが、何ブロック遠くから見つけるかで、こちらも下位のバンドに比例して分配されます。`threatSays` は、プレイヤー自身のバンドが変わったときに黄色で表示される行で、`band=message` のエントリで書き、バンド `0` は最初のバンドを下回ったときの行です。エンティティのバリアントは `threatLeast` を設定でき、128ブロック以内にいる所持者がそのバンド以上にいる間だけ、自然にスポーンします。どちらのリストも空にすると、脅威レベルはオフになります。

### 構造物の割り当て

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| 設定                  | 種類                     | デフォルト                               | 説明                                                                                                                                                         |
| --------------------- | ------------------------ | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureAdaptation` | `structure=mode`のリスト | 村と洋館は`beard_thin`、それ以外は`none` | 地形がどの構造物に、どのように合わせるか。対象は村、要塞、廃坑、海底神殿、森の洋館です。モードは`none`、`bury`、`beard_thin`、`beard_box`、`encapsulate`です |

`structureAdaptation`は、地形がどの構造物にどのように合わせるかを、`structure=mode`形式（`"mansions=bury"`、`"monuments=none"`など）で決めます。対象は村、要塞、廃坑、海底神殿、森の洋館で、モードは新しいバージョンと同じ5種類、`none`、`bury`、`beard_thin`、`beard_box`、`encapsulate`です。上書きしない限り、村と洋館は`beard_thin`、それ以外は名前を挙げない限り`none`になります。神殿はまだ指定できません。神殿は建てられる時点で初めて自分自身を配置するため、地形が間に合うように合わせる対象がないからです。

### 村の割り当て

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| 設定                | 種類   | デフォルト | 説明                                                                                                                                                                                                                                                |
| ------------------- | ------ | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | 真偽値 | `false`    | `true` の場合、村が土地を選んで建つ方法を作り替えます。整地された道路、地面に据えられた建物、盛り上げた輪状の斜面など、このセクションで説明する内容すべてが対象です。配置されたものは永続します。`false` の場合、村は通常どおり土地を選んで建ちます |

**配置されたものは永続します。** ワールドの生成時に地形そのものが作り替えられるため、セーブに書き込まれた内容はそのまま残ります。古いビルドで作られた村を新しいビルドが見直したり修復したりすることはありません。そのため、同じシード値から異なるバージョンのModで作った2つのワールドは一致せず、ワールド内の村は、そのチャンクが生成された日の状態のままです。

`terrainAdaptation`は、村が土地を選んで建つ方法を作り替えます。新しいバージョンが構造物を地面に据える方法の考え方を引き継ぎ、そこからさらに発展させたものです。村が成立するのは、地面の高低差が10ブロック以内のチャンクだけで、ほかの村から8チャンク以内には成立しません。そのようなチャンクがない地域には、何も生成されません。井戸は自身の敷地が接する最も低い地面に据えられ、村全体がそれに合わせてずれるので、ほかのものはそこを基準に平らにならされます。

道路は敷設しながら整地されます。路面は道幅の範囲で最も低い自然地形に沿い、出っ張りは削られ、くぼみは埋められ、傾斜は1段につき1ブロックを超えず、短い裂け目には板材で橋が架けられます。路面は通る地面に合わせて変わります。土の上は土の道、砂の上は砂岩、荒野ではテラコッタ、石や砂利の上は砂利、水の上は板材になります。そのため、砂漠の村の通りは土の道ではなく砂岩になり、草ブロックでない地面で道が消えることもなくなります。2本の道が交わる場所では、2つの高さのうち低いほうで接続します。両方が到達できる高さは、その低いほうしかなく、それなら両者の間に段差ができないからです。

建物はそれぞれ、面する道路より1ブロック高く据えられます。高さは、敷設済みの道路から読み取るか、まだ敷設されていない場合は道路が整地される地面から予測します。そのため、玄関先の階段は路面に載り、ドアはその奥に位置します。敷地のどこか一部でも、人工的に盛った地面が2ブロックを超えて必要になる建物は、その場所には建てられません。建物は道路沿いに最大12ブロックまでずれて最も浅い据え位置を探し、見つからなければ完全に取りやめられます。そのため、起伏の激しい土地の村は、建物が崖の上に載るのではなく、まばらになります。建物の周りの輪は、下り側が盛り上げられ、上り側は削り取られ、さらに外側の輪ごとに1ブロックずつ浅くなります。

農地はバニラ本来の地面の高さのままです。街灯は、路肩ではなく照らす道路の高さに立ちます。道路が路肩より高い場所では、その下に地面が埋められます。バニラ本来の松明の柱は、街灯がそれに置き換わるため、配置から外されます。各建物の下は、載っている地面と同じ素材で、最も近い支えとなる面まで埋められます。壁と出入り口は丘の斜面から切り開かれ、屋根の上の土は取り除かれ、構造物の中に立つ木は丸ごと伐採されます。その際、葉は幹と一緒に取り除かれますが、残っている枝が保持している葉はそのまま残ります。洋館と、点在するフィーチャー（神殿、小屋、イグルー）も、配置される前に同じ平地の基準を満たす必要があります。

生成時に地形そのものを作り替えるため、`true` にして生成したワールドは、`false` で生成したものとは異なります。新しいバージョンにも同じ警告があります。パックが求めない限り、`false` です。

### 岩盤

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| 設定                                | 種類                      | デフォルト                     | 説明                                                                                                                                                                                                                 |
| ----------------------------------- | ------------------------- | ------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | 真偽値                    | `false`                        | ワールド最下部のギザギザの岩盤を、平らな層に置き換えます。`flatBedrockRetrogen` が `true` でない限り、新しいチャンクだけが対象です。`false` の場合、岩盤はギザギザのまま残ります                                     |
| `flatBedrockRetrogen`               | 真偽値                    | `false`                        | `true`：すでに存在するチャンクの岩盤も平らにします。各チャンクは1回だけ処理されてその印が残り、元に戻すことはできません。元のパターンはどこにも記録されないためです。`false`：既存のチャンクの岩盤はそのまま残ります |
| `flatBedrockRetrogenKey`            | テキスト                  | `0000`                         | これを変更すると、すべてのチャンクが再び平坦化の対象になります。すでに存在するチャンクに手が加わるのは、`flatBedrockRetrogen` が `true` のときだけです                                                               |
| `bedrockLayers`                     | 整数                      | `1`                            | 残す岩盤の層の数                                                                                                                                                                                                     |
| `flatBedrockRoof`                   | 真偽値                    | `false`                        | `true`：ネザーの天井のように、ディメンションに岩盤の天井がある場合は、それも平らにします。`false`：岩盤の天井はギザギザのまま残ります                                                                                |
| `flatBedrockFiller`                 | ブロック                  | 空                             | 取り除いた岩盤の代わりに入るブロック。空の場合はディメンションごとに選ばれます。石、ネザーラック、エンドストーンです                                                                                                 |
| `flatBedrockFillers`                | `dimension=block`のリスト | ネザーとジ・エンドのデフォルト | ディメンションごとの充填ブロック。名前を挙げたディメンションでは`flatBedrockFiller`より優先されます                                                                                                                  |
| `flatBedrockDimensions`             | 整数のリスト              | `0`、オーバーワールド          | 平らにするディメンション。空の場合はすべてのディメンションが対象です                                                                                                                                                 |
| `flatBedrockDimensionsAreBlacklist` | 真偽値                    | `false`                        | `true`：平らにする処理は挙げたディメンションを除外します。`false`：それらだけに適用されます                                                                                                                          |
| `flatBedrockBiomes`                 | バイオーム名のリスト      | なし                           | 岩盤を平らにするバイオームです。通称、レジストリ名の完全形、`mesa` のような名前だけのパス、または `#` 付きのバイオーム辞書の種類で、大文字小文字を問わず指定します。空の場合はすべてのバイオームが対象です           |
| `flatBedrockBiomeTypes`             | 辞書タイプのリスト        | なし                           | `flatBedrockBiomes`と併せて、平らにするバイオーム辞書のタイプ。`OCEAN`、`RIVER`、`MOUNTAIN`などです                                                                                                                  |
| `flatBedrockBiomesAreBlacklist`     | 真偽値                    | `false`                        | `true`：平らにする処理は挙げたバイオームを除外します。`false`：それらだけに適用されます                                                                                                                              |

`flatBedrock`は、ギザギザの層を平らな層に置き換えます。ディメンションごと、バイオームごとに指定でき、充填ブロックも選べます。`flatBedrockRetrogen`は、すでに存在するチャンクにも同じ処理を行います。元の形はどこにも記録されないため、元に戻すことはできません。`bedrockLayers`は残す層の数を決め、`flatBedrockRoof`は天井のあるディメンションでは天井も処理します。`flatBedrockFiller`は取り除いた岩盤の代わりに入るブロックで、空にするとディメンションごとに選ばれ、`flatBedrockFillers`ではディメンションごとに1つずつ指定できます。対象になるディメンションとバイオームは`flatBedrockDimensions`、`flatBedrockBiomes`、`flatBedrockBiomeTypes`で決まり、`flatBedrockDimensionsAreBlacklist`と`flatBedrockBiomesAreBlacklist`は、それらのリストを除外の指定に切り替えます。

### 遠方の低速ティック

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

エンティティはサーバーにとってほかのどれよりも負荷が大きく、その大半はプレイヤーの近くにいません。`slowDistantEntities`は、`slowDistance`ブロック以内にプレイヤーがいないチャンクに、`slowRate`回に1回だけティックを与えます。そのため、チャンク内のものは動き、浮き、燃え、デスポーンしますが、速度が遅くなるだけです。ティックがまったく処理されなくなるものはありません。

| キー                  | 必須   | 値                                           | デフォルト            | 説明                                                                                                                 |
| --------------------- | ------ | -------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | いいえ | 真偽値                                       | `true`                | `true` の場合、何でも低速化されます。`false` の場合、何も低速化されません                                            |
| `slowedKinds`         | いいえ | `items`、`experience`、`projectiles`のリスト | `{items, experience}` | ティックを減らす種類。自分で考えて動くものは常に低速化の対象となり、ここには挙げません。機械は決して低速化されません |
| `slowDistance`        | いいえ | 整数、64以上                                 | `192`                 | 最も近いプレイヤーからどれだけ離れるとチャンクが低速化されるか                                                       |
| `slowRate`            | いいえ | 整数、1〜20                                  | `4`                   | 低速化されたチャンクには、この回数に1回だけティックが与えられます。`1`では何も低速化されません                       |
| `neverSlowed`         | いいえ | エンティティ名のリスト                       | なし                  | どれだけ離れていても手を加えません                                                                                   |
| `slowRecheck`         | いいえ | 整数、1〜100                                 | `20`                  | 最も近いプレイヤーまでの距離を再計算する頻度                                                                         |

自分で考えて動くもの、つまりMod由来かどうかを問わずすべてのモブ、動物、村人、ゴーレムは、ほかとは異なる扱いを受け、`slowedKinds`にはまったく挙げられません。これらはティックを減らされることがありません。プレイヤーが歩く様子を見られるからです。代わりに、毎ティック処理されたまま、考える頻度が下げられます。次に何をするかを決める思考部分（これが最も負荷の大きい部分でもあります）は、3ティックごとではなく`slowRate`回に1回だけ呼び出されます。移動、落下、溺れ、燃焼、経路探索は通常どおりに続き、近くに誰もいない間は、考えを変える頻度が下がるだけです。目に見える変化はなく、コマ送りも、追いつくための加速もありません。プレイヤーが近づいたものは、視界に入る前に通常の状態に戻ります。気づかれないものなので、選択肢ではなく、低速化が有効なワールドではどこでも行われます。

ティックを減らされたものも、経過する時間は通常どおりです。ドロップしたアイテムと経験値オーブはそれぞれ、いつ消えるかを決める独自のカウンターを持っており、低速化されたチャンクがティックを受けない回でも、そのカウンターは進められます。そのため、アイテムは20分ではなく5分間、地面に残ります。減らされるのは毎ティックの動作だけで、存続時間は変わりません。

意図的にロードされたままにされているチャンクは、どれだけ離れていても低速化されません。これはチャンクローダーが保持するチャンクのことで、ロードを保つ目的は、その中のものが動き続けることにあります。持ち主が別の場所にいる間も動かし続けているファームは、作られたとおりの速度で動きます。ワールドのスポーン地点周辺のチャンクはこれに当たりません。何も要求していないからです。そのため、ほかの場所と同じように低速化されます。

チャンク全体がまとめて低速化されるか、されないかのどちらかなので、中にあるものは本来の挙動を保ちます。アイテムは同じ山に重なり、モブは隣のモブに引き続きついていきます。プレイヤーはそれぞれ単独で数えられるため、一人で遠くにいる人の周りにも、どこにいても静かな空間があります。乗られている、名前が付いている、飼いならされている、リードで繋がれている、発光している、デスポーンしないようにされている、効果を受けている、すでにプレイヤーを追っているものは、どれだけ離れていても手を加えられません。機械もすべて同様です。Modによるものも含め、すべてのワールドに適用されます。

### チャンク処理の監視

*各グループの役割*

`worldgenDebug` を `true` にすると、100ラウンドごとに1行、ワールドがチャンク処理にどう時間を使っているかが出力されます。新規に作られたチャンクの数、手放した後に取り戻す必要があったチャンクの数、そのうち書き込み待ちのキューからではなくディスクから取り出された数、開かれたリージョンファイルの数とそれらが一斉に閉じられた回数、保持されたチャンクと未処理の書き込みの最大数です。陸地の生成が、生成そのものと、同じ地面を取り戻す処理のどちらで時間を消費しているかを調べるためのもので、大規模な事前生成の前に `true` にし、終わったら `false` に戻すとよいでしょう。

この後にさらに3行が続きます。チャンクをストレージに書き戻す処理、光の計算、そして陸地の生成そのものを、地面、ゲーム自体が施す装飾、各Modが施す装飾に分けたもので、最も遅い5つが名前付きで表示されます。これにより、動作の遅いワールドの原因を、1つの塊としてではなく4つの別々のコストとして読み取れ、原因のModも推測ではなく名前で特定できます。

### 陸地の事前生成

*各グループの役割*

独立したセクションを設けるだけの分量があります。[事前生成](07-generating-the-world.md#事前生成)を参照してください。

### 順番待ちのブロック

*各グループの役割*

水の広がり、溶岩の冷却、作物の成長は、いずれもブロックが少し待ってから何かを行うもので、ゲームはそのすべてを1つの山にまとめて保持しています。チャンクを書き込むたびに、その山全体を端から端まで調べて、そのチャンクに属する少数を探すため、ワールドにあるブロックが多いほど、書き込みのたびに遅くなります。書き込むチャンクにそれが1つもない場合でも同じです。これらはどのチャンクにあるかで並べ替えられますが、山が変化するか、ラウンドが進むたびにその並べ替えは破棄されてやり直されます。そのため、チャンクの書き込みでは、そのチャンクに関するごく少数だけを調べればよくなります。

### チャンク内のブロックの領域を広げる

*各グループの役割*

チャンクはスライスに分けて保持され、各スライスには、含まれるブロックの種類のリストがあり、最初は16個分の領域があります。16を超えるとより大きなリストを作り、スライス内の4千個のブロックすべてをコピーし、32でもう一度、64でもさらにもう一度それを行います。数種類の石と鉱石を含む地面は、それらすべてを超えるため、わずかな領域のために4回も処理することになります。現在は、最初に領域が足りなくなった時点で、それらのサイズのうち最大のものへ直接移ります。コピーが4回から1回になり、数キロバイト余計に使いますが、そのスライスはすぐに使われるので問題ありません。

### 書き込み用のチャンクの準備

*各グループの役割*

チャンクを書き込む前に、ディスク上の形式に変換されます。その際、すべてのブロックを順に調べ、それぞれを名前で表から引きます。地面は同じものが長く連続しているため、同じ石に対して同じ引き当てが何千回も行われます。そこで、直前の結果を保持しておき、次のブロックが同じ場合はそれを再利用します。比べるべきものがなく、どちらでも結果は同じなので、これを無効にすることはできません。

### チャンクの書き出し

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| 設定               | 種類               | デフォルト | 説明                                                                                                                                                                                 |
| ------------------ | ------------------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hurryWritesAbove` | 整数（チャンク数） | `100`      | 書き込み待ちの完了済みチャンクがいくつを超えたら、書き込みスレッドが1つ書き込むごとに100分の1秒休むのをやめ、可能な限り速く書き込むか。`0`にすると、ゲームの標準と同じく常に休みます |

ゲームは完成したチャンクを専用のスレッドで1つずつ書き込み、1つ書き込むごとに100分の1秒休みます。そのため、ディスクがどれだけ高速でも、1秒あたり約100チャンクに制限されます。プレイ中ならこれで十分ですが、陸地を一括で生成する場合にはまったく足りず、書き込まれないチャンクがメモリに溜まっていきます。`hurryWritesAbove`は、待機中のチャンクがいくつを超えたら休むのをやめ、可能な限り速く書き込むかを指定します。デフォルトは`100`で、ゲーム自体が生成を抑え始める時点と一致します。`0`にすると、ゲームの標準と同じく常に休みます。待機中のチャンクが少ない間は何も変わらず、それは通常のプレイ中のあらゆる場面に当たります。

片付けが行われるたびに、その場で1行が書き込まれ、どのスイーパーが実行されたか、かかった時間、その前後で保持されていた量、そのときゲームが確保していた領域の大きさが記されます。その領域が変化した場合はそれも記されます。領域の拡張そのものが、最も長い停止の原因になるからです。必要になる量より少ない領域で起動したゲームは、それを拡張するために、実行内容とは無関係なタイミングで繰り返し停止します。許される最大の領域で起動すれば、これを完全に避けられます。

最後の行には、前回の確認以降に破棄された作業用の不要データの量、その片付けにかかった時間とスイープの回数、そしてゲームに許されている領域のうち現在保持している量が記されます。陸地の生成は性質上、大量のデータを破棄します。書き込みの前にすべてのチャンクが新しい配列に変換されるためです。その片付けはラウンドの途中ではなくラウンドの合間に行われるため、上記のどの集計にも時間として現れず、カクつきとして現れます。

### スポーンチャンク

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| 設定               | 種類                       | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                    |
| ------------------ | -------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | 整数（ブロック数）         | `128`      | ワールドのスポーン地点から何ブロックまでのチャンクを、誰がいるかに関係なくロードしたままにするか。Bブロックでは、スポーンチャンクから各方向に`r = (B + 8) / 16`チャンクを保持し、合計で`(2r+1)²`チャンクになり、ワールドは起動時にその周囲の`(2r+9)²`チャンクを準備します。`128`はゲームの標準で、保持289、準備625になり、`0`では保持も準備も行いません |
| `spawnChunkRadii`  | `dimension=blocks`のリスト | なし       | ディメンションごとの半径。名前を挙げたディメンションでは`spawnChunkRadius`より優先されます                                                                                                                                                                                                                                                              |

ゲームは、ワールドのスポーン地点周辺のチャンクを、誰がいるかに関係なくロードしたままにして、Modが常にティックされる場所を確保しています。これはあらゆる方向に128ブロック、約289チャンクで、ゲーム内では調整できません。`spawnChunkRadius`はその距離を設定します。`128`はゲームの標準でデフォルトでもあり、小さくすればアンカーも小さくなり、`0`ではまったく保持せず、スポーン地点周辺もほかの場所と同じようにアンロードされます。`spawnChunkRadii`は、ディメンションごとに半径を`dimension=blocks`の形式で1行に1つ書いて設定し、名前を挙げたディメンションでは`spawnChunkRadius`より優先されます。

スポーンチャンクを保持するよう登録されたディメンションだけが保持します。ゲーム本体ではオーバーワールドだけで、ネザーとジ・エンドは保持したことがないため、それらに設定しても何も変わりません。Modが追加したディメンションは、そのModが要求した場合にのみ保持します。要求したModは、パックが望んでいない2つ目の289チャンクを抱えていることがよくあります。ワールドがロードされたままになるかどうかは別のことで、これは影響しません。Modがロードしたままにするよう指定したディメンションは、`0`でもロードされたままで、ただチャンクを保持しなくなるだけです。スポーン地点をアンカーに使うModの多くは、289チャンクではなく何かがそこにあることを求めているため、小さな値にすれば通常は動作を保てますが、`0`ではそうなりません。

### ボイドワールド

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| 設定                              | 種類               | デフォルト            | 説明                                                                                                                                                                           |
| --------------------------------- | ------------------ | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `voidWorld`                       | 真偽値             | `false`               | `true` の場合、スポーン地点に足場がある空のワールドを生成し、モブ、動物、構造物、そのほかModが生成するものをすべて停止します。`false` の場合、ワールドは通常どおり生成されます |
| `voidPlatformBlock`               | ブロック           | `minecraft:stone`     | 足場の素材                                                                                                                                                                     |
| `voidPlatformSize`                | 整数（ブロック数） | `9`                   | 足場の幅。スポーン地点の中心に置かれるよう、切り捨てて奇数にされます                                                                                                           |
| `voidPlatformHeight`              | 整数               | `64`                  | 足場がワールドの底からどれだけの高さにあるか                                                                                                                                   |
| `voidWorldDimensions`             | 整数のリスト       | `0`、オーバーワールド | 空にするディメンション。足場が置かれるのはオーバーワールドだけです                                                                                                             |
| `voidWorldDimensionsAreBlacklist` | 真偽値             | `false`               | `true`：挙げたディメンションが、手を加えられないものになります。`false`：挙げたディメンションだけが影響を受けます                                                              |

`voidWorld`は、スポーン地点に足場がある空のワールドを生成し、モブ、動物、構造物、そのほかModが生成するものをすべて停止します。足場のブロック、大きさ、高さは`voidPlatformBlock`、`voidPlatformSize`、`voidPlatformHeight`で決まり、大きさは、足場がスポーン地点の中心に置かれるよう、切り捨てて奇数ブロックにされます。`voidWorldDimensions`は空にするワールドを選び、デフォルトではオーバーワールドだけです。`voidWorldDimensionsAreBlacklist`は、そのリストを手を加えない対象のリストに切り替えます。ネザーとジ・エンドは、このバージョンが構築したものでも、Modが置き換えたものでも、オーバーワールドと同じ方法で空にされます。足場が置かれるのはオーバーワールドだけなので、空にしたネザーやジ・エンドへの入り口は、パックが自分で用意することになります。空にしたジ・エンドには、ドラゴンも、エンドクリスタルも、岩盤の噴水もありません。それらを作る戦闘が開始されないからです。

### ドラゴン

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| 設定          | 種類   | デフォルト | 説明                                                                                                                                                                                                                              |
| ------------- | ------ | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | 真偽値 | `true`     | `true` の場合、戦闘全体が起こります。ドラゴン、そのボスバー、クリスタル、ドラゴンが立つ噴水、プレイヤーがエンドクリスタルで始めるリスポーンが含まれます。`structures`グループに属します。`false` の場合、これらは何も起こりません |

`dragonFight`は`structures`グループに属し、戦闘全体が起こるかどうかを決めます。ドラゴン、そのボスバー、クリスタル、ドラゴンが立つ噴水、プレイヤーがエンドクリスタルで始めるリスポーンが含まれます。空にしたジ・エンドでは、パックが求めない限りこれは含まれず、通常のジ・エンドでは、パックが指定しない限り含まれます。そのため、`dragonFight`はどちらの場合にも設定しておく価値があります。

### 地形

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| 設定                            | 種類                   | デフォルト                       | 説明                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------------------- | ---------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldType`                     | 文字列                 | 空                               | 作成画面でどれが選ばれたかに関係なく、すべての新しいワールドが作られるワールドタイプ。`default`、`largebiomes`、`amplified`、`customized`、またはModが追加したものです。専用サーバーでは、`level-type`がすでに`worldTypeExceptions`のいずれかを指していない限り、ワールドのロード前にこれが`server.properties`の`level-type`に書き込まれます。空の場合は、ワールドを作る人の選択に任せます |
| `worldTypeExceptions`           | ワールドタイプのリスト | `flat`、`debug_all_block_states` | `worldType`が残す選択肢                                                                                                                                                                                                                                                                                                                                                                    |
| `worldSeed`                     | 文字列                 | 空                               | すべての新しいワールドが作られるシード値。入力するときと同じ形で書きます。数値はそのまま使われ、それ以外はゲームと同じ方法で数値に変換されます。専用サーバーでは、ワールドのロード前にこれが`server.properties`の`level-seed`に書き込まれます                                                                                                                                              |
| `terrainWorldTypes`             | ワールドタイプのリスト | なし                             | 地形設定の対象になるワールドタイプ。空の場合はすべてが対象です                                                                                                                                                                                                                                                                                                                             |
| `terrainWorldTypesAreBlacklist` | 真偽値                 | `false`                          | `true` の場合、挙げたワールドタイプが手を加えられない対象になります。`false` の場合、挙げたワールドタイプにだけ適用されます                                                                                                                                                                                                                                                                |

`worldType`は、作成画面でどれが選ばれたかに関係なく、新しいワールドがどんな種類のワールドになるかを決めます。`default`、`largebiomes`、`amplified`、`customized`のほか、`biomesop`や`realistic`のようにModが追加したものも指定できます。1つのワールドタイプを中心に作られたパックは、ここにその名前を書けば、すべての新しいワールドがその方法で作られます。空（デフォルト）の場合は、ワールドを作る人の選択に任せます。すでに存在するワールドは、作られたときのタイプのままです。どこからも提供されていない名前はログに記録されて無視されます。`worldTypeExceptions`は、そのまま残す選択肢を挙げるもので、最初はスーパーフラットとデバッグワールドです。1つのワールドタイプを求めるパックが、テスト中の人からスーパーフラットを取り上げようとすることはまずないからです。ワールドを作った人には、ワールドに入った後に、パックがそのタイプを選んだことがチャットで一度だけ知らされます。そのメッセージは、`tellWorldType`によるコンフィグファイル側の判断であり、パックの判断ではないので、プレイヤーは自分で無効にでき、パックがそれを再び有効にすることはできません。ワールドタイプを変更すると、そのワールドが作られたときの設定は破棄されます。それらは、選ばれたタイプ向けに書かれたものだからです。

`worldSeed`は、作成画面で何が入力されたかに関係なく、すべての新しいワールドが作られるシード値を決めます。入力するときと同じ形で書きます。数値はそのまま使われ、それ以外は、ゲームが単語を数値に変換するのと同じ方法で数値になります。そのため、`Hollow Ridge`も`-4172144997902289642`も使え、どちらも常に同じワールドになります。空（デフォルト）の場合は、ワールドを作る人の選択に任せます。すでに存在するワールドは、作られたときのシード値のままなので、これが決めるのは新しいワールドの値だけです。1つのマップを中心に作られたパックは、ここにそのシード値を書けば、そのパックで作られるすべてのワールドがそのマップになります。

`generatorOptions`は、海面の高さ、溶岩の海、すべての地形ノイズなど、オーバーワールドそのものの形を決めます。形式は、customizedワールドタイプが書き出すものと同じです。ワールドの作成時に適用され、その後は適用されないため、すでに存在するワールドはそのままです。すでに独自のオプションを持つワールドはそれを保持し、ログには使われた文字列が記されます。専用サーバーでは、ワールドのロード前にこれが`server.properties`の`generator-settings`に書き込まれます。

Quarkのrealisticのように、独自の設定を持ち、ワールドの設定を一切参照しないワールドタイプには、パックの設定がそのタイプ自身の設定に統合された上で渡されます。パックが別のものを求めない限り、そのタイプが想定する地形の形は保たれます。

`terrainWorldTypes`は、設定の対象になるワールドタイプを挙げます。`default`、`customized`、`biomesop`、`realistic`などです。`terrainWorldTypesAreBlacklist`は、これを手を加えない対象のリストに切り替えます。空（デフォルト）の場合は、すべてのワールドタイプが対象です。通常のワールドの形は決めたいが、あるModのワールドタイプはそのModが作ったままにしたいパックは、ここにその名前を書くだけで済みます。何も統合されず、何も引き渡されず、そのModのカスタマイズ画面もそのまま開きます。名前は、ワールドが作られたワールドタイプと照合されるため、ここで提供されていないものを指定しても、一致することはなく、何の影響もありません。

以下のBiomes O' Plentyに関する内容はすべて、そのModが導入されている場合にのみ適用されます。この処理は、存在する場合にのみロードされる互換機能によって行われるためです。導入されていなければ、選べる`biomesop`ワールドタイプはなく、それを指定したパックでは、ワールドが実際に作られたワールドタイプになります。

Biomes O' Plentyのワールドでは、同じ設定がそのModが読み取る形式に変換されるため、パックが設定を2通り用意する必要はありません。`biomeSize`は5段階の大きさのいずれかになり、ノイズとスケールの設定はそのまま渡され、読み取られないものはログにその旨を記して除外されます。このModが読み取る項目は、customizedワールドタイプよりはるかに少なく、海面の高さ、洞窟、湖、構造物のスイッチは、その設定からはまったく読み取りません。そのため、これらは直接渡され、パックはほかのワールドタイプと同じ方法で設定します。

このModが自分で決めることが2つあります。川はこのModの独自のレイヤーから作られ、設定がないため、`riverSize`はそこでは何の意味も持ちません。また、海、山、リージョンが実際にどこに位置するかも、このModのレイヤーによって決まり、`landScheme`、`tempScheme`、`rainScheme`、`biomeSize`を通じてのみ左右できます。そのため、パックはcustomizedワールドタイプの用語ではなく、そのModの用語でワールドの形を決めます。単一のバイオームだけのワールドは、引き続きパックが作れます。すべてのバイオームを阻止し、ほしいバイオームをテンプレートの`default`に指定すれば、どのワールドタイプでも同じように機能します。

パックが行うそれ以外のこと、つまりバイオームや鉱石生成の阻止、ブロックの置き換え、平らな岩盤、構造物の配置、独自のワールド生成は、もともとその文字列を経由しておらず、どのワールドタイプでも同じように機能します。

#### generatorOptionsのキー

*すべてのキーとそのデフォルト*

オーバーワールド用の`generatorOptions`は、エスケープされた文字列として書かれたJSONオブジェクトです。省略したキーは、ここに挙げたデフォルトのままになります。ディメンションの`overworld`地形タイプと`customized`ワールドタイプに適用されます。スーパーフラットのプリセットは独自の形式のままで、この表の対象外です。

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

同じキーを通常のJSONで書いたもの。それぞれデフォルト値を入れてあります:

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| キー                      | 種類   | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                     |
| ------------------------- | ------ | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | 小数   | `684.412`  | 主要な地形ノイズの水平方向のスケール                                                                                                                                                                                                                                                                                                     |
| `heightScale`             | 小数   | `684.412`  | 主要な地形ノイズの垂直方向のスケール                                                                                                                                                                                                                                                                                                     |
| `upperLimitScale`         | 小数   | `512.0`    | 地形を上から抑えるノイズのスケール                                                                                                                                                                                                                                                                                                       |
| `lowerLimitScale`         | 小数   | `512.0`    | 地形を下から支えるノイズのスケール                                                                                                                                                                                                                                                                                                       |
| `depthNoiseScaleX`        | 小数   | `200.0`    | x方向の深さノイズのスケール                                                                                                                                                                                                                                                                                                              |
| `depthNoiseScaleZ`        | 小数   | `200.0`    | z方向の深さノイズのスケール                                                                                                                                                                                                                                                                                                              |
| `depthNoiseScaleExponent` | 小数   | `0.5`      | 効果はありません。ゲームの深さノイズはこれを無視するため、変更しても何も変わりません。これを含むカスタマイズしたワールド文字列が書かれたとおりに読み込まれるように残してあります                                                                                                                                                         |
| `mainNoiseScaleX`         | 小数   | `80.0`     | 主要ノイズのx方向の引き伸ばし幅                                                                                                                                                                                                                                                                                                          |
| `mainNoiseScaleY`         | 小数   | `160.0`    | 主要ノイズのy方向の引き伸ばし幅                                                                                                                                                                                                                                                                                                          |
| `mainNoiseScaleZ`         | 小数   | `80.0`     | 主要ノイズのz方向の引き伸ばし幅                                                                                                                                                                                                                                                                                                          |
| `baseSize`                | 小数   | `8.5`      | 地形の基本の高さ                                                                                                                                                                                                                                                                                                                         |
| `stretchY`                | 小数   | `12.0`     | 地形を垂直方向に引き伸ばす幅                                                                                                                                                                                                                                                                                                             |
| `seaLevel`                | 整数   | `63`       | 海が満たされるy座標                                                                                                                                                                                                                                                                                                                      |
| `useLavaOceans`           | 真偽値 | `false`    | `true` の場合、海を水ではなく溶岩で満たします。`false` の場合、海は水で満たされます                                                                                                                                                                                                                                                      |
| `oceanFluid`              | 文字列 | 空         | 海、川、海面より下を埋める流体です。`minecraft:lava` やパックの流体 `mypack:molten_ruby` のような任意の流体IDを指定でき、流体ブロックを持つ必要があります。空なら水、`useLavaOceans` が `true` なら溶岩になります。このキーは `useLavaOceans` より優先されます。読み込まれていない流体はログに記録され、`useLavaOceans` の指定に従います |
| `useWaterLakes`           | 真偽値 | `true`     | `true` の場合、水の湖を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                          |
| `waterLakeChance`         | 整数   | `4`        | 水の湖の確率。この数値分の1で、大きいほど珍しくなります                                                                                                                                                                                                                                                                                  |
| `useLavaLakes`            | 真偽値 | `true`     | `true` の場合、溶岩の湖を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                        |
| `lavaLakeChance`          | 整数   | `80`       | 溶岩の湖の確率。この数値分の1で、大きいほど珍しくなります                                                                                                                                                                                                                                                                                |
| `useCaves`                | 真偽値 | `true`     | `true` の場合、洞窟を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                            |
| `useRavines`              | 真偽値 | `true`     | `true` の場合、渓谷を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                            |
| `useDungeons`             | 真偽値 | `true`     | `true` の場合、ダンジョンを生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                      |
| `dungeonChance`           | 整数   | `8`        | 1チャンクあたりのダンジョンの生成試行回数                                                                                                                                                                                                                                                                                                |
| `useStrongholds`          | 真偽値 | `true`     | `true` の場合、要塞を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                            |
| `useVillages`             | 真偽値 | `true`     | `true` の場合、村を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                              |
| `useMineShafts`           | 真偽値 | `true`     | `true` の場合、廃坑を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                            |
| `useTemples`              | 真偽値 | `true`     | `true` の場合、神殿、イグルー、ウィッチの小屋を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                  |
| `useMonuments`            | 真偽値 | `true`     | `true` の場合、海底神殿を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                        |
| `useMansions`             | 真偽値 | `true`     | `true` の場合、森の洋館を生成します。`false` の場合、生成しません                                                                                                                                                                                                                                                                        |
| `biomeDepthWeight`        | 小数   | `1.0`      | 各バイオーム自身の基本の高さの重み                                                                                                                                                                                                                                                                                                       |
| `biomeDepthOffset`        | 小数   | `0.0`      | すべてのバイオームの基本の高さに加えられるオフセット                                                                                                                                                                                                                                                                                     |
| `biomeScaleWeight`        | 小数   | `1.0`      | 各バイオーム自身の高さの変化の重み                                                                                                                                                                                                                                                                                                       |
| `biomeScaleOffset`        | 小数   | `0.0`      | すべてのバイオームの高さの変化に加えられるオフセット                                                                                                                                                                                                                                                                                     |
| `fixedBiome`              | 整数   | `-1`       | すべての列に割り当てられるバイオームの数値ID。-1は指定なしです                                                                                                                                                                                                                                                                           |
| `biomeSize`               | 整数   | `4`        | ズーム段階で表したバイオームの大きさ。通常は4、巨大バイオームでは6                                                                                                                                                                                                                                                                       |
| `riverSize`               | 整数   | `4`        | ズーム段階で表した川の大きさ                                                                                                                                                                                                                                                                                                             |
| `dirtSize`                | 整数   | `33`       | 土:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                            |
| `dirtCount`               | 整数   | `10`       | 土:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                             |
| `dirtMinHeight`           | 整数   | `0`        | 土:最も低いy座標                                                                                                                                                                                                                                                                                                                         |
| `dirtMaxHeight`           | 整数   | `256`      | 土:最も高いy座標                                                                                                                                                                                                                                                                                                                         |
| `gravelSize`              | 整数   | `33`       | 砂利:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                          |
| `gravelCount`             | 整数   | `8`        | 砂利:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                           |
| `gravelMinHeight`         | 整数   | `0`        | 砂利:最も低いy座標                                                                                                                                                                                                                                                                                                                       |
| `gravelMaxHeight`         | 整数   | `256`      | 砂利:最も高いy座標                                                                                                                                                                                                                                                                                                                       |
| `graniteSize`             | 整数   | `33`       | 花崗岩:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                        |
| `graniteCount`            | 整数   | `10`       | 花崗岩:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                         |
| `graniteMinHeight`        | 整数   | `0`        | 花崗岩:最も低いy座標                                                                                                                                                                                                                                                                                                                     |
| `graniteMaxHeight`        | 整数   | `80`       | 花崗岩:最も高いy座標                                                                                                                                                                                                                                                                                                                     |
| `dioriteSize`             | 整数   | `33`       | 閃緑岩:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                        |
| `dioriteCount`            | 整数   | `10`       | 閃緑岩:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                         |
| `dioriteMinHeight`        | 整数   | `0`        | 閃緑岩:最も低いy座標                                                                                                                                                                                                                                                                                                                     |
| `dioriteMaxHeight`        | 整数   | `80`       | 閃緑岩:最も高いy座標                                                                                                                                                                                                                                                                                                                     |
| `andesiteSize`            | 整数   | `33`       | 安山岩:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                        |
| `andesiteCount`           | 整数   | `10`       | 安山岩:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                         |
| `andesiteMinHeight`       | 整数   | `0`        | 安山岩:最も低いy座標                                                                                                                                                                                                                                                                                                                     |
| `andesiteMaxHeight`       | 整数   | `80`       | 安山岩:最も高いy座標                                                                                                                                                                                                                                                                                                                     |
| `coalSize`                | 整数   | `17`       | 石炭:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                          |
| `coalCount`               | 整数   | `20`       | 石炭:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                           |
| `coalMinHeight`           | 整数   | `0`        | 石炭:最も低いy座標                                                                                                                                                                                                                                                                                                                       |
| `coalMaxHeight`           | 整数   | `128`      | 石炭:最も高いy座標                                                                                                                                                                                                                                                                                                                       |
| `ironSize`                | 整数   | `9`        | 鉄:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                            |
| `ironCount`               | 整数   | `20`       | 鉄:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                             |
| `ironMinHeight`           | 整数   | `0`        | 鉄:最も低いy座標                                                                                                                                                                                                                                                                                                                         |
| `ironMaxHeight`           | 整数   | `64`       | 鉄:最も高いy座標                                                                                                                                                                                                                                                                                                                         |
| `goldSize`                | 整数   | `9`        | 金:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                            |
| `goldCount`               | 整数   | `2`        | 金:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                             |
| `goldMinHeight`           | 整数   | `0`        | 金:最も低いy座標                                                                                                                                                                                                                                                                                                                         |
| `goldMaxHeight`           | 整数   | `32`       | 金:最も高いy座標                                                                                                                                                                                                                                                                                                                         |
| `redstoneSize`            | 整数   | `8`        | レッドストーン:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                |
| `redstoneCount`           | 整数   | `8`        | レッドストーン:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                 |
| `redstoneMinHeight`       | 整数   | `0`        | レッドストーン:最も低いy座標                                                                                                                                                                                                                                                                                                             |
| `redstoneMaxHeight`       | 整数   | `16`       | レッドストーン:最も高いy座標                                                                                                                                                                                                                                                                                                             |
| `diamondSize`             | 整数   | `8`        | ダイヤモンド:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                  |
| `diamondCount`            | 整数   | `1`        | ダイヤモンド:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                   |
| `diamondMinHeight`        | 整数   | `0`        | ダイヤモンド:最も低いy座標                                                                                                                                                                                                                                                                                                               |
| `diamondMaxHeight`        | 整数   | `16`       | ダイヤモンド:最も高いy座標                                                                                                                                                                                                                                                                                                               |
| `lapisSize`               | 整数   | `7`        | ラピスラズリ:鉱脈の大きさ（ブロック数）                                                                                                                                                                                                                                                                                                  |
| `lapisCount`              | 整数   | `1`        | ラピスラズリ:1チャンクあたりの鉱脈の数                                                                                                                                                                                                                                                                                                   |
| `lapisCenterHeight`       | 整数   | `16`       | ラピスラズリの鉱脈の中心となるy座標                                                                                                                                                                                                                                                                                                      |
| `lapisSpread`             | 整数   | `16`       | ラピスラズリの鉱脈が中心の上下にどれだけ広がるか                                                                                                                                                                                                                                                                                         |

### サーバー

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server`はこのグループを決めます。パックが設定できる`server.properties`の行で、ゲームモード、難易度、LANに公開したワールドでのコマンドが含まれます。専用サーバーでは、パックがここで設定した値はすべて、サーバーの起動時に`server.properties`に書き込まれるため、このファイルには有効な内容が記されます。サーバーがすでに読み込んだ値にも設定が反映されます。シングルプレイのワールドでは、各行に記したとおり、統合サーバーが持つ値が使われます。空、または数値なら`-1`にすると、サーバー自身の値が残り、`control.server`が`off`の場合は、すべての行がサーバーの値のままになります。

| 設定                   | 種類                                                                   | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------- | ---------------------------------------------------------------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`、`hardcore`、`creative`、`adventure`、`spectator`のいずれか | 空         | すべての新しいワールドが開始されるモード。シングルプレイでは作成時にのみ適用されます。専用サーバーは起動のたびにすべてのワールドを`server.properties`のモードに設定するため、そこではパックのモードがワールドのロード前に`server.properties`（`gamemode`と`hardcore`）に書き込まれます。`hardcore`はサバイバルにセーブ全体のハードコアフラグを加えたもので、`creative`はチートも有効にします |
| `worldLanCommands`     | 真偽値                                                                 | `true`     | `true`：シングルプレイのワールドをLANに公開するプレイヤーは、参加するすべての人にコマンドの使用を許可できます。`false`：LANに公開する画面の「チートの許可」ボタンがグレーになって`false`に固定され、`/publish`を含め、どのように要求されてもコマンドなしで公開されます                                                                                                                       |
| `worldDifficulty`      | リスト                                                                 | なし       | 難易度を`peaceful`、`easy`、`normal`、`hard`のいずれかに固定します。難易度だけを書くとすべてのディメンションに適用され、`dimension=difficulty`の行はそのディメンションに限って上書きします。専用サーバーでは、オーバーワールドの難易度が`server.properties`の`difficulty`に書き込まれます                                                                                                    |
| `worldForceGameMode`   | 真偽値                                                                 | 空         | 参加するプレイヤーを、`true` の場合、毎回サーバーのゲームモードに戻します。`false` の場合、戻しません。`force-gamemode`の行です。LANに公開したシングルプレイのワールドにも適用されます                                                                                                                                                                                                       |
| `worldPvp`             | 真偽値                                                                 | 空         | `true`：プレイヤー同士がダメージを与えられます。`pvp`の行です。シングルプレイのワールドにも適用されます。`false`：ダメージを与えられません                                                                                                                                                                                                                                                   |
| `worldFlight`          | 真偽値                                                                 | 空         | サバイバルで飛行しているプレイヤーをキックせずに`true` の場合、そのままにします。`false` の場合、キックされます。`allow-flight`の行です。シングルプレイのワールドにも適用されます                                                                                                                                                                                                            |
| `worldSpawnProtection` | 整数、-1以上                                                           | `-1`       | スポーン地点の周囲何ブロックを、オペレーターだけが建築できるようにするか。`spawn-protection`の行で、0なら保護なしです。スポーン地点が保護されるのは専用サーバーだけです                                                                                                                                                                                                                      |
| `worldNether`          | 真偽値                                                                 | 空         | `true`：ネザーに入れます（`allow-nether`の行）。`false`：シングルプレイのワールドでも入れなくなります                                                                                                                                                                                                                                                                                        |
| `worldCommandBlocks`   | 真偽値                                                                 | 空         | `true` の場合、コマンドブロックが動作します。`enable-command-block`の行です。シングルプレイのワールドではすでに動作しており、`false`にすると、そこでも動作を止めます                                                                                                                                                                                                                         |
| `worldIdleTimeout`     | 整数、-1以上                                                           | `-1`       | プレイヤーが何分間放置されるとキックされるか。`player-idle-timeout`の行で、0ならキックされません。シングルプレイのワールドにも適用されます                                                                                                                                                                                                                                                   |
| `worldMotd`            | テキスト                                                               | 空         | サーバーリストでサーバー名の下に表示される行。`motd`の行です。LANに公開したシングルプレイのワールドでは、所有者名とワールド名の代わりに表示されます                                                                                                                                                                                                                                          |
| `worldMaxSize`         | 整数、-1〜29999984                                                     | `-1`       | ワールドボーダーが中心から何ブロックまで広がれるかの上限。`max-world-size`の行です。シングルプレイのワールドにも適用されます                                                                                                                                                                                                                                                                 |
| `worldStructures`      | 真偽値                                                                 | 空         | `true`：新しいワールドが構造物を生成します。`generate-structures`の行と、ワールド画面の「構造物の生成」の選択にあたります。`generate-structures`の行と、ワールド画面の「構造物の生成」の選択にあたります。ワールドの作成時にだけ適用されます。`false`：新しいワールドは構造物を生成しません                                                                                                  |
| `worldSpawnMonsters`   | 真偽値                                                                 | 空         | `true`：敵対モブがスポーンします（`spawn-monsters`の行）。`false`：シングルプレイのワールドでも止まります                                                                                                                                                                                                                                                                                    |
| `worldSpawnAnimals`    | 真偽値                                                                 | 空         | `true`：動物がスポーンします（`spawn-animals`の行）。`false`：シングルプレイのワールドでも止まります                                                                                                                                                                                                                                                                                         |
| `worldSpawnNpcs`       | 真偽値                                                                 | 空         | `true`：村人がスポーンします（`spawn-npcs`の行）。`false`：シングルプレイのワールドでも止まります                                                                                                                                                                                                                                                                                            |
| `worldViewDistance`    | 整数、-1〜32                                                           | `-1`       | 専用サーバーが各プレイヤーに何チャンク先までワールドを送るか。`view-distance`の行です。シングルプレイのワールドでは、代わりに描画距離に従います                                                                                                                                                                                                                                              |
| `worldBuildHeight`     | 整数、-1〜256                                                          | `-1`       | ブロックを設置できる最も高いy座標。`max-build-height`の行で、64から256の間の16の倍数に丸められます。シングルプレイのワールドにも適用されます                                                                                                                                                                                                                                                 |

**`worldGameMode`**（`server`グループ）:`survival`、`hardcore`、`creative`、`adventure`、`spectator`のいずれかです。ワールドの作成時にのみ適用され、すでに存在するワールドには手を加えません。後からモードを変更することも制限しません。`hardcore`はサバイバルにバニラのセーブ全体のハードコアフラグを加えたもので、`creative`は作成画面のチェックボックスと同様にチートも有効にします。作成画面では、モード（とパックのシード値）があらかじめ選択された状態で開きます。プレイヤーはそこで変更できますが、パックは作成時にそれを元に戻します。`adventure`と`spectator`はその画面では選べず、ワールドの作成時に適用されます。

**`worldLanCommands`**（`server`グループ）:`true`（デフォルト）では、LANに公開画面はバニラのままです。`false`にすると、「チートの許可」ボタンが灰色になってオフに固定されるため、ワールドをLANに公開するプレイヤーが、参加する全員にコマンドを渡すことはできません。ワールドは、何が要求しても（`/publish`を含む）、サーバー側でもコマンドなしで公開されます。これはLANへの公開だけを制御し、専用サーバーには影響しません。

**`worldDifficulty`**（`server`グループ）:`peaceful`、`easy`、`normal`、`hard`のいずれかです。難易度だけを書くとすべてのディメンションに適用され、`dimension=difficulty`の行(`-1=hard`)はディメンションごとに上書きします。この固定は、ポーズメニューからの変更にも有効です。空（デフォルト）の場合は、難易度はプレイヤーに任されます。

### ログ出力

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| 設定                   | 種類   | デフォルト | 説明                                                                                                                            |
| ---------------------- | ------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | 真偽値 | `true`     | `true` のとき、Modと鉱石の種類ごとに、最初に締め出されたときにログに記録します。`false` のときは何も記録しません                |
| `logBlockedBiomes`     | 真偽値 | `true`     | `true`：どのバイオームが阻止されたかを、Modごとの数でログに記録します。`false`：そのような数は記録されません                    |
| `logBlockedGenerators` | 真偽値 | `true`     | `true` の場合、ジェネレーターとModごとに、最初に阻止されたときをログに記録します。`false` の場合、何も記録しません              |
| `logBlockedRecipes`    | 真偽値 | `true`     | `true`：阻止されたものの数をModごとにログに記録します。`false`：何もログに記録されません                                        |
| `logBlockReplacements` | 真偽値 | `true`     | `true`：各置き換えが最初に行われたときと、ワールドが追いついたときの合計を記録します。`false`：これについては何も記録されません |

`logBlockedOres`、`logBlockedBiomes`、`logBlockedRecipes`、`logBlockReplacements`はそれぞれ、何かが最初に拒否されたときをログに記録します。足りないものから推測するのではなく、ブロックのルールが実際に何を捕らえたかを確認できます。ルールが何も効いていない、あるいは効きすぎているように思えるときは、まずこれを有効にしてください。

パックがエラーを記録すると、オペレーターにはチャットで知らされます。Modの設定で、警告についても知らせるように設定できます：

| オプション        | カテゴリ | デフォルト | 動作                                                                                                                                                            |
| ----------------- | -------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`  | `false`    | `true`：オペレーターにも、警告を記録したパックが一度だけ知らされます。参加したとき、または警告が記録された直後に知らされます。`false`：エラーのみが知らされます |

### レシピ

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| 設定                  | 種類                                 | デフォルト  | 説明                                                                                                                                                                                                                                                                                                                                                                                                |
| --------------------- | ------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | 真偽値                               | `false`     | `true` の場合、`recipeWhitelist`に挙げたMod以外の、すべてのクラフトレシピを削除します。`false` の場合、クラフトレシピはそのまま残ります。ホワイトリストにはデフォルトで `minecraft` だけが入っているため、バニラのレシピは残り、ほかのすべてのModのレシピは消えます。自分のパックのレシピを残すには、そのパックの名前空間を挙げてください。CraftTweakerとGroovyScriptで追加されたものは常に残ります |
| `recipeWhitelist`     | Mod IDのリスト                       | `minecraft` | クラフトレシピが残るMod                                                                                                                                                                                                                                                                                                                                                                             |
| `blockedRecipeMods`   | Mod IDのリスト                       | なし        | ホワイトリストの内容に関係なく、クラフトレシピを完全に削除するMod                                                                                                                                                                                                                                                                                                                                   |
| `blockFurnaceRecipes` | 真偽値                               | `false`     | `true`：かまどレシピについて同じ設定で、Modは作られるアイテムから読み取ります。`false`：かまどレシピは削除されません                                                                                                                                                                                                                                                                                |
| `furnaceWhitelist`    | Mod IDのリスト                       | `minecraft` | かまどのレシピが残るMod                                                                                                                                                                                                                                                                                                                                                                             |
| `blockedFurnaceMods`  | Mod IDのリスト                       | なし        | かまどのレシピを完全に削除するMod                                                                                                                                                                                                                                                                                                                                                                   |
| `recipeMatch`         | `recipe`、`output`、`both`のいずれか | `recipe`    | クラフトレシピを阻止するとき、Mod IDをどこから読み取るか。レシピ自身の名前、作られるアイテム、またはそのどちらかです。どちらかを指定した場合、どちらかが一致すれば阻止され、どちらかがホワイトリストに入っていれば除外されます                                                                                                                                                                      |

`blockRecipes`と`blockFurnaceRecipes`は、それぞれのホワイトリストに挙げたMod以外のすべてを削除します。どちらのホワイトリストにもデフォルトでは `minecraft` だけが入っているため、バニラのレシピは残り、ほかのすべてのModのレシピは消えます。自分のパックのレシピを残すには、そのパックの名前空間を挙げてください。CraftTweakerとGroovyScriptで追加されたものは、ホワイトリストの内容に関係なく常に残ります。ホワイトリストは`recipeWhitelist`と`furnaceWhitelist`で、`blockedRecipeMods`と`blockedFurnaceMods`は逆に、ホワイトリストの内容に関係なく、指定したModのレシピを削除します。`recipeMatch`は、クラフトレシピを阻止するとき、Mod IDをどこから読み取るかを決めます。デフォルトの`recipe`はレシピ自身の名前を使い、`output`は作られるアイテムを使い、`both`はどちらかが一致すれば阻止し、どちらかがホワイトリストに入っていれば除外します。

#### レシピの再読み込み

*各グループの働き*

レシピは通常、起動時に一度だけ読み込まれます。Modの設定にある1つの項目で、`/rdplserver reload` で再度読み込めるようになります：

| オプション | カテゴリ | デフォルト | 動作                                                                                                                                                                                    |
| ---------- | -------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes`  | `reload` | `false`    | `true`：`/rdplserver reload` で、クラフトレシピ、かまど、鉱石辞書の変更も再実行されます。ほかのModやスクリプトが追加したレシピには触れません。`false`：これらの変更には再起動が必要です |

レシピ全体を置き換えるファイルは、依然として再起動が必要で、ログにその名前が記録されます。変更されたレシピをレシピブックとJEIで見るには、プレイヤーは再ログインする必要があります。

ほかにもいくつかのものは再起動を待ちます。`kind` を持つエンティティの種類と、`container` を持つブロックまたはアイテムの定義です。ログには、追加、変更、削除された各項目の名前が記録されます。ジェネレーターは、パックのスキャンの直後に再び実行されます。Modを入れているサーバー上のプレイヤーは、自分側を自動的に更新します。`vanillaClients` がオンのときは、更新されません。

---

[目次](../../HOWTO.md#日本語) · [← 前へ](09-control-1.md) · [次へ →](10-other-mods.md)
