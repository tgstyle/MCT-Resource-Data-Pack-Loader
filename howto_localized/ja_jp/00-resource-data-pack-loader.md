[目次](../../HOWTO.md#日本語) · [次へ →](01-getting-started.md)

# Resource Data Pack Loader

**Minecraftや他のModが提供するあらゆるものを上書きし、JSONから新しいコンテンツを定義し、生成される内容を制御する1つのフォルダー。すべてのワールド、クライアントとサーバーの両方で動作し、プレイヤーが有効にする操作は不要です。**

動作するサンプルを14個用意しています。どれでもそのまま `rdploader` に入れて、各ファイルの書き方を確認できます。

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip) は、ローダーが読み込むほぼすべての種類のファイルを使っています。ブロック、アイテム、流体、クリエイティブタブ、バイオーム、ワールドテンプレート、ゲートの先にあるディメンション、ワールド生成、ポーションとその醸造、村人と取引、レシピ、ルート、バニラの要素のオーバーライド、サウンド、進捗、ファンクションです。ゲーム内で何を確認するかは、同梱のreadmeに書いてあります。
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip) は、オーバーワールドを何もないボイドにして、ワールド生成のものを空中に浮かべます。高さの帯ごとに1つの形があるので、それぞれを単独で見やすくなっています。
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip) は、通常のオーバーワールドに3つの鉱脈を加えます。鉱脈のパターン（プレーン、帯状、チューブ状）ごとに1つで、それぞれに豊富、通常、貧弱の3段階があり、探鉱の目印になるマーカーブロックが真上の地表に置かれます。
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip) は、同じ3つの鉱脈パターンを何もないボイドに浮かべるので、それぞれの形を丸ごと見られます。
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip) は、オーバーワールドの底を-320まで下げ、バニラの下に256ブロック分の生成ワールドを置きます。深層の石の混ざり方、深層岩から消えていく安山岩、最下層まで続くゲーム本来のノイズ洞窟、そして下っていく3つの洞窟エリアで、それぞれが固有の装飾と環境音を持ちます。
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip) は、インベントリを持つブロックと持ち歩けるアイテムを追加します。サイズは3スロットから許される最大まで揃っていて、ルートテーブル、バニラのシートから色を変えたチェストモデル、ピクセルマップで描いたすべてのテクスチャ、Curiosで身に着けられるポーチとサッチェルが入っています。
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip) は、スーパーフラットのワールドを、都市の地区で端から端まで敷き詰めます。区画は1000まで増え、原点に固定されています。コンクリートの通り、その下の下水道、さらに下の2本の地下鉄路線、都市を横切る鉄道、高さ最大123ブロックの骨組みの建物があります。
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip) は、同じ都市のワールドを512まで高くし、雲を384まで持ち上げたものです。街路樹があり、幅16、32、64の区画に高さ最大251ブロックの骨組みの塔が建ちます。この都市に端はなく、ワールドのどの地区もそれぞれが独立した街なので、どこへ行っても通りが続きます。
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip) は、同じ都市をランダムに作るのではなく、都市マップから描きます。1マスが48ブロックの文字のグリッドで、通り、広場、路地、重み付きで選ばれる建物をパレットで指定するため、街区の配置を手作業で組めます。
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip) は、永遠に夜が続く岩盤のアリーナで4つの勢力を戦わせます。各サイドは本物のバニラのスコアボードチームで、スポーンしたモブが加わります。ほかのサイドのモブを倒すたびに得点が入り、ラウンドは2分後にカードで終わり、3ラウンドで1試合になります。
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip) は、ゲームの村の1つを囲むフラットなワールドを用意し、参加したプレイヤーに不吉な予感を与えます。バニラのイリジャーとウィッチに、パック独自のピリジャー、襲撃隊長、斧投げ、ラヴェジャーを加えた5つのウェーブが来ます。不吉な予感と村の英雄はピクセルマップのアイコンを持つパック独自の効果で、パック独自の鐘ブロック、不吉な予感を呼び戻す飲み物、襲撃を終わらせるファンクションも入っています。
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip) は、フラットなワールドをゲームホールにします。重み付きのパックのサイコロ、自動でシャッフルし直すモブのデッキ、シャッフルするまで空のままの運勢のデッキ、右クリックで2d6を振るダイスカップ、ハウスと1ターンずつ進める勝負で、同じ出目なら引き分けの決着カードで決めるダイスの対決、そしてモブを駒にしてコンピューターと指すチェスとチェッカーが入っています。
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip) は、イントロを閉じると自動で作業場を建て、あらゆる種類の作業指示に村人の作業員を就けます。ツルハシに応じて届く範囲が広がる鉱夫、切った木材を自分で持つ木こり、小麦を常に在庫として保つ農夫、丸石を運ぶ運搬人がいて、それぞれ看板、道具、雇用、在庫チェストで開始します。
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip) は、小さな祠の上で、スクリプトの書き方をすべて見せます。6つのイベントそれぞれについて、インラインのスクリプトとファイルのスクリプトを持つイベントエントリ、各フィルター、`every`、スクリプトによってキャンセルされるイベント、使用時にスクリプトを実行する2つのアイテム、そして保存データやステージからスコア、カード、構造物まで、`rdpl`が扱える大部分の内容を含みます。

