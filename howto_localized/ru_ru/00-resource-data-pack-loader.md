[Содержание](../../HOWTO.md#русский) · [Далее →](01-getting-started.md)

# Resource Data Pack Loader

**Одна папка. Переопределяет всё, что даёт Minecraft или мод, описывает новый контент в JSON и управляет генерацией мира.**

Пятнадцать готовых примеров. Положите любой прямо в `rdploader` и посмотрите, как написан каждый файл.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) покрывает большинство возможностей: блоки, предметы, биомы, измерение, шаблон мира и все формы генерации.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) превращает Верхний мир в пустоту, где генерация висит в воздухе по одной форме на полосу высоты — так каждую видно отдельно.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) кладёт в Верхний мир три рудные жилы, по одной на каждый узор (обычный, полосчатый и трубчатый), у каждой богатый, обычный и бедный ярусы и несколько блоков-меток на поверхности над ней, по которым её можно разведать.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) подвешивает те же три узора жил в пустоте, чтобы каждую форму было видно целиком.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) превращает Верхний мир в мир Rubic, где под ванильным лежит ещё 256 блоков сгенерированного мира, а над ним 128: переход к глубинному камню, современные шумовые пещеры, ущелья, полосчатые рудные жилы, три пещерных региона, сквозь которые спускаешься, и парящие острова наверху, вырезанные тем же шумом.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) добавляет блоки и носимые предметы с инвентарём — всех размеров, от трёх ячеек до самого большого разрешённого, с таблицей лута, моделью сундука, перекрашенной из ванильного листа, каждой текстурой, нарисованной картой пикселей, и двумя сумками, которые можно носить в Baubles.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) делает суперплоский мир с одной нарочно огромной деревней, выросшей до тысячи участков и закреплённой в начале координат: бетонные дороги, тротуары, пунктир по центру и фонари, канализация под улицами, две линии метро со станциями под ней и железная дорога через город, а здания собраны из карт структур четырёх размеров и трёх фасадов, а не из ванильных домов.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) — тот же город в мире Rubic с потолком на 512 и облаками на 384, так что башни поднимаются на 256 блоков над улицей, а каждый район разыгрывает глубину квартала 16, 32 или 64, и крупная сетка мешается с мелкой. У города нет края: каждый район мира — отдельный город, и улицы тянутся дальше, куда ни пойди.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) рисует тот же город по карте города, а не разыгрывает его: одна символьная сетка по 48 блоков на ячейку с палитрой улиц, площадей, переулков и взвешенного выбора зданий, так что план кварталов выложен вручную.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) сталкивает четыре фракции на арене из бедрока под вечной ночью: каждая сторона — настоящая ванильная команда табло, в которую её мобы вступают при появлении, сторона получает очко за каждого убитого моба другой стороны, раунд заканчивается карточкой через две минуты, а три раунда составляют матч.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) ставит плоский мир вокруг деревни, где вместо колодца стоит павильон с колоколом, и даёт игроку дурное предзнаменование при входе: пять волн из ванильных иллагеров, ведьмы и собственных разбойников, капитанов рейда, метателей топоров и разорителей пака, предзнаменование и «Герой деревни» как собственные эффекты пака со значками из карт пикселей, напиток, возвращающий предзнаменование, и функции, завершающие рейд.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) требует Galacticraft и добавляет на звёздную карту собственную звёздную систему: планету, куда летят на ракете 2-го уровня, со своим небом, гравитацией, длиной дня, погодой и атмосферой, планету, на которую можно только смотреть, но не садиться, а с GalaxySpace ещё и ледяную планету у Тау Кита.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) превращает плоский мир в игровой зал: взвешенные кости пака, колода мобов, которая сама перетасовывается, и колода судьбы, которая остаётся пустой, пока её не перетасуют, стаканчик для костей, бросающий 2d6 по правому клику, поединок на костях против заведения, ход за ходом, где ничья решается жребием, и шахматы и шашки мобами против компьютера.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) сам строит рабочий двор, как только закрыто вступление, и ставит жителей на все виды рабочих заказов: шахтёра, чья дальность растёт с его киркой, лесоруба, который оставляет срубленное себе, фермера, который держит постоянный запас пшеницы, и носильщика, который перетаскивает булыжник; каждый заказ открывается табличкой, инструментом, наймом или сундуком запаса.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) показывает каждую форму скриптов на небольшом святилище: записи событий со встроенными и файловыми скриптами для всех шести событий, каждого фильтра, `every`, события, которые скрипт отменяет, два предмета, которые запускают скрипт при использовании, и большую часть того, до чего дотягивается `rdpl`: от сохранённых данных и стадий до очков, карт и структуры.
---

## Содержание

