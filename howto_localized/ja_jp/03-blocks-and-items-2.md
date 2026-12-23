[目次](../../HOWTO.md#日本語) · [← 前へ](03-blocks-and-items-1.md) · [次へ →](04-crafting-loot-and-trade.md)

## アイテム

*ブロックとアイテム*

`<namespace>/items/*.json`

ファイルのパスがアイテムのレジストリ名になるため、`mypack/items/ruby.json` は `mypack:ruby` を登録します。`variants` の中のキーは、そのアイテムのメタデータ値に付ける名前で、それぞれのモデルは `models/item/ruby/<key>.json` に置きます。

すべてのキーを一度に示しています。実際のファイルには必要なものだけを書きます。ある種類向けと記されたキーは、その種類だけが読み込みます。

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
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### アイテムの種類

*アイテム*

| 種類                | 得られるもの                                                                                                                                              |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | 通常のアイテム。`type` がないときに使われます                                                                                                             |
| `food`              | 食べるもの。空腹度と隠し満腹度を回復します                                                                                                                |
| `drink`             | 食べずに飲むもの。空の容器が返ります                                                                                                                      |
| `tool`              | マテリアルから作るつるはし、斧、シャベル、剣                                                                                                              |
| `armor`             | マテリアルから作るヘルメット、チェストプレート、レギンス、ブーツ                                                                                          |
| `seed`              | 自作の作物の1つを植えます                                                                                                                                 |
| `potion`            | 使うと自作のポーション効果が適用されます                                                                                                                  |
| `portway`           | ポートウェイへ移動します。すべての地点のメニューを開くか、結び付けたポートウェイへ向かいます。[ポートウェイ](03-blocks-and-items-1.md#ポートウェイ)を参照 |
| `potion_bottle`     | 自作のポーションの種類を保持し、クリエイティブタブに表示します                                                                                            |
| `container_upgrade` | 設置済みのコンテナを、中身を保ったまま大きなコンテナに変えます。[コンテナのアップグレード](03-blocks-and-items-1.md#コンテナのアップグレード)を参照       |
| `rocket`            | Galacticraft のロケットのバリアントを発射台に設置します                                                                                                   |
| `record`            | ジュークボックスで再生される音楽ディスクです。その `jukebox` のキーは下に書きます                                                                         |
| `bow`               | 独自の耐久値、修理用のアイテム、矢のダメージ、矢の速度、引き時間、拡散を持つ弓。そのキーは下に書きます                                                    |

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

`rocket` は、設置するエンティティのバリアントを `rocket` で指定します。Galacticraft が必要で、導入されていない場合や `rocket` がない場合は何も登録されず、ログにその旨が記録されます。「エンティティのバリアント」の「Galacticraftのロケット」を参照してください。

`record` は音楽ディスクです。その `jukebox` オブジェクトが、曲の名前とジュークボックスでの振る舞いを決めます。

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| キー                 | 必須   | 値          | デフォルト             | 説明                                                                                                                                                                                               |
| -------------------- | ------ | ----------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | はい   | サウンドID  | なし                   | ジュークボックスが再生する曲です。ない場合はエラーがログに記録され、そのアイテムは登録されません                                                                                                   |
| `jukebox.ticks`      | いいえ | 整数、1以上 | 曲は自然に終わりません | 曲の長さ（ティック）です。1.12.2のジュークボックスは曲を自然に終わらせないので、1.12.2ではこの値は無視されます                                                                                     |
| `jukebox.comparator` | いいえ | 0から15     | 下を参照               | ディスクを入れたジュークボックスからコンパレーターが読み取るレベルです。省くと1.12.2はバニラのレベルを保ち、1.20.1以降では1になります。0から15の外の値はログに記録され、省いたものとして扱われます |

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

`locates` を持つ通常のアイテムはロケーターコンパスになります。右クリックでその名前に該当する最も近い場所を探してアイテムをそこへ向け、針がどこに定まったかが持ち主に伝えられます。名前は `Village` のようなバニラのストラクチャー、`minecraft:river` のようなバイオームID、または `locateAs` で登録した名前です。スタックは1個までで、`cooldown` は次の検索を受け付けない時間を決めます。

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

目標はスタックに保存されるため、次に右クリックするまでアイテムは目標を指し続け、ほかのディメンションでは針が回り続けます。針はアイテム自身のモデルが描き、バニラのコンパスと同じ `angle` オーバーライドを使って、1フレームにつき1項目を並べます。

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

`sleepingBag` を持つ通常のアイテムは寝袋になります。夜に頑丈なブロックの上面を右クリックすると、持ち主はその上のブロックに横になります。使える条件はベッドと同じで、夜であること、睡眠が許可されたディメンションであること、8ブロック以内に敵対的なモブがいないことです。すべてのプレイヤーが眠ると、ベッドの場合と同様に夜が明けます。起きてもリスポーン地点は変わらず、寝袋はインベントリに残ります。`cooldown` で、続けて使えないようにできます。

### アイテムファイルのキー

*アイテム*

`<namespace>/items/*.json`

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
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

`#` で始まる `locates` の名前はタグですが、このバージョンにはストラクチャのタグがありません。そのためアイテムは `locates` なしで登録され、ログにその旨が書かれます。

| キー                  | 必須              | 値                                                           | デフォルト           | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------- | ----------------- | ------------------------------------------------------------ | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | はい              | バリアント名からバリアントへのオブジェクト                   |                      | メタデータ値ごとに1エントリ。キーは、ブロックステート、モデルのパス、言語キーでその値を指す名前になります。レジストリ名はファイル自身のパスから決まります                                                                                                                                                                                                                                                                                                                                                                                     |
| `type`                | いいえ            | 上記の種類のいずれか                                         | `basic`              | アイテムがどの種類になるか                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `creativeTab`         | いいえ            | タブ名                                                       | なし                 | 表示されるタブ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `material`            | tool、armor用     | マテリアル名                                                 | なし                 | 自作のマテリアルのうち、何で作られているか                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `toolClass`           | tool用            | `pickaxe`、`axe`、`shovel`、`sword`、`hoe`                   | なし                 | 道具の種類。`hoe` は素材から作られたバニラのクワで、ゲームのクワと同じく耕します。`attackSpeed` は適用されません                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `durability`          | bow               | 整数、0以上                                                  | `384`                | 弓が壊れるまでの発射数。[アイテムの種類](#アイテムの種類)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `repair`              | bow               | アイテムIDまたは `#` の鉱石辞書名                            | なし                 | 弓を修理するもの。[アイテムの種類](#アイテムの種類)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `damage`              | bow               | 小数                                                         | `1.0`                | 矢のダメージを掛け算します。[アイテムの種類](#アイテムの種類)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `velocity`            | bow               | 小数                                                         | `1.0`                | 矢の速さを掛け算します。[アイテムの種類](#アイテムの種類)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `drawTime`            | bow               | 小数                                                         | `1.0`                | 完全に引くまでの時間を拡大縮小します。[アイテムの種類](#アイテムの種類)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `inaccuracy`          | bow               | 小数                                                         | `1.0`                | 矢がどれだけ逸れるか。[アイテムの種類](#アイテムの種類)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `ammo`                | bow               | アイテムIDのリスト                                           | 任意の矢             | 弓に装填できるもの。[アイテムの種類](#アイテムの種類)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `slot`                | armor用           | `head`、`chest`、`legs`、`feet`                              | なし                 | 装備する部位。`helmet`、`chestplate`、`leggings`、`boots` も使えます                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `eat`                 | 食べ物            | 真偽値                                                       | `false`              | `true` のとき、食べるアニメーションを使います。`false` のときは使いません                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `alwaysEdible`        | 食べ物            | 真偽値                                                       | `false`              | `true` のとき、満腹度が満タンでも食べられます。`false` のときは空腹のときだけ食べられ、バニラと同じです                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `useDuration`         | drink、potion用   | 整数、ティック                                               | `32`                 | `drink` と `potion` 用。飲むのにかかる時間（ティック、20ティック = 1秒）。それ以外の種類では無視されます                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `attackReach`         | いいえ            | 小数、ブロック                                               | `3.0`                | メインハンドのアイテムでの一撃が届く距離。モブへの右クリックにも適用されます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `sweep`               | いいえ            | オブジェクト                                                 | なし                 | フルパワーの一撃の周りにいるほかのモブにも傷を負わせます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `combo`               | いいえ            | オブジェクト                                                 | なし                 | `window` ティック以内に続けた攻撃が `steps` を順に進みます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fireSeconds`         | いいえ            | 整数、0 以上                                                 | `0`                  | 命中した攻撃で標的をこの秒数の間燃やします。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fireSkips`           | いいえ            | エンティティIDまたは種類のリスト                             | なし                 | 命中の一撃で燃えないモブ。`finisher` がすでに扱うものなど。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `finisher`            | いいえ            | オブジェクト                                                 | なし                 | 列挙したモブへのとどめの一撃。ゲームの攻撃の後、ティックの終わりに与えます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `chargeLeap`          | いいえ            | オブジェクト                                                 | なし                 | 使用を押し続けて離すと、プレイヤーを打ち上げます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `landingSlam`         | いいえ            | オブジェクト                                                 | なし                 | 十分な滞空時間のあとの着地はダメージを与え、周囲のものすべてに影響します。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `fallImmune`          | いいえ            | 真偽値                                                       | `false`              | 防具のみ。`feet` の部位で `true` にすると、身に着けた人は落下ダメージを受けません。ほかの部位やほかの種類ではエラーがログに出て、キーは無視されます                                                                                                                                                                                                                                                                                                                                                                                           |
| `explosionResistance` | いいえ            | 小数、0〜1                                                   | `0`                  | 防具のみ。爆発ダメージから差し引かれる割合で、`0.1` は10%です。身に着けている部位の合計で、`1` を上限とします。防具ポイントを数える前に差し引かれます                                                                                                                                                                                                                                                                                                                                                                                         |
| `knockbackResistance` | いいえ            | 小数、0〜1                                                   | `0`                  | 防具のみ。そのアイテムを自分のスロットに着けている間、ノックバック耐性を加えます。`0.6` は60%、`1` で一切ノックバックされません。着用者のノックバック耐性に加算され、外すと消えます                                                                                                                                                                                                                                                                                                                                                           |
| `attractItems`        | いいえ            | オブジェクト                                                 | なし                 | 毎ティック、落ちているアイテムを持ち主に引き寄せます。防具は身に着けている間、ほかのアイテムはメインハンドにある間に適用されます。以下を参照                                                                                                                                                                                                                                                                                                                                                                                                  |
| `heldSound`           | いいえ            | 音の名前                                                     | なし                 | アイテムをどちらかの手に持っているプレイヤーにループ再生される音。ライトセーバーのうなりのような音で、持ち替えるかしまうとすぐに止まります。持っている本人だけに、最大音量で方向なしに聞こえます。`sounds.json` には、ファイルを指す項目のほかに何も要りません                                                                                                                                                                                                                                                                                |
| `onHit`               | いいえ            | オブジェクトの配列                                           | なし                 | 各エントリーは、攻撃が当たったときにポーション効果や範囲ダメージを与えます。[武器](#武器)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `unbreakable`         | いいえ            | `true` または `false`                                        | `false`              | アイテムは損耗せず、耐久値のバーも表示されません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `noBlockBreak`        | いいえ            | `true` または `false`                                        | `false`              | メインハンドにアイテムを持って振っても、ブロックは壊れません。クリエイティブの剣と同じです                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `attackSpeed`         | いいえ            | 小数                                                         | 道具の種類に応じた値 | `tool` では攻撃速度の属性。剣なら `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `cooldown`            | いいえ            | 整数、ティック                                               | `0`                  | `food`、`drink`、`potion` では、消費されたあとにアイテムが再使用を受け付けない時間。そのあとに `runs` と `script` が実行されます。`rolls` を持つアイテムでは、抽選の間隔。`runs` を持つアイテムでは、次に右クリックできるまでの時間で、バニラのアイテムのクールダウン表示として示されます                                                                                                                                                                                                                                                     |
| `container`           | food用、drink用   | アイテム名                                                   | なし                 | スタックの最後の1個が消費されたとき、あとに残って返されるもの（瓶やボウルなど）                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `crop`                | seed用            | ブロック名                                                   | なし                 | 植える作物                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `soil`                | seed用            | ブロック名                                                   | `minecraft:farmland` | 植えられる地面                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`             | portway用         | オブジェクト                                                 | なし                 | 移動アイテムの設定: 移動に関係する[ポートウェイのキー](03-blocks-and-items-1.md#ポートウェイ)と、`consume`、`bind`。[移動アイテム](03-blocks-and-items-1.md#移動アイテム)を参照                                                                                                                                                                                                                                                                                                                                                               |
| `upgrade`             | container_upgrade | オブジェクト                                                 | なし                 | コンテナ用アップグレードアイテムの設定: `paths`、`consume`、`unopenedLoot`。[コンテナのアップグレード](03-blocks-and-items-1.md#コンテナのアップグレード)を参照                                                                                                                                                                                                                                                                                                                                                                               |
| `rocket`              | rocket用          | `namespace:name`                                             | なし                 | 設置するエンティティのバリアント                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `rolls`               | いいえ            | `coin`、`d6`、`2d6+1`、ダイスまたはデッキ                    | なし                 | 通常のアイテムで、右クリックすると `/rdplserver game` と同様に抽選を行い、パックのデフォルトの通知先に知らせます。[サイコロとデッキ](08-game-modes.md#サイコロとデッキ)を参照                                                                                                                                                                                                                                                                                                                                                                 |
| `rollStore`           | いいえ            | 目標の名前                                                   | なし                 | `rolls` を持つアイテムで、使うたびに出目の合計を持ち主のスコアとして書き込むスコアボードの目標。存在しない目標を指定すると、チャットに一行出してロールを断ります                                                                                                                                                                                                                                                                                                                                                                              |
| `bauble`              | いいえ            | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | なし                 | アイテムを身に着けられるBaublesのスロット。アイテムの種類は問いません。Baublesが入っていなければ無視されます                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `wornEffects`         | いいえ            | エフェクトのリスト                                           | なし                 | アイテムがBaublesのスロットに入っている間、身に着けている人に維持されるポーションエフェクト。`potion`、`amplifier`、`ambient`、`showParticles` で書きます                                                                                                                                                                                                                                                                                                                                                                                     |
| `wornAttributes`      | いいえ            | 属性変更のリスト                                             | なし                 | アイテムがBaublesのスロットに入っている間、身に着けている人に維持される属性の変更。`attribute`、`amount`、`operation` で書きます                                                                                                                                                                                                                                                                                                                                                                                                              |
| `locates`             | いいえ            | `Village`, `minecraft:river`                                 | なし                 | 通常のアイテムでは、右クリックでその名前に該当する最も近い場所を探し、コンパスのようにアイテムをそこへ向けます。名前はバニラのストラクチャーまたはバイオーム、あるいは `locateAs` で登録した名前です。スタックは1個までです。上のロケーターコンパスの段落を参照してください                                                                                                                                                                                                                                                                   |
| `locatesEye`          | いいえ            | 真偽値                                                       | `false`              | `true`: `locates` を持つアイテムで、場所が見つかった右クリックは、保持者からその方向へ、バニラのエンダーアイと同じように飛ぶエンダーアイも投げます                                                                                                                                                                                                                                                                                                                                                                                            |
| `locatesSound`        | いいえ            | サウンドイベントのID                                         | なし                 | `locates` を持つアイテムで、右クリックのたびに保持者に再生されるサウンド。`minecraft:entity.endereye.launch` など                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `locatesRange`        | いいえ            | 整数、ブロック                                               | `0`                  | `locates` を持つアイテムで、場所までの距離の上限。保持者から水平に測り、それより遠い場所は見つからなかったものとして扱われます。`0` は上限なし                                                                                                                                                                                                                                                                                                                                                                                                |
| `passesTurn`          | いいえ            | 真偽値                                                       | `false`              | 通常のアイテムで、右クリックすると `/rdplserver game pass` と同様に持ち主の手番をパスします。`false` ではパスしません。[順番の交代](08-game-modes.md#順番の交代)を参照                                                                                                                                                                                                                                                                                                                                                                        |
| `sleepingBag`         | いいえ            | 真偽値                                                       | `false`              | `true`: 通常のアイテムで、ブロックの上を右クリックすると、ベッドと同じように夜を飛ばすため、保持者がそこに横になって眠ります。リスポーン地点は設定されず、アイテムは消費されません。眠ることが許されている場所でだけ働きます。`locates`、`rolls`、`passesTurn` があると無視されます。`false`: 右クリックしても横になりません                                                                                                                                                                                                                  |
| `firework`            | いいえ            | オブジェクト                                                 | なし                 | 右クリックで花火を打ち上げる、または炸裂させます。どの種類のアイテムでも使えます。[花火](#花火)を参照                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `runs`                | いいえ            | 関数ID                                                       | なし                 | 右クリックすると、空中でもブロックの上でも、保持者として、サーバー上で関数を実行します。通常のアイテムで使えます。`rolls`、`locates`、`passesTurn`、`sleepingBag` のいずれかを持つ場合は、その固定の使用のあとに実行されます。ツール、防具、コンテナのアイテムは独自の右クリックを保ちます。食べ物、飲み物、ポーションのアイテムは、消費されたあとに実行されます。`"cancel"` を返すスクリプトは、クールダウンを飛ばします。どのパックも提供しない関数はログに記録され、何も実行されません。これがなければ、右クリックは以前と同じ動作をします |
| `script`              | いいえ            | テキスト                                                     | なし                 | 右クリックで実行するスクリプト。[スクリプト](09-control-1.md#スクリプト)を参照。`runs` と一緒に設定できます。結果が `"cancel"` のスクリプトは、アイテムのクールダウンを飛ばします                                                                                                                                                                                                                                                                                                                                                             |
| `needs`               | いいえ            | オブジェクト                                                 | なし                 | アイテムを使うためにプレイヤーが満たす必要がある条件。満たさないプレイヤーは、そのアイテムで右クリックも攻撃もできず、まだ使えないと知らされます。キーは `advancement` と、ゲートの `unlock` の常時キー（`team`、`notTeam`、`anyTeam`、`tag`、`objective` と `scoreAtLeast`、`scoreOf`）です。上の例を参照                                                                                                                                                                                                                                    |
| `scriptFile`          | いいえ            | パス                                                         | なし                 | 同じもので、`scripts/` 以下のパスを `.js` で終わる形で指定します。[スクリプト](09-control-1.md#スクリプト)を参照                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`            | いいえ            | Mod ID またはパックの名前空間のリスト                        | なし                 | すべてが揃っていない限り、このファイルは読み飛ばされます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `weight`              | いいえ            | 0以上の数値                                                  | なし                 | このアイテム（ブロックの場合はそのアイテム）の持ち運びの重さ。単位は重さのファイルのものです。すべての重さのファイルのエントリより優先されます。[アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)を参照                                                                                                                                                                                                                                                                                                                          |
| `fireResistant`       | いいえ            | 真偽値                                                       | `false`              | `true` のとき、ドロップしたアイテムは火や溶岩で燃えません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rarity`              | いいえ            | `common`、`uncommon`、`rare`、`epic`、またはチャットの色     | `common`             | アイテムのレアリティを決めます。名前の色になります。`gold` や `dark_purple` のような色も使えます。どのバリアントの `rarity` よりも優先されます。不明な名前はエラーをログに出し、アイテムは `common` になります                                                                                                                                                                                                                                                                                                                                |
| `rarityWhen`          | いいえ            | オブジェクトのリスト                                         | なし                 | スタックによって変わるレアリティです。各項目は、上と同じ形で書いた `rarity` と、`nbt`（スタックのデータが含むSNBT）、`damage`（スタックのメタデータ）のどちらか一方、または両方を持ちます。一致した最初の項目が `rarity` より優先されます                                                                                                                                                                                                                                                                                                     |
| `glint`               | いいえ            | 真偽値                                                       | 変更なし             | `true`：アイテムは常にエンチャントの輝きを表示します。`false`：エンチャントされていても、決して表示しません                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enchantability`      | いいえ            | 0以上の整数                                                  | 変更なし             | テーブルがそのアイテムに与えるエンチャントの良さです。どの種類のアイテムにも使えます。金は22です                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `full3d`              | いいえ            | 真偽値                                                       | 変更なし             | `true`：ツールや剣のように持ちます。`false`：普通のアイテムのように持ちます                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `attributes`          | いいえ            | オブジェクト                                                 | なし                 | アイテム自身の属性修飾子に加える修飾子。例：`{"generic.attackDamage": 4}`。詳細形の `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` では `operation`（`0`から`2`）と `slot`（`mainhand`、`offhand`、`feet`、`legs`、`chest`、`head`）も指定できます。スロットを省略すると、アイテム本来のスロットを使います。防具は防具のスロット、盾はオフハンド、それ以外はメインハンドです。修飾子はアイテム自身の値に加算されるので、攻撃力+4の鉄の剣は `1 + 5 + 4 = 10` と表示されます                                             |
| `repair`              | いいえ            | `false`、またはアイテムID、`ns:id:meta`、`#ore`、`*`         | なし                 | `false` で金床での修理を拒否します（同じアイテム2つを組み合わせることはできます）。文字列はそのアイテムを修理する素材になり、通常のバニラの費用がかかります。`true` や空文字列はエラーをログに出し、修理の動作は変えません。アイテム自身の `repair` は金床のルールファイルより優先され、金床の設定がオフでも働きます。`bow` では文字列は従来どおり弓自身の修理素材のままです                                                                                                                                                                  |

`attractItems` は `radius` を取ります。単位はブロックで（`4.0`、0.5から32）、`strength` は、毎ティック、アイテムをあなたに向けて押す強さで、単位はブロック毎ティック二乗です（`0.004`、0.0001から0.2。重力は0.04）。まだ拾えないアイテムには触れません。`attractItems` を持つ2つの部品はそれぞれ引き寄せるので、重なります。範囲外の値を設定したキーはエラーをログに出し、デフォルト値を使います。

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
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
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

| キー         | 必須   | 値                                       | デフォルト | 内容                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ------ | ---------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `firework`   | いいえ | オブジェクト                             | なし       | アイテムを右クリックすると、花火を打ち上げる、または炸裂させます                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `replaceUse` | いいえ | 真偽値                                   | `false`    | `false`：独自の右クリック動作を持つアイテム（食べ物、飲み物、ツール、`rolls`、`locates` など）はそれを保ち、花火はスニーク中だけ発射されます。独自の使い方がないアイテムは、通常のクリックで発射されます。`true`：通常のクリックで常に発射され、アイテム本来の使い方は失われます                                                                                                                                                                                                                             |
| `mode`       | いいえ | `launch` または `burst`                  | `launch`   | `launch`：ロケットが `flight` の間上昇して炸裂します。`burst`：ロケットが対象の位置で即座に炸裂します                                                                                                                                                                                                                                                                                                                                                                                                        |
| `on`         | いいえ | `block`、`air`、`both`                   | `block`    | `block`：ブロックを右クリックし、ロケットはバニラと同様にクリックした面に立ちます。`air`：空中で右クリックし、視線の方向に2ブロック進んだ位置から始まります。`both`：どちらでも                                                                                                                                                                                                                                                                                                                              |
| `flight`     | いいえ | `0`〜`3` の整数                          | `1`        | バニラと同じ飛行時間で、`1` がおよそ1秒です                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `consume`    | いいえ | 真偽値                                   | `true`     | `true` のとき、1回の打ち上げでアイテムを1つ消費します。クリエイティブでは消費しません。`false` のときは、アイテムは消費されません                                                                                                                                                                                                                                                                                                                                                                            |
| `dispense`   | いいえ | 真偽値                                   | `true`     | `true` のとき、ディスペンサーがアイテムをロケットとして発射します。`launch` は向いている側へ、`burst` は正面のブロックで炸裂します。`false`：ディスペンサーは `firework` がない場合と同じようにアイテムをドロップします                                                                                                                                                                                                                                                                                      |
| `explosions` | いいえ | リスト                                   | なし       | バニラの炸裂で、それぞれ下のキーを持ちます。空のリストは、バニラの炸裂もバニラのダメージもなしを意味します                                                                                                                                                                                                                                                                                                                                                                                                   |
| `detonate`   | いいえ | 関数IDまたはオブジェクト                 | なし       | ロケットが爆発するたびに、サーバーでロケットの位置で実行される関数。同じ瞬間に `firework_burst` のスクリプトイベントも発火します。どのパックも提供しない関数はログに出て、何も実行されません。オブジェクトの形では `runs`、`script` または `scriptFile`、`args`、`include` を取ります。いずれも省略可能で、[定義内のスクリプト](09-control-1.md#定義内のスクリプト)と同じ書き方です。関数が先に実行され、次にスクリプトが `pos` を渡されて実行されます。失敗したスクリプトはログに記録され、何も変更しません |
| `burst`      | いいえ | オブジェクト、またはオブジェクトのリスト | なし       | アイテム独自の炸裂：爆発時にロケットの位置から飛び散る、アイテムのパーティクルです。単一のオブジェクトは、要素1つのリストとして扱われます                                                                                                                                                                                                                                                                                                                                                                    |

**`explosions` エントリのキー**

| キー               | 必須   | 値                                                     | デフォルト                   | 内容                                                                                    |
| ------------------ | ------ | ------------------------------------------------------ | ---------------------------- | --------------------------------------------------------------------------------------- |
| `shape`            | いいえ | `small_ball`、`large_ball`、`star`、`creeper`、`burst` | `small_ball`                 | その炸裂のバニラの形                                                                    |
| `colors`、`fade`   | いいえ | 16進カラーのリスト                                     | `colors` は白、`fade` はなし | 色と、その色から変わっていく色。バニラの染料と同じです                                  |
| `trail`、`twinkle` | いいえ | 真偽値                                                 | `false`                      | `true` のとき、バニラの尾を引く効果と点滅が付きます。`false` のときはどちらも付きません |

**`burst` エントリのキー**

| キー       | 必須                       | 値                                     | デフォルト                                      | 内容                                                                                                                                                                                                                                                                                      |
| ---------- | -------------------------- | -------------------------------------- | ----------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | `texture` がない場合は必須 | アイテム名                             | なし                                            | パーティクルがアイコンを表示するアイテム。`texture` を設定していない場合は必須です。ない場合、そのエントリはログにエラーを出して除外されます                                                                                                                                              |
| `texture`  | いいえ                     | テクスチャのパス                       | なし                                            | アイテムの代わりにテクスチャから描かれるパーティクル。`mypack:particle/popcorn` は `assets/mypack/textures/particle/popcorn.png` です。クライアントにRDPLが必要で、ない場合はこのエントリのパーティクルは表示されません。`particle` と `texture` の両方がある場合は、`texture` を使います |
| `count`    | いいえ                     | `1`〜`200` の整数                      | `40`                                            | パーティクルの数                                                                                                                                                                                                                                                                          |
| `speed`    | いいえ                     | 浮動小数点数                           | `0.3`                                           | パーティクルの速さ（ブロック/ティック）                                                                                                                                                                                                                                                   |
| `pattern`  | いいえ                     | `sphere`、`ring`、`fountain`、`points` | `sphere`                                        | `sphere`：全方向。`ring`：水平な平たい円。`fountain`：上向きの円錐。`points`：`points` のリスト                                                                                                                                                                                           |
| `points`   | `pattern: points` のとき   | `[x, y, z]` のリスト                   | なし                                            | 点ごとにパーティクルを1つ、その方向へ `speed` に合わせた速さで飛ばします。`count` は無視されます。使える点がないとそのエントリは除外されます                                                                                                                                              |
| `spread`   | いいえ                     | `0`〜`1` の浮動小数点数                | `0`                                             | 各方向に加えるランダムなぶれ                                                                                                                                                                                                                                                              |
| `delay`    | いいえ                     | `0`〜`40` の整数                       | `0`                                             | 爆発の何ティック後にこのエントリが、ロケットが炸裂した位置から発動するか                                                                                                                                                                                                                  |
| `sound`    | いいえ                     | サウンド名                             | `explosions` が空なら炸裂音、そうでなければなし | 爆発時にサーバーが鳴らすサウンド。バニラの炸裂は自前の音を鳴らします                                                                                                                                                                                                                      |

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
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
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

| キー        | 必須   | 値                                             | デフォルト                      | 内容                                                                                                                          |
| ----------- | ------ | ---------------------------------------------- | ------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `type`      | はい   | `resourcedatapackloader:firework_rocket`       | なし                            | レシピの種類                                                                                                                  |
| `result`    | いいえ | `item` と `count` を持つアイテムのオブジェクト | `minecraft:fireworks`、個数 `3` | クラフトされたロケット                                                                                                        |
| `paper`     | いいえ | アイテムのオブジェクト                         | `minecraft:paper`               | グリッドが受け取る紙1枚                                                                                                       |
| `powder`    | いいえ | アイテムのオブジェクト                         | `minecraft:gunpowder`           | 飛行: グリッド内の火薬の数。`1` から `maxPowder` まで                                                                         |
| `star`      | いいえ | アイテムのオブジェクト                         | `minecraft:firework_charge`     | グリッド内の星ごとに、その `Explosion` からバニラの爆発を追加します。爆発のない星は何も追加しません。星の数に制限はありません |
| `maxPowder` | いいえ | 整数 `1` から `3`                              | `3`                             | グリッドが受け取る火薬の上限                                                                                                  |

**花火の星のレシピのキー**

| キー                  | 必須   | 値                                                                | デフォルト                                                                                       | 内容                                                                                                                                       |
| --------------------- | ------ | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`                | はい   | `resourcedatapackloader:firework_star`                            | なし                                                                                             | レシピの種類                                                                                                                               |
| `result`              | いいえ | `item` と `count` を持つアイテムのオブジェクト                    | `minecraft:firework_charge`、個数 `1`                                                            | クラフトされた星                                                                                                                           |
| `powder`              | いいえ | アイテムのオブジェクト                                            | `minecraft:gunpowder`                                                                            | グリッド内にちょうど1つあると新しい星を作ります。ない場合、グリッドは結果のアイテムの星を1つフェードさせ、その染料がフェードの色になります |
| `shapes`              | いいえ | `ingredient` と `shape` を持つオブジェクトのリスト                | ファイアチャージは `large_ball`、金ナゲットは `star`、クリーパーの頭は `creeper`、羽根は `burst` | 形。指定した `shapes` はバニラのリストを置き換えます。グリッド内の形のアイテムは最大1つです                                                |
| `shapes[].ingredient` | はい   | アイテムのオブジェクト                                            | なし                                                                                             | 形を与えるアイテム                                                                                                                         |
| `shapes[].shape`      | はい   | `small_ball`、`large_ball`、`star`、`creeper`、`burst` のいずれか | なし                                                                                             | 与えるバニラの形                                                                                                                           |
| `flicker`             | いいえ | アイテムのオブジェクト                                            | `minecraft:glowstone_dust`                                                                       | バニラのフリッカーを追加します。グリッド内に最大1つ                                                                                        |
| `trail`               | いいえ | アイテムのオブジェクト                                            | `minecraft:diamond`                                                                              | バニラの軌跡を追加します。グリッド内に最大1つ                                                                                              |

グリッド内の染料がバニラと同じく色を決めます。パックの星のアイテムは、バニラの星と同じ色と形のツールチップを表示します。粉と星の両方に当てはまる材料（たとえば星でもある火薬）は、先にチェックされたキーに一致します。そのため、粉と星の材料が重なる場合はサポートされていません。

**きっかけは右クリックです。** 投げる、殴るはきっかけになりません。それらを表すアイテムキーがないためです。`cooldown` は通常のアイテムキーで、打ち上げのあとに適用されます。`explosions` があるロケットは、バニラのロケットとまったく同じように近くの生き物を傷つけ、空のリストならダメージを与えません。エリトラのブーストは対象外です。

### 派生アイテム

*アイテム*

`<namespace>/items/*.json`

派生アイテムは、ほかのアイテムの動作をもとに動く独立したアイテムです。エンティティのバリアントが `entity` で元を指定するのと同じように、`item` で元のアイテムを指定します。ファイルには元のアイテムのクラスとフィールドのコピーが入り、そのコピーは独自のレジストリ名で登録されます。元のアイテムは変更されません。そこから `set` でフィールドを変え、`returns` でメソッドが固定値を返すようにし、`addTo` でアイテムをModのコレクションに加えられます。元がブロックアイテムの場合はログに記録されて除外されます。その場合は、下の派生ブロックでそのブロックをコピーしてください。アイテムのモデルは、ほかのアイテムと同じく `assets/<ns>/models/item/<name>.json` から読み込まれます。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| キー          | 必須   | 値                                   | デフォルト | 動作                                                                                                                                |
| ------------- | ------ | ------------------------------------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | はい   | `<mod>:<item>`                       |            | コピー元のアイテムです。派生アイテムの読み込み時に登録されている必要があるため、そのアイテムを提供するModには `requires` を使います |
| `set`         | いいえ | フィールドパスと値のオブジェクト     | なし       | コピーのフィールドを書き換えます。下の `set` を参照してください                                                                     |
| `returns`     | いいえ | メソッド名と定数のオブジェクト       | なし       | コピーのメソッドが定数を返すようにします。下の `returns` を参照してください                                                         |
| `calls`       | いいえ | メソッド名とスクリプトのオブジェクト | なし       | メソッドが呼ばれたときにスクリプトを実行します。下の `calls` を参照してください                                                     |
| `addTo`       | いいえ | `<fully.qualified.Class>.<member>`   | なし       | 新しいアイテムを別のクラスの静的コレクションに加えます。下の `addTo` を参照してください                                             |
| `name`        | いいえ | テキスト                             | なし       | 表示名です。エンティティのバリアントと同じです。`returns` に `getItemStackDisplayName` があるとそちらが優先され、ログに警告が出ます |
| `creativeTab` | いいえ | タブ名                               | なし       | アイテムが表示されるタブです                                                                                                        |
| `requires`    | いいえ | Mod ID の配列                        | なし       | 列挙したModのどれかが読み込まれていない場合、アイテムを除外します                                                                   |
| `inherits`    | いいえ | 親のアイテムファイル                 | なし       | 親のキーを引き継ぎます。子の `set` は親の `set` を丸ごと置き換えるもので、マージはされません                                        |

派生アイテムでも、次のキーは通常どおりの意味を保ちます: `bauble`、`wornEffects`、`wornAttributes`、`attackReach`、`sweep`、`combo`、`fireSeconds`、`fireSkips`、`onHit`、`unbreakable`、`noBlockBreak`、`finisher`、`landingSlam`、`cooldown`、`firework`、`runs`、`script`、`scriptFile`、`needs`。`cooldown`、`firework`、`runs`、`script`、`scriptFile`、`needs` のいずれかを持つ派生アイテムは、右クリックで、空中でもブロックの上でも、基本アイテム自身の使用のあとにそれらを実行します。`"cancel"` を返すスクリプトは、クールダウンを飛ばします。

次のキーは派生アイテムでは何もしません。これらはRDPLのアイテムクラスに属しており、コピーはそのクラスを持たないためです。含まれているものは、それぞれ一度だけログに記録されて無視されます: `type`、`variants`、`rolls`、`rollStore`、`locates`、`sleepingBag`、`container`、`containerItem`、`upgrade`、`portway`、`eat`、`alwaysEdible`、`useDuration`、`material`、`toolClass`、`slot`、`crop`、`soil`、`potionTypes`、`attackSpeed`、`rocket`、`passesTurn`。効果がある場合、その効果はすでに元のアイテムにあるか、`set` と `returns` で書き加えます。

#### フィールドとメソッドの名前

フィールドとメソッドは、難読化された名前ではなく、読みやすいバニラの名前で書きます: `maxDamage`、`efficiency`、`getRarity`。名前はまず元のアイテムのクラスから探し、そのあと上位の各スーパークラスを順に探して、最初に見つかったものを使います。

引数の並びが違う複数のメソッドがある場合は、括弧の中に引数の型を書いて名前を指定します。クラス名は単純名を使い、空白は入れません: `getItemStackDisplayName(ItemStack)`、引数が2つなら `name(type,type)`。そのメソッドが1つしかない場合は、名前だけで足ります。名前があいまいな場合、ログに候補が並びます。どれにも一致しない名前はログに記録され、その項目は飛ばされます。

#### `set`

`set` は、ドットで区切ったフィールドパスと値のオブジェクトです。`"maxDamage": 2000` はコピーの `maxDamage` フィールドに書き込みます。`"toolMaterial.enchantability": 30` は `toolMaterial` が持つオブジェクトの中へ進み、そこに書き込みます。静的フィールドには書き込みません。すべてのアイテムが同じ値を共有してしまうためです。

| JSON の値            | フィールドの型                                     | 補足                                                                                   |
| -------------------- | -------------------------------------------------- | -------------------------------------------------------------------------------------- |
| 数値                 | `int`、`long`、`short`、`byte`、`float`、`double`  | 整数型では整数だけを書けます。値は型の範囲に収まる必要があります                       |
| `true`、`false`      | `boolean`                                          |                                                                                        |
| 文字列               | `String`、`char`                                   | `char` は1文字の文字列を取ります                                                       |
| 文字列               | 列挙型                                             | 定数名です。大文字でも小文字でも構いません                                             |
| 文字列               | `ResourceLocation`                                 | `mod:name`                                                                             |
| 文字列               | `ItemStack`                                        | パックファイルでほかの場所のスタックを書くときと同じ形式です。空になってはいけません   |
| 文字列               | `Item`、`Block`、`Potion` などのレジストリエントリ | レジストリ名です。登録されている必要があります                                         |
| 配列                 | 配列、または `List`、`Set`、`Collection`           | 各要素はこの表に従います。コレクションのフィールドは追加されず、丸ごと置き換えられます |
| オブジェクト         | そのほかのオブジェクト                             | ネストしたオブジェクトです。下を参照してください                                       |
| 文字列 `<ns>:<item>` | そのほかのオブジェクト                             | 同じ場所で別の派生アイテムが作ったオブジェクトを再利用します。下を参照してください     |

**ネストしたオブジェクト。** `set` の下にある JSON オブジェクトは、ファイル全体と同じ3つのキー、`set`、`returns`、`addTo` を持てます。フィールドが持つオブジェクトのコピーを変更するため、元のアイテムや同じオブジェクトを共有するほかのものは元のままです。これは書き込み時コピーで、書き込む経路上のオブジェクトだけがコピーされ、ほかのフィールドは元と同じオブジェクトを指し続けます。

ツールの素材や防具の素材は、修理アイテムを保ったまま新しい列挙定数としてコピーされます。ほかの列挙型をネストしたオブジェクトとして指定すると拒否され、`java.` パッケージのオブジェクトも同様です。配列やコレクションの中には入りません。経路がそれを通ることはできず、コレクションのフィールドは JSON 配列から丸ごと置き換えられます。

オブジェクトの代わりに文字列 `"<ns>:<item>"` を書くと、同じ場所にあるその派生アイテムのオブジェクトを再利用します。この方法で2つの派生アイテムが1つの素材を共有でき、名前を指定された側が先に作られます。

**コンストラクタがすでにコピーしているもの。** `ItemTool`、`ItemSword`、`ItemArmor` はコンストラクタで素材を一度だけ読み、数値を自分のフィールドに保持します。ネストした素材を変更しても、それらの値は変わりません。アイテム側で設定してください: `maxDamage`、`efficiency`、`attackDamage`、`damageReduceAmount`、`toughness`、そして `toolClasses` 内の採掘レベルです。ネストした素材は、後から読まれる部分だけを変えます。エンチャント可能値、修理アイテム、ツール素材の名前がそれにあたります。

#### `returns`

`returns` は、メソッド名と、そのメソッドが今後返す定数のオブジェクトです。コピーはメソッドを上書きして、その値を返します。数値、真偽値、文字列はそのまま書きます。列挙型は定数名を取り、アイテムスタックやレジストリエントリは名前を文字列で取ります。これらは全アイテムの登録後に探されるため、あとで読み込まれるアイテムの名前も指定できます。最後まで登録されていない名前はログに記録され、元の動作が残ります。

メソッドが静的、final、private、元のパッケージの外からのパッケージプライベート、または戻り値なしの場合は、拒否されてその項目は除外されます。型の違う定数も拒否されます。`returns` の下にあるネストしたオブジェクトは、引数のないメソッドにだけ使えます。メソッドが返すもののコピーで、ネストした `set` のオブジェクトと同じようにパッチされ、そのコピーをメソッドが返すようになります。

#### `calls`

`calls` は、定数を返す代わりに、ゲームがメソッドを呼んだときにスクリプトを実行します。キーは `returns` と同じようにメソッド名で、名前が多重定義されている場合は引数の型を付けます。各値は、ほかのRDPLスクリプトと同じように書くスクリプトです。インラインのコードには `script`、`scripts/` 以下のファイルには `scriptFile` を使います。

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| 名前   | スクリプトが受け取るもの                                                                                                                  |
| ------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | アイテム自身                                                                                                                              |
| `args` | メソッドの引数を順番に並べたJavaScriptの配列                                                                                              |
| `rdpl` | スクリプトAPI。そのワールドは、引数の中にワールドがあればそれで、なければオーバーワールドです。そのプレイヤーは、引数の中のプレイヤーです |

スクリプトの最後の式の値がメソッドの結果になり、戻り値の型に変換されます。数値型なら数値、真偽値なら `true` または `false`、正しいクラスのオブジェクト、アイテムスタック、列挙型、レジストリの項目なら文字列になります。これは `returns` が値を読むのと同じ形式です。スクリプトが値を返さない（`undefined`）、失敗する、または型の違う値を返した場合は、元のメソッドが実行されます。その場合、ログにはメソッドごとに1回だけ記録されます。戻り値のないメソッドもここでは指定できます。その場合はスクリプトがメソッドの代わりに実行され、元のメソッドは、スクリプトが失敗したときにだけ実行されます。

スクリプトはロジカルサーバーでだけ実行されます。クライアントでメソッドが呼ばれた場合は、元のメソッドが実行されます。メソッドが static、final、private、またはベースのパッケージの外にある package-private の場合は、そのメソッドは拒否され、項目から除外されます。1つのメソッドが `returns` と `calls` の両方で指定されている場合は、`calls` が優先され、ログにその旨が記録されます。

#### `addTo`

`addTo` は `<fully.qualified.Class>.<member>` の形で書きます。メンバーは静的な `Collection` フィールドか、`com.example.Registry.items()` のように空の括弧を付けた、引数のない静的ゲッターです。すべての登録が終わると、新しいアイテムがそのコレクションにまだ入っていなければ加えられます。ただし、コレクションの要素型がそのアイテムを受け入れる場合に限ります。独自のアイテム一覧を持つModに使い、コピーを元のアイテムと同じように扱わせます。

#### コピーが引き継がないもの

コピーは、元のフィールドをコピーした別のオブジェクトです。そのため、次のものは引き継がれません:

- `== ModItems.X` のような同一性チェックや、`getClass` の比較。元のアイテムを判定するコードは、コピーを認識しません。
- 元のアイテムをキーにした登録。そのモデル、カラーハンドラ、鉱石辞書の項目、JEIのサブタイプ、レシピです。コピーには独自のものを用意してください。
- コンストラクタの副作用。たとえば、元のコンストラクタが行った登録です。
- `set` で指定されていないフィールド。変更可能なものは元と共有されたままなので、一方のリストやマップは、もう一方と同じリストやマップになります。

サブタイプを持つ元のアイテムはそれを引き継ぎ、メタデータ0のモデルは1つになります。コピーが単一のアイテムである場合は、`set` に `"hasSubtypes": false` を書いてください。

#### 順序と requires

元が別の派生アイテムである、または別の派生アイテムのオブジェクトを再利用する派生アイテムは、その後に作られます。派生アイテム同士が循環して依存している場合は、そのすべてがログに記録され、除外されます。`requires` の条件を満たさない派生アイテムは飛ばされるため、別のModの元アイテムには同じ `requires` が必要です。すでに登録されているアイテム名は飛ばされます。

次の3つの場合は、アイテム全体が除外されます。元のアイテムがない、元がブロックアイテムである（その場合は派生ブロックを使います）、または元のクラスが final である場合です。RDPLから見えないクラスローダーで読み込まれたクラスも、同様に除外されます。

#### 例: 統計値をフィールドに持つModのアイテム

Modによっては、アイテムの数値を単純なフィールドに持たせたり、アイテムが持つ素材に持たせたりします。派生アイテムは、それらのフィールドを含めてアイテムをコピーするため、バリエーションを作るのにコードは要りません。アイテムをコピーし、変えたいフィールドを `set` で指定します。ここに挙げる名前は例です。`othermod`、`power_blade` とフィールド名は、実際のModの名前の代わりです。

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| 項目           | 変更内容                                                                   |
| -------------- | -------------------------------------------------------------------------- |
| `maxDamage`    | 整数のフィールド                                                           |
| `attackDamage` | 小数のフィールド                                                           |
| `toolMaterial` | ツールの素材を持つフィールド。列挙型なので、文字列は定数名にします         |
| `repairStack`  | `ItemStack` のフィールド。`mod:item` または `mod:item:meta` の形で書きます |

元のアイテムは元の数値を保持します。コピーのアイコンは `assets/mypack/textures/items/power_blade_plus.png`、モデルは `assets/mypack/models/item/power_blade_plus.json` に置きます。コピーには元のレシピや鉱石辞書の登録は引き継がれないため、独自に用意してください。

#### 派生ブロック

`<namespace>/blocks/*.json`

派生ブロックは、ほかのブロックの動作をもとに動く独立したブロックです。`item` の代わりに `block` を使う点を除けば、派生アイテムと同じように働きます。ファイルには元のブロックのクラスとフィールドのコピーが入り、そのコピーは独自のレジストリ名で登録されます。元のブロックは変更されません。`blocks/` にあるファイルで `block` キーがあれば、派生ブロックとして読まれます。派生ブロックは元のブロックのブロックステートとモデルで描画されます。派生ブロックのアイテムは、元のブロックアイテムのコピーで、同じレジストリ名を持ち、元のアイテムのモデルを表示します。元にアイテムがない場合、派生ブロックにもアイテムはありません。

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| キー          | 必須   | 値                                   | デフォルト | 内容                                                                                                                            |
| ------------- | ------ | ------------------------------------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | はい   | `<mod>:<block>`                      |            | コピーする元のブロックです。派生ブロックの読み込み時に登録されている必要があるため、それを提供するModには `requires` を使います |
| `set`         | いいえ | フィールドパスと値のオブジェクト     | なし       | コピーのフィールドを書き換えます。派生アイテムの `set` と同じように書きます                                                     |
| `returns`     | いいえ | メソッド名と定数のオブジェクト       | なし       | コピーのメソッドが定数を返すようにします。派生アイテムの `returns` と同じように書きます                                         |
| `calls`       | いいえ | メソッド名とスクリプトのオブジェクト | なし       | ゲームがコピーのメソッドを呼んだときにスクリプトを実行します。派生アイテムの `calls` と同じように書きます                       |
| `addTo`       | いいえ | `<fully.qualified.Class>.<member>`   | なし       | 新しいブロックを、ほかのクラスの静的なコレクションに加えます。派生アイテムの `addTo` と同じように書きます                       |
| `name`        | いいえ | テキスト                             | なし       | 表示名です。`getLocalizedName()` の `returns` の項目があれば、そちらが優先されます                                              |
| `creativeTab` | いいえ | タブ名                               | なし       | 表示されるタブです                                                                                                              |
| `requires`    | いいえ | ModのIDの配列                        | なし       | 挙げたModが読み込まれていない場合、ブロックを除外します                                                                         |
| `inherits`    | いいえ | 親のブロックのファイル               | なし       | 親のキーを引き継ぎます。子の `set` は親の `set` 全体を置き換えるもので、マージはされません                                      |

フィールド名、入れ子のオブジェクト、コピーが引き継がないものに関する規則は、上の派生アイテムと同じです。登録済みのブロック名はスキップされます。派生ブロックには独自のモデルファイルは要りません。また、元のブロックのレシピや鉱石辞書の項目はコピーされません。

パックの `container` ブロックや検出器ブロックのコピーは、ベースと同じように動作しますが、コンテナのリンクは引き継がれず、ベースに残ります。検出器のコピーはベースの検出器名を発火します。ログには両方について警告が出ます。

派生ブロックの `calls` は、ブロッククラスのメソッドを実行時の名前で指定します。名前が多重定義されている場合は引数の型を付けます。各値は、派生アイテムの `calls` とまったく同じように書くスクリプトです。下のブロックは、右クリックに応答し、スクリプトで自身の硬度を設定します。

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| 名前   | スクリプトが受け取るもの                                                                                                                                                               |
| ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | 派生ブロック自身                                                                                                                                                                       |
| `args` | メソッドの引数を順番に並べたJavaScriptの配列                                                                                                                                           |
| `rdpl` | スクリプトAPI。そのワールドは、引数の中のワールド（`World`、またはワールドであるIBlockAccess）があればそれで、なければオーバーワールドです。そのプレイヤーは、引数の中のプレイヤーです |

結果は、メソッドの戻り値の型に変換されます。派生アイテムと同じく、`undefined` を返す、失敗する、または型の違う値を返すスクリプトは、元のメソッドを実行させます。スクリプトはロジカルサーバーでだけ実行されます。クライアントでの呼び出しは、元のメソッドを実行します。

#### ログのメッセージ

`{}` は、ログが埋める名前または値を表します。派生ブロックの場合、`Derived item {}` と書かれた行は、代わりに `Derived block {}` と読みます。

| メッセージ                                                                                                                | 意味                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` がない、またはアイテム名ではない                                               |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` または `returns` がオブジェクトではない                                         |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 上のリストにあるキーが派生アイテムに含まれている                                      |
| `An item named {} is already registered, skipping the pack definition`                                                    | レジストリ名がすでに使われている                                                      |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 元のアイテムが存在しない。そのModの `requires` を追加する                             |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | 元がブロックアイテムである                                                            |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 元のクラスが final である                                                             |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | 元のクラスが、RDPLから届かないクラスローダーで読み込まれている                        |
| `Could not make a class for derived item {}`                                                                              | コピーのクラスの定義に失敗した。スタックトレースが続く                                |
| `Derived item {} could not be made, leaving it out`                                                                       | 別のエラーでアイテムが止まった。スタックトレースが続く                                |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 元や再利用オブジェクトをたどる循環。その中のすべてのアイテムが除外される              |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` と、`returns` の `getItemStackDisplayName` の両方が設定されている              |
| `{} has no field named {}`                                                                                                | `set` の経路が、どのフィールドにも一致しない                                          |
| `{} has no method named {}`                                                                                               | `returns` または `calls` の名前に一致するメソッドがない                               |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 多重定義されたメソッドには `name(type,type)` が必要                                   |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | `returns` の2つのキーが同じメソッドを指している                                       |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | メソッドが拒否された。静的、final、private、パッケージプライベート、または戻り値なし  |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 定数の型がメソッドに合わない                                                          |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns` のスタックかレジストリエントリが、登録されていないものを指している          |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 引数のあるメソッドにネストしたオブジェクトを指定した                                  |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | コピー元のオブジェクトがない                                                          |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | メソッドが拒否された。static、final、private、または package-private である           |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` の値が、`script` か `scriptFile` のどちらか1つを持つオブジェクトではない      |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 1つのメソッドが両方のキーで指定されており、スクリプトだけが実行される                 |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | 2つの `calls` のキーが同じメソッドを指している                                        |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | スクリプトがコンパイルできなかった、またはエラーを投げた。メソッドごとに1回記録される |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 値を、メソッドの戻り値の型に変換できない。メソッドごとに1回記録される                 |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 元のアイテムでメソッドが null を返した                                                |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 元のアイテムでメソッドの呼び出しに失敗した                                            |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | フィールドへの書き込みに失敗した。原因が続く                                          |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 経路が null のフィールドを通っている                                                  |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 経路が静的フィールドで終わっている                                                    |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | null のフィールドにネストしたオブジェクトを指定した                                   |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 値がフィールドの型に合わない。値の表を参照                                            |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 再利用するオブジェクトが、その場所に存在しない                                        |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 経路またはネストしたオブジェクトが、配列またはコレクションの中に入っている            |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 素材以外の列挙型、または `java.` のオブジェクトをネストしたオブジェクトとして指定した |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | ネストしたオブジェクトに `set`、`returns`、`addTo` 以外のキーがある                   |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | ネストした `set` または `returns` がオブジェクトではない                              |
| `Could not make a material named {} for derived item {}`                                                                  | ツールまたは防具の素材のコピーに失敗した                                              |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` にクラスとメンバーがない                                                      |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | メンバーが見つからない                                                                |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | メンバーがコレクションではない                                                        |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | コレクションの要素型がそのアイテムを受け入れない                                      |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` が失敗した。たとえばクラスが存在しない                                        |
| `Registered {} derived item(s) from packs`                                                                                | 作られたアイテムの数を含む、まとめの行                                                |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | 元のブロックが存在しない。`requires` をそのModに追加してください                      |
| `A block named {} is already registered, skipping the pack definition`                                                    | ブロックのレジストリ名がすでに使われている                                            |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | 派生ブロックのレジストリ名が、アイテムによってすでに使われている                      |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 元のブロックにアイテムがないため、派生ブロックもアイテムを持たない                    |
| `Registered {} derived block(s) from packs`                                                                               | 作られたブロックの数を含む、まとめの行                                                |

### アイテムバリアントのキー

*アイテム*

| キー         | 必須            | 値                                   | デフォルト | 説明                                                                                                                                                                                                                                                               |
| ------------ | --------------- | ------------------------------------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `meta`       | はい            | 0〜15                                |            | このバリアントが使うメタデータ値                                                                                                                                                                                                                                   |
| `maxSize`    | いいえ          | 1〜64                                | `64`       | スタックサイズ                                                                                                                                                                                                                                                     |
| `rarity`     | いいえ          | `common`、`uncommon`、`rare`、`epic` | `common`   | ツールチップでの名前の色                                                                                                                                                                                                                                           |
| `healAmount` | food用、drink用 | 整数（肉アイコンの半分単位）         | `0`        | 回復する空腹度                                                                                                                                                                                                                                                     |
| `saturation` | food用、drink用 | 小数                                 | `0.0`      | 回復する隠し満腹度                                                                                                                                                                                                                                                 |
| `oreDict`    | いいえ          | 鉱石辞書名のリスト                   | なし       | このバリアントを登録する鉱石辞書名                                                                                                                                                                                                                                 |
| `potion`     | food、drink用   | `potion,duration,amplifier`          | なし       | このバリアントを食べたり飲んだりしたときに適用される効果。4番目の要素に `true` を付けると、環境効果になります。有益な効果はツールチップに名前が表示されます                                                                                                        |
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
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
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

`fireSeconds` は、アイテムの命中するすべての攻撃で、標的をこの秒数の間燃やします。単位は整数の秒で、`0` 以上です。`fireSkips` は、燃やさないモブをIDまたは種類で並べます（例: `"fireSkips": ["#skeleton"]`、スケルトンに対するフィニッシャーとともに）。`finisher.targets` と同じ形で書きます。`fireSeconds` がない場合は何もせず、ログにその旨が出ます。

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

`finisher` は、ゲーム本来の攻撃が当たった後に、とどめの一撃を加えます。ゲームの攻撃はそのまま残ります。ノックバック、なぎ払い、耐久値の減少も起き、倒した扱いはプレイヤーに付くため、経験値やプレイヤーによるキルのドロップも通常どおり得られます。サーバーティックの終わりに、まだ生きている標的ごとにダメージ無敵時間が解除され、`health` と `damage` を受けて押し出されます。その時点で死亡、アンロード、または削除されていた標的は飛ばされます。

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| キー         | 必須   | 値                                       | デフォルト | 説明                                                                                                                                                  |
| ------------ | ------ | ---------------------------------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | はい   | エンティティ ID のリスト                 |            | とどめの一撃を受けるモブ。各スケルトンを ID で一つずつ挙げます。種類の `#monster`、`#creature`、`#ambient`、`#water_creature`、`#skeleton` も使えます |
| `health`     | いいえ | 0 より大きい小数                         | なし       | 最初に、標的の体力をこの値に設定します                                                                                                                |
| `damage`     | いいえ | 0 より大きい小数                         | なし       | 続いて、攻撃者なしでこの固定ダメージを与えます                                                                                                        |
| `damageType` | いいえ | ダメージ源の名前                         | `generic`  | そのダメージの発生源。`lava`、`in_fire`、`on_fire`、`drown`、`magic`、`wither`、`hot_floor`、`generic`、`fireworks`、またはその他の任意の名前         |
| `push`       | いいえ | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`、`0`   | 左右どちらかへ `horizontal` まで、上向きに `vertical` まで、ランダムな衝撃を与えます。どちらも 0 から 64 の範囲です                                   |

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

## 流体

*ブロックとアイテム*

`<namespace>/fluids/*.json`

ファイルのパスが流体のレジストリ名になりますが、`name` で上書きできます。

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| キー          | 必須   | 値                                    | デフォルト               | 説明                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | ------ | ------------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | いいえ | 文字列                                | ファイル名               | 流体のレジストリ名                                                                                                                                                                                                                                                                                                                                                   |
| `still`       | いいえ | テクスチャパス                        | バニラの水（静止）       | 静止した流体のテクスチャ                                                                                                                                                                                                                                                                                                                                             |
| `flow`        | いいえ | テクスチャパス                        | バニラの水（流れ）       | 流れる流体のテクスチャ                                                                                                                                                                                                                                                                                                                                               |
| `color`       | いいえ | 16進カラー                            | なし                     | それらのテクスチャに適用する色合い                                                                                                                                                                                                                                                                                                                                   |
| `bucket`      | いいえ | 真偽値                                | `true`                   | `true` のとき、この流体用のバケツを登録します。`false` のときは、バケツは登録されません                                                                                                                                                                                                                                                                              |
| `luminosity`  | いいえ | 0〜15                                 | `0`                      | 放つ光の強さ                                                                                                                                                                                                                                                                                                                                                         |
| `density`     | いいえ | 整数                                  | `1000`                   | 負の値だと、気体のように上に浮きます                                                                                                                                                                                                                                                                                                                                 |
| `temperature` | いいえ | 整数、ケルビン                        | `300`                    | 水は300、溶岩は1300                                                                                                                                                                                                                                                                                                                                                  |
| `viscosity`   | いいえ | 整数                                  | `1000`                   | 流れの遅さ。水は1000、溶岩は6000                                                                                                                                                                                                                                                                                                                                     |
| `gaseous`     | いいえ | 真偽値                                | `false`                  | `true` のとき、気体として扱います。`false` のときは扱いません                                                                                                                                                                                                                                                                                                        |
| `creativeTab` | いいえ | タブ名                                | なし                     | バケツが表示されるタブ。流体のブロックも同じタブに入ります。ここで指定されたタブで、どのファイルも定義していないものは作成されます                                                                                                                                                                                                                                   |
| `rarity`      | いいえ | `common`、`uncommon`、`rare`、`epic`  | `common`                 | 液体のレアリティです                                                                                                                                                                                                                                                                                                                                                 |
| `overlay`     | いいえ | テクスチャのパス                      | なし                     | ガラスなど、固体の面に接している液体の側面に描画されるテクスチャです                                                                                                                                                                                                                                                                                                 |
| `fillSound`   | いいえ | サウンド名                            | バケツで汲むときの音     | 液体をすくい上げるときに再生されます。存在しないサウンドはログに記録され、デフォルトが使われます                                                                                                                                                                                                                                                                     |
| `emptySound`  | いいえ | サウンド名                            | バケツを空にするときの音 | 液体を注ぎ出すときに再生されます。同じフォールバックがあります                                                                                                                                                                                                                                                                                                       |
| `isFinite`    | いいえ | 真偽値                                | `false`                  | `true`：ワールド内の液体は、ソースから流れ出るのではなく、一定量の液体が広がって薄くなります。`block` の設定のうち、`potions`、`quantaPerBlock`、流れの速さが適用されます。ただし [流れ](#流れ)、[生き物](#生き物)、[落ちているアイテム](#落ちているアイテム)、[反応](#反応) の下にあるほかのルールは届きません。`false`：通常の液体                                 |
| `block`       | いいえ | オブジェクトまたは `false`            |                          | `false`: 流体はワールドにブロックを持ちません。下を参照してください。オブジェクトの場合は流体のブロック。`material`（`water`）、`flammability`（`0`）、`fireSpread`（`0`）、`quantaPerBlock`（`0`）、`potions`（なし。中に立っているものに与える効果のリストで、それぞれ `potion,duration,amplifier` の形で書き、4番目の要素に `true` を付けると環境効果になります） |
| `requires`    | いいえ | Mod ID またはパックの名前空間のリスト | なし                     | すべてが揃っていない限り、このファイルは読み飛ばされます                                                                                                                                                                                                                                                                                                             |

`"block": false` の流体はワールドにブロックを持ちません。タンク、レシピ、バケツのためのもので、そのバケツは置けません。`block` を省くか、オブジェクトを書くのは、これまでどおり動作します。

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

### 流れ

流れのキーは `block` の中、`material` の隣に置きます。省略したキーは流体自身の値を保つため、どのキーもない流体は今と同じように流れます。

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| キー          | 必須   | 値           | デフォルト            | 説明                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ------ | ------------ | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | いいえ | 整数、1以上  | `viscosity` から      | 流れのステップの間隔（ティック数）です。流れに限り `viscosity` より優先されます                                                                                                                                                                                                                                                                   |
| `spread`      | いいえ | 整数、1〜15  | `quantaPerBlock` から | 源から横に広がるブロック数です。`quantaPerBlock` より優先されます。新しいバージョンでは7で止まり、警告をログに出します                                                                                                                                                                                                                            |
| `infinite`    | いいえ | 真偽値       | `false`               | `true` のとき、流れるブロックの両隣に源が2つあり、その先に固体または源があると、新しい源になります。`false` のときは、新しい源になることはありません                                                                                                                                                                                              |
| `byDimension` | いいえ | 行のリスト   | なし                  | `dimensions` が一致し、かつ `environments` を設定している場合はそれも一致する最初の行が優先されます。各行には `dimensions` が必要で、`environments`、`flowTicks`、`spread`、`infinite` を設定できます。省略したキーは流体の値に戻ります                                                                                                           |
| `rain`        | いいえ | オブジェクト | なし（オフ）          | 雨が降っているバイオームで、開けた空の下、雨が当たっているこの流体の流れるブロックをソースに変えます。流体ルールファイルの `rain` と同じメンバー（`biomes`、`dimensions`、`chance`、`maxLevel`、`minHeight`、`maxHeight`、`seaLevel`、`inClaims`）を持ち、`maxLevel` は15まで指定できます。`material` が `water` または `lava` の流体で動作します |
| `infiniteIn`  | いいえ | オブジェクト | なし                  | `biomes` や `dimensions` を指定します。流れるブロックの両隣にある2つの源が、`infinite` が `false` でも新しい源を作る場所です。`infinite` に加わるもので、取り除くことはありません                                                                                                                                                                 |

### 生き物

生き物のキーは `block.creatures` の中に置き、流体の中にいる生きたエンティティに適用されます。省略したキーは、流体の素材が今行っている動作を保ちます。

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| キー          | 必須   | 値                  | デフォルト                               | 説明                                                                                                                                                                                                                                                           |
| ------------- | ------ | ------------------- | ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | いいえ | 浮動小数点数        | なし、溶岩では4                          | `damageEvery` ごとのティックに与えるダメージです。溶岩の素材で `damage` か `fireSeconds` を設定すると、内蔵の溶岩の燃焼がオフになり、これらのキーだけで決まります                                                                                              |
| `damageEvery` | いいえ | 整数、1以上         | `20`                                     | ヒットの間隔（ティック数）です。エンティティ自身のティック数で数えます                                                                                                                                                                                         |
| `damageType`  | いいえ | 文字列              | `generic`                                | `lava`、`in_fire`、`on_fire`、`drown`、`magic`、`wither`、`hot_floor`、`generic` のいずれか。1.12.2ではほかの名前でも、その名前のダメージソースを作ります。新しいバージョンではダメージタイプIDを受け付け、未知のIDはエラーをログに出して `generic` を使います |
| `fireSeconds` | いいえ | 整数、0以上         | `0`、溶岩では15                          | エンティティをこの秒数だけ燃やします。耐火のエンティティは対象外です                                                                                                                                                                                           |
| `drown`       | いいえ | 真偽値              | 水では `true`、それ以外は `false`        | `true` のとき、頭が流体に入っていると空気が減り、空気のバーに表示されます。`false` のときは起きません                                                                                                                                                          |
| `swim`        | いいえ | 真偽値              | 水では `true`、それ以外は `false`        | `true` のとき、泳ぐ動きです。水と同じく、火を消して落下距離もリセットします。`false` のときは泳ぐ動きになりません                                                                                                                                              |
| `push`        | いいえ | 浮動小数点数、0以上 | 水では水の流れの押し出し、それ以外はオフ | この倍率で、エンティティを流れに沿って押します。`0` でオフです                                                                                                                                                                                                 |
| `drag`        | いいえ | 浮動小数点数、0〜1  | なし                                     | 毎ティック、エンティティの動きに掛けられます。`0.6` にすると、どの系統でも溶岩のような遅さになります                                                                                                                                                           |

### 落ちているアイテム

アイテムのキーは `block.items` の中に置き、流体の中に落ちているアイテムに適用されます。省略したキーは、流体の素材が今行っている動作を保ちます。

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| キー       | 必須   | 値                 | デフォルト                          | 説明                                                                                                    |
| ---------- | ------ | ------------------ | ----------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `burn`     | いいえ | 真偽値             | 溶岩では `true`、それ以外は `false` | `true` のとき、アイテムが破壊されるまで燃焼ダメージを与えます。`false` のときは燃焼ダメージを与えません |
| `dissolve` | いいえ | 浮動小数点数、0〜1 | `0`                                 | 確認ごとにアイテムが破壊される確率です。アイテムが動くたびに1ティックごとに確認します                   |
| `immune`   | いいえ | アイテムIDのリスト | なし                                | 燃焼と溶解の対象外にするアイテムです。漂流と浮力では今も動かされます                                    |
| `drift`    | いいえ | 浮動小数点数       | なし                                | 流れに沿って追加で押されます。止まった流体には流れがないので、そこでは効果がありません                  |
| `buoyancy` | いいえ | 浮動小数点数       | なし                                | 毎ティック、上向きの動きに加わります。`0.05` で重力に勝ちます                                           |

26.1.2では、キーが何も設定されていないと、落ちているアイテムは流体の中で沈みます。詳しくは「バージョンごとの注意」を参照してください。

### 反応

反応は `block.reactions` の中に、ルールのリストとして置きます。ルールは、流体に接しているブロックや流体を探し、見つかると何かを変えます。ルールはリストの順に試され、1回の確認で発火するルールは最大1つです。`chance` に外れたルールは、次のルールに試す機会を渡します。

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

この例のブロックIDは新しいバージョンの名前です。

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| キー             | 必須   | 値                                                      | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------- | ------ | ------------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | はい   | ブロックID、流体ID、`#タグ`、またはこれらのリスト       | なし       | 流体が探すブロックまたは流体です。流体IDは、その源と流れるブロックの両方に一致します。何も指さない項目はエラーを1回ログに出し、使える項目のないルールは捨てられます                                                                                                                                                                                                                            |
| `faces`          | いいえ | `down`、`up`、`north`、`south`、`west`、`east` のリスト | 6面すべて  | 流体のどの面を数えるかです。その順で最初に一致した面が使われます                                                                                                                                                                                                                                                                                                                               |
| `chance`         | いいえ | 浮動小数点数、0〜1                                      | `1`        | 確認のたびに振られます。外れると次のルールが試されます                                                                                                                                                                                                                                                                                                                                         |
| `interval`       | いいえ | 整数、20以上                                            | オフ       | 止まった接触を、この数のティックごとに再確認します。これがないと、止まったプールは反応しません。下の注記を参照してください                                                                                                                                                                                                                                                                     |
| `becomes`        | いいえ | ブロックステート                                        | なし       | 接触したブロックが変わる先です                                                                                                                                                                                                                                                                                                                                                                 |
| `drops`          | いいえ | 真偽値                                                  | `false`    | `true` のとき、`becomes` で置き換えられたら、接触したブロックがアイテムを落とします。`false` のときは落としません                                                                                                                                                                                                                                                                              |
| `source`         | いいえ | ブロックステート                                        | なし       | この場所が源のとき変わる先です。`minecraft:air` は流体を消します                                                                                                                                                                                                                                                                                                                               |
| `flowing`        | いいえ | ブロックステート                                        | なし       | この場所が流れているときに変わる先です                                                                                                                                                                                                                                                                                                                                                         |
| `explosion`      | いいえ | オブジェクト                                            | なし       | 爆発です。`power`（0より大きい浮動小数点数、必須）、`fire`（`false`）、`grief`（`true`）、`at`（`touching` か `self`、デフォルトは `touching`）。`grief` が `false` だとエンティティにはダメージを与えますが、ブロックは壊しません                                                                                                                                                             |
| `sound`          | いいえ | サウンドID                                              | なし       | その場所で再生されます                                                                                                                                                                                                                                                                                                                                                                         |
| `particles`      | いいえ | パーティクル名                                          | なし       | その場所で、サーバーから送られます                                                                                                                                                                                                                                                                                                                                                             |
| `function`       | いいえ | 関数IDまたはオブジェクト                                | なし       | その場所で、そのディメンションの権限レベル2により、出力なしで実行されます。オブジェクトの形では `runs`、`script` または `scriptFile`、`args`、`include` を取ります。いずれも省略可能です。関数が先に実行され、次にスクリプトが `pos` と `state` を渡されて実行されます（[定義内のスクリプト](09-control-1.md#定義内のスクリプト)を参照）。失敗したスクリプトはログに記録され、何も変更しません |
| `dimensions`     | いいえ | ディメンション名のリスト                                | 任意       | このルールは、これらのディメンションでのみ試されます。`byDimension` と同じ名前を使います                                                                                                                                                                                                                                                                                                       |
| `environments`   | いいえ | 環境名のリスト                                          | 任意       | このルールは、流体の位置でこれらの環境のいずれかが有効な場合にのみ試されます。`dimensions` も設定されている場合は、両方が一致する必要があります                                                                                                                                                                                                                                                |
| `respectsClaims` | いいえ | 真偽値                                                  | `false`    | `true`：反応は、クレームされたチャンク内に何も置きません                                                                                                                                                                                                                                                                                                                                       |

`becomes`、`source`、`flowing`、`explosion`、`sound`、`particles`、`function` のどれもないルールは、エラーとともに捨てられます。

止まったプールは、ルールが `interval` を設定しない限り反応しません。設定がなければ、流体が流れるとき、置かれるとき、隣が変わるときにルールが確認されます。これはプールに接して置かれたブロックには十分です。`interval` があると、サーバーはランダムティックで止まった接触を見つけて監視リストに入れ、接触がなくなるまで `interval` ティックごとに再確認します。ワールドの読み込み時にすでにある接触は、平均で約1365ティック（68秒）後に見つかります。ランダムティックにはプレイヤーが近くにいる必要があり、`randomTickSpeed` が0だと見つける処理が止まります。監視リストは保存されないので、再起動後にまた見つけ直します。

反応は、毎ティックリセットされる予算から消費されます。デフォルトではチャンクごとに16ポイント、ディメンションごとに256ポイントで、どちらも設定ファイルで決まります。ブロックの変更は1、関数は4、爆発は16を消費します。予算を超えた確認は、次のティックにもう一度試されます。予算全体より高いコストの反応は、まだ何も使っていないチャンクでひとりで実行されます。監視リストが満杯になると（デフォルトはディメンションごとに4096）、その確認は捨てられ、セッションごとに警告が1回ログに出ます。設定でこれらの上限を上げ下げできます。

`#` で始まる名前はタグです。新しいバージョンでは、`#minecraft:logs` のようなブロックタグに一致します。1.12.2にはブロックタグがないため、そこでは `#` の代わりに鉱石辞書の名前として読まれ、小さな表でバニラのタグのうち対応するものを変換します。たとえば `#minecraft:logs` は `logWood` になります。未知の `#` はエラーをログに出し、何にも一致しません。

### 水と溶岩のルール

`<namespace>/fluid_rules/*.json`

このファイルは、Mixin を使わずに、バニラの水または溶岩に反応を付けます。`fluid` キーで流体を指定し（`minecraft:water` か `minecraft:lava`）、`reactions` には上の反応の表と同じリストを書きます。バニラの流体に対するルールには `interval` がありません。RDPL にはそれらの流体で使えるタイマーがないためです。ルールは接触が生じたとき、または変わったときに発火します。バニラ自身の水と溶岩の混ざり方が先に実行され、パックではそれを止められません。

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

パックの流体は、自分との接触のためにこのファイルを必要としません。その流体自身の `reactions` が、接するバニラの流体をすでに指定しています。

`rain` を使うと、雨で浅い水が源に変わります。バニラが雪や大釜のために列を選ぶたびに、その列が近くのプレイヤーのロード済みチャンクにあり、そこで雨が降っていれば、その列の一番上の流れる水が、空の下にある限り源になることがあります。複数のファイルが `rain` を持つ場合は、列に最初に一致したファイルが決めます。

これらのルールは `vanillaClients` と一緒に動きます。サーバー側の状態だけなので、通常のクライアントはパックから何も必要としません。サーバーが登録していないブロックを指定したルールは、そのエラーとともに捨てられます。

| キー                  | 必須   | 値                | デフォルト           | 説明                                                                                                                                                                                                                                                       |
| --------------------- | ------ | ----------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | いいえ | オブジェクト      | なし（バニラ）       | `fluid` は `minecraft:water` である必要があります。流れるブロックの両隣に源が2つあると、指定した場所でのみ新しい源ができ、それ以外では決してできません。キーを省くとバニラのルールがどこでも適用されます。溶岩のファイルはエラーとともにこれを無視します。 |
| `infinite.biomes`     | いいえ | テキストのリスト  | 任意のバイオーム     | バイオームの ID、または `#` に続けて BiomeDictionary の種類（`#OCEAN` など）です。                                                                                                                                                                         |
| `infinite.dimensions` | いいえ | テキストのリスト  | 任意のディメンション | `byDimension` と同じ名前です。両方のリストを指定した場合、その場所は両方に合う必要があります。                                                                                                                                                             |
| `rain`                | いいえ | オブジェクト      | なし（オフ）         | `fluid` は `minecraft:water` である必要があります。上記のとおり、雨が当たっている間、流れる水を源に変えます。溶岩のファイルはエラーとともにこれを無視し、中にある不明なキーはエラーとともにその項目を捨てます。                                            |
| `rain.biomes`         | いいえ | テキストのリスト  | 任意のバイオーム     | `infinite.biomes` と同じです。                                                                                                                                                                                                                             |
| `rain.dimensions`     | いいえ | テキストのリスト  | 任意のディメンション | `infinite.dimensions` と同じです。                                                                                                                                                                                                                         |
| `rain.chance`         | いいえ | 1以上の整数       | 160                  | 選ばれた列のうち、この数に1つの割合で変換されます。小さいほど速くなります。1 なら選ばれた列すべてが変換されます。                                                                                                                                          |
| `rain.maxLevel`       | いいえ | 1から7までの整数  | 4                    | レベル1から、この値までの流れる水が変換されます。レベル1は源の隣にあり、7が最も薄い端です。落ちる水は決して変換されません。                                                                                                                                |
| `rain.minHeight`      | いいえ | 整数              | なし                 | 水のブロックが取りうる最も低い Y です。                                                                                                                                                                                                                    |
| `rain.maxHeight`      | いいえ | 整数              | なし                 | 水のブロックが取りうる最も高い Y です。                                                                                                                                                                                                                    |
| `rain.seaLevel`       | いいえ | true または false | `false`              | `true`: ワールドの海面以下にある水だけが変換されます。`false`: 高さに関係なく水が変換されます。                                                                                                                                                            |
| `rain.inClaims`       | いいえ | true または false | `true`               | `true`: クレイム内の水も、ほかの水と同じように変換されます。`false`: クレイム内の水は決して変換されません。                                                                                                                                                |

### バージョンごとの注意

- **到達距離。** 1.12.2 では `spread` を15まで指定できます。新しいバージョンは7で止まり、警告を1回ログに出します。流体の水位は8段階しか持たないためです。
- **溶岩の中のアイテム。** 1.12.2 では、溶岩の素材の流体に落ちたアイテムは燃えて跳ね、燃焼音を出します。新しいバージョンでは跳ねません。
- **沈むアイテム。** 1.12.2 と 26.1.2 では、キーが何も設定されていないと、落ちているアイテムは流体の中で沈みます。1.20.1、1.21.1、26.2 では、ゆっくり浮きます。`buoyancy` を設定すると、どの系統でも同じになります。
- **動きのキー。** `drag`、`drift`、`buoyancy` は、ゲーム自身の流体のコードではなく、MOD がどの系統でも適用します。`push` も 1.12.2 では MOD が適用し、新しいバージョンでは流体の流れを設定します。異なるパックを入れたクライアントは、ほかのコンテンツの不一致と同じく、位置が巻き戻る現象（ラバーバンド）を起こします。
- **溶岩の流体と動き。** 1.12.2 では、溶岩の流体は溶岩の物理法則で生き物を動かします。ただし、燃焼を置き換える生き物かアイテムのキーがあれば、陸上と同じように動きます。新しいバージョンでは、水以外のどの流体でも、生き物は水の物理法則で動きます。
- **流体の中の視界。** 頭が流体に入っていると、溶岩の素材では視界が約1ブロックまで霞み、ほかの素材では約20ブロックまで霞みます。`drown` が `true` のとき、または水の素材で `drown` を省略したときに、水中のオーバーレイが描かれます。

## マテリアル、タブ、サウンド、鉱石辞書

*ブロックとアイテム*

`<namespace>/materials/*.json`

ファイルのパスがマテリアルの名前になり、道具や防具のアイテムが `material` でそれを指定します。

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| キー             | 必須   | 値                            | デフォルト              | 説明                                                                                                                                                    |
| ---------------- | ------ | ----------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | いいえ | 整数、0以上                   | `1`                     | 道具のランク。0は木、1は石、2は鉄、3はダイヤモンドです。より高いランクでは、MODまたはパックのブロックのうち、より高いランクを要求するものを採掘できます |
| `durability`     | いいえ | 整数                          | `250`                   | 壊れるまでに使える回数                                                                                                                                  |
| `efficiency`     | いいえ | 小数                          | `6.0`                   | 採掘速度。ダイヤモンドは8                                                                                                                               |
| `damage`         | いいえ | 小数                          | `2.0`                   | 攻撃ダメージのボーナス                                                                                                                                  |
| `enchantability` | いいえ | 整数                          | `14`                    | エンチャントの付きやすさ。金は22                                                                                                                        |
| `repairItem`     | いいえ | アイテム名、または `#oreName` | なし                    | 金床で修理に使うもの。`#` で始まる値は鉱石辞書の名前で、その名前で登録されたアイテムなら何でも修理に使えます（`#netherStar`）                           |
| `reduction`      | いいえ | 整数4つのリスト               |                         | 防具ポイント。ブーツ、レギンス、チェストプレート、ヘルメットの順                                                                                        |
| `toughness`      | いいえ | 小数                          | `0.0`                   | ダイヤモンドと同じ防具強度                                                                                                                              |
| `equipSound`     | いいえ | サウンド名                    | `item.armor.equip_iron` | 防具を装備したときのサウンド                                                                                                                            |
| `armorTexture`   | いいえ | テクスチャの接頭辞            | ファイル名              | 装備したときの防具のテクスチャ                                                                                                                          |
| `requires`       | いいえ | 文字列のリスト                | なし                    | 必要なすべてのMod ID、パックの名前空間、または `config:` オプション。ひとつでも欠けるとファイルはスキップされます                                       |

### クリエイティブタブ

*マテリアル、タブ、サウンド、鉱石辞書*

`<namespace>/tabs/*.json`

ファイルのパスがタブの名前になりますが、`label` で上書きできます。ブロック、アイテム、流体は `creativeTab` でそれを指定します。

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| キー       | 必須   | 値             | デフォルト | 説明                                                                                                                              |
| ---------- | ------ | -------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | いいえ | 文字列         | ファイル名 | タブの ID。ブロックとアイテムは `creativeTab` でこれを指定し、表示される名前は言語ファイルの `itemGroup.<label>` から取得されます |
| `icon`     | いいえ | アイテム名     | なし       | タブに表示されるアイテム                                                                                                          |
| `requires` | いいえ | 文字列のリスト | なし       | 必要なすべてのMod ID、パックの名前空間、または `config:` オプション。ひとつでも欠けるとファイルはスキップされます                 |

タブはサーバーの起動時に一度だけ読み込まれるため、変更にはサーバーの再起動が必要です。`/rdpl reload` も `/rdplserver reload` も、これらを読み直しません。

### サウンド

*マテリアル、タブ、サウンド、鉱石辞書*

`<namespace>/sounds/*.json`

ファイル名は自由に決められ、読み込まれるのはフォルダーだけで、複数のファイルが重ね合わされます。

ここにあるファイルは、そのファイル名のサウンドイベントを登録し、中身は読み込まれません。音声はパック自身のバニラ形式の `assets/<namespace>/sounds.json` から読み込まれるので、両方を同梱してください。

サウンドはサーバーの起動時に一度だけ読み込まれるため、変更にはサーバーの再起動が必要です。`/rdpl reload` も `/rdplserver reload` も、これらを読み直しません。

### 鉱石辞書

*マテリアル、タブ、サウンド、鉱石辞書*

`<namespace>/oredict/*.json`

ファイル名は自由に決められ、読み込まれるのはフォルダーだけで、複数のファイルが重ね合わされます。

すでに存在するアイテムに、鉱石辞書名を追加します。キーはすべて鉱石辞書名で、値はその名前で登録するアイテムなので、ファイル自体に固定のキーはありません。パック自身のブロックとアイテムは、代わりにバリアントの `oreDict` で名前を指定します。

`-` で始まるキーは、追加ではなく削除を行います。`"-ingotCopper": ["thermalfoundation:material:128"]` はそのアイテムをその名前から外し、`["*"]` はその名前を空にします。その名前を使っていたレシピは、ただちにそのアイテムに一致しなくなります。これが目的です。何も登録していない名前はエラーで拒否され、その名前に含まれていないアイテムも同様です。`plankWood` のようにバニラがすべてのメタデータに対して登録しているエントリは、どのメタデータを指定しても丸ごと削除され、ログにその旨が記録されます。同じことをはっきり示したい場合は `:*` を付けて指定します。

**パターンでコピーする。** `tag` キーを持つファイルは名前を列挙しません。レジストリ名がパターンに一致するアイテムをすべて1つの鉱石辞書名に追加するので、すべてのメンバーを書かずに名前を埋められます。そのファイルのほかのキーは、鉱石辞書名としては読まれません。

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| キー       | 必須   | 値             | デフォルト | 説明                                                                                                                                                                                                                                                        |
| ---------- | ------ | -------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | はい   | 鉱石辞書名     |            | 項目を受け取る名前です。`forge:ingots/copper` のようにコロンを含む名前は、そのバージョンに鉱石辞書名があればそれに変換されます。ない場合はそのバージョンに鉱石辞書名がないことがログに出て、ファイルは無視されます                                          |
| `matches`  | はい   | 正規表現       |            | Javaのパターンで、各アイテムのレジストリ名 `namespace:path` に対して検索として照合されます。そのため、`^` で始まるか `$` で終わらない限り、名前のどこにでも一致します。パターンがないファイル、または正しくない式のファイルは無視され、ログにその旨が出ます |
| `from`     | いいえ | 鉱石辞書名     | なし       | すでにこの名前に登録されているアイテムだけからコピーし、そのメタデータも引き継ぎます。省くとゲーム内のすべてのアイテムを調べ、一致するものが各メタデータごとに `tag` に加わります。メンバーのない `from` 名はエラーをログに記録し、何もコピーしません       |
| `requires` | いいえ | 文字列のリスト | なし       | 必要なすべてのMod ID、パックの名前空間、または `config:` オプション。ひとつでも欠けるとファイルはスキップされます                                                                                                                                           |

すべてのModがアイテムを登録した後、上の通常のファイルを適用した後に、コピーは1回だけ実行されます。どのアイテムにも一致しないパターンはログに警告として出て、そのファイルは何もしません。設定の `content.oreDictionary` を使うと、フォルダー全体をオフにできます。

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| キー             | 必須   | 値                 | デフォルト | 説明                                                                                        |
| ---------------- | ------ | ------------------ | ---------- | ------------------------------------------------------------------------------------------- |
| 鉱石辞書名       | はい   | アイテム名のリスト |            | その名前で登録するアイテム。メタデータは3番目の要素で、`"mypack:ruby:1"` のように指定します |
| `_` で始まる名前 | いいえ | どれでも           |            | 読み飛ばされるため、ファイルに自分用のメモを書けます                                        |

鉱石辞書はサーバーの起動時に一度だけ読み込まれるため、変更にはサーバーの再起動が必要です。`/rdpl reload` も `/rdplserver reload` も、これを読み直しません。

## プロパティのオーバーライド

*ブロックとアイテム*

`<namespace>/overrides/<target>/<name>.json`

パスが対象を指定します。`overrides/` のあとのすべてが、変更するブロック、アイテム、ポーションの種類の名前空間と名前です。

ほかのすべての場所では、パックはファイルを置き換えるか、追加します。オーバーライドはどちらもしません。すでに存在するバニラまたはModのブロック、アイテム、ポーションの種類のプロパティを、そのファイルには一切触れずに変更します。パスが対象を指定するので、`overrides/minecraft/stone.json` は `minecraft:stone` を変更し、`overrides/tconstruct/<name>.json` はそのModのブロックを同じ方法で変更します。

オーバーライドファイルは、パスの代わりに `"items": [...]`、`"blocks": [...]`、`"fluids": [...]` のセレクターを書けます。セレクターがあるとパスは対象を指さず、ファイル名を表すだけになります。アイテムのキーは選ばれたすべてのアイテムに、ブロックのキーは選ばれたすべてのブロックに、[液体のキー](#液体の特性)は選ばれたすべての液体に適用されます。アイテムとブロックの項目はアイテムセレクターと同じ形（ID、`ns:*`、`ns:id:meta`、`#ore`、`@tab:<名前>`）を使います。`effects` はパスでのみ使え、セレクターのファイルではエラーとともに無視されます。`weight` は各アイテム自身のIDで判定するため、セレクターでも動作します。

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

すべてのキーを一度に示しています。実際のファイルには必要なものだけを書きます。

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### ブロックのプロパティ

*プロパティのオーバーライド*

キーはすべて省略可能で、ファイルは名前を書いたものだけを変更します。たとえば `overrides/minecraft/stone.json` に `hardness`、`light`、`soundType` だけを書けば、石はほぼ一瞬で掘れ、光を放ち、ガラスのような音を立てるようになります。1つのファイルに、ブロック、アイテム、ポーションのキーをまとめて書けます。対象がブロックの場合は、次のキーが適用されます。

| キー            | 値                             | 説明                                                                                                                                                                                                                                       |
| --------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | 小数                           | 採掘時間。ブロック定義が取るのと同じ値                                                                                                                                                                                                     |
| `resistance`    | 小数                           | 爆発耐性                                                                                                                                                                                                                                   |
| `slipperiness`  | 小数                           | `0.6` が通常の地面、`0.98` が氷                                                                                                                                                                                                            |
| `light`         | `0`〜`15`                      | 放つ光の強さ                                                                                                                                                                                                                               |
| `lightOpacity`  | `0`〜`255`                     | ブロックが遮る光の量                                                                                                                                                                                                                       |
| `soundType`     | サウンドの種類のいずれか       | 足音、設置音、破壊音                                                                                                                                                                                                                       |
| `harvestTool`   | 道具の種類                     | 何で掘れるか。`harvestToolLevel`（デフォルトは `0`）がランクを決めます                                                                                                                                                                     |
| `flammability`  | 整数                           | どれだけ燃え尽きやすいか。`fireSpread`（デフォルトは `5`）は、火がどれだけ燃え移りやすいか                                                                                                                                                 |
| `blocksSpawns`  | オブジェクト                   | ブロックの周囲の自然発生を止めます。`radius`、`mobs`、`entities` はブロック定義の[スポーンと天候の防護](03-blocks-and-items-1.md#スポーンと天候の防護)と同じです。ブロック自身の定義が防護を設定している場合、この設定がそれを置き換えます |
| `blocksWeather` | オブジェクト                   | ブロックの周囲で雨と雪を防ぎます。`radius` はブロック定義の[スポーンと天候の防護](03-blocks-and-items-1.md#スポーンと天候の防護)と同じです。ブロック自身の定義が防護を設定している場合、この設定がそれを置き換えます                       |
| `randomTick`    | オブジェクト                   | ブロックがランダムティックで別のブロックに変わります。`becomes`、`chance`、`sound` はブロック定義の[`randomTick`](03-blocks-and-items-1.md#ファイルのキー)と同じです。ブロック自身のランダムティックがあれば、それが先に動きます           |
| `collision`     | `false`、または0〜1の6つの数値 | エンティティがぶつかる範囲を置き換えます。書き方はブロック定義の[`collision`](03-blocks-and-items-1.md#ファイルのキー)と同じです。`false` のときはすり抜けます。フェンス、階段、ガラス板のように自前の箱を作るブロックでも動きます         |
| `speedFactor`   | 0以上の数値                    | エンティティがブロック上にいる間の速度に掛ける値。ブロック定義の[`speedFactor`](03-blocks-and-items-1.md#ファイルのキー)と同じです                                                                                                         |
| `jumpFactor`    | 0以上の数値                    | このブロックから跳ぶモブやプレイヤーのジャンプ力に掛ける値。ブロック定義の[`jumpFactor`](03-blocks-and-items-1.md#ファイルのキー)と同じです                                                                                                |
| `creativeTab`   | タブ名                         | ブロックをそのタブに移動します                                                                                                                                                                                                             |

### アイテムのプロパティ

*プロパティのオーバーライド*

対象がアイテムの場合は、次のキーが適用されます。

| キー             | 値                                                       | 説明                                                                                                                                                                                                                                                                                                                |
| ---------------- | -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1`〜`64`                                                | スタックサイズ                                                                                                                                                                                                                                                                                                      |
| `maxDamage`      | 整数                                                     | 耐久値                                                                                                                                                                                                                                                                                                              |
| `containerItem`  | アイテム名                                               | バケツのように、クラフトグリッドにあとに残るもの                                                                                                                                                                                                                                                                    |
| `food`           | オブジェクト                                             | アイテムを食べられるようにします。下記を参照してください                                                                                                                                                                                                                                                            |
| `weight`         | 0以上の数値                                              | このアイテム（ブロックの場合はそのアイテム）の持ち運びの重さ。単位は重さのファイルのものです。すべての重さのファイルのエントリより優先されます。[アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)を参照                                                                                                |
| `fireResistant`  | `true` または `false`                                    | ドロップしたアイテムは火や溶岩で燃えません。パックのアイテムの値を、このキーだけ置き換えます                                                                                                                                                                                                                        |
| `rarity`         | `common`、`uncommon`、`rare`、`epic`、またはチャットの色 | パックのアイテムの `rarity` を、このキーだけ置き換えます。どのバリアントの `rarity` よりも優先されます。不明な名前はエラーをログに出し、アイテムは `common` になります                                                                                                                                              |
| `rarityWhen`     | オブジェクトのリスト                                     | スタックのデータやメタデータによるレアリティで、[アイテムファイル](#アイテムファイルのキー)と同じ形で書きます。これらの項目は、パックのアイテム自身のものより先に試されます                                                                                                                                         |
| `glint`          | `true` または `false`                                    | エンチャントの輝きを強制的にオンまたはオフにします                                                                                                                                                                                                                                                                  |
| `full3d`         | `true` または `false`                                    | ツール（`true`）または普通のアイテム（`false`）のように持ちます                                                                                                                                                                                                                                                     |
| `enchantability` | 0以上の整数                                              | テーブルがそれに与えるエンチャントの良さです。どのアイテムにも使えます。金は22です                                                                                                                                                                                                                                  |
| `creativeTab`    | タブ名                                                   | アイテムをそのタブに移動します                                                                                                                                                                                                                                                                                      |
| `harvestLevels`  | ツールのクラスからレベルへのオブジェクト                 | アイテムの採掘レベルを、指定したツールのクラスごとに設定します。例: `pickaxe` など                                                                                                                                                                                                                                  |
| `attributes`     | オブジェクト                                             | パックのアイテムの `attributes` を、このキーだけ置き換えます。アイテムファイルと同じ形を取ります。`{"generic.attackDamage": 4}`、または `amount`、`operation`（`0`〜`2`）、`slot`（`mainhand`、`offhand`、`feet`、`legs`、`chest`、`head`）を持つ詳細形です。スロットを省略すると、アイテム本来のスロットを使います |
| `repair`         | `false`、またはアイテムID、`ns:id:meta`、`#ore`、`*`     | パックのアイテムの `repair` を、このキーだけ置き換えます。`false` で金床での修理を拒否します。`true` や空文字列はエラーをログに出し、修理の動作は変えません                                                                                                                                                         |

ブロックでもありアイテムでもある名前（設置できるブロックのアイテムはすべてそうです）は、1つのファイルから両方のグループを取ります。

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

`overrides/minecraft/planks.json` に置くと、板材が土と同じくらいの速さで壊れるようになり、食べられるようにもなります。`food` は `heal`（`1`）、`saturation`（`0.6`）、`alwaysEdible`（`false`。`true` で、空腹度が満タンでも食べられる）、`effects` を取り、`effects` の各エントリはポーションの種類と同じ書き方です。すでに食べ物であるアイテムは、新しい `heal`、`saturation`、`alwaysEdible` を取ります。その場合の `effects` は非対応で、ログにその旨が記録されます。食べられるようにしたアイテムがブロックを設置する場合は、空に向けて食べてください。ブロックに向けると設置されてしまいます。これはバニラの使用の優先順で、不具合ではありません。

### 液体の特性

*プロパティのオーバーライド*

`fluids` のリストを持つファイルは、既に存在する液体を変更します。リストには液体の名前を書くか、すべての液体を表す `*` を書きます。これらのキーは、そのようなファイルでのみ適用されます：

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| キー              | 値                                   | 働き                                                         |
| ----------------- | ------------------------------------ | ------------------------------------------------------------ |
| `temperature`     | 整数、ケルビン                       | 液体の温度です                                               |
| `density`         | 整数                                 | 負の値は上に浮きます                                         |
| `viscosity`       | 整数                                 | 流れの遅さです                                               |
| `luminosity`      | `0` から `15`                        | 発する光です                                                 |
| `gaseous`         | `true` または `false`                | 気体として扱うかどうかです                                   |
| `color`           | 16進数の色                           | 液体の色合いです                                             |
| `rarity`          | `common`、`uncommon`、`rare`、`epic` | 液体のレアリティです                                         |
| `unlocalizedName` | テキスト                             | 液体の表示名です。言語キー `fluid.<text>` から読み込まれます |

### ポーションの種類ごとの効果

*プロパティのオーバーライド*

ファイルの最上位にある `effects` は、ポーションの種類の効果リストを丸ごと書き換えます。

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

`overrides/minecraft/swiftness.json` に置くと、俊敏のポーションが浮遊を付与するようになります。各エントリは `potion`（必須）、`duration`（`3600`）、`amplifier`（`0`）、`ambient`（`false`）、`showParticles`（`true`）を取ります。`potion_types/` と同じで、リストを空にすることはできません。

### ほかのMod、リロード、制限

*プロパティのオーバーライド*

ほかのModが所有する対象を指す場合は、`requires` にそのModを指定してください。そうすれば、そのModが導入されていないときに、対象が見つからないという報告ではなく、ファイルが静かに読み飛ばされます。

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

オーバーライドは即時に反映されます。元の値は最初の変更の前に記憶されるため、パックを無効にして `/rdpl reload` を実行すれば、すべてが元の状態に戻り、再起動は不要です。ワールドに入るたびにも同じことが行われます。対象ごとにファイルは1つです。2つのパックが同じものをオーバーライドした場合は、あとのパックのファイルが先のものを丸ごと置き換え、ログにその旨が記録されます。

`randomTick` を含め、リロードで追加または削除されたルールは、すぐに反映されます。読み込み済みのチャンクでも、新しく読み込まれるチャンクでも同じです。

知っておくべき制限が2つあります。プロパティを自身のコードで計算するブロックやアイテムは、その背後のフィールドを無視するため、オーバーライドは適用されても何も変わりません。バニラでこうなるのは階段の爆発耐性だけですが、Modはどこでも自由にそうできます。もう1つは、食べられるようにしたアイテムは、右クリックの動作を持たないアイテムでしか機能しないことです。使ったときにすでに何かが起こるアイテムは、そのまま同じ動作を続けます。

オーバーライドは、採掘速度、光、食べる動作がすべてプレイヤーの画面で起こるため、サーバーだけでなくクライアントにもパックが必要です。そのため、サーバー側パックには向きません。`content` コンフィグカテゴリの `overrides` で、このフォルダーを完全に無効にできます。

**`/rdplserver reload` で再読み込みされるもの。** 実行中のワールドで、次のフォルダが再び読み込まれます: `anvils`、`affixes`、`enchanting`、`sleeping`、`hardness`（グループのみ。ブロックを置き換えるワールド生成の段階は除く）、`raids`、`ranks`、`fluids`（バニラの流体ルール）、`orders`、`disabled`（非表示や禁止にされるアイテムとブロック。すでに削除されたレシピは除く）、`dungeons`、`dungeonthemes`、`structuremaps`、`exposures`、`gates`、`intro`、`weights`、およびモブのドロップ。条件がパックの変更によってのみ真になるハンドラーは、再読み込みの最後に登録されます。`weights` を空にすると、すべてのクライアントの重み表示が一度に消えます。

**再起動が必要なもの。** `materials`、`tabs`、`sounds`、`oredict`、コンテナ、ポートウェイ、アップグレードのブロックとアイテムのファイル、`entities`（エンティティのバリアント）、交易ゲートのデータ、ワールド生成での硬度ブロックの置き換え、無効化されたファイルがすでに取り除いたレシピと生成済みのジェネレーター、`worldgen` の下にあるすべて、そして `celestial`、`dimensions`、ステーションのファイル。これらのどれかを変更して再読み込みしても、サーバーを再び起動するまで何も起こりません。

## 硬度グループ

*ブロックとアイテム*

`<namespace>/hardness/*.json`

ファイルのパスはログでグループを指す名前になるだけでほかには読まれないため、複数のファイルを重ねられます。

ブロックのグループに、ブロックの位置ごとに抽選される採掘時間の倍率を与えます。ブロック自体は変更されません。何も登録されず、ワールドには何も書き込まれないので、パックなしで開いたワールドは普通のバニラです。

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### 採掘と爆破

*硬度グループ*

| キー              | 必須   | 値                                             | デフォルト | 説明                                                                                                                                                                                                                                                            |
| ----------------- | ------ | ---------------------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | はい   | ブロック名またはオブジェクトのリスト           |            | グループ。ワールド生成の `replace` と同じ3つの形式                                                                                                                                                                                                              |
| `except`          | いいえ | ブロック名またはオブジェクトのリスト           | なし       | `blocks` の内容にかかわらず、グループから外すもの                                                                                                                                                                                                               |
| `miningTime`      | いいえ | 数値、または `min` と `max` を持つオブジェクト | `1.0`      | ブロックを壊すのに何倍の時間がかかるか。プレイヤーにも、`digs` のモブにも同様に適用されます                                                                                                                                                                     |
| `blastResistance` | いいえ | 数値、または `min` と `max` を持つオブジェクト | `1.0`      | ブロックの爆発耐性にかける倍率                                                                                                                                                                                                                                  |
| `buckets`         | いいえ | 1〜256                                         | `10`       | 範囲を何段階に分けるか                                                                                                                                                                                                                                          |
| `minHeight`       | いいえ | 整数                                           | `0`        | これより下では、抽選結果が最も硬い段階になります                                                                                                                                                                                                                |
| `maxHeight`       | いいえ | 整数                                           | `255`      | これより上では、抽選結果が最も硬い段階になります                                                                                                                                                                                                                |
| `unbreakable`     | いいえ | 真偽値                                         | `false`    | `true`: `miningTime` の値にかかわらず、サバイバーまたはアドベンチャーのプレイヤーも、`digs` を持つモブも、グループのブロックを壊せません。クリエイティブでは引き続き壊せ、爆破は `blastResistance` に従います。`false`: `miningTime` が設定するペースで壊れます |
| `field`           | いいえ | オブジェクト                                   | 下記を参照 | 抽選結果がまとまる形                                                                                                                                                                                                                                            |
| `requires`        | いいえ | Mod ID またはパックの名前空間のリスト          | なし       | すべてが揃っていない限り、このファイルは読み飛ばされます                                                                                                                                                                                                        |

数値を1つ指定すると、グループ内のすべてのブロックに同じ倍率が与えられ、抽選は行われません。`min` と `max` を指定すると位置ごとに抽選されます。フィールドが空の場所では `max`、塊の中心では `min` になり、その間の段階は `buckets` で決まります。

### アドベンチャーモードの採掘とアンロック

*硬度グループ*

| キー          | 必須   | 値               | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------ | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | いいえ | 真偽値           | `false`    | `true` のとき、採掘されたブロックはその場に残ります。ドロップ、経験値、道具の消耗、破壊音はすべて発生し、ブロックは再び採掘できる状態のまま残るため、このグループは `miningTime` が決めるペースで尽きない鉱脈になります。`block_break` スクリプトイベントは、どのドロップよりも先に発生し、それをキャンセルするスクリプトは何もドロップさせずに採掘を止めます。クリエイティブでは、これまでどおり取り除かれます。`false` のときは、採掘されたブロックは通常どおり取り除かれます |
| `adventure`   | いいえ | オブジェクト     | なし       | アドベンチャーモードで、このグループを誰が壊せるか。本来そのモードでは何も壊れません。`tools` は、手に持っていなければならないアイテムのうち1つを列挙し、空ならどのアイテムでもかまいません。`teams`、`players`、`entities` は誰が壊せるかを指定します。チームは名前、プレイヤーは名前、モブは `digs` タスク用のエンティティ ID で指定し、3つとも空なら、道具を持っていれば誰でも壊せます。サバイバルとクリエイティブには影響しません                                           |
| `advancement` | いいえ | `namespace:path` | なし       | プレイヤーがその進捗を得て初めて、そのグループが適用されます。2つのグループが同じブロックを指定でき、一方は進捗あり、もう一方はなしの場合、アンロック済みのほうが優先されます。持っていないプレイヤーには通常のグループが適用され、通常のグループがなければバニラになります。モブは進捗を持たないため、進捗付きのグループは `digs` タスクには届きません。また、どのプレイヤーにも属さない爆発耐性とテクスチャの抽選は、通常のグループから決まります                             |
| `becomes`     | いいえ | オブジェクト     | なし       | どのプレイヤーかが `advancement` を達成した瞬間に、グループのブロックがワールド全体で別のブロックに変わります。`{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }` の形で指定します。読み込み済みのすべてのチャンクが一斉に処理され、あとから読み込まれたチャンクは読み込まれる時点で、あとから作られたチャンクは鉱石が配置された直後に処理されるので、古いブロックは完全になくなります。新しいブロックに専用のグループを与えれば、採掘のしかたを変えられます  |

### 対象と場所

*硬度グループ*

| キー                                                                                                    | 必須   | 値                                 | デフォルト | 内容                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------- | ------ | ---------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`、`notTeam`、`anyTeam`、`tag`、`objective`、`scoreAtLeast`、`scoreOf`、`dietAtLeast`、`dietCount` | いいえ | レシピのロックと同じ               | なし       | グループがプレイヤーにとって数えられるために必要な立場。レシピのロックと同様に確認され、両方が設定されている場合は `advancement` と一緒に確認されます。モブには立場がないため、そのようなグループが `digs` のタスクに届くことはありません                                                                       |
| `dimensions`                                                                                            | いいえ | ディメンションIDまたは名前のリスト | 任意       | グループはこれらのディメンションでのみ数えられます。`dimensionsAreBlacklist` が `true` のときは、これら以外のディメンションでのみ数えられます。流体の `byDimension` と同じ名前を使い、数値のIDも使えます。採掘速度、爆破耐性、テクスチャの抽選はすべてこれに従い、それ以外では `becomes` はブロックに触れません |
| `dimensionsAreBlacklist`                                                                                | いいえ | 真偽値                             | `false`    | `true`：`dimensions` は避けるディメンションを指定します。`false`：`dimensions` は使ってよい唯一のディメンションを指定します                                                                                                                                                                                     |
| `environments`                                                                                          | いいえ | 環境名のリスト                     | 任意       | このグループは、そのブロックでこれらの環境のいずれかが有効な場合にのみ数えられます。`dimensions` も設定されている場合は、両方が一致しなければなりません。採掘速度、爆破耐性、テクスチャの抽選もすべてこれに従います                                                                                             |

爆破耐性とテクスチャの抽選はどのプレイヤーにも属さないため、立場を持つグループがそれらを与えることはありません。

### このフィールド

*硬度グループ*

抽選は、各ブロックについてまったく単独で行われるわけではありません。それでは硬いものと柔らかいものが純粋なノイズになり、形がなくなってしまうからです。`field` がどんな形になるかを決め、`type` が2つの方法のどちらを使うかを選びます。

```json
{
  "field": { "type": "speckle" }
}
```

| キー   | 必須   | 値                        | デフォルト | 説明                        |
| ------ | ------ | ------------------------- | ---------- | --------------------------- |
| `type` | いいえ | `speckle` または `seeded` | `speckle`  | 下の2つのうちどちらを使うか |

#### speckle

*このフィールド*

各ブロックが自分の段階を引き、1面隣のブロックは、より弱い段階をそこに引き継ぐことがあります。その結果、細かく密な斑点ができ、ほとんどは1ブロックだけで、それらが接するところにときどき大きな塊ができます。この Mod が元にしている Mod での採掘の感触に、こちらのほうが近い方式です。

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| キー      | 必須   | 値                   | デフォルト                             | 説明                                                                                       |
| --------- | ------ | -------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------ |
| `chances` | いいえ | 整数のリスト、千分率 | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | ブロックが各段階から始まる頻度。最も柔らかい段階が最後。残りはすべて最も硬い段階になります |
| `spread`  | いいえ | 0.0〜1.0             | `0.15`                                 | 段階が隣のブロックに伝わる頻度。1段階弱くなるか、3段階弱くなります                         |

このリストは最後が最も柔らかい段階として読まれるため、末尾のエントリが最も柔らかい段階で、先頭は最も硬い段階の1つ上です。上の数値の合計は千分率で190なので、10個のブロックのうち約8個は自分の段階を引かず、最も硬い段階から始まります。そのうえで `spread` がそのいくつかを引き上げるため、最も硬い段階に残るのは10個のうち7個強で、残りは柔らかい段階に散らばります。

#### seeded

*このフィールド*

シードは、ワールドと位置から求めた格子の上に配置され、ブロックの段階は、最も近いシードにどれだけ近いかで決まります。その結果、数は少なく、より大きくて丸い塊が互いにつながり、腕を伸ばすこともできます。

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| キー       | 必須   | 値             | デフォルト | 説明                             |
| ---------- | ------ | -------------- | ---------- | -------------------------------- |
| `cell`     | いいえ | 整数、ブロック | `8`        | シード同士の間隔                 |
| `seeds`    | いいえ | 1〜4           | `1`        | 各セルのシードの数               |
| `reach`    | いいえ | 小数、ブロック | `3.0`      | シードの影響が及ぶ範囲           |
| `arms`     | いいえ | 0〜6           | `0`        | 各シードから放射状に伸びる腕の数 |
| `armReach` | いいえ | 小数、ブロック | `0.0`      | 腕が届く範囲                     |

`arms` を省略すると、塊は丸くなります。シードに腕を付けると、触手のある結び目になり、隣り合う結び目の腕が互いに向かって伸びるため、塊ではなく鉱脈になります。`reach` は `cell` の半分より大きくしてください。そうしないと塊同士が接触できず、間に何もない独立した球になります。

### 表示のしかた

*硬度グループ*

倍率だけでは見た目に現れません。プレイヤーにどのブロックが硬いかを見せるには、ブロックのブロックステートにバケットごとに1つのバリアントを、すべて同じ重みで、最も硬いものから順に並べて書きます。

```json
{
  "variants": {
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft はもともとブロックの位置からバリアントを選んでいますが、硬度グループはその代わりにバケットを渡すため、テクスチャと倍率は常に一致します。

正しくしておくべきことが3つあり、間違っていても、そのことは何も知らせてくれません。

**`buckets` と同じ数のエントリで、重みはすべて同じにします。** バケットはリスト内の位置として使われるため、長さが違うリストや、重みが異なるリストは、静かに間違ったテクスチャを指します。

**モデル名の先頭に `block/` を付けません。** ブロックステートが `block/` を自分で補うため、`"model": "mypack:step_stone"` は `models/block/step_stone.json` にあるファイルを読みます。`mypack:block/step_stone` と書くと、存在しない `models/block/block/step_stone.json` を探すことになり、そのエントリは何の通知もなく捨てられます。

**ゲームが要求するのと同じキーを使います。** すべてのブロックが、プロパティの表記どおりのキーを使っているわけではありません。バニラの石はすべてを `variant=stone` ではなく `normal` の下に置いています。そのため、`variant=stone` だけを書いたオーバーライドはマージされても、一度も参照されません。両方のキーを書いても問題はありません。マージはキーごとに行われ、パックはそれ以前のものより優先されるためです。

`worldgenDebug` を `true` にすると、ワールドに入るときにすべての硬度グループが、焼き込み済みのモデルと照合されます。ブロックステート名、残ったバリアントの数、それぞれが最終的に得たテクスチャ、そこに至るまでにゲームがマージしたパックが出力されます。上記の3つの問題を見つけるには、これが最も手早い方法で、共有のブロックステートをオーバーライドした結果、グループが指定していないステートが変わってしまった場合にも警告します。

### 対象外のもの

*硬度グループ*

変更されるのは、プレイヤー自身の採掘だけです。ブロックを壊す機械はブロックの硬度を直接読むため、影響を受けません。プレイヤーが設置したブロックも、ほかのブロックと同じように抽選されます。抽選はブロックではなく場所に属するためで、ほかの場所へ運ばれたブロックは、その新しい場所が示す値になります。

## 草の種

*ブロックとアイテム*

`<namespace>/grass_seeds/*.json`

ファイルのパスはログに名前が出るだけで、ほかには使われないため、複数のファイルを重ねられます。

高い草を壊したときに落ちる種を変えます。パックは自分の種をリストに加えたり、バニラの種をリストから外したりできます。

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| キー           | 型                 | デフォルト | 働き                                                                                                                                                  |
| -------------- | ------------------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | リスト             | なし       | 加える種。各項目は下記のキーを持つオブジェクトです。                                                                                                  |
| `add[].item`   | アイテムID         | なし       | 種のアイテム。`namespace:name` または `namespace:name:meta` の形で書きます。不明なアイテムは、ファイル名とIDを1行でログに出し、その項目を飛ばします。 |
| `add[].weight` | 数値               | `10`       | リストのほかの種と比べた出やすさ。バニラの小麦の種の重みは10です。1未満にはなりません。                                                               |
| `remove`       | アイテムIDのリスト | なし       | リストから外す種のアイテム。バニラの種も含みます。一致する項目がない `remove` は、一致しなかったことをログに出します。                                |
| `requires`     | リスト             | なし       | ファイルを適用するために読み込まれている必要があるパックのID。                                                                                        |

すべてのファイルの削除が先に行われ、そのあとすべてのファイルの追加が行われるため、あるファイルで削除した種を別のファイルで追加すれば、種は残ります。リストは再読み込みのたびにゲーム本来のものに戻されるので、パックを外せば小麦の種が戻ります。

---

[目次](../../HOWTO.md#日本語) · [← 前へ](03-blocks-and-items-1.md) · [次へ →](04-crafting-loot-and-trade.md)
