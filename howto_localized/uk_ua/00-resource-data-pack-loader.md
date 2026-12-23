[Зміст](../../HOWTO.md#українська) · [Далі →](01-getting-started.md)

# Resource Data Pack Loader

**Одна тека, що перевизначає все, що надають Minecraft або мод, описує новий вміст у JSON і керує тим, що генерується, у кожному світі, на клієнтах і серверах, без жодних перемикачів для гравців.**

П’ятнадцять робочих прикладів. Покладіть будь-який із них просто в `rdploader` і подивіться, як записано кожен файл.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) охоплює більшість можливостей: блоки, предмети, біоми, вимір, шаблон світу та всі форми генерації світу.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) робить Верхній світ порожнечею, де worldgen висить у повітрі, по одній формі на висотну смугу, тож кожну добре видно окремо.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) кладе три рудні жили у звичайний Верхній світ, по одній на кожен візерунок жили (звичайний, смуґастий і трубчастий), кожна з багатим, звичайним і бідним рівнями та кількома блоками-позначками на поверхні над нею, за якими можна провести розвідку.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) підвішує ті самі три візерунки жил у порожнечі, щоб кожну форму можна було побачити цілком.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) робить Верхній світ світом Rubic, де під ванільним лежить ще 256 блоків згенерованого світу, а над ним 128: перехід до глибинного каменю, сучасні шумові печери, яри, смуґасті рудні жили, три регіони печер, крізь які можна спускатися, і плаваючі острови вгорі, вирізані тим самим шумом.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) додає блоки та предмети для перенесення, що містять інвентар, усіх розмірів, від трьох комірок до найбільшого дозволеного, з таблицею здобичі, моделлю скрині, затонованою з ванільного аркуша, кожною текстурою, намальованою як піксельна мапа, і двома торбами, які можна носити в Baubles.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) створює надплаский світ з одним навмисно величезним селом, що виросло до тисячі ділянок і закріплене в початку координат: вулиці оформлено як бетонні дороги, тротуари, пунктирні осьові та ліхтарні стовпи, під вулицями каналізація, під ними дві лінії метро зі станціями, а крізь місто йде залізниця; будівлі складено з мап структур чотирьох розмірів і трьох фасадів, а не з ванільних будинків.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) це те саме місто у світі Rubic зі стелею на 512 і хмарами, піднятими до 384, тож вежі здіймаються на 256 блоків над вулицею, а кожен район випадково обирає глибину кварталу 16, 32 або 64, і груба сітка змішується з дрібною. У міста немає краю: кожен район світу є окремим містом, тож вулиці тягнуться далі, куди б ви ні пішли.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) малює те саме місто за мапою міста, а не обирає його випадково: одна символьна сітка по 48 блоків на комірку з палітрою, що називає вулиці, площі, провулки та вибір будівель із вагою, тож план кварталів викладено вручну.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) зіштовхує чотири фракції на арені з корінної породи під вічною ніччю: кожна сторона — це справжня ванільна команда табло, до якої її моби приєднуються під час появи, сторона отримує очко за кожного вбитого моба іншої сторони, раунд завершується картою через дві хвилини, а три раунди складають матч.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) ставить плаский світ навколо села, чия криниця є павільйоном із дзвоном, і видає гравцеві Погану прикмету під час приєднання: п’ять хвиль ванільних іллагерів, відьми та власних Розбійників пакета, Капітанів набігу, Метальників сокир і Спустошувачів, прикмета та Герой села як власні ефекти пакета зі значками з піксельних мап, напій, що повертає прикмету, і функції, які завершують набіг.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) потребує Galacticraft і додає на зоряну мапу власну зоряну систему з планетою, до якої летить ракета 2-го рівня, зі своїм небом, гравітацією, тривалістю дня, погодою та атмосферою, планетою, яку можна лише роздивлятися, але не сісти на неї, а з GalaxySpace ще й крижаною планетою біля Тау Кита.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) перетворює плаский світ на ігрову залу: зважені кубики пакета, колода мобів, що сама перетасовується, і колода долі, яка лишається порожньою, доки її не перетасують, Стаканчик для кубиків, що кидає 2d6 за правим кліком, дуель на кубиках проти закладу, яка триває хід за ходом і розв’язує рівну розв’язку жеребкуванням, а також шахи та шашки мобами проти комп’ютера.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) сам будує робочий двір, щойно ви закриєте вступ, і ставить селян-працівників на кожен вид робочого наказу: шахтаря, чия досяжність зростає разом із його киркою, лісоруба, який лишає зрубане собі, фермера, який тримає постійний запас пшениці, і носія, який перетягує бруківку; кожен наказ відкривається табличкою, інструментом, наймом або скринею запасу.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) показує всі форми скриптів на невеликому святилищі: записи подій зі вбудованими та файловими скриптами для всіх шести подій, кожен фільтр, `every`, події, які скрипт скасовує, два предмети, що запускають скрипт під час використання, і майже все, до чого дотягується `rdpl`, від збережених даних і етапів до очок, карток і споруди.
---

