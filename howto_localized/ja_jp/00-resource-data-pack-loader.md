[目次](../../HOWTO.md#日本語) · [次へ →](01-getting-started.md)

# Resource Data Pack Loader

**Minecraftや他のModが提供するあらゆるものを上書きし、JSONから新しいコンテンツを定義し、生成される内容を制御する1つのフォルダー。すべてのワールド、クライアントとサーバーの両方で動作し、プレイヤーが有効にする操作は不要です。**

動作する例を15個用意しています。どれでもそのまま `rdploader` に入れて、各ファイルの書き方を確認できます。

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) は、ブロック、アイテム、バイオーム、ディメンション、ワールドテンプレート、すべてのワールド生成の形状など、ほとんどの機能を扱います。
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) は、オーバーワールドを空っぽのボイドにして、高さの帯ごとに1つの形状を空中に生成します。それぞれの形状を単独で確認しやすくなります。
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) は、通常のオーバーワールドに3つの鉱脈を加えます。鉱脈のパターン（通常、縞状、チューブ状）ごとに1つで、それぞれに豊富、普通、貧弱の3段階があり、真上の地表には探鉱の目印となるブロックが少し置かれます。
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) は、同じ3つの鉱脈パターンを空っぽのボイドに浮かべるので、各形状の全体を見渡せます。
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) は、オーバーワールドをRubicワールドにして、バニラの領域の下に256ブロック、上に128ブロックぶんの生成領域を加えます。深層の石のブレンド、現行のノイズ洞窟、峡谷、縞状の鉱脈、下っていける3つの洞窟エリア、そして同じノイズで削られた頭上の浮島が入っています。
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) は、インベントリを持つブロックと持ち運べるアイテムを追加します。3スロットから許可される最大サイズまで各サイズがそろい、ルートテーブル、バニラのシートから色を付けて作ったチェストモデル、ピクセルマップで描いたすべてのテクスチャ、Baublesで身に着けられる2つのポーチも含まれます。
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) は、スーパーフラットのワールドに、意図的に巨大にした村を1つ置きます。村は1000の区画まで成長して原点に固定され、通りはコンクリートの道路、歩道、破線の中央線、街灯で装飾されます。通りの下には下水道、その下に駅のある2本の地下鉄路線が通り、町を抜ける鉄道もあります。建物はバニラの家ではなく、4つのサイズと3つのファサードの構造物マップから組み上げられます。
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) は、同じ都市を、天井が512、雲が384の高さにあるRubicワールドに置いたものです。塔は通りから256ブロックの高さにそびえ、各地区は16、32、64のいずれかのブロック深度を抽選するため、粗いグリッドと細かいグリッドが混在します。この都市に端はなく、ワールドのすべての地区がそれぞれ独立した町なので、どこへ行っても通りが続いています。
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) は、同じ都市を抽選で作らず、都市マップから描き起こします。1セルが48ブロックの文字のグリッドで、通り、広場、路地、重み付きの建物の選択肢をパレットで指定するため、街区の配置を手で組み立てられます。
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) は、常夜の岩盤のアリーナで4つの勢力を戦わせます。各サイドはバニラのスコアボードのチームそのもので、モブはスポーン時に参加します。他のサイドのモブを倒すたびに得点が入り、ラウンドは2分後にカードの表示で終わり、3ラウンドで1試合になります。
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) は、井戸が鐘の東屋になっている村の周りにフラットワールドを作り、参加したプレイヤーに不吉な予感を与えます。バニラのイリジャー、ウィッチ、パック独自のピリジャー、襲撃隊長、斧投げ兵、ラヴェジャーによる5ウェーブがあり、不吉な予感と村の英雄はピクセルマップのアイコンを持つパック独自の効果で、不吉な予感を取り戻す飲み物と、襲撃を終わらせるファンクションも用意されています。
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) はGalacticraftが必要で、星図に独自の星系を加えます。ティア2のロケットで行ける惑星には、独自の空、重力、1日の長さ、天候、大気があります。ほかに、眺めるだけで着陸できない惑星と、GalaxySpaceがあればくじら座タウ星(Tau Ceti)を回る氷の惑星も加わります。
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) は、フラットワールドをゲームホールにします。重み付きのパック独自のサイコロ、自動でシャッフルし直すモブのデッキ、シャッフルするまで空のままの運勢のデッキ、右クリックで2d6を振るダイスカップ、ハウスと1ターンずつ進める対戦のサイコロ勝負（同点の場合は決着の抽選で勝敗を決めます）、モブを駒にしてコンピューターと対戦するチェスとチェッカーがあります。
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) は、イントロを閉じると自動で作業場を建て、村人の作業員にあらゆる種類の作業指示を割り当てます。ツルハシに応じて採掘範囲が広がる鉱夫、切った木を持ち帰る木こり、小麦を常に一定量備蓄する農家、丸石を運ぶ運搬人がいて、それぞれ看板、ツール、雇用、在庫のチェストによって作業が始まります。
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) は、小さな祠の上で、スクリプトの書き方をすべて見せます。6つのイベントそれぞれについて、インラインのスクリプトとファイルのスクリプトを持つイベントエントリ、各フィルター、`every`、スクリプトによってキャンセルされるイベント、使用時にスクリプトを実行する2つのアイテム、そして保存データやステージからスコア、カード、構造物まで、`rdpl`が扱える大部分の内容を含みます。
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
- [1.20.1、1.21.1、26.x向けのパック](02-how-packs-work.md#1201121126x向けのパック)

**ブロックとアイテム**
- [ブロック](03-blocks-and-items-1.md#ブロック)
- [背の高い植物](03-blocks-and-items-1.md#背の高い植物)
- [コンテナ](03-blocks-and-items-1.md#コンテナ)
- [鐘](03-blocks-and-items-1.md#鐘)
- [ポートウェイ](03-blocks-and-items-1.md#ポートウェイ)
- [モデル、ブロックステート、テクスチャ](03-blocks-and-items-1.md#モデルブロックステートテクスチャ)
- [種類別のブロックステート](03-blocks-and-items-1.md#種類別のブロックステート)
- [バニラにブロックを正しく扱わせる](03-blocks-and-items-1.md#バニラにブロックを正しく扱わせる)
- [アイテム](03-blocks-and-items-2.md#アイテム)
  - [派生アイテム](03-blocks-and-items-2.md#派生アイテム)
- [花火](03-blocks-and-items-2.md#花火)
- [流体](03-blocks-and-items-2.md#流体)
- [マテリアル、タブ、サウンド、鉱石辞書](03-blocks-and-items-2.md#マテリアルタブサウンド鉱石辞書)
- [プロパティのオーバーライド](03-blocks-and-items-2.md#プロパティのオーバーライド)
- [硬度グループ](03-blocks-and-items-2.md#硬度グループ)
- [草の種](03-blocks-and-items-2.md#草の種)

**クラフト、ルート、取引**
- [無効にしたブロックとアイテム](04-crafting-loot-and-trade.md#無効にしたブロックとアイテム)
- [アイテムロック](04-crafting-loot-and-trade.md#アイテムロック)
- [アイテムの重さ](04-crafting-loot-and-trade.md#アイテムの重さ)
- [かまどのレシピと燃料](04-crafting-loot-and-trade.md#かまどのレシピと燃料)
- [レシピの削除](04-crafting-loot-and-trade.md#レシピの削除)
- [レシピの入れ替え](04-crafting-loot-and-trade.md#レシピの入れ替え)
- [機械のレシピ](04-crafting-loot-and-trade.md#機械のレシピ)
- [レシピロック](04-crafting-loot-and-trade.md#レシピロック)
- [クラフトルール](04-crafting-loot-and-trade.md#クラフトルール)
- [ジェネレーター](04-crafting-loot-and-trade.md#ジェネレーター)
- [ツールチップ](04-crafting-loot-and-trade.md#ツールチップ)
- [言語ゲート](04-crafting-loot-and-trade.md#言語ゲート)
- [ポーション、ポーションの種類、醸造](04-crafting-loot-and-trade.md#ポーションポーションの種類醸造)
- [エンチャント](04-crafting-loot-and-trade.md#エンチャント)
- [金床の作業](04-crafting-loot-and-trade.md#金床の作業)
- [アフィックスとソケット](04-crafting-loot-and-trade.md#アフィックスとソケット)
- [エンチャントテーブル](04-crafting-loot-and-trade.md#エンチャントテーブル)
- [睡眠](04-crafting-loot-and-trade.md#睡眠)
- [ブロックのドロップ](04-crafting-loot-and-trade.md#ブロックのドロップ)
- [繁殖用の食べ物](04-crafting-loot-and-trade.md#繁殖用の食べ物)
- [右クリック収穫](04-crafting-loot-and-trade.md#右クリック収穫)
- [鉱脈採掘](04-crafting-loot-and-trade.md#鉱脈採掘)
- [落下する柱](04-crafting-loot-and-trade.md#落下する柱)
- [葉の枯れ](04-crafting-loot-and-trade.md#葉の枯れ)
- [木の成長ルール](04-crafting-loot-and-trade.md#木の成長ルール)
- [花の広がり](04-crafting-loot-and-trade.md#花の広がり)
- [持ち運び](04-crafting-loot-and-trade.md#持ち運び)
- [ペアのドア](04-crafting-loot-and-trade.md#ペアのドア)
- [ディスペンサーの動作](04-crafting-loot-and-trade.md#ディスペンサーの動作)
- [ピストンによる変換](04-crafting-loot-and-trade.md#ピストンによる変換)
- [世界でのアイテム変換](04-crafting-loot-and-trade.md#世界でのアイテム変換)
- [爆発による変換](04-crafting-loot-and-trade.md#爆発による変換)
- [ルートの注入](04-crafting-loot-and-trade.md#ルートの注入)
- [ルートの除去](04-crafting-loot-and-trade.md#ルートの除去)
- [新しいバージョンのルートテーブル名](04-crafting-loot-and-trade.md#新しいバージョンのルートテーブル名)
- [モブのドロップ](04-crafting-loot-and-trade.md#モブのドロップ)
- [プレイヤーのルート](04-crafting-loot-and-trade.md#プレイヤーのルート)
- [ソウルバウンドアイテム](04-crafting-loot-and-trade.md#ソウルバウンドアイテム)
- [食事のバリエーション](04-crafting-loot-and-trade.md#食事のバリエーション)
- [村人と取引](04-crafting-loot-and-trade.md#村人と取引)

**生物と危険要素**
- [エンティティのバリアント](05-creatures-and-hazards-1.md#エンティティのバリアント)
- [既存のモブを変更する](05-creatures-and-hazards-1.md#既存のモブを変更する)
- [エンティティの種類](05-creatures-and-hazards-1.md#エンティティの種類)
- [モブのランク](05-creatures-and-hazards-1.md#モブのランク)
- [最大体力の報酬](05-creatures-and-hazards-1.md#最大体力の報酬)
- [作業指示](05-creatures-and-hazards-2.md#作業指示)
- [曝露](05-creatures-and-hazards-2.md#曝露)

**ワールド**
- [ワールドテンプレート](06-the-world-1.md#ワールドテンプレート)
- [ゲームルール](06-the-world-1.md#ゲームルール)
- [バイオーム](06-the-world-1.md#バイオーム)
- [ディメンション](06-the-world-1.md#ディメンション)
- [Galacticraftの天体](06-the-world-1.md#galacticraftの天体)
- [ポータルとゲート](06-the-world-2.md#ポータルとゲート)
- [Rubicワールド](06-the-world-2.md#rubicワールド)
- [深層ワールド](06-the-world-2.md#深層ワールド)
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
- [各グループの役割](09-control-2.md#各グループの役割)

**ほかのMod**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Blast Plasterとの連携](10-other-mods.md#blast-plasterとの連携)
- [Tinkers' Construct の素材](10-other-mods.md#tinkers-construct-の素材)
- [Mekanism の注入の種類](10-other-mods.md#mekanism-の注入の種類)
- [墓Mod](10-other-mods.md#墓mod)
- [JEIビューアーファイル](10-other-mods.md#jeiビューアーファイル)

**リファレンス**
- [値の一覧](11-reference.md#値の一覧)
- [キーバインド、HUD、クライアントイベントのキー](11-reference.md#キーバインドhudクライアントイベントのキー)
- [レシピブリッジ](11-reference.md#レシピブリッジ)
- [フォルダー一覧](11-reference.md#フォルダー一覧)
- [コマンド](11-reference.md#コマンド)
- [知っておくと便利なこと](11-reference.md#知っておくと便利なこと)
- [うまく動かないとき](11-reference.md#うまく動かないとき)
- [おまけ：バニラの調整](11-reference.md#おまけバニラの調整)
- [おまけ：JEIプラグインの競合の修正](11-reference.md#おまけjeiプラグインの競合の修正)
- [おまけ：起動時エラーを減らす](11-reference.md#おまけ起動時エラーを減らす)

---

[目次](../../HOWTO.md#日本語) · [次へ →](01-getting-started.md)