**С чего начать**
- [Что это](01-getting-started.md#что-это)
- [Где лежат файлы](01-getting-started.md#где-лежат-файлы)
- [Как читать таблицы](01-getting-started.md#как-читать-таблицы)
- [Единственное правило](01-getting-started.md#единственное-правило)
- [Как раскладывать паки](01-getting-started.md#как-раскладывать-паки)
  - [Папки в скобках](01-getting-started.md#папки-в-скобках)
- [Ресурспаки: кто главнее](01-getting-started.md#ресурспаки-кто-главнее)
  - [Список паков](01-getting-started.md#список-паков)

**Как работают паки**
- [Как работают описания](02-how-packs-work.md#как-работают-описания)
- [Что можно переопределить](02-how-packs-work.md#что-можно-переопределить)
- [Паки только на сервере](02-how-packs-work.md#паки-только-на-сервере)
- [Переименования в реестрах](02-how-packs-work.md#переименования-в-реестрах)
- [API для модов](02-how-packs-work.md#api-для-модов)
- [Паки для 1.20.1, 1.21.1 и 26.x](02-how-packs-work.md#паки-для-1201-1211-и-26x)

**Блоки и предметы**
- [Блоки](03-blocks-and-items-1.md#блоки)
- [Высокие растения](03-blocks-and-items-1.md#высокие-растения)
- [Хранилища](03-blocks-and-items-1.md#хранилища)
- [Колокола](03-blocks-and-items-1.md#колокола)
- [Переходы](03-blocks-and-items-1.md#переходы)
- [Модели, blockstates и текстуры](03-blocks-and-items-1.md#модели-blockstates-и-текстуры)
- [Blockstate по типам](03-blocks-and-items-1.md#blockstate-по-типам)
- [Как заставить ваниль обращаться с вашим блоком правильно](03-blocks-and-items-1.md#как-заставить-ваниль-обращаться-с-вашим-блоком-правильно)
- [Предметы](03-blocks-and-items-2.md#предметы)
  - [Производные предметы](03-blocks-and-items-2.md#производные-предметы)
- [Фейерверки](03-blocks-and-items-2.md#фейерверки)
- [Жидкости](03-blocks-and-items-2.md#жидкости)
- [Материалы, вкладки, звуки, словарь руд](03-blocks-and-items-2.md#материалы-вкладки-звуки-словарь-руд)
- [Переопределение свойств](03-blocks-and-items-2.md#переопределение-свойств)
- [Группы твёрдости](03-blocks-and-items-2.md#группы-твёрдости)
- [Семена травы](03-blocks-and-items-2.md#семена-травы)

**Крафт, лут и обмен**
- [Отключённые блоки и предметы](04-crafting-loot-and-trade.md#отключённые-блоки-и-предметы)
- [Блокировка предметов](04-crafting-loot-and-trade.md#блокировка-предметов)
- [Вес предметов](04-crafting-loot-and-trade.md#вес-предметов)
- [Рецепты печи и топливо](04-crafting-loot-and-trade.md#рецепты-печи-и-топливо)
- [Удаление рецептов](04-crafting-loot-and-trade.md#удаление-рецептов)
- [Замена рецептов](04-crafting-loot-and-trade.md#замена-рецептов)
- [Машинные рецепты](04-crafting-loot-and-trade.md#машинные-рецепты)
- [Блокировка рецептов](04-crafting-loot-and-trade.md#блокировка-рецептов)
- [Правила крафта](04-crafting-loot-and-trade.md#правила-крафта)
- [Генераторы](04-crafting-loot-and-trade.md#генераторы)
- [Подсказки](04-crafting-loot-and-trade.md#подсказки)
- [Языковые ворота](04-crafting-loot-and-trade.md#языковые-ворота)
- [Зелья, типы зелий и варка](04-crafting-loot-and-trade.md#зелья-типы-зелий-и-варка)
- [Зачарования](04-crafting-loot-and-trade.md#зачарования)
- [Работа на наковальне](04-crafting-loot-and-trade.md#работа-на-наковальне)
- [Аффиксы и гнёзда](04-crafting-loot-and-trade.md#аффиксы-и-гнёзда)
- [Стол зачарований](04-crafting-loot-and-trade.md#стол-зачарований)
- [Сон](04-crafting-loot-and-trade.md#сон)
- [Дроп блоков](04-crafting-loot-and-trade.md#дроп-блоков)
- [Еда для размножения](04-crafting-loot-and-trade.md#корм-для-разведения)
- [Сбор урожая правой кнопкой](04-crafting-loot-and-trade.md#сбор-урожая-правой-кнопкой)
- [Добыча жил](04-crafting-loot-and-trade.md#добыча-жил)
- [Падающие колонны](04-crafting-loot-and-trade.md#падающие-колонны)
- [Опадание листвы](04-crafting-loot-and-trade.md#опадание-листвы)
- [Правила роста деревьев](04-crafting-loot-and-trade.md#правила-роста-деревьев)
- [Распространение цветов](04-crafting-loot-and-trade.md#распространение-цветов)
- [Перенос](04-crafting-loot-and-trade.md#перенос)
- [Парные двери](04-crafting-loot-and-trade.md#парные-двери)
- [Поведение раздатчиков](04-crafting-loot-and-trade.md#поведение-раздатчиков)
- [Превращения поршнем](04-crafting-loot-and-trade.md#превращения-поршнем)
- [Превращения предметов в мире](04-crafting-loot-and-trade.md#превращения-предметов-в-мире)
- [Превращения при взрыве](04-crafting-loot-and-trade.md#превращения-при-взрыве)
- [Добавления в лут](04-crafting-loot-and-trade.md#добавления-в-лут)
- [Удаления из лута](04-crafting-loot-and-trade.md#удаления-из-лута)
- [Современные имена таблиц лута](04-crafting-loot-and-trade.md#современные-имена-таблиц-лута)
- [Дроп мобов](04-crafting-loot-and-trade.md#дроп-мобов)
- [Лут игрока](04-crafting-loot-and-trade.md#лут-игрока)
- [Привязанные к душе предметы](04-crafting-loot-and-trade.md#привязанные-к-душе-предметы)
- [Разнообразие еды](04-crafting-loot-and-trade.md#разнообразие-еды)
- [Жители и обмены](04-crafting-loot-and-trade.md#жители-и-обмены)

**Существа и опасности**
- [Варианты сущностей](05-creatures-and-hazards-1.md#варианты-сущностей)
- [Изменение существующего моба](05-creatures-and-hazards-1.md#изменение-существующего-моба)
- [Типы сущностей](05-creatures-and-hazards-1.md#типы-сущностей)
- [Ранги мобов](05-creatures-and-hazards-1.md#ранги-мобов)
- [Награды за максимальное здоровье](05-creatures-and-hazards-1.md#награды-за-максимальное-здоровье)
- [Рабочие заказы](05-creatures-and-hazards-2.md#рабочие-заказы)
- [Воздействия](05-creatures-and-hazards-2.md#воздействия)

**Мир**
- [Шаблоны мира](06-the-world-1.md#шаблоны-мира)
- [Игровые правила](06-the-world-1.md#игровые-правила)
- [Биомы](06-the-world-1.md#биомы)
- [Измерения](06-the-world-1.md#измерения)
- [Тела Galacticraft](06-the-world-1.md#тела-galacticraft)
- [Порталы и ворота](06-the-world-2.md#порталы-и-ворота)
- [Миры Rubic](06-the-world-2.md#миры-rubic)
- [Глубинный мир](06-the-world-2.md#глубинный-мир)
- [Пещерные регионы](06-the-world-2.md#пещерные-регионы)

**Генерация мира**
- [Записи генерации мира](07-generating-the-world.md#записи-генерации-мира)
- [Формы](07-generating-the-world.md#формы)
- [Распределение](07-generating-the-world.md#распределение)
- [Карты структур](07-generating-the-world.md#карты-структур)
- [Возрождение структур](07-generating-the-world.md#возрождение-структур)
- [Процедурные подземелья](07-generating-the-world.md#процедурные-подземелья)
- [Участки деревень](07-generating-the-world.md#участки-деревень)
- [Планы городов](07-generating-the-world.md#планы-городов)
- [Сплошной город](07-generating-the-world.md#сплошной-город)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Предгенерация](07-generating-the-world.md#предгенерация)

**Игровые режимы**
- [Вступление к миру](08-game-modes.md#вступление-к-миру)
- [Стороны](08-game-modes.md#стороны)
- [Счёт](08-game-modes.md#счёт)
- [Рейды](08-game-modes.md#рейды)
- [Карточки](08-game-modes.md#карточки)
- [Диалоги](08-game-modes.md#диалоги)
- [Кости и колоды](08-game-modes.md#кости-и-колоды)
- [Настольные игры](08-game-modes.md#настольные-игры)

**Управление**
- [Скрипты](09-control-1.md#скрипты)
- [Слой управления](09-control-1.md#слой-управления)
- [Что делает каждая группа](09-control-2.md#что-делает-каждая-группа)

**Другие моды**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Интеграция с Blast Plaster](10-other-mods.md#интеграция-с-blast-plaster)
- [Материалы Tinkers' Construct](10-other-mods.md#материалы-tinkers-construct)
- [Типы инфузии Mekanism](10-other-mods.md#типы-инфузии-mekanism)
- [Моды с могилами](10-other-mods.md#моды-с-могилами)
- [Файлы вьюера рецептов](10-other-mods.md#файлы-вьюера-рецептов)

**Справочник**
- [Списки значений](11-reference.md#списки-значений)
- [Ключи привязок, HUD и клиентских событий](11-reference.md#ключи-привязок-hud-и-клиентских-событий)
- [Мосты рецептов](11-reference.md#мосты-рецептов)
- [Список папок](11-reference.md#список-папок)
- [Команды](11-reference.md#команды)
- [Полезно знать](11-reference.md#полезно-знать)
- [Когда что-то не работает](11-reference.md#когда-что-то-не-работает)
- [Бонус: ванильные твики](11-reference.md#бонус-ванильные-твики)
- [Бонус: исправление конфликта плагинов JEI](11-reference.md#бонус-исправление-конфликта-плагинов-jei)
- [Бонус: меньше ошибок при запуске](11-reference.md#бонус-меньше-ошибок-при-запуске)

---

[Содержание](../../HOWTO.md#русский) · [Далее →](01-getting-started.md)
