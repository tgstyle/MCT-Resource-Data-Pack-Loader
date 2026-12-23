[目录](../../HOWTO.md#简体中文) · [下一页 →](01-getting-started.md)

# Resource Data Pack Loader

**一个文件夹，即可覆盖 Minecraft 或任何模组提供的内容，用 JSON 定义新内容，并控制世界的生成方式；在每个世界、客户端与服务器上均生效，无需玩家开启任何开关。**

十五个可直接运行的示例。把其中任意一个直接放进 `rdploader`，看看每个文件是怎么写的。

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) 涵盖大部分功能：方块、物品、生物群系、一个维度、一个世界模板以及所有世界生成形状。
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) 把主世界变成一片空无一物的虚空，世界生成的内容悬浮在半空中，每个高度带一种形状，方便单独观察每一种。
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) 在普通主世界中放入三种矿脉，每种对应一种矿脉样式（普通、条带和管状），各有富矿、普通和贫矿三个等级，并在其上方的地表放置了几个标记方块，供你据此勘探。
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) 把同样的三种矿脉样式悬浮在空无一物的虚空中，让每种形状都能完整地看清。
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) 把主世界变成一个 rubic 世界，在原版世界之下生成 256 格、之上生成 128 格：包括深层石头混合、现代噪声洞穴、峡谷、条带状矿脉、三个可向下探索的洞穴区域，以及由同一套噪声切割而成、悬在头顶的浮空岛。
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) 添加了带有物品栏的方块与手持物品，格数从三格到允许的最大值各种尺寸齐备，配有战利品表、从原版贴图表中染色而来的箱子模型、全部以像素图绘制的纹理，以及两个可在 Baubles 中佩戴的小袋。
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) 生成一个超平坦世界，其中有一座刻意造得极其庞大的村庄，扩展到一千个地块并固定在原点；街道装饰成混凝土道路、人行道、虚线中心线和路灯，街道之下有下水道，其下是两条带车站的地铁线，另有一条穿过城镇的铁路，建筑则由四种尺寸、三种外立面的结构地图组合而成，而不是原版房屋。
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) 是同一座城市，建在一个顶部高度为 512、云层抬升到 384 的 rubic 世界上，因此高塔比街道高出 256 格，并且每个街区随机取 16、32 或 64 的方块深度，使粗网格与细网格混合在一起。这座城市没有边界：世界上的每个街区都是一座独立的城镇，无论走到哪里，街道都会一直延伸下去。
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) 用一张城市地图来绘制同一座城市，而不是随机生成：一张每格 48 个方块的字符网格，配合调色板指明街道、广场、小巷以及按权重选取的建筑，因此街区布局由手工排定。
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) 让四个阵营在永夜笼罩的基岩竞技场中互相对抗：每一方都是真正的原版计分板队伍，其生物在生成时加入；每击杀一只其他阵营的生物，本方就得分；一个回合在两分钟后以一张卡片结束，三个回合构成一场比赛。
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) 把一个平坦世界布置在一座村庄周围，村庄的水井是一座钟亭，玩家加入时会获得不祥之兆：共五波敌人，包括原版的灾厄村民、一名女巫，以及资源包自带的掠夺者、袭击队长、掷斧者和劫掠兽；不祥之兆与村庄英雄是资源包自带的效果并配有像素图图标，另有一种能让不祥之兆重新出现的饮品，以及结束袭击的函数。
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) 需要 Galacticraft，在星图上加入一个自己的星系，其中有一颗乘坐二级火箭即可抵达的行星，拥有自己的天空、重力、昼长、天气和大气；还有一颗只能观赏、无法降落的行星，并且在搭配 GalaxySpace 时，在天仓五周围多出一颗冰冻行星。
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) 把一个平坦世界变成游戏大厅：资源包自带的加权骰子、一副会自动重洗的生物牌和一副在洗牌前一直为空的命运牌、一个右键即可掷 2d6 的骰盅、与庄家轮流掷骰、以抽签决出平局的骰子对决，以及用生物作棋子、与电脑对弈的国际象棋和跳棋。
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) 在关闭介绍后自动建起一座工作院落，让村民工人承担每一种工作订单：随镐子提升作业范围的矿工、把砍下的木头留在身上的伐木工、始终保持固定小麦库存的农夫，以及搬运圆石的搬运工；每个订单都可以通过告示牌、工具、雇佣或库存箱来开启。
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) 在一座小神龛上展示了每一种脚本写法：六个事件的事件条目，各自带有内联脚本与文件脚本；每一种过滤器；`every`；会被脚本取消的事件；两件使用时运行脚本的物品；以及 `rdpl` 所能触及的大部分内容，从保存的数据和阶段，到分数、卡片和一座结构。
---

