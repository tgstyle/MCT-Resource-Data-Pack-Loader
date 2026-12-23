[Зміст](../../HOWTO.md#українська) · [← Назад](08-game-modes.md) · [Далі →](09-control-2.md)

# Керування

## Скрипти

Скрипт запускається, коли JSON пакета його називає: через `scriptFile` (файл `.js` у пакету) або `script` (JavaScript, записаний прямо в JSON). Файл `.js`, на який жоден JSON не посилається, ніколи не запускається. Скрипти пишуться на JavaScript приблизно рівня ES6. RDPL виконує їх рушієм Rhino, вбудованим у мод, як інтерпретований код. Розділи нижче починаються з покрокового прикладу робочого скрипта, далі йде довідка: події, об’єкт `rdpl`, значення, які отримує скрипт, який JavaScript працює і куди йдуть помилки.

### Увімкнення скриптів

Пакет, у якого є файл `scripts/events/*.json` з дійсним записом, запускає свої скрипти, щойно завантажується, а `/rdplserver reload` завантажує їх знову. Жоден файл конфігурації гри не вимикає скрипти подій, скрипти предметів або `rdpl`, і в журналі немає рядка про те, що скрипт пропущено через вимкнений або заборонений скриптинг.

Винятком є скрипти реєстрів. Вони виконуються під час завантаження гри, тож їм потрібно, щоб категорія `content` мала ввімкнене `load` (типово) і вимкнене `vanillaClients` (типово). Якщо будь-що з цього змінено, скрипти реєстрів ніколи не виконуються, і жоден рядок про це не з’являється. За ввімкненого `load` і вимкненого `vanillaClients` запис, реєстр якого не надає жоден мод, потрапляє в журнал як `no mod provides the registry '<name>', ignoring it`.

Скрипт, який встановлено, але який нічого не робить, не вимкнено: перевірте натомість JSON пакета і журнал (див. [Куди потрапляють помилки](#куди-потрапляють-помилки)).

### Ваш перший скрипт

Цей пакет повідомляє, що було всередині скрині. Коли гравець ламає скриню, панель дій показує, скільки золотих зливків у ній було. Пакет є zip-архівом у `rdploader/` з такою структурою:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` звичайний:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` називає подію, звужує її до скринь і вказує на файл скрипта:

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

Скрипт отримує `pos` (позицію зламаного блока) і `rdpl`, бо `block_break` передає їх, як показано в таблиці видів подій. `rdpl.world.scanAt` рахує золоті зливки в контейнері на цій позиції, а `rdpl.actionbar` показує текст гравцеві, який зламав блок.

Щоб спробувати:

1. Покладіть zip у `rdploader/` і запустіть світ або виконайте `/rdplserver reload` у світі, який уже працює.
2. Поставте скриню, покладіть у неї кілька золотих зливків і зламайте її.
3. Панель дій покаже `Chest held 3 gold ingots, item handler: true` з вашою кількістю.

Якщо нічого не відбувається, відкрийте `logs/rdpl.log` у теці гри. Запис із друкарською помилкою в ключі, невідома подія або `scriptFile`, що не починається з `scripts/` і не закінчується на `.js`, потрапляє туди з назвою файла, і запис пропускається. Скрипт, що видав помилку, записується як `Script shrine:scripts/chest_broken.js failed: ...` з номером рядка.

### Більше прикладів

Усі вони є в пакеті RDPLExampleScripts, у `assets/shrine/`, окрім двох останніх.

Вбудований `script` тримає короткий скрипт у JSON, без файла `.js`. Якщо останнє значення скрипта є рядком `'cancel'`, подію скасовано. Цей запис відхиляє удар по вівці, коли гравець тримає палицю, і ставить палицю на двосекундну перезарядку:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Збережені дані через `rdpl.data()` дозволяють скрипту пам’ятати між запусками, бо кожен запуск починається з порожніх змінних. `scripts/login.js`, який виконує запис `player_login`, рахує відвідування гравця:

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

`rdpl.memory()` — ще одне місце, де можна тримати дані між запусками, і єдине, яке скрипти використовують спільно. Воно повертає одну мапу на весь сервер, і кожен скрипт читає та змінює її через `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` і `keys()`. На відміну від `rdpl.data()`, воно зберігає будь-яке значення без змін, зокрема й функцію, тож один скрипт може зберегти допоміжну функцію, а інший — викликати її. На диск воно ніколи не записується: `/rdplserver reload` і зупинка сервера очищають його, тому скрипт, який не знайшов свій ключ, задає його знову.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Якщо пакету треба лише видати предмети під час входу, запис події йому не потрібен. Файл у `starting_items/` видає свої предмети, коли гравець заходить на сервер:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Ключ               | Тип              | Типово  | Значення                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------ | ---------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | логічне значення | `false` | `true`: інвентар гравця очищується перед видачею предметів                                                                                                                                                                                                                                                                                                                  |
| `items`            | список           | немає   | Стаки для видачі. Кожен запис має `item` (наприклад, `minecraft:bread`, з метаданими або NBT, як в інших місцях), `count` від 1 і більше, типово 1, і необов’язковий `slot`: число від 0 до 40 або `head`, `chest`, `legs`, `feet` чи `offhand`. Зайнятий слот переходить до звичайної видачі, а хибне значення записує помилку в журнал і використовує перший вільний слот |
| `once`             | логічне значення | `true`  | `true`: кожен гравець отримує предмети під час першого входу після появи файлу і більше ніколи. `false`: предмети видаються під час кожного входу                                                                                                                                                                                                                           |

Прапорець `once` зберігається окремо для кожного гравця під іменем пакета та файлу, тож файл, доданий пізніше, видає предмети й тим гравцям, які вже заходили. Те, що не вміщається в інвентар, падає гравцеві під ноги. Запис без `item` або з невідомим предметом пропускається, а в журнал потрапляють ім’я файлу та сам запис.

`rdpl.schedule` виконує функцію пізніше. `scripts/altar_placed.js` запускається, коли гравець ставить золотий блок у верхньому світі, читає й записує дані світу, гравця та команди, створює вівцю і через п’ять секунд показує друге повідомлення на панелі дій:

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

Скрипт `loot_drop` змінює дроп моба через `drops`. Цей прибирає гнилу плоть зі здобичі зомбі й додає смарагд:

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

Цикл іде на спад, щоб видалення стака не зсунуло індекси стаків, які ще не перевірено.

Подія `loot_roll` працює з результатом будь-якої таблиці здобичі, а не лише з видобутком моба. Цей скрипт додає смарагд до кожного кидка таблиці скринь пакета:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Скрипт реєстру додає предмет, поки гра завантажується. Його запис лежить у `scripts/registries/`, а не в `scripts/events/`:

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

Назва має бути в просторі імен пакета, тут `shrine`. Предмету ще потрібні модель, текстура і запис мови, щоб він правильно виглядав у грі.

### Який JavaScript працює

Рушій це Rhino, налаштований на рівень ES6 і запущений в інтерпретованому режимі. Працюють такі конструкції:

- `var`, `let` і `const`, де `let` і `const` обмежені своїм блоком
- стрілкові функції, параметри за замовчуванням, а також оператори розширення та залишку `...`
- шаблонні рядки, наприклад `` `Visit ${visits}` ``
- деструктуризація масивів і об’єктів у оголошеннях і в параметрах
- `for...of`, генератори з `function*` і `Symbol`
- `Map`, `Set`, `WeakMap` і `WeakSet`
- `JSON.parse` і `JSON.stringify`, а також `Math`, включно з оператором `**`
- `??`, `??=` і `?.`
- методи рядків, як-от `includes`, `startsWith`, `repeat` і `at`, методи масивів, як-от `includes`, `at` і `flatMap`, а також `Object.assign` і `Object.fromEntries`

Ці конструкції не працюють:

- `class`. Це зарезервоване слово, яке парсер відхиляє, тож скрипт із ним не компілюється. Натомість використовуйте функцію й об’єкт.
- `async` і `await`, а також `import` і `export`.
- `Packages` у будь-якому скрипті. Натомість використовуйте `java(className)` (див. [До чого може дістатися скрипт](#до-чого-може-дістатися-скрипт)).
- Назви з браузера та Node, як-от `console`, `setTimeout` і `require`. Скрипт їх не отримує. Для очікування використовуйте `rdpl.schedule`, а для повідомлень — журнал.

Кожен запуск починається з нового набору змінних: `var`, встановлений в одному запуску, зникає в наступному. Те, що має зберегтися, тримайте в `rdpl.data()`. Запуск зупиняється приблизно через 50 мс, а стек викликів глибший за 200 рівнів призводить до помилки.

### Значення, які отримує скрипт

Кожна подія передає скрипту власні значення (див. таблицю видів подій). Це об’єкти самої гри, тож скрипт викликає методи MCP з версії 1.12.2 із читабельними назвами, як-от `pos.getX()` і `player.getName()`. RDPL відображає читабельні назви для заплутаних членів гри; метод, якого немає в таблиці нижче, можна використати, якщо він має читабельну назву MCP. Метод, який приймає ігровий тип як аргумент, наприклад `DamageSource`, не можна викликати зі скрипта події, бо скрипт не може його створити.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (позиція блока):

| Член                                     | Що дає                              |
| ---------------------------------------- | ----------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Координати, як числа                |
| `up()`, `down()`                         | Позицію на один блок вище або нижче |
| `north()`, `south()`, `east()`, `west()` | Позицію на один блок убік           |
| `add(x, y, z)`                           | Позицію, зміщену на стільки         |

`state` (стан блока):

| Член                           | Що дає                                                |
| ------------------------------ | ----------------------------------------------------- |
| `getBlock()`                   | Блок                                                  |
| `getBlock().getRegistryName()` | Ідентифікатор блока, наприклад `minecraft:gold_block` |
| `getMaterial()`                | Матеріал блока                                        |
| `isFullCube()`                 | True для повного куба                                 |

`entity` і `player` (гравець це сутність із додатковими можливостями):

| Член                                         | Що дає                                                         |
| -------------------------------------------- | -------------------------------------------------------------- |
| `getName()`                                  | Назву: ім’я гравця або назву моба                              |
| `getEntityId()`, `getUniqueID()`             | Числовий ідентифікатор і UUID (викличте на ньому `toString()`) |
| `getPosition()`                              | Позицію блока, у якому вона стоїть                             |
| `posX`, `posY`, `posZ`                       | Точну позицію, як поля                                         |
| `isDead`                                     | True, коли її видалено                                         |
| `isBurning()`, `isSneaking()`, `isInWater()` | True, поки вона горить, крадеться або в воді                   |
| `getHealth()`, `getMaxHealth()`              | Здоров’я живої сутності, моба чи гравця                        |
| `setHealth(value)`                           | Встановлює здоров’я живої сутності                             |
| `getHeldItemMainhand()`                      | Стак в основній руці                                           |
| `getEntityWorld()`                           | Світ, у якому вона перебуває                                   |
| `getDisplayName()` (гравець)                 | Назву, як її показано в чаті                                   |
| `getFoodStats().getFoodLevel()` (гравець)    | Рівень голоду гравця                                           |
| `isCreative()` (гравець)                     | True у творчому режимі                                         |
| `addExperienceLevel(n)` (гравець)            | Видає гравцеві n рівнів досвіду                                |
| `getTags()` (гравець)                        | Теги гравця, включно з тими, які задає `addStage`              |

Стак предметів, як-от `player.getHeldItemMainhand()` або `drops.stack(0)`: `getCount()` показує, скільки їх, `isEmpty()` true для порожнього, `getItem().getRegistryName()` дає ідентифікатор предмета, а `getDisplayName()` його назву.

Прості значення:

| Назва        | У подіях                                              | Що це                                                                                                                                              |
| ------------ | ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | Сутність, що завдала шкоди, або `null` для падіння, вогню тощо. Перевірте на `null` перед використанням                                            |
| `damageType` | `entity_hurt`, `loot_drop`                            | Текст, як-от `player`, `mob`, `fall`, `lava` або `drown`                                                                                           |
| `amount`     | `entity_hurt`                                         | Шкоду, числом                                                                                                                                      |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Номери вимірів: `0` для верхнього світу, `-1` для Незеру, `1` для Краю. Для `portway_travel` це id блоків портвеїв, а `from` порожній для предмета |
| `from`, `to` | `entity_phase`                                        | Номери фаз: `0` для базової і `1` для першої фази                                                                                                  |
| `tick`       | `server_tick`, `entity_tick`                          | Світовий час: для `server_tick` верхнього світу                                                                                                    |
| `event`      | `mod_event`                                           | Об’єкт події класу, названого в `class`; його читабельні методи працюють                                                                           |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | Список дропу, див. нижче таблиці видів подій                                                                                                       |
| `hurt`       | `entity_hurt`                                         | Об’єкт пошкодження, див. нижче таблиці видів подій                                                                                                 |
| `swept`      | `map_reset`                                           | Кількість сутностей, яких прибрало скидання                                                                                                        |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | Ключ воріт                                                                                                                                         |
| `portal`     | `portal_lit`, `portal_travel`                         | Id блока порталу                                                                                                                                   |
| `portway`    | `portway_activate`, `portway_travel`                  | Id блока портвея                                                                                                                                   |
| `network`    | `portway_activate`, `portway_travel`                  | Мережа портвея                                                                                                                                     |
| `container`  | `container_open`                                      | Id блока контейнера                                                                                                                                |
| `board`      | `board_move`, `board_end`                             | Назва дошки, як її задала `game board start`                                                                                                       |
| `game`       | `board_move`, `board_end`                             | Назва файлу гри, наприклад `chess`                                                                                                                 |
| `side`       | `board_move`                                          | Назва сторони, що зробила хід                                                                                                                      |
| `piece`      | `board_move`                                          | Назва фігури, що зробила хід                                                                                                                       |
| `winner`     | `board_end`                                           | Назва переможної сторони або `draw`                                                                                                                |
| `reason`     | `board_end`                                           | Як закінчилася гра, наприклад `checkmate`, `resign` або `time`                                                                                     |
| `table`      | `loot_roll`                                           | Ідентифікатор таблиці здобичі, з якої зробили кидок, наприклад `minecraft:chests/simple_dungeon`                                                   |
| `targetType` | `loot_roll`                                           | Для чого таблиця: `chest`, `block`, `entity`, `fishing` або `other`, узяте з початку її шляху                                                      |
| `card`       | `card_show`                                           | Ключ правила карти                                                                                                                                 |
| `dimension`  | `entity_tick`                                         | Номер виміру, у якому перебуває сутність, `0` для верхнього світу                                                                                  |
| `shooter`    | `projectile_hit`                                      | Сутність, що випустила снаряд, або `null`, якщо її немає                                                                                           |
| `target`     | `projectile_hit`                                      | Сутність, в яку влучив снаряд, або `null`, якщо він влучив у блок                                                                                  |
| `hit`        | `projectile_hit`                                      | `"entity"` або `"block"`, у що влучив снаряд                                                                                                       |
| `facing`     | `block_interact`, скрипти предметів                   | Грань текстом: `down`, `up`, `north`, `south`, `west` або `east`                                                                                   |

`rdpl.level` це світ сервера. `rdpl.level.getBlockState(pos)` дає стан блока, `rdpl.level.getTotalWorldTime()` дає світовий час, а `rdpl.level.getMoonPhase()` дає фазу місяця від 0 до 7, де `0` це повний місяць, а `4` новий, ті самі числа, що використовує `moonPhases` в умовах появи.

### Куди потрапляють помилки

Кожне повідомлення скрипта йде в `logs/rdpl.log` у теці гри. Скрипт, що видає помилку, ніколи не ламає гру і не зупиняє інші скрипти. Назви в рядках мають вигляд `<namespace>:<path>` для файла, наприклад `shrine:scripts/chest_broken.js`, і `<entry file id>#<number>` для вбудованого скрипта.

| Випадок                                                      | Рядок                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Названий файл відсутній                                      | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Помилка компіляції (друкарська помилка, `class`)             | `Script <name> did not compile: <message>`, і скрипт пропускається до наступного перезавантаження                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Помилка під час виконання                                    | `Script <name> failed: <message>`, далі стек скрипта з номерами рядків                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Понад ліміт часу                                             | `Script <name> took longer than 50 ms, stopped`, із 50 мс, якщо `timeLimitMs` не каже інакше, і 5 мс для клієнтського скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Вимкнено                                                     | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, записується, коли скрипт тричі поспіль завершується помилкою або перевищує ліміт часу. Чистий запуск починає лік знову. `<side>` це `server` або `client`. На сервері налаштування `disableOnError` каже, які види так роблять: порожнє означає кожен вид, крім `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` і `player_login`. Клієнтський скрипт вимикається завжди, і про це лише пишеться в журнал |
| Клас Java не знайдено                                        | `Script <name> failed: The class <name> was not found`, коли `java(className)` називає клас, якого не існує                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Клас не можна використати на цьому боці                      | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, коли клас потребує іншого класу, якого немає на виділеному сервері, наприклад коду лише для клієнта                                                                                                                                                                                                                                                                                                                                                        |
| Не інтерфейс                                                 | `Script <name> failed: rdpl.implement: <interface> is not an interface`, коли `rdpl.implement` називає клас, що не є інтерфейсом                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Інтерфейс не знайдено                                        | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, коли `rdpl.implement` називає клас, якого не існує                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Реалізований метод без функції                               | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, коли виклик доходить до методу, якого немає в таблиці, і інтерфейс не має для нього значення за замовчуванням                                                                                                                                                                                                                                                                                                                                  |
| Реалізований метод поза потоком сервера                      | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, і виклик повертає нульове значення                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Реалізований метод повертає неправильний тип                 | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, і виклик повертає нульове значення                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Запланована функція завершилася помилкою                     | `Script scheduled function of <name> took longer than 50 ms, stopped` або `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Забагато запланованих функцій                                | `Script scheduler: too many scheduled script functions, dropped`, записується один раз. Далі `rdpl.schedule` відкидає наступні функції без рядка в журналі, доки черга не спорожніє                                                                                                                                                                                                                                                                                                                                                                                   |
| Один скрипт має забагато запланованих функцій                | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, записується один раз для кожного скрипта, доки черга не спорожніє. `N` це `maxScheduledPerScript`, а наступні відкидаються без рядка в журналі                                                                                                                                                                                                                                                                                                                                           |
| Понад бюджет такту                                           | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, записується раз на такт. `N` це `tickBudgetMs`. Запуск скрипта, який почався б після цього, пропускається до наступного такту, а заплановані функції, яким настав час, чекають у черзі                                                                                                                                                                                                                                                                                                |
| Понад `errorLogLimit`                                        | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, раз на скрипт, на першій помилці після `N`. `N` це `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                                      |
| Скрипт `when` завершився з помилкою або перевищив ліміт часу | `Entry <id> is held back: its when script <name> failed` для правил рецептів, або `The when script <name> failed, so the entry it gates is held back` для карток, зон і подій. Запис пропускається, а решта пакунка працює                                                                                                                                                                                                                                                                                                                                            |
| Запис не завантажується                                      | `<file id>: <reason>, ignoring it`, з причинами, переліченими в таблицях подій і реєстрів                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

Скрипт, який не скомпілювався, лишається з помилкою до `/rdplserver reload`; виправте файл і перезавантажте. `Packages` у скрипті не є відмовою: імені просто не існує, і журнал пише `Script <name> failed:` з помилкою посилання про це.

### Події скриптів

`<namespace>/scripts/events/*.json`

Назву файлу обираєте ви, читається лише тека, і кілька файлів накладаються один на одного. Кожен файл — один запис: подія, яку слухати, необов’язковий фільтр і скрипт, що виконується, коли подія спрацьовує.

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

| Ключ          | Обов’язково                 | Значення                                              | Типове значення                             | Що робить                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | --------------------------- | ----------------------------------------------------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | ні                          | список рядків                                         | немає                                       | Ідентифікатори модів, простори назв пакетів або опції `config:`, що мають бути присутні, як у будь-якому визначенні                                                                                                                                                                                                                                                                                       |
| `event`       | так                         | вид події                                             | немає                                       | Подія, яку слухати, з таблиці нижче                                                                                                                                                                                                                                                                                                                                                                       |
| `every`       | ні                          | ціле число, такти                                     | `1`; `20` для `player_tick` і `server_tick` | Виконується лише на тактах, коли світовий час кратний цьому числу. Перевіряється до запуску скрипта. Менше за 1 записується в журнал, і запис пропускається                                                                                                                                                                                                                                               |
| `filter`      | ні                          | об’єкт                                                | усі                                         | Звужує подію до відповідних. Перевіряється до запуску скрипта; див. ключі фільтра нижче                                                                                                                                                                                                                                                                                                                   |
| `script`      | ні                          | текст                                                 | немає                                       | Вбудований JavaScript для запуску                                                                                                                                                                                                                                                                                                                                                                         |
| `scriptFile`  | ні                          | шлях                                                  | немає                                       | Шлях у `scripts/` того самого простору імен, що закінчується на `.js`                                                                                                                                                                                                                                                                                                                                     |
| `class`       | лише `mod_event`            | текст                                                 | немає                                       | Повна назва класу події, яку слухає запис `mod_event`. Див. нижче                                                                                                                                                                                                                                                                                                                                         |
| `bus`         | лише `mod_event`            | текст                                                 | `forge`                                     | Шина подій, на яку публікується клас: `forge`, `terrain_gen` або `ore_gen`. Див. нижче                                                                                                                                                                                                                                                                                                                    |
| `subclasses`  | лише `mod_event`            | логічне значення                                      | `false`                                     | `true` також запускає запис для кожного класу події, що успадковує `class`                                                                                                                                                                                                                                                                                                                                |
| `hook`        | лише `mod_event`            | об’єкт                                                | немає                                       | Слухає через метод іншого мода, а не подію Forge. Використовується замість `class`; див. Хуки поза шиною завантажувача нижче                                                                                                                                                                                                                                                                              |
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

| Ключ          | Значення                                                             | Відповідає                                                                                                                           |
| ------------- | -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`   | ідентифікатор виміру або список таких                                | Вимір, у якому відбувається подія                                                                                                    |
| `block`       | ідентифікатор блока або форма з `#`                                  | Блок, який поставлено або зламано                                                                                                    |
| `detector`    | назва детектора або список назв                                      | Назва `detector` блока, який змінився                                                                                                |
| `entity`      | ідентифікатор сутності                                               | Сутність, якої стосується подія                                                                                                      |
| `item`        | ідентифікатор предмета або форма з `#`                               | Предмет у головній руці гравця, атакувальника або того, хто ставить блок, див. нижче                                                 |
| `biomes`      | назва біому або список таких назв                                    | Біом на позиції події, названий так само, як у `biomes` правила карти                                                                |
| `raid`        | id рейду або список таких id                                         | Рейд, якого стосується подія, для `raid_start`, `raid_wave` і `raid_end`. Назва без простору імен отримує простір імен файлу пакунка |
| `caveRegions` | ключ печерного регіону або список таких ключів                       | Печерний регіон на позиції події. Ключ без простору імен отримує простір імен файлу пакунка                                          |
| `game`        | назва файлу гри або список таких                                     | Гра, про яку подія, для `board_move` і `board_end`, названа так, як файл гри, наприклад `chess`                                      |
| `command`     | назва команди                                                        | Назва команди, для `command_run`                                                                                                     |
| `advancement` | ідентифікатор досягнення                                             | Ідентифікатор досягнення, для `advancement`                                                                                          |
| `button`      | `left` або `right`                                                   | Кнопка миші, для `block_click`                                                                                                       |
| `keybind`     | id прив’язки, наприклад `mypack:board`                               | Натиснута прив’язка, для `key_press`. Див. Файли прив’язок клавіш                                                                    |
| `stage`       | назва стадії або список                                              | Стадія, що змінилася, для `stage_change`                                                                                             |
| `change`      | `added` або `removed`                                                | Чи стадію додано, чи вилучено, для `stage_change`                                                                                    |
| `food`        | `true`                                                               | Предмет — будь-яка їжа. Працює всюди, де працює `item`                                                                               |
| `kinds`       | `living`, `projectile`, `arrow` або `nonliving`, або список із них   | Вид сутності, лише для `entity_spawn`. Без нього збігається лише `living`, а моби пакета рахуються як `living`                       |
| `team`        | назва команди або список із них                                      | Команда гравця або сутності, якої стосується подія                                                                                   |
| `claim`       | назва гравця або команди, або список із них                          | Власник claim-ділянки в позиції події                                                                                                |
| `structure`   | назва структури або список із них                                    | Структура в позиції події                                                                                                            |
| `season`      | назва пори року або список із них                                    | Поточна пора року                                                                                                                    |
| `gate`        | ключ воріт або список із них                                         | Ворота для подій `gate_`                                                                                                             |
| `portal`      | id блоку або список із них                                           | Блок порталу для `portal_lit` і `portal_travel`                                                                                      |
| `portway`     | id блоку або список із них                                           | Блок портвею для подій `portway_`                                                                                                    |
| `network`     | назва мережі або список із них                                       | Мережа для `portway_refused` і `portway_arrive`                                                                                      |
| `container`   | id блоку або список із них                                           | Блок контейнера для `container_open` і `container_close`                                                                             |
| `table`       | id таблиці здобичі або список із них                                 | Таблиця здобичі для `loot_roll`                                                                                                      |
| `targetType`  | `chest`, `block`, `entity`, `fishing` або `other`, або список із них | Вид таблиці здобичі для `loot_roll`                                                                                                  |
| `zone`        | назва зони або список із них                                         | Зона для `zone_denied`                                                                                                               |
| `lock`        | назва замка або список із них                                        | Замок предметів для `item_lock_hit`                                                                                                  |
| `group`       | назва групи або список із них                                        | Група ходу для `turn_start` і `turn_end`                                                                                             |
| `data`        | ключ даних або список із них                                         | Дані, що змінилися, для `data_change`                                                                                                |

Подія, у якої немає блока, ніколи не відповідає фільтру `block`, тож запис із ключем `block` для `entity_hurt`, `entity_spawn`, `entity_despawn` або `player_login` ніколи не запускається.

Ключ `item` перевіряє такі руки:

- `entity_hurt`: головна рука атакувальника, яким може бути моб.
- `block_break` і `player_login`: головна рука гравця.
- `block_place`: рука, якою гравець поставив блок. Якщо той, хто ставить блок, не гравець, головна рука того, хто ставить.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` і `trade`: стек, якого стосується подія, тобто той, що використано, створено, підібрано, викинуто або отримано в торгівлі. `block_harvest` і `weight_tier`: головна рука гравця.

Кожен вид події отримує `pos`, `entity`, `player` і `item` додатково до значень нижче, тож скрипт ніколи не має знати, для якої події він запускається. `pos` це позиція події (початок світу для `server_tick` і `map_reset`). `entity` це сутність, якої стосується подія, або `null`. `player` це ця сутність, якщо вона гравець, інакше гравець, що стоїть за подією, наприклад атакувальник або вбивця, або `null`. `item` це стек, який перевіряє фільтр `item`, порожній, якщо його немає. Значення нижче це ті, які подія додає або називає сама. `mod_event` отримує ті самі чотири з власної події.

Види подій:

| Подія                | Коли викликається                                                                                                                                                                                                                                  | Додаткові значення, які отримує скрипт                                                                                                                                | Чи працює `"cancel"`                  |
| -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------- |
| `block_place`        | Блок ставиться                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `entity` (той, хто ставить)                                                                                                                   | Так                                   |
| `block_break`        | Гравець ламає блок                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`                                                                                                                                      | Так                                   |
| `entity_hurt`        | Будь-яка жива сутність, гравці включно, ось-ось отримає шкоду. Не спрацьовує для сутності, невразливої до шкоди, вже мертвої або стійкої до шкоди від вогню                                                                                        | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                                  | Так                                   |
| `entity_spawn`       | Моб уперше входить у світ (гравці не враховуються)                                                                                                                                                                                                 | `rdpl`, `entity`                                                                                                                                                      | Так, і сутність ніколи не з’являється |
| `entity_despawn`     | Моб зникає, або таймерне видалення варіанта сутності його завершує                                                                                                                                                                                 | `rdpl`, `entity`                                                                                                                                                      | Так                                   |
| `player_login`       | Гравець заходить у світ                                                                                                                                                                                                                            | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
| `player_tick`        | Кожні `every` тактів, для кожного гравця, після такту                                                                                                                                                                                              | `rdpl`, `player`, `pos`                                                                                                                                               | Ні                                    |
| `server_tick`        | Кожні `every` тактів, один раз, після такту                                                                                                                                                                                                        | `rdpl` (верхній світ), `tick` (час світу)                                                                                                                             | Ні                                    |
| `dimension_change`   | Гравець прибув в інший вимір                                                                                                                                                                                                                       | `rdpl`, `player`, `from`, `to` (номери вимірів)                                                                                                                       | Ні                                    |
| `loot_drop`          | Моб загинув, і його дропи ось-ось з’являться (`"cancel"` їх очищає)                                                                                                                                                                                | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                                   | Так                                   |
| `entity_travel`      | Сутність ось-ось перейде в інший вимір                                                                                                                                                                                                             | `rdpl`, `entity`, `from`, `to` (номери вимірів)                                                                                                                       | Так, і сутність лишається там, де є   |
| `rocket_launch`      | Ракета (Galacticraft, Extra Planets або GalaxySpace) злітає в космос: контролер запуску після перевірки воріт і рівня (`"cancel"` повертає її назад), або до карти планет (`to` це її поточний вимір, cancel ігнорується)                          | `rdpl`, `entity` (ракета), `rocket` (та сама), `player` (пасажир, порожній для безпілотної ракети), `from`, `to`                                                      | Так, і ракета повертається            |
| `rocket_land`        | Ракета (Galacticraft, ExtraPlanets або GalaxySpace) приземлилася на посадковий майданчик після польоту                                                                                                                                             | `rdpl`, `entity` (ракета), `player` (пасажир, порожній, якщо безпілотна), `to` (вимір, у якому вона приземлилася)                                                     | Ні                                    |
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
| `entity_tick`        | Кожні `every` тиків (20) для кожної завантаженої сутності, що не є гравцем. Фільтри: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                          | Ні                                    |
| `projectile_hit`     | Стріла, вогняна куля або кинутий предмет влучає в сутність або блок. `entity` це снаряд, тож фільтр `entity` називає його, як-от `minecraft:arrow`. Фільтри: `entity`, `dimension`, `biomes`                                                       | `rdpl`, `entity` (снаряд), `shooter`, `target`, `hit` (`"entity"` або `"block"`), `pos`, `player` (коли снаряд випустив гравець)                                      | Так, і удар зупиняється               |
| `block_interact`     | Гравець клацає блок правою кнопкою                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                    | Так                                   |
| `item_use`           | Гравець клацає правою кнопкою з предметом, у повітрі або по блоку. Клік по блоку може спрацювати для блоку, а потім знову для предмета                                                                                                             | `rdpl`, `pos` (null для кліку в повітрі), `player`, `item`, `hand`, а також `state`, коли клацнуто блок                                                               | Так                                   |
| `block_click`        | Гравець клацає блок лівою або правою кнопкою (`"cancel"` зупиняє клік)                                                                                                                                                                             | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                    | Так                                   |
| `entity_interact`    | Гравець клацає сутність правою кнопкою (`"cancel"` зупиняє клік)                                                                                                                                                                                   | `rdpl`, `entity`, `player`, `hand`                                                                                                                                    | Так                                   |
| `chat`               | Гравець надсилає повідомлення в чат. Скрипт, що повертає текст `"cancel"`, скасовує повідомлення; будь-який інший текст, який він повертає, замінює повідомлення                                                                                   | `rdpl`, `player`, `message`                                                                                                                                           | Так                                   |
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
| `loot_roll`          | Таблицю здобичі кинуто, і її дроп ось-ось з’явиться: скриня, блок, моб або улов із риболовлі. `"cancel"` очищає їх                                                                                                                                 | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                     | Так, і очищає дроп                    |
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
| `sleep_start`        | Гравець лягає спати                                                                                                                                                                                                                                | `rdpl`, `player`                                                                                                                                                      | Ні                                    |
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

Скрипт, остаточне значення якого — рядок `"cancel"`, скасовує подію для тих подій, які позначено в таблиці. `item_consume` і `item_pickup` є винятком: кожна з них спрацьовує двічі, і розрізняються вони через `phase`. Запис із `cancel` або `denyCancels` виконується на `start` або `before`, а кожен інший запис — на `finish` або `after`, тож скрипт, який лише повертає `"cancel"`, не скасовує ці дві події. Якщо правило зони або інший мод уже скасували подію, жоден скрипт її не бачить. `entity_despawn` не спрацьовує на вбивства, вивантаження чанків чи `/kill`.

Кожна подія, що має ключі фільтрів, читає `dimension`, `biomes`, `caveRegions`, `structure`, `season` і `claim`, а також `team` і `rank`, коли може бути залучено гравця або сутність. Є два винятки:

- `level_tick`, `environment_change` і `season_change` читають лише `dimension` і `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` і події `pack:` не читають нічого.

`rank` приймає ключ визначення рангу або список ключів і спрацьовує, коли сутність, якої стосується подія, має один із цих рангів. Ключ без простору імен бере простір імен файлу пакета, у якому стоїть фільтр. Події, чия сутність не має рангу, ніколи не збігаються з фільтром `rank`. `rdpl.rank(entity)` повертає скрипту той самий ключ як текст або порожній рядок для сутності без рангу. Ранг моба випадає, коли він приєднується до світу, а `entity_spawn` спрацьовує після цього, тож `rdpl.rank(entity)` уже дає відповідь у скрипті `entity_spawn`.

Якщо фільтр має ключ, якого подія не читає, запис пропускається, а журнал каже `the <event> event does not read the filter key '<key>', skipping the entry`.

Докладніше про ці події:

- `entity` приймає ідентифікатори та види `#monster`, `#creature`, `#ambient`, `#water_creature` і `#skeleton`.
- У `loot_drop` `entity` — це моб, що загинув, а `item` — предмет, який тримає його вбивця. У `entity_travel` `entity` — це сутність, яка переміщується.
- `loot_roll` спрацьовує для кожного кидка таблиці здобичі, після того як прибрано дроп вимкнених предметів. Він спрацьовує для кожної таблиці здобичі, включно з таблицею смерті моба, тож смерть моба запускає і `loot_drop`, і `loot_roll`. `entity` — це моб, якому належить таблиця, і він порожній для скрині. `player` — це гравець, який убив моба або відкрив скриню, і він порожній, коли жоден гравець не спричинив кидок, як-от воронкою чи командою. `pos` — це позиція моба, а якщо її немає, то гравця, а якщо і його немає, то початок координат світу.
- `table` і `targetType` приймають одне значення або список. `table` збігається з повним id (`shrine:chests/vault`) або з id без простору імен (`chests/vault`). `targetType` — це `chest` для шляху, що починається з `chests/`, `block` для `blocks/`, `entity` для `entities/`, `fishing` для `gameplay/fishing` і `other` для будь-якого іншого шляху.
- Скрипт `loot_roll` не спрацьовує повторно на кидок, який спричинили його власні команди.
- `player_tick` і `server_tick` спрацьовують кожні 20 тактів, якщо `every` не задає інше.
- `server_tick` спрацьовує один раз для сервера, за годинником верхнього світу, і не має гравця.
- `detector_change` спрацьовує в кінці тіку світу, після того як стан `powered` блока змінився. `state` — це стан детектора після перемикання, а `powered` — нове значення. Гравця немає, і скасувати подію не можна, тож картка або діалог у `runs` потребує `runsFor` зі значенням `everyone`, `dimension` або `claim`. Детектор, поставлений поруч із живленням, не спрацьовує на живлення, яке вже було.

Скрипт для одного з нових видів подій, що завершується з помилкою або працює довше за ліміт часу, вимикається до наступного перезавантаження, і в журналі з'являється повідомлення `Script <name> is turned off until the next reload`. Скрипти для інших подій продовжують працювати.

Нові види:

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

- `map_reset` спрацьовує один раз, у верхньому світі, коли скидання мапи завершується; `swept` це кількість сутностей, які скидання прибрало. Він не має `entity` чи `player`.
- `gate_open` спрацьовує, коли ворота відчиняються для гравця, що також відбувається, коли картка чи команда їх відчиняє; `gate` це ключ воріт. `gate_unlock` спрацьовує в той самий момент; `gate_refused` спрацьовує щоразу, коли ворота повертають гравця назад, із порталу, портвея або оновлення контейнера.
- `portal_lit` і `portal_travel` називають блок порталу в `portal`, `portway_activate` і `portway_travel` називають блок портвея в `portway` та його `network`; `portway_travel` також задає `from` як портвей, з якого він виходить (порожньо для предмета), і `to` як той, до якого він прямує; а `container_open` називає блок контейнера в `container`. Кожна з них читає ключі фільтра `dimension`, `entity`, `item`, `rank`, `biomes` і `caveRegions`, а також ключ власної назви: `gate` для `gate_open`, `gate_unlock` і `gate_refused`, `portal`, `portway` або `container`. Значення це ідентифікатор, короткий шлях на кшталт `ember_portal` або список таких.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` спрацьовує, коли ракета предмета з `firework` детонує; `firework` це назва предмета, а `pos` позиція блоку вибуху. Він не має `player`.
- `card_show` спрацьовує після того, як правило картки показало свою картку гравцеві; `card` це ключ правила.
- `board_move` спрацьовує після зробленого ходу, перед тим як закривається гра, яку він завершує; `from` і `to` це клітинки текстом, наприклад `e2`, `player` це перший гравець онлайн, що має сторону, яка зробила хід, і він порожній, коли хід зробив комп’ютер. `board_end` спрацьовує, коли результат встановлено; він не має `player`. Обидві ставлять `pos` на стартову позицію дошки.
- `bell_ring` спрацьовує на сервері одразу перед тим, як дзвін пакета задзвонить, чи гравець клацнув по ньому, снаряд влучив у нього чи його запустив редстоун. `pos` і `state` це дзвона, `player` це гравець, що клацнув, і він порожній для снаряда чи редстоуна, а `"cancel"` лишає дзвін беззвучним. Він читає фільтр `block`, а також `dimension`.
- Скасований `projectile_hit` залишає снаряд летіти далі: він не видаляється, не завдає шкоди і не застрягає. Правило спрацьовує по одному разу для кожної сутності чи блоку, через які пролітає снаряд, а пізніші тіки всередині тієї самої цілі скасовуються без повторного запуску. Товста стіна спрацьовує по одному разу для кожного блоку, який перетинає снаряд.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` спрацьовує після того, як нараховано нагороду серцями або втрату серцей і серця застосовано; `reward` це `id` запису, а `loss` дорівнює `true` для втрати. Він читає ключі фільтра `dimension`, `entity`, `item`, `rank`, `biomes` і `caveRegions`, як і `player_downed`, `player_revived` та `exposure_level`.
- `player_downed` спрацьовує після правил карток для гравця, що впав; `by` це сутність, яка завдала удару, порожньо, коли такої не було. `player_revived` спрацьовує після того, як товариш по команді піднімає гравця; `by` це той, хто підняв.
- `exposure_level` спрацьовує після карток, коли рівень гравця в небезпеці змінюється; `hazard` це назва файлу небезпеки, `from` і `to` старий і новий рівні, а `0` означає, що гравець не піддається небезпеці. Він не спрацьовує на перше зчитування після того, як гравець приєднався.
- `round_start` спрацьовує один раз, у верхньому світі, коли раунд відкривається, перед картками `round_start`. `round_end` спрацьовує один раз, у верхньому світі, коли мета раунду завершується, перед картками `round_end`; `objective` це назва мети, а `winner` показана назва переможця, порожньо, коли в раунді переможця немає. Жодна з них не має `entity` чи `player`, і жодна не читає ключа фільтра.
- `team_join` і `team_leave` спрацьовують після карток `team_joined` і `team_left` для гравця, який онлайн; `team` це назва команди, а `teamName` назва, якою її показують. Перехід з однієї команди до іншої запускає `team_leave`, а потім `team_join`. `intro_done` спрацьовує після того, як гравець завершує вступ до світу, по одному разу за показ. Усі три читають ключі фільтра `dimension`, `entity`, `item`, `rank`, `biomes` і `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` спрацьовує для кожного кидка, у якому названо те, що кидали: `coin`, нотація на кшталт `2d6`, кубик пакета або колода. `what` — це ця назва, із нотацією, записаною так, як її читає ключ картки `roll`, а `total` — число, якого дійшов кидок (для колоди це місце витягнутої карти в колоді, відлік від 1). Кидки, які обирають гравця, команду або переможця тай-брейку, нічого не запускають. Він читає `dimension`, `entity`, `item` і `rank`.
- `order_done` спрацьовує, коли замовлення на роботу виконано, по одному разу для кожного гравця, якого воно нагороджує, після власних нагород замовлення; `sign` — це слово `sign` замовлення, порожнє, коли його немає.
- `player_logout` спрацьовує, коли гравець виходить із сервера. `player_respawn` спрацьовує, коли гравець відродився або повернувся з Краю.
- `player_death` спрацьовує, коли гравець помирає, а `entity_death` — коли помирає будь-яка інша жива сутність; обидві спрацьовують до випадіння дропу. Вони мають `attacker` і `damageType`, як `entity_hurt`. `"cancel"` зупиняє `entity_death`, а `saveHealth` задає здоров’я, з яким лишається сутність; для `player_death` це нічого не робить. `entity` — та сутність, що померла.
- `block_interact` спрацьовує на сервері, коли гравець клацає блок правою кнопкою, по одному разу для кожної руки. Він має `state`, `facing` (грань, на яку клацнули, текстом) і `hand`, а `"cancel"` зупиняє клік. Він читає фільтр `block`, а також `dimension`, `entity` і `item`.
- `entity_hurt` також отримує `hurt`. `hurt.getAmount()` — це шкода, а `hurt.setAmount(value)` замінює її числом, яке дорівнює нулю або більше. Обидва значення — це шкода до броні, тож броня і зачарування все одно зменшують те, що сутність врешті отримує; нуль скасовує шкоду від удару.
- `loot_drop` очищає всі дропи моба, коли скрипт повертає `"cancel"`.
- `block_break` отримує `drops` — об’єкт із `drops.clear()`, який прибирає кожен дроп блоку, і `drops.add(item, count)`, що додає стак не більше ніж 32 за один злам. Він змінює дропи лише тоді, коли блок випадає предметами і злам не скасовано.

`drops`, у `loot_drop`, це список того, що випадає з моба. `drops.size()` рахує їх, `drops.stack(index)` дає стак предметів за індексом, `drops.remove(index)` забирає один, `drops.clear()` забирає всі, а `drops.add(item, count)` додає стак, що з’являється там, де загинув моб. Скрипт може додати не більше 32 стаків за одну смерть. Якщо додати більше, скрипт зупиняється з повідомленням `A loot_drop script can add at most 32 stacks`, а невідомий предмет або кількість менша за 1 зупиняють його з `Unknown item`, як і будь-яка помилка скрипта.

`drops`, у `loot_roll`, це список, який кинула таблиця, і він має ті самі методи. Ліміт у 32 стаки діє на кожний кидок, а помилка читається `A loot_roll script can add at most 32 stacks`.

`mod_event` дозволяє скрипту слухати подію іншого мода або подію самої гри за назвою її класу. Помістіть повне ім’я класу в `class`. Запис ігнорується, і журнал про це повідомляє в таких випадках:

- `class` відсутній: `a mod_event needs a class`.
- Такого класу немає: `the class <name> was not found`.
- Це не клас події, на яку можна підписатися: `the class <name> is not a Forge event`.
- `bus` називає невідому шину: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- Клас абстрактний, а `subclasses` не `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge публікує більшість подій на шині `forge`, яка типова. Деякі події генерації світу з пакета `net.minecraftforge.event.terraingen` мають власні шини. На `terrain_gen`: `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` і `BiomeEvent$CreateDecorator`. На `ore_gen`: `OreGenEvent$Pre`, `OreGenEvent$Post` і `OreGenEvent$GenerateMinable`. Інші події цього пакета, як-от `PopulateChunkEvent$Pre` і `DecorateBiomeEvent$Post`, лишаються на `forge`. Запис, чий клас публікується на іншій шині, ніж його `bus`, лишається, а журнал попереджає `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Кожен збережений запис записує в журнал рядок `mod_event hears <name> on the <bus> bus`, тож журнал показує, кого слухає кожен запис.

Рахується лише цей точний клас, якщо `subclasses` не `true`. З ним подія будь-якого класу, що успадковує `class`, також запускає скрипт, а рядок у лозі закінчується на `, and every event that extends it`. Скрипт виконується лише в потоці сервера, у світі сутності або світі події, або у верхньому світі, коли в події немає ні того, ні іншого. Подія того самого класу, яку викликав сам скрипт, його повторно не запускає. Він отримує `rdpl`, `event` (об’єкт події) і `player` (гравця, якого стосується подія, або `null`). Для оновлення ковадла (`net.minecraftforge.event.AnvilUpdateEvent`) це гравець біля ковадла, і скрипт виконується у вимірі цього гравця. Для події рівня зачарування (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) скрипт виконується у вимірі столу, `pos` це стіл, а `player` це найближчий гравець у межах 8 блоків від нього, або `null`. `filter` у `mod_event` приймає `dimension`, а для сутності, якої стосується подія, `rank`. `every` та інші ключі працюють так само, як для будь-якої події. Результат `"cancel"` скасовує подію, якщо її можна скасувати.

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

Запис має `hook` або `class`, але не обидва разом, і `hook` читається лише для `mod_event`. `every`, `filter` з `dimension` і `rank` та інші ключі працюють так само, як для будь-якого `mod_event`. Скрипт отримує `args`, список аргументів, які мод передав слухачу, і `rdpl`. Він також отримує `player`, якщо один з аргументів є гравцем. Результат `"cancel"` повертається моду, лише якщо метод слухача повертає логічне значення.

Коли мод викликає слухач у потоці сервера, скрипт запускається одразу. Виклик з головного потоку клієнта відкидається. Виклик із будь-якого іншого потоку, поки сервер працює, ставиться в чергу (до 256 викликів), яку виконує наступний такт сервера, а мод одразу отримує нульове значення. Коли черга заповнена, нові виклики відкидаються. Поки сервер не працює, виклик також відкидається.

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

У цих рядках `<id>` — це простір імен пакета і файл запису, а `<key>` — клас, поле, якщо воно є, і метод, записані як `class.field#method`, наприклад `mymod.api.MyBus.INSTANCE#register`.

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

| Ключ      | Обов'язковий    | Значення              | За замовчуванням | Що робить                                                                                                                                                                                                                                                                                                                                                                                             |
| --------- | --------------- | --------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | ні              | `server` або `client` | `server`         | `client` робить так, що запис чує повідомлення лише від клієнтів: подія `pack:`, яку випромінює серверний скрипт, до нього не доходить. Читається лише для події `pack:`. Будь-яке інше значення записується в журнал, а запис ігнорується                                                                                                                                                            |
| `accepts` | `from` `client` | об'єкт                | немає            | Значення, які може містити повідомлення, одне правило на ім'я. Список — це допустимі тексти або числа. `{ "min": 1, "max": 5 }` — число в цьому діапазоні. `{ "length": 40 }` — текст щонайбільше з такою кількістю символів. Кожне назване значення має бути присутнім, а будь-яке інше значення відкидає все повідомлення. Читається лише для запису з `from` `client`, без нього запис ігнорується |
| `every`   | ні              | ціле число тіків      | `1`              | Для запису з `from` `client` — найменший час між двома повідомленнями цього імені від одного гравця. Повідомлення раніше за цей час відкидається, і нічого не записується в журнал                                                                                                                                                                                                                    |

Скрипт запису виконується на сервері для гравця, що надіслав повідомлення. Він отримує `rdpl`, `player`, `pos` (блок, у якому стоїть гравець) і `message`, об'єкт із перевіреними значеннями. Вони ніколи не розгортаються в інші імена, тож клієнт не може перезаписати `rdpl` чи `player`. `runs`, `when`, `cancel` і `deny` запису працюють так само, як для будь-якого запису.

Повідомлення містить плоский об'єкт із текстом, числами та `true` або `false`, щонайбільше 2048 байтів JSON, під іменем щонайбільше 96 символів. `rdpl.send` відхиляє погане ім'я, вкладене значення або надто великий текст як помилку скрипта і нічого не надсилає. Сервер відкидає повідомлення без відповідного запису, те, що не проходить правила `accepts`, або пошкоджене чи завелике. Відкидання записується в журнал один раз на ім'я та причину до наступного перезавантаження:

`Client message '<name>' from <player> dropped: <reason>`

де причина це `no entry`, `not accepted` або `malformed`. Запис із невідомим `from`, `from` `client` без `accepts` або з іменем, що не є `pack:`, чи `accepts` у записі, який не є `from` `client`, записується в журнал і ігнорується. Погане правило в `accepts` теж ігнорує запис.

### Файли прив’язок клавіш

`<namespace>/keybinds/*.json` (клієнт RDPL)

Назву файлу вибираєте ви, читається лише тека, а кілька файлів складаються разом. Кожен файл оголошує одну клавішу. Клієнт додає її на екран керування під її `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Коли гравець натискає клавішу, клієнт надсилає серверу лише id прив’язки. Сервер тоді запускає `runs` для цього гравця, якщо воно є, і спрацьовує будь-який запис скрипта `key_press` для цієї прив’язки. Обидва чекають `cooldown`, що рахується в тактах і перевіряється на клієнті та на сервері. Клієнт може лише сказати, яку оголошену клавішу натиснуто, тож прив’язка не потребує клієнтського скрипта і списку допустимих значень.

Id прив’язки це її простір імен і назва файлу без `.json`, наприклад `mypack:board`. Запис `key_press` називає її ключем фільтра `keybind`.

`command` дає ванільним клієнтам ту саму дію через команду пакета: її виконання робить те саме, що натискання, з тією самою перезарядкою, тією самою функцією і тим самим записом `key_press`.

Прив’язка є функцією клієнта RDPL, як і текстура, тож ванільний клієнт клавіші не отримує. У 1.12.2 прив’язка, додана перезавантаженням ресурсів, з’являється без перезапуску.

| Ключ       | Потрібно | Значення      | Типово | Що робить                                                                                                                                                                                                                                      |
| ---------- | -------- | ------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | так      | назва клавіші | немає  | Клавіша, яку знає гра, наприклад `key.keyboard.g`. Невідома назва записується в журнал, і клавіша не реєструється                                                                                                                              |
| `name`     | так      | текст         | немає  | Підпис на екрані керування. Мовний ключ, наприклад `key.mypack.board`, там перекладається, а звичайний текст показується як написано. Назва з двокрапкою або та, яку вже використовує інша прив’язка, записується в журнал, і файл ігнорується |
| `category` | ні       | текст         | `RDPL` | Група, під якою клавіша стоїть на екрані керування                                                                                                                                                                                             |
| `runs`     | ні       | текст         | немає  | Запускається для гравця під час натискання, у тих формах, що приймає `runs` події скрипта: функція, `card:<id>`, `dialog:<id>` або `command:<line>`                                                                                            |
| `cooldown` | ні       | цілі такти    | `0`    | Найменший час між двома натисканнями цієї клавіші. Значення менше за `0` береться як `0`                                                                                                                                                       |
| `command`  | ні       | малі літери   | немає  | Команда пакета з цією назвою, зі строчних літер, цифр і підкреслень. Потребує `runs`, що є функцією. Інакше команда записується в журнал і відкидається, а прив’язка працює далі                                                               |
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

`<namespace>/hud/*.json` (клієнт RDPL)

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

| Ключ       | Потрібно | Значення                             | Типово    | Що робить                                                                                                                                                                      |
| ---------- | -------- | ------------------------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `synced`   | ні       | назва синхронізованого значення      | немає     | Синхронізоване значення, яке перевіряють ключі нижче. Без `synced` вони нічого не перевіряють                                                                                  |
| `is`       | ні       | текст, число або true/false          | немає     | З `synced`: значення має дорівнювати цьому                                                                                                                                     |
| `isNot`    | ні       | текст, число або true/false          | немає     | З `synced`: значення не має дорівнювати цьому                                                                                                                                  |
| `atLeast`  | ні       | число                                | немає     | З `synced`: значення має бути числом, не меншим за це                                                                                                                          |
| `atMost`   | ні       | число                                | немає     | З `synced`: значення має бути числом, не більшим за це                                                                                                                         |
| `above`    | ні       | число                                | немає     | З `synced`: значення має бути числом, строго більшим за це                                                                                                                     |
| `below`    | ні       | число                                | немає     | З `synced`: значення має бути числом, строго меншим за це                                                                                                                      |
| `set`      | ні       | логічне значення                     | `true`    | З `synced`: `true` потребує, щоб значення було задане, у тому числі типовим. `false` показує рядок лише тоді, коли значення не задане                                          |
| `data`     | ні       | одна перевірка або список їх         | немає     | Перевірки, як у розділі синхронізованих даних; кожна має виконуватися                                                                                                          |
| `stage`    | ні       | назва стадії або список              | немає     | Показується лише тоді, коли клієнт має кожну з цих стадій                                                                                                                      |
| `notStage` | ні       | назва стадії або список              | немає     | Ховається, поки клієнт має будь-яку з цих стадій                                                                                                                               |
| `holds`    | ні       | id предмета, тег `#` або `*`         | немає     | Показується лише тоді, коли в головній або другій руці є відповідний предмет                                                                                                   |
| `screen`   | ні       | `none`, `any` або назва класу екрана | будь-який | `none` показує лише за відсутності відкритого екрана, `any` лише коли якийсь відкритий. Назва класу, наприклад `GuiInventory`, відповідає цьому екрану без урахування регістру |
| `when`     | ні       | об’єкт                               | немає     | Умови, як у [клієнтських подіях](#клієнтські-події). Ключ, який працює лише на сервері, записує одну помилку й ігнорується, а інші ключі все одно враховуються                 |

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

Шістнадцятковий колір записується так само, як усюди у визначеннях, з `#` або без нього.

### Клієнтські події

`assets/<namespace>/scripts/client/*.json` (клієнт RDPL)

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| Вид               | Спрацьовує                                                                                                                                 |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `client_start`    | Один раз, на першому клієнтському такту після запуску гри. Гравця немає, тож запис із `when` ніколи не запускається                        |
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

| Ключ         | Потрібно                   | Значення                                        | Типово    | Що робить                                                                                                                  |
| ------------ | -------------------------- | ----------------------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ні                         | список рядків                                   | немає     | Ідентифікатори модів, простори імен або опції `config:`, які мають бути присутні                                           |
| `event`      | так                        | один із видів вище                              | немає     | Вид події. Невідомий або відсутній вид записується в журнал, а запис ігнорується                                           |
| `every`      | ні                         | цілі такти, не менше 1                          | `20`      | Клієнтські такти між запусками, лише для `client_tick`                                                                     |
| `filter`     | ні                         | об’єкт                                          | усі       | Ключі фільтра вище                                                                                                         |
| `when`       | ні                         | об’єкт                                          | немає     | Умови, які клієнт може перевірити. Ключ, який клієнт не може прочитати, відхиляє запис, а журнал називає ключ (див. нижче) |
| `show`       | ні                         | список id файлів HUD                            | немає     | Знову показує ці елементи HUD, наприклад `mypack:mana`                                                                     |
| `hide`       | ні                         | список id файлів HUD                            | немає     | Ховає ці елементи HUD, доки не спрацює `show` для того самого id                                                           |
| `sound`      | ні                         | id звукової події                               | немає     | Програє цей звук. Незареєстрований id записується в журнал раз і нічого не грає                                            |
| `volume`     | ні                         | число                                           | `1.0`     | Гучність звуку                                                                                                             |
| `pitch`      | ні                         | число                                           | `1.0`     | Висота звуку                                                                                                               |
| `line`       | `debug_text` обов’язково   | текст з `{name}`                                | немає     | Рядок F3, що додається. Дозволено лише для `debug_text`, і там він обов’язковий                                            |
| `side`       | ні                         | `left` або `right`                              | `left`    | Яка колонка F3 отримує рядок. Лише для `debug_text`                                                                        |
| `color`      | ні                         | шістнадцятковий колір                           | `#000000` | Колір рамки. Лише для `block_highlight`                                                                                    |
| `alpha`      | ні                         | число від 0 до 1                                | `0.4`     | Рівень прозорості рамки. Лише для `block_highlight`                                                                        |
| `script`     | ні                         | текст                                           | немає     | Вбудований JavaScript для запуску, див. [Клієнтські скрипти](#клієнтські-скрипти). Не разом із `scriptFile`                |
| `scriptFile` | ні                         | шлях                                            | немає     | Шлях у теці `scripts/` того самого простору імен, що закінчується на `.js`                                                 |
| `key`        | `key_press` обов’язково    | id прив’язки                                    | немає     | Прив’язка, яку слухає запис, наприклад `mypack:board`. Лише для `key_press`                                                |
| `class`      | `client_event` обов’язково | текст                                           | немає     | Повна назва класу події, яку слухати, як у `mod_event`. Лише для `client_event`                                            |
| `priority`   | ні                         | `highest`, `high`, `normal`, `low` або `lowest` | `low`     | Пріоритет, з яким подія слухається. Лише для `client_event`                                                                |
| `bus`        | ні                         | `forge`, `terrain_gen` або `ore_gen`            | `forge`   | Шина подій, на якій публікується клас. Лише для `client_event`                                                             |
| `subclasses` | ні                         | логічне значення                                | `false`   | `true` також запускає запис для кожної події класу, що розширює `class`. Лише для `client_event`                           |

Клієнт може перевіряти biomes, dimension, ключі годинника, season, environments, advancement, gameMode, worn, holds, data, теги стадій, team, notTeam, anyTeam і dietAtLeast. Він не може перевіряти structures, caveRegions, gate, portway, network, via, а також objective з scoreAtLeast, luckAtLeast або luckAtMost; запис, що використовує будь-який із них, пропускається з помилкою. Такий запис записується в журнал як `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Решту ключів `when` використовуйте так само, як на сервері. `when` зі `script` також відхиляється: `a client event cannot use a when script, ignoring the entry`.

#### Клієнтські скрипти

Клієнтський запис із `script` або `scriptFile` запускає його в потоці клієнта щоразу, коли спрацьовує подія, після того як пройдуть `filter` і `when` запису. Скрипт отримує клієнтський [об’єкт rdpl](#клієнтський-обєкт-rdpl), `player` (також `null`, де це зазначено) і значення свого виду:

| Вид                                                            | Скрипт також отримує                                                                                                                                         | Результат `"cancel"`                                                   |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Нічого більше. `client_start` і `client_logout` не мають гравця, тому `player` є `null`                                                                      | Пропускає власні `show`, `hide` і `sound` запису                       |
| `tooltip`                                                      | `item` (стек), `lines` (рядки підказки у вигляді списку, який скрипт змінює на місці), `advanced` (true, якщо натиснуто F3+H). `filter.item` вибирає предмет | Нічого                                                                 |
| `screen_open`                                                  | `screen` (проста назва класу нового екрана, наприклад `GuiInventory`) і `title` (назва контейнера для екрана контейнера, інакше порожньо)                    | Екран не відкривається, і пізніші записи не запускаються               |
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

`<namespace>/scripts/registries/*.json`

Ім’я файлу обираєте ви, читається лише тека, і кілька файлів додаються разом. Скрипт реєстру додає об’єкти до ігрового реєстру, поки гра завантажується, чого пакет інакше не може. Він потребує, щоб категорія `content` мала `load` увімкненим і `vanillaClients` вимкненим, так само як для блоків і предметів.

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

| Ключ         | Обов’язково  | Значення      | Типове значення | Що робить                                                                                                           |
| ------------ | ------------ | ------------- | --------------- | ------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ні           | список рядків | немає           | Ідентифікатори модів, простори назв пакетів або опції `config:`, що мають бути присутні, як у будь-якому визначенні |
| `registry`   | так          | назва реєстру | немає           | Реєстр, до якого додають, названий так, як його називає Forge, наприклад `minecraft:items` або `minecraft:blocks`   |
| `script`     | один із двох | текст         | немає           | Вбудований JavaScript для запуску                                                                                   |
| `scriptFile` | один із двох | шлях          | немає           | Шлях у межах `scripts/` у тому самому просторі імен, що закінчується на `.js`                                       |

Скрипт виконується один раз, коли цей реєстр відкривається для реєстрації, після того як кожен мод зареєстрував свої об’єкти. Він отримує дві речі:

- `registry` має один метод, `register(name, object)`, що додає `object` під назвою `name`.
- `java(className)` повертає клас Java за повним іменем, щоб скрипт міг створити об’єкт. Її отримує кожен вид скрипта, а не лише скрипти реєстрів. Клас, якого немає, завершує скрипт з `The class <name> was not found`.

Скрипт не отримує `rdpl`, бо світу ще не існує.

`register` записує в журнал і не реєструє об’єкт, а скрипт продовжує роботу, у таких випадках:

- Об’єкт не того виду, що тримає реєстр: `is not a <type>, not registering it`.
- Назва не в просторі імен пакета: `is not in the pack namespace <namespace>, not registering it`.
- Назва вже зайнята: `is already registered in <registry>, skipping it`.
- Сам реєстр відхиляє об’єкт: `could not be registered`.

Успіх записується в журнал як `Script <name> registered <id> in <registry>`.

Сам запис записується в журнал і ігнорується в таких випадках:

- Немає `registry`: `needs a registry`.
- Немає скрипта: `needs script or scriptFile`.
- Жоден мод не надає реєстр: `no mod provides the registry '<name>', ignoring it`.

Скрипт реєстру, що завершується з помилкою або виконується довше за ліміт, вимикається до наступного перезавантаження. Об’єкт, зареєстрований так, має лише те, що дав йому скрипт: блоку або предмету ще потрібні власні моделі, текстури та записи мови.

### Скрипти в будь-якому визначенні

Багато визначень приймають скрипт поруч зі своїм ключем функції, з тими самими чотирма ключами скрипта щоразу:

- `script`: скрипт як текст, написаний прямо тут.
- `scriptFile`: шлях до файла `.js` у `scripts/`, наприклад `"scriptFile": "scripts/greet.js"`. Задайте `script` або `scriptFile`, а не обидва.
- `args`: об’єкт значень, які скрипт читає як `args`. Один скрипт може обслуговувати багато записів, кожен зі своїми значеннями.
- `include`: список шляхів `.js`, що виконуються першими, в тій самій області, тож їхні функції доступні скрипту. Відсутній файл записується в лог як `Script <id> not found` один раз.

Ключі бувають у двох формах. У формі об’єкта ключ, що приймає ідентифікатор функції, приймає також об’єкт із `runs` і ключами скрипта:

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

У плоскій формі об’єкт уже має свій ключ функції, `runs` (для вичерпання ліміту воріт це `function`), а чотири ключі скрипта стоять поруч із ним в тому самому об’єкті:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Місце                        | Ключі                                      | Форма  |
| ---------------------------- | ------------------------------------------ | ------ |
| Діалог                       | `opens`, `closes`                          | Об’єкт |
| Замовлення                   | `wins`                                     | Об’єкт |
| Налаштування шаблона світу   | `pregenRuns`, `resetRuns`                  | Об’єкт |
| Набіг                        | `starts`, `onWave`, `wins`, `loses`        | Об’єкт |
| Команда                      | `leadRuns`                                 | Об’єкт |
| Результат настільної гри     | `wins`, `loses`, `draws`                   | Об’єкт |
| Колода, один запис на картку | `runs`                                     | Об’єкт |
| Вплив                        | `onClear`, і `onEnter` рівня               | Об’єкт |
| Реакція рідини               | `function`                                 | Об’єкт |
| Правило зони                 | `enter`, `leave`                           | Об’єкт |
| Феєрверк                     | `detonate`                                 | Об’єкт |
| Файл рангу моба              | `runs`                                     | Плоска |
| Файл правила шкоди           | `runs`                                     | Плоска |
| Файл заміни спавну           | `runs`                                     | Плоска |
| Файл розкладу                | `runs`                                     | Плоска |
| Рівень різноманітності їжі   | `runs`                                     | Плоска |
| Запис фази сутності          | `runs` і `leaveRuns`, один скрипт для обох | Плоска |
| Картка                       | `runs`                                     | Плоска |
| Відповідь діалогу            | `runs`                                     | Плоска |
| Правило випадіння блоку      | `runs`                                     | Плоска |
| Запис випадіння моба         | `runs`                                     | Плоска |
| Вичерпання ліміту воріт      | `function`, всередині `onExpire`           | Плоска |
| Команда пака                 | `runs`                                     | Плоска |

Коли задано і функцію, і скрипт, спершу запускається функція, потім скрипт. Картка, відповідь діалогу і вичерпання ліміту воріт — виняток: там скрипт запускається першим, і коли він повертає `"cancel"`, функція не запускається.

`when` картки, воріт, зони, правила крафту, початку або відповіді діалогу, правила випадіння блоку, випадіння моба чи лута гравця теж приймає ключ `script` поруч зі своїми ключами JSON. Скрипт повертає true або false, і умова виконується лише тоді, коли він повертає true. Для випадіння моба `when` оцінює моба, якого скрипт бачить як `entity`.

Скрипт, що повертає `"cancel"`, скасовує подію там, де її спусковий механізм можна скасувати: правило шкоди (шкоди не буде), вичерпання ліміту воріт (гравець лишається на решту цього перебування), картка, відповідь діалогу (відхилено, а вузол малюється знову), скрипт випадіння блоку або моба (випадіння очищаються) і правило крафту (крафт відхиляється).

Скрипт, який завершився з помилкою, не змінює нічого, тож зламаний скрипт не ламає визначення навколо себе. Кожна помилка записує в лог помилку зі стеком викликів скрипта, до ліміту `errorLogLimit`, заданого в конфігурації мода; далі помилки скрипта не записуються до наступного перезавантаження. Перезавантаження разом очищає `memory`, заплановані функції та скомпільовані скрипти.

### Де лежать файли скриптів

Усе, що стосується скриптів, лежить у теці `scripts/` пакета. Записи подій ідуть у `scripts/events/`. Файл `.js` може бути де завгодно в `scripts/`, і `scriptFile` називає його шляхом у пакеті, тож `"scriptFile": "scripts/trophy_altar.js"` читає `<namespace>/scripts/trophy_altar.js`. Предмет називає свій скрипт так само, через `script` або `scriptFile` (див. [Предмети](03-blocks-and-items-2.md#предмети)), і команда пакета так само (див. [Команди пакета](11-reference.md#команди-пакета)).

Скрипт предмета виконується на сервері, коли гравець клацає правою кнопкою з предметом. Він отримує `rdpl`, `item` (стак у руці, якою клацнули), `hand` (рядок `MAIN_HAND` або `OFF_HAND`), `player`, `pos` (клікнутий блок, або блок, у якому стоїть гравець, для кліку в повітрі) і `facing` (грань, на яку клацнули, або напрямок, куди дивиться гравець, для кліку в повітрі, текстом, наприклад `north` або `up`). Результат `"cancel"` лише пропускає `cooldown` предмета. Клік правою кнопкою все одно відбувається.

Скрипт команди отримує `rdpl`, `sender` (його методи див. у [Команди пакета](11-reference.md#команди-пакета)) і одну змінну для кожного аргументу.

Клієнтські записи скриптів ідуть у `scripts/client/`, а їхні файли `.js` лежать у `scripts/`, як і інші, і називаються через `scriptFile` так само. Їх читає клієнт, а не сервер, і вони є частиною [Клієнтських подій](#клієнтські-події). Частина файла HUD також може назвати скрипт, див. [Скрипти HUD](#скрипти-hud). F3+T перезавантажує їх: перескановує паки, очищає скомпільовані скрипти, лічильники помилок, клієнтську `memory()` і заплановані функції та читає файли знову.

### Об’єкт rdpl

Скрипт досягає гри через `rdpl`. Його члени:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Член                                                             | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | Гравець, або `null`, коли в події його немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `level`                                                          | Світ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `runCommand(command)`                                            | Виконує команду від імені гравця, або від спавну світу, коли гравця немає, на рівні дозволу `scriptLevel` з наборів конфігурації (типово 2). Повертає true у разі успіху                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `give(item, count)`                                              | Видає гравцеві вказану кількість предмета                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `actionbar(text)`                                                | Показує текст на панелі дій гравця. Нічого не робить, коли гравця немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cooldown(item, time)`                                           | Ставить предмет на перезарядку для гравця на вказаний час: кількість тактів або текст на кшталт `"500ms"` чи `"1.5s"` (див. `schedule`). Нічого не робить, коли гравця немає. Невідомий предмет або час, що не є числом чи таким текстом, викликає помилку скрипта, з гравцем або без нього                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `card(id, "key=value", ...)`                                     | Показує картку з переданими аргументами. Повертає false для невідомого ідентифікатора картки або коли гравця немає, інакше true. Аргумент, що не має вигляду `key=value`, ігнорується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `schedule(time, function)`                                       | Виконує функцію через вказаний час, але не раніше ніж через 1 такт. Час це кількість тактів або текст із числом і `ms` чи `s`, наприклад `"500ms"` або `"0.3s"`, де число може бути дробовим. Текст рахує 20 тактів на секунду і округлює вгору, тож `"3s"` це 60 тактів, `"500ms"` це 10, `"0.3s"` це 6, а `"1ms"` це 1. Інший текст, наприклад `"junk"`, є помилкою скрипта, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, і нічого не заплановано. Одночасно може чекати не більше 1000 функцій, зайві відкидаються. Перезавантаження або вивантаження верхнього світу очищує чергу. Функція, запланована подією з гравцем, відкидається, якщо цей гравець не в мережі, коли настає час                                           |
| `data()`, `data(player)`, `teamData(name)`                       | Збережене сховище з `get`, `set`, `has` і `remove`. Зберігає текст, числа, true/false, об’єкти, масиви, стеки предметів і NBT-компаунди, і записується в збереження світу. `get` повертає об’єкт або масив як нову копію, тож змініть її і знову викличте `set`, щоб зберегти зміну; стек повертається як стек предметів. `set` викликає помилку скрипта, називає ключ і зберігає старе значення, коли значення містить функцію або інший Java-об’єкт, об’єкт з ключем `rdpl_type`, об’єкт, що містить сам себе, більш ніж 16 рівнів вкладеності або більше 64 КБ після збереження. Число зберігається як число, ніколи як байт. `data()` — світове, `data(player)` — гравця, `teamData(name)` — команди. `data()` і `teamData` повертають `null`, коли світ не має сховища, а `data(player)` викликає помилку скрипта, коли гравця немає |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Створює стек предметів з ідентифікатора на кшталт `minecraft:diamond` і кількості, із значенням метаданих третім аргументом, або з компаунда, який повернув `save()` стека. Невідомий предмет, кількість менше 1 або порожній збережений компаунд викликають помилку скрипта. Стек має всі методи стека предметів, а його власний `save()` повертає NBT-компаунд, який `stack(saved)` перетворює назад на той самий стек                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `clearData(scope)`                                               | Очищає збережене сховище. Область це `"world"`, `"player"` для гравця, для якого виконується скрипт, або `"team:<name>"`. Будь-яка інша область викликає помилку скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `sync(name, value)`                                              | Задає синхронізоване значення для гравця, або для світу, коли в події немає гравця. Значення це текст, число або true/false. Повертає true, коли його задано, і false, коли правила його відхиляють, що записується в журнал. Будь-яке інше значення викликає помилку скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `syncTo(player, name, value)`                                    | Те саме, що `sync`, для іншого гравця                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `syncAll(name, value)`                                           | Те саме, що `sync`, для світу                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `unsync(name)`                                                   | Видаляє значення гравця, або світу, коли в події немає гравця. Повертає true, якщо значення було                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `unsyncFor(player, name)`                                        | Те саме, що `unsync`, для іншого гравця. Повертає true, коли було значення для видалення                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `unsyncAll(name)`                                                | Те саме, що `unsync`, для світу                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `syncedFor(player, name)`                                        | Те саме, що `synced`, для іншого гравця: його власне значення, потім значення його команди, потім світу, потім типове. Повертає `null`, коли нічого не задано                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `synced(name)`                                                   | Повертає значення так, як його бачить читання: спершу значення гравця, потім значення його команди, потім світу, потім типове. Коли в події немає гравця, спершу значення світу, потім типове. Повертає `null`, коли нічого не задано                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Перевіряє, додає або знімає стадію: стадію GameStages або тег на гравцеві, залежно від того, який провайдер стадій вибрано в пакеті (див. [Параметри пакета](02-how-packs-work.md#параметри-пакета)). Без гравця `hasStage` повертає false, а дві інші нічого не роблять. Теги, які встановлює пакет, переживають смерть (GameStages зберігає свої, коли він встановлений)                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `score(objective)`, `setScore(objective, value)`                 | Читає або встановлює рахунок гравця в цілі табло. Без гравця `score` повертає 0, а `setScore` нічого не робить. `setScore` викликає помилку скрипта для невідомої цілі, з гравцем або без нього                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `team()`                                                         | Назва команди гравця, або порожній рядок, коли гравець не в команді або гравця немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `teamMembers()`                                                  | Доступний лише для читання список гравців онлайн у команді гравця. Порожній без гравця                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `joinTeam(name)`                                                 | Ставить гравця до команди з такою назвою з пакета, так само як це робить власне приєднання до команди, тож спрацьовують картки `team_joined` і `team_left` та події `team_join` і `team_leave`. Повертає false для назви, якої жоден пакет не визначає, або коли гравця немає; інакше true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `teamScore(objective)`                                           | Рахунок команди гравця за метою табло. Повертає 0 для невідомої мети, гравця без команди або коли гравця немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `addScore(objective, points)`                                    | Нараховує очки гравцеві за мету рахунку з файлу `scores` пакета, так само як це роблять убивство чи картка, тож застосовуються `individuals`, `teamTotals`, `ends` і виміри правила, а раунд, що досяг рахунку, завершується. Нічого не робить для мети, яку жоден пакет не рахує, після завершення раунду або без гравця                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `roundRunning()`                                                 | true, поки триває раунд, який завершується і блокує свої команди; false між раундами і тоді, коли жоден раунд не блокує команди                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `rank(entity)`                                                   | Ключ рангу моба, що випав сутності, наприклад `mypack:elite`, або порожній рядок, якщо рангу немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `dialog(id)`                                                     | Відкриває для гравця діалог із цим id, без мовця. Повертає false для невідомого id діалогу або коли гравця немає; інакше true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `run(kind, id, args)`                                            | Запускає картку, діалог, ворота, команду, раунд або зону для гравця. `args` це об’єкт пар `key` і `value`, які отримує картка; інші види його ігнорують. Повертає false і записує причину в лог, коли пак не має такого ідентифікатора або потрібен гравець, а його немає. Для будь-якого іншого виду записується `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                         |
| `loot(table)`                                                    | Кидає таблицю лута з цим ідентифікатором, наприклад `minecraft:chests/simple_dungeon`, у позиції гравця (спавн світу, коли гравця немає) і повертає стаки списком                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `def(kind, id)`                                                  | Завантажений JSON визначення цього виду, наприклад `cards` або `dialogs`, лише для читання. Об’єкт заморожений, тож змінюйте копію. Повертає `undefined` і записує причину в лог для невідомого виду, відсутнього чи хибного файла або коли жоден скрипт не виконується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `emit(name, values)`                                             | Запускає подію скрипта `pack:<name>` для записів у `scripts/events`, які її називають, з `values` як прив’язками. Повертає true, коли один із них скасовує подію, інакше false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `isDisabled(itemId)`                                             | True, коли [Вимкнені блоки та предмети](04-crafting-loot-and-trade.md#вимкнені-блоки-та-предмети) вимикає предмет у вимірі, в якому виконується скрипт. Приймає id на кшталт `minecraft:wool` або `minecraft:wool:5`; id, якого немає в жодного предмета, записується в журнал, і повертається false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hearts()`                                                       | Серця гравця за правилами сердець, наприклад `10`; `0`, коли гравця немає                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `grantHearts(id)`                                                | Нараховує гравцеві нагороду або втрату серцями з цим `id`, ігноруючи його `when`. True, коли нараховано; false, коли такого запису немає, це запис `while_met` або досягнуто його ліміту                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gate(name)`                                                     | Ворота з цим ключем або назвою файлу, або помилка скрипта, якщо їх немає. Його `open()` є true, коли ворота пускають гравця події; `grant(player)` відчиняє їх для гравця, а `revoke(player)` знову зачиняє, як це роблять `/rdplserver gate grant` і `revoke`. `grant` повертає false для командних воріт, коли гравець не в команді                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hasAdvancement(id)`                                             | True, якщо гравець має досягнення                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weight(player)`                                                 | Вага гравця за правилом ваги предметів, так, як її рахує смуга ваги. 0, коли ваги не визначено, або для гравця, якого правило не враховує, наприклад у творчому режимі, якщо не задано `creative`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weightLimit(player)`                                            | Ліміт ваги гравця, з урахуванням бонусів. 0, коли ваги не визначено                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.scan(player, match)`                                      | Рахує відповідні предмети в інвентарі гравця та в скриньках-шульках у ньому. `match` — ідентифікатор предмета, форма з `#` або функція, яка отримує кожен стек                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.scanAt(x, y, z, match)`                                   | Та сама кількість, але для контейнера на цій позиції. 0 у claim, де гравець не може будувати, коли увімкнено `respectClaims`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.capability(x, y, z, type)`                                | Повертає обробник блока на цій позиції для `type`, яким є `"items"`, `"fluids"` або `"energy"`. Спершу запитує блок без сторони, далі з кожною з шести сторін. `"items"` приймає також будь-який звичайний блок інвентаря. Повертає `null`, коли блок не завантажено, він не має такого обробника, знаходиться в claim, де гравець не може будувати, коли увімкнено `respectClaims`, або `type` є чимось іншим                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.scanAt(who, match)`                                       | Та сама кількість, але для сховища предметів сутності. `who` це сама сутність або її UUID у вигляді тексту. Повертає 0, коли сутність не завантажено або в неї немає сховища                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.capability(who, type)`                                    | Те саме, що форма з позицією, але для сховища сутності: `who` це сама сутність або її UUID у вигляді тексту, а `type` це `"items"`, `"fluids"` або `"energy"`. Повертає `null`, коли сутність не завантажено або в неї немає сховища такого типу                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.biome(x, y, z)`                                           | Id біома на цій позиції, наприклад `minecraft:plains`. Повертає `null`, коли позицію не завантажено                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.caveRegion(x, y, z)`                                      | Ключ печерного регіону на цій позиції, наприклад `mypack:crystal`. Повертає `null` поза будь-яким печерним регіоном або коли позицію не завантажено                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `claimAt(pos)`                                                   | Назва власника claim у цій позиції або порожній рядок                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.nearest(kind, x, y, z)`                                   | Найближча споруда такого виду у вигляді об’єкта з `x`, `y` і `z`, або `null`. `kind` це назва споруди, яку розмістив RDPL, ті самі назви, що приймає `/rdpl goto`. Вона читає лише місця, які RDPL вже записав, тож ніколи не шукає у світі; ванільні споруди знаходяться через `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.inStructure(x, y, z, id)`                                 | Правда, коли позиція всередині споруди або в межах 32 блоків від розміщеної. `id` це назва ванільної споруди або назва розміщеної споруди                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.dimension()`                                              | Лише для читання вигляд рис виміру світу з `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (назви активних середовищ) і `season` (назва сезону або `null`). Вимір без визначення показує ванільні значення                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `playIntro()`                                                    | Відтворює вступ до світу для гравця з файлами, чиї `when` і `requires` виконуються для нього, навіть той з `once`, який він уже бачив. Повертає true, коли починає. false без гравця, коли гравець уже читає вступ, на ванільному клієнті або коли жоден файл не застосовується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environment(dimension)`                                         | Назви активних середовищ виміру з id, наприклад `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `season(dimension)`                                              | Назва поточного сезону виміру з id, або `null`, коли в ньому немає сезонів                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.placeStructure(template, x, y, z)`                        | Розміщує шаблон структури на позиції. Повертає false, коли такого шаблону немає, або, з увімкненим `respectClaims`, коли будь-яка частина лежить у claim, де гравець не може будувати                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.summon(id, x, y, z, nbt)`                                 | Створює сутність на позиції, з необов’язковим NBT. Некоректний NBT викликає помилку скрипта (`Bad entity NBT`), а виклик повертає false, коли сутність не вдалося створити, або, з увімкненим `respectClaims`, коли позиція в claim, де гравець не може будувати. З порожнім NBT моб також отримує таке саме початкове налаштування, як природний спавн                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

#### Клієнтський об’єкт rdpl

Клієнтський скрипт отримує менший `rdpl`. Серверних членів `data`, `runCommand`, `give`, `summon` і `sync`, а також решти таблиці вище там немає, і виклик будь-кого з них є помилкою скрипта, яка його називає.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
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

Кожен скрипт отримує `java(className)`: подія, скрипт предмета, функція, яку запускає команда, відкладена функція, скрипт реєстру і скрипт `calls`. Вона повертає клас із повним іменем, наприклад `net.minecraft.item.ItemFood`, тож скрипт може викликати його статичні методи або створити об’єкт через `new`. Можна запросити будь-який клас із classpath гри, без списку дозволених, і жоден клас не відхиляється, зокрема `java.lang.Runtime` та об’єкти рефлексії. Якщо клас ще не завантажено, виклик завантажує й ініціалізує його. Ім’я, що не є класом, завершується з помилкою `The class <name> was not found`. Клас, якому потрібен інший клас, відсутній на цьому боці (наприклад, на сервері клас, чиї методи використовують типи лише для клієнта), завершується з помилкою `The class <name> cannot be used on this side`, із назвою відсутнього класу, і сервер продовжує роботу. `Packages` не існує в жодному скрипті.

`rdpl.implement(interfaceName, methods)` повертає Java-об’єкт, що реалізує інтерфейс з повним іменем, тож скрипт може передати слухач класу Java, який його очікує. `methods` це об’єкт, чиї властивості-функції є методами інтерфейсу, наприклад `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Виклик об’єкта запускає відповідну функцію на потоці сервера, з тим самим лімітом часу і бюджетом тактів, що й будь-який запуск скрипта. Аргументи доходять до функції як значення скрипта, а її результат перетворюється на тип повернення методу. Метод, якого немає в об’єкті, виконує метод інтерфейсу за замовчуванням, якщо він є, інакше повертає нульове значення свого типу (0, false або null) і записує один рядок у журнал. `equals`, `hashCode` і `toString` діють на сам об’єкт. Виклик із потоку, відмінного від потоку сервера, не запускає скрипт, повертає нульове значення і записує один рядок у журнал. Функція, що кидає виняток, записується в журнал як будь-яка помилка скрипта, а виклик повертає нульове значення.

### Обмеження

- Виконання зупиняється через 50 мс. Помилка в журналі називає скрипт. Рушій перевіряє годинник кожні 10000 інструкцій, тож виконання може трохи перевищити ліміт.
- `try`/`catch` не може втримати виконання понад цей ліміт.
- Помилки записуються в журнал із шляхом скрипта в пакету. Вони ніколи не ламають гру.
- `every` і фільтри перевіряються до запуску скрипта, що стримує витрати.
- Скрипти компілюються один раз і зберігаються в кеші до `/rdplserver reload`.
- Клієнтський скрипт зупиняється через 5 мс на кожен запуск. Для нього немає налаштування, і та сама перевірка годинника кожні 10000 інструкцій застосовується, тож він може трохи перевищити ліміт.
- Скрипт, який тричі поспіль завершується помилкою або перевищує ліміт часу, вимикається до наступного перезавантаження. Чистий запуск починає лік знову, а помилки зараховуються скрипту, тож скрипт `tooltip`, що видає помилку при кожному наведенні, вимикається після третього наведення. На сервері `disableOnError` вирішує, які види так роблять.
- Клієнтський скрипт, який вимкнено або який завершився помилкою, лише записується в `logs/rdpl.log` теки запуску клієнта. Гравцеві в чаті про це ніхто не повідомляє.
- Повідомлення, надіслане через `rdpl.send`, має щонайбільше 2048 байтів JSON під іменем щонайбільше 96 символів, а сервер приймає одне від кожного гравця за кожні `every` тіків. Див. [Повідомлення від клієнта](#повідомлення-від-клієнта).

### Налаштування скриптів

*scripts*

Вони містяться в категорії конфігурації `scripts`, а `scriptLevel` у `commands`. `commandLevels` немає в конфігурації: він іде в `settings` [шаблону світу](06-the-world-1.md#шаблони-світу).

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

| Ключ                    | Значення                      | Типово   | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------- | ----------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | список видів подій або `none` | порожньо | Види подій, які вимикають скрипт до наступного перезавантаження, коли він завершується з помилкою або працює надто довго. Порожнє значення зберігає типовий набір: кожен вид, крім `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` і `player_login`. `none` не вимикає жодного скрипта. Список замінює типовий набір                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `errorLogLimit`         | ціле число, `0` без ліміту    | `0`      | Скільки помилок журнал називає для одного скрипта. Досягнувши ліміту, один рядок повідомляє, що скрипт записав стільки, а його наступні помилки не записуються до наступного перезавантаження                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `timeLimitMs`           | мілісекунди, не менше 1       | `50`     | Скільки може тривати один запуск скрипта, перш ніж його зупинять                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tickBudgetMs`          | мілісекунди, `0` без ліміту   | `0`      | Найбільше, що всі скрипти разом можуть використати за один такт сервера. Запуск скрипта, який почався б після цього, чекає наступного такту, а функції за розкладом, яким настав час, чекають у черзі                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `maxScheduledPerScript` | ціле число, `0` без ліміту    | `0`      | Скільки функцій за розкладом може одночасно чекати в одного скрипта. Понад ліміт відкидаються                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `respectClaims`         | `true` або `false`            | `false`  | `true`: `placeStructure`, `summon`, позиційна форма `capability` і `scanAt` відмовляють у місці всередині захисту, де гравець скрипта не може будувати. Без гравця відмовляє будь-який захист. `false` ігнорує захисти                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `stopOnCancel`          | `true` або `false`            | `true`   | `true`: запис `mod_event` або хука зупиняє свою подію на першому скасуванні. `false`: решта його записів усе одно виконується. Кожна інша подія завжди зупиняється на першому скасуванні                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `commands.scriptLevel`  | `0` до `4`                    | `2`      | Рівень дозволу, з яким `rdpl.runCommand` виконує свою команду. `2` дозволяє те, що може командний блок, `4` будь-що                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `commandLevels`         | список `name=level`           | порожньо | Задається в `settings` шаблону світу, наприклад `["gate=3", "weight own=0", "talk open=2"]`. Рівень дозволу кожної частини `/rdplserver`, один запис `name=level` на частину, за шкалою, якою користується `goto`: `4` закриває частину для всіх, `3` для оператора, `2` також для командного блока, `0` для будь-кого. Частина, яку не перелічено, зберігає власний рівень: `2` для `card`, `data`, `portway`, `environment`, `season`, `portal` і `talk open`, `0` для `intro`, `team`, `round`, `game`, `sneak`, `talk` і `weight own`, що є звичайною `/rdplserver weight`, яка читає вашу власну вагу, рівень `commandLevel` у налаштуваннях claims для `claim`, `unclaim` і `claims`, а `3` для всіх інших. `goto` і `game` зберігають `gotoLevel` і `gameLevels`. Автодоповнення пропонує лише ті частини, які відправник може виконати |

## Шар керування

*керування*

Усе, що зупиняє або змінює генерацію, згруповано, і кожна група має один ключ у категорії `control` конфігурації з трьома значеннями:

| Значення  | Що це означає                                                                         |
| --------- | ------------------------------------------------------------------------------------- |
| `default` | Вирішує пакет. Власні типові значення цього мода заповнюють те, що він не вказав      |
| `global`  | Налаштування пакета ігноруються, і використовуються власні типові значення цього мода |
| `off`     | Групу повністю вимкнено, і жоден пакет не може її ввімкнути                           |

Групи: `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` і `server`.

Налаштування визначаються за ланцюжком **біом → шаблон світу → типове значення**. Конфігурація вирішує лише, хто перемагає; самі налаштування задаються в блоці `settings` шаблону світу. Старіші версії читають їх також із конфігурації: значення, залишене там, ігнорується, тож перенесіть його в шаблон світу:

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

Якщо керування групою має значення `default`, вони перемагають, за `global` вони ігноруються, і діють типові значення, а за `off` уся група нічого не робить, що б не казав будь-який пакет.

[Зміст](../../HOWTO.md#українська) · [← Назад](08-game-modes.md) · [Далі →](09-control-2.md)
