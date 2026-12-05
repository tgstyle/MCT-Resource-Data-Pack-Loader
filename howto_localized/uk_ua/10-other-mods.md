[Зміст](../../HOWTO.md#українська) · [← Назад](09-control-2.md) · [Далі →](11-reference.md)

# Інші моди

## Інтеграція з Blast Plaster

*інші моди*

`<namespace>/blastplaster/*.json`

Назву файла обираєте ви, читається лише тека, і кілька файлів накладаються.

Blast Plaster відповідає за поведінку після вибуху: відновлення кратерів блок за блоком, спилювання дерев цілком, керування випаданням. Сам по собі він читає одну глобальну конфігурацію. Коли ним керує пакет, він відповідає **для кожного виміру окремо**, а пакет постачає рішення замість того, щоб просити гравців редагувати конфігурацію. Без файлів пакета або без встановленого Blast Plaster тут нічого не діє, а теку пропускають із рядком у журналі.

Ключі, записані на верхньому рівні файла, діють усюди; блок `dimensions` перекриває їх для одного виміру за id. Усе, чого пакет ніколи не називає, зберігає те, що каже власна конфігурація Blast Plaster, тож пакет задає жменьку потрібних йому ключів і залишає решту в спокої.

Показано всі ключі одразу. У справжньому файлі пишуть лише потрібні.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` — основний перемикач: `HEAL` відновлює кратер із часом, `EJECT_DROPS` залишає яму й викидає приблизно третину блоків (ванільна поведінка), `VISUAL_TOSS` залишає яму й нічого не викидає. Коли ним керує пакет, типове значення — `EJECT_DROPS` (а не `HEAL` у Blast Plaster), тож неналаштоване встановлення поводиться як ваніль.

| Ключ                                                                                                        | Значення                             | Що робить                                                                                                                                                                                                                                                                                                  |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Що відбувається після вибуху                                                                                                                                                                                                                                                                               |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true або false                       | `true`: ці вибухи обробляються взагалі. `false`: їх не чіпають                                                                                                                                                                                                                                             |
| `processPlayerIgnitedTNT`                                                                                   | true або false                       | `true`: TNT, підпалений гравцем, обробляється разом з рештою. `false`: його не чіпають                                                                                                                                                                                                                     |
| `customEntitiesToHeal`                                                                                      | список назв сутностей                | Вибухи від інших модів, названі як `modid:entity`                                                                                                                                                                                                                                                          |
| `healFullTrees`                                                                                             | true або false                       | `true`: дерево, зачеплене вибухом, забирається або відновлюється цілим. `false`: вибух прорізає його навпіл                                                                                                                                                                                                |
| `maxTreeSize`                                                                                               | число                                | Найбільша кількість блоків, яку може заявити одне дерево, перш ніж його залишать у спокої                                                                                                                                                                                                                  |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | числа                                | Як довго до початку відновлення й наскільки нерівний його темп                                                                                                                                                                                                                                             |
| `overrideBlocks`                                                                                            | true або false                       | `true`: відновлення перезаписує те, що відтоді збудовано в ямі. `false`: відновлення лишає це без змін                                                                                                                                                                                                     |
| `enableFakeTossedBlocks`                                                                                    | true або false                       | `true`: уламки розлітаються від вибуху. `false`: жодні уламки не розлітаються                                                                                                                                                                                                                              |
| `enableExplosionFlash`                                                                                      | true або false                       | `true`: яскравий спалах у момент вибуху. `false`: спалаху немає                                                                                                                                                                                                                                            |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | числа                                | Скільки триває спалах, наскільки яскраво горить, скільки часток викидає і скільки разів пульсує                                                                                                                                                                                                            |
| `enableExplosionSmoke`                                                                                      | true або false                       | `true`: стовп диму після вибуху. `false`: диму немає                                                                                                                                                                                                                                                       |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | числа                                | Скільки затримується дим і наскільки він густий                                                                                                                                                                                                                                                            |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true або false                       | `playerTNTAlwaysDrops` `true`: власний TNT гравця завжди дає справжні предмети й прибирає блоки, незалежно від режиму вибуху; `false`: слідує режиму. `playerTNTDropFullBlocks` `true`: ці випадіння є повними блоками, як із шовковим дотиком; `false`: звичайні випадіння блоків                         |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true або false                       | `enableDropSuppression` `true`: у режимах відновлення й викидання від вибуху не з’являється жодного зайвого предмета (насіння, палиць, виноградних лоз); `false`: може з’явитися. `dtSpecialDrops` `true`: блоки Dynamic Trees випадають простим колодом і палицями; `false`: повні предмети Dynamic Trees |
| `preventMobDrops`                                                                                           | true або false                       | `true`: моби, убиті вибухом, нічого не випускають. `false`: вони випадають, як і звичайно                                                                                                                                                                                                                  |
| `blockConversions`                                                                                          | список правил                        | У що перетворюється підірваний блок замість повернення таким, яким був, тож споруда зношується на один крок за вибух                                                                                                                                                                                       |

`blockConversions` визначає, у що перетворюється підірваний блок замість повернення таким, яким був. Правило читається як `<source>=<result>[@chance]`: джерело це id блока або тег блока з початковим `#`; результат це id блока або `nothing`, щоб лишити місце порожнім; шанс іде від 0.0 до 1.0 і типово дорівнює 1.0. Перемагає перше правило, що збіглося, тож конкретні правила ставлять над загальними, а блок, який уже є результатом якогось правила, більше ніколи не перетворюється: стіна віддає по одному кроку за вибух, а не стирається в ніщо.

**Цілком ванільний вигляд:** `EJECT_DROPS` плюс `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` і `playerTNTAlwaysDrops`, усі зі значенням `false`. Кожен ключ може діяти окремо для кожного виміру.

**Ванільні клієнти** не бачать нічого незвичного. Спалах — єдина функція, що ставить блок, тож із `vanillaClients` у значенні `true` її опція примусово встановлюється в `false`; усе інше — це частки й предмети, які розуміє звичайний клієнт.

Не ключі пакета: налагоджувальне журналювання Blast Plaster і його зіставлення колод із листям (ідентифікація дерева має бути однією відповіддю для всієї гри). Обидва залишаються у власній конфігурації Blast Plaster.

---

[Зміст](../../HOWTO.md#українська) · [← Назад](09-control-2.md) · [Далі →](11-reference.md)
