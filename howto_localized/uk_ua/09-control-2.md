[Зміст](../../HOWTO.md#українська) · [← Назад](09-control-1.md) · [Далі →](10-other-mods.md)

## Що робить кожна група

*керування*

### Руди

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| Параметр                         | Тип                          | Типове значення | Що робить                                                                                                                                                                                                                                                                                 |
| -------------------------------- | ---------------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | логічне значення             | `false`         | `true`: забороняє будь-яким модам і Minecraft генерувати руду, окрім модів, названих у `oreWhitelist`. Досяжна лише генерація, що проходить через подію генерації руди Forge, а це Minecraft і більшість модів, але не всі. `false`: руда генерується як звичайно, і нічого не блокується |
| `oreWhitelist`                   | список ідентифікаторів модів | `["minecraft"]` | Моди, яким усе ще дозволено генерувати руди, поки `blockOres` є `true`                                                                                                                                                                                                                    |
| `oreTypes`                       | список типів руд             | немає           | До яких типів руд застосовується блокування, записаних як імена Forge, `COAL`, `IRON`. Порожній список означає кожен тип                                                                                                                                                                  |
| `oreTypesAreBlacklist`           | логічне значення             | `true`          | `true`: типи в `oreTypes` блокуються. `false`: генеруються лише ці типи                                                                                                                                                                                                                   |
| `blockOreDimensions`             | список цілих чисел           | немає           | Виміри, до яких застосовується блокування руди; порожньо означає всі. Вимір поза охопленням не зачіпається взагалі, тож руди іншого моду генеруються там, поки Верхній світ лишається заблокованим                                                                                        |
| `blockOreDimensionsAreBlacklist` | логічне значення             | `false`         | `true`: перелічені виміри лишаються недоторканими. `false`: зачіпаються лише перелічені виміри                                                                                                                                                                                            |
| `prospectItems`                  | список `item=entries`        | немає           | Предмети, що розвідують записи worldgen форми `vein`, коли гравець, що крадеться, ламає блок із таким предметом у руці. Формат запису наведено в абзаці нижче                                                                                                                             |
| `prospectItemsAreBlacklist`      | логічне значення             | `false`         | `true`: список кожного предмета містить записи, яких він не читає. `false`: список кожного предмета містить записи, які він читає                                                                                                                                                         |
| `prospectWear`                   | ціле число                   | `2`             | У скільки разів більше за звичайний знос коштує інструментові розвідувальне ламання. Найменше дозволене значення `2`, тобто подвійний знос, а предмет без міцності нічого не втрачає                                                                                                      |
| `prospectSlow`                   | ціле число                   | `2`             | У скільки разів довше гравець, що крадеться, з позначеним предметом ламає блок. `1` означає звичайну швидкість                                                                                                                                                                            |
| `prospectDrops`                  | логічне значення             | `false`         | `true`: блок, зламаний у режимі розвідки, усе одно дає здобич і досвід. `false`: зразок пропадає                                                                                                                                                                                          |

**Показання.** Запис `prospectItems` пишеться як `item=entry|entry[,radius in chunks]` або `item=*[,radius]` для кожного запису жили, радіус типово становить 8. Гравцеві, що крадеться й ламає блок із таким предметом у руці, для кожного запису, який той читає, повідомляють `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>` — один із восьми румбів від зламаного блока до найближчої засіяної жили, і ніколи не позицію; `at this location`, коли блок уже лежить у межах досяжності жили, і `No sign of anything here`, коли в радіусі нічого не засіяно. Руду називає `prospectAs` запису, а за його відсутності назва файлу. Показання відтворюють ті самі кидки, що робить генерація, тож вони правильні й для ще не створеної землі, а позначений предмет у підказці каже, що саме він розвідує.

### Біоми

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| Параметр                           | Тип                | Типове значення   | Що робить                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------- | ------------------ | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | логічне значення   | `false`           | `true`: забороняє генерацію кожного біому, окрім біомів модів із `biomeWhitelist`. Заблоковані біоми замінюються на готовій мапі біомів, а це єдиний спосіб дістатися океанів, грибних полів, варіантів Безплідних земель, джунглів, пагорбів і узбереж. Заблокуйте всі, і Верхній світ сам стане світом порожнечі. `false`: біоми генеруються як звичайно |
| `biomeWhitelist`                   | список id модів    | `minecraft`       | Моди, біоми яких і далі генеруються, поки `blockBiomes` є `true`. Біом пакета використовує простір імен пакета                                                                                                                                                                                                                                             |
| `biomeNames`                       | список назв біомів | немає             | Біоми, до яких це застосовується за назвою, хоч би якому моду вони належали і що б не казав білий список. Звична назва, яку показує гра, як-от `Birch Forest`, повна назва з реєстру, голий шлях, як-от `mesa`, або тип словника біомів `#`, у будь-якому регістрі літер                                                                                   |
| `biomeNamesAreBlacklist`           | логічне значення   | `true`            | `true`: назви в `biomeNames` блокуються. `false`: генеруються лише ці назви                                                                                                                                                                                                                                                                                |
| `blockBiomeDimensions`             | список цілих чисел | `0`, Верхній світ | Виміри, до яких застосовується блокування біомів. Порожній список означає всі                                                                                                                                                                                                                                                                              |
| `blockBiomeDimensionsAreBlacklist` | логічне значення   | `false`           | `true`: блокування пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                                                                                                                                                        |

`blockBiomes` і `biomeWhitelist` діють за модами, а `biomeNames` разом із `biomeNamesAreBlacklist` за назвами. Заблоковані біоми замінюються на готовій мапі біомів, а це єдиний спосіб дістатися океанів, грибних полів, варіантів Безплідних земель, джунглів, пагорбів і узбереж, бо їх обирають поза списками, які може редагувати мод. Заблокуйте кожен біом, і Верхній світ сам стане світом порожнечі. `blockBiomeDimensions` обмежує все це певними вимірами, порожньо означає всі, а `blockBiomeDimensionsAreBlacklist` перетворює цей список на виключення.

Окрім простих назв, `biomeNames`, `biomeWhitelist` і `flatBedrockBiomes` приймають записи-шаблони та складені записи. Цей приклад блокує Безплідні землі, кожен біом, назва якого закінчується на `ocean`, і кожен біом з `ocean` у назві, що є холодним або глибоким океаном:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Запис                    | Що збігається                                                                                                                                                               |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | Біоми, повна назва яких у реєстрі (наприклад, `minecraft:deep_ocean`) повністю збігається з шаблоном. У `biomeWhitelist` запис перевіряє біом, а не ідентифікатор його моду |
| `{"and": [<записи>]}`    | Біоми, яким відповідає кожен запис усередині                                                                                                                                |
| `{"or": [<записи>]}`     | Біоми, яким відповідає принаймні один запис усередині                                                                                                                       |

Запис усередині `and` або `or` — це проста назва у формах вище або інший об’єкт. Шаблон, що не є коректним регулярним виразом, записується в журнал з файлом, списком і шаблоном, а його запис ігнорується. Шаблон, що не збігається з жодним зареєстрованим біомом, теж записується в журнал. Повну таблицю дивіться на сторінці довідки.

#### Елементи генерації та озера за біомом

*що робить кожна група*

**Запис біома може прибрати елементи генерації світу та додати озеро.** Об’єкт `biomes` усередині `settings` приймає запис для кожного біома за його ідентифікатором, голим шляхом на кшталт `plains`, зрозумілою назвою або типом біома `#` на кшталт `#SANDY`. `remove_features` перелічує елементи, які перестають генеруватися в біомах, названих у записі. `lakes` додає в цих біомах озеро із вибраного блока.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| Ключ              | Тип                    | Типово | Що робить                                                                                                                                                                                                          |
| ----------------- | ---------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | список ідентифікаторів | немає  | Елементи, чия генерація скасовується в біомах, названих у записі. Ідентифікатор, якого немає в таблиці нижче, записується в журнал один раз разом з відомими ідентифікаторами і ігнорується                        |
| `lakes`           | об’єкт                 | немає  | Додає озеро з `block` у біомах, названих у записі; його ставить ванільний генератор озер після заселення чанка. Чанк, у якому є село, озера не отримує, так само як і ванільні водні озера                         |
| `lakes.block`     | ідентифікатор блока    | немає  | Блок, яким заповнюється озеро: `minecraft:water`, `minecraft:lava` або будь-який інший блок. Обов’язковий                                                                                                          |
| `lakes.chance`    | ціле число             | `4`    | Один чанк із цієї кількості отримує озеро, як ванільний `waterLakeChance`. `1` означає кожен чанк. Кожне озеро — це одна спроба у випадковому місці, а спроба, яка не знаходить місця для озера, нічого не ставить |

| Ідентифікатор елемента        | Що перестає генеруватися                |
| ----------------------------- | --------------------------------------- |
| `minecraft:tree`              | Дерева                                  |
| `minecraft:flower`            | Квіти                                   |
| `minecraft:grass`             | Висока трава та папороті                |
| `minecraft:dead_bush`         | Мертві кущі                             |
| `minecraft:mushroom`          | Гриби                                   |
| `minecraft:big_mushroom`      | Великі гриби                            |
| `minecraft:reed`              | Цукровий очерет                         |
| `minecraft:cactus`            | Кактуси                                 |
| `minecraft:sand`              | Ділянки піску                           |
| `minecraft:gravel`            | Ділянки гравію                          |
| `minecraft:clay`              | Ділянки глини                           |
| `minecraft:lily_pad`          | Листки кубишки                          |
| `minecraft:pumpkin`           | Ділянки гарбузів                        |
| `minecraft:desert_well`       | Криниці пустелі                         |
| `minecraft:ice_spike`         | Льодяні шипи                            |
| `minecraft:fossil`            | Скам’янілості                           |
| `minecraft:forest_rock`       | Мохисті валуни                          |
| `minecraft:lake_water`        | Водні озера                             |
| `minecraft:lake_lava`         | Лавові озера                            |
| `minecraft:dungeon`           | Підземелля                              |
| `minecraft:animals`           | Тварини, що з’являються разом із чанком |
| `minecraft:freeze`            | Поверхневий лід і шари снігу            |
| `minecraft:nether_fire`       | Вогонь у Незері                         |
| `minecraft:nether_glowstone`  | Скупчення світлокаменю в Незері         |
| `minecraft:nether_lava`       | Лава в Незері                           |
| `minecraft:nether_lava_small` | Малі кишені лави в Незері               |
| `minecraft:nether_magma`      | Магма в Незері                          |

Для елемента береться біом в одній точці чанка, що заселяється, тож чанк на межі біомів цілком підпорядковується цьому одному біому. `minecraft:lake_water` і `minecraft:lake_lava` зупиняють озера, які створює сам генератор світу, і залишають ті, які додає `lakes`.

### Генератори

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| Параметр                               | Тип                                    | Типове значення   | Що робить                                                                                                                                                                                                                                                                                  |
| -------------------------------------- | -------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockWorldGenerators`                 | логічне значення                       | `false`           | `true`: забороняє іншим модам генерувати через власні генератори світу, так моди додають те, чого події Forge ніколи не бачать: острови слизу, печерні кристали тощо. Власна генерація пакетів цього моду ніколи не блокується. `false`: генератори світу інших модів працюють як звичайно |
| `generatorWhitelist`                   | список id модів                        | `minecraft`       | Моди, яким і далі дозволено запускати власні генератори                                                                                                                                                                                                                                    |
| `blockedGenerators`                    | список id модів або частин назв класів | немає             | Окремі генератори, заблоковані безумовно, що б не казав білий список                                                                                                                                                                                                                       |
| `blockGeneratorDimensions`             | список цілих чисел                     | `0`, Верхній світ | Виміри, до яких це застосовується. Порожній список означає всі                                                                                                                                                                                                                             |
| `blockGeneratorDimensionsAreBlacklist` | логічне значення                       | `false`           | `true`: блокування пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                                                                                        |
| `generatorTypes`                       | список типів                           | немає             | Блокує за тим, що створює генератор, а не за тим, кому він належить: `ores`, `structures`, `flora`, `lakes`, `terrain` або `unknown` для тих, що ні до чого не підійшли                                                                                                                    |
| `generatorTypesAreBlacklist`           | логічне значення                       | `true`            | `true`: типи в `generatorTypes` блокуються. `false`: генеруються лише ці типи                                                                                                                                                                                                              |
| `generatorTypeMap`                     | список `pattern=type`                  | немає             | Типи для генераторів, яких не описує назва класу; шаблон є id моду або частиною назви класу генератора. Задані записи перевіряються раніше за вбудовані слова, тож вони також виправляють той, який слова прочитали хибно                                                                  |
| `logBlockedGenerators`                 | логічне значення                       | `true`            | `true`: записує в журнал кожен генератор із наданим йому типом, коли його блокують уперше. `/rdplserver generators` показує поточні підсумки за модами й типами. `false`: нічого не записується                                                                                            |

`blockWorldGenerators` забороняє іншим модам генерувати через власні генератори світу, так моди додають те, чого події Forge ніколи не бачать: острови слизу, печерні кристали тощо. `generatorWhitelist` залишає названі моди, `blockedGenerators` називає окремі генератори, а власна генерація пакетів цього моду ніколи не блокується. `blockGeneratorDimensions` обмежує це певними вимірами, а `blockGeneratorDimensionsAreBlacklist` інвертує список.

`generatorTypes` блокує за тим, що створює генератор, а не за тим, який мод ним володіє: `ores`, `structures`, `flora`, `lakes`, `terrain` або `unknown` для тих, що ні до чого не підійшли. `generatorTypesAreBlacklist` визначає напрям: якщо `generatorTypesAreBlacklist` є `true`, перелічені типи блокуються; якщо `generatorTypesAreBlacklist` є `false`, генеруються лише перелічені типи. Тип блокує незалежно від білого списку, так само як `oreTypes`, тож можна зупинити додавання руди кожним модом, залишивши його підземелля та дерева в спокої.

Тип визначається за назвою класу генератора, зіставленою з вбудованим списком слів для кожного типу. Це правильно читає більшість модів, `NetherOreGenerator` означає руди, `SlimeIslandGenerator` означає структури, але генератор із назвою, яка нічого не каже, як-от `SimpleGenHandler` від ProjectRed або `DEWorldGenHandler` від Draconic Evolution, виходить як `unknown`. `generatorTypeMap` виправляє такі вручну, по одному `pattern=type` на рядок, де шаблон є id моду або частиною назви класу генератора:

```
mrtjpcore=ores
deworldgenhandler=structures
```

Задані записи перевіряються раніше за вбудовані слова, тож вони також виправляють генератор, який слова прочитали хибно. Встановіть `logBlockedGenerators` у `true`, і кожен генератор записується в журнал із наданим йому типом під час першого блокування, а `/rdplserver generators` показує підсумки за модом і типом.

### Заміни

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| Параметр                                 | Тип                  | Типове значення | Що робить                                                                                                                                                                                                              |
| ---------------------------------------- | -------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | список `block=block` | немає           | Блоки, що замінюються в чанках, які вже існують, з необов’язковими метаданими з будь-якого боку. Кожен чанк обробляється один раз під час завантаження й позначається у власних даних, тож це ніколи не робиться двічі |
| `blockReplacementDimensions`             | список цілих чисел   | немає           | Виміри, до яких це застосовується. Порожній список означає всі                                                                                                                                                         |
| `blockReplacementDimensionsAreBlacklist` | логічне значення     | `false`         | `true`: заміна пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                        |
| `blockReplacementMinHeight`              | ціле число           | `0`             | Найнижча y, яку вона розглядає                                                                                                                                                                                         |
| `blockReplacementMaxHeight`              | ціле число           | `255`           | Найвища y, яку вона розглядає                                                                                                                                                                                          |
| `blockReplacementKey`                    | рядок                | `0000`          | Змініть його, і кожен чанк знову пройде заміну                                                                                                                                                                         |

`blockReplacements` замінює блоки в чанках, які вже існують, по одному `block=block` на рядок, з необов’язковими метаданими з будь-якого боку:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Кожен чанк обробляється один раз, під час завантаження з диска, і позначається у власних даних чанка, тож це ніколи не робиться двічі. Чанк, що генерується вперше, очищається під час наступного завантаження, а не одразу, бо сусідні чанки ще пишуть у нього під час генерації. Чанк на краю досліджених земель очищається, але не позначається, тож він очищається знову, щойно навколо нього з’явиться земля. `blockReplacementDimensions` і `blockReplacementDimensionsAreBlacklist` обирають, де, `blockReplacementMinHeight` і `blockReplacementMaxHeight` обирають смугу світу для розгляду, а `blockReplacementKey` задає рядок: щойно ви його зміните, кожен чанк пройде заміну знову. Вона працює незалежно від того, `retrogen` є `true` чи ні, бо світ, який треба очистити, зазвичай такий, до якого ви не хочете додавати нових жил. Вона лише замінює блоки: те, що мод згенерував як структуру, так прибрати не можна, бо рельєф, який воно замінило, ніколи не записувався.

### Села

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| Параметр                    | Тип                           | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                          |
| --------------------------- | ----------------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | список `original=replacement` | немає           | Блоки, з яких будуються частини села, застосовуються після того, як свою думку висловили всі інші моди. Пара може мати шанс і умову, і тоді це правило; поля наведено в таблиці нижче                                                                                                                                              |
| `villagePieces`             | список назв частин            | немає           | Ванільні частини села, названі по одній на рядок: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Ділянка пакета називається за власним шаблоном, так само й частини, що їх додають інші моди                                                                                       |
| `villagePiecesAreBlacklist` | логічне значення              | `true`          | `true`: перелічені частини блокуються. `false`: генеруються лише ці частини, а білий список лише вилучає власні частини ваніль                                                                                                                                                                                                     |
| `villagePlotsLeast`         | ціле число                    | `0`             | Найменша кількість побудованих ділянок, якою задовольняється село, враховуючи будинки, ферми й ділянки пакета, але ніколи дороги, смолоскипи чи колодязь. Село, що розкладається меншим, вирощується заново кілька разів, і перемагає найбільший макет. `0` залишає ваніль                                                         |
| `villagePlotsBackRow`       | логічне значення              | `true`          | `true`: після того, як село виросло, другий прохід ставить ділянку прямо позаду кожної ділянки, що виходить на вулицю, повернуту до неї, з тим самим киданням і тією самою перевіркою місця, тож середина кварталу між двома вулицями забудована, а не лишена голою. `false`: середина кварталу між двома вулицями лишається голою |
| `villagePlotsMost`          | ціле число                    | `0`             | Найбільша кількість, яку воно може мати; на максимумі воно взагалі перестає рости, без нових будівель і нових доріг. `0` залишає ваніль                                                                                                                                                                                            |
| `villageTieStreets`         | логічне значення              | `true`          | `true`: район, що не може довести свої вулиці до наявного села, отримує пряму сполучну вулицю до найближчої вулиці, з якою він збігається. `false`: такий район розбирається                                                                                                                                                       |
| `villageCitySpacing`        | ціле число, від 0 до 256      | `0`             | `1` із `terrainAdaptation` `true` робить кожен район світу містом, суцільним містом. У 1.12.2 щось змінює лише `1`: `0` і кожне інше число залишають села, засіяні за `structureSpacing`                                                                                                                                           |
| `villageBlockSizes`         | список `size=weight`          | немає           | Яка глибина кварталів між паралельними вулицями міста, кидається один раз для району за позицією його площі. Порожній список робить усі квартали завглибшки з найбільшу ділянку, що постачається в пакеті                                                                                                                          |
| `villageLayout`             | рядок                         | порожньо        | Називає [мапу планування міста](07-generating-the-world.md#мапи-планування-міста) або зважений список таких мап, що розкладає село за намальованим планом вулиць, а не вирощує його                                                                                                                                                |

Села використовують ті самі списки `structure=value`, що й кожна інша структура, під назвою `villages`, тож до них доходять `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` і `structureBiomesAreBlacklist`. Список `structureBiomes`, що не є чорним списком, також додає будь-який названий біом, якого власний список структури ніколи не містив, тож села можна відправити в гори; для цього називайте їх за назвою в реєстрі, бо додавати можна лише так. Їхня відстань має мінімум 9, бо ваніль віднімає від неї 8. `villagePieces` належить до тієї самої групи, тож один перемикач охоплює все про те, де стоять села й з чого вони побудовані, тоді як група `villages` охоплює лише ділянки, які додає пакет.

`villageBlocks` замінює блоки, з яких побудоване село, у вигляді пар `original=replacement`: `minecraft:cobblestone=mypack:ruby_brick`. Воно застосовується після того, як свою думку висловили всі інші моди, тож пакет завжди перемагає, навіть проти модів, які міняють матеріали села за біомом. Обидві сторони приймають звичайну назву блока або назву зі станами. Дороги називаються окремо через `villagePathBlock` та його споріднені параметри.

Пара може мати після себе шанс і умову, записані як поля через коми, і тоді це правило, а не проста заміна. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` вивітрює п’яту частину бруківки, яку кладе село; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` змінює підлогу лише там, де будинок стоїть на піску. Поля після пари можна давати в будь-якому порядку, а запис, що називає поле, якого не може прочитати, відхиляється цілком, а не застосовується наполовину.

| Поле     | Значення                 | Типове значення | Що робить                                             |
| -------- | ------------------------ | --------------- | ----------------------------------------------------- |
| шанс     | ціле число, від 1 до 100 | `100`           | Як часто правило спрацьовує, зі ста                   |
| `at=`    | назва блока              | немає           | Лише там, де цей блок уже стоїть на місці будівництва |
| `under=` | назва блока              | немає           | Лише там, де цей блок лежить прямо під цим місцем     |

На просту пару відповідають там, де частина питає гру, з чого їй будуватися, тож вона змінює кожну стіну з цього блока одразу. Правило зважується там, де блок справді кладеться, одне місце за раз, і саме це дає шансу й умові сенс; воно бачить блок таким, яким він ось-ось буде поставлений, після того як проста пара висловила свою думку. На які місця випадає шанс, визначається за зерном світу та самим місцем, тож той самий світ завжди вивітрює ті самі блоки, скільки б разів його не генерували.

Дороги ніколи не підпадають під правила, тож ухили, мости та конструкції перехресть і далі читають дорогу, яку вони прокладали. Ділянка за шаблоном кладе власний файл `.nbt`, а не будується так, як це робить гра, тож правила не доходять усередину неї; її блоки є блоками самого файлу. Прості пари й правила працюють незалежно від того, `terrainAdaptation` є `true` чи ні.

`villagePieces` називає ванільні частини села, `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` і `field2`, а `villagePiecesAreBlacklist` визначає напрям, тож можна прибрати ванільні пшеничні поля й залишити будинки або перелічити єдині частини, які вам потрібні. Ділянка пакета називається за власним шаблоном: або повною назвою, `mypack:big_house`, або просто `big_house`, або власною назвою ділянки, якщо вам так більше подобається. Тож пакет може постачати десять ділянок, а шаблон світу може прибрати одну з них, не торкаючись решти дев’яти. Так само й частини, що їх додають інші моди, серед них будинки Tektopia або ділянки Recurrent Complex: білий список лише вилучає власні частини ваніль, тож перелік потрібних ванільних частин непомітно не видалить чужих. Щоб прибрати частину з моду, використайте чорний список і назвіть її, `tekhouse2` тощо.

`villagePlotsLeast` і `villagePlotsMost` обмежують кількість ділянок, з якими будується село, враховуючи будинки, ферми й ділянки пакета, але ніколи дороги, смолоскипи чи колодязь. Село, що розкладається менше за мінімум, вирощується заново більшого розміру, кілька спроб, і перемагає найбільший макет, тож тісний рельєф усе одно може не дотягнути до бажаного. На максимумі село взагалі перестає рости: без нових будівель і без нових доріг. `0` на будь-якому кінці залишає там ванільну поведінку.

`villageTieStreets` типово `true`; воно прокладає сполучну вулицю для району, що не може довести свої вулиці до наявного села: пряму вулицю повної ширини від одного з кінців вулиць району до найближчої наявної вулиці, з якою він збігається в лінію, коли ця лінія довша за ширину дороги, не довша за 112 рядів, вільна від усіх частин, не поруч із паралельною вулицею, не крізь тунель і досить рівна, щоб ходити. Без нього такий район розбирається, і саме це залишає місто на нерівній землі лише з площею та чотирма вулицями; з ним район приєднується й росте далі. Місту на рівній землі воно рідко потрібне, і воно типово `true`, щоб пакет, який просить велике місто, його отримав; установіть `false`, щоб місто на нерівній землі лишалося малим.

`villageBlockSizes` задає, яка глибина кварталів між паралельними вулицями міста, як зважені записи `size=weight`: `32=3` і `64=1` розкладають три райони з чотирьох із кварталами завглибшки 32, а решту з 64. Кожен район кидає свій розмір один раз за позицією своєї площі, тож той самий світ завжди отримує ту саму суміш. Його вулиці відгалужують бічні вулиці вздовж своєї довжини через кожні два квартали плюс ширина дороги, тож район 16 є дрібною сіткою, а район 64 крупною, і дві паралельні вулиці зберігають між собою стільки блоків плюс блоки сусіднього району, тож район 32 поруч із районом 64 залишає між ними 96. Уздовж вулиць району будуються лише ділянки, що вміщуються в глибину, а серед тих, що вміщуються, шанс ділянки дорівнює її вазі, помноженій на її ширину, тож глибокі квартали віддають перевагу будівлям, які їх заповнюють, а ділянка завширшки 64 ніколи не виходить фасадом на квартал завглибшки 32. Довжина вулиць і відстань між площами й надалі відповідають найбільшій ділянці, що постачається в пакеті, і саме це дає змогу кожному району дотягнутися до міста. Порожній список робить усі квартали завглибшки з цю найбільшу ділянку й відгалужує вулиці лише на їхніх кінцях, як і раніше.

`villageLayout` називає [мапу планування міста](07-generating-the-world.md#мапи-планування-міста), що розкладає село за намальованим планом вулиць, а не вирощує його; порожньо означає звичайне зростання. Зважений список, як-от `mypack:downtown=3,mypack:harbor`, вибирає одну мапу на село, запис без ваги має вагу 1, і вибір береться з позиції села та зерна світу, тож той самий світ завжди дає ту саму мапу на тому самому місці.

#### Дороги села

*села*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

Усе, що наведено нижче, щось робить лише тоді, коли `terrainAdaptation` є `true`. Кожен із цих параметрів типово порожній або нульовий, що залишає ванільні дороги точнісінько такими, якими вони були.

**Змішування блоків.** Деякі параметри блоків приймають суміш замість одного блока: блоки через коми, кожен з яких супроводжується пробілом і вагою, як у `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Блок без ваги враховується один раз. Кожен поставлений блок кидає суміш за зерном світу та своїм місцем, тож той самий світ завжди будує той самий візерунок. Суміш приймають параметри `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` і `villageSewerMossBlock`. Кожен інший параметр блока всюди використовує перший блок суміші.

| Параметр                     | Тип                     | Типове значення     | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------- | ----------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | блок                    | порожньо            | Поверхня дороги. Якщо значення порожнє, лишається блок, який використав би біом: пісковик на піску, випалена глина в Безплідних землях, стежка на землі                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathVergeBlock`      | блок                    | порожньо            | Блок, яким заповнюється земля біля дороги й під ділянкою там, де село має створити сушу. Якщо значення порожнє, засипка слідує за рельєфом: кладеться власний наповнювач біому з травою зверху там, де була б земля                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathVergeWaterBlock` | блок                    | `minecraft:planks`  | У що перетворюється це заповнення там, де воно стоїть над водою, щоб узбіччя, виведене на озеро, не було стовпом землі. Воно також оздоблює кам’яний поріг, що лишився над водою                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathCenterBlock`     | блок                    | порожньо            | Центральна лінія посередині дороги. Якщо значення порожнє, лінія не малюється                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathCenterDash`      | число                   | `0`                 | Робить цю лінію пунктирною: N блоків лінії, потім один дороги. Прив’язано до координат світу, тож штрихи одного шматка дороги продовжуються в наступному. `0` залишає її суцільною                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathLineBlock`       | блок                    | порожньо            | Крайові лінії між дорогою й тротуаром. Якщо значення порожнє, лінія не малюється                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathSidewalkBlock`   | блок                    | порожньо            | Тротуари, покладені врівень із дорогою за крайовими лініями. Якщо значення порожнє, тротуар не кладеться                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathSidewalkWidth`   | число                   | `2`                 | Яка ширина кожного тротуару, щойно задано `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathExtraWidth`      | число                   | `0`                 | Додаткові блоки дороги з кожного боку понад ванільні 3. Розширює самі шматки доріг, тож будинки стоять далі від широкої вулиці                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathMinimumWidth`    | число                   | `0`                 | Найвужча дорога, яку варто прокладати. Відрізок, на який не вміщується повне оздоблення, спрощується до голого провулка завширшки 3; вужче за цю ширину його не прокладають узагалі, і село розкладається навколо. `0` ніколи не відмовляє                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathAlleyBlock`      | блок                    | порожньо            | Поверхня провулка, дороги, надто вузької для ліній і тротуарів. Провулок проходить між тротуарами вулиць, які перетинає, і не має власних, а там, де він сходиться з вулицею, перехід не малюється. Якщо значення порожнє, провулки прокладаються блоком дороги                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathAlleyChance`     | число                   | `0`                 | Відсотковий шанс, що дорогу прокладено як провулок, а не розширено до повної вулиці. `0` прокладає провулок лише там, де повна вулиця не вміщується, а на практиці це лише тісний перший район. Його збільшення змінює, які дороги прокладаються, а отже перебудовує весь граф вулиць; на 50 це коштувало на сім розділених перехресть більше, тож збільште його й перевірте результат                                                                                                                                                                                                                                                                        |
| `villagePathFlatRun`         | число                   | `6`                 | Скільки блоків дорога тримає одну висоту, перш ніж зробити сходинку. Прив’язано до координат світу, щоб сусідні шматки збігалися. `0` робить сходинку на кожному блоці, як ванільні схили                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathIntersects`      | список                  | немає               | Конструкції, що малюються на перехрестях, названі ключем реєстру з `<namespace>/pathintersects/` пакета. Один запис малює всі перехрестя однаково; кілька обираються для кожного перехрестя за вагою                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathDeadEnds`        | список                  | немає               | Як закривається дорога, що закінчується глухим кутом, коли вона не виростила кінцевого розширення, перелік нижче. Один запис закриває всі глухі кути однаково; кілька кидаються для кожного кінця за зерном світу. Якщо список порожній, глухі кути лишаються відкритими                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathLampBlock`       | блок або блок із даними | `minecraft:fence`   | Блок, з якого будується стовп ліхтаря вздовж дороги, поставлений на бордюр. Якщо значення порожнє, стовпи ліхтарів не ставляться                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathLampHeight`      | число                   | `3`                 | Скільки блоків заввишки стоїть стовп перед своєю головкою                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampTopBlock`    | блок або блок із даними | `minecraft:wool:15` | Головка на вершині стовпа. Якщо значення порожнє, вона лишається голою                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathLampSideBlock`   | блок або блок із даними | `minecraft:torch`   | Світло, підвішене з кожного боку головки, зверненої назовні. Якщо значення порожнє, нічого не підвішується                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathLampStructure`   | текст                   | порожньо            | Файл структури, що ставиться як цілий ліхтар замість укладання трьох блоків ліхтаря, названий як `mypack:street_lamp` і прочитаний із теки `structures` цього пакета. Його центрують на місці ліхтаря, найнижчий шар лежить на бордюрі, а блоки, які він кладе, утримуються, щоб нічого іншого їх не перезаписало. Якщо значення порожнє, блоки складаються                                                                                                                                                                                                                                                                                                   |
| `villageWellStructure`       | список                  | немає               | Файли структур, що ставляться як центральний елемент площі замість колодязя, як зважені записи `name=weight`, на кшталт `mypack:plaza_spire=3`, прочитані з теки `structures` цього пакета й кинуті один раз для кожного колодязя за його позицією, тож той самий колодязь завжди отримує ту саму структуру. Запис `empty=weight` залишає колодязь для цієї частки. Обрану структуру центрують на площі колодязя шість на шість, її найнижчий шар лежить на підлозі площі, цю підлогу під нею вимощують, а блоки, які вона кладе, утримуються, тож оздоблення площі їх не чіпає. Ширша структура розтікається по кільцю площі. Без записів будується колодязь |

Дорогу оздоблюють від середини назовні: центральна лінія, потім дорога, потім крайові лінії, потім тротуари. Ширини, що не вміщуються, відступають, а не переповнюють, тож вузький відрізок тихо втрачає тротуар раніше, ніж дорогу.

`villagePathBlock` та споріднені параметри перемагають `villageBlocks`. Названий блок дороги використовується як є, тоді як мапа зачіпає лише те, що дорога інакше обрала б для себе. Залиште їх порожніми, і вирішує мапа; саме так пакет зберігає точне за біомом покриття й усе одно змінює його колір.

**Блоки ліхтарів несуть дані.** Три блоки ліхтаря приймають звичайну назву, назву з метаданими або назву з даними блок-сутності у фігурних дужках, `minecraft:skull:1{SkullType:3}`. Фігурні дужки читаються як NBT і застосовуються до блок-сутності після встановлення блока, саме так ліхтар з іншого моду зберігає потрібні йому налаштування. Хибний NBT повідомляється й ігнорується, а не зупиняє будівництво ліхтаря.

**Глухі кути.** Дорогу, що закінчується глухим кутом без кінцевого розширення, закриває `villagePathDeadEnds`, по одному стилю на кінець, кинутому за зерном світу. Стиль, блок якого не задано, випадає з кидка, тож `barrier` нічого не закриває, доки `villagePathBridgeBarrierBlock` не назве блок, а кінець провулка ніколи не бере `sidewalk`.

| Значення   | Що робить                                                                                 |
| ---------- | ----------------------------------------------------------------------------------------- |
| `sidewalk` | Вимощує кінцевий ряд блоком тротуару                                                      |
| `barrier`  | Ставить блок огородження вздовж кінцевого ряду на висоту `villagePathBridgeBarrierHeight` |

**Конструкції перехресть.** `villagePathIntersects` називає файли, які постачає пакет, кожен з яких є маленьким малюнком того, що малювати там, де сходяться дві дороги, накресленим як рядки одиночних символів, один символ на блок.

`<namespace>/pathintersects/*.json`

Шлях до файлу є ключем реєстру конструкції, який потім називає `villagePathIntersects`.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Ключ     | Значення                   | Типове значення | Що робить                                                                                                                                                                                                                                    |
| -------- | -------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | рядок                      | назва файлу     | Назва, що використовується в журналі                                                                                                                                                                                                         |
| `weight` | ціле число, від 1          | `1`             | Частка перехресть, яку виграє ця конструкція, коли перелічено кілька                                                                                                                                                                         |
| `legend` | об’єкт «один символ: блок» | немає           | Символи, які рядки можуть використовувати понад ролі нижче. Символ, що вже є роллю, відхиляється із записом у журналі                                                                                                                        |
| `mouth`  | список рядків              | немає           | Рядки, намальовані на кожному під’їзді, поза дорогою, що перетинає. Перший рядок найближчий до перехрестя, решта йдуть назовні. Символи йдуть упоперек дороги й повторюються там, де рядок коротший за ширину дороги                         |
| `corner` | список рядків              | немає           | Рядки, намальовані всередині самого перехрестя. Перший рядок найближчий до краю дороги, що перетинає, а в рядку перший символ найближчий до власного краю дороги й іде всередину. Клітинка, до якої малюнок не сягає, лишається недоторканою |

П’ять символів є ролями, а не блоками, тож вони слідують за тим, чим дорога вже оздоблена: `r` це поверхня дороги, `l` крайова лінія, `s` тротуар, `.` залишає блок точно таким, яким він був, а `c` зарезервовано й малює поверхню дороги. Роль, блок якої пакет ніколи не задавав, відступає до поверхні дороги, а будь-який інший символ шукається в `legend`, також відступаючи до поверхні дороги.

Яку конструкцію отримує перехрестя, визначається за зерном світу та власною позицією перехрестя, тож той самий світ завжди малює ті самі перехрестя. Конструкція малюється лише там, де сходяться три або більше вулиць, на перехресті або на площі колодязя; дві вулиці, що сходяться, відображаються як звичайний кут.

#### Мости та причали села

*села*

| Параметр                         | Тип    | Типове значення                            | Що робить                                                                                                                                                                                                                                                                       |
| -------------------------------- | ------ | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | блок   | порожньо                                   | Сама поверхня там, де земля є голим каменем, а також причальні опори та ноги під дорогою над водою. Якщо значення порожнє, лишається ванільний гравій, пісковик у селах пустелі                                                                                                 |
| `villagePathBridgeBlock`         | блок   | порожньо                                   | Чим дорога перетинає воду. Якщо значення порожнє, лишаються ванільні дошки                                                                                                                                                                                                      |
| `villagePathBridgeBarrierBlock`  | блок   | порожньо                                   | Огородження, складене вздовж обох країв настилу мосту. Якщо значення порожнє, огородження не будується                                                                                                                                                                          |
| `villagePathBridgeBarrierHeight` | число  | `1`                                        | Скільки блоків заввишки стоять ці огородження                                                                                                                                                                                                                                   |
| `villagePathBridgeSidewalkBlock` | блок   | порожньо                                   | Настилає тротуар там, де дорога перетинає воду. Якщо значення порожнє, через неї переноситься звичайний блок тротуару                                                                                                                                                           |
| `villagePathBridgeDrop`          | число  | `0`                                        | Наскільки ухил дороги має стояти над землею, щоб провал під нею перекривали мостом, а не заповнювали суцільно. `0` тримає дороги на землі: вони перекривають воду й нічого більше. `3` є правилом, якого дотримується залізнична естакада. Це зсуває ухил, а не лише оздоблення |
| `villagePathBridgeFrameBlock`    | блок   | порожньо                                   | Верхня рама над довгим мостом: стовп з кожного боку настилу й балка зверху. Кожна рама несе опору вниз до землі під настилом, а на ряду, де вона стоїть, не ставиться стовп ліхтаря. Якщо значення порожнє, рама не будується                                                   |
| `villagePathBridgeFrameTopBlock` | блок   | порожньо                                   | Балка зверху цієї рами. Якщо значення порожнє, використовується `villagePathBridgeFrameBlock`                                                                                                                                                                                   |
| `villagePathBridgeFrameHeight`   | число  | `4`                                        | Скільки блоків вільного простору рама залишає над настилом, балка лежить на один блок вище                                                                                                                                                                                      |
| `villagePathBridgeFrameRun`      | число  | `24`                                       | Через скільки рядів стоять рами, коли міст досить довгий для кількох                                                                                                                                                                                                            |
| `villagePathBridgeFrameLeast`    | число  | `24`                                       | Найкоротший перекритий проліт, що взагалі отримує раму. Коротший міст залишається простим                                                                                                                                                                                       |
| `villagePathPiers`               | список | немає                                      | Стилі причалів для дороги, що закінчується глухим кутом над водою, перелік нижче. Перекритий хвіст стає причалом; кілька записів кидають один стиль на причал. Якщо список порожній, такий міст лишається простим мостом                                                        |
| `villagePathPierCargo`           | список | немає                                      | Вантаж, що стоїть уздовж внутрішнього боку поручнів причалу, як зважені записи, перелік нижче. Кожен другий ряд кожного причалу кидає список з кожного боку, тож ваги визначають, наскільки заставленим виглядає причал. Якщо список порожній, причали лишаються голими         |
| `villagePathPierLoot`            | текст  | `resourcedatapackloader:chests/pier_cargo` | Таблиця здобичі, з якої наповнюється вантаж з інвентарем, кидається під час першого відкривання. Якщо значення порожнє, такий вантаж лишається порожнім                                                                                                                         |

**Рівний настил.** Кожен міст лежить на одній висоті від краю до краю, як би не стояли його два береги; дорога по обидва боки піднімається, щоб зустріти його.

**Сухий провал.** Дорога заповнює западину суцільно й перекриває мостом лише воду, якщо `villagePathBridgeDrop` не називає висоту: тоді ряд, ухил якого стоїть над землею вище за стільки блоків, натомість настилається на ногах, як залізнична естакада перетинає яр. Це змінює ухил, а не оздоблення, тож село, розкладене з ним, не збігається з розкладеним без нього.

**Верхні рами.** Перекритий проліт довжиною `villagePathBridgeFrameLeast` рядів або більше несе рами над настилом, щойно `villagePathBridgeFrameBlock` називає блок: стовп з кожного боку й балка зверху, під нею `villagePathBridgeFrameHeight` блоків вільного простору. На довгому мосту стоїть кілька, на відстані `villagePathBridgeFrameRun` рядів і симетрично розміщених відносно середини прольоту, тож той самий міст завжди несе ті самі рами. Ряд, де дорога перетинає міст, лишається відкритим, а причал не несе рами взагалі — пристань не є мостом.

**Причали.** Дорога, що виходить над воду й закінчується нічим, стає причалом, а не мостом у нікуди, щойно `villagePathPiers` називає принаймні один стиль. Кілька записів кидають один стиль на причал за зерном світу та кінцем причалу, тож той самий світ завжди будує той самий причал. Кожен причал стоїть на палях із блока опори, забитих до дна внизу на обох краях настилу кожного четвертого ряду, незалежно від його стилю. Настил є блоком мосту, поручні й стовпи є блоком огородження, а палі є блоком опори.

| Значення    | Що робить                                                                                                |
| ----------- | -------------------------------------------------------------------------------------------------------- |
| `railed`    | Залишає повний настил, простий, без ліній і смуги тротуару, і закриває дальній кінець блоком огородження |
| `pilings`   | Розкриває бічні огородження в стовпи через кожен четвертий ряд, що стоять над тими самими опорами        |
| `boardwalk` | Звужує настил до ширини серцевини дороги                                                                 |

**Вантаж причалу.** `villagePathPierCargo` ставить вантаж на причал. Кожен другий ряд кидає список один раз з кожного боку, у колонці від поручнів, що залишає середину настилу вільною для ходьби, ніколи не заставляє кінцевий ряд із поручнями й не дає двом шматкам вантажу стояти поруч, бо два скрині, поставлені впритул, склалися б в одну велику. Стос кладеться лише там, де вміщується кожен його блок, а назва того самого блока двічі на різних висотах і є способом отримати на причалі купи різного розміру.

| Значення                    | Що робить                                             |
| --------------------------- | ----------------------------------------------------- |
| `<block>=<weight>`          | Блок і його частка місць, ставиться на один угору     |
| `<block>=<weight>,<height>` | Те саме, складене стільки блоків заввишки, від 1 до 8 |
| `empty=<weight>`            | Частка настилу, що лишається вільною                  |

Блок, що несе інвентар зі здобиччю, серед них скриня, наповнюється з `villagePathPierLoot`, кидається під час першого відкривання гравцем так само, як ванільна скриня. Вбудована таблиця є легкодоступним морським уламком. Пакет замінює її, постачаючи власний `loot_tables/chests/pier_cargo.json` у просторі імен `resourcedatapackloader` або називаючи власну таблицю.

#### Тунелі села

*села*

| Параметр                      | Тип   | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                              |
| ----------------------------- | ----- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathTunnelBlock`      | блок  | порожньо        | Облицьовує дорогу там, де вона пробивається крізь пагорб, а не прорізає його відкрито: стіни по обидва боки тунелю та стелю над ним. Якщо значення порожнє, тунелі не пробиваються, і дорога прорізає пагорб, як і раніше                                                                                                                              |
| `villagePathTunnelDepth`      | число | `10`            | Скільки землі має стояти над поверхнею дороги, щоб ділянку пробили, а не прорізали. Підвищення, поховане на таку глибину на дванадцять рядів і більше, тримається рівним і пробивається наскрізь, а його мілкіші підходи прорізаються відкрито; коротший горб прорізається, як і раніше. Враховується, лише коли `villagePathTunnelBlock` називає блок |
| `villagePathTunnelLightBlock` | блок  | порожньо        | Світло, вмонтоване в стелю тунелю вздовж його центральної лінії. Якщо значення порожнє, нічого не освітлюється                                                                                                                                                                                                                                         |
| `villagePathTunnelLightRun`   | число | `8`             | Через скільки блоків стоять ці світильники. Прив’язано до координат світу, тож світильники одного шматка дороги продовжуються в наступному; тунель, надто короткий, щоб сягнути одного з цих місць, освітлюється один раз, посередині                                                                                                                  |

**Тунелі.** Без блока тунелю дорога, що зустрічає пагорб, лізе на нього, щонайбільше на один блок за ряд, і врізається не глибше двох блоків у невисоке підвищення. Щойно `villagePathTunnelBlock` називає блок, підвищення, що стоїть на `villagePathTunnelDepth` і більше над дорогою щонайменше дванадцять рядів, пробивається: дорога тримає рівень вищого боку по всьому підвищенню, кожен ряд із такою кількістю землі над ним отримує тунель заввишки чотири блоки з облицювальним блоком для стін і стелі, а мілкіші ряди перед порталами прорізаються відкрито як підхід. Дорога, що зустрічає гірський схил, а не пагорб, через який можна видивитися, теж не лізе нагору: вона тримає рівень, на якому прибуває, і шукає дальній бік, до 98 рядів за місцем, де шматок закінчився б. Якщо знайдено в цих межах, а земля між ними вільна від інших частин, шматок подовжується, щоб вийти біля дальнього порталу, тож тунель завжди проходить наскрізь. Якщо не знайдено, дорога зупиняється біля підніжжя гори й ніколи не входить у неї. Уся вулиця йде наскрізь, смуги, лінії й тротуари однаково, освітлена зі стелі `villagePathTunnelLightBlock` через кожні `villagePathTunnelLightRun` блоків, а стовпи ліхтарів і оздоблення узбіччя зупиняються біля порталів. Перехрестя ніколи не пробивається, тож вулиця, що перетинає, завжди зустрічає дорогу просто неба. Уздовж відрізка, який дорога пробиватиме, жодна ділянка не розміщується й жодна вулиця не відгалужується, тож будинок ніколи не виходить фасадом на тунель і жодне перехрестя не врізається в нього; район, що не знаходить місця для своїх ділянок деінде, прокладає там менше вулиць.

#### Каналізація села

*села*

| Параметр                   | Тип              | Типове значення   | Що робить                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------------------- | ---------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | назва блока      | немає             | Блок, яким облицьовується каналізація під вулицями й провулками села: її підлога, дві стіни та стеля. Якщо значення порожнє, каналізація не риється                                                                                                                                                                                                                                       |
| `villageSewerDepth`        | число            | `8`               | Наскільки під власною поверхнею вулиці лежить підлога каналізації. Каналізація слідує за вулицею, під якою проходить, тож вулиця, що піднімається, несе каналізацію, що піднімається                                                                                                                                                                                                      |
| `villageSewerHeight`       | число            | `3`               | Скільки блоків вільного простору стоїть над доріжкою                                                                                                                                                                                                                                                                                                                                      |
| `villageSewerWidth`        | число            | `5`               | Яка ширина каналізації, вимірюючи впоперек, включно з двома стінами. Парне число округлюється вгору, щоб канал зберігав середину                                                                                                                                                                                                                                                          |
| `villageSewerWaterBlock`   | назва блока      | `minecraft:water` | Чим заповнюється канал посередині. Якщо значення порожнє, канал лишається сухим                                                                                                                                                                                                                                                                                                           |
| `villageSewerWalkBlock`    | назва блока      | немає             | Чим вкриті доріжки по обидва боки каналу. Якщо значення порожнє, ходять по облицювальному блока                                                                                                                                                                                                                                                                                           |
| `villageSewerLightBlock`   | назва блока      | немає             | Блок, вмонтований у стелю над каналом як світло. Якщо значення порожнє, нічого не освітлюється                                                                                                                                                                                                                                                                                            |
| `villageSewerLightRun`     | число            | `8`               | Через скільки блоків стоять ці світильники. Прив’язано до координат світу, тож світильники одного шматка дороги продовжуються в наступному                                                                                                                                                                                                                                                |
| `villageSewerLadderBlock`  | назва блока      | немає             | Блок, яким піднімаються шахтою люка, поставлений уздовж шахти від вулиці до доріжки каналізації. Якщо значення порожнє, шахта лишається відкритою                                                                                                                                                                                                                                         |
| `villageSewerCoverBlock`   | назва блока      | немає             | Блок, що закриває люк, вмонтований урівень у вулицю схід-захід скрізь, де її зустрічає вулиця чи провулок, а також на площі там, де ця вулиця перетинає петлю каналізації. Звичайний вибір, дерев’яний люк: залізний приймає сигнал редстоуну, і жоден гравець не може відкрити його рукою, що закриває для нього каналізацію. Якщо значення порожнє, горловина шахти лишається відкритою |
| `villageSewerMossBlock`    | назва блока      | немає             | Другий блок, домішаний в облицювання подекуди, наприклад, замшілий камінь серед звичайного. Якщо значення порожнє, каналізація облицьовується одним блоком повсюди                                                                                                                                                                                                                        |
| `villageSewerMossChance`   | від 0 до 100     | `25`              | Який відсоток блоків облицювання виходить цим другим блоком. Кидається для кожної позиції блока за зерном світу, тож та сама каналізація завжди виходить однаковою                                                                                                                                                                                                                        |
| `villageSewerVineBlock`    | назва блока      | немає             | Блок, підвішений на внутрішньому боці стін каналізації подекуди, наприклад, ліани. Він чіпляється за ту стіну, біля якої стоїть. Якщо значення порожнє, нічого не підвішується                                                                                                                                                                                                            |
| `villageSewerVineChance`   | від 0 до 100     | `20`              | Який відсоток клітинок біля стіни несе його. Кидається для кожної позиції блока за зерном світу, тож та сама каналізація завжди обвішана однаково                                                                                                                                                                                                                                         |
| `villageSewerWellEntrance` | логічне значення | `true`            | `true`: петля каналізації під кільцем площі навколо колодязя, через яку проходить каналізація кожної вулиці, і люк на площі вниз на петлю з кожного боку, де її перетинає вулиця зі сходу на захід, тож каналізації становлять єдину з’єднану систему зі входом у центрі міста. `false`: каналізація кожної вулиці закінчується біля колодязя, а на площі немає ходу вниз                 |

**Каналізація.** Назва `villageSewerBlock` риє каналізацію під кожною вулицею й провулком, на `villageSewerDepth` блоків під власною поверхнею цієї вулиці. Це не окрема мережа: вона йде за дорогами, тож куди йдуть вулиці, туди йде й каналізація, вона повертає там, де повертають вони, піднімається там, де піднімаються вони, а дві каналізації сходяться під перехрестям, бо сходяться вулиці над ними; там, де вулиця чи провулок упирається в іншу дорогу, її каналізація проходить далі під цією дорогою, щоб приєднатися до іншої. Цибулина глухого кута й ряд, перенесений мостом, її не несуть. Переріз складається з облицьованої підлоги, каналу посередині, заповненого `villageSewerWaterBlock`, доріжки з кожного боку, вкритої `villageSewerWalkBlock`, `villageSewerHeight` блоків вільного простору й облицьованої стелі, завширшки `villageSewerWidth` упоперек, включно з двома стінами. `villageSewerLightBlock` вмонтовує світло в стелю над каналом через кожні `villageSewerLightRun` блоків. Каналізація ніколи не піднімається настільки, щоб порушити вулицю над нею, а відрізок, де між дорогою й дном світу немає місця, пропускається, а не втискується.

#### Залізниці села

*села*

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
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

Залізнична лінія є прямим відрізком колії, що перетинає все село по одній осі й проходить далі за його останню частину з обох кінців. Її прокладають перед першою вулицею, тож місто росте навколо неї: жоден будинок не стоїть на лінії, вулиця може перетинати її лише навпростець, і ніщо від неї не відгалужується. Як і дорогам, їй потрібне `terrainAdaptation`. `villageRailLines` типово дорівнює `0`, що не прокладає жодної й залишає село точно таким, яким воно було.

| Параметр                         | Тип                   | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                      |
| -------------------------------- | --------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | число                 | `0`             | Скільки ліній проходить через кожне село. `0` не прокладає жодної                                                                                                                                                                                                                                                                                              |
| `villageRailSpacing`             | число                 | `48`            | Найменша кількість блоків вільної землі між насипом однієї лінії та наступної того самого села. `1` кладе їх на відстані одного блока, і так пакет будує парк паралельних колій                                                                                                                                                                                |
| `villageRailDirection`           | текст                 | `any`           | Куди йдуть лінії: `ew` зі сходу на захід, `ns` з півночі на південь, `any` кидає для кожного села. `e`, `w`, `n` і `s` читаються так само                                                                                                                                                                                                                      |
| `villageRailWidth`               | число                 | `3`             | Найменша ширина залізничного насипу. `3` несе одну колію посередині, а `5` несе дві; насип, у якого просять більше колій, ніж вміщується, розширюється, щоб вмістити їх                                                                                                                                                                                        |
| `villageRailTracks`              | число                 | `0`             | Скільки колій несе один насип, пліч-о-пліч і на відстані `villageRailTrackGap`. **Насип розширюється, щоб вмістити їх усі**, тож три колії ділять один насип, а не стають трьома лініями. `0` кладе одну колію на насип вужчий за п’ять і дві на ширший                                                                                                        |
| `villageRailTrackGap`            | число                 | `2`             | Через скільки блоків стоять колії на насипі, від центру до центру. `2`, найменше дозволене, залишає один блок насипу між ними, що не дає їм завертати одна в одну, як це роблять рейки, що торкаються                                                                                                                                                          |
| `villageRailBlock`               | блок                  | порожньо        | Колія. Якщо значення порожнє, кладуться ванільні рейки, якими їздять вагонетки; будь-який інший блок кладеться як є                                                                                                                                                                                                                                            |
| `villageRailTrackSeat`           | `auto`, `on` або `in` | `auto`          | Де сидить колія. `auto` садить блок-рейку на насип і вмонтовує будь-який інший блок урівень із поверхнею насипу; `on` завжди кладе її на насип; `in` завжди вмонтовує її в насип. Колія, вмонтована в насип, дає змогу пакетові створити вигляд рейок із залізних блоків чи плит замість рейок вагонеток, а рівний переїзд тоді проходить урівень із покриттям |
| `villageRailBedBlock`            | блок                  | порожньо        | Насип під колією. Якщо значення порожнє, кладеться гравій                                                                                                                                                                                                                                                                                                      |
| `villageRailTieBlock`            | блок                  | порожньо        | Шпала, покладена впоперек насипу через кожні `villageRailTieRun` рядів. Якщо значення порожнє, кладуться дошки                                                                                                                                                                                                                                                 |
| `villageRailTieRun`              | число                 | `2`             | Через скільки рядів лежать шпали                                                                                                                                                                                                                                                                                                                               |
| `villageRailShoulderBlock`       | блок                  | порожньо        | Оздоблює крайні колонки насипу, службову доріжку біля колії та залізничну відповідь на тротуар дороги. Якщо значення порожнє, оздоблення не кладеться                                                                                                                                                                                                          |
| `villageRailShoulderWidth`       | число                 | `1`             | Скільки колонок завширшки цей узбіч з кожного боку, додається ззовні `villageRailWidth`                                                                                                                                                                                                                                                                        |
| `villageRailPowerBlock`          | блок                  | порожньо        | Живлена колія, вмонтована в лінію через кожні `villageRailPowerRun` рядів. Якщо значення порожнє, використовується ванільна живлена рейка; блок, що не є рейкою, просто кладеться туди                                                                                                                                                                         |
| `villageRailPowerBase`           | блок                  | порожньо        | Що лежить під живленою колією, щоб живити її. Якщо значення порожнє, використовується блок редстоуну                                                                                                                                                                                                                                                           |
| `villageRailPowerRun`            | число                 | `0`             | Через стільки рядів живлена рейка над блоком редстоуну вмонтовується в ванільну колію, щоб вагонетка котилася далі. `0` не живить жодної, а будь-яка колія, крім ванільних рейок, її ігнорує                                                                                                                                                                   |
| `villageRailSupportBlock`        | блок                  | порожньо        | Стовпи під естакадою. Якщо значення порожнє, використовуються колоди                                                                                                                                                                                                                                                                                           |
| `villageRailDeckBlock`           | блок                  | порожньо        | Настил, на якому естакада несе насип. Якщо значення порожнє, використовуються дошки                                                                                                                                                                                                                                                                            |
| `villageRailBarrierBlock`        | блок                  | порожньо        | Огородження вздовж обох країв настилу естакади. Якщо значення порожнє, огородження не ставиться                                                                                                                                                                                                                                                                |
| `villageRailBridgeFrameBlock`    | блок                  | порожньо        | Верхня рама над довгою естакадою: стовп з кожного боку настилу й балка зверху. Кожен ряд, що несе її, також несе свої опорні стовпи вниз до насипу. Якщо значення порожнє, рама не будується                                                                                                                                                                   |
| `villageRailBridgeFrameTopBlock` | блок                  | порожньо        | Балка зверху цієї рами. Якщо значення порожнє, використовується `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                  |
| `villageRailBridgeFrameHeight`   | число                 | `4`             | Скільки блоків вільного простору рама залишає над настилом, балка лежить на один блок вище                                                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameRun`      | число                 | `24`            | Через скільки рядів стоять рами, коли естакада досить довга для кількох                                                                                                                                                                                                                                                                                        |
| `villageRailBridgeFrameLeast`    | число                 | `24`            | Найкоротша естакада, що взагалі отримує раму. Коротша естакада залишається простою                                                                                                                                                                                                                                                                             |
| `villageRailTunnelBlock`         | блок                  | порожньо        | Облицьовує стіни й стелю там, де лінія пробивається крізь пагорб. Якщо значення порожнє, тунелі не пробиваються і кожен пагорб прорізається відкрито                                                                                                                                                                                                           |
| `villageRailTunnelDepth`         | число                 | `6`             | Скільки землі має стояти над насипом, щоб ділянку пробили, а не прорізали. Потрібне `villageRailTunnelBlock`                                                                                                                                                                                                                                                   |
| `villageRailTunnelLightBlock`    | блок                  | порожньо        | Світло, вмонтоване в стелю залізничного тунелю вздовж його центральної лінії. Якщо значення порожнє, нічого не освітлюється                                                                                                                                                                                                                                    |
| `villageRailTunnelLightRun`      | число                 | `8`             | Через скільки блоків стоять ці світильники тунелю, прив’язано до координат світу, щоб шматки збігалися                                                                                                                                                                                                                                                         |
| `villageRailClimb`               | число                 | `8`             | Скільки рядів лінія йде рівно на кожен блок, на який піднімається чи спускається. `1` робить ухил таким крутим, як у дороги                                                                                                                                                                                                                                    |
| `villageRailTail`                | число                 | `48`            | Наскільки далі за останню частину села лінія продовжується з обох кінців                                                                                                                                                                                                                                                                                       |

**Куди йде лінія.** Лінії йдуть паралельно, по осі, яку називає `villageRailDirection`, і розставляються від площі колодязя по черзі, спершу з одного боку, потім з другого, кожна залишає щонайменше `villageRailSpacing` блоків землі між своїм насипом і насипом наступної лінії. Лінія ніколи не проходить через площу чи ділянку: її прокладають перед першою вулицею, тож кожну вулицю й будинок села розміщують навколо неї, а після розкладання села її обрізають до виріслого села плюс `villageRailTail` з обох кінців.

**Ухил.** Залізниця не піднімається так, як дорога. Її насип слідує за землею, згладженою на довгому відрізку, і змінює рівень щонайбільше на один блок через кожні `villageRailClimb` рядів. Де земля падає більш ніж на три блоки, лінія йде естакадою, `villageRailDeckBlock` на стовпах `villageRailSupportBlock` через кожні чотири ряди, над водою так само, як над ярами. Де земля піднімається, лінію прорізають відкрито або пробивають `villageRailTunnelBlock`, щойно земля над насипом стоїть на глибину `villageRailTunnelDepth` дванадцять рядів і більше. Чотири блоки над насипом лишаються вільними вздовж усієї лінії. Естакада лежить на одній висоті від краю до краю, а насип з обох боків від неї піднімається, щоб зустріти цю висоту; де утримання естакади рівною і швидкість підйому суперечать одне одному, перемагає рівень, а схил поряд може змінитися раніше, ніж каже `villageRailClimb`. Естакада довжиною `villageRailBridgeFrameLeast` рядів або більше несе верхні рами, щойно `villageRailBridgeFrameBlock` називає блок, на відстані `villageRailBridgeFrameRun` рядів і симетрично розміщені відносно середини естакади, а кожен ряд, що несе її, несе з нею свої опорні стовпи вниз до насипу. Ряд, де дорога перетинає лінію, лишається відкритим.

**Перетини.** Вулиця перетинає лінію навпростець і проходить за обидва краї насипу на сім блоків або більше. Вулицю, яка закінчилася б на лінії або в межах цих семи блоків, продовжують через неї, коли дозволяє ухил, а інакше зупиняють за сім блоків до насипу; вулицю, яка починалася б на лінії або йшла вздовж неї, відхиляють. На перетині вулицю вирівнюють за лінією, а не навпаки, і вона піднімається до цього рівня власним прохідним схилом з обох боків. Покриття зберігає поверхню, а колія йде по ньому на один блок вище, тож вагонетка перетинає дорогу, а селянин перетинає колію. Лінію, пробиту крізь пагорб, не перетинають узагалі: вулиця проходить над тунелем.

**Пороги.** Коли `terrainAdaptation` є `true`, жодна будівля села не кладе блок-сходинку за межами власної коробки: сходи порога, які ваніль ставить перед дверима, пропускаються, бо фасад дороги й фартух ділянки самі підводять землю до дверей.

**Колія.** Коли `villageRailBlock` порожній, колія є ванільною рейкою, повернутою вздовж лінії, а `villageRailPowerRun` ставить живлену рейку над блоком редстоуну через кожні кілька рядів, щоб вагонетка їхала всією лінією. Пакет, якому потрібні залізні блоки, ґрати чи щось інше, називає їх натомість, і лінію оздоблюють цим блоком як є.

#### Метро села

*села*

| Параметр                        | Тип   | Типове значення | Що робить                                                                                                                                                                                                  |
| ------------------------------- | ----- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | число | `0`             | Скільки ліній підземної залізниці риє село. 0 не риє жодної й нічого не кидає, тож село розкладається точно так, як без них                                                                                |
| `villageSubwayDepth`            | число | `24`            | Наскільки під поверхнею лежить насип. Лінію вирівнюють за землею над нею, тож вона слідує за ландшафтом на цій глибині, а не йде рівно                                                                     |
| `villageSubwaySpacing`          | число | `64`            | На якій відстані одна від одної тримаються лінії метро села                                                                                                                                                |
| `villageSubwayDirection`        | рядок | `any`           | Куди йдуть лінії метро: `ew` зі сходу на захід, `ns` з півночі на південь або `any`, щоб кидати для кожного села                                                                                           |
| `villageSubwayWidth`            | число | `3`             | Яка ширина насипу, до узбіч                                                                                                                                                                                |
| `villageSubwayTracks`           | число | `0`             | Скільки паралельних колій несе насип. 0 бере стільки, скільки дозволяє ширина                                                                                                                              |
| `villageSubwayTrackGap`         | число | `2`             | На якій відстані одна від одної стоять паралельні колії                                                                                                                                                    |
| `villageSubwayBlock`            | блок  | порожньо        | Блок колії. Якщо значення порожнє, кладеться ванільна рейка                                                                                                                                                |
| `villageSubwayTrackSeat`        | рядок | `auto`          | Чи сидить колія на насипі, у ньому, чи `auto`, щоб вирішив блок                                                                                                                                            |
| `villageSubwayBedBlock`         | блок  | порожньо        | Блок, з якого зроблено насип. Якщо значення порожнє, використовується гравій                                                                                                                               |
| `villageSubwayTieBlock`         | блок  | порожньо        | Блок, покладений упоперек насипу як шпали. Якщо значення порожнє, використовуються дошки                                                                                                                   |
| `villageSubwayTieRun`           | число | `2`             | Через скільки блоків лежать шпали                                                                                                                                                                          |
| `villageSubwayShoulderBlock`    | блок  | порожньо        | Блок по обидва боки насипу. Якщо значення порожнє, узбіччя не лишається                                                                                                                                    |
| `villageSubwayShoulderWidth`    | число | `1`             | Яка ширина цього узбіччя                                                                                                                                                                                   |
| `villageSubwayPowerBlock`       | блок  | порожньо        | Блок живленої колії. Якщо значення порожнє, використовується ванільна живлена рейка                                                                                                                        |
| `villageSubwayPowerBase`        | блок  | порожньо        | Блок, поставлений під живлену колію, щоб живити її. Якщо значення порожнє, використовується блок редстоуну                                                                                                 |
| `villageSubwayPowerRun`         | число | `0`             | Через скільки блоків стоять живлені колії. 0 не кладе жодної                                                                                                                                               |
| `villageSubwayTunnelBlock`      | блок  | порожньо        | Блок, яким облицьовано тунель: стіни по обидва боки й стеля над ним. Якщо значення порожнє, тунель і його станції риються без облицювання                                                                  |
| `villageSubwayTunnelLightBlock` | блок  | порожньо        | Блок, вмонтований у стелю тунелю як світло. Якщо значення порожнє, нічого не освітлюється                                                                                                                  |
| `villageSubwayTunnelLightRun`   | число | `8`             | Через скільки блоків стоять ці світильники, прив’язано до координат світу, щоб шматки збігалися                                                                                                            |
| `villageSubwayClimb`            | число | `8`             | Скільки блоків лінія йде, перш ніж може піднятися чи опуститися на один блок                                                                                                                               |
| `villageSubwayTail`             | число | `48`            | Наскільки далі за власні частини села лінія йде, перш ніж зупинитися                                                                                                                                       |
| `villageSubwaySurfaces`         | число | `25`            | Шанс зі ста, що лінія метро підіймається на поверхню з одного кінця й продовжується звідти як звичайна залізниця, тунель позаду й відкрита колія попереду. `0` тримає кожне метро похованим на всю довжину |

**Вихід нагору.** `villageSubwaySurfaces` є шансом зі ста, що лінія, замість того щоб лишатися похованою від краю до краю, підіймається на поверхню з одного кінця й продовжується звідти як звичайна залізниця — тунель позаду, відкрита колія попереду. Підйом підпорядковується `villageSubwayClimb`, один блок на стільки рядів, тож лінія завглибшки `villageSubwayDepth` лише на рампу витрачає глибину, помножену на підйом, рядів і потребує добре подовженого відрізка за нею, щоб заслуговувати на цю назву; лінія, що не має місця для обох, просто лишається під землею. На короткій лінії зі станцією саме збільшення `villageSubwayClimb` дає місце для обох.

#### Станції метро

*села*

| Параметр                     | Тип   | Типове значення        | Що робить                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------- | ----- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | число | `0`                    | Скільки блоків завдовжки зала станції, з центром у ряду, де лінія проходить найближче до колодязя. 0 не будує станцій узагалі                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayStationRun`    | число | `0`                    | Через скільки блоків уздовж лінії стоять подальші станції, за тією, що біля колодязя. Кожна трохи зсувається вздовж, щоб знайти землю, яка її прийме, і пропускається там, де такої немає. 0 будує лише ту одну                                                                                                                                                                                                                                      |
| `villageSubwayStationRepeat` | число | `12`                   | Скільки шарів споруди станції повторюється, щоб одна споруда підходила для будь-якої глибини: шахта росте цілими копіями цієї смуги, а коридор поглинає залишок. Це має бути цілий оберт сходів, інакше марші не зійдуться. `0` ніколи не нарощує споруду                                                                                                                                                                                            |
| `villageSubwayStationFoot`   | число | `4`                    | Скільки шарів біля підніжжя споруди станції кладеться один раз, перед частиною, що повторюється. Тут розташовані підлога й прохід назовні до платформи                                                                                                                                                                                                                                                                                               |
| `villageSubwayPlatformWidth` | число | `3`                    | Наскільки зала розкривається по обидва боки насипу, щоб утворити платформу                                                                                                                                                                                                                                                                                                                                                                           |
| `villageSubwayPlatformBlock` | блок  | порожньо               | Блок, яким вкрито підлогу платформи. Якщо значення порожнє, її вкриває облицювання тунелю                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayStation`       | текст | порожньо               | Файл структури, з якого будується кожна станція, названий як `mypack:subway_station` і прочитаний із теки `structures` цього пакета. Його блоки кладуться як побудовані, де губка означає облицювання тунелю, а клітинки повітря вирізаються, тож під землею стоїть сама споруда, а не її опис. Лінія отримує станції лише тоді, коли це називає споруду, що завантажується: порожньо або назва, яку неможливо завантажити, не будує станції взагалі |
| `villageSubwayRailingBlock`  | блок  | `minecraft:iron_bars`  | Блок, що огороджує верх сходів станції там, де вони виходять на вулицю, щоб ніхто не впав у шахту. Якщо значення порожнє, верх лишається без огородження                                                                                                                                                                                                                                                                                             |
| `villageSubwayBenchBlock`    | блок  | `minecraft:oak_stairs` | Сидіння лавок, поставлених на платформі станції та біля верху сходів. Блок сходів повернуто від лінії, і він читається як лавка; підійде будь-який блок. Якщо значення порожнє, лавки не ставляться                                                                                                                                                                                                                                                  |
| `villageSubwayBenchEndBlock` | блок  | `minecraft:log`        | Бильця на кожному кінці лавки станції. Якщо значення порожнє, сидіння лишається голим з обох кінців                                                                                                                                                                                                                                                                                                                                                  |
| `villageSubwayBenchLength`   | число | `5`                    | Яка довжина лавки станції, разом з бильцями. `0` не ставить лавок                                                                                                                                                                                                                                                                                                                                                                                    |

**Станції.** Лінія метро отримує станцію там, де проходить найближче до колодязя, щойно задано `villageSubwayStationLength`, а `villageSubwayStation` називає споруду, що завантажується, а далі кожні `villageSubwayStationRun` блоків уздовж неї. Кожна з них зсувається на кілька блоків у будь-який бік, щоб знайти місце, яке прийме земля, тримається осторонь станцій, що вже зайняті, і просто пропускається там, де поблизу немає нічого придатного, тож лінія ніколи не несе зали без входу в неї. Зала є насипом, розкритим на `villageSubwayPlatformWidth` по обидва боки, з підлогою з `villageSubwayPlatformBlock`, зі стінами й стелею в облицюванні тунелю, освітленим власними `villageSubwayTunnelLightBlock` і `villageSubwayTunnelLightRun` тунелю. Від платформи коридор веде до сходової клітки, що піднімається на вулицю поруч із дорогою, ніколи не під нею й ніколи не крізь площу колодязя чи будинок; де підйом надто довгий, щоб іти прямо, коридор спершу повертає назад уздовж зали. Огородження з `villageSubwayRailingBlock` оточує верх сходів на рівні вулиці, залишаючи ближній кінець відкритим як вхід, а лавка з `villageSubwayBenchBlock` з бильцями `villageSubwayBenchEndBlock` довжиною `villageSubwayBenchLength` стоїть на платформі й знову біля верху сходів.

**Побудова станції вручну.** `villageSubwayStation` називає файл структури, з якого будується кожна станція, а без нього станцій не будується. Так пакет постачає форму, яку хтось побудував, а не ту, що описана в налаштуваннях. Побудуйте її у світі, позначте структуру будь-яким блоком, експортуйте й розмістіть разом із пакетом: її блоки кладуться як побудовані, де губка означає облицювання тунелю, а клітинки повітря вирізаються. Одна споруда підходить для будь-якої глибини, бо її середина повторюється — шари `villageSubwayStationFoot` кладуться один раз унизу, несучи підлогу й прохід до платформи, потім цілі копії наступних шарів `villageSubwayStationRepeat` складаються доверху, доки споруда не дістане вулиці. Ця смуга має бути цілим обертом сходів, інакше марші не зустрінуться там, де сполучаються дві копії. Споруда несе власний вихід на вулицю.

#### Залізничні зв’язки

*села*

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
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

Залізничні зв’язки з’єднують сусідні села в одну мережу. Села засновуються по одному на клітинку сітки сіл (`structureSpacing`), а зв’язок проходить уздовж шва між двома клітинками: перша лінія кожного села продовжується за своїм хвостом як відгалуження, прямо до шва, і зустрічає магістраль, прокладену вздовж шва під прямим кутом. Магістраль іде від одного відгалуження до другого й ніколи не заходить за жодне з них. Їй потрібне `villageRailLines` або `villageSubwayLines` для пакета без наземних ліній, і `villageRailLinks` типово `false`.

| Параметр                       | Тип        | Типове значення | Що робить                                                                                                                                                                                                |
| ------------------------------ | ---------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false | `false`         | `true`: з’єднує сусідні села, перші лінії яких дивляться одна на одну через шов. `false`: сусідні села не з’єднуються рейками                                                                            |
| `villageRailLinkLeast`         | число      | `128`           | Найкоротший прокладений зв’язок, відгалуження плюс магістраль плюс відгалуження, у блоках                                                                                                                |
| `villageRailLinkMost`          | число      | `1024`          | Найдовший прокладений зв’язок, відгалуження плюс магістраль плюс відгалуження, у блоках                                                                                                                  |
| `villageRailLinkBridgeMost`    | число      | `96`            | Найдовший міст, який може знадобитися зв’язку. Зв’язок над ширшою водою чи глибшим провалом не прокладається                                                                                             |
| `villageRailLinkTunnelMost`    | число      | `192`           | Найдовший тунель, який може знадобитися зв’язку там, де `villageRailTunnelBlock` пробиває тунелі. Зв’язок, що пробивав би далі, не прокладається                                                         |
| `villageRailLinkStation`       | текст      | `both`          | Станція на кожному відгалуженні безпосередньо перед магістраллю: `both` кладе платформу по обидва боки лінії, `one` одну платформу ліворуч від поїзда, що прибуває до магістралі, `none` не будує жодної |
| `villageRailLinkStationLength` | число      | `16`            | Скільки рядів завдовжки платформи станції. `0` не будує станцій                                                                                                                                          |
| `villageRailLinkPlatformWidth` | число      | `3`             | Скільки блоків завширшки кожна платформа                                                                                                                                                                 |
| `villageRailLinkPlatformBlock` | блок       | порожньо        | Блок, з якого побудовано платформи. Якщо значення порожнє, використовуються кам’яні цегли                                                                                                                |

**Які села з’єднуються.** Два села з’єднуються лише тоді, коли вони стоять у сусідніх клітинках, їхні перші лінії йдуть по осі, що перетинає шов між ними, а весь зв’язок, виміряний від колодязя до колодязя вздовж колії, має довжину між `villageRailLinkLeast` і `villageRailLinkMost` блоків. Кожна частина рішення обчислюється за зерном і двома місцями сіл, тож результат той самий, яке б село чи чанк не створювалося першим. Зв’язок, який не можна побудувати цілком, не прокладається взагалі, ніколи не будується наполовину: той, якому знадобився б довший міст чи тунель, ніж дозволяють налаштування, що сягав би за межу світу, наштовхнувся б на лісовий особняк, поставив би два села ближче, ніж дозволяє `structureSeparation`, або підвів би стик надто близько до кута клітинок. Магістраль прокладається лише до села, яке справді засновано: коли обмеження, як-от `structureMost`, зупиняє сусіда або воно виростає надто малим, щоб його зберегти, ні половина магістралі, ні відгалуження за власним хвостом села не будуються. Закріплені села з’єднуються так само, по одному на клітинку; клітинка з двома закріпленнями не з’єднує жодне. Інші села тримаються осторонь відгалуження й магістралі зв’язку, поки ростуть, так само як вони тримаються осторонь одне одного.

**Ухил.** Відгалуження й магістралі є залізничними лініями й вирівнюються, перекриваються мостами, пробиваються тунелями й перетинаються точно так само, як лінія села, з `villageRailClimb` і налаштуваннями естакади та тунелю вище. Де відгалуження зустрічає магістраль, обидва лежать рівно, як і станція поруч.

**Розв’язка.** Відгалуження приєднується лише до ближньої колії магістралі. Ця колія розривається там, де її зустрічає середина відгалуження, ліва колія відгалуження повертає в неї ліворуч, а права повертає праворуч, а дальня колія йде прямо. З двома коліями, магістраллю вгорі та відгалуженням, що йде знизу:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` це залізничний насип, а `o` колія. Де два відгалуження прибували б у межах кількох блоків одне від одного, перша лінія другого села зсувається, щоб вирівнятися з першою, і вони сходяться на хрестовині: кожне відгалуження зливається лише зі своєю ближньою колією точно так, як вище, обидві колії магістралі розриваються в центрі відгалуження, і жодна рейка не перетинає іншу:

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

**Метро.** У пакеті лише з лініями метро зв’язок несе першу лінію метро села. Лінія виходить із землі до магістралі, рампа довжиною `villageSubwayDepth`, помножене на `villageSubwayClimb` рядів, і сягає станції та розв’язки на поверхні; село такого виду з’єднується лише з одного боку, того, де зв’язок коротший, а магістраль є наземною залізницею, побудованою за налаштуваннями `villageRail`. Де відгалуження не має місця для цієї рампи та своєї станції, магістраль натомість спускається до метро: увесь зв’язок, відгалуження й магістраль, лишається під землею на `villageSubwayDepth`, будується за налаштуваннями `villageSubway` і сходиться в тій самій розв’язці без станції.

#### Оздоблення села

*села*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Параметр              | Тип                     | Типове значення | Що робить                                                                                                                                                                                         |
| --------------------- | ----------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | список `name=weight`    | немає           | Розсіює власний worldgen цього пакета вздовж узбіч сільських доріг. Назва є ключем реєстру worldgen, вага є часткою місць для цього запису, а `empty=weight` є часткою місць, що лишаються голими |
| `villageDecorSpacing` | ціле число, від 1 до 16 | `3`             | Крок між місцями оздоблення вздовж кожного боку сільської дороги, у блоках. Обмежується від 1 до 16. Шаблон, ширший за крок, може тіснити сусіда                                                  |

`villageDecor` розсіює власний worldgen пакета вздовж узбіч сільських доріг, і саме це не дає селу виглядати як будинки, що стоять у голій траві. Кожен запис має вигляд `name=weight`: назва є ключем реєстру worldgen, `mypack:street_flowers`, а вага є часткою місць для цього запису. Назва `empty` є часткою місць, що лишаються голими, і саме її треба підібрати правильно, бо список без неї заповнює кожне місце на кожному узбіччі, і село виходить розсадником, а не вулицею.

Місця лежать вздовж кожного боку дороги з кроком `villageDecorSpacing` блоків, типово три, відрахованих від координат світу, тож крок переходить з одного шматка дороги в наступний. Шаблон, ширший за крок, може тіснити сусіда. Місце пропускається там, де воно потрапляє всередину будь-якої частини села, на саму дорогу, перед двері або там, де земля не є відкритим повітрям над чимось твердим. Що росте на місці, визначається за зерном світу та самим місцем, тож той самий світ завжди розсіює однаково.

Назва вказує на звичайний запис worldgen із `<namespace>/worldgen/*.json`, тож підійдуть `decoration`, `tree` чи `imprint`, і кожен зберігає власні блоки, розміри та розсіювання. Тут використовується лише форма цього запису: його біоми, виміри, висоти й рідкість є тим, як він засіває себе по світу загалом, а село їх не враховує, тож запис, призначений для узбіччя, найкраще писати лише для нього. Узбіччя є відкритим повітрям над землею, тож такому записові потрібен `replace`, заданий як `minecraft:air`; запис, що ніколи не називає `replace`, отримує звичайне типове `minecraft:stone` і тихо нічого тут не ставить.

Коли `terrainAdaptation` є `true`, усе, що виростає на місці, захищене від власного впорядкування села, тож дерево, що стоїть на узбіччі, не зрубується знову, коли оздоблюється наступний чанк. Коли `terrainAdaptation` є `false`, впорядкування, від якого треба захищати, немає, а розсіювання таке саме.

#### Налаштування сіл за біомами

*села*

**Один біом може будувати інакше.** Об’єкт `biomes` усередині `settings` містить власні налаштування сіл для названого біому, тож село в пустелі кладе вулиці з пісковику там, де село на рівнині кладе бетон, і жодне з них не потребує окремого пакета. Назвіть біом його id, `minecraft:desert`, або типом біому Forge, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` та іншими; точний id розглядається раніше за типи, тож загальне правило можна перевизначити для одного біому. Усе, що не названо всередині розділу, відступає до простого налаштування над ним.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Відповідає на це кожен параметр блока дороги, моста, залізниці, метро, станції чи каналізації, а синтаксис зваженої суміші працює всередині розділу так само, як зовні. Біом читається під час будівництва частини, а блоки беруться знову скрізь, де земля змінює біом, тож дорога чи залізниця, що виходить із пустелі, змінює матеріал на самому кордоні. Рядок журналу під час завантаження світу каже, скільки розділів поставив пакет, і називає їх, а з увімкненим налагодженням кожен біом каже, який розділ він узяв, або що не взяв жодного і чому відповів би.

### Blast Plaster

*що робить кожна група*

Що відбувається після вибуху, з `<namespace>/blastplaster/*.json`. `default` дає пакетам вирішувати, `global` ігнорує файли пакетів і залишає власні типові значення цього моду над конфігурацією Blast Plaster, а `off` повністю повертає Blast Plaster його власній конфігурації.

### Структури

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| Параметр                        | Тип                                           | Типове значення | Що робить                                                                                                                                                                                                       |
| ------------------------------- | --------------------------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | список `structure=chunks`                     | ванільне        | На якій відстані одна від одної засіваються структури. Сягає храмів, монументів, особняків, міст Енду та фортець; для `mineshafts` число означає один чанк із такої кількості, бо саме так ваніль їх розміщує   |
| `structureSeparation`           | список `structure=chunks`                     | ванільне        | Найменша відстань між двома структурами. Сягає монументів, особняків, міст Енду, фортець і сіл, для яких це найменша кількість чанків між одним селом і наступним, що б не дозволяла сітка                      |
| `structureMinDistanceFromSpawn` | список `structure=blocks`                     | ванільне        | Як далеко від спавну світу починає генеруватися структура                                                                                                                                                       |
| `structureBiomes`               | список `structure=biome,biome`                | ванільне        | У яких біомах генерується структура, за назвою в реєстрі або типом словника біомів. Сягає кожної структури, крім міст Енду, бо в цій версії Енд є одним біомом                                                  |
| `structureBiomesAreBlacklist`   | список `structure=true` або `structure=false` | `false`         | Напрям списку біомів кожної структури                                                                                                                                                                           |
| `structureSpawns`               | список `structure=entity:weight:least:most`   | ванільне        | Моби, яких структура спавнить, що б не казав навколишній біом. Такий список зберігають лише храми, монументи та фортеці Незеру; порожній рядок після знака рівності зупиняє спавн власних істот цією структурою |
| `structureSpawners`             | список `structure=entity`                     | ванільне        | Що спавнить породжувач монстрів усередині ванільної структури, через кому для випадкового вибору на породжувач монстрів. Чотири, що розміщують його, це підземелля, шахти, фортеці Незеру та фортеці            |
| `structureAt`                   | список `structure=x,z`                        | немає           | Закріплює структуру в точному місці. Див. [Структури в точних місцях](07-generating-the-world.md#структури-в-точних-місцях)                                                                                     |
| `structureMost`                 | список `structure=count`                      | немає           | Найбільша кількість структури, яку може вмістити вимір. Читають лише села, а закріплене за допомогою `structureAt` засновується незалежно                                                                       |

Ванільні структури можна вимкнути за назвою, окремо для кожного виміру. Розміщення керується чотирма списками, записаними як `structure=value`, по одному на рядок: `structureSpacing` для відстані, на якій їх засівають, `structureSeparation` для найменшої відстані між двома, `structureMinDistanceFromSpawn` для того, як далеко вони починаються, і `structureBiomes` разом із `structureBiomesAreBlacklist` для того, де їм дозволено бути.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Не кожна структура розуміє кожне налаштування. Відстань сягає храмів, монументів, особняків, міст Енду та фортець; для `mineshafts` число означає один чанк із такої кількості, а не сітку, бо саме так ваніль їх розміщує. Розділення сягає монументів, особняків, міст Енду, фортець і сіл, для яких це найменша кількість чанків між одним селом і наступним, що б не дозволяла сітка. `structureMost` обмежує, скільки структур одного виду може вмістити вимір, `villages=100`: щойно засновано стільки, жодне наступне не засновується, де б його поставила сітка, а село, закріплене за допомогою `structureAt`, засновується незалежно. Читають його лише села. Біоми сягають кожної структури, крім міст Енду, бо в цій версії Енд є одним біомом і вибирати нема з чого. Міста Енду все ж обирають власне місце в межах сітки: вони стоять лише на зовнішньому острові, поверхня якого сягає y60, тож збільшення їхньої відстані проріджує їх, але не може поставити жодне над порожнечею. Фортеці Незеру стоять на фіксованій сітці, яку ваніль не відкриває, тож їх сягають лише списки біомів і відстані від спавну. Села зберігають власні `villageSpacing`, `villageBiomes` та решту.

`structureSpawns` замінює мобів, яких спавнить структура, що б не казав навколишній біом, записується як `structure=namespace:entity:weight:least:most`, через кому:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

У цій версії такий список зберігають лише храми, монументи та фортеці Незеру; села розміщують своїх селян із самих частин, а шахти, фортеці та міста Енду використовують породжувачі монстрів й розміщених мобів. Порожній рядок після знака рівності, як з монументами вище, зупиняє спавн власних істот цією структурою.

`structureSpawners` каже, що спавнить породжувач монстрів усередині ванільної структури, записується як `structure=namespace:entity`, через кому для випадкового вибору на породжувач монстрів:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Чотири ванільні структури розміщують породжувач монстрів: кімната підземелля, коридор шахти, трон фортеці Незеру та зала порталу фортеці. Кожну сягають окремо, тож породжувачі монстрів, розміщені іншими модами, не чіпаються ніколи. Підземелля зазвичай обирають зі списку, який моди додають через Forge, тож їх називання тут перебирає на себе й цей вибір.

Відстань визначає, де засівається структура, тож її зміна у світі, що вже існує, залишає наявне і ставить нові на іншу сітку.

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
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| Параметр                      | Тип                       | Типове значення | Що робить                                                                                                                                                                                                                            |
| ----------------------------- | ------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surfaceDayMonsterRate`       | дробове число             | `1.0`           | Множник ворожого спавну на поверхні вдень, де `1.0` означає ваніль, тож спавн на поверхні вдень можна вимкнути, не чіпаючи печер                                                                                                     |
| `surfaceNightMonsterRate`     | дробове число             | `1.0`           | Те саме для поверхні вночі                                                                                                                                                                                                           |
| `undergroundDayMonsterRate`   | дробове число             | `1.0`           | Те саме під землею вдень                                                                                                                                                                                                             |
| `undergroundNightMonsterRate` | дробове число             | `1.0`           | Те саме під землею вночі                                                                                                                                                                                                             |
| `monsterCap`                  | ціле число                | `-1`            | Скільки ворожих мобів може бути завантажено одночасно. У ванілі 70, а `-1` залишає як є                                                                                                                                              |
| `creatureCap`                 | ціле число                | `-1`            | Те саме для мирних тварин. У ванілі 10                                                                                                                                                                                               |
| `ambientCap`                  | ціле число                | `-1`            | Те саме для кажанів і подібних. У ванілі 15                                                                                                                                                                                          |
| `waterCreatureCap`            | ціле число                | `-1`            | Те саме для кальмарів. У ванілі 5                                                                                                                                                                                                    |
| `monsterSpawnLight`           | ціле число                | `-1`            | Найбільше блокове світло, яке терпить ворожий спавн, понад ванільні перевірки. `0` відповідає сучасному правилу, за яким смолоскип повністю захищає печеру; `-1` залишає ванільну випадковість                                       |
| `skyAnimals`                  | логічне значення          | `true`          | `true`: мирні моби оселяються на землі, яку світ Rubic генерує над вікном свого рельєфу, передусім на небесних островах. `false`: тварини й кажани лишаються на землі внизу. Породжувачі монстрів не зважають на жодне з цих значень |
| `threatItems`                 | список `item=level,count` | немає           | Предмети, що підвищують рахунок загрози носія, з необов’язковим `,each` або `,batch`: `each`, типово, додає рівень за кожен предмет у руках до `count`; `batch` додає його один раз за кожні повні `count`                           |
| `threatLevels`                | список цілих чисел        | немає           | Рахунки, з яких починається кожна смуга, за зростанням, тож `10, 25, 50` дає три смуги. Порожній список вимикає рівень загрози                                                                                                       |
| `threatMost`                  | ціле число                | `-1`            | Обмежує рахунок. `-1` залишає його необмеженим                                                                                                                                                                                       |
| `threatSpawnRate`             | дробове число             | `1.0`           | Масштабує ворожий спавн у межах 128 блоків від носія у верхній смузі, понад інші множники, а нижні смуги беруть пропорційну частку                                                                                                   |
| `threatNotice`                | дробове число, блоки      | `0.0`           | На скільки блоків далі ворожі моби, зокрема ванільні, бачать носія у верхній смузі, знову розподілено по нижніх смугах                                                                                                               |
| `threatSays`                  | список `band=message`     | немає           | Рядки, які показуються жовтим, коли змінюється власна смуга гравця, де смуга `0` є рядком для повернення нижче першої смуги                                                                                                          |

Частоти спавну мобів і ліміти, для кожного біому. Ворожий спавн масштабується параметрами `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` і `undergroundNightMonsterRate`, кожен є множником, де `1.0` означає ваніль, тож спавн на поверхні вдень можна вимкнути, не чіпаючи печер. Ліміти: `monsterCap`, `creatureCap` для мирних тварин, `ambientCap` для кажанів і подібних та `waterCreatureCap` для кальмарів; у ванілі це 70, 10, 15 і 5, а `-1` залишає відповідний ліміт без змін. `monsterSpawnLight` обмежує блокове світло, яке терпить ворожий спавн, понад ванільні перевірки: `0` відповідає сучасному правилу, за яким смолоскип повністю захищає печеру, а `-1`, типове значення, залишає ванільну випадковість. `skyAnimals` вирішує, чи оселяються мирні моби на землі, яку світ Rubic генерує над вікном свого рельєфу, передусім на небесних островах: `true`, типово, залишає ванільні стада там, де лежить верхній блок, а `false` залишає тварин і кажанів на землі внизу. Породжувачі монстрів ігнорують обидва варіанти.

Рівень загрози оцінює, що несе кожен гравець, і дає світові відповісти. `threatItems` перелічує предмети, що враховуються, як записи `item=level,count` з необов’язковим `,each` або `,batch` наприкінці: `each`, типово, додає рівень за кожен предмет у руках, враховуючи не більше ніж `count` їх, а `batch` додає рівень один раз за кожні `count` у руках, лише повні партії. Кількість понад розмір стека предмета обрізається до розміру стека, тож повний стек є найбільшим, що може врахувати один запис, а предмет може мати метадані, як `minecraft:dye:4`. Носієм є кожна завантажена сутність, що тримає предмети, не лише гравці: основний інвентар гравця, броня та друга рука, а з установленим Baubles ще й слоти, які він носить, кинутий стек, усе з інвентарем предметів, як-от в’ючний мул зі скринею чи вагонетка зі скринею, а також предмети в руках і броня будь-якого іншого моба, тож територія лишається небезпечною навколо того, що лежить, їде чи ходить там. Гравці в творчому режимі та спостерігачі нічого не набирають. `threatLevels` є рахунками, з яких починається кожна смуга, за зростанням, тож `[10, 25, 50]` дає три смуги, а `threatMost` обмежує рахунок, `-1` залишає його необмеженим. Рахунок береться кожні п’ять секунд. `threatSpawnRate` масштабує ворожий спавн у межах 128 блоків від носія у верхній смузі, понад інші множники, а нижні смуги беруть пропорційну частку зміни: `2.0` подвоює його вгорі й додає третину в першій зі трьох смуг. `threatNotice` показує, на скільки блоків далі ворожі моби, зокрема ванільні, бачать носія у верхній смузі, знову пропорційно розподілено по нижніх смугах. `threatSays` є рядками, які показуються жовтим, коли змінюється власна смуга гравця, як записи `band=message`, де смуга `0` є рядком для повернення нижче першої смуги. Варіант сутності може задати `threatLeast`, щоб спавнитися природно, лише поки носій у межах 128 блоків стоїть у цій смузі або вище. Якщо будь-який зі списків порожній, рівень загрози вимкнено.

### Розташування структур

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Параметр              | Тип                     | Типове значення                             | Що робить                                                                                                                                                    |
| --------------------- | ----------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureAdaptation` | список `structure=mode` | села та особняки `beard_thin`, решта `none` | До яких структур підлаштовується рельєф і як: села, фортеці, шахти, монументи та особняки. Режими: `none`, `bury`, `beard_thin`, `beard_box` і `encapsulate` |

`structureAdaptation` визначає, до яких структур підлаштовується рельєф і як. Записується як `structure=mode`, наприклад `"mansions=bury"`, `"monuments=none"`, і охоплює села, фортеці, шахти, монументи та особняки. Режимів п’ять, ті самі, що й у сучасних версіях: `none`, `bury`, `beard_thin`, `beard_box` і `encapsulate`. Села й особняки мають `beard_thin`, якщо не перевизначено, а все інше має `none`, якщо не названо. Храми поки що назвати не можна, бо вони розміщують себе лише в міру будівництва, тож рельєфу немає до чого підлаштуватися вчасно.

### Розташування сіл

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Параметр            | Тип              | Типове значення | Що робить                                                                                                                                                                                                                                                     |
| ------------------- | ---------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | логічне значення | `false`         | `true`: змінює те, як села обирають ґрунт і сідають на нього: вирівняні дороги, посаджені будівлі, обвалування навколо них і все інше, що описано в цьому розділі. Укладене залишається назавжди. `false`: села обирають ґрунт і сідають на нього як звичайно |

**Укладене залишається назавжди.** Налаштування перекроює рельєф під час створення світу, тож усе, що воно помістило в збереження, там і залишається. Село зі старішої збірки новіша не переробляє й не виправляє, тому два світи з одним зерном, створені на різних версіях моду, не збігатимуться, а села у світі є знімком того дня, коли ці чанки згенерувалися.

`terrainAdaptation` змінює те, як села обирають ґрунт і сідають на нього. Його перенесено за духом із того, як сучасні версії розміщують свої структури, а тоді доведено далі. Село закладається лише в чанку, де ґрунт відрізняється не більше ніж на десять блоків, і ніколи ближче ніж за вісім чанків від іншого села. Області, де такого чанка немає, не закладають нічого. Колодязь сідає на найнижчий ґрунт, якого торкається його власна основа, і все село зміщується разом із ним, тож решта вирівнюється вже від нього.

Дороги вирівнюються в міру прокладання: поверхня йде за найнижчим природним ґрунтом по всій ширині дороги, горби зрізаються, ями засипаються, ухил не перевищує одного блока на крок, а короткі провалини перекриваються дошками. Покриття дороги залежить від ґрунту, яким вона йде: стежки по землі, пісковик по піску, випалена глина в мезі, гравій по каменю та гравію, дошки над водою. Тож у пустельному селі вулиці з пісковику, а не ґрунтова колія, і дороги більше не зникають там, де ґрунт не трава. Де дві дороги перетинаються, вони сходяться на нижчій із двох висот, бо лише висота, до якої дотягуються обидві, не лишає між ними сходинки.

Кожна будівля сідає на блок вище за дорогу, до якої виходить. Рівень беруть з уже прокладеної дороги або передбачають за ґрунтом, на який дорога ляже, якщо її ще не збудовано. Тож сходи перед порогом лежать на поверхні дороги, а двері стоять за ними. Будівля, під якою деінде знадобилося б більше двох блоків насипного ґрунту, там не будується: вона зсувається вздовж дороги до дванадцяти блоків у пошуках найпологішого місця й узагалі відкидається, якщо такого немає. Тому села на зламаному ґрунті виходять рідшими, але без будівель на постаментах. Кільце навколо будівлі підсипається з боку спуску й зрізається з боку підйому, а далі кожне наступне кільце на блок нижче.

Ферми зберігають ванільний рівень ґрунту. Ліхтарні стовпи стоять на висоті дороги, яку освітлюють, а не узбіччя поруч, і під ними підсипається ґрунт там, де дорога йде вище за узбіччя. Ванільні стовпи з смолоскипами з розкладки виключено, бо ці їх замінюють. Під кожною будівлею ґрунт підсипається до найближчої опори з того самого матеріалу, на якому вона стоїть, стіни й дверні прорізи прорізаються в схилах, а земля знімається з дахів. Будь-яке дерево, що стоїть у структурі, зрубується цілком: його листя зникає разом із деревиною, а листя, яке ще належить уцілілій гілці, залишається. Особняки та розкидані об’єкти (храми, хатини, іглу) мають задовольняти той самий стандарт рівного ґрунту, перш ніж їм дозволять з’явитися.

Налаштування змінює сам рельєф під час його створення, тож світ, згенерований із `true`, відрізняється від світу, згенерованого з `false`; те саме попередження несуть і сучасні версії. Типово воно `false`, доки пакет цього не вимагатиме.

### Корінна порода

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| Параметр                            | Тип                      | Типове значення                    | Що робить                                                                                                                                                                                                                                           |
| ----------------------------------- | ------------------------ | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | логічне значення         | `false`                            | `true`: замінює нерівний шар корінної породи на дні світу пласкими шарами. Лише нові чанки, доки `flatBedrockRetrogen` не є `true`. `false`: корінна порода лишається нерівною                                                                      |
| `flatBedrockRetrogen`               | логічне значення         | `false`                            | `true`: вирівнює корінну породу також у чанках, які вже існують. Кожен чанк обробляється один раз і пам’ятає це, а скасувати цього не можна: початковий візерунок ніде не записано. `false`: чанки, які вже існують, зберігають свою корінну породу |
| `flatBedrockRetrogenKey`            | текст                    | `0000`                             | Змініть його, щоб кожен чанк знову підходив для вирівнювання. Чанків, що вже існують, це торкається лише коли `flatBedrockRetrogen` є `true`                                                                                                        |
| `bedrockLayers`                     | ціле число               | `1`                                | Скільки шарів корінної породи залишається                                                                                                                                                                                                           |
| `flatBedrockRoof`                   | логічне значення         | `false`                            | `true`: вирівнює також стелю з корінної породи там, де вона є у вимірі, як-от дах Незеру. `false`: стеля з корінної породи лишається зубчастою                                                                                                      |
| `flatBedrockFiller`                 | блок                     | порожньо                           | Чим замінюється прибрана корінна порода. Якщо значення порожнє, вибір за виміром, тобто камінь, незерак, камінь Енду                                                                                                                                |
| `flatBedrockFillers`                | список `dimension=block` | типові значення для Незеру та Енду | Наповнювач для окремого виміру, що перекриває `flatBedrockFiller` для названих вимірів                                                                                                                                                              |
| `flatBedrockDimensions`             | список цілих чисел       | `0`, Верхній світ                  | Виміри, у яких вирівнюється. Порожній список означає всі                                                                                                                                                                                            |
| `flatBedrockDimensionsAreBlacklist` | логічне значення         | `false`                            | `true`: вирівнювання пропускає перелічені виміри. `false`: застосовується лише до них                                                                                                                                                               |
| `flatBedrockBiomes`                 | список назв біомів       | немає                              | Біоми, у яких вирівнювати корінну породу, за звичною назвою, повною назвою з реєстру, голим шляхом або типом словника біомів `#`, у будь-якому регістрі літер. Порожній список означає будь-який біом                                               |
| `flatBedrockBiomeTypes`             | список типів словника    | немає                              | Типи словника біомів, у яких вирівнюється, разом із `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` та інші                                                                                                                                       |
| `flatBedrockBiomesAreBlacklist`     | логічне значення         | `false`                            | `true`: вирівнювання пропускає перелічені біоми. `false`: застосовується лише до них                                                                                                                                                                |

`flatBedrock` замінює нерівний шар пласкими, за вимірами та за біомами, з блоком-наповнювачем на ваш вибір. `flatBedrockRetrogen` робить те саме з чанками, що вже існують. Скасувати це не можна: початковий візерунок ніде не записано. `bedrockLayers` задає, скільки шарів залишається, `flatBedrockRoof` робить і стелю там, де вона є у вимірі, а `flatBedrockFiller` задає, чим замінюється прибрана корінна порода. Залиште його порожнім, щоб обирати за виміром, а `flatBedrockFillers` замість цього називає окремий для кожного виміру. Яких вимірів і біомів це стосується, задають `flatBedrockDimensions`, `flatBedrockBiomes` і `flatBedrockBiomeTypes`, а `flatBedrockDimensionsAreBlacklist` і `flatBedrockBiomesAreBlacklist` перетворюють ці списки на винятки.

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

Сутності коштують серверові більше за все інше, і більшість із них перебувають далеко від будь-якого гравця. `slowDistantEntities` дає чанку, у межах `slowDistance` блоків від якого немає гравця, один такт зі `slowRate`. Усе, що в ньому є, як і раніше рухається, плаває, горить і зникає, лише повільніше. Жодна сутність не залишається зовсім без тактів.

| Ключ                  | Обов’язково | Значення                                       | Типове значення       | Що робить                                                                                                                              |
| --------------------- | ----------- | ---------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | ні          | логічне значення                               | `true`                | `true`: сповільнюється взагалі що-небудь. `false`: ніщо не сповільнюється                                                              |
| `slowedKinds`         | ні          | список із `items`, `experience`, `projectiles` | `{items, experience}` | Яким видам дістається менше тактів. Усе, що думає саме, сповільнюється інакше й тут не називається. Механізми не сповільнюються ніколи |
| `slowDistance`        | ні          | ціле число, від 64                             | `192`                 | На якій відстані від найближчого гравця чанк сповільнюється                                                                            |
| `slowRate`            | ні          | ціле число, від 1 до 20                        | `4`                   | Один такт із такої кількості дістається сповільненому чанку. `1` не сповільнює нічого                                                  |
| `neverSlowed`         | ні          | список назв сутностей                          | немає                 | Їх не чіпають, як би далеко вони не були                                                                                               |
| `slowRecheck`         | ні          | ціле число, від 1 до 100                       | `20`                  | Як часто відстань до найближчого гравця обчислюється заново                                                                            |

Усе, що думає саме, тобто кожен моб, тварина, селянин і ґолем, з якого б моду воно не було, обробляється інакше, ніж решта, і в `slowedKinds` не називається взагалі. Йому ніколи не зменшують кількість тактів, бо гравець може побачити, як воно йде. Натомість воно тикає кожен такт, але думає рідше: та частина його розуму, що вирішує, чим зайнятися далі, а вона ж і найдорожча, питається один раз зі `slowRate`, а не кожен третій такт. Воно так само рухається, падає, тоне, горить і прокладає шлях, просто рідше змінює рішення, поки поруч нікого немає. Дивитися тут нема на що: ані ривків, ані надолужування. Те, до чого гравець підійде, повертається до звичайної поведінки раніше, ніж потрапить у поле зору. Оскільки цього не можна помітити, це не вибір: воно відбувається всюди, де `slowDistantEntities` є `true`.

Те, чому зменшують такти, усе одно старіє звичайним темпом. Викинутий предмет і куля досвіду мають власний лічильник, що визначає, коли вони зникнуть, і в такт, який сповільнений чанк не бере, цей лічильник усе одно посувається. Тож предмет, як і раніше, лежить на землі п’ять хвилин, а не двадцять. Зменшується лише те, що він робить кожен такт, а не те, як довго він існує.

Чанк, який щось навмисно тримає завантаженим, не сповільнюється ніколи, як би далеко він не був. Це чанки, які тримає чанклоадер, і весь сенс їх тримати в тому, щоб усе в них продовжувало працювати, тож ферма, залишена працювати, поки власник десь інде, працює в темпі, на який її збудовано. Чанки навколо спавну світу до них не належать, бо їх ніхто не просив, тому вони сповільнюються, як і будь-де.

Чанк сповільнюється або не сповільнюється цілком, тож те, що всередині, поводиться як слід: предмети падають в одну купу, моб, як і раніше, іде за сусіднім. Кожен гравець рахується сам за себе, тож у того, хто пішов сам, навколо лишається тиха ділянка, де б він не був. Дещо залишають у спокої, як би далеко воно не було: те, на чому їдуть, що має ім’я, приборкане, на повідку, світиться, захищене від зникнення, під ефектом або вже женеться за гравцем. Як і всі механізми. Це стосується кожного світу, зокрема доданого модом.

### Спостереження за роботою чанків

*що робить кожна група*

Коли `worldgenDebug` є `true`, рядок кожні сто раундів розповідає, на що світ витрачає роботу з чанками: скільки чанків створено з нуля, скільки довелося повернути після того, як їх відпустили, скільки з тих повернених прийшло з диска, а не з черги, що ще чекає на запис, скільки файлів регіонів відкрито й як часто їх закривали всі разом, а також найбільшу кількість утримуваних чанків і незавершених записів у будь-який момент. Він написаний, щоб з’ясувати, на чому генерація землі втрачає час: на самій генерації чи на поверненні тієї самої землі назад. Тому його варто вмикати перед великою попередньою генерацією й вимикати після неї.

Услід за ним ідуть ще три рядки: один про запис чанків назад у сховище, один про їх освітлення й один, що розділяє створення самої землі на ґрунт, оздоблення від гри та оздоблення від кожного моду, з п’ятьма найгіршими за назвою. Тоді повільний світ можна прочитати як чотири окремі витрати замість однієї, а відповідальний мод називається, а не вгадується.

### Створення суші наперед

*що робить кожна група*

Достатньо великий, щоб мати власний розділ, див. [Попередня генерація](07-generating-the-world.md#попередня-генерація).

### Блоки, що чекають на чергу

*що робить кожна група*

Розтікання води, застигання лави й ріст посівів — це все блоки, які певний час чекають, перш ніж щось зробити, а гра тримає кожен із них в одній купі. Щоразу, коли записується чанк, вона проходить усю цю купу від краю до краю в пошуках тих небагатьох, що йому належать. Тому чим більше їх у світі, тим повільніший кожен запис, незалежно від того, чи є їх взагалі в записуваному чанку. Їх сортують за чанком, у якому вони перебувають, а сортування викидається й виконується знову, щойно купа змінюється або раунд іде далі, тож запис чанка дивиться лише на жменьку навколо нього.

### Місце для зростання кількості блоків у чанку

*що робить кожна група*

Чанк зберігається зрізами, і кожен зріз тримає список видів блоків у ньому, починаючи з місця на шістнадцять. Перехід за шістнадцять означає створення більшого списку й копіювання в нього всіх чотирьох тисяч блоків зрізу, потім знову на тридцяти двох і знову на шістдесяти чотирьох. Ґрунт із кількома сортами каменю та руди проходить усі ці пороги, тож це робиться чотири рази задля невеликого запасу. Тепер при першому ж переповненні береться одразу найбільший із цих розмірів: одне копіювання замість чотирьох, ціною кількох кілобайтів на зріз, який за мить і так піде в діло.

### Підготовка чанків до запису

*що робить кожна група*

Перш ніж чанк можна записати, його перетворюють на форму, що йде на диск. Це прохід по кожному його блока з пошуком кожного в таблиці за назвою. Ґрунт складається з довгих ділянок того самого, тож той самий пошук виконується тисячі разів для того самого каменю, а відповідь на останній просто зберігається й використовується знову, коли наступний блок такий самий. Вимкнути це не можна, бо зважувати нічого: відповідь в обох випадках однакова.

### Запис чанків

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Параметр           | Тип               | Типове значення | Що робить                                                                                                                                                                                                      |
| ------------------ | ----------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | ціле число, чанки | `100`           | Скільки готових чанків може чекати на запис, перш ніж записувач перестане відпочивати соту частку секунди після кожного й почне писати так швидко, як може. `0` залишає його відпочивати завжди, як робить гра |

Гра записує готові чанки у власному потоці, по одному, відпочиваючи соту частку секунди після кожного. Це тримає її на рівні близько сотні чанків на секунду, яким би швидким не був диск. Поки хтось грає, цього вдосталь, а коли земля створюється масово, цього зовсім не вистачає, тож незаписані чанки накопичуються в пам’яті. `hurryWritesAbove` каже, скільки їх може чекати, перш ніж він перестане відпочивати й почне писати так швидко, як може. `100` є типовим значенням і збігається з точкою, у якій сама гра починає стримувати генерацію; `0` залишає його відпочивати завжди, як робить гра. Поки кількість тих, що чекають, мала, а так є в кожну звичайну мить гри, нічого не змінюється.

Щоразу, коли виконується прибирання, про нього записується рядок одразу, як воно відбувається: який збирач спрацював, скільки це тривало, скільки було зайнято до і після та скільки місця мала гра на той момент. Якщо це місце змінюється, про це сказано, бо саме зростання місця спричиняє найдовші з цих пауз: гра, запущена з меншим місцем, ніж їй зрештою потрібно, зупинятиметься, щоб його збільшити, знову і знову, у моменти, що не мають нічого спільного з тим, чим вона зайнята. Запуск із найбільшим дозволеним місцем цілком цього уникає.

Останній рядок каже, скільки робочого сміття викинуто з останнього разу, скільки тривало його прибирання й у скільки проходів, а також яку частку дозволеного їй місця гра тримає наразі. Створення землі за своєю природою викидає дуже багато, бо кожен чанк перед записом перетворюється на свіжі масиви, а прибирання відбувається між раундами, а не під час них, тож воно проявляється як ривок, а не як час в будь-якому з наведених вище лічильників.

### Чанки спавну

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Параметр           | Тип                       | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ------------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | ціле число, блоки         | `128`           | На якій відстані від точки спавну світу, у блоках, чанки тримаються завантаженими незалежно від того, чи є там хтось. B блоків тримають `r = (B + 8) / 16` чанків у кожен бік від чанка спавну, усього `(2r+1)²`, а під час запуску світ готує навколо нього `(2r+9)²` чанків. `128` — це те, що робить гра, з 289 утримуваними й 625 підготовленими, а `0` не тримає й не готує жодного |
| `spawnChunkRadii`  | список `dimension=blocks` | немає           | Радіус для одного виміру, який перекриває `spawnChunkRadius` для названих вимірів                                                                                                                                                                                                                                                                                                        |

Гра тримає чанки навколо точки спавну світу завантаженими незалежно від того, чи є там хтось, щоб модам було де завжди тикати. Це 128 блоків у кожен бік, близько 289 чанків, і в самій грі це не налаштовується. `spawnChunkRadius` задає цю відстань. `128` — це те, що робить гра, і воно типове; менше число тримає менший якір, а `0` не тримає нічого, тож область спавну вивантажується, як і будь-яка інша. `spawnChunkRadii` задає радіус для одного виміру, записаний як `dimension=blocks`, по одному на рядок, і перекриває `spawnChunkRadius` для названих вимірів.

Тримає їх лише вимір, зареєстрований як такий, що тримає свій спавн, а в самій грі це тільки Верхній світ; Незер і Енд ніколи їх не тримали, тож задавати це для них нічого не змінює. Вимір, доданий модом, тримає їх лише тоді, коли мод цього попросив, а мод, що попросив, часто тягне другі 289 чанків, яких пакет ніколи не хотів. Чи залишається світ завантаженим взагалі, є окремою справою, якої це не чіпає: вимір, позначений модом як такий, що залишається завантаженим, залишається завантаженим і за `0`, він просто перестає тримати чанки. Більшості модів, що використовують спавн як якір, потрібно, щоб там щось було, а не 289 чанків цього, тож мале число зазвичай залишає їх працювати, а `0` ні.

### Світ порожнечі

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| Параметр                          | Тип                | Типове значення   | Що робить                                                                                                                                                                           |
| --------------------------------- | ------------------ | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | логічне значення   | `false`           | `true`: генерує порожній світ із платформою в точці спавну й зупиняє появу мобів, тварин, структур і всього, що інакше згенерував би там мод. `false`: світ генерується як звичайно |
| `voidPlatformBlock`               | блок               | `minecraft:stone` | З чого зроблена платформа                                                                                                                                                           |
| `voidPlatformSize`                | ціле число, блоки  | `9`               | Ширина платформи, округлена вниз до непарного числа, щоб вона стояла по центру спавну                                                                                               |
| `voidPlatformHeight`              | ціле число         | `64`              | На якій висоті над дном світу стоїть платформа                                                                                                                                      |
| `voidWorldDimensions`             | список цілих чисел | `0`, Верхній світ | Які виміри спустошуються. Платформу отримує лише Верхній світ                                                                                                                       |
| `voidWorldDimensionsAreBlacklist` | логічне значення   | `false`           | `true`: перелічені виміри це ті, що лишаються недоторканими. `false`: зачіпаються лише перелічені виміри                                                                            |

`voidWorld` генерує порожній світ із платформою в точці спавну й зупиняє появу мобів, тварин, структур і всього, що інакше згенерував би там мод. Блок, розмір і висота платформи задаються `voidPlatformBlock`, `voidPlatformSize` і `voidPlatformHeight`; розмір округлюється вниз до непарної кількості блоків, щоб платформа стояла по центру спавну. `voidWorldDimensions` обирає, які світи спустошуються, типово лише Верхній світ, а `voidWorldDimensionsAreBlacklist` перетворює цей список на той, що його слід залишити в спокої. Незер і Енд спустошуються так само, як і Верхній світ, незалежно від того, чи це ті, що будує ця версія, чи ті, якими їх замінив мод. Платформу отримує лише Верхній світ, тож шлях у спустошений Незер чи Енд пакет забезпечує сам. У спустошеному Енді також немає ні дракона, ні кристалів, ні фонтана з корінної породи, бо бій, що їх будує, так і не починається.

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
| `dragonFight` | логічне значення | `true`          | `true`: відбувається все це взагалі: дракон, його смуга, кристали, фонтан, на якому він стоїть, і відродження, яке гравець розпочав би кристалами Енду. Належить до групи `structures`. `false`: нічого з цього не відбувається |

`dragonFight` належить до групи `structures` і визначає, чи відбувається все це взагалі: дракон, його смуга, кристали, фонтан, на якому він стоїть, і відродження, яке гравець розпочав би кристалами Енду. Спустошений Енд обходиться без нього, доки пакет не попросить, а звичайний Енд його має, доки пакет не скаже іншого, тож `dragonFight` варто задавати в обидва боки.

### Рельєф

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| Параметр                        | Тип                | Типове значення                  | Що робить                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------- | ------------------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | рядок              | порожньо                         | Тип світу, з яким створюється кожен новий світ, що б не обрали на екрані, де його створювали: `default`, `largebiomes`, `amplified`, `customized` або доданий модом. Виділений сервер записує його в `server.properties` як `level-type` до завантаження світів, якщо тільки `level-type` уже не називає один із `worldTypeExceptions`. Якщо значення порожнє, вибір лишається за тим, хто створює світ |
| `worldTypeExceptions`           | список типів світу | `flat`, `debug_all_block_states` | Вибори, які `worldType` залишає в силі                                                                                                                                                                                                                                                                                                                                                                  |
| `worldSeed`                     | рядок              | порожньо                         | Зерно, з яким створюється кожен новий світ, записане так, як його було б введено: число береться як є, а все інше перетворюється на число так, як це робить гра. Виділений сервер записує його в `server.properties` як `level-seed` до завантаження світів                                                                                                                                             |
| `terrainWorldTypes`             | список типів світу | немає                            | Яким типам світу взагалі передаються налаштування рельєфу. Порожній список означає, що передаються всім                                                                                                                                                                                                                                                                                                 |
| `terrainWorldTypesAreBlacklist` | логічне значення   | `false`                          | `true`: названі типи світу якраз і залишають у спокої. `false`: застосовується лише до названих типів світу                                                                                                                                                                                                                                                                                             |

`worldType` визначає, яким буде новий світ, що б не обрали на екрані, де його створювали: `default`, `largebiomes`, `amplified`, `customized` або доданий модом, як-от `biomesop` чи `realistic`. Пакет, збудований навколо одного типу світу, називає його тут, і кожен новий світ створюється таким. Порожнє значення, типове, залишає вибір за тим, хто створює світ. Світ, що вже існує, зберігає тип, з яким його створено, а назва, якої ніхто не надає, потрапляє в журнал і ігнорується. `worldTypeExceptions` називає вибори, які залишаються в силі, для початку плаский світ і налагоджувальний, бо пакет, якому потрібен один тип світу, рідко хоче відібрати надплаский у того, хто щось тестує, а тому, хто створює світ, у чаті, вже всередині, один раз повідомляють, що тип обрав пакет. Це повідомлення визначає файл конфігурації через `tellWorldType`, а не пакет, тож той, хто грає, може вимкнути його для себе, і жоден пакет не ввімкне його назад. Налаштування, з якими створювали світ, відкидаються під час зміни типу, бо їх було записано під обраний раніше тип.

`worldSeed` визначає зерно, з яким створюється кожен новий світ, що б не ввели на екрані, де його створювали. Записується так само, як його було б введено: число береться як є, а все інше перетворюється на число так, як гра перетворює слово на число, тож і `Hollow Ridge`, і `-4172144997902289642` допустимі й завжди дають той самий світ. Порожнє значення, типове, залишає вибір за тим, хто створює світ. Світ, що вже існує, зберігає зерно, з яким його створено, тож це завжди вирішує лише те, що дістанеться новому. Пакет, збудований навколо однієї мапи, називає її зерно тут, і кожен світ, створений із цим пакетом, є цією мапою.

`generatorOptions` формує сам Верхній світ: рівень моря, лавові океани та всі шуми рельєфу, у тому самому форматі, який записує тип світу customized. Він застосовується до світу під час створення й ніколи потім, тож світ, що вже існує, залишається точно таким, яким був. Світ, який уже має власні параметри, зберігає їх, а журнал називає рядок, який було використано. Виділений сервер записує їх у `server.properties` як `generator-settings` до завантаження світів.

Тип світу, що несе власні налаштування й ніколи не дивиться на налаштування світу, як-от realistic у Quark, отримує налаштування пакета, влиті у власні, тож форма, для якої його збудовано, зберігається, доки пакет не попросить іншого.

`terrainWorldTypes` називає типи світу, яким налаштування передаються взагалі: `default`, `customized`, `biomesop`, `realistic` і так далі, а `terrainWorldTypesAreBlacklist` перетворює це на список тих, кого слід залишити в спокої. Порожнє значення, типове, означає кожен тип світу. Пакет, що формує звичайний світ, але хоче залишити тип світу від моду точно таким, яким його зробив мод, називає його тут і на цьому все: нічого не вливається, нічого не передається, а власний екран налаштування моду залишається відкритим. Назви зіставляються з тим типом світу, з яким створено світ, тож названий тут тип, якого ніхто не надає, просто ніколи не збігається й нічого не коштує.

Усе сказане нижче про Biomes O' Plenty відбувається лише тоді, коли цей мод установлено, бо роботу виконує сумісність, що завантажується лише за його наявності. Без нього немає й типу світу `biomesop`, щоб його обрати, а пакет, що його називає, залишається з тим типом світу, з яким світ насправді створено.

У світі Biomes O' Plenty ті самі налаштування перетворюються на слова, які читає цей мод, тож пакетові не потрібна їхня друга копія. `biomeSize` стає одним із його п’яти розмірів, налаштування шуму й масштабу проходять як є, а все, чого він ніколи не читає, пропускається з рядком у журналі про це. Цей мод читає набагато менше, ніж тип світу customized, і зі своїх налаштувань узагалі ніколи не читає рівень моря, печери, озера та перемикачі структур, тож їх передають йому напряму, а пакет задає їх так само, як для будь-якого іншого світу.

Дві речі він вирішує сам. Річки виходять з його власних шарів і налаштувань не мають, тому `riverSize` там нічого не означає. А де насправді розташовано океани, гори та області, теж визначають його шари, доступні лише через `landScheme`, `tempScheme`, `rainScheme` і `biomeSize`, тож пакет формує той світ у термінах того моду, а не типу світу customized. Світ з одного біому пакет усе ж може створити: заблокуйте всі біоми й назвіть потрібний як `default` шаблону, і це працює на його типі світу так само, як на будь-якому іншому.

Усе інше, що робить пакет, тобто блокування біомів і руд, заміна блоків, пласка корінна порода, розміщення структур, власна генерація, через цей рядок не проходило взагалі й працює однаково на будь-якому типі світу.

#### Ключі generatorOptions

*кожен ключ і його типове значення*

`generatorOptions` для Верхнього світу — це JSON-об’єкт, записаний як рядок зі екранованими лапками. Ключ, якого в ньому немає, зберігає типове значення, наведене тут. Він застосовується до типу рельєфу `overworld` виміру та до типу світу `customized`, а пресет надплаского світу зберігає власний формат, якого ця таблиця не охоплює.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

Ті самі ключі, записані звичайним JSON, кожен зі значенням за замовчуванням:

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| Ключ                      | Тип              | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------- | ---------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `coordinateScale`         | дробове число    | `684.412`       | Горизонтальний масштаб основного шуму рельєфу                                                                                                                                                                                                                                                                                                                                              |
| `heightScale`             | дробове число    | `684.412`       | Вертикальний масштаб основного шуму рельєфу                                                                                                                                                                                                                                                                                                                                                |
| `upperLimitScale`         | дробове число    | `512.0`         | Масштаб шуму, що обмежує рельєф зверху                                                                                                                                                                                                                                                                                                                                                     |
| `lowerLimitScale`         | дробове число    | `512.0`         | Масштаб шуму, що обмежує рельєф знизу                                                                                                                                                                                                                                                                                                                                                      |
| `depthNoiseScaleX`        | дробове число    | `200.0`         | Масштаб шуму глибини вздовж x                                                                                                                                                                                                                                                                                                                                                              |
| `depthNoiseScaleZ`        | дробове число    | `200.0`         | Масштаб шуму глибини вздовж z                                                                                                                                                                                                                                                                                                                                                              |
| `depthNoiseScaleExponent` | дробове число    | `0.5`           | Не діє: шум глибини в грі його ігнорує, тож його зміна нічого не змінює. Залишено, щоб налаштований рядок світу, який його містить, читався так, як написано                                                                                                                                                                                                                               |
| `mainNoiseScaleX`         | дробове число    | `80.0`          | Наскільки основний шум розтягнуто вздовж x                                                                                                                                                                                                                                                                                                                                                 |
| `mainNoiseScaleY`         | дробове число    | `160.0`         | Наскільки основний шум розтягнуто вздовж y                                                                                                                                                                                                                                                                                                                                                 |
| `mainNoiseScaleZ`         | дробове число    | `80.0`          | Наскільки основний шум розтягнуто вздовж z                                                                                                                                                                                                                                                                                                                                                 |
| `baseSize`                | дробове число    | `8.5`           | Базова висота рельєфу                                                                                                                                                                                                                                                                                                                                                                      |
| `stretchY`                | дробове число    | `12.0`          | Наскільки рельєф розтягнуто по вертикалі                                                                                                                                                                                                                                                                                                                                                   |
| `seaLevel`                | ціле число       | `63`            | Рівень y, до якого заповнюються океани                                                                                                                                                                                                                                                                                                                                                     |
| `useLavaOceans`           | логічне значення | `false`         | `true`: заповнює океани лавою замість води. `false`: океани заповнюються водою                                                                                                                                                                                                                                                                                                             |
| `oceanFluid`              | рядок            | порожньо        | Рідина, з якої складаються океани, річки та заповнення нижче рівня моря: будь-який id рідини, наприклад `minecraft:lava` або рідина з пакета на кшталт `mypack:molten_ruby`; вона має мати блок. Порожнє значення — вода, а коли `useLavaOceans` дорівнює true, — лава; цей ключ має перевагу над `useLavaOceans`. Незавантажену рідину записують у журнал, і тоді вирішує `useLavaOceans` |
| `useWaterLakes`           | логічне значення | `true`          | `true`: генеруються водні озера. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                   |
| `waterLakeChance`         | ціле число       | `4`             | Шанс водних озер, один до стількох; чим більше, тим рідше                                                                                                                                                                                                                                                                                                                                  |
| `useLavaLakes`            | логічне значення | `true`          | `true`: генеруються лавові озера. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                  |
| `lavaLakeChance`          | ціле число       | `80`            | Шанс лавових озер, один до стількох; чим більше, тим рідше                                                                                                                                                                                                                                                                                                                                 |
| `useCaves`                | логічне значення | `true`          | `true`: генеруються печери. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                        |
| `useRavines`              | логічне значення | `true`          | `true`: генеруються яри. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                           |
| `useDungeons`             | логічне значення | `true`          | `true`: генеруються підземелля. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                    |
| `dungeonChance`           | ціле число       | `8`             | Спроб створити підземелля на чанк                                                                                                                                                                                                                                                                                                                                                          |
| `useStrongholds`          | логічне значення | `true`          | `true`: генеруються фортеці. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                       |
| `useVillages`             | логічне значення | `true`          | `true`: генеруються села. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                          |
| `useMineShafts`           | логічне значення | `true`          | `true`: генеруються шахти. `false`: не генеруються                                                                                                                                                                                                                                                                                                                                         |
| `useTemples`              | логічне значення | `true`          | `true`: генеруються храми, іглу та хатини відьом. `false`: не генеруються                                                                                                                                                                                                                                                                                                                  |
| `useMonuments`            | логічне значення | `true`          | `true`: генеруються океанські монументи. `false`: не генеруються                                                                                                                                                                                                                                                                                                                           |
| `useMansions`             | логічне значення | `true`          | `true`: генеруються лісові особняки. `false`: не генеруються                                                                                                                                                                                                                                                                                                                               |
| `biomeDepthWeight`        | дробове число    | `1.0`           | Вага власної базової висоти кожного біому                                                                                                                                                                                                                                                                                                                                                  |
| `biomeDepthOffset`        | дробове число    | `0.0`           | Зсув, що додається до базової висоти кожного біому                                                                                                                                                                                                                                                                                                                                         |
| `biomeScaleWeight`        | дробове число    | `1.0`           | Вага власного розкиду висот кожного біому                                                                                                                                                                                                                                                                                                                                                  |
| `biomeScaleOffset`        | дробове число    | `0.0`           | Зсув, що додається до розкиду висот кожного біому                                                                                                                                                                                                                                                                                                                                          |
| `fixedBiome`              | ціле число       | `-1`            | Числовий id біому, який отримує кожна колонка; -1 означає, що його немає                                                                                                                                                                                                                                                                                                                   |
| `biomeSize`               | ціле число       | `4`             | Розмір біому в кроках збільшення: 4 зазвичай і 6 для великих біомів                                                                                                                                                                                                                                                                                                                        |
| `riverSize`               | ціле число       | `4`             | Розмір річок у кроках збільшення                                                                                                                                                                                                                                                                                                                                                           |
| `dirtSize`                | ціле число       | `33`            | Земля: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                                |
| `dirtCount`               | ціле число       | `10`            | Земля: жил на чанк                                                                                                                                                                                                                                                                                                                                                                         |
| `dirtMinHeight`           | ціле число       | `0`             | Земля: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                  |
| `dirtMaxHeight`           | ціле число       | `256`           | Земля: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                   |
| `gravelSize`              | ціле число       | `33`            | Гравій: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                               |
| `gravelCount`             | ціле число       | `8`             | Гравій: жил на чанк                                                                                                                                                                                                                                                                                                                                                                        |
| `gravelMinHeight`         | ціле число       | `0`             | Гравій: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                 |
| `gravelMaxHeight`         | ціле число       | `256`           | Гравій: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                  |
| `graniteSize`             | ціле число       | `33`            | Граніт: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                               |
| `graniteCount`            | ціле число       | `10`            | Граніт: жил на чанк                                                                                                                                                                                                                                                                                                                                                                        |
| `graniteMinHeight`        | ціле число       | `0`             | Граніт: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                 |
| `graniteMaxHeight`        | ціле число       | `80`            | Граніт: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                  |
| `dioriteSize`             | ціле число       | `33`            | Діорит: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                               |
| `dioriteCount`            | ціле число       | `10`            | Діорит: жил на чанк                                                                                                                                                                                                                                                                                                                                                                        |
| `dioriteMinHeight`        | ціле число       | `0`             | Діорит: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                 |
| `dioriteMaxHeight`        | ціле число       | `80`            | Діорит: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                  |
| `andesiteSize`            | ціле число       | `33`            | Андезит: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                              |
| `andesiteCount`           | ціле число       | `10`            | Андезит: жил на чанк                                                                                                                                                                                                                                                                                                                                                                       |
| `andesiteMinHeight`       | ціле число       | `0`             | Андезит: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                |
| `andesiteMaxHeight`       | ціле число       | `80`            | Андезит: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                 |
| `coalSize`                | ціле число       | `17`            | Вугілля: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                              |
| `coalCount`               | ціле число       | `20`            | Вугілля: жил на чанк                                                                                                                                                                                                                                                                                                                                                                       |
| `coalMinHeight`           | ціле число       | `0`             | Вугілля: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                |
| `coalMaxHeight`           | ціле число       | `128`           | Вугілля: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                 |
| `ironSize`                | ціле число       | `9`             | Залізо: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                               |
| `ironCount`               | ціле число       | `20`            | Залізо: жил на чанк                                                                                                                                                                                                                                                                                                                                                                        |
| `ironMinHeight`           | ціле число       | `0`             | Залізо: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                 |
| `ironMaxHeight`           | ціле число       | `64`            | Залізо: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                  |
| `goldSize`                | ціле число       | `9`             | Золото: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                               |
| `goldCount`               | ціле число       | `2`             | Золото: жил на чанк                                                                                                                                                                                                                                                                                                                                                                        |
| `goldMinHeight`           | ціле число       | `0`             | Золото: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                 |
| `goldMaxHeight`           | ціле число       | `32`            | Золото: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                  |
| `redstoneSize`            | ціле число       | `8`             | Редстоун: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                             |
| `redstoneCount`           | ціле число       | `8`             | Редстоун: жил на чанк                                                                                                                                                                                                                                                                                                                                                                      |
| `redstoneMinHeight`       | ціле число       | `0`             | Редстоун: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                               |
| `redstoneMaxHeight`       | ціле число       | `16`            | Редстоун: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                |
| `diamondSize`             | ціле число       | `8`             | Алмаз: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                                |
| `diamondCount`            | ціле число       | `1`             | Алмаз: жил на чанк                                                                                                                                                                                                                                                                                                                                                                         |
| `diamondMinHeight`        | ціле число       | `0`             | Алмаз: найнижчий рівень y                                                                                                                                                                                                                                                                                                                                                                  |
| `diamondMaxHeight`        | ціле число       | `16`            | Алмаз: найвищий рівень y                                                                                                                                                                                                                                                                                                                                                                   |
| `lapisSize`               | ціле число       | `7`             | Лазурит: розмір жили в блоках                                                                                                                                                                                                                                                                                                                                                              |
| `lapisCount`              | ціле число       | `1`             | Лазурит: жил на чанк                                                                                                                                                                                                                                                                                                                                                                       |
| `lapisCenterHeight`       | ціле число       | `16`            | Рівень y, навколо якого центруються жили лазуриту                                                                                                                                                                                                                                                                                                                                          |
| `lapisSpread`             | ціле число       | `16`            | Наскільки жили лазуриту розкидані вище й нижче від центру                                                                                                                                                                                                                                                                                                                                  |

### Сервер

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` визначає цю групу: рядки `server.properties`, які може задати пакет, а також ігровий режим, складність і команди у світі, відкритому для локальної мережі. На виділеному сервері кожне значення, яке тут задає пакет, записується в `server.properties` під час запуску сервера, тож файл називає те, що діє, а ті, які сервер уже прочитав, виставляються на ньому також. Світ одиночної гри приймає те, що має вбудований сервер, як сказано в кожному рядку. Якщо значення порожнє, а для чисел `-1`, лишається власне значення сервера, а за `control.server`, що дорівнює `off`, кожен рядок залишається таким, яким його має сервер.

| Параметр               | Тип                                                             | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------- | --------------------------------------------------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` або `spectator` | порожньо        | Режим, у якому запускається кожен новий світ, застосовується лише під час створення в одиночній грі. Виділений сервер під час кожного запуску ставить кожному світові режим зі свого `server.properties`, тож там режим пакета записується в `server.properties` (`gamemode` і `hardcore`) до завантаження світів. `hardcore` — це виживання плюс прапор хардкору для всього збереження, а `creative` ще й вмикає чити |
| `worldLanCommands`     | логічне значення                                                | `true`          | `true`: гравець, який відкриває світ одиночної гри для локальної мережі, може дозволити командами користуватися всім, хто приєднається. `false`: кнопка «Дозволити чити» на екрані «Відкрити для локальної мережі» сіріє й тримається у значенні `false`, а світ відкривається без команд, хоч би як про це не просили, включно з `/publish`                                                                           |
| `worldDifficulty`      | список                                                          | немає           | Фіксує складність як `peaceful`, `easy`, `normal` або `hard`. Складність без виміру охоплює кожен вимір, а рядок `dimension=difficulty` перекриває її для цього одного. Виділений сервер записує складність Верхнього світу в `server.properties` як `difficulty`                                                                                                                                                      |
| `worldForceGameMode`   | логічне значення                                                | порожньо        | `true`: повертають гравця, що приєднується, щоразу в ігровий режим сервера, рядок `force-gamemode`. Світ одиночної гри, відкритий для локальної мережі, теж це приймає. `false`: гравця, що приєднується, у ігровий режим сервера не повертають                                                                                                                                                                        |
| `worldPvp`             | логічне значення                                                | порожньо        | `true`: гравці можуть завдавати шкоди одне одному, рядок `pvp`. Світ одиночної гри приймає це також. `false`: не можуть                                                                                                                                                                                                                                                                                                |
| `worldFlight`          | логічне значення                                                | порожньо        | `true`: залишають у спокої, а не викидають гравця, що летить у режимі виживання, рядок `allow-flight`. Світ одиночної гри теж це приймає. `false`: гравця, що летить у режимі виживання, викидають                                                                                                                                                                                                                     |
| `worldSpawnProtection` | ціле число, -1 і більше                                         | `-1`            | Скільки блоків навколо точки спавну можуть забудовувати лише оператори, рядок `spawn-protection`, 0 означає жодного. Свій спавн захищає лише виділений сервер                                                                                                                                                                                                                                                          |
| `worldNether`          | логічне значення                                                | порожньо        | `true`: до Незеру можна зайти, рядок `allow-nether`. `false`: зачиняє його й у світі одиночної гри                                                                                                                                                                                                                                                                                                                     |
| `worldCommandBlocks`   | логічне значення                                                | порожньо        | `true`: працюють командні блоки, рядок `enable-command-block`. У світі одиночної гри вони вже працюють, а `false` зупиняє їх і там                                                                                                                                                                                                                                                                                     |
| `worldIdleTimeout`     | ціле число, -1 і більше                                         | `-1`            | Скільки хвилин гравець може бездіяти, перш ніж його викинуть, рядок `player-idle-timeout`, 0 означає ніколи. Світ одиночної гри теж це приймає                                                                                                                                                                                                                                                                         |
| `worldMotd`            | текст                                                           | порожньо        | Рядок під назвою сервера в списку серверів, рядок `motd`. Світ одиночної гри, відкритий для локальної мережі, показує його замість власника й назви світу                                                                                                                                                                                                                                                              |
| `worldMaxSize`         | ціле число, від -1 до 29999984                                  | `-1`            | Як далеко, у блоках від середини, може сягати межа світу, рядок `max-world-size`. Світ одиночної гри теж це приймає                                                                                                                                                                                                                                                                                                    |
| `worldStructures`      | логічне значення                                                | порожньо        | `true`: новий світ генерує структури, рядок `generate-structures` і вибір «Генерувати структури» на екрані світу. Застосовується до світу лише під час його створення. `false`: новий світ не генерує структур                                                                                                                                                                                                         |
| `worldSpawnMonsters`   | логічне значення                                                | порожньо        | `true`: ворожі моби спавняться, рядок `spawn-monsters`. `false`: зупиняє їх і в світі одиночної гри                                                                                                                                                                                                                                                                                                                    |
| `worldSpawnAnimals`    | логічне значення                                                | порожньо        | `true`: тварини спавняться, рядок `spawn-animals`. `false`: зупиняє їх і в світі одиночної гри                                                                                                                                                                                                                                                                                                                         |
| `worldSpawnNpcs`       | логічне значення                                                | порожньо        | `true`: селяни спавняться, рядок `spawn-npcs`. `false`: зупиняє їх і в світі одиночної гри                                                                                                                                                                                                                                                                                                                             |
| `worldViewDistance`    | ціле число, від -1 до 32                                        | `-1`            | На скільки чанків навколо гравця виділений сервер надсилає йому світ, рядок `view-distance`. Світ одиночної гри натомість слідує відстані промальовування                                                                                                                                                                                                                                                              |
| `worldBuildHeight`     | ціле число, від -1 до 256                                       | `-1`            | Найвищий y, на який можна поставити блок, рядок `max-build-height`, округлений до кратного 16 між 64 і 256. Світ одиночної гри теж це приймає                                                                                                                                                                                                                                                                          |

**`worldGameMode`** (група `server`): `survival`, `hardcore`, `creative`, `adventure` або `spectator`. Застосовується лише під час створення світу; наявні світи не чіпаються, а подальша зміна режиму залишається без уваги. `hardcore` — це виживання плюс ванільний прапор хардкору для всього збереження; `creative` також вмикає чити, як це зробив би прапорець на екрані створення. Екран створення відкривається з уже обраним режимом (і зерном пакета); гравець може змінити його там, але під час створення пакет поверне своє. `adventure` і `spectator` на цьому екрані не пропонуються й застосовуються в момент створення світу.

**`worldLanCommands`** (група `server`): `true` (типово) залишає екран відкриття для локальної мережі таким, яким його має ваніль. `false` робить сірою його кнопку дозволу читів і тримає її вимкненою, тож гравець, що відкриває світ для локальної мережі, не може дати команди всім, хто приєднається. Світ відкривається без команд і з боку сервера, що б їх не вимагало, зокрема `/publish`. Це стосується лише відкриття для локальної мережі; виділеного сервера це не зачіпає.

**`worldDifficulty`** (група `server`): `peaceful`, `easy`, `normal` або `hard`. Значення без виміру охоплює кожен вимір; рядки `dimension=difficulty` (`-1=hard`) перекривають його для окремого виміру. Фіксація діє й проти меню паузи. Порожнє значення (типове) залишає складність гравцеві.

### Журналювання

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| Параметр               | Тип              | Типове значення | Що робить                                                                                                                         |
| ---------------------- | ---------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | логічне значення | `true`          | `true`: записує в журнал, коли кожен мод і тип руди відхилено вперше. `false`: нічого не записується                              |
| `logBlockedBiomes`     | логічне значення | `true`          | `true`: записує в журнал підрахунок за модами, які біоми було заблоковано. `false`: нічого не записується                         |
| `logBlockedGenerators` | логічне значення | `true`          | `true`: записує в журнал перше блокування кожного моду й генератора. `false`: нічого не записується                               |
| `logBlockedRecipes`    | логічне значення | `true`          | `true`: записує в журнал кількість заблокованого за модами. `false`: нічого не записується                                        |
| `logBlockReplacements` | логічне значення | `true`          | `true`: записує в журнал перший раз, коли робиться кожна заміна, і підсумок, коли світ наздоганяє. `false`: нічого не записується |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` і `logBlockReplacements` кожен записують у журнал перший випадок, коли щось відхилили, щоб ви бачили, що правило блокування насправді спіймало, а не вгадували за тим, чого бракує. Це перше, що слід увімкнути, коли правило, схоже, нічого не робить або робить забагато.

Операторів повідомляють у чаті, коли пакет записує помилки. Конфігурація моду може також повідомляти їх про попередження:

| Параметр          | Категорія | Типове значення | Що робить                                                                                                                                                                           |
| ----------------- | --------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`   | `false`         | `true`: операторів також один раз повідомляють, які пакети записали попередження, коли вони приєднуються або щойно попередження записано. `false`: їх повідомляють лише про помилки |

### Рецепти

*що робить кожна група*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| Параметр              | Тип                           | Типове значення | Що робить                                                                                                                                                                                                                                                                                                                                                          |
| --------------------- | ----------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockRecipes`        | логічне значення              | `false`         | `true`: прибирає всі рецепти верстака, окрім рецептів модів із `recipeWhitelist`. У білому списку типово лише `minecraft`, тож ванільні рецепти лишаються, а рецепти всіх інших модів зникають; впишіть простір імен власного пакета, щоб зберегти його рецепти. Доповнення CraftTweaker і GroovyScript виживають завжди. `false`: рецепти верстака лишаються як є |
| `recipeWhitelist`     | список id модів               | `minecraft`     | Моди, чиї рецепти верстака виживають                                                                                                                                                                                                                                                                                                                               |
| `blockedRecipeMods`   | список id модів               | немає           | Моди, чиї рецепти верстака прибираються повністю, що б не казав білий список                                                                                                                                                                                                                                                                                       |
| `blockFurnaceRecipes` | логічне значення              | `false`         | `true`: те саме для рецептів печі, мод береться з предмета, що виготовляється. `false`: жоден рецепт печі не прибирається                                                                                                                                                                                                                                          |
| `furnaceWhitelist`    | список id модів               | `minecraft`     | Моди, чиї рецепти печі виживають                                                                                                                                                                                                                                                                                                                                   |
| `blockedFurnaceMods`  | список id модів               | немає           | Моди, чиї рецепти печі прибираються повністю                                                                                                                                                                                                                                                                                                                       |
| `recipeMatch`         | `recipe`, `output` або `both` | `recipe`        | Звідки береться id моду, коли рецепти верстака блокуються: з власної назви рецепта, з предмета, який він створює, або з будь-чого з цього, що блокує, коли збігається одне, і щадить, коли одне з них у білому списку                                                                                                                                              |

`blockRecipes` і `blockFurnaceRecipes` прибирають усе, окрім модів зі своїх білих списків. В обох білих списках типово лише `minecraft`, тож ванільні рецепти лишаються, а рецепти всіх інших модів зникають; впишіть простір імен власного пакета, щоб зберегти його рецепти. Доповнення CraftTweaker і GroovyScript виживають завжди, що б не казав білий список. Білі списки — це `recipeWhitelist` і `furnaceWhitelist`; `blockedRecipeMods` і `blockedFurnaceMods` працюють у зворотний бік і прибирають рецепти названого моду, що б не казав білий список. `recipeMatch` визначає, звідки береться id моду, коли рецепти верстака блокуються: `recipe`, типове значення, використовує власну назву рецепта, `output` використовує предмет, який він створює, а `both` блокує, коли збігається одне, і щадить, коли одне з них у білому списку.

#### Перезавантаження рецептів

*що робить кожна група*

Рецепти зазвичай зчитуються один раз, під час запуску. Один параметр у конфігурації моду дозволяє `/rdplserver reload` запускати їх знову:

| Параметр  | Категорія | Типове значення | Що робить                                                                                                                                                                                                            |
| --------- | --------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes` | `reload`  | `false`         | `true`: `/rdplserver reload` також повторно застосовує зміни крафтових рецептів, печі та словника руд. Рецепти, додані іншим модом або скриптом, не чіпаються. `false`: для будь-якої з цих змін потрібен перезапуск |

Файл, що замінює весь рецепт, і далі потребує перезапуску, а журнал називає його. Гравцям варто перезайти, щоб побачити змінені рецепти в книзі рецептів і в JEI.

Ще дещо теж чекає перезапуску: тип сутності з `kind` і визначення блока або предмета з `container`. Журнал називає кожне, яке було додано, змінено або видалено. Генератори запускаються знову одразу після сканування пакетів, а гравці на сервері, які мають мод, оновлюють свою сторону самі. З увімкненим `vanillaClients` вони цього не роблять.

---

[Зміст](../../HOWTO.md#українська) · [← Назад](09-control-1.md) · [Далі →](10-other-mods.md)
