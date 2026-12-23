[Содержание](../../HOWTO.md#русский) · [← Назад](08-game-modes.md) · [Далее →](09-control-2.md)

# Управление

## Скрипты

Скрипт запускается, только когда JSON пака его называет. Используйте `scriptFile` для файла `.js` в паке или `script` для JavaScript, написанного прямо в JSON. Файл `.js`, который ни один JSON не называет, никогда не запускается.

Скрипты пишутся на JavaScript уровня ES6. RDPL выполняет их в интерпретируемом режиме на движке Rhino, встроенном в мод.

Раздел начинается с разбора одного работающего скрипта. Далее идёт справочник: события, объект `rdpl`, значения, которые получает скрипт, какой JavaScript работает и куда попадают ошибки.

### Включение скриптов

Пак, в котором есть файл `scripts/events/*.json` с правильной записью, запускает свои скрипты, как только загрузился, а `/rdplserver reload` загружает их заново.

Ни один параметр конфига не выключает скрипты событий, скрипты предметов или `rdpl`, и лог никогда не пишет, что скрипт пропущен из-за того, что скрипты выключены.

Скрипты реестров — единственное исключение. Они запускаются, пока загружается игра, поэтому им нужно, чтобы в категории `content` был включён `load` (по умолчанию включён) и выключен `vanillaClients` (по умолчанию выключен). Если что-то из этого изменено, скрипты реестров не запускаются, и ни одна строка об этом не появляется. При включённом `load` и выключенном `vanillaClients` запись, реестр которой не предоставляет ни один мод, пишется в лог как `no mod provides the registry '<name>', ignoring it`.

Установленный, но ничего не делающий скрипт поэтому никогда не выключается: проверьте JSON пака и лог (см. [Куда попадают ошибки](#куда-попадают-ошибки)).

### Ваш первый скрипт

Этот пак показывает, что лежало в сундуке. Когда игрок ломает сундук, панель действий показывает, сколько золотых слитков было внутри. Пак — это zip в `rdploader/` со следующей структурой:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` — обычный:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` называет событие, фильтрует его до сундуков и указывает на файл скрипта:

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

Скрипт получает `pos` (позицию сломанного блока) и `rdpl`, потому что `block_break` их передаёт, как перечислено в таблице видов событий. `rdpl.world.scanAt` считает золотые слитки в контейнере на этой позиции, а `rdpl.actionbar` показывает текст игроку, который сломал блок.

Чтобы попробовать:

1. Положите zip в `rdploader/` и запустите мир или выполните `/rdplserver reload` в уже запущенном мире.
2. Поставьте сундук, положите в него несколько золотых слитков и сломайте его.
3. На панели действий появится `Chest held 3 gold ingots, item handler: true` с вашим количеством.

Если ничего не происходит, откройте `logs/rdpl.log` в папке игры. Запись с опечаткой в ключе, неизвестным событием или `scriptFile`, который не начинается с `scripts/` и не оканчивается на `.js`, туда пишется с именем файла, а сама запись пропускается. Скрипт, который падает, пишется как `Script shrine:scripts/chest_broken.js failed: ...` с номером строки.

### Ещё примеры

Все они лежат в паке RDPLExampleScripts под `data/shrine/`, кроме последних двух.

Встроенный `script` оставляет короткий скрипт прямо в JSON, без файла `.js`. Решает последнее значение скрипта: если оно — текст `'cancel'`, событие отменяется. Эта запись отменяет удар по овце, когда игрок держит палку, и ставит палку на перезарядку на две секунды:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Сохранённые данные через `rdpl.data()` позволяют скрипту помнить между запусками, так как каждый запуск начинается с новых переменных. `scripts/login.js`, который запускает запись `player_login`, считает визиты игрока:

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

`rdpl.memory()` — ещё одно хранилище между запусками, общее для всех скриптов. Оно возвращает одну карту на весь сервер, и каждый скрипт читает и пишет её через `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` и `keys()`. В отличие от `rdpl.data()`, она хранит значение как есть, в том числе функцию, так что один скрипт может сохранить вспомогательную функцию, а другой — вызвать её. На диск она не пишется: `/rdplserver reload` и остановка сервера очищают её, поэтому скрипт, не найдя нужный ключ, должен задать его заново.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

Если пак должен лишь выдавать предметы при входе, событие не нужно. Файл в `starting_items/` выдаёт свои предметы, когда игрок заходит в игру:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Ключ               | Тип     | По умолчанию | Что значит                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------ | ------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | boolean | `false`      | `true`: инвентарь игрока очищается до выдачи предметов                                                                                                                                                                                                                                                                                                                             |
| `items`            | список  | нет          | Стопки для выдачи. У каждой записи есть `item` (например, `minecraft:bread`, с дополнительными данными, как в других местах), `count` от 1 и выше, по умолчанию 1, и необязательный `slot`: число от 0 до 40 или `head`, `chest`, `legs`, `feet` или `offhand`. Занятый слот переходит к обычной выдаче, а неверное значение пишет ошибку в лог и использует первый свободный слот |
| `once`             | boolean | `true`       | `true`: каждый игрок получает предметы один раз, при первом входе после появления файла. `false`: предметы выдаются при каждом входе                                                                                                                                                                                                                                               |

Флаг `once` хранится для каждого игрока под именем пака и файла, так что файл, добавленный позже, выдаёт предметы тем игрокам, которые уже заходили. То, что не влезает в инвентарь, выпадает игроку под ноги. Запись без предмета или с неизвестным предметом пишется в лог вместе с именем файла и записью и пропускается.

`rdpl.schedule` запускает функцию позже. `scripts/altar_placed.js` запускается, когда игрок ставит золотой блок в верхнем мире, использует данные мира, данные игрока и данные команды, призывает овцу и через пять секунд показывает второе сообщение на панели действий:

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

Скрипт `loot_drop` меняет, что выпадает из моба, через `drops`. Этот убирает гнилую плоть из дропа зомби и добавляет изумруд:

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

Скрипт `loot_roll` работает с результатом любой таблицы добычи, а не только моба. В этом примере скрипт `data/shrine/scripts/vault_roll.js` добавляет изумруд при каждом броске таблицы сундука из пака, `data/shrine/loot_tables/chests/vault.json`:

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

Цикл идёт на убыль, чтобы удаление стопки не сдвигало те, которые ещё предстоит проверить.

Скрипт реестра добавляет предмет, пока загружается игра. Его запись лежит в `scripts/registries/`, а не в `scripts/events/`:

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

Имя должно быть в собственном пространстве имён пака, здесь `shrine`. Предмету всё ещё нужны модель, текстура и запись языка, чтобы он выглядел правильно в игре.

### Какой JavaScript работает

Движок — Rhino, выставленный на уровень языка ES6 и работающий в интерпретируемом режиме. Работают:

- `var`, `let` и `const`, при этом `let` и `const` ограничены своим блоком
- стрелочные функции, параметры по умолчанию, а также spread и rest `...`
- шаблонные строки, например `` `Visit ${visits}` ``
- деструктуризация массивов и объектов в объявлениях и в параметрах
- `for...of`, генераторы с `function*` и `Symbol`
- `Map`, `Set`, `WeakMap` и `WeakSet`
- `JSON.parse` и `JSON.stringify`, а также `Math`, включая оператор `**`
- `??`, `??=` и `?.`
- строковые методы вроде `includes`, `startsWith`, `repeat` и `at`, методы массивов вроде `includes`, `at` и `flatMap`, а также `Object.assign` и `Object.fromEntries`

Не работают:

- `class`. Это зарезервированное слово, которое парсер отвергает, поэтому скрипт с ним не компилируется. Используйте функцию и объект.
- `async` и `await`, а также `import` и `export`.
- `Packages` в любом скрипте. Вместо него используйте `java(className)` (см. [Что может достать скрипт](#что-может-достать-скрипт)).
- Имена из браузера и Node, такие как `console`, `setTimeout` и `require`. Скрипту их не дают. Для ожидания используйте `rdpl.schedule` вместо `setTimeout`.

Каждый запуск начинается с нового набора переменных: `var`, заданная в одном запуске, в следующем пропадает. Всё, что должно сохраниться, держите в `rdpl.data()`.

Запуск останавливается примерно через 50 мс (см. [Ограничения](#ограничения)), а стек вызовов глубже 200 завершается ошибкой.

### Значения, которые получает скрипт

Каждое событие передаёт скрипту свои значения (см. таблицу видов событий). Это объекты самой игры, поэтому скрипт вызывает Mojang-имена методов, например `pos.getX()` и `player.getScoreboardName()`. RDPL сопоставляет эти имена с обфусцированными членами игры.

В таблицах ниже перечислены частые методы, но работает любой метод с Mojang-именем. Исключение — метод, который принимает игровой тип в качестве аргумента, например `DamageSource`: скрипт события не может его вызвать, потому что не может его создать.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (позиция блока):

| Член                                     | Что даёт                           |
| ---------------------------------------- | ---------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Координаты числами                 |
| `above()`, `below()`                     | Позиция на один блок выше или ниже |
| `north()`, `south()`, `east()`, `west()` | Позиция на один блок в стороне     |
| `offset(x, y, z)`                        | Позиция, сдвинутая на столько      |

`state` (состояние блока):

| Член                            | Что даёт                                                             |
| ------------------------------- | -------------------------------------------------------------------- |
| `getBlock()`                    | Блок                                                                 |
| `String(state.getBlock())`      | Id блока внутри `Block{...}`, например `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | Ключ перевода блока, например `block.minecraft.gold_block`           |
| `isAir()`                       | Истина для воздуха                                                   |

`entity` и `player` (игрок — это сущность с дополнительными членами):

| Член                                            | Что даёт                                                                       |
| ----------------------------------------------- | ------------------------------------------------------------------------------ |
| `getName()`                                     | Имя как текстовый компонент; для простого текста вызовите у него `getString()` |
| `getScoreboardName()`                           | Имя игрока простым текстом, то самое, которое используют табло                 |
| `getId()`, `getUUID()`                          | Числовой id и UUID (у него вызовите `toString()`)                              |
| `blockPosition()`                               | Позиция блока, в котором он стоит                                              |
| `getX()`, `getY()`, `getZ()`                    | Его точная позиция числами                                                     |
| `isRemoved()`                                   | Истина, если его удалили                                                       |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Его состояние                                                                  |
| `getHealth()`, `getMaxHealth()`                 | Здоровье живой сущности, моба или игрока                                       |
| `setHealth(value)`                              | Задаёт здоровье живой сущности                                                 |
| `getMainHandItem()`                             | Стопка в основной руке                                                         |
| `level()`                                       | Мир, в котором он находится                                                    |
| `getDisplayName()`                              | Имя, как оно показывается в чате, как текстовый компонент                      |
| `getFoodData().getFoodLevel()` (игрок)          | Уровень голода игрока                                                          |
| `isCreative()` (игрок)                          | Истина в творческом режиме                                                     |
| `giveExperienceLevels(n)` (игрок)               | Выдаёт уровни                                                                  |
| `getTags()`                                     | Теги сущности, в том числе те, что `addStage` ставит игроку                    |

Стопка предметов, например `player.getMainHandItem()` или `drops.stack(0)`, имеет такие методы:

- `getCount()` возвращает количество предметов в стопке.
- `isEmpty()` возвращает истину, когда в стопке нет предмета.
- `getItem().getDescriptionId()` возвращает ключ перевода предмета, например `item.minecraft.rotten_flesh`.
- `getHoverName()` возвращает имя стопки как текстовый компонент.

Простые значения:

| Имя          | В событиях                          | Что это                                                                                                                                                                                                                                             |
| ------------ | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | Сущность, которая нанесла урон, или `null` при падении, огне и подобном. Проверьте перед использованием                                                                                                                                             |
| `damageType` | `entity_hurt`, `loot_drop`          | Текст, id сообщения типа урона, например `player`, `mob`, `fall`, `lava` или `drown`                                                                                                                                                                |
| `amount`     | `entity_hurt`                       | Урон числом                                                                                                                                                                                                                                         |
| `from`, `to` | `dimension_change`, `entity_travel` | Названия измерений, например `minecraft:overworld` и `minecraft:the_nether`                                                                                                                                                                         |
| `tick`       | `server_tick`, `entity_tick`        | Игровое время; для `server_tick` это время верхнего мира                                                                                                                                                                                            |
| `event`      | `mod_event`                         | Объект события класса, названного в `class`; его читаемые методы работают                                                                                                                                                                           |
| `drops`      | `loot_drop`, `loot_roll`            | Список дропа, см. ниже таблицы видов событий                                                                                                                                                                                                        |
| `hurt`       | `entity_hurt`                       | Объект урона. `hurt.getAmount()` — это урон, а `hurt.setAmount(value)` заменяет его числом не меньше нуля. Оба значения — урон до брони, так что броня и зачарования всё равно уменьшают то, что сущность в итоге получит; ноль отменяет урон удара |
| `swept`      | `map_reset`                         | Число сущностей, которые удалил сброс                                                                                                                                                                                                               |
| `dimension`  | `entity_tick`                       | Id измерения, в котором находится сущность, например `minecraft:overworld`                                                                                                                                                                          |
| `shooter`    | `projectile_hit`                    | Сущность, которая выпустила снаряд, или `null`, если её нет                                                                                                                                                                                         |
| `target`     | `projectile_hit`                    | Сущность, в которую попал снаряд, или `null`, если он попал в блок                                                                                                                                                                                  |
| `hit`        | `projectile_hit`                    | `"entity"` или `"block"`: во что попал снаряд                                                                                                                                                                                                       |
| `facing`     | `block_interact`, скрипты предметов | Грань текстом: `down`, `up`, `north`, `south`, `west` или `east`                                                                                                                                                                                    |
| `table`      | `loot_roll`                         | Id таблицы добычи, которая бросалась, например `minecraft:chests/simple_dungeon`                                                                                                                                                                    |
| `targetType` | `loot_roll`                         | Для чего таблица, берётся из начала её пути, см. ниже                                                                                                                                                                                               |
| `board`      | `board_move`, `board_end`           | Имя доски, как его задала `game board start`                                                                                                                                                                                                        |
| `game`       | `board_move`, `board_end`           | Имя файла игры, например `chess`                                                                                                                                                                                                                    |
| `side`       | `board_move`                        | Имя стороны, которая сделала ход                                                                                                                                                                                                                    |
| `piece`      | `board_move`                        | Имя фигуры, которая сделала ход                                                                                                                                                                                                                     |
| `winner`     | `board_end`                         | Имя выигравшей стороны или `draw`                                                                                                                                                                                                                   |
| `reason`     | `board_end`                         | Как закончилась игра, например `checkmate`, `resign` или `time`                                                                                                                                                                                     |
| `card`       | `card_show`                         | Ключ правила карты                                                                                                                                                                                                                                  |

`rdpl.level` — это серверный мир. `rdpl.level.getBlockState(pos)` даёт состояние блока, а `rdpl.level.getGameTime()` — игровое время.

### Куда попадают ошибки

Каждое сообщение скрипта пишется в `logs/rdpl.log` в папке игры. Упавший скрипт никогда не роняет игру и не останавливает другие скрипты. Имена в строках — `<namespace>:<path>` для файла, например `shrine:scripts/chest_broken.js`, и `<entry file id>#<number>` для встроенного скрипта.

| Случай                                                 | Строка                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Файл назван, но его нет                                | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Ошибка компиляции (опечатка, `class`)                  | `Script <name> did not compile: <message>`; скрипт пропускается до следующей перезагрузки                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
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
| Запланированная функция падает                         | `Script scheduled function took longer than 50 ms, stopped` или `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Скрипт `when` падает или превышает время               | `Entry <id> is held back: its when script <name> failed` для правил рецептов, или `The when script <name> failed, so the entry it gates is held back` для карточек, зон и событий. Запись пропускается, а остальной пак работает                                                                                                                                                                                                                                                                                                                                      |
| Запись не загружается                                  | `<file id>: <reason>, ignoring it`, с причинами, перечисленными в таблицах событий и реестров                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Слишком много запланированных функций                  | `Script scheduler: too many scheduled script functions, dropped`, один раз; после этого `rdpl.schedule` отбрасывает дальнейшие функции без строки, до перезагрузки                                                                                                                                                                                                                                                                                                                                                                                                    |
| У одного скрипта слишком много запланированных функций | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, пишется один раз на скрипт, пока очередь не опустеет. `N` — это `maxScheduledPerScript`, а дальнейшие функции отбрасываются без строки в логе                                                                                                                                                                                                                                                                                                                                            |
| Превышен бюджет тика                                   | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, пишется один раз за тик. `N` — это `tickBudgetMs`. Запуск скрипта, который начался бы после этого, пропускается до следующего тика, а наступившие запланированные функции ждут в очереди                                                                                                                                                                                                                                                                                              |
| Превышен `errorLogLimit`                               | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, один раз на скрипт, на первой ошибке после `N`. `N` — это `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                               |

Скрипт, который не скомпилировался, остаётся сбойным до `/rdplserver reload`: исправьте файл и перезагрузите.

`Packages` в скрипте не считается отказом. Такого имени там нет, поэтому в логе появляется `Script <name> failed:` с ошибкой ReferenceError.

### События скриптов

`data/<namespace>/scripts/events/*.json`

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
| `bus`         | только для `mod_event`           | текст                                                 | `forge`                                     | Шина событий, на которой публикуется класс. На этой версии принимается только `forge`                                                                                                                                                                                                                                                                                                               |
| `subclasses`  | только для `mod_event`           | bool                                                  | `false`                                     | `true` также запускает запись для каждого класса события, который наследует `class`                                                                                                                                                                                                                                                                                                                 |
| `hook`        | только для `mod_event`           | объект                                                | нет                                         | Слушает через метод другого мода вместо события Forge. Занимает место `class`; см. Хуки вне шины загрузчика ниже                                                                                                                                                                                                                                                                                    |
| `when`        | нет                              | объект                                                | нет                                         | Условия, которым должен отвечать каждый файл, как `when` в диалоге: `advancement`, `dimension`, `scoreAtLeast` с `objective`, `team`, `data`, `gate` и остальные. Проверяется для игрока события; у события без игрока `when` никогда не проходит                                                                                                                                                   |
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

| Ключ          | Значение                                                             | Совпадает с                                                                                                                       |
| ------------- | -------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id измерения или список таких id                                     | Измерение, в котором происходит событие                                                                                           |
| `block`       | id блока или форма с `#`                                             | Блок, который поставили или сломали                                                                                               |
| `detector`    | имя детектора или список таких имён                                  | Имя `detector` блока, который изменился                                                                                           |
| `entity`      | id сущности                                                          | Сущность, о которой событие                                                                                                       |
| `item`        | id предмета или форма с `#`                                          | Предмет в основной руке игрока, атакующего или ставящего блок, см. ниже                                                           |
| `biomes`      | имя биома или список таких                                           | Биом в позиции события, названный так же, как в `biomes` правила карт                                                             |
| `raid`        | id рейда или список таких                                            | Рейд, о котором событие, для `raid_start`, `raid_wave` и `raid_end`. Имя без пространства имён берёт пространство имён файла пака |
| `caveRegions` | ключ пещерного региона или список таких                              | Пещерный регион в позиции события. Ключ без пространства имён берёт пространство имён файла пака                                  |
| `rank`        | ключ ранга или список таких                                          | Ранг, который несёт сущность события, см. ниже. Ключ без пространства имён берёт пространство имён файла пака                     |
| `gate`        | имя ворот или список таких                                           | Ворота, о которых событие, для событий `gate_`                                                                                    |
| `portal`      | имя портала или список таких                                         | Портал, о котором событие, для `portal_lit` и `portal_travel`                                                                     |
| `portway`     | имя портвея или список таких                                         | Портвей, о котором событие, для событий `portway_`                                                                                |
| `container`   | имя контейнера или список таких                                      | Контейнер пака, о котором событие, для `container_open` и `container_close`                                                       |
| `game`        | имя файла игры или список таких                                      | Игра, о которой событие, для `board_move` и `board_end`, названная так же, как файл игры, например `chess`                        |
| `command`     | имя команды                                                          | Имя команды, для `command_run`                                                                                                    |
| `advancement` | id достижения                                                        | id достижения, для `advancement`                                                                                                  |
| `button`      | `left` или `right`                                                   | Кнопка мыши, для `block_click`                                                                                                    |
| `keybind`     | id клавиатурной привязки, например `mypack:board`                    | Нажатая клавиатурная привязка, для `key_press`. См. [Файлы клавиатурных привязок](#файлы-клавиатурных-привязок)                   |
| `stage`       | имя стадии или список                                                | Стадия, которая изменилась, для `stage_change`                                                                                    |
| `change`      | `added` или `removed`                                                | Добавлена стадия или снята, для `stage_change`                                                                                    |
| `food`        | `true`                                                               | Предмет — любая еда. Работает везде, где работает `item`                                                                          |
| `kinds`       | `living`, `projectile`, `arrow` или `nonliving`, или список из них   | Вид сущности, только для `entity_spawn`. Без него совпадает только `living`, а мобы пака считаются living                         |
| `team`        | имя команды или список из них                                        | Команда игрока или сущности, о которой идёт событие                                                                               |
| `claim`       | имя игрока или команды, или список из них                            | Владелец claim в позиции события                                                                                                  |
| `structure`   | имя структуры или список из них                                      | Структура в позиции события                                                                                                       |
| `season`      | имя сезона или список из них                                         | Текущий сезон                                                                                                                     |
| `network`     | имя сети или список из них                                           | Сеть для `portway_refused` и `portway_arrive`                                                                                     |
| `table`       | ID таблицы добычи или список из них                                  | Таблица добычи для `loot_roll`                                                                                                    |
| `targetType`  | `chest`, `block`, `entity`, `fishing` или `other`, или список из них | Вид таблицы добычи для `loot_roll`                                                                                                |
| `zone`        | имя зоны или список из них                                           | Зона для `zone_denied`                                                                                                            |
| `lock`        | имя замка или список из них                                          | Замок предмета для `item_lock_hit`                                                                                                |
| `group`       | имя группы или список из них                                         | Группа ходов, для `turn_start` и `turn_end`                                                                                       |
| `data`        | ключ данных или список из них                                        | Данные, которые изменились, для `data_change`                                                                                     |

Событие без блока никогда не совпадает с фильтром `block`. Запись `entity_hurt`, `entity_spawn`, `entity_despawn` или `player_login` с ключом `block`, таким образом, никогда не запускается.

Фильтр `item` проверяет эти руки:

- основная рука атакующего в `entity_hurt` и `loot_drop`; атакующим может быть моб
- основная рука игрока в `block_break`, `player_login`, `block_harvest` и `weight_tier`
- рука, которой игрок поставил блок, в `block_place`; если ставящий не игрок, то основная рука ставящего
- стопка, о которой событие, в `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` и `trade`: та, что использована, скрафчена, поднята, выброшена или получена в сделке

Каждое событие получает `pos`, `entity`, `player` и `item` помимо значений ниже, поэтому скрипту никогда не нужно знать, для какого события он запускается. `pos` — позиция события (начало мира для `server_tick` и `map_reset`). `entity` — сущность, о которой событие, или `null`. `player` — эта сущность, если это игрок, иначе игрок, стоящий за событием, например атакующий или убийца, либо `null`. `item` — стопка, которую проверяет фильтр `item`; она пуста, когда её нет. Значения ниже — это то, что событие добавляет или называет само. `mod_event` получает те же четыре значения из своего события.

Виды событий:

| Событие              | Когда срабатывает                                                                                                                                                                                                                                                       | Что получает скрипт                                                                                                                                               | `"cancel"` работает                  |
| -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------ |
| `block_place`        | Блок ставится                                                                                                                                                                                                                                                           | `rdpl`, `pos`, `state`, `entity` (кто ставит)                                                                                                                     | Да                                   |
| `block_break`        | Игрок ломает блок                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`                                                                                                                                  | Да                                   |
| `entity_hurt`        | Любая живая сущность, включая игроков, вот-вот получит урон; не та, которая неуязвима к нему, уже мертва или огнестойка к урону от огня                                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType`, `amount`, `hurt`                                                                                                      | Да                                   |
| `entity_spawn`       | Моб впервые входит в мир (не игроки)                                                                                                                                                                                                                                    | `rdpl`, `entity`                                                                                                                                                  | Да, и сущность не появляется         |
| `entity_despawn`     | Моб исчезает или таймерное удаление варианта сущности её убирает                                                                                                                                                                                                        | `rdpl`, `entity`                                                                                                                                                  | Да                                   |
| `entity_tick`        | Каждые `every` тиков (20) для каждой загруженной сущности, которая не игрок. Фильтры: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                    | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                      | Нет                                  |
| `projectile_hit`     | Стрела, огненный шар или брошенный предмет попадает в сущность или блок. `entity` — это снаряд, поэтому фильтр `entity` называет его, например `minecraft:arrow`. Фильтры: `entity`, `dimension`, `biomes`                                                              | `rdpl`, `entity` (снаряд), `shooter`, `target`, `hit` (`"entity"` или `"block"`), `pos`, `player` (когда снаряд выпустил игрок)                                   | Да, и попадание останавливается      |
| `player_login`       | Игрок заходит                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
| `player_tick`        | Каждые `every` тиков, для каждого игрока, после тика                                                                                                                                                                                                                    | `rdpl`, `player`, `pos`                                                                                                                                           | Нет                                  |
| `server_tick`        | Каждые `every` тиков, один раз, после тика                                                                                                                                                                                                                              | `rdpl` (верхний мир), `tick` (игровое время)                                                                                                                      | Нет                                  |
| `dimension_change`   | Игрок прибыл в другое измерение                                                                                                                                                                                                                                         | `rdpl`, `player`, `from`, `to` (названия измерений, например `minecraft:the_nether`)                                                                              | Нет                                  |
| `loot_drop`          | Моб умер, и его дроп вот-вот появится (`"cancel"` очищает их)                                                                                                                                                                                                           | `rdpl`, `entity`, `attacker`, `damageType` (id сообщения типа урона), `drops`                                                                                     | Да                                   |
| `loot_roll`          | Таблица добычи бросается, и её дроп вот-вот появится: для сундука, блока, моба, улова, подарка, бартера или раскопки. `"cancel"` очищает дроп                                                                                                                           | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                 | Да, и очищает дроп                   |
| `entity_travel`      | Сущность вот-вот уйдёт в другое измерение                                                                                                                                                                                                                               | `rdpl`, `entity`, `from`, `to` (названия измерений, например `minecraft:the_nether`)                                                                              | Да, и сущность остаётся на месте     |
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
| `key_press`          | Игрок нажимает клавиатурную привязку пака, после того как её `runs` запущен. `cooldown` привязки действует первым, так что нажатие внутри него ничего не запускает. См. [Файлы клавиатурных привязок](#файлы-клавиатурных-привязок)                                     | `rdpl`, `player`, `keybind` (id клавиатурной привязки)                                                                                                            | Нет                                  |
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
| `sleep_start`        | Игрок пытается использовать кровать до собственных проверок игры, поэтому событие срабатывает и тогда, когда игра затем отказывает в сне                                                                                                                                | `rdpl`, `player`                                                                                                                                                  | Нет                                  |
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

Скрипт, чьё итоговое значение — строка `"cancel"`, отменяет событие везде, где таблица говорит, что `"cancel"` работает. `item_consume` и `item_pickup` — исключение: каждое срабатывает дважды, различаясь по `phase`. Запись с `cancel` или `denyCancels` запускается на `start` или `before`, любая другая запись — на `finish` или `after`, поэтому скрипт, который только возвращает `"cancel"`, эти два события не отменяет. Событие, которое уже отменило правило зоны или другой мод, до скрипта не доходит. `entity_despawn` не срабатывает при убийстве, выгрузке чанка или `/kill`, а также когда Peaceful убирает моба.

Каждое событие, у которого есть фильтры, читает `dimension`, `biomes`, `caveRegions`, `structure`, `season` и `claim`, а также `team` и `rank`, когда в событии может участвовать игрок или сущность. Есть два исключения:

- `level_tick`, `environment_change` и `season_change` читают только `dimension` и `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` и события `pack:` не читают ничего.

Новые виды читают только некоторые ключи фильтра:

- `player_tick`, `dimension_change`, `chat` и `inventory_change` читают `dimension`, `item`, `biomes` и `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join` и `craft_denied` читают `dimension`, `entity`, `item`, `rank`, `biomes` и `caveRegions`.
- `gate_spent` читает `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` и `gate`. `zone_denied` читает то же с `zone`, `item_lock_hit` с `lock`, `data_change` с `data`, а `portway_refused` и `portway_arrive` с `portway` и `network`.
- `turn_start` и `turn_end` читают `dimension` и `group`; `season_change` читает `dimension` и `season`.
- `loot_roll` читает `dimension`, `entity`, `table` и `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` и `entity_despawn` читают все ключи.
- `block_click` читает `dimension`, `block`, `item`, `biomes`, `caveRegions` и `button`.
- `block_random_tick`, `block_fall_start` и `block_fall_end` читают `dimension`, `block`, `biomes` и `caveRegions`; `block_pick` читает `dimension`, `block`, `item` и `biomes`.
- `bell_ring` читает `dimension` и `block`.
- `entity_tick` и `explosion` читают `dimension`, `entity`, `biomes` и `caveRegions`; `projectile_hit` читает `dimension`, `entity` и `biomes`, где `entity` называет снаряд.
- `structure_place`, `structure_respawn` и `firework_burst` читают `dimension`, `biomes` и `caveRegions`; `environment_change` и `level_tick` читают `dimension`.
- `raid_start`, `raid_wave` и `raid_end` читают `dimension` и `raid`.
- `gate_open`, `gate_unlock` и `gate_refused` читают `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` и `gate`. `portal_lit` и `portal_travel` читают то же с `portal`, `portway_activate` и `portway_travel` с `portway`, а `container_open` с `container`. `container_close` читает только `container`.
- `board_move` и `board_end` читают `dimension` и `game`; `command_run` читает `dimension` и `command`; `advancement` читает `dimension` и `advancement`.
- `mod_event` читает `dimension` и `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` и события скриптов, которые пак называет сам, не читают ключей фильтра.
- `key_press` читает `dimension` и `keybind`.
- `stage_change` читает `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` и `change`.
- `air_click` читает `dimension`, `item`, `biomes` и `caveRegions`.

`rank` принимает ключ определения ранга или список ключей и совпадает, когда сущность, о которой событие, несёт один из этих рангов. Ключ без пространства имён берёт пространство имён файла пака, где стоит фильтр. События, у которых сущность не имеет ранга, никогда не совпадают с фильтром `rank`. `rdpl.rank(entity)` даёт скрипту тот же ключ в виде текста или пустую строку для сущности без ранга.

Если в фильтре есть ключ, который событие не читает, запись пропускается, а лог пишет `the <event> event does not read the filter key '<key>', skipping the entry`.

Заметки о ключах фильтра и времени:

- `entity` принимает id сущностей, виды `#monster`, `#creature`, `#ambient` и `#water_creature`, а также теги типов сущностей с пространством имён, например `#minecraft:skeletons`.
- В `loot_drop` `entity` — это моб, который умер, а `item` — то, что держит его убийца. В `entity_travel` `entity` — путешественник.
- `loot_roll` срабатывает один раз на каждый бросок таблицы добычи, после того как дропы отключённых предметов и записи, которые убирает удаление добычи, уже убраны. Он срабатывает для каждой таблицы, которую бросает общий вызов таблиц добычи игры, включая таблицу смерти моба, так что смерть моба запускает и `loot_drop`, и `loot_roll`. `entity` — моб, которому принадлежит таблица, и он пуст для сундука. `player` — игрок, который убил моба или открыл сундук, и он пуст, когда никакой игрок не вызвал бросок. `pos` — позиция моба, иначе игрока, иначе начало мира.
- `table` и `targetType` принимают одно значение или список. `table` совпадает с полным id (`shrine:chests/vault`) или с id без пространства имён (`chests/vault`).
- Скрипт `loot_roll` не срабатывает повторно на бросок, который вызвали его собственные команды.
- `player_tick` и `server_tick` запускаются каждые 20 тиков, если `every` не говорит иначе.
- Отменённый `projectile_hit` оставляет снаряд лететь дальше: он не удаляется, не наносит урона и не застревает. Запись срабатывает один раз для каждой сущности или блока, через которые проходит снаряд, а последующие тики внутри той же цели отменяются без повторного срабатывания. Толстая стена запускает её один раз за каждый блок, который пересекает снаряд.
- `server_tick` запускается один раз для всего сервера, по часам верхнего мира, и не имеет игрока.
- `detector_change` срабатывает в конце тика мира, после того как состояние `powered` блока изменилось. `state` — это состояние детектора после переключения, а `powered` — новое значение. У него нет игрока, и отменить его нельзя, поэтому карточка или диалог в `runs` требуют `runsFor` со значением `everyone`, `dimension` или `claim`. Детектор, поставленный рядом с питанием, не срабатывает на то питание, которое у него уже было.

Скрипт нового вида (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`), который падает или выходит за лимит времени, отключается до следующей перезагрузки, а лог говорит: `Script <name> is turned off until the next reload`. Скрипты старых видов продолжают работать.

В скрипте `loot_drop` `drops` — это список того, что выпадет из моба:

- `drops.size()` возвращает количество стопок.
- `drops.stack(index)` возвращает стопку предметов по индексу.
- `drops.remove(index)` удаляет стопку по индексу.
- `drops.clear()` удаляет все стопки.
- `drops.add(item, count)` добавляет стопку, которая появится там, где умер моб.

Скрипт может добавить не больше 32 стопок за одну смерть. При большем количестве выбрасывается ошибка с текстом `A loot_drop script can add at most 32 stacks`. Неизвестный предмет или количество меньше 1 выбрасывают ошибку с текстом `Unknown item`. Обе ошибки останавливают скрипт, как любая другая ошибка скрипта.

`drops` в `loot_roll` — это список, который бросила таблица, и у него те же методы. Ограничение в 32 стопки действует на каждый бросок, а ошибка звучит так: `A loot_roll script can add at most 32 stacks`.

`targetType` — это `chest`, `block`, `entity`, `fishing`, `gift`, `barter` или `archaeology`, взятое из начала пути бросаемой таблицы. Таблица с любым другим путём получает тип `other`.

`mod_event` позволяет скрипту слушать событие другого мода или одно из событий самой игры по имени его класса. Укажите полное имя класса в `class`. RDPL пишет в лог и игнорирует запись в таких случаях:

- `class` не указан: `a mod_event needs a class`
- такого класса нет: `the class <name> was not found`
- класс не является событием Forge, за которым можно следить: `the class <name> is not a Forge event`
- `bus` указывает неизвестную шину: `the bus <bus> is not known, use one of forge, ignoring it`
- класс абстрактный, а `subclasses` не `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`

Каждое событие, которое может слушать скрипт, публикуется на шине `forge`. Класс, публикуемый на шине модов (тот, что реализует `IModBusEvent`, например `ModConfigEvent$Loading`), срабатывает во время загрузки игры, до чтения паков, поэтому лог предупреждает: `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Каждая сохранённая запись пишет в лог строку `mod_event hears <name> on the forge bus`, так что по логу видно, что слушает каждая запись.

Учитывается только точный класс, если `subclasses` не `true`. Если `true`, скрипт запускается и для события любого класса, который наследует `class`, а строка в логе заканчивается на `, and every event that extends it`.

Скрипт выполняется только в потоке сервера. Он работает в мире сущности или мире события, а если ни того, ни другого нет, то в верхнем мире. Если сам скрипт вызывает событие того же класса, оно скрипт повторно не запускает.

Скрипт получает `rdpl`, `event` (объект события) и `player` (игрока, которого касается событие, или `null`). `every` и остальные ключи работают так же, как для любого события. Результат `"cancel"` отменяет событие, когда его можно отменить.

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

Когда мод вызывает слушатель в потоке сервера, скрипт запускается сразу. Вызов из главного потока клиента отбрасывается. Вызов из любого другого потока при работающем сервере встаёт в очередь (до 256 вызовов), которую обрабатывает следующий тик сервера, а мод сразу получает нулевое значение. Когда очередь заполнена, новые вызовы отбрасываются. Если сервер не запущен, вызов тоже отбрасывается.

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

В этих строках `<id>` — это пространство имён и файл записи, а `<key>` — класс, поле, если есть, и метод, записанные как `class.field#method`, например `mymod.api.MyBus.INSTANCE#register`.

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

`data/<namespace>/keybinds/*.json` (клиент RDPL)

Имя файла выбирает автор, читается только папка, и несколько файлов складываются. Каждый файл объявляет одну клавишу. Клиент добавляет её на экран управления в группу `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Когда игрок нажимает клавишу, клиент отправляет серверу только id привязки. Сервер тогда запускает `runs` для этого игрока, если он задан, и срабатывает любая запись `key_press` для этой привязки. И то и другое ждёт `cooldown`, который считается в тиках и проверяется на клиенте и на сервере. Клиент может сказать только, какая из объявленных клавиш нажата, поэтому привязке не нужен клиентский скрипт и список допустимых значений.

id привязки — это её пространство имён и имя файла без `.json`, например `mypack:board`. Запись `key_press` называет её ключом фильтра `keybind`.

`command` даёт ванильным клиентам то же действие через команду пака: её запуск делает то же, что нажатие, с тем же `cooldown`, той же функцией и той же записью `key_press`. Команда появляется после `/reload` или перезапуска, не после одного только `/rdplserver reload`.

Привязка клавиши — возможность клиента RDPL, как текстура, поэтому ванильный клиент клавиши не получает. Файл привязки, добавленный или удалённый во время игры, требует перезапуска.

| Ключ       | Обязательно | Значение     | По умолчанию | Что делает                                                                                                                                                                                                                             |
| ---------- | ----------- | ------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | да          | имя клавиши  | нет          | Имя клавиши из ванильной игры, например `key.keyboard.g` или `key.mouse.left`; кнопки мыши тоже работают. Неизвестное имя записывается в лог, и клавиша не регистрируется                                                              |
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

`data/<namespace>/hud/*.json` (клиент RDPL)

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

Части стоят одной строкой слева направо, с небольшим промежутком между ними. `line` не занимает места в строке. `x` и `y` каждой части сдвигают её от её места. `offset` файла сдвигает всю строку от её якоря. Часть, которая не годится, записывается в лог и пропускается, а файл без единой пригодной части записывается в лог и игнорируется.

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
| `screen`   | нет         | `none`, `any` или имя класса экрана | любой        | `none` показывает только при закрытом экране, `any` только при открытом. Имя класса, например `InventoryScreen`, совпадает с этим экраном, без учёта регистра         |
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

`data/<namespace>/scripts/client/*.json` (клиент RDPL)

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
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

| Ключ         | Обязательно                | Значение                                        | По умолчанию | Что делает                                                                                                                                                     |
| ------------ | -------------------------- | ----------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | нет                        | список строк                                    | нет          | Id модов, пространства имён паков или опции `config:`, которые должны быть                                                                                     |
| `event`      | да                         | один из видов выше                              | нет          | Вид события. Неизвестный или отсутствующий вид записывается в лог, и запись игнорируется                                                                       |
| `every`      | нет                        | int, тики, не меньше 1                          | `20`         | Клиентские тики между запусками, только для `client_tick`                                                                                                      |
| `filter`     | нет                        | объект                                          | все          | Ключи фильтра выше                                                                                                                                             |
| `when`       | нет                        | объект                                          | нет          | Условия, которые клиент может проверить. Ключ, который он не может прочитать, отклоняет запись, а лог называет ключ (см. ниже)                                 |
| `show`       | нет                        | список id файлов HUD                            | нет          | Снова показывает эти элементы HUD, например `mypack:mana`                                                                                                      |
| `hide`       | нет                        | список id файлов HUD                            | нет          | Скрывает эти элементы HUD, пока не выполнится `show` с тем же id                                                                                               |
| `sound`      | нет                        | id звукового события                            | нет          | Проигрывает этот звук в категории UI, без позиции. Незарегистрированный id записывается в лог один раз и ничего не проигрывает                                 |
| `volume`     | нет                        | число                                           | `1.0`        | Громкость звука                                                                                                                                                |
| `pitch`      | нет                        | число                                           | `1.0`        | Высота звука                                                                                                                                                   |
| `line`       | `debug_text` обязательно   | текст с `{name}`                                | нет          | Добавляемая строка F3. Допустима только в `debug_text`, и там обязательна                                                                                      |
| `side`       | нет                        | `left` или `right`                              | `left`       | В какую колонку F3 попадает строка. Только для `debug_text`                                                                                                    |
| `color`      | нет                        | шестнадцатеричный цвет                          | `#000000`    | Цвет коробки. Только для `block_highlight`                                                                                                                     |
| `alpha`      | нет                        | число от 0 до 1                                 | `0.4`        | Степень прозрачности коробки. Только для `block_highlight`                                                                                                     |
| `script`     | нет                        | текст                                           | нет          | Встроенный JavaScript для запуска, см. [Клиентские скрипты](#клиентские-скрипты). Не вместе с `scriptFile`                                                     |
| `scriptFile` | нет                        | путь                                            | нет          | Путь под `scripts/` того же пространства имён, оканчивающийся на `.js`                                                                                         |
| `key`        | `key_press` обязательно    | id привязки                                     | нет          | Привязка клавиши, которую слушает запись, например `mypack:board`. Только для `key_press`                                                                      |
| `class`      | `client_event` обязательно | текст                                           | нет          | Полное имя класса события, которое слушать, как в `mod_event`. Только для `client_event`                                                                       |
| `priority`   | нет                        | `highest`, `high`, `normal`, `low` или `lowest` | `low`        | Приоритет, с которым слушается событие. Только для `client_event`                                                                                              |
| `bus`        | нет                        | `forge`                                         | `forge`      | Шина событий, на которой публикуется класс. Принимается только `forge`, любая другая шина записывается в лог, и запись игнорируется. Только для `client_event` |
| `subclasses` | нет                        | логическое                                      | `false`      | `true` также запускает запись для каждого класса события, наследующего `class`. Только для `client_event`                                                      |

Клиент может проверять `biomes`, `dimension`, ключи времени, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, теги стадий, `team`, `notTeam`, `anyTeam` и `dietAtLeast`. Он не может проверять `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, а также `objective` вместе с `scoreAtLeast`, `luckAtLeast` или `luckAtMost`; запись, которая использует такой ключ, пропускается с ошибкой. Такая запись пишется в лог как `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Остальные ключи `when` используются так же, как на сервере. Запись, у которой `when` содержит `script`, тоже отклоняется: `a client event cannot use a when script, ignoring the entry`.

#### Клиентские скрипты

Запись клиентского события с `script` или `scriptFile` запускает его в потоке клиента каждый раз, когда событие срабатывает, после того как проходят `filter` и `when` записи. Скрипт получает клиентский [объект rdpl](#объект-rdpl-клиента), `player` (также `null` там, где это указано) и значения своего вида:

| Вид                                                            | Скрипт также получает                                                                                                                                    | Результат `"cancel"`                                                                 |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------ |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Ничего больше. У `client_start` и `client_logout` нет игрока, поэтому `player` равен `null`                                                              | Пропускает собственные `show`, `hide` и `sound` записи                               |
| `tooltip`                                                      | `item` (стек), `lines` (строки подсказки как список, который скрипт правит на месте), `advanced` (true при нажатых F3+H). `filter.item` выбирает предмет | Ничего                                                                               |
| `screen_open`                                                  | `screen` (простое имя класса нового экрана, например `InventoryScreen`) и `title` (текст заголовка экрана из `getTitle()`, иначе пусто)                  | Экран не открывается, и последующие записи не запускаются                            |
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

`data/<namespace>/scripts/registries/*.json`

Имя файла вы выбираете сами, читается только папка, и несколько файлов складываются. Скрипт реестра добавляет объекты в один из встроенных реестров игры во время её загрузки, чего пак иначе сделать не может. Ему нужно, чтобы в категории `content` были включены `load` и выключен `vanillaClients`, так же как для блоков и предметов.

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

| Ключ         | Обязательно  | Значение    | По умолчанию | Что делает                                                                                                                                     |
| ------------ | ------------ | ----------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | да           | имя реестра | нет          | Реестр, в который добавляется объект, например `minecraft:item` или `minecraft:block`. Добавлять можно только во встроенные реестры самой игры |
| `script`     | одно из двух | текст       | нет          | Встроенный JavaScript для запуска                                                                                                              |
| `scriptFile` | одно из двух | путь        | нет          | Путь под `scripts/` в том же пространстве имён, оканчивающийся на `.js`                                                                        |

Скрипт запускается один раз, когда этот реестр открывается для регистрации, после того как каждый мод зарегистрировал свои объекты. Он получает две вещи:

- `registry` имеет один метод, `register(name, object)`, который добавляет `object` под именем `name`.
- `java(className)` возвращает класс Java по полному имени, чтобы скрипт мог создать объект. Его получает каждый вид скрипта, а не только скрипты реестров. Класс, которого нет, падает с `The class <name> was not found`.

Скрипт не получает `rdpl`, потому что мира ещё не существует.

`register` пишет в лог и пропускает объект, а скрипт продолжает работу, в таких случаях:

- объект не того вида, который хранит реестр: `is not a <type>, not registering it`
- имя не является корректным id: `could not be registered: not a valid name`
- имя не входит в собственное пространство имён пака: `is not in the pack namespace <namespace>, not registering it`
- имя уже занято: `is already registered in <registry>, skipping it`
- сам реестр отклоняет объект: `could not be registered`

Успех пишется в лог как `Script <name> registered <id> in <registry>`.

RDPL пишет запись в лог и игнорирует её в таких случаях:

- нет `registry`: `needs a registry`
- у записи нет скрипта: `needs script or scriptFile`
- скрипты не могут добавлять в этот реестр: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- ни один мод не предоставляет реестр: `no mod provides the registry '<name>', ignoring it`

Скрипт, который падает или выходит за лимит времени, отключается до следующей перезагрузки.

Объект, зарегистрированный таким образом, получает только то, что дал ему скрипт. Блоку или предмету всё ещё нужны свои модель, текстура и записи языка.

### Скрипты в любом определении

Многие определения принимают скрипт рядом со своим ключом функции, и каждый раз это одни и те же четыре ключа скрипта:

- `script`: скрипт как текст, написанный прямо в JSON.
- `scriptFile`: путь к файлу `.js` внутри `scripts/`, например `"scriptFile": "scripts/greet.js"`. Указывайте `script` или `scriptFile`, но не оба.
- `args`: объект значений, которые скрипт читает как `args`. Один скрипт может обслуживать много записей, каждая со своими значениями.
- `include`: список путей к `.js`, которые выполняются первыми, в той же области видимости, поэтому их функции доступны скрипту. Отсутствующий путь один раз пишется в лог как `Script <id> not found`.

Ключи бывают двух форм. В объектной форме ключ, который принимает id функции, принимает также объект с `runs` и ключами скрипта:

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

В плоской форме объект уже содержит свой ключ функции, `runs` (для истечения срока ворот это `function`), а четыре ключа скрипта стоят рядом с ним в том же объекте:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Место                        | Ключи                                    | Форма   |
| ---------------------------- | ---------------------------------------- | ------- |
| Диалог                       | `opens`, `closes`                        | Объект  |
| Рабочий заказ                | `wins`                                   | Объект  |
| Шаблон настроек мира         | `pregenRuns`, `resetRuns`                | Объект  |
| Рейд                         | `starts`, `onWave`, `wins`, `loses`      | Объект  |
| Команда                      | `leadRuns`                               | Объект  |
| Итог настольной игры         | `wins`, `loses`, `draws`                 | Объект  |
| Колода, одна запись на карту | `runs`                                   | Объект  |
| Воздействие                  | `onClear`, и `onEnter` уровня            | Объект  |
| Реакция жидкости             | `function`                               | Объект  |
| Правило зоны                 | `enter`, `leave`                         | Объект  |
| Фейерверк                    | `detonate`                               | Объект  |
| Файл ранга моба              | `runs`                                   | Плоская |
| Файл правила урона           | `runs`                                   | Плоская |
| Файл подмены спавна          | `runs`                                   | Плоская |
| Файл расписания              | `runs`                                   | Плоская |
| Уровень разнообразия еды     | `runs`                                   | Плоская |
| Вход в фазу существа         | `runs` и `leaveRuns`, один скрипт на оба | Плоская |
| Карточка                     | `runs`                                   | Плоская |
| Ответ диалога                | `runs`                                   | Плоская |
| Правило дропа блока          | `runs`                                   | Плоская |
| Запись дропа моба            | `runs`                                   | Плоская |
| Истечение срока ворот        | `function`, внутри `onExpire`            | Плоская |
| Команда пака                 | `runs`                                   | Плоская |

Когда заданы и функция, и скрипт, сначала выполняется функция, затем скрипт. Исключение — карточка, ответ диалога и истечение срока ворот: там сначала запускается скрипт, и если он возвращает `"cancel"`, функция не выполняется.

`when` карточки, ворот, зоны, правила крафта, начала или ответа диалога, дропа блока, дропа моба или лута игрока тоже принимает член `script`, рядом со своими ключами JSON. Скрипт возвращает true или false, и условие выполняется, только если он возвращает true. Для дропа моба `when` проверяет моба, который скрипт видит как `entity`.

Скрипт, который возвращает `"cancel"`, отменяет событие там, где его триггер можно отменить: правило урона (урона не будет), истечение срока ворот (игрок остаётся на весь оставшийся срок), карточка, ответ диалога (отказ, и узел рисуется заново), скрипт дропа блока или моба (дропы сбрасываются) и правило крафта (крафт отклоняется).

Скрипт, который падает, считается отсутствием изменения, поэтому сломанный скрипт не ломает определение вокруг себя. Каждая ошибка пишется в лог с трассировкой стека скрипта, до предела `errorLogLimit`, заданного в конфиге мода; после этого ошибки скриптов не пишутся до следующей перезагрузки. Перезагрузка очищает `memory`, запланированные функции и скомпилированные скрипты вместе.

### Где лежат файлы скриптов

Всё, что относится к скриптам, лежит в папке `scripts/` пака. Записи событий идут в `scripts/events/`. Файл `.js` может лежать где угодно под `scripts/`, а значение `scriptFile` — это его путь внутри папки пространства имён: так `"scriptFile": "scripts/trophy_altar.js"` читает `<namespace>/scripts/trophy_altar.js`.

Так же через `script` или `scriptFile` называют скрипт:

- предмет (см. [Предметы](03-blocks-and-items-1.md#предметы))
- файл переписывания рецептов (см. [Замена рецептов](04-crafting-loot-and-trade.md#замена-рецептов))
- команду пака (см. [Команды](09-control-2.md#команды))

Скрипт предмета запускается на сервере, когда игрок щёлкает предметом правой кнопкой. Он получает `rdpl`, `item` (стопку в этой руке) и `hand` (строку `MAIN_HAND` или `OFF_HAND`). Результат `"cancel"` только пропускает `cooldown` предмета. Само нажатие правой кнопкой не отменяется.

Скрипт команды получает `rdpl`, `sender` (его методы см. в разделе [Команды](09-control-2.md#команды)) и по одной переменной на каждый аргумент.

Записи клиентских скриптов лежат в `scripts/client/`, а их файлы `.js` лежат под `scripts/`, как и остальные, и называются через `scriptFile` так же. Их читает клиент, а не сервер, и они входят в [Клиентские события](#клиентские-события). Файл HUD может также назвать скрипт для части, см. [Скрипты HUD](#скрипты-hud). F3+T перезагружает их: он заново сканирует паки, очищает скомпилированные скрипты, счётчики сбоев, клиентский `memory()` и запланированные функции и читает файлы заново.

### Объект rdpl

Скрипт достаёт игру через `rdpl`. Его члены:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Член                                                 | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | Игрок или `null`, когда у события его нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `level`                                              | Мир                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `runCommand(command)`                                | Выполняет команду от имени игрока, а при его отсутствии у спавна мира, на уровне прав 2. Возвращает true при успехе                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `give(item, count)`                                  | Выдаёт игроку указанное количество предмета                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `actionbar(text)`                                    | Показывает текст на панели действий игрока. Ничего не делает, если игрока нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `cooldown(item, time)`                               | Ставит предмет игроку на перезарядку на указанное время: число тиков или текст вроде `"500ms"` или `"1.5s"` (см. `schedule`). Ничего не делает, когда игрока нет. Неизвестный предмет или время, которое не число и не такой текст, вызывает ошибку скрипта, с игроком или без него                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `card(id, "key=value", ...)`                         | Показывает игроку карточку с её аргументами. Возвращает false для неизвестного id карточки или если игрока нет, иначе true. Аргумент, который не `key=value`, пропускается                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `schedule(time, function)`                           | Запускает функцию через указанное время, но не раньше чем через 1 тик. Время — это число тиков или текст из числа и `ms` или `s`, например `"500ms"` или `"0.3s"`, и число в нём может быть дробным. Текст считается как 20 тиков в секунду и округляется вверх, так что `"3s"` — это 60 тиков, `"500ms"` — 10, `"0.3s"` — 6, а `"1ms"` — 1. Любой другой текст, например `"junk"`, — ошибка скрипта, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, и ничего не планируется. Одновременно могут ждать не больше 1000 функций; лишние отбрасываются. Перезагрузка или остановка сервера очищают очередь. Функция, запланированная событием с игроком, отбрасывается, если к моменту запуска этот игрок оффлайн                                                                  |
| `data()`, `data(player)`, `teamData(name)`           | Сохранённое хранилище с `get`, `set`, `has` и `remove`. Хранит текст, числа, true/false, объекты, массивы, стеки предметов и NBT-составные теги, и записывается в сохранение мира. `get` возвращает объект или массив как новую копию, поэтому измените его и снова вызовите `set`, чтобы сохранить изменение; стек возвращается как стек предмета. `set` вызывает ошибку скрипта, называет ключ и сохраняет старое значение, когда значение содержит функцию или другой Java-объект, объект с ключом `rdpl_type`, объект, который содержит сам себя, вложенность больше 16 уровней или больше 64 КБ после сохранения. Число сохраняется как число, никогда как байт. `data()` — хранилище мира, `data(player)` — игрока, `teamData(name)` — команды. `data()` и `teamData` возвращают `null`, если у мира нет хранилища, а `data(player)` вызывает ошибку скрипта, если игрока нет |
| `stack(item, count)`, `stack(saved)`                 | Создаёт стек предмета из id, например `minecraft:diamond`, и количества, или из сохранённого составного тега стека, например NBT-тега из `data()`. Неизвестный предмет, количество меньше 1 или пустой сохранённый тег вызывают ошибку скрипта. Метаданных у предметов на этой версии нет, поэтому `stack(item, count, meta)` тоже нет: назовите сам предмет, например `minecraft:white_wool`. У стека есть все методы стека предмета                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `clearData(scope)`                                   | Очищает сохранённое хранилище. Область: `"world"`, `"player"` для игрока, для которого выполняется скрипт, или `"team:<name>"`. Любая другая область вызывает ошибку скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `sync(name, value)`                                  | Задаёт синхронизированное значение игроку, а если у события нет игрока — миру. Значение — текст, число или true/false. Возвращает true, если значение задано, и false, если правила его не пропускают, — об этом пишет лог. Любое другое значение вызывает ошибку скрипта                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `syncTo(player, name, value)`                        | То же для другого игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `syncAll(name, value)`                               | То же для мира                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `unsync(name)`                                       | Убирает значение игрока, а если у события нет игрока — мира. Возвращает true, если значение было                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `synced(name)`                                       | Значение, которое даёт чтение: значение самого игрока, затем мира, затем по умолчанию; либо мира и по умолчанию, если у события нет игрока. Ничего, если значение не задано                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Проверяет, добавляет или убирает стадию: стадию GameStages или тег игрока, как выбрал поставщик стадий пака (см. [Настройки пака](02-how-packs-work.md#настройки-пака)). Без игрока `hasStage` возвращает false, а две другие функции ничего не делают. Теги, которые задаёт пак, сохраняются после смерти                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `teamMembers()`                                      | Список только для чтения онлайн-игроков в команде игрока. Пустой без игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `score(objective)`, `setScore(objective, value)`     | Читает или задаёт счёт игрока в цели табло. Без игрока `score` возвращает 0, а `setScore` ничего не делает. `setScore` вызывает ошибку скрипта для неизвестной цели, с игроком или без                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `addScore(objective, points)`                        | Начисляет очки игроку по цели очков из файла `scores` пака, как это делает убийство или карта, так что применяются `individuals`, `teamTotals`, `ends` и измерения правила, а раунд, который достиг счёта, заканчивается. Ничего не делает для цели, которую ни один пак не считает, когда раунд уже окончен или без игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hasAdvancement(id)`                                 | Истина, если у игрока есть достижение                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `rank(entity)`                                       | Ключ ранга моба, который выпал сущности, например `mypack:elite`, или пустая строка, если ранга нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hearts()`                                           | Сердца игрока по правилам сердец, например `10`; `0` без игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `weight(player)`                                     | Вес игрока по правилу весов предметов, как его считает полоса веса. 0, если веса не заданы, или для игрока, которого правило не учитывает, например в творческом режиме, если не задано `creative`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.scan(player, match)`                          | Считает подходящие предметы в инвентаре игрока и в шулкерах в нём. `match` — id предмета, форма `#` или функция, которая получает каждую стопку                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.scanAt(x, y, z, match)`                       | То же, для блока контейнера на этой позиции                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scanAt(who, match)`                           | То же число, но для хранилища предметов сущности. `who` — сама сущность или её UUID текстом. Возвращает 0, если сущность не загружена или у неё нет хранилища                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.capability(x, y, z, type)`                    | Обработчик блока на этой позиции для `"items"`, `"fluids"` или `"energy"`. Сначала спрашивает блок без стороны, затем каждую из шести сторон. `"items"` работает и для любого обычного блока-инвентаря. Возвращает `null`, если чанк не загружен, у блока нет такого обработчика или `type` — что-то другое                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.biome(x, y, z)`                               | Идентификатор биома на позиции, например `minecraft:plains`. Возвращает `null`, если позиция не загружена                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.nearest(kind, x, y, z)`                       | Ближайшая структура этого вида в виде объекта с `x`, `y` и `z`, или `null`. `kind` — имя структуры, которую разместил RDPL, те же имена, что принимает `/rdpl goto`. Команда читает только места, которые RDPL уже записал, поэтому никогда не ищет в мире; ванильные структуры ищутся через `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.dimension()`                                  | Доступный только для чтения вид на свойства измерения мира с полями `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (имена активных окружений) и `season` (имя сезона или `null`). Измерение без определения отдаёт ванильные значения                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environment(dimension)`                             | Имена активных окружений измерения с данным id, например `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `season(dimension)`                                  | Имя текущего сезона измерения с данным id, или `null`, если в нём нет сезонов                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `claimAt(pos)`                                       | Имя владельца claim в этой позиции или пустая строка                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.placeStructure(template, x, y, z)`            | Ставит шаблон структуры на позицию. Возвращает false, если такого шаблона нет                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.summon(id, x, y, z, nbt)`                     | Порождает сущность на позиции с необязательным NBT. Неверный NBT вызывает ошибку скрипта (`Bad entity NBT`). Возвращает false, если сущность не удалось создать. С пустым NBT моб также получает ту же настройку спавна, что и команда `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `run(kind, id, args)`                                | Запускает карточку, диалог, ворота, команду, раунд или зону для игрока. `args` — объект пар `key` и `value`, которые получает карточка; остальные виды его игнорируют. Возвращает false и пишет причину в лог, если в паке нет такого id или нужен игрок, а его нет. Любой другой вид пишет в лог `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`, и ничего не запускается                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `loot(table)`                                        | Бросает таблицу добычи с этим id, например `minecraft:chests/simple_dungeon`, в позиции игрока (без игрока, в точке спавна мира) и возвращает стаки списком                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `def(kind, id)`                                      | Загруженный JSON определения этого вида, например `cards` или `dialogs`, только для чтения. Объект заморожен, поэтому меняйте копию. Возвращает `undefined` и пишет причину в лог для неизвестного вида, отсутствующего или неверного файла, либо когда скрипт не выполняется                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `emit(name, values)`                                 | Запускает событие скрипта `pack:<name>` для записей в `scripts/events`, которые его называют, с `values` как привязками. Возвращает true, если одна из них отменяет событие, иначе false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

#### Объект rdpl клиента

Клиентский скрипт получает более короткий `rdpl`. Серверных членов `data`, `runCommand`, `give`, `summon` и `sync`, а также остальной таблицы выше там нет, и вызов любого из них — ошибка скрипта, которая его называет.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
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

### Что может достать скрипт

Скрипт события, скрипт предмета и запланированная функция получают, помимо `java`, только это:

- объект `rdpl`
- значения, которые передаёт событие (см. таблицу видов событий)
- то, что возвращают методы этих объектов

Каждый скрипт, какого бы вида он ни был, получает `java(className)`. Он возвращает класс с таким полным именем, например `net.minecraft.world.item.Item`, так что скрипт может вызвать его статический метод или создать объект через `new`. Он может загрузить любой класс из classpath игры, без списка разрешённых, и ни один класс не отклоняется, в том числе `java.lang.Runtime` и объекты рефлексии. Если класс ещё не загружен, вызов загружает и инициализирует его. Имя, которое не является классом, падает с `The class <name> was not found`. Класс, которому нужен класс, которого нет на этой стороне, например сервер использует класс, чьи методы называют типы только клиента, падает с `The class <name> cannot be used on this side`, называя недостающий класс, а сервер продолжает работать. `Packages` не существует ни в одном скрипте.

`rdpl.implement(interfaceName, methods)` возвращает Java-объект, который реализует интерфейс с таким полным именем, так что скрипт может передать слушатель Java-классу, который его ожидает. `methods` — это объект, чьи свойства-функции являются методами интерфейса, например `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Вызов объекта запускает подходящую функцию в потоке сервера, с тем же лимитом времени и бюджетом тиков, что и любой запуск скрипта. Аргументы попадают в функцию как значения скрипта, а её результат приводится к типу возврата метода. Метод, которого нет у объекта, запускает метод по умолчанию интерфейса, если он есть, а иначе возвращает нулевое значение своего типа возврата (0, false или null) и пишет одну строку в лог. `equals`, `hashCode` и `toString` действуют на сам объект. Вызов из любого потока, кроме потока сервера, не запускает скрипт, возвращает нулевое значение и пишет одну строку в лог. Ошибка в функции пишется в лог, как любой сбой скрипта, а вызов возвращает нулевое значение.

### Ограничения

- Запуск останавливается через 50 мс, и ошибка в логе называет скрипт. Движок проверяет часы каждые 10000 инструкций, поэтому запуск может немного превысить лимит.
- `try`/`catch` не может продлить запуск за этот предел.
- Ошибки пишутся в лог с путём скрипта в паке. Они никогда не роняют игру.
- `every` и фильтры проверяются до запуска скрипта, что снижает нагрузку.
- Скрипты компилируются один раз и хранятся в кэше до `/rdplserver reload`.
- Клиентский скрипт останавливается через 5 мс на запуск. Для этого нет настройки, и та же проверка времени каждые 10000 инструкций применяется, поэтому он может немного превысить лимит.
- Скрипт, который падает или работает слишком долго три раза подряд, выключается до следующей перезагрузки. Чистый запуск начинает счёт заново, а сбои засчитываются скрипту, так что скрипт `tooltip`, который падает при каждом наведении, выключается после трёх наведений. На сервере `disableOnError` определяет, какие виды так выключаются.
- Клиентский скрипт, который выключен или падает, только записывается в `logs/rdpl.log` папки запуска клиента. Никому в чат не сообщается.
- Сообщение, отправленное через `rdpl.send`, — это не больше 2048 байт JSON под именем не длиннее 96 символов, и сервер принимает одно на игрока за каждые `every` тиков. См. [Сообщения от клиента](#сообщения-от-клиента).

Эти ограничения задаются в категории `scripts` конфига:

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

| Ключ                    | Тип                             | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                             |
| ----------------------- | ------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `disableOnError`        | список видов событий или `none` | пусто        | Виды событий, после которых скрипт выключается до следующей перезагрузки, когда он падает или работает слишком долго. Пустое значение оставляет по умолчанию: каждый вид, кроме `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` и `player_login`. `none` не выключает ни один скрипт. Список заменяет набор по умолчанию |
| `errorLogLimit`         | целое число, `0` — без предела  | `0`          | Сколько ошибок лог записывает для одного скрипта. При достижении предела одна строка сообщает, что скрипт записал столько ошибок, а его последующие ошибки не записываются в лог до следующей перезагрузки                                                                                                                                             |
| `timeLimitMs`           | миллисекунды, не меньше 1       | `50`         | Сколько может длиться один запуск скрипта, прежде чем он будет остановлен                                                                                                                                                                                                                                                                              |
| `tickBudgetMs`          | миллисекунды, `0` — без предела | `0`          | Больше всего, что все скрипты вместе могут занять за один тик сервера. Запуск скрипта, который начался бы после этого, ждёт следующего тика, а созревшие запланированные функции ждут его в очереди                                                                                                                                                    |
| `maxScheduledPerScript` | целое число, `0` — без предела  | `0`          | Сколько запланированных функций один скрипт может держать в ожидании одновременно. Лишние отбрасываются                                                                                                                                                                                                                                                |
| `respectClaims`         | `true` или `false`              | `false`      | `true`: `placeStructure`, `summon`, а также позиционная форма `capability` и `scanAt` отказываются работать в месте внутри привата, где игроку скрипта строить нельзя. Без игрока отказывает любой приват. `false`: приваты не учитываются                                                                                                             |
| `stopOnCancel`          | `true` или `false`              | `true`       | `true`: запись `mod_event` или хука останавливает своё событие на первой отмене. `false`: остальные её записи всё равно выполняются. Каждое другое событие всегда останавливается на первой отмене                                                                                                                                                     |

## Слой управления

*управление*

Всё, что останавливает или меняет генерацию, разбито на группы, и у каждой группы есть один ключ в категории конфига `control` с тремя значениями:

| Значение  | Что означает                                          |
| --------- | ----------------------------------------------------- |
| `default` | Решает пак. Пропущенное берётся из значений мода      |
| `global`  | Настройки пака игнорируются, действуют значения мода  |
| `off`     | Группа выключена целиком, и никакой пак её не включит |

Группы: `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` и `server`.

Настройки разрешаются в порядке **секция биома → шаблон мира → по умолчанию**. Конфиг решает только, кто побеждает; сами настройки кладутся в блок `settings` шаблона мира. Старые версии тоже читают их из конфига: значение, оставленное там, игнорируется, поэтому перенесите его в шаблон мира:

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

При управлении группы `default` они побеждают, при `global` игнорируются и действуют значения мода по умолчанию, а при `off` вся группа не делает ничего, что бы ни говорил пак. Ключ, названный шаблоном, который ничто не читает, один раз отмечается предупреждением в логе, как и ключ в секции `biomes`, который не является настройкой деревень.

Файл конфига — `config/resourcedatapackloader-common.toml`. Каждый ключ ниже, помеченный **только конфиг**, носит там то же имя в своей категории, а список записывается как TOML-список, который использует формат конфига игры.

## Что делает каждая группа

*управление*

Каждая настройка ниже читается через свою группу, поэтому ключ `control` группы решает, читается ли значение пака. Настройка кладётся в блок `settings` шаблона мира под своим именем; помеченная **только конфиг** читается только из конфига, а пак, который её пишет, получает предупреждение и игнорируется.

### Ores

*что делает каждая группа*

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

Эту группу решает `control.ores`. Блокировка генерации руд по модам и по типам руд.

| Настройка                        | Тип                 | По умолчанию    | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------------------------- | ------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | boolean             | `false`         | `true`: запрещает генерацию руды всем — и модам, и самому Minecraft, — кроме тех, что перечислены в `oreWhitelist`. Рудой считается placed feature на основе рудной или рассеянной рудной фичи игры — тех, для которых 1.12.2 вызывала событие генерации руды: это руды Minecraft и большинства модов, а также земля, гравий и виды камня. Собственные записи worldgen пака не блокируются никогда, ни этим, ни `oreTypes`. `false`: руда не блокируется |
| `logBlockedOres`                 | boolean             | `true`          | `true`: писать в лог первую блокировку каждого мода и типа руды. `false`: ничего не пишется в лог                                                                                                                                                                                                                                                                                                                                                        |
| `oreWhitelist`                   | список id модов     | `["minecraft"]` | Моды, которым при `blockOres` в значении `true` по-прежнему разрешено генерировать руду                                                                                                                                                                                                                                                                                                                                                                  |
| `prospectItems`                  | список              | нет             | Предметы, которые ведут разведку записей worldgen в виде жил, когда крадущийся игрок ломает ими блок. Написание: `item=запись\|запись[,радиус в чанках]` или `item=*[,радиус]`, например `minecraft:compass=iron_vein\|coal_seam` или `mypack:rod=*,12`. Чтение называет руду и сторону света                                                                                                                                                            |
| `prospectItemsAreBlacklist`      | boolean             | `false`         | `true`: список каждого предмета становится перечнем записей, которые он не читает. `false`: список каждого предмета — перечень записей, которые он читает                                                                                                                                                                                                                                                                                                |
| `prospectDrops`                  | boolean             | `false`         | `true`: блок, сломанный в режиме разведки, всё равно роняет предметы и даёт опыт. `false`: проба расходуется                                                                                                                                                                                                                                                                                                                                             |
| `prospectSlow`                   | число, от 1 до 100  | `2`             | Во сколько раз дольше крадущийся игрок с помеченным предметом ломает блок. `1` — обычная скорость                                                                                                                                                                                                                                                                                                                                                        |
| `prospectWear`                   | число, от 2 до 1000 | `2`             | Во сколько раз больше обычного износа стоит инструменту одно разведочное ломание. `2`, вдвое, — минимум, а предмет без прочности не платит ничего                                                                                                                                                                                                                                                                                                        |
| `oreTypes`                       | список              | нет             | К каким типам руды это относится, кто бы их ни генерировал и что бы ни говорил `oreWhitelist`: `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH` и `CUSTOM` для любой другой руды                                                                                                                                                  |
| `oreTypesAreBlacklist`           | boolean             | `true`          | `true`: перечисленные в `oreTypes` типы блокируются. `false`: генерируются только они                                                                                                                                                                                                                                                                                                                                                                    |
| `blockOreDimensions`             | список              | нет             | Измерения, в которых блокируется руда; пустой список означает все. Измерение вне области действия не трогают вовсе: руда другого мода спокойно генерируется там, пока Верхний мир остаётся заблокированным                                                                                                                                                                                                                                               |
| `blockOreDimensionsAreBlacklist` | boolean             | `false`         | `true`: перечисленные измерения как раз и оставляют в покое. `false`: затрагиваются только перечисленные измерения                                                                                                                                                                                                                                                                                                                                       |

### Biomes

*что делает каждая группа*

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

Эту группу решает `control.biomes`. Блокировка биомов по модам и по именам, и что их заменяет.

| Настройка                          | Тип             | По умолчанию              | Что делает                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------- | --------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | boolean         | `true`                    | `true`: писать в лог число заблокированных биомов по каждому моду. `false`: в лог ничего не пишется                                                                                                                                                                                                                                                                        |
| `blockBiomes`                      | boolean         | `false`                   | `true`: запрещает генерацию любых биомов, кроме биомов модов из `biomeWhitelist`. Заблокированные биомы становятся биомом пустоты либо тем, что называют `roles` и `fallback` шаблона мира. Заблокируйте все при пустом шаблоне мира, без `roles` и с `void` в `default` — и измерения из `voidWorldDimensions` станут миром пустоты. `false`: ни один биом не блокируется |
| `biomeWhitelist`                   | список id модов | `["minecraft"]`           | Моды, чьи биомы генерируются и при `blockBiomes` в значении `true`. Биом пака использует пространство имён пака                                                                                                                                                                                                                                                            |
| `biomeNames`                       | список          | нет                       | Биомы, к которым это относится, по имени: регистровое имя вроде `minecraft:birch_forest` или понятное имя вроде `Birch Forest`. В чёрном списке они блокируются, кому бы они ни принадлежали. В белом списке названному биому при `blockBiomes` в значении `true` всё равно нужен его мод в `biomeWhitelist`                                                               |
| `biomeNamesAreBlacklist`           | boolean         | `true`                    | `true`: имена из `biomeNames` блокируются. `false`: генерируются только они                                                                                                                                                                                                                                                                                                |
| `blockBiomeDimensions`             | список          | `["minecraft:overworld"]` | Измерения, в которых блокируются биомы. Пустой список означает все                                                                                                                                                                                                                                                                                                         |
| `blockBiomeDimensionsAreBlacklist` | boolean         | `false`                   | `true`: блокировка пропускает названные измерения. `false`: действует только на них                                                                                                                                                                                                                                                                                        |

`biomeNames`, `biomeWhitelist` и `flatBedrockBiomes` принимают также записи-шаблоны и составные записи помимо простых имён. Этот пример блокирует badlands и каждый биом, чьё имя в реестре оканчивается на `ocean`, а также каждый биом со словом `ocean` в названии, который является либо глубоким океаном, либо холодным океаном:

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

| Запись                   | Что подходит                                                                                                                                          |
| ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | Понятное имя или полное имя в реестре, в любом регистре букв                                                                                          |
| `"#tag"`                 | Биомы в теге биомов, например `#minecraft:is_ocean`, или слово типа биома, например `#ocean`. В `biomeWhitelist` не работает                          |
| `{"regex": "<pattern>"}` | Биомы, чьё полное имя в реестре, например `minecraft:deep_ocean`, целиком подходит под шаблон. В `biomeWhitelist` запись проверяет биом, а не id мода |
| `{"and": [<entries>]}`   | Биомы, которые подходят под каждую запись внутри                                                                                                      |
| `{"or": [<entries>]}`    | Биомы, которые подходят хотя бы под одну запись внутри                                                                                                |

Запись внутри `and` или `or` — простое имя или другой объект. Шаблон, который не является корректным регулярным выражением, записывается в лог вместе с файлом, списком и шаблоном, а его запись пропускается. Шаблон, не совпавший ни с одним зарегистрированным биомом, тоже записывается в лог. Полная таблица — на справочной странице.

#### Фичи и озёра по биомам

*что делает каждая группа*

**Запись биома может убирать фичи мира и добавлять озеро.** Объект `biomes` внутри `settings` принимает запись на каждый биом, названный его id или понятным именем. `remove_features` перечисляет фичи, которые перестают генерироваться в биомах записи. `lakes` добавляет озеро выбранного блока в этих биомах.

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

| Ключ              | Тип                     | По умолчанию | Что делает                                                                                                                                                                                                                      |
| ----------------- | ----------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | список id               | нет          | Размещаемые фичи, которые перестают генерироваться в биомах записи, по id, например `minecraft:trees_plains`. Id, которому не отвечает ни одна размещаемая фича игры, мода или пака, записывается в лог один раз и пропускается |
| `lakes`           | объект                  | нет          | Добавляет озеро из `block` в биомах записи как собственную размещаемую фичу. Лавовое озеро лежит под землёй, озеро из любого другого блока — на поверхности                                                                     |
| `lakes.block`     | id блока                | нет          | Блок, которым заполнено озеро: `minecraft:water`, `minecraft:lava` или любой другой блок. Обязательно                                                                                                                           |
| `lakes.chance`    | целое число, 1 и больше | `4`          | Один чанк из стольких получает озеро. `1` — каждый чанк. Значение, которое не является целым числом от 1 и больше, записывается в лог, и используется `4`                                                                       |

### Generators

*что делает каждая группа*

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

Эту группу решает `control.generators`. Блокировка генерации мира другими модами по модам и по тому, что она создаёт. Генератор — это размещаемая фича (placed feature), и принадлежит он пространству имён своего id; собственные фичи Minecraft, фичи этого мода и записи worldgen паков не блокируются никогда.

| Настройка                              | Тип                           | По умолчанию              | Что делает                                                                                                                                                                                                                                                                                 |
| -------------------------------------- | ----------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockWorldGenerators`                 | boolean                       | `false`                   | `true`: запрещает всем модам генерировать через их собственные размещаемые фичи — именно так моды добавляют слизневые острова, пещерные кристаллы и прочее. Генерируют по-прежнему только моды из generatorWhitelist. `false`: ни один генератор не блокируется                            |
| `generatorWhitelist`                   | список id модов               | `["minecraft"]`           | Моды, которым по-прежнему разрешено генерировать, пока `blockWorldGenerators` в значении `true`                                                                                                                                                                                            |
| `blockedGenerators`                    | список id модов или частей id | пусто                     | Отдельные генераторы, блокируемые начисто, что бы ни говорил белый список: по id мода или по части id размещаемой фичи                                                                                                                                                                     |
| `blockGeneratorDimensions`             | список                        | `["minecraft:overworld"]` | Измерения, к которым относится блокировка генераторов. Пустой список означает все                                                                                                                                                                                                          |
| `blockGeneratorDimensionsAreBlacklist` | boolean                       | `false`                   | `true`: блокировка пропускает названные измерения. `false`: действует только на них                                                                                                                                                                                                        |
| `generatorTypes`                       | список                        | пусто                     | Типы, к которым это относится, чей бы ни был генератор и что бы ни говорил белый список: `ores`, `structures`, `flora`, `lakes`, `terrain` или `unknown` для тех, к чему ничего не подошло. Тип берётся из слов в id фичи, так что `crystal_ore` — это ores, а `slime_island` — structures |
| `generatorTypesAreBlacklist`           | boolean                       | `true`                    | `true`: типы из `generatorTypes` блокируются. `false`: генерируются только они                                                                                                                                                                                                             |
| `generatorTypeMap`                     | список `шаблон=тип`           | пусто                     | Типы для генераторов, которых id не описывает; шаблон — id мода или часть id фичи, например mymod=ores. Заданные записи проверяются раньше встроенных слов, поэтому исправляют и те, что слова читают неверно                                                                              |
| `logBlockedGenerators`                 | boolean                       | `true`                    | `true`: записывает в лог каждый генератор с присвоенным ему типом при первой блокировке. `/rdplserver generators` показывает текущие итоги по модам и типам. `false`: ничего не пишется в лог                                                                                              |

### Replacements

*что делает каждая группа*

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

Эту группу решает `control.replacements`. Замена блоков в чанках, которые уже существуют.

| Настройка                                | Тип                   | По умолчанию | Что делает                                                                                                                                                                                                                                                                           |
| ---------------------------------------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockReplacements`                      | список                | нет          | Блоки, подменяемые в чанках при их загрузке, записываются как `block=block` с необязательным состоянием с любой стороны, например `minecraft:andesite=minecraft:stone` или `minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]`. Каждый чанк обрабатывается один раз, новые тоже |
| `blockReplacementDimensions`             | список                | нет          | Измерения, к которым это относится. Пустой список означает все                                                                                                                                                                                                                       |
| `blockReplacementDimensionsAreBlacklist` | boolean               | `false`      | `true`: замена пропускает названные измерения. `false`: действует только на них                                                                                                                                                                                                      |
| `blockReplacementMinHeight`              | int, от -2032 до 2031 | `-64`        | Самый низкий рассматриваемый y                                                                                                                                                                                                                                                       |
| `blockReplacementMaxHeight`              | int, от -2032 до 2031 | `319`        | Самый высокий рассматриваемый y                                                                                                                                                                                                                                                      |
| `blockReplacementKey`                    | текст                 | `0000`       | Измените его — и каждый чанк снова пройдёт замену                                                                                                                                                                                                                                    |
| `logBlockReplacements`                   | boolean               | `true`       | `true`: писать в лог первое выполнение каждой замены и общий итог, когда мир нагоняет обработку. `false`: ничего не пишется в лог                                                                                                                                                    |

### Деревни и города

*что делает каждая группа*

Эту группу решает `control.villages`. Улицы городов и деревень, которые прокладывает пак: их форма, оформление, мосты, туннели, рельсы, участки и площадь.

#### Деревенские дороги

*деревни и города*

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

**Смешивание блоков.** Некоторые настройки блоков принимают смесь вместо одного блока: блоки через запятую, после каждого пробел и вес, например `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Блок без веса считается один раз. Каждый блок выбирается из смеси по сиду мира и своей позиции, так что один и тот же мир всегда строит один и тот же узор. Смесь принимают `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` и `villageSewerMossBlock`. Все остальные настройки блоков везде используют первый блок смеси.

| Настройка                  | Тип                  | По умолчанию           | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------------------- | -------------------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | текст                | пусто                  | Поверхность городских дорог, когда их кладёт terrainAdaptation. Пусто оставляет блок, который выбрал бы биом: песчаник по песку, терракоту в пустошах, тропинку по земле                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathExtraWidth`    | int, 0 и больше      | `0`                    | Дополнительные блоки дороги с каждой стороны сверх обычных 3, когда дороги кладёт `terrainAdaptation`. Расширяет сами улицы, так что кварталы между ними отступают от широких дорог                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageBlockSizes`        | список `size=weight` | пусто                  | Насколько глубоки кварталы между параллельными улицами города; разыгрывается один раз на район по положению его площади. Пусто — каждый квартал берётся по самому большому участку, который поставляет пак                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villageCitySpacing`       | int, от 0 до 256     | `16`                   | Как далеко друг от друга засеваются городские районы, в районах, размер которых задают участки (два самых больших участка, плюс площадь и улица с каждой стороны, с округлением до 16 блоков, не меньше 96): один район в каждом квадрате из стольких несёт город, а при 1 город — каждый район, площадь с колодцем в центре и улицы от неё, стыкующиеся с улицами соседнего района. 0 не засевает ничего. Если пак не задаёт значение, его задаёт `structureSpacing` villages=chunks, не меньше 9 чанков. Квадрат основывает свой город в самом ровном районе, не больше 10 блоков от высшей точки до низшей, в биоме деревень (их выбирает `structureBiomes` villages=) и не там, где может возникнуть лесной особняк; `structureSeparation`, `structureMinDistanceFromSpawn` и `structureMost` villages= держат города порознь, как держали деревни, а `structureAt` villages=x,z основывает города только там, где закрепляет их. Город растёт лишь на районы в досягаемости своего первого колодца, земля которых поднимается не больше чем на 6 блоков и остаётся выше уровня воды, а город из двух или меньше участков и колодцев не строится |
| `villagePathAlleyBlock`    | блок                 | пусто                  | Покрытие переулка — дороги, слишком узкой для линий и тротуаров. Переулок идёт между тротуарами улиц, к которым выходит, и своих не имеет; на стыке с улицей переход не рисуется. Пусто кладёт переулки блоком дороги                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathAlleyChance`   | int, 0 и больше      | `0`                    | Процентный шанс, что улица кладётся переулком, а не во всю ширину. 0 не кладёт переулков                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathMinimumWidth`  | int, 0 и больше      | `0`                    | Самая узкая допустимая улица. Улица, которая вышла бы уже этого, не прокладывается вовсе, и район планируется в обход пробела. `0` не отказывает никогда                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathFlatRun`       | int, 0 и больше      | `6`                    | Улицы держат каждый уклон не меньше стольких блоков, прежде чем сделать ступень; привязано к мировым координатам, чтобы отрезки сходились между частями. `0` или `1` позволяет улице делать ступень на каждом блоке                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePlotsLeast`        | int, 0 и больше      | `0`                    | До скольких участков растёт город: районы добавляются кольцо за кольцом вокруг его центра, пока их не станет хотя бы столько, но не больше villagePlotsMost. 0 кладёт только центральный район                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePlotsMost`         | int, 0 и больше      | `0`                    | Наибольшее число участков в городе: рост останавливается перед районом, который превысил бы его, ни один район не ставит больше, а район, достигший его, не кладёт переулков, у которых нет участка. 0 не задаёт потолка                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePlotsBackRow`      | boolean              | `true`                 | `true`: второй проход ставит участок прямо позади каждого участка, выходящего на улицу, лицом к нему, с тем же броском и той же проверкой места, чтобы середина квартала между двумя улицами застраивалась, а не пустовала. `false`: середина квартала между двумя улицами остаётся незастроенной                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageTieStreets`        | boolean              | `true`                 | `true`: район, который не может дорастить свои улицы до стоящей деревни, получает прямую связующую улицу до ближайшей улицы, с которой он совпадает по линии. `false`: такой район разбирают обратно                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageLayout`            | текст                | пусто                  | План города, размечаемый вместо планировки района, названный вроде mypack:downtown и читаемый из папки citymaps этого пака. Пусто — район планируется как обычно                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathCenterBlock`   | блок                 | пусто                  | Осевая линия посередине дороги. Пусто не рисует её                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathCenterDash`    | int, 0 и больше      | `0`                    | Делает линию прерывистой: N блоков линии, затем один дороги. Привязано к мировым координатам, поэтому штрихи одного участка продолжаются в следующем. `0` оставляет линию сплошной                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLineBlock`     | блок                 | пусто                  | Краевые линии между дорогой и тротуаром. Пусто не рисует их                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathSidewalkBlock` | блок                 | пусто                  | Тротуары, уложенные вровень с дорогой за краевыми линиями. Пусто не укладывает их                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathSidewalkWidth` | int, 0 и больше      | `2`                    | Ширина каждого тротуара, если задан `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampBlock`     | текст                | `minecraft:oak_fence`  | Блок, из которого складывается фонарный столб у дороги высотой `villagePathLampHeight`, на бордюре. Улица или переулок ставит по одному на каждом конце, один там, где с ней сходится другая улица, и по одному через каждые 7–12 блоков между ними, на своей нижней стороне, а на другой — только где на первой нет места; тупик с разворотом обставляет ими свой край. Ни один не стоит на мосту, в туннеле или ближе двух блоков к двери. Пусто не ставит фонарей                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampHeight`    | int, 1 и больше      | `3`                    | Сколько блоков в высоту стоит столб до своей головы                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampTopBlock`  | блок                 | `minecraft:black_wool` | Голова на вершине столба. Пусто оставляет его голым                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampSideBlock` | блок                 | `minecraft:torch`      | Светильник, висящий с каждой стороны головы наружу. Пусто не вешает ничего                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampStructure` | текст                | пусто                  | Файл структуры, ставящийся как весь фонарь вместо складывания трёх блоков фонаря, с именем `mypack:street_lamp`, читаемый из папки `structures` этого пака. Центрируется на месте фонаря нижним слоем на бордюре, а положенные блоки удерживаются, чтобы их ничто не перезаписало. Пусто складывает блоки                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageWellStructure`     | список               | пусто                  | Файлы структур, ставящиеся центром каждой площади, по одной взвешенной записи на строку, записанной как имя=вес вроде mypack:plaza_spire=3, разыгрывается один раз на площадь. Структура ставится по центру квадрата шесть на шесть блоков, расчищенного и вымощенного villagePathBlock, нижним слоем на этот пол. Пусто, доля empty или структура, которую не удаётся загрузить, строит вместо неё колодец самой игры. Запись, не записанная как имя=вес, пропускается                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathDeadEnds`      | список               | пусто                  | Как закрывается улица, заканчивающаяся тупиком, по одной записи на строку, разыгрывается на каждый конец: sidewalk мостит последний ряд блоком тротуара, а barrier ставит вдоль него villagePathBridgeBarrierBlock высотой villagePathBridgeBarrierHeight; любая другая запись пропускается. Оба закрывают только конец без разворотного круга, стиль без заданного блока выпадает из розыгрыша, а конец переулка берёт только barrier. Пусто — такие концы остаются открытыми                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathIntersects`    | список               | пусто                  | Узоры, наносимые на перекрёстках, по ключу реестра из `<namespace>/pathintersects/` пака. Одна запись красит все перекрёстки одинаково; несколько выбираются на каждый перекрёсток по весу                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

**Узоры перекрёстков.** `villagePathIntersects` называет файлы, которые поставляет пак; каждый из них — небольшая картинка того, что рисуется там, где встречаются дороги, записанная строками из одиночных символов, по символу на блок.

`<namespace>/pathintersects/*.json`

Путь файла — это ключ реестра узора, который `villagePathIntersects` затем называет.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Ключ     | Значение                    | По умолчанию | Что делает                                                                                                                                                                                                                              |
| -------- | --------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | строка                      | имя файла    | Метка узора. На то, как он рисуется, не влияет                                                                                                                                                                                          |
| `weight` | int, от 1                   | `1`          | Доля перекрёстков, которые достаются этому узору, когда названо несколько                                                                                                                                                               |
| `legend` | объект «один символ → блок» | нет          | Символы, которые строки могут использовать помимо ролей ниже. Символ, уже занятый ролью, отклоняется с записью в лог                                                                                                                    |
| `mouth`  | список строк                | нет          | Ряды, которые рисуются на каждом подъезде, за пределами пересекающей дороги. Первый ряд ближе всего к перекрёстку, остальные идут наружу. Символы идут поперёк дороги и повторяются там, где ряд короче ширины дороги                   |
| `corner` | список строк                | нет          | Ряды, которые рисуются внутри самого перекрёстка. Первый ряд ближе всего к краю пересекающей дороги, а в ряду первый символ ближе всего к краю своей дороги, дальше внутрь. Клетка, до которой картинка не достаёт, остаётся нетронутой |

Пять символов задают не блок, а роль, и потому следуют за тем, чем дорога уже покрыта: `r` — покрытие дороги, `l` — краевая линия, `s` — тротуар, `.` оставляет блок ровно таким, каким он был, а `c` зарезервирован и рисует покрытие дороги. Роль, блок для которой пак не задавал, откатывается к покрытию дороги, а любой другой символ ищется в `legend` и тоже откатывается к покрытию дороги. Узор без `mouth` и без `corner` отбрасывается с записью в лог.

Какой узор достанется перекрёстку, вычисляется из сида мира и положения самого перекрёстка, поэтому один и тот же мир всегда рисует одинаковые перекрёстки. Узор рисуется только там, где сходятся три и более улиц, на перекрёстке или на площади у колодца; там, где встречаются лишь две улицы, получается простой поворот.

#### Деревенские мосты и причалы

*деревни и города*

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

| Настройка                        | Тип             | По умолчанию                               | Что делает                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------------- | --------------- | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | текст           | пусто                                      | Сама поверхность там, где под ней голый камень, а также опоры и стойки под улицей над водой. Пусто оставляет ванильный гравий, в пустынных городах — песчаник                                                                                                                                                                                                                                                  |
| `villagePathBridgeBlock`         | текст           | пусто                                      | Чем дорога или причал пересекает воду. Пусто — настил из досок дерева деревни: акация в деревне саванны, ель в деревне тайги, дуб в остальных                                                                                                                                                                                                                                                                  |
| `villagePathBridgeSidewalkBlock` | блок            | пусто                                      | Настилает тротуар там, где дорога пересекает воду. Пусто переносит через мост обычный блок тротуара                                                                                                                                                                                                                                                                                                            |
| `villagePathBridgeBarrierBlock`  | блок            | пусто                                      | Перила, сложенные по обоим краям настила моста. Там, где настил лежит на земле, их нет. Пусто не строит их                                                                                                                                                                                                                                                                                                     |
| `villagePathBridgeBarrierHeight` | int, 1 и больше | `1`                                        | Насколько высоки эти перила                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathBridgeDrop`          | int, 0 и больше | `0`                                        | Насколько полотно дороги должно стоять над грунтом, чтобы провал под ним перекрывался мостом, а не засыпался. `0` держит дороги на земле: они мостят только воду. `3` — правило, по которому идёт железнодорожная эстакада. Это меняет саму трассу, а не только отделку                                                                                                                                        |
| `villagePathVergeBlock`          | текст           | пусто                                      | Блок, которым засыпается земля у улицы и под участком там, где городу приходится создавать землю: желобки между участками и досыпка до улицы через провал, который вместо этого настилается villagePathBridgeBlock там, где улица в этом месте — мост. Пусто — засыпка следует земле, на которой стоит: песок, терракота, гравий или земля, а поверх земли трава                                               |
| `villagePathVergeWaterBlock`     | блок            | `minecraft:oak_planks`                     | Блок, которым становится та же засыпка там, где она стоит над водой, чтобы край, выведенный на озеро, не был столбом земли, и блок, которым облицовывается каменная ступень у двери над водой                                                                                                                                                                                                                  |
| `villagePathBridgeFrameBlock`    | блок            | пусто                                      | Портальная рама над длинным мостом: по стойке с каждой стороны настила и балка поверху. Каждая рама опирается на опору, спускающуюся под настилом до земли, и в её ряду фонарный столб не ставится. Пусто — не строит ни одной                                                                                                                                                                                 |
| `villagePathBridgeFrameTopBlock` | блок            | пусто                                      | Балка поверху этой рамы. Пусто — берётся `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameHeight`   | int, 1 и больше | `4`                                        | Сколько блоков свободной высоты рама оставляет над настилом; балка лежит на блок выше                                                                                                                                                                                                                                                                                                                          |
| `villagePathBridgeFrameRun`      | int, 1 и больше | `24`                                       | Через сколько рядов стоят рамы, когда мост достаточно длинный для нескольких. Они раскладываются симметрично относительно середины перекрытого участка                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameLeast`    | int, 1 и больше | `24`                                       | Самый короткий мостовой участок, который вообще получает раму. Более короткий мост остаётся простым                                                                                                                                                                                                                                                                                                            |
| `villagePathPiers`               | список          | пусто                                      | Виды причалов для дороги, обрывающейся над водой: `railed`, `pilings` и `boardwalk`. Мостовой хвост становится причалом; из нескольких записей на каждый причал разыгрывается один вид. Пусто оставляет такой мост обычным мостом                                                                                                                                                                              |
| `villagePathPierCargo`           | список          | пусто                                      | Груз, стоящий с внутренней стороны перил причала, взвешенными записями `block=вес`, `block=вес,высота` для стопки или `empty=вес` для доли, оставляемой пустой. Блок может нести своё состояние в квадратных скобках, а блок с направлением поворачивается к середине причала. Высота вне 1–8 ставит один блок. Каждый второй ряд причала разыгрывает список с каждой стороны. Пусто оставляет причалы пустыми |
| `villagePathPierLoot`            | текст           | `resourcedatapackloader:chests/pier_cargo` | Таблица добычи, из которой наполняется груз с инвентарём, разыгрываемая при первом открытии. Пак может заменить встроенную таблицу, положив собственную таблицу добычи под этим именем. Пусто оставляет такой груз пустым                                                                                                                                                                                      |

#### Деревенские туннели

*деревни и города*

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

| Настройка                     | Тип             | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                              |
| ----------------------------- | --------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | текст           | пусто        | Облицовывает дорогу там, где она пробивает холм насквозь вместо того, чтобы прорезать его: стены по обе стороны прохода и свод над ним. Пусто не пробивает туннелей, и дорога поднимается на холм                                                                                                                                                                       |
| `villagePathTunnelDepth`      | int, 1 и больше | `10`         | Сколько грунта должно стоять над полотном дороги, чтобы участок пробивался, а не преодолевался подъёмом. Подъём, скрытый на такую глубину на двенадцати рядах или больше, держится ровно и пробивается насквозь, а его более пологие подходы прорезаются; более короткий бугор прорезается, как раньше. Учитывается только когда `villagePathTunnelBlock` называет блок |
| `villagePathTunnelLightBlock` | блок            | пусто        | Светильник, встроенный в свод туннеля по его осевой линии. Пусто не ставит ни одного                                                                                                                                                                                                                                                                                    |
| `villagePathTunnelLightRun`   | int, 1 и больше | `8`          | Через сколько блоков стоят эти светильники. Привязано к мировым координатам, поэтому светильники одного участка дороги продолжаются на следующем; туннель, слишком короткий, чтобы дотянуться до одной из этих точек, освещается один раз, посередине                                                                                                                   |

#### Деревенская канализация

*деревни и города*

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

| Настройка                  | Тип             | По умолчанию      | Что делает                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------- | --------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | имя блока       | пусто             | Блок, которым выложен коллектор под улицами и переулками деревни: пол, обе стены и потолок. Пусто — коллекторы не роются                                                                                                                                                                                                                                                    |
| `villageSewerDepth`        | int, 4 и больше | `8`               | Насколько ниже поверхности улицы лежит пол коллектора. Коллектор следует за своей улицей, поэтому поднимающаяся улица несёт поднимающийся коллектор. Нужен `villageSewerBlock`                                                                                                                                                                                              |
| `villageSewerHeight`       | int, 2 и больше | `3`               | Сколько блоков высоты стоит над дорожкой                                                                                                                                                                                                                                                                                                                                    |
| `villageSewerWidth`        | int, 3 и больше | `5`               | Какой ширины идёт коллектор, считая поперёк вместе с обеими стенами. Чётное число округляется вверх, чтобы жёлоб остался посередине                                                                                                                                                                                                                                         |
| `villageSewerWaterBlock`   | имя блока       | `minecraft:water` | Чем заполнен жёлоб посередине. Пусто оставляет его сухим                                                                                                                                                                                                                                                                                                                    |
| `villageSewerWalkBlock`    | имя блока       | пусто             | Чем покрыты дорожки по обе стороны жёлоба. Пусто — идти по блоку обкладки                                                                                                                                                                                                                                                                                                   |
| `villageSewerLightBlock`   | имя блока       | пусто             | Блок, вставляемый в потолок над жёлобом как светильник. Пусто — без освещения                                                                                                                                                                                                                                                                                               |
| `villageSewerLightRun`     | int, 1 и больше | `8`               | Через сколько блоков стоят эти светильники. Привязаны к мировым координатам, поэтому светильники одного участка дороги продолжаются в следующем                                                                                                                                                                                                                             |
| `villageSewerLadderBlock`  | текст           | пусто             | Блок, по которому поднимаются в шахте люка, ставится по шахте от улицы до свода коллектора. Пусто оставляет шахту открытой                                                                                                                                                                                                                                                  |
| `villageSewerCoverBlock`   | имя блока       | пусто             | Блок, закрывающий люк, ставится вровень с улицей, идущей с востока на запад, там, где к ней примыкает улица или переулок, и на площади, где эта улица пересекает кольцо канализации. Обычный выбор — деревянный люк: железный требует сигнала редстоуна, и игрок не может открыть его рукой, так что коллектор для него закрыт. Пусто оставляет устье шахты открытым        |
| `villageSewerMossBlock`    | имя блока       | пусто             | Второй блок, который местами подмешивается в обкладку, например замшелый камень среди обычного. Пусто — коллектор выложен одним блоком целиком                                                                                                                                                                                                                              |
| `villageSewerMossChance`   | от 0 до 100     | `25`              | Какой процент блоков обкладки выходит этим вторым блоком. Разыгрывается для каждой позиции блока от сида мира, поэтому один и тот же коллектор всегда выглядит одинаково                                                                                                                                                                                                    |
| `villageSewerVineBlock`    | имя блока       | пусто             | Блок, который местами висит изнутри на стенах коллектора, например лозы. Цепляется за ту стену, у которой стоит. Пусто — ничего не висит                                                                                                                                                                                                                                    |
| `villageSewerVineChance`   | от 0 до 100     | `20`              | Какой процент клеток у стены его несёт. Разыгрывается для каждой позиции блока от сида мира, поэтому один и тот же коллектор всегда увит одинаково                                                                                                                                                                                                                          |
| `villageSewerWellEntrance` | boolean         | `true`            | `true`: кольцо канализации под кольцом площади вокруг колодца, через которое проходит канализация каждой улицы, и по люку на площади вниз на это кольцо там, где его пересекает улица, идущая с востока на запад, чтобы канализация была одной связной системой со входом в центре города. `false`: канализация каждой улицы кончается у колодца, а с площади нет пути вниз |

**Коллекторы.** Если задан `villageSewerBlock`, под каждой улицей и каждым переулком прокладывается коллектор, на `villageSewerDepth` блоков ниже её собственной поверхности. Это не отдельная сеть: он следует за улицами, поэтому идёт всюду, куда идут они, поворачивает там, где поворачивают они, поднимается там, где поднимаются они, и два коллектора встречаются под перекрёстком, потому что встречаются улицы над ними; где улица или переулок упирается в другую дорогу, его коллектор продолжается под ней, пока не соединится с её коллектором. Тупик с разворотом и участок на мосту коллектора не несут. Сечение — выложенный пол, жёлоб посередине, заполненный `villageSewerWaterBlock`, по обе стороны дорожка из `villageSewerWalkBlock`, `villageSewerHeight` блоков высоты и выложенный потолок, шириной `villageSewerWidth` поперёк вместе с обеими стенами. `villageSewerLightBlock` вставляет светильник в потолок над жёлобом через каждые `villageSewerLightRun` блоков. Там, где туннель метро проходит на глубине коллектора, под улицей или рядом с ней, коллектор поперёк него закладывается сплошь, а путь там не трогается. Коллектор улицы кончается у кольца вокруг колодца, если `villageSewerWellEntrance` равно `true`, и у самого колодца, если `false`. Коллектор никогда не поднимается настолько, чтобы потревожить улицу над ним, а участок, где между дорогой и дном мира нет места, пропускается, а не сжимается.

#### Деревенские железные дороги

*деревни и города*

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

| Настройка                        | Тип                   | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                |
| -------------------------------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | int, 0 и больше       | `0`          | Сколько железнодорожных линий проходит через город; они прокладываются раньше любой улицы, чтобы город рос вокруг них, и каждая проходит весь город. При `villageCitySpacing` 1 каждый район — город и несёт свои. `0` не прокладывает ни одной                                                                           |
| `villageRailSpacing`             | int, 1 и больше       | `48`         | Наименьшее число блоков чистой земли между полотном одной линии и полотном следующей в том же городе. `1` кладёт их в блоке друг от друга — так пак строит станцию из параллельных линий                                                                                                                                  |
| `villageRailDirection`           | текст                 | `any`        | Куда идут линии: `ew` с востока на запад, `ns` с севера на юг, `any` разыгрывает для каждого города. `e`, `w`, `n` и `s` читаются так же                                                                                                                                                                                  |
| `villageRailWidth`               | int, 3 и больше       | `3`          | Наименьшая ширина полотна. `3` несёт один путь посередине, `5` — два; полотно, от которого просят больше путей, чем помещается, расширяется, чтобы их нести                                                                                                                                                               |
| `villageRailBlock`               | блок                  | пусто        | Путь. Пусто кладёт ванильные рельсы, по которым ездят вагонетки; любой другой блок кладётся как есть                                                                                                                                                                                                                      |
| `villageRailTrackSeat`           | `auto`, `on` или `in` | `auto`       | Где сидит путь. `auto` сажает рельсовый блок на полотно, а любой другой — заподлицо в его поверхность; `on` всегда кладёт сверху; `in` всегда утапливает. Утопленный путь — это способ выложить железнодорожный вид из железных блоков или плит вместо вагонеточных рельсов, и переезд тогда проходит вровень с покрытием |
| `villageRailBedBlock`            | блок                  | пусто        | Полотно под путём. Пусто кладёт гравий                                                                                                                                                                                                                                                                                    |
| `villageRailTieBlock`            | текст                 | пусто        | Шпала, укладываемая поперёк полотна каждые `villageRailTieRun` рядов. Пусто кладёт дубовые доски                                                                                                                                                                                                                          |
| `villageRailTieRun`              | int, 1 и больше       | `2`          | Через сколько рядов лежат шпалы                                                                                                                                                                                                                                                                                           |
| `villageRailTracks`              | int, 0 и больше       | `0`          | Сколько путей несёт одно полотно — рядом друг с другом, с шагом `villageRailTrackGap`. **Полотно расширяется, чтобы вместить их все**, так что три пути делят одно полотно, а не превращаются в три линии. `0` кладёт один путь на полотно уже пяти блоков и два на более широкое                                         |
| `villageRailTrackGap`            | int, 2 и больше       | `2`          | На сколько блоков расходятся пути на полотне, от оси до оси. `2` — минимум — оставляет между ними один блок полотна, и именно это не даёт им заворачивать друг в друга, как это делают соприкасающиеся рельсы                                                                                                             |
| `villageRailShoulderBlock`       | блок                  | пусто        | Отделывает крайние столбцы полотна — обходная дорожка вдоль пути, железнодорожный ответ тротуару. Пусто — не кладёт ничего                                                                                                                                                                                                |
| `villageRailShoulderWidth`       | int, 0 и больше       | `1`          | Сколько столбцов шириной эта обочина с каждой стороны; добавляется снаружи `villageRailWidth`. Нужен `villageRailShoulderBlock`                                                                                                                                                                                           |
| `villageRailPowerBlock`          | блок                  | пусто        | Энергорельс, вставляемый в линию каждые `villageRailPowerRun` рядов. Пусто — ванильный энергорельс; блок, который не является рельсом, просто кладётся туда                                                                                                                                                               |
| `villageRailPowerBase`           | блок                  | пусто        | Что лежит под энергорельсом, питая его. Пусто — блок редстоуна                                                                                                                                                                                                                                                            |
| `villageRailPowerRun`            | int, 0 и больше       | `0`          | Через столько рядов в ванильный путь ставится энергорельс над блоком редстоуна, чтобы вагонетка не останавливалась. `0` не ставит ни одного, а любой путь, кроме ванильных рельсов, это игнорирует                                                                                                                        |
| `villageRailClimb`               | int, 1 и больше       | `8`          | Сколько рядов линия идёт ровно на каждый блок подъёма или спуска. `1` делает её такой же крутой, как дорога                                                                                                                                                                                                               |
| `villageRailTail`                | int, 0 и больше       | `48`         | Насколько линия уходит за последний район города с каждого конца                                                                                                                                                                                                                                                          |
| `villageRailSupportBlock`        | текст                 | пусто        | Блок опор под эстакадой там, где линия идёт над водой или обрывом. Пусто берёт дубовые брёвна                                                                                                                                                                                                                             |
| `villageRailDeckBlock`           | текст                 | пусто        | Настил, на котором эстакада несёт полотно. Пусто берёт дубовые доски                                                                                                                                                                                                                                                      |
| `villageRailBarrierBlock`        | блок                  | пусто        | Ограждения вдоль обоих краёв настила эстакады. Пусто не ставит ничего                                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameBlock`    | блок                  | пусто        | Портальная рама над длинной эстакадой: по стойке с каждого края настила и балка поверху. Каждый ряд с рамой получает и свои опоры вниз до полотна. Пусто не строит ничего                                                                                                                                                 |
| `villageRailBridgeFrameTopBlock` | блок                  | пусто        | Балка поверх такой рамы. Пусто берёт `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                        |
| `villageRailBridgeFrameHeight`   | int, 2 и больше       | `4`          | Сколько блоков свободной высоты рама оставляет над настилом; балка лежит на блок выше                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameRun`      | int, 2 и больше       | `24`         | Через сколько рядов стоят рамы, когда эстакада достаточно длинна для нескольких. Они раскладываются симметрично относительно середины эстакады                                                                                                                                                                            |
| `villageRailBridgeFrameLeast`    | int, 2 и больше       | `24`         | Самая короткая эстакада, которая вообще получает раму. Более короткая остаётся простой                                                                                                                                                                                                                                    |
| `villageRailTunnelBlock`         | текст                 | пусто        | Блок, которым облицована железнодорожная линия там, где она пробивает холм вместо подъёма на него. Пусто не роет туннелей                                                                                                                                                                                                 |
| `villageRailTunnelDepth`         | int, 1 и больше       | `6`          | Сколько грунта должно стоять над полотном, чтобы участок пробивался, а не преодолевался подъёмом. Нужен `villageRailTunnelBlock`                                                                                                                                                                                          |
| `villageRailTunnelLightBlock`    | блок                  | пусто        | Светильник, вставляемый в свод железнодорожного туннеля по его осевой линии. Пусто — без света                                                                                                                                                                                                                            |
| `villageRailTunnelLightRun`      | int, 1 и больше       | `8`          | Через сколько блоков стоят эти туннельные светильники; привязаны к мировым координатам, чтобы части совпадали                                                                                                                                                                                                             |

**Где идёт линия.** Линии идут параллельно по оси, заданной `villageRailDirection`, и расставляются по очереди от первого колодца города, сначала с одной стороны, потом с другой, и каждая держит не меньше `villageRailSpacing` блоков земли между своим полотном и полотном следующей. Железная дорога начинается за площадью и участками вокруг неё и отодвигается в сторону там, где легла бы вдоль улицы; метро начинается на ряду колодца и сдвигается на ближайшую улицу в пределах `villageSubwaySpacing`, чтобы идти под дорогой. Линия прокладывается раньше участков, поэтому ни один участок не стоит на открытом пути, и она проходит весь город и ещё `villageRailTail` за его последний район с каждого конца, останавливаясь в семи блоках от любого другого города на своём пути. Каждый район, через который она проходит, кладёт свой отрезок, вырос там город или нет.

**Уклон.** Железная дорога поднимается не так, как улица. Её полотно следует за землёй, сглаженной на длинном отрезке, и меняет высоту не больше чем на блок за каждые `villageRailClimb` рядов; метро следует за землёй на `villageSubwayDepth` ниже неё, а линия, которая нигде на своём протяжении не может выдержать эту глубину при шести блоках места над дном мира, нужных её облицовке, не прокладывается вовсе. Там, где земля обрывается больше чем на три блока или её покрывает вода, линия идёт по эстакаде: настил из `villageRailDeckBlock` с путём на нём или в нём, без шпал и обочины, на опорах из `villageRailSupportBlock` под обоими краями каждые четыре ряда, и каждая опора уходит вниз до твёрдой земли не больше чем на 24 блока. Там, где земля поднимается, линия идёт открытой выемкой или пробивается туннелем из `villageRailTunnelBlock`, как только земля над полотном стоит на `villageRailTunnelDepth` в глубину на двенадцати рядах или больше; туннель продолжается, пока над ним остаётся хоть блок земли. Открытая выемка, у которой вода ближе трёх блоков, обкладывается облицовкой туннеля до уровня воды, а земля у полотна досыпается там, где она обрывается. Над полотном по всей линии остаются свободными четыре блока. Эстакада лежит на одной высоте от края до края, а полотно по обе стороны поднимается к этой высоте пандусом; где ровная эстакада и темп подъёма расходятся, побеждает ровность, и пандус рядом может ступить раньше, чем говорит `villageRailClimb`. Эстакада длиной `villageRailBridgeFrameLeast` рядов и больше несёт надземные рамы, как только `villageRailBridgeFrameBlock` называет блок, через `villageRailBridgeFrameRun` рядов и симметрично относительно середины эстакады, и каждый ряд с рамой несёт и свои опоры. Ряд, где линию пересекает улица, остаётся без рамы.

**Переезды.** Улица пересекает линию напрямую. На переезде линия держится ровной поперёк улицы и ещё на ряд с каждой стороны, а улица выравнивается по линии, а не наоборот, поднимаясь к этой высоте со своим собственным уклоном. Мостовая сохраняет поверхность, а путь идёт по ней на блок выше или вровень с ней, если `villageRailTrackSeat` сажает путь в полотно, так что вагонетка пересекает улицу, а житель пересекает путь. Линия, пробитая туннелем под улицей, которая стоит над ней на шесть блоков или выше, не пересекается вовсе: улица сохраняет свою высоту и проходит над туннелем. Эта высота берётся по земле улицы, сглаженной так, чтобы она поднималась не больше чем на блок за ряд, прежде чем её закрепит перекрёсток, колодец или железная дорога.

**Ступени у дверей.** Ступень перед каждой дверью участка досыпается землёй там, где земля уходит вниз, а каменная ступень, оставшаяся над водой, облицовывается `villagePathVergeWaterBlock`.

**Путь.** При пустом `villageRailBlock` путь — это ванильный рельс, повёрнутый вдоль линии, а `villageRailPowerRun` ставит через столько-то рядов включённый энергорельс над блоком редстоуна, чтобы вагонетка проехала всю линию; путь, посаженный в полотно, энергорельсов не несёт. Пак, которому нужны железные блоки, решётки или что-то ещё, называет их вместо этого: блок с осью, например бревно, поворачивается вдоль линии, а любой другой кладётся как есть. Каждый блок железной дороги, метро, станции и канализации может нести своё состояние в квадратных скобках, а настройки, взвешенная смесь которых выбирается блок за блоком, перечислены выше в «Смешивание блоков».

#### Деревенское метро

*деревни и города*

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

| Настройка                       | Тип              | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                              |
| ------------------------------- | ---------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | int, 0 и больше  | `0`          | Сколько подземных железнодорожных линий копает город. 0 не копает ни одной и ничего не разыгрывает, поэтому город строится ровно так, как строилась бы без них                                                                                                                                                          |
| `villageSubwayDepth`            | int, 6 и больше  | `24`         | Насколько глубоко под поверхностью лежит полотно. Линия выравнивается по земле над ней, поэтому следует рельефу на этой глубине, а не идёт горизонтально                                                                                                                                                                |
| `villageSubwaySpacing`          | int, 1 и больше  | `64`         | Насколько далеко друг от друга держатся линии метро одного города                                                                                                                                                                                                                                                       |
| `villageSubwayDirection`        | строка           | `any`        | В какую сторону идут линии: `ew` с востока на запад, `ns` с севера на юг или `any`, чтобы разыгрывать для каждого города                                                                                                                                                                                                |
| `villageSubwayWidth`            | int, 3 и больше  | `3`          | Какой ширины полотно, без обочин                                                                                                                                                                                                                                                                                        |
| `villageSubwayBlock`            | блок             | пусто        | Блок рельсов. Пусто — кладутся ванильные рельсы                                                                                                                                                                                                                                                                         |
| `villageSubwayTrackSeat`        | строка           | `auto`       | Лежат ли рельсы на полотне, в нём, или `auto`, чтобы решал сам блок                                                                                                                                                                                                                                                     |
| `villageSubwayBedBlock`         | блок             | пусто        | Блок, из которого сделано полотно. Пусто — гравий                                                                                                                                                                                                                                                                       |
| `villageSubwayTieBlock`         | блок             | пусто        | Блок, укладываемый поперёк полотна как шпалы. Пусто — доски                                                                                                                                                                                                                                                             |
| `villageSubwayTieRun`           | int, 1 и больше  | `2`          | Через сколько блоков стоят шпалы                                                                                                                                                                                                                                                                                        |
| `villageSubwayTracks`           | int, 0 и больше  | `0`          | Сколько параллельных путей несёт полотно. 0 берёт столько, сколько позволяет ширина                                                                                                                                                                                                                                     |
| `villageSubwayTrackGap`         | int, 2 и больше  | `2`          | Насколько далеко друг от друга лежат параллельные пути                                                                                                                                                                                                                                                                  |
| `villageSubwayShoulderBlock`    | блок             | пусто        | Блок по обе стороны полотна. Пусто — обочины нет                                                                                                                                                                                                                                                                        |
| `villageSubwayShoulderWidth`    | int, 0 и больше  | `1`          | Какой ширины эта обочина                                                                                                                                                                                                                                                                                                |
| `villageSubwayPowerBlock`       | блок             | пусто        | Блок энергорельса. Пусто — ванильный энергорельс                                                                                                                                                                                                                                                                        |
| `villageSubwayPowerBase`        | блок             | пусто        | Блок, ставимый под энергорельс, чтобы его питать. Пусто — блок редстоуна                                                                                                                                                                                                                                                |
| `villageSubwayPowerRun`         | int, 0 и больше  | `0`          | Через сколько блоков стоят энергорельсы. 0 не кладёт ни одного                                                                                                                                                                                                                                                          |
| `villageSubwayTunnelBlock`      | текст            | пусто        | Блок, которым выложена выработка: стены по обе стороны и свод над ней. Пусто — выработка и её станции копаются без облицовки                                                                                                                                                                                            |
| `villageSubwayTunnelLightBlock` | блок             | пусто        | Блок, вставляемый в свод туннеля как светильник. Пусто — не освещается                                                                                                                                                                                                                                                  |
| `villageSubwayTunnelLightRun`   | int, 1 и больше  | `8`          | Через сколько блоков стоят эти светильники, привязано к мировым координатам, чтобы части сходились                                                                                                                                                                                                                      |
| `villageSubwayClimb`            | int, 1 и больше  | `8`          | Сколько блоков линия идёт, прежде чем ей позволено подняться или опуститься на один блок                                                                                                                                                                                                                                |
| `villageSubwayTail`             | int, 0 и больше  | `48`         | Насколько далеко за собственные части города уходит линия, прежде чем закончиться                                                                                                                                                                                                                                       |
| `villageSubwaySurfaces`         | int, от 0 до 100 | `25`         | Шанс из ста, что линия метро на одном конце поднимется на поверхность и пойдёт дальше как обычная железная дорога — туннель позади, открытый путь впереди. Подъём занимает `villageSubwayClimb` рядов на блок, так что глубокая линия тратит на выход длинный участок. `0` держит каждое метро под землёй по всей длине |

**Выход на поверхность.** `villageSubwaySurfaces` — шанс из ста, что линия, вместо того чтобы оставаться под землёй от края до края, на одном конце поднимается на поверхность и продолжается оттуда обычной железной дорогой: туннель позади, открытый путь впереди. Подъём подчиняется `villageSubwayClimb`, по блоку на столько рядов, так что линия на глубине `villageSubwayDepth` тратит на один только пандус столько рядов, сколько получится от глубины, умноженной на подъём, и нуждается ещё в хорошем отрезке за ним, чтобы это того стоило; линия, которой не хватает места на то и другое, просто остаётся под землёй. Подъём начинается не раньше дальнего конца улиц, под которыми идёт линия, так что она выходит наверх за улицами города, а не посреди них, а участок на выходящем отрезке уступает ей место. Станции распределяются уже после того, как решён подъём, и держатся в стороне от пандуса. При пустом `villageSubwayTunnelBlock` проход, станции и лестницы копаются без облицовки.

#### Станции метро

*деревни и города*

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

| Настройка                    | Тип             | По умолчанию           | Что делает                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------- | --------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | int, 0 и больше | `0`                    | Какой длины в блоках зал станции, по центру того ряда, где линия проходит ближе всего к колодцу. 0 не строит станций вовсе                                                                                                                                                                                                                                                                                            |
| `villageSubwayStationRun`    | int, 0 и больше | `0`                    | Через сколько блоков стоят следующие станции вдоль линии, после той, что у колодца первого города. 0 строит только ту одну                                                                                                                                                                                                                                                                                            |
| `villageSubwayPlatformWidth` | int, 0 и больше | `3`                    | Насколько зал расширяется по обе стороны полотна, чтобы получилась платформа                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayPlatformBlock` | блок            | пусто                  | Блок, которым вымощена платформа. Пусто — она мостится облицовкой туннеля                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayRailingBlock`  | блок            | `minecraft:iron_bars`  | Блок, которым огорожена голова лестницы станции там, где она выходит на улицу, чтобы никто не упал в колодец. Пусто — голова остаётся без ограждения                                                                                                                                                                                                                                                                  |
| `villageSubwayBenchBlock`    | блок            | `minecraft:oak_stairs` | Сиденье скамей, ставимых на платформе станции и рядом с головой её лестницы. Блок ступеней разворачивается спиной к линии и читается как скамья; годится любой блок. Пусто — скамей нет                                                                                                                                                                                                                               |
| `villageSubwayBenchEndBlock` | блок            | `minecraft:oak_log`    | Подлокотники по краям станционной скамьи. Пусто — сиденье остаётся голым с обоих концов                                                                                                                                                                                                                                                                                                                               |
| `villageSubwayBenchLength`   | int, от 0 до 32 | `5`                    | Какой длины станционная скамья, вместе с подлокотниками. `0` убирает скамьи                                                                                                                                                                                                                                                                                                                                           |
| `villageSubwayStation`       | текст           | пусто                  | Структура из папки structures пака, используемая как станция: её шахта, лестницы и вход с улицы. Постройте её вручную в мире, сохраните блоком-конструктором и скопируйте файл в пак: её сплошные ячейки укладываются, а воздушные вырезаются, так что станция — это сама постройка, а не её описание. Пусто — станций нет вовсе, а имя, которое не удаётся загрузить, даёт одну ошибку в логе, и станции не строятся |
| `villageSubwayStationFoot`   | int, от 0 до 64 | `4`                    | Сколько слоёв в основании постройки станции кладётся один раз, до той части, что повторяется. Здесь лежат пол и проход на платформу                                                                                                                                                                                                                                                                                   |
| `villageSubwayStationRepeat` | int, от 0 до 64 | `12`                   | Сколько слоёв постройки станции повторяются, чтобы одна постройка подошла любой глубине: шахта растёт целыми копиями этой полосы, а коридор вбирает остаток. Это должен быть полный оборот лестницы, иначе марши не сойдутся. `0` никогда не наращивает постройку                                                                                                                                                     |

**Станции.** Линия метро получает станции, только если `villageSubwayStation` называет постройку, которая загружается: при пустом значении нет ни зала, ни лестницы, ни входа, а имя, которое не удаётся загрузить, даёт одну ошибку в логе, и станции не строятся. С заданной постройкой линия получает станцию на ряду первого колодца города, как только заданы `villageSubwayStationLength` и `villageSubwayPlatformWidth`, и дальнейшие через каждые `villageSubwayStationRun` блоков вдоль неё. Каждая сдвигается до 48 блоков в обе стороны, чтобы найти место под свою постройку рядом с улицей, идущей вдоль линии на всю длину этого места, в стороне от всех улиц, колодцев и площадей и не ближе длины станции плюс семь блоков от уже занятой станции; участок на этом месте уступает его, а станция без такого места пропускается. Линия, за которой не осталось ни одной станции, не открывает зала, так что зала без входа на ней не бывает. Зал держится ровным по всей длине: это полотно, раскрытое на `villageSubwayPlatformWidth` с каждой стороны, выстланное `villageSubwayPlatformBlock`, обнесённое стенами и сводом из облицовки туннеля, освещённое собственными `villageSubwayTunnelLightBlock` и `villageSubwayTunnelLightRun` туннеля и заложенное поперёк прохода с обоих торцов. С платформы проход ведёт к постройке станции, которая поднимается к улице рядом с дорогой, но никогда не под ней; она выходит на высоте ближайшей улицы в пределах восьми блоков, причём на той высоте, которую эта улица держит по земле, а не на высоте настила или пандуса над ней, или на высоте земли, если улицы нет, и пропускается при строительстве города там, где это меньше трёх блоков над платформой, где постройка не осиливает подъём даже выросшей или где её проход к платформе вышел бы длиннее 32 блоков; причину пишет лог. Землю между этой улицей и постройкой выводят на ту же высоту, досыпая там, где она обрывается, и расчищая над ней, чтобы на станцию можно было войти с дороги. На платформе стоит скамейка из `villageSubwayBenchBlock` с подлокотниками из `villageSubwayBenchEndBlock` длиной `villageSubwayBenchLength`.

**Постройка станции вручную.** `villageSubwayStation` называет файл структуры, используемый как станция; так пак поставляет форму, которую кто-то построил, а не описанную в настройках. Постройте её в мире, сохраните её блоком-конструктором (размером на всю станцию вместе с воздухом, с включённым параметром «Учитывать сущности»), скопируйте файл из папки мира `generated/<namespace>/structures/` в папку пака `<namespace>/structures/` и положите в пак. Там, где станция открыта, используйте воздух, а не пустой блок: её блоки укладываются так, как построены, губки становятся облицовкой туннеля, воздушные ячейки вырезаются, а всё, что в ней стоит, вагонетка или стойка для брони, появляется вместе с ней. Она ставится от угла места под станцию. Одна постройка годится на любую глубину, потому что её середина повторяется: `villageSubwayStationFoot` слоёв внизу укладываются один раз, с полом и выходом на платформу, затем целые копии следующих `villageSubwayStationRepeat` слоёв складываются друг на друга, пока постройка не достанет до улицы. Эта полоса должна быть целым витком лестницы, иначе марши не сойдутся там, где встречаются две копии. Коридор высотой в два блока ведёт от выхода вниз к платформе и поворачивает вдоль зала там, где спуск слишком длинен для прямого пути; над верхом постройки земля расчищается на восемь блоков вверх, ограждение из `villageSubwayRailingBlock` окружает проём на уровне улицы, а рядом стоит скамейка. Постройка, которую не удаётся загрузить, не даёт станций нигде и оставляет одну ошибку в логе; станция, которую её постройка не выводит к улице, пропускается ещё при планировке города, без зала, и лог пишет причину. У постройки есть свой проём на улицу.

#### Железнодорожные связи

*деревни и города*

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

| Настройка                      | Тип                | По умолчанию | Что делает                                                                                                                                                                                              |
| ------------------------------ | ------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | `true` или `false` | `false`      | `true`: соединяет соседние города, чьи первые линии смотрят друг на друга через шов. Нужен `villageRailLines`, или `villageSubwayLines` в паке без наземных линий. `false`: связи через шов не строятся |
| `villageRailLinkLeast`         | int, 0 и больше    | `128`        | Самая короткая прокладываемая связь — ответвление, магистраль и ответвление вместе, в блоках                                                                                                            |
| `villageRailLinkMost`          | int, 0 и больше    | `1024`       | Самая длинная прокладываемая связь — ответвление, магистраль и ответвление вместе, в блоках                                                                                                             |
| `villageRailLinkBridgeMost`    | int, 0 и больше    | `96`         | Самый длинный мост, который может понадобиться связи. Связь через более широкую воду или более глубокий провал не прокладывается                                                                        |
| `villageRailLinkTunnelMost`    | int, 0 и больше    | `192`        | Самый длинный туннель, который может понадобиться связи там, где `villageRailTunnelBlock` пробивает туннели. Связь, которой пришлось бы бурить дальше, не прокладывается                                |
| `villageRailLinkStation`       | текст              | `both`       | Станция на каждом ответвлении прямо перед магистралью: `both` кладёт платформу по обе стороны линии, `one` — одну платформу слева от поезда, идущего к магистрали, `none` не строит станций             |
| `villageRailLinkStationLength` | int, 0 и больше    | `16`         | Сколько рядов в длину занимают платформы. `0` не строит станций                                                                                                                                         |
| `villageRailLinkPlatformWidth` | int, 0 и больше    | `3`          | Ширина каждой платформы в блоках                                                                                                                                                                        |
| `villageRailLinkPlatformBlock` | блок               | пусто        | Блок, из которого построены платформы. Пусто — каменные кирпичи                                                                                                                                         |

**Что такое связь.** Железнодорожные связи объединяют соседние города в одну сеть. Города закладываются по одному на ячейку городской сетки (`villageCitySpacing`), и связь проходит по шву между двумя ячейками: первая линия каждого города продолжается за свой конец ответвлением прямо до шва и встречает под прямым углом магистраль, проложенную вдоль шва. Магистраль идёт от одного ответвления до другого и никогда дальше них. Нужен `villageRailLines`, или `villageSubwayLines` в паке без наземных линий, и по умолчанию `false`.

**Какие города связываются.** Два города связываются, только если они стоят в соседних ячейках, их первые линии идут по оси, пересекающей шов между ними, и вся связь, измеренная по пути от колодца до колодца, имеет длину от `villageRailLinkLeast` до `villageRailLinkMost` блоков. Каждая часть этого решения выводится из сида и мест двух городов, поэтому оно выходит одинаковым, какой бы город или какой бы чанк ни появился первым. Связь, которую нельзя построить целиком, не прокладывается вовсе и никогда не строится наполовину: та, которой нужен мост или туннель длиннее разрешённого, которая вышла бы за границу мира, наткнулась бы на лесной особняк, поставила бы два города ближе, чем позволяет `structureSeparation`, или подвела бы примыкание слишком близко к углу ячеек. Магистраль прокладывается только к городу, который действительно заложен: если ограничение вроде `structureMost` не даёт соседу появиться или он остаётся слишком маленьким, не строится ни половина магистрали, ни ответвление за собственный конец города. Закреплённые города связываются так же, по одному на ячейку; ячейка с двумя закреплёнными городами не связывает ни один. Другие города, разрастаясь, держатся в стороне от ответвлений и магистрали связи так же, как держатся в стороне друг от друга.

**Уклон.** Ответвления и магистрали — это железнодорожные линии, и их уклон, эстакады, туннели и переезды устроены точно так же, как у городской линии, с `villageRailClimb` и настройками эстакад и туннелей выше. Там, где ответвление встречает магистраль, обе лежат ровно, как и станция рядом.

**Примыкание.** Ответвление вливается только в ближний путь магистрали. Этот путь разорван там, где в него упирается середина ответвления, левый путь ответвления сворачивает в него налево, правый — направо, а дальний путь идёт прямо насквозь. С двумя путями, магистраль сверху, ответвление подходит снизу:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` — полотно, `o` — путь. Там, где два ответвления пришли бы в нескольких блоках друг от друга, первая линия второго города сдвигается вровень с первой, и они встречаются на перекрёстке: каждое ответвление, как и выше, вливается только в свой ближний путь, оба пути магистрали разорваны напротив середины ответвления, и ни один рельс не пересекает другой:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

У однопутной магистрали нет второго пути для другого ответвления, поэтому связь, чьи ответвления встретились бы лоб в лоб на одном пути, не прокладывается. С одним путём путь ответвления сворачивает в путь магистрали налево, а путь магистрали за этой кривой упирается в неё. Кривые ставятся с заданной формой, поэтому ванильные рельсы поворачивают ровно там, где нарисовано примыкание, и больше нигде.

**Станции.** Последние ряды ответвления перед примыканием — это станция: платформы из `villageRailLinkPlatformBlock` вровень с рельсом, огороженные по внешнему краю `villageSubwayRailingBlock`, со скамьёй из `villageSubwayBenchBlock` посередине каждой платформы.

**Метро.** В паке только с линиями метро связь несёт первую линию метро города. Линия выходит из-под земли навстречу магистрали по пандусу длиной `villageSubwayDepth`, умноженное на `villageSubwayClimb` рядов, и достигает станции и примыкания уже на поверхности; такой город связывается только с одной стороны — с той, где связь короче, а магистраль наземная и строится из настроек `villageRail`. Там, где ответвлению не хватает места для этого пандуса и станции, магистраль сама спускается к метро: вся связь — ответвления и магистраль — остаётся под землёй на глубине `villageSubwayDepth`, строится из настроек `villageSubway` и сходится в том же примыкании, без станции.

#### Деревенское убранство

*деревни и города*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Настройка             | Тип               | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| --------------------- | ----------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | список `name=вес` | пусто        | Рассыпает собственную генерацию пака по обочинам городских улиц, например `mypack:street_flowers=2`. Имя — ключ реестра worldgen, вес — доля мест этой записи, а `empty=вес` — доля мест, оставленных пустыми; запись, не записанная как `name=вес`, пропускается. Обочина с каждой стороны улицы разыгрывает список через каждые villageDecorSpacing блоков, по умолчанию три, на земле там, как бы высоко она ни лежала, но не в туннеле, не под участком, не на площади и не ближе двух блоков к двери. Пусто — не разбрасывается ничего |
| `villageDecorSpacing` | int, от 1 до 16   | `3`          | Шаг между местами декора вдоль каждой стороны улицы, в блоках. Ограничен диапазоном от 1 до 16. Шаблон шире шага может теснить соседний                                                                                                                                                                                                                                                                                                                                                                                                     |

### Structures

*что делает каждая группа*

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

Эту группу решает `control.structures`. Отключение ванильных структур, их шаг, разделение, расстояние от точки появления, биомы, спавны, закрепления и адаптация рельефа.

| Настройка                       | Тип                                           | По умолчанию                                                             | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------------- | --------------------------------------------- | ------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | список                                        | пусто                                                                    | Как далеко друг от друга засеваются ванильные структуры, в чанках, записями структура=чанки: имена 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities и villages либо любой id набора структур вроде pillager_outposts. Для mineshafts число — один чанк из стольких; для strongholds — расстояние между кольцами. Адские крепости держат свою сетку, до которой шаг для netherbridges не достаёт                                                                                                                                                                                                                                                                                                                                                         |
| `structureSeparation`           | список                                        | пусто                                                                    | Насколько близко могут быть две структуры одного вида, в чанках, записями структура=чанки; для strongholds это разброс кольца. Храмы, mineshafts и netherbridges держат своё разделение, до которого это не достаёт. Для monuments разделение, не меньшее шага, снижается до шага минус один, и лог сообщает об этом                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureMost`                 | список                                        | пусто                                                                    | Наибольшее число деревень в измерении, записью villages=число (например villages=100); остальные структуры не ограничиваются: когда заложено столько деревень, ни один чанк не закладывает новую, кроме чанков, закреплённых через structureAt. `0` или отсутствие записи не задаёт потолка                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structureSpawners`             | список `structure=entity`                     | пусто                                                                    | Что порождает спавнер внутри ванильной структуры; через запятую — случайный выбор для каждого спавнера. Ставят спавнер четыре: подземелья, шахты, адские крепости и крепости                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structureMinDistanceFromSpawn` | список                                        | пусто                                                                    | Как далеко от точки появления мира структура начинает генерироваться, в блоках, записями структура=блоки. Отсчёт идёт от точки появления мира; пока новый мир её ещё выбирает, — от `worldSpawn` пака, если он задан, иначе от начала координат мира                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureBiomes`               | список                                        | пусто                                                                    | Где может генерироваться структура, записями структура=биом,биом с id биомов, названиями, которые показывает игра, вроде Birch Forest, голыми ванильными именами вроде desert или типами биомов вроде SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structureBiomesAreBlacklist`   | список `structure=true` или `structure=false` | пусто                                                                    | Направление списка биомов для каждой структуры                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `structureSpawns`               | список                                        | пусто                                                                    | Мобы, которых спавнит структура, что бы ни говорил биом, записями структура=namespace:entity:вес:наименьшее:наибольшее, через запятую. Список целиком заменяет собственный список мобов структуры, какого бы вида ни был каждый моб; пустой список после = не спавнит ничего                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structureAt`                   | список `structure=x,z`                        | пусто                                                                    | Закрепляет структуру в точном месте. См. [Структуры в точных местах](07-generating-the-world.md#структуры-в-точных-местах)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureAdaptation`           | список                                        | особняки `beard_thin`; остальные структуры сохраняют ванильную адаптацию | Как рельеф приспосабливается к структуре, записями структура=режим с режимами none, bury, beard_thin, beard_box и encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `terrainAdaptation`             | boolean                                       | `false`                                                                  | `true`: прокладывать собственные городские улицы RDPL, посаженные в рельеф, а не стоящие на сваях над каждой впадиной, и читать вместе с ними настройки villagePath и villageRail. Меняет рельеф, так что мир, созданный с `true`, отличается от созданного без. Города размещаются так, как задаёт villageCitySpacing, а при 0 не появляется ни одного. `false`: собственные городские улицы RDPL не прокладываются                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePieces`                 | список                                        | пусто                                                                    | Названные здесь участки деревень, по одному на строку, полным id файла villages вроде mypack:smithy, его голым именем или именем структуры, которую строит участок-шаблон. Пока villagePiecesAreBlacklist в значении `true`, названная здесь структура к тому же остаётся пустой, где бы игра её ни загружала, включая дома деревень самой игры, например minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePiecesAreBlacklist`     | boolean                                       | `true`                                                                   | `true`: участки из villagePieces блокируются. `false`: строятся только эти участки                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageBlocks`                 | список                                        | пусто                                                                    | Блоки, из которых строятся участки деревень, парами оригинал=замена, minecraft:cobblestone=mypack:ruby_brick. Любая сторона может нести состояние в квадратных скобках, которому оригинал тогда должен точно соответствовать. Пара может добавить шанс из 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, разыгрываемый от сида мира там, где кладётся блок, at=блок, чтобы действовать только там, где стоит этот блок, и under=блок — только над ним. Пары без шанса и условия применяются первыми, так что пара с условием может состарить их результат. Правило действует на поля и на дома деревень самой игры, которые строит город; улицы, колодцы, фонари и структуры ваших участков-шаблонов не затрагиваются никогда. Пусто — каждый блок остаётся таким, каким кладётся |

### Spawning

*что делает каждая группа*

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

Эту группу решает `control.spawning`. Лимиты спавна мобов, частота враждебного спавна и предел света.

| Настройка                     | Тип                       | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------- | ------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | число, от 0.0 до 4.0      | `1.0`        | Множитель появления враждебных на поверхности днём, `1.0` — ваниль, так что дневное появление на поверхности можно отключить, не трогая пещеры                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `surfaceNightMonsterRate`     | число, от 0.0 до 4.0      | `1.0`        | То же для поверхности ночью                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `undergroundDayMonsterRate`   | число, от 0.0 до 4.0      | `1.0`        | То же под землёй днём                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `undergroundNightMonsterRate` | число, от 0.0 до 4.0      | `1.0`        | То же под землёй ночью                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `monsterCap`                  | int, от -1 до 1000        | `-1`         | Сколько враждебных может быть загружено одновременно. В ванили 70, а `-1` оставляет как есть                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `creatureCap`                 | int, от -1 до 1000        | `-1`         | То же для мирных животных. В ванили 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `ambientCap`                  | int, от -1 до 1000        | `-1`         | То же для летучих мышей и подобных. В ванили 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `waterCreatureCap`            | int, от -1 до 1000        | `-1`         | То же для спрутов. В ванили 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `monsterSpawnLight`           | int, от -1 до 15          | `-1`         | Самый яркий блочный свет, при котором враждебный моб ещё может появиться, поверх ванильных проверок. -1 оставляет ванильное правило. Спавнеров не касается                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `skyAnimals`                  | boolean                   | `true`       | `true`: появляются ли мобы, кроме монстров, естественным образом на небесной земле над ванильным рельефом, прежде всего на небесных островах. `false`: оставляет животных, летучих мышей и любых других мобов, кроме монстров, на земле внизу. Спавнеров не касается                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `threatItems`                 | список                    | пусто        | Предметы, повышающие уровень угрозы игрока, записями item=уровень,число с необязательным ,each или ,batch в конце, например minecraft:diamond_sword=5,1 или minecraft:diamond=1,16,batch. Each, по умолчанию, добавляет уровень за каждый предмет в руках, считая не больше числа; batch добавляет уровень один раз за каждое число предметов. Число сверх размера стопки предмета урезается до размера стопки. Носитель — каждая загруженная сущность с предметами: основной инвентарь, броня и вторая рука игрока, брошенная стопка, всё, у чего есть инвентарь предметов, вроде мула с сундуком или грузовой вагонетки, и предметы в руках и броня других мобов. Пусто — уровень угрозы выключен. |
| `threatLevels`                | список                    | пусто        | Счёт, с которого начинается каждая полоса, по возрастанию, так что `10, 25, 50` даёт три полосы. Пусто — уровень угрозы выключен                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `threatMost`                  | int, от -1 до 100000      | `-1`         | Ограничивает счёт. `-1` — без ограничения                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `threatSpawnRate`             | число, от 0.0 до 8.0      | `1.0`        | Масштабирует появление враждебных в пределах 128 блоков от носителя в верхней полосе, поверх остальных множителей; нижние полосы берут пропорциональную долю                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatNotice`                | число, от 0.0 до 64.0     | `0.0`        | На сколько блоков дальше враждебные мобы, включая ванильных, видят носителя в верхней полосе; тоже распределяется по нижним полосам                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `threatSays`                  | список `полоса=сообщение` | пусто        | Строки, показываемые жёлтым, когда полоса самого игрока меняется; полоса `0` — строка для падения ниже первой                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

### Bedrock

*что делает каждая группа*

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

Эту группу решает `control.bedrock`. Плоский бедрок и его списки измерений и биомов.

| Настройка                           | Тип                     | По умолчанию                                                                             | Что делает                                                                                                                                                                                                              |
| ----------------------------------- | ----------------------- | ---------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                 | `false`                                                                                  | `true`: заменяет неровный бедрок у дна мира ровными слоями. Только новые чанки, если только `flatBedrockRetrogen` не `true`. `false`: бедрок остаётся неровным                                                          |
| `flatBedrockDimensions`             | список                  | `["minecraft:overworld"]`                                                                | Измерения, в которых выравнивается, по id. Пустой список означает все. Измерение, которое другой мод определяет в файле измерения, тоже работает по id; созданное в коде пишет предупреждение в лог и остаётся как есть |
| `flatBedrockDimensionsAreBlacklist` | boolean                 | `false`                                                                                  | `true`: выравнивание пропускает названные измерения. `false`: действует только на них                                                                                                                                   |
| `bedrockLayers`                     | int, от 1 до 5          | `1`                                                                                      | Сколько слоёв бедрока остаётся                                                                                                                                                                                          |
| `flatBedrockBiomes`                 | список имён биомов      | пусто                                                                                    | Биомы, в которых выравнивается, по понятному или регистровому имени. Пусто — любой биом                                                                                                                                 |
| `flatBedrockBiomesAreBlacklist`     | boolean                 | `false`                                                                                  | `true`: выравнивание пропускает названные биомы. `false`: действует только на них                                                                                                                                       |
| `flatBedrockRoof`                   | boolean                 | `false`                                                                                  | `true`: выравнивает и потолок из бедрока там, где он у измерения есть, например крышу Нижнего мира. `false`: потолок остаётся как есть                                                                                  |
| `flatBedrockFiller`                 | блок                    | пусто                                                                                    | Чем заменяется убранный бедрок. Пусто — выбор по измерению: камень, адский камень, камень Края                                                                                                                          |
| `flatBedrockFillers`                | список `dimension=блок` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Заполнитель для отдельного измерения; перекрывает `flatBedrockFiller` для названных измерений                                                                                                                           |
| `flatBedrockBiomeTypes`             | список                  | пусто                                                                                    | Типы биомов, в которых выравнивается бедрок, вместе с `flatBedrockBiomes`: тег биома, например `minecraft:is_ocean`, или имя типа из 1.12.2, например `OCEAN`. `flatBedrockBiomesAreBlacklist` действует и на них       |
| `flatBedrockRetrogen`               | boolean                 | `false`                                                                                  | `true`: выравнивает бедрок и в уже существующих чанках. Каждый чанк обрабатывается один раз и это запоминает; отменить нельзя — исходный рисунок нигде не записан. `false`: существующие чанки сохраняют свой бедрок    |
| `flatBedrockRetrogenKey`            | текст                   | `0000`                                                                                   | Измените, чтобы каждый чанк снова стал пригоден для выравнивания бедрока                                                                                                                                                |

### Замедление вдали

*что делает каждая группа*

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

Эту группу решает `control.entities`. Замедленный темп сущностей вдали от всех игроков.

| Настройка             | Тип                | По умолчанию              | Что делает                                                                                                                                                                                                                                                                                                                                        |
| --------------------- | ------------------ | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | boolean            | `true`                    | `true`: тикать сущности вдали от всех игроков реже. Ничто не остаётся без тиков, они лишь идут в более медленном темпе. `false`: каждая сущность тикает в полном темпе                                                                                                                                                                            |
| `slowedKinds`         | список             | `["items", "experience"]` | Каким видам достаётся меньше тиков: items, experience, projectiles, последнее значит стрелы, трезубцы, брошенные снежки, яйца, зелья, пузырьки опыта и жемчуг Края, а также плевки лам. Всё, что думает само, замедляется всегда, не называясь здесь: оно реже выбирает, что делать дальше, но движется каждый тик. Машины не замедляются никогда |
| `slowDistance`        | int, от 64 до 4096 | `192`                     | На каком удалении от ближайшего игрока, в блоках, чанк замедляется. Игра перестаёт сообщать игроку о большинстве сущностей дальше 64, так что меньше нельзя                                                                                                                                                                                       |
| `slowRate`            | int, от 1 до 20    | `4`                       | Один тик из стольких достаётся замедленному чанку. 1 — вообще без замедления, 20 — раз в секунду                                                                                                                                                                                                                                                  |
| `neverSlowed`         | список             | пусто                     | Сущности, которых не трогают, как бы далеко они ни были, в виде namespace:name                                                                                                                                                                                                                                                                    |
| `slowRecheck`         | int, от 1 до 100   | `20`                      | Как часто, в тиках, заново вычисляется расстояние до ближайшего игрока. Каждый игрок считается сам за себя, так что и одинокий вдалеке игрок сохраняет вокруг себя свою тихую область                                                                                                                                                             |

### Земля, удержание и что говорит мод

*что делает каждая группа*

Эту группу решает `control.chunks`. Радиус чанков спавна, предгенерация, ретроген и сброс, строки приветствия, карточка сообщений и всплывающие уведомления игры.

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

| Настройка                     | Тип                  | По умолчанию                             | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------------------- | -------------------- | ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | boolean              | `false`                                  | `true`: догонять существующие чанки по записям генерации с \"retrogen\": true. `false`: уже существующие чанки не трогаются. Чанки помечаются при генерации в любом случае, так что значение `true`, поставленное позже, затрагивает только чанки старше пака                                                                                                                                                                                                                                                                                                                                                           |
| `adoptExistingChunks`         | boolean              | `false`                                  | `true`: считать уже существующие чанки сгенерированными этим паком, помечая их вместо того, чтобы оставлять для retrogen. Задайте `true` при замене мода, который уже генерировал ту же руду, чтобы retrogen никогда её не удваивал. Добавленные позже записи генерации всё равно догоняют их. `false`: существующие чанки оставляются для retrogen                                                                                                                                                                                                                                                                     |
| `saysCard`                    | boolean              | `false`                                  | `true`: показывать строки, которые говорит этот мод, приветствие, сообщение о создании земли для игрока, вошедшего посреди работы, и её завершение (текущий ход остаётся на панели действий), а также строки угрозы, карточкой в правом нижнем углу вместо чата. Карточка выезжает, держится восемь секунд и гаснет, и показывается и поверх открытого экрана. `false`: строки показываются в чате                                                                                                                                                                                                                      |
| `saysIcon`                    | текст                | пусто                                    | Предмет, рисуемый на карточке, например minecraft:compass. Пусто — без предмета                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `saysColor`                   | текст                | пусто                                    | Цвет фона карточки в hex, например 1E2630. Пусто — тёмный сланец                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `saysImage`                   | текст                | пусто                                    | PNG из клиентских ресурсов пака, растянутый по карточке как её фон, например rubyworld:textures/gui/card.png, нарисованный поверх цвета. Пусто — без картинки                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `saysBackground`              | boolean              | `true`                                   | `true`: рисовать панель карточки, рамку и цветную полосу, а также тёмную подложку под приветствием и надписями во время ожидания. `false`: остаётся только текст со своей тенью и saysImage, если он задан                                                                                                                                                                                                                                                                                                                                                                                                              |
| `saysFont`                    | текст                | пусто                                    | Шрифт текста карточки в виде namespace:name, например rubyworld:runes для assets/rubyworld/font/runes.json пака. Пусто — шрифт RDPL                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `toasts`                      | boolean              | `false`                                  | `true`: показывать всплывающие уведомления игры в правом верхнем углу — о полученных достижениях и открытых рецептах, подсказки обучения и системные сообщения, в том числе от других модов. `false`: не показывается ни одно. Действует со следующего мира или сервера, на который вы входите. Шаблон мира может вместо этого перечислить виды, которые показываются                                                                                                                                                                                                                                                   |
| `hiddenToasts`                | список               | `["unsecure_server_warning"]`            | Уведомления, которые никогда не показываются, даже когда `toasts` показывает их вид. Уведомление самой игры называется своим id в нижнем регистре, любое другое — полным именем класса, в том числе из модов. Список сервера приходит каждому игроку при входе, а `unsecure_server_warning` появляется раньше него, поэтому решает собственный список игрока. Действует со следующего мира или сервера, на который вы входите. Шаблон мира задаёт тот же список как `hiddenToasts`                                                                                                                                      |
| `pregenOnNewWorld`            | int, от 0 до 8192    | `0`                                      | Как далеко вокруг точки появления, в чанках, у мира создаётся земля до того, как кто-либо начнёт играть. Игра сама создаёт 12 чанков вокруг точки появления, так что 12 — нижняя граница, и 0 означает именно её, а не отсутствие: земля, которую игра всё равно построила бы, принимается и освещается за один проход, вместо того чтобы подтекать следом. Поднимайте, чтобы дотянуться дальше, чем это делает игра                                                                                                                                                                                                    |
| `pregenToBorder`              | boolean              | `false`                                  | `true`: создавать землю нового мира до его границы мира вместо заданного числа чанков, с центром на границе, а не на точке появления. Мир, чью границу никогда не сдвигали, не имеет границы, до которой дотягиваться, и пропускается. `false`: земля создаётся на заданное число чанков вокруг точки появления                                                                                                                                                                                                                                                                                                         |
| `pregenAllDimensions`         | boolean              | `false`                                  | `true`: создавать землю каждого измерения, которое держит сервер, включая модовые, Верхний мир первым, остальные в порядке id, вместо только тех, что в pregenDimensions. Названные в pregenDimensionsWhenEntered всё равно оставляются первому посетителю. `false`: создаются только измерения из pregenDimensions                                                                                                                                                                                                                                                                                                     |
| `pregenResume`                | boolean              | `false`                                  | `true`: продолжается остановленный или прерванный прогон с того места, где встал, при следующей загрузке мира, а не начинается заново. `false`: начинается заново                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenChunksInFlight`        | int, от 1 до 512     | `32`                                     | Сколько чанков прогон создания земли запрашивает у игры за раз. Больше — потоки генерации заняты плотнее, а сервер хуже отзывается тем, кого держат смотреть                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `pregenBackup`                | boolean              | `false`                                  | `true`: копирует мир в нетронутую резервную копию, как только предгенерация закончена, пока игроки ещё удерживаются. Копия — это то, что восстановит сброс, а копия, паки которой больше не совпадают с загруженными, выбрасывается и создаётся заново. `false`: резервная копия не создаётся                                                                                                                                                                                                                                                                                                                           |
| `resetClearsEntities`         | boolean              | `true`                                   | `true`: удаляет каждую сущность, кроме игроков, при сбросе карты. `false`: сущности остаются на месте                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetClearsScores`           | boolean              | `true`                                   | `true`: возвращает каждую цель, которую ведёт пак, к нулю при сбросе карты, чтобы новый матч начинался с нуля. Сами команды сохраняются. `false`: счёт остаётся как был                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `resetClearsInventory`        | boolean              | `false`                                  | `true`: опустошает инвентарь каждого игрока, включая броню и вторую руку, при сбросе карты. `false`: инвентари сохраняются                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `resetClearsExperience`       | boolean              | `false`                                  | `true`: возвращает опыт каждого игрока к нулевому уровню при сбросе карты. `false`: опыт сохраняется                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `spawnChunkRadius`            | int, от 0 до 1024    | `128`                                    | Как далеко от точки появления, в блоках, чанки держатся загруженными независимо от того, есть ли там игрок, с округлением до целых чанков как (блоки + 8) / 16 в каждую сторону, так что 128 держит 8 чанков в каждую сторону. При старте мира Верхний мир подготавливает квадрат на 4 чанка шире в каждую сторону, прежде чем сервер будет готов, при 128 это 25 на 25 чанков. 0 ничего не подготавливает и не держит, так что область спавна выгружается, как любое другое место. RDPL держит чанки своими тикетами, поэтому на 1.21.1 игровое правило spawnChunkRadius ни на что не влияет, пока действует этот ключ |
| `spawnChunkRadii`             | список               | пусто                                    | Радиус для Верхнего мира в виде dimension=blocks, например minecraft:overworld=64; перекрывает spawnChunkRadius. Спавн-чанки есть только у Верхнего мира, так что запись для любого другого измерения ничего не меняет                                                                                                                                                                                                                                                                                                                                                                                                  |
| `welcomeSays`                 | список               | `[WELCOME]`                              | Строки приветствия, показываемые зелёным при каждом входе и после предгенерации. Голая запись — строка для всех мест; запись dimension=message перекрывает её для этого измерения и заодно приветствует каждое прибытие туда, например minecraft:the_nether=Welcome to the Nether!. Пустое сообщение после = заглушает это измерение; пустой список не показывает ничего. С этим значением по умолчанию говорит на языке каждого игрока                                                                                                                                                                                 |
| `pregenBorderLimit`           | int, от 1 до 1875000 | `8192`                                   | Самое далёкое, куда может доставать граница, в чанках в каждую сторону, прежде чем создание земли до неё отклоняется. Это здесь, чтобы ошибка не работала неделями, а не для того, чтобы её поднимать, и пак не может это задать. Квадрат в 8192 вмещает 268 миллионов чанков **Только конфиг.**                                                                                                                                                                                                                                                                                                                        |
| `pregenDimensions`            | список               | `["minecraft:overworld"]`                | В каких измерениях у нового мира создаётся земля, по id, в заданном порядке, одно за другим                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `pregenDimensionsWhenEntered` | список               | пусто                                    | Измерения, чья земля создаётся не заранее, а когда кто-то впервые в них ступит, до той же дальности, удерживая всех так же до конца. Названное и здесь, и в pregenDimensions просто создаётся заранее                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenRunningSays`           | текст                | `World pregeneration running, %d%% done` | Сообщение о ходе, которое видят игроки, пока мир генерируется, где %d — процент, а второй %s — измерение. Пусто — ничего не сообщает. С этим значением по умолчанию говорит на языке каждого игрока                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pregenFinishedSays`          | текст                | `World pregeneration finished`           | Сообщение, которое видят игроки, когда генерация закончена. Пусто — ничего не сообщает. С этим значением по умолчанию говорит на языке каждого игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenStoppedSays`           | текст                | `World pregeneration stopped`            | Сообщение, которое видят игроки, когда генерация остановлена раньше времени. Пусто — ничего не сообщает. С этим значением по умолчанию говорит на языке каждого игрока                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `pregenSpectatingSays`        | текст                | `Spectating until the world is ready`    | Сообщение посреди экрана, которое видят игроки, пока их держат наблюдателями во время генерации мира. Пусто — ничего не показывается. С этим значением по умолчанию говорит на языке каждого игрока                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pregenLogo`                  | текст                | `center`                                 | Где стоит логотип, когда предгенерация завершена: left, center или right, над текстом посреди экрана. Показывается всегда; неизвестное слово читается как center                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenBackupSays`            | текст                | `Pack requested world backup`            | Сообщение посреди экрана, которое видят игроки, пока копируется эта резервная копия. Пусто — ничего не показывается                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `resetSays`                   | текст                | `Pack requested map reset`               | Строка в середине экрана, показываемая игрокам, пока /rdpl reset возвращает карту. Пусто — сброс проходит тихо                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `resetSendsTo`                | текст                | `spawn`                                  | Куда сброс помещает игроков: spawn, позиция как x,y,z или dimension:x,y,z, чтобы отправить их в другой мир                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `resetRuns`                   | текст                | пусто                                    | Функция, запускаемая после того, как сброс очистил карту, названная namespace:path. Пусто — ничего не запускается                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

### Пустой мир

*что делает каждая группа*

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

Эту группу решает `control.voidWorld`. Генерация пустого мира и его площадка.

| Настройка                         | Тип                   | По умолчанию              | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| --------------------------------- | --------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean               | `false`                   | `true`: генерировать перечисленные измерения как пустое пространство с площадкой в точке появления и без ничего живого, через созданный пресет для трёх ванильных и через собственные файлы измерений пака; любое другое перечисленное измерение опустошается при создании его земли. Выбор сохраняется с миром при его создании, поэтому установка `true` или `false` позже оставляет существующий мир как был. `false`: измерения генерируются как обычно |
| `voidWorldDimensions`             | список                | `["minecraft:overworld"]` | Какие измерения делаются пустыми, по id. Пусто — ни одно, или все измерения, если voidWorldDimensionsAreBlacklist в значении `true`. Измерение, которое другой мод определяет в файле измерения, тоже работает по id, через созданную замену этого файла; созданное в коде пишет предупреждение в лог и остаётся как есть                                                                                                                                   |
| `voidWorldDimensionsAreBlacklist` | boolean               | `false`                   | `true`: названные измерения как раз и оставляют в покое. `false`: пустыми делаются только названные измерения                                                                                                                                                                                                                                                                                                                                               |
| `voidPlatformBlock`               | блок                  | `minecraft:stone`         | Из чего сделана площадка                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `voidPlatformHeight`              | int, от -2032 до 2031 | `64`                      | На каком y стоит площадка                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `voidPlatformSize`                | int, 1 и больше       | `9`                       | Ширина площадки; округляется вниз до нечётного числа, чтобы она стояла по центру точки появления                                                                                                                                                                                                                                                                                                                                                            |
| `voidWorld`                       | текст                 | `default`                 | Генерация пустого мира и его площадка [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                |

### Дракон

*что делает каждая группа*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Настройка     | Тип     | По умолчанию | Что делает                                                                                                                                                                                                                        |
| ------------- | ------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | boolean | `true`       | `true`: всё это происходит вообще: дракон, его полоса, кристаллы, фонтан, на котором он стоит, и возрождение, которое игрок запустил бы кристаллами Края. Принадлежит группе `structures`. `false`: ничего из этого не происходит |

`dragonFight` принадлежит группе `structures` и решает, происходит ли всё это вообще. Дракон, его полоса, кристаллы, фонтан под ним и возрождение, которое игрок запустил бы кристаллами Края. Опустошённый Край обходится без него, пока пак не попросит, а обычный Край его имеет, пока пак не скажет иначе, так что `dragonFight` стоит задавать в обе стороны.

[Содержание](../../HOWTO.md#русский) · [← Назад](08-game-modes.md) · [Далее →](09-control-2.md)
