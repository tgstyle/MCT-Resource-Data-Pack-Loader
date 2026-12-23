[Зміст](../../HOWTO.md#українська) · [← Назад](08-game-modes.md) · [Далі →](09-control-2.md)

# Керування

## Скрипти

Скрипт виконується лише тоді, коли його називає JSON пакета: через `scriptFile` (файл `.js` у пакету) або `script` (JavaScript, записаний прямо в JSON). Файл `.js`, на який ніщо не посилається в JSON, ніколи не виконується.

Скрипти пишуться на JavaScript ES6. RDPL виконує їх у режимі інтерпретації на рушії Rhino, вбудованому в мод.

Розділи нижче починаються з покрокового прикладу робочого скрипта, а далі йде довідка: події, об’єкт `rdpl`, значення, які отримує скрипт, який JavaScript працює і куди потрапляють помилки.

### Увімкнення скриптів

Пакет, у якого є файл `scripts/events/*.json` з правильним записом, запускає свої скрипти щойно завантажується, а `/rdplserver reload` завантажує їх знову.

Жодна опція конфігурації не вимикає скрипти подій, скрипти предметів чи `rdpl`, і журнал ніколи не пише, що скрипт пропущено, бо скриптинг вимкнено.

Скрипти реєстрів — єдиний виняток. Вони виконуються під час завантаження гри, тож їм потрібні категорія `content` з увімкненим `load` (типово) і вимкненим `vanillaClients` (типово). Якщо змінити будь-що з цього, скрипти реєстрів ніколи не виконуються, і жоден рядок про це не з’являється. За увімкненого `load` і вимкненого `vanillaClients` запис, реєстр якого не надає жоден мод, записується в журнал як `no mod provides the registry '<name>', ignoring it`.

Тож скрипт, який встановлено, але він нічого не робить, ніхто не вимикав. Перевірте JSON пакета та журнал (див. [Куди потрапляють помилки](#куди-потрапляють-помилки)).

### Перший скрипт

Цей пакет показує, що було в скрині. Коли гравець ламає скриню, панель дій показує, скільки золотих зливків було всередині. Пакет — це zip у `rdploader/` з такою структурою:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` — звичайний:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` називає подію, обмежує її скринями та вказує на файл скрипта:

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

Скрипт отримує `pos` (позицію зламаного блока) і `rdpl`, бо `block_break` їх передає, як показано в таблиці видів подій. `rdpl.world.scanAt` рахує золоті зливки в контейнері на цій позиції, а `rdpl.actionbar` показує текст гравцеві, який зламав блок.

Щоб спробувати:

1. Покладіть zip у `rdploader/` і запустіть світ або виконайте `/rdplserver reload` у вже запущеному світі.
2. Поставте скриню, покладіть у неї кілька золотих зливків і зламайте її.
3. Панель дій показує `Chest held 3 gold ingots, item handler: true` з вашою кількістю.

Якщо нічого не відбувається, відкрийте `logs/rdpl.log` у теці гри. Журнал називає файл і пропускає запис, якщо в ньому помилка в ключі, невідома подія або `scriptFile`, що не починається з `scripts/` і не закінчується на `.js`. Скрипт, який видає помилку, записується як `Script shrine:scripts/chest_broken.js failed: ...` з номером рядка.

### Ще приклади

Усі ці приклади є в пакету RDPLExampleScripts, у `data/shrine/`, крім двох останніх.

Вбудований `script` тримає короткий скрипт у JSON, без файла `.js`. Останнє значення скрипта вирішує: якщо воно є текстом `'cancel'`, подія скасовується. Цей запис відхиляє удар по вівці, коли гравець тримає палицю, і ставить палицю на двосекундну перезарядку:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Збережені дані через `rdpl.data()` дозволяють скрипту пам’ятати між запусками, бо кожен запуск починається з чистих змінних. `scripts/login.js`, який виконує запис `player_login`, рахує відвідини гравця:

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

`rdpl.memory()` — це ще одне місце, де можна зберігати щось між запусками, і єдине, де скрипти мають спільні дані. Воно повертає одну мапу для всього сервера, яку кожен скрипт читає і записує через `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` і `keys()`. На відміну від `rdpl.data()`, воно зберігає будь-яке значення як є, у тому числі функцію, тож один скрипт може зберегти допоміжну функцію, а інший її викликати. Воно ніколи не зберігається на диск: `/rdplserver reload` і зупинка сервера обидва очищають його, тому скрипт, який не знаходить ключ, встановлює його знову.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

Пакету, якому потрібно лише видати предмети під час входу, не треба запису події. Файл у `starting_items/` видає свої предмети, коли гравець заходить на сервер:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Ключ               | Тип              | Типово  | Значення                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ---------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | логічне значення | `false` | `true`: інвентар гравця очищується перед видачею предметів                                                                                                                                                                                                                                                                                                              |
| `items`            | список           | немає   | Стеки, які треба видати. Кожен запис має `item` (як-от `minecraft:bread`, з додатковими даними, як деінде), `count` від 1 або більше, типово 1, і необов’язковий `slot`: число від 0 до 40 або `head`, `chest`, `legs`, `feet` чи `offhand`. Зайнятий слот переходить до звичайної видачі, а хибне значення записує помилку в журнал і використовує перший вільний слот |
| `once`             | логічне значення | `true`  | `true`: кожен гравець отримує предмети під час першого входу після появи файлу і більше ніколи. `false`: предмети видаються під час кожного входу                                                                                                                                                                                                                       |

Прапорець `once` зберігається для кожного гравця під іменем пакета та файлу, тож файл, доданий пізніше, видає предмети гравцям, які вже заходили. Те, що не вміщається в інвентар, падає під ноги гравцеві. Запис без `item` або з невідомим предметом записується в журнал разом з іменем файлу та записом і пропускається.

`rdpl.schedule` виконує функцію пізніше. `scripts/altar_placed.js` виконується, коли гравець ставить золотий блок у верхньому світі, використовує дані світу, дані гравця та дані команди, призиває вівцю і через п’ять секунд показує друге повідомлення на панелі дій:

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

Скрипт `loot_drop` змінює те, що моб випускає, через `drops`. Цей прибирає гнилу плоть зі здобичі зомбі та додає смарагд:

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

Скрипт `loot_roll` працює з результатом будь-якої таблиці здобичі, а не лише моба. Цей додає смарагд до кожного кидка таблиці скринь пакета `data/shrine/loot_tables/chests/vault.json` зі скрипта `data/shrine/scripts/vault_roll.js`:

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

Цикл іде у зворотному порядку, щоб видалення стака не зсувало ті, які ще не перевірено.

Скрипт реєстру додає предмет, поки гра завантажується. Його запис лежить у `scripts/registries/`, а не в `scripts/events/`:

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

Ім’я має бути в просторі імен самого пакета, тут `shrine`. Предмету ще потрібні модель, текстура і запис мови, щоб він правильно виглядав у грі.

### Який JavaScript працює

Рушій — це Rhino з рівнем мови ES6 у режимі інтерпретації. Працюють такі конструкції:

- `var`, `let` і `const`, де `let` і `const` обмежені своїм блоком
- стрілкові функції, параметри за замовчуванням і оператор поширення та залишку `...`
- шаблонні рядки, наприклад `` `Visit ${visits}` ``
- деструктуризація масивів і об’єктів у оголошеннях і параметрах
- `for...of`, генератори з `function*` і `Symbol`
- `Map`, `Set`, `WeakMap` і `WeakSet`
- `JSON.parse` і `JSON.stringify`, а також `Math`, зокрема оператор `**`
- `??`, `??=` і `?.`
- рядкові методи на кшталт `includes`, `startsWith`, `repeat` і `at`, методи масивів на кшталт `includes`, `at` і `flatMap`, а також `Object.assign` і `Object.fromEntries`

Це не працює:

- `class`. Це зарезервоване слово, яке парсер відхиляє, тож скрипт, що його містить, не компілюється. Використовуйте функцію та об’єкт.
- `async` і `await`, а також `import` і `export`.
- `Packages` у будь-якому скрипті. Натомість використовуйте `java(className)` (див. [До чого може дістатися скрипт](#до-чого-може-дістатися-скрипт)).
- Назви з браузера та Node, як-от `console`, `setTimeout` і `require`. Скрипт їх не отримує. Щоб чекати, використовуйте `rdpl.schedule` замість `setTimeout`.

Кожен запуск починається з нового набору змінних: `var`, встановлена в одному запуску, зникає в наступному. Усе, що має пережити запуск, зберігайте в `rdpl.data()`.

Запуск зупиняється приблизно через 50 мс (див. [Обмеження](#обмеження)). Стек викликів глибший за 200 рівнів завершується помилкою.

### Значення, які отримує скрипт

Кожна подія передає скрипту власні значення (див. таблицю видів подій). Це справжні об’єкти гри, тож скрипт викликає імена методів Mojang, як-от `pos.getX()` і `player.getScoreboardName()`. RDPL зіставляє ці імена з обфускованими членами гри.

Таблиці нижче перелічують поширені методи, але працює будь-який метод з ім’ям Mojang. Винятком є метод, який приймає тип гри як аргумент, наприклад `DamageSource`: скрипт події не може його викликати, бо не може такий створити.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (позиція блока):

| Член                                     | Що дає                         |
| ---------------------------------------- | ------------------------------ |
| `getX()`, `getY()`, `getZ()`             | Координати числами             |
| `above()`, `below()`                     | Позиція на блок вище або нижче |
| `north()`, `south()`, `east()`, `west()` | Позиція на один блок у цей бік |
| `offset(x, y, z)`                        | Позиція, зсунута на стільки    |

`state` (стан блока):

| Член                            | Що дає                                                                   |
| ------------------------------- | ------------------------------------------------------------------------ |
| `getBlock()`                    | Блок                                                                     |
| `String(state.getBlock())`      | Id блока всередині `Block{...}`, наприклад `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | Ключ перекладу блока, наприклад `block.minecraft.gold_block`             |
| `isAir()`                       | true для блока повітря                                                   |

`entity` і `player` (гравець — це сутність із додатковими членами):

| Член                                            | Що дає                                                                    |
| ----------------------------------------------- | ------------------------------------------------------------------------- |
| `getName()`                                     | Ім’я як текстовий компонент; для звичайного тексту викличте `getString()` |
| `getScoreboardName()`                           | Ім’я гравця звичайним текстом, те, що використовують табло                |
| `getId()`, `getUUID()`                          | Числовий id і UUID (для UUID викличте `toString()`)                       |
| `blockPosition()`                               | Позиція блока, у якому вона стоїть                                        |
| `getX()`, `getY()`, `getZ()`                    | Її точна позиція числами                                                  |
| `isRemoved()`                                   | true, коли її видалено                                                    |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Її стан                                                                   |
| `getHealth()`, `getMaxHealth()`                 | Здоров’я живої сутності, моба або гравця                                  |
| `setHealth(value)`                              | Задає здоров’я живої сутності                                             |
| `getMainHandItem()`                             | Стак у її основній руці                                                   |
| `level()`                                       | Світ, у якому вона перебуває                                              |
| `getDisplayName()`                              | Ім’я, як у чаті, текстовим компонентом                                    |
| `getFoodData().getFoodLevel()` (гравець)        | Рівень голоду гравця                                                      |
| `isCreative()` (гравець)                        | true у творчому режимі                                                    |
| `giveExperienceLevels(n)` (гравець)             | Видає рівні досвіду                                                       |
| `getTags()`                                     | Теги сутності, включно з тими, які гравцеві ставить `addStage`            |

Стак предметів, як-от `player.getMainHandItem()` або `drops.stack(0)`, має такі методи:

- `getCount()` повертає кількість предметів у стаку.
- `isEmpty()` повертає true, коли стак не містить предмета.
- `getItem().getDescriptionId()` повертає ключ перекладу предмета, наприклад `item.minecraft.rotten_flesh`.
- `getHoverName()` повертає назву стака текстовим компонентом.

Прості значення:

| Назва        | У подіях                            | Що це                                                                                                                                                                                                                                                                       |
| ------------ | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | Сутність, що завдала шкоди, або `null` для падіння, вогню тощо. Перевіряйте перед використанням                                                                                                                                                                             |
| `damageType` | `entity_hurt`, `loot_drop`          | Текст, id повідомлення типу шкоди, як-от `player`, `mob`, `fall`, `lava` або `drown`                                                                                                                                                                                        |
| `amount`     | `entity_hurt`                       | Шкода числом                                                                                                                                                                                                                                                                |
| `from`, `to` | `dimension_change`, `entity_travel` | Назви вимірів, як-от `minecraft:overworld` і `minecraft:the_nether`                                                                                                                                                                                                         |
| `tick`       | `server_tick`, `entity_tick`        | Ігровий час: верхнього світу для `server_tick`                                                                                                                                                                                                                              |
| `event`      | `mod_event`                         | Об’єкт події класу, названого в `class`; його читабельні методи працюють                                                                                                                                                                                                    |
| `drops`      | `loot_drop`, `loot_roll`            | Список здобичі, див. нижче таблиці видів подій                                                                                                                                                                                                                              |
| `dimension`  | `entity_tick`                       | Ідентифікатор виміру, у якому перебуває сутність, як-от `minecraft:overworld`                                                                                                                                                                                               |
| `shooter`    | `projectile_hit`                    | Сутність, що випустила снаряд, або `null`, якщо її немає                                                                                                                                                                                                                    |
| `target`     | `projectile_hit`                    | Сутність, в яку влучив снаряд, або `null`, якщо він влучив у блок                                                                                                                                                                                                           |
| `hit`        | `projectile_hit`                    | `"entity"` або `"block"`, у що влучив снаряд                                                                                                                                                                                                                                |
| `table`      | `loot_roll`                         | Ідентифікатор таблиці здобичі, з якої зроблено кидок, наприклад `minecraft:chests/simple_dungeon`                                                                                                                                                                           |
| `targetType` | `loot_roll`                         | Для чого таблиця: `chest`, `block`, `entity`, `fishing` або `other`, узяте з початку її шляху, див. нижче                                                                                                                                                                   |
| `hurt`       | `entity_hurt`                       | Об’єкт пошкодження. `hurt.getAmount()` — це шкода, а `hurt.setAmount(value)` замінює її числом, яке дорівнює нулю або більше. Обидва значення — це шкода до броні, тож броня і зачарування все одно зменшують те, що сутність врешті отримує; нуль скасовує шкоду від удару |
| `swept`      | `map_reset`                         | Кількість сутностей, яких прибрало скидання                                                                                                                                                                                                                                 |
| `board`      | `board_move`, `board_end`           | Назва дошки, як її задала `game board start`                                                                                                                                                                                                                                |
| `game`       | `board_move`, `board_end`           | Назва файлу гри, наприклад `chess`                                                                                                                                                                                                                                          |
| `side`       | `board_move`                        | Назва сторони, що зробила хід                                                                                                                                                                                                                                               |
| `piece`      | `board_move`                        | Назва фігури, що зробила хід                                                                                                                                                                                                                                                |
| `winner`     | `board_end`                         | Назва переможної сторони або `draw`                                                                                                                                                                                                                                         |
| `reason`     | `board_end`                         | Як закінчилася гра, наприклад `checkmate`, `resign` або `time`                                                                                                                                                                                                              |
| `card`       | `card_show`                         | Ключ правила карти                                                                                                                                                                                                                                                          |
| `facing`     | `block_interact`, скрипти предметів | Грань текстом: `down`, `up`, `north`, `south`, `west` або `east`                                                                                                                                                                                                            |

`rdpl.level` — це серверний світ. `rdpl.level.getBlockState(pos)` дає стан блока, а `rdpl.level.getGameTime()` — ігровий час.

### Куди потрапляють помилки

Усі повідомлення скриптів записуються в `logs/rdpl.log` у теці гри. Скрипт, що падає, ніколи не валить гру і не зупиняє інші скрипти. Рядок журналу називає файл скрипта як `<namespace>:<path>`, наприклад `shrine:scripts/chest_broken.js`, а вбудований скрипт як `<entry file id>#<number>`.

| Випадок                                                      | Рядок                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Файл названо, але його немає                                 | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Помилка компіляції (друкарська, `class`)                     | `Script <name> did not compile: <message>`, і скрипт пропускається до наступного перезавантаження                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Помилка під час виконання                                    | `Script <name> failed: <message>`, далі стек скрипта з номерами рядків                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Понад 50 мс                                                  | `Script <name> took longer than 50 ms, stopped`, із 50 мс, якщо `timeLimitMs` не каже інакше, і 5 мс для клієнтського скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Вимкнено                                                     | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, записується, коли скрипт тричі поспіль завершується помилкою або перевищує ліміт часу. Чистий запуск починає лік знову. `<side>` це `server` або `client`. На сервері налаштування `disableOnError` каже, які види так роблять: порожнє означає кожен вид, крім `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` і `player_login`. Клієнтський скрипт вимикається завжди, і про це лише пишеться в журнал |
| Клас Java не знайдено                                        | `Script <name> failed: The class <name> was not found`, коли `java(className)` називає клас, якого не існує                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Клас не можна використати на цьому боці                      | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, коли клас потребує іншого класу, якого немає на сервері                                                                                                                                                                                                                                                                                                                                                                                                    |
| Не інтерфейс                                                 | `Script <name> failed: rdpl.implement: <interface> is not an interface`, коли `rdpl.implement` називає клас, що не є інтерфейсом                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Інтерфейс не знайдено                                        | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, коли `rdpl.implement` називає клас, якого не існує                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Реалізований метод без функції                               | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, коли виклик доходить до методу, якого немає в таблиці, і інтерфейс не має для нього значення за замовчуванням                                                                                                                                                                                                                                                                                                                                  |
| Реалізований метод поза потоком сервера                      | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, і виклик повертає нульове значення                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Реалізований метод повертає неправильний тип                 | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, і виклик повертає нульове значення                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Запланована функція падає                                    | `Script scheduled function took longer than 50 ms, stopped` або `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Скрипт `when` завершився з помилкою або перевищив ліміт часу | `Entry <id> is held back: its when script <name> failed` для правил рецептів, або `The when script <name> failed, so the entry it gates is held back` для карток, зон і подій. Запис пропускається, а решта пакунка працює                                                                                                                                                                                                                                                                                                                                            |
| Запис не завантажується                                      | `<file id>: <reason>, ignoring it`, із причинами, наведеними в таблицях подій і реєстрів                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| Забагато запланованих функцій                                | `Script scheduler: too many scheduled script functions, dropped`, один раз; далі `rdpl.schedule` відкидає наступні функції без рядка, доки не буде перезавантаження                                                                                                                                                                                                                                                                                                                                                                                                   |
| Один скрипт має забагато запланованих функцій                | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, записується один раз для кожного скрипта, доки черга не спорожніє. `N` це `maxScheduledPerScript`, а наступні відкидаються без рядка в журналі                                                                                                                                                                                                                                                                                                                                           |
| Понад бюджет такту                                           | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, записується раз на такт. `N` це `tickBudgetMs`. Запуск скрипта, який почався б після цього, пропускається до наступного такту, а заплановані функції, яким настав час, чекають у черзі                                                                                                                                                                                                                                                                                                |
| Понад `errorLogLimit`                                        | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, раз на скрипт, на першій помилці після `N`. `N` це `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                                      |

Скрипт, який не скомпілювався, лишається у стані помилки до `/rdplserver reload`: виправте файл і перезавантажте.

Використання `Packages` у скрипті не є відмовою. Імені там немає, тож журнал показує `Script <name> failed:` із помилкою посилання на нього.

### Події скриптів

`data/<namespace>/scripts/events/*.json`

Назву файлу обираєте ви: RDPL читає кожен JSON-файл у теці, а записи з кількох файлів діють разом. Кожен файл — один запис: подія, яку слухати, необов’язковий фільтр і скрипт, що виконується, коли подія спрацьовує.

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

| Ключ          | Обов’язково                 | Значення                                              | Типове значення                             | Що робить                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | --------------------------- | ----------------------------------------------------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | ні                          | список рядків                                         | немає                                       | Ідентифікатори модів, простори назв пакетів або опції `config:`, що мають бути присутні, як у будь-якому визначенні                                                                                                                                                                                                                                                                                       |
| `event`       | так                         | вид події                                             | немає                                       | Подія, яку слухати, з таблиці нижче                                                                                                                                                                                                                                                                                                                                                                       |
| `every`       | ні                          | ціле число, такти                                     | `1`; `20` для `player_tick` і `server_tick` | Виконується лише на тактах, коли світовий час кратний цьому числу. Перевіряється до запуску скрипта. Менше за 1 записується в журнал, і запис пропускається                                                                                                                                                                                                                                               |
| `filter`      | ні                          | об’єкт                                                | усі                                         | Звужує подію до відповідних. Перевіряється до запуску скрипта; див. ключі фільтра нижче                                                                                                                                                                                                                                                                                                                   |
| `script`      | ні                          | текст                                                 | немає                                       | Вбудований JavaScript для запуску                                                                                                                                                                                                                                                                                                                                                                         |
| `scriptFile`  | ні                          | шлях                                                  | немає                                       | Шлях у `scripts/` того самого простору імен, що закінчується на `.js`                                                                                                                                                                                                                                                                                                                                     |
| `class`       | лише `mod_event`            | текст                                                 | немає                                       | Повна назва класу події, яку слухає запис `mod_event`. Див. нижче                                                                                                                                                                                                                                                                                                                                         |
| `bus`         | лише `mod_event`            | текст                                                 | `forge`                                     | Шина подій, на яку публікується клас. У цій версії приймається лише `forge`                                                                                                                                                                                                                                                                                                                               |
| `subclasses`  | лише `mod_event`            | логічне значення                                      | `false`                                     | `true` також запускає запис для кожного класу події, що успадковує `class`                                                                                                                                                                                                                                                                                                                                |
| `hook`        | лише `mod_event`            | об’єкт                                                | немає                                       | Слухає через метод іншого мода, а не подію Forge. Займає місце `class`; див. Хуки поза шиною завантажувача нижче                                                                                                                                                                                                                                                                                          |
| `when`        | ні                          | об’єкт                                                | немає                                       | Умови, які має виконати кожен інший файл, як `when` у діалозі: `advancement`, `dimension`, `scoreAtLeast` з `objective`, `team`, `data`, `gate` та інші. Перевіряється для гравця події; подія без гравця ніколи не проходить `when`                                                                                                                                                                      |
| `runs`        | ні                          | текст                                                 | немає                                       | Запускається для гравця: `mypack:name` запускає функцію, `card:<id>` показує картку, `dialog:<id>` відкриває діалог, `command:<line>` виконує команду, включно з командою пакета. `runsFor` і `runsAs` змінюють, для кого її запущено. Без гравця функція запускається в позиції події; картка або діалог відхиляється під час завантаження, якщо тільки `runsFor` не `everyone`, `dimension` або `claim` |
| `runsFor`     | ні                          | `player`, `team`, `dimension`, `everyone` або `claim` | `player`                                    | Для кого запускається `runs`. Потребує дійсного `runs`; хибне значення або відсутній `runs` пропускає запис. Подія без гравця потребує `everyone`, `dimension` або `claim`, щоб показати картку чи діалог, але ніколи `team`. Гравець без команди рахується як команда з одного гравця                                                                                                                    |
| `runsAs`      | ні                          | `player` або `entity`                                 | `player`                                    | Від імені кого запускається `runs`. Потребує дійсного `runs`; хибне значення або відсутній `runs` пропускає запис                                                                                                                                                                                                                                                                                         |
| `cancel`      | ні                          | логічне значення                                      | `false`                                     | Зупиняє подію там, де її можна зупинити. Перелічено для кожної події нижче; на події, яку зупинити не можна, записується в журнал і ігнорується                                                                                                                                                                                                                                                           |
| `deny`        | ні                          | текст                                                 | немає                                       | Показується гравцеві, коли `when` не виконано, як рядок у панелі повідомлень, або картка як `card:<id>`. Показується не частіше ніж раз на дві секунди для кожного запису                                                                                                                                                                                                                                 |
| `denyCancels` | ні                          | логічне значення                                      | `false`                                     | Невдалий `when` скасовує подію. Потребує `when` і події, яку можна скасувати                                                                                                                                                                                                                                                                                                                              |
| `saveHealth`  | ні                          | число більше `0`                                      | немає                                       | Для `entity_death` з `cancel` або `denyCancels`: здоров’я, з яким залишається збережена сутність                                                                                                                                                                                                                                                                                                          |
| `priority`    | лише `mod_event` із `class` | `highest`, `high`, `normal`, `low` або `lowest`       | `low`                                       | Пріоритет, з яким подія слухається                                                                                                                                                                                                                                                                                                                                                                        |

Запис з обома `script` і `scriptFile` пропускається, і помилка записується в журнал. Запис потребує хоча б одного з `runs`, `cancel` або скрипта, інакше його пропускають і записують у журнал. Коли `when` дає хибу, пропускаються всі `runs`, `cancel` і скрипт, а запис із `denyCancels` скасовує подію. Скрипт `when`, що завершився з помилкою, перевищив ліміт часу або не скомпілювався, вважається хибним, тож запис пропускається так само, а журнал називає його.

Запис `detector_change` у `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Ключі фільтра:

| Ключ          | Значення                                                             | Відповідає                                                                                                               |
| ------------- | -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `dimension`   | ідентифікатор виміру або список таких                                | Вимір, у якому відбувається подія                                                                                        |
| `block`       | ідентифікатор блока або форма з `#`                                  | Блок, який поставлено або зламано                                                                                        |
| `detector`    | назва детектора або список назв                                      | Назва `detector` блока, який змінився                                                                                    |
| `entity`      | ідентифікатор сутності                                               | Сутність, якої стосується подія                                                                                          |
| `item`        | ідентифікатор предмета або форма з `#`                               | Предмет у основній руці гравця, атакера або того, хто ставить блок, див. нижче                                           |
| `biomes`      | назва біома або список таких                                         | Біом у позиції події, названий так, як у `biomes` правила картки                                                         |
| `raid`        | ідентифікатор рейду або список таких                                 | Рейд, про який подія, для `raid_start`, `raid_wave` і `raid_end`. Назва без простору імен бере простір імен файлу пакета |
| `caveRegions` | ключ печерного регіону або список таких                              | Печерний регіон у позиції події. Ключ без простору імен бере простір імен файлу пакета                                   |
| `rank`        | ключ рангу або список таких                                          | Ранг, який має сутність події, див. нижче. Ключ без простору імен бере простір імен файлу пакета                         |
| `gate`        | назва воріт або список таких                                         | Ворота, про які подія, для подій `gate_`                                                                                 |
| `portal`      | назва порталу або список таких                                       | Портал, про який подія, для `portal_lit` і `portal_travel`                                                               |
| `portway`     | назва портвея або список таких                                       | Портвей, про який подія, для подій `portway_`                                                                            |
| `container`   | назва контейнера або список таких                                    | Контейнер пакета, про який подія, для `container_open` і `container_close`                                               |
| `game`        | назва файлу гри або список таких                                     | Гра, про яку подія, для `board_move` і `board_end`, названа так, як файл гри, наприклад `chess`                          |
| `command`     | назва команди                                                        | Назва команди, для `command_run`                                                                                         |
| `advancement` | ідентифікатор досягнення                                             | Ідентифікатор досягнення, для `advancement`                                                                              |
| `button`      | `left` або `right`                                                   | Кнопка миші, для `block_click`                                                                                           |
| `keybind`     | id прив’язки, наприклад `mypack:board`                               | Натиснута прив’язка, для `key_press`. Див. Файли прив’язок клавіш                                                        |
| `stage`       | назва стадії або список                                              | Стадія, що змінилася, для `stage_change`                                                                                 |
| `change`      | `added` або `removed`                                                | Чи стадію додано, чи вилучено, для `stage_change`                                                                        |
| `food`        | `true`                                                               | Предмет — будь-яка їжа. Працює всюди, де працює `item`                                                                   |
| `kinds`       | `living`, `projectile`, `arrow` або `nonliving`, або список із них   | Вид сутності, лише для `entity_spawn`. Без нього збігається лише `living`, а моби пакета рахуються як `living`           |
| `team`        | назва команди або список із них                                      | Команда гравця або сутності, якої стосується подія                                                                       |
| `claim`       | назва гравця або команди, або список із них                          | Власник claim-ділянки в позиції події                                                                                    |
| `structure`   | назва структури або список із них                                    | Структура в позиції події                                                                                                |
| `season`      | назва пори року або список із них                                    | Поточна пора року                                                                                                        |
| `network`     | назва мережі або список із них                                       | Мережа для `portway_refused` і `portway_arrive`                                                                          |
| `table`       | id таблиці здобичі або список із них                                 | Таблиця здобичі для `loot_roll`                                                                                          |
| `targetType`  | `chest`, `block`, `entity`, `fishing` або `other`, або список із них | Вид таблиці здобичі для `loot_roll`                                                                                      |
| `zone`        | назва зони або список із них                                         | Зона для `zone_denied`                                                                                                   |
| `lock`        | назва замка або список із них                                        | Замок предметів для `item_lock_hit`                                                                                      |
| `group`       | назва групи або список із них                                        | Група ходу для `turn_start` і `turn_end`                                                                                 |
| `data`        | ключ даних або список із них                                         | Дані, що змінилися, для `data_change`                                                                                    |

Подія без блока ніколи не відповідає фільтру `block`. Запис `entity_hurt`, `entity_spawn`, `entity_despawn` або `player_login` з ключем `block` тому ніколи не запускається.

Фільтр `item` перевіряє ці руки:

- `entity_hurt` і `loot_drop`: основну руку атакера, яким може бути моб.
- `block_break`, `player_login`, `block_harvest` і `weight_tier`: основну руку гравця.
- `block_place`: руку, якою гравець поставив блок. Коли той, хто ставить блок, не гравець, основну руку того, хто ставить.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` і `trade`: стак, якого стосується подія, той, що використано, створено, підібрано, викинуто або отримано в торгівлі.

Кожен вид подій отримує `pos`, `entity`, `player` і `item` понад значення нижче, тож скрипту не треба знати, для якої події він запускається. `pos` — позиція події (початок координат світу для `server_tick` і `map_reset`). `entity` — сутність, якої стосується подія, або `null`. `player` — ця сутність, якщо вона гравець, інакше гравець, що стоїть за подією, як-от атакер чи вбивця, або `null`. `item` — стак, який перевіряє фільтр `item`; порожній, якщо його немає. Значення нижче — ті, які подія додає або називає сама. `mod_event` отримує ті самі чотири значення від своєї події.

Види подій:

| Подія                | Коли спрацьовує                                                                                                                                                                                                                                    | Значення, які отримує скрипт                                                                                                                                          | `"cancel"` працює                     |
| -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------- |
| `block_place`        | Блок ставиться                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `entity` (той, хто ставить)                                                                                                                   | Так                                   |
| `block_break`        | Гравець ламає блок                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`                                                                                                                                      | Так                                   |
| `entity_hurt`        | Жива сутність, гравці включно, ось-ось отримає шкоду; не та, що невразлива до неї, вже мертва або стійка до вогняної шкоди                                                                                                                         | `rdpl`, `entity`, `attacker`, `damageType`, `amount`, `hurt`                                                                                                          | Так                                   |
| `entity_spawn`       | Моб уперше входить у світ (гравці не враховуються)                                                                                                                                                                                                 | `rdpl`, `entity`                                                                                                                                                      | Так, і сутність ніколи не з’являється |
| `entity_despawn`     | Моб зникає, або таймерне видалення варіанта сутності його завершує                                                                                                                                                                                 | `rdpl`, `entity`                                                                                                                                                      | Так                                   |
| `entity_tick`        | Кожні `every` тактів (20) для кожної завантаженої сутності, крім гравців. Фільтри: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                  | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                          | Ні                                    |
| `projectile_hit`     | Стріла, вогняна куля або кинутий предмет влучає в сутність або блок. `entity` це снаряд, тож фільтр `entity` називає його, як-от `minecraft:arrow`. Фільтри: `entity`, `dimension`, `biomes`                                                       | `rdpl`, `entity` (снаряд), `shooter`, `target`, `hit` (`"entity"` або `"block"`), `pos`, `player` (коли снаряд випустив гравець)                                      | Так, і удар зупиняється               |
| `player_login`       | Гравець заходить у світ                                                                                                                                                                                                                            | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `player_tick`        | Кожні `every` тактів, для кожного гравця, після такту                                                                                                                                                                                              | `rdpl`, `player`, `pos`                                                                                                                                               | Ні                                    |
| `server_tick`        | Кожні `every` тактів, один раз, після такту                                                                                                                                                                                                        | `rdpl` (верхній світ), `tick` (час світу)                                                                                                                             | Ні                                    |
| `dimension_change`   | Гравець прибув в інше вимір                                                                                                                                                                                                                        | `rdpl`, `player`, `from`, `to` (назви вимірів, наприклад `minecraft:the_nether`)                                                                                      | Ні                                    |
| `loot_drop`          | Моб помер, і його здобич ось-ось з’явиться (`"cancel"` її прибирає)                                                                                                                                                                                | `rdpl`, `entity`, `attacker`, `damageType` (id повідомлення типу шкоди), `drops`                                                                                      | Так                                   |
| `loot_roll`          | Таблицю здобичі розіграно, і її предмети ось-ось з’являться: зі скрині, блока, моба, риболовлі, подарунка, бартеру або розкопок. `"cancel"` їх прибирає                                                                                            | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                     | Так, і прибирає предмети              |
| `entity_travel`      | Сутність ось-ось піде в інше вимір                                                                                                                                                                                                                 | `rdpl`, `entity`, `from`, `to` (назви вимірів, наприклад `minecraft:the_nether`)                                                                                      | Так, і сутність лишається на місці    |
| `mod_event`          | Подія, названа в `class`, спрацьовує на сервері                                                                                                                                                                                                    | `rdpl`, `event`, `player`                                                                                                                                             | Так, коли цю подію можна скасувати    |
| `pregen_done`        | Попередню генерацію завершено. Зупинена не викликає цю подію                                                                                                                                                                                       | `rdpl`                                                                                                                                                                | Ні                                    |
| `map_reset`          | Скидання карти завершено                                                                                                                                                                                                                           | `rdpl`, `swept`                                                                                                                                                       | Ні                                    |
| `firework_burst`     | Ракета предмета з `firework` детонує                                                                                                                                                                                                               | `rdpl`, `firework`, `pos`                                                                                                                                             | Ні                                    |
| `bell_ring`          | Блок дзвона пакунка ось-ось задзвонить від кліку, снаряда або редстоуну (`"cancel"` зупиняє дзвін)                                                                                                                                                 | `rdpl`, `pos`, `state`, `player` (немає, якщо дзвонив не гравець)                                                                                                     | Так, і дзвін мовчить                  |
| `portal_lit`         | Рамку порталу виміру запалено запалювачем або рідиною                                                                                                                                                                                              | `rdpl`, `pos` (перший блок порталу), `player` (немає для рідини), `portal`                                                                                            | Ні                                    |
| `portal_travel`      | Гравець проходить крізь блок порталу виміру                                                                                                                                                                                                        | `rdpl`, `pos`, `player`, `portal`                                                                                                                                     | Ні                                    |
| `gate_unlock`        | Ворота відкриваються для гравця в той самий момент, що й `gate_open`                                                                                                                                                                               | `rdpl`, `player`, `gate`                                                                                                                                              | Ні                                    |
| `gate_refused`       | Ворота повертають гравця назад                                                                                                                                                                                                                     | `rdpl`, `player`, `gate`                                                                                                                                              | Ні                                    |
| `portway_activate`   | Гравець активує портвей, клікнувши його правою кнопкою                                                                                                                                                                                             | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                         | Ні                                    |
| `portway_travel`     | Поїздка портвеєм пройшла всі перевірки і ось-ось відбудеться                                                                                                                                                                                       | `rdpl`, `player`, `from` (портвей, з якого вона відбувається, порожній для предмета), `to` (ціль), `portway` (ціль), `network`                                        | Так, поїздку відхилено                |
| `board_move`         | Хід зроблено в настільній грі гравцем або комп’ютером                                                                                                                                                                                              | `rdpl`, `pos`, `player` (перший гравець онлайн, що має сторону, яка зробила хід; порожній, коли хід зробив комп’ютер), `board`, `game`, `side`, `from`, `to`, `piece` | Ні                                    |
| `board_end`          | Настільну гру завершено: результатом, здачею, домовленістю або годинником. Завершення дошки командою `game board end` цю подію не запускає                                                                                                         | `rdpl`, `pos`, `board`, `game`, `winner` (назва сторони або `draw`), `reason`                                                                                         | Ні                                    |
| `container_open`     | Гравець відкриває блок контейнера пакета                                                                                                                                                                                                           | `rdpl`, `pos`, `player`, `container`                                                                                                                                  | Так                                   |
| `gate_open`          | Ворота відчиняються для гравця                                                                                                                                                                                                                     | `rdpl`, `player`, `gate`                                                                                                                                              | Ні                                    |
| `card_show`          | Правило карток показало свою картку гравцеві                                                                                                                                                                                                       | `rdpl`, `player`, `card`                                                                                                                                              | Ні                                    |
| `hearts_change`      | Гравцеві нараховано нагороду серцями або втрату серцей                                                                                                                                                                                             | `rdpl`, `player`, `reward` (`id` запису), `loss`                                                                                                                      | Ні                                    |
| `player_downed`      | Гравець падає замість того, щоб померти, див. Падіння                                                                                                                                                                                              | `rdpl`, `player`, `by` (сутність, що завдала удару, або порожньо)                                                                                                     | Ні                                    |
| `player_revived`     | Гравця, що впав, піднімає товариш по команді                                                                                                                                                                                                       | `rdpl`, `player`, `by` (той, хто піднімає)                                                                                                                            | Ні                                    |
| `exposure_level`     | Рівень гравця в небезпеці змінюється, вгору або вниз                                                                                                                                                                                               | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                              | Ні                                    |
| `order_done`         | Замовлення на роботу виконано, по одному разу для кожного гравця, якого воно нагороджує                                                                                                                                                            | `rdpl`, `player`, `sign` (слово `sign` замовлення)                                                                                                                    | Ні                                    |
| `round_start`        | Раунд відкривається після того, як команди розставлено                                                                                                                                                                                             | `rdpl`                                                                                                                                                                | Ні                                    |
| `round_end`          | Раунд завершується за часом, рахунком, переможцем або скиданням                                                                                                                                                                                    | `rdpl`, `objective` (завершена мета), `winner` (переможна команда або показана назва гравця, порожньо, коли переможця немає)                                          | Ні                                    |
| `team_join`          | Гравець приєднується до команди командою, карткою, вибором або жеребкуванням                                                                                                                                                                       | `rdpl`, `player`, `team` (назва команди), `teamName` (її показана назва)                                                                                              | Ні                                    |
| `team_leave`         | Гравець покидає команду, зокрема переходячи до іншої                                                                                                                                                                                               | `rdpl`, `player`, `team` (назва команди), `teamName` (її показана назва)                                                                                              | Ні                                    |
| `intro_done`         | Гравець завершив вступ до світу                                                                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `player_logout`      | Гравець виходить                                                                                                                                                                                                                                   | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `player_respawn`     | Гравець відродився                                                                                                                                                                                                                                 | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `player_death`       | Гравець помирає                                                                                                                                                                                                                                    | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                            | Ні                                    |
| `entity_death`       | Жива сутність, що не є гравцем, помирає                                                                                                                                                                                                            | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                            | Так                                   |
| `entity_phase`       | Варіант сутності переходить до іншої фази здоров’я або назад до базової, див. Фази. Для гравця не спрацьовує                                                                                                                                       | `rdpl`, `entity`, `from`, `to` (номери фаз, `0` для базової)                                                                                                          | Ні                                    |
| `block_interact`     | Гравець клацає блок правою кнопкою                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                    | Так                                   |
| `item_use`           | Гравець клацає правою кнопкою з предметом, у повітрі або по блоку. Клік по блоку може спрацювати для блоку, а потім знову для предмета                                                                                                             | `rdpl`, `pos` (null для кліку в повітрі), `player`, `item`, `hand`, а також `state`, коли клацнуто блок                                                               | Так                                   |
| `block_click`        | Гравець клацає блок лівою або правою кнопкою (`"cancel"` зупиняє клік)                                                                                                                                                                             | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                    | Так                                   |
| `entity_interact`    | Гравець клацає сутність правою кнопкою (`"cancel"` зупиняє клік)                                                                                                                                                                                   | `rdpl`, `entity`, `player`, `hand`                                                                                                                                    | Так                                   |
| `chat`               | Гравець надсилає повідомлення в чат. Скрипт, що повертає текст `"cancel"` скасовує повідомлення; будь-який інший текст, який він повертає, замінює повідомлення                                                                                    | `rdpl`, `player`, `message`                                                                                                                                           | Так                                   |
| `command_run`        | Команду ось-ось буде виконано (`"cancel"` зупиняє її)                                                                                                                                                                                              | `rdpl`, `command`, `args`, `sender`, `player` (коли команду надіслав гравець)                                                                                         | Так                                   |
| `explosion`          | Вибух ось-ось зруйнує блоки. `"cancel"` зберігає блоки; сутності все одно отримують шкоду                                                                                                                                                          | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                                     | Так                                   |
| `advancement`        | Гравець отримує досягнення                                                                                                                                                                                                                         | `rdpl`, `player`, `id`                                                                                                                                                | Ні                                    |
| `container_close`    | Гравець закриває блок контейнера з пакета                                                                                                                                                                                                          | `rdpl`, `pos`, `player`, `container`                                                                                                                                  | Ні                                    |
| `inventory_change`   | Слот інвентаря гравця змінюється. Поки відкрите вікно, наприклад скриня, зміна фіксується, коли воно закривається                                                                                                                                  | `rdpl`, `player`, `slot`, `item`                                                                                                                                      | Ні                                    |
| `server_started`     | Сервер запущено                                                                                                                                                                                                                                    | `rdpl` (верхній світ)                                                                                                                                                 | Ні                                    |
| `server_stopping`    | Сервер ось-ось зупиниться                                                                                                                                                                                                                          | `rdpl` (верхній світ)                                                                                                                                                 | Ні                                    |
| `level_tick`         | Кожні `every` тактів (20), у кожному вимірі                                                                                                                                                                                                        | `rdpl`, `tick`, `dimension`                                                                                                                                           | Ні                                    |
| `block_random_tick`  | Блок отримує випадковий такт                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`                                                                                                                                                | Ні                                    |
| `detector_change`    | Блок пакета з ключем `detector` бачить, як його живлення від червоного каменю вмикається або вимикається. Фільтри: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                       | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                         | Ні                                    |
| `block_fall_start`   | Блок починає падати                                                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `entity`                                                                                                                                      | Ні                                    |
| `block_fall_end`     | Падаючий блок приземляється і ставиться в місці приземлення. Не спрацьовує, коли блок натомість ламається                                                                                                                                          | `rdpl`, `pos`, `state`, `entity`                                                                                                                                      | Ні                                    |
| `block_pick`         | Творчий гравець бере блок середньою кнопкою миші                                                                                                                                                                                                   | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                              | Ні                                    |
| `item_consume`       | Гравець закінчує використовувати предмет, наприклад їсть або п’є                                                                                                                                                                                   | `rdpl`, `player`, `item`, `phase` (`"start"` або `"finish"`)                                                                                                          | Так, на `start`                       |
| `item_craft`         | Гравець бере скрафтлений або виплавлений предмет із сітки крафту чи печі                                                                                                                                                                           | `rdpl`, `player`, `item`, `source` (`"craft"` або `"smelt"`)                                                                                                          | Ні                                    |
| `item_pickup`        | Гравець підбирає предмет, що випав                                                                                                                                                                                                                 | `rdpl`, `player`, `item`, `phase` (`"before"` або `"after"`)                                                                                                          | Так, на `before`                      |
| `item_toss`          | Гравець викидає предмет                                                                                                                                                                                                                            | `rdpl`, `player`, `item`                                                                                                                                              | Так                                   |
| `block_harvest`      | Гравець збирає стиглу культуру правим клацанням, див. Збір врожаю правою кнопкою                                                                                                                                                                   | `rdpl`, `pos`, `state` (культура до збирання), `player`, `fortune`, `replant`                                                                                         | Ні                                    |
| `trade`              | Гравець завершує торгівлю з жителем                                                                                                                                                                                                                | `rdpl`, `entity` (житель), `player`, `item` (що отримав гравець), `bought`, `boughtSecond`, `sold` (стаки предметів угоди)                                            | Ні                                    |
| `weight_tier`        | Вага предметів, які несе гравець, переходить до іншого рівня правила ваги предметів або виходить з усіх рівнів                                                                                                                                     | `rdpl`, `player`, `from`, `to` (номери рівнів, відлічуючи від `0`, `-1` для відсутнього рівня)                                                                        | Ні                                    |
| `structure_place`    | Структура з пакета записується у світ: мапа структури, підземелля або ділянка села. Спрацьовує один раз для кожної структури, у чанку, що містить її початок, і виконується під час генерації світу                                                | `rdpl`, `pos` (початок структури), `id` (ключ структури), `dimension`                                                                                                 | Ні                                    |
| `structure_respawn`  | Структура, що відроджується, скинута (її правило `respawn` спрацювало)                                                                                                                                                                             | `rdpl`, `pos` (початок структури), `id` (ключ структури), `dimension`                                                                                                 | Ні                                    |
| `raid_start`         | Рейд починається, без гравця                                                                                                                                                                                                                       | `rdpl`, `raid` (ідентифікатор рейду), `waves` (скільки в ньому хвиль)                                                                                                 | Ні                                    |
| `raid_wave`          | Хвиля рейду прибуває, без гравця                                                                                                                                                                                                                   | `rdpl`, `raid`, `wave` (хвиля, що прибула), `waves`                                                                                                                   | Ні                                    |
| `raid_end`           | Рейд завершується перемогою або поразкою, без гравця                                                                                                                                                                                               | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` для перемоги)                                                                                                          | Ні                                    |
| `dialog_pick`        | Гравець вибирає відповідь після її `sets`, `runs`, `card` і `loot`, перш ніж розмова перейде до наступного вузла                                                                                                                                   | `rdpl`, `dialog`, `node`, `reply` (номер вибраної відповіді), `text` (текст відповіді)                                                                                | Ні                                    |
| `dialog_end`         | Розмова завершується після того, як виконається її функція `closes`                                                                                                                                                                                | `rdpl`, `dialog`, `node`                                                                                                                                              | Ні                                    |
| `environment_change` | Оточення вмикається або вимикається у вимірі командою чи сезоном. Завантаження збереженого світу цієї події ніколи не запускає                                                                                                                     | `rdpl`, `dimension`, `environment` (перше оточення, що ввімкнулося, або порожньо), `entered` і `left` (списки назв), `pos` (точка спавну виміру)                      | Ні                                    |
| `dice_roll`          | Оголошується кидок `/rdplserver game` або предмета, що має `rolls`, після його правил карток                                                                                                                                                       | `rdpl`, `pos`, `player` (немає для консолі чи командного блоку), `what`, `total`                                                                                      | Ні                                    |
| `key_press`          | Гравець натискає прив’язку пакета, після того як почалося її `runs`. Спершу діє `cooldown` прив’язки, тож натискання в його межах нічого не запускає. Див. Файли прив’язок клавіш                                                                  | `rdpl`, `player`, `keybind` (id прив’язки)                                                                                                                            | Ні                                    |
| `stage_change`       | Гравцеві додається або вилучається стадія командою, скриптом або іншим модом, на тегах стадій пакета або в GameStages, якщо він присутній. Спрацьовує раз на кожну реальну зміну: додавання стадії, яку гравець уже має, не спрацьовує             | `rdpl`, `player`, `stage` (назва стадії), `change` (`"added"` або `"removed"`), `added` (`true` для доданої стадії)                                                   | Ні                                    |
| `air_click`          | Гравець лівою кнопкою клацає в порожнечу: рука махає без блока і без сутності. Спрацьовує лише для основної руки, ніколи коли того ж тіку влучили в сутність або блок, ніколи коли сервер знаходить блок у досяжності гравця, і ніколи для глядача | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                         | Ні                                    |
| `claim_enter`        | Гравець заходить у claim-ділянку                                                                                                                                                                                                                   | `rdpl`, `player`, `claim`                                                                                                                                             | Ні                                    |
| `claim_leave`        | Гравець виходить із claim-ділянки                                                                                                                                                                                                                  | `rdpl`, `player`, `claim`                                                                                                                                             | Ні                                    |
| `claim_denied`       | Claim зупиняє гравця                                                                                                                                                                                                                               | `rdpl`, `player`, `claim`                                                                                                                                             | Ні                                    |
| `zone_denied`        | Правило зони зупиняє гравця. Фільтри: `zone`                                                                                                                                                                                                       | `rdpl`, `player`, `zone`                                                                                                                                              | Ні                                    |
| `item_lock_hit`      | Замок предметів зупиняє гравця. Фільтри: `lock`                                                                                                                                                                                                    | `rdpl`, `player`, `lock`, `item` (заблокований стак)                                                                                                                  | Ні                                    |
| `carry_pickup`       | Гравець піднімає блок, щоб нести його                                                                                                                                                                                                              | `rdpl`, `player`, `item` (блок)                                                                                                                                       | Ні                                    |
| `carry_putdown`      | Гравець ставить блок, який ніс                                                                                                                                                                                                                     | `rdpl`, `player`, `item` (блок)                                                                                                                                       | Ні                                    |
| `soulbound_keep`     | Гравець зберігає предмет із прив’язкою до душі                                                                                                                                                                                                     | `rdpl`, `player`, `slot`, `item`                                                                                                                                      | Ні                                    |
| `sleep_start`        | Гравець намагається використати ліжко, до власних перевірок гри, тож подія спрацьовує і тоді, коли гра потім відмовляє у сні                                                                                                                       | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `sleep_end`          | Гравець прокидається                                                                                                                                                                                                                               | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `first_join`         | Гравець приєднується вперше                                                                                                                                                                                                                        | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `data_change`        | Значення даних змінюється. Фільтри: `data`                                                                                                                                                                                                         | `rdpl`, `player`, `data`                                                                                                                                              | Ні                                    |
| `gate_spent`         | Ворота витрачено. Фільтри: `gate`                                                                                                                                                                                                                  | `rdpl`, `player`, `gate`                                                                                                                                              | Ні                                    |
| `biome_enter`        | Гравець входить у біом                                                                                                                                                                                                                             | `rdpl`, `player`, `biome`                                                                                                                                             | Ні                                    |
| `structure_enter`    | Гравець входить у структуру                                                                                                                                                                                                                        | `rdpl`, `player`, `structure`                                                                                                                                         | Ні                                    |
| `cave_region_enter`  | Гравець входить у печерну область                                                                                                                                                                                                                  | `rdpl`, `player`, `region`                                                                                                                                            | Ні                                    |
| `portway_refused`    | Поїздку порталом відмовлено. Фільтри: `portway`, `network`                                                                                                                                                                                         | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                      | Ні                                    |
| `portway_arrive`     | Гравець прибуває порталом. Фільтри: `portway`, `network`                                                                                                                                                                                           | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                      | Ні                                    |
| `turn_start`         | Хід починається, без гравця. Фільтри: `group`                                                                                                                                                                                                      | `rdpl`, `group`                                                                                                                                                       | Ні                                    |
| `turn_end`           | Хід закінчується, без гравця. Фільтри: `group`                                                                                                                                                                                                     | `rdpl`, `group`                                                                                                                                                       | Ні                                    |
| `season_change`      | Пора року змінюється, без гравця                                                                                                                                                                                                                   | `rdpl`, `season`, `from`, `to`                                                                                                                                        | Ні                                    |
| `craft_denied`       | Гравцеві забороняють крафт                                                                                                                                                                                                                         | `rdpl`, `player`, `rule`, `output`                                                                                                                                    | Ні                                    |

Скрипт, остаточне значення якого — рядок `"cancel"`, скасовує подію скрізь, де таблиця каже, що `"cancel"` працює. `item_consume` і `item_pickup` — виняток: кожна спрацьовує двічі, розрізняючись за `phase`. Запис із `cancel` або `denyCancels` запускається на `start` або `before`, будь-який інший — на `finish` або `after`, тож скрипт, який лише повертає `"cancel"`, цих двох подій не скасовує. Подію, яку вже скасувало правило зони або інший мод, скрипт ніколи не отримує. `entity_despawn` не спрацьовує для вбивств, вивантаження чанків чи `/kill`, а також коли Peaceful прибирає моба.

Кожна подія, що має ключі фільтрів, читає `dimension`, `biomes`, `caveRegions`, `structure`, `season` і `claim`, а також `team` і `rank`, коли може бути залучено гравця або сутність. Є два винятки:

- `level_tick`, `environment_change` і `season_change` читають лише `dimension` і `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` і події `pack:` не читають нічого.

Новіші види читають лише деякі ключі фільтра:

- `player_tick`, `dimension_change`, `chat` і `inventory_change` читають `dimension`, `item`, `biomes` і `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join` і `craft_denied` читають `dimension`, `entity`, `item`, `rank`, `biomes` і `caveRegions`.
- `gate_spent` читає `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` і `gate`. `zone_denied` читає те саме з `zone`, `item_lock_hit` з `lock`, `data_change` з `data`, а `portway_refused` і `portway_arrive` з `portway` і `network`.
- `turn_start` і `turn_end` читають `dimension` і `group`; `season_change` читає `dimension` і `season`.
- `loot_roll` читає `dimension`, `entity`, `table` і `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` і `entity_despawn` читають кожен ключ.
- `block_click` читає `dimension`, `block`, `item`, `biomes`, `caveRegions` і `button`.
- `block_random_tick`, `block_fall_start` і `block_fall_end` читають `dimension`, `block`, `biomes` і `caveRegions`; `block_pick` читає `dimension`, `block`, `item` і `biomes`.
- `bell_ring` читає `dimension` і `block`.
- `entity_tick` і `explosion` читають `dimension`, `entity`, `biomes` і `caveRegions`; `projectile_hit` читає `dimension`, `entity` і `biomes`, де `entity` називає снаряд.
- `structure_place`, `structure_respawn` і `firework_burst` читають `dimension`, `biomes` і `caveRegions`; `environment_change` і `level_tick` читають `dimension`.
- `raid_start`, `raid_wave` і `raid_end` читають `dimension` і `raid`.
- `gate_open`, `gate_unlock` і `gate_refused` читають `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` і `gate`. `portal_lit` і `portal_travel` читають те саме з `portal`, `portway_activate` і `portway_travel` з `portway`, а `container_open` з `container`. `container_close` читає лише `container`.
- `board_move` і `board_end` читають `dimension` і `game`; `command_run` читає `dimension` і `command`; `advancement` читає `dimension` і `advancement`.
- `mod_event` читає `dimension` і `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` і події скриптів, які пак називає сам, не читають жодного ключа фільтра.
- `key_press` читає `dimension` і `keybind`.
- `stage_change` читає `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` і `change`.
- `air_click` читає `dimension`, `item`, `biomes` і `caveRegions`.

`rank` приймає ключ визначення рангу або список ключів і відповідає, коли сутність події має один із цих рангів. Ключ без простору імен бере простір імен файлу пакета, де стоїть фільтр. Події, чия сутність не має рангу, ніколи не відповідають фільтру з `rank`. `rdpl.rank(entity)` дає скрипту той самий ключ як текст, або порожній рядок для сутності без рангу.

Якщо у фільтрі є ключ, якого подія не читає, запис пропускається, а журнал пише `the <event> event does not read the filter key '<key>', skipping the entry`.

Примітки щодо ключів фільтра і часу:

- `entity` приймає ідентифікатори, види `#monster`, `#creature`, `#ambient` і `#water_creature`, а також теги типів сутностей із простором імен, наприклад `#minecraft:skeletons`.
- У `loot_drop` `entity` — це моб, що помер, а `item` — те, що тримає його вбивця. У `entity_travel` `entity` — мандрівник.
- `loot_roll` спрацьовує один раз на кожен кидок таблиці здобичі, після того як зникли здобич вимкнених предметів і записи, які прибирає видалення здобичі. Він спрацьовує для кожної таблиці, кинутої через виклик таблиць здобичі гри, зокрема таблиці смерті моба, тож смерть моба запускає і `loot_drop`, і `loot_roll`. `entity` — це моб, якому належить таблиця, а для скрині він порожній. `player` — гравець, який убив моба або відкрив скриню, і він порожній, коли кидок не спричинив жоден гравець. `pos` — позиція моба, інакше гравця, інакше нульова точка світу.
- `table` і `targetType` приймають одне значення або список. `table` збігається з повним id (`shrine:chests/vault`) або з id без простору імен (`chests/vault`).
- Скрипт `loot_roll` не запускається знову для кидка, який спричинили його власні команди.
- `player_tick` і `server_tick` запускаються кожні 20 тактів, якщо `every` не каже інакше.
- Скасований `projectile_hit` залишає снаряд летіти далі: він не видаляється, не завдає шкоди і не застрягає. Правило спрацьовує по одному разу для кожної сутності чи блоку, через які пролітає снаряд, а пізніші тіки всередині тієї самої цілі скасовуються без повторного запуску. Товста стіна спрацьовує по одному разу для кожного блоку, який перетинає снаряд.
- `server_tick` запускається один раз на інтервал для всього сервера, за годинником верхнього світу, і не має гравця.
- `detector_change` спрацьовує в кінці тіку світу, після того як стан `powered` блока змінився. `state` — це стан детектора після перемикання, а `powered` — нове значення. Він не має гравця і не може бути скасований, тож картка або діалог у `runs` потребує `runsFor` зі значенням `everyone`, `dimension` або `claim`. Детектор, поставлений поруч із живленням, не спрацьовує на живлення, яке в нього вже було.

Скрипт нового виду (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`), що завершується з помилкою або працює довше за ліміт часу, вимикається до наступного перезавантаження, і журнал каже `Script <name> is turned off until the next reload`. Скрипти старіших видів продовжують працювати.

У скрипті `loot_drop` `drops` — це список того, що випадає з моба:

- `drops.size()` повертає кількість стаків.
- `drops.stack(index)` повертає стак предметів за індексом.
- `drops.remove(index)` видаляє стак за цим індексом.
- `drops.clear()` видаляє всі стаки.
- `drops.add(item, count)` додає стак, що з’являється там, де загинув моб.

Скрипт може додати не більше 32 стаків за одну смерть. Якщо додати більше, скрипт зупиняється з повідомленням `A loot_drop script can add at most 32 stacks`, а невідомий предмет або кількість менша за 1 зупиняють його з `Unknown item`, як і будь-яка помилка скрипта.

`drops` у `loot_roll` — це список предметів, які видала таблиця, і він має ті самі методи. Ліміт у 32 стаки діє на кожен розіграш таблиці, а помилка має вигляд `A loot_roll script can add at most 32 stacks`.

`targetType` — це `chest`, `block`, `entity`, `fishing`, `gift`, `barter` або `archaeology`, узяте з початку шляху кинутої таблиці. Таблиця з іншим шляхом має тип `other`.

`mod_event` дозволяє скрипту слухати подію іншого мода або подію самої гри за назвою її класу. Помістіть повну назву класу в `class`. RDPL записує проблему в журнал і ігнорує запис у таких випадках:

- `class` відсутній: `a mod_event needs a class`
- такого класу немає: `the class <name> was not found`
- клас не є класом події, на яку можна підписатися: `the class <name> is not a Forge event`
- `bus` називає невідому шину: `the bus <bus> is not known, use one of forge, ignoring it`.
- Клас абстрактний, а `subclasses` не `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Кожна подія, яку може почути скрипт, публікується на шині `forge`. Клас, що публікується на шині модів (той, що реалізує `IModBusEvent`, як-от `ModConfigEvent$Loading`), спрацьовує під час завантаження гри, до читання пакетів, тож журнал попереджає `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Кожен збережений запис записує в журнал рядок `mod_event hears <name> on the forge bus`, тож журнал показує, кого слухає кожен запис.

Рахується лише цей точний клас, якщо `subclasses` не `true`. З ним подія будь-якого класу, що успадковує `class`, також запускає скрипт, а рядок у лозі закінчується на `, and every event that extends it`.

Скрипт виконується лише в потоці сервера, у світі сутності або світі події, або в верхньому світі, коли в події немає ні того, ні іншого. Подія того самого класу, яку викликав сам скрипт, його повторно не запускає.

Скрипт отримує `rdpl`, `event` (об’єкт події) і `player` (гравця, якого стосується подія, або `null`). `every` та інші ключі працюють так само, як для будь-якої події. Результат `"cancel"` скасовує подію, якщо її можна скасувати.

#### Хуки поза шиною завантажувача

Деякі моди ведуть власну шину подій і ніколи не публікують у Forge. Запис `mod_event` з `hook` замість `class` реєструє один слухач на цій шині, через метод, який мод для цього пропонує, і запускає скрипт щоразу, коли мод викликає слухач.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Ключ     | Обов’язковий | Значення | Що робить                                                                                                                                                     |
| -------- | ------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | так          | текст    | Повна назва класу, що містить метод, або класу, що містить `field`                                                                                            |
| `field`  | ні           | текст    | Статичне поле `class`, значення якого є об’єктом, для якого викликається метод. Залиште порожнім, коли метод статичний                                        |
| `method` | так          | текст    | Метод, що приймає слухач. Він має приймати рівно один параметр, і цей параметр має бути інтерфейсом. Назвіть одне з кількох перевантажень як `register(Type)` |

Запис має `hook` або `class`, ніколи обидва, і `hook` читається лише для `mod_event`. `every`, `filter` з `dimension` і `rank` та інші ключі працюють так само, як для будь-якого `mod_event`. Скрипт отримує `args`, список аргументів, які мод передав слухачу, і `rdpl`. Він також отримує `player`, якщо один з аргументів є гравцем. Результат `"cancel"` повертається моду, лише якщо метод слухача повертає логічне значення.

Коли мод викликає слухач у потоці сервера, скрипт запускається одразу. Виклик з головного потоку клієнта відкидається. Виклик із будь-якого іншого потоку, поки сервер працює, потрапляє в чергу на 256 викликів, яку запускає наступний такт сервера, а мод одразу отримує нульове значення. Коли черга заповнена, нові виклики відкидаються. Коли сервер не працює, виклик відкидається.

Клас, що ще не завантажений, або поле, яке до старту сервера ще не має значення, не є помилкою: запис чекає і пробується ще раз після старту сервера. Під час перезавантаження після старту сервера той самий випадок відхиляється одразу. Перезавантаження не реєструє другий слухач для хука, який уже має один.

| Випадок                                     | Рядок                                                                                                          |
| ------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| Не готовий до старту сервера                | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                        |
| Слухач зареєстровано, лише перший раз       | `<id>: mod_event hook registered one listener through <key>`                                                   |
| Запис завантажено, при кожному завантаженні | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                   |
| Клас відсутній                              | `<id>: hook class <class> was not found, ignoring it`                                                          |
| Поле відсутнє                               | `<id>: hook field <field> was not found in <class>, ignoring it`                                               |
| Поле не читається                           | `<id>: hook field <field> could not be read: <error>, ignoring it`                                             |
| Поле порожнє                                | `<id>: hook field <field> of <class> has no value, ignoring it`                                                |
| Метод відсутній                             | `<id>: hook method <method> was not found in <class>, ignoring it`                                             |
| Кілька перевантажень                        | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`             |
| Не статичний, без поля                      | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                            |
| Неправильна кількість параметрів            | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                        |
| Параметр не є інтерфейсом                   | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                    |
| Виклик мода не вдався                       | `<id>: the mod_event hook call <key> failed: <error>`                                                          |
| `hook` на іншому виді події                 | `<id>: hook is only read for a mod_event, ignoring the entry`                                                  |
| `hook` і `class` разом                      | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                             |
| Відсутні `class` або `method`               | `<id>: a hook needs a class and a method, ignoring it`                                                         |
| Черга заповнена                             | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, один раз на сплеск |

У цих рядках `<id>` це простір імен пакета і файл запису, а `<key>` це клас, поле, якщо воно є, і метод, записані як `class.field#method`, наприклад `mymod.api.MyBus.INSTANCE#register`.

#### Повідомлення від клієнта

Клієнтський скрипт надсилає серверу повідомлення через `rdpl.send(name, values)`, а запис події скрипта з іменем `pack:<name>` і `"from": "client"` його отримує. Сервер слухає лише те, що приймає запис.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

На клієнті `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` надсилає його. Назва має вигляд `<namespace>:<path>` малими літерами, а `event` запису це `pack:` і ця назва.

| Ключ      | Обов’язковий    | Значення              | За замовчуванням | Що робить                                                                                                                                                                                                                                                                                                                                                                                             |
| --------- | --------------- | --------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | ні              | `server` або `client` | `server`         | `client` робить так, що запис чує повідомлення лише від клієнтів: подія `pack:`, яку випромінює серверний скрипт, до нього не доходить. Читається лише для події `pack:`. Будь-яке інше значення записується в журнал, а запис ігнорується                                                                                                                                                            |
| `accepts` | `from` `client` | об’єкт                | немає            | Значення, які може містити повідомлення, одне правило на ім’я. Список — це допустимі тексти або числа. `{ "min": 1, "max": 5 }` — число в цьому діапазоні. `{ "length": 40 }` — текст щонайбільше з такою кількістю символів. Кожне назване значення має бути присутнім, а будь-яке інше значення відкидає все повідомлення. Читається лише для запису з `from` `client`, без нього запис ігнорується |
| `every`   | ні              | ціле число тіків      | `1`              | Для запису з `from` `client` — найменший час між двома повідомленнями цього імені від одного гравця. Повідомлення раніше за цей час відкидається, і нічого не записується в журнал                                                                                                                                                                                                                    |

Скрипт запису виконується на сервері для гравця, що надіслав повідомлення. Він отримує `rdpl`, `player`, `pos` (блок, у якому стоїть гравець) і `message`, об’єкт із перевіреними значеннями. Вони ніколи не розгортаються в інші імена, тож клієнт не може перезаписати `rdpl` чи `player`. `runs`, `when`, `cancel` і `deny` запису працюють так само, як для будь-якого запису.

Повідомлення містить плоский об’єкт із текстом, числами та `true` або `false`, щонайбільше 2048 байтів JSON, під іменем щонайбільше 96 символів. `rdpl.send` відхиляє погане ім’я, вкладене значення або надто великий текст як помилку скрипта і нічого не надсилає. Сервер відкидає повідомлення без відповідного запису, те, що не проходить правила `accepts`, або пошкоджене чи завелике. Відкидання записується в журнал один раз на ім’я та причину до наступного перезавантаження:

`Client message '<name>' from <player> dropped: <reason>`

де причина це `no entry`, `not accepted` або `malformed`. Запис із невідомим `from`, `from` `client` без `accepts` або з іменем, що не є `pack:`, чи `accepts` у записі, який не є `from` `client`, записується в журнал і ігнорується. Погане правило в `accepts` теж ігнорує запис.

### Файли прив’язок клавіш

`data/<namespace>/keybinds/*.json` (клієнт RDPL)

Назву файлу вибираєте ви, читається лише тека, а кілька файлів складаються разом. Кожен файл оголошує одну клавішу. Клієнт додає її на екран керування під її `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Коли гравець натискає клавішу, клієнт надсилає серверу лише id прив’язки. Сервер тоді запускає `runs` для цього гравця, якщо воно є, і спрацьовує будь-який запис скрипта `key_press` для цієї прив’язки. Обидва чекають `cooldown`, що рахується в тактах і перевіряється на клієнті та на сервері. Клієнт може лише сказати, яку оголошену клавішу натиснуто, тож прив’язка не потребує клієнтського скрипта і списку допустимих значень.

Id прив’язки це її простір імен і назва файлу без `.json`, наприклад `mypack:board`. Запис `key_press` називає її ключем фільтра `keybind`.

`command` дає ванільним клієнтам ту саму дію через команду пакета: її виконання робить те саме, що натискання, з тією самою перезарядкою, тією самою функцією і тим самим записом `key_press`. Команда з’являється після `/reload` або перезапуску гри, але не після самого `/rdplserver reload`.

Прив’язка є функцією клієнта RDPL, як і текстура, тож ванільний клієнт клавіші не отримує. Файл прив’язки, доданий або вилучений, поки гра працює, потребує перезапуску.

| Ключ       | Потрібно | Значення      | Типово | Що робить                                                                                                                                                                                                                                      |
| ---------- | -------- | ------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | так      | назва клавіші | немає  | Ванільна назва клавіші, наприклад `key.keyboard.g` або `key.mouse.left`; кнопки миші теж працюють. Невідома назва записується в журнал, і клавіша не реєструється                                                                              |
| `name`     | так      | текст         | немає  | Підпис на екрані керування. Мовний ключ, наприклад `key.mypack.board`, там перекладається, а звичайний текст показується як написано. Назва з двокрапкою або та, яку вже використовує інша прив’язка, записується в журнал, і файл ігнорується |
| `category` | ні       | текст         | `RDPL` | Група, під якою клавіша стоїть на екрані керування                                                                                                                                                                                             |
| `runs`     | ні       | текст         | немає  | Запускається для гравця під час натискання, у тих формах, що приймає `runs` події скрипта: функція, `card:<id>`, `dialog:<id>` або `command:<line>`                                                                                            |
| `cooldown` | ні       | цілі такти    | `0`    | Найменший час між двома натисканнями цієї клавіші. Значення менше за `0` вважається як `0`                                                                                                                                                     |
| `command`  | ні       | назва малими  | немає  | Команда пакета з цією назвою, зі строчних літер, цифр і підкреслень. Потребує `runs`, що є функцією. Інакше команда записується в журнал і відкидається, а прив’язка працює далі                                                               |
| `when`     | ні       | об’єкт        | немає  | Умови, які приймає кожен інший файл, як `when` діалогу, що перевіряються на клієнті до надсилання натискання. Також приймає `script` або `scriptFile` з істинним результатом                                                                   |
| `requires` | ні       | список рядків | немає  | Ідентифікатори модів, простори імен пакетів або опції `config:`, які мають бути присутні, як у будь-якому визначенні                                                                                                                           |

Файл без `key` або без `name` записується в журнал і ігнорується.

`when` або `script`, що повертає хибний результат, перевіряються на клієнті до надсилання натискання, і невиконана умова не надсилає нічого. `when` з ключем, який працює лише на сервері, робить увесь файл ігнорованим. Перезавантаження зі зміненою типовою клавішею або категорією зберігає власне переназначення гравця. Перейменована або видалена прив’язка клавіші лишається в списку, але нічого не робить до перезапуску. Дубльований `name` відхиляється з помилкою.

### Файли назв модів

`<namespace>/mod_names/*.json` (клієнт RDPL)

Ім’я файла обираєте ви самі, читається лише тека, і кілька файлів накладаються одне на одного. Кожен файл перейменовує один завантажений мод: його запис у списку модів Forge і рядок назви моду, який JEI і HWYLA показують у підказках предметів, що читає ту саму назву.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Ключ          | Обов’язково  | Значення      | Типове значення | Що робить                                                                                                                 |
| ------------- | ------------ | ------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `mod`         | так          | id моду       | немає           | Мод, який перейменовується. Файл без `mod` записується в журнал і ігнорується                                             |
| `name`        | один із двох | текст         | немає           | Нова назва моду                                                                                                           |
| `description` | один із двох | текст         | немає           | Новий опис моду в списку модів                                                                                            |
| `requires`    | ні           | список рядків | немає           | Ідентифікатори модів, простори назв пакета або параметри `config:`, які мають бути присутніми, як у будь-якому визначенні |

Файл має мати принаймні один із ключів `name` і `description`. Мод, що не завантажений, пропускається з рядком у журналі, а коли два файли називають той самий мод, пізніший замінює попередній. Файли назв модів — функція клієнта RDPL, тож вони вимкнені, коли опція `vanillaClients` у конфізі сервера увімкнена.

### Файли HUD

`data/<namespace>/hud/*.json` (клієнт RDPL)

Назву файлу вибираєте ви, читається лише тека, а кілька файлів складаються. Кожен файл малює один рядок частин на екрані HUD. Клієнт малює його з синхронізованих значень, які надсилає сервер, тож серверний скрипт, що задає синхронізоване значення, рухає смугу. Клієнтський скрипт для цього не запускається, якщо тільки частина не має типу `script`, див. [Скрипти HUD](#скрипти-hud).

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

Частини стоять в одному рядку зліва направо з невеликим проміжком між ними. `line` не займає місця в рядку. Ключі `x` і `y` кожної частини зсувають її з місця. `offset` файлу зсуває весь рядок від його прив’язки. Частина, яка не придатна, записується в журнал і пропускається, а файл без жодної придатної частини записується в журнал і ігнорується.

У `value` і `max` `{name}`, що є всім значенням, читає синхронізоване число з цією назвою. У `text` `{name}` замінюється синхронізованим значенням, а `{name|fallback}` показує запасний текст, поки значення не задано.

Ці значення вбудовані, і частина читає їх за назвою в `value`, `max` і `text`, як синхронізоване значення. Перевірки `show` файлу їх не бачать:

| Назва           | Значення                                                                                                                 |
| --------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `weight`        | Вага, яку несе гравець за правилом ваги предметів, так, як її рахує смужка ваги                                          |
| `weight_max`    | Ліміт ваги гравця, з урахуванням бонусів                                                                                 |
| `season`        | Назва поточної пори року, як текст                                                                                       |
| `day`           | Номер дня світу                                                                                                          |
| `hunger`        | Рівень їжі гравця, від 0 до 20                                                                                           |
| `screen_width`  | Ширина екрана в пікселях масштабу GUI                                                                                    |
| `screen_height` | Висота екрана в пікселях масштабу GUI                                                                                    |
| `mouse_x`       | Горизонтальне положення миші в пікселях масштабу GUI. Коли жоден екран не відкрито, миша читає центр екрана              |
| `mouse_y`       | Вертикальне положення миші в пікселях масштабу GUI, рахуючи згори. Коли жоден екран не відкрито, миша читає центр екрана |

Синхронізоване значення з тією самою назвою ніколи не проявляється: вбудоване перемагає.

Ключі файлу:

| Ключ       | Потрібно | Значення                                                                                              | Типово     | Що робить                                                                                       |
| ---------- | -------- | ----------------------------------------------------------------------------------------------------- | ---------- | ----------------------------------------------------------------------------------------------- |
| `requires` | ні       | список рядків                                                                                         | немає      | Ідентифікатори модів, простори імен або опції `config:`, які мають бути присутні                |
| `anchor`   | ні       | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` або `bottom_right` | `top_left` | Де на екрані стоїть рядок. Інше значення записується в журнал, і файл ігнорується               |
| `offset`   | ні       | `[x, y]`, два цілі числа                                                                              | `[0, 0]`   | Зсуває рядок від прив’язки, у пікселях. Інша кількість записується в журнал, і файл ігнорується |
| `show`     | ні       | об’єкт                                                                                                | завжди     | Коли рядок показується, за ключами показу нижче                                                 |
| `parts`    | так      | список об’єктів                                                                                       | немає      | Частини, що малюються зліва направо. Ключі частин нижче                                         |

Ключі показу. Без `show` рядок завжди видно, і кожен ключ перевіряється, коли рядок малюється:

| Ключ       | Потрібно | Значення                             | Типово    | Що робить                                                                                                                                                                         |
| ---------- | -------- | ------------------------------------ | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | ні       | назва синхронізованого значення      | немає     | Синхронізоване значення, яке перевіряють ключі нижче. Без `synced` вони нічого не перевіряють                                                                                     |
| `is`       | ні       | текст, число або true/false          | немає     | З `synced`: значення має дорівнювати цьому                                                                                                                                        |
| `isNot`    | ні       | текст, число або true/false          | немає     | З `synced`: значення не має дорівнювати цьому                                                                                                                                     |
| `atLeast`  | ні       | число                                | немає     | З `synced`: значення має бути числом, що дорівнює або вище за це                                                                                                                  |
| `atMost`   | ні       | число                                | немає     | З `synced`: значення має бути числом, що дорівнює або нижче за це                                                                                                                 |
| `above`    | ні       | число                                | немає     | З `synced`: значення має бути числом, строго вищим за це                                                                                                                          |
| `below`    | ні       | число                                | немає     | З `synced`: значення має бути числом, строго нижчим за це                                                                                                                         |
| `set`      | ні       | логічне значення                     | `true`    | З `synced`: `true` потребує, щоб значення було задане, у тому числі типовим. `false` показує рядок лише тоді, коли значення не задане                                             |
| `data`     | ні       | одна перевірка або список їх         | немає     | Перевірки, як у розділі синхронізованих даних; кожна має виконуватися                                                                                                             |
| `stage`    | ні       | назва стадії або список              | немає     | Показується лише тоді, коли клієнт має кожну з цих стадій                                                                                                                         |
| `notStage` | ні       | назва стадії або список              | немає     | Ховається, поки клієнт має будь-яку з цих стадій                                                                                                                                  |
| `holds`    | ні       | id предмета, тег `#` або `*`         | немає     | Показується лише тоді, коли в головній або другій руці є відповідний предмет                                                                                                      |
| `screen`   | ні       | `none`, `any` або назва класу екрана | будь-який | `none` показує лише за відсутності відкритого екрана, `any` лише коли якийсь відкритий. Назва класу, наприклад `InventoryScreen`, відповідає цьому екрану без урахування регістру |
| `when`     | ні       | об’єкт                               | немає     | Умови, як у [клієнтських подіях](#клієнтські-події). Ключ, який працює лише на сервері, записує одну помилку й ігнорується, а інші ключі все одно враховуються                    |

Ключі частин. Кожна частина має `type` (обов’язковий), `x`, `y` (цілі числа, типово `0`) і `alpha` (від 0 до 1, типово `1`):

| Ключ        | Де використовується                | Значення                                                                    | Типово                                                             | Що робить                                                                                                                                           |
| ----------- | ---------------------------------- | --------------------------------------------------------------------------- | ------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | кожна частина                      | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` або `script` | немає                                                              | Яку частину малювати. Інше значення записується в журнал, і частина пропускається. Частина `script` також приймає `script` або `scriptFile`         |
| `text`      | `text`                             | текст з `{name}` або `{name\|fallback}`                                     | порожньо                                                           | Текст, що малюється. Його ширина міряється за текстом                                                                                               |
| `texture`   | `icon` обов’язково, `rectangle` ні | шлях до текстури, `namespace:path`                                          | немає                                                              | Зображення, що малюється. Іконка без текстури записується в журнал і пропускається. Прямокутник із текстурою малює зображення замість свого кольору |
| `item`      | `item` обов’язково                 | id предмета                                                                 | немає                                                              | Предмет, що малюється. Частина без предмета записується в журнал і пропускається                                                                    |
| `value`     | `bar`                              | число або `{name}` для синхронізованого числа                               | `0`                                                                | Наскільки заповнена смуга щодо `max`                                                                                                                |
| `max`       | `bar`                              | число або `{name}` для синхронізованого числа                               | `100`                                                              | Значення, яке заповнює смугу                                                                                                                        |
| `color`     | `bar`, `rectangle`, `line`         | шістнадцятковий колір                                                       | `#FFFFFF`                                                          | Заповнення смуги, колір прямокутника або лінії                                                                                                      |
| `back`      | `bar`                              | шістнадцятковий колір                                                       | `#000000`                                                          | Фон за смугою                                                                                                                                       |
| `from`      | `gradient`                         | шістнадцятковий колір                                                       | `#FFFFFF`                                                          | Початковий колір градієнта                                                                                                                          |
| `to`        | `gradient`; `line` обов’язково     | шістнадцятковий колір для градієнта; `[x, y]` для лінії                     | `#000000` для градієнта                                            | Для лінії кінцева точка відносно місця частини                                                                                                      |
| `direction` | `gradient`                         | `vertical` або `horizontal`                                                 | `vertical`                                                         | Напрямок градієнта. Інше значення читається як `vertical`                                                                                           |
| `width`     | кожна частина, крім тексту         | ціле число пікселів                                                         | смуга `80`; іконка, предмет, прямокутник, градієнт `16`; лінія `1` | Ширина частини                                                                                                                                      |
| `height`    | кожна частина, крім тексту і лінії | ціле число пікселів                                                         | смуга `8`; інші `16`                                               | Висота частини                                                                                                                                      |

Шістнадцятковий колір записується так само, як будь-де в визначенні, з `#` або без нього.

### Клієнтські події

`data/<namespace>/scripts/client/*.json` (клієнт RDPL)

Назву файлу вибираєте ви, читається лише тека, а кілька файлів складаються. Клієнтська подія виконується на клієнті. Кожен запис називає вид події і принаймні одну дію: показати або сховати елементи HUD, відтворити звук, додати рядок налагодження, встановити колір підсвітки блока або запустити скрипт. Запис без жодної з них записується в журнал і ігнорується. Клієнтська подія не має `runs` чи `cooldown` і сама нічого не надсилає серверу; для натискання використовуйте прив’язку клавіші, а для повідомлення `rdpl.send` скрипта.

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

| Вид               | Спрацьовує                                                                                                                                 |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `client_start`    | Один раз, на першому клієнтському такті після запуску гри. Гравця немає, тож запис із `when` ніколи не запускається                        |
| `client_login`    | Щоразу, коли клієнт приєднується до світу                                                                                                  |
| `client_logout`   | Коли клієнт виходить зі світу. Гравця немає, тож запис із `when` ніколи не запускається                                                    |
| `client_tick`     | Кожні `every` клієнтських тактів, для гравця. `every` типово `20` і має бути не менше `1`                                                  |
| `debug_text`      | Щоразу, коли будується екран F3, поки показано налагоджувальну інформацію. Його `line` додається ліворуч, або праворуч, якщо задано `side` |
| `block_highlight` | Щоразу, коли ось-ось буде намальовано контур блока. Запис малює рамку кольором `color` із прозорістю `alpha` замість ванільного контуру    |
| `tooltip`         | Щоразу, коли будується підказка предмета, після рядків підказки самого пака. Запускається лише його скрипт                                 |
| `screen_open`     | Перед відкриттям екрана, ніколи під час закриття. `"cancel"` не дає екрану відкритися                                                      |
| `key_press`       | Коли сервер отримує натискання клавіші з файла прив’язок. Запис називає прив’язку в `key`                                                  |
| `client_event`    | Коли на клієнті публікується подія Forge класу з `class`, поки є гравець                                                                   |

`hud_draw` не є окремим видом: це частина типу `script` у файлі HUD, див. [Скрипти HUD](#скрипти-hud). `screen_close` відхиляється під час завантаження з повідомленням `not available on this version yet`.

Клієнтська подія приймає `filter` з `dimension`. Подія `tooltip` додає `item` і `food`, а `block_highlight` додає `block`, `item` і `food`. `every` рахує лише для `client_tick`; для будь-якого іншого виду його записують у журнал і ігнорують.

Ключі клієнтської події:

| Ключ         | Потрібно                   | Значення                                        | Типово    | Що робить                                                                                                                          |
| ------------ | -------------------------- | ----------------------------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ні                         | список рядків                                   | немає     | Ідентифікатори модів, простори імен або опції `config:`, які мають бути присутні                                                   |
| `event`      | так                        | один із видів вище                              | немає     | Вид події. Невідомий або відсутній вид записується в журнал, а запис ігнорується                                                   |
| `every`      | ні                         | цілі такти, не менше 1                          | `20`      | Клієнтські такти між запусками, лише для `client_tick`                                                                             |
| `filter`     | ні                         | об’єкт                                          | усі       | Ключі фільтра вище                                                                                                                 |
| `when`       | ні                         | об’єкт                                          | немає     | Умови, які клієнт може перевірити. Ключ, який клієнт не може прочитати, відхиляє запис, а журнал називає ключ (див. нижче)         |
| `show`       | ні                         | список id файлів HUD                            | немає     | Знову показує ці елементи HUD, наприклад `mypack:mana`                                                                             |
| `hide`       | ні                         | список id файлів HUD                            | немає     | Ховає ці елементи HUD, доки не спрацює `show` для того самого id                                                                   |
| `sound`      | ні                         | id звукової події                               | немає     | Програє цей звук у категорії UI, без позиції. Незареєстрований id записується в журнал раз і нічого не грає                        |
| `volume`     | ні                         | число                                           | `1.0`     | Гучність звуку                                                                                                                     |
| `pitch`      | ні                         | число                                           | `1.0`     | Висота звуку                                                                                                                       |
| `line`       | `debug_text` обов’язково   | текст з `{name}`                                | немає     | Рядок F3, що додається. Дозволено лише для `debug_text`, і там він обов’язковий                                                    |
| `side`       | ні                         | `left` або `right`                              | `left`    | Яка колонка F3 отримує рядок. Лише для `debug_text`                                                                                |
| `color`      | ні                         | шістнадцятковий колір                           | `#000000` | Колір рамки. Лише для `block_highlight`                                                                                            |
| `alpha`      | ні                         | число від 0 до 1                                | `0.4`     | Рівень прозорості рамки. Лише для `block_highlight`                                                                                |
| `script`     | ні                         | текст                                           | немає     | Вбудований JavaScript для запуску, див. [Клієнтські скрипти](#клієнтські-скрипти). Не разом із `scriptFile`                        |
| `scriptFile` | ні                         | шлях                                            | немає     | Шлях у теці `scripts/` того самого простору імен, що закінчується на `.js`                                                         |
| `key`        | `key_press` обов’язково    | id прив’язки                                    | немає     | Прив’язка, яку слухає запис, наприклад `mypack:board`. Лише для `key_press`                                                        |
| `class`      | `client_event` обов’язково | текст                                           | немає     | Повна назва класу події, яку слухати, як у `mod_event`. Лише для `client_event`                                                    |
| `priority`   | ні                         | `highest`, `high`, `normal`, `low` або `lowest` | `low`     | Пріоритет, з яким подія слухається. Лише для `client_event`                                                                        |
| `bus`        | ні                         | `forge`                                         | `forge`   | Шина, на якій публікується клас. Приймається лише `forge`, інша записується в журнал, і запис ігнорується. Лише для `client_event` |
| `subclasses` | ні                         | логічне значення                                | `false`   | `true` також запускає запис для кожної події класу, що розширює `class`. Лише для `client_event`                                   |

Клієнт може перевіряти biomes, dimension, ключі годинника, season, environments, advancement, gameMode, worn, holds, data, теги стадій, team, notTeam, anyTeam і dietAtLeast. Він не може перевіряти structures, caveRegions, gate, portway, network, via, а також objective з scoreAtLeast, luckAtLeast або luckAtMost; запис, що використовує будь-який із них, пропускається з помилкою. Такий запис записується в журнал як `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Решту ключів `when` використовуйте так само, як на сервері. `when` зі `script` також відхиляється: `a client event cannot use a when script, ignoring the entry`.

#### Клієнтські скрипти

Клієнтський запис із `script` або `scriptFile` запускає його в потоці клієнта щоразу, коли спрацьовує подія, після того як пройдуть `filter` і `when` запису. Скрипт отримує клієнтський [об’єкт rdpl](#клієнтський-обєкт-rdpl), `player` (також `null`, де це зазначено) і значення свого виду:

| Вид                                                            | Скрипт також отримує                                                                                                                                         | Результат `"cancel"`                                                   |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Нічого більше. `client_start` і `client_logout` не мають гравця, тому `player` є `null`                                                                      | Пропускає власні `show`, `hide` і `sound` запису                       |
| `tooltip`                                                      | `item` (стек), `lines` (рядки підказки у вигляді списку, який скрипт змінює на місці), `advanced` (true, якщо натиснуто F3+H). `filter.item` вибирає предмет | Нічого                                                                 |
| `screen_open`                                                  | `screen` (проста назва класу нового екрана, наприклад `InventoryScreen`) і `title` (текст, який повертає `getTitle()` екрана, може бути порожнім)            | Екран не відкривається, і пізніші записи не запускаються               |
| `key_press`                                                    | `key` (id прив’язки)                                                                                                                                         | Пропускає власні `show`, `hide` і `sound` запису                       |
| `debug_text`                                                   | `left` і `right`, списки рядків, які пак додає до колонок F3. Вони містять лише власні рядки пака, рядки `line` першими, також під BetterF3                  | Нічого                                                                 |
| `block_highlight`                                              | `pos` і `state` блока, на який дивляться                                                                                                                     | Ховає рамку. Без цього рамка, яку запис малював би все одно, лишається |
| `client_event`                                                 | `event`, об’єкт події. Запис пропускається, поки немає гравця                                                                                                | Скасовує подію, якщо її можна скасувати                                |

Скрипт запису з `show`, `hide` або `sound` запускається першим, і ці дії виконуються далі, якщо він не повернув `"cancel"`.

#### Скрипти HUD

Частина файла HUD типу `script` малюється кодом. `show` рядка і далі вирішує, чи її малювати, а частина `script` не займає місця в рядку.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Частина `script` приймає `script` або `scriptFile`. Запис `hud_draw` у `scripts/client` відхиляється під час завантаження. Скрипт отримує `width` і `height` (розмір екрана) і `draw`, який працює лише під час цього запуску, а після нього є помилкою скрипта:

| Виклик                                                   | Що малює                                                           |
| -------------------------------------------------------- | ------------------------------------------------------------------ |
| `draw.text(text, x, y, color)`                           | Текст у тому місці, шістнадцятковим кольором                       |
| `draw.bar(x, y, width, height, value, max, color, back)` | Смуга, заповнена `value` із `max` кольором `color`, на фоні `back` |
| `draw.icon(texture, x, y, width, height)`                | Зображення за шляхом текстури, `namespace:path`                    |
| `draw.item(item, x, y)`                                  | Предмет з цим id, 16 пікселів                                      |
| `draw.rect(x, y, width, height, color, alpha)`           | Заповнений прямокутник, з `alpha` від 0 до 1                       |

Виклики йдуть по порядку, тож пізніший малює поверх попереднього. `x` і `y` — пікселі від верхнього лівого кута екрана, а не від `anchor` файла.

### Скрипти реєстрів

`data/<namespace>/scripts/registries/*.json`

Назву файлу ви обираєте самі: RDPL читає кожен JSON-файл у теці, а записи з кількох файлів діють разом. Скрипт реєстру додає об’єкти в один із вбудованих реєстрів гри, поки вона завантажується, чого пакет інакше зробити не може. Як і для блоків і предметів, йому потрібна категорія `content` із увімкненим `load` і вимкненим `vanillaClients`.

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

| Ключ         | Обов’язково  | Значення      | Типове значення | Що робить                                                                                                                                 |
| ------------ | ------------ | ------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | так          | назва реєстру | немає           | Реєстр, до якого додається об’єкт, наприклад `minecraft:item` або `minecraft:block`. Додавати можна лише до вбудованих реєстрів самої гри |
| `script`     | один із двох | текст         | немає           | Вбудований JavaScript для запуску                                                                                                         |
| `scriptFile` | один із двох | шлях          | немає           | Шлях у межах `scripts/` у тому самому просторі імен, що закінчується на `.js`                                                             |

Скрипт виконується один раз, коли цей реєстр відкривається для реєстрації, після того як кожен мод зареєстрував свої об’єкти. Він отримує дві речі:

- `registry` має один метод, `register(name, object)`, що додає `object` під назвою `name`.
- `java(className)` повертає клас Java за його повним іменем, щоб скрипт міг створити об’єкт. Її отримує кожен вид скрипта, а не лише скрипти реєстрів. Клас, якого немає, завершується з `The class <name> was not found`.

Скрипт не отримує `rdpl`, бо світу ще не існує.

`register` записує повідомлення в журнал і пропускає об’єкт, а скрипт продовжує роботу, у таких випадках:

- об’єкт не того виду, який тримає реєстр: `is not a <type>, not registering it`
- назва не є коректним id: `could not be registered: not a valid name`
- назва не в просторі імен самого пакета: `is not in the pack namespace <namespace>, not registering it`
- назва вже зайнята: `is already registered in <registry>, skipping it`
- сам реєстр відхиляє об’єкт: `could not be registered`

Успіх записується в журнал як `Script <name> registered <id> in <registry>`.

RDPL записує запис у журнал і ігнорує його в таких випадках:

- немає `registry`: `needs a registry`
- немає скрипта: `needs script or scriptFile`
- скрипти не можуть додавати до цього реєстру: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- жоден мод не надає реєстр: `no mod provides the registry '<name>', ignoring it`

Скрипт, що падає або перевищує ліміт часу, вимикається до наступного перезавантаження.

Об’єкт, зареєстрований так, має лише те, що дав йому скрипт: блоку або предмету все ще потрібні власні модель, текстура і записи мови.

### Скрипти в будь-якому визначенні

Багато визначень приймають скрипт поряд зі своїм ключем функції, завжди з тими самими чотирма ключами скрипта:

- `script`: скрипт як текст, записаний прямо тут.
- `scriptFile`: шлях до файла `.js` у `scripts/`, наприклад `"scriptFile": "scripts/greet.js"`. Вказуйте `script` або `scriptFile`, але не обидва.
- `args`: об'єкт значень, які скрипт читає як `args`. Один скрипт може обслуговувати багато записів, кожен зі своїми значеннями.
- `include`: список шляхів до `.js`, які виконуються першими, в тій самій області видимості, тож їхні функції доступні скрипту. Відсутній файл один раз записується в журнал як `Script <id> not found`.

Ключі бувають у двох формах. В об'єктній формі ключ, що приймає id функції, також приймає об'єкт з `runs` і ключами скрипта:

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

У плоскій формі сам об'єкт уже має свій ключ функції, `runs` (для закінчення дії брами — `function`), і чотири ключі скрипта стоять поруч із ним в цьому ж об'єкті:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Місце                        | Ключі                                      | Форма  |
| ---------------------------- | ------------------------------------------ | ------ |
| Діалог                       | `opens`, `closes`                          | Об'єкт |
| Робочий наказ                | `wins`                                     | Об'єкт |
| Налаштування шаблону світу   | `pregenRuns`, `resetRuns`                  | Об'єкт |
| Рейд                         | `starts`, `onWave`, `wins`, `loses`        | Об'єкт |
| Команда                      | `leadRuns`                                 | Об'єкт |
| Результат настільної гри     | `wins`, `loses`, `draws`                   | Об'єкт |
| Колода, один запис на картку | `runs`                                     | Об'єкт |
| Вплив небезпеки              | `onClear`, і `onEnter` рівня               | Об'єкт |
| Реакція рідини               | `function`                                 | Об'єкт |
| Правило зони                 | `enter`, `leave`                           | Об'єкт |
| Феєрверк                     | `detonate`                                 | Об'єкт |
| Файл рангу моба              | `runs`                                     | Плоска |
| Файл правила шкоди           | `runs`                                     | Плоска |
| Файл заміни появи            | `runs`                                     | Плоска |
| Файл розкладу                | `runs`                                     | Плоска |
| Рівень різновидів їжі        | `runs`                                     | Плоска |
| Вхід у фазу істоти           | `runs` і `leaveRuns`, один скрипт для обох | Плоска |
| Картка                       | `runs`                                     | Плоска |
| Відповідь у діалозі          | `runs`                                     | Плоска |
| Правило випадінь блока       | `runs`                                     | Плоска |
| Запис випадінь моба          | `runs`                                     | Плоска |
| Закінчення дії брами         | `function` всередині `onExpire`            | Плоска |
| Команда пака                 | `runs`                                     | Плоска |

Коли задано і функцію, і скрипт, спершу виконується функція, потім скрипт. Картка, відповідь у діалозі та закінчення дії брами становлять виняток: там спершу виконується скрипт, і коли він повертає `"cancel"`, функція не виконується.

Блок `when` картки, брами, зони, правила крафту, початку або відповіді діалогу, випадіння блока, випадіння моба чи випадіння гравця також приймає поле `script` поряд із ключами JSON. Скрипт повертає true або false, і умова виконується, лише коли він повертає true. Для випадіння моба `when` оцінює моба, який скрипт бачить як `entity`.

Скрипт, що повертає `"cancel"`, скасовує подію там, де її тригер можна скасувати: правило шкоди (шкоди не буде), закінчення дії брами (гравець лишається на решту цього перебування), картку, відповідь у діалозі (відмовлено, а вузол малюється знову), скрипт випадінь блока або моба (випадіння скидаються) і правило крафту (крафт відхиляється).

Скрипт, що завершився помилкою, вважається відсутністю змін, тож зламаний скрипт ніколи не ламає визначення навколо себе. Кожна помилка записує в журнал повідомлення зі стеком викликів скрипта, до ліміту `errorLogLimit` з конфігу моду; далі помилки скриптів не записуються до наступного перезавантаження. Перезавантаження разом очищає `memory`, заплановані функції та скомпільовані скрипти.

### Де лежать файли скриптів

Усе, що стосується скриптів, лежить у теці `scripts/` пакета. Записи подій ідуть у `scripts/events/`. Файл `.js` може бути де завгодно в `scripts/`, і значення `scriptFile` — це його шлях усередині теки простору імен, тож `"scriptFile": "scripts/trophy_altar.js"` читає `<namespace>/scripts/trophy_altar.js`.

Так само скрипт через `script` або `scriptFile` називають ще й такі:

- предмет (див. [Предмети](03-blocks-and-items-1.md#предмети))
- файл перезапису рецептів (див. [Заміна рецептів](04-crafting-loot-and-trade.md#заміна-рецептів))
- команда пакета (див. [Команди](09-control-2.md#команди))

Скрипт предмета виконується на сервері, коли гравець клацає правою кнопкою з предметом. Він отримує `rdpl`, `item` (стак у цій руці) і `hand` (рядок `MAIN_HAND` або `OFF_HAND`). Результат `"cancel"` лише пропускає `cooldown` предмета. Саме клацання правою кнопкою не скасовується.

Скрипт команди отримує `rdpl`, `sender` (його методи див. у [Команди](09-control-2.md#команди)) і одну змінну для кожного аргумента.

Клієнтські записи скриптів ідуть у `scripts/client/`, а їхні файли `.js` лежать у `scripts/`, як і інші, і називаються через `scriptFile` так само. Їх читає клієнт, а не сервер, і вони є частиною [Клієнтських подій](#клієнтські-події). Частина файла HUD також може назвати скрипт, див. [Скрипти HUD](#скрипти-hud). F3+T перезавантажує їх: перескановує паки, очищає скомпільовані скрипти, лічильники помилок, клієнтську `memory()` і заплановані функції та читає файли знову.

### Об’єкт rdpl

Скрипт досягає гри через `rdpl`. Його члени:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Член                                                 | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | Гравець, або `null`, коли в події його немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `level`                                              | Світ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `runCommand(command)`                                | Виконує команду від імені гравця, або від спавну світу, коли гравця немає, на рівні дозволу 2. Повертає true у разі успіху                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `give(item, count)`                                  | Видає гравцеві вказану кількість предмета                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `actionbar(text)`                                    | Показує текст на панелі дій гравця. Нічого не робить, коли гравця немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `cooldown(item, time)`                               | Ставить предмет на перезарядку для гравця на вказаний час: кількість тактів або текст на кшталт `"500ms"` чи `"1.5s"` (див. `schedule`). Без гравця нічого не робить. Невідомий предмет або час, що не є числом чи таким текстом, викликає помилку скрипта, з гравцем чи без нього                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `card(id, "key=value", ...)`                         | Показує гравцеві картку з її аргументами. Повертає false для невідомого id картки або коли гравця немає, інакше true. Аргумент, що не є `key=value`, ігнорується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `schedule(time, function)`                           | Виконує функцію через вказаний час, але щонайменше через 1 такт. Час це кількість тактів або текст із числом і `ms` чи `s`, наприклад `"500ms"` або `"0.3s"`, де число може бути дробовим. Текст рахує 20 тактів на секунду і округлює вгору, тож `"3s"` це 60 тактів, `"500ms"` це 10, `"0.3s"` це 6, а `"1ms"` це 1. Будь-який інший текст, наприклад `"junk"`, це помилка скрипта, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, і нічого не планується. Одночасно може чекати не більше 1000 функцій, наступні відкидаються. Перезавантаження або зупинка сервера очищують чергу. Функція, запланована подією з гравцем, відкидається, якщо гравець офлайн на час виконання                                                     |
| `data()`, `data(player)`, `teamData(name)`           | Збережене сховище з `get`, `set`, `has` і `remove`. Зберігає текст, числа, `true`/`false`, об’єкти, масиви, стеки предметів і NBT-compound, і записується в збереження світу. `get` повертає об’єкт або масив як свіжу копію, тож змініть його і знову викличте `set`, щоб зберегти зміну; стек повертається як стек предметів. `set` викликає помилку скрипта, називає ключ і зберігає старе значення, коли значення містить функцію чи інший Java-об’єкт, об’єкт з ключем `rdpl_type`, об’єкт, що містить сам себе, вкладеність глибше 16 рівнів або понад 64 КБ після збереження. Число зберігається як число, ніколи як байт. `data()` — світове, `data(player)` — гравця, `teamData(name)` — команди. `data()` і `teamData` повертають `null`, коли світ не має сховища. `data(player)` викликає помилку скрипта, коли гравця немає |
| `stack(item, count)`, `stack(saved)`                 | Створює стек предметів з ідентифікатора, наприклад `minecraft:diamond`, і кількості, або зі збереженого стека, такого як NBT-compound, записаного через `data()`. Невідомий предмет, кількість менше 1 або порожній збережений compound викликають помилку скрипта. На цій версії немає `stack(item, count, meta)`, бо предмети не мають метаданих: назвіть сам предмет, наприклад `minecraft:white_wool`. Стек має всі методи стека предметів                                                                                                                                                                                                                                                                                                                                                                                           |
| `clearData(scope)`                                   | Очищає збережене сховище. Область це `"world"`, `"player"` для гравця, для якого виконується скрипт, або `"team:<name>"`. Будь-яка інша область викликає помилку скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sync(name, value)`                                  | Задає синхронізоване значення для гравця, або для світу, коли в події немає гравця. Значення має бути текстом, числом або true/false; будь-яке інше значення викликає помилку скрипта. Повертає true, коли значення задано, і false, коли правила синхронізації його відхиляють (журнал пояснює чому)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `syncTo(player, name, value)`                        | Те саме для іншого гравця                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `syncAll(name, value)`                               | Те саме для світу                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `unsync(name)`                                       | Видаляє значення гравця, або світу, коли в події немає гравця. Повертає true, якщо значення було                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `synced(name)`                                       | Читає синхронізоване значення: спершу власне значення гравця, потім світу, потім типове. Коли в події немає гравця, перевіряється лише значення світу, потім типове. Повертає `null`, коли нічого не задано                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Перевіряє, додає чи знімає стадію: стадію GameStages або тег на гравці, залежно від того, який провайдер стадій вибрано в пакеті (див. [Параметри пакета](02-how-packs-work.md#параметри-пакета)). Без гравця `hasStage` повертає false, а два інші нічого не роблять. Теги, які задає пакет, переживають смерть                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `teamMembers()`                                      | Доступний лише для читання список гравців онлайн у команді гравця. Порожній без гравця                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `score(objective)`, `setScore(objective, value)`     | Читає або встановлює рахунок гравця в цілі табло. Без гравця `score` повертає 0, а `setScore` нічого не робить. `setScore` викликає помилку скрипта для невідомої цілі, з гравцем чи без нього                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `addScore(objective, points)`                        | Нараховує очки гравцеві за мету рахунку з файлу `scores` пакета, так само як це роблять убивство чи картка, тож застосовуються `individuals`, `teamTotals`, `ends` і виміри правила, а раунд, що досяг рахунку, завершується. Нічого не робить для мети, яку жоден пакет не рахує, після завершення раунду або без гравця                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `hasAdvancement(id)`                                 | True, якщо гравець має досягнення                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `rank(entity)`                                       | Ключ рангу моба, що випав сутності, наприклад `mypack:elite`, або порожній рядок, якщо рангу немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hearts()`                                           | Серця гравця за правилами сердець, наприклад `10`; `0`, коли гравця немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `weight(player)`                                     | Вага гравця за правилом ваги предметів, так, як її рахує смуга ваги. 0, коли ваги не визначено, або для гравця, якого правило не враховує, наприклад у творчому режимі, якщо не задано `creative`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.scan(player, match)`                          | Рахує відповідні предмети в інвентарі гравця та в скриньках-шульках у ньому. `match` — ідентифікатор предмета, форма з `#` або функція, яка отримує кожен стек                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.scanAt(x, y, z, match)`                       | Те саме, але для блока-контейнера на цій позиції                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scanAt(who, match)`                           | Та сама кількість, але для сховища предметів сутності. `who` це сама сутність або її UUID у вигляді тексту. Повертає 0, коли сутність не завантажено або в неї немає сховища                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.capability(x, y, z, type)`                    | Обробник блока на цій позиції для `"items"`, `"fluids"` або `"energy"`. Спершу запитує блок без сторони, потім кожну з шести сторін. `"items"` працює також для будь-якого звичайного блока-інвентаря. Повертає `null`, коли чанк не завантажено, у блока немає такого обробника або `type` інший                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.biome(x, y, z)`                               | Id біома на цій позиції, наприклад `minecraft:plains`. Повертає `null`, коли позицію не завантажено                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.nearest(kind, x, y, z)`                       | Найближча споруда такого виду у вигляді об’єкта з `x`, `y` і `z`, або `null`. `kind` це назва споруди, яку розмістив RDPL, ті самі назви, що приймає `/rdpl goto`. Вона читає лише місця, які RDPL вже записав, тож ніколи не шукає у світі; ванільні споруди знаходяться через `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.dimension()`                                  | Лише для читання вигляд рис виміру світу з `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (назви активних середовищ) і `season` (назва сезону або `null`). Вимір без визначення показує ванільні значення                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environment(dimension)`                             | Назви активних середовищ виміру з id, наприклад `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `season(dimension)`                                  | Назва поточного сезону виміру з id, або `null`, коли в ньому немає сезонів                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `claimAt(pos)`                                       | Назва власника claim у цій позиції або порожній рядок                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.placeStructure(template, x, y, z)`            | Ставить шаблон структури на позицію. Повертає false, коли такого шаблону немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.summon(id, x, y, z, nbt)`                     | Створює сутність на позиції, з необов’язковим NBT. Хибний NBT викликає помилку скрипта (`Bad entity NBT`). Повертає false, коли сутність не вдалося створити. З порожнім NBT моб отримує таке саме налаштування появи, як у команди `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `run(kind, id, args)`                                | Запускає картку, діалог, браму, команду, раунд або зону для гравця. `args` це об’єкт із парами `key` і `value`, які отримує картка; інші види їх ігнорують. Повертає false і записує в журнал причину, коли пак не має такого id або гравця потрібно, а його немає. Будь-який інший вид записує `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`, і нічого не запускається                                                                                                                                                                                                                                                                                                                                                                                                |
| `loot(table)`                                        | Кидає таблицю випадінь із цим id, наприклад `minecraft:chests/simple_dungeon`, на позиції гравця (спавн світу, коли гравця немає) і повертає стеки списком                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `def(kind, id)`                                      | Завантажений JSON визначення цього виду, наприклад `cards` або `dialogs`, лише для читання. Об’єкт заморожений, тож змінюйте копію. Повертає `undefined` і записує в журнал причину для невідомого виду, відсутнього або хибного файла чи коли жоден скрипт не виконується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `emit(name, values)`                                 | Запускає подію скрипта `pack:<name>` для записів у `scripts/events`, які її називають, із `values` як прив’язками. Повертає true, коли один із них скасовує, інакше false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

#### Клієнтський об’єкт rdpl

Клієнтський скрипт отримує менший `rdpl`. Серверних членів `data`, `runCommand`, `give`, `summon` і `sync`, а також решти таблиці вище там немає, і виклик будь-кого з них є помилкою скрипта, яка його називає.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
```

| Член                                | Що робить                                                                                                                                                                      |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `player`, `level`                   | Власний гравець і світ клієнта, лише для читання. `player` є `null` для `client_start` і `client_logout`                                                                       |
| `synced(name)`                      | Синхронізоване значення, яке сервер надіслав цьому клієнту, або `null`, коли його не задано                                                                                    |
| `memory()`                          | Одна мапа, що зберігається для всього клієнта і спільна для кожного клієнтського скрипта. Перезавантаження і вихід зі світу її очищають                                        |
| `chat(text)`                        | Виводить рядок у чат, який бачить лише цей гравець                                                                                                                             |
| `stage(tag)`                        | true, коли клієнт має цю стадію, інакше false                                                                                                                                  |
| `season()`                          | Назва пори року, яку сервер востаннє надіслав цьому клієнту                                                                                                                    |
| `weight()`                          | Вага, яку несе гравець, востаннє надіслана сервером цьому клієнту                                                                                                              |
| `keyDown(key)`                      | `true`, поки цю клавішу утримують, за назвою, яку використовує файл прив’язок, наприклад `key.keyboard.left.shift`. Невідома назва дає false                                   |
| `actionbar(text)`                   | Показує текст на панелі дій                                                                                                                                                    |
| `toast(title, text)`                | Показує спливаюче повідомлення з цією назвою і текстом                                                                                                                         |
| `sound(id)`                         | Відтворює звукову подію на повній гучності і звичайній висоті. Незареєстрований id записується в лог і нічого не грає                                                          |
| `send(name, values)`                | Надсилає повідомлення серверу, див. [Повідомлення від клієнта](#повідомлення-від-клієнта)                                                                                      |
| `schedule(ticks, function)`         | Запускає функцію через стільки клієнтських тіків, але не раніше ніж через 1. Приймає ті самі часи, що й серверний `schedule`. Перезавантаження і вихід зі світу очищають чергу |
| `implement(interfaceName, methods)` | Так само, як на сервері, для класу Java, який очікує слухач. Виклик виконується на клієнтському потоці в межах ліміту 5 мс                                                     |

`java(className)` також є, як і на сервері. Команди малювання не належать до `rdpl`: скрипт HUD отримує їх як `draw`, див. [Скрипти HUD](#скрипти-hud).

### До чого може дістатися скрипт

Скрипт події, скрипт предмета і запланована функція отримують крім `java` ще таке:

- об’єкт `rdpl`
- значення, які передає подія (див. таблицю видів подій)
- усе, що повертають методи цих об’єктів

Кожен скрипт отримує `java(className)`, незалежно від виду. Вона повертає клас з таким повним іменем, як `net.minecraft.world.item.Item`, тож скрипт може викликати його статичні методи або створити об’єкт через `new`. Можна запросити будь-який клас, який знаходить гра, без списку дозволених, і жоден клас не відхиляється, зокрема `java.lang.Runtime` та об’єкти рефлексії. Якщо клас ще не завантажено, виклик завантажує й ініціалізує його. Ім’я, яке не є класом, завершується з `The class <name> was not found`. Якщо клас потребує іншого класу, якого немає з цього боку, наприклад серверний код, що використовує клас з методами лише для клієнта, виклик завершується з `The class <name> cannot be used on this side` із назвою відсутнього класу, і сервер продовжує роботу. `Packages` не існує в жодному скрипті.

`rdpl.implement(interfaceName, methods)` повертає Java-об’єкт, що реалізує інтерфейс з повним іменем, тож скрипт може передати слухач класу Java, який його очікує. `methods` це об’єкт, чиї властивості-функції є методами інтерфейсу, наприклад `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Виклик об’єкта запускає відповідну функцію на потоці сервера, з тим самим лімітом часу і бюджетом тактів, що й будь-який запуск скрипта. Аргументи доходять до функції як значення скрипта, а її результат перетворюється на тип повернення методу. Метод, якого немає в об’єкті, виконує метод інтерфейсу за замовчуванням, якщо він є, інакше повертає нульове значення свого типу (0, false або null) і записує один рядок у журнал. `equals`, `hashCode` і `toString` діють на сам об’єкт. Виклик із потоку, відмінного від потоку сервера, не запускає скрипт, повертає нульове значення і записує один рядок у журнал. Функція, що кидає виняток, записується в журнал як будь-яка помилка скрипта, а виклик повертає нульове значення.

### Обмеження

- Виконання зупиняється через 50 мс, а помилка в журналі називає скрипт. Двигун перевіряє час кожні 10000 інструкцій, тож виконання може трохи перевищити ліміт.
- `try`/`catch` не може втримати виконання понад цей ліміт.
- Помилки записуються в журнал із шляхом скрипта в пакету. Вони ніколи не ламають гру.
- `every` і фільтри перевіряються до запуску скрипта, тож запис, що не відповідає, майже нічого не коштує.
- Скрипти компілюються один раз і зберігаються в кеші до `/rdplserver reload`.
- Клієнтський скрипт зупиняється через 5 мс на кожен запуск. Для нього немає налаштування, і та сама перевірка годинника кожні 10000 інструкцій застосовується, тож він може трохи перевищити ліміт.
- Скрипт, який тричі поспіль завершується помилкою або перевищує ліміт часу, вимикається до наступного перезавантаження. Чистий запуск починає лік знову, а помилки зараховуються скрипту, тож скрипт `tooltip`, що видає помилку при кожному наведенні, вимикається після третього наведення. На сервері `disableOnError` вирішує, які види так роблять.
- Клієнтський скрипт, який вимкнено або який завершився помилкою, лише записується в `logs/rdpl.log` теки запуску клієнта. Гравцеві в чаті про це ніхто не повідомляє.
- Повідомлення, надіслане через `rdpl.send`, має щонайбільше 2048 байтів JSON під іменем щонайбільше 96 символів, а сервер приймає одне від кожного гравця за кожні `every` тіків. Див. [Повідомлення від клієнта](#повідомлення-від-клієнта).

Ці межі задаються в категорії `scripts` конфігурації:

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

| Параметр                | Тип                           | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                          |
| ----------------------- | ----------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | список видів подій або `none` | порожньо        | Види подій, які вимикають скрипт до наступного перезавантаження, коли він завершується з помилкою або працює надто довго. Порожнє значення зберігає типовий набір: кожен вид, крім `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` і `player_login`. `none` не вимикає жодного скрипта. Список замінює типовий набір |
| `errorLogLimit`         | ціле число, `0` — без ліміту  | `0`             | Скільки помилок журнал називає для одного скрипта. Досягнувши ліміту, один рядок повідомляє, що скрипт записав стільки, а його наступні помилки не записуються до наступного перезавантаження                                                                                                                                                      |
| `timeLimitMs`           | мілісекунди, не менше 1       | `50`            | Скільки може тривати один запуск скрипта, перш ніж його зупинять                                                                                                                                                                                                                                                                                   |
| `tickBudgetMs`          | мілісекунди, `0` — без ліміту | `0`             | Найбільше, що всі скрипти разом можуть використати за один такт сервера. Запуск скрипта, який почався б після цього, чекає наступного такту, а функції за розкладом, яким настав час, чекають у черзі                                                                                                                                              |
| `maxScheduledPerScript` | ціле число, `0` — без ліміту  | `0`             | Скільки функцій за розкладом може одночасно чекати в одного скрипта. Понад ліміт відкидаються                                                                                                                                                                                                                                                      |
| `respectClaims`         | `true` або `false`            | `false`         | `true`: `placeStructure`, `summon`, позиційна форма `capability` і `scanAt` відмовляють у місці всередині захисту, де гравець скрипта не може будувати. Без гравця відмовляє будь-який захист. `false` ігнорує захисти                                                                                                                             |
| `stopOnCancel`          | `true` або `false`            | `true`          | `true`: запис `mod_event` або хука зупиняє свою подію на першому скасуванні. `false`: решта його записів усе одно виконується. Кожна інша подія завжди зупиняється на першому скасуванні                                                                                                                                                           |

## Шар керування

*керування*

Усе, що зупиняє або змінює генерацію, згруповано, і кожна група має один ключ у категорії `control` конфігурації з трьома значеннями:

| Значення  | Що це означає                                                                         |
| --------- | ------------------------------------------------------------------------------------- |
| `default` | Вирішує пакет. Власні типові значення цього мода заповнюють те, що він не вказав      |
| `global`  | Налаштування пакета ігноруються, і використовуються власні типові значення цього мода |
| `off`     | Групу повністю вимкнено, і жоден пакет не може її ввімкнути                           |

Групи: `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` і `server`.

Налаштування розв’язуються за ланцюжком **секція біому → шаблон світу → типове значення**. Конфігурація вирішує лише, хто перемагає; самі налаштування задаються в блоці `settings` шаблону світу. Старіші версії читають їх також із конфігурації: значення, залишене там, ігнорується, тож перенесіть його в шаблон світу:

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

Коли керування групою стоїть на `default`, ці налаштування мають перевагу, на `global` вони ігноруються, і використовуються типові значення цього мода, а на `off` уся група нічого не робить, що б не казав будь-який пакет. Ключ, названий шаблоном, який ніхто не читає, потрапляє в журнал попередженням один раз, так само як і ключ у секції `biomes`, що не є налаштуванням села.

Файл конфігурації — `config/resourcedatapackloader-common.toml`. Кожен ключ нижче, позначений **лише конфігурація**, має там ту саму назву під своєю категорією, а список записується як список TOML, який використовує формат конфігурації гри.

## Що робить кожна група

*керування*

Кожне налаштування нижче читається через свою групу, тож ключ `control` групи вирішує, чи читається значення пакета. Налаштування, яке може задати пакет, з’являється в блоці `settings` шаблону світу під тією самою назвою; позначене **лише конфігурація** читається тільки з конфігурації, а пакет, що його записав, отримує попередження й ігнорується.

### Руди

*що робить кожна група*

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

Цією групою керує `control.ores`. Блокування генерації руд за модом і за типом руди.

| Параметр                         | Тип                          | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | ---------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | логічне значення             | `false`         | `true`: забороняє будь-яким модам і самому Minecraft генерувати руди. Лише моди з oreWhitelist усе ще генерують. Руда — це розміщений об’єкт генерації, побудований на основі ігрового об’єкта руди чи розсіяної руди, тобто тих, для яких 1.12.2 викликала свою подію генерації руд, а це руди Minecraft і більшості модів, земля, гравій і види каменю. Власні записи worldgen пакета ніколи не блокуються ні цим, ні oreTypes. `false`: жодна руда не блокується |
| `logBlockedOres`                 | логічне значення             | `true`          | `true`: записує в журнал, коли кожен мод і тип руди відхилено вперше. `false`: нічого не записується                                                                                                                                                                                                                                                                                                                                                                |
| `oreWhitelist`                   | список ідентифікаторів модів | `["minecraft"]` | Моди, яким усе ще дозволено генерувати руди, поки `blockOres` є `true`                                                                                                                                                                                                                                                                                                                                                                                              |
| `prospectItems`                  | список                       | порожньо        | Предмети, що розвідують записи worldgen у формі жили, коли гравець, що крадеться, ламає ними блок, у вигляді item=entry\|entry[,radius in chunks] або item=*[,radius], наприклад minecraft:compass=iron_vein\|coal_seam або mypack:rod=*,12. Показання називають руду й сторону світу за компасом                                                                                                                                                                   |
| `prospectItemsAreBlacklist`      | логічне значення             | `false`         | `true`: список кожного предмета містить записи, яких він не читає. `false`: список кожного предмета містить записи, які він читає                                                                                                                                                                                                                                                                                                                                   |
| `prospectDrops`                  | логічне значення             | `false`         | `true`: блок, зламаний у режимі розвідки, усе одно дає здобич і досвід. `false`: зразок пропадає                                                                                                                                                                                                                                                                                                                                                                    |
| `prospectSlow`                   | ціле число, від 1 до 100     | `2`             | У скільки разів довше гравець, що крадеться, з позначеним предметом ламає блок. `1` — звичайна швидкість                                                                                                                                                                                                                                                                                                                                                            |
| `prospectWear`                   | ціле число, від 2 до 1000    | `2`             | У скільки разів більше за звичайне зношування коштує інструментові розвідувальне ламання. Найменше дозволене значення `2`, тобто подвійне зношування, а предмет без міцності нічого не втрачає                                                                                                                                                                                                                                                                      |
| `oreTypes`                       | список                       | порожньо        | Типи руд, до яких це застосовується, хто б їх не генерував і що б не казав білий список. Відомі типи: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM для будь-якої іншої руди                                                                                                                                                                                        |
| `oreTypesAreBlacklist`           | логічне значення             | `true`          | `true`: типи в `oreTypes` блокуються. `false`: генеруються лише ці типи                                                                                                                                                                                                                                                                                                                                                                                             |
| `blockOreDimensions`             | список                       | порожньо        | Виміри, до яких застосовується блокування руд; порожньо означає кожен. Вимір поза межами дії не зачіпається взагалі, тож руди іншого моду генеруються там, поки Верхній світ лишається заблокованим                                                                                                                                                                                                                                                                 |
| `blockOreDimensionsAreBlacklist` | логічне значення             | `false`         | `true`: перелічені виміри лишаються недоторканими. `false`: зачіпаються лише перелічені виміри                                                                                                                                                                                                                                                                                                                                                                      |

### Біоми

*що робить кожна група*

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

Цією групою керує `control.biomes`. Блокування біомів за модом і за назвою та те, що їх замінює.

| Параметр                           | Тип                          | Типове значення           | Що робить                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------------------- | ---------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `logBlockedBiomes`                 | логічне значення             | `true`                    | `true`: записує в журнал підрахунок за модами, які біоми було заблоковано. `false`: нічого не записується                                                                                                                                                                                                                                                          |
| `blockBiomes`                      | логічне значення             | `false`                   | `true`: забороняє генерацію кожного біому, окрім біомів модів із biomeWhitelist. Заблоковані біоми стають біомом порожнечі або тим, що називають ролі та запасний варіант шаблону світу. Блокування кожного біому, коли шаблон світу — порожнеча, без ролей і з типовою порожнечею, робить voidWorldDimensions світом порожнечі. `false`: жоден біом не блокується |
| `biomeWhitelist`                   | список ідентифікаторів модів | `["minecraft"]`           | Моди, чиї біоми все ще генеруються, поки `blockBiomes` є `true`. Біом пакета використовує простір імен пакета                                                                                                                                                                                                                                                      |
| `biomeNames`                       | список                       | порожньо                  | Біоми, до яких це застосовується, за ідентифікатором, наприклад minecraft:birch_forest, або за назвою, яку показує гра, наприклад Birch Forest. Як чорний список вони блокуються, хоч би якому моду вони належали. Як білий список, перелічений біом усе одно потребує свого моду в biomeWhitelist, поки `blockBiomes` є `true`                                    |
| `biomeNamesAreBlacklist`           | логічне значення             | `true`                    | `true`: назви в `biomeNames` блокуються. `false`: генеруються лише ці назви                                                                                                                                                                                                                                                                                        |
| `blockBiomeDimensions`             | список                       | `["minecraft:overworld"]` | Виміри, до яких застосовується блокування біомів. Порожній список означає кожен                                                                                                                                                                                                                                                                                    |
| `blockBiomeDimensionsAreBlacklist` | логічне значення             | `false`                   | `true`: блокування пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                                                                                                                                                                |

`biomeNames`, `biomeWhitelist` і `flatBedrockBiomes` приймають також записи-шаблони та складені записи поряд зі звичайними назвами. Це блокує badlands і кожен біом, чия назва в реєстрі закінчується на `ocean`, а також кожен біом зі словом `ocean` у назві, який є або глибоким океаном, або холодним океаном:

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

| Запис                    | Відповідає                                                                                                                                                           |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | Зрозуміла назва або повна назва з реєстру, у будь-якому регістрі                                                                                                     |
| `"#tag"`                 | Біоми в тегу біомів, як-от `#minecraft:is_ocean`, або слово типу біома, як-от `#ocean`. Не діє в `biomeWhitelist`                                                    |
| `{"regex": "<pattern>"}` | Біоми, чия повна назва в реєстрі, як-от `minecraft:deep_ocean`, відповідає всьому шаблону. У `biomeWhitelist` запис перевіряє сам біом, а не ідентифікатор його мода |
| `{"and": [<entries>]}`   | Біоми, яким відповідає кожен запис усередині                                                                                                                         |
| `{"or": [<entries>]}`    | Біоми, яким відповідає принаймні один запис усередині                                                                                                                |

Запис усередині `and` або `or` є простою назвою чи іншим об’єктом. Шаблон, що не є дійсним регулярним виразом, записується в журнал разом із файлом, списком і шаблоном, а його запис ігнорується. Шаблон, який не відповідає жодному зареєстрованому біому, теж записується в журнал. Повну таблицю дивіться на сторінці довідки.

#### Функції та озера за біомами

*що робить кожна група*

**Запис біома може прибрати світові функції і додати озеро.** Об’єкт `biomes` усередині `settings` приймає запис для кожного біома, названого його id або зрозумілою назвою. `remove_features` перелічує функції, які перестають генеруватися в біомах, названих записом. `lakes` додає в них озеро з обраного блока.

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

| Ключ              | Тип                 | Типове значення | Що робить                                                                                                                                                                                                                                |
| ----------------- | ------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | список id           | немає           | Розміщені функції, які перестають генеруватися в біомах, названих записом, за id, наприклад `minecraft:trees_plains`. Id, на який не відповідає жодна розміщена функція гри, мода чи пакета, записується в журнал один раз і ігнорується |
| `lakes`           | об’єкт              | немає           | Додає озеро з `block` у біомах, названих записом, як власну розміщену функцію. Озеро з лави розташовується під землею, озеро будь-якого іншого блока на поверхні                                                                         |
| `lakes.block`     | ідентифікатор блока | немає           | Блок, яким заповнюється озеро: `minecraft:water`, `minecraft:lava` або будь-який інший блок. Обов’язковий                                                                                                                                |
| `lakes.chance`    | ціле число          | `4`             | Один чанк із стількох отримує озеро. `1` означає кожен чанк. Значення, що не є цілим числом 1 або більше, записується в журнал, і використовується `4`                                                                                   |

### Генератори

*що робить кожна група*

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

Цією групою керує `control.generators`. Блокування генерації світу іншими модами за модом і за тим, що вона створює. Генератор — це розміщений об’єкт генерації, що належить простору імен свого ідентифікатора; власні об’єкти генерації Minecraft, цього моду й записи worldgen пакета ніколи не блокуються.

| Параметр                               | Тип                                                     | Типове значення           | Що робить                                                                                                                                                                                                                                                                                                         |
| -------------------------------------- | ------------------------------------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | логічне значення                                        | `false`                   | `true`: забороняє будь-якому моду генерувати через власні розміщені об’єкти генерації, так моди додають слизові острови, печерні кристали тощо. Лише моди з generatorWhitelist усе ще генерують. `false`: жоден генератор не блокується                                                                           |
| `generatorWhitelist`                   | список ідентифікаторів модів                            | `["minecraft"]`           | Моди, яким усе ще дозволено генерувати, поки `blockWorldGenerators` є `true`                                                                                                                                                                                                                                      |
| `blockedGenerators`                    | список ідентифікаторів модів або частин ідентифікаторів | порожньо                  | Окремі генератори, заблоковані наглухо, що б не казав білий список, за ідентифікатором моду або за частиною ідентифікатора розміщеного об’єкта генерації                                                                                                                                                          |
| `blockGeneratorDimensions`             | список                                                  | `["minecraft:overworld"]` | Виміри, до яких застосовується блокування генераторів. Порожній список означає кожен                                                                                                                                                                                                                              |
| `blockGeneratorDimensionsAreBlacklist` | логічне значення                                        | `false`                   | `true`: блокування пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                                                                                                               |
| `generatorTypes`                       | список                                                  | порожньо                  | Типи, до яких це застосовується, хто б не володів генератором і що б не казав білий список: `ores`, `structures`, `flora`, `lakes`, `terrain` або `unknown` для тих, що ні з чим не збіглися. Тип береться зі слів в ідентифікаторі об’єкта генерації, тож `crystal_ore` — це ores, а `slime_island` — structures |
| `generatorTypesAreBlacklist`           | логічне значення                                        | `true`                    | `true`: типи в `generatorTypes` блокуються. `false`: генеруються лише ці типи                                                                                                                                                                                                                                     |
| `generatorTypeMap`                     | список `pattern=type`                                   | порожньо                  | Типи для генераторів, яких ідентифікатор не описує, де шаблон — це ідентифікатор моду або частина ідентифікатора об’єкта генерації, наприклад mymod=ores. Записи відображення перевіряються раніше за вбудовані слова, тож вони також виправляють той, який слова прочитали неправильно                           |
| `logBlockedGenerators`                 | логічне значення                                        | `true`                    | `true`: записує в журнал кожен генератор із наданим йому типом, коли його блокують уперше. `/rdplserver generators` показує поточні підсумки за модами й типами. `false`: нічого не записується                                                                                                                   |

### Заміни

*що робить кожна група*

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

Цією групою керує `control.replacements`. Заміна блоків у чанках, що вже існують.

| Параметр                                 | Тип                           | Типове значення | Що робить                                                                                                                                                                                                                                                                    |
| ---------------------------------------- | ----------------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | список                        | порожньо        | Блоки, що замінюються в чанках під час завантаження, записані як block=block із необов’язковим станом з будь-якого боку, наприклад minecraft:andesite=minecraft:stone або minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Кожен чанк обробляється один раз, нові теж |
| `blockReplacementDimensions`             | список                        | порожньо        | Виміри, до яких це застосовується. Порожній список означає кожен                                                                                                                                                                                                             |
| `blockReplacementDimensionsAreBlacklist` | логічне значення              | `false`         | `true`: заміна пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                                                                              |
| `blockReplacementMinHeight`              | ціле число, від -2032 до 2031 | `-64`           | Найнижче y, на яке вона дивиться                                                                                                                                                                                                                                             |
| `blockReplacementMaxHeight`              | ціле число, від -2032 до 2031 | `319`           | Найвище y, на яке вона дивиться                                                                                                                                                                                                                                              |
| `blockReplacementKey`                    | рядок                         | `0000`          | Змініть його, і кожен чанк знову пройде заміну                                                                                                                                                                                                                               |
| `logBlockReplacements`                   | логічне значення              | `true`          | `true`: записує в журнал перший раз, коли робиться кожна заміна, і підсумок, коли світ наздоганяє. `false`: нічого не записується                                                                                                                                            |

### Села та міста

*що робить кожна група*

Цією групою керує `control.villages`. Вулиці міст і сіл, які прокладає пакет: їхня форма, оздоблення, мости, тунелі, рейки, ділянки та площа.

#### Дороги села

*села та міста*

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

**Суміш блоків.** Деякі налаштування блоків приймають суміш замість одного блока: блоки, розділені комами, кожен із пробілом і вагою після нього, як у `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Блок без ваги рахується один раз. Для кожного поставленого блока суміш кидається від зерна світу та його місця, тож той самий світ завжди будує той самий візерунок. Налаштування, що приймають суміш: `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` і `villageSewerMossBlock`. Кожне інше налаштування блока скрізь використовує перший блок суміші.

| Параметр                   | Тип                      | Типове значення        | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------------------- | ------------------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | текст                    | порожньо               | Поверхня дороги, коли terrainAdaptation прокладає міські дороги. Якщо значення порожнє, лишається блок, який використав би біом: пісковик на піску, теракота в Безплідних землях, стежка на землі                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathExtraWidth`    | ціле число, 0 або більше | `0`                    | Додаткові блоки ширини дороги з кожного боку понад звичайні 3, коли terrainAdaptation прокладає дороги. Розширює самі вулиці, тож квартали між ними відступають від широких доріг                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villageBlockSizes`        | список `size=weight`     | порожньо               | Наскільки глибокі квартали між паралельними вулицями міста, кидається раз на район від позиції його площі. Якщо значення порожнє, кожен квартал має розмір найбільшої ділянки, яку постачає пакет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villageCitySpacing`       | ціле число, від 0 до 256 | `16`                   | На якій відстані одне від одного засіваються райони міста, в районах, розмір яких береться з ділянок (подвійна найбільша ділянка плюс площа й вулиця з кожного боку, округлено вгору до 16 блоків, щонайменше 96): один район у кожному квадраті цього розміру несе місто, а за 1 кожен район є містом, площею з колодязем у центрі та вулицями від неї, що приєднуються до вулиць наступного району. 0 не засіває жодного. Коли пакет цього не задає, його задає `structureSpacing` villages=chunks, щонайменше 9 чанків. Квадрат засновує своє місто на найплоскішому районі, з перепадом не більше 10 блоків від найвищого до найнижчого, у сільському біомі (`structureBiomes` villages= обирає їх) і не там, де міг би початися лісовий особняк; `structureSeparation`, `structureMinDistanceFromSpawn` і `structureMost` villages= тримають міста порізно так, як тримали села, а `structureAt` villages=x,z засновує міста лише там, де їх прив’язано. Місто росте лише на райони в межах досяжності його першого колодязя, чия земля піднімається не більше ніж на 6 блоків і лишається над рівнем води, а місто з двох чи менше ділянок і колодязів не будується |
| `villagePathAlleyBlock`    | блок                     | порожньо               | Поверхня провулка, дороги, надто вузької для ліній і тротуарів. Провулок іде між тротуарами вулиць, які перетинає, і власних не несе, а де він сходиться з вулицею, перехід не малюється. Якщо значення порожнє, провулки прокладаються блоком дороги                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathAlleyChance`   | ціле число, 0 або більше | `0`                    | Імовірність у відсотках, що вулицю прокладено як провулок, а не на повну ширину. 0 не прокладає провулків                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathMinimumWidth`  | ціле число, 0 або більше | `0`                    | Найвужча дозволена вулиця. Вулиця, яку було б прокладено вужчою, не прокладається взагалі, а район розкладається навколо прогалини. 0 ніколи не відмовляє                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathFlatRun`       | ціле число, 0 або більше | `6`                    | Вулиці тримають кожен ухил щонайменше стільки блоків, перш ніж перейти на сходинку, прив’язані до світових координат, щоб відрізки узгоджувалися між частинами. 0 або 1 дозволяє вулиці переходити на сходинку кожного блока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePlotsLeast`        | ціле число, 0 або більше | `0`                    | До скількох ділянок росте місто: райони додаються кільце за кільцем навколо його центру, доки не вмістять щонайменше стільки, ніколи не більше за villagePlotsMost. 0 прокладає лише центральний район                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePlotsMost`         | ціле число, 0 або більше | `0`                    | Найбільше ділянок, які може містити місто: зростання зупиняється перед районом, що перевищив би цю кількість, і жоден район не ставить більше, а район, що її досягає, пропускає провулки, на які не виходить жодна ділянка. 0 не задає межі                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePlotsBackRow`      | логічне значення         | `true`                 | `true`: після того, як село виросло, другий прохід ставить ділянку прямо позаду кожної ділянки, що виходить на вулицю, повернуту до неї, з тим самим киданням і тією самою перевіркою місця, тож середина кварталу між двома вулицями забудована, а не лишена голою. `false`: середина кварталу між двома вулицями лишається голою                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageTieStreets`        | логічне значення         | `true`                 | `true`: район, що не може довести свої вулиці до наявного села, отримує пряму сполучну вулицю до найближчої вулиці, з якою він збігається. `false`: такий район розбирається                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageLayout`            | текст                    | порожньо               | Мапа міста, розкладена замість планування району, названа як mypack:downtown і прочитана з теки citymaps цього пакета. Якщо значення порожнє, район планується як зазвичай                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathCenterBlock`   | блок                     | порожньо               | Центральна лінія посередині дороги. Якщо значення порожнє, лінія не малюється                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathCenterDash`    | ціле число, 0 або більше | `0`                    | Робить цю лінію пунктирною: N блоків лінії, потім один дороги. Прив’язана до світових координат, тож пунктир однієї частини дороги продовжується в наступну. `0` лишає її суцільною                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLineBlock`     | блок                     | порожньо               | Крайові лінії між дорогою й тротуаром. Якщо значення порожнє, лінія не малюється                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathSidewalkBlock` | блок                     | порожньо               | Тротуари, прокладені врівень із дорогою за крайовими лініями. Якщо значення порожнє, тротуари не прокладаються                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathSidewalkWidth` | ціле число, 0 або більше | `2`                    | Наскільки широкий кожен тротуар, коли задано `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampBlock`     | текст                    | `minecraft:oak_fence`  | Блок, з якого будується стовп ліхтаря вздовж вулиці, поставлений заввишки villagePathLampHeight на бордюр. Вулиця чи провулок ставить по одному на кожному кінці, по одному там, де її перетинає інша вулиця, і по одному кожні 7–12 блоків між ними, з нижнього боку, а з іншого лише там, де є місце, а розворот обрамлює свій край ними. Жоден не стоїть на мосту, в тунелі чи ближче ніж за два блоки від дверей. Якщо значення порожнє, стовпи ліхтарів не ставляться                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathLampHeight`    | ціле число, 1 або більше | `3`                    | Скільки блоків заввишки стоїть стовп до своєї голови                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathLampTopBlock`  | блок                     | `minecraft:black_wool` | Голова зверху стовпа. Якщо значення порожнє, вона лишається голою                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampSideBlock` | блок                     | `minecraft:torch`      | Світло, підвішене з кожного боку голови, зверненої назовні. Якщо значення порожнє, нічого не підвішується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampStructure` | текст                    | порожньо               | Файл структури, що ставиться як цілий ліхтар замість складання трьох блоків ліхтаря, названий `mypack:street_lamp` і прочитаний з теки `structures` цього пакета. Він центрується на місці ліхтаря з найнижчим шаром на бордюрі, а блоки, які він кладе, утримуються, щоб нічого інше їх не перезаписало. Якщо значення порожнє, блоки складаються                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageWellStructure`     | список                   | порожньо               | Файли структур, що ставляться як центральна прикраса кожної площі, по одному зваженому запису на рядок, записаному name=weight, як mypack:plaza_spire=3, кидається раз на площу. Вона центрується на розчищеному й вимощеному villagePathBlock квадраті шість на шість блоків, її найнижчий шар лежить на цьому покритті. Якщо значення порожнє, частка порожня або структуру неможливо завантажити, там будується власний колодязь гри. Запис, не записаний як name=weight, пропускається                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathDeadEnds`      | список                   | порожньо               | Як закривається вулиця, що закінчується глухим кутом, по одному запису на рядок, кидається на кожен кінець: sidewalk мостить кінцевий ряд блоком тротуару, а barrier ставить villagePathBridgeBarrierBlock уздовж нього заввишки villagePathBridgeBarrierHeight; будь-який інший запис ігнорується. Вони закривають лише кінець, на якому не виріс розворот; стиль, чий блок не задано, випадає з кидка, а кінець провулка приймає лише barrier. Якщо список порожній, такі кінці лишаються відкритими                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathIntersects`    | список                   | порожньо               | Конструкції, що малюються на перехрестях, названі за ключем реєстру з `<namespace>/pathintersects/` пакета. Один запис малює кожне перехрестя однаково; кілька вибираються для кожного перехрестя за вагою                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

**Конструкції перехресть.** `villagePathIntersects` називає файли, які постачає пакет, кожен — невеликий малюнок того, що малювати там, де сходяться дороги, накреслений рядками окремих символів, по одному символу на блок.

`<namespace>/pathintersects/*.json`

Шлях до файлу є ключем реєстру конструкції, який потім називає `villagePathIntersects`.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Ключ     | Значення              | Типове значення | Що робить                                                                                                                                                                                                                                          |
| -------- | --------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | рядок                 | назва файлу     | Мітка для конструкції. Вона не змінює того, як конструкцію малюють                                                                                                                                                                                 |
| `weight` | ціле число, від 1     | `1`             | Частка перехресть, яку отримує ця конструкція, коли перелічено кілька                                                                                                                                                                              |
| `legend` | об’єкт «символ: блок» | немає           | Символи, які можуть використовувати рядки понад ролі нижче. Символ, який уже є роллю, відхиляється рядком журналу                                                                                                                                  |
| `mouth`  | список рядків         | немає           | Рядки, що малюються на кожному під’їзді, за межами дороги, що перетинає. Перший рядок — найближчий до перехрестя, решта йде назовні. Символи йдуть упоперек дороги й повторюються там, де рядок коротший за ширину дороги                          |
| `corner` | список рядків         | немає           | Рядки, що малюються всередині самого перехрестя. Перший рядок — найближчий до краю дороги, що перетинає, а в рядку перший символ — найближчий до власного краю дороги, далі до середини. Комірка, до якої малюнок не сягає, лишається недоторканою |

П’ять символів є ролями, а не блоками, тож вони йдуть за тим, у що вже одягнена дорога: `r` — поверхня дороги, `l` — крайова лінія, `s` — тротуар, `.` лишає блок точно таким, яким він був, а `c` зарезервовано, і він малює поверхню дороги. Роль, чий блок пакет ніколи не задавав, повертається до поверхні дороги, і будь-який інший символ шукається в `legend`, також повертаючись до поверхні дороги. Конструкція без `mouth` і `corner` відкидається рядком журналу.

Яку конструкцію отримує перехрестя, визначається за зерном світу та власною позицією перехрестя, тож той самий світ завжди малює ті самі перехрестя. Конструкція малюється лише там, де сходяться три або більше вулиць, на перехресті або на площі колодязя; дві вулиці, що сходяться, відображаються як звичайний кут.

#### Мости та причали села

*села та міста*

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

| Параметр                         | Тип                      | Типове значення                            | Що робить                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------------- | ------------------------ | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | текст                    | порожньо                                   | Сама поверхня там, де земля — гола скеля, а також опори й ніжки під вулицею над водою. Якщо значення порожнє, лишається ванільний гравій, пісковик у пустельних містах                                                                                                                                                                                                                                        |
| `villagePathBridgeBlock`         | текст                    | порожньо                                   | Блок, яким вулиця чи пірс перетинає воду. Якщо значення порожнє, його настилають дошками сільського дерева: акація в савановому селі, ялина в селі тайги, дуб деінде                                                                                                                                                                                                                                          |
| `villagePathBridgeSidewalkBlock` | блок                     | порожньо                                   | Настилає тротуар там, де дорога перетинає воду. Якщо значення порожнє, через воду переноситься звичайний блок тротуару                                                                                                                                                                                                                                                                                        |
| `villagePathBridgeBarrierBlock`  | блок                     | порожньо                                   | Огорожі, складені вздовж обох країв настилу мосту. Жодна не стоїть там, де настил лежить на землі. Якщо значення порожнє, огородження не будується                                                                                                                                                                                                                                                            |
| `villagePathBridgeBarrierHeight` | ціле число, 1 або більше | `1`                                        | Скільки блоків заввишки стоять ці огорожі                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathBridgeDrop`          | ціле число, 0 або більше | `0`                                        | Наскільки ухил дороги має стояти вище від землі, перш ніж провал під нею перекривається мостом, а не засипається суцільно. `0` лишає дороги на землі: вони перекривають воду й більше нічого. `3` — це правило, якого дотримується залізнична естакада. Це зсуває ухил, а не лише оздоблення                                                                                                                  |
| `villagePathVergeBlock`          | текст                    | порожньо                                   | Блок, яким заповнюється земля поряд із вулицею та під ділянкою там, де місту доводиться робити землю: рівчаки між ділянками й засипка до вулиці через прогалину, яка натомість настилається villagePathBridgeBlock там, де вулиця — міст. Якщо значення порожнє, насип іде за землею, на якій стоїть: пісок, теракота, гравій або земля з травою зверху там, де була б земля                                  |
| `villagePathVergeWaterBlock`     | блок                     | `minecraft:oak_planks`                     | Чим стає ця засипка там, де вона стоїть над водою, тож узбіччя, винесене на озеро, не є стовпом землі. Він оздоблює й кам’яний поріг, залишений над водою                                                                                                                                                                                                                                                     |
| `villagePathBridgeFrameBlock`    | блок                     | порожньо                                   | Верхня рама над довгим мостом: стовп з кожного боку настилу й балка поперек угорі. Кожна рама несе опору вниз до землі під настилом, і на ряду, де вона стоїть, не піднімається стовп ліхтаря. Якщо значення порожнє, рама не будується                                                                                                                                                                       |
| `villagePathBridgeFrameTopBlock` | блок                     | порожньо                                   | Балка поперек угорі цієї рами. Якщо значення порожнє, використовується `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                          |
| `villagePathBridgeFrameHeight`   | ціле число, 1 або більше | `4`                                        | Скільки блоків вільного простору над головою рама лишає над настилом, а балка лежить на один блок вище                                                                                                                                                                                                                                                                                                        |
| `villagePathBridgeFrameRun`      | ціле число, 1 або більше | `24`                                       | На скільки рядів одна від одної стоять рами, коли міст досить довгий для кількох. Вони розподіляються симетрично відносно середини мостового відрізка                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameLeast`    | ціле число, 1 або більше | `24`                                       | Найкоротший мостовий відрізок, який узагалі отримує раму. Коротший міст лишається простим                                                                                                                                                                                                                                                                                                                     |
| `villagePathPiers`               | список                   | порожньо                                   | Стилі пірсів для вулиці, що закінчується глухим кутом над водою: мостовий хвіст стає пірсом замість мосту в нікуди. Стилі: railed, pilings і boardwalk; кілька записів кидаються по одному на пірс. Якщо список порожній, такий хвіст лишається простим мостом                                                                                                                                                |
| `villagePathPierCargo`           | список                   | порожньо                                   | Вантаж, що стоїть вздовж внутрішнього боку поручнів пірса, як записи block=weight, block=weight,height, щоб скласти його стосом, або empty=weight для частки, що лишається вільною. Блок може нести свій стан у дужках, а блок із напрямом повертається до середини пірса. Висота не від 1 до 8 ставить один блок. Кожен інший ряд кидає список на кожному боці. Якщо список порожній, пірси лишаються голими |
| `villagePathPierLoot`            | текст                    | `resourcedatapackloader:chests/pier_cargo` | Таблиця здобичі, з якої наповнюються вантажні блоки з інвентарем, кидається при першому відкритті. Пакет може замінити вбудовану таблицю, постачаючи власну таблицю здобичі під цією назвою. Якщо значення порожнє, вони лишаються порожніми                                                                                                                                                                  |

#### Тунелі села

*села та міста*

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

| Параметр                      | Тип                      | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                             |
| ----------------------------- | ------------------------ | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | текст                    | порожньо        | Блок, яким облицьовується вулиця там, де вона пробивається крізь пагорб, а не прорізає його відкрито: стіни з обох боків проходки та стеля над нею. Якщо значення порожнє, тунелі не пробиваються, і вулиця піднімається на пагорб                                                                                                                                    |
| `villagePathTunnelDepth`      | ціле число, 1 або більше | `10`            | Скільки землі має стояти над поверхнею дороги, перш ніж відрізок пробивається, а не прорізається. Підвищення, поховане на таку глибину на дванадцять рядів чи більше, тримається рівним і пробивається, а його мілкіші підходи прорізаються відкрито; коротший горб прорізається, як і раніше. Враховується лише після того, як `villagePathTunnelBlock` називає блок |
| `villagePathTunnelLightBlock` | блок                     | порожньо        | Світло, вставлене в стелю тунелю вздовж його осьової лінії. Якщо значення порожнє, нічого не освітлюється                                                                                                                                                                                                                                                             |
| `villagePathTunnelLightRun`   | ціле число, 1 або більше | `8`             | На скільки блоків одне від одного стоять ці світла. Прив’язані до світових координат, тож світла однієї частини дороги продовжуються в наступну; тунель, надто короткий, щоб сягнути одного з цих місць, освітлюється один раз, посередині                                                                                                                            |

#### Каналізація села

*села та міста*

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

| Параметр                   | Тип                      | Типове значення   | Що робить                                                                                                                                                                                                                                                                                                                                                                 |
| -------------------------- | ------------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | назва блока              | порожньо          | Блок, яким облицьовується каналізація під вулицями й провулками села: її підлога, дві стіни та стеля. Якщо значення порожнє, каналізація не риється                                                                                                                                                                                                                       |
| `villageSewerDepth`        | ціле число, 4 або більше | `8`               | Наскільки під власною поверхнею вулиці лежить підлога каналізації. Каналізація слідує за вулицею, під якою проходить, тож вулиця, що піднімається, несе каналізацію, що піднімається. Потрібен `villageSewerBlock`                                                                                                                                                        |
| `villageSewerHeight`       | ціле число, 2 або більше | `3`               | Скільки блоків вільного простору над головою стоїть над проходом                                                                                                                                                                                                                                                                                                          |
| `villageSewerWidth`        | ціле число, 3 або більше | `5`               | Наскільки широка каналізація, рахуючи впоперек разом з двома стінами. Парне число округлюється вгору, щоб канал лишався посередині                                                                                                                                                                                                                                        |
| `villageSewerWaterBlock`   | назва блока              | `minecraft:water` | Що заповнює канал посередині. Якщо значення порожнє, канал лишається сухим                                                                                                                                                                                                                                                                                                |
| `villageSewerWalkBlock`    | назва блока              | порожньо          | Чим вимощено проходи з обох боків каналу. Якщо значення порожнє, ходять по облицювальному блока                                                                                                                                                                                                                                                                           |
| `villageSewerLightBlock`   | назва блока              | порожньо          | Блок, вставлений у стелю над каналом як світло. Якщо значення порожнє, нічого не освітлюється                                                                                                                                                                                                                                                                             |
| `villageSewerLightRun`     | ціле число, 1 або більше | `8`               | На скільки блоків одне від одного стоять ці світла. Прив’язані до світових координат, тож світла однієї частини дороги продовжуються в наступну                                                                                                                                                                                                                           |
| `villageSewerLadderBlock`  | текст                    | порожньо          | Блок, яким піднімаються люком, поставлений уздовж шахти від вулиці до стелі каналізації. Якщо значення порожнє, шахта лишається відкритою                                                                                                                                                                                                                                 |
| `villageSewerCoverBlock`   | назва блока              | порожньо          | Блок, що накриває люк, вставлений урівень на вулиці зі сходу на захід, де її перетинає вулиця чи провулок, і на площі, де ця вулиця перетинає кільце каналізації. Звичайний вибір — дерев’яний люк: залізний приймає сигнал редстоуну, і жоден гравець не відкриє його рукою, а це зачиняє каналізацію для них. Якщо значення порожнє, гирло шахти лишається відкритим    |
| `villageSewerMossBlock`    | назва блока              | порожньо          | Другий блок, змішаний в облицювання подекуди, наприклад мохистий камінь серед звичайного. Якщо значення порожнє, каналізація облицьовується одним блоком скрізь                                                                                                                                                                                                           |
| `villageSewerMossChance`   | від 0 до 100             | `25`              | Який відсоток блоків облицювання виходить цим другим блоком. Кидається для кожної позиції блока від зерна світу, тож та сама каналізація завжди виходить такою самою                                                                                                                                                                                                      |
| `villageSewerVineBlock`    | назва блока              | порожньо          | Блок, що висить на внутрішньому боці стін каналізації подекуди, наприклад ліани. Він чіпляється до тієї стіни, біля якої стоїть. Якщо значення порожнє, нічого не підвішується                                                                                                                                                                                            |
| `villageSewerVineChance`   | від 0 до 100             | `20`              | Який відсоток комірок біля стіни його несе. Кидається для кожної позиції блока від зерна світу, тож та сама каналізація завжди висить так само                                                                                                                                                                                                                            |
| `villageSewerWellEntrance` | логічне значення         | `true`            | `true`: петля каналізації під кільцем площі навколо колодязя, через яку проходить каналізація кожної вулиці, і люк на площі вниз на петлю з кожного боку, де її перетинає вулиця зі сходу на захід, тож каналізації становлять єдину з’єднану систему зі входом у центрі міста. `false`: каналізація кожної вулиці закінчується біля колодязя, а на площі немає ходу вниз |

**Каналізація.** Назва `villageSewerBlock` риє каналізацію під кожною вулицею й провулком, на `villageSewerDepth` блоків під власною поверхнею цієї вулиці. Це не окрема мережа: вона йде за вулицями, тож куди йдуть вони, туди йде каналізація, вона піднімається там, де піднімаються вони, а дві каналізації сходяться під перехрестям, бо сходяться вулиці над ними; де вулиця чи провулок закінчується біля іншої, її каналізація йде далі під тією, щоб приєднатися. Розворот і відрізок на мосту каналізації не несуть. Переріз — це облицьована підлога, канал посередині, заповнений `villageSewerWaterBlock`, прохід з кожного боку з покриттям `villageSewerWalkBlock`, `villageSewerHeight` блоків вільного простору над головою та облицьована стеля, завширшки `villageSewerWidth` упоперек разом з двома стінами, а `villageSewerLightBlock` вставляє світло в стелю над каналом кожні `villageSewerLightRun` блоків. Там, де проходка метро проходить крізь глибину каналізації, під вулицею чи поряд із нею, каналізація замуровується суцільною стіною впоперек неї, а будь-яка колія там лишається недоторканою. Каналізація вулиці зупиняється біля петлі навколо колодязя, коли `villageSewerWellEntrance` дорівнює `true`, і біля самого колодязя, коли `false`. Каналізація ніколи не піднімається настільки, щоб зачепити вулицю над нею, а відрізок без місця між вулицею та дном світу пропускається, а не стискається.

#### Залізниці села

*села та міста*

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

| Параметр                         | Тип                      | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                      |
| -------------------------------- | ------------------------ | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | ціле число, 0 або більше | `0`             | Скільки залізничних ліній проходить через місто, прокладених до будь-якої вулиці, тож місто росте навколо них, кожна на всю довжину міста. За villageCitySpacing 1 кожен район є містом і несе власні. 0 не прокладає жодної                                                                                                                                   |
| `villageRailSpacing`             | ціле число, 1 або більше | `48`            | Найменше блоків вільної землі між полотном однієї залізничної лінії та наступної того самого міста. 1 прокладає їх за блок одну від одної, так пакет будує парк паралельних ліній                                                                                                                                                                              |
| `villageRailDirection`           | текст                    | `any`           | Куди йдуть лінії: `ew` зі сходу на захід, `ns` з півночі на південь, `any` кидає для кожного міста. `e`, `w`, `n` і `s` читаються так само                                                                                                                                                                                                                     |
| `villageRailWidth`               | ціле число, 3 або більше | `3`             | Найменша ширина полотна. `3` несе одну колію посередині, а `5` — дві; полотно, в якому просять більше колій, ніж вміщується, розширюється, щоб їх вмістити                                                                                                                                                                                                     |
| `villageRailBlock`               | блок                     | порожньо        | Колія. Якщо значення порожнє, кладуться ванільні рейки, якими їздять вагонетки; будь-який інший блок кладеться як є                                                                                                                                                                                                                                            |
| `villageRailTrackSeat`           | `auto`, `on` або `in`    | `auto`          | Де сидить колія. `auto` садить блок-рейку на насип і вмонтовує будь-який інший блок урівень із поверхнею насипу; `on` завжди кладе її на насип; `in` завжди вмонтовує її в насип. Колія, вмонтована в насип, дає змогу пакетові створити вигляд рейок із залізних блоків чи плит замість рейок вагонеток, а рівний переїзд тоді проходить урівень із покриттям |
| `villageRailBedBlock`            | блок                     | порожньо        | Насип під колією. Якщо значення порожнє, кладеться гравій                                                                                                                                                                                                                                                                                                      |
| `villageRailTieBlock`            | текст                    | порожньо        | Шпала, що кладеться впоперек полотна кожні villageRailTieRun рядів. Якщо значення порожнє, кладуться дубові дошки                                                                                                                                                                                                                                              |
| `villageRailTieRun`              | ціле число, 1 або більше | `2`             | На скільки рядів одна від одної лежать шпали                                                                                                                                                                                                                                                                                                                   |
| `villageRailTracks`              | ціле число, 0 або більше | `0`             | Скільки колій несе одне полотно, пліч-о-пліч на відстані `villageRailTrackGap`. **Полотно розширюється, щоб вмістити їх усі**, тож три колії ділять одне залізничне полотно, а не стають трьома лініями. `0` кладе одну колію на полотно вужче за п’ять і дві на ширше                                                                                         |
| `villageRailTrackGap`            | ціле число, 2 або більше | `2`             | На скільки блоків одна від одної стоять колії на полотні, від центру до центру. `2`, найменше дозволене, лишає один блок полотна між ними, і саме це не дає їм згинатися одна до одної, як це роблять рейки, що торкаються                                                                                                                                     |
| `villageRailShoulderBlock`       | блок                     | порожньо        | Оздоблює крайні колонки насипу, службову доріжку біля колії та залізничну відповідь на тротуар дороги. Якщо значення порожнє, оздоблення не кладеться                                                                                                                                                                                                          |
| `villageRailShoulderWidth`       | ціле число, 0 або більше | `1`             | Скільки колонок завширшки цей насип з кожного боку, додаючись ззовні від `villageRailWidth`. Потрібен `villageRailShoulderBlock`                                                                                                                                                                                                                               |
| `villageRailPowerBlock`          | блок                     | порожньо        | Живлена колія, вмонтована в лінію через кожні `villageRailPowerRun` рядів. Якщо значення порожнє, використовується ванільна живлена рейка; блок, що не є рейкою, просто кладеться туди                                                                                                                                                                         |
| `villageRailPowerBase`           | блок                     | порожньо        | Що лежить під живленою колією, щоб живити її. Якщо значення порожнє, використовується блок редстоуну                                                                                                                                                                                                                                                           |
| `villageRailPowerRun`            | ціле число, 0 або більше | `0`             | Кожні стільки рядів рейка живлення над блоком редстоуну вставляється в колію з ванільних рейок, щоб вагонетка котилася далі. `0` не живить жодної, а будь-яка колія, крім ванільних рейок, цього ігнорує                                                                                                                                                       |
| `villageRailClimb`               | ціле число, 1 або більше | `8`             | Скільки рядів лінія йде рівно на кожен блок, на який піднімається чи спускається. `1` робить ухил таким крутим, як у дороги                                                                                                                                                                                                                                    |
| `villageRailTail`                | ціле число, 0 або більше | `48`            | Наскільки далеко залізнична лінія йде за останній район міста з кожного кінця                                                                                                                                                                                                                                                                                  |
| `villageRailSupportBlock`        | текст                    | порожньо        | Блок стовпа під естакадою, де лінія йде над водою чи проваллям. Якщо значення порожнє, використовуються дубові колоди                                                                                                                                                                                                                                          |
| `villageRailDeckBlock`           | текст                    | порожньо        | Настил, на якому естакада несе полотно. Якщо значення порожнє, використовуються дубові дошки                                                                                                                                                                                                                                                                   |
| `villageRailBarrierBlock`        | блок                     | порожньо        | Огородження вздовж обох країв настилу естакади. Якщо значення порожнє, огородження не ставиться                                                                                                                                                                                                                                                                |
| `villageRailBridgeFrameBlock`    | блок                     | порожньо        | Верхня рама над довгою естакадою: стовп з кожного боку настилу й балка зверху. Кожен ряд, що несе її, також несе свої опорні стовпи вниз до насипу. Якщо значення порожнє, рама не будується                                                                                                                                                                   |
| `villageRailBridgeFrameTopBlock` | блок                     | порожньо        | Балка зверху цієї рами. Якщо значення порожнє, використовується `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                  |
| `villageRailBridgeFrameHeight`   | ціле число, 2 або більше | `4`             | Скільки блоків вільного простору над головою рама лишає над настилом, а балка лежить на один блок вище                                                                                                                                                                                                                                                         |
| `villageRailBridgeFrameRun`      | ціле число, 2 або більше | `24`            | На скільки рядів одна від одної стоять рами, коли естакада досить довга для кількох                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameLeast`    | ціле число, 2 або більше | `24`            | Найкоротша естакада, яка взагалі отримує раму. Коротша естакада лишається простою                                                                                                                                                                                                                                                                              |
| `villageRailTunnelBlock`         | текст                    | порожньо        | Блок, яким облицьовується залізнична лінія там, де вона пробивається крізь пагорб, а не піднімається на нього. Якщо значення порожнє, тунелі не пробиваються                                                                                                                                                                                                   |
| `villageRailTunnelDepth`         | ціле число, 1 або більше | `6`             | Скільки землі має стояти над полотном, перш ніж відрізок пробивається, а не прорізається. Потрібен `villageRailTunnelBlock`                                                                                                                                                                                                                                    |
| `villageRailTunnelLightBlock`    | блок                     | порожньо        | Світло, вмонтоване в стелю залізничного тунелю вздовж його центральної лінії. Якщо значення порожнє, нічого не освітлюється                                                                                                                                                                                                                                    |
| `villageRailTunnelLightRun`      | ціле число, 1 або більше | `8`             | На скільки блоків одне від одного стоять ці тунельні світла, прив’язані до світових координат, щоб частини узгоджувалися                                                                                                                                                                                                                                       |

**Куди йде лінія.** Лінії йдуть паралельно, уздовж осі, яку називає `villageRailDirection`, і розставляються від першого колодязя міста по черзі, спершу з одного боку, потім з другого, кожна лишаючи щонайменше `villageRailSpacing` блоків землі між своїм полотном і полотном наступної. Залізниця починається осторонь від площі та ділянок навколо неї й відсувається вбік, де лягла б уздовж вулиці; метро починається на ряду колодязя й зсувається на найближчу вулицю в межах `villageSubwaySpacing`, тож іде під дорогою. Лінія прокладається до ділянок, тож жодна ділянка не стоїть на відкритій колії, і йде на всю довжину міста та на `villageRailTail` за його останній район з кожного кінця, зупиняючись за сім блоків до будь-якого іншого міста на своєму шляху. Кожен район, яким вона проходить, прокладає власний відрізок, виросло там місто чи ні.

**Ухил.** Залізниця не піднімається, як вулиця. Її полотно йде за землею, згладженою на довгому відрізку, і змінює рівень щонайбільше на один блок кожні `villageRailClimb` рядів; метро йде за землею на `villageSubwayDepth` нижче, а лінія, що ніде вздовж неї не може тримати цієї глибини, на шести блоках місця, яких потребує її облицювання над дном світу, не прокладається взагалі. Де земля обривається більш ніж на три блоки або її вкриває вода, лінія йде на естакаді: настил з `villageRailDeckBlock` із колією на ньому чи в ньому, без шпал і насипу, на стовпах `villageRailSupportBlock` під обома краями кожні чотири ряди, кожен стовп іде вниз до твердої землі щонайбільше на 24 блоки. Де земля піднімається, лінію прорізають відкрито або пробивають `villageRailTunnelBlock`, щойно земля над полотном стоїть `villageRailTunnelDepth` завглибшки дванадцять рядів чи більше; проходка триває, доки блок землі ще покриває її зверху. Відкрита виїмка з водою в межах трьох блоків від неї облицьовується стінами тунельного облицювання до води, а земля поряд із полотном підсипається там, де обривається. Чотири блоки лишаються вільними над полотном уздовж усієї лінії. Естакада лежить на одній висоті від кінця до кінця, а полотно по обидва боки від неї виходить пандусом на цю висоту; де утримання естакади рівною та швидкість підйому розходяться, перемагає рівність, і пандус біля неї може переходити на сходинку раніше, ніж каже `villageRailClimb`. Естакада з `villageRailBridgeFrameLeast` рядів чи більше несе верхні рами, щойно `villageRailBridgeFrameBlock` називає блок, на `villageRailBridgeFrameRun` рядів одна від одної та розподілені симетрично відносно середини естакади, і кожен ряд, що несе одну, несе й свої опорні стовпи. Ряд, де вулиця перетинає лінію, лишається без рами.

**Перетини.** Вулиця перетинає лінію прямо. На перетині лінія тримається рівною через вулицю й на ряд за нею з кожного боку, а вулицю підганяють до лінії, ніколи навпаки, виводячи пандусом на цей рівень із власним нахилом. Покриття зберігає поверхню, а колія йде через нього на блок вище або врівень із ним, коли `villageRailTrackSeat` садить колію в полотно, тож вагонетка перетинає вулицю, а селянин перетинає колію. Лінія, пробита під вулицею, що стоїть на шість блоків чи більше над нею, не перетинається взагалі: вулиця зберігає власний ухил і проходить над тунелем. Ця висота читається із землі вулиці, згладженої так, щоб підніматися щонайбільше на блок за ряд, до того, як її утримає будь-який перетин, колодязь чи залізниця.

**Пороги.** Сходинка перед кожними дверима ділянки підсипається землею там, де земля обривається, а кам’яна сходинка, що стоїть над водою, оздоблюється `villagePathVergeWaterBlock`.

**Колія.** Коли `villageRailBlock` порожній, колія — це ванільна рейка, повернута вздовж лінії, а `villageRailPowerRun` ставить рейку живлення, ввімкнену, над блоком редстоуну кожні стільки рядів, тож вагонетка проїздить усю лінію; колія, вставлена в полотно, рейок живлення не несе. Пакет, що хоче залізні блоки, ґрати чи щось інше, називає їх натомість: блок з віссю, наприклад колода, повертається вздовж лінії, а будь-який інший кладеться як є. Кожен блок рейки, метро, станції та каналізації може нести свій стан у дужках, а «Суміш блоків» вище називає налаштування, з яких зважена суміш добирається блок за блоком.

#### Метро села

*села та міста*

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

| Параметр                        | Тип                      | Типове значення | Що робить                                                                                                                                                                                                                                                                                                     |
| ------------------------------- | ------------------------ | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | ціле число, 0 або більше | `0`             | Скільки ліній підземної залізниці риє місто. 0 не риє жодної й нічого не кидає, тож місто розкладається точно так, як без них                                                                                                                                                                                 |
| `villageSubwayDepth`            | ціле число, 6 або більше | `24`            | Наскільки під поверхнею лежить полотно. Лінія виводиться за ухилом із землі над нею, тож іде за рельєфом на цій глибині, а не рівно                                                                                                                                                                           |
| `villageSubwaySpacing`          | ціле число, 1 або більше | `64`            | На якій відстані одна від одної тримаються лінії метро міста                                                                                                                                                                                                                                                  |
| `villageSubwayDirection`        | текст                    | `any`           | Куди йдуть лінії метро: ew зі сходу на захід, ns з півночі на південь або any для кидка на кожне місто                                                                                                                                                                                                        |
| `villageSubwayWidth`            | ціле число, 3 або більше | `3`             | Наскільки широке полотно, до насипів                                                                                                                                                                                                                                                                          |
| `villageSubwayBlock`            | блок                     | порожньо        | Блок колії. Якщо значення порожнє, кладеться ванільна рейка                                                                                                                                                                                                                                                   |
| `villageSubwayTrackSeat`        | рядок                    | `auto`          | Чи колія лежить на полотні, у ньому, чи `auto`, щоб вирішив блок                                                                                                                                                                                                                                              |
| `villageSubwayBedBlock`         | блок                     | порожньо        | Блок, з якого складається полотно. Якщо значення порожнє, використовується гравій                                                                                                                                                                                                                             |
| `villageSubwayTieBlock`         | блок                     | порожньо        | Блок, що кладеться впоперек полотна як шпали. Якщо значення порожнє, використовуються дошки                                                                                                                                                                                                                   |
| `villageSubwayTieRun`           | ціле число, 1 або більше | `2`             | На скільки блоків одна від одної лежать шпали                                                                                                                                                                                                                                                                 |
| `villageSubwayTracks`           | ціле число, 0 або більше | `0`             | Скільки паралельних колій несе полотно. 0 бере стільки, скільки дозволяє ширина                                                                                                                                                                                                                               |
| `villageSubwayTrackGap`         | ціле число, 2 або більше | `2`             | На якій відстані одна від одної лежать паралельні колії                                                                                                                                                                                                                                                       |
| `villageSubwayShoulderBlock`    | блок                     | порожньо        | Блок з обох боків полотна. Якщо значення порожнє, насип не лишається                                                                                                                                                                                                                                          |
| `villageSubwayShoulderWidth`    | ціле число, 0 або більше | `1`             | Наскільки широкий цей насип                                                                                                                                                                                                                                                                                   |
| `villageSubwayPowerBlock`       | блок                     | порожньо        | Блок колії живлення. Якщо значення порожнє, використовується ванільна рейка живлення                                                                                                                                                                                                                          |
| `villageSubwayPowerBase`        | блок                     | порожньо        | Блок, що ставиться під колію живлення, щоб її запитувати. Якщо значення порожнє, використовується блок редстоуну                                                                                                                                                                                              |
| `villageSubwayPowerRun`         | ціле число, 0 або більше | `0`             | На скільки блоків одна від одної стоять колії живлення. 0 не кладе жодних                                                                                                                                                                                                                                     |
| `villageSubwayTunnelBlock`      | текст                    | порожньо        | Блок, яким облицьовується тунель: стіни з обох боків і стеля над ним. Якщо значення порожнє, тунель і його станції риються без облицювання                                                                                                                                                                    |
| `villageSubwayTunnelLightBlock` | блок                     | порожньо        | Блок, вставлений у стелю тунелю як світло. Якщо значення порожнє, нічого не освітлюється                                                                                                                                                                                                                      |
| `villageSubwayTunnelLightRun`   | ціле число, 1 або більше | `8`             | На скільки блоків одне від одного стоять ці світильники, прив’язані до світових координат, щоб частини узгоджувалися                                                                                                                                                                                          |
| `villageSubwayClimb`            | ціле число, 1 або більше | `8`             | Скільки блоків лінія йде, перш ніж зможе перейти на один блок вгору чи вниз                                                                                                                                                                                                                                   |
| `villageSubwayTail`             | ціле число, 0 або більше | `48`            | Наскільки далеко за власні частини міста лінія йде, перш ніж зупинитися                                                                                                                                                                                                                                       |
| `villageSubwaySurfaces`         | ціле число, від 0 до 100 | `25`            | Шанс зі ста, що лінія метро піднімається на поверхню з одного кінця й продовжується звідти як звичайна залізниця: тунель позаду, відкрита колія попереду. Підйом займає villageSubwayClimb рядів на блок, тож глибока лінія витрачає на підйом довгий відрізок. 0 тримає кожне метро похованим на всю довжину |

**Вихід на поверхню.** `villageSubwaySurfaces` — це шанс зі ста, що лінія, замість лишатися похованою від кінця до кінця, піднімається на поверхню з одного кінця й продовжується звідти як звичайна залізниця: тунель позаду, відкрита колія попереду. Підйом підкоряється `villageSubwayClimb`, один блок на стільки рядів, тож лінія завглибшки `villageSubwayDepth` витрачає на один лише пандус глибину, помножену на підйом, рядів і потребує гідного відрізка за ним, щоб заслужити назву; лінія без місця для обох просто лишається під землею. Підйом починається не ближче за дальній кінець вулиць, під якими йде лінія, тож вона виходить за вулицями міста, а не крізь них, а ділянка, що стоїть на відрізку, який виходить, поступається їй місцем. Станції займаються після того, як підйом вирішено, і тримаються подалі від пандуса. Коли `villageSubwayTunnelBlock` порожній, проходка, її станції та сходи риються без облицювання.

#### Станції метро

*села та міста*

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

| Параметр                     | Тип                      | Типове значення        | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------- | ------------------------ | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | ціле число, 0 або більше | `0`                    | Яка довжина камери станції в блоках; центр камери припадає на ряд, у якому лінія проходить найближче до колодязя. 0 означає, що станцій немає взагалі                                                                                                                                                                                                                                                                         |
| `villageSubwayStationRun`    | ціле число, 0 або більше | `0`                    | Через скільки блоків одна від одної розташовані подальші станції вздовж лінії, після тієї, що найближча до першого колодязя міста. 0 будує лише станцію біля колодязя                                                                                                                                                                                                                                                         |
| `villageSubwayPlatformWidth` | ціле число, 0 або більше | `3`                    | Наскільки камера розширена з кожного боку від ложа, щоб утворити платформу                                                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayPlatformBlock` | блок                     | порожньо               | Блок, яким викладено підлогу платформи. Якщо порожньо, це підлога з облицювання тунелю                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayRailingBlock`  | блок                     | `minecraft:iron_bars`  | Блок, яким огороджено верх сходів станції там, де вони виходять на вулицю, щоб ніхто не зайшов у колодязь. Якщо значення порожнє, верх сходів лишається без огорожі                                                                                                                                                                                                                                                           |
| `villageSubwayBenchBlock`    | блок                     | `minecraft:oak_stairs` | Сидіння лавок, поставлених на платформі станції та біля верху її сходів. Блок сходів повернено від лінії, і він виглядає як лавка; підійде будь-який блок. Якщо порожньо, лавок немає                                                                                                                                                                                                                                         |
| `villageSubwayBenchEndBlock` | блок                     | `minecraft:oak_log`    | Підлокітники з обох кінців лавки станції. Якщо значення порожнє, сидіння лишається без них з обох кінців                                                                                                                                                                                                                                                                                                                      |
| `villageSubwayBenchLength`   | ціле число, від 0 до 32  | `5`                    | Яка довжина лавки станції разом з підлокітниками. `0` означає, що лавок немає                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayStation`       | текст                    | порожньо               | Структура з теки structures пакета, що править за станцію: її шахта, сходи та вхід з вулиці. Збудуйте її вручну у світі, збережіть структурним блоком і скопіюйте файл до пакета: тверді клітинки кладуться, а клітинки повітря вирізаються, тож форма і є самою спорудою, а не її описом. Якщо порожньо, станцій немає взагалі, а назва, яку не вдається завантажити, дає один запис про помилку в журналі й нічого не будує |
| `villageSubwayStationFoot`   | ціле число, від 0 до 64  | `4`                    | Скільки шарів біля основи споруди станції кладуться один раз, перед частиною, що повторюється. Тут розміщені підлога й прохід назовні до платформи                                                                                                                                                                                                                                                                            |
| `villageSubwayStationRepeat` | ціле число, від 0 до 64  | `12`                   | Скільки шарів споруди станції повторюються, тож одна споруда підходить для будь-якої глибини: шахта росте цілими копіями цієї смуги, а коридор поглинає залишок. Це має бути повний оберт сходів, інакше марші не з’єднаються. `0` означає, що споруда ніколи не росте                                                                                                                                                        |

**Станції.** Лінія метро отримує станції, лише коли `villageSubwayStation` називає споруду, яка завантажується: коли значення порожнє, немає ні камери, ні сходів, ні входу, а назва, яку не вдається завантажити, дає один запис про помилку в журналі й нічого не будує. Коли споруду названо, лінія отримує станцію в ряду першого колодязя міста, щойно задано `villageSubwayStationLength` і `villageSubwayPlatformWidth`, а наступні станції з’являються через кожні `villageSubwayStationRun` блоків уздовж неї. Кожна зсувається до 48 блоків в обидва боки, щоб знайти місце для своєї споруди біля вулиці, яка йде вздовж лінії на всю довжину цього місця, поза будь-якою вулицею, колодязем і площею та щонайменше на довжину станції плюс сім блоків від станції, що вже зайняла місце; ділянка, яка стоїть на цьому місці, поступається, а станцію, для якої такого місця немає, пропускають. Лінія без станції не відкриває камери, тож камери без входу ніколи не буде. Камера тримається рівною по всій довжині: ложе розширене на `villageSubwayPlatformWidth` з кожного боку, підлога з `villageSubwayPlatformBlock`, стіни й стеля з облицювання тунелю, освітлення від власних `villageSubwayTunnelLightBlock` і `villageSubwayTunnelLightRun` тунелю, а обидва кінці перегороджені стіною впоперек проходки. Від платформи коридор веде до споруди станції, яка здіймається до вулиці поряд із дорогою, ніколи не під нею; споруда виходить на рівень найближчої вулиці в межах восьми блоків, тобто той, який ця вулиця тримає на землі, а не будь-якого настилу чи рампи над нею, або на висоту землі, де вулиці немає, і її пропускають, коли місто будується там, де це менш ніж на три блоки над платформою, де споруда не здужає підйому навіть нарощена, або де її коридор до платформи перевищив би 32 блоки; журнал вказує, яка з причин. Земля між цією вулицею та спорудою доводиться до тієї самої висоти, засипається там, де обривається, і розчищається вгорі, тож до станції заходять просто з дороги. На платформі стоїть лавка з `villageSubwayBenchBlock` з підлокітниками з `villageSubwayBenchEndBlock`, завдовжки `villageSubwayBenchLength`.

**Станція, збудована вручну.** `villageSubwayStation` називає файл структури, що править за станцію; так пакет постачає форму, яку хтось збудував, а не описану в налаштуваннях. Збудуйте її у світі, збережіть її за допомогою структурного блока (розміром на всю станцію разом із повітрям, з увімкненим параметром «Уключати сутності»), скопіюйте файл із теки світу `generated/<namespace>/structures/` до теки пакета `<namespace>/structures/` і розмістіть разом із пакетом. Там, де станція відкрита, використовуйте повітря, а не структурну порожнечу: її блоки кладуться так, як збудовано, клітинки губки стають облицюванням тунелю, клітинки повітря вирізаються, а все, що в ній стоїть, наприклад вагонетка чи стійка для обладунків, переноситься разом із нею. Її розміщують від кута місця станції. Одна споруда підходить для будь-якої глибини, бо її середина повторюється: `villageSubwayStationFoot` шарів кладуться один раз унизу й несуть підлогу та прохід до платформи, а далі цілі копії наступних `villageSubwayStationRepeat` шарів складаються вгору, доки споруда не дістане вулиці. Ця смуга має складати повний оберт сходів, інакше марші не зустрінуться там, де сполучаються дві копії. Коридор заввишки два блоки веде від проходу вниз до платформи й повертає назад уздовж камери там, де спуск задовгий для прямого; ґрунт над головою споруди розчищається на вісім блоків угору, огорожа з `villageSubwayRailingBlock` обрамляє отвір на рівні вулиці, а поряд стоїть лавка. Споруда, яку не вдається завантажити, не будує жодної станції ніде й дає один запис про помилку в журналі; станцію, яку її споруда не може підняти до вулиці, пропускають під час планування міста, без камери, і журнал вказує причину. Споруда має власний вихід на вулицю.

#### Залізничні зв’язки

*села та міста*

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

| Параметр                       | Тип                      | Типове значення | Що робить                                                                                                                                                                                                     |
| ------------------------------ | ------------------------ | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false               | `false`         | `true`: сполучає сусідні міста, перші лінії яких дивляться одна на одну через шов. Потребує `villageRailLines` або `villageSubwayLines` у пакеті без наземних ліній. `false`: сполучень через шов не робиться |
| `villageRailLinkLeast`         | ціле число, 0 або більше | `128`           | Найкоротший прокладений зв’язок: відгалуження плюс магістраль плюс відгалуження, у блоках                                                                                                                     |
| `villageRailLinkMost`          | ціле число, 0 або більше | `1024`          | Найдовший прокладений зв’язок: відгалуження плюс магістраль плюс відгалуження, у блоках                                                                                                                       |
| `villageRailLinkBridgeMost`    | ціле число, 0 або більше | `96`            | Найдовший міст, який може знадобитися зв’язку. Зв’язок через ширшу воду чи глибший обрив не прокладається                                                                                                     |
| `villageRailLinkTunnelMost`    | ціле число, 0 або більше | `192`           | Найдовший тунель, який може знадобитися зв’язку там, де `villageRailTunnelBlock` пробиває тунелі. Зв’язок, якому довелося б пробивати далі, не прокладається                                                  |
| `villageRailLinkStation`       | текст                    | `both`          | Станція на кожному відгалуженні безпосередньо перед магістраллю: `both` кладе платформу з обох боків лінії, `one` одну платформу ліворуч від потяга, що прибуває на магістраль, `none` не будує жодної        |
| `villageRailLinkStationLength` | ціле число, 0 або більше | `16`            | Скільки рядів завдовжки платформи станцій. `0` означає, що станцій немає                                                                                                                                      |
| `villageRailLinkPlatformWidth` | ціле число, 0 або більше | `3`             | Яка ширина кожної платформи в блоках                                                                                                                                                                          |
| `villageRailLinkPlatformBlock` | блок                     | порожньо        | Блок, з якого збудовано платформи. Якщо порожньо, це кам’яні цеглини                                                                                                                                          |

**Що таке зв’язок.** Залізничні зв’язки об’єднують сусідні міста в одну мережу. Міста закладаються по одному на клітинку міської сітки (`villageCitySpacing`), а зв’язок іде вздовж шва між двома клітинками: перша лінія кожного міста продовжується за свій хвіст як відгалуження, прямо до шва, і сходиться з магістраллю, прокладеною вздовж шва під прямим кутом. Магістраль іде від одного відгалуження до другого й ніколи не виходить за жодне з них. Вона потребує `villageRailLines` або `villageSubwayLines` у пакеті без наземних ліній і типово `false`.

**Які міста сполучаються.** Два міста сполучаються, лише коли стоять у сусідніх клітинках, їхні перші лінії йдуть по осі, що перетинає шов між ними, а весь зв’язок, виміряний від колодязя до колодязя вздовж колії, має довжину між `villageRailLinkLeast` і `villageRailLinkMost` блоків. Кожна частина рішення обчислюється із зерна світу та двох місць міст, тож результат однаковий, яке б місто чи чанк не створювалося першим. Зв’язок, який не можна збудувати цілим, не прокладається зовсім і ніколи не будується наполовину: такий, якому знадобився б довший міст чи тунель, ніж дозволяють налаштування, який вийшов би за межу світу, наткнувся б на лісовий особняк, поставив би два міста ближче, ніж дозволяє `structureSeparation`, або підвів би з’єднання надто близько до кута клітинок. Магістраль прокладається лише до міста, яке справді закладено: коли ліміт, як-от `structureMost`, зупиняє сусіда або він виростає надто малим, щоб лишитися, не будується ні половина магістралі, ні відгалуження за власним хвостом міста. Закріплені міста сполучаються так само, по одному на клітинку; клітинка з двома закріпленнями не сполучається жодним. Інші міста, зростаючи, тримаються осторонь відгалужень і магістралі зв’язку так само, як тримаються осторонь одне одного.

**Ухил.** Відгалуження й магістралі є залізничними лініями, і їх планують за ухилом, перекидають мостами, пробивають тунелями та перетинають точно так само, як міську лінію, за допомогою `villageRailClimb` і налаштувань естакади та тунелю вище. Там, де відгалуження сходиться з магістраллю, обидві лежать рівно, як і станція поруч.

**Розв’язка.** Відгалуження приєднується лише до ближньої колії магістралі. Ця колія розривається там, де її зустрічає середина відгалуження, ліва колія відгалуження повертає в неї ліворуч, а права повертає праворуч, а дальня колія йде прямо. З двома коліями, магістраллю вгорі та відгалуженням, що йде знизу:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` це ложе, `o` це колія. Там, де два відгалуження прибули б за кілька блоків одне від одного, перша лінія другого міста зсувається, щоб вирівнятися з першою, і вони сходяться хрестовиною: кожне відгалуження вливається лише у свою ближню колію точно так, як описано вище, обидві колії магістралі розриваються в центрі відгалуження, і жодна рейка не перетинає іншу:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Однокольова магістраль не має другої колії, яку можна дати іншому відгалуженню, тож зв’язок, відгалуження якого зійшлися б лоб у лоб на одній колії, не прокладається. З однією колією колія відгалуження повертає в колію магістралі ліворуч, а колія магістралі за цим вигином закінчується біля нього. Вигини задаються із зафіксованою формою, тож ванільна рейка повертає там, де намальовано розв’язку, і ніде більше.

**Станції.** Останні ряди відгалуження перед розв’язкою є станцією: платформи з `villageRailLinkPlatformBlock` врівень із рейкою, огороджені вздовж зовнішнього краю `villageSubwayRailingBlock`, з лавкою з `villageSubwayBenchBlock` посередині кожної платформи.

**Метро.** У пакеті лише з лініями метро зв’язок несе першу лінію метро міста. Лінія виходить із землі до магістралі, з рампою завдовжки `villageSubwayDepth` разів `villageSubwayClimb` рядів, і досягає станції та розв’язки на поверхні; місто такого роду сполучається лише з одного боку, з того, де зв’язок коротший, а магістраль є наземною залізницею, збудованою за налаштуваннями `villageRail`. Там, де відгалуженню бракує місця для цієї рампи та її станції, магістраль натомість спускається до метро: весь зв’язок, відгалуження й магістраль, лишається під землею на `villageSubwayDepth`, будується за налаштуваннями `villageSubway` і сходиться в тій самій розв’язці без станції.

#### Оздоблення села

*села та міста*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Параметр              | Тип                     | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------------- | ----------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | список                  | порожньо        | Оздоблення, розкидане вздовж вулиць міста, у вигляді пар name=weight, що називають worldgen із пакета, mypack:street_flowers=2. Назва empty означає частку місць, що лишаються голими, а запис, написаний не як name=weight, пропускається. Кожні villageDecorSpacing блоків узбіччя з кожного боку вулиці, типово три, кидають жереб за списком, на землі там, якою б високою вона не була, але не в тунелі, не під ділянкою, не на площі й не ближче ніж за два блоки від дверей. Якщо значення порожнє, нічого не розкидається |
| `villageDecorSpacing` | ціле число, від 1 до 16 | `3`             | Крок між місцями оздоблення вздовж кожного боку вулиці, у блоках. Обмежується від 1 до 16. Шаблон, ширший за крок, може тіснити сусіда                                                                                                                                                                                                                                                                                                                                                                                            |

### Структури

*що робить кожна група*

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

`control.structures` визначає цю групу. Вимкнені ванільні структури, їхній інтервал, відстань між ними, відстань від спавну, біоми, спавни, закріплення та адаптація рельєфу.

| Параметр                        | Тип                                           | Типове значення                                                              | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------- | --------------------------------------------- | ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | список                                        | порожньо                                                                     | Як далеко одна від одної закладаються ванільні структури, у чанках, як записи structure=chunks: назви з 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities і villages або будь-який id набору структур, як-от pillager_outposts. Для mineshafts число означає один чанк на стільки; для strongholds це відстань між кільцями. Незерські фортеці мають власну сітку, якої інтервал netherbridges не торкається                                                                                                                                                                                                                                                                                                                         |
| `structureSeparation`           | список                                        | порожньо                                                                     | Найменша відстань між двома такими структурами, у чанках, як записи structure=chunks; для strongholds це розкид кілець. Temples, mineshafts і netherbridges мають власну відстань, якої це не торкається. Для monuments відстань, не менша за інтервал, зменшується до інтервалу мінус один, про що повідомляє журнал                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structureMost`                 | список                                        | порожньо                                                                     | Найбільша кількість сіл, яку може вмістити вимір, як villages=count (наприклад, villages=100); інші структури не обмежуються: коли закладено стільки, жоден чанк не закладає наступне, окрім чанків, закріплених через structureAt. 0 або відсутній запис не задає стелі                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structureSpawners`             | список `structure=entity`                     | порожньо                                                                     | Кого породжує породжувач монстрів усередині ванільної структури, через кому для випадкового вибору на породжувач монстрів. Породжувач монстрів ставлять чотири структури: підземелля, шахти, незерські фортеці та твердині                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `structureMinDistanceFromSpawn` | список                                        | порожньо                                                                     | На якій відстані від спавну світу починається структура, у блоках, як записи structure=blocks. Вимірюється від точки спавну світу; поки новий світ ще обирає її, від worldSpawn пакета, коли його задано, інакше від початку координат світу                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `structureBiomes`               | список                                        | порожньо                                                                     | Де структура може генеруватися, як записи structure=biome,biome з id біомів, назвами, які показує гра, як-от Birch Forest, голими ванільними назвами, як-от desert, або типами біомів, як-от SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `structureBiomesAreBlacklist`   | список `structure=true` або `structure=false` | порожньо                                                                     | Напрямок списку біомів кожної структури                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structureSpawns`               | список                                        | порожньо                                                                     | Мобів, яких породжує структура, що б не казав біом, як записи structure=namespace:entity:weight:least:most через кому. Список замінює власний список мобів структури цілком, якого б виду не був кожен моб; порожній список після = не породжує нікого                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureAt`                   | список `structure=x,z`                        | порожньо                                                                     | Закріплює структуру в точному місці. Див. [Структури в точних місцях](07-generating-the-world.md#структури-в-точних-місцях)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureAdaptation`           | список                                        | особняки `beard_thin`; кожна інша структура зберігає свою ванільну адаптацію | Як рельєф пристосовується до структури, як записи structure=mode з режимами none, bury, beard_thin, beard_box і encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `terrainAdaptation`             | логічне значення                              | `false`                                                                      | `true`: кладе власні вулиці міст RDPL, вписані в рельєф, а не на опорах над кожною западиною, і читає з ними параметри villagePath і villageRail. Змінює рельєф, тож світ, створений із цим параметром, відрізняється від створеного без нього. Міста закладаються, як визначає villageCitySpacing, а за 0 їх немає. `false`: RDPL не кладе власних міських вулиць                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePieces`                 | список                                        | порожньо                                                                     | Ділянки села, названі тут, по одній на рядок, повним id файлу villages, як-от mypack:smithy, його голою назвою або назвою структури, яку будує ділянка за шаблоном. Поки `villagePiecesAreBlacklist` дорівнює `true`, структура, названа тут, також лишається порожньою всюди, де її завантажує гра, включно з ванільними будинками сіл, як-от minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePiecesAreBlacklist`     | логічне значення                              | `true`                                                                       | `true`: ділянки з villagePieces блокуються. `false`: будуються лише ці ділянки                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageBlocks`                 | список                                        | порожньо                                                                     | Блоки, з яких будуються ділянки села, як пари original=replacement, minecraft:cobblestone=mypack:ruby_brick. Будь-яка сторона може мати стан у квадратних дужках, якому оригінал тоді має відповідати точно. Пара може додати шанс зі ста, minecraft:cobblestone=minecraft:mossy_cobblestone,20, який зважується від зерна світу там, де кладеться блок, at=block, щоб діяти лише там, де стоїть цей блок, і under=block, щоб лише над ним. Пари без шансу чи умови застосовуються першими, тож умовна пара може вивітрити їхній результат. Вона керує фермами та ванільними будинками села, які будує місто; вулиці, колодязі, ліхтарі та структури ваших шаблонних ділянок ніколи не змінюються. Якщо значення порожнє, кожен блок лишається таким, яким його покладено |

### Спавн

*що робить кожна група*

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

`control.spawning` визначає цю групу. Ліміти спавну мобів, частота ворожих спавнів і межа світла.

| Параметр                      | Тип                          | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------- | ---------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | число, від 0.0 до 4.0        | `1.0`           | Множник ворожого спавну на поверхні вдень, де `1.0` означає ваніль, тож денний спавн на поверхні можна вимкнути, не чіпаючи печер                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `surfaceNightMonsterRate`     | число, від 0.0 до 4.0        | `1.0`           | Те саме для поверхні вночі                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `undergroundDayMonsterRate`   | число, від 0.0 до 4.0        | `1.0`           | Те саме під землею вдень                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `undergroundNightMonsterRate` | число, від 0.0 до 4.0        | `1.0`           | Те саме під землею вночі                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `monsterCap`                  | ціле число, від -1 до 1000   | `-1`            | Скільки ворожих мобів може бути завантажено одночасно. У ваніль 70, а `-1` залишає як є                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `creatureCap`                 | ціле число, від -1 до 1000   | `-1`            | Те саме для пасивних тварин. У ваніль 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `ambientCap`                  | ціле число, від -1 до 1000   | `-1`            | Те саме для кажанів і подібних. У ваніль 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `waterCreatureCap`            | ціле число, від -1 до 1000   | `-1`            | Те саме для кальмарів. У ваніль 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `monsterSpawnLight`           | ціле число, від -1 до 15     | `-1`            | Найяскравіше світло блока, за якого ворожий моб ще може заспавнитися, понад ванільні перевірки. -1 залишає лише ванільне правило. Породжувачів монстрів це не стосується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `skyAnimals`                  | логічне значення             | `true`          | `true`: спавняться природним шляхом моби, що не є монстрами, на небесній землі над ванільним рельєфом, передусім на небесних островах. `false` тримає тварин, кажанів і всіх інших мобів, що не є монстрами, на землі внизу. Породжувачів монстрів це не стосується                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `threatItems`                 | список                       | порожньо        | Предмети, що підвищують рівень загрози гравця, як записи item=level,count з необов’язковим ,each або ,batch наприкінці, наприклад minecraft:diamond_sword=5,1 або minecraft:diamond=1,16,batch. Each, типовий режим, додає рівень за кожен предмет у руках, рахуючи не більше за count; batch додає рівень один раз на кожні count предметів. Кількість понад розмір стека предмета обрізається до розміру стека. Носієм є кожна завантажена сутність із предметами: основний інвентар, броня та друга рука гравця, випущений стек, усе з інвентарем предметів, як-от мул зі скринею чи вагонетка зі скринею, а також предмети в руках і броня інших мобів. Порожній список вимикає рівень загрози. |
| `threatLevels`                | список                       | порожньо        | Показники, з яких починається кожна смуга, за зростанням, тож `10, 25, 50` дають три смуги. Порожній список вимикає рівень загрози                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `threatMost`                  | ціле число, від -1 до 100000 | `-1`            | Обмежує показник. `-1` залишає його без обмеження                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `threatSpawnRate`             | число, від 0.0 до 8.0        | `1.0`           | Масштабує ворожий спавн у межах 128 блоків від носія у верхній смузі, поверх інших частот, а нижчі смуги беруть пропорційну частку                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `threatNotice`                | число, від 0.0 до 64.0       | `0.0`           | На скільки блоків далі ворожі моби, ванільні включно, бачать носія у верхній смузі, знову ж розподілено по нижчих смугах                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `threatSays`                  | список `band=message`        | порожньо        | Рядки, що показуються жовтим, коли змінюється власна смуга гравця; смуга `0` це рядок про повернення нижче першої смуги                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

### Корінна порода

*що робить кожна група*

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

`control.bedrock` визначає цю групу. Пласка корінна порода та її списки вимірів і біомів.

| Параметр                            | Тип                      | Типове значення                                                                          | Що робить                                                                                                                                                                                                                                           |
| ----------------------------------- | ------------------------ | ---------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | логічне значення         | `false`                                                                                  | `true`: замінює зубчасту корінну породу на дні світу пласкими шарами. Лише нові чанки, якщо `flatBedrockRetrogen` не `true`. `false`: корінна порода лишається зубчастою                                                                            |
| `flatBedrockDimensions`             | список                   | `["minecraft:overworld"]`                                                                | Виміри, у яких вирівнювати, за id. Порожній список означає кожен. Вимір, який інший мод визначає у файлі виміру, працює за id так само; вимір, створений у коді, пише попередження в журнал і лишається як є                                        |
| `flatBedrockDimensionsAreBlacklist` | логічне значення         | `false`                                                                                  | `true`: вирівнювання пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                                               |
| `bedrockLayers`                     | ціле число, від 1 до 5   | `1`                                                                                      | Скільки шарів корінної породи залишається                                                                                                                                                                                                           |
| `flatBedrockBiomes`                 | список назв біомів       | порожньо                                                                                 | Біоми, у яких вирівнювати, за зручною або реєстровою назвою. Порожній список означає кожен біом                                                                                                                                                     |
| `flatBedrockBiomesAreBlacklist`     | логічне значення         | `false`                                                                                  | `true`: вирівнювання пропускає перелічені біоми. `false`: застосовується лише до них                                                                                                                                                                |
| `flatBedrockRoof`                   | логічне значення         | `false`                                                                                  | `true`: вирівнює також стелю з корінної породи там, де вона є у вимірі, як-от дах Незеру. `false`: стеля з корінної породи лишається зубчастою                                                                                                      |
| `flatBedrockFiller`                 | блок                     | порожньо                                                                                 | Чим замінюється прибрана корінна порода. Якщо значення порожнє, вибір залежить від виміру: камінь, незерак, ендерняк                                                                                                                                |
| `flatBedrockFillers`                | список `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Заповнювач для кожного виміру, що перевизначає `flatBedrockFiller` для названих вимірів                                                                                                                                                             |
| `flatBedrockBiomeTypes`             | список                   | порожньо                                                                                 | Типи біомів, у яких вирівнювати корінну породу, поряд із flatBedrockBiomes, за тегом біому, як-от minecraft:is_ocean, або за назвою типу з 1.12.2, як-от OCEAN. flatBedrockBiomesAreBlacklist охоплює і їх                                          |
| `flatBedrockRetrogen`               | логічне значення         | `false`                                                                                  | `true`: вирівнює корінну породу також у чанках, які вже існують. Кожен чанк обробляється один раз і пам’ятає це, а скасувати цього не можна: початковий візерунок ніде не записано. `false`: чанки, які вже існують, зберігають свою корінну породу |
| `flatBedrockRetrogenKey`            | текст                    | `0000`                                                                                   | Змініть, щоб знову зробити кожен чанк придатним для вирівнювання корінної породи                                                                                                                                                                    |

### Повільні такти далеко

*що робить кожна група*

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

`control.entities` визначає цю групу. Повільніший темп сутностей, далеких від усіх гравців.

| Параметр              | Тип                        | Типове значення           | Що робить                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | -------------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | логічне значення           | `true`                    | `true`: давати такти сутностям, далеким від усіх гравців, рідше. Жодна не лишається без тактів, вони лише йдуть повільніше. `false`: кожна сутність виконує такти в повному темпі                                                                                                                                                                         |
| `slowedKinds`         | список                     | `["items", "experience"]` | Яким видам дають менше тактів: items, experience, projectiles, останні це стріли, тризуби, кинуті сніжки, яйця, зілля, пляшечки зачарування та перлини Енду, а також плювки лам. Усе, що мислить само, завжди сповільнюється іншим способом, без згадки тут: воно рідше обирає, що робити далі, але рухається щотакту. Механізми ніколи не сповільнюються |
| `slowDistance`        | ціле число, від 64 до 4096 | `192`                     | На якій відстані від найближчого гравця, у блоках, чанк починає сповільнюватися. Гра перестає повідомляти гравцеві про більшість сутностей далі 64, тож нижче цього нічого                                                                                                                                                                                |
| `slowRate`            | ціле число, від 1 до 20    | `4`                       | Один такт з такої кількості дістається сповільненому чанку. 1 означає жодного сповільнення, 20 означає раз на секунду                                                                                                                                                                                                                                     |
| `neverSlowed`         | список                     | порожньо                  | Сутності, які не чіпають, як би далеко вони не були, у вигляді namespace:name                                                                                                                                                                                                                                                                             |
| `slowRecheck`         | ціле число, від 1 до 100   | `20`                      | Як часто, у тактах, відстань до найближчого гравця обчислюється знову. Кожен гравець враховується сам за себе, тож той, хто далеко сам, усе одно має навколо себе власний тихий простір                                                                                                                                                                   |

### Земля, утримання та повідомлення моду

*що робить кожна група*

`control.chunks` визначає цю групу. Радіус чанків спавну, попередня генерація, retrogen і скидання, привітання, картка повідомлень і спливні сповіщення гри.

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

| Параметр                      | Тип                          | Типове значення                          | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------- | ---------------------------- | ---------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | логічне значення             | `false`                                  | `true`: наздоганяє наявні чанки за записами worldgen із \"retrogen\": true. `false`: чанки, що вже існують, лишаються як є. Чанки позначаються під час генерації в будь-якому разі, тож увімкнення пізніше торкається лише чанків, старших за пакет                                                                                                                                                                                                                                                                                                 |
| `adoptExistingChunks`         | логічне значення             | `false`                                  | `true`: вважати чанки, що вже існують, такими, що їх згенерував цей пакет, позначаючи їх, а не лишаючи для retrogen. Увімкніть це, коли замінюєте мод, який уже генерував ту саму руду, щоб retrogen ніколи її не подвоїв. Записи worldgen, додані пізніше, усе одно проходять retrogen у ці чанки. `false`: чанки, що вже існують, лишаються для retrogen                                                                                                                                                                                          |
| `saysCard`                    | логічне значення             | `false`                                  | `true`: показувати рядки, які говорить цей мод, тобто привітання, нотатку про створення землі, яку отримує гравець, що приєднався посеред роботи, і завершення роботи (хід виконання лишається на панелі дій), а також рядки загрози, як картку в правому нижньому куті замість чату. Картка виїжджає, стоїть вісім секунд і згасає, а показується і над відкритим екраном. `false`: рядки показуються в чаті                                                                                                                                       |
| `saysIcon`                    | текст                        | порожньо                                 | Предмет, намальований на картці, наприклад minecraft:compass. Якщо порожньо, нічого не малюється                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `saysColor`                   | текст                        | порожньо                                 | Колір тла картки в шістнадцятковому записі, наприклад 1E2630. Якщо порожньо, це темний сланець                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `saysImage`                   | текст                        | порожньо                                 | PNG із клієнтських ресурсів пакета, розтягнутий по картці як тло, наприклад rubyworld:textures/gui/card.png, малюється поверх кольору. Якщо порожньо, нічого не малюється                                                                                                                                                                                                                                                                                                                                                                           |
| `saysBackground`              | логічне значення             | `true`                                   | `true`: малювати панель картки, рамку та кольорову смугу, а також темне тло за привітанням і нотатками про утримання. `false`: лишається тільки текст, який зберігає свою тінь, і saysImage, якщо його задано                                                                                                                                                                                                                                                                                                                                       |
| `saysFont`                    | текст                        | порожньо                                 | Шрифт тексту картки, названий як namespace:name, наприклад rubyworld:runes для assets/rubyworld/font/runes.json пакета. Якщо порожньо, це шрифт RDPL                                                                                                                                                                                                                                                                                                                                                                                                |
| `toasts`                      | логічне значення             | `false`                                  | `true`: показувати спливні сповіщення гри, віконця у правому верхньому куті для досягнень, розблокованих рецептів, підказок навчання та системних повідомлень, включно зі сповіщеннями інших модів. `false`: жодних не показується. Набуває чинності у наступному світі чи на сервері, до яких ви приєднаєтеся. Шаблон світу може натомість перелічити види, які показувати                                                                                                                                                                         |
| `hiddenToasts`                | список                       | `["unsecure_server_warning"]`            | Сповіщення, які ніколи не показуються, навіть коли `toasts` показує їхній вид. Системне сповіщення називається своїм ідентифікатором у нижньому регістрі, а будь-яке інше повним ім'ям класу, зокрема від модів. Список сервера доходить до кожного гравця, щойно той приєднується, а `unsecure_server_warning` з'являється раніше за нього, тож вирішує власний список кожного гравця. Набуває чинності у наступному світі чи на сервері, до яких ви приєднаєтеся. Шаблон світу задає той самий список як `hiddenToasts`                           |
| `pregenOnNewWorld`            | ціле число, від 0 до 8192    | `0`                                      | Наскільки далеко навколо спавну, у чанках, світ має створену землю, перш ніж у нього хтось гратиме. Гра сама створює 12 чанків навколо спавну, тож 12 є нижньою межею, а 0 означає цю межу, а не нічого: земля, яку гра все одно збиралася створити, береться й освітлюється одним організованим проходом, а не надходить потроху. Збільште, щоб дістати далі, ніж гра                                                                                                                                                                              |
| `pregenToBorder`              | логічне значення             | `false`                                  | `true`: земля нового світу створюється аж до межі світу, а не на задану кількість чанків, із центром на межі, а не на спавні. Світ, межу якого ніколи не зсували досередини, не має межі, до якої можна дотягтися, і його пропускають. `false`: земля створюється заданою кількістю чанків навколо спавну                                                                                                                                                                                                                                           |
| `pregenAllDimensions`         | логічне значення             | `false`                                  | `true`: створювати землю кожного виміру, який містить сервер, включно з модовими, спершу верхній світ, решту за порядком id, а не лише тих, що в pregenDimensions. Ті, що названі в pregenDimensionsWhenEntered, усе одно лишаються для першого відвідувача. `false`: землю створюють лише виміри з pregenDimensions                                                                                                                                                                                                                                |
| `pregenResume`                | логічне значення             | `false`                                  | `true`: запуск, який зупинили або обірвали, продовжується з місця зупинки при наступному завантаженні світу, а не починається спочатку. `false`: він починається спочатку                                                                                                                                                                                                                                                                                                                                                                           |
| `pregenChunksInFlight`        | ціле число, від 1 до 512     | `32`                                     | Скільки чанків запуск створення землі просить у гри одночасно. Більше тримає потоки генерації зайнятішими, а сервер менш чуйним до тих, кого утримують і хто на це дивиться                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenBackup`                | логічне значення             | `false`                                  | `true`: скопіювати світ у чисту резервну копію, щойно завершиться попередня генерація, поки гравців ще утримують. Саме цю копію відновлює скидання, а копію, пакети якої більше не збігаються, викидають і створюють заново. `false`: резервна копія не робиться                                                                                                                                                                                                                                                                                    |
| `resetClearsEntities`         | логічне значення             | `true`                                   | `true`: видаляти кожну сутність, що не є гравцем, коли мапа скидається. `false`: сутності лишаються на місці                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `resetClearsScores`           | логічне значення             | `true`                                   | `true`: повертати до нуля кожну ціль, яку веде пакет, коли мапа скидається, щоб новий матч починався з нуля. Самі команди зберігаються. `false`: очки лишаються як є                                                                                                                                                                                                                                                                                                                                                                                |
| `resetClearsInventory`        | логічне значення             | `false`                                  | `true`: спорожняти інвентар кожного гравця, броню та другу руку включно, коли мапа скидається. `false`: інвентарі лишаються як є                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `resetClearsExperience`       | логічне значення             | `false`                                  | `true`: повертати досвід кожного гравця до нульового рівня, коли мапа скидається. `false`: досвід лишається як є                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `spawnChunkRadius`            | ціле число, від 0 до 1024    | `128`                                    | Як далеко від точки спавну, у блоках, чанки лишаються завантаженими незалежно від присутності гравця, округлено до цілих чанків як (блоки + 8) / 16 в кожен бік, тож 128 тримає 8 чанків в кожен бік. Коли світ запускається, верхній світ готує квадрат ще на 4 чанки ширший в кожен бік, перш ніж сервер буде готовий, 25 на 25 чанків за 128. 0 не готує й не тримає жодного, тож зона спавну вивантажується, як будь-де. RDPL тримає чанки власними квитками, тож на 1.21.1 ігрове правило spawnChunkRadius нічого не робить, поки цей ключ діє |
| `spawnChunkRadii`             | список                       | порожньо                                 | Радіус для верхнього світу, записаний як dimension=blocks, як-от minecraft:overworld=64, який перевизначає spawnChunkRadius. Чанки спавну має лише верхній світ, тож запис для будь-якого іншого виміру нічого не змінює                                                                                                                                                                                                                                                                                                                            |
| `welcomeSays`                 | список                       | `[WELCOME]`                              | Привітальні рядки, що показуються зеленим при кожному вході та після попередньої генерації. Простий запис це рядок для всіх місць; запис dimension=message перевизначає його для цього виміру й також вітає кожного, хто туди прибуває, наприклад minecraft:the_nether=Welcome to the Nether!. Порожнє повідомлення після = вимикає цей вимір; порожній список не показує нічого. Залишений типовим, говорить мовою кожного гравця                                                                                                                  |
| `pregenBorderLimit`           | ціле число, від 1 до 1875000 | `8192`                                   | Найдалі, до чого може сягати межа, у чанках в кожен бік, перш ніж створення землі до неї відхиляється. Це для того, щоб помилка не тривала тижнями, а не щоб збільшувати, і пакет не може цього задати. Квадрат 8192 містить 268 мільйонів чанків **Лише конфігурація.**                                                                                                                                                                                                                                                                            |
| `pregenDimensions`            | список                       | `["minecraft:overworld"]`                | У яких вимірах новий світ має створену землю, за id, у заданому порядку, один за одним                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `pregenDimensionsWhenEntered` | список                       | порожньо                                 | Виміри, чия земля створюється не наперед, а коли хтось уперше ступає в них, на ту саму дальність, утримуючи всіх так само, доки не закінчиться. Вимір, названий тут і в pregenDimensions, просто створюється наперед                                                                                                                                                                                                                                                                                                                                |
| `pregenRunningSays`           | текст                        | `World pregeneration running, %d%% done` | Повідомлення про хід, яке бачать гравці, поки генерується світ, де %d це відсоток, а другий %s це вимір. Якщо значення порожнє, нічого не повідомляється. Залишене типовим, говорить мовою кожного гравця                                                                                                                                                                                                                                                                                                                                           |
| `pregenFinishedSays`          | текст                        | `World pregeneration finished`           | Повідомлення, яке бачать гравці, коли генерація завершується. Якщо значення порожнє, нічого не повідомляється. Залишене типовим, говорить мовою кожного гравця                                                                                                                                                                                                                                                                                                                                                                                      |
| `pregenStoppedSays`           | текст                        | `World pregeneration stopped`            | Повідомлення, яке бачать гравці, коли генерацію зупинено раніше. Якщо значення порожнє, нічого не повідомляється. Залишене типовим, говорить мовою кожного гравця                                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenSpectatingSays`        | текст                        | `Spectating until the world is ready`    | Повідомлення посеред екрана, яке бачать гравці, поки їх утримують у режимі спостерігача під час генерації світу. Якщо значення порожнє, нічого не показується. Залишене типовим, говорить мовою кожного гравця                                                                                                                                                                                                                                                                                                                                      |
| `pregenLogo`                  | текст                        | `center`                                 | Де стоїть логотип, коли попередня генерація завершується: left, center або right, над текстом посеред екрана. Він показується завжди; невідоме слово читається як center                                                                                                                                                                                                                                                                                                                                                                            |
| `pregenBackupSays`            | текст                        | `Pack requested world backup`            | Повідомлення посеред екрана, яке бачать гравці, поки копіюється ця резервна копія. Якщо значення порожнє, нічого не показується                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `resetSays`                   | текст                        | `Pack requested map reset`               | Рядок посеред екрана, який показують гравцям, поки /rdpl reset повертає мапу. Якщо значення порожнє, скидання відбувається мовчки                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetSendsTo`                | текст                        | `spawn`                                  | Куди ставлять гравців після скидання: spawn, позиція як x,y,z або dimension:x,y,z, щоб відправити їх в інший світ                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetRuns`                   | текст                        | порожньо                                 | Функція, що виконується після того, як скидання очистило мапу, названа namespace:path. Якщо значення порожнє, нічого не виконується                                                                                                                                                                                                                                                                                                                                                                                                                 |

### Світ порожнечі

*що робить кожна група*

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

`control.voidWorld` визначає цю групу. Генерація світу-порожнечі та її платформа.

| Параметр                          | Тип                           | Типове значення           | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------------------------- | ----------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | логічне значення              | `false`                   | `true`: генерувати перелічені виміри як порожній простір із платформою в точці спавну й без жодної живої істоти, через згенерований пресет для ванільних трьох і через власні файли вимірів пакета; будь-який інший вимір з переліку спорожняється, коли створюється його земля. Вибір зберігається зі світом, коли його створено, тож увімкнення чи вимкнення пізніше лишає наявний світ таким, яким він був. `false`: перелічені виміри генеруються як звичайно |
| `voidWorldDimensions`             | список                        | `["minecraft:overworld"]` | Які виміри стають порожніми, за id. Порожній список означає жодного, або всі виміри, коли `voidWorldDimensionsAreBlacklist` має значення `true`. Вимір, який інший мод визначає у файлі виміру, теж працює за id, через згенероване перевизначення того файлу; вимір, створений у коді, пише попередження в журнал і лишається як є                                                                                                                               |
| `voidWorldDimensionsAreBlacklist` | логічне значення              | `false`                   | `true`: перелічені виміри це ті, що лишаються недоторканими. `false`: зачіпаються лише перелічені виміри                                                                                                                                                                                                                                                                                                                                                          |
| `voidPlatformBlock`               | блок                          | `minecraft:stone`         | З чого зроблено платформу                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `voidPlatformHeight`              | ціле число, від -2032 до 2031 | `64`                      | На якій висоті y стоїть платформа світу-порожнечі                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `voidPlatformSize`                | ціле число, 1 або більше      | `9`                       | Яка ширина платформи, округлена вниз до непарного числа, щоб вона стояла по центру спавну                                                                                                                                                                                                                                                                                                                                                                         |
| `voidWorld`                       | текст                         | `default`                 | Генерація світу-порожнечі та її платформа [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                  |

### Дракон

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Параметр      | Тип              | Типове значення | Що робить                                                                                                                                                                                                                       |
| ------------- | ---------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | логічне значення | `true`          | `true`: відбувається все це взагалі: дракон, його смуга, кристали, фонтан, на якому він стоїть, і відродження, яке гравець розпочав би кристалами Енду. `false`: нічого з цього не відбувається. Належить до групи `structures` |

`dragonFight` належить до групи `structures` і визначає, чи відбувається все це взагалі: дракон, його смуга, кристали, фонтан, на якому він стоїть, і відродження, яке гравець розпочав би кристалами Енду. Спустошений Енд обходиться без нього, доки пакет не попросить, а звичайний Енд його має, доки пакет не скаже іншого, тож `dragonFight` варто задавати в обидва боки.

[Зміст](../../HOWTO.md#українська) · [← Назад](08-game-modes.md) · [Далі →](09-control-2.md)