## 目录

**快速入门**
- [它是什么](01-getting-started.md#它是什么)
- [文件放在哪里](01-getting-started.md#文件放在哪里)
- [如何阅读表格](01-getting-started.md#如何阅读表格)
- [唯一的规则](01-getting-started.md#唯一的规则)
- [组织资源包](01-getting-started.md#组织资源包)
  - [带括号的文件夹](01-getting-started.md#带括号的文件夹)
- [资源包：谁优先](01-getting-started.md#资源包谁优先)
  - [资源包列表](01-getting-started.md#资源包列表)

**资源包如何工作**
- [定义如何工作](02-how-packs-work.md#定义如何工作)
- [可以覆盖的内容](02-how-packs-work.md#可以覆盖的内容)
- [服务端资源包](02-how-packs-work.md#服务端资源包)
- [注册表重命名](02-how-packs-work.md#注册表重命名)
- [模组 API](02-how-packs-work.md#模组-api)
- [为 1.20.1、1.21.1 和 26.x 编写的资源包](02-how-packs-work.md#为-12011211-和-26x-编写的资源包)

**方块与物品**
- [方块](03-blocks-and-items-1.md#方块)
- [高大植物](03-blocks-and-items-1.md#高大植物)
- [容器](03-blocks-and-items-1.md#容器)
- [钟](03-blocks-and-items-1.md#钟)
- [传送通道](03-blocks-and-items-1.md#传送通道)
- [模型、方块状态与纹理](03-blocks-and-items-1.md#模型方块状态与纹理)
- [按类型划分的方块状态](03-blocks-and-items-1.md#按类型划分的方块状态)
- [让原版正确对待你的方块](03-blocks-and-items-1.md#让原版正确对待你的方块)
- [物品](03-blocks-and-items-2.md#物品)
  - [派生物品](03-blocks-and-items-2.md#派生物品)
- [烟花](03-blocks-and-items-2.md#烟花)
- [流体](03-blocks-and-items-2.md#流体)
- [材料、标签页、音效、矿物词典](03-blocks-and-items-2.md#材料标签页音效矿物词典)
- [属性覆盖](03-blocks-and-items-2.md#属性覆盖)
- [硬度分组](03-blocks-and-items-2.md#硬度分组)
- [草种子](03-blocks-and-items-2.md#草种子)

**合成、战利品与交易**
- [禁用的方块与物品](04-crafting-loot-and-trade.md#禁用的方块与物品)
- [物品锁](04-crafting-loot-and-trade.md#物品锁)
- [物品重量](04-crafting-loot-and-trade.md#物品重量)
- [熔炉配方与燃料](04-crafting-loot-and-trade.md#熔炉配方与燃料)
- [配方移除](04-crafting-loot-and-trade.md#配方移除)
- [配方替换](04-crafting-loot-and-trade.md#配方替换)
- [机器配方](04-crafting-loot-and-trade.md#机器配方)
- [配方锁](04-crafting-loot-and-trade.md#配方锁)
- [合成规则](04-crafting-loot-and-trade.md#合成规则)
- [生成器](04-crafting-loot-and-trade.md#生成器)
- [工具提示](04-crafting-loot-and-trade.md#工具提示)
- [语言闸门](04-crafting-loot-and-trade.md#语言闸门)
- [药水、药水类型与酿造](04-crafting-loot-and-trade.md#药水药水类型与酿造)
- [附魔](04-crafting-loot-and-trade.md#附魔)
- [铁砧操作](04-crafting-loot-and-trade.md#铁砧操作)
- [词缀与插槽](04-crafting-loot-and-trade.md#词缀与插槽)
- [附魔台](04-crafting-loot-and-trade.md#附魔台)
- [睡眠](04-crafting-loot-and-trade.md#睡眠)
- [方块掉落物](04-crafting-loot-and-trade.md#方块掉落物)
- [繁殖食物](04-crafting-loot-and-trade.md#繁殖食物)
- [右键收获](04-crafting-loot-and-trade.md#右键收获)
- [矿脉连锁挖掘](04-crafting-loot-and-trade.md#矿脉连锁挖掘)
- [下落方块柱](04-crafting-loot-and-trade.md#下落方块柱)
- [树叶消失](04-crafting-loot-and-trade.md#树叶消失)
- [树木生长规则](04-crafting-loot-and-trade.md#树木生长规则)
- [花朵扩散](04-crafting-loot-and-trade.md#花朵扩散)
- [搬运](04-crafting-loot-and-trade.md#搬运)
- [成对的门](04-crafting-loot-and-trade.md#成对的门)
- [发射器行为](04-crafting-loot-and-trade.md#发射器行为)
- [活塞转换](04-crafting-loot-and-trade.md#活塞转换)
- [世界中的物品转换](04-crafting-loot-and-trade.md#世界中的物品转换)
- [爆炸转换](04-crafting-loot-and-trade.md#爆炸转换)
- [战利品注入](04-crafting-loot-and-trade.md#战利品注入)
- [战利品移除](04-crafting-loot-and-trade.md#战利品移除)
- [现代战利品表名称](04-crafting-loot-and-trade.md#现代战利品表名称)
- [生物掉落](04-crafting-loot-and-trade.md#生物掉落)
- [玩家战利品](04-crafting-loot-and-trade.md#玩家战利品)
- [灵魂绑定物品](04-crafting-loot-and-trade.md#灵魂绑定物品)
- [饮食多样性](04-crafting-loot-and-trade.md#饮食多样性)
- [村民与交易](04-crafting-loot-and-trade.md#村民与交易)

**生物与危险**
- [实体变种](05-creatures-and-hazards-1.md#实体变种)
- [修改现有生物](05-creatures-and-hazards-1.md#修改现有生物)
- [实体类型](05-creatures-and-hazards-1.md#实体类型)
- [生物等级](05-creatures-and-hazards-1.md#生物等级)
- [最大生命值奖励](05-creatures-and-hazards-1.md#最大生命值奖励)
- [工作订单](05-creatures-and-hazards-2.md#工作订单)
- [暴露设置](05-creatures-and-hazards-2.md#暴露设置)

**世界**
- [世界模板](06-the-world-1.md#世界模板)
- [游戏规则](06-the-world-1.md#游戏规则)
- [生物群系](06-the-world-1.md#生物群系)
- [维度](06-the-world-1.md#维度)
- [Galacticraft 天体](06-the-world-1.md#galacticraft-天体)
- [传送门与闸门](06-the-world-2.md#传送门与闸门)
- [Rubic 世界](06-the-world-2.md#rubic-世界)
- [深层世界](06-the-world-2.md#深层世界)
- [洞穴区域](06-the-world-2.md#洞穴区域)

**生成世界**
- [世界生成条目](07-generating-the-world.md#世界生成条目)
- [形状](07-generating-the-world.md#形状)
- [扩散](07-generating-the-world.md#扩散)
- [结构地图](07-generating-the-world.md#结构地图)
- [重生结构](07-generating-the-world.md#重生结构)
- [程序化地牢](07-generating-the-world.md#程序化地牢)
- [村庄地块](07-generating-the-world.md#村庄地块)
- [城市布局地图](07-generating-the-world.md#城市布局地图)
- [连绵城市](07-generating-the-world.md#连绵城市)
- [回溯生成](07-generating-the-world.md#回溯生成)
- [预生成](07-generating-the-world.md#预生成)

**游戏模式**
- [世界介绍](08-game-modes.md#世界介绍)
- [队伍](08-game-modes.md#队伍)
- [计分](08-game-modes.md#计分)
- [袭击](08-game-modes.md#袭击)
- [卡片](08-game-modes.md#卡片)
- [对话](08-game-modes.md#对话)
- [骰子与牌堆](08-game-modes.md#骰子与牌堆)
- [棋盘游戏](08-game-modes.md#棋盘游戏)

**控制**
- [脚本](09-control-1.md#脚本)
- [控制层](09-control-1.md#控制层)
- [各分组的作用](09-control-2.md#各分组的作用)

**其他模组**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Blast Plaster 集成](10-other-mods.md#blast-plaster-集成)
- [Tinkers' Construct 材料](10-other-mods.md#tinkers-construct-材料)
- [Mekanism 灌注类型](10-other-mods.md#mekanism-灌注类型)
- [墓碑模组](10-other-mods.md#墓碑模组)
- [配方查看器文件](10-other-mods.md#配方查看器文件)

**参考**
- [值列表](11-reference.md#值列表)
- [键位、HUD 与客户端事件键](11-reference.md#键位hud-与客户端事件键)
- [配方桥](11-reference.md#配方桥)
- [文件夹列表](11-reference.md#文件夹列表)
- [命令](11-reference.md#命令)
- [须知](11-reference.md#须知)
- [出现问题时](11-reference.md#出现问题时)
- [额外功能：原版调整](11-reference.md#额外功能原版调整)
- [额外功能：修复 JEI 插件冲突](11-reference.md#额外功能修复-jei-插件冲突)
- [额外功能：减少启动错误](11-reference.md#额外功能减少启动错误)

---

[目录](../../HOWTO.md#简体中文) · [下一页 →](01-getting-started.md)
