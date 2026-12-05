[Содержание](../../HOWTO.md#русский) · [← Назад](09-control-2.md) · [Далее →](11-reference.md)

# Другие моды

## Интеграция с Blast Plaster

*другие моды*

`<namespace>/blastplaster/*.json`

Имя файла выбираете вы, читается только папка, и несколько файлов складываются.

Blast Plaster отвечает за поведение после взрыва: починку воронки блок за блоком, вырубку деревьев с пониманием их геометрии, управление дропом. Сам по себе он читает один конфиг на всю игру; под управлением пака отвечает **по измерениям**, и пак привозит это решение с собой, а не отправляет игроков править конфиг. Без файлов пака или без установленного Blast Plaster здесь ничего не работает, и папка пропускается со строкой в логе.

Ключи, написанные наверху файла, действуют везде; блок `dimensions` переопределяет их для одного измерения по его id. Всё, чего пак не назвал, остаётся таким, как сказано в собственном конфиге Blast Plaster, так что пак задаёт ту горстку, которая ему важна, и остального не трогает.

Все ключи сразу. Настоящий файл пишет только те, которые ему нужны.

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

`explosionMode` — главный переключатель: `HEAL` со временем восстанавливает воронку, `EJECT_DROPS` оставляет её и роняет примерно треть блоков (поведение ванили), `VISUAL_TOSS` оставляет воронку и не роняет ничего. Под управлением пака значение по умолчанию — `EJECT_DROPS`, а не собственный `HEAL` Blast Plaster, так что ненастроенная установка ведёт себя как ваниль.

| Ключ                                                                                                        | Значение                             | Что делает                                                                                                                                                                                                                                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Что происходит после хлопка                                                                                                                                                                                                                                                             |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true или false                       | `true`: эти взрывы вообще обрабатываются. `false`: их оставляют собственному взрыву игры                                                                                                                                                                                                |
| `processPlayerIgnitedTNT`                                                                                   | true или false                       | `true`: обрабатывается вместе с остальным ТНТ, подожжённое игроком. `false`: оставляется собственному взрыву игры                                                                                                                                                                       |
| `customEntitiesToHeal`                                                                                      | список имён сущностей                | Взрывы из других модов, названные как `modid:entity`                                                                                                                                                                                                                                    |
| `healFullTrees`                                                                                             | true или false                       | `true`: задетое взрывом дерево валится или восстанавливается целиком, а не перерубается пополам. `false`: задетое дерево перерубается пополам                                                                                                                                           |
| `maxTreeSize`                                                                                               | число                                | Сколько блоков дерево вправе забрать себе, прежде чем его оставят в покое                                                                                                                                                                                                               |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | числа                                | Через сколько начинается починка и насколько неровно она идёт                                                                                                                                                                                                                           |
| `overrideBlocks`                                                                                            | true или false                       | `true`: починка переписывает то, что успели построить в воронке. `false`: починка оставляет то, что успели построить там                                                                                                                                                                |
| `enableFakeTossedBlocks`                                                                                    | true или false                       | `true`: обломки, вылетающие из взрыва. `false`: обломки не вылетают                                                                                                                                                                                                                     |
| `enableExplosionFlash`                                                                                      | true или false                       | `true`: яркая вспышка в момент взрыва. `false`: вспышки нет                                                                                                                                                                                                                             |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | числа                                | Сколько держится вспышка, насколько ярко горит, сколько частиц бросает и сколько раз пульсирует                                                                                                                                                                                         |
| `enableExplosionSmoke`                                                                                      | true или false                       | `true`: столб дыма после взрыва. `false`: дыма нет                                                                                                                                                                                                                                      |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | числа                                | Сколько держится дым и насколько он густой                                                                                                                                                                                                                                              |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true или false                       | `playerTNTAlwaysDrops` `true`: ТНТ самого игрока всегда даёт настоящие предметы и убирает блоки, каким бы ни был режим взрыва; `false`: выпадение следует режиму. `playerTNTDropFullBlocks` `true`: эти выпадения — целые блоки, как при шёлковом касании; `false`: обычный дроп блоков |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true или false                       | `enableDropSuppression` `true`: в режимах починки и выброса из взрыва не появляются случайные предметы (семена, палки, лианы); `false`: они могут появиться. `dtSpecialDrops` `true`: блоки Dynamic Trees дают простое бревно дерева и палки; `false`: полные предметы Dynamic Trees    |
| `preventMobDrops`                                                                                           | true или false                       | `true`: мобы, убитые взрывом, ничего не роняют. `false`: роняют, как в ванили                                                                                                                                                                                                           |
| `blockConversions`                                                                                          | список правил                        | Во что превращается взорванный блок вместо того, чтобы вернуться прежним, так что постройка ветшает на шаг с каждым взрывом                                                                                                                                                             |

`blockConversions` определяет, во что превращается взорванный блок вместо того, чтобы вернуться прежним. Правило записывается как `<source>=<result>[@chance]`: источник — идентификатор блока или тег блока с ведущим `#`; результат — идентификатор блока или `nothing`, чтобы место осталось пустым; шанс задаётся от 0.0 до 1.0 и по умолчанию равен 1.0. Побеждает первое подходящее правило, поэтому частные правила ставят выше общих, а блок, который уже является результатом какого-либо правила, повторно не превращается — стена сдаёт по шагу за взрыв, а не стирается полностью.

**Полностью ванильный вид:** `EJECT_DROPS` плюс `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` и `playerTNTAlwaysDrops`, все в `false`. Каждый ключ можно задать и по измерениям.

**Ванильные клиенты** не видят ничего необычного. Вспышка — единственное, что ставит в мир собственный блок, поэтому при `vanillaClients` в значении `true` она принудительно выключена; всё остальное — частицы и предметы, понятные голому клиенту.

Не ключи пака: отладочный лог Blast Plaster и его список «бревно — листва» (опознание дерева должно быть одним ответом на всю игру). Оба остаются в собственном конфиге Blast Plaster.

---

[Содержание](../../HOWTO.md#русский) · [← Назад](09-control-2.md) · [Далее →](11-reference.md)
