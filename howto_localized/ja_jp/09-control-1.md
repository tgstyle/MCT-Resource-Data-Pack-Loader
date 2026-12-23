[目次](../../HOWTO.md#日本語) · [← 前へ](08-game-modes.md) · [次へ →](09-control-2.md)

# 制御

## スクリプト

パックのJSONが `scriptFile`（パック内の `.js` ファイル）または `script`（JSONに直接書いたJavaScript）で指定したスクリプトは実行されます。どのJSONからも指定されていない `.js` ファイルは決して実行されません。スクリプトはES6レベルのJavaScriptです。RDPLはModに組み込まれたRhinoエンジンで、解釈されるコードとして実行します。以下のセクションでは、まず動作するスクリプトを1つ順に見たあと、リファレンスとして、イベント、`rdpl` オブジェクト、スクリプトが受け取る値、使えるJavaScript、そしてエラーの出力先を説明します。

### スクリプトの有効化

`scripts/events/*.json` に有効な項目があるパックは、読み込まれるとすぐにスクリプトを実行し、`/rdplserver reload` で再び読み込まれます。ゲームの設定ファイルでイベントスクリプト、アイテムスクリプト、`rdpl` をオフにすることはできず、スクリプトが無効または許可されていないために飛ばされたことを示すログの行もありません。

レジストリスクリプトは例外です。ゲームの読み込み中に実行されるため、`content` カテゴリーの `load` がオン（デフォルト値）、`vanillaClients` がオフ（デフォルト値）である必要があります。どちらかが変わっていると、レジストリスクリプトは一切実行されず、その旨を示す行もありません。`load` がオンで `vanillaClients` がオフのとき、どのModもレジストリを提供しない項目は、`no mod provides the registry '<name>', ignoring it` と記録されます。

インストールされているのに何もしないスクリプトが、オフにされることはありません。パックのJSONとログを確認してください（[エラーの出力先](#エラーの出力先)を参照）。

### 最初のスクリプト

このパックは、チェストの中身を報告します。プレイヤーがチェストを壊すと、アクションバーに、そのチェストにあった金のインゴットの数が表示されます。パックは `rdploader/` に置くzipで、構成は次のとおりです。

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` は通常のものです。

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` は、イベントを指定し、チェストに絞り込み、スクリプトファイルを指します。

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

`block_break` は `pos`（壊されたブロックの位置）と `rdpl` を渡すので、スクリプトはその2つを受け取ります。イベントの種類の表にあるとおりです。`rdpl.world.scanAt` はその位置にあるコンテナの金のインゴットを数え、`rdpl.actionbar` はブロックを壊したプレイヤーにテキストを表示します。

試すには:

1. zipを `rdploader/` に入れてワールドを起動するか、すでに動いているワールドで `/rdplserver reload` を実行します。
2. チェストを置き、金のインゴットをいくつか入れて、壊します。
3. アクションバーに、数を含めて `Chest held 3 gold ingots, item handler: true` と表示されます。

うまく動かない場合は、ゲームフォルダーの `logs/rdpl.log` を開いてください。項目のキーにタイプミスがある、イベントが不明である、または `scriptFile` が `scripts/` で始まらず `.js` で終わらない、といった場合は、そのファイル名とともにここに記録され、その項目は飛ばされます。失敗したスクリプトは、行番号とともに `Script shrine:scripts/chest_broken.js failed: ...` と記録されます。

### その他の例

最後の2つを除き、これらはすべてRDPLExampleScriptsパックの `assets/shrine/` の下にあります。

インラインの `script` は、`.js` ファイルを使わずにJSON内に短いスクリプトを書きます。スクリプトの最後の値で決まります。文字列 `'cancel'` で終わると、イベントをキャンセルします。この項目は、プレイヤーが棒を持っているときにヒツジへの攻撃を拒否し、棒を2秒のクールダウンにします。

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

`rdpl.data()` で保存されたデータを使うと、スクリプトは実行をまたいで記憶できます。実行のたびに変数は新しく作られるからです。`player_login` の項目で実行される `scripts/login.js` は、プレイヤーの訪問回数を数えます。

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` は、実行をまたいで値を残すもう一つの場所であり、スクリプト同士が共有する唯一の場所です。サーバー全体で1つのマップを返し、すべてのスクリプトが `get(key)`、`set(key, value)`、`has(key)`、`remove(key)`、`keys()` でそれを読み書きします。`rdpl.data()` と違い、関数を含めどんな値もそのまま保持するので、あるスクリプトが補助関数を保存して、別のスクリプトがそれを呼び出せます。保存はされません。`/rdplserver reload` とサーバーの停止の両方で空になるため、キーが見つからないスクリプトは、そのキーを設定し直します。

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

イベントの項目がなくてもよいパックは、ログイン時にアイテムを渡すだけのこともできます。`starting_items/` のファイルは、プレイヤーがログインしたときにアイテムを与えます。

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| キー               | 型     | デフォルト | 意味                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------ | ------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 真偽値 | `false`    | `true`：アイテムを与える前に、プレイヤーのインベントリを空にします                                                                                                                                                                                                                                                                                                                          |
| `items`            | リスト | なし       | 与えるスタック。各項目は `item`（`minecraft:bread` など。メタやNBTは、ほかと同じように付けられます）と、1以上の `count`（デフォルトは1）を持ちます。任意で `slot` を指定できます。値は 0 から 40 までの数値、または `head`、`chest`、`legs`、`feet`、`offhand` です。スロットが埋まっている場合は通常の付与に戻ります。不正な値はエラーとしてログに記録され、最初の空きスロットが使われます |
| `once`             | 真偽値 | `true`     | `true`: ファイルが現れてから最初のログインで各プレイヤーに一度だけ与えます。`false`: ログインするたびに与えます                                                                                                                                                                                                                                                                             |

一度だけ与えたかどうかの記録は、パックとファイル名ごと、プレイヤーごとに残るので、あとから追加されたファイルは、すでに参加しているプレイヤーにもアイテムを与えます。インベントリに入りきらないものは、プレイヤーの足元に落ちます。アイテムの指定がない項目や、存在しないアイテムを指す項目は、ファイル名と項目の位置がログに記録され、スキップされます。

`rdpl.schedule` は後で関数を実行します。`scripts/altar_placed.js` は、プレイヤーがオーバーワールドに金のブロックを置いたときに実行されます。ワールド、プレイヤー、チームのデータを使い、ヒツジを1匹出現させ、5秒後に2つ目のアクションバーのメッセージを表示します。

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

`loot_drop` のスクリプトは、`drops` を通してモブのドロップを変えます。この例は、ゾンビのドロップから腐肉を取り除き、エメラルドを1つ加えます。

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

ループは後ろから数えて進むので、スタックを取り除いても、まだ確認していないものの位置がずれません。

`loot_roll` のスクリプトは、モブだけでなく、どのルートテーブルの結果にも働きます。この例は、パックの宝箱テーブルが抽選されるたびに、エメラルドを1つ加えます。

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

レジストリスクリプトは、ゲームの読み込み中にアイテムを1つ追加します。その項目は `scripts/events/` ではなく `scripts/registries/` にあります。

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

名前は、パック自身の名前空間、ここでは `shrine` にする必要があります。ゲームで正しく見えるようになるには、そのアイテムにまだモデル、テクスチャー、言語の項目が必要です。

### 使えるJavaScript

エンジンはRhinoで、ES6言語レベルに設定され、解釈モードで動きます。次のものは動作します。

- `var`、`let`、`const`。`let` と `const` はそのブロックに限られます
- アロー関数、デフォルトの引数、スプレッド構文と残余引数 `...`
- テンプレートリテラル。例: `` `Visit ${visits}` ``
- 配列とオブジェクトの分割代入。宣言と引数のどちらでも
- `for...of`、`function*` によるジェネレーター、`Symbol`
- `Map`、`Set`、`WeakMap`、`WeakSet`
- `JSON.parse` と `JSON.stringify`、`Math`（`**` 演算子を含む）
- `??`、`??=`、`?.`
- `includes`、`startsWith`、`repeat`、`at` などの文字列メソッド、`includes`、`at`、`flatMap` などの配列メソッド、`Object.assign` と `Object.fromEntries`

次のものは動作しません。

- `class`。パーサーが拒否する予約語なので、これを使うスクリプトはコンパイルされません。代わりに関数とオブジェクトを使ってください。
- `async` と `await`、および `import` と `export`。
- すべてのスクリプトでの `Packages`。代わりに `java(className)` を使ってください（[スクリプトが使える範囲](#スクリプトが使える範囲)を参照）。
- `console`、`setTimeout`、`require` などのブラウザーやNodeの名前。スクリプトにはこれらは渡されません。待つには `rdpl.schedule` を、報告にはログを使ってください。

実行のたびに、変数は新しく作られます。ある実行で設定した `var` は、次の実行では消えます。残すべきものは `rdpl.data()` に保存してください。1回の実行は50ミリ秒で止まり、呼び出しスタックが200より深くなると失敗します。

### スクリプトが受け取る値

各イベントは、スクリプトにそれぞれの値を渡します（イベントの種類の表を参照）。それらはゲームのオブジェクトそのものなので、スクリプトは1.12.2のMCPメソッド名を呼び出します。たとえば `pos.getX()` や `player.getName()` です。RDPLは、難読化されたゲームのメンバーに読める名前を対応付けます。下の表にないメソッドも、読めるMCP名があれば使えます。`DamageSource` のようにゲームの型を引数にとるメソッドは、スクリプトがそれを作れないため、イベントスクリプトから呼び出せません。

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`（ブロックの位置）:

| メンバー                                 | 得られるもの              |
| ---------------------------------------- | ------------------------- |
| `getX()`, `getY()`, `getZ()`             | 座標（数値）              |
| `up()`, `down()`                         | 1ブロック上または下の位置 |
| `north()`, `south()`, `east()`, `west()` | 1ブロック隣の位置         |
| `add(x, y, z)`                           | その分だけ動かした位置    |

`state`（ブロックの状態）:

| メンバー                       | 得られるもの                               |
| ------------------------------ | ------------------------------------------ |
| `getBlock()`                   | ブロック                                   |
| `getBlock().getRegistryName()` | ブロックのID（例: `minecraft:gold_block`） |
| `getMaterial()`                | ブロックの素材                             |
| `isFullCube()`                 | 完全な立方体であれば真                     |

`entity` と `player`（プレイヤーはエンティティのメンバーに加えてさらにメンバーを持ちます）:

| メンバー                                      | 得られるもの                                          |
| --------------------------------------------- | ----------------------------------------------------- |
| `getName()`                                   | 名前。プレイヤーの名前、またはモブの名前              |
| `getEntityId()`, `getUniqueID()`              | 数値のIDと、UUID（`toString()` を呼び出してください） |
| `getPosition()`                               | そのエンティティが立っているブロックの位置            |
| `posX`, `posY`, `posZ`                        | 正確な位置（フィールドとして）                        |
| `isDead`                                      | 削除されていれば真                                    |
| `isBurning()`, `isSneaking()`, `isInWater()`  | 燃えている、スニーク中、または水中であれば真          |
| `getHealth()`, `getMaxHealth()`               | 生き物（モブまたはプレイヤー）の体力                  |
| `setHealth(value)`                            | 生き物の体力を設定する                                |
| `getHeldItemMainhand()`                       | メインハンドのスタック                                |
| `getEntityWorld()`                            | 所属しているワールド                                  |
| `getDisplayName()`（プレイヤー）              | チャットに表示される名前                              |
| `getFoodStats().getFoodLevel()`（プレイヤー） | プレイヤーの空腹度                                    |
| `isCreative()`（プレイヤー）                  | クリエイティブモードであれば真                        |
| `addExperienceLevel(n)`（プレイヤー）         | プレイヤーに経験値のレベルを `n` 与える               |
| `getTags()`（プレイヤー）                     | プレイヤーのタグ（`addStage` で設定したものを含む）   |

`player.getHeldItemMainhand()` や `drops.stack(0)` などのアイテムスタック: `getCount()` は個数、`isEmpty()` はアイテムがなければ真、`getItem().getRegistryName()` はアイテムのID、`getDisplayName()` は名前です。

値:

| 名前         | 使われるイベント                                      | 内容                                                                                                                                                                         |
| ------------ | ----------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`、`loot_drop`                            | 攻撃したエンティティ。落下や火などの場合は何もありません。使う前に確認してください                                                                                           |
| `damageType` | `entity_hurt`、`loot_drop`                            | テキスト。`player`、`mob`、`fall`、`lava`、`drown` など                                                                                                                      |
| `amount`     | `entity_hurt`                                         | ダメージの数値                                                                                                                                                               |
| `from`, `to` | `dimension_change`、`entity_travel`、`portway_travel` | ディメンションの番号です。`0` はオーバーワールド、`-1` はネザー、`1` はエンドです。`portway_travel` では、ポートウェイのブロック ID になり、アイテムの場合は `from` が空です |
| `from`, `to` | `entity_phase`                                        | フェーズの番号です。`0` は基本、`1` は最初のフェーズです                                                                                                                     |
| `tick`       | `server_tick`、`entity_tick`                          | ワールド時刻です。`server_tick` の場合はオーバーワールドのものです                                                                                                           |
| `event`      | `mod_event`                                           | `class` で指定したクラスのイベントオブジェクト。読めるメソッドが使えます                                                                                                     |
| `drops`      | `loot_drop`、`loot_roll`、`block_break`               | ドロップの一覧です。イベントの種類の表の後を参照してください                                                                                                                 |
| `hurt`       | `entity_hurt`                                         | ダメージのオブジェクトです。イベントの種類の表の後を参照してください                                                                                                         |
| `swept`      | `map_reset`                                           | リセットで取り除かれたエンティティの数です                                                                                                                                   |
| `gate`       | `gate_open`、`gate_unlock`、`gate_refused`            | ゲートのキーです                                                                                                                                                             |
| `portal`     | `portal_lit`、`portal_travel`                         | ポータルブロックの ID です                                                                                                                                                   |
| `portway`    | `portway_activate`、`portway_travel`                  | ポートウェイのブロック ID です                                                                                                                                               |
| `network`    | `portway_activate`、`portway_travel`                  | ポートウェイのネットワークです                                                                                                                                               |
| `container`  | `container_open`                                      | コンテナのブロック ID です                                                                                                                                                   |
| `board`      | `board_move`、`board_end`                             | ボードの名前です。`game board start` で設定された名前です                                                                                                                    |
| `game`       | `board_move`、`board_end`                             | ゲームのファイル名です。例: `chess`                                                                                                                                          |
| `side`       | `board_move`                                          | 動いた側の名前です                                                                                                                                                           |
| `piece`      | `board_move`                                          | 動いた駒の名前です                                                                                                                                                           |
| `winner`     | `board_end`                                           | 勝った側の名前、または `draw` です                                                                                                                                           |
| `reason`     | `board_end`                                           | ゲームが終わった理由です。例: `checkmate`、`resign`、`time`                                                                                                                  |
| `table`      | `loot_roll`                                           | 抽選されたルートテーブルのID。例: `minecraft:chests/simple_dungeon`                                                                                                          |
| `targetType` | `loot_roll`                                           | テーブルの用途。`chest`、`block`、`entity`、`fishing`、`other` のいずれかで、パスの先頭から決まります                                                                        |
| `card`       | `card_show`                                           | カードルールのキーです                                                                                                                                                       |
| `dimension`  | `entity_tick`                                         | エンティティがいるディメンションの番号です。オーバーワールドは `0` です                                                                                                      |
| `shooter`    | `projectile_hit`                                      | 発射物を撃ったエンティティです。撃ったものがなければ `null` です                                                                                                             |
| `target`     | `projectile_hit`                                      | 発射物が当たったエンティティです。ブロックに当たった場合は `null` です                                                                                                       |
| `hit`        | `projectile_hit`                                      | `"entity"` または `"block"`。発射物が当たったものです                                                                                                                        |
| `facing`     | `block_interact`、アイテムのスクリプト                | 面をテキストで表したもの。`down`、`up`、`north`、`south`、`west`、`east` のいずれかです                                                                                      |

`rdpl.level` はサーバーのワールドです。`rdpl.level.getBlockState(pos)` はブロックの状態を、`rdpl.level.getTotalWorldTime()` はワールド時刻を、`rdpl.level.getMoonPhase()` は月の位相を 0 から 7 の数値で返します。`0` は満月、`4` は新月で、スポーン条件の `moonPhases` と同じ数値です。

### エラーの出力先

スクリプトのメッセージはすべて、ゲームフォルダーの `logs/rdpl.log` に記録されます。失敗したスクリプトがゲームをクラッシュさせることはなく、ほかのスクリプトを止めることもありません。ログ内の名前は、ファイルの場合は `shrine:scripts/chest_broken.js` のような `<namespace>:<path>` で、インラインのスクリプトの場合は `<entry file id>#<number>` です。

| ケース                                              | ログの行                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ファイルの指定はあるが存在しない                    | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| コンパイルエラー（タイプミス、`class`）             | `Script <name> did not compile: <message>`。次の再読み込みまで、そのスクリプトはスキップされます                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| 実行時エラー                                        | `Script <name> failed: <message>`、続けてスタックの行番号                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| 制限時間を超えた                                    | `Script <name> took longer than 50 ms, stopped`。`timeLimitMs` で別の値が指定されていなければ 50 ミリ秒です                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| オフになった                                        | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`。スクリプトが3回続けて失敗するか制限時間を超えたときに出ます。正常に実行されると連続回数は数え直されます。`<side>` は `server` または `client` です。サーバーでは、`disableOnError` 設定でどの種類がこの動作をするかを指定します。空の場合は、`block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn`、`player_login` を除くすべての種類です。クライアントスクリプトは常にオフになり、その旨がログに記録されるだけです |
| Javaクラスが見つからない                            | `Script <name> failed: The class <name> was not found`。`java(className)` が存在しないクラスを指定したとき                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| このサイドでは使えないクラス                        | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`。クラスが、専用サーバーにない別のクラス（クライアント専用のコードなど）を必要とするとき                                                                                                                                                                                                                                                                                                                                                                          |
| インターフェースではない                            | `Script <name> failed: rdpl.implement: <interface> is not an interface`。`rdpl.implement` が、インターフェースではないクラスを指定したとき                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| インターフェースが見つからない                      | `Script <name> failed: rdpl.implement: the interface <interface> was not found`。`rdpl.implement` が、存在しないクラスを指定したとき                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| 関数のない実装メソッド                              | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`。テーブルにないメソッドが呼ばれ、そのインターフェースにデフォルトの実装がないとき                                                                                                                                                                                                                                                                                                                                                                    |
| サーバースレッド外の実装メソッド                    | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`。呼び出しはゼロの値を返します                                                                                                                                                                                                                                                                                                                                                                                                                             |
| 戻り値の型が違う実装メソッド                        | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`。呼び出しはゼロの値を返します                                                                                                                                                                                                                                                                                                                                                                                                                                |
| スケジュールされた関数が失敗                        | `Script scheduled function of <name> took longer than 50 ms, stopped`、または `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| スケジュールされた関数が多すぎる                    | `Script scheduler: too many scheduled script functions, dropped`。一度だけ記録されます。その後、キューが空になるまで `rdpl.schedule` はログ行なしで以降の関数を捨てます                                                                                                                                                                                                                                                                                                                                                                                                    |
| 1つのスクリプトのスケジュール関数が多すぎる         | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`。キューが空になるまで、スクリプトごとに一度記録されます。`N` は `maxScheduledPerScript` で、それ以降はログ行なしで捨てられます                                                                                                                                                                                                                                                                                                                                                                 |
| ティックの予算を超えた                              | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`。ティックごとに一度記録されます。`N` は `tickBudgetMs` です。その後に開始されるはずのスクリプト実行は次のティックまでスキップされ、期限の来たスケジュール関数はキューで待ちます                                                                                                                                                                                                                                                                                                             |
| `errorLogLimit` を超えた                            | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`。スクリプトごとに一度、`N` 件目の後の最初のエラーで記録されます。`N` は `errorLogLimit` です                                                                                                                                                                                                                                                                                                                                                                                  |
| `when` スクリプトが失敗した、または制限時間を超えた | レシピのルールでは `Entry <id> is held back: its when script <name> failed`、カード、ゾーン、イベントでは `The when script <name> failed, so the entry it gates is held back`。その項目はスキップされ、パックのほかの部分は動き続けます                                                                                                                                                                                                                                                                                                                                    |
| 項目が読み込まれない                                | `<file id>: <reason>, ignoring it`。理由はイベントとレジストリの表の下に一覧されています                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

コンパイルに失敗したスクリプトは、`/rdplserver reload` まで失敗したままです。ファイルを直して再読み込みしてください。スクリプトでの `Packages` は拒否ではありません。その名前は存在しないだけで、ログには参照エラーとともに `Script <name> failed:` と出ます。

### スクリプトイベント

`<namespace>/scripts/events/*.json`

ファイル名は自由に決められます。読み込まれるのはフォルダーだけで、複数のファイルは重ねて適用されます。各ファイルは1つの項目で、聞き取るイベント、任意のフィルター、そしてイベントが発生したときに実行するスクリプトを書きます。

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| キー          | 必須                           | 値                                                            | デフォルト                                  | 説明                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------------------------------ | ------------------------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | いいえ                         | 文字列のリスト                                                | なし                                        | 定義のどれでも同じように、存在しなければならない Mod ID、パックの名前空間、または `config:` オプションです                                                                                                                                                                                                                                                                                                                      |
| `event`       | はい                           | イベントの種類                                                | なし                                        | 聞き取るイベント。下の表から選びます                                                                                                                                                                                                                                                                                                                                                                                            |
| `every`       | いいえ                         | 整数（ティック）                                              | `1`; `player_tick` と `server_tick` は `20` | ワールド時刻がこの数の倍数であるティックにだけ実行します。スクリプトの実行前に確認されます。1未満はログに記録され、その項目は飛ばされます                                                                                                                                                                                                                                                                                       |
| `filter`      | いいえ                         | オブジェクト                                                  | すべて                                      | イベントを一致するものに絞り込みます。スクリプトの実行前に確認されます。下のフィルターのキーを参照                                                                                                                                                                                                                                                                                                                              |
| `script`      | いいえ                         | テキスト                                                      | なし                                        | 実行するインラインのJavaScript                                                                                                                                                                                                                                                                                                                                                                                                  |
| `scriptFile`  | いいえ                         | パス                                                          | なし                                        | 同じ名前空間の `scripts/` 以下のパスで、`.js` で終わるもの                                                                                                                                                                                                                                                                                                                                                                      |
| `class`       | `mod_event` のみ               | テキスト                                                      | なし                                        | `mod_event` の項目が聞き取るイベントクラスの完全な名前です。下を参照してください                                                                                                                                                                                                                                                                                                                                                |
| `bus`         | `mod_event` のみ               | テキスト                                                      | `forge`                                     | 項目の `class` が発行されるイベントバスです。`forge`、`terrain_gen`、`ore_gen` のいずれか。下を参照してください                                                                                                                                                                                                                                                                                                                 |
| `subclasses`  | `mod_event` のみ               | 真偽値                                                        | `false`                                     | `true` にすると、`class` を継承するすべてのイベントクラスでも項目が実行されます                                                                                                                                                                                                                                                                                                                                                 |
| `hook`        | `mod_event` のみ               | オブジェクト                                                  | なし                                        | Forge のイベントではなく、ほかの mod が用意したメソッドを通して受け取ります。`class` の代わりになります。下の「ローダーのバス以外のフック」を参照してください                                                                                                                                                                                                                                                                   |
| `when`        | いいえ                         | オブジェクト                                                  | なし                                        | ほかのファイルが受け取るのと同じ条件です。会話の `when` と同じで、`advancement`、`dimension`、`objective` を伴う `scoreAtLeast`、`team`、`data`、`gate` などを指定します。イベントのプレイヤーについて確認され、プレイヤーのないイベントは `when` を通過しません                                                                                                                                                                |
| `runs`        | いいえ                         | テキスト                                                      | なし                                        | プレイヤーのために開始されます。`mypack:name` は関数を実行し、`card:<id>` はカードを表示し、`dialog:<id>` は会話を開き、`command:<line>` はパックのコマンドを含むコマンドを実行します。`runsFor` と `runsAs` で、誰のために開始されるかを変えられます。プレイヤーがいない場合、関数はイベントの位置で実行されます。カードや会話は、`runsFor` が `everyone`、`dimension`、`claim` のいずれでもない場合、読み込み時に拒否されます |
| `runsFor`     | いいえ                         | `player`、`team`、`dimension`、`everyone`、`claim` のいずれか | `player`                                    | `runs` を誰のために開始するかです。有効な `runs` が必要です。不正な値、または `runs` がない場合、その項目はスキップされます。プレイヤーのいないイベントでカードや会話を表示するには、`everyone`、`dimension`、`claim` が必要で、`team` は使えません。チームに入っていないプレイヤーは、1人のチームとして扱われます                                                                                                              |
| `runsAs`      | いいえ                         | `player` または `entity`                                      | `player`                                    | `runs` を何として開始するかです。有効な `runs` が必要です。不正な値、または `runs` がない場合、その項目はスキップされます                                                                                                                                                                                                                                                                                                       |
| `cancel`      | いいえ                         | 真偽値                                                        | `false`                                     | イベントを止められる場合は止めます。どのイベントで効くかは下の表に示します。止められないイベントでは、ログに記録されて無視されます                                                                                                                                                                                                                                                                                              |
| `deny`        | いいえ                         | テキスト                                                      | なし                                        | `when` が通らなかったときにプレイヤーへ表示されます。メッセージバーの1行として、または `card:<id>` のカードとして表示されます。項目ごとに表示は最大2秒に1回です                                                                                                                                                                                                                                                                 |
| `denyCancels` | いいえ                         | 真偽値                                                        | `false`                                     | `when` が失敗すると、イベントがキャンセルされます。`when` と、キャンセルできるイベントが必要です                                                                                                                                                                                                                                                                                                                                |
| `saveHealth`  | いいえ                         | `0` より大きい数値                                            | なし                                        | `entity_death` で `cancel` または `denyCancels` を使う場合、保護されたエンティティに残る体力です                                                                                                                                                                                                                                                                                                                                |
| `priority`    | `class` のみを持つ `mod_event` | `highest`、`high`、`normal`、`low`、`lowest` のいずれか       | `low`                                       | イベントを待ち受ける優先度です                                                                                                                                                                                                                                                                                                                                                                                                  |

`script` と `scriptFile` の両方がある項目は、スキップされ、ログにエラーとして記録されます。項目には `runs`、`cancel`、スクリプトのうち少なくとも1つが必要で、なければスキップされ、ログに記録されます。`when` が通らない場合は、`runs`、`cancel`、スクリプトのすべてがスキップされ、`denyCancels` のある項目はイベントをキャンセルします。`when` スクリプトが失敗、制限時間超過、またはコンパイルできない場合は false として扱われるので、その項目は同じようにスキップされ、ログにその名前が記録されます。

`detector_change` の項目は、`assets/<namespace>/scripts/events/` に置きます:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

フィルターのキー:

| キー          | 値                                                                          | 一致するもの                                                                                                                               |
| ------------- | --------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`   | ディメンションID、またはその一覧                                            | イベントが発生するディメンション                                                                                                           |
| `block`       | ブロックID、または `#` の形                                                 | 置かれた、または壊されたブロック                                                                                                           |
| `detector`    | 検出器の名前、またはその一覧                                                | 変化したブロックの `detector` の名前                                                                                                       |
| `entity`      | エンティティID                                                              | イベントの対象になるエンティティ                                                                                                           |
| `item`        | アイテムID、または `#` の形                                                 | プレイヤー、攻撃者、または置いた者のメインハンドにあるアイテム。下を参照                                                                   |
| `biomes`      | バイオーム名、またはその一覧                                                | イベントの位置にあるバイオームです。カードルールの `biomes` と同じ名前で指定されます                                                       |
| `raid`        | レイドの ID、またはその一覧                                                 | イベントが関係するレイドです。`raid_start`、`raid_wave`、`raid_end` で使われます。名前空間のない名前は、パックファイルの名前空間になります |
| `caveRegions` | 洞窟リージョンのキー、またはその一覧                                        | イベントの位置にある洞窟リージョンです。名前空間のないキーは、パックファイルの名前空間になります                                           |
| `game`        | ゲームファイル名、またはそのリスト                                          | 対象のイベントに関わるボードゲーム。`board_move` と `board_end` で使い、ゲームファイルと同じ名前（`chess` など）で書きます                 |
| `command`     | コマンド名                                                                  | コマンド名。`command_run` で使われます                                                                                                     |
| `advancement` | 進捗のID                                                                    | 進捗のID。`advancement` で使われます                                                                                                       |
| `button`      | `left` または `right`                                                       | マウスのボタン。`block_click` で使われます                                                                                                 |
| `keybind`     | キーバインドのID、例: `mypack:board`                                        | 押されたキー。`key_press` で使われます。キーバインドファイルを参照                                                                         |
| `stage`       | ステージ名、またはそのリスト                                                | 変わったステージ。`stage_change` で使われます                                                                                              |
| `change`      | `added` または `removed`                                                    | ステージが追加されたか削除されたか。`stage_change` で使われます                                                                            |
| `food`        | `true`                                                                      | アイテムが任意の食べ物であることを表します。`item` が使える場所ならどこでも使えます                                                        |
| `kinds`       | `living`、`projectile`、`arrow`、`nonliving` のいずれか、またはそのリスト   | エンティティの種類です。`entity_spawn` でのみ使えます。指定がない場合は `living` のみが一致し、パックのモブは生物として数えられます        |
| `team`        | チーム名、またはそのリスト                                                  | イベントに関係するプレイヤーまたはエンティティのチームです                                                                                 |
| `claim`       | プレイヤー名またはチーム名、またはそのリスト                                | イベントの位置にあるクレームの所有者です                                                                                                   |
| `structure`   | 構造物名、またはそのリスト                                                  | イベントの位置にある構造物です                                                                                                             |
| `season`      | 季節名、またはそのリスト                                                    | 現在の季節です                                                                                                                             |
| `gate`        | ゲートキー、またはそのリスト                                                | `gate_` イベントのゲートです                                                                                                               |
| `portal`      | ブロック ID、またはそのリスト                                               | `portal_lit` と `portal_travel` のポータルブロックです                                                                                     |
| `portway`     | ブロック ID、またはそのリスト                                               | `portway_` イベントのポートウェイブロックです                                                                                              |
| `network`     | ネットワーク名、またはそのリスト                                            | `portway_refused` と `portway_arrive` のネットワークです                                                                                   |
| `container`   | ブロック ID、またはそのリスト                                               | `container_open` と `container_close` のコンテナブロックです                                                                               |
| `table`       | 戦利品テーブル ID、またはそのリスト                                         | `loot_roll` の戦利品テーブルです                                                                                                           |
| `targetType`  | `chest`、`block`、`entity`、`fishing`、`other` のいずれか、またはそのリスト | `loot_roll` の戦利品テーブルの種類です                                                                                                     |
| `zone`        | ゾーン名、またはそのリスト                                                  | `zone_denied` のゾーンです                                                                                                                 |
| `lock`        | ロック名、またはそのリスト                                                  | `item_lock_hit` のアイテムロックです                                                                                                       |
| `group`       | グループ名、またはそのリスト                                                | `turn_start` と `turn_end` のターングループです                                                                                            |
| `data`        | データキー、またはそのリスト                                                | `data_change` で変わったデータです                                                                                                         |

ブロックのないイベントは `block` フィルターに一致しないので、`block` のキーを持つ `entity_hurt`、`entity_spawn`、`entity_despawn`、`player_login` の項目は決して実行されません。

`item` フィルターが確認する手は次のとおりです。

- `entity_hurt`: 攻撃者のメインハンド。攻撃者はモブの場合もあります。
- `block_break` と `player_login`: プレイヤーのメインハンド。
- `block_place`: プレイヤーがブロックを置くのに使った手。置いた者がプレイヤーでない場合は、置いた者のメインハンド。
- `item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss`、`trade`: イベントが対象とするスタック。使われた、作られた、拾われた、捨てられた、または取引で受け取られたものです。`block_harvest` と `weight_tier`: プレイヤーのメインハンド。

イベントの種類ごとに、下の値に加えて `pos`、`entity`、`player`、`item` が渡されるので、スクリプトは自分がどのイベントで実行されているかを知る必要がありません。`pos` はイベントの位置です（`server_tick` と `map_reset` ではワールドの原点）。`entity` はイベントが対象とするエンティティか、`null` です。`player` は、それがプレイヤーならそのエンティティ、そうでなければ攻撃者や討伐者など、イベントの背後にいるプレイヤー、または `null` です。`item` は `item` フィルターが調べるスタックで、ない場合は空です。下の値は、イベントが自分で追加する、または名前を付ける値です。`mod_event` は、そのイベントから同じ4つを受け取ります。

イベントの種類:

| イベント             | 発生するとき                                                                                                                                                                                                                                                                                                         | スクリプトが受け取る値                                                                                                                                    | `"cancel"` が効くか                      |
| -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------- |
| `block_place`        | ブロックが置かれたとき                                                                                                                                                                                                                                                                                               | `rdpl`、`pos`、`state`、`entity`（置いた者）                                                                                                              | はい                                     |
| `block_break`        | プレイヤーがブロックを壊したとき                                                                                                                                                                                                                                                                                     | `rdpl`、`pos`、`state`、`player`                                                                                                                          | はい                                     |
| `entity_hurt`        | プレイヤーを含むすべての生き物が、ダメージを受けようとしたとき。無敵、すでに死んでいる、または火のダメージに耐性がある場合は発生しません                                                                                                                                                                             | `rdpl`、`entity`、`attacker`、`damageType`、`amount`                                                                                                      | はい                                     |
| `entity_spawn`       | モブが初めてワールドに加わったとき（プレイヤーは除く）                                                                                                                                                                                                                                                               | `rdpl`、`entity`                                                                                                                                          | はい。そのエンティティは現れません       |
| `entity_despawn`     | モブがデスポーンしたとき、またはエンティティのバリアントの時間制限による削除で消えたとき                                                                                                                                                                                                                             | `rdpl`、`entity`                                                                                                                                          | はい                                     |
| `player_login`       | プレイヤーが参加したとき                                                                                                                                                                                                                                                                                             | `rdpl`、`player`                                                                                                                                          | いいえ                                   |
| `player_tick`        | `every` ティックごとに、プレイヤーごとにティックの後                                                                                                                                                                                                                                                                 | `rdpl`、`player`、`pos`                                                                                                                                   | いいえ                                   |
| `server_tick`        | `every` ティックごとに、1回だけティックの後                                                                                                                                                                                                                                                                          | `rdpl`（オーバーワールド）、`tick`（ワールド時刻）                                                                                                        | いいえ                                   |
| `dimension_change`   | プレイヤーが別のディメンションに到着したとき                                                                                                                                                                                                                                                                         | `rdpl`、`player`、`from`、`to`（ディメンションの番号）                                                                                                    | いいえ                                   |
| `loot_drop`          | モブが死に、そのドロップが現れようとしているとき（`"cancel"` でドロップを消す）                                                                                                                                                                                                                                      | `rdpl`、`entity`、`attacker`、`damageType`、`drops`                                                                                                       | はい                                     |
| `loot_roll`          | ルートテーブルが抽選され、そのドロップが現れようとしているとき。宝箱、ブロック、モブ、釣りの成果のいずれかです。`"cancel"` でドロップを消す                                                                                                                                                                          | `rdpl`、`pos`、`entity`、`player`、`drops`、`table`、`targetType`                                                                                         | はい。ドロップも消えます                 |
| `entity_travel`      | エンティティが別のディメンションへ行こうとしているとき                                                                                                                                                                                                                                                               | `rdpl`、`entity`、`from`、`to`（ディメンションの番号）                                                                                                    | はい。そのエンティティはその場に残ります |
| `rocket_launch`      | ロケット（Galacticraft、Extra Planets、GalaxySpace）が宇宙へ飛び立つとき。ゲートと段階チェックを通過した後、発射管制装置によって（`"cancel"` で引き返す）、または惑星マップへ（`to` は現在のディメンションで、`cancel` は無視される）                                                                                | `rdpl`、`entity`（ロケット）、`rocket`（同じもの）、`player`（搭乗者。無人のロケットでは空）、`from`、`to`                                                | はい。ロケットは引き返します             |
| `rocket_land`        | ロケット（Galacticraft、ExtraPlanets、GalaxySpace）が飛行の後、着陸パッドに着陸したとき                                                                                                                                                                                                                              | `rdpl`、`entity`（ロケット）、`player`（搭乗者。無人なら空）、`to`（着陸したディメンション）                                                              | いいえ                                   |
| `mod_event`          | `class` で指定したイベントがサーバーで発生したとき                                                                                                                                                                                                                                                                   | `rdpl`、`event`、`player`                                                                                                                                 | はい。そのイベントがキャンセルできる場合 |
| `pregen_done`        | 事前生成が終わったとき。停止した事前生成では発生しません                                                                                                                                                                                                                                                             | `rdpl`                                                                                                                                                    | いいえ                                   |
| `map_reset`          | マップのリセットが終わったとき                                                                                                                                                                                                                                                                                       | `rdpl`、`swept`                                                                                                                                           | いいえ                                   |
| `firework_burst`     | `firework` を持つアイテムのロケットが爆発したとき                                                                                                                                                                                                                                                                    | `rdpl`、`firework`、`pos`                                                                                                                                 | いいえ                                   |
| `bell_ring`          | パックのベルブロックが鳴ろうとしているとき（クリック、発射物、レッドストーンによる。`"cancel"` で鳴るのを止める）                                                                                                                                                                                                    | `rdpl`、`pos`、`state`、`player`（誰も鳴らさなかった場合はなし）                                                                                          | はい。ベルは鳴りません                   |
| `portal_lit`         | ディメンションのポータルの枠が点火されたとき（点火器または液体による）                                                                                                                                                                                                                                               | `rdpl`、`pos`（最初のポータルブロック）、`player`（液体の場合はなし）、`portal`                                                                           | いいえ                                   |
| `portal_travel`      | プレイヤーがディメンションのポータルブロックを通過したとき                                                                                                                                                                                                                                                           | `rdpl`、`pos`、`player`、`portal`                                                                                                                         | いいえ                                   |
| `gate_unlock`        | プレイヤーに対してゲートが開いたとき。`gate_open` と同時                                                                                                                                                                                                                                                             | `rdpl`、`player`、`gate`                                                                                                                                  | いいえ                                   |
| `gate_refused`       | ゲートがプレイヤーを追い返したとき                                                                                                                                                                                                                                                                                   | `rdpl`、`player`、`gate`                                                                                                                                  | いいえ                                   |
| `portway_activate`   | プレイヤーがポートウェイを右クリックして起動したとき                                                                                                                                                                                                                                                                 | `rdpl`、`pos`、`player`、`portway`、`network`                                                                                                             | いいえ                                   |
| `portway_travel`     | ポートウェイの移動がすべての確認を通過し、これから起こるとき                                                                                                                                                                                                                                                         | `rdpl`、`player`、`from`（出発するポートウェイ。アイテムの場合は空）、`to`（行き先）、`portway`（行き先）、`network`                                      | はい。移動は拒否されます                 |
| `board_move`         | ボードゲームで、プレイヤーまたはコンピューターが一手指したときに発生します                                                                                                                                                                                                                                           | `rdpl`, `pos`, `player`（動かした側を持つ最初のオンラインのプレイヤー。コンピューターが動かした場合は空）, `board`, `game`, `side`, `from`, `to`, `piece` | No                                       |
| `board_end`          | ボードゲームが終了したときに発生します。結果、投了、合意、時計切れのいずれによる場合も含みます。`game board end` でボードを終了しても発生しません                                                                                                                                                                    | `rdpl`、`pos`、`board`、`game`、`winner`（勝った側の名前、または `draw`）、`reason`                                                                       | いいえ                                   |
| `container_open`     | プレイヤーがパックのコンテナブロックを開いたときに発生します                                                                                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `container`                                                                                                                      | No                                       |
| `gate_open`          | ゲートがプレイヤーのために開いたときに発生します                                                                                                                                                                                                                                                                     | `rdpl`, `player`, `gate`                                                                                                                                  | No                                       |
| `card_show`          | カードのルールがプレイヤーにカードを見せたときに発生します                                                                                                                                                                                                                                                           | `rdpl`, `player`, `card`                                                                                                                                  | No                                       |
| `hearts_change`      | プレイヤーにハートの報酬または損失が与えられたときに発生します                                                                                                                                                                                                                                                       | `rdpl`, `player`, `reward`（エントリの `id`）, `loss`                                                                                                     | No                                       |
| `player_downed`      | プレイヤーは死亡する代わりにダウンします。「ダウン」の項を参照                                                                                                                                                                                                                                                       | `rdpl`, `player`, `by`（攻撃を与えたエンティティ。なければ空）                                                                                            | No                                       |
| `player_revived`     | ダウンしたプレイヤーがチームメイトに蘇生されたときに発生します                                                                                                                                                                                                                                                       | `rdpl`, `player`, `by`（蘇生した相手）                                                                                                                    | No                                       |
| `exposure_level`     | プレイヤーの特定の危険に対するレベルが上がったり下がったりしたときに発生します                                                                                                                                                                                                                                       | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                  | No                                       |
| `order_done`         | 作業指示が完了したときに発生します。報酬を受け取るプレイヤーごとに1回ずつ発生します                                                                                                                                                                                                                                  | `rdpl`, `player`, `sign`（指示の `sign` の単語）                                                                                                          | No                                       |
| `round_start`        | チームが配置された後、ラウンドが始まったときに発生します                                                                                                                                                                                                                                                             | `rdpl`                                                                                                                                                    | No                                       |
| `round_end`          | ラウンドが終了したときに発生します。時間、スコア、勝者、リセットのいずれによる場合も含みます                                                                                                                                                                                                                         | `rdpl`, `objective`（終了した目標）, `winner`（勝ったチームまたはプレイヤーの表示名。勝者がいなければ空）                                                 | No                                       |
| `team_join`          | プレイヤーがコマンド、カード、選択、抽選によってチームに参加したときに発生します                                                                                                                                                                                                                                     | `rdpl`, `player`, `team`（チームの名前）, `teamName`（表示名）                                                                                            | No                                       |
| `team_leave`         | 別のチームへ移る場合も含め、プレイヤーがチームから離れたときに発生します                                                                                                                                                                                                                                             | `rdpl`, `player`, `team`（チームの名前）, `teamName`（表示名）                                                                                            | No                                       |
| `intro_done`         | プレイヤーがワールドの導入を終えたときに発生します                                                                                                                                                                                                                                                                   | `rdpl`, `player`                                                                                                                                          | No                                       |
| `player_logout`      | プレイヤーが退出したときに発生します                                                                                                                                                                                                                                                                                 | `rdpl`, `player`                                                                                                                                          | No                                       |
| `player_respawn`     | プレイヤーがリスポーンしたときに発生します                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                          | No                                       |
| `player_death`       | プレイヤーが死亡するときに発生します                                                                                                                                                                                                                                                                                 | `rdpl`、`entity`、`attacker`、`damageType`                                                                                                                | いいえ                                   |
| `entity_death`       | プレイヤー以外の生きているエンティティが死亡するときに発生します                                                                                                                                                                                                                                                     | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                | No                                       |
| `entity_phase`       | エンティティの種類が別の体力のフェーズに移ったとき、または基本の状態に戻ったときに発生します。「フェーズ」の項を参照。プレイヤーには発生しません                                                                                                                                                                     | `rdpl`, `entity`, `from`, `to`（フェーズの番号。基本の状態は `0`）                                                                                        | No                                       |
| `entity_tick`        | プレイヤー以外の読み込まれたエンティティそれぞれについて、`every` ティック（20）ごとに発生します。フィルター: `entity`、`dimension`、`biomes`、`caveRegions`                                                                                                                                                         | `rdpl`、`entity`、`pos`、`tick`、`dimension`                                                                                                              | いいえ                                   |
| `projectile_hit`     | 矢、火の玉、投げたアイテムがエンティティかブロックに当たったときに発生します。`entity` は発射物なので、フィルターの `entity` には `minecraft:arrow` のように発射物の名前を書きます。フィルター: `entity`、`dimension`、`biomes`                                                                                      | `rdpl`、`entity`（発射物）、`shooter`、`target`、`hit`（`"entity"` または `"block"`）、`pos`、`player`（プレイヤーが撃ったとき）                          | はい。衝突で止まります                   |
| `block_interact`     | プレイヤーがブロックを右クリックしたときに発生します                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                        | Yes                                      |
| `item_use`           | プレイヤーが空中またはブロック上でアイテムを右クリックしたときに発生します。ブロックをクリックした場合は、ブロック用とアイテム用の2回発生することがあります                                                                                                                                                          | `rdpl`、`pos`（空中をクリックした場合は null）、`player`、`item`、`hand`、ブロックをクリックした場合は `state`                                            | はい                                     |
| `block_click`        | プレイヤーがブロックを左または右クリックしたときに発生します（`"cancel"` で止める）                                                                                                                                                                                                                                  | `rdpl`、`pos`、`state`、`player`、`hand`、`button`                                                                                                        | はい                                     |
| `entity_interact`    | プレイヤーがエンティティを右クリックしたときに発生します（`"cancel"` で止める）                                                                                                                                                                                                                                      | `rdpl`、`entity`、`player`、`hand`                                                                                                                        | はい                                     |
| `chat`               | プレイヤーがチャットメッセージを送信したときに発生します。スクリプトが文字列 `"cancel"` を返すとメッセージはキャンセルされ、ほかの文字列を返すと、その文字列がメッセージに置き換わります                                                                                                                             | `rdpl`、`player`、`message`                                                                                                                               | はい                                     |
| `command_run`        | コマンドが実行されようとしているときに発生します（`"cancel"` で止める）                                                                                                                                                                                                                                              | `rdpl`、`command`、`args`、`sender`、`player`（プレイヤーが送った場合）                                                                                   | はい                                     |
| `explosion`          | 爆発でブロックが壊れようとしているときに発生します。`"cancel"` でブロックは残りますが、エンティティはダメージを受けます                                                                                                                                                                                              | `rdpl`、`pos`、`blocks`、`entity`                                                                                                                         | はい                                     |
| `advancement`        | プレイヤーが進捗を獲得したときに発生します                                                                                                                                                                                                                                                                           | `rdpl`、`player`、`id`                                                                                                                                    | いいえ                                   |
| `container_close`    | プレイヤーがパックのコンテナブロックを閉じたときに発生します                                                                                                                                                                                                                                                         | `rdpl`、`pos`、`player`、`container`                                                                                                                      | いいえ                                   |
| `inventory_change`   | プレイヤーのインベントリのスロットが変わったときに発生します。チェストなどの画面が開いている間の変化は、閉じたときに通知されます                                                                                                                                                                                     | `rdpl`、`player`、`slot`、`item`                                                                                                                          | いいえ                                   |
| `server_started`     | サーバーが起動したときに発生します                                                                                                                                                                                                                                                                                   | `rdpl`（オーバーワールド）                                                                                                                                | いいえ                                   |
| `server_stopping`    | サーバーが停止しようとしているときに発生します                                                                                                                                                                                                                                                                       | `rdpl`（オーバーワールド）                                                                                                                                | いいえ                                   |
| `level_tick`         | 各ディメンションで、`every` ティック（20）ごとに発生します                                                                                                                                                                                                                                                           | `rdpl`、`tick`、`dimension`                                                                                                                               | いいえ                                   |
| `block_random_tick`  | ブロックがランダムティックを受けたときに発生します                                                                                                                                                                                                                                                                   | `rdpl`、`pos`、`state`                                                                                                                                    | いいえ                                   |
| `detector_change`    | パックのブロックで `detector` のキーを持つものが、レッドストーンの電力がオンまたはオフになったときに発生します。フィルター: `detector`、`dimension`、`block`、`biomes`、`caveRegions`                                                                                                                                | `rdpl`、`pos`、`state`、`detector`、`powered`                                                                                                             | いいえ                                   |
| `block_fall_start`   | ブロックが落下し始めたときに発生します                                                                                                                                                                                                                                                                               | `rdpl`、`pos`、`state`、`entity`                                                                                                                          | いいえ                                   |
| `block_fall_end`     | 落下するブロックが着地し、着地地点に置かれたときに発生します。代わりにブロックが壊れた場合は発生しません                                                                                                                                                                                                             | `rdpl`、`pos`、`state`、`entity`                                                                                                                          | いいえ                                   |
| `block_pick`         | クリエイティブのプレイヤーが中ボタンでブロックを選んだときに発生します                                                                                                                                                                                                                                               | `rdpl`、`pos`、`state`、`item`、`player`                                                                                                                  | いいえ                                   |
| `item_consume`       | プレイヤーが食べる、飲むなどのアイテムの使用を終えたときに発生します                                                                                                                                                                                                                                                 | `rdpl`、`player`、`item`、`phase`（`"start"` または `"finish"`）                                                                                          | `start` のときはい                       |
| `item_craft`         | プレイヤーが作業台またはかまどから、クラフトまたは精錬されたアイテムを取り出したときに発生します                                                                                                                                                                                                                     | `rdpl`, `player`, `item`, `source`（`"craft"` または `"smelt"`）                                                                                          | No                                       |
| `item_pickup`        | プレイヤーが落ちているアイテムを拾ったときに発生します                                                                                                                                                                                                                                                               | `rdpl`、`player`、`item`、`phase`（`"before"` または `"after"`）                                                                                          | `before` のときはい                      |
| `item_toss`          | プレイヤーがアイテムを落としたときに発生します                                                                                                                                                                                                                                                                       | `rdpl`、`player`、`item`                                                                                                                                  | はい                                     |
| `block_harvest`      | プレイヤーが右クリックで実った作物を収穫したときに発生します。「右クリックでの収穫」の項を参照                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`（収穫される前の作物）, `player`, `fortune`, `replant`                                                                              | No                                       |
| `trade`              | プレイヤーが村人との取引を完了したときに発生します                                                                                                                                                                                                                                                                   | `rdpl`, `entity`（村人）, `player`, `item`（プレイヤーが受け取ったもの）, `bought`, `boughtSecond`, `sold`（取引のアイテムスタック）                      | No                                       |
| `weight_tier`        | プレイヤーの所持重量がアイテム重量ルールの別の段階に移ったとき、またはどの段階からも外れたときに発生します                                                                                                                                                                                                           | `rdpl`, `player`, `from`, `to`（段階の番号は `0` から数えます。段階がない場合は `-1`）                                                                    | No                                       |
| `structure_place`    | パックの構造物がワールドに書き込まれたときに発生します。構造マップ、ダンジョン、村の区画が対象です。構造物ごとに、その起点を含むチャンクで1回発生し、ワールドの生成中に実行されます                                                                                                                                  | `rdpl`, `pos`（構造物の起点）, `id`（構造物のキー）, `dimension`                                                                                          | No                                       |
| `structure_respawn`  | リスポーンする構造物がリセットされたときに発生します（その `respawn` ルールが実行されました）                                                                                                                                                                                                                        | `rdpl`, `pos`（構造物の起点）, `id`（構造物のキー）, `dimension`                                                                                          | No                                       |
| `raid_start`         | プレイヤーは関係せず、レイドが始まったときに発生します                                                                                                                                                                                                                                                               | `rdpl`, `raid`（レイドのID）, `waves`（波の数）                                                                                                           | No                                       |
| `raid_wave`          | プレイヤーは関係せず、レイドの波が到着したときに発生します                                                                                                                                                                                                                                                           | `rdpl`, `raid`, `wave`（到着した波）, `waves`                                                                                                             | No                                       |
| `raid_end`           | プレイヤーは関係せず、レイドが勝利または敗北で終了したときに発生します                                                                                                                                                                                                                                               | `rdpl`, `raid`, `wave`, `waves`, `won`（勝利の場合は `true`）                                                                                             | No                                       |
| `dialog_pick`        | プレイヤーが返答を選んだときに発生します。`sets`、`runs`、`card`、`loot` の後で、会話が次のノードへ進む前に発生します                                                                                                                                                                                                | `rdpl`, `dialog`, `node`, `reply`（選ばれた番号）, `text`（返答の文）                                                                                     | No                                       |
| `dialog_end`         | 会話が終了したときに発生します。`closes` の関数が実行された後です                                                                                                                                                                                                                                                    | `rdpl`, `dialog`, `node`                                                                                                                                  | No                                       |
| `environment_change` | コマンドまたは季節によって、ディメンションで環境が有効になったり無効になったりしたときに発生します。保存されたワールドを読み込んでも発生しません                                                                                                                                                                     | `rdpl`, `dimension`, `environment`（最初に有効になった環境。なければ空）, `entered` と `left`（名前のリスト）, `pos`（ディメンションのスポーン地点）      | No                                       |
| `dice_roll`          | `/rdplserver game` の出目、または `rolls` を持つアイテムの出目が、そのカードのルールの後に通知されたときに発生します                                                                                                                                                                                                 | `rdpl`, `pos`, `player`（コンソールまたはコマンドブロックの場合はなし）, `what`, `total`                                                                  | No                                       |
| `key_press`          | プレイヤーがパックのキーバインドを押したときに発生します。キーバインドの `runs` が始まった後です。キーバインドの `cooldown` が先に適用されるため、その間の押下では何も発生しません。キーバインドファイルを参照                                                                                                       | `rdpl`、`player`、`keybind`（キーバインドのID）                                                                                                           | いいえ                                   |
| `stage_change`       | プレイヤーにステージが追加されたり、そこから削除されたりしたときに発生します。コマンド、スクリプト、ほかのModによるもので、パックのタグのステージ、またはインストールされている場合はGameStagesに対するものです。実際に変わったときに1回ずつ発生し、プレイヤーがすでに持っているステージを追加しても何も発生しません | `rdpl`、`player`、`stage`（ステージ名）、`change`（`"added"` または `"removed"`）、`added`（追加されたステージでは `true`）                               | いいえ                                   |
| `air_click`          | プレイヤーが何もないところを左クリックしたときに発生します。腕は振られますが、ブロックもエンティティへのヒットもありません。メインハンドに対してだけ発生し、同じティックでエンティティやブロックに当たったとき、サーバーがプレイヤーの到達範囲内でブロックを見つけたとき、観戦者の場合は決して発生しません           | `rdpl`、`player`、`hand`、`button`（`"left"`）                                                                                                            | いいえ                                   |
| `claim_enter`        | プレイヤーがクレームに入ったときに発生します                                                                                                                                                                                                                                                                         | `rdpl`、`player`、`claim`                                                                                                                                 | いいえ                                   |
| `claim_leave`        | プレイヤーがクレームから出たときに発生します                                                                                                                                                                                                                                                                         | `rdpl`、`player`、`claim`                                                                                                                                 | いいえ                                   |
| `claim_denied`       | クレームによってプレイヤーが止められたときに発生します                                                                                                                                                                                                                                                               | `rdpl`、`player`、`claim`                                                                                                                                 | いいえ                                   |
| `zone_denied`        | ゾーンのルールによってプレイヤーが止められたときに発生します。フィルター：`zone`                                                                                                                                                                                                                                     | `rdpl`、`player`、`zone`                                                                                                                                  | いいえ                                   |
| `item_lock_hit`      | アイテムロックによってプレイヤーが止められたときに発生します。フィルター：`lock`                                                                                                                                                                                                                                     | `rdpl`、`player`、`lock`、`item`（ロックされたスタック）                                                                                                  | いいえ                                   |
| `carry_pickup`       | プレイヤーがブロックを拾って運ぶときに発生します                                                                                                                                                                                                                                                                     | `rdpl`、`player`、`item`（ブロック）                                                                                                                      | いいえ                                   |
| `carry_putdown`      | プレイヤーが運んでいるブロックを置いたときに発生します                                                                                                                                                                                                                                                               | `rdpl`、`player`、`item`（ブロック）                                                                                                                      | いいえ                                   |
| `soulbound_keep`     | プレイヤーが魂に結びついたアイテムを保持したときに発生します                                                                                                                                                                                                                                                         | `rdpl`、`player`、`slot`、`item`                                                                                                                          | いいえ                                   |
| `sleep_start`        | プレイヤーが眠りにつくときに発生します                                                                                                                                                                                                                                                                               | `rdpl`、`player`                                                                                                                                          | いいえ                                   |
| `sleep_end`          | プレイヤーが目を覚ますときに発生します                                                                                                                                                                                                                                                                               | `rdpl`、`player`                                                                                                                                          | いいえ                                   |
| `first_join`         | プレイヤーが初めて参加したときに発生します                                                                                                                                                                                                                                                                           | `rdpl`、`player`                                                                                                                                          | いいえ                                   |
| `data_change`        | データの値が変わったときに発生します。フィルター：`data`                                                                                                                                                                                                                                                             | `rdpl`、`player`、`data`                                                                                                                                  | いいえ                                   |
| `gate_spent`         | ゲートが消費されたときに発生します。フィルター：`gate`                                                                                                                                                                                                                                                               | `rdpl`、`player`、`gate`                                                                                                                                  | いいえ                                   |
| `biome_enter`        | プレイヤーがバイオームに入ったときに発生します                                                                                                                                                                                                                                                                       | `rdpl`、`player`、`biome`                                                                                                                                 | いいえ                                   |
| `structure_enter`    | プレイヤーが構造物に入ったときに発生します                                                                                                                                                                                                                                                                           | `rdpl`、`player`、`structure`                                                                                                                             | いいえ                                   |
| `cave_region_enter`  | プレイヤーが洞窟の領域に入ったときに発生します                                                                                                                                                                                                                                                                       | `rdpl`、`player`、`region`                                                                                                                                | いいえ                                   |
| `portway_refused`    | ポートウェイでの移動が拒否されたときに発生します。フィルター：`portway`、`network`                                                                                                                                                                                                                                   | `rdpl`、`player`、`portway`、`network`、`reason`                                                                                                          | いいえ                                   |
| `portway_arrive`     | プレイヤーがポートウェイで到着したときに発生します。フィルター：`portway`、`network`                                                                                                                                                                                                                                 | `rdpl`、`player`、`portway`、`network`、`reason`                                                                                                          | いいえ                                   |
| `turn_start`         | ターンが始まるときに発生します。プレイヤーはいません。フィルター：`group`                                                                                                                                                                                                                                            | `rdpl`、`group`                                                                                                                                           | いいえ                                   |
| `turn_end`           | ターンが終わるときに発生します。プレイヤーはいません。フィルター：`group`                                                                                                                                                                                                                                            | `rdpl`、`group`                                                                                                                                           | いいえ                                   |
| `season_change`      | 季節が変わるときに発生します。プレイヤーはいません                                                                                                                                                                                                                                                                   | `rdpl`、`season`、`from`、`to`                                                                                                                            | いいえ                                   |
| `craft_denied`       | プレイヤーのクラフトが止められたときに発生します                                                                                                                                                                                                                                                                     | `rdpl`、`player`、`rule`、`output`                                                                                                                        | いいえ                                   |

スクリプトの最後の値が文字列 `"cancel"` のとき、表でキャンセルできると示されたイベントはキャンセルされます。`item_consume` と `item_pickup` は例外です。それぞれは2回発生し、`phase` で区別されます。`cancel` または `denyCancels` を持つ項目は `start` または `before` で実行され、ほかのすべての項目は `finish` または `after` で実行されます。そのため、`"cancel"` を返すだけのスクリプトでは、この2つはキャンセルされません。ゾーンのルールやほかのModがすでにイベントをキャンセルしている場合、どのスクリプトもそれを見ません。`entity_despawn` は、倒された場合、チャンクのアンロック、`/kill` では発生しません。

フィルターキーを持つすべてのイベントは、`dimension`、`biomes`、`caveRegions`、`structure`、`season`、`claim` を読みます。プレイヤーやエンティティが関係する場合は、`team` と `rank` も読みます。例外は2つあります：

- `level_tick`、`environment_change`、`season_change` は `dimension` と `season` のみを読みます。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end`、`pack:` で始まるイベントは、何も読みません。

`rank` には、ランク定義のキー、またはキーのリストを指定できます。イベントの対象となるエンティティがそのランクのいずれかを持っていると一致します。名前空間のないキーは、フィルターがあるパックファイルの名前空間を使います。ランクのないエンティティのイベントは、`rank` のフィルターに一致しません。`rdpl.rank(entity)` は、スクリプトにそのキーをテキストで返します。ランクのないエンティティには空の文字列を返します。モブのランクはワールドに参加するときに決まり、`entity_spawn` はその後に実行されるため、`entity_spawn` のスクリプトでも `rdpl.rank(entity)` はすぐに答えを返します。

イベントが読まないフィルターのキーがあると、その項目は飛ばされ、ログには `the <event> event does not read the filter key '<key>', skipping the entry` と出ます。

このイベントについての補足:

- `entity` にはIDと、`#monster`、`#creature`、`#ambient`、`#water_creature`、`#skeleton` の種類を指定できます。
- `loot_drop` では、`entity` は死んだモブ、`item` はそれを倒した相手が持っているアイテムです。`entity_travel` では、`entity` は移動するエンティティです。
- `loot_roll` は、ルートテーブルが抽選されるたびに一度発動します。無効にしたアイテムのドロップが取り除かれた後です。モブの死亡テーブルを含むすべてのルートテーブルで発動するため、モブが死ぬと `loot_drop` と `loot_roll` の両方が発動します。`entity` はそのテーブルが属するモブで、宝箱の場合は空です。`player` はモブを倒した、または宝箱を開けたプレイヤーで、ホッパーやコマンドのように抽選の原因がプレイヤーでない場合は空です。`pos` はモブの位置、なければプレイヤーの位置、それもなければワールドの原点です。
- `table` と `targetType` は1つの値またはリストを取ります。`table` は完全なID（`shrine:chests/vault`）または名前空間を除いたID（`chests/vault`）に一致します。`targetType` は、パスが `chests/` で始まれば `chest`、`blocks/` なら `block`、`entities/` なら `entity`、`gameplay/fishing` なら `fishing`、それ以外のパスは `other` です。
- `loot_roll` のスクリプトは、自分のコマンドが引き起こした抽選では、再び発動しません。
- `player_tick` と `server_tick` は、`every` で別の指定がない限り20ティックごとに実行されます。
- `server_tick` はサーバーに対して1回だけ実行され、オーバーワールドの時計を使います。プレイヤーはいません。
- `detector_change` は、ワールドのティックの終わりに、ブロックの `powered` ブロックステートが変わった後に発生します。`state` は切り替えた後の検出器のブロックステートで、`powered` は新しい値です。プレイヤーがおらず、キャンセルもできないため、`runs` にカードや会話がある場合は、`runsFor` を `everyone`、`dimension`、`claim` のいずれかにする必要があります。電力のそばに置かれた検出器は、すでに持っていた電力では発生しません。

新しく追加されたイベントの種類のいずれかのスクリプトが失敗したり、制限時間を超えたりすると、次の再読み込みまでオフになり、ログには `Script <name> is turned off until the next reload` と出ます。ほかのイベントのスクリプトは実行され続けます。

新しく追加された種類は次のとおりです：

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` はオーバーワールドで、マップのリセットが終わったときに1回発生します。`swept` はリセットで削除されたエンティティの数です。`entity` も `player` もありません。
- `gate_open` は、ゲートがプレイヤーのために開いたときに発生します。カードやコマンドで開いた場合も発生します。`gate` はゲートのキーです。`gate_unlock` は同じ瞬間に発生します。`gate_refused` は、ポータル、ポートウェイ、コンテナのアップグレードからゲートがプレイヤーを押し戻すたびに発生します。
- `portal_lit` と `portal_travel` はポータルブロックを `portal` で指定します。`portway_activate` と `portway_travel` はポートウェイブロックを `portway` で、その `network` を指定します。`portway_travel` は、出発するポートウェイを `from` に（アイテムの場合は空）、移動先のポートウェイを `to` に設定します。`container_open` はコンテナブロックを `container` で指定します。それぞれ `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` のフィルターキーと、自身の名前のキーを読みます。`gate_open`、`gate_unlock`、`gate_refused` は `gate`、`portal`、`portway`、`container` のキーを読みます。値はID、`ember_portal` のようなパスだけの名前、またはそれらのリストです。

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` は、`firework` を持つアイテムのロケットが爆発したときに発生します。`firework` はアイテム名で、`pos` は爆発の位置のブロック座標です。`player` はありません。
- `card_show` は、カードのルールがプレイヤーにカードを見せた後に発生します。`card` はルールのキーです。
- `board_move` は、手が指された後、その手で終わるゲームが閉じられる前に発生します。`from` と `to` は `e2` のようなマス目をテキストで表したものです。`player` は、動かした側を持つ最初のオンラインのプレイヤーで、コンピューターが動かした場合は空です。`board_end` は結果が設定されたときに発生します。`player` はありません。どちらも `pos` をボードの開始位置に置きます。
- `bell_ring` は、パックのベルブロックが鳴る直前にサーバーで発生します。プレイヤーがクリックしたか、発射物が当たったか、レッドストーンで動力を与えられたかは問いません。`pos` と `state` はベルのもので、`player` はクリックしたプレイヤーです。発射物やレッドストーンの場合は空です。`"cancel"` を返すとベルは鳴りません。`dimension` と並んで `block` フィルターも読みます。
- キャンセルされた `projectile_hit` は、発射物を飛ばしたままにします。発射物は削除されず、ダメージも与えず、刺さりもしません。このエントリは、発射物が通過するエンティティやブロックごとに1回実行されます。同じ対象の中でのそれ以降のティックはキャンセルされ、再度実行されません。厚い壁の場合は、発射物が横切るブロックごとに1回実行されます。

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` は、ハートの報酬または損失が与えられ、ハートが適用された後に発生します。`reward` はエントリの `id`、`loss` は損失の場合に `true` です。`player_downed`、`player_revived`、`exposure_level` と同様に、`dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` のフィルターキーを読みます。
- `player_downed` は、ダウンしたプレイヤーのカードのルールの後に発生します。`by` は攻撃を与えたエンティティで、なければ空です。`player_revived` は、チームメイトがプレイヤーを蘇生した後に発生します。`by` は蘇生した相手です。
- `exposure_level` は、プレイヤーの危険への曝露レベルが変わったとき、カードの後に発生します。`hazard` は危険のファイル名、`from` と `to` は古いレベルと新しいレベルです。`0` は曝露していないことを意味します。プレイヤーの参加後の最初の読み取りでは発生しません。
- `round_start` はオーバーワールドで、ラウンドが開始されたときに、`round_start` のカードの前に1回発生します。`round_end` はオーバーワールドで、ラウンドの目標が終了したときに、`round_end` のカードの前に1回発生します。`objective` は目標の名前、`winner` は勝者の表示名で、ラウンドに勝者がいなければ空です。どちらも `entity` や `player` を持たず、フィルターキーも読みません。
- `team_join` と `team_leave` は、オンラインのプレイヤーについて `team_joined` と `team_left` のカードの後に発生します。`team` はチームの名前、`teamName` は表示される名前です。あるチームから別のチームへ移ると、`team_leave` の後に `team_join` が発生します。`intro_done` は、プレイヤーがワールドの導入を終えるたびに、表示ごとに1回発生します。3つすべてが `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` のフィルターキーを読みます。

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` は、何を振ったかを示すすべての出目で発生します。`coin`、`2d6` のような表記、パックのダイス、デッキなどです。`what` はその名前で、表記は `roll` カードのキーが読むとおりに書き出されます。`total` は出目の数です（デッキの場合は、引かれたカードのデッキ内の位置を1から数えたものになります）。プレイヤー、チーム、同点の勝者を選ぶ出目では発生しません。`dimension`、`entity`、`item`、`rank` を読みます。
- `order_done` は作業指示が完了したときに、報酬を受け取るプレイヤーごとに1回ずつ、指示自体の報酬の後に発生します。`sign` は指示の `sign` の単語で、なければ空です。
- `player_logout` はプレイヤーがサーバーから退出したときに発生します。`player_respawn` はプレイヤーがリスポーンしたとき、またはエンドから戻ったときに発生します。
- `player_death` はプレイヤーが死亡したとき、`entity_death` はプレイヤー以外の生きているエンティティが死亡したときに発生します。どちらもドロップの前に発生します。`entity_hurt` と同様に `attacker` と `damageType` を持ちます。`"cancel"` は `entity_death` を止め、そのとき `saveHealth` で、エンティティが残る体力を指定できます。`player_death` には効果がありません。`entity` は死亡したエンティティです。
- `block_interact` は、プレイヤーがブロックを右クリックしたときに、手ごとに1回サーバーで発生します。`state`、`facing`（クリックした面をテキストで表したもの）、`hand` を持ち、`"cancel"` でクリックを止めます。`dimension`、`entity`、`item` と並んで `block` フィルターも読みます。
- `entity_hurt` は `hurt` も受け取ります。`hurt.getAmount()` はダメージで、`hurt.setAmount(value)` はそれを0以上の数値に置き換えます。どちらも防具の前のダメージなので、防具とエンチャントは最終的にエンティティが受けるダメージを減らします。0にすると、その攻撃のダメージは無効になります。
- `loot_drop` は、スクリプトが `"cancel"` を返すと、モブのすべてのドロップを消去します。
- `block_break` は `drops` を受け取ります。これは `drops.clear()`（ブロックのすべてのドロップを削除）と、`drops.add(item, count)`（破壊ごとに最大32個のスタックを追加）を持つオブジェクトです。ブロックがアイテムをドロップし、破壊がキャンセルされていない場合にのみ、ドロップを変更します。

`loot_drop` の `drops` は、モブがドロップするものの一覧です。`drops.size()` はその数を数え、`drops.stack(index)` は指定の位置にあるアイテムスタックを返し、`drops.remove(index)` は1つを取り除き、`drops.clear()` はすべて取り除き、`drops.add(item, count)` はモブが死んだ場所に現れるスタックを追加します。スクリプトは1回の死亡につき最大32スタックまで追加できます。それ以上追加すると、スクリプトは `A loot_drop script can add at most 32 stacks` で止まります。不明なアイテムや個数が1未満の場合は `Unknown item` で止まります。どちらもほかのスクリプトエラーと同じです。

`loot_roll` の `drops` は、ルートテーブルが抽選した一覧で、`loot_drop` と同じメソッドを持ちます。32スタックの上限は抽選ごとで、超えた場合のエラーは `A loot_roll script can add at most 32 stacks` と表示されます。

`mod_event` を使うと、スクリプトは別のModのイベント、またはゲーム自身のイベントを、クラス名で聞き取れます。クラスを `class` に完全なクラス名で書いてください。次の場合、項目は無視され、ログにその旨が出ます。

- `class` がない場合: `a mod_event needs a class`
- そのクラスが存在しない場合: `the class <name> was not found`
- 聞き取れるイベントのクラスでない場合: `the class <name> is not a Forge event`
- `bus` が既知のバスでない場合: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`
- クラスが抽象的で `subclasses` が `true` でない場合: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`

Forge は、ほとんどのイベントをデフォルトの `forge` バスで発行します。`net.minecraftforge.event.terraingen` 以下の一部のワールド生成イベントは、それぞれ独自のバスで発行されます。`terrain_gen` バスで発行されるのは `InitNoiseGensEvent`、`InitMapGenEvent`、`PopulateChunkEvent$Populate`、`DecorateBiomeEvent$Decorate`、`SaplingGrowTreeEvent`、`WorldTypeEvent$BiomeSize`、`WorldTypeEvent$InitBiomeGens`、`BiomeEvent$GetVillageBlockID`、`BiomeEvent$CreateDecorator` です。`ore_gen` バスで発行されるのは `OreGenEvent$Pre`、`OreGenEvent$Post`、`OreGenEvent$GenerateMinable` です。`PopulateChunkEvent$Pre` や `DecorateBiomeEvent$Post` など、同じパッケージのほかのイベントは `forge` のままです。発行されるバスが `bus` と異なる項目も残され、ログには `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"` という警告が出ます。残されたすべての項目は `mod_event hears <name> on the <bus> bus` というログの行を出すので、ログを見ると各項目が何を聞き取っているかが分かります。

`subclasses` が `true` でない限り、対象になるのは指定した正確なクラスだけです。`true` の場合、`class` を継承するどのクラスのイベントでも、スクリプトは実行されます。そのときのログの行は `, and every event that extends it` で終わります。スクリプトはサーバーのスレッドでのみ実行され、イベントのエンティティがいるワールド、またはイベントがワールドを持つ場合はそのワールドで動きます。どちらもないイベントはオーバーワールドで実行されます。スクリプト自身が引き起こした同じクラスのイベントでは、再び実行されません。スクリプトが受け取るのは `rdpl`、`event`（イベントのオブジェクト）、`player`（イベントが関係するプレイヤー。なければ `null`）です。アンビルの更新（`net.minecraftforge.event.AnvilUpdateEvent`）の場合、`player` はアンビルを使っているプレイヤーで、スクリプトはそのプレイヤーのディメンションで実行されます。エンチャントのレベルのイベント（`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`）の場合、スクリプトはテーブルのディメンションで実行され、`pos` はテーブル、`player` はテーブルから8ブロック以内にいる最も近いプレイヤー（いなければ `null`）です。`mod_event` の `filter` は `dimension` と、イベントの対象となるエンティティの `rank` を取ります。`every` とほかのキーは、どのイベントでも同じように働きます。`"cancel"` の結果は、キャンセルできるイベントの場合にそのイベントをキャンセルします。

#### ローダーのバス以外のフック

mod の中には独自のイベントバスを持ち、Forge には発行しないものがあります。`class` の代わりに `hook` を持つ `mod_event` の項目は、その mod が用意しているメソッドを通して、そのバスにリスナーを1つ登録します。そして mod がリスナーを呼ぶたびにスクリプトを実行します。

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| キー     | 必須   | 値       | 内容                                                                                                                                                                               |
| -------- | ------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | はい   | テキスト | メソッドを持つクラス、または `field` を持つクラスの完全な名前                                                                                                                      |
| `field`  | いいえ | テキスト | `class` の静的フィールドで、その値がメソッドを呼び出す対象のオブジェクトです。メソッドが静的であれば省きます                                                                       |
| `method` | はい   | テキスト | リスナーを受け取るメソッドです。引数はちょうど1つで、その引数の型はインターフェースでなければなりません。複数のオーバーロードがあるときは `register(Type)` のように1つを指定します |

項目は `hook` と `class` のどちらか一方だけを持ち、両方は指定できません。`hook` が読まれるのは `mod_event` の項目だけです。`every`、`dimension` と `rank` を使う `filter`、そのほかのキーは、どの `mod_event` とも同じように働きます。スクリプトが受け取るのは `args`（mod がリスナーに渡した引数のリスト）と `rdpl` です。引数のどれかがプレイヤーであれば `player` も受け取ります。`"cancel"` の結果は、リスナーのメソッドが真偽値を返す場合にだけ mod へ返されます。

mod がサーバーのスレッドでリスナーを呼ぶと、スクリプトはすぐに実行されます。クライアントのメインスレッドからの呼び出しは捨てられます。サーバーの稼働中にそれ以外のスレッドから呼ばれた場合は、256件まで待ち行列に入り、次のサーバーティックで実行されます。mod にはその時点でゼロの値が返されます。待ち行列がいっぱいになると、新しい呼び出しは捨てられます。サーバーが動いていなければ、呼び出しは捨てられます。

サーバーが始まる前にまだ読み込まれていないクラス、または値のないフィールドはエラーではありません。その項目は待機し、サーバーが始まったあとにもう一度試されます。サーバーが始まったあとの再読み込みでは、同じ場合はすぐに拒否されます。再読み込みで、すでにリスナーを持つフックに2つ目のリスナーが登録されることはありません。

| 場合                                   | ログの行                                                                                                              |
| -------------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| サーバーが始まる前に準備ができていない | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                               |
| リスナーの登録（初回のみ）             | `<id>: mod_event hook registered one listener through <key>`                                                          |
| 項目の読み込み（読み込みのたび）       | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                          |
| クラスが見つからない                   | `<id>: hook class <class> was not found, ignoring it`                                                                 |
| フィールドが見つからない               | `<id>: hook field <field> was not found in <class>, ignoring it`                                                      |
| フィールドが読めない                   | `<id>: hook field <field> could not be read: <error>, ignoring it`                                                    |
| フィールドに値がない                   | `<id>: hook field <field> of <class> has no value, ignoring it`                                                       |
| メソッドが見つからない                 | `<id>: hook method <method> was not found in <class>, ignoring it`                                                    |
| オーバーロードが複数ある               | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`                    |
| 静的ではなく、フィールドもない         | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                                   |
| 引数の数が違う                         | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                               |
| 引数の型がインターフェースではない     | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                           |
| mod の呼び出しが失敗した               | `<id>: the mod_event hook call <key> failed: <error>`                                                                 |
| mod_event 以外の種類に `hook` がある   | `<id>: hook is only read for a mod_event, ignoring the entry`                                                         |
| `hook` と `class` が両方ある           | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                                    |
| `class` または `method` がない         | `<id>: a hook needs a class and a method, ignoring it`                                                                |
| 待ち行列がいっぱい                     | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`。連続する呼び出しごとに1回 |

これらの行で `<id>` はパックの名前空間と項目のファイル、`<key>` はクラス、フィールドがあればそのフィールド、そして `class.field#method` の形で書いたメソッドです。例は `mymod.api.MyBus.INSTANCE#register` です。

#### クライアントからのメッセージ

クライアントのスクリプトは、`rdpl.send(name, values)` でサーバーにメッセージを送ります。名前が `pack:<name>` で `"from": "client"` を持つスクリプトイベントの項目が、それを受け取ります。サーバーは、項目が受け付けるものだけを聞き取ります。

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

クライアントでは `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` で送信します。名前は小文字の `<namespace>:<path>` で、項目の `event` は `pack:` とその名前です。

| キー      | 必須                      | 値                       | 既定     | 内容                                                                                                                                                                                                                                                                                                                                                           |
| --------- | ------------------------- | ------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | いいえ                    | `server` または `client` | `server` | `client` にすると、項目はクライアントからのメッセージだけを受け取ります。サーバースクリプトが出す `pack:` イベントは届きません。`pack:` イベントの場合にだけ読まれます。ほかの値はログに記録され、項目は無視されます                                                                                                                                           |
| `accepts` | `from` が `client` の場合 | オブジェクト             | なし     | メッセージが持ってよい値で、名前ごとに1つの規則です。リストは許可されたテキストまたは数値です。`{ "min": 1, "max": 5 }` はその範囲の数値です。`{ "length": 40 }` は、その文字数以下のテキストです。指定したすべての値がなければならず、ほかの値があればメッセージ全体を捨てます。`from` が `client` の項目についてのみ読まれ、それがなければ項目は無視されます |
| `every`   | いいえ                    | 整数（ティック）         | `1`      | `from` が `client` の項目では、1人のプレイヤーからその名前のメッセージを受け取る最短の間隔です。それより早いメッセージは、ログに残さず捨てられます                                                                                                                                                                                                             |

項目のスクリプトは、メッセージを送ったプレイヤーのためにサーバーで実行されます。受け取るのは `rdpl`、`player`、`pos`（プレイヤーが立っているブロック）、そして検査済みの値を持つオブジェクト `message` です。それらが別の名前に広げられることはないので、クライアントが `rdpl` や `player` を上書きすることはできません。項目の `runs`、`when`、`cancel`、`deny` は、どの項目とも同じように働きます。

メッセージは、2048バイト以下のJSONで、テキスト、数値、`true` または `false` だけからなる平らなオブジェクトです。名前は96文字以下です。`rdpl.send` は、不正な名前、入れ子の値、または長すぎるテキストを、スクリプトのエラーとして拒否し、何も送りません。サーバーは、一致する項目がないメッセージ、`accepts` の規則を通らないメッセージ、または形式が不正か大きすぎるメッセージを捨てます。捨てたことは、次の再読み込みまで名前と理由ごとに一度だけ記録されます。

`Client message '<name>' from <player> dropped: <reason>`

理由は `no entry`、`not accepted`、`malformed` のいずれかです。未知の `from` を持つ項目、`accepts` のない `from` `client` の項目、`pack:` でない名前の項目、または `from` が `client` でない項目に `accepts` がある場合は、ログに記録されて無視されます。`accepts` の不正な規則も、その項目を無視させます。

### キーバインドファイル

`<namespace>/keybinds/*.json`（RDPLクライアント）

ファイル名は任意で、読まれるのはフォルダーだけです。複数のファイルは重ねて読み込まれます。各ファイルは1つのキーを宣言します。クライアントは、そのキーを `category` のグループの下で操作設定画面に追加します。

```json
{ "key": "key.keyboard.g", "name": "ギルドの掲示板を開く", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

プレイヤーがキーを押すと、クライアントはキーバインドのIDだけをサーバーに送ります。サーバーは、プレイヤーがいれば、そのプレイヤーについて `runs` を開始し、そのキーバインドの `key_press` のスクリプト項目があれば実行します。どちらも `cooldown` を待ちます。`cooldown` はティック単位で、クライアントとサーバーの両方で確認されます。クライアントは宣言されたどのキーが押されたかを伝えるだけなので、キーバインドにクライアントのスクリプトや許可値の一覧は要りません。

キーバインドのIDは、名前空間とファイル名（`.json` を除く）で、例えば `mypack:board` です。`key_press` の項目は `keybind` フィルターキーでそれを指定します。

`command` は、バニラのクライアントにパックのコマンドで同じ動作を与えます。そのコマンドを実行すると、キーを押したときと同じ動作になり、同じ `cooldown`、同じ関数、同じ `key_press` の項目が使われます。

キーバインドはRDPLクライアントの機能で、テクスチャーと同じく、バニラのクライアントにはそのキーは付きません。1.12.2では、リソースの再読み込みで追加されたキーバインドは再起動なしで現れます。

| キー       | 必須   | 値               | デフォルト | 役割                                                                                                                                                                                                                                        |
| ---------- | ------ | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | はい   | キー名           | なし       | `key.keyboard.g` のような、ゲームが認識するキーです。不明な名前はログに記録され、キーは登録されません                                                                                                                                       |
| `name`     | はい   | テキスト         | なし       | 操作設定画面の表示名です。`key.mypack.board` のような言語キーは翻訳されて表示され、そのままのテキストは書かれたとおりに表示されます。コロンを含む名前、または他のキーバインドがすでに使っている名前はログに記録され、ファイルは無視されます |
| `category` | いいえ | テキスト         | `RDPL`     | 操作設定画面でキーが入るグループです                                                                                                                                                                                                        |
| `runs`     | いいえ | テキスト         | なし       | 押されたときに、プレイヤーについて開始されます。スクリプトイベントの `runs` と同じ形で、関数、`card:<id>`、`dialog:<id>`、`command:<line>` のいずれかを書きます                                                                             |
| `cooldown` | いいえ | 整数（ティック） | `0`        | 同じキーを2回押すあいだの最短時間です。`0` より小さい値は `0` として扱われます                                                                                                                                                              |
| `command`  | いいえ | 小文字の名前     | なし       | この動作を表すパックのコマンド名です。小文字、数字、アンダースコアで書きます。`runs` が関数である必要があります。そうでなければコマンドはログに記録されて捨てられ、キーバインド自体は動きます                                               |
| `when`     | いいえ | オブジェクト     | なし       | ダイアログの `when` と同じく、ほかのすべてのファイルが受け取る条件です。押下が送られる前にクライアントで確認されます。真となる結果を返す `script` または `scriptFile` も受け取ります                                                        |
| `requires` | いいえ | 文字列のリスト   | なし       | 存在しなければならないModのID、パックの名前空間、または `config:` の選択肢です。どの定義でも同じ書き方です                                                                                                                                  |

`key` または `name` がないファイルはログに記録されて無視されます。

`when`、または偽となる結果を返す `script` は、押下が送られる前にクライアントで確認され、満たされない場合は何も送られません。サーバーのみのキーを持つ `when` があると、ファイル全体が無視されます。既定のキーまたはカテゴリを変えて再読み込みしても、プレイヤー自身の再割り当ては保たれます。名前を変えた、または削除したキーバインドは一覧に残りますが、再起動するまで何もしません。`name` が重複している場合はエラーになり、拒否されます。

### Mod名のファイル

`<namespace>/mod_names/*.json`（RDPLクライアント）

ファイル名は任意で、読まれるのはフォルダーだけです。複数のファイルは重ねて読み込まれます。各ファイルは、読み込まれた1つのModの名前を変えます。対象は Forge のModリストの項目と、JEI や HWYLA がアイテムのツールチップに表示するMod名の行で、後者も同じ名前を読みます。

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| キー          | 必須         | 値             | デフォルト | 役割                                                                                                       |
| ------------- | ------------ | -------------- | ---------- | ---------------------------------------------------------------------------------------------------------- |
| `mod`         | はい         | Mod ID         | なし       | 名前を変えるModです。`mod` がないファイルはログに記録されて無視されます                                    |
| `name`        | 2つのうち1つ | テキスト       | なし       | Modの新しい名前です                                                                                        |
| `description` | 2つのうち1つ | テキスト       | なし       | Modリストでの新しい説明です                                                                                |
| `requires`    | いいえ       | 文字列のリスト | なし       | 存在しなければならないModのID、パックの名前空間、または `config:` の選択肢です。どの定義でも同じ書き方です |

ファイルには `name` と `description` の少なくとも一方が必要です。読み込まれていないModは、ログに記録されて無視されます。同じModを2つのファイルが指定した場合は、後のファイルが前のものを置き換えます。Mod名のファイルはRDPLクライアントの機能なので、サーバー設定の `vanillaClients` オプションがオンのときは無効です。

### HUDファイル

`<namespace>/hud/*.json`（RDPLクライアント）

ファイル名は任意で、読まれるのはフォルダーだけです。複数のファイルは重ねて読み込まれます。各ファイルは、ゲーム内のHUDにパーツの1行を描きます。クライアントはサーバーが送る同期値から描くので、同期値を設定するサーバーのスクリプトがバーを動かします。パーツの種類が `script` でない限り、このためにクライアント側で実行されるスクリプトはありません（[HUDスクリプト](#hudスクリプト)を参照）。

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

パーツは1行に左から右へ、小さな間隔をあけて並びます。`line` は行の中で場所を取りません。各パーツの `x` と `y` は、その場所からの移動量です。ファイルの `offset` は、行全体をアンカーから動かします。使えないパーツはログに記録されて飛ばされ、使えるパーツがないファイルはログに記録されて無視されます。

`value` と `max` では、値全体が `{name}` になっているとき、その名前の同期された数値を読みます。`text` では、`{name}` が同期値に置き換えられ、`{name|fallback}` は値が設定されていない間にフォールバックを表示します。

4つの値が組み込まれていて、パーツは `value`、`max`、`text` でその名前を同期値と同じように読みます。ファイルの `show` の確認はこれらを見ません：

| 名前            | 値                                                                                                              |
| --------------- | --------------------------------------------------------------------------------------------------------------- |
| `weight`        | 重さのルールに基づく所持重量で、重さのバーが数えるとおりの値です                                                |
| `weight_max`    | プレイヤーの重さの上限です。ボーナスを含みます                                                                  |
| `season`        | 現在の季節の名前を、テキストとして表します                                                                      |
| `day`           | ワールドの日数です                                                                                              |
| `hunger`        | プレイヤーの満腹度で、0 から 20 までです                                                                        |
| `screen_width`  | 画面の幅（GUIスケールのピクセル単位）                                                                           |
| `screen_height` | 画面の高さ（GUIスケールのピクセル単位）                                                                         |
| `mouse_x`       | マウスの横方向の位置（GUIスケールのピクセル単位）。画面が開いていないときは画面の中央を読みます                 |
| `mouse_y`       | マウスの縦方向の位置（GUIスケールのピクセル単位、上から数えます）。画面が開いていないときは画面の中央を読みます |

同じ名前の同期値は決して表示されず、組み込みのものが優先されます。

ファイルのキー:

| キー       | 必須   | 値                                                                                                 | デフォルト | 役割                                                                                           |
| ---------- | ------ | -------------------------------------------------------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------- |
| `requires` | いいえ | 文字列のリスト                                                                                     | なし       | 存在しなければならないModのID、パックの名前空間、または `config:` の選択肢です                 |
| `anchor`   | いいえ | `top_left`、`top`、`top_right`、`left`、`center`、`right`、`bottom_left`、`bottom`、`bottom_right` | `top_left` | 行が画面のどこに置かれるかです。ほかの値はログに記録され、ファイルは無視されます               |
| `offset`   | いいえ | `[x, y]`（2つの整数）                                                                              | `[0, 0]`   | アンカーから行を動かします（ピクセル単位）。ほかの個数はログに記録され、ファイルは無視されます |
| `show`     | いいえ | オブジェクト                                                                                       | 常に表示   | 行をいつ表示するかで、下の表示キーで指定します                                                 |
| `parts`    | はい   | オブジェクトのリスト                                                                               | なし       | パーツで、左から右に描かれます。下のパーツのキーを参照                                         |

`show` がなければ行は常に表示され、描かれるたびにすべてのキーが確認されます:

| キー       | 必須   | 値                                  | デフォルト | 役割                                                                                                                                                                           |
| ---------- | ------ | ----------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `synced`   | いいえ | 同期値の名前                        | なし       | 下のキーが確認する同期値です。`synced` がなければ、下のキーは何も確認しません                                                                                                  |
| `is`       | いいえ | テキスト、数値、または true/false   | なし       | `synced` と使うと、値がこれと等しくなければなりません                                                                                                                          |
| `isNot`    | いいえ | テキスト、数値、または true/false   | なし       | `synced` と使うと、値がこれと等しくてはいけません                                                                                                                              |
| `atLeast`  | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これ以上でなければなりません                                                                                                                    |
| `atMost`   | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これ以下でなければなりません                                                                                                                    |
| `above`    | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これを超えていなければなりません                                                                                                                |
| `below`    | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これ未満でなければなりません                                                                                                                    |
| `set`      | いいえ | 真偽値                              | `true`     | `synced` と使うと、`true` は値が設定されていること（デフォルト値によるものも含む）を求めます。`false` は、値が設定されていない間だけ行を表示します                             |
| `data`     | いいえ | 1つの確認、またはそのリスト         | なし       | 同期データの節のとおりの確認で、すべてが成り立つ必要があります                                                                                                                 |
| `stage`    | いいえ | ステージ名、またはリスト            | なし       | クライアントがリストのすべてのステージを持っている間だけ表示します                                                                                                             |
| `notStage` | いいえ | ステージ名、またはリスト            | なし       | クライアントがリストのどれかのステージを持っている間は非表示です                                                                                                               |
| `holds`    | いいえ | アイテムID、`#` のタグ、または `*`  | なし       | メインハンドまたはオフハンドが一致するアイテムを持っている間だけ表示します                                                                                                     |
| `screen`   | いいえ | `none`、`any`、または画面のクラス名 | any        | `none` は画面が開いていないときだけ表示し、`any` は画面が開いているときだけ表示します。`GuiInventory` のようなクラス名は、その画面に一致します（大文字と小文字は区別しません） |
| `when`     | いいえ | オブジェクト                        | なし       | [クライアントイベント](#クライアントイベント)と同じ条件です。サーバーのみのキーはエラーを1つ記録して無視され、ほかのキーは引き続き有効です                                     |

パーツのキー。どのパーツも `type`（必須）、`x`、`y`（整数、デフォルト値は `0`）、`alpha`（0から1、デフォルト値は `1`）を持ちます:

| キー        | 使うもの                          | 値                                                                                  | デフォルト                                                        | 役割                                                                                                                      |
| ----------- | --------------------------------- | ----------------------------------------------------------------------------------- | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `type`      | すべてのパーツ                    | `text`、`icon`、`bar`、`item`、`rectangle`、`gradient`、`line`、`script` のいずれか | なし                                                              | 描くパーツです。ほかの値はログに記録され、パーツは飛ばされます。`script` パーツは `script` または `scriptFile` も取ります |
| `text`      | `text`                            | `{name}` または `{name\|fallback}` を含むテキスト                                   | 空                                                                | 描かれるテキストです。幅はテキストから測られます                                                                          |
| `texture`   | `icon` は必須、`rectangle` は任意 | テクスチャーのパス（`namespace:path`）                                              | なし                                                              | 描かれる画像です。テクスチャーのないアイコンはログに記録されて飛ばされます。指定のある矩形は、色の代わりに画像を描きます  |
| `item`      | `item` は必須                     | アイテムID                                                                          | なし                                                              | 描かれるアイテムです。アイテムのないものはログに記録されて飛ばされます                                                    |
| `value`     | `bar`                             | 数値、または同期された数値を指す `{name}`                                           | `0`                                                               | `max` に対して、バーがどれくらい満ちているかです                                                                          |
| `max`       | `bar`                             | 数値、または同期された数値を指す `{name}`                                           | `100`                                                             | バーを満たす値です                                                                                                        |
| `color`     | `bar`、`rectangle`、`line`        | 16進数の色                                                                          | `#FFFFFF`                                                         | バーの塗りつぶし、矩形の色、または線の色です                                                                              |
| `back`      | `bar`                             | 16進数の色                                                                          | `#000000`                                                         | バーの後ろの背景です                                                                                                      |
| `from`      | `gradient`                        | 16進数の色                                                                          | `#FFFFFF`                                                         | グラデーションの始点の色です                                                                                              |
| `to`        | `gradient`、`line` は必須         | グラデーションは16進数の色、線は `[x, y]`                                           | グラデーションは `#000000`                                        | 線では終点で、パーツの場所からの相対位置です                                                                              |
| `direction` | `gradient`                        | `vertical` または `horizontal`                                                      | `vertical`                                                        | グラデーションの向きです。ほかの値は `vertical` として扱われます                                                          |
| `width`     | テキスト以外のすべて              | 整数のピクセル数                                                                    | bar は `80`、icon・item・rectangle・gradient は `16`、line は `1` | パーツの幅です                                                                                                            |
| `height`    | テキストと線以外のすべて          | 整数のピクセル数                                                                    | bar は `8`、ほかは `16`                                           | パーツの高さです                                                                                                          |

16進数の色は、定義のほかの場所と同じ形で、先頭の `#` の有無のどちらでも書けます。

### クライアントイベント

`assets/<namespace>/scripts/client/*.json`（RDPLクライアント）

ファイル名は任意で、読まれるのはフォルダーだけです。複数のファイルは重ねて読み込まれます。クライアントイベントはクライアント上で実行されます。各項目はイベントの種類と、少なくとも1つの動作を指定します。動作は、HUDの要素の表示または非表示、音を鳴らす、デバッグの行を加える、ブロックの強調色を設定する、スクリプトを実行する、のいずれかです。どの動作もない項目はログに記録されて無視されます。クライアントイベントはサーバーに何も送らず、`runs` も `cooldown` もありません。押下にはキーバインドを使い、メッセージにはクライアントのスクリプトの `rdpl.send` を使います。

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| 種類              | 発生するタイミング                                                                                                                        |
| ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | ゲームの開始後、最初のクライアントティックに1回だけ発生します。プレイヤーがいないため、`when` のある項目は実行されません                  |
| `client_login`    | クライアントがワールドに参加するたびに発生します                                                                                          |
| `client_logout`   | クライアントがワールドを離れるときに発生します。プレイヤーがいないため、`when` のある項目は実行されません                                 |
| `client_tick`     | プレイヤーについて、`every` クライアントティックごとに発生します。`every` のデフォルト値は `20` で、`1` 以上である必要があります          |
| `debug_text`      | F3画面が組み立てられるたびに、デバッグ情報が表示されている間に発生します。その `line` は左に加えられ、`side` を指定すると右に加えられます |
| `block_highlight` | ブロックの輪郭が描かれようとするたびに発生します。項目は、バニラの輪郭の代わりに、その `color` と `alpha` で箱を描きます                  |
| `tooltip`         | アイテムのツールチップが組み立てられるたびに、パックのツールチップの行の後に発生します。そのスクリプトだけが実行されます                  |
| `screen_open`     | 画面が開く前に発生します。画面が閉じるときには発生しません。`"cancel"` を指定すると、画面が開くのを止めます                               |
| `key_press`       | キーバインドファイルのキーが押されたときに、サーバーが受け取るのと同じ形で発生します。項目は `key` でキーバインドを指定します             |
| `client_event`    | プレイヤーがいる間に、クライアントで `class` のクラスのForgeイベントが発行されると発生します                                              |

`hud_draw` は独自の種類ではなく、HUDファイルのスクリプトパーツです。[HUDスクリプト](#hudスクリプト)を参照してください。`screen_close` は読み込み時に `not available on this version yet` で拒否されます。

クライアントイベントは、`dimension` のある `filter` を取ります。`tooltip` では `item` と `food`、`block_highlight` では `block`、`item`、`food` も取ります。`every` は `client_tick` のときだけ数えられ、ほかの種類では記録されて無視されます。

クライアントイベントのキー:

| キー         | 必須                    | 値                                                      | デフォルト | 役割                                                                                                                                       |
| ------------ | ----------------------- | ------------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | いいえ                  | 文字列のリスト                                          | なし       | 存在しなければならないModのID、パックの名前空間、または `config:` の選択肢です                                                             |
| `event`      | はい                    | 上の10の種類のいずれか                                  | なし       | イベントの種類です。不明な種類、または種類がない場合はログに記録され、項目は無視されます                                                   |
| `every`      | いいえ                  | 整数（ティック）、1以上                                 | `20`       | 実行される間隔（クライアントティック）で、`client_tick` のみに使います                                                                     |
| `filter`     | いいえ                  | オブジェクト                                            | すべて     | 上のフィルターキーです                                                                                                                     |
| `when`       | いいえ                  | オブジェクト                                            | なし       | クライアントが確認できる条件です。読めないキーがあると項目は拒否され、ログにそのキーが書かれます（下を参照）                               |
| `show`       | いいえ                  | HUDファイルのIDのリスト                                 | なし       | `mypack:mana` のような、これらのHUD要素をもう一度表示します                                                                                |
| `hide`       | いいえ                  | HUDファイルのIDのリスト                                 | なし       | 同じIDの `show` が実行されるまで、これらのHUD要素を隠します                                                                                |
| `sound`      | いいえ                  | サウンドイベントのID                                    | なし       | このサウンドを鳴らします。登録されていないIDはログに一度記録され、何も鳴りません                                                           |
| `volume`     | いいえ                  | 数値                                                    | `1.0`      | サウンドの音量です                                                                                                                         |
| `pitch`      | いいえ                  | 数値                                                    | `1.0`      | サウンドの音程です                                                                                                                         |
| `line`       | `debug_text` では必須   | `{name}` のプレースホルダーを含むテキスト               | なし       | 追加されるF3の行です。`debug_text` のみで使え、そこでは必須です                                                                            |
| `side`       | いいえ                  | `left` または `right`                                   | `left`     | 行が入るF3の列です。`debug_text` のみです                                                                                                  |
| `color`      | いいえ                  | 16進数の色                                              | `#000000`  | 箱の色です。`block_highlight` のみです                                                                                                     |
| `alpha`      | いいえ                  | 0から1の数値                                            | `0.4`      | 箱の不透明度です。`block_highlight` のみです                                                                                               |
| `script`     | いいえ                  | テキスト                                                | なし       | 実行するインラインのJavaScriptです。[クライアントスクリプト](#クライアントスクリプト)を参照してください。`scriptFile` と一緒には使えません |
| `scriptFile` | いいえ                  | パス                                                    | なし       | 同じ名前空間の `scripts/` 以下のパスで、`.js` で終わるものです                                                                             |
| `key`        | `key_press` では必須    | キーバインドのID                                        | なし       | 項目が聞き取るキーバインドです。例: `mypack:board`。`key_press` のみです                                                                   |
| `class`      | `client_event` では必須 | テキスト                                                | なし       | 聞き取るイベントクラスの完全な名前で、`mod_event` と同じように書きます。`client_event` のみです                                            |
| `priority`   | いいえ                  | `highest`、`high`、`normal`、`low`、`lowest` のいずれか | `low`      | イベントを待ち受ける優先度です。`client_event` のみ                                                                                        |
| `bus`        | いいえ                  | `forge`、`terrain_gen`、`ore_gen` のいずれか            | `forge`    | クラスが発行されるイベントバスです。`client_event` のみです                                                                                |
| `subclasses` | いいえ                  | 真偽値                                                  | `false`    | `true` にすると、`class` を継承するすべてのイベントクラスについても項目が実行されます。`client_event` のみです                             |

クライアントは、`biomes`、`dimension`、時計のキー、`season`、`environments`、`advancement`、`gameMode`、`worn`、`holds`、`data`、ステージのタグ、`team`、`notTeam`、`anyTeam`、`dietAtLeast` を確認できます。`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`、そして `scoreAtLeast`、`luckAtLeast`、`luckAtMost` を伴う `objective` は確認できません。これらを使う項目はエラーとともにスキップされます。そのような項目はログに `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry` と記録されます。残りの `when` のキーはサーバーと同じように使います。`script` を持つ `when` も拒否されます。ログには `a client event cannot use a when script, ignoring the entry` と出ます。

#### クライアントスクリプト

`script` または `scriptFile` を持つクライアントの項目は、項目の `filter` と `when` を通った後、イベントが発生するたびにクライアントスレッドでそれを実行します。スクリプトが受け取るのは、クライアントの [rdplオブジェクト](#クライアントのrdplオブジェクト)、`player`（注記のある場合は `null` も可）、そして種類ごとの値です:

| 種類                                                           | スクリプトが追加で受け取るもの                                                                                                                                       | `"cancel"` の結果                                              |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- |
| `client_start`、`client_login`、`client_logout`、`client_tick` | それ以上はありません。`client_start` と `client_logout` にはプレイヤーがいないため、`player` は `null` です                                                          | 項目自身の `show`、`hide`、`sound` を飛ばします                |
| `tooltip`                                                      | `item`（スタック）、`lines`（ツールチップの行のリストで、スクリプトがその場で編集します）、`advanced`（F3+Hがオンのとき `true`）。`filter.item` でアイテムを選びます | なし                                                           |
| `screen_open`                                                  | `screen`（新しい画面の単純なクラス名、たとえば `GuiInventory`）と `title`（コンテナー画面のコンテナーの名前。それ以外では空）                                        | 画面は開かず、後の項目は実行されません                         |
| `key_press`                                                    | `key`（キーバインドのID）                                                                                                                                            | 項目自身の `show`、`hide`、`sound` を飛ばします                |
| `debug_text`                                                   | `left` と `right`。パックがF3の列に加える行のリストです。パック自身の行だけを含み、BetterF3の下でも `line` の行が先に来ます                                          | なし                                                           |
| `block_highlight`                                              | 見ているブロックの `pos` と `state`                                                                                                                                  | 箱を隠します。これがなければ、項目が描くはずだった箱が残ります |
| `client_event`                                                 | `event`（イベントのオブジェクト）。プレイヤーがいない間は項目を飛ばします                                                                                            | キャンセルできる場合はイベントをキャンセルします               |

項目の `show`、`hide`、`sound` を持つスクリプトが先に実行され、`"cancel"` を返さなければ、それらの動作が続きます。

#### HUDスクリプト

種類 `script` のHUDファイルのパーツは、コードで描きます。行の `show` は引き続き描くかどうかを決め、`script` パーツは行の中で場所を取りません。

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

`script` パーツは `script` または `scriptFile` を取ります。`scripts/client` の `hud_draw` 項目は、読み込み時に拒否されます。スクリプトは画面の大きさである `width` と `height`、そして `draw` を受け取ります。`draw` はその実行中だけ働き、その後に使うとスクリプトのエラーになります:

| 呼び出し                                                 | 描くもの                                                                            |
| -------------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | 16進数の色で、その場所にテキストを描きます                                          |
| `draw.bar(x, y, width, height, value, max, color, back)` | `max` に対して `value` まで `color` で満たされたバーを、`back` の背景の上に描きます |
| `draw.icon(texture, x, y, width, height)`                | `namespace:path` のテクスチャーパスの画像                                           |
| `draw.item(item, x, y)`                                  | そのIDのアイテムを16ピクセルで描きます                                              |
| `draw.rect(x, y, width, height, color, alpha)`           | 塗りつぶした矩形です。`alpha` は0から1です                                          |

呼び出しは順番に実行されるので、後のものが前のものの上に描かれます。`x` と `y` は、ファイルの `anchor` からではなく、画面の左上からのピクセル数です。

### レジストリのスクリプト

`<namespace>/scripts/registries/*.json`

ファイル名は自由に決められます。読み込まれるのはフォルダーだけで、複数のファイルは重ねて適用されます。レジストリスクリプトは、ゲームの読み込み中にゲームのレジストリへオブジェクトを追加します。パックだけでは通常できないことです。`content` カテゴリーの `load` がオン、`vanillaClients` がオフである必要があります。ブロックやアイテムと同じです。

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| キー         | 必須         | 値             | デフォルト | 動作                                                                                                       |
| ------------ | ------------ | -------------- | ---------- | ---------------------------------------------------------------------------------------------------------- |
| `requires`   | いいえ       | 文字列のリスト | なし       | 定義のどれでも同じように、存在しなければならない Mod ID、パックの名前空間、または `config:` オプションです |
| `registry`   | はい         | レジストリ名   | なし       | 追加先のレジストリです。Forgeの名前どおりに書きます。例: `minecraft:items` または `minecraft:blocks`       |
| `script`     | どちらか一方 | テキスト       | なし       | 実行するインラインのJavaScript                                                                             |
| `scriptFile` | どちらか一方 | パス           | なし       | 同じ名前空間の `scripts/` 以下のパスで、`.js` で終わるもの                                                 |

スクリプトは、そのレジストリが登録のために開かれたとき、すべてのModが自分の登録を終えた後に一度だけ実行されます。受け取るものは2つです。

- `registry` は1つのメソッド `register(name, object)` を持ち、`object` を `name` で追加します。
- `java(className)` は完全なクラス名で Java クラスを返すので、スクリプトはオブジェクトを作れます。レジストリのスクリプトだけでなく、すべての種類のスクリプトがこれを受け取ります。存在しないクラスは `The class <name> was not found` で失敗します。

ワールドはまだ存在しないので、スクリプトは `rdpl` を受け取りません。

`register` は次の場合に、オブジェクトを登録せずにログに記録します。スクリプトは続行します。

- オブジェクトがそのレジストリの種類でない場合: `is not a <type>, not registering it`
- 名前がパック自身の名前空間にない場合: `is not in the pack namespace <namespace>, not registering it`
- 名前がすでに使われている場合: `is already registered in <registry>, skipping it`
- レジストリ自体がオブジェクトを拒否する場合: `could not be registered`

成功すると、ログに `Script <name> registered <id> in <registry>` と出ます。

項目自体は、次の場合にログに記録され、無視されます。

- `registry` がない場合: `needs a registry`
- スクリプトがない場合: `needs script or scriptFile`
- どのModもそのレジストリを提供しない場合: `no mod provides the registry '<name>', ignoring it`

失敗するか制限時間を超えたレジストリスクリプトは、次の再読み込みまでオフになります。この方法で登録されたオブジェクトは、スクリプトが与えたものだけを持ちます。ブロックやアイテムには、それぞれ独自のモデル、テクスチャー、言語の項目が必要です。

### 定義内のスクリプト

多くの定義は、関数のキーの隣にスクリプトを取ります。スクリプトのキーは毎回同じ4つです。

- `script`: インラインで書く、テキストとしてのスクリプト。
- `scriptFile`: `scripts/` 以下の `.js` ファイルのパス（例: `"scriptFile": "scripts/greet.js"`）。`script` と `scriptFile` のどちらか一方を指定し、両方は指定しないでください。
- `args`: スクリプトが `args` として読む値のオブジェクト。1つのスクリプトを多くの項目で使い回せ、それぞれが独自の値を持てます。
- `include`: 先に実行される `.js` パスのリスト。同じスコープで動くため、その関数はスクリプトから使えます。存在しないファイルは、一度だけ `Script <id> not found` とログに記録されます。

キーは2つの形式で書けます。オブジェクト形式では、関数IDを取るキーは `runs` とスクリプトのキーを持つオブジェクトも取ります。

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

フラット形式では、オブジェクトがすでに関数のキーを持っています。`runs`（ゲートの期限では `function`）と、4つのスクリプトのキーが、同じオブジェクトの中で隣に並びます。

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| 場所                         | キー                                           | 形式         |
| ---------------------------- | ---------------------------------------------- | ------------ |
| 会話                         | `opens`、`closes`                              | オブジェクト |
| 作業指示                     | `wins`                                         | オブジェクト |
| ワールドのテンプレートの設定 | `pregenRuns`、`resetRuns`                      | オブジェクト |
| 襲撃                         | `starts`、`onWave`、`wins`、`loses`            | オブジェクト |
| チーム                       | `leadRuns`                                     | オブジェクト |
| ボードゲームの結果           | `wins`、`loses`、`draws`                       | オブジェクト |
| デッキ、カードごとの項目     | `runs`                                         | オブジェクト |
| 曝露                         | `onClear`、およびレベルの `onEnter`            | オブジェクト |
| 流体の反応                   | `function`                                     | オブジェクト |
| ゾーンのルール               | `enter`、`leave`                               | オブジェクト |
| 花火                         | `detonate`                                     | オブジェクト |
| モブのランクのファイル       | `runs`                                         | フラット     |
| ダメージのルールのファイル   | `runs`                                         | フラット     |
| スポーン入れ替えのファイル   | `runs`                                         | フラット     |
| スケジュールのファイル       | `runs`                                         | フラット     |
| 食べ物のバリエーションの段階 | `runs`                                         | フラット     |
| エンティティのフェーズの項目 | `runs` と `leaveRuns`（両方に1つのスクリプト） | フラット     |
| カード                       | `runs`                                         | フラット     |
| 会話の返答                   | `runs`                                         | フラット     |
| ブロックのドロップのルール   | `runs`                                         | フラット     |
| モブのドロップの項目         | `runs`                                         | フラット     |
| ゲートの期限                 | `onExpire` の中の `function`                   | フラット     |
| パックのコマンド             | `runs`                                         | フラット     |

関数とスクリプトの両方を指定すると、関数が先に実行され、その後にスクリプトが実行されます。例外はカード、会話の返答、ゲートの期限です。そこでは、スクリプトが先に実行され、`"cancel"` を返すと関数は実行されません。

カードの `when`、ゲート、ゾーン、クラフトのルール、会話の開始または返答、ブロックのドロップ、モブのドロップ、プレイヤーのルートの `when` も、JSON のキーと並べて `script` の項目を取ります。スクリプトは true か false を返し、true を返したときだけ条件が成り立ちます。モブのドロップでは、`when` はモブを判定し、スクリプトはそれを `entity` として見ます。

`"cancel"` を返すスクリプトは、そのトリガーでイベントを取り消せる場合にそのイベントを取り消します。ダメージのルール（ダメージなし）、ゲートの期限（その滞在のあいだプレイヤーはとどまる）、カード、会話の返答（拒否され、ノードは描き直されます）、ブロックまたはモブのドロップのスクリプト（ドロップは消去されます）、そしてクラフトのルール（クラフトは拒否されます）です。

失敗したスクリプトは何も変更しないものとして扱われ、壊れたスクリプトがその周囲の定義を壊すことはありません。失敗するたびに、スクリプトのスタックトレースとともにエラーがログに記録されます。その上限はModのコンフィグの `errorLogLimit` で、それを超えると、次の再読み込みまでスクリプトのエラーは記録されません。再読み込みでは、`memory`、スケジュールされた関数、コンパイル済みのスクリプトがまとめて消去されます。

### スクリプトファイルの置き場所

スクリプトに関するものはすべて、パックの `scripts/` フォルダーの下に置きます。イベントの項目は `scripts/events/` に入れます。`.js` ファイルは `scripts/` の下のどこにでも置けて、`scriptFile` でパック内のパスを指定します。つまり `"scriptFile": "scripts/trophy_altar.js"` は `<namespace>/scripts/trophy_altar.js` を読みます。アイテムも同じように、`script` または `scriptFile` で名前を指定します（[アイテム](03-blocks-and-items-2.md#アイテム)を参照）。

アイテムのスクリプトは、プレイヤーがそのアイテムで右クリックすると、サーバーで実行されます。受け取るのは `rdpl`、`item`（クリックした手にあるスタック）、`hand`（文字列 `MAIN_HAND` または `OFF_HAND`）、`player`、`pos`（クリックしたブロック。空中のクリックの場合はプレイヤーが立っているブロック）、`facing`（クリックした面。空中のクリックの場合はプレイヤーが向いている方向で、`north` や `up` のようなテキスト）です。`"cancel"` の結果はアイテムの `cooldown` を飛ばすだけです。右クリックの動作は行われます。

コマンドのスクリプトは、`rdpl`、`sender`（メソッドは [パックのコマンド](11-reference.md#パックのコマンド) を参照）、そして引数ごとの変数を1つずつ受け取ります。

クライアントのスクリプトの項目は `scripts/client/` に置き、その `.js` ファイルは他と同じく `scripts/` の下に置いて、同じように `scriptFile` で指定します。それらはサーバーではなくクライアントが読み、[クライアントイベント](#クライアントイベント)の一部です。HUDファイルも、パーツのためにスクリプトを指定できます（[HUDスクリプト](#hudスクリプト)を参照）。F3+Tを押すと、それらを再読み込みします。パックを再スキャンし、コンパイル済みのスクリプト、失敗の回数、クライアントの `memory()`、スケジュールされた関数を消去して、ファイルを読み直します。

### rdplオブジェクト

スクリプトは `rdpl` を通してゲームに働きかけます。そのメンバーは次のとおりです:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| メンバー                                                         | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | プレイヤー。イベントにプレイヤーがなければ何もありません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `level`                                                          | ワールド                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `runCommand(command)`                                            | 設定の `scriptLevel` で指定された権限レベル（デフォルト値は2）で、プレイヤーとして（プレイヤーがいなければワールドのスポーン地点で）コマンドを実行します。成功すると true を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `give(item, count)`                                              | プレイヤーに、指定の個数のアイテムを与えます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `actionbar(text)`                                                | プレイヤーのアクションバーにテキストを表示します。プレイヤーがいなければ何もしません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `cooldown(item, time)`                                           | プレイヤーのそのアイテムを、指定の時間だけクールダウンにします。時間はティック数か、`"500ms"` や `"1.5s"` のようなテキストです（`schedule` を参照）。プレイヤーがいなければ何もしません。不明なアイテム、または数値でもこのようなテキストでもない時間は、プレイヤーの有無にかかわらずスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `card(id, "key=value", ...)`                                     | 指定の引数でカードを表示します。不明なカードIDまたはプレイヤーがいない場合は false を、それ以外は true を返します。`key=value` の形でない引数は無視されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `schedule(time, function)`                                       | 指定の時間の後に関数を実行します。1ティック未満にはなりません。時間はティック数か、数値に `ms` または `s` を付けたテキストです。`"500ms"` や `"0.3s"` のように小数も使えます。テキストでは1秒を20ティックとして数え、切り上げます。そのため `"3s"` は60ティック、`"500ms"` は10、`"0.3s"` は6、`"1ms"` は1になります。それ以外のテキスト（例: `"junk"`）はスクリプトエラーになり、`Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done` と記録されて、何も予約されません。同時に待てるのは最大1000件で、それ以上は捨てられます。再読み込みやオーバーワールドのアンロックで待ち行列は消去されます。プレイヤーのあるイベントによってスケジュールされた関数は、実行時にそのプレイヤーがオフラインなら捨てられます                                                              |
| `data()`, `data(player)`, `teamData(name)`                       | `get`、`set`、`has`、`remove` を持つ保存データです。テキスト、数値、真偽値、オブジェクト、配列、アイテムスタック、NBT コンパウンドを保持し、ワールドのセーブに保存されます。`get` はオブジェクトや配列を新しいコピーとして返すので、変更した値は `set` し直して初めて保存されます。スタックはアイテムスタックとして戻ります。`set` は、値に関数やほかの Java オブジェクトがある場合、`rdpl_type` キーを持つオブジェクトの場合、自分自身を含むオブジェクトの場合、16段を超える入れ子の場合、保存時に 64 KB を超える場合にスクリプトエラーを投げ、キー名を示して古い値を残します。数値は常に数値として保存され、バイトにはなりません。`data()` はワールド、`data(player)` はプレイヤー、`teamData(name)` はチームのものです。ワールドに保存先がない場合、`data()` と `teamData` は `null` を返します。プレイヤーがいない場合、`data(player)` はスクリプトエラーになります |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | `minecraft:diamond` のようなIDと個数からアイテムスタックを作ります。3つ目の引数にメタデータ値を指定することもできます。または、スタックの `save()` が返したコンパウンドから作ります。不明なアイテム、1未満の個数、空の保存コンパウンドはスクリプトエラーになります。そのスタックはアイテムスタックのすべてのメソッドを持ち、その `save()` は自身の NBT コンパウンドを返します。これを `stack(saved)` に渡すと、同じスタックに戻ります                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `clearData(scope)`                                               | 保存されたストアを空にします。スコープは `"world"`、`"player"`（スクリプトが実行されるプレイヤー）、または `"team:<name>"` です。それ以外のスコープはスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `sync(name, value)`                                              | プレイヤーの同期値を設定します。イベントにプレイヤーがなければ、ワールドの値を設定します。値はテキスト、数値、または真偽値です。設定できれば true、ルールで拒否されれば false を返し、その旨はログに出ます。ほかの型の値を渡すとスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `syncTo(player, name, value)`                                    | `sync` と同じですが、指定したプレイヤーに対して行います                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncAll(name, value)`                                           | `sync` と同じですが、ワールドに対して行います                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unsync(name)`                                                   | プレイヤーの値を削除します。イベントにプレイヤーがなければ、ワールドの値を削除します。削除できた値があれば true を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unsyncFor(player, name)`                                        | `unsync` と同じですが、別のプレイヤー向けです。削除する値があった場合は true を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `unsyncAll(name)`                                                | `unsync` と同じですが、ワールド向けです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncedFor(player, name)`                                        | `synced` と同じですが、別のプレイヤー向けです。そのプレイヤー自身の値、次にそのチームの値、次にワールドの値、次にデフォルト値の順に使われます。どれも設定されていなければ `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `synced(name)`                                                   | 読み取りのときに見える値を返します。プレイヤー自身の値、次にプレイヤーのチームの値、次にワールドの値、次にデフォルト値の順に使われます。イベントにプレイヤーがいない場合は、ワールドの値、次にデフォルト値です。どれも設定されていなければ `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | ステージを確認、追加、削除します。ステージは GameStages のステージか、プレイヤーのタグのどちらかで、パックの `stages` の `provider` が選びます（[パックのオプション](02-how-packs-work.md#パックのオプション)を参照）。プレイヤーがいない場合、`hasStage` は false を返し、ほかの2つは何もしません。パックが設定したタグは死亡後も引き継がれます（GameStages がインストールされている場合は、GameStages が独自に保持します）                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `score(objective)`, `setScore(objective, value)`                 | プレイヤーのスコアボードの目標のスコアを読む、または設定します。プレイヤーがいない場合、`score` は 0 を返し、`setScore` は何もしません。不明な目標に対する `setScore` は、プレイヤーの有無にかかわらずスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `team()`                                                         | プレイヤーのチームの名前です。チームがない場合やプレイヤーがいない場合は空の文字列です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `teamMembers()`                                                  | プレイヤーのチームにいる、オンラインのプレイヤーの読み取り専用リストです。プレイヤーがいない場合は空です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `joinTeam(name)`                                                 | パックで定義されたその名前のチームに、チームの通常の参加と同じようにプレイヤーを入れます。そのため `team_joined` と `team_left` のカード、および `team_join` と `team_leave` のイベントが発生します。パックが定義していない名前、またはプレイヤーがいない場合は false、それ以外は true を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `teamScore(objective)`                                           | スコアボードの目標における、プレイヤーのチームのスコアです。不明な目標、チームのないプレイヤー、またはプレイヤーがいない場合は 0 を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `addScore(objective, points)`                                    | キルやカードの場合と同じように、パックの `scores` ファイルのスコア目標で、プレイヤーにポイントを加算します。そのため `individuals`、`teamTotals`、`ends` とルールのディメンションが適用され、スコアに達したラウンドは終了します。どのパックもスコアを付けていない目標の場合、ラウンドが終わった後の場合、またはプレイヤーがいない場合は何もしません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `roundRunning()`                                                 | チームをロックして、終了させるラウンドが進行中の間は true。ラウンドの間、およびそのようなラウンドがない場合は false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rank(entity)`                                                   | エンティティが抽選で得たモブのランクのキー（`mypack:elite` など）です。ランクがない場合は空の文字列です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dialog(id)`                                                     | そのIDの会話を、話者なしでプレイヤーに対して開きます。不明な会話IDの場合、またはプレイヤーがいない場合は false、それ以外は true を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `run(kind, id, args)`                                            | プレイヤーのために、カード、会話、ゲート、コマンド、ラウンド、ゾーンのいずれかを開始します。`args` は、カードが受け取る `key` と `value` の組のオブジェクトです。ほかの種類は無視します。パックにそのIDがない場合、またはプレイヤーが必要なのにいない場合は false を返し、理由をログに記録します。ほかの種類は `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started` とログに記録されます                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `loot(table)`                                                    | そのIDのルートテーブル（例: `minecraft:chests/simple_dungeon`）を、プレイヤーの位置で振ります（プレイヤーがいなければワールドのスポーン地点）。結果のスタックをリストとして返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `def(kind, id)`                                                  | その種類の定義（`cards` や `dialogs` など）の読み込み済みの JSON です。読み取り専用です。オブジェクトは凍結されているため、変更するにはコピーを使います。不明な種類、ファイルがない、または無効な場合、あるいはスクリプトが実行されていない場合は `undefined` を返し、理由をログに記録します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `emit(name, values)`                                             | `scripts/events` の中でその名前を指定している項目に対して、スクリプトのイベント `pack:<name>` を発火させ、`values` をそのバインディングとして渡します。いずれかがキャンセルした場合は true、そうでなければ false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `isDisabled(itemId)`                                             | スクリプトが実行されるディメンションで、[無効なブロックとアイテム](04-crafting-loot-and-trade.md#無効にしたブロックとアイテム)がそのアイテムを無効にしている場合は true。`minecraft:wool` や `minecraft:wool:5` のようなIDを取ります。どのアイテムにもないIDはログに記録され、false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hearts()`                                                       | ハートのルールに従ったプレイヤーのハートの数（例: `10`）。プレイヤーがいない場合は `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `grantHearts(id)`                                                | その `id` を持つハートの報酬または損失を、`when` を無視してプレイヤーに与えます。与えられた場合は true、そのようなエントリがない場合、`while_met` のエントリである場合、または上限に達している場合は false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `gate(name)`                                                     | キーまたはファイル名が一致するゲートを返します。一致するものがない場合はスクリプトエラーになります。`open()` は、そのゲートがイベントのプレイヤーを通す場合に true になります。`grant(player)` はプレイヤーのためにゲートを開き、`revoke(player)` は再び閉じます。これは `/rdplserver gate grant` と `revoke` の働きと同じです。チームゲートで、プレイヤーがチームに入っていない場合、`grant` は false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hasAdvancement(id)`                                             | プレイヤーがその進捗を持っていれば真です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `weight(player)`                                                 | アイテム重量のルールに基づき、重量バーが数えるプレイヤーの所持重量です。重量が定義されていない場合、またはルールが数えないプレイヤー（`creative` を設定していない限りクリエイティブモードのプレイヤーなど）の場合は 0 です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `weightLimit(player)`                                            | ボーナスを含む、プレイヤーの重量上限です。重量が定義されていない場合は 0 です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.scan(player, match)`                                      | プレイヤーのインベントリと、その中のシュルカーボックスにある、一致するアイテムを数えます。`match` はアイテムID、`#` の形、または各スタックを受け取る関数です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.scanAt(x, y, z, match)`                                   | 同じ数え方で、その位置にあるコンテナブロックを対象にします。`respectClaims` が有効な間、プレイヤーが建築できない保護領域の中では 0 になります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.capability(x, y, z, type)`                                | その位置のブロックの、`type` 用のハンドラーを返します。`type` は `"items"`、`"fluids"`、`"energy"` のいずれかです。まず面なしでブロックに尋ね、次に6つの各面で尋ねます。`"items"` は普通のインベントリブロックも受け付けます。ブロックが読み込まれていない、そのハンドラーがない、`respectClaims` が有効な間にプレイヤーが建築できない保護領域にある、または `type` がそれ以外の場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.scanAt(who, match)`                                       | 同じ数え方で、エンティティのアイテムストレージを対象にします。`who` はエンティティ、またはその UUID を文字列にしたものです。エンティティが読み込まれていない、またはストレージがない場合は 0 を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.capability(who, type)`                                    | 位置指定の形式と同じですが、エンティティのストレージを対象にします。`who` はエンティティ、またはその UUID を文字列にしたものです。`type` は `"items"`、`"fluids"`、`"energy"` のいずれかです。エンティティが読み込まれていない、またはその種類のストレージがない場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.biome(x, y, z)`                                           | その位置のバイオームIDです（例: `minecraft:plains`）。位置が読み込まれていない場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.caveRegion(x, y, z)`                                      | その位置にある洞窟地域のキーです（例: `mypack:crystal`）。どの洞窟地域にも含まれない場合、または位置が読み込まれていない場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `claimAt(pos)`                                                   | その位置にあるクレームの所有者の名前です。ない場合は空の文字列です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.nearest(kind, x, y, z)`                                   | 指定した種類で最も近い構造物を、`x`、`y`、`z` を持つオブジェクトとして返します。該当がない場合は `null` です。`kind` は RDPL が配置した構造物の名前で、`/rdpl goto` が受け付けるものと同じです。RDPL が既に記録した場所だけを読み、ワールドを探索することはありません。バニラの構造物は `/locate` で探します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.inStructure(x, y, z, id)`                                 | 位置が構造物の内側にある場合、または配置された構造物から32ブロック以内にある場合は true です。`id` はバニラの構造物名、または配置された構造物名です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.dimension()`                                              | ワールドのディメンション特性の読み取り専用ビューです。`beds`、`respawn`、`respawnDimension`、`spawning`、`nether`、`dayLength`、`environments`（有効な環境名）、`season`（季節名、または `null`）を含みます。定義のないディメンションはバニラの値を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `playIntro()`                                                    | プレイヤーに対して、`when` と `requires` が満たされるファイルでワールドのイントロを再生します。プレイヤーが既に見たことのある `once` 付きのファイルも含みます。開始できた場合は true を返します。プレイヤーがいない場合、そのプレイヤーが既にイントロを読んでいる場合、バニラクライアントの場合、または該当するファイルがない場合は false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environment(dimension)`                                         | ディメンションIDの有効な環境名です（例: `["default", "storm"]`）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `season(dimension)`                                              | ディメンションIDの現在の季節名です。季節がない場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.placeStructure(template, x, y, z)`                        | その位置に構造物テンプレートを置きます。そのテンプレートがない場合、または `respectClaims` が有効な状態で、一部でもプレイヤーが建築できない保護領域にかかる場合は false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.summon(id, x, y, z, nbt)`                                 | その位置にエンティティを、任意のNBT付きで出現させます。不正なNBTはスクリプトエラー（`Bad entity NBT`）になります。エンティティを作れなかった場合、または `respectClaims` が有効な状態でその位置がプレイヤーの建築できない保護領域にある場合は false を返します。NBTが空の場合、モブは自然スポーンと同じ初期スポーン設定も受けます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

#### クライアントのrdplオブジェクト

クライアントのスクリプトは、より小さい `rdpl` を受け取ります。サーバーのメンバー `data`、`runCommand`、`give`、`summon`、`sync` と、上の表のそのほかのメンバーは存在しません。それを呼ぶとスクリプトエラーになり、その名前が記録されます。

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| メンバー                            | 説明                                                                                                                                                                                    |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`、`level`                   | クライアント自身のプレイヤーとワールドです。読み取り専用です。`client_start` と `client_logout` では `player` は `null` です                                                            |
| `synced(name)`                      | サーバーがこのクライアントに送った同期値です。設定されていなければ `null` です                                                                                                          |
| `memory()`                          | クライアントのすべてのスクリプトで共有される、クライアント全体のマップ1つです。再読み込みとワールドからの退出で空になります                                                             |
| `chat(text)`                        | このプレイヤーだけに見えるチャットに1行を表示します                                                                                                                                     |
| `stage(tag)`                        | クライアントがそのステージを持っている場合は true、そうでなければ false です                                                                                                            |
| `season()`                          | サーバーが最後にこのクライアントへ送った季節の名前です                                                                                                                                  |
| `weight()`                          | サーバーが最後にこのクライアントへ送った所持重量です                                                                                                                                    |
| `keyDown(key)`                      | キーバインドファイルが使う名前（例: `key.keyboard.left.shift`）のキーが押されている間は true です。不明な名前は false になります                                                        |
| `actionbar(text)`                   | アクションバーにテキストを表示します                                                                                                                                                    |
| `toast(title, text)`                | そのタイトルとテキストのトーストを表示します                                                                                                                                            |
| `sound(id)`                         | サウンドイベントを最大音量、標準の音程で鳴らします。登録されていないIDはログに記録され、何も鳴りません                                                                                  |
| `send(name, values)`                | サーバーにメッセージを送ります。[クライアントからのメッセージ](#クライアントからのメッセージ)を参照してください                                                                         |
| `schedule(ticks, function)`         | そのクライアントティック数の後に関数を実行します。1ティックより早くはなりません。サーバーの `schedule` と同じ時間を受け取ります。再読み込みとワールドからの退出で待ち行列が空になります |
| `implement(interfaceName, methods)` | サーバーと同じで、リスナーを必要とするJavaクラス用です。呼び出しはクライアントスレッドで、5ミリ秒の制限の下で実行されます                                                               |

`java(className)` もサーバーと同じようにあります。描画の呼び出しは `rdpl` にはありません。HUDスクリプトではそれを `draw` として受け取ります（[HUDスクリプト](#hudスクリプト)を参照）。

### スクリプトが使える範囲

すべてのスクリプトは `java(className)` を受け取ります。対象は、イベントスクリプト、アイテムスクリプト、コマンド実行の関数スクリプト、スケジュールされた関数、レジストリスクリプト、`calls` のスクリプトです。これは完全なクラス名（例: `net.minecraft.item.ItemFood`）で指定されたクラスを返すので、スクリプトはそのクラスの静的メソッドを呼んだり、`new` でオブジェクトを作ったりできます。ゲームのクラスパス上のどのクラスも、許可リストなしに指定できます。`java.lang.Runtime` やリフレクションのオブジェクトを含め、拒否されるクラスはありません。まだ読み込まれていないクラスの場合は、呼び出しがそれを読み込んで初期化します。クラス名でないものは `The class <name> was not found` で失敗します。このサイドにないクラスを必要とするクラス（例: クライアント専用の型をメソッドに使うクラスをサーバーで使う場合）は、`The class <name> cannot be used on this side` で失敗します。その際、不足しているクラスの名前が示され、サーバーは動き続けます。`Packages` はどのスクリプトにも存在しません。

`rdpl.implement(interfaceName, methods)` は、完全な名前のインターフェースを実装する Java オブジェクトを返すので、スクリプトは、それを必要とする Java クラスにリスナーを渡せます。`methods` は、関数のプロパティがインターフェースのメソッドになるオブジェクトです。例: `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`。このオブジェクトへの呼び出しは、対応する関数をサーバーのスレッドで実行します。時間制限とティック予算は、ほかのスクリプトの実行と同じです。引数はスクリプトの値として関数に渡され、その結果はメソッドの戻り値の型に変換されます。オブジェクトが持たないメソッドは、インターフェースにデフォルトのメソッドがあればそれを実行します。なければ戻り値の型のゼロの値（0、false、null）を返し、ログに1行出します。`equals`、`hashCode`、`toString` はオブジェクト自身に対して働きます。サーバーのスレッド以外のスレッドからの呼び出しはスクリプトを実行せず、ゼロの値を返して、ログに1行出します。例外を投げる関数は、ほかのスクリプトの失敗と同じようにログに記録され、呼び出しはゼロの値を返します。

### 制限

- 1回の実行は50ミリ秒で止まります。ログのエラーにはスクリプト名が出ます。エンジンは10000命令ごとに時刻を確認するので、実行は上限を少し超えることがあります。
- `try`/`catch` は、その上限を超えて実行を続けさせることはできません。
- エラーはスクリプトのパック内のパスとともにログに記録されます。ゲームがクラッシュすることはありません。
- `every` とフィルターは、スクリプトの実行前に確認されるので、コストを抑えられます。
- スクリプトは一度コンパイルされ、`/rdplserver reload` までキャッシュされます。
- クライアントのスクリプトは1回の実行につき5ミリ秒で止まります。設定はなく、同じ10000命令ごとの時刻確認が働くので、少し超えることがあります。
- スクリプトが3回続けて失敗するか制限時間を超えると、次の再読み込みまでオフになります。正常に実行されると連続回数は数え直されます。失敗はスクリプトごとに数えられるので、`tooltip` のスクリプトが毎回のホバーで失敗すると、3回のホバーの後にオフになります。サーバーでは、`disableOnError` がどの種類でこれを行うかを決めます。
- オフになった、または失敗したクライアントのスクリプトは、クライアントの実行フォルダーの `logs/rdpl.log` にだけ記録されます。チャットで知らされることはありません。
- `rdpl.send` で送るメッセージは、96文字以下の名前のもとで2048バイト以下のJSONで、サーバーはプレイヤーごとに `every` ティックにつき1件だけ受け付けます。[クライアントからのメッセージ](#クライアントからのメッセージ)を参照してください。

### スクリプトの設定

*scripts*

これらは設定の `scripts` カテゴリーにあり、`scriptLevel` は `commands` にあります。`commandLevels` はコンフィグにはなく、[ワールドテンプレート](06-the-world-1.md#ワールドテンプレート)の `settings` に書きます。

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| キー                    | 値                                    | デフォルト | 働き                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------------------- | ------------------------------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | イベントの種類のリスト、または `none` | 空         | スクリプトが失敗するか時間をかけすぎたときに、次の再読み込みまでそのスクリプトを止めるイベントの種類です。空のままならデフォルト値、つまり `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn`、`player_login` を除くすべての種類になります。`none` はどのスクリプトも止めません。リストを書くとデフォルトの集合を置き換えます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `errorLogLimit`         | 整数、`0` は上限なし                  | `0`        | 1つのスクリプトについて、ログに書くエラーの数です。上限に達すると、そのスクリプトがその数だけ記録したという行が1つ出て、それ以降のエラーは次の再読み込みまで記録されません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `timeLimitMs`           | ミリ秒、1以上                         | `50`       | 1回のスクリプトの実行が停止されるまでにかけてよい時間です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tickBudgetMs`          | ミリ秒、`0` は上限なし                | `0`        | すべてのスクリプトを合わせて1回のサーバーティックで使ってよい最大の時間です。その時間を超えて始まるはずのスクリプトの実行は次のティックまで待ち、時刻の来た予約済みの関数はそのための待ち行列で待ちます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `maxScheduledPerScript` | 整数、`0` は上限なし                  | `0`        | 1つのスクリプトが同時に待たせてよい予約済みの関数の数です。それより多いものは捨てられます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `respectClaims`         | `true` または `false`                 | `false`    | `true`: `placeStructure`、`summon`、`capability` と `scanAt` の位置を指定する形は、スクリプトのプレイヤーが建築できない権限の主張の中にある場所を拒否します。プレイヤーがいない場合は、どの権限の主張でも拒否します。`false` は権限の主張を無視します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `stopOnCancel`          | `true` または `false`                 | `true`     | `true`：`mod_event` またはフックの項目は、最初のキャンセルでそのイベントを止めます。`false`：その項目の残りも実行されます。ほかのすべてのイベントは、常に最初のキャンセルで止まります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `commands.scriptLevel`  | `0` から `4`                          | `2`        | `rdpl.runCommand` がコマンドを実行する権限レベルです。`2` ならコマンドブロックができることを、`4` なら何でも実行できます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `commandLevels`         | `name=level` のリスト                 | 空         | [ワールドテンプレート](06-the-world-1.md#ワールドテンプレート)の `settings` で設定します。例えば `["gate=3", "weight own=0", "talk open=2"]` のように書きます。`/rdplserver` の各部分の権限レベルです。部分ごとに1つの `name=level` のエントリを書き、段階は `goto` と同じです。`4` は全員に対して閉じ、`3` はオペレーター、`2` はコマンドブロックも含み、`0` は誰でも使えます。リストにない部分は独自のレベルを保ちます。`card`、`data`、`portway`、`environment`、`season`、`portal`、`talk open` は `2`、`intro`、`team`、`round`、`game`、`sneak`、`talk`、`weight own`（自分の重量を読む通常の `/rdplserver weight`）は `0`、`claim`、`unclaim`、`claims` は、クレームの `commandLevel` 設定のレベル、それ以外はすべて `3` です。`goto` と `game` は `gotoLevel` と `gameLevels` を保ちます。タブ補完には、送信者が実行できる部分だけが表示されます |

## 制御レイヤー

*制御*

生成を止めたり変更したりするものはすべてグループにまとめられていて、グループごとにコンフィグの `control` カテゴリーに1つのキーがあり、3つの値を取れます。

| 値        | 意味                                                              |
| --------- | ----------------------------------------------------------------- |
| `default` | パックが決めます。指定のない部分はこのModのデフォルト値で埋めます |
| `global`  | パックの設定は無視され、このModのデフォルト値が使われます         |
| `off`     | グループは完全に無効になり、どのパックも有効にできません          |

グループは `ores`、`biomes`、`generators`、`structures`、`spawning`、`bedrock`、`voidWorld`、`recipes`、`terrain`、`replacements`、`villages`、`entities`、`chunks`、`blastPlaster`、`ownership`、`claims`、`commands`、`server` です。

設定は **バイオーム → ワールドテンプレート → デフォルト** の順で決まります。コンフィグは誰が優先されるかだけを決め、設定そのものはワールドテンプレートの `settings` ブロックに書きます。古いバージョンはコンフィグからも読みますが、そこに残った値は無視されるので、ワールドテンプレートに移してください。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

グループの制御が `default` のときはこれらが優先され、`global` では無視されてデフォルト値が使われ、`off` ではパックが何を指定していてもグループ全体が何もしません。

[目次](../../HOWTO.md#日本語) · [← 前へ](08-game-modes.md) · [次へ →](09-control-2.md)
