[目次](../../HOWTO.md#日本語) · [← 前へ](08-game-modes.md) · [次へ →](09-control-2.md)

# 制御

## スクリプト

パックのJSONが `scriptFile`（パック内の `.js` ファイル）か `script`（JSONに直接書いたJavaScript）で指定したスクリプトは実行されます。JSONが指定していない `.js` ファイルは決して実行されません。

スクリプトはES6のJavaScriptです。RDPLは、Modに組み込まれたRhinoエンジンで、解釈モードで実行します。

このセクションは、動作するスクリプトを1つ順に説明することから始まります。続くリファレンスでは、イベント、`rdpl` オブジェクト、スクリプトが受け取る値、使えるJavaScript、エラーの出力先を扱います。

### スクリプトの有効化

有効な項目を持つ `scripts/events/*.json` があるパックは、読み込まれるとすぐにスクリプトを実行します。`/rdplserver reload` で再び読み込まれます。

イベントスクリプト、アイテムスクリプト、`rdpl` をオフにする設定項目はなく、スクリプトが無効になっているためにスキップされたという行がログに出ることもありません。

レジストリのスクリプトだけは例外です。ゲームの読み込み中に実行されるため、`content` カテゴリーの `load` がオン（デフォルト値）で、`vanillaClients` がオフ（デフォルト値）である必要があります。どちらかを変えると、レジストリのスクリプトは一切実行されず、ログにも何も出ません。両方がデフォルト値のとき、どのModも提供していないレジストリを指す項目は、`no mod provides the registry '<name>', ignoring it` とログに記録されます。

そのため、インストールされているのに何もしないスクリプトは、無効にされたわけではありません。代わりにパックのJSONとログを確認してください（[エラーの出力先](#エラーの出力先)を参照）。

### 最初のスクリプト

このパックは、チェストに入っていたものを報告します。プレイヤーがチェストを壊すと、アクションバーに、そのチェストに入っていた金インゴットの数が表示されます。パックは `rdploader/` に入れるzipで、構成は次のとおりです:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` は通常のものです:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` は、イベントを指定し、チェストだけに絞り込み、スクリプトファイルを指します:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

`block_break` は `pos`（壊されたブロックの位置）と `rdpl` を渡すので、スクリプトはこの2つを受け取ります（イベントの種類の表を参照）。`rdpl.world.scanAt` はその位置のコンテナにある金インゴットを数え、`rdpl.actionbar` はブロックを壊したプレイヤーにテキストを表示します。

試すには:

1. zipを `rdploader/` に入れてワールドを起動するか、すでに動いているワールドで `/rdplserver reload` を実行します。
2. チェストを置き、金インゴットを数個入れてから壊します。
3. アクションバーに、あなたの数を示す `Chest held 3 gold ingots, item handler: true` が表示されます。

何も起きない場合は、ゲームフォルダーの `logs/rdpl.log` を開いてください。キーの打ち間違い、不明なイベント、または `scripts/` で始まり `.js` で終わらない `scriptFile` がある項目は、ファイル名とともにそこに記録され、その項目は飛ばされます。失敗したスクリプトは、行番号とともに `Script shrine:scripts/chest_broken.js failed: ...` と記録されます。

### その他の例

以下の例はすべて、RDPLExampleScriptsパックの `data/shrine/` にあります。ただし最後の2つは除きます。

インラインの `script` は、短いスクリプトを `.js` ファイルなしでJSONに書きます。スクリプトの最後の値が文字列 `'cancel'` のとき、イベントはキャンセルされます。この項目は、プレイヤーが棒を持っているときに羊への攻撃を拒否し、棒に2秒のクールダウンを設定します:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

実行のたびに変数は新しくなるので、何かを覚えておく必要があるスクリプトは `rdpl.data()` で保存します。`player_login` の項目で実行される `scripts/login.js` は、プレイヤーの訪問回数を数えます:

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

`rdpl.memory()` も実行をまたいで値を保持できますが、こちらはスクリプト同士で共有できる唯一の場所です。サーバー全体で1つのマップが用意され、どのスクリプトも `get(key)`、`set(key, value)`、`has(key)`、`remove(key)`、`keys()` で読み書きできます。`rdpl.data()` と違って関数を含むあらゆる値をそのまま保持するので、あるスクリプトが保存した補助関数を別のスクリプトから呼び出せます。ただし内容はセーブされず、`/rdplserver reload` やサーバーの停止で空になります。キーが見つからなければ、スクリプト側で設定し直してください。

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

プレイヤーが参加したときにアイテムを渡すだけのパックには、イベントの項目は不要です。`starting_items/` のファイルは、プレイヤーがログインするとアイテムを渡します:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| キー               | 型     | デフォルト | 意味                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 真偽値 | `false`    | `true`：アイテムを与える前に、プレイヤーのインベントリを空にします                                                                                                                                                                                                                                                                                                            |
| `items`            | リスト | なし       | 与えるスタックです。各項目には `item`（`minecraft:bread` など。ほかの場所と同じく追加データを付けられます）、1以上の `count`（デフォルトは1）、任意の `slot` があります。`slot` は 0 から 40 までの数値、または `head`、`chest`、`legs`、`feet`、`offhand` です。スロットがふさがっている場合は通常の付与に戻り、不正な値はエラーをログに出して、最初の空きスロットを使います |
| `once`             | 真偽値 | `true`     | `true`：ファイルが現れてから最初のログインで、各プレイヤーがアイテムを受け取り、二度と受け取りません。`false`：ログインのたびに渡します                                                                                                                                                                                                                                       |

一回限りのフラグは、パックとファイル名ごとにプレイヤーごとに保存されるので、後から追加されたファイルは、すでに参加していたプレイヤーにもアイテムを渡します。インベントリに入りきらないものは、プレイヤーの足元に落ちます。`item` がない、または未知の `item` のエントリは、ファイル名とエントリとともにログに記録され、飛ばされます。

`rdpl.schedule` は関数を後で実行します。`scripts/altar_placed.js` は、プレイヤーがオーバーワールドに金ブロックを置くと実行されます。ワールドのデータ、プレイヤーのデータ、チームのデータを使い、羊を出現させ、5秒後に2つ目のアクションバーのメッセージを表示します:

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

`loot_drop` のスクリプトは、`drops` を通じてモブのドロップを変えます。この例は、ゾンビのドロップから腐肉を取り除き、エメラルドを1つ加えます:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

`loot_roll` のスクリプトは、モブだけでなく、どの戦利品テーブルの結果にも働きます。この例は、スクリプト `data/shrine/scripts/vault_roll.js` から、パックのチェストテーブル `data/shrine/loot_tables/chests/vault.json` のすべての抽選にエメラルドを1つ加えます:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

ループは後ろから数えるので、スタックを取り除いても、まだ確認していないものの位置がずれることはありません。

レジストリのスクリプトは、ゲームの読み込み中にアイテムを追加します。その項目は `scripts/events/` ではなく `scripts/registries/` に置きます:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

名前はパック自身の名前空間、ここでは `shrine` にある必要があります。ゲームで正しく見えるようにするには、アイテムにモデル、テクスチャー、言語エントリーがまだ必要です。

### 使えるJavaScript

エンジンはRhinoで、ES6の言語レベルに設定され、解釈モードで動きます。次は使えます:

- `var`、`let`、`const`。`let` と `const` はそのブロック内に限られます
- アロー関数、デフォルトの引数、スプレッド構文と残余パラメーターの `...`
- テンプレートリテラル（例：`` `Visit ${visits}` ``）
- 配列とオブジェクトの分割代入（宣言と引数の両方）
- `for...of`、`function*` によるジェネレーター、`Symbol`
- `Map`、`Set`、`WeakMap`、`WeakSet`
- `JSON.parse` と `JSON.stringify`、`Math`（`**` 演算子を含む）
- `??`、`??=`、`?.`
- `includes`、`startsWith`、`repeat`、`at` などの文字列メソッド、`includes`、`at`、`flatMap` などの配列メソッド、`Object.assign` と `Object.fromEntries`

次は使えません:

- `class`。パーサーが予約語として拒否するので、これを使ったスクリプトはコンパイルされません。代わりに関数とオブジェクトを使ってください。
- `async` と `await`、`import` と `export`。
- すべてのスクリプトでの `Packages`。代わりに `java(className)` を使ってください（[スクリプトが使える範囲](#スクリプトが使える範囲)を参照）。
- `console`、`setTimeout`、`require` などのブラウザーやNodeの名前。スクリプトには存在しません。待つには、`setTimeout` ではなく `rdpl.schedule` を使ってください。

実行のたびに変数は新しくなり、ある実行で設定した `var` は次の実行には残りません。残す必要があるものは `rdpl.data()` に保存してください。

1回の実行は約50ミリ秒で止まります（[制限](#制限)を参照）。呼び出しスタックが200を超えると失敗します。

### スクリプトが受け取る値

各イベントは、それぞれ固有の値をスクリプトに渡します（イベントの種類の表を参照）。これらはゲーム自身のオブジェクトなので、スクリプトはゲームのMojang名のメソッド、たとえば `pos.getX()` や `player.getScoreboardName()` を呼び出します。RDPLは、そのMojang名を難読化されたゲームのメンバーに対応付けています。

下の表には主なメソッドが載っていますが、Mojang名を持つメソッドなら何でも使えます。例外は、`DamageSource` のようにゲームの型を引数に取るメソッドです。スクリプトはその型を作れないため、イベントスクリプトからは呼び出せません。

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`（ブロックの位置）:

| メンバー                                 | 内容                        |
| ---------------------------------------- | --------------------------- |
| `getX()`, `getY()`, `getZ()`             | 座標（数値）                |
| `above()`, `below()`                     | 1ブロック上、または下の位置 |
| `north()`, `south()`, `east()`, `west()` | 1ブロック隣の位置           |
| `offset(x, y, z)`                        | その分だけ移動した位置      |

`state`（ブロックの状態）:

| メンバー                        | 内容                                                               |
| ------------------------------- | ------------------------------------------------------------------ |
| `getBlock()`                    | ブロック                                                           |
| `String(state.getBlock())`      | `Block{...}` の中のブロックID（例：`Block{minecraft:gold_block}`） |
| `getBlock().getDescriptionId()` | ブロックの翻訳キー（例：`block.minecraft.gold_block`）             |
| `isAir()`                       | 空気ブロックなら真                                                 |

`entity` と `player`（プレイヤーは、エンティティのメンバーに加えてさらにメンバーを持ちます）:

| メンバー                                        | 内容                                                                          |
| ----------------------------------------------- | ----------------------------------------------------------------------------- |
| `getName()`                                     | 名前（テキストコンポーネント）。プレーンテキストには `getString()` を呼び出す |
| `getScoreboardName()`                           | プレイヤー名のプレーンテキスト。スコアボードが使う名前                        |
| `getId()`, `getUUID()`                          | 数値のIDと、UUID（`toString()` を呼び出す）                                   |
| `blockPosition()`                               | 立っているブロックの位置                                                      |
| `getX()`, `getY()`, `getZ()`                    | 正確な位置（数値）                                                            |
| `isRemoved()`                                   | 削除されていれば真                                                            |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | 状態                                                                          |
| `getHealth()`, `getMaxHealth()`                 | 生きているエンティティ（モブやプレイヤー）の体力                              |
| `setHealth(value)`                              | 生きているエンティティの体力を設定する                                        |
| `getMainHandItem()`                             | メインハンドのスタック                                                        |
| `level()`                                       | 今いるワールド                                                                |
| `getDisplayName()`                              | チャットに表示される名前（テキストコンポーネント）                            |
| `getFoodData().getFoodLevel()`（プレイヤー）    | プレイヤーの空腹値                                                            |
| `isCreative()`（プレイヤー）                    | クリエイティブモードなら真                                                    |
| `giveExperienceLevels(n)`（プレイヤー）         | レベルを与える                                                                |
| `getTags()`                                     | エンティティのタグ。`addStage` がプレイヤーに設定したものを含む               |

アイテムスタック（`player.getMainHandItem()` や `drops.stack(0)` など）は、次のメソッドを持ちます:

- `getCount()` は、スタック内のアイテム数を返します。
- `isEmpty()` は、スタックにアイテムがないとき真を返します。
- `getItem().getDescriptionId()` は、アイテムの翻訳キー（例：`item.minecraft.rotten_flesh`）を返します。
- `getHoverName()` は、スタックの名前をテキストコンポーネントとして返します。

単純な値:

| 名前         | イベント                               | 内容                                                                                                                                                                                                                                                                          |
| ------------ | -------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`、`loot_drop`             | ダメージを与えたエンティティ。落下や炎などの場合は `null`。使う前に確認してください                                                                                                                                                                                           |
| `damageType` | `entity_hurt`、`loot_drop`             | テキスト。ダメージの種類のメッセージID（例：`player`、`mob`、`fall`、`lava`、`drown`）                                                                                                                                                                                        |
| `amount`     | `entity_hurt`                          | ダメージ量（数値）                                                                                                                                                                                                                                                            |
| `from`、`to` | `dimension_change`、`entity_travel`    | ディメンション名（例：`minecraft:overworld`、`minecraft:the_nether`）                                                                                                                                                                                                         |
| `tick`       | `server_tick`、`entity_tick`           | ワールド時刻です。`server_tick` の場合はオーバーワールドのものです                                                                                                                                                                                                            |
| `event`      | `mod_event`                            | `class` で指定したクラスのイベントオブジェクト。その読み取り可能なメソッドが使えます                                                                                                                                                                                          |
| `drops`      | `loot_drop`、`loot_roll`               | ドロップの一覧。イベントの種類の表の下を参照                                                                                                                                                                                                                                  |
| `dimension`  | `entity_tick`                          | エンティティがいるディメンションのIDです。例：`minecraft:overworld`                                                                                                                                                                                                           |
| `shooter`    | `projectile_hit`                       | 発射物を撃ったエンティティです。撃ったものがなければ `null` です                                                                                                                                                                                                              |
| `target`     | `projectile_hit`                       | 発射物が当たったエンティティです。ブロックに当たった場合は `null` です                                                                                                                                                                                                        |
| `hit`        | `projectile_hit`                       | `"entity"` または `"block"`。発射物が当たったものです                                                                                                                                                                                                                         |
| `table`      | `loot_roll`                            | 抽選された戦利品テーブルのID。例：`minecraft:chests/simple_dungeon`                                                                                                                                                                                                           |
| `targetType` | `loot_roll`                            | テーブルの用途。パスの先頭から取り、下を参照                                                                                                                                                                                                                                  |
| `hurt`       | `entity_hurt`                          | ダメージのオブジェクトです。`hurt.getAmount()` はダメージで、`hurt.setAmount(value)` はそれを0以上の数値に置き換えます。どちらも防具の前のダメージなので、防具とエンチャントは最終的にエンティティが受けるダメージを減らします。0にすると、その攻撃のダメージは無効になります |
| `swept`      | `map_reset`                            | リセットで取り除かれたエンティティの数です                                                                                                                                                                                                                                    |
| `board`      | `board_move`、`board_end`              | ボードの名前です。`game board start` で設定された名前です                                                                                                                                                                                                                     |
| `game`       | `board_move`、`board_end`              | ゲームのファイル名です。例: `chess`                                                                                                                                                                                                                                           |
| `side`       | `board_move`                           | 動いた側の名前です                                                                                                                                                                                                                                                            |
| `piece`      | `board_move`                           | 動いた駒の名前です                                                                                                                                                                                                                                                            |
| `winner`     | `board_end`                            | 勝った側の名前、または `draw` です                                                                                                                                                                                                                                            |
| `reason`     | `board_end`                            | ゲームが終わった理由です。例: `checkmate`、`resign`、`time`                                                                                                                                                                                                                   |
| `card`       | `card_show`                            | カードルールのキーです                                                                                                                                                                                                                                                        |
| `facing`     | `block_interact`、アイテムのスクリプト | 面をテキストで表したもの。`down`、`up`、`north`、`south`、`west`、`east` のいずれかです                                                                                                                                                                                       |

`rdpl.level` はサーバーのワールドです。`rdpl.level.getBlockState(pos)` はブロックの状態を、`rdpl.level.getGameTime()` はゲーム時刻を返します。

### エラーの出力先

スクリプトのメッセージはすべて、ゲームフォルダーの `logs/rdpl.log` に記録されます。失敗したスクリプトがゲームをクラッシュさせることはなく、ほかのスクリプトを止めることもありません。行に出る名前は、ファイルの場合は `<namespace>:<path>`（例：`shrine:scripts/chest_broken.js`）、インラインスクリプトの場合は `<entry file id>#<number>` です。

| 場合                                                | ログの行                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ファイル名は指定されているが存在しない              | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| コンパイルエラー（打ち間違い、`class`）             | `Script <name> did not compile: <message>`。次の再読み込みまでスクリプトは飛ばされます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| 実行時エラー                                        | `Script <name> failed: <message>`、その後に行番号付きのスクリプトのスタック                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| 制限時間を超えた                                    | `Script <name> took longer than 50 ms, stopped`。`timeLimitMs` で別の値が指定されていなければ 50 ミリ秒です                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| オフになった                                        | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`。スクリプトが3回続けて失敗するか制限時間を超えたときに出ます。正常に実行されると連続回数は数え直されます。`<side>` は `server` または `client` です。サーバーでは、`disableOnError` 設定でどの種類がこの動作をするかを指定します。空の場合は、`block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn`、`player_login` を除くすべての種類です。クライアントスクリプトは常にオフになり、その旨がログに記録されるだけです |
| Javaクラスが見つからない                            | `Script <name> failed: The class <name> was not found`。`java(className)` が存在しないクラスを指定したとき                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| このサイドでは使えないクラス                        | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`。クラスが、専用サーバーにない別のクラス（クライアント専用のコードなど）を必要とするとき                                                                                                                                                                                                                                                                                                                                                                          |
| インターフェースではない                            | `Script <name> failed: rdpl.implement: <interface> is not an interface`。`rdpl.implement` が、インターフェースではないクラスを指定したとき                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| インターフェースが見つからない                      | `Script <name> failed: rdpl.implement: the interface <interface> was not found`。`rdpl.implement` が、存在しないクラスを指定したとき                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| 関数のない実装メソッド                              | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`。テーブルにないメソッドが呼ばれ、インターフェースにデフォルトの実装もないとき、デフォルト値（0、false、null）を返します                                                                                                                                                                                                                                                                                                                              |
| サーバースレッド外の実装メソッド                    | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`。呼び出しはデフォルト値を返します                                                                                                                                                                                                                                                                                                                                                                                                                         |
| 戻り値の型が違う実装メソッド                        | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`。呼び出しはデフォルト値を返します                                                                                                                                                                                                                                                                                                                                                                                                                            |
| スケジュールされた関数が失敗した                    | `Script scheduled function took longer than 50 ms, stopped`、または `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `when` スクリプトが失敗した、または制限時間を超えた | レシピのルールでは `Entry <id> is held back: its when script <name> failed`、カード、ゾーン、イベントでは `The when script <name> failed, so the entry it gates is held back`。その項目はスキップされ、パックのほかの部分は動き続けます                                                                                                                                                                                                                                                                                                                                    |
| 項目が読み込まれない                                | `<file id>: <reason>, ignoring it`。理由はイベントとレジストリの表の下に一覧があります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| スケジュールされた関数が多すぎる                    | `Script scheduler: too many scheduled script functions, dropped`。一度だけ出ます。その後は、再読み込みまで `rdpl.schedule` が行を出さずに以降の関数を破棄します                                                                                                                                                                                                                                                                                                                                                                                                            |
| 1つのスクリプトのスケジュール関数が多すぎる         | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`。キューが空になるまで、スクリプトごとに一度記録されます。`N` は `maxScheduledPerScript` で、それ以降はログ行なしで捨てられます                                                                                                                                                                                                                                                                                                                                                                 |
| ティックの予算を超えた                              | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`。ティックごとに一度記録されます。`N` は `tickBudgetMs` です。その後に開始されるはずのスクリプト実行は次のティックまでスキップされ、期限の来たスケジュール関数はキューで待ちます                                                                                                                                                                                                                                                                                                             |
| `errorLogLimit` を超えた                            | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`。スクリプトごとに一度、`N` 件目の後の最初のエラーで記録されます。`N` は `errorLogLimit` です                                                                                                                                                                                                                                                                                                                                                                                  |

コンパイルできなかったスクリプトは、`/rdplserver reload` まで失敗のままです。ファイルを直して再読み込みしてください。

スクリプトで `Packages` を使うことは、拒否されたアクセスではありません。その名前がそこには存在しないため、ログには参照エラーとともに `Script <name> failed:` と出ます。

### スクリプトイベント

`data/<namespace>/scripts/events/*.json`

ファイル名は自由に決められます。RDPLはフォルダー内のJSONファイルをすべて読み込み、複数のファイルの項目はどれも適用されます。各ファイルは1つの項目で、聞き取るイベント、任意のフィルター、そしてイベントが発生したときに実行するスクリプトを書きます。

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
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
| `bus`         | `mod_event` のみ               | テキスト                                                      | `forge`                                     | 項目の `class` が発行されるイベントバスです。このバージョンでは `forge` のみ受け付けます                                                                                                                                                                                                                                                                                                                                        |
| `subclasses`  | `mod_event` のみ               | 真偽値                                                        | `false`                                     | `true` にすると、`class` を継承するすべてのイベントクラスでも項目が実行されます                                                                                                                                                                                                                                                                                                                                                 |
| `hook`        | `mod_event` のみ               | オブジェクト                                                  | なし                                        | Forge のイベントではなく、ほかの mod が用意したメソッドを通して受け取ります。`class` の代わりになります。下の「ローダーのバス以外のフック」を参照してください                                                                                                                                                                                                                                                                   |
| `when`        | いいえ                         | オブジェクト                                                  | なし                                        | ほかのファイルが受け取るのと同じ条件です。ダイアログの `when` と同じで、`advancement`、`dimension`、`objective` を伴う `scoreAtLeast`、`team`、`data`、`gate` などを指定します。イベントのプレイヤーについて確認され、プレイヤーのないイベントは `when` を通過しません                                                                                                                                                          |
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

| キー          | 値                                                                          | 一致するもの                                                                                                                           |
| ------------- | --------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | ディメンションID、またはその一覧                                            | イベントが発生するディメンション                                                                                                       |
| `block`       | ブロックID、または `#` の形                                                 | 置かれた、または壊されたブロック                                                                                                       |
| `detector`    | 検出器の名前、またはその一覧                                                | 変化したブロックの `detector` の名前                                                                                                   |
| `entity`      | エンティティID                                                              | イベントの対象になるエンティティ                                                                                                       |
| `item`        | アイテムID、または `#` の形                                                 | プレイヤー、攻撃者、設置者のメインハンドにあるアイテム。下を参照                                                                       |
| `biomes`      | バイオーム名、またはその一覧                                                | イベントの位置にあるバイオーム。カードルールの `biomes` と同じ名前で書きます                                                           |
| `raid`        | レイドID、またはその一覧                                                    | イベントの対象になるレイド。`raid_start`、`raid_wave`、`raid_end` で使われます。名前空間のない名前はパックファイルの名前空間になります |
| `caveRegions` | 洞窟リージョンのキー、またはその一覧                                        | イベントの位置にある洞窟リージョン。名前空間のないキーはパックファイルの名前空間になります                                             |
| `rank`        | ランクのキー、またはその一覧                                                | イベントの対象のエンティティが持つランク。下を参照。名前空間のないキーはパックファイルの名前空間になります                             |
| `gate`        | ゲート名、またはその一覧                                                    | イベントの対象になるゲート。`gate_` で始まるイベントで使われます                                                                       |
| `portal`      | ポータル名、またはその一覧                                                  | イベントの対象になるポータル。`portal_lit` と `portal_travel` で使われます                                                             |
| `portway`     | ポートウェイ名、またはその一覧                                              | イベントの対象になるポートウェイ。`portway_` で始まるイベントで使われます                                                              |
| `container`   | コンテナー名、またはその一覧                                                | イベントの対象になるパックのコンテナー。`container_open` と `container_close` で使われます                                             |
| `game`        | ゲームファイル名、またはそのリスト                                          | 対象のイベントに関わるボードゲーム。`board_move` と `board_end` で使い、ゲームファイルと同じ名前（`chess` など）で書きます             |
| `command`     | コマンド名                                                                  | コマンド名。`command_run` で使われます                                                                                                 |
| `advancement` | 進捗のID                                                                    | 進捗のID。`advancement` で使われます                                                                                                   |
| `button`      | `left` または `right`                                                       | マウスのボタン。`block_click` で使われます                                                                                             |
| `keybind`     | キーバインドのID、例: `mypack:board`                                        | 押されたキー。`key_press` で使われます。キーバインドファイルを参照                                                                     |
| `stage`       | ステージ名、またはそのリスト                                                | 変わったステージ。`stage_change` で使われます                                                                                          |
| `change`      | `added` または `removed`                                                    | ステージが追加されたか削除されたか。`stage_change` で使われます                                                                        |
| `food`        | `true`                                                                      | アイテムが任意の食べ物であることを表します。`item` が使える場所ならどこでも使えます                                                    |
| `kinds`       | `living`、`projectile`、`arrow`、`nonliving` のいずれか、またはそのリスト   | エンティティの種類です。`entity_spawn` でのみ使えます。指定がない場合は `living` のみが一致し、パックのモブは生物として数えられます    |
| `team`        | チーム名、またはそのリスト                                                  | イベントに関係するプレイヤーまたはエンティティのチームです                                                                             |
| `claim`       | プレイヤー名またはチーム名、またはそのリスト                                | イベントの位置にあるクレームの所有者です                                                                                               |
| `structure`   | 構造物名、またはそのリスト                                                  | イベントの位置にある構造物です                                                                                                         |
| `season`      | 季節名、またはそのリスト                                                    | 現在の季節です                                                                                                                         |
| `network`     | ネットワーク名、またはそのリスト                                            | `portway_refused` と `portway_arrive` のネットワークです                                                                               |
| `table`       | 戦利品テーブル ID、またはそのリスト                                         | `loot_roll` の戦利品テーブルです                                                                                                       |
| `targetType`  | `chest`、`block`、`entity`、`fishing`、`other` のいずれか、またはそのリスト | `loot_roll` の戦利品テーブルの種類です                                                                                                 |
| `zone`        | ゾーン名、またはそのリスト                                                  | `zone_denied` のゾーンです                                                                                                             |
| `lock`        | ロック名、またはそのリスト                                                  | `item_lock_hit` のアイテムロックです                                                                                                   |
| `group`       | グループ名、またはそのリスト                                                | `turn_start` と `turn_end` のターングループです                                                                                        |
| `data`        | データキー、またはそのリスト                                                | `data_change` で変わったデータです                                                                                                     |

ブロックを持たないイベントは、`block` フィルターに決して一致しません。そのため、`block` キーを持つ `entity_hurt`、`entity_spawn`、`entity_despawn`、`player_login` の項目は、決して実行されません。

`item` フィルターが確認するのは、次の者のメインハンドです:

- `entity_hurt` と `loot_drop`: 攻撃者のメインハンド（攻撃者はモブの場合もあります）
- `block_break`、`player_login`、`block_harvest` と `weight_tier`: プレイヤーのメインハンド
- `block_place`: プレイヤーがブロックを置いた手。設置者がプレイヤーでない場合は、設置者のメインハンド
- `item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss` と `trade`: イベントが対象とするスタック。使われた、作られた、拾われた、捨てられた、または取引で受け取られたもの

すべてのイベントの種類は、下に挙げる値のほかに `pos`、`entity`、`player`、`item` を受け取るので、スクリプトはどのイベントで実行されるかを知る必要がありません。`pos` はイベントの位置です（`server_tick` と `map_reset` では、ワールドの原点）。`entity` はイベントが対象とするエンティティで、なければ `null` です。`player` は、そのエンティティがプレイヤーならそのエンティティで、そうでなければ攻撃者や倒した者など、イベントの背後にいるプレイヤーです。なければ `null` です。`item` は `item` フィルターが確認するスタックで、なければ空です。下に挙げる値は、イベントが自ら追加または名付ける値です。`mod_event` は、そのイベントから同じ4つを受け取ります。

イベントの種類:

| イベント             | 発生するとき                                                                                                                                                                                                                                                                                                         | スクリプトが受け取る値                                                                                                                                    | `"cancel"` が効くか                          |
| -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------- |
| `block_place`        | ブロックが置かれたとき                                                                                                                                                                                                                                                                                               | `rdpl`、`pos`、`state`、`entity`（置いた者）                                                                                                              | はい                                         |
| `block_break`        | プレイヤーがブロックを壊したとき                                                                                                                                                                                                                                                                                     | `rdpl`、`pos`、`state`、`player`                                                                                                                          | はい                                         |
| `entity_hurt`        | プレイヤーを含む生きているエンティティが、ダメージを受けようとしているとき。そのダメージに無敵のもの、すでに死んでいるもの、火のダメージに耐性のあるものは除きます                                                                                                                                                   | `rdpl`、`entity`、`attacker`、`damageType`、`amount`、`hurt`                                                                                              | はい                                         |
| `entity_spawn`       | モブが初めてワールドに加わったとき（プレイヤーは除く）                                                                                                                                                                                                                                                               | `rdpl`、`entity`                                                                                                                                          | はい。そのエンティティは現れません           |
| `entity_despawn`     | モブがデスポーンしたとき、またはエンティティのバリアントの時間制限による削除で消えたとき                                                                                                                                                                                                                             | `rdpl`、`entity`                                                                                                                                          | はい                                         |
| `entity_tick`        | プレイヤー以外の読み込まれたエンティティそれぞれについて、`every` ティック（20）ごとに発生します。フィルター: `entity`、`dimension`、`biomes`、`caveRegions`                                                                                                                                                         | `rdpl`、`entity`、`pos`、`tick`、`dimension`                                                                                                              | いいえ                                       |
| `projectile_hit`     | 矢、火の玉、投げたアイテムがエンティティかブロックに当たったときに発生します。`entity` は発射物なので、フィルターの `entity` には `minecraft:arrow` のように発射物の名前を書きます。フィルター: `entity`、`dimension`、`biomes`                                                                                      | `rdpl`、`entity`（発射物）、`shooter`、`target`、`hit`（`"entity"` または `"block"`）、`pos`、`player`（プレイヤーが撃ったとき）                          | はい。衝突で止まります                       |
| `player_login`       | プレイヤーが参加したとき                                                                                                                                                                                                                                                                                             | `rdpl`、`player`                                                                                                                                          | いいえ                                       |
| `player_tick`        | `every` ティックごとに、プレイヤーごとにティックの後                                                                                                                                                                                                                                                                 | `rdpl`、`player`、`pos`                                                                                                                                   | いいえ                                       |
| `server_tick`        | `every` ティックごとに、1回だけティックの後                                                                                                                                                                                                                                                                          | `rdpl`（オーバーワールド）、`tick`（ワールド時刻）                                                                                                        | いいえ                                       |
| `dimension_change`   | プレイヤーが別のディメンションに到着したとき                                                                                                                                                                                                                                                                         | `rdpl`、`player`、`from`、`to`（`minecraft:the_nether` などのディメンション名）                                                                           | いいえ                                       |
| `loot_drop`          | モブが死に、そのドロップが現れようとしているとき（`"cancel"` でドロップを消去します）                                                                                                                                                                                                                                | `rdpl`、`entity`、`attacker`、`damageType`（ダメージの種類のメッセージID）、`drops`                                                                       | はい                                         |
| `loot_roll`          | 戦利品テーブルが抽選され、そのドロップが現れようとしているとき。チェスト、ブロック、モブ、釣りの獲物、ギフト、バーター、掘り出しのいずれか。`"cancel"` でドロップを消します                                                                                                                                          | `rdpl`、`pos`、`entity`、`player`、`drops`、`table`、`targetType`                                                                                         | はい。ドロップを消します                     |
| `entity_travel`      | エンティティが別のディメンションへ移動しようとしているとき                                                                                                                                                                                                                                                           | `rdpl`、`entity`、`from`、`to`（`minecraft:the_nether` などのディメンション名）                                                                           | はい。エンティティはそのままその場に残ります |
| `mod_event`          | `class` で指定したイベントがサーバーで発生したとき                                                                                                                                                                                                                                                                   | `rdpl`、`event`、`player`                                                                                                                                 | はい。そのイベントがキャンセルできる場合     |
| `pregen_done`        | 事前生成が終わったとき。停止した事前生成では発生しません                                                                                                                                                                                                                                                             | `rdpl`                                                                                                                                                    | いいえ                                       |
| `map_reset`          | マップのリセットが終わったとき                                                                                                                                                                                                                                                                                       | `rdpl`、`swept`                                                                                                                                           | いいえ                                       |
| `firework_burst`     | `firework` を持つアイテムのロケットが爆発したとき                                                                                                                                                                                                                                                                    | `rdpl`、`firework`、`pos`                                                                                                                                 | いいえ                                       |
| `bell_ring`          | パックのベルブロックが鳴ろうとしているとき（クリック、発射物、レッドストーンによる。`"cancel"` で鳴るのを止める）                                                                                                                                                                                                    | `rdpl`、`pos`、`state`、`player`（誰も鳴らさなかった場合はなし）                                                                                          | はい。ベルは鳴りません                       |
| `portal_lit`         | ディメンションのポータルの枠が点火されたとき（点火器または液体による）                                                                                                                                                                                                                                               | `rdpl`、`pos`（最初のポータルブロック）、`player`（液体の場合はなし）、`portal`                                                                           | いいえ                                       |
| `portal_travel`      | プレイヤーがディメンションのポータルブロックを通過したとき                                                                                                                                                                                                                                                           | `rdpl`、`pos`、`player`、`portal`                                                                                                                         | いいえ                                       |
| `gate_unlock`        | プレイヤーに対してゲートが開いたとき。`gate_open` と同時                                                                                                                                                                                                                                                             | `rdpl`、`player`、`gate`                                                                                                                                  | いいえ                                       |
| `gate_refused`       | ゲートがプレイヤーを追い返したとき                                                                                                                                                                                                                                                                                   | `rdpl`、`player`、`gate`                                                                                                                                  | いいえ                                       |
| `portway_activate`   | プレイヤーがポートウェイを右クリックして起動したとき                                                                                                                                                                                                                                                                 | `rdpl`、`pos`、`player`、`portway`、`network`                                                                                                             | いいえ                                       |
| `portway_travel`     | ポートウェイの移動がすべての確認を通過し、これから起こるとき                                                                                                                                                                                                                                                         | `rdpl`、`player`、`from`（出発するポートウェイ。アイテムの場合は空）、`to`（行き先）、`portway`（行き先）、`network`                                      | はい。移動は拒否されます                     |
| `board_move`         | ボードゲームで、プレイヤーまたはコンピューターが一手指したときに発生します                                                                                                                                                                                                                                           | `rdpl`, `pos`, `player`（動かした側を持つ最初のオンラインのプレイヤー。コンピューターが動かした場合は空）, `board`, `game`, `side`, `from`, `to`, `piece` | いいえ                                       |
| `board_end`          | ボードゲームが終了したときに発生します。結果、投了、合意、時計切れのいずれによる場合も含みます。`game board end` でボードを終了しても発生しません                                                                                                                                                                    | `rdpl`, `pos`, `board`, `game`, `winner`（勝った側の名前、または `draw`）, `reason`                                                                       | いいえ                                       |
| `container_open`     | プレイヤーがパックのコンテナーのブロックを開いたときに発生します                                                                                                                                                                                                                                                     | `rdpl`、`pos`、`player`、`container`                                                                                                                      | はい                                         |
| `gate_open`          | ゲートがプレイヤーのために開いたときに発生します                                                                                                                                                                                                                                                                     | `rdpl`, `player`, `gate`                                                                                                                                  | いいえ                                       |
| `card_show`          | カードのルールがプレイヤーにカードを見せたときに発生します                                                                                                                                                                                                                                                           | `rdpl`, `player`, `card`                                                                                                                                  | いいえ                                       |
| `hearts_change`      | プレイヤーにハートの報酬または損失が与えられたときに発生します                                                                                                                                                                                                                                                       | `rdpl`, `player`, `reward`（エントリの `id`）, `loss`                                                                                                     | いいえ                                       |
| `player_downed`      | プレイヤーは死亡する代わりにダウンします。「ダウン」の項を参照                                                                                                                                                                                                                                                       | `rdpl`, `player`, `by`（攻撃を与えたエンティティ。なければ空）                                                                                            | いいえ                                       |
| `player_revived`     | ダウンしたプレイヤーがチームメイトに蘇生されたときに発生します                                                                                                                                                                                                                                                       | `rdpl`, `player`, `by`（蘇生した相手）                                                                                                                    | いいえ                                       |
| `exposure_level`     | プレイヤーの特定の危険に対するレベルが上がったり下がったりしたときに発生します                                                                                                                                                                                                                                       | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                  | いいえ                                       |
| `order_done`         | 作業指示が完了したときに発生します。報酬を受け取るプレイヤーごとに1回ずつ発生します                                                                                                                                                                                                                                  | `rdpl`, `player`, `sign`（指示の `sign` の単語）                                                                                                          | いいえ                                       |
| `round_start`        | チームが配置された後、ラウンドが始まったときに発生します                                                                                                                                                                                                                                                             | `rdpl`                                                                                                                                                    | いいえ                                       |
| `round_end`          | ラウンドが終了したときに発生します。時間、スコア、勝者、リセットのいずれによる場合も含みます                                                                                                                                                                                                                         | `rdpl`, `objective`（終了した目標）, `winner`（勝ったチームまたはプレイヤーの表示名。勝者がいなければ空）                                                 | いいえ                                       |
| `team_join`          | プレイヤーがコマンド、カード、選択、抽選によってチームに参加したときに発生します                                                                                                                                                                                                                                     | `rdpl`, `player`, `team`（チームの名前）, `teamName`（表示名）                                                                                            | いいえ                                       |
| `team_leave`         | 別のチームへ移る場合も含め、プレイヤーがチームから離れたときに発生します                                                                                                                                                                                                                                             | `rdpl`, `player`, `team`（チームの名前）, `teamName`（表示名）                                                                                            | いいえ                                       |
| `intro_done`         | プレイヤーがワールドの導入を終えたときに発生します                                                                                                                                                                                                                                                                   | `rdpl`, `player`                                                                                                                                          | いいえ                                       |
| `player_logout`      | プレイヤーが退出したときに発生します                                                                                                                                                                                                                                                                                 | `rdpl`, `player`                                                                                                                                          | いいえ                                       |
| `player_respawn`     | プレイヤーがリスポーンしたときに発生します                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                          | いいえ                                       |
| `player_death`       | プレイヤーが死亡するときに発生します                                                                                                                                                                                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                | いいえ                                       |
| `entity_death`       | プレイヤー以外の生きているエンティティが死亡するときに発生します                                                                                                                                                                                                                                                     | `rdpl`、`entity`、`attacker`、`damageType`                                                                                                                | はい                                         |
| `entity_phase`       | エンティティの種類が別の体力のフェーズに移ったとき、または基本の状態に戻ったときに発生します。「フェーズ」の項を参照。プレイヤーには発生しません                                                                                                                                                                     | `rdpl`, `entity`, `from`, `to`（フェーズの番号。基本の状態は `0`）                                                                                        | いいえ                                       |
| `block_interact`     | プレイヤーがブロックを右クリックしたときに発生します                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                        | はい                                         |
| `item_use`           | プレイヤーが空中またはブロック上でアイテムを右クリックしたときに発生します。ブロックをクリックした場合は、ブロック用とアイテム用の2回発生することがあります                                                                                                                                                          | `rdpl`、`pos`（空中をクリックした場合は null）、`player`、`item`、`hand`、ブロックをクリックした場合は `state`                                            | はい                                         |
| `block_click`        | プレイヤーがブロックを左または右クリックしたときに発生します（`"cancel"` で止める）                                                                                                                                                                                                                                  | `rdpl`、`pos`、`state`、`player`、`hand`、`button`                                                                                                        | はい                                         |
| `entity_interact`    | プレイヤーがエンティティを右クリックしたときに発生します（`"cancel"` で止める）                                                                                                                                                                                                                                      | `rdpl`、`entity`、`player`、`hand`                                                                                                                        | はい                                         |
| `chat`               | プレイヤーがチャットメッセージを送信したときに発生します。スクリプトが文字列 `"cancel"` を返すとメッセージはキャンセルされ、ほかの文字列を返すと、その文字列がメッセージに置き換わります                                                                                                                             | `rdpl`、`player`、`message`                                                                                                                               | はい                                         |
| `command_run`        | コマンドが実行されようとしているときに発生します（`"cancel"` で止める）                                                                                                                                                                                                                                              | `rdpl`、`command`、`args`、`sender`、`player`（プレイヤーが送った場合）                                                                                   | はい                                         |
| `explosion`          | 爆発でブロックが壊れようとしているときに発生します。`"cancel"` でブロックは残りますが、エンティティはダメージを受けます                                                                                                                                                                                              | `rdpl`、`pos`、`blocks`、`entity`                                                                                                                         | はい                                         |
| `advancement`        | プレイヤーが進捗を獲得したときに発生します                                                                                                                                                                                                                                                                           | `rdpl`、`player`、`id`                                                                                                                                    | いいえ                                       |
| `container_close`    | プレイヤーがパックのコンテナブロックを閉じたときに発生します                                                                                                                                                                                                                                                         | `rdpl`、`pos`、`player`、`container`                                                                                                                      | いいえ                                       |
| `inventory_change`   | プレイヤーのインベントリのスロットが変わったときに発生します。チェストなどの画面が開いている間の変化は、閉じたときに通知されます                                                                                                                                                                                     | `rdpl`、`player`、`slot`、`item`                                                                                                                          | いいえ                                       |
| `server_started`     | サーバーが起動したときに発生します                                                                                                                                                                                                                                                                                   | `rdpl`（オーバーワールド）                                                                                                                                | いいえ                                       |
| `server_stopping`    | サーバーが停止しようとしているときに発生します                                                                                                                                                                                                                                                                       | `rdpl`（オーバーワールド）                                                                                                                                | いいえ                                       |
| `level_tick`         | 各ディメンションで、`every` ティック（20）ごとに発生します                                                                                                                                                                                                                                                           | `rdpl`、`tick`、`dimension`                                                                                                                               | いいえ                                       |
| `block_random_tick`  | ブロックがランダムティックを受けたときに発生します                                                                                                                                                                                                                                                                   | `rdpl`、`pos`、`state`                                                                                                                                    | いいえ                                       |
| `detector_change`    | パックのブロックで `detector` のキーを持つものが、レッドストーンの電力がオンまたはオフになったときに発生します。フィルター: `detector`、`dimension`、`block`、`biomes`、`caveRegions`                                                                                                                                | `rdpl`、`pos`、`state`、`detector`、`powered`                                                                                                             | いいえ                                       |
| `block_fall_start`   | ブロックが落下し始めたときに発生します                                                                                                                                                                                                                                                                               | `rdpl`、`pos`、`state`、`entity`                                                                                                                          | いいえ                                       |
| `block_fall_end`     | 落下するブロックが着地し、着地地点に置かれたときに発生します。代わりにブロックが壊れた場合は発生しません                                                                                                                                                                                                             | `rdpl`、`pos`、`state`、`entity`                                                                                                                          | いいえ                                       |
| `block_pick`         | クリエイティブのプレイヤーが中ボタンでブロックを選んだときに発生します                                                                                                                                                                                                                                               | `rdpl`、`pos`、`state`、`item`、`player`                                                                                                                  | いいえ                                       |
| `item_consume`       | プレイヤーが食べる、飲むなどのアイテムの使用を終えたときに発生します                                                                                                                                                                                                                                                 | `rdpl`、`player`、`item`、`phase`（`"start"` または `"finish"`）                                                                                          | `start` のときはい                           |
| `item_craft`         | プレイヤーが作業台またはかまどから、クラフトまたは精錬されたアイテムを取り出したときに発生します                                                                                                                                                                                                                     | `rdpl`, `player`, `item`, `source`（`"craft"` または `"smelt"`）                                                                                          | いいえ                                       |
| `item_pickup`        | プレイヤーが落ちているアイテムを拾ったときに発生します                                                                                                                                                                                                                                                               | `rdpl`、`player`、`item`、`phase`（`"before"` または `"after"`）                                                                                          | `before` のときはい                          |
| `item_toss`          | プレイヤーがアイテムを落としたときに発生します                                                                                                                                                                                                                                                                       | `rdpl`、`player`、`item`                                                                                                                                  | はい                                         |
| `block_harvest`      | プレイヤーが右クリックで実った作物を収穫したときに発生します。「右クリックでの収穫」の項を参照                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`（収穫される前の作物）, `player`, `fortune`, `replant`                                                                              | いいえ                                       |
| `trade`              | プレイヤーが村人との取引を完了したときに発生します                                                                                                                                                                                                                                                                   | `rdpl`, `entity`（村人）, `player`, `item`（プレイヤーが受け取ったもの）, `bought`, `boughtSecond`, `sold`（取引のアイテムスタック）                      | いいえ                                       |
| `weight_tier`        | プレイヤーの所持重量がアイテム重量ルールの別の段階に移ったとき、またはどの段階からも外れたときに発生します                                                                                                                                                                                                           | `rdpl`, `player`, `from`, `to`（段階の番号は `0` から数えます。段階がない場合は `-1`）                                                                    | いいえ                                       |
| `structure_place`    | パックの構造物がワールドに書き込まれたときに発生します。構造マップ、ダンジョン、村の区画が対象です。構造物ごとに、その起点を含むチャンクで1回発生し、ワールドの生成中に実行されます                                                                                                                                  | `rdpl`, `pos`（構造物の起点）, `id`（構造物のキー）, `dimension`                                                                                          | いいえ                                       |
| `structure_respawn`  | リスポーンする構造物がリセットされたときに発生します（その `respawn` ルールが実行されました）                                                                                                                                                                                                                        | `rdpl`, `pos`（構造物の起点）, `id`（構造物のキー）, `dimension`                                                                                          | いいえ                                       |
| `raid_start`         | プレイヤーは関係せず、レイドが始まったときに発生します                                                                                                                                                                                                                                                               | `rdpl`, `raid`（レイドのID）, `waves`（波の数）                                                                                                           | いいえ                                       |
| `raid_wave`          | プレイヤーは関係せず、レイドの波が到着したときに発生します                                                                                                                                                                                                                                                           | `rdpl`, `raid`, `wave`（到着した波）, `waves`                                                                                                             | いいえ                                       |
| `raid_end`           | プレイヤーは関係せず、レイドが勝利または敗北で終了したときに発生します                                                                                                                                                                                                                                               | `rdpl`, `raid`, `wave`, `waves`, `won`（勝利の場合は `true`）                                                                                             | いいえ                                       |
| `dialog_pick`        | プレイヤーが返答を選んだときに発生します。`sets`、`runs`、`card`、`loot` の後で、会話が次のノードへ進む前に発生します                                                                                                                                                                                                | `rdpl`, `dialog`, `node`, `reply`（選ばれた番号）, `text`（返答の文）                                                                                     | いいえ                                       |
| `dialog_end`         | 会話が終了したときに発生します。`closes` の関数が実行された後です                                                                                                                                                                                                                                                    | `rdpl`, `dialog`, `node`                                                                                                                                  | いいえ                                       |
| `environment_change` | コマンドまたは季節によって、ディメンションで環境が有効になったり無効になったりしたときに発生します。保存されたワールドを読み込んでも発生しません                                                                                                                                                                     | `rdpl`, `dimension`, `environment`（最初に有効になった環境。なければ空）, `entered` と `left`（名前のリスト）, `pos`（ディメンションのスポーン地点）      | いいえ                                       |
| `dice_roll`          | `/rdplserver game` の出目、または `rolls` を持つアイテムの出目が、そのカードのルールの後に通知されたときに発生します                                                                                                                                                                                                 | `rdpl`, `pos`, `player`（コンソールまたはコマンドブロックの場合はなし）, `what`, `total`                                                                  | いいえ                                       |
| `key_press`          | プレイヤーがパックのキーバインドを押したときに発生します。キーバインドの `runs` が始まった後です。キーバインドの `cooldown` が先に適用されるため、その間の押下では何も発生しません。キーバインドファイルを参照                                                                                                       | `rdpl`、`player`、`keybind`（キーバインドのID）                                                                                                           | いいえ                                       |
| `stage_change`       | プレイヤーにステージが追加されたり、そこから削除されたりしたときに発生します。コマンド、スクリプト、ほかのModによるもので、パックのタグのステージ、またはインストールされている場合はGameStagesに対するものです。実際に変わったときに1回ずつ発生し、プレイヤーがすでに持っているステージを追加しても何も発生しません | `rdpl`、`player`、`stage`（ステージ名）、`change`（`"added"` または `"removed"`）、`added`（追加されたステージでは `true`）                               | いいえ                                       |
| `air_click`          | プレイヤーが何もないところを左クリックしたときに発生します。腕は振られますが、ブロックもエンティティへのヒットもありません。メインハンドに対してだけ発生し、同じティックでエンティティやブロックに当たったとき、サーバーがプレイヤーの到達範囲内でブロックを見つけたとき、観戦者の場合は決して発生しません           | `rdpl`、`player`、`hand`、`button`（`"left"`）                                                                                                            | いいえ                                       |
| `claim_enter`        | プレイヤーがクレームに入ったときに発生します                                                                                                                                                                                                                                                                         | `rdpl`、`player`、`claim`                                                                                                                                 | いいえ                                       |
| `claim_leave`        | プレイヤーがクレームから出たときに発生します                                                                                                                                                                                                                                                                         | `rdpl`、`player`、`claim`                                                                                                                                 | いいえ                                       |
| `claim_denied`       | クレームによってプレイヤーが止められたときに発生します                                                                                                                                                                                                                                                               | `rdpl`、`player`、`claim`                                                                                                                                 | いいえ                                       |
| `zone_denied`        | ゾーンのルールによってプレイヤーが止められたときに発生します。フィルター：`zone`                                                                                                                                                                                                                                     | `rdpl`、`player`、`zone`                                                                                                                                  | いいえ                                       |
| `item_lock_hit`      | アイテムロックによってプレイヤーが止められたときに発生します。フィルター：`lock`                                                                                                                                                                                                                                     | `rdpl`、`player`、`lock`、`item`（ロックされたスタック）                                                                                                  | いいえ                                       |
| `carry_pickup`       | プレイヤーがブロックを拾って運ぶときに発生します                                                                                                                                                                                                                                                                     | `rdpl`、`player`、`item`（ブロック）                                                                                                                      | いいえ                                       |
| `carry_putdown`      | プレイヤーが運んでいるブロックを置いたときに発生します                                                                                                                                                                                                                                                               | `rdpl`、`player`、`item`（ブロック）                                                                                                                      | いいえ                                       |
| `soulbound_keep`     | プレイヤーが魂に結びついたアイテムを保持したときに発生します                                                                                                                                                                                                                                                         | `rdpl`、`player`、`slot`、`item`                                                                                                                          | いいえ                                       |
| `sleep_start`        | プレイヤーがベッドを使おうとしたとき、ゲーム自身の確認より前に発生するため、その後ゲームが睡眠を拒否した場合にも発生します                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                          | いいえ                                       |
| `sleep_end`          | プレイヤーが目を覚ますときに発生します                                                                                                                                                                                                                                                                               | `rdpl`、`player`                                                                                                                                          | いいえ                                       |
| `first_join`         | プレイヤーが初めて参加したときに発生します                                                                                                                                                                                                                                                                           | `rdpl`、`player`                                                                                                                                          | いいえ                                       |
| `data_change`        | データの値が変わったときに発生します。フィルター：`data`                                                                                                                                                                                                                                                             | `rdpl`、`player`、`data`                                                                                                                                  | いいえ                                       |
| `gate_spent`         | ゲートが消費されたときに発生します。フィルター：`gate`                                                                                                                                                                                                                                                               | `rdpl`、`player`、`gate`                                                                                                                                  | いいえ                                       |
| `biome_enter`        | プレイヤーがバイオームに入ったときに発生します                                                                                                                                                                                                                                                                       | `rdpl`、`player`、`biome`                                                                                                                                 | いいえ                                       |
| `structure_enter`    | プレイヤーが構造物に入ったときに発生します                                                                                                                                                                                                                                                                           | `rdpl`、`player`、`structure`                                                                                                                             | いいえ                                       |
| `cave_region_enter`  | プレイヤーが洞窟の領域に入ったときに発生します                                                                                                                                                                                                                                                                       | `rdpl`、`player`、`region`                                                                                                                                | いいえ                                       |
| `portway_refused`    | ポートウェイでの移動が拒否されたときに発生します。フィルター：`portway`、`network`                                                                                                                                                                                                                                   | `rdpl`、`player`、`portway`、`network`、`reason`                                                                                                          | いいえ                                       |
| `portway_arrive`     | プレイヤーがポートウェイで到着したときに発生します。フィルター：`portway`、`network`                                                                                                                                                                                                                                 | `rdpl`、`player`、`portway`、`network`、`reason`                                                                                                          | いいえ                                       |
| `turn_start`         | ターンが始まるときに発生します。プレイヤーはいません。フィルター：`group`                                                                                                                                                                                                                                            | `rdpl`、`group`                                                                                                                                           | いいえ                                       |
| `turn_end`           | ターンが終わるときに発生します。プレイヤーはいません。フィルター：`group`                                                                                                                                                                                                                                            | `rdpl`、`group`                                                                                                                                           | いいえ                                       |
| `season_change`      | 季節が変わるときに発生します。プレイヤーはいません                                                                                                                                                                                                                                                                   | `rdpl`、`season`、`from`、`to`                                                                                                                            | いいえ                                       |
| `craft_denied`       | プレイヤーのクラフトが止められたときに発生します                                                                                                                                                                                                                                                                     | `rdpl`、`player`、`rule`、`output`                                                                                                                        | いいえ                                       |

スクリプトの最後の値が文字列 `"cancel"` のとき、表で `"cancel"` が効くと示されたイベントはキャンセルされます。`item_consume` と `item_pickup` は例外で、それぞれ `phase` で区別される2回発生します。`cancel` または `denyCancels` を持つエントリは `start` または `before` で実行され、それ以外のエントリは `finish` または `after` で実行されるため、`"cancel"` だけを返すスクリプトはこの2つをキャンセルしません。ゾーンのルールやほかのModがすでにキャンセルしたイベントは、スクリプトに届きません。`entity_despawn` は、倒された場合、チャンクのアンロック、`/kill` では発生せず、Peaceful がモブを取り除いたときにも発生しません。

フィルターキーを持つすべてのイベントは、`dimension`、`biomes`、`caveRegions`、`structure`、`season`、`claim` を読みます。プレイヤーやエンティティが関係する場合は、`team` と `rank` も読みます。例外は2つあります：

- `level_tick`、`environment_change`、`season_change` は `dimension` と `season` のみを読みます。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end`、`pack:` で始まるイベントは、何も読みません。

新しい種類は、一部のフィルターキーだけを読み取ります:

- `player_tick`、`dimension_change`、`chat` と `inventory_change` は `dimension`、`item`、`biomes`、`caveRegions` を読みます。
- `loot_drop`、`entity_travel`、`map_reset`、`pregen_done`、`card_show`、`order_done`、`dialog_pick`、`dialog_end`、`hearts_change`、`player_downed`、`player_revived`、`exposure_level`、`player_logout`、`player_respawn`、`player_death`、`entity_death`、`entity_phase`、`entity_interact`、`item_use`、`item_consume`、`item_craft`、`item_pickup`、`item_toss`、`trade`、`weight_tier`、`team_join`、`team_leave`、`intro_done`、`dice_roll`、`claim_enter`、`claim_leave`、`claim_denied`、`carry_pickup`、`carry_putdown`、`soulbound_keep`、`sleep_start`、`sleep_end`、`biome_enter`、`structure_enter`、`cave_region_enter`、`first_join` と `craft_denied` は `dimension`、`entity`、`item`、`rank`、`biomes` と `caveRegions` を読みます。
- `gate_spent` は `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions` と `gate` を読みます。`zone_denied` は同じキーに `zone` を、`item_lock_hit` は `lock` を、`data_change` は `data` を加えて読みます。`portway_refused` と `portway_arrive` は `portway` と `network` を加えて読みます。
- `turn_start` と `turn_end` は `dimension` と `group` を読みます。`season_change` は `dimension` と `season` を読みます。
- `loot_roll` は `dimension`、`entity`、`table` と `targetType` を読みます。
- `block_interact`、`block_harvest`、`block_place`、`block_break`、`entity_hurt`、`entity_spawn` と `entity_despawn` は、すべてのキーを読みます。
- `block_click` は `dimension`、`block`、`item`、`biomes`、`caveRegions`、`button` を読みます。
- `block_random_tick`、`block_fall_start` と `block_fall_end` は `dimension`、`block`、`biomes`、`caveRegions` を読みます。`block_pick` は `dimension`、`block`、`item`、`biomes` を読みます。
- `bell_ring` は `dimension` と `block` を読みます。
- `entity_tick` と `explosion` は `dimension`、`entity`、`biomes`、`caveRegions` を読みます。`projectile_hit` は `dimension`、`entity`、`biomes` を読みます。ここで `entity` は発射物を指します。
- `structure_place`、`structure_respawn` と `firework_burst` は `dimension`、`biomes`、`caveRegions` を読みます。`environment_change` と `level_tick` は `dimension` を読みます。
- `raid_start`、`raid_wave` と `raid_end` は `dimension` と `raid` を読みます。
- `gate_open`、`gate_unlock` と `gate_refused` は `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions`、`gate` を読みます。`portal_lit` と `portal_travel` は同じキーに `portal` を加えて読みます。`portway_activate` と `portway_travel` は `portway` を、`container_open` は `container` を加えて読みます。`container_close` は `container` だけを読みます。
- `board_move` と `board_end` は `dimension` と `game` を読みます。`command_run` は `dimension` と `command` を読みます。`advancement` は `dimension` と `advancement` を読みます。
- `mod_event` は `dimension` と `rank` を読みます。
- `server_tick`、`server_started`、`server_stopping`、`round_start`、`round_end` と、パックが自ら名付けるスクリプトイベントは、フィルターキーを何も読みません。
- `key_press` は `dimension` と `keybind` を読みます。
- `stage_change` は `dimension`、`entity`、`item`、`rank`、`biomes`、`caveRegions`、`stage`、`change` を読みます。
- `air_click` は `dimension`、`item`、`biomes`、`caveRegions` を読みます。

`rank` は、ランク定義のキー、またはそのリストを取ります。イベントの対象のエンティティがそのランクのどれかを持つと一致します。名前空間のないキーは、フィルターがあるパックファイルの名前空間になります。ランクを持たないエンティティのイベントは、`rank` のフィルターに決して一致しません。`rdpl.rank(entity)` は、そのエンティティのキーを文字列でスクリプトに渡します。ランクがないエンティティには空の文字列を返します。

フィルターにイベントが読まないキーがあると、その項目は飛ばされ、ログには `the <event> event does not read the filter key '<key>', skipping the entry` と出ます。

フィルターのキーとタイミングについての注意:

- `entity` には、エンティティID、`#monster`、`#creature`、`#ambient`、`#water_creature` の種類、そして `#minecraft:skeletons` のような名前空間付きのエンティティタイプタグを指定できます。
- `loot_drop` では、`entity` は死んだモブで、`item` はそのキラーが持っているものです。`entity_travel` では、`entity` は移動するエンティティです。
- `loot_roll` は、戦利品テーブルが抽選されるたびに、無効化されたアイテムのドロップと戦利品の削除が取り除くエントリがなくなった後に一度発生します。モブの死亡テーブルを含め、ゲームの戦利品テーブル呼び出しで抽選されるすべてのテーブルで発生するため、モブが死ぬと `loot_drop` と `loot_roll` の両方が発生します。`entity` はそのテーブルが属するモブで、チェストの場合は空です。`player` はモブを倒したか、チェストを開いたプレイヤーで、どのプレイヤーも抽選を引き起こさなかった場合は空です。`pos` はモブの位置、なければプレイヤーの位置、それもなければワールドの原点です。
- `table` と `targetType` は、1つの値かリストを取ります。`table` は、完全なID（`shrine:chests/vault`）か、名前空間を除いたID（`chests/vault`）に一致します。
- `loot_roll` のスクリプトは、自身のコマンドが引き起こした抽選では再び発生しません。
- `player_tick` と `server_tick` は、`every` で別の指定がない限り、20ティックごとに実行されます。
- キャンセルされた `projectile_hit` は、発射物を飛ばしたままにします。発射物は削除されず、ダメージも与えず、刺さりもしません。このエントリは、発射物が通過するエンティティやブロックごとに1回実行されます。同じ対象の中でのそれ以降のティックはキャンセルされ、再度実行されません。厚い壁の場合は、発射物が横切るブロックごとに1回実行されます。
- `server_tick` は、サーバー全体に対して、オーバーワールドの時計で一定の間隔ごとに一度だけ実行されます。プレイヤーはいません。
- `detector_change` は、ワールドティックの終わりに、ブロックの `powered` 状態が変わった後で発火します。`state` は切り替え後の検出器の状態で、`powered` は新しい値です。プレイヤーがおらず、キャンセルもできないので、`runs` のカードやダイアログには `runsFor` を `everyone`、`dimension`、`claim` のいずれかにする必要があります。すでに電力を受けている場所に置いた検出器は、その既存の電力では発火しません。

新しい種類（`player_tick`、`server_tick`、`dimension_change`、`loot_drop`、`entity_travel`、`mod_event`）のスクリプトが失敗したり、制限時間を超えたりすると、次の再読み込みまでオフになり、ログには `Script <name> is turned off until the next reload` と出ます。古い種類のスクリプトは実行され続けます。

`loot_drop` のスクリプトでは、`drops` はモブがドロップするものの一覧です:

- `drops.size()` は、スタックの数を返します。
- `drops.stack(index)` は、そのインデックスにあるアイテムスタックを返します。
- `drops.remove(index)` は、そのインデックスのスタックを取り除きます。
- `drops.clear()` は、すべてのスタックを取り除きます。
- `drops.add(item, count)` は、モブが死んだ場所に現れるスタックを追加します。

スクリプトは、1回の死亡につき最大32スタックまで追加できます。それ以上追加すると、`A loot_drop script can add at most 32 stacks` というメッセージのエラーになります。不明なアイテムや個数が1未満の場合は、`Unknown item` というメッセージのエラーになります。どちらもほかのスクリプトエラーと同じく、スクリプトを止めます。

`loot_roll` では、`drops` は抽選されたテーブルの一覧で、同じメソッドを持ちます。32スタックの上限は抽選ごとで、エラーのメッセージは `A loot_roll script can add at most 32 stacks` です。

`targetType` は `chest`、`block`、`entity`、`fishing`、`gift`、`barter`、`archaeology` のいずれかで、抽選されたテーブルのパスの先頭から取ります。ほかのパスのテーブルの種類は `other` です。

`mod_event` を使うと、スクリプトは別のModのイベント、またはゲーム自身のイベントを、クラス名で聞き取れます。クラスの完全な名前を `class` に書いてください。次の場合、項目は無視され、ログにその旨が出ます:

- `class` がない: `a mod_event needs a class`
- そのクラスが存在しない: `the class <name> was not found`
- 聞き取れるイベントのクラスではない: `the class <name> is not a Forge event`
- `bus` が既知のバスではない: `the bus <bus> is not known, use one of forge, ignoring it`
- クラスが抽象的で `subclasses` が `true` ではない: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`

スクリプトが受け取れるのは、`forge` バスで発行されるイベントだけです。Modバス（`IModBusEvent` を実装するクラス、例: `ModConfigEvent$Loading`）のイベントは、パックの読み込み前のゲーム読み込み中に発生するため受け取れず、ログに `<name> is posted on the mod bus, never on the forge bus, so this entry never runs` という警告が出ます。有効な項目はどれも `mod_event hears <name> on the forge bus` という行をログに出すので、各項目が何を待ち受けているかをログで確認できます。

`subclasses` が `true` でない限り、対象になるのは指定した正確なクラスだけです。`true` の場合、`class` を継承するどのクラスのイベントでも、スクリプトは実行されます。そのときのログの行は `, and every event that extends it` で終わります。

スクリプトはサーバーのスレッドでのみ実行され、イベントのエンティティがいるワールド、またはイベントがワールドを持つ場合はそのワールドで動きます。どちらもないイベントはオーバーワールドで実行されます。スクリプト自身が引き起こした同じクラスのイベントでは、再び実行されません。

スクリプトが受け取るのは `rdpl`、`event`（イベントのオブジェクト）、`player`（イベントが関係するプレイヤー。なければ `null`）です。`every` とほかのキーは、どのイベントでも同じように働きます。`"cancel"` の結果は、キャンセルできるイベントをキャンセルします。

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

mod がサーバーのスレッドでリスナーを呼んだ場合、スクリプトはその場で実行されます。クライアントのメインスレッドからの呼び出しは破棄されます。サーバーの稼働中にそれ以外のスレッドから呼ばれた場合は、256件まで待ち行列に入り、次のサーバーティックで実行されます。mod にはその場でデフォルト値が返されます。待ち行列がいっぱいのときの新しい呼び出しと、サーバーが動いていないときの呼び出しは、破棄されます。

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

`data/<namespace>/keybinds/*.json`（RDPLクライアント）

ファイル名は任意で、読まれるのはフォルダーだけです。複数のファイルは重ねて読み込まれます。各ファイルは1つのキーを宣言します。クライアントは、そのキーを `category` のグループの下で操作設定画面に追加します。

```json
{ "key": "key.keyboard.g", "name": "ギルドの掲示板を開く", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

プレイヤーがキーを押すと、クライアントはキーバインドのIDだけをサーバーに送ります。サーバーは、プレイヤーがいれば、そのプレイヤーについて `runs` を開始し、そのキーバインドの `key_press` のスクリプト項目があれば実行します。どちらも `cooldown` を待ちます。`cooldown` はティック単位で、クライアントとサーバーの両方で確認されます。クライアントは宣言されたどのキーが押されたかを伝えるだけなので、キーバインドにクライアントのスクリプトや許可値の一覧は要りません。

キーバインドのIDは、名前空間とファイル名（`.json` を除く）で、例えば `mypack:board` です。`key_press` の項目は `keybind` フィルターキーでそれを指定します。

`command` は、バニラのクライアントにパックのコマンドで同じ動作を与えます。そのコマンドを実行すると、キーを押したときと同じ動作になり、同じ `cooldown`、同じ関数、同じ `key_press` の項目が使われます。コマンドは `/reload` の後、または再起動後に現れます。`/rdplserver reload` だけでは現れません。

キーバインドはRDPLクライアントの機能で、テクスチャーと同じく、バニラのクライアントにはそのキーは付きません。ゲームの実行中にキーバインドのファイルを追加または削除した場合は、再起動が必要です。

| キー       | 必須   | 値               | デフォルト | 役割                                                                                                                                                                                                                                        |
| ---------- | ------ | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | はい   | キー名           | なし       | `key.keyboard.g` や `key.mouse.left` のような、バニラのキー名です。マウスのボタンも使えます。不明な名前はログに記録され、キーは登録されません                                                                                               |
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

`data/<namespace>/hud/*.json`（RDPLクライアント）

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

| キー       | 必須   | 値                                  | デフォルト | 役割                                                                                                                                                                              |
| ---------- | ------ | ----------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | いいえ | 同期値の名前                        | なし       | 下のキーが確認する同期値です。`synced` がなければ、下のキーは何も確認しません                                                                                                     |
| `is`       | いいえ | テキスト、数値、または true/false   | なし       | `synced` と使うと、値がこれと等しくなければなりません                                                                                                                             |
| `isNot`    | いいえ | テキスト、数値、または true/false   | なし       | `synced` と使うと、値がこれと等しくてはいけません                                                                                                                                 |
| `atLeast`  | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これ以上でなければなりません                                                                                                                       |
| `atMost`   | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これ以下でなければなりません                                                                                                                       |
| `above`    | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これを超えていなければなりません                                                                                                                   |
| `below`    | いいえ | 数値                                | なし       | `synced` と使うと、値は数値で、これ未満でなければなりません                                                                                                                       |
| `set`      | いいえ | 真偽値                              | `true`     | `synced` と使うと、`true` は値が設定されていること（デフォルト値によるものも含む）を求めます。`false` は、値が設定されていない間だけ行を表示します                                |
| `data`     | いいえ | 1つの確認、またはそのリスト         | なし       | 同期データの節のとおりの確認で、すべてが成り立つ必要があります                                                                                                                    |
| `stage`    | いいえ | ステージ名、またはリスト            | なし       | クライアントがリストのすべてのステージを持っている間だけ表示します                                                                                                                |
| `notStage` | いいえ | ステージ名、またはリスト            | なし       | クライアントがリストのどれかのステージを持っている間は非表示です                                                                                                                  |
| `holds`    | いいえ | アイテムID、`#` のタグ、または `*`  | なし       | メインハンドまたはオフハンドが一致するアイテムを持っている間だけ表示します                                                                                                        |
| `screen`   | いいえ | `none`、`any`、または画面のクラス名 | `any`      | `none` は画面が開いていないときだけ表示し、`any` は画面が開いているときだけ表示します。`InventoryScreen` のようなクラス名は、その画面に一致します（大文字と小文字は区別しません） |
| `when`     | いいえ | オブジェクト                        | なし       | [クライアントイベント](#クライアントイベント)と同じ条件です。サーバーのみのキーはエラーを1つ記録して無視され、ほかのキーは引き続き有効です                                        |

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

`data/<namespace>/scripts/client/*.json`（RDPLクライアント）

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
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
| `sound`      | いいえ                  | サウンドイベントのID                                    | なし       | このサウンドをUIカテゴリで、位置なしに鳴らします。登録されていないIDはログに一度記録され、何も鳴りません                                   |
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
| `bus`        | いいえ                  | `forge`                                                 | `forge`    | クラスが発行されるイベントバスです。`forge` のみを受け付けます。`client_event` のみです                                                    |
| `subclasses` | いいえ                  | 真偽値                                                  | `false`    | `true` にすると、`class` を継承するすべてのイベントクラスについても項目が実行されます。`client_event` のみです                             |

クライアントは、`biomes`、`dimension`、時計のキー、`season`、`environments`、`advancement`、`gameMode`、`worn`、`holds`、`data`、ステージのタグ、`team`、`notTeam`、`anyTeam`、`dietAtLeast` を確認できます。`structures`、`caveRegions`、`gate`、`portway`、`network`、`via`、そして `scoreAtLeast`、`luckAtLeast`、`luckAtMost` を伴う `objective` は確認できません。これらを使う項目はエラーとともにスキップされます。そのような項目はログに `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry` と記録されます。残りの `when` のキーはサーバーと同じように使います。`script` を持つ `when` も拒否されます。ログには `a client event cannot use a when script, ignoring the entry` と出ます。

#### クライアントスクリプト

`script` または `scriptFile` を持つクライアントの項目は、項目の `filter` と `when` を通った後、イベントが発生するたびにクライアントスレッドでそれを実行します。スクリプトが受け取るのは、クライアントの [rdplオブジェクト](#クライアントのrdplオブジェクト)、`player`（注記のある場合は `null` も可）、そして種類ごとの値です:

| 種類                                                           | スクリプトが追加で受け取るもの                                                                                                                                       | `"cancel"` の結果                                              |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- |
| `client_start`、`client_login`、`client_logout`、`client_tick` | それ以上はありません。`client_start` と `client_logout` にはプレイヤーがいないため、`player` は `null` です                                                          | 項目自身の `show`、`hide`、`sound` を飛ばします                |
| `tooltip`                                                      | `item`（スタック）、`lines`（ツールチップの行のリストで、スクリプトがその場で編集します）、`advanced`（F3+Hがオンのとき `true`）。`filter.item` でアイテムを選びます | なし                                                           |
| `screen_open`                                                  | `screen`（新しい画面の単純なクラス名、たとえば `InventoryScreen`）と `title`（画面の `getTitle()` の文字。空のこともあります）                                       | 画面は開かず、後の項目は実行されません                         |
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

`data/<namespace>/scripts/registries/*.json`

ファイル名は自由に決められます。RDPLはフォルダー内のJSONファイルをすべて読み込み、複数のファイルの項目はどれも適用されます。レジストリのスクリプトは、ゲームの読み込み中に、ゲーム組み込みのレジストリの1つにオブジェクトを追加します。パックだけではこれはできません。ブロックやアイテムと同じく、`content` カテゴリーで `load` がオン、`vanillaClients` がオフである必要があります。

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| キー         | 必須         | 値           | デフォルト | 動作                                                                                                                  |
| ------------ | ------------ | ------------ | ---------- | --------------------------------------------------------------------------------------------------------------------- |
| `registry`   | はい         | レジストリ名 | なし       | 追加先のレジストリです（例：`minecraft:item` や `minecraft:block`）。ゲーム自身の組み込みレジストリにだけ追加できます |
| `script`     | どちらか一方 | テキスト     | なし       | 実行するインラインのJavaScript                                                                                        |
| `scriptFile` | どちらか一方 | パス         | なし       | 同じ名前空間の `scripts/` 以下のパスで、`.js` で終わるもの                                                            |

スクリプトは、そのレジストリが登録のために開かれたとき、すべてのModが自分の登録を終えた後に一度だけ実行されます。受け取るものは2つです:

- `registry` は1つのメソッド `register(name, object)` を持ち、`object` を `name` で追加します。
- `java(className)` は、完全なクラス名で指定されたJavaクラスを返すので、スクリプトはオブジェクトを作れます。レジストリのスクリプトだけでなく、すべての種類のスクリプトがこれを受け取ります。存在しないクラスは `The class <name> was not found` で失敗します。

ワールドはまだ存在しないので、スクリプトは `rdpl` を受け取りません。

`register` は、次の場合にオブジェクトを拒否してログに記録し、スクリプトは続きます:

- オブジェクトがそのレジストリの持つ種類でない: `is not a <type>, not registering it`
- 名前が正しいIDでない: `could not be registered: not a valid name`
- 名前がパック自身の名前空間にない: `is not in the pack namespace <namespace>, not registering it`
- 名前がすでに使われている: `is already registered in <registry>, skipping it`
- レジストリ自身がオブジェクトを拒否した: `could not be registered`

成功すると、`Script <name> registered <id> in <registry>` とログに出ます。

RDPLは、次の場合に項目をログに記録して無視します:

- `registry` がない: `needs a registry`
- 項目にスクリプトがない: `needs script or scriptFile`
- スクリプトではそのレジストリに追加できない: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- どのModもそのレジストリを提供していない: `no mod provides the registry '<name>', ignoring it`

失敗した、または時間制限を超えたスクリプトは、次の再読み込みまでオフになります。

この方法で登録されたオブジェクトは、スクリプトが与えたものだけを持ちます。ブロックやアイテムには、それ自身のモデル、テクスチャー、言語エントリーがまだ必要です。

### 定義内のスクリプト

多くの定義は、関数キーのそばにスクリプトを指定できます。その際のスクリプト用キーは、いつも次の4つです。

- `script`：テキストとして直接書くスクリプトです。
- `scriptFile`：`scripts/` の下にある `.js` ファイルのパスです。例: `"scriptFile": "scripts/greet.js"`。`script` と `scriptFile` は両方ではなく、どちらか一方を指定してください。
- `args`：スクリプトが `args` として読む値のオブジェクトです。1つのスクリプトを、それぞれ別の値を持つ多くのエントリで使えます。
- `include`：先に実行される `.js` パスのリストです。同じスコープで実行されるので、その中の関数をスクリプトから使えます。見つからないパスは、`Script <id> not found` としてログに1回記録されます。

キーには2つの形式があります。オブジェクト形式では、関数 ID を取るキーが、`runs` とスクリプト用キーを持つオブジェクトも取ります。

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

フラット形式では、オブジェクトがすでに関数キーを持っています。それが `runs`（ゲートの期限切れでは `function`）で、4つのスクリプト用キーは同じオブジェクトの中に並べて書きます。

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| 場所                            | キー                                         | 形式         |
| ------------------------------- | -------------------------------------------- | ------------ |
| 会話                            | `opens`、`closes`                            | オブジェクト |
| 作業指示                        | `wins`                                       | オブジェクト |
| ワールドテンプレートの設定      | `pregenRuns`、`resetRuns`                    | オブジェクト |
| レイド                          | `starts`、`onWave`、`wins`、`loses`          | オブジェクト |
| チーム                          | `leadRuns`                                   | オブジェクト |
| ボードゲームの結果              | `wins`、`loses`、`draws`                     | オブジェクト |
| デッキ（カードごとに1エントリ） | `runs`                                       | オブジェクト |
| 曝露                            | `onClear`、レベルの `onEnter`                | オブジェクト |
| 液体の反応                      | `function`                                   | オブジェクト |
| ゾーンのルール                  | `enter`、`leave`                             | オブジェクト |
| 花火                            | `detonate`                                   | オブジェクト |
| モブのランクのファイル          | `runs`                                       | フラット     |
| ダメージルールのファイル        | `runs`                                       | フラット     |
| スポーンの置き換えのファイル    | `runs`                                       | フラット     |
| スケジュールのファイル          | `runs`                                       | フラット     |
| 食べ物の種類の段階              | `runs`                                       | フラット     |
| エンティティのフェーズ突入      | `runs` と `leaveRuns`、1つのスクリプトで両方 | フラット     |
| カード                          | `runs`                                       | フラット     |
| 会話の選択肢                    | `runs`                                       | フラット     |
| ブロックのドロップのルール      | `runs`                                       | フラット     |
| モブのドロップのエントリ        | `runs`                                       | フラット     |
| ゲートの期限切れ                | `function`、`onExpire` の中                  | フラット     |
| パックのコマンド                | `runs`                                       | フラット     |

関数とスクリプトの両方が指定されている場合は、関数が先に実行され、そのあとスクリプトが実行されます。例外はカード、会話の選択肢、ゲートの期限切れです。これらでは、スクリプトが先に実行され、`"cancel"` を返すと関数は実行されません。

カード、ゲート、ゾーン、クラフトのルール、会話の開始または選択肢、ブロックのドロップ、モブのドロップ、プレイヤーの戦利品の `when` も、JSON のキーと並べて `script` メンバーを取ります。スクリプトは true または false を返し、条件は true を返したときだけ成立します。モブのドロップでは、`when` はモブを判定し、スクリプトはそれを `entity` として見ます。

`"cancel"` を返すスクリプトは、きっかけをキャンセルできるイベントを取り消します。ダメージルール（ダメージなし）、ゲートの期限切れ（プレイヤーはその滞在の残りの間とどまる）、カード、会話の選択肢（拒否され、会話の節が描き直される）、ブロックまたはモブのドロップのスクリプト（ドロップが消される）、クラフトのルール（クラフトが拒否される）です。

失敗したスクリプトは変更なしとして扱われるため、壊れたスクリプトがその周りの定義を壊すことはありません。失敗するたびに、スクリプトのスタックトレースとともにエラーがログに記録されます。その上限は Mod の設定にある `errorLogLimit` で、それを超えると次の再読み込みまで、スクリプトのエラーはログに記録されません。再読み込みでは、`memory`、スケジュールされた関数、コンパイル済みのスクリプトがまとめて消去されます。

### スクリプトファイルの置き場所

スクリプトに関するものはすべて、パックの `scripts/` フォルダーの下に置きます。イベントの項目は `scripts/events/` に入れます。`.js` ファイルは `scripts/` の下のどこにでも置けて、`scriptFile` の値は名前空間フォルダーの中のパスです。つまり `"scriptFile": "scripts/trophy_altar.js"` は `<namespace>/scripts/trophy_altar.js` を読みます。

次のものも、同じように `script` または `scriptFile` でスクリプトを指定します:

- アイテム（[アイテム](03-blocks-and-items-1.md#アイテム)を参照）
- レシピの書き換えファイル（[レシピの入れ替え](04-crafting-loot-and-trade.md#レシピの入れ替え)を参照）
- パックのコマンド（[パックのコマンド](11-reference.md#パックのコマンド)を参照）

アイテムのスクリプトは、プレイヤーがそのアイテムで右クリックすると、サーバー上で実行されます。受け取るのは `rdpl`、`item`（その手にあるスタック）、`hand`（文字列の `MAIN_HAND` または `OFF_HAND`）です。`"cancel"` という結果は、アイテムの `cooldown` をスキップするだけです。右クリック自体はキャンセルされません。

コマンドのスクリプトが受け取るのは `rdpl`、`sender`（そのメソッドについては[パックのコマンド](11-reference.md#パックのコマンド)を参照）と、引数ごとに1つの変数です。

クライアントのスクリプトの項目は `scripts/client/` に置き、その `.js` ファイルは他と同じく `scripts/` の下に置いて、同じように `scriptFile` で指定します。それらはサーバーではなくクライアントが読み、[クライアントイベント](#クライアントイベント)の一部です。HUDファイルも、パーツのためにスクリプトを指定できます（[HUDスクリプト](#hudスクリプト)を参照）。F3+Tを押すと、それらを再読み込みします。パックを再スキャンし、コンパイル済みのスクリプト、失敗の回数、クライアントの `memory()`、スケジュールされた関数を消去して、ファイルを読み直します。

### rdplオブジェクト

スクリプトは `rdpl` を通してゲームに働きかけます。そのメンバーは次のとおりです:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| メンバー                                             | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `player`                                             | プレイヤー。イベントにプレイヤーがない場合は `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `level`                                              | ワールド                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `runCommand(command)`                                | プレイヤーとして、プレイヤーがいなければワールドのスポーン地点で、権限レベル2のコマンドを実行します。成功すると true を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `give(item, count)`                                  | プレイヤーに、指定の個数のアイテムを与えます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `actionbar(text)`                                    | プレイヤーのアクションバーにテキストを表示します。プレイヤーがいなければ何もしません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `cooldown(item, time)`                               | プレイヤーのそのアイテムを、指定の時間だけクールダウンにします。時間はティック数か、`"500ms"` や `"1.5s"` のようなテキストです（`schedule` を参照）。プレイヤーがいなければ何もしません。不明なアイテム、または数値でもこのようなテキストでもない時間は、プレイヤーの有無にかかわらずスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `card(id, "key=value", ...)`                         | プレイヤーに、引数を付けてカードを表示します。不明なカードIDまたはプレイヤーがいない場合は false を、それ以外は true を返します。`key=value` の形でない引数は無視されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `schedule(time, function)`                           | 指定の時間の後に関数を実行します。1ティック未満にはなりません。時間はティック数か、数値に `ms` または `s` を付けたテキストです。`"500ms"` や `"0.3s"` のように小数も使えます。テキストでは1秒を20ティックとして数え、切り上げます。そのため `"3s"` は60ティック、`"500ms"` は10、`"0.3s"` は6、`"1ms"` は1になります。それ以外のテキスト（例: `"junk"`）はスクリプトエラーになり、`Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done` と記録されて、何も予約されません。同時に待てるのは最大1000件で、それを超えた関数は破棄されます。再読み込みやサーバーの停止で待ち行列は消去されます。プレイヤーのあるイベントで予約された関数は、実行時にそのプレイヤーがオフラインなら破棄されます                                                                                         |
| `data()`, `data(player)`, `teamData(name)`           | `get`、`set`、`has`、`remove` を持つ保存データです。テキスト、数値、真偽値、オブジェクト、配列、アイテムスタック、NBT コンパウンドを保持し、ワールドのセーブに保存されます。`get` はオブジェクトや配列を新しいコピーとして返すので、変更した値は `set` し直して初めて保存されます。スタックはアイテムスタックとして戻ります。`set` は、値に関数やほかの Java オブジェクトがある場合、`rdpl_type` キーを持つオブジェクトの場合、自分自身を含むオブジェクトの場合、16段を超える入れ子の場合、保存時に 64 KB を超える場合にスクリプトエラーを投げ、キー名を示して古い値を残します。数値は常に数値として保存され、バイトにはなりません。`data()` はワールド、`data(player)` はプレイヤー、`teamData(name)` はチームのものです。`data()` と `teamData` は、ワールドに保存先がないとき `null` を返します。プレイヤーがいないときに `data(player)` を呼ぶとスクリプトエラーになります |
| `stack(item, count)`, `stack(saved)`                 | `minecraft:diamond` のようなIDと個数からアイテムスタックを作ります。または、`data()` に保存したNBTコンパウンドのような、保存されたアイテムスタックのコンパウンドから作ります。不明なアイテム、1未満の個数、空の保存コンパウンドはスクリプトエラーになります。このバージョンには `stack(item, count, meta)` はありません。アイテムはメタデータを持たないため、`minecraft:white_wool` のように、アイテムそのものを指定してください。そのスタックはアイテムスタックのすべてのメソッドを持ちます                                                                                                                                                                                                                                                                                                                                                                                   |
| `clearData(scope)`                                   | 保存されたストアを空にします。スコープは `"world"`、`"player"`（スクリプトが実行されるプレイヤー）、または `"team:<name>"` です。それ以外のスコープはスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sync(name, value)`                                  | プレイヤーの同期値を設定します。イベントにプレイヤーがなければ、ワールドの値を設定します。値はテキスト、数値、または真偽値です。設定できれば true、ルールで拒否されれば false を返し、その旨はログに出ます。ほかの型の値を渡すとスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `syncTo(player, name, value)`                        | 同じですが、指定したプレイヤーに対して行います                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncAll(name, value)`                               | 同じですが、ワールドに対して行います                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unsync(name)`                                       | プレイヤーの値を削除します。イベントにプレイヤーがなければ、ワールドの値を削除します。削除できた値があれば true を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `synced(name)`                                       | 同期値を読み取ります。プレイヤー自身の値、次にワールドの値、次にデフォルト値の順に使われます。イベントにプレイヤーがなければ、ワールドの値を確認し、次にデフォルト値を使います。どれも設定されていなければ `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | ステージを確認、追加、削除します。ステージは GameStages のステージか、プレイヤーのタグのどちらかで、パックの `stages` の `provider` が選びます（[パックのオプション](02-how-packs-work.md#パックのオプション)を参照）。プレイヤーがいない場合、`hasStage` は false を返し、ほかの2つは何もしません。パックが設定したタグは死亡後も引き継がれます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `teamMembers()`                                      | プレイヤーのチームにいる、オンラインのプレイヤーの読み取り専用リストです。プレイヤーがいない場合は空です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `score(objective)`, `setScore(objective, value)`     | プレイヤーのスコアボードの目標のスコアを読む、または設定します。プレイヤーがいない場合、`score` は0を返し、`setScore` は何もしません。不明な目標に対する `setScore` は、プレイヤーの有無にかかわらずスクリプトエラーになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `addScore(objective, points)`                        | キルやカードの場合と同じように、パックの `scores` ファイルのスコア目標で、プレイヤーにポイントを加算します。そのため `individuals`、`teamTotals`、`ends` とルールのディメンションが適用され、スコアに達したラウンドは終了します。どのパックもスコアを付けていない目標の場合、ラウンドが終わった後の場合、またはプレイヤーがいない場合は何もしません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hasAdvancement(id)`                                 | プレイヤーがその進捗を持っていれば真です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `rank(entity)`                                       | エンティティが抽選で得たモブのランクのキー（`mypack:elite` など）です。ランクがない場合は空の文字列です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `hearts()`                                           | ハートのルールに従ったプレイヤーのハートの数（例: `10`）。プレイヤーがいない場合は `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weight(player)`                                     | アイテム重量のルールに基づき、重量バーが数えるプレイヤーの所持重量です。重量が定義されていない場合、またはルールが数えないプレイヤー（`creative` を設定していない限りクリエイティブモードのプレイヤーなど）の場合は 0 です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.scan(player, match)`                          | プレイヤーのインベントリと、その中のシュルカーボックスにある、一致するアイテムを数えます。`match` はアイテムID、`#` の形、または各スタックを受け取る関数です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.scanAt(x, y, z, match)`                       | 同じですが、その位置にあるコンテナブロックが対象です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.scanAt(who, match)`                           | 同じ数え方で、エンティティのアイテムストレージを対象にします。`who` はエンティティ、またはその UUID を文字列にしたものです。エンティティが読み込まれていない、またはストレージがない場合は 0 を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.capability(x, y, z, type)`                    | その位置のブロックのハンドラーを、`"items"`、`"fluids"`、`"energy"` で取得します。最初は面を指定せずにブロックに問い合わせ、次に6つの面をそれぞれ確認します。`"items"` は、普通のインベントリのブロックなら何にでも使えます。チャンクが読み込まれていない、そのブロックにそのハンドラーがない、または `type` がそれ以外の場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.biome(x, y, z)`                               | その位置のバイオームIDです（例: `minecraft:plains`）。位置が読み込まれていない場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.nearest(kind, x, y, z)`                       | 指定した種類で最も近い構造物を、`x`、`y`、`z` を持つオブジェクトとして返します。該当がない場合は `null` です。`kind` は RDPL が配置した構造物の名前で、`/rdpl goto` が受け付けるものと同じです。RDPL が既に記録した場所だけを読み、ワールドを探索することはありません。バニラの構造物は `/locate` で探します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.dimension()`                                  | ワールドのディメンション特性の読み取り専用ビューです。`beds`、`respawn`、`respawnDimension`、`spawning`、`nether`、`dayLength`、`environments`（有効な環境名）、`season`（季節名、または `null`）を含みます。定義のないディメンションはバニラの値を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environment(dimension)`                             | ディメンションIDの有効な環境名です（例: `["default", "storm"]`）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `season(dimension)`                                  | ディメンションIDの現在の季節名です。季節がない場合は `null` を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `claimAt(pos)`                                       | その位置にあるクレームの所有者の名前です。ない場合は空の文字列です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.placeStructure(template, x, y, z)`            | その位置に構造物テンプレートを置きます。そのテンプレートがない場合は false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.summon(id, x, y, z, nbt)`                     | その位置にエンティティを、任意のNBTを付けて出現させます。不正なNBTはスクリプトエラー（`Bad entity NBT`）になります。エンティティを作れなかった場合は false を返します。NBTが空の場合、モブは `/summon` コマンドと同じ出現時の設定も受けます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `run(kind, id, args)`                                | プレイヤーのために、カード、会話、ゲート、コマンド、ラウンド、またはゾーンを開始します。`args` は、カードが受け取る `key` と `value` のペアのオブジェクトです。ほかの種類では無視されます。パックにそのIDがない場合、またはプレイヤーが必要なのにいない場合は false を返し、理由をログに記録します。card、dialog、gate、command、round、zone 以外の種類を指定すると、`A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started` とログに出て、何も開始されません                                                                                                                                                                                                                                                                                                                                                          |
| `loot(table)`                                        | `minecraft:chests/simple_dungeon` のようなIDの戦利品テーブルを、プレイヤーの位置で抽選し（プレイヤーがいなければワールドのスポーン地点）、結果のスタックをリストとして返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `def(kind, id)`                                      | `cards` や `dialogs` など、その種類の定義の読み込み済みのJSONを、読み取り専用で返します。オブジェクトは固定されるので、変更するにはコピーを使ってください。不明な種類、ファイルがないまたは無効、またはスクリプトが実行されていない場合は `undefined` を返し、理由をログに記録します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `emit(name, values)`                                 | `scripts/events` の中で `pack:<name>` を名指ししているエントリに対して、スクリプトイベント `pack:<name>` を発火します。`values` はそのエントリの変数として渡されます。どれか1つがキャンセルした場合は true を、それ以外は false を返します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

#### クライアントのrdplオブジェクト

クライアントのスクリプトは、より小さい `rdpl` を受け取ります。サーバーのメンバー `data`、`runCommand`、`give`、`summon`、`sync` と、上の表のそのほかのメンバーは存在しません。それを呼ぶとスクリプトエラーになり、その名前が記録されます。

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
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

イベントのスクリプト、アイテムのスクリプト、予約された関数は、次のものに加えて `java` も使えます:

- `rdpl` オブジェクト
- 各イベントが渡す値（イベントの種類の表を参照）
- それらのオブジェクトのメソッドが返す値

すべてのスクリプトは `java(className)` を受け取ります。どの種類のスクリプトでも同じです。これは完全なクラス名（例：`net.minecraft.world.item.Item`）のクラスを返すので、スクリプトはそのクラスの静的メソッドを呼んだり、`new` でオブジェクトを作ったりできます。ゲームのクラスパス上のどのクラスも、許可リストなしに指定できます。`java.lang.Runtime` やリフレクションのオブジェクトを含め、拒否されるクラスはありません。まだ読み込まれていないクラスの場合は、呼び出しがそれを読み込んで初期化します。クラス名でないものは `The class <name> was not found` で失敗します。このサイドにないクラスを必要とするクラス（例: クライアント専用の型をメソッドに使うクラスをサーバーで使う場合）は、`The class <name> cannot be used on this side` で失敗します。その際、不足しているクラスの名前が示され、サーバーは動き続けます。`Packages` はどのスクリプトにも存在しません。

`rdpl.implement(interfaceName, methods)` は、完全な名前のインターフェースを実装する Java オブジェクトを返すので、スクリプトは、それを必要とする Java クラスにリスナーを渡せます。`methods` は、関数のプロパティがインターフェースのメソッドになるオブジェクトです。例: `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`。このオブジェクトへの呼び出しは、対応する関数をサーバーのスレッドで実行します。時間制限とティック予算は、ほかのスクリプトの実行と同じです。引数はスクリプトの値として関数に渡され、その結果はメソッドの戻り値の型に変換されます。オブジェクトが持たないメソッドは、インターフェースにデフォルトのメソッドがあればそれを実行します。なければ戻り値の型のデフォルト値（0、false、null）を返し、ログに1行出します。`equals`、`hashCode`、`toString` はオブジェクト自身が処理します。サーバーのスレッド以外のスレッドからの呼び出しはスクリプトを実行せず、デフォルト値を返して、ログに1行出します。関数が例外を投げた場合は、ほかのスクリプトの失敗と同様にログに記録され、呼び出しはデフォルト値を返します。

### 制限

- 1回の実行は50ミリ秒で止まります。ログのエラーにはスクリプト名が出ます。エンジンは10000命令ごとに時計を確認するので、実行は上限を少しだけ超えることがあります。
- `try`/`catch` は、その上限を超えて実行を続けさせることはできません。
- エラーはスクリプトのパック内のパスとともにログに記録されます。ゲームがクラッシュすることはありません。
- `every` とフィルターは、スクリプトの実行前に確認されるので、一致しない項目はほとんどコストがかかりません。
- スクリプトは一度コンパイルされ、`/rdplserver reload` までキャッシュされます。
- クライアントのスクリプトは1回の実行につき5ミリ秒で止まります。設定はなく、同じ10000命令ごとの時刻確認が働くので、少し超えることがあります。
- スクリプトが3回続けて失敗するか制限時間を超えると、次の再読み込みまでオフになります。正常に実行されると連続回数は数え直されます。失敗はスクリプトごとに数えられるので、`tooltip` のスクリプトが毎回のホバーで失敗すると、3回のホバーの後にオフになります。サーバーでは、`disableOnError` がどの種類でこれを行うかを決めます。
- オフになった、または失敗したクライアントのスクリプトは、クライアントの実行フォルダーの `logs/rdpl.log` にだけ記録されます。チャットで知らされることはありません。
- `rdpl.send` で送るメッセージは、96文字以下の名前のもとで2048バイト以下のJSONで、サーバーはプレイヤーごとに `every` ティックにつき1件だけ受け付けます。[クライアントからのメッセージ](#クライアントからのメッセージ)を参照してください。

これらの上限は、設定の `scripts` カテゴリで定めます:

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| 設定                    | 種類                                  | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                     |
| ----------------------- | ------------------------------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | イベントの種類のリスト、または `none` | 空         | スクリプトが失敗するか時間をかけすぎたときに、次の再読み込みまでそのスクリプトを止めるイベントの種類です。空のままならデフォルト値、つまり `block_place`、`block_break`、`entity_hurt`、`entity_spawn`、`entity_despawn`、`player_login` を除くすべての種類になります。`none` はどのスクリプトも止めません。リストを書くとデフォルトの集合を置き換えます |
| `errorLogLimit`         | 整数、`0` は上限なし                  | `0`        | 1つのスクリプトについて、ログに書くエラーの数です。上限に達すると、そのスクリプトがその数だけ記録したという行が1つ出て、それ以降のエラーは次の再読み込みまで記録されません                                                                                                                                                                               |
| `timeLimitMs`           | ミリ秒、1以上                         | `50`       | 1回のスクリプトの実行が停止されるまでにかけてよい時間です                                                                                                                                                                                                                                                                                                |
| `tickBudgetMs`          | ミリ秒、`0` は上限なし                | `0`        | すべてのスクリプトを合わせて1回のサーバーティックで使ってよい最大の時間です。その時間を超えて始まるはずのスクリプトの実行は次のティックまで待ち、時刻の来た予約済みの関数はそのための待ち行列で待ちます                                                                                                                                                  |
| `maxScheduledPerScript` | 整数、`0` は上限なし                  | `0`        | 1つのスクリプトが同時に待たせてよい予約済みの関数の数です。それより多いものは捨てられます                                                                                                                                                                                                                                                                |
| `respectClaims`         | `true` または `false`                 | `false`    | `true`: `placeStructure`、`summon`、`capability` と `scanAt` の位置を指定する形は、スクリプトのプレイヤーが建築できない権限の主張の中にある場所を拒否します。プレイヤーがいない場合は、どの権限の主張でも拒否します。`false` は権限の主張を無視します                                                                                                    |
| `stopOnCancel`          | `true` または `false`                 | `true`     | `true`：`mod_event` またはフックの項目は、最初のキャンセルでそのイベントを止めます。`false`：その項目の残りも実行されます。ほかのすべてのイベントは、常に最初のキャンセルで止まります                                                                                                                                                                    |

## 制御レイヤー

*制御*

生成を止めたり変更したりするものはすべてグループにまとめられていて、グループごとにコンフィグの `control` カテゴリーに1つのキーがあり、3つの値を取れます。

| 値        | 意味                                                              |
| --------- | ----------------------------------------------------------------- |
| `default` | パックが決めます。指定のない部分はこのModのデフォルト値で埋めます |
| `global`  | パックの設定は無視され、このModのデフォルト値が使われます         |
| `off`     | グループは完全に無効になり、どのパックも有効にできません          |

グループは `ores`、`generators`、`biomes`、`structures`、`spawning`、`bedrock`、`voidWorld`、`recipes`、`terrain`、`replacements`、`villages`、`entities`、`chunks`、`blastPlaster`、`ownership`、`claims`、`commands`、`server` です。

設定は **バイオームのセクション → ワールドテンプレート → デフォルト** の順に解決されます。コンフィグは誰が優先されるかだけを決め、設定そのものはワールドテンプレートの `settings` ブロックに書きます。古いバージョンはコンフィグからも読みますが、そこに残った値は無視されるので、ワールドテンプレートに移してください：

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

グループの制御が `default` の場合はこれらが優先され、`global` では無視されてデフォルト値が使われ、`off` では、どのパックが何を指定しても、グループ全体が何もしません。テンプレートが指定したキーのうち、何も読まないものは、ログに1回警告され、`biomes` セクションにある村の設定ではないキーも同様です。

コンフィグファイルは `config/resourcedatapackloader-common.toml` です。以下で **コンフィグのみ** と記されたキーは、そこでも同じ名前で、そのカテゴリーの下にあり、リストはゲームのコンフィグ形式が使うTOMLのリストとして書きます。

## 各グループの役割

*制御*

以下のすべての設定はそのグループを通じて読まれるので、グループの `control` キーが、パックの値が読まれるかどうかを決めます。パックが設定できる設定は、ワールドテンプレートの `settings` ブロックに同じ名前で現れます。**コンフィグのみ** と記されたものはコンフィグからのみ読まれ、パックが書くと警告されて無視されます。

### 鉱石

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores` がこのグループを決めます。Modと鉱石の種類による鉱石生成の阻止。

| 設定                             | 種類           | デフォルト      | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| -------------------------------- | -------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | 真偽値         | `false`         | `true` のとき、すべてのModとMinecraft自身による鉱石の生成を止めます。oreWhitelist にあるModだけが引き続き生成されます。鉱石とは、ゲームの鉱石または散布鉱石フィーチャー（1.12.2が鉱石イベントを発行していたもの）を基にした配置フィーチャーで、MinecraftとほとんどのModの鉱石、土、砂利、石の種類が含まれます。パック自身のワールド生成のエントリは、これによってもoreTypesによっても阻止されません。`false` のときは、鉱石は通常どおり生成されます |
| `logBlockedOres`                 | 真偽値         | `true`          | `true` のとき、Modと鉱石の種類ごとに、最初に締め出されたときにログに記録します。`false` のときは何も記録しません                                                                                                                                                                                                                                                                                                                                    |
| `oreWhitelist`                   | Mod IDのリスト | `["minecraft"]` | `blockOres` が `true` の間も、引き続き鉱石の生成が許されるMod                                                                                                                                                                                                                                                                                                                                                                                       |
| `prospectItems`                  | リスト         | 空              | スニーク中のプレイヤーがそれでブロックを壊すと、鉱脈状のワールド生成のエントリを探鉱するアイテムで、item=entry\|entry[,radius in chunks] または item=*[,radius] の形で指定します（例：minecraft:compass=iron_vein\|coal_seam、mypack:rod=*,12）。読み取り結果には鉱石の名前とコンパスの方角が出ます                                                                                                                                                 |
| `prospectItemsAreBlacklist`      | 真偽値         | `false`         | `true` のとき、各アイテムのリストは、そのアイテムが読み取らないエントリになります。`false` のときは、そのアイテムが読み取るエントリになります                                                                                                                                                                                                                                                                                                       |
| `prospectDrops`                  | 真偽値         | `false`         | `true` のとき、探鉱モードで壊したブロックは、ドロップと経験値が出ます。`false` のときは、サンプルは消費されます                                                                                                                                                                                                                                                                                                                                     |
| `prospectSlow`                   | 整数、1〜100   | `2`             | タグ付きのアイテムを持ってスニークしているプレイヤーがブロックを壊すのにかかる時間が、何倍になるか。`1` は通常の速度です                                                                                                                                                                                                                                                                                                                            |
| `prospectWear`                   | 整数、2〜1000  | `2`             | 探鉱での破壊が、道具に通常の何倍の摩耗を与えるか。`2`（2倍）が許される最小で、耐久値のないアイテムは摩耗しません                                                                                                                                                                                                                                                                                                                                    |
| `oreTypes`                       | リスト         | 空              | これが適用される鉱石の種類で、生成元やホワイトリストの内容にかかわらず適用されます。既知の種類：COAL、IRON、COPPER、GOLD、REDSTONE、DIAMOND、LAPIS、EMERALD、QUARTZ、DIRT、GRAVEL、DIORITE、GRANITE、ANDESITE、TUFF、CLAY、SILVERFISH。CUSTOM はそのほかのすべての鉱石用です                                                                                                                                                                        |
| `oreTypesAreBlacklist`           | 真偽値         | `true`          | `true` のとき、`oreTypes` の種類が阻止されるものになります。`false` のときは、それらの種類だけが生成されます                                                                                                                                                                                                                                                                                                                                        |
| `blockOreDimensions`             | リスト         | 空              | 鉱石の阻止が適用されるディメンション。空はすべてのディメンションを意味します。範囲外のディメンションにはまったく触れないので、オーバーワールドが阻止されたままでも、ほかのModの鉱石はそこで生成されます                                                                                                                                                                                                                                             |
| `blockOreDimensionsAreBlacklist` | 真偽値         | `false`         | `true` のとき、リストにあるディメンションが対象外になります。`false` のときは、リストにあるディメンションだけで阻止されます                                                                                                                                                                                                                                                                                                                         |

### バイオーム

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes` がこのグループを決めます。Modと名前によるバイオームの阻止と、それらに代わるもの。

| 設定                               | 種類           | デフォルト                | 説明                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------------- | -------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | 真偽値         | `true`                    | `true`：どのバイオームが阻止されたかを、Modごとの数でログに記録します。`false`：そのような数は記録されません                                                                                                                                                                                                                                                                                        |
| `blockBiomes`                      | 真偽値         | `false`                   | `true`：biomeWhitelist にあるMod以外のすべてのバイオームの生成を止めます。阻止されたバイオームは、ボイドバイオーム、またはワールドテンプレートのロールとフォールバックが指定するものになります。ワールドテンプレートがボイドで、ロールがなく、デフォルトがボイドである状態ですべてのバイオームを阻止すると、voidWorldDimensions がボイドワールドになります。`false`：どのバイオームも阻止されません |
| `biomeWhitelist`                   | Mod IDのリスト | `["minecraft"]`           | `blockBiomes` が `true` の間も、バイオームが引き続き生成されるMod。パックのバイオームは、パックの名前空間を使います                                                                                                                                                                                                                                                                                 |
| `biomeNames`                       | リスト         | 空                        | これが適用されるバイオームで、minecraft:birch_forest のようなIDか、シラカバの森のようなゲームが表示する名前で指定します。ブラックリストとしては、誰のものであっても阻止されます。ホワイトリストとしては、リストにあるバイオームも、`blockBiomes` が `true` の間は、そのModが biomeWhitelist にあることが必要です                                                                                    |
| `biomeNamesAreBlacklist`           | 真偽値         | `true`                    | `true`：`biomeNames` の名前が阻止されます。`false`：それらの名前だけが生成されます                                                                                                                                                                                                                                                                                                                  |
| `blockBiomeDimensions`             | リスト         | `["minecraft:overworld"]` | バイオームの阻止が適用されるディメンション。空はすべてを意味します                                                                                                                                                                                                                                                                                                                                  |
| `blockBiomeDimensionsAreBlacklist` | 真偽値         | `false`                   | `true`：リストにあるディメンションでは阻止が行われません。`false`：それらだけに適用されます                                                                                                                                                                                                                                                                                                         |

`biomeNames`、`biomeWhitelist`、`flatBedrockBiomes` は、単純な名前のほかに、パターンと組み合わせのエントリも取ります。次の例では、badlands、登録名が `ocean` で終わるすべてのバイオーム、そして名前に `ocean` を含み、deep ocean か cold ocean のどちらかであるすべてのバイオームを阻止します:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| エントリ                 | 一致するもの                                                                                                                                            |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | 分かりやすい名前か、登録名の全体。大文字と小文字は区別しません                                                                                          |
| `"#tag"`                 | `#minecraft:is_ocean` のようなバイオームタグ、または `#ocean` のようなバイオーム種別の語にあるバイオーム。`biomeWhitelist` では使えません               |
| `{"regex": "<pattern>"}` | 登録名の全体（`minecraft:deep_ocean` など）がパターン全体に一致するバイオーム。`biomeWhitelist` では、エントリはModのIDではなく、バイオームを判定します |
| `{"and": [<entries>]}`   | 内側のすべてのエントリに一致するバイオーム                                                                                                              |
| `{"or": [<entries>]}`    | 内側のエントリのどれか1つに一致するバイオーム                                                                                                           |

`and` または `or` の内側のエントリは、単純な名前か、別のオブジェクトです。正規表現として正しくないパターンは、ファイル、リスト、パターンとともにログに記録され、そのエントリは無視されます。登録されたバイオームに一致しないパターンもログに記録されます。表全体は参照ページを見てください。

#### バイオームごとの地形と湖

*各グループの役割*

**バイオームのエントリは、ワールドの地形を取り除き、湖を追加できます。** `settings` の中の `biomes` オブジェクトは、バイオームごとにエントリを取り、そのIDか分かりやすい名前で指定します。`remove_features` は、エントリが指定するバイオームで生成されなくなる地形の一覧です。`lakes` は、そこに選んだブロックの湖を加えます。

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| キー              | 型           | デフォルト | 説明                                                                                                                                                                                                         |
| ----------------- | ------------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | IDのリスト   | なし       | エントリが指定するバイオームで生成されなくなる配置済みの地形。`minecraft:trees_plains` のようなIDで指定します。ゲーム、Mod、パックのどの配置済み地形にも当たらないIDは、一度だけログに記録され、無視されます |
| `lakes`           | オブジェクト | なし       | エントリが指定するバイオームに、`block` の湖を、それ専用の配置済み地形として加えます。溶岩の湖は地下に置かれ、ほかのブロックの湖は地表に置かれます                                                           |
| `lakes.block`     | ブロックID   | なし       | 湖を満たすブロック。`minecraft:water`、`minecraft:lava`、そのほかのブロックのいずれかです。必須です                                                                                                          |
| `lakes.chance`    | 整数         | `4`        | この数のチャンクに1つ湖ができます。`1` はすべてのチャンクです。1以上の整数でない値はログに記録され、`4` が使われます                                                                                         |

### ジェネレーター

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators` がこのグループを決めます。ほかのModのワールド生成を、Modと、それが作るものによって阻止します。ジェネレーターとは、そのIDの名前空間が所有する配置フィーチャーで、Minecraft自身のフィーチャー、このModのもの、パックのワールド生成のエントリは阻止されません。

| 設定                                   | 種類                         | デフォルト                | 説明                                                                                                                                                                                                                                                                                                          |
| -------------------------------------- | ---------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | 真偽値                       | `false`                   | `true`：Modが、自身の配置フィーチャーを通じて生成するのを止めます。Modはこれでスライムの島や洞窟の水晶などを追加します。generatorWhitelist にあるModだけが引き続き生成されます。`false`：ジェネレーターは通常どおり生成されます                                                                               |
| `generatorWhitelist`                   | Mod IDのリスト               | `["minecraft"]`           | `blockWorldGenerators` が `true` の間も、引き続き生成が許されるMod                                                                                                                                                                                                                                            |
| `blockedGenerators`                    | Mod IDまたはIDの一部のリスト | 空                        | ホワイトリストが何と言おうと、ModのID、または配置フィーチャーIDの一部で指定して、完全に阻止する個々のジェネレーター                                                                                                                                                                                           |
| `blockGeneratorDimensions`             | リスト                       | `["minecraft:overworld"]` | ジェネレーターの阻止が適用されるディメンション。空はすべてを意味します                                                                                                                                                                                                                                        |
| `blockGeneratorDimensionsAreBlacklist` | 真偽値                       | `false`                   | `true`：リストにあるディメンションでは阻止が行われません。`false`：それらだけに適用されます                                                                                                                                                                                                                   |
| `generatorTypes`                       | リスト                       | 空                        | これが適用される種類で、ジェネレーターを誰が所有していても、ホワイトリストが何と言っても関係ありません：`ores`、`structures`、`flora`、`lakes`、`terrain`、または何にも一致しなかったものの `unknown`。種類はフィーチャーのIDにある語から決まるので、`crystal_ore` は ores、`slime_island` は structures です |
| `generatorTypesAreBlacklist`           | 真偽値                       | `true`                    | `true`：`generatorTypes` の種類が阻止されるものになります。`false`：それらの種類だけが生成されます                                                                                                                                                                                                            |
| `generatorTypeMap`                     | `pattern=type` のリスト      | 空                        | IDでは分からないジェネレーターの種類で、パターンはMod ID、またはフィーチャーIDの一部です（例：mymod=ores）。対応付けたエントリは組み込みの語より先に確認されるので、語が誤って読んだものを正すこともできます                                                                                                  |
| `logBlockedGenerators`                 | 真偽値                       | `true`                    | `true`：各ジェネレーターを、最初に阻止されたときに、割り当てられた種類とともに記録します。`/rdplserver generators` で、Modと種類ごとの累計を確認できます。`false`：何も記録されません                                                                                                                         |

### 置き換え

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements` がこのグループを決めます。すでに存在するチャンクでのブロックの置き換え。

| 設定                                     | 種類              | デフォルト | 説明                                                                                                                                                                                                                                                                          |
| ---------------------------------------- | ----------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | リスト            | 空         | チャンクの読み込み時に入れ替えられるブロックで、block=block の形で、どちらの側にも任意でステートを付けられます（例：minecraft:andesite=minecraft:stone、minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]）。すべてのチャンクが1回だけ処理され、新しいチャンクも含みます |
| `blockReplacementDimensions`             | リスト            | 空         | これが適用されるディメンション。空はすべてを意味します                                                                                                                                                                                                                        |
| `blockReplacementDimensionsAreBlacklist` | 真偽値            | `false`    | `true`：置き換えはリストにあるディメンションを飛ばします。`false`：それらだけに適用されます                                                                                                                                                                                   |
| `blockReplacementMinHeight`              | 整数、-2032〜2031 | `-64`      | 対象とする最も低いy                                                                                                                                                                                                                                                           |
| `blockReplacementMaxHeight`              | 整数、-2032〜2031 | `319`      | 対象とする最も高いy                                                                                                                                                                                                                                                           |
| `blockReplacementKey`                    | 文字列            | `0000`     | 変更すると、すべてのチャンクが改めて置き換えを通ります                                                                                                                                                                                                                        |
| `logBlockReplacements`                   | 真偽値            | `true`     | `true`：各置き換えが最初に行われたときと、ワールドが追いついたときの合計を記録します。`false`：これについては何も記録されません                                                                                                                                               |

### 村と都市

*各グループの役割*

`control.villages` がこのグループを決めます。パックが敷く都市と村の通り：その形、装飾、橋、トンネル、線路、区画、広場。

#### 村の道路

*村と都市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**ブロックの混合。** 一部のブロック設定は、1つのブロックではなく混合を取ります。カンマで区切ったブロックのそれぞれに、スペースと重みを続けます（例：`"minecraft:stone_bricks 3, minecraft:cobblestone 1"`）。重みのないブロックは1回と数えます。置かれる各ブロックは、ワールドのシード値とその位置から混合を抽選するので、同じワールドは常に同じ模様を作ります。混合を取る設定は、`villagePathVergeBlock`、`villagePathVergeWaterBlock`、`villagePathTunnelBlock`、`villagePathBridgeFrameBlock`、`villagePathBridgeFrameTopBlock`、`villageRailTunnelBlock`、`villageRailDeckBlock`、`villageRailSupportBlock`、`villageRailBarrierBlock`、`villageRailBridgeFrameBlock`、`villageRailBridgeFrameTopBlock`、`villageSubwayTunnelBlock`、`villageSubwayPlatformBlock`、`villageSubwayRailingBlock`、`villageSubwayBenchEndBlock`、`villageSewerMossBlock` です。ほかのすべてのブロック設定は、混合の最初のブロックを全体に使います。

| 設定                       | 種類                   | デフォルト             | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| -------------------------- | ---------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | テキスト               | 空                     | terrainAdaptation が都市の道路を敷くときの路面。空の場合は、バイオームが使うブロックのままで、砂の上では砂岩、荒野の上ではテラコッタ、土の上では土の道になります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathExtraWidth`    | 整数、0以上            | `0`                    | terrainAdaptation が道路を敷くときの、通常の3に加えて両側に足す道路の幅（ブロック）。通りそのものが広がるので、その間のブロックも広い道路から後退します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageBlockSizes`        | `size=weight` のリスト | 空                     | 都市の平行な通りの間のブロックの深さで、広場の位置から地区ごとに1回抽選されます。空の場合は、すべてのブロックをパックが提供する最大の区画に合わせます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageCitySpacing`       | 整数、0〜256           | `16`                   | 都市の地区をどれだけ離して配置するか。区画から決まる大きさの地区を単位とします（最大の区画の2倍に広場と両側の通りを足し、16ブロック単位で切り上げ、最低96）：この数ずつの正方形ごとに1つの地区が都市になり、1ではすべての地区が都市で、中心に井戸のある広場と、そこから伸びて隣の地区のものに合流する通りになります。0は何も配置しません。パックが設定していない場合は、`structureSpacing` の villages=chunks が決め、最低9チャンクです。正方形は、最も平らな地区に都市を構え、高低差は10ブロック以内で、村のバイオーム（`structureBiomes` の villages= が選びます）にあり、森の洋館が始まりうる場所は避けます。`structureSeparation`、`structureMinDistanceFromSpawn`、`structureMost` の villages= は、村を離していたのと同じように都市を離し、`structureAt` の villages=x,z は、それが固定する場所にだけ都市を構えます。都市は、最初の井戸から届く範囲にあり、地面の上昇が6ブロック以内で水面より上にある地区にだけ成長し、区画と井戸が2つ以下の都市は建てられません |
| `villagePathAlleyBlock`    | ブロック               | 空                     | 路地の路面で、ラインや歩道を載せるには狭すぎる道路。路地は、出会う通りの歩道の間を通り、独自のものは持たず、通りと出会う場所に横断歩道は描かれません。空の場合は、道路ブロックで路地を敷きます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathAlleyChance`   | 整数、0以上            | `0`                    | 通りが、全幅ではなく路地として敷かれる確率（パーセント）。0では路地を敷きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathMinimumWidth`  | 整数、0以上            | `0`                    | 許される最も狭い通り。これより狭く敷かれることになる通りは、まったく敷かれず、地区はその隙間を避けて配置されます。0では拒否しません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathFlatRun`       | 整数、0以上            | `6`                    | 通りは、段を上げ下げする前に、各勾配をこのブロック数以上保ち、ワールド座標を基準にするので、部品をまたいでも区間がそろいます。0または1では、1ブロックごとに段差が付けられます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePlotsLeast`        | 整数、0以上            | `0`                    | 都市が成長して到達する区画数：中心から環状に、少なくともこの数の区画を持つまで地区が追加され、villagePlotsMost を超えることはありません。0では中心の地区だけです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePlotsMost`         | 整数、0以上            | `0`                    | 都市が持てる区画の最大数：成長は、それを超える地区の手前で止まり、どの地区もそれ以上は配置せず、そこに達した地区は、区画が面していない路地を省きます。0は上限なし                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePlotsBackRow`      | 真偽値                 | `true`                 | `true`：村が成長した後、2巡目で、通りに面するすべての区画の真後ろに、それに向けて区画を配置します。抽選も空きの判定も同じで、2本の通りの間のブロックの内側が、空き地のままではなく建てられます。`false`：裏の列は配置されないので、その内側は空き地のままになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageTieStreets`        | 真偽値                 | `true`                 | `true`：既存の村へ通りを伸ばせない地区には、位置がそろう最も近い通りへ、まっすぐな連絡道路が敷かれます。`false`：そのような地区は取り壊されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villageLayout`            | テキスト               | 空                     | 地区を計画する代わりに配置される都市マップで、mypack:downtown のように名前を付け、そのパックの citymaps フォルダーから読まれます。空の場合は、いつもどおり地区を計画します                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathCenterBlock`   | ブロック               | 空                     | 道路の真ん中を走るセンターライン。空の場合は引きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathCenterDash`    | 整数、0以上            | `0`                    | そのラインを破線にします：Nブロックのラインと、それに続く1ブロックの道路。ワールド座標を基準にするので、1つの道路部品の破線は次の部品へ続きます。`0` では実線のままです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLineBlock`     | ブロック               | 空                     | 道路と歩道の間の縁のライン。空の場合は引きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathSidewalkBlock` | ブロック               | 空                     | 縁のラインの外側に、道路と面一に敷かれる歩道。空の場合は敷きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathSidewalkWidth` | 整数、0以上            | `2`                    | `villagePathSidewalkBlock` が設定されたときの、各歩道の幅                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampBlock`     | テキスト               | `minecraft:oak_fence`  | 通り沿いの街灯を作るブロックで、縁石の上に villagePathLampHeight の高さに積み上げます。通りや路地には、両端に1本、別の通りと出会う場所に1本、その間に7〜12ブロックごとに1本、低い側に、もう一方の側には余地がない場合にだけ立ち、袋小路は縁に沿って輪状に並べます。橋の上、トンネルの中、ドアから2ブロック以内には立ちません。空の場合は街灯を立てません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathLampHeight`    | 整数、1以上            | `3`                    | 頭部の前に、柱が何ブロックの高さで立つか                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathLampTopBlock`  | ブロック               | `minecraft:black_wool` | 柱の上の頭部。空の場合はむき出しのままです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathLampSideBlock` | ブロック               | `minecraft:torch`      | 頭部の各側に外向きに掛ける明かり。空の場合は掛けません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampStructure` | テキスト               | 空                     | 3つの街灯ブロックを積む代わりに、街灯全体として配置される構造物ファイルで、`mypack:street_lamp` のように名前を付け、そのパックの `structures` フォルダーから読まれます。街灯の位置を中心とし、最下層は縁石に載り、それが敷くブロックは、ほかのものに上書きされないよう保持されます。空の場合はブロックを積みます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageWellStructure`     | リスト                 | 空                     | すべての広場の中心装飾として配置される構造物ファイルで、重み付きの1エントリを1行に、mypack:plaza_spire=3 のように name=weight の形で書き、広場ごとに1回抽選されます。villagePathBlock で整地され床が張られた6ブロック四方の中央に置かれ、最下層はその床に載ります。空、空の割合、または読み込めない構造物の場合は、そこにゲーム自身の井戸が建てられます。name=weight の形でないエントリは除外されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathDeadEnds`      | リスト                 | 空                     | 行き止まりの通りを閉じる方法で、1行に1エントリ、端ごとに抽選されます：sidewalk は端の行を歩道ブロックで舗装し、barrier は villagePathBridgeBarrierBlock を villagePathBridgeBarrierHeight の高さで端に沿って立てます。そのほかのエントリは無視されます。これらが閉じるのは、袋小路が育たなかった端だけで、ブロックが設定されていない種類は抽選から外れ、路地の端が取るのは barrier だけです。空の場合は、そのような端を開いたままにします                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathIntersects`    | リスト                 | 空                     | 交差点に描かれるデザインで、パックの `<namespace>/pathintersects/` から、レジストリキーで指定します。1つのエントリはすべての交差点を同じに描き、複数ある場合は交差点ごとに重みで選ばれます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

**交差点のデザイン。** `villagePathIntersects` が指定するのは、パックが同梱するファイルで、それぞれが、道路が出会う場所に何を描くかを示す小さな図であり、1ブロックにつき1文字の行として描かれます。

`<namespace>/pathintersects/*.json`

ファイルのパスがそのデザインのレジストリキーで、`villagePathIntersects` はそれを指定します。

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| キー     | 値                                | デフォルト | 説明                                                                                                                                                               |
| -------- | --------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`   | 文字列                            | ファイル名 | デザインのラベル。デザインの描かれ方は変わりません                                                                                                                 |
| `weight` | 整数、1以上                       | `1`        | 複数が列挙されたときに、このデザインが勝つ交差点の割合                                                                                                             |
| `legend` | 1文字からブロックへのオブジェクト | なし       | 下のロールのほかに、行が使える文字。すでにロールである文字は、ログに1行出して拒否されます                                                                          |
| `mouth`  | 文字列のリスト                    | なし       | 交差する道路の外側の、各進入路に描く行。最初の行が交差点に最も近く、残りは外側へ向かいます。文字は道路を横切る方向に並び、行が道路の幅より短い場合は繰り返されます |
| `corner` | 文字列のリスト                    | なし       | 交差点自体の内側に描く行。最初の行は交差する道路の縁に最も近く、行の中では、最初の文字が道路自身の縁に最も近く、内側へ向かいます。図が届かないセルはそのままです   |

5つの文字はブロックではなくロールなので、道路がすでに装飾されているものにそのまま従います：`r` は路面、`l` は縁のライン、`s` は歩道、`.` はブロックをまったくそのままにし、`c` は予約されていて路面を描きます。パックが一度もブロックを設定していないロールは路面に戻り、そのほかの文字は `legend` で調べられ、これも路面に戻ります。`mouth` も `corner` も持たないデザインは、ログに1行出して破棄されます。

交差点にどのデザインが付くかは、ワールドのシード値とその交差点自身の位置から決まるため、同じワールドでは常に同じ交差点が描かれます。デザインが描かれるのは3本以上の通りが交わる場所、つまり交差点か井戸の広場だけで、2本の通りが交わる場所は単純な曲がり角になります。

#### 村の橋と桟橋

*村と都市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| 設定                             | 種類        | デフォルト                                 | 説明                                                                                                                                                                                                                                                                                                                                    |
| -------------------------------- | ----------- | ------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | テキスト    | 空                                         | むき出しの岩の場所の路面そのものと、水上の通りの下の桟橋と脚。空の場合は、バニラの砂利のままで、砂漠の都市では砂岩です                                                                                                                                                                                                                  |
| `villagePathBridgeBlock`         | テキスト    | 空                                         | 通りや桟橋が水を渡るためのブロック。空の場合は、村の木材の板で床を張ります：サバンナの村ではアカシア、タイガの村ではトウヒ、それ以外ではオーク                                                                                                                                                                                          |
| `villagePathBridgeSidewalkBlock` | ブロック    | 空                                         | 道路が水を渡る場所の歩道の床。空の場合は、通常の歩道ブロックをそのまま渡します                                                                                                                                                                                                                                                          |
| `villagePathBridgeBarrierBlock`  | ブロック    | 空                                         | 橋の床の両縁に沿って積む柵。床が地面に載っている場所には立ちません。空の場合は作りません                                                                                                                                                                                                                                                |
| `villagePathBridgeBarrierHeight` | 整数、1以上 | `1`                                        | その柵の高さ（ブロック）                                                                                                                                                                                                                                                                                                                |
| `villagePathBridgeDrop`          | 整数、0以上 | `0`                                        | 道路の勾配が地面からどれだけ離れていると、その下の落差が、固く埋められるのではなく橋にされるか。`0` では道路は地面に沿い、水を渡るときだけ橋になります。`3` は鉄道の架台が従うルールです。装飾だけでなく、勾配そのものが変わります                                                                                                      |
| `villagePathVergeBlock`          | テキスト    | 空                                         | 都市が土地を作る必要がある場所で、通りの脇と区画の下の地面を埋めるブロック：区画間の溝と、隙間を越えて通りまで下りる埋め立てで、そこの通りが橋の場合は、代わりに villagePathBridgeBlock で床が張られます。空の場合は、立っている地面に合わせ、砂、テラコッタ、砂利、または土になる場所では草の載った土になります                        |
| `villagePathVergeWaterBlock`     | ブロック    | `minecraft:oak_planks`                     | その埋め立てが水の上に立つ場合に何になるか。湖へ張り出した道路脇が土の柱にならないようにします。水の上に残された石の玄関前の踏み段も、これで整えます                                                                                                                                                                                    |
| `villagePathBridgeFrameBlock`    | ブロック    | 空                                         | 長い橋にかける頭上のフレーム：床の両側に柱を立て、上に梁を渡します。各フレームは床の下の地面まで橋脚を伸ばし、それが立つ行には街灯が立ちません。空の場合は作りません                                                                                                                                                                    |
| `villagePathBridgeFrameTopBlock` | ブロック    | 空                                         | そのフレームの上に渡す梁。空の場合は `villagePathBridgeFrameBlock` を使います                                                                                                                                                                                                                                                           |
| `villagePathBridgeFrameHeight`   | 整数、1以上 | `4`                                        | フレームが床の上に空ける頭上の高さ（ブロック）で、梁はその1ブロック上にあります                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameRun`      | 整数、1以上 | `24`                                       | 1つの橋に複数のフレームを立てられる長さのとき、フレームを何行ごとに立てるか。橋の区間の中央を対称の中心として広げます                                                                                                                                                                                                                   |
| `villagePathBridgeFrameLeast`    | 整数、1以上 | `24`                                       | フレームが付く最短の橋の区間。それより短い橋は何も付けません                                                                                                                                                                                                                                                                            |
| `villagePathPiers`               | リスト      | 空                                         | 水上で行き止まりになる通りの桟橋の様式：橋の末端は、どこにもつながらない橋ではなく桟橋になります。様式は railed、pilings、boardwalk で、複数のエントリがあれば桟橋ごとに1つ抽選されます。空の場合は、そのような末端を単なる橋のままにします                                                                                             |
| `villagePathPierCargo`           | リスト      | 空                                         | 桟橋の手すりの内側に沿って置く荷物で、block=weight、積み上げるなら block=weight,height、空けておく割合なら empty=weight で指定します。ブロックは角括弧でステートを持て、向きを持つものは桟橋の中央を向きます。1〜8でない高さは1ブロックになります。それ以外の各行は、リストを両側のそれぞれで抽選します。空の場合は桟橋に何も置きません |
| `villagePathPierLoot`            | テキスト    | `resourcedatapackloader:chests/pier_cargo` | インベントリを持つ荷物ブロックの中身を決めるルートテーブルで、最初に開かれたときに抽選されます。パックは、その名前で独自のルートテーブルを同梱することで、組み込みのものを置き換えられます。空の場合は空のままです                                                                                                                      |

#### 村のトンネル

*村と都市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| 設定                          | 種類        | デフォルト | 説明                                                                                                                                                                                                                                                                                                                      |
| ----------------------------- | ----------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | テキスト    | 空         | 通りが丘を切り開くのではなく貫いて掘る場所で、通りの内張りに使うブロック：トンネルの両側の壁と天井。空の場合はトンネルを掘らず、通りは丘を登ります                                                                                                                                                                        |
| `villagePathTunnelDepth`      | 整数、1以上 | `10`       | ある区間が切り開かれるのではなくトンネルで掘られるために、路面の上にどれだけの地面が必要か。それだけの深さで埋まった隆起が12行以上続くと、水平に保たれてトンネルで貫かれ、浅い進入部は切り開かれます。それより短いこぶは、これまでどおり切り開かれます。`villagePathTunnelBlock` がブロックを指定して初めて有効になります |
| `villagePathTunnelLightBlock` | ブロック    | 空         | トンネルの天井に、その中心線に沿って埋め込む明かり。空の場合は明かりを付けません                                                                                                                                                                                                                                          |
| `villagePathTunnelLightRun`   | 整数、1以上 | `8`        | その明かりの間隔（ブロック）。ワールド座標を基準にするので、1つの道路部品の明かりは次へ続き、それらの位置に届かないほど短いトンネルには、真ん中に1つだけ付きます                                                                                                                                                          |

#### 村の下水道

*村と都市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| 設定                       | 種類        | デフォルト        | 説明                                                                                                                                                                                                                                                                                                                 |
| -------------------------- | ----------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | ブロック名  | 空                | 村の通りと路地の下で、下水道を内張りするブロック：床、両側の壁、天井。空の場合は下水道を掘りません                                                                                                                                                                                                                   |
| `villageSewerDepth`        | 整数、4以上 | `8`               | 下水道の床が、通り自身の路面よりどれだけ下にあるか。下水道は下を通る通りに従うので、登る通りには登る下水道が付きます。`villageSewerBlock` が必要です                                                                                                                                                                 |
| `villageSewerHeight`       | 整数、2以上 | `3`               | 通路の上の頭上空間が何ブロックあるか                                                                                                                                                                                                                                                                                 |
| `villageSewerWidth`        | 整数、3以上 | `5`               | 下水道の幅で、両側の壁を含めて横断して数えます。偶数は切り上げられ、水路が真ん中を保ちます                                                                                                                                                                                                                           |
| `villageSewerWaterBlock`   | ブロック名  | `minecraft:water` | 真ん中の水路を満たすもの。空の場合は水路は乾いたままです                                                                                                                                                                                                                                                             |
| `villageSewerWalkBlock`    | ブロック名  | 空                | 水路の両側の通路の路面に使うもの。空の場合は内張りのブロックの上を歩きます                                                                                                                                                                                                                                           |
| `villageSewerLightBlock`   | ブロック名  | 空                | 水路の上の天井に明かりとして埋め込むブロック。空の場合は明かりを付けません                                                                                                                                                                                                                                           |
| `villageSewerLightRun`     | 整数、1以上 | `8`               | その明かりの間隔（ブロック）。ワールド座標を基準にするので、1つの道路部品の明かりは次へ続きます                                                                                                                                                                                                                      |
| `villageSewerLadderBlock`  | テキスト    | 空                | マンホールの縦穴を登るためのブロックで、通りから下水道の天井まで縦穴に沿って設置されます。空の場合は縦穴は開いたままです                                                                                                                                                                                             |
| `villageSewerCoverBlock`   | ブロック名  | 空                | マンホールを覆うブロック。東西の通りで、通りや路地が出会う場所ごとに面一に設置され、その通りが下水道の環状部と交わる広場にも設置されます。ふつうは木のトラップドアを選びます：鉄のものはレッドストーン信号を受け付け、プレイヤーは手で開けられないため、下水道に入れなくなります。空の場合は縦穴の口は開いたままです |
| `villageSewerMossBlock`    | ブロック名  | 空                | 内張りのところどころに混ぜる2つ目のブロック（例：ふつうの石の中の苔むした石）。空の場合は、下水道全体を1種類のブロックで内張りします                                                                                                                                                                                 |
| `villageSewerMossChance`   | 0〜100      | `25`              | 内張りのブロックのうち、その2つ目のブロックになるものの割合（パーセント）。ブロックの位置ごとにワールドのシード値から抽選されるので、同じ下水道は常に同じ仕上がりになります                                                                                                                                          |
| `villageSewerVineBlock`    | ブロック名  | 空                | 下水道の壁の内側のところどころに垂らすブロック（例：ツタ）。それが接する壁にしがみつきます。空の場合は何も垂らしません                                                                                                                                                                                               |
| `villageSewerVineChance`   | 0〜100      | `20`              | 壁の隣のセルのうち、それが付くものの割合（パーセント）。ブロックの位置ごとにワールドのシード値から抽選されるので、同じ下水道は常に同じ垂れ方になります                                                                                                                                                               |
| `villageSewerWellEntrance` | 真偽値      | `true`            | `true`：井戸の周りの広場の環の下に下水道の環状部が通り、すべての通りの下水道がそこを通り、東西の通りがそれと交わる各側の広場にマンホールがあって環状部へ下りるので、下水道は町の中心に入口のある1つの連結したシステムになります。`false`：各通りの下水道は井戸で終わり、広場から下りる手段はありません               |

**下水道。** `villageSewerBlock` を指定すると、すべての通りと路地の下に、その通り自身の路面から `villageSewerDepth` ブロック下に下水道が掘られます。独自のネットワークではなく、通りに従うので、通りがどこへ行っても下水道も行き、通りが登る場所では登り、2本の下水道は、上の通りが出会うので十字路の下で出会います。通りや路地がほかの通りに突き当たって終わる場所では、その下水道は相手の下をそのまま走って合流します。袋小路と橋で渡る区間には下水道はありません。断面は、内張りされた床、真ん中の `villageSewerWaterBlock` で満たされた水路、両側の `villageSewerWalkBlock` で仕上げた通路、`villageSewerHeight` ブロックの頭上空間と内張りされた天井で、両側の壁を含めて `villageSewerWidth` の幅があり、`villageSewerLightBlock` が、`villageSewerLightRun` ブロックごとに水路の上の天井へ明かりを埋め込みます。地下鉄のトンネルが、通りの下または脇で下水道の深さを通る場所では、下水道はそこで壁で完全にふさがれ、そこにある線路はそのままです。通りの下水道は、`villageSewerWellEntrance` が `true` のときは井戸の周りの環状部で止まり、`false` のときは井戸そのもので止まります。下水道は、上の通りを乱すほど高くは上がらず、通りとワールドの底の間に余地のない区間は、無理に詰め込まずに飛ばされます。

#### 村の鉄道

*村と都市*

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
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| 設定                             | 種類               | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                      |
| -------------------------------- | ------------------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 整数、0以上        | `0`        | 都市を通る鉄道の路線の数。通りより先に敷かれて町がそれを囲んで成長し、それぞれが都市の長さいっぱいに走ります。villageCitySpacing が1ではすべての地区が都市であり、それぞれが独自の路線を持ちます。0では敷きません                                                                                                                         |
| `villageRailSpacing`             | 整数、1以上        | `48`       | 1本の鉄道の線路敷きと、同じ都市の次の線路敷きとの間に空ける、更地の最小ブロック数。1では1ブロック間隔で敷かれ、パックが平行な線路の操車場を作る方法です                                                                                                                                                                                   |
| `villageRailDirection`           | テキスト           | `any`      | 路線が走る向き：`ew` は東西、`ns` は南北、`any` は都市ごとに抽選します。`e`、`w`、`n`、`s` も同じように読まれます                                                                                                                                                                                                                         |
| `villageRailWidth`               | 整数、3以上        | `3`        | 線路敷きの最小幅。`3` は真ん中に1本の線路、`5` は2本を載せます。それより多い線路を求められた線路敷きは、収まるように広がります                                                                                                                                                                                                            |
| `villageRailBlock`               | ブロック           | 空         | 線路です。空の場合、トロッコが走るバニラのレールを敷きます。それ以外のブロックはそのまま敷かれます                                                                                                                                                                                                                                        |
| `villageRailTrackSeat`           | `auto`、`on`、`in` | `auto`     | 線路の据え方です。`auto` はレールのブロックを線路敷きの上に置き、それ以外のブロックは線路敷きの表面に面一に埋め込みます。`on` は常に線路敷きの上に置き、`in` は常に線路敷きに埋め込みます。線路敷きに埋め込むと、パックはトロッコ用のレールではなく、鉄ブロックやハーフブロックで線路の見た目を作れ、その場合、踏切は舗装と面一に通ります |
| `villageRailBedBlock`            | ブロック           | 空         | 線路の下の線路敷きです。空の場合は砂利を敷きます                                                                                                                                                                                                                                                                                          |
| `villageRailTieBlock`            | テキスト           | 空         | villageRailTieRun 行ごとに線路敷きを横切って置く枕木。空の場合はオークの板を敷きます                                                                                                                                                                                                                                                      |
| `villageRailTieRun`              | 整数、1以上        | `2`        | 枕木を何行ごとに置くか                                                                                                                                                                                                                                                                                                                    |
| `villageRailTracks`              | 整数、0以上        | `0`        | 1つの線路敷きが載せる線路の数で、横に並べて `villageRailTrackGap` の間隔で置きます。**線路敷きは、すべてを載せるために広がる**ので、3本の線路は3つの路線になるのではなく、1つの線路敷きを共有します。`0` では、幅5未満の線路敷きに1本、それより広いものに2本を敷きます                                                                    |
| `villageRailTrackGap`            | 整数、2以上        | `2`        | 線路敷きの上の線路の、中心から中心までの間隔（ブロック）。許される最小の `2` では、間に線路敷きが1ブロック残り、これによって、接したレールのように互いに曲がって一つにならずに済みます                                                                                                                                                    |
| `villageRailShoulderBlock`       | ブロック           | 空         | 線路敷きの最も外側の列を整えるもので、線路の脇の保守用の通路であり、道路の歩道に対する鉄道側の答えです。空の場合は敷きません                                                                                                                                                                                                              |
| `villageRailShoulderWidth`       | 整数、0以上        | `1`        | その路肩の幅（列数）で、`villageRailWidth` の外側に、各側に追加されます。`villageRailShoulderBlock` が必要です                                                                                                                                                                                                                            |
| `villageRailPowerBlock`          | ブロック           | 空         | `villageRailPowerRun` 行ごとに路線へ組み込む、動力付きの線路です。空の場合はバニラのパワードレールを使い、レールでないブロックは単にそこに置かれます                                                                                                                                                                                      |
| `villageRailPowerBase`           | ブロック           | 空         | 動力付きの線路に動力を供給するため、その下に置くものです。空の場合はレッドストーンブロックを使います                                                                                                                                                                                                                                      |
| `villageRailPowerRun`            | 整数、0以上        | `0`        | 何行かごとに、バニラのレールの線路に、レッドストーンブロックの上のパワードレールを組み込むので、トロッコは走り続けます。`0` では動力付きの線路はなく、バニラのレール以外の線路はこれを無視します                                                                                                                                          |
| `villageRailClimb`               | 整数、1以上        | `8`        | 路線が1ブロック登るか下るごとに、水平に何行走るか。`1` では道路と同じ急勾配になります                                                                                                                                                                                                                                                     |
| `villageRailTail`                | 整数、0以上        | `48`       | 鉄道の路線が、都市の最後の地区を越えて、両端でどこまで走り続けるか                                                                                                                                                                                                                                                                        |
| `villageRailSupportBlock`        | テキスト           | 空         | 路線が水や落差の上を走る場所で、架台の下の柱のブロック。空の場合はオークの原木を使います                                                                                                                                                                                                                                                  |
| `villageRailDeckBlock`           | テキスト           | 空         | 架台が線路敷きを載せる床。空の場合はオークの板を使います                                                                                                                                                                                                                                                                                  |
| `villageRailBarrierBlock`        | ブロック           | 空         | 架台の床の両端に沿った柵です。空の場合は立てません                                                                                                                                                                                                                                                                                        |
| `villageRailBridgeFrameBlock`    | ブロック           | 空         | 長い架台にかける頭上のフレームで、床の両側に柱を立て、上に梁を渡します。フレームのあるすべての行は、その支柱も線路敷きまで伸ばします。空の場合は作りません                                                                                                                                                                                |
| `villageRailBridgeFrameTopBlock` | ブロック           | 空         | そのフレームの上に渡す梁です。空の場合は `villageRailBridgeFrameBlock` を使います                                                                                                                                                                                                                                                         |
| `villageRailBridgeFrameHeight`   | 整数、2以上        | `4`        | フレームが床の上に空ける頭上の高さ（ブロック）で、梁はその1ブロック上にあります                                                                                                                                                                                                                                                           |
| `villageRailBridgeFrameRun`      | 整数、2以上        | `24`       | 複数のフレームを立てられる長さの架台で、フレームを何行ごとに立てるか                                                                                                                                                                                                                                                                      |
| `villageRailBridgeFrameLeast`    | 整数、2以上        | `24`       | フレームが付く最短の架台。それより短い架台は何も付けません                                                                                                                                                                                                                                                                                |
| `villageRailTunnelBlock`         | テキスト           | 空         | 路線が丘を登るのではなく貫いて掘る場所で、内張りに使うブロック。空の場合はトンネルを掘りません                                                                                                                                                                                                                                            |
| `villageRailTunnelDepth`         | 整数、1以上        | `6`        | ある区間が切り開かれるのではなくトンネルで掘られるために、線路敷きの上にどれだけの地面が必要か。`villageRailTunnelBlock` が必要です                                                                                                                                                                                                       |
| `villageRailTunnelLightBlock`    | ブロック           | 空         | 鉄道トンネルの天井の中央線に沿って埋め込む明かりです。空の場合は明かりを付けません                                                                                                                                                                                                                                                        |
| `villageRailTunnelLightRun`      | 整数、1以上        | `8`        | そのトンネルの明かりの間隔（ブロック）。ワールド座標を基準にするので、部品がそろいます                                                                                                                                                                                                                                                    |

**路線の通り方。** 路線は `villageRailDirection` が指定する軸に沿って平行に走り、都市の最初の井戸から順に、まず片側、次にもう片側へと間隔を空けて配置され、それぞれ、自身の線路敷きと次の路線の線路敷きの間に少なくとも `villageRailSpacing` ブロックの地面を保ちます。鉄道は、広場とその周りの区画を避けて始まり、通りに沿うことになる場所ではわきへずれます。地下鉄は井戸の行から始まり、`villageSubwaySpacing` 以内の最も近い通りへずれるので、道路の下を走ります。路線は区画より先に敷かれるため、開けた線路の上に区画が建つことはなく、都市の長さいっぱいに走り、その最後の地区を越えて両端で `villageRailTail` だけ続き、途中にあるほかの都市の7ブロック手前で止まります。通過するすべての地区が、都市がそこまで成長したかどうかに関係なく、自分の分の区間を敷きます。

**勾配。** 鉄道は通りのようには登りません。その線路敷きは、長い区間でならされた地面に従い、高さは最大でも `villageRailClimb` 行に1ブロックしか変わりません。地下鉄はその `villageSubwayDepth` 下の地面に従い、内張りが必要とする、ワールドの底より上の6ブロックの余地を除いて、路線のどこかでその深さを保てない場合、その路線はまったく敷かれません。地面が3ブロックを超えて落ち込む、または水に覆われている場所では、路線は架台の上を走ります：`villageRailDeckBlock` の床に線路を載せるか埋め込み、枕木も路肩もなく、`villageRailSupportBlock` の柱を両縁の下に4行ごとに立て、各柱は最大24ブロックまで固い地面に達するまで下ろされます。地面が上がる場所では、路線は切り開かれるか、線路敷きの上の地面が12行以上にわたって `villageRailTunnelDepth` の深さになると `villageRailTunnelBlock` で貫かれ、貫通は地面のブロックが天井を覆っている限り続きます。3ブロック以内に水がある切り通しは、水の高さまでトンネルの内張りで囲われ、線路敷きの脇の地面は、落ち込むところで埋め立てられます。路線全体にわたって、線路敷きの上に4ブロックが空けられます。架台は端から端まで一定の高さにあり、その両側の線路敷きはその高さに合わせてスロープで上がります。架台を水平に保つことと登る速度が食い違う場合は、水平が優先され、その脇のスロープは `villageRailClimb` が言うより早く段差を付けることがあります。`villageRailBridgeFrameLeast` 行以上の架台には、`villageRailBridgeFrameBlock` がブロックを指定していれば頭上のフレームが付き、`villageRailBridgeFrameRun` 行ごとに、架台の中央を対称の中心として立ち、フレームを載せるすべての行には、その支柱も付きます。通りが路線を横切る行には、フレームは付きません。

**踏切。** 通りは路線をまっすぐ横切ります。交差する場所では、路線は通りとその両側の1行先まで水平に保たれ、通りがその高さに勾配を合わせ、その逆はありません。通り自身の傾きでその高さへスロープを付けます。舗装は路面を保ち、線路はその上を1ブロック高く通りますが、`villageRailTrackSeat` が線路を線路敷きに埋め込む設定の場合は面一になるので、トロッコは通りを渡り、村人は線路を渡れます。通りがその6ブロック以上上に立っている、通りの下を貫く路線は、まったく交差しません：通りは自身の勾配を保ち、トンネルの上を通ります。その高さは、どの交差点、井戸、鉄道が保つ前の、1行に最大1ブロックしか登らないようにならされた通りの地面から読み取られます。

**玄関前。** 区画のすべてのドアの前の段は、地面が落ち込む場所では地面で埋められ、水の上に残された石の段は `villagePathVergeWaterBlock` で整えられます。

**線路。** `villageRailBlock` が空の場合、線路は路線に沿って向きを変えたバニラのレールで、`villageRailPowerRun` は、何行かごとにレッドストーンブロックの上にオンのパワードレールを置くので、トロッコは路線全体を走れます。線路敷きに埋め込まれた線路には、パワードレールはありません。鉄ブロックや鉄格子など、ほかのものが欲しいパックはそれらを指定します：原木のように軸を持つブロックは路線に沿って向きが変えられ、そのほかはそのまま敷かれます。レール、地下鉄、駅、下水道のすべてのブロックは、角括弧でステートを持てます。重み付きの混合をブロックごとに抽選する設定は、上の「ブロックの混合」に挙がっています。

#### 村の地下鉄

*村と都市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| 設定                            | 種類         | デフォルト | 説明                                                                                                                                                                                                                                                                                |
| ------------------------------- | ------------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | 整数、0以上  | `0`        | 都市が掘る地下鉄の路線の数。0では掘らず、何も抽選しないので、都市はそれがない場合とまったく同じに配置されます                                                                                                                                                                       |
| `villageSubwayDepth`            | 整数、6以上  | `24`       | 線路敷きが地表よりどれだけ下にあるか。路線は上の地面から勾配が付けられるので、水平に走るのではなく、その深さで土地に沿います                                                                                                                                                        |
| `villageSubwaySpacing`          | 整数、1以上  | `64`       | 都市の地下鉄の路線を、互いにどれだけ離しておくか                                                                                                                                                                                                                                    |
| `villageSubwayDirection`        | テキスト     | `any`      | 地下鉄の路線が走る向き：ew は東西、ns は南北、any は都市ごとの抽選                                                                                                                                                                                                                  |
| `villageSubwayWidth`            | 整数、3以上  | `3`        | 路肩を除いた線路敷きの幅                                                                                                                                                                                                                                                            |
| `villageSubwayBlock`            | ブロック     | 空         | 線路のブロック。空の場合はバニラのレールを敷きます                                                                                                                                                                                                                                  |
| `villageSubwayTrackSeat`        | 文字列       | `auto`     | 線路が線路敷きの上に載るか、埋め込まれるか、`auto` でブロックに任せるか                                                                                                                                                                                                             |
| `villageSubwayBedBlock`         | ブロック     | 空         | 線路敷きを作るブロック。空の場合は砂利を使います                                                                                                                                                                                                                                    |
| `villageSubwayTieBlock`         | ブロック     | 空         | 枕木として線路敷きを横切って置くブロック。空の場合は板を使います                                                                                                                                                                                                                    |
| `villageSubwayTieRun`           | 整数、1以上  | `2`        | 枕木を何ブロックごとに置くか                                                                                                                                                                                                                                                        |
| `villageSubwayTracks`           | 整数、0以上  | `0`        | 線路敷きが載せる平行な線路の数。0では幅が許すだけ載せます                                                                                                                                                                                                                           |
| `villageSubwayTrackGap`         | 整数、2以上  | `2`        | 平行な線路の間隔                                                                                                                                                                                                                                                                    |
| `villageSubwayShoulderBlock`    | ブロック     | 空         | 線路敷きの両側のブロック。空の場合は路肩を設けません                                                                                                                                                                                                                                |
| `villageSubwayShoulderWidth`    | 整数、0以上  | `1`        | その路肩の幅                                                                                                                                                                                                                                                                        |
| `villageSubwayPowerBlock`       | ブロック     | 空         | 動力付きの線路のブロック。空の場合はバニラのパワードレールを使います                                                                                                                                                                                                                |
| `villageSubwayPowerBase`        | ブロック     | 空         | 動力付きの線路の下に置いて駆動するブロック。空の場合はレッドストーンブロックを使います                                                                                                                                                                                              |
| `villageSubwayPowerRun`         | 整数、0以上  | `0`        | 動力付きの線路を何ブロックごとに置くか。0では敷きません                                                                                                                                                                                                                             |
| `villageSubwayTunnelBlock`      | テキスト     | 空         | 貫通部を内張りするブロック：両側の壁とその上の天井。空の場合は貫通部と駅を内張りなしで掘ります                                                                                                                                                                                      |
| `villageSubwayTunnelLightBlock` | ブロック     | 空         | トンネルの天井に明かりとして埋め込むブロック。空の場合は明かりを付けません                                                                                                                                                                                                          |
| `villageSubwayTunnelLightRun`   | 整数、1以上  | `8`        | その明かりの間隔（ブロック）。ワールド座標を基準にするので、部品がそろいます                                                                                                                                                                                                        |
| `villageSubwayClimb`            | 整数、1以上  | `8`        | 路線が1ブロック上下に段を付ける前に、何ブロック走るか                                                                                                                                                                                                                               |
| `villageSubwayTail`             | 整数、0以上  | `48`       | 路線が止まるまで、都市自身の部品を越えてどこまで走るか                                                                                                                                                                                                                              |
| `villageSubwaySurfaces`         | 整数、0〜100 | `25`       | 地下鉄の路線が一端で地表まで登り、そこから通常の鉄道として続く確率（100分率）で、背後はトンネル、前方は開けた線路になります。登りは1ブロックにつき villageSubwayClimb 行かかるので、深い路線は上がるのに長い区間を使います。0では、すべての地下鉄を全長にわたって埋めたままにします |

**地表に出ます。** `villageSubwaySurfaces` は、路線が端から端まで埋まったままでいる代わりに、一端で地表まで登り、そこから通常の鉄道として続く確率（100分率）で、背後はトンネル、前方は開けた線路になります。登りは `villageSubwayClimb` に従い、その行数につき1ブロックなので、`villageSubwayDepth` の深さの路線は、スロープだけで深さ × climb の行数を使い、その名に値するにはその先にも十分な区間が必要です。両方を収める余地のない路線は、地下にとどまります。登りは、路線が下を通る通りの遠い端より近くでは始まらないので、通りの中ではなく、都市の通りを過ぎたところで地上に出て、上がる区間に立つ区画はそれに場所を譲ります。駅は、登りが決まった後に確保され、スロープを避けます。`villageSubwayTunnelBlock` が空の場合、貫通部、駅、階段は内張りなしで掘られます。

#### 地下鉄の駅

*村と都市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| 設定                         | 種類        | デフォルト             | 説明                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------- | ----------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | 整数、0以上 | `0`                    | 駅の空間の長さ（ブロック数）です。路線が井戸に最も近い位置を通る列を中心にします。0にすると駅をまったく作りません                                                                                                                                                                                                                                                                                       |
| `villageSubwayStationRun`    | 整数、0以上 | `0`                    | 路線に沿って、都市の最初の井戸に最も近い駅から先に、さらに駅を置く間隔（ブロック数）です。0にすると井戸のそばの1つだけを作ります                                                                                                                                                                                                                                                                        |
| `villageSubwayPlatformWidth` | 整数、0以上 | `3`                    | ホームを作るために、空間を床の両側へどれだけ広げるかです                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayPlatformBlock` | ブロック    | 空                     | ホームの床に敷くブロックです。空にするとトンネルの内張りと同じブロックを敷きます                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayRailingBlock`  | ブロック    | `minecraft:iron_bars`  | 駅の階段が通りに開く出入口の周りに巡らせるブロックで、井戸に落ちる人が出ないようにします。空にすると出入口に手すりを付けません                                                                                                                                                                                                                                                                          |
| `villageSubwayBenchBlock`    | ブロック    | `minecraft:oak_stairs` | 駅のホームと階段口の脇に置くベンチの座面です。階段ブロックは線路と反対向きに置かれ、ベンチとして見えます。どのブロックでも使えます。空にするとベンチを置きません                                                                                                                                                                                                                                        |
| `villageSubwayBenchEndBlock` | ブロック    | `minecraft:oak_log`    | 駅のベンチの両端にある肘掛けです。空にすると座面の両端が空いたままになります                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayBenchLength`   | 整数、0〜32 | `5`                    | 駅のベンチの長さです。肘掛けも含みます。`0`にするとベンチを置きません                                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayStation`       | テキスト    | 空                     | 駅として使う、パックの structures フォルダーにある構造物です。立坑、階段、通りからの入口を含みます。ワールドで手で作り、ストラクチャーブロックで保存して、そのファイルをパックにコピーしてください。固体のセルは設置され、空気のセルはくり抜かれるので、形は説明ではなく建築そのものになります。空にすると駅をまったく作りません。読み込めない名前を指定するとエラーを1回ログに記録し、駅は作られません |
| `villageSubwayStationFoot`   | 整数、0〜64 | `4`                    | 駅の建築の足元にある、繰り返しの前に1回だけ敷くレイヤーの数です。床とホームへ出る出入口がここにあります                                                                                                                                                                                                                                                                                                 |
| `villageSubwayStationRepeat` | 整数、0〜64 | `12`                   | 駅の建築のうち繰り返すレイヤーの数です。1つの建築であらゆる深さに対応できるよう、立坑はこの帯を丸ごとコピーして伸び、余りは通路が吸収します。階段のちょうど1周分でなければ、階段同士がつながりません。`0`にすると建築は伸びません                                                                                                                                                                       |

**駅。** 地下鉄の路線に駅ができるのは、`villageSubwayStation`が読み込める建築を指しているときだけです。空のままでは、空間も階段も入口もできません。読み込めない名前を指定するとエラーを1回ログに記録し、駅は作られません。建築を指定すると、`villageSubwayStationLength`と`villageSubwayPlatformWidth`を設定した時点で、都市の最初の井戸の列に駅が1つできます。さらに路線に沿って`villageSubwayStationRun`ブロックごとにも駅ができます。各駅は、その建築を置く場所を探して最大48ブロックまで前後にずれます。条件は、その場所の全長にわたって路線に沿って走る通りのそばで、あらゆる通り、井戸、広場から外れていて、すでに確保された駅から駅の長さ＋7ブロック以上離れていることです。そこにある区画は場所を譲り、そのような場所がない駅は作られません。駅を持たない路線は空間を開けないので、入口のない空間ができることはありません。空間は長さ方向に水平に保たれます。床の両側へ`villageSubwayPlatformWidth`ぶん広げ、`villageSubwayPlatformBlock`を敷き、壁と天井はトンネルの内張りで作り、トンネル自身の`villageSubwayTunnelLightBlock`と`villageSubwayTunnelLightRun`で照らし、両端はトンネルの断面を壁でふさぎます。ホームから通路が駅の建築まで延び、建築は道路の下ではなくそばで通りまで上がります。建築は、8ブロック以内にある最寄りの通りの高さで地上に出ます。この高さは、その通りが地面で保つ高さであり、その上に架かった橋や坂の高さではありません。通りがない場合は地面の高さで出ます。都市が作られる場所で、ホームより3ブロック未満しか高くない場合、建築が伸びても上がりきれない場合、またはホームへの通路が32ブロックを超える場合、その駅は作られず、ログに理由が記録されます。その通りと建築の間の地面は同じ高さにそろえられ、低い部分は埋められ、頭上は空けられるので、駅へは道路から歩いて入れます。`villageSubwayBenchBlock`のベンチを、`villageSubwayBenchEndBlock`の肘掛け付きで、長さ`villageSubwayBenchLength`ぶんホームに置きます。

**駅を手で作ります。** `villageSubwayStation`は駅として使う構造物ファイルを指します。設定で形を記述する代わりに、誰かが建てた形をパックに同梱する方法です。ワールドで建て、ストラクチャーブロックで保存し（駅全体が空気も含めて収まるサイズにして、「エンティティを含めるかどうか」をオンにします）、ワールドの`generated/<namespace>/structures/`フォルダーにあるファイルをパックの`<namespace>/structures/`フォルダーにコピーして、パックに入れて配置します。駅が開けている部分には、ストラクチャーヴォイドではなく空気を使ってください。ブロックは建てたとおりに設置され、スポンジのセルはトンネルの内張りになり、空気のセルはくり抜かれ、中にあるもの（トロッコやアーマースタンドなど）も一緒に設置されます。配置は駅の場所の角から始まります。建築の中間部が繰り返されるので、1つの建築であらゆる深さに対応できます。最下部に`villageSubwayStationFoot`レイヤーが1回だけ敷かれ、床とホームへの出入口がここにあります。その上に、続く`villageSubwayStationRepeat`レイヤーの帯が、建築が通りに届くまで丸ごと積み重なります。この帯は階段のちょうど1周分でなければならず、そうでないとコピーの継ぎ目で階段がつながりません。高さ2ブロックの通路が出入口からホームまで下り、落差が大きくてまっすぐ進めない場合は、空間に沿って折り返します。建築の頭上は8ブロック上まで空けられ、通りの高さの開口部の周りに`villageSubwayRailingBlock`の手すりが巡り、そのそばにベンチが置かれます。読み込めない建築を指定すると、どこにも駅は作られず、エラーが1回ログに記録されます。建築が通りまで上がれない駅は、都市の計画時に空間なしで除外され、理由がログに記録されます。通りへの開口部は建築自身が持っています。

#### 鉄道の接続

*村と都市*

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
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| 設定                           | 種類        | デフォルト | 説明                                                                                                                                                                                                                        |
| ------------------------------ | ----------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false  | `false`    | `true`：継ぎ目をはさんで最初の路線が向かい合う、隣り合う都市同士をつなぎます。`villageRailLines`が必要です。地上の路線がないパックでは`villageSubwayLines`が必要です。`false`：隣り合う都市は継ぎ目をはさんでつながれません |
| `villageRailLinkLeast`         | 整数、0以上 | `128`      | 敷設する接続の最短の長さです。支線、幹線、支線の合計で、ブロック数で表します                                                                                                                                                |
| `villageRailLinkMost`          | 整数、0以上 | `1024`     | 敷設する接続の最長の長さです。支線、幹線、支線の合計で、ブロック数で表します                                                                                                                                                |
| `villageRailLinkBridgeMost`    | 整数、0以上 | `96`       | 接続に必要になりうる橋の最長の長さです。それより広い水域や深い谷をまたぐ接続は敷かれません                                                                                                                                  |
| `villageRailLinkTunnelMost`    | 整数、0以上 | `192`      | `villageRailTunnelBlock`がトンネルを掘る場所で、接続に必要になりうるトンネルの最長の長さです。それ以上掘ることになる接続は敷かれません                                                                                      |
| `villageRailLinkStation`       | テキスト    | `both`     | 幹線の手前にある各支線の駅です。`both`は線路の両側にホームを作り、`one`は幹線に向かって進む列車の左側に1つだけホームを作り、`none`は駅を作りません                                                                          |
| `villageRailLinkStationLength` | 整数、0以上 | `16`       | 駅のホームの長さ（行数）です。`0`にすると駅を作りません                                                                                                                                                                     |
| `villageRailLinkPlatformWidth` | 整数、0以上 | `3`        | 各ホームの幅（ブロック数）です                                                                                                                                                                                              |
| `villageRailLinkPlatformBlock` | ブロック    | 空         | ホームを作るブロックです。空にすると石レンガを使います                                                                                                                                                                      |

**接続とは。** 鉄道の接続は、隣り合う都市を1つのネットワークにつなぎます。都市は都市グリッド（`villageCitySpacing`）のセル1つにつき1つ作られ、接続はセルの間の継ぎ目に沿って走ります。各都市の最初の路線は終端の先も支線として続き、継ぎ目までまっすぐ延びて、継ぎ目に沿って直角に敷かれた幹線と出会います。幹線は一方の支線からもう一方の支線までを結び、どちらの先にも延びません。`villageRailLines`が必要です。地上の路線がないパックでは`villageSubwayLines`が必要で、デフォルトでは`false`です。

**つながる都市。** 2つの都市がつながるのは、隣り合うセルにあり、最初の路線が両者の間の継ぎ目を横切る軸に沿って走り、接続全体の長さ（井戸から井戸まで線路に沿って測ります）が`villageRailLinkLeast`ブロックから`villageRailLinkMost`ブロックの間にあるときだけです。判断のすべてはシード値と2つの都市の位置から導かれるので、どちらの都市やチャンクが先に作られても同じ結果になります。全体を作れない接続は、半分だけ作るのではなく、まったく敷かれません。設定が許すより長い橋やトンネルが必要になる接続、ワールドボーダーの外に出る接続、森の洋館にぶつかる接続、`structureSeparation`が許す距離より2つの都市が近くなる接続、継ぎ目の合流点がセルの角に近すぎる接続がこれにあたります。幹線は実際に作られた都市に向かってのみ敷かれます。`structureMost`のような上限で隣の都市が止められた場合や、小さすぎて残らなかった場合は、幹線のどちら側も、その都市自身の終端の先の支線も作られません。固定された都市も同じようにつながり、1セルに1つです。固定された都市が2つあるセルは、どちらともつながりません。ほかの都市は、互いを避けるのと同じように、成長しても接続の支線と幹線を避けます。

**勾配。** 支線と幹線は鉄道の路線であり、都市の路線とまったく同じように、整地、橋渡し、トンネル掘り、交差が行われます。上に挙げた`villageRailClimb`と、橋およびトンネルの設定が使われます。支線が幹線と出会う場所では、両方が水平になり、そのそばの駅も水平になります。

**合流部。** 支線は、幹線の手前側の線路にだけつながります。その線路は、支線の中央が出会う場所で途切れ、支線の左の線路は左にカーブして合流し、右の線路は右にカーブして合流し、奥の線路はそのまま通り抜けます。線路が2本の場合、幹線が上に、支線が下から来ると次のようになります。

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x`は路盤、`o`は線路です。2つの支線が数ブロック以内に到着してしまう場合は、2つ目の都市の最初の路線が1つ目に合わせて横にずれ、2つは代わりに十字路で出会います。各支線は、上と同じ要領で、自分に近い側の線路にだけ合流します。幹線の2本の線路は支線の中央で途切れ、線路同士が交差することはありません。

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

**地下鉄。** 地下鉄の路線だけを持つパックでは、接続は都市の最初の地下鉄の路線を使います。路線は幹線に向かって地中から上がり、スロープの長さは`villageSubwayDepth`×`villageSubwayClimb`行で、地表で駅と合流部に達します。この種の都市は片側だけでつながり、つながるのは接続の短い側です。幹線は`villageRail`の設定で作られる地上の鉄道です。支線にそのスロープと駅の余地がない場合は、幹線のほうが地下鉄へ下ります。つまり接続全体（支線と幹線）が`villageSubwayDepth`の深さの地下にとどまり、`villageSubway`の設定で作られ、駅なしで同じ合流部で出会います。

#### 村の装飾

*村と都市*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 設定                  | 種類        | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------- | ----------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | リスト      | 空         | 都市の通りに沿ってまく装飾です。パックのワールド生成を指す name=weight の組で指定します（例: mypack:street_flowers=2）。empty という名前は、何も置かずに残す場所の割合です。name=weight の形で書かれていないエントリーは除外されます。通りの両側の路肩で、villageDecorSpacing ブロックごと（デフォルトでは3）にこのリストが抽選され、その場所の地面が高くても置かれますが、トンネル内、区画の下、広場、ドアから2ブロック以内には置かれません。空にすると何もまきません |
| `villageDecorSpacing` | 整数、1〜16 | `3`        | 通りの各側で、装飾を置く場所の間隔（ブロック数）です。1から16の範囲に収められます。間隔より幅の広いテンプレートは、隣と詰まることがあります                                                                                                                                                                                                                                                                                                                            |

### 構造物

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures`がこのグループを決めます。無効にするバニラの構造物、その間隔、最小間隔、スポーン距離、バイオーム、スポーン、固定位置、地形の適応が含まれます。

| 設定                            | 種類                                            | デフォルト                                                | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------- | ----------------------------------------------- | --------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | リスト                                          | 空                                                        | バニラの構造物を配置する間隔をチャンク単位で指定します。structure=chunks の形のエントリーで、1.12.2の名前（temples、monuments、mansions、mineshafts、strongholds、netherbridges、endcities、villages）か、pillager_outposts のような構造物セットのIDを使います。mineshafts の数値は、その数のチャンクにつき1つの割合で、strongholds ではリングの距離です。ネザー要塞は独自のグリッドを保ち、netherbridges の間隔はそこには及びません                                                                                                                                                                                                                                                                                                            |
| `structureSeparation`           | リスト                                          | 空                                                        | 同じ構造物が互いに近づける最小の距離をチャンク単位で指定します。structure=chunks の形のエントリーで、strongholds ではリングの広がりです。temples、mineshafts、netherbridges は独自の最小間隔を保ち、この設定は及びません。monuments では、間隔と同じ大きさの最小間隔は間隔より1小さい値に下げられ、ログに記録されます                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureMost`                 | リスト                                          | 空                                                        | 1つのディメンションが持てる村の最大数を villages=count の形（例: villages=100）で指定します。ほかの構造物には上限がありません。その数だけ作られると、structureAt で固定されたチャンクを除き、新しい村はどのチャンクにも作られません。0、またはエントリーがない場合は上限なしです                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `structureSpawners`             | `structure=entity`のリスト                      | 空                                                        | バニラの構造物の中にあるモンスタースポナーがスポーンさせるものです。カンマ区切りで、スポナーごとにランダムに選ばれます。スポナーを置くのは、ダンジョン、廃坑、ネザー要塞、要塞の4つです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `structureMinDistanceFromSpawn` | リスト                                          | 空                                                        | 構造物が始まる、ワールドのスポーン地点からの距離をブロック単位で指定します。structure=blocks の形のエントリーです。ワールドのスポーン地点から測り、新しいワールドがまだ地点を決めている間は、設定されていればパックの worldSpawn から、なければワールドの原点から測ります                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureBiomes`               | リスト                                          | 空                                                        | 構造物が生成されうる場所を structure=biome,biome の形のエントリーで指定します。バイオームIDのほか、シラカバの森のようにゲームが表示する名前、desert のようにプレフィックスのないバニラの名前、SANDY のようなバイオームタイプを使えます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureBiomesAreBlacklist`   | `structure=true`または`structure=false`のリスト | 空                                                        | 各構造物のバイオームリストの向きです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `structureSpawns`               | リスト                                          | 空                                                        | バイオームの指定にかかわらず構造物がスポーンさせるモブを structure=namespace:entity:weight:least:most の形のエントリーで指定します。カンマ区切りです。このリストは、モブの種類を問わず、その構造物自身のモブのリストをまるごと置き換えます。= の後ろが空のリストなら、何もスポーンしません                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `structureAt`                   | `structure=x,z`のリスト                         | 空                                                        | 構造物を正確な位置に固定します。[正確な位置の構造物](07-generating-the-world.md#正確な位置の構造物)を参照してください                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureAdaptation`           | リスト                                          | 森の洋館は `beard_thin`、ほかの構造物はバニラの適応のまま | 構造物に合わせて地形をどう適応させるかを structure=mode の形のエントリーで指定します。mode は none、bury、beard_thin、beard_box、encapsulate です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `terrainAdaptation`             | 真偽値                                          | `false`                                                   | `true`：RDPL独自の都市の通りを、くぼみのたびに支柱で持ち上げるのではなく、地形に沿わせて敷きます。villagePath と villageRail のオプションもこれと併せて読み込まれます。地形が変わるため、`true`で作ったワールドは`false`で作ったものと異なります。都市は villageCitySpacing の定めるとおりに配置され、0のときは1つも作られません。`false`：RDPL独自の都市の通りは、くぼみのたびに支柱で持ち上げて建てられ、地形はそのまま残ります                                                                                                                                                                                                                                                                                                               |
| `villagePieces`                 | リスト                                          | 空                                                        | ここに挙げた村の区画を、1行に1つずつ指定します。villages ファイルの完全なID（mypack:smithy など）、プレフィックスのない名前、またはテンプレートの区画が建てる構造物の名前を使います。villagePiecesAreBlacklist が `true` の間は、ここに挙げた構造物は、ゲームが読み込む場所ではどこでも空になります。minecraft:village/plains/houses/plains_small_house_1 のように、ゲーム自身の村の家も含まれます                                                                                                                                                                                                                                                                                                                                              |
| `villagePiecesAreBlacklist`     | 真偽値                                          | `true`                                                    | `true`：villagePieces の区画は建てられません。`false`：それらの区画だけが建てられます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villageBlocks`                 | リスト                                          | 空                                                        | 村の区画を建てるブロックを original=replacement の組で指定します（例: minecraft:cobblestone=mypack:ruby_brick）。どちら側も角括弧でステートを付けられ、その場合は元のブロックが完全に一致しなければなりません。組には100分の確率を付けられます（minecraft:cobblestone=minecraft:mossy_cobblestone,20）。確率はブロックが置かれる場所でワールドのシード値から決まります。at=block を付けるとそのブロックがある場所だけ、under=block を付けるとそのブロックの上だけに適用されます。確率も条件もない組が先に適用されるので、条件付きの組でその結果を風化させることができます。対象は農場と、都市が建てるゲーム自身の村の家です。通り、井戸、街灯、テンプレート区画の構造物は対象になりません。空にすると、すべてのブロックが置かれたままになります |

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
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning`がこのグループを決めます。モブのスポーン上限、敵対モブのスポーン率、明るさの上限が含まれます。

| 設定                          | 種類                   | デフォルト | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------- | ---------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surfaceDayMonsterRate`       | 数値、0.0〜4.0         | `1.0`      | 昼の地表での敵対モブのスポーンにかける倍率です。`1.0`がバニラで、洞窟に手を加えずに、日中の地表のスポーンだけを止められます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `surfaceNightMonsterRate`     | 数値、0.0〜4.0         | `1.0`      | 夜の地表について、同じ設定です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `undergroundDayMonsterRate`   | 数値、0.0〜4.0         | `1.0`      | 昼の地下について、同じ設定です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `undergroundNightMonsterRate` | 数値、0.0〜4.0         | `1.0`      | 夜の地下について、同じ設定です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `monsterCap`                  | 整数、-1〜1000         | `-1`       | 同時に読み込まれる敵対モブの数です。バニラは70で、`-1`ならそのままにします                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `creatureCap`                 | 整数、-1〜1000         | `-1`       | 友好的な動物について、同じ設定です。バニラは10です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `ambientCap`                  | 整数、-1〜1000         | `-1`       | コウモリなどについて、同じ設定です。バニラは15です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `waterCreatureCap`            | 整数、-1〜1000         | `-1`       | イカについて、同じ設定です。バニラは5です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `monsterSpawnLight`           | 整数、-1〜15           | `-1`       | バニラの判定に加えて、敵対モブがスポーンできるブロック光の最大の明るさです。-1ならバニラの規則だけを使います。スポナーには影響しません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `skyAnimals`                  | 真偽値                 | `true`     | `true`：バニラの地形の上空にある空の陸地に、モンスター以外のモブが自然にスポーンします。特に空に浮かぶ島に関わります。`false`：動物、コウモリ、モンスターでないすべてのモブは下の地上に留まります。スポナーには影響しません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `threatItems`                 | リスト                 | 空         | プレイヤーの脅威レベルを上げるアイテムを item=level,count の形のエントリーで指定します。末尾に ,each または ,batch を付けられます（例: minecraft:diamond_sword=5,1、minecraft:diamond=1,16,batch）。デフォルトの each は、持っている1個ごとにレベルを加算し、count 個までを数えます。batch は、count 個持つごとに1回レベルを加算します。count がアイテムのスタックサイズを超える場合は、スタックサイズに切り詰められます。アイテムを持つ読み込み済みのエンティティはすべて運び手になります。プレイヤーのメインインベントリ、防具、オフハンド、ドロップされたスタック、荷物を運ぶラバやチェスト付きトロッコのようにアイテムの入れ物を持つもの、ほかのモブが持つアイテムや防具が対象です。空にすると脅威レベルはオフになります。 |
| `threatLevels`                | リスト                 | 空         | 各段階に入るスコアを昇順で指定します。`10, 25, 50`なら3つの段階になります。空にすると脅威レベルはオフになります                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `threatMost`                  | 整数、-1〜100000       | `-1`       | スコアの上限です。`-1`なら上限なしです                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatSpawnRate`             | 数値、0.0〜8.0         | `1.0`      | 最上位の段階にいる運び手から128ブロック以内での敵対モブのスポーンを、ほかの倍率に重ねて増減させます。下の段階には、その割合に応じた分が適用されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `threatNotice`                | 数値、0.0〜64.0        | `0.0`      | 最上位の段階にいる運び手を、バニラのモブを含む敵対モブが、さらに何ブロック遠くから見つけるかです。これも下の段階に割り振られます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `threatSays`                  | `band=message`のリスト | 空         | プレイヤー自身の段階が変わったときに黄色で表示する行です。段階`0`は、最初の段階を下回って戻ったときの行です                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

### 岩盤

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock`がこのグループを決めます。平らな岩盤と、そのディメンションおよびバイオームのリストが含まれます。

| 設定                                | 種類                      | デフォルト                                                                               | 説明                                                                                                                                                                                                                    |
| ----------------------------------- | ------------------------- | ---------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | 真偽値                    | `false`                                                                                  | `true`：ワールド最下部のギザギザの岩盤を、平らな層に置き換えます。`flatBedrockRetrogen`が`true`でない限り、新しいチャンクだけが対象です。`false`：岩盤はギザギザのまま残ります                                          |
| `flatBedrockDimensions`             | リスト                    | `["minecraft:overworld"]`                                                                | 平らにするディメンションをIDで指定します。空なら、すべてのディメンションが対象です。ほかのModがディメンションファイルで定義したディメンションもIDで使えます。コードで作られたものは、警告をログに記録して手を加えません |
| `flatBedrockDimensionsAreBlacklist` | 真偽値                    | `false`                                                                                  | `true`：平らにする処理は挙げたディメンションを除外します。`false`：それらだけに適用されます                                                                                                                             |
| `bedrockLayers`                     | 整数、1〜5                | `1`                                                                                      | 残す岩盤の層の数です                                                                                                                                                                                                    |
| `flatBedrockBiomes`                 | バイオーム名のリスト      | 空                                                                                       | 平らにするバイオームを、表示名またはレジストリ名で指定します。空なら、すべてのバイオームが対象です                                                                                                                      |
| `flatBedrockBiomesAreBlacklist`     | 真偽値                    | `false`                                                                                  | `true`：平らにする処理は挙げたバイオームを除外します。`false`：それらだけに適用されます                                                                                                                                 |
| `flatBedrockRoof`                   | 真偽値                    | `false`                                                                                  | `true`：ネザーの天井のように、ディメンションに岩盤の天井がある場合は、それも平らにします。`false`：岩盤の天井はギザギザのまま残ります                                                                                   |
| `flatBedrockFiller`                 | ブロック                  | 空                                                                                       | 取り除いた岩盤の代わりに入れるブロックです。空にするとディメンションごとに選ばれます。石、ネザーラック、エンドストーンです                                                                                              |
| `flatBedrockFillers`                | `dimension=block`のリスト | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | ディメンションごとの代替ブロックです。挙げたディメンションでは`flatBedrockFiller`より優先されます                                                                                                                       |
| `flatBedrockBiomeTypes`             | リスト                    | 空                                                                                       | flatBedrockBiomes と併せて、岩盤を平らにするバイオームタイプです。minecraft:is_ocean のようなバイオームタグか、OCEAN のような1.12.2のタイプ名で指定します。flatBedrockBiomesAreBlacklist はこれにも適用されます         |
| `flatBedrockRetrogen`               | 真偽値                    | `false`                                                                                  | `true`：すでに存在するチャンクの岩盤も平らにします。各チャンクは1回だけ処理されてその印が残り、元に戻すことはできません。元のパターンはどこにも記録されないためです。`false`：既存のチャンクの岩盤はそのまま残ります    |
| `flatBedrockRetrogenKey`            | テキスト                  | `0000`                                                                                   | すべてのチャンクを、岩盤を平らにする対象に再びするには、この値を変更します                                                                                                                                              |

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

`control.entities`がこのグループを決めます。どのプレイヤーからも遠いエンティティのテンポを落とす設定です。

| 設定                  | 種類           | デフォルト                | 説明                                                                                                                                                                                                                                                                                                                        |
| --------------------- | -------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | 真偽値         | `true`                    | `true`：どのプレイヤーからも遠いエンティティのティックの頻度を下げます。ティックされないままになるものはなく、テンポが遅くなるだけです。`false`：すべてのエンティティが通常の速さでティックします                                                                                                                           |
| `slowedKinds`         | リスト         | `["items", "experience"]` | ティック数を減らす種類です。items、experience、projectiles があり、projectiles は矢、トライデント、投げた雪玉、卵、ポーション、エンチャントの瓶、エンダーパール、ラマの唾です。自分で考えて動くものは、ここに挙げなくても常に減速されます。次の行動を選ぶ頻度が下がるだけで、動きは毎ティック続きます。機械は減速されません |
| `slowDistance`        | 整数、64〜4096 | `192`                     | 最も近いプレイヤーからどれだけ離れる（ブロック数）とチャンクが減速されるかです。ゲームは64を超えるとほとんどのエンティティをプレイヤーに伝えなくなるので、それより小さい値は意味がありません                                                                                                                                |
| `slowRate`            | 整数、1〜20    | `4`                       | 減速されたチャンクには、この回数に1回だけティックが与えられます。1なら減速なし、20なら1秒に1回です                                                                                                                                                                                                                          |
| `neverSlowed`         | リスト         | 空                        | どれだけ遠くにあっても手を加えないエンティティを namespace:name の形で指定します                                                                                                                                                                                                                                            |
| `slowRecheck`         | 整数、1〜100   | `20`                      | 最も近いプレイヤーまでの距離を計算し直す頻度（ティック）です。各プレイヤーは自分自身について数えられるため、遠くに1人でいる人にも、その人自身の静かな空間が保たれます                                                                                                                                                       |

### 陸地、保持、およびModのメッセージ

*各グループの役割*

`control.chunks`がこのグループを決めます。スポーンチャンクの半径、事前生成、レトロジェンとリセット、ウェルカムの行、says カード、ゲームのトーストが含まれます。

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| 設定                          | 種類             | デフォルト                               | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------- | ---------------- | ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | 真偽値           | `false`                                  | `true`：\"retrogen\": true と指定したワールド生成エントリーについて、すでに存在するチャンクにも追いつかせます。`false`：すでに存在するチャンクはそのままです。どちらの場合も、チャンクは生成時に印が付けられるので、あとから`true`にしても、影響するのはパックより古いチャンクだけです                                                                                                                                                                                                                                                                                                 |
| `adoptExistingChunks`         | 真偽値           | `false`                                  | `true`：すでに存在するチャンクを、このパックが生成したものとして扱い、レトロジェンに任せずに印を付けます。同じ鉱石をすでに生成していたModを置き換えるときに`true`にすると、レトロジェンで鉱石が二重にならずに済みます。あとから追加されたワールド生成のエントリーは、それらのチャンクにもレトロジェンされます。`false`：すでに存在するチャンクも、ほかと同じようにレトロジェンされます                                                                                                                                                                                                 |
| `saysCard`                    | 真偽値           | `false`                                  | `true`：このModが表示する行（ウェルカム、途中参加したプレイヤーが受け取る土地づくりの通知、実行の終了、脅威の行。実行中の進行状況はアクションバーに残ります）を、チャットではなく右下隅のカードとして表示します。カードはスライドインして8秒間表示され、フェードアウトします。画面を開いているときにも表示されます。`false`：行はチャットに表示されます                                                                                                                                                                                                                                |
| `saysIcon`                    | テキスト         | 空                                       | カードに描くアイテムです（例: minecraft:compass）。空にすると何も描きません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `saysColor`                   | テキスト         | 空                                       | カードの背景色を16進数で指定します（例: 1E2630）。空にすると暗いスレート色を使います                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `saysImage`                   | テキスト         | 空                                       | パックのクライアントアセットにあるPNGを、カードの背景として全体に引き伸ばします（例: rubyworld:textures/gui/card.png）。色の上に描かれます。空にすると何も描きません                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `saysBackground`              | 真偽値           | `true`                                   | `true`：カードのパネル、枠線、色の帯と、ウェルカムや保持の注記の背後にある暗い背景を描きます。`false`：文字だけが残り、文字の影は保たれます。saysImage が設定されていれば、それも残ります                                                                                                                                                                                                                                                                                                                                                                                              |
| `saysFont`                    | テキスト         | 空                                       | カードの文字のフォントを namespace:name の形で指定します（例: パックの assets/rubyworld/font/runes.json を使う rubyworld:runes）。空にするとRDPLのフォントを使います                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `toasts`                      | 真偽値           | `false`                                  | `true`：ゲームのトースト（進捗、解放されたレシピ、チュートリアルのヒント、システムの通知で右上隅に出るポップアップ。ほかのModのトーストも含みます）を表示します。`false`：何も表示されません。次に参加するワールドまたはサーバーから有効になります。ワールドテンプレートで、代わりに表示する種類を挙げることもできます                                                                                                                                                                                                                                                                 |
| `hiddenToasts`                | リスト           | `["unsecure_server_warning"]`            | `toasts` で種類が表示される場合でも、決して表示されないトースト。ゲーム自身の通知はトーストのIDを小文字にした名前で、ほかのトーストはModのものも含めて完全なクラス名で指定します。サーバーのリストは各プレイヤーが参加したときに届きます。`unsecure_server_warning`はそのリストが届く前に表示されるので、そのトーストはプレイヤー自身のリストで決まります。次に参加するワールドまたはサーバーから有効になります。ワールドテンプレートでは同じリストを`hiddenToasts`として設定します                                                                                                    |
| `pregenOnNewWorld`            | 整数、0〜8192    | `0`                                      | 誰かが遊ぶ前に、新しいワールドのスポーン地点の周りでどこまで（チャンク単位）土地を作るかです。ゲームは自分でスポーン地点の周囲12チャンクを作るので、12が下限で、0は何もしないのではなくこの下限を意味します。ゲームがどのみち作るはずだった地面を、少しずつ読み込む代わりに、まとめて1回で取り込んで明るさを計算します。ゲームより遠くまで作る場合は、値を上げてください                                                                                                                                                                                                               |
| `pregenToBorder`              | 真偽値           | `false`                                  | `true`：新しいワールドで、決まったチャンク数の代わりに、ワールドボーダーまで土地を作ります。スポーン地点ではなくボーダーの中心を基準にします。`false`：決まったチャンク数の範囲で、スポーン地点を中心に土地を作ります。ボーダーを一度も狭めていないワールドには届く先のボーダーがないので、対象外になります                                                                                                                                                                                                                                                                            |
| `pregenAllDimensions`         | 真偽値           | `false`                                  | `true`：pregenDimensions に挙げたものだけでなく、サーバーが持つすべてのディメンション（Modのものも含む）の土地を作ります。オーバーワールドが先で、残りはID順です。pregenDimensionsWhenEntered に挙げたものは、引き続き最初の訪問者に任されます。`false`：pregenDimensions に挙げたディメンションだけ土地が作られます                                                                                                                                                                                                                                                                   |
| `pregenResume`                | 真偽値           | `false`                                  | `true`：停止された実行や途中で打ち切られた実行を、次にワールドを読み込んだときに、最初からやり直すのではなく、続きから再開します。`false`：最初からやり直します                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenChunksInFlight`        | 整数、1〜512     | `32`                                     | 土地づくりの実行がゲームに一度に要求するチャンクの数です。多くするとワールド生成のスレッドが忙しくなり、待たされているプレイヤーに対するサーバーの反応は鈍くなります                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenBackup`                | 真偽値           | `false`                                  | `true`：事前生成が終わると、プレイヤーがまだ待機させられている間に、ワールドをまっさらなバックアップとしてコピーします。このコピーはリセット時に復元されるもので、パックが一致しなくなったコピーは捨てられて作り直されます。`false`：バックアップは作られません                                                                                                                                                                                                                                                                                                                        |
| `resetClearsEntities`         | 真偽値           | `true`                                   | `true`：マップのリセット時に、プレイヤー以外のすべてのエンティティを削除します。`false`：エンティティはそのまま残ります                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `resetClearsScores`           | 真偽値           | `true`                                   | `true`：マップのリセット時に、パックが持つすべての目標を0に戻し、新しい試合をゼロから始められるようにします。チーム自体は残ります。`false`：目標のスコアはそのまま残ります                                                                                                                                                                                                                                                                                                                                                                                                             |
| `resetClearsInventory`        | 真偽値           | `false`                                  | `true`：マップのリセット時に、すべてのプレイヤーのインベントリを空にします。防具とオフハンドも含みます。`false`：インベントリはそのまま残ります                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `resetClearsExperience`       | 真偽値           | `false`                                  | `true`：マップのリセット時に、すべてのプレイヤーの経験値をレベル0に戻します。`false`：経験値はそのまま残ります                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `spawnChunkRadius`            | 整数、0〜1024    | `128`                                    | プレイヤーがいてもいなくても、スポーン地点からどこまで（ブロック単位）チャンクを読み込んだままにするかです。（ブロック数 + 8）/ 16 で上下左右に整数のチャンクへ丸められるので、128なら各方向8チャンクを保持します。ワールドの開始時には、サーバーの準備が整う前に、オーバーワールドがそれぞれの方向に4チャンク広い正方形を準備します。128なら25×25チャンクです。0にすると何も準備も保持もせず、スポーン地点周辺はほかの場所と同じようにアンロードされます。RDPLは独自のチケットでチャンクを保持するので、1.21.1では、このキーが有効な間、spawnChunkRadius のゲームルールは何もしません |
| `spawnChunkRadii`             | リスト           | 空                                       | オーバーワールドの半径を dimension=blocks の形で指定します（例: minecraft:overworld=64）。spawnChunkRadius より優先されます。スポーンチャンクを持つのはオーバーワールドだけなので、ほかのディメンションのエントリーは何も変えません                                                                                                                                                                                                                                                                                                                                                    |
| `welcomeSays`                 | リスト           | `[WELCOME]`                              | ログインのたびと事前生成のあとに、緑色で表示されるウェルカムの行です。単独のエントリーはどこでも使われる行になり、dimension=message の形のエントリーはそのディメンションでこれを上書きし、そこに到着するたびにも挨拶します（例: minecraft:the_nether=Welcome to the Nether!）。= の後ろのメッセージが空だと、そのディメンションでは表示されません。リストが空だと何も表示されません。デフォルトのままなら各プレイヤーの言語で表示されます                                                                                                                                              |
| `pregenBorderLimit`           | 整数、1〜1875000 | `8192`                                   | そこまでボーダーを広げて土地を作ることが拒否される、ボーダーの限界（上下左右にチャンク単位）です。ミスが何週間も走り続けるのを防ぐためのもので、上げるためのものではなく、パックからは設定できません。8192四方には2億6800万チャンクがあります **コンフィグのみ。**                                                                                                                                                                                                                                                                                                                     |
| `pregenDimensions`            | リスト           | `["minecraft:overworld"]`                | 新しいワールドで土地を作るディメンションをIDで指定します。指定した順に、1つずつ処理されます                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `pregenDimensionsWhenEntered` | リスト           | 空                                       | 土地を事前には作らず、誰かが初めてそこに足を踏み入れたときに、同じ範囲まで作るディメンションです。終わるまでは同じように全員を待機させます。ここと pregenDimensions の両方に挙げたものは、事前に作られます                                                                                                                                                                                                                                                                                                                                                                             |
| `pregenRunningSays`           | テキスト         | `World pregeneration running, %d%% done` | ワールドの生成中にプレイヤーに見える進行状況のメッセージです。%d は進行率で、2つ目の %s はディメンションです。空にすると何も知らせません。デフォルトのままなら各プレイヤーの言語で表示されます                                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenFinishedSays`          | テキスト         | `World pregeneration finished`           | 生成が終わったときにプレイヤーに見えるメッセージです。空にすると何も知らせません。デフォルトのままなら各プレイヤーの言語で表示されます                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `pregenStoppedSays`           | テキスト         | `World pregeneration stopped`            | 生成が途中で止められたときにプレイヤーに見えるメッセージです。空にすると何も知らせません。デフォルトのままなら各プレイヤーの言語で表示されます                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenSpectatingSays`        | テキスト         | `Spectating until the world is ready`    | ワールドの生成中にスペクテイターで待機させられているプレイヤーに、画面中央に表示されるメッセージです。空にすると何も表示されません。デフォルトのままなら各プレイヤーの言語で表示されます                                                                                                                                                                                                                                                                                                                                                                                               |
| `pregenLogo`                  | テキスト         | `center`                                 | 事前生成が終わったときにロゴを置く位置で、画面中央のテキストの上に、left、center、right のいずれかを指定します。ロゴは常に表示されます。不明な語は center として読まれます                                                                                                                                                                                                                                                                                                                                                                                                             |
| `pregenBackupSays`            | テキスト         | `Pack requested world backup`            | バックアップのコピー中にプレイヤーに表示される、画面中央のメッセージです。空にすると何も表示されません                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `resetSays`                   | テキスト         | `Pack requested map reset`               | /rdpl reset がマップを元に戻している間、プレイヤーに表示される画面中央の行です。空にすると黙ってリセットします                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `resetSendsTo`                | テキスト         | `spawn`                                  | リセットでプレイヤーを送る先です。spawn、x,y,z の形の座標、または別のワールドに送る dimension:x,y,z を指定します                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `resetRuns`                   | テキスト         | 空                                       | マップを消去したあとのリセットで実行するファンクションを namespace:path の形で指定します。空にすると何も実行しません                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

### ボイドワールド

*各グループの役割*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld`がこのグループを決めます。ボイドワールドの生成と、そのプラットフォームが含まれます。

| 設定                              | 種類              | デフォルト                | 説明                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------------------- | ----------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | 真偽値            | `false`                   | 挙げたディメンションを、スポーン地点にプラットフォームだけがあり生き物のいない空っぽの空間として生成します。バニラの3つには生成されたプリセットを通し、パック独自のディメンションファイルにはそのファイルを通します。挙げたほかのディメンションは、土地が作られるときに空にされます。この選択はワールドを作るときにワールドとともに保存されるので、あとから`true`にしても`false`にしても、既存のワールドはそのままです。`false`：挙げたディメンションは、通常どおりに生成されます |
| `voidWorldDimensions`             | リスト            | `["minecraft:overworld"]` | ボイドにするディメンションをIDで指定します。空なら、何もボイドにしません。`voidWorldDimensionsAreBlacklist` が `true` のときは、すべてのディメンションが対象です。ほかのModがディメンションファイルで定義したディメンションもIDで使え、そのファイルの生成されたオーバーライドを通します。コードで作られたものは、警告をログに記録して手を加えません                                                                                                                               |
| `voidWorldDimensionsAreBlacklist` | 真偽値            | `false`                   | `true`：挙げたディメンションが、手を加えられないものになります。`false`：挙げたディメンションだけが影響を受けます                                                                                                                                                                                                                                                                                                                                                                 |
| `voidPlatformBlock`               | ブロック          | `minecraft:stone`         | プラットフォームを作るブロックです                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `voidPlatformHeight`              | 整数、-2032〜2031 | `64`                      | ボイドワールドのプラットフォームがあるyです                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `voidPlatformSize`                | 整数、1以上       | `9`                       | プラットフォームの幅です。スポーン地点を中心にできるよう、奇数に切り下げられます                                                                                                                                                                                                                                                                                                                                                                                                  |
| `voidWorld`                       | テキスト          | `default`                 | ボイドワールドの生成とそのプラットフォーム [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                                 |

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

| 設定          | 種類   | デフォルト | 説明                                                                                                                                                                                                              |
| ------------- | ------ | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | 真偽値 | `true`     | `true`：戦闘全体が起こります。ドラゴン、そのボスバー、クリスタル、ドラゴンが立つ噴水、プレイヤーがエンドクリスタルで始めるリスポーンが含まれます。`false`：そのどれも起こりません。`structures`グループに属します |

`dragonFight`は`structures`グループに属し、戦闘全体が起こるかどうかを決めます。ドラゴン、そのボスバー、クリスタル、ドラゴンが立つ噴水、プレイヤーがエンドクリスタルで始めるリスポーンが含まれます。空にしたジ・エンドでは、パックが求めない限りこれは含まれず、通常のジ・エンドでは、パックが指定しない限り含まれます。そのため、`dragonFight`はどちらの場合にも設定しておく価値があります。

[目次](../../HOWTO.md#日本語) · [← 前へ](08-game-modes.md) · [次へ →](09-control-2.md)
