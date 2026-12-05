[목차](../../HOWTO.md#한국어) · [← 이전](09-control-2.md) · [다음 →](11-reference.md)

# 다른 모드

## Blast Plaster 연동

*다른 모드*

`<namespace>/blastplaster/*.json`

파일 이름은 마음대로 정하며 폴더만 읽히고, 여러 파일이 겹쳐 적용됩니다.

Blast Plaster는 폭발 뒤의 동작을 처리합니다. 구덩이를 블록 단위로 복구하고, 나무를 인식해 통째로 쓰러뜨리고, 드롭을 제어합니다. 단독으로는 하나의 전역 설정을 읽습니다. 팩으로 구동하면 **차원별로** 응답하며, 플레이어에게 설정 편집을 요구하는 대신 팩이 결정을 함께 제공합니다. 팩 파일이 없거나 Blast Plaster가 설치되어 있지 않으면 여기의 어떤 것도 아무 일도 하지 않으며, 폴더는 로그에 한 줄을 남기고 건너뜁니다.

파일 맨 위에 적은 키는 어디에나 적용되며, `dimensions` 블록은 차원 id별로 이를 재정의합니다. 팩이 이름을 적지 않은 것은 Blast Plaster 자체 설정이 말하는 값을 그대로 유지하므로, 팩은 신경 쓰는 몇 가지만 설정하고 나머지는 그대로 둡니다.

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 작성합니다.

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

`explosionMode`는 기본 스위치입니다. `HEAL`은 구덩이를 시간이 지나며 복구하고, `EJECT_DROPS`는 구멍을 남기고 블록의 약 3분의 1을 드롭하며(바닐라 동작), `VISUAL_TOSS`는 구멍을 남기고 아무것도 드롭하지 않습니다. 팩으로 구동할 때의 기본값은 `EJECT_DROPS`(Blast Plaster의 `HEAL`이 아님)이므로, 설정하지 않은 설치는 바닐라처럼 동작합니다.

| 키                                                                                                          | 값                                   | 설명                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | 폭발 뒤에 일어나는 일                                                                                                                                                                                                                                                                                        |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true 또는 false                      | `true`이면 어떤 폭발을 아예 처리하고, `false`이면 게임 자체의 폭발로 둡니다                                                                                                                                                                                                                                  |
| `processPlayerIgnitedTNT`                                                                                   | true 또는 false                      | `true`이면 플레이어가 점화한 TNT를 나머지와 함께 처리하고, `false`이면 게임 자체의 폭발로 둡니다                                                                                                                                                                                                             |
| `customEntitiesToHeal`                                                                                      | 엔티티 이름의 목록                   | 다른 모드의 폭발로, `modid:entity` 형식으로 적습니다                                                                                                                                                                                                                                                         |
| `healFullTrees`                                                                                             | true 또는 false                      | `true`이면 폭발에 스친 나무를 잘려 나간 부분만이 아니라 통째로 가져가거나 복구하고, `false`이면 스친 나무는 잘려 나간 채로 둡니다                                                                                                                                                                            |
| `maxTreeSize`                                                                                               | 숫자                                 | 나무 하나가 처리 대상으로 삼을 수 있는 최대 블록 수이며, 이를 넘으면 그대로 둡니다                                                                                                                                                                                                                           |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | 숫자                                 | 복구가 시작되기까지의 시간과 그 속도가 얼마나 들쭉날쭉한지                                                                                                                                                                                                                                                   |
| `overrideBlocks`                                                                                            | true 또는 false                      | `true`이면 복구가 그동안 구덩이에 지어진 것을 덮어쓰고, `false`이면 그대로 둡니다                                                                                                                                                                                                                            |
| `enableFakeTossedBlocks`                                                                                    | true 또는 false                      | `true`이면 폭발에서 날아가는 파편을 만들고, `false`이면 파편이 날아가지 않습니다                                                                                                                                                                                                                             |
| `enableExplosionFlash`                                                                                      | true 또는 false                      | `true`이면 폭발 순간의 밝은 섬광을 내고, `false`이면 섬광이 없습니다                                                                                                                                                                                                                                         |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | 숫자                                 | 섬광이 얼마나 오래 지속되는지, 얼마나 밝게 타오르는지, 입자를 몇 개 뿜는지, 몇 번 맥동하는지                                                                                                                                                                                                                 |
| `enableExplosionSmoke`                                                                                      | true 또는 false                      | `true`이면 그 뒤에 피어오르는 연기 기둥을 만들고, `false`이면 연기가 없습니다                                                                                                                                                                                                                                |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | 숫자                                 | 연기가 얼마나 오래 머무는지, 얼마나 짙게 서 있는지                                                                                                                                                                                                                                                           |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true 또는 false                      | `playerTNTAlwaysDrops`가 `true`이면 플레이어 자신의 TNT는 폭발 모드와 관계없이 항상 실제 아이템을 떨어뜨리고 블록을 제거하며, `false`이면 모드를 따릅니다. `playerTNTDropFullBlocks`가 `true`이면 그 드롭은 실크 터치처럼 블록 전체이며, `false`이면 블록의 평소 드롭입니다                                  |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true 또는 false                      | `enableDropSuppression`이 `true`이면 `HEAL`과 `VISUAL_TOSS` 모드에서 폭발로 생기는 잡템(씨앗, 막대기, 덩굴)이 나오지 않으며, `false`이면 나올 수 있습니다. `dtSpecialDrops`가 `true`이면 Dynamic Trees 블록은 나무의 평범한 원목과 막대기를 떨어뜨리고, `false`이면 Dynamic Trees 아이템을 전부 떨어뜨립니다 |
| `preventMobDrops`                                                                                           | true 또는 false                      | `true`이면 폭발로 죽은 몹이 드롭하지 않고, `false`이면 바닐라처럼 여전히 드롭합니다                                                                                                                                                                                                                          |
| `blockConversions`                                                                                          | 규칙의 목록                          | 폭발한 블록이 원래대로 돌아오는 대신 무엇으로 바뀌는지로, 건축물이 폭발할 때마다 한 단계씩 닳게 됩니다                                                                                                                                                                                                       |

`blockConversions`는 폭발한 블록이 원래대로 돌아오는 대신 무엇으로 바뀌는지를 정합니다. 규칙은 `<source>=<result>[@chance]` 형식입니다. source는 블록 id이거나 앞에 `#`를 붙인 블록 태그이고, result는 블록 id이거나 공간을 비워 두는 `nothing`이며, chance는 0.0에서 1.0이고 기본값은 1.0입니다. 처음 일치하는 규칙이 적용되므로 구체적인 규칙을 넓은 규칙 위에 두며, 이미 어떤 규칙의 결과인 블록은 다시 변환되지 않습니다. 그래서 벽은 폭발할 때마다 한 단계씩 닳을 뿐 아무것도 남지 않을 때까지 닳지는 않습니다.

**완전한 바닐라 외관:** `EJECT_DROPS`에 `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops`, `playerTNTAlwaysDrops`를 모두 `false`로 둔 상태입니다. 각 키는 차원별로 지정할 수 있습니다.

**바닐라 클라이언트**에서는 특이한 점이 보이지 않습니다. 섬광은 블록을 놓는 유일한 기능이므로 `vanillaClients`가 `true`로 설정되면 강제로 꺼지며, 나머지는 모두 일반 클라이언트가 이해하는 입자와 아이템입니다.

팩 키가 아닌 것: Blast Plaster의 디버그 로그와 통나무와 잎의 짝짓기(나무 식별은 게임 전체에서 하나의 답이어야 함). 둘 다 Blast Plaster 자체 설정에 남습니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](09-control-2.md) · [다음 →](11-reference.md)