このガイドは、1.20.1と1.21.1のビルド向けです。2つは同じパックを読み込みます。2つで異なるわずかな箇所には、**1.20.1** と **1.21.1** の印を付けています。

---

## 目次

**はじめに**
- [概要](01-getting-started.md#概要)
- [ファイルの置き場所](01-getting-started.md#ファイルの置き場所)
- [表の見方](01-getting-started.md#表の見方)
- [唯一のルール](01-getting-started.md#唯一のルール)
- [パックの整理](01-getting-started.md#パックの整理)
  - [括弧で囲んだフォルダ](01-getting-started.md#括弧で囲んだフォルダ)
- [リソースパック：どちらが優先されるか](01-getting-started.md#リソースパックどちらが優先されるか)
  - [パック一覧](01-getting-started.md#パック一覧)

**パックのしくみ**
- [定義のしくみ](02-how-packs-work.md#定義のしくみ)
- [オーバーライドできるもの](02-how-packs-work.md#オーバーライドできるもの)
- [サーバー側パック](02-how-packs-work.md#サーバー側パック)
- [レジストリ名の変更](02-how-packs-work.md#レジストリ名の変更)
- [Mod API](02-how-packs-work.md#mod-api)
- [1.12.2向けのパック](02-how-packs-work.md#1122向けのパック)

**ブロックとアイテム**
- [ブロック](03-blocks-and-items-1.md#ブロック)
- [背の高い植物](03-blocks-and-items-1.md#背の高い植物)
- [コンテナ](03-blocks-and-items-1.md#コンテナ)
- [Curiosスロットの種類](03-blocks-and-items-1.md#curiosスロットの種類)
- [鐘](03-blocks-and-items-1.md#鐘)
- [ポートウェイ](03-blocks-and-items-1.md#ポートウェイ)
- [モデル、ブロックステート、テクスチャ](03-blocks-and-items-1.md#モデルブロックステートテクスチャ)
- [バニラにブロックを正しく扱わせる](03-blocks-and-items-1.md#バニラにブロックを正しく扱わせる)
- [アイテム](03-blocks-and-items-1.md#アイテム)
  - [派生アイテム](03-blocks-and-items-1.md#派生アイテム)
- [花火](03-blocks-and-items-1.md#花火)
- [流体](03-blocks-and-items-2.md#流体)
- [マテリアル、タブ、サウンド、タグ](03-blocks-and-items-2.md#マテリアルタブサウンドタグ)
- [プロパティのオーバーライド](03-blocks-and-items-2.md#プロパティのオーバーライド)
- [硬度グループ](03-blocks-and-items-2.md#硬度グループ)
- [コンポスター用アイテム](03-blocks-and-items-2.md#コンポスター用アイテム)
- [草の種](03-blocks-and-items-2.md#草の種)

**クラフト、ルート、取引**
- [無効にしたブロックとアイテム](04-crafting-loot-and-trade.md#無効にしたブロックとアイテム)
- [アイテムロック](04-crafting-loot-and-trade.md#アイテムロック)
- [アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)
- [かまどのレシピと燃料](04-crafting-loot-and-trade.md#かまどのレシピと燃料)
- [レシピの削除](04-crafting-loot-and-trade.md#レシピの削除)
- [レシピの入れ替え](04-crafting-loot-and-trade.md#レシピの入れ替え)
- [レシピロック](04-crafting-loot-and-trade.md#レシピロック)
- [クラフトルール](04-crafting-loot-and-trade.md#クラフトルール)
- [ジェネレーター](04-crafting-loot-and-trade.md#ジェネレーター)
- [ツールチップ](04-crafting-loot-and-trade.md#ツールチップ)
- [条件付きの言語ファイル](04-crafting-loot-and-trade.md#条件付きの言語ファイル)
- [ポーション、ポーションの種類、醸造](04-crafting-loot-and-trade.md#ポーションポーションの種類醸造)
- [エンチャント](04-crafting-loot-and-trade.md#エンチャント)
- [金床の作業](04-crafting-loot-and-trade.md#金床の作業)
- [アフィックスとソケット](04-crafting-loot-and-trade.md#アフィックスとソケット)
- [エンチャントテーブル](04-crafting-loot-and-trade.md#エンチャントテーブル)
- [睡眠](04-crafting-loot-and-trade.md#睡眠)
- [ブロックのドロップ](04-crafting-loot-and-trade.md#ブロックのドロップ)
- [右クリック収穫](04-crafting-loot-and-trade.md#右クリック収穫)
- [鉱脈採掘](04-crafting-loot-and-trade.md#鉱脈採掘)
- [落下する柱](04-crafting-loot-and-trade.md#落下する柱)
- [葉の枯れ](04-crafting-loot-and-trade.md#葉の枯れ)
- [木の成長ルール](04-crafting-loot-and-trade.md#木の成長ルール)
- [花の広がり](04-crafting-loot-and-trade.md#花の広がり)
- [持ち運び](04-crafting-loot-and-trade.md#持ち運び)
- [ペアのドア](04-crafting-loot-and-trade.md#ペアのドア)
- [ピストンによる変換](04-crafting-loot-and-trade.md#ピストンによる変換)
- [世界でのアイテム変換](04-crafting-loot-and-trade.md#世界でのアイテム変換)
- [ディスペンサーの動作](04-crafting-loot-and-trade.md#ディスペンサーの動作)
- [爆発による変換](04-crafting-loot-and-trade.md#爆発による変換)
- [ルートの注入](04-crafting-loot-and-trade.md#ルートの注入)
- [ルートの削除](04-crafting-loot-and-trade.md#ルートの削除)
- [ルートの関数と条件（RDPL追加分）](04-crafting-loot-and-trade.md#ルートの関数と条件rdpl追加分)
- [繁殖用の食べ物](04-crafting-loot-and-trade.md#繁殖用の食べ物)
- [モブのドロップ](04-crafting-loot-and-trade.md#モブのドロップ)
- [プレイヤーのルート](04-crafting-loot-and-trade.md#プレイヤーのルート)
- [ソウルバウンドアイテム](04-crafting-loot-and-trade.md#ソウルバウンドアイテム)
- [食事のバリエーション](04-crafting-loot-and-trade.md#食事のバリエーション)
- [村人と取引](04-crafting-loot-and-trade.md#村人と取引)
- [旅商人](04-crafting-loot-and-trade.md#旅商人)

**生物と危険要素**
- [エンティティのバリアント](05-creatures-and-hazards.md#エンティティのバリアント)
  - [Ad Astra のロケット](05-creatures-and-hazards.md#ad-astra-のロケット)
- [既存のモブを変更する](05-creatures-and-hazards.md#既存のモブを変更する)
- [エンティティの種類](05-creatures-and-hazards.md#エンティティの種類)
- [モブのランク](05-creatures-and-hazards.md#モブのランク)
- [最大体力の報酬](05-creatures-and-hazards.md#最大体力の報酬)
- [作業指示](05-creatures-and-hazards.md#作業指示)
- [曝露](05-creatures-and-hazards.md#曝露)

**ワールド**
- [ワールドテンプレート](06-the-world-1.md#ワールドテンプレート)
- [ゲームルール](06-the-world-1.md#ゲームルール)
- [バイオーム](06-the-world-1.md#バイオーム)
- [ディメンション](06-the-world-1.md#ディメンション)
  - [Ad Astra の惑星](06-the-world-1.md#ad-astra-の惑星)
  - [Ad Astra の恒星系](06-the-world-1.md#ad-astra-の恒星系)
  - [Ad Astra のマップキー](06-the-world-1.md#ad-astra-のマップキー)
  - [Ad Astra の宇宙ステーション](06-the-world-1.md#ad-astra-の宇宙ステーション)
- [ポータルとゲート](06-the-world-1.md#ポータルとゲート)
- [深層ワールド](06-the-world-1.md#深層ワールド)
- [スカイランド](06-the-world-1.md#スカイランド)
- [洞窟エリア](06-the-world-2.md#洞窟エリア)

**ワールドの生成**
- [ワールド生成のエントリ](07-generating-the-world.md#ワールド生成のエントリ)
- [形状](07-generating-the-world.md#形状)
- [広がり](07-generating-the-world.md#広がり)
- [構造物マップ](07-generating-the-world.md#構造物マップ)
- [構造物のリスポーン](07-generating-the-world.md#構造物のリスポーン)
- [手続き型ダンジョン](07-generating-the-world.md#手続き型ダンジョン)
- [村の区画](07-generating-the-world.md#村の区画)
- [都市レイアウトマップ](07-generating-the-world.md#都市レイアウトマップ)
- [連続する都市](07-generating-the-world.md#連続する都市)
- [Retrogen](07-generating-the-world.md#retrogen)
- [事前生成](07-generating-the-world.md#事前生成)

**ゲームモード**
- [ワールドの紹介](08-game-modes.md#ワールドの紹介)
- [チーム](08-game-modes.md#チーム)
- [得点計算](08-game-modes.md#得点計算)
- [襲撃](08-game-modes.md#襲撃)
- [カード](08-game-modes.md#カード)
- [会話](08-game-modes.md#会話)
- [サイコロとデッキ](08-game-modes.md#サイコロとデッキ)
- [ボードゲーム](08-game-modes.md#ボードゲーム)

**制御**
- [スクリプト](09-control-1.md#スクリプト)
- [制御レイヤー](09-control-1.md#制御レイヤー)
- [各グループの役割](09-control-1.md#各グループの役割)

**ほかのMod**
- [Blast Plasterとの連携](10-other-mods.md#blast-plasterとの連携)
- [レシピビューアーファイル](10-other-mods.md#レシピビューアーファイル)

**リファレンス**
- [値の一覧](11-reference.md#値の一覧)
- [キーバインド、HUD、クライアントイベントのキー](11-reference.md#キーバインドhudクライアントイベントのキー)
- [フォルダー一覧](11-reference.md#フォルダー一覧)
- [コマンド](11-reference.md#コマンド)
- [知っておくと便利なこと](11-reference.md#知っておくと便利なこと)
- [うまく動かないとき](11-reference.md#うまく動かないとき)
- [おまけ：バニラの調整](11-reference.md#おまけバニラの調整)
- [引き継がれなかったキー](11-reference.md#引き継がれなかったキー)

---

[目次](../../HOWTO.md#日本語) · [次へ →](01-getting-started.md)
