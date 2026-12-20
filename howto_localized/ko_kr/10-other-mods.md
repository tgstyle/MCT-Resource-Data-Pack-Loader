[목차](../../HOWTO.md#한국어) · [← 이전](09-control-2.md) · [다음 →](11-reference.md)

# 다른 모드

## Universal Tweaks

*다른 모드*

Universal Tweaks는 이 모드의 바닐라 조정 몇 가지와 겹칩니다. 겹치는 부분에서는 두 모드가 같은 메서드를 수정하지 않도록 이 모드가 물러납니다(건너뛴 내용을 적어 그때마다 기록합니다).

| 겹치는 항목       | 이 모드가 물러나는 때                               |
| ----------------- | --------------------------------------------------- |
| `promptLeafDecay` | Universal Tweaks의 `Fast Leaf Decay`가 켜져 있을 때 |
| `lenientPaths`    | Universal Tweaks의 `Lenient Paths`가 켜져 있을 때   |
| `cactusMaxHeight` | Universal Tweaks가 설치되어 있을 때                 |
| `caneMaxHeight`   | Universal Tweaks가 설치되어 있을 때                 |
| 네더 차원문 복귀  | Universal Tweaks가 설치되어 있을 때                 |

처음 두 항목은 Universal Tweaks 자체의 스위치를 `config/Universal Tweaks - Tweaks.cfg`에서 읽으므로, 거기서 하나를 `false`로 두면 그 일은 다시 이 모드가 맡습니다. 높이 두 항목에는 읽을 그런 스위치가 없고 `Cactus Size`와 `Sugar Cane Size`만 있으므로, 이 모드는 Universal Tweaks가 있기만 하면 물러나며, 높이는 거기서 설정하세요.

**네더 차원문 복귀**: 이 모드는 네더에 들어간 위치를 기록해 두었다가 바닐라의 가장 가까운 차원문 탐색 대신 그곳으로 돌려보냅니다. Universal Tweaks에 자체 처리가 있으므로, 설치되어 있으면 이 기능은 완전히 건너뜁니다.

**이 중 어느 것도 팩에는 영향을 주지 않습니다.** 위의 내용은 모두 Minecraft 자체의 선인장, 사탕수수, 잎, 길, 차원문에 관한 것입니다. 팩이 정의한 블록은 자체 동작을 가지며, `portals/*.json` 아래의 팩 차원문은 Universal Tweaks가 전혀 보지 못하는 별개의 시스템입니다.

## Mo' Villages

*다른 모드*

Mo' Villages는 마을 생물 군계를 추가하고 마을 재료를 바꿉니다. 둘 다 팩에서도 설정할 수 있는 것입니다. Universal Tweaks와 겹치는 경우와 달리 여기서는 마지막 결정권을 팩이 가집니다.

| 겹치는 항목               | 일어나는 일                                                                                                                                                     |
| ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 마을의 `structureSpacing` | Mo' Villages는 이 모드가 요청한 뒤에 `villageDistance`로 자체 간격을 설정합니다. 팩이 간격을 지정했다면 이 모드가 자신의 값을 되돌려 놓고 로그에 한 번 알립니다 |
| `villageBlocks`           | Mo' Villages는 생물 군계별로 마을 재료를 바꾸고 그 교체를 최종으로 표시합니다. 팩의 맵은 그 뒤에 적용되므로 팩이 우선합니다                                     |
| 마을의 `structureBiomes`  | Mo' Villages는 자신의 생물 군계를 게임 자체의 목록에 추가합니다. 무엇이 남을지는 여전히 팩의 화이트리스트가 정합니다                                            |

여기서는 켜야 할 것이 없습니다. 팩이 간격도 블록 맵도 지정하지 않으면 Mo' Villages는 마음대로 하도록 그대로 둡니다.

두 모드가 모두 설치되어 있을 때 알아 둘 점이 둘 있습니다. Mo' Villages는 `minTownSeparation`도 설정하는데, 1.12에서는 이것이 아무 일도 하지 않습니다. 이 필드는 한 번 쓰이기만 하고, 게임이든 이 모드든 읽지 않습니다. 또한 마을의 블록은 `villageBlocks`가 실행되기 전에 Mo' Villages가 생물 군계별로 정하므로, 원래 블록과 Mo' Villages가 바꾼 블록을 둘 다 매핑하면 어느 쪽이든 마을에 적용됩니다. `minecraft:cobblestone=...`과 `minecraft:brick_block=...`을 함께 쓰면 됩니다.

## CoFH World

*다른 모드*

CoFH World를 요구하는 모드는 CoFH World 없이도 로드됩니다. 요구 사항은 자동으로 제거되지만, 그 API를 실제로 호출하여 충돌할 모드는 예외입니다.

그러면 그 모드들의 자체 생성은 일어나지 않습니다. 그들의 `assets/<modid>/world/*.json`을 읽는 것이 CoFH World이기 때문입니다. 이는 팩이 대신 채우도록 되어 있습니다.

그것이 없다면 `readCofhWorldFiles`가 그 파일들을 모드 jar에서 직접 읽어 이 모드를 통해 생성합니다. 기본값은 `false`이며, 실제 CoFH World가 설치되어 있으면 물러나고 그 경우에는 CoFH World가 평소처럼 생성합니다. 무언가를 만들어 내는 모든 CoFH 생성기와 분포는 변환되어 위의 형태와 분포에 대응됩니다. 형태는 이 모드 자체의 기하이므로, 호수나 첨탑이 똑같이 보이지는 않습니다. 가중치가 있는 구조물 목록, 회전과 반전 표, 무시 블록 목록, 석순의 가늘어짐은 모두 그대로 이어집니다. 가늘어짐은 공식이 아니라 모양으로 맞춰지므로, 첨탑의 윤곽은 비슷하지만 똑같지는 않습니다.

파일을 팩으로 옮겨 번역하는 것이 지원되는 방법이며, 그 파일들이 생성하는 것을 바꿀 수 있는 유일한 방법입니다.

## Lost Cities

*다른 모드*

Lost Cities는 오버월드 생성기를 자체 생성기로 대체하므로, 일반 생성기에 연결된 것은 그 월드에서 작동하지 않게 됩니다. Lost Cities가 설치되어 있을 때만 로드되는 호환 코드가 세 가지를 옮겨 줍니다.

- `generatorOptions`는 도시 사이와 아래의 땅 형태를 정합니다. Lost Cities는 노이즈 설정만 읽으므로, 지면 높이, 수위, 동굴, 호수, 구조물 스위치는 자체 프로필에서 정해지고 `seaLevel`은 그 월드에서 아무 일도 하지 않습니다. 로그의 요약에 그 사실이 적힙니다. `terrainWorldTypes`는 다른 유형과 같이 이를 제한하며, `lostcities`로 일치시킵니다.
- 공허 월드가 작동하며, 생물 군계 목록을 모두 막았을 때 생기는 것도 포함됩니다. 도시와 땅이 모두 사라지고, 발판과 스폰은 다른 곳과 똑같이 동작합니다.
- 팩 생물 군계의 `stoneBlock`은 Lost Cities가 가진 모든 풍경 유형, 즉 일반, 부유, 우주, 동굴 유형에서 그 밑의 돌을 대체합니다.

도시 자체는 이 모드가 바꿀 대상이 아닙니다. 도시의 크기와 빈도, 건물의 재료, 지면과 수위는 모두 `config/lostcities` 아래 Lost Cities 자체의 프로필 파일에 있으며, 건물 JSON은 같은 곳의 자체 `assets` 설정을 거칩니다. Lost Cities 월드를 배포하는 팩은 다른 모드의 설정을 배포할 때와 똑같이 그 파일들을 함께 배포합니다.

`worldType`을 `lostcities`로 설정하면 `biomesop`나 `realistic`로 설정할 때와 같이 모든 새 월드가 Lost Cities 월드가 됩니다. 유형을 강제하면 월드가 가졌을 설정이 버려지므로 월드는 Lost Cities의 기본 프로필로 시작하며, 어느 프로필인지는 `config/lostcities/general.cfg`의 `defaultProfile`이 정합니다. 반대로, 다른 유형을 강제하는 팩은 Lost Cities를 골랐던 플레이어에게서 그것을 빼앗게 되므로, 그 선택을 열어 두려는 팩은 `worldTypeExceptions`에 `lostcities`를 추가합니다.

그 밖의 모든 것은 애초에 생성기를 거친 적이 없으므로 다른 곳과 똑같이 작동합니다. 팩 월드젠, 광석과 생물 군계 차단, 구조물 간격과 스포너, 평평한 기반암, 레트로젠, 사전 생성, 그리고 두 개의 상자 전리품 테이블도 다른 것과 같이 재정의되고 주입됩니다.

## Blast Plaster 연동

*다른 모드*

`<namespace>/blastplaster/*.json`

파일 이름은 직접 정하면 되며, 읽히는 것은 폴더뿐이고 여러 파일이 쌓입니다.

Blast Plaster(이 모드의 의존성)는 폭발 이후의 동작을 처리합니다. 구덩이를 블록 단위로 복구하고, 나무를 인식해 베어 내며, 드롭을 제어합니다. 단독으로는 하나의 전역 설정을 읽습니다. 팩에서 구동하면 **차원별로** 응답하며, 플레이어에게 설정 편집을 요구하는 대신 팩이 그 결정을 함께 배포합니다. 마을의 나무 베기도 그 나무 기하를 재사용하므로, 새 도로 위의 나무가 통째로 쓰러집니다. 팩 파일이 없으면 Blast Plaster는 단독 설치된 것과 똑같이 동작합니다.

파일 맨 위에 적은 키는 어디에나 적용되며, `dimensions` 블록은 차원 id별로 이를 재정의합니다. 팩이 이름을 적지 않은 것은 Blast Plaster 자체 설정이 말하는 값을 그대로 유지하므로, 팩은 신경 쓰는 몇 가지만 설정하고 나머지는 그대로 둡니다.

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 것만 적습니다.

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode`는 기본 스위치입니다. `HEAL`은 구덩이를 시간이 지나며 복구하고, `EJECT_DROPS`는 구멍을 남기고 블록의 약 3분의 1을 드롭하며(바닐라 동작), `VISUAL_TOSS`는 구멍을 남기고 아무것도 드롭하지 않습니다. 팩으로 구동할 때의 기본값은 `EJECT_DROPS`(Blast Plaster의 `HEAL`이 아님)이므로, 설정하지 않은 설치는 바닐라처럼 동작합니다.

| 키                                                                                                          | 값                                   | 설명                                                                                                                                                                                                                                                                                                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | 폭발 뒤에 일어나는 일                                                                                                                                                                                                                                                                                      |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true 또는 false                      | `true`이면 그 폭발을 처리합니다. `false`이면 건드리지 않습니다                                                                                                                                                                                                                                             |
| `processPlayerIgnitedTNT`                                                                                   | true 또는 false                      | `true`이면 플레이어가 점화한 TNT를 나머지와 함께 처리합니다. `false`이면 건드리지 않습니다                                                                                                                                                                                                                 |
| `customEntitiesToHeal`                                                                                      | 엔티티 이름의 목록                   | 다른 모드의 폭발로, `modid:entity` 형식으로 적습니다                                                                                                                                                                                                                                                       |
| `healFullTrees`                                                                                             | true 또는 false                      | `true`이면 폭발에 스친 나무를 통째로 가져가거나 복구합니다. `false`이면 폭발이 나무를 잘라 지나갑니다                                                                                                                                                                                                      |
| `maxTreeSize`                                                                                               | 숫자                                 | 나무 하나가 처리 대상으로 삼을 수 있는 최대 블록 수이며, 이를 넘으면 그대로 둡니다                                                                                                                                                                                                                         |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | 숫자                                 | 복구가 시작되기까지의 시간과 그 속도가 얼마나 들쭉날쭉한지                                                                                                                                                                                                                                                 |
| `overrideBlocks`                                                                                            | true 또는 false                      | `true`: 복구가 그동안 구덩이에 지어진 것을 덮어씁니다. `false`: 복구가 그곳에 지어진 것을 그대로 둡니다                                                                                                                                                                                                    |
| `enableFakeTossedBlocks`                                                                                    | true 또는 false                      | `true`: 폭발에서 날아가는 파편이 생깁니다. `false`: 파편이 날아가지 않습니다                                                                                                                                                                                                                               |
| `enableExplosionFlash`                                                                                      | true 또는 false                      | `true`이면 폭발 순간의 밝은 섬광이 나옵니다. `false`이면 섬광이 없습니다                                                                                                                                                                                                                                   |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | 숫자                                 | 섬광이 얼마나 오래 지속되는지, 얼마나 밝게 타오르는지, 입자를 몇 개 뿜는지, 몇 번 맥동하는지                                                                                                                                                                                                               |
| `enableExplosionSmoke`                                                                                      | true 또는 false                      | `true`이면 그 뒤에 피어오르는 연기 기둥이 생깁니다. `false`이면 연기가 없습니다                                                                                                                                                                                                                            |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | 숫자                                 | 연기가 얼마나 오래 머무는지, 얼마나 짙게 서 있는지                                                                                                                                                                                                                                                         |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true 또는 false                      | `playerTNTAlwaysDrops` `true`이면 플레이어 자신의 TNT가 폭발 모드와 관계없이 실제 아이템을 드롭하고 블록을 제거합니다. `false`이면 모드를 따릅니다. `playerTNTDropFullBlocks` `true`이면 그 드롭은 실크 터치처럼 블록 전체입니다. `false`이면 블록의 평소 드롭입니다                                       |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true 또는 false                      | `enableDropSuppression` `true`이면 HEAL과 VISUAL_TOSS 모드에서 폭발로 씨앗, 막대기, 덩굴 같은 잡다한 아이템이 생기지 않습니다. `false`이면 생길 수 있습니다. `dtSpecialDrops` `true`이면 Dynamic Trees 블록이 나무의 평범한 원목과 막대기를 드롭합니다. `false`이면 Dynamic Trees 아이템을 전부 드롭합니다 |
| `preventMobDrops`                                                                                           | true 또는 false                      | `true`: 폭발로 죽은 몹은 드롭하지 않습니다. `false`: 여전히 드롭합니다                                                                                                                                                                                                                                     |
| `blockConversions`                                                                                          | 규칙의 목록                          | 폭발한 블록이 원래대로 돌아오는 대신 무엇으로 바뀌는지로, 건축물이 폭발할 때마다 한 단계씩 닳게 됩니다                                                                                                                                                                                                     |

`blockConversions`는 폭발한 블록이 원래대로 돌아오는 대신 무엇으로 바뀔지를 정합니다. 규칙은 `<source>=<result>[@chance]` 형식입니다. 소스는 블록 id, 메타가 붙은 블록 id(`minecraft:log:1`), 또는 앞에 `#`를 붙인 광물 사전 이름이고, 결과는 블록 id, 메타가 붙은 블록 id, 또는 자리를 비워 두는 `nothing`입니다. 확률은 0.0에서 1.0까지이며 기본값은 1.0입니다. 처음 일치하는 규칙이 적용되므로 구체적인 규칙을 포괄적인 규칙보다 위에 두어야 하며, 이미 어떤 규칙의 결과인 블록은 다시 변환되지 않습니다. 벽은 아무것도 남지 않을 때까지 닳아 없어지는 것이 아니라 폭발마다 한 단계씩 물러납니다.

**완전한 바닐라 외관:** `EJECT_DROPS`에 `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops`, `playerTNTAlwaysDrops`를 모두 끈 상태입니다. 각 키는 차원별로 지정할 수 있습니다.

**바닐라 클라이언트**에서는 특이한 점이 보이지 않습니다. 섬광은 블록을 놓는 유일한 기능이므로 `vanillaClients`가 `true`로 설정되면 강제로 꺼지며, 나머지는 모두 일반 클라이언트가 이해하는 입자와 아이템입니다.

팩 키가 아닌 것: Blast Plaster의 디버그 로그와 통나무와 잎의 짝짓기(나무 식별은 게임 전체에서 하나의 답이어야 함). 둘 다 Blast Plaster 자체 설정에 남습니다.

## Tinkers' Construct 재료

*다른 모드*

`<namespace>/tinker_materials/*.json`

파일 이름은 원하는 대로 정하며, 폴더만 읽고 여러 파일이 겹쳐 적용됩니다. 파일은 Tinkers' Construct 또는 그 Antique 빌드에 재료를 추가하며, Tinkers가 로드를 마치기 전 시작할 때 읽으므로 부품 주조와 Tinkers가 재료의 유체로 만드는 용광로 레시피에도 포함됩니다. `requires`가 충족되지 않은 파일은 건너뜁니다.

```json
{
  "requires": ["tconstruct"],
  "removeMaterials": ["paper"],
  "materials": [
    {
      "id": "rubymetal",
      "color": "#E0115F",
      "displayName": "Ruby Metal",
      "craftable": true,
      "ore": "ingotRuby",
      "repair": [{ "ore": "ingotRuby", "needed": 1, "matched": 1 }],
      "shard": { "item": "minecraft:quartz" },
      "head": { "durability": 400, "speed": 5.0, "attack": 4.0, "level": 2 },
      "handle": { "modifier": 1.2, "durability": 30 },
      "extra": { "durability": 60 },
      "bowString": { "modifier": 1.3 },
      "arrowShaft": { "modifier": 0.8, "bonusAmmo": 5 },
      "fletching": { "accuracy": 0.9, "modifier": 1.1 },
      "traits": ["dense"]
    }
  ],
  "edits": [
    { "id": "flint", "head": { "durability": 999 } },
    { "id": "stone", "removeTraits": ["cheap"] }
  ]
}
```

최상위 키:

| 키                | 의미                                                                                                                      |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | 로드되어 있어야 하는 모드 ID입니다. 모든 콘텐츠 파일과 같습니다                                                           |
| `removeMaterials` | Tinkers에서 제거할 재료 ID입니다. 파일에서 가장 먼저 실행되므로, 한 파일에서 같은 ID의 재료를 제거하고 추가할 수 있습니다 |
| `materials`       | 새 재료입니다. 아래에서 설명합니다. 이미 있는 ID는 오류와 함께 건너뛰며, 그런 재료에는 `edits`를 씁니다                   |
| `edits`           | 이미 있는 재료의 변경입니다. 아래에서 설명합니다. `materials` 뒤에 실행됩니다                                             |

`materials` 항목의 키:

| 키            | 의미                                                                                                                                                                     |
| ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `id`          | 소문자이고 공백이 없어야 합니다. 필수입니다                                                                                                                              |
| `color`       | `#RRGGBB` 형식의 색입니다. 기본값은 흰색입니다                                                                                                                           |
| `displayName` | 게임에 표시되는 이름입니다. 없으면 Tinkers가 언어 파일에서 `material.<id>.name`을 찾습니다                                                                               |
| `craftable`   | `true`이면 부품 제작대에서 이 재료의 아이템으로 재료를 만들 수 있습니다. 기본값은 `false`입니다                                                                          |
| `fluid`       | 등록된 유체 이름이며, 재료를 주조할 수 있게 합니다. 알 수 없는 유체이면 재료를 건너뜁니다                                                                                |
| `ore`         | 주괴의 광석 사전 이름이며, 재료를 나타내는 대표 아이템이기도 합니다                                                                                                      |
| `repair`      | 수리 아이템 목록입니다. 각 항목은 `ore` 또는 `item`(선택적 `meta`)을 가지며, `needed`(소모하는 아이템 수, 기본 1)와 `matched`(주는 수리 가치의 주괴 수, 기본 1)를 씁니다 |
| `shard`       | `{"item": "mod:name", "meta": 0}` 형식이며, 조각으로 돌려주는 아이템입니다(주괴 반 개의 가치)                                                                            |
| `traits`      | 기본 특성으로 추가할 기존 특성의 ID입니다                                                                                                                                |
| 능력치 블록   | 아래에서 설명합니다                                                                                                                                                      |

능력치 블록은 `materials`와 `edits`에서 씁니다. `edits`에서 생략한 필드는 재료의 현재 값을 유지하고, 새 재료에서는 기본값을 씁니다.

| 키                       | 필드(기본값)                                                                                                                                                                                                                                   |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `head`                   | `durability`(100), `speed`(1.0), `attack`(1.0), `level`(0)                                                                                                                                                                                     |
| `handle`                 | `modifier`(1.0), `durability`(0)                                                                                                                                                                                                               |
| `extra`                  | `durability`(0)                                                                                                                                                                                                                                |
| `bow`                    | `drawSpeed`(1.0), `range`(1.0), `damage`(0.0)                                                                                                                                                                                                  |
| `bowString`              | `modifier`(1.0)                                                                                                                                                                                                                                |
| `projectile`             | `{}`. 재료를 발사체 머리에 쓸 수 있게 표시합니다. 머리 능력치가 있으면 자동으로 추가됩니다                                                                                                                                                     |
| `arrowShaft`             | `modifier`(1.0), `bonusAmmo`(0)                                                                                                                                                                                                                |
| `fletching`              | `accuracy`(1.0), `modifier`(1.0)                                                                                                                                                                                                               |
| `core`, `plates`, `trim` | Construct's Armory의 능력치입니다. `core`는 `durability`(1.0)와 `defense`(0.0), `plates`는 `modifier`(1.0), `durability`(0.0), `toughness`(0.0), `trim`은 `durability`(0.0)입니다. Construct's Armory가 로드되지 않으면 오류와 함께 건너뜁니다 |

`edits` 항목의 키:

| 키             | 의미                                                                                      |
| -------------- | ----------------------------------------------------------------------------------------- |
| `id`           | 이미 있는 재료입니다. 알 수 없는 ID이면 그 항목을 건너뜁니다. 필수입니다                  |
| 능력치 블록    | 해당 능력치 블록을 바꿉니다. 생략한 필드는 그대로 둡니다. 재료에 없던 능력치는 추가됩니다 |
| `traits`       | 기본 특성으로 추가할 기존 특성의 ID입니다                                                 |
| `removeTraits` | 재료의 모든 능력치 목록에서 뺄 특성 ID입니다                                              |

편집은 RDPL이 초기화될 때 실행됩니다. Construct's Armory는 자체 초기화에서 바닐라 재료에 방어구 특성을 추가하므로, 그중 하나를 제거해도 적용되지 않을 수 있습니다. 방어구 능력치에는 영향이 없습니다.

RDPL은 주괴용 용광로 제련 레시피를 추가하지 않으며, 부품 주조는 Tinkers가 유체로부터 직접 만듭니다. `vanillaClients`를 `true`로 설정하면 여기 있는 것은 아무것도 등록되지 않습니다. 게임에 무언가를 추가하는 다른 내용과 같습니다.

로그 줄:

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)`, `Loaded N Tinkers material removal(s)`: 모든 파일을 읽은 뒤 한 번씩 나옵니다.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`: 제거하려는 재료가 없을 때 나옵니다.
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`: 편집이 없는 재료를 가리킬 때 나옵니다.
- `Tinkers material <id> in <file> has no trait <trait> to remove`: 제거하려는 특성이 재료에 없을 때 나옵니다.
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`: 알 수 없는 특성일 때 나옵니다.
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`: 수리 아이템에 광석도 등록된 아이템도 없을 때 나옵니다.
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`: 조각 아이템이 등록되지 않았을 때 나옵니다.
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`: 방어구 능력치가 있는데 Construct's Armory가 없을 때 나옵니다.

제외한 항목:

| 항목                          | 이유                                                                                                                |
| ----------------------------- | ------------------------------------------------------------------------------------------------------------------- |
| 새 특성 정의                  | Tinkers 특성은 Java 코드(`ModifierTrait` 하위 클래스)이므로 데이터가 될 수 없습니다. 재료는 이미 있는 특성을 씁니다 |
| 숨긴 재료                     | Tinkers 연동이 보여 주지 않으면 Tinkers가 post-init이 끝날 때 숨긴 재료를 버리며, 연동은 코드입니다                 |
| 현지화 함수                   | 스크립트 함수입니다. `displayName`이 고정된 이름을 다룹니다                                                         |
| 레지스트리 전체에서 특성 제거 | 재료에서 특성을 빼는 것만 데이터로 가능합니다                                                                       |

## Mekanism 주입 타입

*다른 모드*

`<namespace>/infusion_types/*.json`

파일 이름은 원하는 대로 정하며, 폴더만 읽고 여러 파일이 겹쳐 적용됩니다. 파일은 Mekanism에 주입 타입을 추가합니다. 주입 타입은 Metallurgic Infuser가 받는 주입의 종류이며, 아이템을 그 주입의 원료로 만들 수도 있습니다. 타입은 블록 텍스처를 붙이기 전, 시작할 때 등록되므로 아이콘은 다른 단계 없이 팩에서 읽힙니다. 모드의 기본 제공 레시피 브리지는 `mekanism:metallurgic_infuser`가 `infuse`로 하는 것처럼 이름으로 새 타입에 닿습니다.

```json
{
  "requires": ["mekanism"],
  "remove": ["fungi"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| 키         | 필수   | 값          | 기본값 | 설명                                                                                                                                                                                |
| ---------- | ------ | ----------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 아니요 | 텍스트 목록 | 없음   | 있어야 하는 모드 ID, 팩 네임스페이스 또는 `config:` 옵션입니다                                                                                                                      |
| `remove`   | 아니요 | 텍스트 목록 | 없음   | 제거할 기존 주입 타입의 이름으로, Mekanism이 적는 그대로 씁니다. `types`보다 먼저 실행되므로, 한 파일에서 같은 이름의 타입을 제거하고 추가할 수 있습니다                            |
| `name`     | 예     | 텍스트      | 없음   | 타입의 이름입니다. Mekanism이 이미 가진 이름은 로그에 남고 건너뜁니다                                                                                                               |
| `texture`  | 예     | 리소스 위치 | 없음   | 아이콘으로, `textures/` 아래의 경로입니다. `mypack:blocks/infuse/sapphire`는 `assets/mypack/textures/blocks/infuse/sapphire.png`이며, 16×16 이미지입니다. 클라이언트에만 필요합니다 |
| `items`    | 아니요 | 객체 목록   | 없음   | 이 주입으로 치는 아이템입니다. 각각 `item`(다른 팩 폴더에서처럼 적습니다)과 1 이상의 `amount`를 가집니다. 잘못된 아이템이나 양은 로그에 남고 그 아이템만 건너뜁니다                 |

게임에서 타입의 이름은 팩 언어 파일이 정하는 언어 키 `infuse.<name>`입니다. 서버에도 이 파일이 필요합니다. 저장된 기계나 아이템이 타입을 이름으로 적고, Mekanism이 로드할 때 그 이름을 찾기 때문입니다. 한 타입의 오류는 로그에 남고 다른 타입을 막지 않습니다. `remove`에 있는 이름이 Mekanism에 없으면 `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it`로 로그에 남고, 제거에 실패하면 `Mekanism infusion type {name} in {key}: could not remove it: {cause}`로 남습니다.

## 무덤 모드

*다른 모드*

따로 설정할 것이 없습니다. `player_loot` 아이템은 어떤 무덤 모드가 읽기 전에 일반 사망 드롭에 합류하므로, 인벤토리와 함께 무덤에 들어갑니다. Gravestone, GraveStone Mod, Corail Tombstone을 비롯해 사망 시 드롭 목록을 읽는 모든 모드와 작동합니다. 항목별로 `dropLoose`는 드롭 목록을 우회하여 아이템이 무덤에 들어가는 대신 처치한 사람을 위해 땅에 놓이게 합니다. 키와 `dropLoose` 주의 사항은 [플레이어 전리품](04-crafting-loot-and-trade.md#플레이어-전리품)을 참고하세요.

## 레시피 뷰어 파일

*다른 모드*

`<namespace>/viewer/*.json` (RDPL 클라이언트)

파일 이름은 직접 정하면 되며, 읽히는 것은 폴더뿐이고 여러 파일이 쌓입니다. 뷰어 파일은 게임을 바꾸지 않고 JEI가 보여 주는 내용을 조정합니다. 설명 페이지를 추가하고, 아이템, 유체, 레시피, 카테고리 전체를 숨기고, 아이템 스택을 더하고, 아이템의 변형을 구분하고, 촉매를 지정합니다. JEI가 없으면 아무 일도 하지 않습니다. Had Enough Items도 JEI 플러그인을 쓰므로 이 파일을 함께 읽습니다.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft.smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft.crafting", "minecraft.smelting"],
  "add_fluids": ["water"],
  "hide_ingredients": [ { "type": "mekanism.client.jei.MekanismJEI.TYPE_GAS", "entries": ["tritium"] } ]
}
```

| 키                 | 동작                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션으로, 모든 팩 파일과 같습니다                                                                                                                                                                                                                                                                                                                                                         |
| `info`             | 각 항목은 `items`와 `text`를 나열합니다. `text`는 언어 키이며, 페이지를 그릴 때 팩의 `assets/<namespace>/lang`에서 번역됩니다. `#name`으로 적은 아이템은 그 광석 사전 이름의 모든 아이템을 뜻합니다                                                                                                                                                                                                                                     |
| `hide_recipes`     | 레시피 선택자의 키(`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`)는 조합 레시피를 id로 숨깁니다. JEI는 조합 레시피의 id만 가지므로 그 밖의 레시피는 카테고리째 숨깁니다. 이 줄의 `types`는 `minecraft.fuel` 같은 JEI 카테고리 id를 나열하며, 각 카테고리를 레시피와 함께 숨깁니다. 등록되지 않은 id는 기록되고 카테고리는 이전처럼 표시됩니다                                                                  |
| `add_items`        | 아이템 목록에 추가할 아이템 스택으로, 아이템 id에 선택적 `{nbt}`를 붙여 적습니다. 예: `minecraft:diamond_sword{tier:2}`. JEI는 아이템당 항목 하나만 보여 주므로, 평범한 아이템과 NBT만 다른 스택은 해당 아이템의 `subtypes`에 그 NBT 키를 적어야 나타납니다. 알 수 없는 아이템은 기록되고 건너뜁니다                                                                                                                                    |
| `hide_items`       | 아이템 목록에서 숨기는 아이템입니다. 이름은 비활성 파일의 `names`에 적는 방식과 같고, `#name`은 광석 사전 이름을 받습니다. 아이템은 게임에 그대로 남습니다                                                                                                                                                                                                                                                                              |
| `hide_fluids`      | JEI에서 숨길 유체를 `lava` 같은 유체 이름으로 지정합니다. 등록되지 않은 유체 이름은 기록되고 건너뜁니다                                                                                                                                                                                                                                                                                                                                 |
| `subtypes`         | 아이템 id에서 최상위 NBT 키 목록으로 가는 객체입니다. 나열한 값이 서로 다른 그 아이템의 스택은 JEI에서 별도의 항목과 별도의 레시피 조회를 가집니다                                                                                                                                                                                                                                                                                      |
| `catalysts`        | 각 항목은 JEI `category` id와 그 카테고리의 촉매로 보일 `items`를 지정합니다. 그러면 그 카테고리의 레시피 페이지에 촉매가 나타나고, 촉매로 검색하면 카테고리가 찾아집니다                                                                                                                                                                                                                                                               |
| `remove_catalysts` | 각 항목은 JEI `category` id와, 그 카테고리의 촉매에서 빼낼 `items`를 지정합니다. 어느 모드가 추가했든 빠지며 카테고리는 그대로 남습니다. 이름은 `hide_items`에 적는 방식과 같습니다. 등록되지 않은 id는 아무것도 맞추지 않습니다                                                                                                                                                                                                        |
| `hide_info`        | `hide_items`에 적는 방식으로 아이템을 적습니다. JEI의 `jei.information` 카테고리에서 이 중 하나가 들어 있는 설명 페이지는 모두 숨겨지며, 어느 모드가 추가했든 상관없습니다                                                                                                                                                                                                                                                              |
| `category_order`   | JEI 카테고리 id입니다. 나열한 카테고리가 그 순서대로 앞에 오고, 나머지는 원래 순서대로 뒤따릅니다. 파일은 로드 순서대로 쌓입니다                                                                                                                                                                                                                                                                                                        |
| `add_fluids`       | JEI 재료 목록에 추가할 유체로, 유체 이름으로 적으며 각각 1000 mB입니다. 등록되지 않은 유체 이름은 기록되고 건너뜁니다                                                                                                                                                                                                                                                                                                                   |
| `add_ingredients`  | 아이템과 유체가 아닌 다른 재료 종류용입니다. 각 항목은 `type`과 `entries`를 가집니다. `type`은 모드의 `IIngredientType` 정적 필드를 `package.Class.FIELD` 형태로 적은 것이고(예: `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), `entries`는 재료의 JEI 고유 id 목록이며 끝에 `*`를 붙이면 접두사로 맞춥니다. 숨겨졌던 등록 재료를 되살리며, JEI가 등록한 적 없는 재료는 만들지 못합니다. 찾지 못한 종류나 항목은 기록되고 건너뜁니다 |
| `hide_ingredients` | `add_ingredients`와 같은 항목을 적습니다. 맞는 재료는 JEI에서 숨겨지며, 재료는 게임에 그대로 남습니다. 유체도 숨겨지며, 타입은 `mezz.jei.api.ingredients.VanillaTypes.FLUID`이고 각 유체의 JEI id는 `fluid:`에 유체 이름을 붙인 것입니다(예: `fluid:lava`).                                                                                                                                                                             |
| `groups`           | JEI에는 아이템 그룹 API가 없으므로, 그룹을 나열하는 파일은 리로드마다 한 번 기록되고 그룹은 표시되지 않습니다                                                                                                                                                                                                                                                                                                                           |

파일은 `/rdpl reload`로 다시 읽힙니다. JEI는 리소스가 다시 로드될 때마다 스스로 재시작하기 때문이며, F3+T도 같은 일을 합니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](09-control-2.md) · [다음 →](11-reference.md)
