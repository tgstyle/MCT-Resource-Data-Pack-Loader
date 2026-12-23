[Содержание](../../HOWTO.md#русский) · [← Назад](08-game-modes.md) · [Далее →](09-control-2.md)

# Управление

## Скрипты

Скрипт запускается, когда JSON пака называет его через `scriptFile` (файл `.js` в паке) или `script` (JavaScript, написанный прямо в JSON). Файл `.js`, который не назван ни в одном JSON, никогда не запускается. Скрипты пишутся на JavaScript примерно уровня ES6. RDPL выполняет их встроенным в мод движком Rhino, как интерпретируемый код. Ниже сначала разобран один работающий скрипт, а затем приведён справочник: события, объект `rdpl`, значения, которые получает скрипт, какой JavaScript работает и куда попадают ошибки.

### Включение скриптов

Пак с корректной записью в файле `scripts/events/*.json` запускает свои скрипты, как только загружается, а `/rdplserver reload` загружает их заново. Ни одна настройка в конфиге не выключает скрипты событий, скрипты предметов или `rdpl`, и в логе никогда не написано, что скрипт пропущен из-за того, что скрипты выключены.

Скрипты реестров — единственное исключение. Они запускаются во время загрузки игры, поэтому категории `content` нужны `load` во включённом виде (по умолчанию) и `vanillaClients` в выключенном (по умолчанию). Если что-то из этого изменено, скрипты реестров не запускаются, и в логе об этом ничего нет. При значениях по умолчанию запись, реестр которой не предоставляет ни один мод, пишется в лог как `no mod provides the registry '<name>', ignoring it`.

Поэтому скрипт, который установлен, но ничего не делает, не выключен. Проверьте JSON пака и лог (см. [Куда попадают ошибки](#куда-попадают-ошибки)).

### Первый скрипт

Этот пак показывает, что лежало в сундуке. Когда игрок ломает сундук, панель действий показывает, сколько золотых слитков в нём было. Пак — это zip в `rdploader/` со следующей структурой:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` стандартный:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` называет событие, фильтрует его по сундукам и указывает на файл скрипта:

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

Скрипт получает `pos` (позицию сломанного блока) и `rdpl`, потому что `block_break` их передаёт, как указано в таблице видов событий. `rdpl.world.scanAt` считает золотые слитки в контейнере на этой позиции, а `rdpl.actionbar` показывает текст игроку, который сломал блок.

Чтобы попробовать:

1. Положите zip в `rdploader/` и запустите мир или выполните `/rdplserver reload` в уже запущенном мире.
2. Поставьте сундук, положите в него несколько золотых слитков и сломайте его.
3. Панель действий покажет `Chest held 3 gold ingots, item handler: true` с вашим количеством.

Если ничего не происходит, откройте `logs/rdpl.log` в папке игры. В логе указан файл, и запись пропускается, если в ключе опечатка, событие неизвестно или `scriptFile` не начинается с `scripts/` и не заканчивается на `.js`. Скрипт, который выдаёт ошибку, записывается как `Script shrine:scripts/chest_broken.js failed: ...` с номером строки.

### Примеры

Все эти примеры есть в паке RDPLExampleScripts, в `assets/shrine/`, кроме последних двух.

Встроенный `script` хранит короткий скрипт прямо в JSON, без файла `.js`. Итоговое значение скрипта решает: если это текст `'cancel'`, событие отменяется. Эта запись отменяет удар по овце, когда игрок держит палку, и ставит палку на перезарядку на две секунды:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Каждый запуск начинается с новых переменных, поэтому скрипт, которому нужно что-то помнить, сохраняет это через `rdpl.data()`. `scripts/login.js`, который запускает запись `player_login`, считает визиты игрока:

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

`rdpl.memory()` — ещё одно место для данных между запусками и единственное общее для всех скриптов. Метод возвращает одну карту на весь сервер, которую каждый скрипт читает и пишет через `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` и `keys()`. В отличие от `rdpl.data()`, она хранит значение как есть, в том числе функцию, так что один скрипт может сохранить вспомогательную функцию, а другой её вызвать. Она не сохраняется на диск: `/rdplserver reload` и остановка сервера очищают её, поэтому скрипт, не найдя ключ, задаёт его заново.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Паку, которому нужно только выдавать предметы при входе, запись события не нужна. Файл в `starting_items/` выдаёт свои предметы, когда игрок заходит в игру:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Ключ               | Тип     | По умолчанию | Значение                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | ------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `replaceInventory` | boolean | `false`      | `true`: инвентарь игрока очищается до выдачи предметов                                                                                                                                                                                                                                                                                                                   |
| `items`            | список  | нет          | Стопки для выдачи. Каждая запись имеет `item` (например `minecraft:bread`, с метой или NBT, как в других местах), `count` от 1 и больше, по умолчанию 1, и необязательный `slot`: число от 0 до 40 или `head`, `chest`, `legs`, `feet` или `offhand`. Занятый слот переходит к обычной выдаче, а неверное значение пишет ошибку в лог и использует первый свободный слот |
| `once`             | boolean | `true`       | `true`: каждый игрок получает предметы при первом входе после появления файла и больше никогда. `false`: предметы выдаются при каждом входе                                                                                                                                                                                                                              |

Флаг `once` хранится для каждого игрока под именем пака и файла, так что файл, добавленный позже, выдаёт предметы и тем, кто уже заходил. Что не помещается в инвентарь, падает к ногам игрока. Запись без `item` или с неизвестным предметом пишется в лог вместе с именем файла и записью и пропускается.

`rdpl.schedule` запускает функцию позже. `scripts/altar_placed.js` запускается, когда игрок ставит золотой блок в верхнем мире, читает и записывает данные мира, игрока и команды, призывает овцу и через пять секунд показывает второе сообщение на панели действий:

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

Скрипт `loot_drop` меняет то, что выпадает из моба, через `drops`. Этот убирает гнилую плоть из дропа зомби и добавляет изумруд:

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

Цикл идёт на убыль, чтобы удаление стопки не сдвигало индексы стопок, которые ещё предстоит проверить.

Скрипт `loot_roll` работает с результатом любой таблицы лута, а не только моба. Этот скрипт добавляет изумруд к каждому розыгрышу таблицы сундука из пака:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Скрипт реестра добавляет предмет во время загрузки игры. Его запись лежит в `scripts/registries/`, а не в `scripts/events/`:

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

Имя должно быть в собственном пространстве имён пака, здесь `shrine`. Предмету всё равно нужны модель, текстура и запись языка, чтобы он правильно выглядел в игре.

### Какой JavaScript работает

Движок — Rhino, настроенный на уровень языка ES6 и работающий в интерпретируемом режиме. Работает следующее:

- `var`, `let` и `const`, при этом `let` и `const` ограничены своим блоком
- стрелочные функции, параметры по умолчанию, а также распространение и остаток `...`
- шаблонные строки, например `` `Visit ${visits}` ``
- деструктуризация массивов и объектов в объявлениях и в параметрах
- `for...of`, генераторы с `function*` и `Symbol`
- `Map`, `Set`, `WeakMap` и `WeakSet`
- `JSON.parse` и `JSON.stringify`, а также `Math`, включая оператор `**`
- `??`, `??=` и `?.`
- строковые методы, такие как `includes`, `startsWith`, `repeat` и `at`, методы массивов, такие как `includes`, `at` и `flatMap`, а также `Object.assign` и `Object.fromEntries`

Не работает:

- `class`. Это зарезервированное слово, которое парсер отклоняет, поэтому скрипт с ним не компилируется. Используйте функцию и объект.
- `async` и `await`, а также `import` и `export`.
- `Packages` в любом скрипте. Вместо него используйте `java(className)` (см. [Что доступно скрипту](#что-доступно-скрипту)).
- Имена из браузера и Node, например `console`, `setTimeout` и `require`. Скрипту их не дают. Для ожидания используйте `rdpl.schedule`, а для сообщений — лог.

Каждый запуск начинается с новых переменных: `var`, заданная в одном запуске, в следующем пропадает. Всё, что должно сохраниться, храните в `rdpl.data()`. Запуск останавливается примерно через 50 мс (см. [Ограничения](#ограничения)), а стек вызовов глубже 200 приводит к ошибке.

### Какие значения получает скрипт

Каждое событие передаёт скрипту собственные значения (см. таблицу видов событий). Это объекты самой игры, поэтому скрипт вызывает имена методов MCP 1.12.2, например `pos.getX()` и `player.getName()`. RDPL сопоставляет читаемые имена с обфусцированными членами игры; метод, которого нет в таблице ниже, доступен, если у него есть читаемое имя MCP. Метод, который принимает игровой тип как аргумент, например `DamageSource`, нельзя вызвать из скрипта события, потому что скрипт не может его создать.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (позиция блока):

| Член                                     | Что даёт                           |
| ---------------------------------------- | ---------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Координаты, числами                |
| `up()`, `down()`                         | Позиция на один блок выше или ниже |
| `north()`, `south()`, `east()`, `west()` | Позиция на один блок в стороне     |
| `add(x, y, z)`                           | Позиция, сдвинутая на столько      |

`state` (состояние блока):

| Член                           | Что даёт                                  |
| ------------------------------ | ----------------------------------------- |
| `getBlock()`                   | Блок                                      |
| `getBlock().getRegistryName()` | Id блока, например `minecraft:gold_block` |
| `getMaterial()`                | Материал блока                            |
| `isFullCube()`                 | Истина для полного куба                   |

`entity` и `player` (игрок — это сущность с дополнительными членами):

| Член                                         | Что даёт                                          |
| -------------------------------------------- | ------------------------------------------------- |
| `getName()`                                  | Имя; имя игрока или моба                          |
| `getEntityId()`, `getUniqueID()`             | Числовой id и UUID (вызовите у него `toString()`) |
| `getPosition()`                              | Позиция блока, в котором он стоит                 |
| `posX`, `posY`, `posZ`                       | Его точная позиция, как поля                      |
| `isDead`                                     | Истина, когда его удалили                         |
| `isBurning()`, `isSneaking()`, `isInWater()` | Истина, пока горит, крадётся или в воде           |
| `getHealth()`, `getMaxHealth()`              | Здоровье живой сущности, моба или игрока          |
| `setHealth(value)`                           | Задаёт здоровье живой сущности                    |
| `getHeldItemMainhand()`                      | Стопка в основной руке                            |
| `getEntityWorld()`                           | Мир, в котором он находится                       |
| `getDisplayName()` (игрок)                   | Имя, как оно показано в чате                      |
| `getFoodStats().getFoodLevel()` (игрок)      | Уровень голода игрока                             |
| `isCreative()` (игрок)                       | Истина в творческом режиме                        |
| `addExperienceLevel(n)` (игрок)              | Выдаёт игроку n уровней опыта                     |
| `getTags()` (игрок)                          | Теги игрока, включая те, что задаёт `addStage`    |

Стопка предметов, например `player.getHeldItemMainhand()` или `drops.stack(0)`: `getCount()` — сколько штук, `isEmpty()` — истина для пустоты, `getItem().getRegistryName()` — id предмета, а `getDisplayName()` — его имя.

Простые значения:

| Имя          | В событиях                                            | Что это                                                                                                                                               |
| ------------ | ----------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | Сущность, которая нанесла урон, или `null` для падения, огня и подобного. Проверьте на `null` перед использованием                                    |
| `damageType` | `entity_hurt`, `loot_drop`                            | Текст, например `player`, `mob`, `fall`, `lava` или `drown`                                                                                           |
| `amount`     | `entity_hurt`                                         | Урон, числом                                                                                                                                          |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Номера измерений: `0` для верхнего мира, `-1` для Нижнего мира, `1` для Края. Для `portway_travel` это ID блоков портвеев, а `from` пуст для предмета |
| `from`, `to` | `entity_phase`                                        | Номера фаз: `0` для базовой и `1` для первой фазы                                                                                                     |
| `tick`       | `server_tick`, `entity_tick`                          | Игровое время верхнего мира для `server_tick`                                                                                                         |
| `event`      | `mod_event`                                           | Объект события класса, названного в `class`; его читаемые методы работают                                                                             |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | Список дропа, см. ниже таблицы видов событий                                                                                                          |
| `hurt`       | `entity_hurt`                                         | Объект урона, см. ниже таблицы видов событий                                                                                                          |
| `swept`      | `map_reset`                                           | Число сущностей, которые удалил сброс                                                                                                                 |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | Ключ ворот                                                                                                                                            |
| `portal`     | `portal_lit`, `portal_travel`                         | ID блока портала                                                                                                                                      |
| `portway`    | `portway_activate`, `portway_travel`                  | ID блока портвея                                                                                                                                      |
| `network`    | `portway_activate`, `portway_travel`                  | Сеть портвея                                                                                                                                          |
| `container`  | `container_open`                                      | ID блока контейнера                                                                                                                                   |
| `board`      | `board_move`, `board_end`                             | Имя доски, как его задала `game board start`                                                                                                          |
| `game`       | `board_move`, `board_end`                             | Имя файла игры, например `chess`                                                                                                                      |
| `side`       | `board_move`                                          | Имя стороны, которая сделала ход                                                                                                                      |
| `piece`      | `board_move`                                          | Имя фигуры, которая сделала ход                                                                                                                       |
| `winner`     | `board_end`                                           | Имя выигравшей стороны или `draw`                                                                                                                     |
| `reason`     | `board_end`                                           | Как закончилась игра, например `checkmate`, `resign` или `time`                                                                                       |
| `card`       | `card_show`                                           | Ключ правила карты                                                                                                                                    |
| `dimension`  | `entity_tick`                                         | Номер измерения, в котором находится сущность; `0` для верхнего мира                                                                                  |
| `shooter`    | `projectile_hit`                                      | Сущность, которая выпустила снаряд, или `null`, если её нет                                                                                           |
| `target`     | `projectile_hit`                                      | Сущность, в которую попал снаряд, или `null`, если он попал в блок                                                                                    |
| `hit`        | `projectile_hit`                                      | `"entity"` или `"block"`: во что попал снаряд                                                                                                         |
| `facing`     | `block_interact`, скрипты предметов                   | Грань текстом: `down`, `up`, `north`, `south`, `west` или `east`                                                                                      |
| `table`      | `loot_roll`                                           | Id таблицы лута, которую разыграли, например `minecraft:chests/simple_dungeon`                                                                        |
| `targetType` | `loot_roll`                                           | Для чего таблица: `chest`, `block`, `entity`, `fishing` или `other`, определяется по началу её пути                                                   |

`rdpl.level` — серверный мир. `rdpl.level.getBlockState(pos)` даёт состояние блока, `rdpl.level.getTotalWorldTime()` возвращает игровое время мира, а `rdpl.level.getMoonPhase()` возвращает фазу луны от 0 до 7, где `0` — полнолуние, а `4` — новолуние, те же числа, что использует `moonPhases` в условиях спавна.

### Куда попадают ошибки

Каждое сообщение скрипта попадает в `logs/rdpl.log` в папке игры. Упавший скрипт никогда не роняет игру и не останавливает другие скрипты. Имена в строках имеют вид `<namespace>:<path>` для файла, например `shrine:scripts/chest_broken.js`, и `<entry file id>#<number>` для встроенного скрипта.

| Случай                                                 | Строка                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Файл назван, но его нет                                | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Ошибка компиляции (опечатка, `class`)                  | `Script <name> did not compile: <message>`, и скрипт пропускается до следующей перезагрузки                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Ошибка во время работы                                 | `Script <name> failed: <message>`, затем стек скрипта с номерами строк                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Дольше лимита времени                                  | `Script <name> took longer than 50 ms, stopped`, по умолчанию 50 мс, если `timeLimitMs` не задаёт иное, а для клиентского скрипта 5 мс                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Выключен                                               | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, пишется, когда скрипт падает или работает слишком долго три раза подряд. Чистый запуск начинает счёт заново. `<side>` — это `server` или `client`. На сервере настройка `disableOnError` задаёт, какие виды так выключаются: пустое значение означает все виды, кроме `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` и `player_login`. Клиентский скрипт выключается всегда и только записывается в лог |
| Класс Java не найден                                   | `Script <name> failed: The class <name> was not found`, когда `java(className)` называет класс, которого нет                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| Класс недоступен на этой стороне                       | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, когда класс называет другой класс, которого нет на выделенном сервере, например код только для клиента                                                                                                                                                                                                                                                                                                                                                     |
| Не интерфейс                                           | `Script <name> failed: rdpl.implement: <interface> is not an interface`, когда `rdpl.implement` называет класс, который не является интерфейсом                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Нет такого интерфейса                                  | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, когда `rdpl.implement` называет класс, которого нет                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Реализованный метод без функции                        | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, когда вызов доходит до метода, которого нет в таблице, а у интерфейса для него нет значения по умолчанию                                                                                                                                                                                                                                                                                                                                       |
| Реализованный метод вне потока сервера                 | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, вызов возвращает нулевое значение                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Реализованный метод возвращает не тот тип              | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, вызов возвращает нулевое значение                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Запланированная функция падает                         | `Script scheduled function of <name> took longer than 50 ms, stopped`, или `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Слишком много запланированных функций                  | `Script scheduler: too many scheduled script functions, dropped`, пишется один раз. После этого `rdpl.schedule` отбрасывает новые функции без строки в логе, пока очередь не опустеет                                                                                                                                                                                                                                                                                                                                                                                 |
| У одного скрипта слишком много запланированных функций | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, пишется один раз на скрипт, пока очередь не опустеет. `N` — это `maxScheduledPerScript`, а дальнейшие функции отбрасываются без строки в логе                                                                                                                                                                                                                                                                                                                                            |
| Превышен бюджет тика                                   | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, пишется один раз за тик. `N` — это `tickBudgetMs`. Запуск скрипта, который начался бы после этого, пропускается до следующего тика, а наступившие запланированные функции ждут в очереди                                                                                                                                                                                                                                                                                              |
| Превышен `errorLogLimit`                               | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, один раз на скрипт, на первой ошибке после `N`. `N` — это `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                               |
| Скрипт `when` падает или превышает время               | `Entry <id> is held back: its when script <name> failed` для правил рецептов, или `The when script <name> failed, so the entry it gates is held back` для карточек, зон и событий. Запись пропускается, а остальной пак работает                                                                                                                                                                                                                                                                                                                                      |
| Запись не загружается                                  | `<file id>: <reason>, ignoring it`, причины перечислены под таблицами событий и реестров                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

Скрипт, который не скомпилировался, остаётся пропущенным до `/rdplserver reload`: исправьте файл и перезагрузите. `Packages` в скрипте не считается отказом: имени там просто нет, и лог пишет `Script <name> failed:` с ошибкой ссылки на него.

### События скриптов

`<namespace>/scripts/events/*.json`

Имя файла выбирается произвольно, читается только папка, а несколько файлов складываются. Каждый файл — одна запись: событие, за которым нужно следить, необязательный фильтр и скрипт, который запускается, когда событие происходит.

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

| Ключ          | Обязательно                      | Значение                                              | По умолчанию                                | Что делает                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------- | -------------------------------- | ----------------------------------------------------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | нет                              | список строк                                          | нет                                         | Id модов, пространства имён паков или опции `config:`, которые должны присутствовать, как в любом определении                                                                                                                                                                                                                                                                                       |
| `event`       | да                               | вид события                                           | нет                                         | Событие, за которым следят, из таблицы ниже                                                                                                                                                                                                                                                                                                                                                         |
| `every`       | нет                              | int, тики                                             | `1`; `20` для `player_tick` и `server_tick` | Запускается только на тиках, где игровое время кратно этому числу. Проверяется до запуска скрипта. Меньше 1 пишется в лог, и запись пропускается                                                                                                                                                                                                                                                    |
| `filter`      | нет                              | объект                                                | все                                         | Сужает событие до подходящих. Проверяется до запуска скрипта, см. ключи фильтра ниже                                                                                                                                                                                                                                                                                                                |
| `script`      | нет                              | текст                                                 | нет                                         | Встроенный JavaScript для запуска                                                                                                                                                                                                                                                                                                                                                                   |
| `scriptFile`  | нет                              | путь                                                  | нет                                         | Путь под `scripts/` в том же пространстве имён, оканчивающийся на `.js`                                                                                                                                                                                                                                                                                                                             |
| `class`       | только для `mod_event`           | текст                                                 | нет                                         | Полное имя класса события, за которым следит запись `mod_event`. См. ниже                                                                                                                                                                                                                                                                                                                           |
| `bus`         | только для `mod_event`           | текст                                                 | `forge`                                     | Шина событий, на которой публикуется класс: `forge`, `terrain_gen` или `ore_gen`. См. ниже                                                                                                                                                                                                                                                                                                          |
| `subclasses`  | только для `mod_event`           | bool                                                  | `false`                                     | `true` также запускает запись для каждого класса события, который наследует `class`                                                                                                                                                                                                                                                                                                                 |
| `hook`        | только для `mod_event`           | объект                                                | нет                                         | Слушает через метод другого мода, а не через событие Forge. Заменяет `class`, см. ниже в разделе «Хуки вне шины загрузчика»                                                                                                                                                                                                                                                                         |
| `when`        | нет                              | объект                                                | нет                                         | Те же условия, что и в других файлах, как `when` в диалоге: `advancement`, `dimension`, `scoreAtLeast` с `objective`, `team`, `data`, `gate` и остальные. Проверяется для игрока события; у события без игрока `when` никогда не проходит                                                                                                                                                           |
| `runs`        | нет                              | текст                                                 | нет                                         | Запускается для игрока: `mypack:name` запускает функцию, `card:<id>` показывает карту, `dialog:<id>` открывает диалог, `command:<line>` выполняет команду, в том числе команду пака. `runsFor` и `runsAs` меняют, для кого и как он запускается. Без игрока функция запускается в позиции события; карта или диалог отклоняются при загрузке, если `runsFor` не `everyone`, `dimension` или `claim` |
| `runsFor`     | нет                              | `player`, `team`, `dimension`, `everyone` или `claim` | `player`                                    | Для кого запускается `runs`. Нужен корректный `runs`; неверное значение или отсутствие `runs` пропускает запись. Событие без игрока требует `everyone`, `dimension` или `claim`, чтобы показать карту или диалог, но никогда `team`. Игрок без команды считается командой из одного                                                                                                                 |
| `runsAs`      | нет                              | `player` или `entity`                                 | `player`                                    | Как запускается `runs`. Нужен корректный `runs`; неверное значение или отсутствие `runs` пропускает запись                                                                                                                                                                                                                                                                                          |
| `cancel`      | нет                              | bool                                                  | `false`                                     | Останавливает событие там, где его можно остановить. Перечислено для каждого события ниже; для события, которое нельзя остановить, запись пишется в лог и игнорируется                                                                                                                                                                                                                              |
| `deny`        | нет                              | текст                                                 | нет                                         | Показывается игроку, когда `when` не проходит: строкой в панели сообщений или картой как `card:<id>`. Не чаще раза в две секунды на запись                                                                                                                                                                                                                                                          |
| `denyCancels` | нет                              | bool                                                  | `false`                                     | Неудачное `when` отменяет событие. Нужны `when` и событие, которое можно отменить                                                                                                                                                                                                                                                                                                                   |
| `saveHealth`  | нет                              | число больше `0`                                      | нет                                         | Для `entity_death` с `cancel` или `denyCancels`: здоровье, с которым остаётся спасённая сущность                                                                                                                                                                                                                                                                                                    |
| `priority`    | только для `mod_event` с `class` | `highest`, `high`, `normal`, `low` или `lowest`       | `low`                                       | Приоритет, с которым слушается событие                                                                                                                                                                                                                                                                                                                                                              |

Запись с `script` и `scriptFile` одновременно пропускается и попадает в лог как ошибка. Запись должна иметь хотя бы одно из `runs`, `cancel` или скрипт; иначе она пропускается и попадает в лог. Когда `when` не проходит, `runs`, `cancel` и скрипт пропускаются все, а запись с `denyCancels` отменяет событие. Скрипт `when`, который падает, превышает отведённое время или не компилируется, считается ложным, поэтому запись пропускается так же, а лог её называет.

Запись `detector_change` в `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Ключи фильтра:

| Ключ          | Значение                                                             | Совпадает с                                                                                                                          |
| ------------- | -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`   | id измерения или список таких id                                     | Измерение, в котором происходит событие                                                                                              |
| `block`       | id блока или форма с `#`                                             | Блок, который поставили или сломали                                                                                                  |
| `detector`    | имя детектора или список таких имён                                  | Имя `detector` блока, который изменился                                                                                              |
| `entity`      | id сущности                                                          | Сущность, о которой событие                                                                                                          |
| `item`        | id предмета или форма с `#`                                          | Предмет в основной руке игрока, атакующего или ставящего блок, см. ниже                                                              |
| `biomes`      | имя биома или список имён                                            | Биом в позиции события, названный так же, как в `biomes` правила карты                                                               |
| `raid`        | ID рейда или список ID                                               | Рейд, о котором событие, для `raid_start`, `raid_wave` и `raid_end`. Имя без пространства имён получает пространство имён файла пака |
| `caveRegions` | ключ пещерного региона или список ключей                             | Пещерный регион в позиции события. Ключ без пространства имён получает пространство имён файла пака                                  |
| `game`        | имя файла игры или список таких                                      | Игра, о которой событие, для `board_move` и `board_end`, названная так же, как файл игры, например `chess`                           |
| `command`     | имя команды                                                          | Имя команды, для `command_run`                                                                                                       |
| `advancement` | id достижения                                                        | id достижения, для `advancement`                                                                                                     |
| `button`      | `left` или `right`                                                   | Кнопка мыши, для `block_click`                                                                                                       |
| `keybind`     | id клавиатурной привязки, например `mypack:board`                    | Нажатая клавиатурная привязка, для `key_press`. См. [Файлы клавиатурных привязок](#файлы-клавиатурных-привязок)                      |
| `stage`       | имя стадии или список                                                | Стадия, которая изменилась, для `stage_change`                                                                                       |
| `change`      | `added` или `removed`                                                | Добавлена стадия или снята, для `stage_change`                                                                                       |
| `food`        | `true`                                                               | Предмет — любая еда. Работает везде, где работает `item`                                                                             |
| `kinds`       | `living`, `projectile`, `arrow` или `nonliving`, или список из них   | Вид сущности, только для `entity_spawn`. Без него совпадает только `living`, а мобы пака считаются living                            |
| `team`        | имя команды или список из них                                        | Команда игрока или сущности, о которой идёт событие                                                                                  |
| `claim`       | имя игрока или команды, или список из них                            | Владелец claim в позиции события                                                                                                     |
| `structure`   | имя структуры или список из них                                      | Структура в позиции события                                                                                                          |
| `season`      | имя сезона или список из них                                         | Текущий сезон                                                                                                                        |
| `gate`        | ключ ворот или список из них                                         | Ворота для событий `gate_`                                                                                                           |
| `portal`      | ID блока или список из них                                           | Блок портала для `portal_lit` и `portal_travel`                                                                                      |
| `portway`     | ID блока или список из них                                           | Блок portway для событий `portway_`                                                                                                  |
| `network`     | имя сети или список из них                                           | Сеть для `portway_refused` и `portway_arrive`                                                                                        |
| `container`   | ID блока или список из них                                           | Блок контейнера для `container_open` и `container_close`                                                                             |
| `table`       | ID таблицы добычи или список из них                                  | Таблица добычи для `loot_roll`                                                                                                       |
| `targetType`  | `chest`, `block`, `entity`, `fishing` или `other`, или список из них | Вид таблицы добычи для `loot_roll`                                                                                                   |
| `zone`        | имя зоны или список из них                                           | Зона для `zone_denied`                                                                                                               |
| `lock`        | имя замка или список из них                                          | Замок предмета для `item_lock_hit`                                                                                                   |
| `group`       | имя группы или список из них                                         | Группа ходов, для `turn_start` и `turn_end`                                                                                          |
| `data`        | ключ данных или список из них                                        | Данные, которые изменились, для `data_change`                                                                                        |

Запись без блока никогда не совпадает с фильтром `block`, поэтому запись `entity_hurt`, `entity_spawn`, `entity_despawn` или `player_login` с ключом `block` никогда не запускается.

Фильтр `item` проверяет такие руки:

- `entity_hurt`: основная рука атакующего, которым может быть моб.
- `block_break` и `player_login`: основная рука игрока.
- `block_place`: рука, которой игрок поставил блок. Если ставящий не игрок, основная рука ставящего.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` и `trade`: стопка, о которой событие, то есть использованная, скрафченная, поднятая, выброшенная или полученная в обмене. `block_harvest` и `weight_tier`: основная рука игрока.

Каждый вид события получает `pos`, `entity`, `player` и `item` помимо значений ниже, так что скрипту никогда не нужно знать, для какого события он запущен. `pos` — позиция события (начало мира для `server_tick` и `map_reset`). `entity` — сущность, о которой событие, либо `null`. `player` — эта сущность, если это игрок, иначе игрок, стоящий за событием, например атакующий или убийца, либо `null`. `item` — стопка, которую проверяет фильтр `item`; она пуста, когда стопки нет. Значения ниже — те, что событие добавляет или называет для себя. `mod_event` получает те же четыре из своего события.

Виды событий:

| Событие              | Когда срабатывает                                                                                                                                                                                                                                                       | Что получает скрипт                                                                                                                                               | `"cancel"` работает                  |
| -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------ |
| `block_place`        | Блок ставится                                                                                                                                                                                                                                                           | `rdpl`, `pos`, `state`, `entity` (кто ставит)                                                                                                                     | Да                                   |
| `block_break`        | Игрок ломает блок                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`                                                                                                                                  | Да                                   |
| `entity_hurt`        | Живая сущность, включая игроков, вот-вот получит урон. Не срабатывает для сущности, которая к нему неуязвима, уже мертва или огнестойка к урону от огня                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                              | Да                                   |
| `entity_spawn`       | Моб впервые входит в мир. Игроки этого не запускают                                                                                                                                                                                                                     | `rdpl`, `entity`                                                                                                                                                  | Да, и сущность не появляется         |
| `entity_despawn`     | Моб исчезает или таймерное удаление варианта сущности её убирает                                                                                                                                                                                                        | `rdpl`, `entity`                                                                                                                                                  | Да                                   |
| `player_login`       | Игрок заходит                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `player_tick`        | Каждые `every` тиков, для каждого игрока, после тика                                                                                                                                                                                                                    | `rdpl`, `player`, `pos`                                                                                                                                           | Нет                                  |
| `server_tick`        | Каждые `every` тиков, один раз, после тика                                                                                                                                                                                                                              | `rdpl` (верхний мир), `tick` (игровое время)                                                                                                                      | Нет                                  |
| `dimension_change`   | Игрок перешёл в другое измерение                                                                                                                                                                                                                                        | `rdpl`, `player`, `from`, `to` (номера измерений)                                                                                                                 | Нет                                  |
| `loot_drop`          | Моб умер, и его дроп вот-вот появится (`"cancel"` очищает его)                                                                                                                                                                                                          | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                               | Да                                   |
| `entity_travel`      | Сущность вот-вот перейдёт в другое измерение                                                                                                                                                                                                                            | `rdpl`, `entity`, `from`, `to` (номера измерений)                                                                                                                 | Да, и сущность остаётся на месте     |
| `rocket_launch`      | Ракета (Galacticraft, Extra Planets или GalaxySpace) взлетает в космос: контроллером запуска после того, как пройдены шлюзы и проверка уровня (`"cancel"` возвращает её назад), или к карте планет (`to` — её текущее измерение, `cancel` игнорируется)                 | `rdpl`, `entity` (ракета), `rocket` (то же), `player` (пассажир, пусто для беспилотной ракеты), `from`, `to`                                                      | Да, и ракета возвращается            |
| `rocket_land`        | Ракета (Galacticraft, ExtraPlanets или GalaxySpace) приземлилась на посадочную площадку после полёта                                                                                                                                                                    | `rdpl`, `entity` (ракета), `player` (пассажир, пусто, если беспилотная), `to` (измерение, в котором она села)                                                     | Нет                                  |
| `mod_event`          | Событие, названное в `class`, срабатывает на сервере                                                                                                                                                                                                                    | `rdpl`, `event`, `player`                                                                                                                                         | Да, когда это событие можно отменить |
| `pregen_done`        | Предгенерация завершилась. Остановленная её не вызывает                                                                                                                                                                                                                 | `rdpl`                                                                                                                                                            | Нет                                  |
| `map_reset`          | Сброс карты завершён                                                                                                                                                                                                                                                    | `rdpl`, `swept`                                                                                                                                                   | Нет                                  |
| `firework_burst`     | Ракета предмета с `firework` взрывается                                                                                                                                                                                                                                 | `rdpl`, `firework`, `pos`                                                                                                                                         | Нет                                  |
| `bell_ring`          | Колокол пака вот-вот зазвонит от клика, снаряда или редстоуна (`"cancel"` останавливает звон)                                                                                                                                                                           | `rdpl`, `pos`, `state`, `player` (нет, когда никакой игрок не звонил)                                                                                             | Да, и колокол молчит                 |
| `portal_lit`         | Рамка портала измерения зажжена поджигом или жидкостью                                                                                                                                                                                                                  | `rdpl`, `pos` (первый блок портала), `player` (нет для жидкости), `portal`                                                                                        | Нет                                  |
| `portal_travel`      | Игрок проходит через блок портала измерения                                                                                                                                                                                                                             | `rdpl`, `pos`, `player`, `portal`                                                                                                                                 | Нет                                  |
| `gate_unlock`        | Ворота открываются для игрока в тот же момент, что и `gate_open`                                                                                                                                                                                                        | `rdpl`, `player`, `gate`                                                                                                                                          | Нет                                  |
| `gate_refused`       | Ворота разворачивают игрока                                                                                                                                                                                                                                             | `rdpl`, `player`, `gate`                                                                                                                                          | Нет                                  |
| `portway_activate`   | Игрок активирует портвей правым кликом                                                                                                                                                                                                                                  | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                     | Нет                                  |
| `portway_travel`     | Поездка по портвею прошла все проверки и вот-вот случится                                                                                                                                                                                                               | `rdpl`, `player`, `from` (портвей, из которого выезжают; пусто для предмета), `to` (цель), `portway` (цель), `network`                                            | Да, поездка отменяется               |
| `board_move`         | Ход сделан в настольной игре игроком или компьютером                                                                                                                                                                                                                    | `rdpl`, `pos`, `player` (первый онлайн-держатель стороны, которая сделала ход; пусто, когда ход сделал компьютер), `board`, `game`, `side`, `from`, `to`, `piece` | Нет                                  |
| `board_end`          | Игра на доске закончилась: по результату, сдаче, соглашению или по часам. Завершение доски командой `game board end` его не вызывает                                                                                                                                    | `rdpl`, `pos`, `board`, `game`, `winner` (имя стороны или `draw`), `reason`                                                                                       | Нет                                  |
| `container_open`     | Игрок открывает блок контейнера из пака                                                                                                                                                                                                                                 | `rdpl`, `pos`, `player`, `container`                                                                                                                              | Да                                   |
| `gate_open`          | Ворота открываются для игрока                                                                                                                                                                                                                                           | `rdpl`, `player`, `gate`                                                                                                                                          | Нет                                  |
| `card_show`          | Правило карт показало свою карту игроку                                                                                                                                                                                                                                 | `rdpl`, `player`, `card`                                                                                                                                          | Нет                                  |
| `hearts_change`      | Игроку выдана награда или потеря сердец                                                                                                                                                                                                                                 | `rdpl`, `player`, `reward` (`id` записи), `loss`                                                                                                                  | Нет                                  |
| `player_downed`      | Игрок падает вместо смерти, см. Падение                                                                                                                                                                                                                                 | `rdpl`, `player`, `by` (сущность, которая нанесла удар, или пусто)                                                                                                | Нет                                  |
| `player_revived`     | Упавшего игрока поднимает товарищ по команде                                                                                                                                                                                                                            | `rdpl`, `player`, `by` (поднявший)                                                                                                                                | Нет                                  |
| `exposure_level`     | Уровень игрока в опасности меняется, вверх или вниз                                                                                                                                                                                                                     | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                          | Нет                                  |
| `order_done`         | Заказ на работу выполнен, по разу для каждого игрока, которого он награждает                                                                                                                                                                                            | `rdpl`, `player`, `sign` (слово `sign` заказа)                                                                                                                    | Нет                                  |
| `round_start`        | Раунд открывается, после того как команды расставлены                                                                                                                                                                                                                   | `rdpl`                                                                                                                                                            | Нет                                  |
| `round_end`          | Раунд заканчивается: по времени, по счёту, по победителю или по сбросу                                                                                                                                                                                                  | `rdpl`, `objective` (завершённая цель), `winner` (победившая команда или видимое имя игрока, пусто, если победителя нет)                                          | Нет                                  |
| `team_join`          | Игрок вступает в команду: по команде, карте, выбору или жребию                                                                                                                                                                                                          | `rdpl`, `player`, `team` (имя команды), `teamName` (её видимое имя)                                                                                               | Нет                                  |
| `team_leave`         | Игрок покидает команду, в том числе переходя в другую                                                                                                                                                                                                                   | `rdpl`, `player`, `team` (имя команды), `teamName` (её видимое имя)                                                                                               | Нет                                  |
| `intro_done`         | Игрок закончил вступление в мир                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `player_logout`      | Игрок выходит                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `player_respawn`     | Игрок возродился                                                                                                                                                                                                                                                        | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `player_death`       | Игрок умирает                                                                                                                                                                                                                                                           | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                        | Нет                                  |
| `entity_death`       | Живая сущность, кроме игрока, умирает                                                                                                                                                                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                        | Да                                   |
| `entity_phase`       | Вариант сущности переходит в другую фазу здоровья или обратно в базовую, см. Фазы. Для игрока не срабатывает                                                                                                                                                            | `rdpl`, `entity`, `from`, `to` (номера фаз, `0` для базовой)                                                                                                      | Нет                                  |
| `entity_tick`        | Каждые `every` тиков (20) для каждой загруженной сущности, которая не игрок. Фильтры: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                    | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                      | Нет                                  |
| `projectile_hit`     | Стрела, огненный шар или брошенный предмет попадает в сущность или блок. `entity` — это снаряд, поэтому фильтр `entity` называет его, например `minecraft:arrow`. Фильтры: `entity`, `dimension`, `biomes`                                                              | `rdpl`, `entity` (снаряд), `shooter`, `target`, `hit` (`"entity"` или `"block"`), `pos`, `player` (когда снаряд выпустил игрок)                                   | Да, и попадание останавливается      |
| `block_interact`     | Игрок щёлкает блок правой кнопкой                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                | Да                                   |
| `item_use`           | Игрок щёлкает правой кнопкой с предметом в воздухе или по блоку. Щелчок по блоку может вызвать событие и для блока, и снова для предмета                                                                                                                                | `rdpl`, `pos` (null для щелчка в воздухе), `player`, `item`, `hand`, а `state` при щелчке по блоку                                                                | Да                                   |
| `block_click`        | Игрок левой или правой кнопкой щёлкает блок (`"cancel"` останавливает)                                                                                                                                                                                                  | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                | Да                                   |
| `entity_interact`    | Игрок правой кнопкой щёлкает сущность (`"cancel"` останавливает)                                                                                                                                                                                                        | `rdpl`, `entity`, `player`, `hand`                                                                                                                                | Да                                   |
| `chat`               | Игрок отправляет сообщение в чат. Скрипт, который возвращает текст `"cancel"`, отменяет сообщение; любой другой текст, который он возвращает, заменяет сообщение                                                                                                        | `rdpl`, `player`, `message`                                                                                                                                       | Да                                   |
| `command_run`        | Команда вот-вот выполнится (`"cancel"` её останавливает)                                                                                                                                                                                                                | `rdpl`, `command`, `args`, `sender`, `player` (когда команду отправил игрок)                                                                                      | Да                                   |
| `explosion`          | Взрыв вот-вот сломает блоки. `"cancel"` сохраняет блоки; сущности всё равно получают урон                                                                                                                                                                               | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                                 | Да                                   |
| `advancement`        | Игрок получает достижение                                                                                                                                                                                                                                               | `rdpl`, `player`, `id`                                                                                                                                            | Нет                                  |
| `container_close`    | Игрок закрывает контейнер из пака                                                                                                                                                                                                                                       | `rdpl`, `pos`, `player`, `container`                                                                                                                              | Нет                                  |
| `inventory_change`   | Слот инвентаря игрока меняется. Пока открыто окно, например сундук, изменение сообщается при его закрытии                                                                                                                                                               | `rdpl`, `player`, `slot`, `item`                                                                                                                                  | Нет                                  |
| `server_started`     | Сервер запущен                                                                                                                                                                                                                                                          | `rdpl` (верхний мир)                                                                                                                                              | Нет                                  |
| `server_stopping`    | Сервер вот-вот остановится                                                                                                                                                                                                                                              | `rdpl` (верхний мир)                                                                                                                                              | Нет                                  |
| `level_tick`         | Каждые `every` тиков (20), в каждом измерении                                                                                                                                                                                                                           | `rdpl`, `tick`, `dimension`                                                                                                                                       | Нет                                  |
| `block_random_tick`  | Блок получает случайный тик                                                                                                                                                                                                                                             | `rdpl`, `pos`, `state`                                                                                                                                            | Нет                                  |
| `detector_change`    | Блок с ключом `detector` видит, как его красный камень включается или выключается. Фильтры: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                   | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                     | Нет                                  |
| `block_fall_start`   | Блок начинает падать                                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `entity`                                                                                                                                  | Нет                                  |
| `block_fall_end`     | Падающий блок приземляется и ставится в точке приземления. Не срабатывает, когда блок вместо этого ломается                                                                                                                                                             | `rdpl`, `pos`, `state`, `entity`                                                                                                                                  | Нет                                  |
| `block_pick`         | Игрок в творческом режиме выбирает блок средней кнопкой                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                          | Нет                                  |
| `loot_roll`          | Таблица лута разыграна, и её дроп вот-вот появится: сундук, блок, моб или улов с рыбалки (`"cancel"` очищает его)                                                                                                                                                       | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                 | Да, и очищает дроп                   |
| `item_consume`       | Игрок заканчивает использовать предмет, например съедает или выпивает его                                                                                                                                                                                               | `rdpl`, `player`, `item`, `phase` (`"start"` или `"finish"`)                                                                                                      | Да, на `start`                       |
| `item_craft`         | Игрок забирает скрафченный или переплавленный предмет из сетки крафта или печи                                                                                                                                                                                          | `rdpl`, `player`, `item`, `source` (`"craft"` или `"smelt"`)                                                                                                      | Нет                                  |
| `item_pickup`        | Игрок подбирает выпавший предмет                                                                                                                                                                                                                                        | `rdpl`, `player`, `item`, `phase` (`"before"` или `"after"`)                                                                                                      | Да, на `before`                      |
| `item_toss`          | Игрок выбрасывает предмет                                                                                                                                                                                                                                               | `rdpl`, `player`, `item`                                                                                                                                          | Да                                   |
| `block_harvest`      | Игрок собирает созревший урожай щелчком правой кнопки, см. Сбор урожая правой кнопкой                                                                                                                                                                                   | `rdpl`, `pos`, `state` (урожай до сбора), `player`, `fortune`, `replant`                                                                                          | Нет                                  |
| `trade`              | Игрок завершает сделку с жителем                                                                                                                                                                                                                                        | `rdpl`, `entity` (житель), `player`, `item` (что получил игрок), `bought`, `boughtSecond`, `sold` (стопки предметов сделки)                                       | Нет                                  |
| `weight_tier`        | Переносимый вес игрока переходит в другой уровень правила весов предметов или выходит из всех уровней                                                                                                                                                                   | `rdpl`, `player`, `from`, `to` (номера уровней с `0`, `-1` без уровня)                                                                                            | Нет                                  |
| `structure_place`    | Структура из пака записывается в мир: карта структуры, подземелье или участок деревни. Срабатывает по разу для каждой структуры, в чанке, который содержит её начало, и выполняется во время генерации мира                                                             | `rdpl`, `pos` (начало структуры), `id` (ключ структуры), `dimension`                                                                                              | Нет                                  |
| `structure_respawn`  | Возрождающаяся структура сброшена (её правило `respawn` выполнилось)                                                                                                                                                                                                    | `rdpl`, `pos` (начало структуры), `id` (ключ структуры), `dimension`                                                                                              | Нет                                  |
| `raid_start`         | Рейд начинается, без игрока                                                                                                                                                                                                                                             | `rdpl`, `raid` (id рейда), `waves` (сколько в нём волн)                                                                                                           | Нет                                  |
| `raid_wave`          | Волна рейда приходит, без игрока                                                                                                                                                                                                                                        | `rdpl`, `raid`, `wave` (пришедшая волна), `waves`                                                                                                                 | Нет                                  |
| `raid_end`           | Рейд заканчивается, выигран или проигран, без игрока                                                                                                                                                                                                                    | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` при победе)                                                                                                        | Нет                                  |
| `dialog_pick`        | Игрок выбирает ответ после его `sets`, `runs`, `card` и `loot`, до того как разговор переходит к следующему узлу                                                                                                                                                        | `rdpl`, `dialog`, `node`, `reply` (выбранный номер), `text` (текст ответа)                                                                                        | Нет                                  |
| `dialog_end`         | Разговор заканчивается, после того как выполнится его функция `closes`                                                                                                                                                                                                  | `rdpl`, `dialog`, `node`                                                                                                                                          | Нет                                  |
| `environment_change` | Окружение включается или выключается в измерении по команде или по сезону. Загрузка сохранённого мира его никогда не вызывает                                                                                                                                           | `rdpl`, `dimension`, `environment` (первое окружение, которое включилось, или пусто), `entered` и `left` (списки имён), `pos` (точка спавна измерения)            | Нет                                  |
| `dice_roll`          | Бросок `/rdplserver game` или предмета, который `rolls`, объявляется после его правил карт                                                                                                                                                                              | `rdpl`, `pos`, `player` (нет у консоли или командного блока), `what`, `total`                                                                                     | Нет                                  |
| `key_press`          | Игрок нажимает клавиатурную привязку пака, после того как её `runs` запущен. `cooldown` привязки действует первым, так что нажатие внутри него ничего не запускает. См. Файлы клавиатурных привязок                                                                     | `rdpl`, `player`, `keybind` (id клавиатурной привязки)                                                                                                            | Нет                                  |
| `stage_change`       | Стадия добавляется игроку или снимается с него командой, скриптом или другим модом, по тегам стадий пака или через GameStages, если он установлен. Срабатывает один раз на каждое реальное изменение: добавление стадии, которая у игрока уже есть, ничего не запускает | `rdpl`, `player`, `stage` (имя стадии), `change` (`"added"` или `"removed"`), `added` (`true` для добавленной стадии)                                             | Нет                                  |
| `air_click`          | Игрок бьёт левой кнопкой в пустоту: рука машет без блока и без попадания в сущность. Срабатывает только для главной руки, никогда, если в тот же тик попали в сущность или блок, никогда, если сервер находит блок в досягаемости игрока, и никогда для наблюдателя     | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                     | Нет                                  |
| `claim_enter`        | Игрок входит в claim                                                                                                                                                                                                                                                    | `rdpl`, `player`, `claim`                                                                                                                                         | Нет                                  |
| `claim_leave`        | Игрок выходит из claim                                                                                                                                                                                                                                                  | `rdpl`, `player`, `claim`                                                                                                                                         | Нет                                  |
| `claim_denied`       | Claim останавливает игрока                                                                                                                                                                                                                                              | `rdpl`, `player`, `claim`                                                                                                                                         | Нет                                  |
| `zone_denied`        | Правило зоны останавливает игрока. Фильтры: `zone`                                                                                                                                                                                                                      | `rdpl`, `player`, `zone`                                                                                                                                          | Нет                                  |
| `item_lock_hit`      | Замок предмета останавливает игрока. Фильтры: `lock`                                                                                                                                                                                                                    | `rdpl`, `player`, `lock`, `item` (заблокированная стопка)                                                                                                         | Нет                                  |
| `carry_pickup`       | Игрок поднимает блок, чтобы нести его                                                                                                                                                                                                                                   | `rdpl`, `player`, `item` (блок)                                                                                                                                   | Нет                                  |
| `carry_putdown`      | Игрок ставит несомый блок                                                                                                                                                                                                                                               | `rdpl`, `player`, `item` (блок)                                                                                                                                   | Нет                                  |
| `soulbound_keep`     | Игрок сохраняет предмет с привязкой к душе                                                                                                                                                                                                                              | `rdpl`, `player`, `slot`, `item`                                                                                                                                  | Нет                                  |
| `sleep_start`        | Игрок ложится спать                                                                                                                                                                                                                                                     | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `sleep_end`          | Игрок просыпается                                                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `first_join`         | Игрок заходит впервые                                                                                                                                                                                                                                                   | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `data_change`        | Значение данных меняется. Фильтры: `data`                                                                                                                                                                                                                               | `rdpl`, `player`, `data`                                                                                                                                          | Нет                                  |
| `gate_spent`         | Ворота потрачены. Фильтры: `gate`                                                                                                                                                                                                                                       | `rdpl`, `player`, `gate`                                                                                                                                          | Нет                                  |
| `biome_enter`        | Игрок входит в биом                                                                                                                                                                                                                                                     | `rdpl`, `player`, `biome`                                                                                                                                         | Нет                                  |
| `structure_enter`    | Игрок входит в структуру                                                                                                                                                                                                                                                | `rdpl`, `player`, `structure`                                                                                                                                     | Нет                                  |
| `cave_region_enter`  | Игрок входит в пещерный регион                                                                                                                                                                                                                                          | `rdpl`, `player`, `region`                                                                                                                                        | Нет                                  |
| `portway_refused`    | Поездка по portway отклонена. Фильтры: `portway`, `network`                                                                                                                                                                                                             | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                  | Нет                                  |
| `portway_arrive`     | Игрок прибывает через portway. Фильтры: `portway`, `network`                                                                                                                                                                                                            | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                  | Нет                                  |
| `turn_start`         | Ход начинается, без игрока. Фильтры: `group`                                                                                                                                                                                                                            | `rdpl`, `group`                                                                                                                                                   | Нет                                  |
| `turn_end`           | Ход заканчивается, без игрока. Фильтры: `group`                                                                                                                                                                                                                         | `rdpl`, `group`                                                                                                                                                   | Нет                                  |
| `season_change`      | Сезон меняется, без игрока                                                                                                                                                                                                                                              | `rdpl`, `season`, `from`, `to`                                                                                                                                    | Нет                                  |
| `craft_denied`       | Игроку запрещают крафт                                                                                                                                                                                                                                                  | `rdpl`, `player`, `rule`, `output`                                                                                                                                | Нет                                  |

Скрипт, чьё итоговое значение — строка `"cancel"`, отменяет событие для тех событий, которые отмечены в таблице. Исключение — `item_consume` и `item_pickup`: каждое срабатывает дважды, различаясь по `phase`. Запись с `cancel` или `denyCancels` выполняется на `start` или `before`, а каждая другая запись — на `finish` или `after`, так что скрипт, который только возвращает `"cancel"`, эти два события не отменяет. Событие, которое уже отменило правило зоны или другой мод, до скрипта не доходит. `entity_despawn` не срабатывает при убийстве, выгрузке чанка или `/kill`.

Каждое событие, у которого есть фильтры, читает `dimension`, `biomes`, `caveRegions`, `structure`, `season` и `claim`, а также `team` и `rank`, когда в событии может участвовать игрок или сущность. Есть два исключения:

- `level_tick`, `environment_change` и `season_change` читают только `dimension` и `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` и события `pack:` не читают ничего.

`rank` принимает ключ определения ранга или список ключей и совпадает, когда сущность, которой касается событие, несёт один из этих рангов. Ключ без пространства имён берёт пространство имён файла пака, в котором стоит фильтр. События, у сущности которых нет ранга, никогда не совпадают с фильтром `rank`. `rdpl.rank(entity)` отдаёт скрипту тот же ключ текстом или пустую строку для сущности без ранга. Ранг моба выбирается, когда он входит в мир, а `entity_spawn` срабатывает после этого, поэтому `rdpl.rank(entity)` уже отвечает в скрипте `entity_spawn`.

Если в фильтре есть ключ, который событие не читает, запись пропускается, а лог говорит: `the <event> event does not read the filter key '<key>', skipping the entry`.

Подробнее об этих событиях:

- `entity` принимает ID и виды `#monster`, `#creature`, `#ambient`, `#water_creature` и `#skeleton`.
- В `loot_drop` `entity` — это моб, который умер, а `item` — предмет, который держит его убийца. В `entity_travel` `entity` — путешествующая сущность.
- `loot_roll` срабатывает один раз на каждый бросок таблицы лута, после того как убраны дропы отключённых предметов. Он срабатывает для каждой таблицы лута, в том числе для таблицы смерти моба, так что смерть моба запускает и `loot_drop`, и `loot_roll`. `entity` — это моб, которому принадлежит таблица, и он пуст для сундука. `player` — игрок, который убил моба или открыл сундук, и он пуст, когда бросок вызвал не игрок, например воронка или команда. `pos` — позиция моба, иначе игрока, иначе начало мира.
- `table` и `targetType` принимают одно значение или список. `table` совпадает с полным ID (`shrine:chests/vault`) или с ID без пространства имён (`chests/vault`). `targetType` — `chest` для пути, который начинается с `chests/`, `block` для `blocks/`, `entity` для `entities/`, `fishing` для `gameplay/fishing` и `other` для любого другого пути.
- Скрипт `loot_roll` не срабатывает снова на бросок, который вызвали его собственные команды.
- `player_tick` и `server_tick` запускаются каждые 20 тиков, если `every` не задано иначе.
- `server_tick` запускается один раз для сервера, по часам верхнего мира, и не имеет игрока.
- `detector_change` срабатывает в конце тика мира, после того как состояние `powered` блока изменилось. `state` — состояние детектора после переключения, а `powered` — новое значение. У него нет игрока, и его нельзя отменить, поэтому карта или диалог в `runs` требует `runsFor` со значением `everyone`, `dimension` или `claim`. Детектор, поставленный рядом с питанием, не срабатывает на питание, которое у него уже было.

Скрипт для одного из этих новых видов событий, который падает или выходит за лимит времени, отключается до следующей перезагрузки, а лог говорит: `Script <name> is turned off until the next reload`. Скрипты других событий продолжают работать.

Новые виды:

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

- `map_reset` срабатывает один раз, в верхнем мире, когда сброс карты завершается; `swept` — число сущностей, которые сброс убрал. У него нет `entity` и `player`.
- `gate_open` срабатывает, когда ворота открываются для игрока, что также происходит, когда их открывает карта или команда; `gate` — ключ ворот. `gate_unlock` срабатывает в тот же момент; `gate_refused` срабатывает всякий раз, когда ворота возвращают игрока назад, из портала, portway или при улучшении контейнера.
- `portal_lit` и `portal_travel` называют блок портала в `portal`, `portway_activate` и `portway_travel` — блок portway в `portway` и его `network`; `portway_travel` также задаёт `from` — portway, из которого он уходит (пусто для предмета), и `to` — тот, в который он ведёт; `container_open` называет блок контейнера в `container`. Каждый читает ключи фильтра `dimension`, `entity`, `item`, `rank`, `biomes` и `caveRegions` плюс ключ своего имени: `gate` для `gate_open`, `gate_unlock` и `gate_refused`, `portal`, `portway` или `container`. Значение — id, голый путь вроде `ember_portal` или список таких.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` срабатывает, когда ракета предмета с `firework` взрывается; `firework` — имя предмета, а `pos` — позиция блока взрыва. У него нет `player`.
- `card_show` срабатывает после того, как правило карты показало свою карту игроку; `card` — ключ правила.
- `board_move` срабатывает после хода, до того как закрывается игра, которую он завершает; `from` и `to` — клетки текстом, например `e2`, `player` — первый онлайн-игрок, который держит сторону, сделавшую ход, пусто, когда ход сделал компьютер. `board_end` срабатывает, когда задан результат; у него нет `player`. Оба ставят `pos` в начальную позицию доски.
- `bell_ring` срабатывает на сервере прямо перед тем, как колокол блока пака звонит, будь то щелчок игрока, попадание снаряда или питание редстоуном. `pos` и `state` — колокола, `player` — игрок, который щёлкнул, пусто для снаряда или редстоуна, а `"cancel"` оставляет колокол беззвучным. Он читает фильтр `block`, а также `dimension`.
- Отменённый `projectile_hit` оставляет снаряд лететь дальше: он не удаляется, не наносит урона и не застревает. Запись срабатывает один раз для каждой сущности или блока, через которые проходит снаряд, а последующие тики внутри той же цели отменяются без повторного срабатывания. Толстая стена запускает её один раз за каждый блок, который пересекает снаряд.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` срабатывает после того, как награда или потеря сердец выдана и сердца применены; `reward` — `id` записи, а `loss` — `true` для потери. Он читает фильтры `dimension`, `entity`, `item`, `rank`, `biomes` и `caveRegions`, как и `player_downed`, `player_revived` и `exposure_level`.
- `player_downed` срабатывает после правил карт для игрока, который упал; `by` — сущность, которая нанесла удар, пусто, если её не было. `player_revived` срабатывает после того, как товарищ поднял игрока; `by` — поднявший.
- `exposure_level` срабатывает после карт, когда уровень игрока в опасности меняется; `hazard` — имя файла опасности, `from` и `to` — старый и новый уровни, а `0` означает, что игрок не подвергается опасности. Не срабатывает на первое считывание после того, как игрок зашёл.
- `round_start` срабатывает один раз, в верхнем мире, когда раунд открывается, до карт `round_start`. `round_end` срабатывает один раз, в верхнем мире, когда цель раунда заканчивается, до карт `round_end`; `objective` — имя цели, а `winner` — видимое имя победителя, пусто, если в раунде его нет. Ни у одного из них нет `entity` или `player`, и ни один не читает ключей фильтра.
- `team_join` и `team_leave` срабатывают после карт `team_joined` и `team_left`, для игрока, который онлайн; `team` — имя команды, а `teamName` — имя, которым она показана. Переход из одной команды в другую вызывает `team_leave`, а затем `team_join`. `intro_done` срабатывает, когда игрок заканчивает вступление в мир, по разу на каждый показ. Все три читают ключи фильтра `dimension`, `entity`, `item`, `rank`, `biomes` и `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` срабатывает на каждый бросок, который называет, что бросили: `coin`, запись вроде `2d6`, кость пака или колоду. `what` — это имя, с записью в том виде, в каком его читает ключ карты `roll`, а `total` — число, к которому пришёл бросок (для колоды — место вытянутой карты в колоде, счёт с 1). Броски, которые выбирают игрока, команду или победителя при ничьей, ничего не запускают. Он читает `dimension`, `entity`, `item` и `rank`.
- `order_done` срабатывает, когда заказ на работу выполнен, по разу для каждого игрока, которого он награждает, после собственных наград заказа; `sign` — слово `sign` заказа, пусто, если его нет.
- `player_logout` срабатывает, когда игрок покидает сервер. `player_respawn` срабатывает после того, как игрок возродился или вернулся из Края.
- `player_death` срабатывает, когда игрок умирает, а `entity_death` — когда умирает любая другая живая сущность, оба до выпадения дропа. У них есть `attacker` и `damageType`, как у `entity_hurt`. `"cancel"` останавливает `entity_death`, а `saveHealth` задаёт здоровье, с которым остаётся сущность; для `player_death` он ничего не делает. `entity` — та, что умерла.
- `block_interact` срабатывает на сервере, когда игрок щёлкает блок правой кнопкой, по разу на каждую руку. У него есть `state`, `facing` (щёлкнутая грань текстом) и `hand`, а `"cancel"` останавливает щелчок. Он читает фильтр `block`, а также `dimension`, `entity` и `item`.
- `entity_hurt` также получает `hurt`. `hurt.getAmount()` — это урон, а `hurt.setAmount(value)` заменяет его числом не меньше нуля. Оба значения — урон до брони, так что броня и зачарования всё равно уменьшают то, что сущность в итоге получит; ноль отменяет урон удара.
- `loot_drop` убирает весь дроп моба, когда скрипт возвращает `"cancel"`.
- `block_break` получает `drops`, объект с `drops.clear()`, который убирает каждый дроп блока, и `drops.add(item, count)`, который добавляет стопку не больше 32 за один слом. Он меняет дроп, только когда блок выпадает предметами и ломание не отменено.

`drops` в `loot_drop` — это список дропа моба. `drops.size()` возвращает число стопок, `drops.stack(index)` — стопку предметов по индексу, `drops.remove(index)` удаляет одну стопку, `drops.clear()` удаляет все, а `drops.add(item, count)` добавляет стопку, которая появляется там, где умер моб. За одну смерть скрипт может добавить не больше 32 стопок. Если добавить больше, скрипт останавливается с `A loot_drop script can add at most 32 stacks`. Неизвестный предмет или количество меньше 1 останавливают его с `Unknown item`. Оба случая — ошибки скрипта, как и любые другие.

`drops` в `loot_roll` — это список, который выпал из таблицы, и у него те же методы. Лимит в 32 стопки действует на каждый бросок, а ошибка выглядит так: `A loot_roll script can add at most 32 stacks`.

`mod_event` позволяет скрипту слушать событие другого мода или одно из событий самой игры по имени его класса. Укажите полное имя класса в `class`. Запись пропускается, а лог об этом сообщает в этих случаях:

- не указан `class`: `a mod_event needs a class`.
- такого класса нет: `the class <name> was not found`.
- класс не является событием Forge, за которым можно следить: `the class <name> is not a Forge event`.
- `bus` указывает неизвестную шину: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- класс абстрактный, а `subclasses` не `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Большинство событий Forge публикуется на шине `forge`, она же используется по умолчанию. Некоторые события генерации мира из пакета `net.minecraftforge.event.terraingen` идут на собственные шины. На `terrain_gen`: `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` и `BiomeEvent$CreateDecorator`. На `ore_gen`: `OreGenEvent$Pre`, `OreGenEvent$Post` и `OreGenEvent$GenerateMinable`. Остальные события этого пакета, например `PopulateChunkEvent$Pre` и `DecorateBiomeEvent$Post`, остаются на `forge`. Запись, класс которой публикуется не на той шине, что указана в `bus`, сохраняется, а в логе появляется предупреждение: `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Каждая сохранённая запись пишет в лог строку `mod_event hears <name> on the <bus> bus`, так что по логу видно, что именно она слушает.

Учитывается только этот точный класс, если `subclasses` не `true`. При `true` скрипт запускается и для события любого класса, наследующего `class`, а строка в логе заканчивается на `, and every event that extends it`. Скрипт выполняется только в потоке сервера, в мире сущности или мире события, либо в верхнем мире, если у события нет ни того, ни другого. Событие того же класса, которое вызвал сам скрипт, его повторно не запускает. Скрипт получает `rdpl`, `event` (объект события) и `player` (игрока, которого касается событие, или `null`). Для события наковальни (`net.minecraftforge.event.AnvilUpdateEvent`) это игрок у наковальни, и скрипт выполняется в измерении этого игрока. Для события уровня зачарования (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) скрипт выполняется в измерении стола, `pos` — это стол, а `player` — ближайший игрок в пределах 8 блоков от него, или `null`. `filter` у `mod_event` принимает `dimension`, а для сущности, которой касается событие, — `rank`. `every` и остальные ключи работают так же, как для любого события. Результат `"cancel"` отменяет событие, если его можно отменить.

#### Хуки вне шины загрузчика

Некоторые моды ведут собственную шину событий и никогда не публикуют в Forge. Запись `mod_event` с `hook` вместо `class` регистрирует один слушатель на этой шине, через метод, который мод для этого предлагает, и запускает скрипт каждый раз, когда мод вызывает слушатель.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Ключ     | Обязательный | Значение | Что делает                                                                                                                                                                         |
| -------- | ------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | да           | текст    | Полное имя класса, в котором есть метод, или класса, в котором есть `field`                                                                                                        |
| `field`  | нет          | текст    | Статическое поле `class`, значение которого является объектом, на котором вызывается метод. Опустите, когда метод статический                                                      |
| `method` | да           | текст    | Метод, который принимает слушатель. Он должен принимать ровно один параметр, и этот параметр должен быть интерфейсом. Одну из нескольких перегрузок называйте как `register(Type)` |

Запись принимает `hook` или `class`, но не оба сразу, а `hook` читается только для `mod_event`. `every`, `filter` с `dimension` и `rank` и остальные ключи работают так же, как для любого `mod_event`. Скрипт получает `args`, список аргументов, которые мод передал слушателю, и `rdpl`. Он также получает `player`, если один из аргументов является игроком. Результат `"cancel"` возвращается моду, только когда метод слушателя возвращает boolean.

Когда мод вызывает слушатель в потоке сервера, скрипт запускается сразу. Вызов из главного потока клиента отбрасывается. Вызов из любого другого потока, пока сервер работает, ставится в очередь из 256 вызовов, которую обработает следующий тик сервера, а мод сразу получает нулевое значение. Когда очередь заполнена, новые вызовы отбрасываются. Если сервер не запущен, вызов отбрасывается.

Класс, который ещё не загружен, или поле, у которого до запуска сервера ещё нет значения, не является ошибкой: запись ждёт и пробуется ещё раз, когда сервер запустится. При перезагрузке уже после запуска сервера тот же случай отклоняется сразу. Перезагрузка не регистрирует второй слушатель для хука, который уже есть.

| Случай                                         | Строка                                                                                                          |
| ---------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| Не готово до запуска сервера                   | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                         |
| Слушатель зарегистрирован, только в первый раз | `<id>: mod_event hook registered one listener through <key>`                                                    |
| Запись загружена, при каждой загрузке          | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                    |
| Класс не найден                                | `<id>: hook class <class> was not found, ignoring it`                                                           |
| Поле не найдено                                | `<id>: hook field <field> was not found in <class>, ignoring it`                                                |
| Поле не читается                               | `<id>: hook field <field> could not be read: <error>, ignoring it`                                              |
| Поле пустое                                    | `<id>: hook field <field> of <class> has no value, ignoring it`                                                 |
| Метод не найден                                | `<id>: hook method <method> was not found in <class>, ignoring it`                                              |
| Несколько перегрузок                           | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`              |
| Не статический, поля нет                       | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                             |
| Неверное число параметров                      | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                         |
| Параметр не интерфейс                          | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                     |
| Вызов мода не удался                           | `<id>: the mod_event hook call <key> failed: <error>`                                                           |
| `hook` у другого вида события                  | `<id>: hook is only read for a mod_event, ignoring the entry`                                                   |
| `hook` и `class` вместе                        | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                              |
| Не указаны `class` или `method`                | `<id>: a hook needs a class and a method, ignoring it`                                                          |
| Очередь заполнена                              | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, один раз на всплеск |

В этих строках `<id>` — это пространство имён пака и файл записи, а `<key>` — класс, поле, если есть, и метод, записанные как `class.field#method`, например `mymod.api.MyBus.INSTANCE#register`.

#### Сообщения от клиента

Клиентский скрипт отправляет серверу сообщение через `rdpl.send(name, values)`, а запись события скрипта с именем `pack:<name>` и `"from": "client"` его принимает. Сервер слушает только то, что принимает запись.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

На клиенте `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` отправляет его. Имя имеет вид `<namespace>:<path>` в нижнем регистре, а `event` записи — это `pack:` и такое имя.

| Ключ      | Обязательно     | Значение              | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------- | --------------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`    | нет             | `server` или `client` | `server`     | `client` заставляет запись слышать сообщения от клиентов и только их: событие `pack:`, которое выпускает серверный скрипт, до неё не доходит. Читается только для события `pack:`. Любое другое значение записывается в лог, и запись игнорируется                                                                                                                                                                 |
| `accepts` | `from` `client` | объект                | нет          | Значения, которые может содержать сообщение, по одному правилу на имя. Список задаёт допустимые тексты или числа. `{ "min": 1, "max": 5 }` — число из этого диапазона. `{ "length": 40 }` — текст не длиннее такого числа символов. Каждое названное значение должно присутствовать, а любое другое значение отбрасывает всё сообщение. Читается только для записи с `from` `client`, без него запись игнорируется |
| `every`   | нет             | целое число тиков     | `1`          | Для записи с `from` `client` — наименьший промежуток между двумя сообщениями этого имени от одного игрока. Сообщение раньше этого срока отбрасывается, и ничего не записывается в лог                                                                                                                                                                                                                              |

Скрипт записи запускается на сервере для игрока, который отправил сообщение. Он получает `rdpl`, `player`, `pos` (блок, в котором стоит игрок) и `message`, объект с проверенными значениями. Они никогда не разворачиваются в другие имена, поэтому клиент не может перезаписать `rdpl` или `player`. `runs`, `when`, `cancel` и `deny` записи работают так же, как у любой записи.

Сообщение содержит плоский объект из текста, чисел и `true` или `false`, не больше 2048 байт JSON, под именем не длиннее 96 символов. `rdpl.send` отклоняет неверное имя, вложенное значение или слишком много текста как ошибку скрипта и ничего не отправляет. Сервер отбрасывает сообщение без подходящей записи, сообщение, которое не проходит правила `accepts`, или неверное либо слишком большое сообщение. Отбрасывание записывается в лог один раз на имя и причину до следующей перезагрузки:

`Client message '<name>' from <player> dropped: <reason>`

где причина — `no entry`, `not accepted` или `malformed`. Запись с неизвестным `from`, с `from` `client` без `accepts` или с именем, которое не `pack:`, либо с `accepts` у записи, которая не `from` `client`, записывается в лог и игнорируется. Неверное правило в `accepts` тоже приводит к игнорированию записи.

### Файлы клавиатурных привязок

`<namespace>/keybinds/*.json` (клиент RDPL)

Имя файла выбирает автор, читается только папка, и несколько файлов складываются. Каждый файл объявляет одну клавишу. Клиент добавляет её на экран управления в группу `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Когда игрок нажимает клавишу, клиент отправляет серверу только id привязки. Сервер тогда запускает `runs` для этого игрока, если он задан, и срабатывает любая запись `key_press` для этой привязки. И то и другое ждёт `cooldown`, который считается в тиках и проверяется на клиенте и на сервере. Клиент может сказать только, какая из объявленных клавиш нажата, поэтому привязке не нужен клиентский скрипт и список допустимых значений.

id привязки — это её пространство имён и имя файла без `.json`, например `mypack:board`. Запись `key_press` называет её ключом фильтра `keybind`.

`command` даёт ванильным клиентам то же действие через команду пака: её запуск делает то же, что нажатие, с тем же `cooldown`, той же функцией и той же записью `key_press`.

Привязка клавиши — возможность клиента RDPL, как текстура, поэтому ванильный клиент клавиши не получает. На 1.12.2 привязка, добавленная перезагрузкой ресурсов, появляется без перезапуска.

| Ключ       | Обязательно | Значение     | По умолчанию | Что делает                                                                                                                                                                                                                             |
| ---------- | ----------- | ------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | да          | имя клавиши  | нет          | Клавиша, которую знает игра, например `key.keyboard.g`. Неизвестное имя записывается в лог, и клавиша не регистрируется                                                                                                                |
| `name`     | да          | текст        | нет          | Подпись на экране управления. Языковой ключ, например `key.mypack.board`, там переводится, простой текст выводится как написан. Имя с двоеточием или имя, которое уже занято другой привязкой, записывается в лог, и файл игнорируется |
| `category` | нет         | текст        | `RDPL`       | Группа, в которой клавиша стоит на экране управления                                                                                                                                                                                   |
| `runs`     | нет         | текст        | нет          | Запускается для игрока при нажатии, в тех формах, что принимает `runs` события скрипта: функция, `card:<id>`, `dialog:<id>` или `command:<строка>`                                                                                     |
| `cooldown` | нет         | int, тики    | `0`          | Наименьшее время между двумя нажатиями этой клавиши. Значение ниже `0` считается как `0`                                                                                                                                               |
| `command`  | нет         | строчное имя | нет          | Команда пака с этим именем из строчных букв, цифр и подчёркиваний. Нужен `runs`, который является функцией. Иначе команда записывается в лог и отбрасывается, а привязка продолжает работать                                           |
| `when`     | нет         | объект       | нет          | Условия, которые принимают все остальные файлы, как `when` у диалога; проверяются на клиенте до отправки нажатия. Также принимает `script` или `scriptFile` с истинным результатом                                                     |
| `requires` | нет         | список строк | нет          | Id модов, пространства имён паков или опции `config:`, которые должны быть, как в любом определении                                                                                                                                    |

Файл без `key` или без `name` записывается в лог и игнорируется.

`when` или `script`, который возвращает ложный результат, проверяется на клиенте до отправки нажатия, и невыполненное условие ничего не отправляет. `when` с ключом только для сервера делает весь файл игнорируемым. Перезагрузка с изменённой клавишей по умолчанию или категорией сохраняет собственную перепривязку игрока. Переименованная или удалённая привязка остаётся в списке, но ничего не делает до перезапуска. Повторяющееся `name` отклоняется с ошибкой.

### Файлы имён модов

`<namespace>/mod_names/*.json` (клиент RDPL)

Имя файла выбирает автор, читается только папка, и несколько файлов складываются. Каждый файл переименовывает один загруженный мод: его запись в списке модов Forge и строку с именем мода, которую JEI и HWYLA показывают в подсказках предметов; она берёт то же имя.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Ключ          | Обязательно  | Значение     | По умолчанию | Что делает                                                                                          |
| ------------- | ------------ | ------------ | ------------ | --------------------------------------------------------------------------------------------------- |
| `mod`         | да           | id мода      | нет          | Мод для переименования. Файл без `mod` пишется в лог и игнорируется                                 |
| `name`        | один из двух | текст        | нет          | Новое имя мода                                                                                      |
| `description` | один из двух | текст        | нет          | Новое описание мода в списке модов                                                                  |
| `requires`    | нет          | список строк | нет          | Id модов, пространства имён паков или опции `config:`, которые должны быть, как в любом определении |

Файл должен содержать хотя бы одно из `name` и `description`. Мод, который не загружен, пропускается с записью в лог, а если два файла называют один мод, более поздний заменяет более ранний. Файлы имён модов — функция клиента RDPL, поэтому они выключены, когда включена опция `vanillaClients` в серверной конфигурации.

### Файлы HUD

`<namespace>/hud/*.json` (клиент RDPL)

Имя файла выбирает автор, читается только папка, и несколько файлов складываются. Каждый файл рисует одну строку частей на экране игры. Клиент рисует её по синхронизированным значениям, которые присылает сервер, поэтому серверный скрипт, задающий синхронизированное значение, двигает полосу. На клиенте для неё скрипт не запускается, если только часть не имеет тип `script`, см. [Скрипты HUD](#скрипты-hud).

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

Части стоят одной строкой слева направо, с небольшим промежутком между ними. `line` не занимает места в строке. `x` и `y` каждой части сдвигают её от её места. `offset` файла сдвигает всю строку от её якоря. Неподходящая часть пишется в лог и пропускается, а файл без единой подходящей части пишется в лог и игнорируется.

В `value` и `max` `{name}`, который составляет всё значение, читает синхронизированное число с этим именем. В `text` `{name}` заменяется синхронизированным значением, а `{name|fallback}` показывает запасной текст, пока значение не задано.

Эти значения встроены, и часть читает их по имени в `value`, `max` и `text`, как синхронизированное значение. Проверки `show` файла их не видят:

| Имя             | Значение                                                                                                                  |
| --------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `weight`        | Переносимый вес по правилу весов предметов, так же как его считает полоса веса                                            |
| `weight_max`    | Предел веса игрока, с учётом бонусов                                                                                      |
| `season`        | Название текущего сезона, как текст                                                                                       |
| `day`           | Номер дня в мире                                                                                                          |
| `hunger`        | Уровень сытости игрока, от 0 до 20                                                                                        |
| `screen_width`  | Ширина экрана в пикселях GUI с учётом масштаба                                                                            |
| `screen_height` | Высота экрана в пикселях GUI с учётом масштаба                                                                            |
| `mouse_x`       | Горизонтальное положение мыши в пикселях GUI с учётом масштаба. Когда экран не открыт, мышь читается в центре экрана      |
| `mouse_y`       | Вертикальное положение мыши в пикселях GUI с учётом масштаба, считая сверху. Когда экран не открыт, читается центр экрана |

Синхронизированное значение с тем же именем никогда не показывается: встроенное побеждает.

Ключи файла:

| Ключ       | Обязательно | Значение                                                                                              | По умолчанию   | Что делает                                                                                              |
| ---------- | ----------- | ----------------------------------------------------------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------- |
| `requires` | нет         | список строк                                                                                          | нет            | Id модов, пространства имён паков или опции `config:`, которые должны быть                              |
| `anchor`   | нет         | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` или `bottom_right` | `top_left`     | Где строка стоит на экране. Любое другое значение записывается в лог, и файл игнорируется               |
| `offset`   | нет         | `[x, y]`, два целых числа                                                                             | `[0, 0]`       | Сдвигает строку от её якоря, в пикселях. Другое число элементов записывается в лог, и файл игнорируется |
| `show`     | нет         | объект                                                                                                | всегда показан | Когда строка показывается, с ключами показа ниже                                                        |
| `parts`    | да          | список объектов                                                                                       | нет            | Части, рисуются слева направо. См. ключи частей ниже                                                    |

Ключи показа. Без `show` строка показывается всегда, и каждый ключ проверяется при отрисовке строки:

| Ключ       | Обязательно | Значение                            | По умолчанию | Что делает                                                                                                                                                            |
| ---------- | ----------- | ----------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | нет         | имя синхронизированного значения    | нет          | Значение, которое проверяют ключи ниже. Без `synced` они ничего не проверяют                                                                                          |
| `is`       | нет         | текст, число или true/false         | нет          | С `synced`: значение должно равняться этому                                                                                                                           |
| `isNot`    | нет         | текст, число или true/false         | нет          | С `synced`: значение не должно равняться этому                                                                                                                        |
| `atLeast`  | нет         | число                               | нет          | С `synced`: значение должно быть числом, не меньше этого                                                                                                              |
| `atMost`   | нет         | число                               | нет          | С `synced`: значение должно быть числом, не больше этого                                                                                                              |
| `above`    | нет         | число                               | нет          | С `synced`: значение должно быть числом строго больше этого                                                                                                           |
| `below`    | нет         | число                               | нет          | С `synced`: значение должно быть числом строго меньше этого                                                                                                           |
| `set`      | нет         | логическое                          | `true`       | С `synced`: `true` требует, чтобы значение было задано, в том числе значением по умолчанию. `false` показывает строку, только пока значение не задано                 |
| `data`     | нет         | одна проверка или список            | нет          | Проверки как в разделе синхронизированных данных, все должны выполняться                                                                                              |
| `stage`    | нет         | имя стадии или список               | нет          | Показывается, только пока клиент держит все перечисленные стадии                                                                                                      |
| `notStage` | нет         | имя стадии или список               | нет          | Скрыта, пока клиент держит любую из перечисленных стадий                                                                                                              |
| `holds`    | нет         | id предмета, тег с `#` или `*`      | нет          | Показывается, только пока основная или вторая рука держит подходящий предмет                                                                                          |
| `screen`   | нет         | `none`, `any` или имя класса экрана | any          | `none` показывает только при закрытом экране, `any` только при открытом. Имя класса, например `GuiInventory`, совпадает с этим экраном, без учёта регистра            |
| `when`     | нет         | объект                              | нет          | Условия, как в [клиентских событиях](#клиентские-события). Ключ только для сервера записывает одну ошибку в лог и игнорируется, остальные ключи всё равно учитываются |

Ключи частей. Каждая часть принимает `type` (обязательный), `x`, `y` (целые числа, по умолчанию `0`) и `alpha` (от 0 до 1, по умолчанию `1`):

| Ключ        | Используется в                      | Значение                                                                    | По умолчанию                                                | Что делает                                                                                                                                     |
| ----------- | ----------------------------------- | --------------------------------------------------------------------------- | ----------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | каждая часть                        | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` или `script` | нет                                                         | Какую часть рисовать. Любое другое значение записывается в лог, и часть пропускается. Часть `script` также принимает `script` или `scriptFile` |
| `text`      | `text`                              | текст с `{name}` или `{name\|fallback}`                                     | пусто                                                       | Выводимый текст. Его ширина измеряется по тексту                                                                                               |
| `texture`   | `icon` обязательно, `rectangle` нет | путь к текстуре, `namespace:path`                                           | нет                                                         | Выводимая картинка. Иконка без текстуры записывается в лог и пропускается. У прямоугольника с текстурой вместо цвета рисуется картинка         |
| `item`      | `item` обязательно                  | id предмета                                                                 | нет                                                         | Выводимый предмет. Часть без предмета записывается в лог и пропускается                                                                        |
| `value`     | `bar`                               | число или `{name}` для синхронизированного числа                            | `0`                                                         | Насколько полна полоса относительно `max`                                                                                                      |
| `max`       | `bar`                               | число или `{name}` для синхронизированного числа                            | `100`                                                       | Значение, которое заполняет полосу                                                                                                             |
| `color`     | `bar`, `rectangle`, `line`          | шестнадцатеричный цвет                                                      | `#FFFFFF`                                                   | Заливка полосы, цвет прямоугольника или линии                                                                                                  |
| `back`      | `bar`                               | шестнадцатеричный цвет                                                      | `#000000`                                                   | Фон за полосой                                                                                                                                 |
| `from`      | `gradient`                          | шестнадцатеричный цвет                                                      | `#FFFFFF`                                                   | Начальный цвет градиента                                                                                                                       |
| `to`        | `gradient`; `line` обязательно      | цвет для градиента; `[x, y]` для линии                                      | `#000000` для градиента                                     | Для линии — конечная точка относительно места части                                                                                            |
| `direction` | `gradient`                          | `vertical` или `horizontal`                                                 | `vertical`                                                  | Направление градиента. Любое другое значение читается как `vertical`                                                                           |
| `width`     | каждая часть, кроме text            | целое число пикселей                                                        | полоса `80`; icon, item, rectangle, gradient `16`; line `1` | Ширина части                                                                                                                                   |
| `height`    | каждая часть, кроме text и line     | целое число пикселей                                                        | полоса `8`; остальные `16`                                  | Высота части                                                                                                                                   |

Шестнадцатеричный цвет записывается так же, как в любом другом месте определения, с `#` или без него.

### Клиентские события

`assets/<namespace>/scripts/client/*.json` (клиент RDPL)

Имя файла выбирает автор, читается только папка, и несколько файлов складываются. Клиентское событие запускается на клиенте. Каждая запись называет вид события и хотя бы одно действие: показать или скрыть элементы HUD, проиграть звук, добавить строку отладки, задать цвет подсветки блока или запустить скрипт. Запись без таких действий записывается в лог и игнорируется. Клиентское событие не имеет `runs` и `cooldown` и ничего не отправляет серверу само по себе: для нажатия используйте привязку клавиши, а для сообщения — `rdpl.send` в скрипте.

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

| Вид               | Срабатывает                                                                                                                             |
| ----------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Один раз, на первом тике клиента после запуска игры. У него нет игрока, поэтому запись с `when` никогда не запускается                  |
| `client_login`    | Каждый раз, когда клиент входит в мир                                                                                                   |
| `client_logout`   | Когда клиент покидает мир. У него нет игрока, поэтому запись с `when` никогда не запускается                                            |
| `client_tick`     | Каждые `every` тиков клиента, для игрока. `every` по умолчанию `20` и должно быть не меньше `1`                                         |
| `debug_text`      | Каждый раз, когда строится экран F3, пока показана отладочная информация. Его `line` добавляется в левую колонку или в правую с `side`  |
| `block_highlight` | Каждый раз, когда вот-вот рисуется контур блока. Запись рисует коробку цветом `color` с прозрачностью `alpha` вместо ванильного контура |
| `tooltip`         | Каждый раз, когда строится подсказка предмета, после строк подсказки самого пака. Работает только её скрипт                             |
| `screen_open`     | Перед открытием экрана, но не при его закрытии. `"cancel"` не даёт экрану открыться                                                     |
| `key_press`       | Когда нажата клавиша из файла привязок, так как её слышит сервер. Запись называет привязку в `key`                                      |
| `client_event`    | Когда на клиенте публикуется событие Forge класса из `class`, пока есть игрок                                                           |

`hud_draw` — не отдельный вид: это часть `script` файла HUD, см. [Скрипты HUD](#скрипты-hud). `screen_close` при загрузке отклоняется с ошибкой `not available on this version yet`.

Клиентское событие принимает `filter` с `dimension`. Событие `tooltip` добавляет `item` и `food`, а `block_highlight` добавляет `block`, `item` и `food`. `every` считается только для `client_tick`; на любом другом виде он записывается в лог и игнорируется.

Ключи клиентских событий:

| Ключ         | Обязательно                | Значение                                        | По умолчанию | Что делает                                                                                                                     |
| ------------ | -------------------------- | ----------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | нет                        | список строк                                    | нет          | Id модов, пространства имён паков или опции `config:`, которые должны быть                                                     |
| `event`      | да                         | один из видов выше                              | нет          | Вид события. Неизвестный или отсутствующий вид записывается в лог, и запись игнорируется                                       |
| `every`      | нет                        | int, тики, не меньше 1                          | `20`         | Клиентские тики между запусками, только для `client_tick`                                                                      |
| `filter`     | нет                        | объект                                          | все          | Ключи фильтра выше                                                                                                             |
| `when`       | нет                        | объект                                          | нет          | Условия, которые клиент может проверить. Ключ, который он не может прочитать, отклоняет запись, а лог называет ключ (см. ниже) |
| `show`       | нет                        | список id файлов HUD                            | нет          | Снова показывает эти элементы HUD, например `mypack:mana`                                                                      |
| `hide`       | нет                        | список id файлов HUD                            | нет          | Скрывает эти элементы HUD, пока не выполнится `show` с тем же id                                                               |
| `sound`      | нет                        | id звукового события                            | нет          | Проигрывает этот звук. Незарегистрированный id записывается в лог один раз и ничего не проигрывает                             |
| `volume`     | нет                        | число                                           | `1.0`        | Громкость звука                                                                                                                |
| `pitch`      | нет                        | число                                           | `1.0`        | Высота звука                                                                                                                   |
| `line`       | `debug_text` обязательно   | текст с `{name}`                                | нет          | Добавляемая строка F3. Допустима только в `debug_text`, и там обязательна                                                      |
| `side`       | нет                        | `left` или `right`                              | `left`       | В какую колонку F3 попадает строка. Только для `debug_text`                                                                    |
| `color`      | нет                        | шестнадцатеричный цвет                          | `#000000`    | Цвет коробки. Только для `block_highlight`                                                                                     |
| `alpha`      | нет                        | число от 0 до 1                                 | `0.4`        | Степень прозрачности коробки. Только для `block_highlight`                                                                     |
| `script`     | нет                        | текст                                           | нет          | Встроенный JavaScript для запуска, см. [Клиентские скрипты](#клиентские-скрипты). Не вместе с `scriptFile`                     |
| `scriptFile` | нет                        | путь                                            | нет          | Путь под `scripts/` того же пространства имён, оканчивающийся на `.js`                                                         |
| `key`        | `key_press` обязательно    | id привязки                                     | нет          | Привязка клавиши, которую слушает запись, например `mypack:board`. Только для `key_press`                                      |
| `class`      | `client_event` обязательно | текст                                           | нет          | Полное имя класса события, которое слушать, как в `mod_event`. Только для `client_event`                                       |
| `priority`   | нет                        | `highest`, `high`, `normal`, `low` или `lowest` | `low`        | Приоритет, с которым слушается событие. Только для `client_event`                                                              |
| `bus`        | нет                        | `forge`, `terrain_gen` или `ore_gen`            | `forge`      | Шина событий, на которой публикуется класс. Только для `client_event`                                                          |
| `subclasses` | нет                        | логическое                                      | `false`      | `true` также запускает запись для каждого класса события, наследующего `class`. Только для `client_event`                      |

Клиент может проверять `biomes`, `dimension`, ключи времени, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, теги стадий, `team`, `notTeam`, `anyTeam` и `dietAtLeast`. Он не может проверять `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, а также `objective` вместе с `scoreAtLeast`, `luckAtLeast` или `luckAtMost`; запись, которая использует такой ключ, пропускается с ошибкой. Такая запись пишется в лог как `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Остальные ключи `when` используются так же, как на сервере. Запись, у которой `when` содержит `script`, тоже отклоняется: `a client event cannot use a when script, ignoring the entry`.

#### Клиентские скрипты

Запись клиентского события с `script` или `scriptFile` запускает его в потоке клиента каждый раз, когда событие срабатывает, после того как проходят `filter` и `when` записи. Скрипт получает клиентский [объект rdpl](#объект-rdpl-клиента), `player` (также `null` там, где это указано) и значения своего вида:

| Вид                                                            | Скрипт также получает                                                                                                                                    | Результат `"cancel"`                                                                 |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------ |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Ничего больше. У `client_start` и `client_logout` нет игрока, поэтому `player` равен `null`                                                              | Пропускает собственные `show`, `hide` и `sound` записи                               |
| `tooltip`                                                      | `item` (стек), `lines` (строки подсказки как список, который скрипт правит на месте), `advanced` (true при нажатых F3+H). `filter.item` выбирает предмет | Ничего                                                                               |
| `screen_open`                                                  | `screen` (простое имя класса нового экрана, например `GuiInventory`) и `title` (имя контейнера для экрана контейнера, иначе пусто)                       | Экран не открывается, и последующие записи не запускаются                            |
| `key_press`                                                    | `key` (id привязки)                                                                                                                                      | Пропускает собственные `show`, `hide` и `sound` записи                               |
| `debug_text`                                                   | `left` и `right`, списки строк, которые пак добавляет в колонки F3. В них только строки самого пака, сначала строки `line`, в том числе под BetterF3     | Ничего                                                                               |
| `block_highlight`                                              | `pos` и `state` блока, на который смотрят                                                                                                                | Скрывает коробку. Без этого остаётся коробка, которую запись нарисовала бы всё равно |
| `client_event`                                                 | `event`, объект события. Запись пропускается, пока нет игрока                                                                                            | Отменяет событие, когда его можно отменить                                           |

Скрипт записи с `show`, `hide` или `sound` запускается первым, и эти действия выполняются, если только он не вернул `"cancel"`.

#### Скрипты HUD

Часть файла HUD типа `script` рисует кодом. `show` строки по-прежнему решает, рисуется ли она, а часть `script` не занимает места в строке.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Часть `script` принимает `script` или `scriptFile`. Запись `hud_draw` в `scripts/client` отклоняется при загрузке. Скрипт получает `width` и `height` (размер экрана) и `draw`, который работает только во время этого запуска, а после него вызывает ошибку скрипта:

| Вызов                                                    | Что рисует                                                                 |
| -------------------------------------------------------- | -------------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | Текст в этом месте, шестнадцатеричным цветом                               |
| `draw.bar(x, y, width, height, value, max, color, back)` | Полоса, заполненная на `value` из `max` цветом `color`, поверх фона `back` |
| `draw.icon(texture, x, y, width, height)`                | Картинка по пути текстуры `namespace:path`                                 |
| `draw.item(item, x, y)`                                  | Предмет с этим id, 16 пикселей                                             |
| `draw.rect(x, y, width, height, color, alpha)`           | Залитый прямоугольник, с `alpha` от 0 до 1                                 |

Вызовы идут по порядку, поэтому более поздний рисуется поверх более раннего. `x` и `y` — это пиксели от левого верхнего угла экрана, а не от `anchor` файла.

### Скрипты реестров

`<namespace>/scripts/registries/*.json`

Имя файла выбирайте сами, читается только папка, и несколько файлов складываются. Скрипт реестра добавляет объекты в игровой реестр во время загрузки игры, чего пак иначе сделать не может. Ему нужна категория `content` с включённой `load` и выключенной `vanillaClients`, как у блоков и предметов.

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

| Ключ         | Обязательно  | Значение     | По умолчанию | Что делает                                                                                                            |
| ------------ | ------------ | ------------ | ------------ | --------------------------------------------------------------------------------------------------------------------- |
| `requires`   | нет          | список строк | нет          | Id модов, пространства имён паков или опции `config:`, которые должны присутствовать, как в любом определении         |
| `registry`   | да           | имя реестра  | нет          | Реестр, в который добавлять, названный так, как его называет Forge, например `minecraft:items` или `minecraft:blocks` |
| `script`     | одно из двух | текст        | нет          | Встроенный JavaScript для запуска                                                                                     |
| `scriptFile` | одно из двух | путь         | нет          | Путь под `scripts/` в том же пространстве имён, оканчивающийся на `.js`                                               |

Скрипт запускается один раз, когда этот реестр открывается для регистрации, после того как каждый мод зарегистрировал свои объекты. Он получает два значения:

- `registry` имеет один метод, `register(name, object)`, который добавляет `object` под именем `name`.
- `java(className)` возвращает класс Java по полному имени, чтобы скрипт мог создать объект. Его получает каждый вид скрипта, а не только скрипты реестров. Класс, которого нет, падает с `The class <name> was not found`.

Скрипт не получает `rdpl`, потому что мира ещё не существует.

`register` записывает сообщение в лог и не регистрирует объект, а скрипт продолжает работу, в таких случаях:

- Объект не того вида, который держит реестр: `is not a <type>, not registering it`.
- Имя не в собственном пространстве имён пака: `is not in the pack namespace <namespace>, not registering it`.
- Имя уже занято: `is already registered in <registry>, skipping it`.
- Сам реестр отклоняет объект: `could not be registered`.

Успех пишется в лог как `Script <name> registered <id> in <registry>`.

Сама запись пишется в лог и игнорируется в таких случаях:

- нет `registry`: `needs a registry`.
- нет скрипта: `needs script or scriptFile`.
- ни один мод не предоставляет реестр: `no mod provides the registry '<name>', ignoring it`.

Скрипт реестра, который падает или выходит за лимит времени, отключается до следующей перезагрузки. Объект, зарегистрированный так, имеет только то, что ему дал скрипт, поэтому блоку или предмету всё равно нужны собственные модель, текстура и записи языка.

### Скрипты в любом определении

Многие определения принимают скрипт рядом со своим ключом функции, и всегда с одними и теми же четырьмя ключами скрипта:

- `script`: скрипт текстом, записанный прямо в JSON.
- `scriptFile`: путь к файлу `.js` под `scripts/`, например `"scriptFile": "scripts/greet.js"`. Задайте `script` или `scriptFile`, но не оба.
- `args`: объект значений, которые скрипт читает как `args`. Один скрипт может обслуживать много записей, и у каждой свои значения.
- `include`: список путей `.js`, которые выполняются первыми, в той же области видимости, чтобы их функции были у скрипта. Отсутствующий файл записывает в лог `Script <id> not found` один раз.

Ключи бывают двух видов. В объектной форме ключ, который принимает id функции, принимает и объект с `runs` и ключами скрипта:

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

В плоской форме объект уже содержит свой ключ функции, `runs` (для истечения срока ворот, `function`), а четыре ключа скрипта стоят рядом с ним в том же объекте:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Место                            | Ключи                                    | Форма   |
| -------------------------------- | ---------------------------------------- | ------- |
| Диалог                           | `opens`, `closes`                        | Объект  |
| Заказ на работу                  | `wins`                                   | Объект  |
| Настройки шаблона мира           | `pregenRuns`, `resetRuns`                | Объект  |
| Рейд                             | `starts`, `onWave`, `wins`, `loses`      | Объект  |
| Команда                          | `leadRuns`                               | Объект  |
| Результат игры в доску           | `wins`, `loses`, `draws`                 | Объект  |
| Колода, по одной записи на карту | `runs`                                   | Объект  |
| Экспозиция                       | `onClear`, `onEnter` уровня              | Объект  |
| Реакция жидкости                 | `function`                               | Объект  |
| Правило зоны                     | `enter`, `leave`                         | Объект  |
| Фейерверк                        | `detonate`                               | Объект  |
| Файл ранга моба                  | `runs`                                   | Плоская |
| Файл правила урона               | `runs`                                   | Плоская |
| Файл подмены спавна              | `runs`                                   | Плоская |
| Файл расписания                  | `runs`                                   | Плоская |
| Уровень разнообразия еды         | `runs`                                   | Плоская |
| Запись фазы сущности             | `runs` и `leaveRuns`, один скрипт на оба | Плоская |
| Карточка                         | `runs`                                   | Плоская |
| Ответ диалога                    | `runs`                                   | Плоская |
| Правило дропа блока              | `runs`                                   | Плоская |
| Запись дропа моба                | `runs`                                   | Плоская |
| Истечение срока ворот            | `function`, внутри `onExpire`            | Плоская |
| Команда пака                     | `runs`                                   | Плоская |

Когда заданы и функция, и скрипт, функция выполняется первой, затем скрипт. Карточка, ответ диалога и истечение срока ворот составляют исключение: там скрипт выполняется первым, и если он возвращает `"cancel"`, функция не выполняется.

`when` карточки, ворот, зоны, правила крафта, начала или ответа диалога, дропа блока, дропа моба или лута игрока тоже принимает член `script`, рядом со своими ключами JSON. Скрипт возвращает true или false, и условие выполняется, только когда он возвращает true. Для дропа моба `when` оценивает моба, которого скрипт видит как `entity`.

Скрипт, который возвращает `"cancel"`, отменяет событие там, где его запуск можно отменить: правило урона (урон не наносится), истечение срока ворот (игрок остаётся на всё это пребывание), карточка, ответ диалога (отказ, и узел рисуется заново), скрипт дропа блока или моба (дроп очищается) и правило крафта (крафт отклоняется).

Скрипт, который падает, считается отсутствием изменений, поэтому сломанный скрипт никогда не ломает определение вокруг себя. Каждый сбой записывает ошибку в лог с трассировкой стека скрипта, до лимита `errorLogLimit` из конфига мода; после этого ошибки скрипта в лог не пишутся до следующей перезагрузки. Перезагрузка очищает `memory`, запланированные функции и скомпилированные скрипты вместе.

### Где лежат файлы скриптов

Всё, что относится к скриптам, лежит в папке `scripts/` пака. Записи событий идут в `scripts/events/`. Файл `.js` может лежать где угодно под `scripts/`, и `scriptFile` называет его по пути в паке: так `"scriptFile": "scripts/trophy_altar.js"` читает `<namespace>/scripts/trophy_altar.js`. Предмет называет свой скрипт так же, через `script` или `scriptFile` (см. [Предметы](03-blocks-and-items-2.md#предметы)), и команда пака тоже (см. [Команды пака](11-reference.md#команды-пака)).

Скрипт предмета запускается на сервере, когда игрок щёлкает предметом правой кнопкой. Он получает `rdpl`, `item` (стопку в руке, которой щёлкнули), `hand` (строку `MAIN_HAND` или `OFF_HAND`), `player`, `pos` (щёлкнутый блок или блок, в котором стоит игрок, при щелчке в воздухе) и `facing` (щёлкнутую грань или направление взгляда игрока при щелчке в воздухе, текстом, например `north` или `up`). Результат `"cancel"` только пропускает `cooldown` предмета. Щелчок правой кнопкой всё равно происходит.

Скрипт команды получает `rdpl`, `sender` (его методы см. в [Команды пака](11-reference.md#команды-пака)) и по одной переменной на каждый аргумент.

Записи клиентских скриптов лежат в `scripts/client/`, а их файлы `.js` лежат под `scripts/`, как и остальные, и называются через `scriptFile` так же. Их читает клиент, а не сервер, и они входят в [Клиентские события](#клиентские-события). Файл HUD может также назвать скрипт для части, см. [Скрипты HUD](#скрипты-hud). F3+T перезагружает их: он заново сканирует паки, очищает скомпилированные скрипты, счётчики сбоев, клиентский `memory()` и запланированные функции и читает файлы заново.

### Объект rdpl

Скрипт достаёт игру через `rdpl`. Его члены:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Член                                                             | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | Игрок, или ничего, когда у события его нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `level`                                                          | Мир                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `runCommand(command)`                                            | Выполняет команду от имени игрока, а при его отсутствии от имени спавна мира, на уровне прав `scriptLevel` из конфига (по умолчанию 2). Возвращает true при успехе                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `give(item, count)`                                              | Выдаёт игроку указанное количество предмета                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `actionbar(text)`                                                | Показывает текст на панели действий игрока. Ничего не делает, когда игрока нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `cooldown(item, time)`                                           | Ставит предмет игроку на перезарядку на указанное время: число тиков или текст вроде `"500ms"` или `"1.5s"` (см. `schedule`). Ничего не делает, когда игрока нет. Неизвестный предмет или время, которое не число и не такой текст, вызывает ошибку скрипта, с игроком или без него                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `card(id, "key=value", ...)`                                     | Показывает карточку с заданными аргументами. Возвращает false для неизвестного id карточки или когда игрока нет, иначе true. Аргумент, который не `key=value`, пропускается                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `schedule(time, function)`                                       | Запускает функцию через указанное время, но не раньше чем через 1 тик. Время — это число тиков или текст из числа и `ms` или `s`, например `"500ms"` или `"0.3s"`, и число в нём может быть дробным. Текст считается как 20 тиков в секунду и округляется вверх, так что `"3s"` — это 60 тиков, `"500ms"` — 10, `"0.3s"` — 6, а `"1ms"` — 1. Любой другой текст, например `"junk"`, — ошибка скрипта, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, и ничего не планируется. Одновременно ждёт не больше 1000 функций, остальные отбрасываются. Перезагрузка или выгрузка верхнего мира очищают очередь. Функция, запланированная событием с игроком, отбрасывается, если к моменту запуска игрок не в сети                                                                      |
| `data()`, `data(player)`, `teamData(name)`                       | Сохранённое хранилище с `get`, `set`, `has` и `remove`. Хранит текст, числа, true/false, объекты, массивы, стопки предметов и составные теги NBT, и записывается в сохранение мира. `get` возвращает объект или массив как новую копию, поэтому после изменения снова вызовите `set`, чтобы сохранить его; стопка возвращается как стопка предметов. `set` вызывает ошибку скрипта, называет ключ и сохраняет старое значение, когда значение содержит функцию или другой Java-объект, объект с ключом `rdpl_type`, объект, который содержит сам себя, вложенность больше 16 уровней или больше 64 КБ после сохранения. Число сохраняется как число, никогда как байт. `data()` — хранилище мира, `data(player)` — игрока, `teamData(name)` — команды. `data()` и `teamData` возвращают `null`, если у мира нет хранилища, а `data(player)` вызывает ошибку скрипта, когда игрока нет |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Создаёт стопку предметов из id, например `minecraft:diamond`, и количества, с метой третьим аргументом, или из составного тега, который вернул `save()` стопки. Неизвестный предмет, количество меньше 1 или пустой сохранённый тег вызывают ошибку скрипта. У стопки есть все методы стопки предметов, а её `save()` возвращает составной тег NBT, который `stack(saved)` превращает обратно в ту же стопку                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `clearData(scope)`                                               | Очищает сохранённое хранилище. Область: `"world"`, `"player"` для игрока, для которого выполняется скрипт, или `"team:<name>"`. Любая другая область выбрасывает ошибку скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `sync(name, value)`                                              | Задаёт синхронизированное значение игроку, а если у события нет игрока — миру. Значение — текст, число или true/false. Возвращает true, если значение задано, и false, если правила его не пропускают, — об этом пишет лог. Любое другое значение вызывает ошибку скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `syncTo(player, name, value)`                                    | То же, что `sync`, для другого игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncAll(name, value)`                                           | То же, что `sync`, для мира                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unsync(name)`                                                   | Убирает значение игрока, а если у события нет игрока — мира. Возвращает true, если значение было                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `unsyncFor(player, name)`                                        | То же, что `unsync`, для другого игрока. Возвращает true, когда было значение для удаления                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `unsyncAll(name)`                                                | То же, что `unsync`, для мира                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `syncedFor(player, name)`                                        | То же, что `synced`, для другого игрока: его собственное значение, затем значение его команды, затем мира, затем по умолчанию. Возвращает `null`, если ничего не задано                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `synced(name)`                                                   | Возвращает значение так, как его видит чтение: собственное значение игрока, затем значение его команды, затем мира, затем по умолчанию. Когда у события нет игрока, берутся значение мира, затем по умолчанию. Возвращает `null`, если ничего не задано                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Проверяет, добавляет или убирает стадию: стадию GameStages или тег игрока, как выбирает поставщик стадий пака (см. [Настройки пака](02-how-packs-work.md#настройки-пака)). Без игрока `hasStage` возвращает false, а две другие ничего не делают. Теги, которые задаёт пак, переживают смерть (GameStages хранит свои, если установлен)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `score(objective)`, `setScore(objective, value)`                 | Читает или задаёт счёт игрока в цели табло. Без игрока `score` возвращает 0, а `setScore` ничего не делает. `setScore` вызывает ошибку скрипта для неизвестной цели, с игроком или без него                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `team()`                                                         | Имя команды игрока, или пустая строка, если у игрока её нет или игрока нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `teamMembers()`                                                  | Список только для чтения онлайн-игроков в команде игрока. Пустой без игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `joinTeam(name)`                                                 | Ставит игрока в команду с этим именем из пака, как это делает собственное вступление в команду, так что срабатывают карты `team_joined` и `team_left` и события `team_join` и `team_leave`. Возвращает false для имени, которого нет ни в одном паке, или когда игрока нет; иначе true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `teamScore(objective)`                                           | Счёт команды игрока по цели таблицы очков. Возвращает 0 для неизвестной цели, для игрока без команды или когда игрока нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `addScore(objective, points)`                                    | Начисляет очки игроку по цели очков из файла `scores` пака, как это делает убийство или карта, так что применяются `individuals`, `teamTotals`, `ends` и измерения правила, а раунд, который достиг счёта, заканчивается. Ничего не делает для цели, которую ни один пак не считает, когда раунд уже окончен или без игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `roundRunning()`                                                 | True, пока идёт раунд, который заканчивается и блокирует свои команды; false между раундами и когда такого раунда нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `rank(entity)`                                                   | Ключ ранга моба, который выпал сущности, например `mypack:elite`, или пустая строка, если ранга нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `dialog(id)`                                                     | Открывает диалог с этим id для игрока, без говорящего. Возвращает false для неизвестного id диалога или когда игрока нет; иначе true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `run(kind, id, args)`                                            | Запускает карточку, диалог, ворота, команду, раунд или зону для игрока. `args` — объект пар `key` и `value`, который получает карточка; остальные виды его игнорируют. Возвращает false и записывает причину в лог, когда пак не хранит такого id или нужен игрок, а его нет. Любой другой вид записывает в лог `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `loot(table)`                                                    | Бросает таблицу лута с этим id, например `minecraft:chests/simple_dungeon`, в позиции игрока (в точке спавна мира, когда игрока нет) и возвращает стопки списком                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `def(kind, id)`                                                  | Загруженный JSON определения такого вида, например `cards` или `dialogs`, только для чтения. Объект заморожен, поэтому меняйте копию. Даёт `undefined` и записывает причину в лог для неизвестного вида, отсутствующего или неверного файла или когда ни один скрипт не выполняется                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `emit(name, values)`                                             | Запускает событие скрипта `pack:<name>` для записей в `scripts/events`, которые его называют, с `values` как привязками. Возвращает true, когда одна из них отменяет, иначе false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `isDisabled(itemId)`                                             | True, когда [Отключённые блоки и предметы](04-crafting-loot-and-trade.md#отключённые-блоки-и-предметы) отключает предмет в измерении, в котором выполняется скрипт. Принимает id вроде `minecraft:wool` или `minecraft:wool:5`; id, которого нет ни у одного предмета, пишется в лог и даёт false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hearts()`                                                       | Сердца игрока по правилам сердец, например `10`; `0` без игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `grantHearts(id)`                                                | Выдаёт игроку награду или потерю сердец с этим `id`, игнорируя её `when`. True, когда выдано; false, когда такой записи нет, это запись `while_met` или её лимит достигнут                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gate(name)`                                                     | Ворота с этим ключом или именем файла, или ошибка скрипта, если их нет. Его `open()` равно true, когда ворота пропускают игрока события; `grant(player)` открывает их для игрока, а `revoke(player)` снова закрывает, как это делают `/rdplserver gate grant` и `revoke`. `grant` возвращает false для командных ворот, когда у игрока нет команды                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hasAdvancement(id)`                                             | Истина, если у игрока есть достижение                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `weight(player)`                                                 | Вес игрока по правилу весов предметов, как его считает полоса веса. 0, если веса не заданы, или для игрока, которого правило не учитывает, например в творческом режиме, если не задано `creative`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `weightLimit(player)`                                            | Предел веса игрока с учётом бонусов. 0, если веса не заданы                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.scan(player, match)`                                      | Считает подходящие предметы в инвентаре игрока и в шулкерах в нём. `match` — id предмета, форма `#` или функция, которая получает каждую стопку                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.scanAt(x, y, z, match)`                                   | То же число, но для блока контейнера на этой позиции. 0 в зоне приватности (claim), где игрок не может строить, при включённом `respectClaims`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.capability(x, y, z, type)`                                | Возвращает обработчик блока на этой позиции для `type`: `"items"`, `"fluids"` или `"energy"`. Сначала спрашивает блок без стороны, затем с каждой из шести сторон. `"items"` принимает и любой обычный блок инвентаря. Возвращает `null`, если блок не загружен, у него нет такого обработчика, блок стоит в зоне, где игрок не может строить при включённом `respectClaims`, или `type` — что-то другое                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.scanAt(who, match)`                                       | То же число, но для хранилища предметов сущности. `who` — сама сущность или её UUID текстом. Возвращает 0, если сущность не загружена или у неё нет хранилища                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.capability(who, type)`                                    | То же, что для позиции, но для хранилища сущности: `who` — сама сущность или её UUID текстом, а `type` — `"items"`, `"fluids"` или `"energy"`. Возвращает `null`, если сущность не загружена или у неё нет хранилища такого вида                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.biome(x, y, z)`                                           | Идентификатор биома на позиции, например `minecraft:plains`. Возвращает `null`, если позиция не загружена                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.caveRegion(x, y, z)`                                      | Ключ области пещер на позиции, например `mypack:crystal`. Возвращает `null` вне любой области пещер или если позиция не загружена                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `claimAt(pos)`                                                   | Имя владельца claim в этой позиции или пустая строка                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.nearest(kind, x, y, z)`                                   | Ближайшая структура этого вида в виде объекта с `x`, `y` и `z`, или `null`. `kind` — имя структуры, которую разместил RDPL, те же имена, что принимает `/rdpl goto`. Команда читает только места, которые RDPL уже записал, поэтому никогда не ищет в мире; ванильные структуры ищутся через `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.inStructure(x, y, z, id)`                                 | Истина, если позиция внутри структуры или в пределах 32 блоков от размещённой. `id` — имя ванильной структуры или имя размещённой структуры                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.dimension()`                                              | Доступный только для чтения вид на свойства измерения мира с полями `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (имена активных окружений) и `season` (имя сезона или `null`). Измерение без определения отдаёт ванильные значения                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `playIntro()`                                                    | Запускает вступление к миру для игрока, с файлами, у которых выполняются `when` и `requires`, даже с `once`, который он уже видел. Возвращает true, если запуск начался. false без игрока, когда игрок уже читает вступление, на ванильном клиенте или когда ни один файл не подходит                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environment(dimension)`                                         | Имена активных окружений измерения с данным id, например `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `season(dimension)`                                              | Имя текущего сезона измерения с данным id, или `null`, если в нём нет сезонов                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.placeStructure(template, x, y, z)`                        | Ставит шаблон структуры на позицию. Возвращает false, если такого шаблона нет или, при включённом `respectClaims`, если любая его часть попадает в зону, где игрок не может строить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.summon(id, x, y, z, nbt)`                                 | Порождает сущность на позиции, с необязательным NBT. Плохой NBT вызывает ошибку скрипта (`Bad entity NBT`), а вызов возвращает false, если сущность не удалось создать или, при включённом `respectClaims`, если позиция в зоне, где игрок не может строить. При пустом NBT моб получает ту же начальную настройку, что при естественном спавне                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

#### Объект rdpl клиента

Клиентский скрипт получает более короткий `rdpl`. Серверных членов `data`, `runCommand`, `give`, `summon` и `sync`, а также остальной таблицы выше там нет, и вызов любого из них — ошибка скрипта, которая его называет.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Член                                | Что делает                                                                                                                                                        |
| ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | Собственный игрок клиента и мир, только для чтения. `player` равен `null` для `client_start` и `client_logout`                                                    |
| `synced(name)`                      | Синхронизированное значение, которое сервер прислал этому клиенту, или `null`, если оно не задано                                                                 |
| `memory()`                          | Одна карта, которая хранится для всего клиента и общая для всех клиентских скриптов. Перезагрузка и выход из мира её очищают                                      |
| `chat(text)`                        | Выводит строку в чат, которую видит только этот игрок                                                                                                             |
| `stage(tag)`                        | `true`, когда у клиента есть эта стадия, иначе `false`                                                                                                            |
| `season()`                          | Название сезона, которое сервер последним отправил этому клиенту                                                                                                  |
| `weight()`                          | Переносимый вес, который сервер последним отправил этому клиенту                                                                                                  |
| `keyDown(key)`                      | Истина, пока удерживается эта клавиша, по имени, которое использует файл привязок, например `key.keyboard.left.shift`. Неизвестное имя даёт false                 |
| `actionbar(text)`                   | Показывает текст на панели действий                                                                                                                               |
| `toast(title, text)`                | Показывает всплывающее уведомление с этим заголовком и текстом                                                                                                    |
| `sound(id)`                         | Проигрывает звуковое событие на полной громкости и обычной высоте. Незарегистрированный id записывается в лог и ничего не проигрывает                             |
| `send(name, values)`                | Отправляет сообщение серверу, см. [Сообщения от клиента](#сообщения-от-клиента)                                                                                   |
| `schedule(ticks, function)`         | Запускает функцию через столько клиентских тиков, но не раньше 1. Принимает те же времена, что серверный `schedule`. Перезагрузка и выход из мира очищают очередь |
| `implement(interfaceName, methods)` | То же, что на сервере, для Java-класса, который ждёт слушатель. Вызов идёт в потоке клиента, в рамках лимита 5 мс                                                 |

`java(className)` тоже есть, как на сервере. Вызовы рисования не входят в `rdpl`: скрипт HUD получает их как `draw`, см. [Скрипты HUD](#скрипты-hud).

### Что доступно скрипту

Функция `java(className)` есть в каждом скрипте: события, предмета, функции, которую запускает команда, запланированной функции, реестра и `calls`. Она возвращает класс по полному имени, например `net.minecraft.item.ItemFood`, так что скрипт может вызвать его статический метод или создать объект через `new`. Загрузить можно любой класс из classpath игры: списка разрешённых нет, и ни один класс не отклоняется, в том числе `java.lang.Runtime` и объекты рефлексии. Если класс ещё не загружен, вызов загружает и инициализирует его. Имя, которое не является классом, падает с `The class <name> was not found`. Класс, которому нужен другой класс, отсутствующий на этой стороне (например, выделенный сервер берёт класс, в методах которого есть типы только клиента), падает с `The class <name> cannot be used on this side` и названием недостающего класса, а сервер продолжает работать. `Packages` не существует ни в одном скрипте.

`rdpl.implement(interfaceName, methods)` возвращает Java-объект, который реализует интерфейс с таким полным именем, так что скрипт может передать слушатель Java-классу, которому он нужен. `methods` — объект, функции-свойства которого становятся методами интерфейса, например `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Вызов метода объекта запускает подходящую функцию в потоке сервера, с тем же лимитом времени и бюджетом тиков, что и у любого запуска скрипта. Аргументы приходят в функцию как значения скрипта, а её результат приводится к типу, который возвращает метод. Если метода нет в объекте, вызывается метод интерфейса по умолчанию, а когда его нет, возвращается нулевое значение нужного типа (0, false или null) и в лог пишется одна строка. `equals`, `hashCode` и `toString` действуют на сам объект. Вызов из любого потока, кроме потока сервера, скрипт не запускает: он возвращает нулевое значение и пишет в лог одну строку. Если функция выбрасывает ошибку, она пишется в лог как любой сбой скрипта, а вызов возвращает нулевое значение.

### Ограничения

- Запуск останавливается через 50 мс, а ошибка в логе называет скрипт. Движок проверяет время каждые 10000 инструкций, поэтому запуск может немного превысить лимит.
- `try`/`catch` не может продлить запуск за этот предел.
- Ошибки пишутся в лог с путём скрипта в паке. Они никогда не роняют игру.
- `every` и фильтры проверяются до запуска скрипта, что снижает нагрузку.
- Скрипты компилируются один раз и хранятся в кэше до `/rdplserver reload`.
- Клиентский скрипт останавливается через 5 мс на запуск. Для этого нет настройки, и та же проверка времени каждые 10000 инструкций применяется, поэтому он может немного превысить лимит.
- Скрипт, который падает или работает слишком долго три раза подряд, выключается до следующей перезагрузки. Чистый запуск начинает счёт заново, а сбои засчитываются скрипту, так что скрипт `tooltip`, который падает при каждом наведении, выключается после трёх наведений. На сервере `disableOnError` определяет, какие виды так выключаются.
- Клиентский скрипт, который выключен или падает, только записывается в `logs/rdpl.log` папки запуска клиента. Никому в чат не сообщается.
- Сообщение, отправленное через `rdpl.send`, — это не больше 2048 байт JSON под именем не длиннее 96 символов, и сервер принимает одно на игрока за каждые `every` тиков. См. [Сообщения от клиента](#сообщения-от-клиента).

### Настройки скриптов

*скрипты*

Они находятся в категории `scripts` конфига, а `scriptLevel` — в `commands`. `commandLevels` в конфиге нет: он кладётся в блок `settings` [шаблона мира](06-the-world-1.md#шаблоны-мира).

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

| Ключ                    | Значение                          | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------- | --------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | список видов событий или `none`   | пусто        | Виды событий, после которых скрипт выключается до следующей перезагрузки, когда он падает или работает слишком долго. Пустое значение оставляет по умолчанию: каждый вид, кроме `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` и `player_login`. `none` не выключает ни один скрипт. Список заменяет набор по умолчанию                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `errorLogLimit`         | целое число, `0` без ограничения  | `0`          | Сколько ошибок лог записывает для одного скрипта. При достижении предела одна строка сообщает, что скрипт записал столько ошибок, а его последующие ошибки не записываются в лог до следующей перезагрузки                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `timeLimitMs`           | milliseconds, at least 1          | `50`         | Сколько может длиться один запуск скрипта, прежде чем он будет остановлен                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `tickBudgetMs`          | миллисекунды, `0` без ограничения | `0`          | Больше всего, что все скрипты вместе могут занять за один тик сервера. Запуск скрипта, который начался бы после этого, ждёт следующего тика, а созревшие запланированные функции ждут его в очереди                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `maxScheduledPerScript` | целое число, `0` без ограничения  | `0`          | Сколько запланированных функций один скрипт может держать в ожидании одновременно. Лишние отбрасываются                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `respectClaims`         | `true` or `false`                 | `false`      | `true`: `placeStructure`, `summon`, а также позиционная форма `capability` и `scanAt` отказываются работать в месте внутри привата, где игроку скрипта строить нельзя. Без игрока отказывает любой приват. `false`: приваты не учитываются                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `stopOnCancel`          | `true` или `false`                | `true`       | `true`: запись `mod_event` или хука останавливает своё событие на первой отмене. `false`: остальные её записи всё равно выполняются. Каждое другое событие всегда останавливается на первой отмене                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `commands.scriptLevel`  | от `0` до `4`                     | `2`          | Уровень прав, с которым `rdpl.runCommand` выполняет свою команду. `2` позволяет запускать то, что может командный блок, `4` — любое                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `commandLevels`         | список `name=level`               | пусто        | Задаётся в блоке `settings` [шаблона мира](06-the-world-1.md#шаблоны-мира), например `["gate=3", "weight own=0", "talk open=2"]`. Уровень прав каждой части `/rdplserver`, по одной записи `name=level` на часть, по шкале, которой пользуется `goto`: `4` закрывает часть для всех, `3` — для оператора, `2` — ещё и для командного блока, `0` — для любого. Часть, которой нет в списке, сохраняет свой уровень: `2` для `card`, `data`, `portway`, `environment`, `season`, `portal` и `talk open`, `0` для `intro`, `team`, `round`, `game`, `sneak`, `talk` и `weight own` (это обычный `/rdplserver weight`, показывающий ваш собственный вес), настройка захватов `commandLevel` для `claim`, `unclaim` и `claims`, а `3` для всех остальных. `goto` и `game` сохраняют свои `gotoLevel` и `gameLevels`. Автодополнение по Tab предлагает только те части, которые отправитель может запустить |

## Слой управления

*управление*

Всё, что останавливает или меняет генерацию, разбито на группы, и у каждой группы есть один ключ в категории конфига `control` с тремя значениями:

| Значение  | Что означает                                          |
| --------- | ----------------------------------------------------- |
| `default` | Решает пак. Пропущенное берётся из значений мода      |
| `global`  | Настройки пака игнорируются, действуют значения мода  |
| `off`     | Группа выключена целиком, и никакой пак её не включит |

Группы: `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` и `server`.

Настройки разрешаются в порядке **биом → шаблон мира → по умолчанию**. Конфиг решает только, кто побеждает; сами настройки кладутся в блок `settings` шаблона мира. Старые версии тоже читают их из конфига: значение, оставленное там, игнорируется, поэтому перенесите его в шаблон мира:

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

При управлении группой в положении `default` они побеждают, при `global` игнорируются и действуют значения мода по умолчанию, а при `off` вся группа не делает ничего, что бы ни говорил любой пак.

[Содержание](../../HOWTO.md#русский) · [← Назад](08-game-modes.md) · [Далее →](09-control-2.md)
