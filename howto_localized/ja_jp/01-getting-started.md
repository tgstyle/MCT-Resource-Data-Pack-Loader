[目次](../../HOWTO.md#日本語) · [← 前へ](00-resource-data-pack-loader.md) · [次へ →](02-how-packs-work.md)

# はじめに

## 概要

*はじめに*

Resource Data Pack Loader(RDPL)は `rdploader` という1つのフォルダーを読み込み、次の3つの働きをします。

- **オーバーライド。** フォルダー内のファイルが、ゲームやModが読み込むはずだったファイルを置き換えます。切り替えもワールドごとの設定も不要で、プレイヤーが有効にする操作もありません。
- **新しいコンテンツ。** JSONの定義で、ブロック、アイテム、流体、バイオーム、ディメンション、ポーション、村人を登録します。Javaもjarも不要です。
- **制御。** 鉱石、バイオーム、構造物、レシピの生成を止める、岩盤を平らにする、スポーン率を設定する、オーバーワールドをボイドにする、ワールドの初期設定を決める、といったことができます。

## ファイルの置き場所

*はじめに*

パックにはルートが2つあり、バニラのパックと同じ2つです。`assets/` にはクライアントが描画して鳴らすもの、つまりモデル、ブロックステート、テクスチャ、言語ファイル、サウンド、イントロのテキストを置きます。`data/` にはそれ以外のすべて、つまりこのModが読む定義のすべてと、パックが置き換えるバニラのデータファイルを置きます。このガイドのパスはすべて名前空間から先を書いているので、名前空間が `mypack` のパックでは、`<namespace>/blocks/*.json` はディスク上の `data/mypack/blocks/ruby_ore.json` のことで、`<namespace>/models/` は `assets/mypack/models/` のことです。各セクションでは、見出しの下で自分のパスをあらためて示します。

`data/` の下：

| パス                                         | 内容                                                                                                                                                                                             |
| -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `<namespace>/blocks/*.json`                  | ブロックの定義。[ブロック](03-blocks-and-items-1.md#ブロック)                                                                                                                                    |
| `<namespace>/curioslots/*.json`              | アイテムを身に着けられるCuriosのスロットの種類。[Curiosスロットの種類](03-blocks-and-items-1.md#curiosスロットの種類)                                                                            |
| `<namespace>/items/*.json`                   | アイテムの定義。[アイテム](03-blocks-and-items-1.md#アイテム)                                                                                                                                    |
| `<namespace>/fluids/*.json`                  | ブロックとバケツを持つ流体。[流体](03-blocks-and-items-2.md#流体)                                                                                                                                |
| `<namespace>/fluid_rules/*.json`             | バニラの水と溶岩に反応を付けます。[水と溶岩のルール](03-blocks-and-items-2.md#水と溶岩のルール)                                                                                                  |
| `<namespace>/materials/*.json`               | 道具と防具のマテリアル。[マテリアル、タブ、サウンド、タグ](03-blocks-and-items-2.md#マテリアルタブサウンドタグ)                                                                                  |
| `<namespace>/tabs/*.json`                    | クリエイティブタブ。[マテリアル、タブ、サウンド、タグ](03-blocks-and-items-2.md#マテリアルタブサウンドタグ)                                                                                      |
| `<namespace>/sounds/*.json`                  | サウンドイベント。[マテリアル、タブ、サウンド、タグ](03-blocks-and-items-2.md#マテリアルタブサウンドタグ)                                                                                        |
| `<namespace>/biomes/*.json`                  | バイオームの定義。[バイオーム](06-the-world.md#バイオーム)                                                                                                                                       |
| `<namespace>/worldgen/*.json`                | 何がどこに生成されるか。[ワールド生成のエントリ](07-generating-the-world.md#ワールド生成のエントリ)                                                                                              |
| `<namespace>/caveregions/*.json`             | 地下に重ねて描く名前付きのエリア。[洞窟エリア](06-the-world.md#洞窟エリア)                                                                                                                       |
| `<namespace>/dimensions/*.json`              | ディメンションの定義。[ディメンション](06-the-world.md#ディメンション)                                                                                                                           |
| `<namespace>/worldtemplates/*.json`          | ワールド1つ分の設定を1つのファイルにまとめたもの。[ワールドテンプレート](06-the-world.md#ワールドテンプレート)                                                                                   |
| `<namespace>/worldintro/*.json`              | プレイヤーがワールドに入ったときに表示されるページ。[ワールドの紹介](08-game-modes.md#ワールドの紹介)                                                                                            |
| `<namespace>/gates/*.json`                   | ポータルとディメンションの条件。[ポータルとゲート](06-the-world.md#ポータルとゲート)                                                                                                             |
| `<namespace>/gamerules/*.json`               | 新しいワールドのゲームルール。[ゲームルール](06-the-world.md#ゲームルール)                                                                                                                       |
| `<namespace>/teams/*.json`                   | バニラのスコアボード上のサイドと、そこに加わるもの。[チーム](08-game-modes.md#チーム)                                                                                                            |
| `<namespace>/scoring/*.json`                 | 目標、ポイント、試合の終わり方。[得点計算](08-game-modes.md#得点計算)                                                                                                                            |
| `<namespace>/raids/*.json`                   | プレイヤーが不吉な予感を村に持ち込んだときに、その村へ押し寄せるウェーブ。[襲撃](08-game-modes.md#襲撃)                                                                                          |
| `<namespace>/entities/*.json`                | すでに存在するエンティティをもとにしたエンティティのバリアント。[エンティティのバリアント](05-creatures-and-hazards.md#エンティティのバリアント)                                                 |
| `<namespace>/hardness/*.json`                | ブロックのグループに対する採掘時間と爆風の倍率。[硬度グループ](03-blocks-and-items-2.md#硬度グループ)                                                                                            |
| `<namespace>/affixes/*.json`                 | プレイヤーが初めて手にしたときにアイテムが抽選するランダムな属性ボーナスとソケット。[アフィックスとソケット](04-crafting-loot-and-trade.md#アフィックスとソケット)                               |
| `<namespace>/gems/*.json`                    | 金床が属性ボーナスと引き換えにソケットにはめるアイテム。[アフィックスとソケット](04-crafting-loot-and-trade.md#アフィックスとソケット)                                                           |
| `<namespace>/anvils/*.json`                  | 金床が名前付きアイテムに付与するエンチャント、それで得られる進捗、それまでのロック。[金床の作業](04-crafting-loot-and-trade.md#金床の作業)                                                       |
| `<namespace>/enchanting/*.json`              | エンチャントテーブルの提示、要求、消費をエンチャント、アイテム、全体ごとに。 [エンチャントテーブル](04-crafting-loot-and-trade.md#エンチャントテーブル)                                          |
| `<namespace>/sleeping/*.json`                | ベッドがリスポーン地点を設定するか、夜をスキップするのに何人が寝る必要があるか、プレイヤーが寝る・起きる・朝が来るときに表示される行。 [睡眠](04-crafting-loot-and-trade.md#睡眠)                |
| `<namespace>/cards/*.json`                   | トリガーで表示される画面上のカードと、このMod自身が出すメッセージ。[カード](08-game-modes.md#カード)                                                                                             |
| `<namespace>/dialogs/*.json`                 | エンティティのバリアントによる分岐する会話。テキストのノードと、先へ進む・関数を実行する・カードを表示する選択肢。[会話](08-game-modes.md#会話)                                                  |
| `<namespace>/dice/*.json`                    | 重み付きの面を持つパックのサイコロ、カードのデッキ、出目を聞く相手、結果の文言。[サイコロとデッキ](08-game-modes.md#サイコロとデッキ)                                                            |
| `<namespace>/games/*.json`                   | モブを駒にして遊ぶボードゲーム。盤面、駒とその動き、結果の報酬。[ボードゲーム](08-game-modes.md#ボードゲーム)                                                                                    |
| `<namespace>/ranks/*.json`                   | モブがスポーン時に抽選できるランダムな階級。体力の増加、ダメージ、エフェクト、ドロップ、名前表示。[モブのランク](05-creatures-and-hazards.md#モブのランク)                                       |
| `<namespace>/hearts/*.json`                  | プレイヤーが進捗、バラエティのある食事、チームのスコアによって得る追加のハート。プレイヤーとともに保存されます。失う方法もあります。[最大体力の報酬](05-creatures-and-hazards.md#最大体力の報酬) |
| `<namespace>/orders/*.json`                  | エンティティのバリアントがチェストでプレイヤーのために行う仕事。[作業指示](05-creatures-and-hazards.md#作業指示)                                                                                 |
| `<namespace>/exposures/*.json`               | 指定したブロックの近く、指定したアイテムの所持中、指定したディメンション、バイオーム、構造物、洞窟エリア、高さにいるプレイヤーを蝕む危険要素。[曝露](05-creatures-and-hazards.md#曝露)           |
| `<namespace>/overrides/<target>/<name>.json` | 既存のブロック、アイテム、ポーションの種類のプロパティを、その場で変更するもの。[プロパティのオーバーライド](03-blocks-and-items-2.md#プロパティのオーバーライド)                                |
| `<namespace>/villages/*.json`                | 都市や村が建てられる区画。[村の区画](07-generating-the-world.md#村の区画)                                                                                                                        |
| `<namespace>/pathintersects/*.json`          | 村の道路が交わる場所に描くデザイン。[村の道路](09-control-1.md#村の道路)                                                                                                                         |
| `<namespace>/structuremaps/*.json`           | グリッド上に組み合わせて1つの大きな建物にするテンプレート。[構造物マップ](07-generating-the-world.md#構造物マップ)                                                                               |
| `<namespace>/citymaps/*.json`                | 都市をランダムに作る代わりに、それをもとに配置する、描いた通りの計画。[都市レイアウトマップ](07-generating-the-world.md#都市レイアウトマップ)                                                    |
| `<namespace>/portalframes/*.json`            | プレイヤーが組んで点火できるフレーム。[ポータルフレーム](06-the-world.md#ポータルフレーム)                                                                                                       |
| `<namespace>/blastplaster/*.json`            | 爆発のあとにBlast Plasterがディメンションごとに行うこと。[Blast Plasterとの連携](10-other-mods.md#blast-plasterとの連携)                                                                         |
| `<namespace>/structures/*.nbt`               | 苗木、`imprint`、Modのオーバーライド用のテンプレート。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                                                  |
| `<namespace>/recipes/*.json`                 | 追加または置き換えるクラフトレシピ。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                                                                    |
| `<namespace>/recipe_removals/*.json`         | 名前、名前空間、出力を指定して削除するレシピ。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                                                          |
| `<namespace>/recipe_swaps/*.json`            | クラフトレシピと精錬レシピで、あるアイテムを別のアイテムに置き換えます。[レシピの入れ替え](04-crafting-loot-and-trade.md#レシピの入れ替え)                                                       |
| `<namespace>/zones/*.json`                   | プレイヤーがブロックを壊す、置く、使う、開く、飛ぶことができない決まった範囲。[ゾーンのルール](08-game-modes.md#ゾーンのルール)                                                                  |
| `<namespace>/schedules/*.json`               | タイマーで一度または繰り返し、サーバーとして実行される関数。[スケジュール](05-creatures-and-hazards.md#スケジュール)                                                                             |
| `<namespace>/commands/*.json`                | 型付きの引数を持つ独自のスラッシュコマンドです。関数またはスクリプトを実行します。[パックのコマンド](11-reference.md#パックのコマンド)                                                           |
| `<namespace>/syncdata/*.json`                | 名前付きの値で、プレイヤーごとと、ワールド全体ごとに保持されます。カード、会話、コマンド、スクリプトが設定し、表示します。[同期データ](05-creatures-and-hazards.md#同期データ)                   |
| `<namespace>/command_guards/*.json`          | 条件が成り立つまで、プレイヤーに別のコマンドを使わせません。[コマンドのガード](11-reference.md#コマンドのガード)                                                                                 |
| `<namespace>/scripts/events/*.json`          | ブロックの設置やプレイヤーのログインなど、ゲームのイベントが起きたときに実行されるスクリプト。[スクリプト](09-control-1.md#スクリプト)                                                           |
| `<namespace>/scripts/registries/*.json`      | レジストリにオブジェクトを追加するため、ゲームがものを登録している間に実行されるスクリプト。[レジストリのスクリプト](09-control-1.md#レジストリのスクリプト)                                     |
| `<namespace>/item_locks/*.json`              | プレイヤーが進捗を達成するまで、そのプレイヤーの一覧から隠すアイテム。[アイテムロック](04-crafting-loot-and-trade.md#アイテムロック)                                                             |
| `<namespace>/weights/*.json`                 | 持ち運びの重さ、持ち運びの上限と荷重の段階。[アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)                                                                                       |
| `<namespace>/recipe_locks/*.json`            | プレイヤーが進捗を達成するまで使えないレシピ。[レシピロック](04-crafting-loot-and-trade.md#レシピロック)                                                                                         |
| `<namespace>/craft_rules/*.json`             | 名前で指定したクラフトレシピが作るもの、グリッドに残すもの、そしてクラフトできるプレイヤー。[クラフトルール](04-crafting-loot-and-trade.md#クラフトルール)                                       |
| `<namespace>/for_each/*.json`                | テンプレートからパックのファイルを、一致1つにつき1回書き出すジェネレーター。[ジェネレーター](04-crafting-loot-and-trade.md#ジェネレーター)                                                       |
| `<namespace>/spawn_locks/*.json`             | 条件を満たすまでスポーンしないモブ。[スポーンロック](05-creatures-and-hazards.md#スポーンロック)                                                                                                 |
| `<namespace>/spawn_swaps/*.json`             | 別のものとしてスポーンするモブと、その隣に出る追加のコピー。[スポーンの入れ替え](05-creatures-and-hazards.md#スポーンの入れ替え)                                                                 |
| `<namespace>/hurt_rules/*.json`              | モブが別のモブを傷つけたとき、その攻撃を無効にするか、関数を実行します。[ダメージルール](05-creatures-and-hazards.md#ダメージルール)                                                             |
| `<namespace>/disabled/*.json`                | 使えなくしたブロックとアイテム。[無効にしたブロックとアイテム](04-crafting-loot-and-trade.md#無効にしたブロックとアイテム)                                                                       |
| `<namespace>/furnace/*.json`                 | 追加または削除するかまどのレシピ。[かまどのレシピと燃料](04-crafting-loot-and-trade.md#かまどのレシピと燃料)                                                                                     |
| `<namespace>/tooltips/*.json`                | ツールチップの追加行。[ツールチップ](04-crafting-loot-and-trade.md#ツールチップ)                                                                                                                 |
| `<namespace>/fuels/*.json`                   | 燃焼時間。[かまどのレシピと燃料](04-crafting-loot-and-trade.md#かまどのレシピと燃料)                                                                                                             |
| `<namespace>/brewing/*.json`                 | 醸造台のレシピ。[ポーション、ポーションの種類、醸造](04-crafting-loot-and-trade.md#ポーションポーションの種類醸造)                                                                               |
| `<namespace>/potions/*.json`                 | ポーションの効果。[ポーション、ポーションの種類、醸造](04-crafting-loot-and-trade.md#ポーションポーションの種類醸造)                                                                             |
| `<namespace>/potion_types/*.json`            | それらの効果から作る瓶入りのポーション。[ポーション、ポーションの種類、醸造](04-crafting-loot-and-trade.md#ポーションポーションの種類醸造)                                                       |
| `<namespace>/enchantments/*.json`            | 独自のエンチャント。[エンチャント](04-crafting-loot-and-trade.md#エンチャント)                                                                                                                   |
| `<namespace>/villagers/*.json`               | 村人の職業。[村人と取引](04-crafting-loot-and-trade.md#村人と取引)                                                                                                                               |
| `<namespace>/trades/*.json`                  | 職業が買うものと売るもの。[村人と取引](04-crafting-loot-and-trade.md#村人と取引)                                                                                                                 |
| `<namespace>/loot_tables/*.json`             | 置き換えるルートテーブル。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                                                                              |
| `<namespace>/loot_injections/*.json`         | すでにあるテーブルに追加するプール。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                                                                    |
| `<namespace>/loot_removals/*.json`           | すでにあるテーブルから取り除くエントリ、またはテーブル全体を空にしたもの。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                              |
| `<namespace>/block_drops/*.json`             | パックが所有していないブロックの、追加または置き換えのドロップ。[ブロックのドロップ](04-crafting-loot-and-trade.md#ブロックのドロップ)                                                           |
| `<namespace>/harvests/*.json`                | 右クリックで収穫して植え直す作物。[右クリック収穫](04-crafting-loot-and-trade.md#右クリック収穫)                                                                                                 |
| `<namespace>/veins/*.json`                   | ツールが一度にまとめて掘るブロックのグループ。上限と空腹コストを指定します。[鉱脈採掘](04-crafting-loot-and-trade.md#鉱脈採掘)                                                                   |
| `<namespace>/carries/*.json`                 | スニーク中にプレイヤーが持ち上げて置き直せるブロックとモブ。[持ち運び](04-crafting-loot-and-trade.md#持ち運び)                                                                                   |
| `<namespace>/breeding/*.json`                | 動物を繁殖させ、誘惑する食べ物。[繁殖させる食べ物](05-creatures-and-hazards.md#繁殖用の食べ物)                                                                                                   |
| `<namespace>/mob_drops/*.json`               | 指定したモブのドロップから取り除かれるアイテムと、そこに追加されるアイテム。[モブのドロップ](04-crafting-loot-and-trade.md#モブのドロップ)                                                       |
| `<namespace>/player_loot/*.json`             | プレイヤーの死亡時に抽選するルートテーブル。[プレイヤーのルート](04-crafting-loot-and-trade.md#プレイヤーのルート)                                                                               |
| `<namespace>/soulbound/*.json`               | 死亡してもプレイヤーの手元に残るアイテム。[ソウルバウンドアイテム](04-crafting-loot-and-trade.md#ソウルバウンドアイテム)                                                                         |
| `<namespace>/diets/*.json`                   | 同じ食べ物を繰り返すと回復量が減り、バラエティのある食事だと増えるようにするルール。 [食事のバリエーション](04-crafting-loot-and-trade.md#食事のバリエーション)                                  |
| `<namespace>/columns/*.json`                 | プレイヤーが壊したブロックの上にある、落下するブロックの列をまとめて壊します。 [落下する柱](04-crafting-loot-and-trade.md#落下する柱)                                                            |
| `<namespace>/leaf_decay/*.json`              | 隣接するブロックが変わると、短い遅延で枯れ処理される葉。[葉の枯れ](04-crafting-loot-and-trade.md#葉の枯れ)                                                                                       |
| `<namespace>/tree_growth/*.json`             | バニラや他のModの苗木は、木を数ブロックずつ成長させます。 [木の成長ルール](04-crafting-loot-and-trade.md#木の成長ルール)                                                                         |
| `<namespace>/flower_spreads/*.json`          | 草やほかのブロックに骨粉を使ったとき、その周りに追加で置かれる花。[花の広がり](04-crafting-loot-and-trade.md#花の広がり)                                                                         |
| `<namespace>/paired_doors/*.json`            | 鏡写しに隣り合ったドアが、いっしょに開いたり閉じたりします。[ペアのドア](04-crafting-loot-and-trade.md#ペアのドア)                                                                               |
| `<namespace>/piston_conversions/*.json`      | ピストンで押されると別のブロックに変わるブロック。[ピストンによる変換](04-crafting-loot-and-trade.md#ピストンによる変換)                                                                         |
| `<namespace>/item_in_fluid/*.json`           | 液体に浸かると別のアイテムに変わる、落ちているアイテム。[世界でのアイテム変換](04-crafting-loot-and-trade.md#世界でのアイテム変換)                                                               |
| `<namespace>/burn_conversions/*.json`        | 燃えると別のアイテムに変わる、落ちているアイテム。[世界でのアイテム変換](04-crafting-loot-and-trade.md#世界でのアイテム変換)                                                                     |
| `<namespace>/dispenser_behaviors/*.json`     | ディスペンサーがアイテムをどう扱うか。[ディスペンサーの動作](04-crafting-loot-and-trade.md#ディスペンサーの動作)                                                                                 |
| `<namespace>/explosion_conversions/*.json`   | 爆発によって別のものに変わるブロックと落ちているアイテム。[爆発による変換](04-crafting-loot-and-trade.md#爆発による変換)                                                                         |
| `<namespace>/wandering_traders/*.json`       | 旅商人の取引を追加したり、取り除いたりします。[旅商人](04-crafting-loot-and-trade.md#旅商人)                                                                                                     |
| `<namespace>/compostables/*.json`            | コンポスターが受け付けるアイテムと、それぞれがコンポストのレベルを上げる確率。[コンポスター用アイテム](03-blocks-and-items-2.md#コンポスター用アイテム)                                          |
| `<namespace>/grass_seeds/*.json`             | 草を壊したときに落ちることがある種。[草の種](03-blocks-and-items-2.md#草の種)                                                                                                                    |
| `<namespace>/advancements/*.json`            | 進捗。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                                                                                                  |
| `<namespace>/functions/*.mcfunction`         | ファンクションファイル。[オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)                                                                                                |
| `<namespace>/tags/<kind>/*.json`             | タグ。ゲーム本来の形式です。[マテリアル、タブ、サウンド、タグ](03-blocks-and-items-2.md#マテリアルタブサウンドタグ)                                                                              |
| `<namespace>/registry_remap/*.json`          | 旧名から新名への対応。[レジストリ名の変更](02-how-packs-work.md#レジストリ名の変更)                                                                                                              |

`assets/` の下：

| パス                                                                                            | 内容                                                                                                                        |
| ----------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | 通常のアセットフォルダー。[モデル、ブロックステート、テクスチャ](03-blocks-and-items-1.md#モデルブロックステートテクスチャ) |
| `<namespace>/langgates/<name>/`                                                                 | 条件が成り立つ間だけ読み込まれる言語エントリ。[言語ゲート](04-crafting-loot-and-trade.md#言語ゲート)                        |
| `<namespace>/sounds.json`                                                                       | ゲームが読むサウンドのインデックス。`data/` の下にある `sounds/` の定義と対になります                                       |
| `<namespace>/texts/*.txt`                                                                       | ワールドの紹介で使うプレーンテキストファイル。[ワールドの紹介](08-game-modes.md#ワールドの紹介)                             |

**1.21.1** では、バニラのデータフォルダー名が単数形になります。`loot_table/`、`recipe/`、`advancement/`、`function/`、`structure/`、`tags/item/`、`tags/block/` です。パックはどちらの表記も使えます。上に示した複数形の名前は単数形のものとして読まれるので、1つのパックで両方のビルドに対応できます。

## 表の見方

*はじめに*

ファイルはすべて標準のJSONです。ワールド生成のエントリの例を示します。

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

このドキュメントのキーの表には、キーが必須かどうか、何を保持するか、省略したときのデフォルトを記載しています。認識できない値はログに記録され、デフォルトに置き換えられます。ゲームがクラッシュすることはありません。全体で使う値の種類は次のとおりです。

| 表に書かれているもの                                           | 書き方                                                                                                                                                                     |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 整数                                                           | `8`                                                                                                                                                                        |
| 整数、ティック                                                 | `100`（20ティック = 1秒）                                                                                                                                                  |
| 整数または範囲                                                 | `8`、またはその範囲で抽選する `{ "min": 4, "max": 12 }`                                                                                                                    |
| 0〜15、1〜100など                                              | その範囲内の整数                                                                                                                                                           |
| 小数                                                           | `0.5`                                                                                                                                                                      |
| 真偽値                                                         | `true` または `false`                                                                                                                                                      |
| 文字列                                                         | `"words in quotes"`                                                                                                                                                        |
| ブロック名、アイテム名                                         | `"minecraft:stone"`。ブロックステートは、名前の横に `properties` を並べて書きます：`{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                       |
| `namespace:name`                                               | `"mypack:ruby_ore"`                                                                                                                                                        |
| バイオーム名、サウンド名、タブ名                               | 同じく引用符で囲んだ `namespace:name` の形                                                                                                                                 |
| ディメンションID                                               | `"minecraft:overworld"`、`"minecraft:the_nether"`、`"minecraft:the_end"`、またはパック独自の `"mypack:verdant"`。1.12.2の数値 `0`、`-1`、`1` も、その3つとして受け付けます |
| 16進カラー                                                     | 16進数6桁で、`"A0C8FF"` のように書きます。`#` は省略できます                                                                                                               |
| テクスチャパス                                                 | `"mypack:block/ruby_ore"`                                                                                                                                                  |
| 整数のリスト                                                   | `[4, 12]`                                                                                                                                                                  |
| ブロック名のリスト                                             | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                                |
| バイオーム名のリスト                                           | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                                       |
| バイオームの種類のリスト                                       | `["mountain", "forest"]`。[値の一覧](11-reference.md#値の一覧)にある種類を表す語で、それぞれがバイオームタグを表します                                                     |
| Mod IDまたはパックの名前空間のリスト                           | `["quark", "mypack"]`                                                                                                                                                      |
| オブジェクトのリスト                                           | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`。キーはそのオブジェクト自身の表に従います                                                                           |
| オブジェクト                                                   | `{ "type": "cluster" }`。キーはそのオブジェクト自身の表に従います                                                                                                          |
| 役割からバイオーム、バリアント名からバリアントへのオブジェクト | キーが前者、値が後者です：`{ "ocean": "mypack:ruby_ocean" }`                                                                                                               |

ほとんどの定義は `requires` も受け付けます。これはMod IDまたはパックの名前空間のリストで、すべてが揃っていない場合、そのファイルはスキップされます。

## 唯一のルール

*はじめに*

jarを開いて、変更したいファイルを見つけ、`assets` または `data` 以降のパスをコピーします：

```
assets/minecraft/textures/block/iron_ore.png                 （Minecraftのjar内）
rdploader/assets/minecraft/textures/block/iron_ore.png       （オーバーライド）

data/minecraft/loot_tables/blocks/iron_ore.json              （Minecraftのjar内）
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    （オーバーライド）
```

`assets` または `data` のあとのパスは、jarの中のパスと常に同じです。名前の変更も移動もありません。

## パックの整理

*はじめに*

ばらのファイルは `rdploader/assets/<namespace>/` と `rdploader/data/<namespace>/` の下で機能します。zipにまとめることもできます。`rdploader` 内のフォルダーはパックとして扱われず、ログに警告を出してスキップされるので、パックはzipにしてから入れてください。zipにするときは、フォルダーごとではなく中身を選んでzipにしてください。`assets` や `data` を包む1つのフォルダーが最上位にあるzipはスキップされ、ログにその旨が出ます。

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**フォルダーを間違えたパック。** 起動時、`rdploader` を読み込む前に、RDPLはゲームの `resourcepacks` フォルダーと、各ワールドの `datapacks` フォルダー（専用サーバーでは `level-name` が指すワールド）を調べ、見つけたRDPLパックのzipをすべて `rdploader` へ移動します。zipがRDPLパックとみなされるのは、`data/<namespace>/blocks/` のようなRDPLの定義ファイル、または1.12.2のパックなら `assets/<namespace>/blocks/` を含む場合です。通常のリソースパックやデータパックはそのままです。同じ名前のzipがすでに `rdploader` にある場合と、フォルダーのままのRDPLパックは移動されず、どちらにも警告が出ます。移動はすべて `logs/rdpl.log` に記録されます。移動したパックは、ゲームが自動的にリソースパック一覧やワールドのデータパックから外し、以後はRDPLが `rdploader` から読み込みます。

**優先順位。** 2つのパックに同じファイルがある場合は、名前の先頭に `RDPL` と数字を付けます。数字が大きいほどあとに読み込まれ、優先されます。

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

大文字と小文字は区別されません。数字のあとのスペース、ダッシュ、アンダースコアは省略できます。接頭辞は表示名からは隠されます。接頭辞のないパックは最初に読み込まれ、数字付きのパックにはすべて負けます。優先順位はワールド生成のエントリの順序にも影響し、あるパックが置いたブロックを別のパックが置き換える場合に重要になります。

**1つのパックの中では。** 名前空間はアルファベット順に読み込まれます。各名前空間の中では、まずバージョンフォルダーのファイル、次にパックのそれ以外の部分のファイル、最後にRDPLが別のゲームバージョン向けのパックから変換したファイルの順に、それぞれパス順で読み込まれます。同じパスを持つファイルが2つ存在することはないため、1つのパック内で衝突するコンテンツはほとんどありません。衝突しうるのは、ファイルの中で名前が付けられるものです。チームと得点の目標は最初の定義を残してエラーをログに記録し、サイコロ、デッキ、ゲームルール、収穫ルール、Blast Plasterの設定、レジストリ名の変更は最後の定義を残します。ゲームはパスだけで名前が決まるため、2つの名前空間に同じパスがある場合は最初のものが残ります。

**パックを無効にするには**、名前の末尾に `.disabled` を付けます。

**1つのzipですべてのバージョンに対応。** zipには、対応するMinecraftのバージョンごとに `versions/<version>/` フォルダーを入れられます。`versions/1.12.2/`、`versions/1.20.1/`、`versions/1.21.1/`、そして26.xでは動作する正確なバージョンの `versions/26.1.2/`、`versions/26.2/`、`versions/26.3/`、`versions/26.4.1/` です。それぞれは、そのバージョン用のパックのルートと同じ構成にし、`pack.mcmeta` も含めます。実行中のバージョンのフォルダーにあるファイルは、そのファイルが置き換えるルートのファイルに代わり、このバージョンが読むパスで読み込まれます。たとえば1.20.1では、1.12.2のルートにある `assets/mypack/blocks/ruby_ore.json` が `versions/1.20.1/data/mypack/blocks/ruby_ore.json` に置き換えられ、`assets/mypack/textures/blocks/ruby_ore.png` が `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png` に置き換えられます。1.21.1と26.xでは、バニラのデータフォルダーが単数形の名前になるため、ルートの `recipes/` のファイルは `recipe/` の下のファイルに置き換えられます。ルートはすべてのバージョンで共有され、ほかのバージョンのフォルダーが読み込まれることはありません。実行中のバージョンのフォルダーが、変換が書き込んだものでもパックの作者が置いたものでも、一度そこにあれば、ルートはもう変換されません。このバージョンがそのまま読むルートのファイル（サウンドなど）は引き続き読み込まれますが、別のバージョン向けに書かれていて移動や書き換えが必要なルートのファイルはすべてスキップされるため、それに代わるものはバージョンのフォルダーに入れてください。すべてのバージョンで同じように読まれるものはルートに置き、違うものだけをバージョンのフォルダーに入れれば、1つのzipが4つすべてで読み込まれます。

**パックはバージョン間で変換されます。** 別のラインで書かれたパックを読み込むと、最初の1回だけ同じ方法で変換され、変更点は上のとおり、そのパック自身の `versions/<version>/` フォルダーに書き込まれます。これは読み込み時に自動で行われ、`/rdpl reload` や `/rdplserver reload` による読み込みも含みます。専用のコマンドはありません。どのバージョンの組み合わせも双方向に変換できるので、1.12.2、1.20.1、1.21.1、26.xのどのパックも、ほかのどれにも読み込まれます。26.3のパックもすべてのラインで読み込まれ、古いラインでは26.2の形式として読まれ、古いパックは26.3にも読み込まれます。26.4.1のパックもすべてのラインで読み込まれ、古いラインでは26.3の形式として読まれ、古いパックは26.4.1にも読み込まれます。片方にあってもう片方が保持できないものは捨てられ、ログに捨てたものが1つずつ出ます。26.3から下げる場合は、デバッグ用の密度関数、パック独自の帯水層の除外と地表レベル、26.2にないコマンドなどです。26.3へ上げる場合は、スポーン対象の `depth` と `offset`、ノイズルーターの鉱脈キーです。26.4.1から下げる場合は、エンティティ述語の `saddle` テスト、幹の幅、ディスペンス動作のコンポーネントなどです。26.4.1へ上げる場合は、流体の温度と密度の大きさです。すべては[引き継がれなかったキー](11-reference.md#引き継がれなかったキー)に一覧があります。

ルートの `pack.mcmeta` はあると便利ですが、なくても構いません。Modがすべてのパックを、ゲームが期待するパックフォーマットで、自身の1つのエントリとしてゲームに見せるので、フォーマット番号が古くなることはありません。隣に `pack.png` を置くと、そのフォルダーのエントリにアイコンが付きます。なければRDPLのアイコンが表示されます。

### 括弧で囲んだフォルダ

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

括弧で囲んだフォルダは、IDを変えずにファイルの並べ順だけを決めます。`assets/`または`data/`より下で、namespaceより上にあるどのパスでも、IDや検索パスから取り除かれます。

| 場合                              | 結果                                                                                                                                                                                                            |
| --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                          | パスから取り除かれる                                                                                                                                                                                            |
| `(ores`, `a(b)`, `()`, `(a)(b)`   | 通常のフォルダとしてパスに残り、ログに警告が1回出る。括弧を使えないIDでは、ファイルが読み込まれない                                                                                                             |
| `(ruby).json`という名前のファイル | フォルダだけが対象なので、名前はそのまま残る                                                                                                                                                                    |
| 同じパスになる2つのファイル       | エラーがログに記録され、最初のファイルが残る。ファイルは書かれたパスの順に並び、`(`は数字、英字、`_`、`-`、`.`より前に来るため、`blocks/(ores)/x.json`が`blocks/x.json`より優先され、`(a)`が`(b)`より優先される |
| `pack_format`のないパック         | 形式はフォルダ名から読み取られるため、形式を示すフォルダは括弧で囲まずにおく                                                                                                                                    |

## リソースパック：どちらが優先されるか

*はじめに*

デフォルトでは、RDPLのファイルはプレイヤーが選択したリソースパックより上に置かれるため、リソースパックでそれらを上書きすることはできません。パックごとに決めるには、`RDPL` の接頭辞のあとに `O` または `N` を付けます。

```
rdploader/RDPLO Branding        常に優先されます。リソースパックでは変更できません
rdploader/RDPLN BaseTextures    リソースパックで上書きできます
rdploader/RDPL1O Seasonal       優先順位とオーバーライドを組み合わせたもの
```

文字を付けないパックは、コンフィグの `overrideResourcePacks` オプションに従います。`/rdpl list` では、オーバーライドするパックに印が付きます。文字は接頭辞の末尾に置く必要があり（そのあとにスペース、ダッシュ、アンダースコアが続くか、何もなし）、`RDPLOverhaul` は `Overhaul` という名前のパックであり、`O` フラグではありません。

同じ階層はデータパックにも適用されます。`N` を付けたパックは、ワールドが自分の `datapacks` フォルダーに持つデータパックより下に置かれ、`O` を付けたパックはその上に置かれます。

### パック一覧

`assets/<namespace>/packlist/` にあるファイルは、ゲームのリソースパック一覧が、RDPL のものを含むクライアント側のすべてのリソースパックをどう扱うかを決めます。ファイルがなければ、一覧はこれまでどおり動作します。

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

パックはIDで指定します。`resourcepacks` 内のファイル名（`file/` の有無は問いません）、RDPL 自身のパックは `RDPL` と `RDPL (overriding)`、ゲーム自身のパックは `vanilla` です。パックはパックの順序で統合され、後のパックがキーごと・IDごとに優先されます。後の `defaultPacks` は前のものを丸ごと置き換えます。変更は次回のゲーム起動時に反映されます。

| ファイルのキー   | 型           | デフォルト | 働き                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------- | ------------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`   | リスト       | 空         | ゲームが何も選択されていない状態で初めて起動したときにオンにするパック。RDPL は `rdploader/config/packlist.seen` に確認済みであることを記録します。                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `reloadFailures` | 数値         | 0          | 1回のセッションで失敗したリソースの再読み込みがこの回数に達すると、選択は空ではなく `defaultPacks` になります。0 ではゲームの動作を保ちます。26.1.2 では、コアシェーダーのコンパイルに失敗するパックがあると、フォールバックが動く前の起動時にクライアントがクラッシュします。これはバニラのバグで、26.2 で修正されています。画面でそのようなパックを選ぶと、すべてのバージョンで復旧します。再読み込みに失敗した後に残されたパックも失敗した場合、そのパックを有効に保つルールはそのセッションで停止し、壊れたパックのないままゲームはタイトル画面で終了します。パックが必須のままである限り、失敗した再読み込みは再起動のたびに繰り返されます。 |
| `packs`          | オブジェクト | 空         | パックIDごとの設定（後述）。                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

| パックのキー    | 型                     | デフォルト | 働き                                                                                                                                                                                                            |
| --------------- | ---------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | テキストまたは言語キー | -          | 一覧に表示される名前を置き換えます。                                                                                                                                                                            |
| `description`   | テキストまたは言語キー | -          | 一覧に表示される説明を置き換えます。                                                                                                                                                                            |
| `compatible`    | true または false      | `false`    | `true` のとき、非互換の警告を出さず、ゲームがフォーマットを理由にパックを選択から外すことはありません。`false` のときは、非互換の警告を表示し、ゲームがフォーマットを理由にパックを選択から外すことがあります。 |
| `hidden`        | true または false      | `false`    | `true` のとき、パックはオンのままで、一覧には表示されません。これにより必須にもなります。`false` のときは、パックは一覧に表示され、オンとオフを切り替えられます。                                               |
| `required`      | true または false      | `false`    | `true` のとき、パックは常にオンで、オフにできません。`false` のときは、パックはオンとオフを切り替えられます。                                                                                                   |
| `position`      | `top` または `bottom`  | -          | オンにしたときにパックが置かれる位置。`fixedPosition` と併用すると、その位置に固定されます。                                                                                                                    |
| `fixedPosition` | true または false      | `false`    | `true` のとき、パックを移動したり追い越したりできません。ゲームは固定パックを保存しないため、これにより必須にもなります。`false` のときは、パックは他のパックと同じように移動したり追い越したりできます。       |

RDPL 自身のパックとゲーム自身のパックは常にオンのままで、`required: false` でもオフになりません。1.12.2 で `vanilla` に指定できるのは `title`、`description`、`hidden` のみです。ゲーム自身のパックは一覧で選べる項目ではないためです。RDPL 自身のパックの位置は `N` と `O` の階層だけで決まるため、`RDPL` または `RDPL (overriding)` への `position` は何も行わず、エラーとして記録されます。

---

[目次](../../HOWTO.md#日本語) · [← 前へ](00-resource-data-pack-loader.md) · [次へ →](02-how-packs-work.md)