## Зміст

**Початок роботи**
- [Що це](01-getting-started.md#що-це)
- [Куди класти файли](01-getting-started.md#куди-класти-файли)
- [Як читати таблиці](01-getting-started.md#як-читати-таблиці)
- [Єдине правило](01-getting-started.md#єдине-правило)
- [Організація пакетів](01-getting-started.md#організація-пакетів)
  - [Теки в дужках](01-getting-started.md#теки-в-дужках)
- [Пакети ресурсів: хто переважає](01-getting-started.md#пакети-ресурсів-хто-переважає)
  - [Список пакетів](01-getting-started.md#список-пакетів)

**Як працюють пакети**
- [Як працюють визначення](02-how-packs-work.md#як-працюють-визначення)
- [Що ви можете перевизначити](02-how-packs-work.md#що-ви-можете-перевизначити)
- [Серверні пакети](02-how-packs-work.md#серверні-пакети)
- [Перейменування в реєстрі](02-how-packs-work.md#перейменування-в-реєстрі)
- [Mod API](02-how-packs-work.md#mod-api)
- [Пакети, написані для 1.20.1, 1.21.1 і 26.x](02-how-packs-work.md#пакети-написані-для-1201-1211-і-26x)

**Блоки та предмети**
- [Блоки](03-blocks-and-items-1.md#блоки)
- [Високі рослини](03-blocks-and-items-1.md#високі-рослини)
- [Контейнери](03-blocks-and-items-1.md#контейнери)
- [Дзвони](03-blocks-and-items-1.md#дзвони)
- [Переходи](03-blocks-and-items-1.md#переходи)
- [Моделі, стани блоків і текстури](03-blocks-and-items-1.md#моделі-стани-блоків-і-текстури)
- [Стани блоків за типом](03-blocks-and-items-1.md#стани-блоків-за-типом)
- [Як змусити ваніль коректно поводитися з вашим блоком](03-blocks-and-items-1.md#як-змусити-ваніль-коректно-поводитися-з-вашим-блоком)
- [Предмети](03-blocks-and-items-2.md#предмети)
  - [Похідні предмети](03-blocks-and-items-2.md#похідні-предмети)
- [Феєрверки](03-blocks-and-items-2.md#феєрверки)
- [Рідини](03-blocks-and-items-2.md#рідини)
- [Матеріали, вкладки, звуки, словник руд](03-blocks-and-items-2.md#матеріали-вкладки-звуки-словник-руд)
- [Перевизначення властивостей](03-blocks-and-items-2.md#перевизначення-властивостей)
- [Групи міцності](03-blocks-and-items-2.md#групи-міцності)
- [Насіння трави](03-blocks-and-items-2.md#насіння-трави)

**Створення, здобич і торгівля**
- [Вимкнені блоки та предмети](04-crafting-loot-and-trade.md#вимкнені-блоки-та-предмети)
- [Блокування предметів](04-crafting-loot-and-trade.md#блокування-предметів)
- [Вага предметів](04-crafting-loot-and-trade.md#вага-предметів)
- [Рецепти печі та паливо](04-crafting-loot-and-trade.md#рецепти-печі-та-паливо)
- [Видалення рецептів](04-crafting-loot-and-trade.md#видалення-рецептів)
- [Заміна рецептів](04-crafting-loot-and-trade.md#заміна-рецептів)
- [Машинні рецепти](04-crafting-loot-and-trade.md#машинні-рецепти)
- [Блокування рецептів](04-crafting-loot-and-trade.md#блокування-рецептів)
- [Правила створення](04-crafting-loot-and-trade.md#правила-створення)
- [Генератори](04-crafting-loot-and-trade.md#генератори)
- [Підказки](04-crafting-loot-and-trade.md#підказки)
- [Мовні ворота](04-crafting-loot-and-trade.md#мовні-ворота)
- [Зілля, типи зілля та зіллєваріння](04-crafting-loot-and-trade.md#зілля-типи-зілля-та-зіллєваріння)
- [Зачарування](04-crafting-loot-and-trade.md#зачарування)
- [Робота з ковадлом](04-crafting-loot-and-trade.md#робота-з-ковадлом)
- [Афікси та гнізда](04-crafting-loot-and-trade.md#афікси-та-гнізда)
- [Стіл зачарувань](04-crafting-loot-and-trade.md#стіл-зачарувань)
- [Сон](04-crafting-loot-and-trade.md#сон)
- [Випадіння з блоків](04-crafting-loot-and-trade.md#випадіння-з-блоків)
- [Їжа для розведення](04-crafting-loot-and-trade.md#їжа-для-розведення)
- [Збір врожаю правою кнопкою](04-crafting-loot-and-trade.md#збір-врожаю-правою-кнопкою)
- [Видобуток жил](04-crafting-loot-and-trade.md#видобуток-жил)
- [Падаючі колони](04-crafting-loot-and-trade.md#падаючі-колони)
- [Опадання листя](04-crafting-loot-and-trade.md#опадання-листя)
- [Правила росту дерев](04-crafting-loot-and-trade.md#правила-росту-дерев)
- [Поширення квітів](04-crafting-loot-and-trade.md#поширення-квітів)
- [Перенесення](04-crafting-loot-and-trade.md#перенесення)
- [Парні двері](04-crafting-loot-and-trade.md#парні-двері)
- [Поведінка роздавачів](04-crafting-loot-and-trade.md#поведінка-роздавачів)
- [Перетворення поршнями](04-crafting-loot-and-trade.md#перетворення-поршнями)
- [Перетворення предметів у світі](04-crafting-loot-and-trade.md#перетворення-предметів-у-світі)
- [Перетворення від вибухів](04-crafting-loot-and-trade.md#перетворення-від-вибухів)
- [Додавання до здобичі](04-crafting-loot-and-trade.md#додавання-до-здобичі)
- [Вилучення з здобичі](04-crafting-loot-and-trade.md#вилучення-з-здобичі)
- [Сучасні назви таблиць здобичі](04-crafting-loot-and-trade.md#сучасні-назви-таблиць-здобичі)
- [Здобич мобів](04-crafting-loot-and-trade.md#здобич-мобів)
- [Здобич гравців](04-crafting-loot-and-trade.md#здобич-гравців)
- [Прив’язані до душі предмети](04-crafting-loot-and-trade.md#привязані-до-душі-предмети)
- [Різноманітність їжі](04-crafting-loot-and-trade.md#різноманітність-їжі)
- [Селяни та торгівля](04-crafting-loot-and-trade.md#селяни-та-торгівля)

**Істоти та небезпеки**
- [Варіанти сутностей](05-creatures-and-hazards-1.md#варіанти-сутностей)
- [Зміна наявної істоти](05-creatures-and-hazards-1.md#зміна-наявної-істоти)
- [Типи сутностей](05-creatures-and-hazards-1.md#типи-сутностей)
- [Ранги мобів](05-creatures-and-hazards-1.md#ранги-мобів)
- [Нагороди за максимальне здоров’я](05-creatures-and-hazards-1.md#нагороди-за-максимальне-здоровя)
- [Робочі накази](05-creatures-and-hazards-2.md#робочі-накази)
- [Вплив небезпек](05-creatures-and-hazards-2.md#вплив-небезпек)

**Світ**
- [Шаблони світу](06-the-world-1.md#шаблони-світу)
- [Ігрові правила](06-the-world-1.md#ігрові-правила)
- [Біоми](06-the-world-1.md#біоми)
- [Виміри](06-the-world-1.md#виміри)
- [Небесні тіла Galacticraft](06-the-world-1.md#небесні-тіла-galacticraft)
- [Портали та ворота](06-the-world-2.md#портали-та-ворота)
- [Світи Rubic](06-the-world-2.md#світи-rubic)
- [Глибокий світ](06-the-world-2.md#глибокий-світ)
- [Регіони печер](06-the-world-2.md#регіони-печер)

**Генерація світу**
- [Записи worldgen](07-generating-the-world.md#записи-worldgen)
- [Форми](07-generating-the-world.md#форми)
- [Розповсюдження](07-generating-the-world.md#розповсюдження)
- [Мапи структур](07-generating-the-world.md#мапи-структур)
- [Відродження структур](07-generating-the-world.md#відродження-структур)
- [Процедурні підземелля](07-generating-the-world.md#процедурні-підземелля)
- [Ділянки села](07-generating-the-world.md#ділянки-села)
- [Мапи планування міста](07-generating-the-world.md#мапи-планування-міста)
- [Суцільне місто](07-generating-the-world.md#суцільне-місто)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Попередня генерація](07-generating-the-world.md#попередня-генерація)

**Режими гри**
- [Вступ до світу](08-game-modes.md#вступ-до-світу)
- [Команди гравців](08-game-modes.md#команди-гравців)
- [Нарахування очок](08-game-modes.md#нарахування-очок)
- [Набіги](08-game-modes.md#набіги)
- [Карти](08-game-modes.md#карти)
- [Діалоги](08-game-modes.md#діалоги)
- [Кубики та колоди](08-game-modes.md#кубики-та-колоди)
- [Настільні ігри](08-game-modes.md#настільні-ігри)

**Керування**
- [Скрипти](09-control-1.md#скрипти)
- [Шар керування](09-control-1.md#шар-керування)
- [Що робить кожна група](09-control-2.md#що-робить-кожна-група)

**Інші моди**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Інтеграція з Blast Plaster](10-other-mods.md#інтеграція-з-blast-plaster)
- [Матеріали Tinkers’ Construct](10-other-mods.md#матеріали-tinkers-construct)
- [Типи інфузій Mekanism](10-other-mods.md#типи-інфузій-mekanism)
- [Моди з могилами](10-other-mods.md#моди-з-могилами)
- [Файли перегляду JEI](10-other-mods.md#файли-перегляду-jei)

**Довідник**
- [Списки значень](11-reference.md#списки-значень)
- [Ключі прив’язок клавіш, HUD і клієнтських подій](11-reference.md#ключі-привязок-клавіш-hud-і-клієнтських-подій)
- [Мости рецептів](11-reference.md#мости-рецептів)
- [Список тек](11-reference.md#список-тек)
- [Команди](11-reference.md#команди)
- [Корисно знати](11-reference.md#корисно-знати)
- [Якщо щось не працює](11-reference.md#якщо-щось-не-працює)
- [Бонус: ванільні твіки](11-reference.md#бонус-ванільні-твіки)
- [Бонус: усунення конфлікту плагіна JEI](11-reference.md#бонус-усунення-конфлікту-плагіна-jei)
- [Бонус: менше помилок під час запуску](11-reference.md#бонус-менше-помилок-під-час-запуску)

---

[Зміст](../../HOWTO.md#українська) · [Далі →](01-getting-started.md)
