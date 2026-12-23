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

`blockConversions`는 폭발한 블록이 원래대로 돌아오는 대신 무엇으로 바뀌는지를 정합니다. 규칙은 `<source>=<result>[@chance]` 형식입니다. source는 블록 id이거나 앞에 `#`를 붙인 블록 태그이고, result는 블록 id이거나 공간을 비워 두는 `nothing`이며, chance는 0.0에서 1.0이고 기본값은 1.0입니다. 처음 일치하는 규칙이 적용되므로 구체적인 규칙을 넓은 규칙 위에 두며, 이미 어떤 규칙의 결과인 블록은 다시 변환되지 않습니다. 그래서 벽은 폭발할 때마다 한 단계씩 닳을 뿐 아무것도 남지 않을 때까지 닳지는 않습니다.

**완전한 바닐라 외관:** `EJECT_DROPS`에 `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops`, `playerTNTAlwaysDrops`를 모두 끈 상태입니다. 각 키는 차원별로 지정할 수 있습니다.

**바닐라 클라이언트**에서는 특이한 점이 보이지 않습니다. 섬광은 블록을 놓는 유일한 기능이므로 `vanillaClients`가 `true`로 설정되면 강제로 꺼지며, 나머지는 모두 일반 클라이언트가 이해하는 입자와 아이템입니다.

팩 키가 아닌 것: Blast Plaster의 디버그 로그와 통나무와 잎의 짝짓기(나무 식별은 게임 전체에서 하나의 답이어야 함). 둘 다 Blast Plaster 자체 설정에 남습니다.

## 레시피 뷰어 파일

*다른 모드*

`data/<namespace>/viewer/*.json` (RDPL 클라이언트)

파일 이름은 자유롭게 정하며, 폴더만 읽고, 여러 파일이 쌓입니다. 뷰어 파일은 게임을 바꾸지 않고 레시피 뷰어가 보여 주는 것만 조정합니다. 설명 페이지를 더하고, 아이템, 유체, 레시피, 카테고리 전체를 숨기고, 아이템 스택을 더하고, 같은 아이템의 변형을 구분하고, 촉매를 지정하고, 아이템을 그룹으로 묶습니다. JEI, REI, EMI와 함께 작동하며, 이 중 하나도 없으면 아무 일도 하지 않습니다. 키 아래의 표는 각 뷰어가 무엇을 읽는지 보여 줍니다.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#forge:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.forge.ForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| 키                 | 역할                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션입니다. 다른 팩 파일과 같습니다                                                                                                                                                                                                                                                                                                                                                                     |
| `info`             | 각 항목은 `items`와 `text`를 나열합니다. `text`는 언어 키이며, 페이지를 그릴 때 팩의 `assets/<namespace>/lang`에서 번역됩니다. `#name`으로 적은 아이템은 그 아이템 태그의 모든 아이템입니다                                                                                                                                                                                                                                                           |
| `hide_recipes`     | 레시피 선택자의 키(`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`)로 제작 레시피를 id 기준으로 숨깁니다. 그 밖의 레시피는 카테고리 단위로 숨깁니다. `types`는 `minecraft:fuel` 같은 id를 나열하며, 나열한 카테고리를 그 레시피와 함께 숨깁니다. 뷰어마다 받는 id의 종류는 아래 표에 있습니다. 로드된 플러그인이 등록하지 않은 id는 로그에 남기며, 그 카테고리는 그대로 표시됩니다                                    |
| `add_items`        | 아이템 목록에 더할 아이템 스택이며, 아이템 id 뒤에 `{nbt}`를 붙여 적을 수 있습니다(예: `minecraft:diamond_sword{tier:2}`). JEI는 아이템마다 항목을 하나만 보여 주므로, NBT만 다른 스택은 `subtypes`가 그 아이템의 키를 지정해야 나타납니다. 알 수 없는 아이템은 로그에 남기고 건너뜁니다                                                                                                                                                              |
| `hide_items`       | 아이템 목록에서 숨길 아이템입니다. 이름은 비활성화 파일의 `names`와 같이 적으며, `#name`은 아이템 태그를 뜻합니다. 아이템은 게임에 그대로 남습니다                                                                                                                                                                                                                                                                                                    |
| `hide_fluids`      | JEI에서 숨길 유체이며, `minecraft:lava`처럼 유체 id로 적습니다. 네임스페이스가 없는 이름은 `minecraft`로 읽습니다. 등록되지 않은 유체 이름은 로그에 남기고 건너뜁니다                                                                                                                                                                                                                                                                                 |
| `subtypes`         | 아이템 id에서 최상위 NBT 키 목록으로 가는 객체입니다. 그 아이템의 스택 중 지정한 키의 값이 다른 것은 JEI에서 별개의 항목이 되며, 레시피 조회도 따로 됩니다                                                                                                                                                                                                                                                                                            |
| `catalysts`        | 각 항목은 JEI `category` id와 그 카테고리의 촉매로 보일 `items`를 지정합니다. 그래서 그 카테고리의 레시피 페이지에 촉매가 나타나고, 촉매를 조회하면 카테고리가 나옵니다                                                                                                                                                                                                                                                                               |
| `groups`           | 각 항목은 `id`, 언어 키인 `name`, 그리고 `hide_items`처럼 적은 `items`를 가집니다. REI는 아이템 목록에서 접을 수 있는 항목으로 그룹을 보여 줍니다. JEI와 EMI에는 아이템 그룹 API가 없으므로, 그룹을 나열한 파일은 로그에 기록되고 그룹은 표시되지 않습니다                                                                                                                                                                                            |
| `remove_catalysts` | 각 항목은 JEI `category` id(뷰어 자체의 id, 예: `minecraft:smelting`)와, 그 카테고리의 촉매에서 빼낼 `items`를 지정합니다. 어느 모드가 추가했든 빠지며 카테고리는 그대로 남습니다. 이름은 `hide_items`에 적는 방식과 같습니다. 등록되지 않은 id는 아무것도 맞추지 않습니다                                                                                                                                                                            |
| `hide_info`        | `hide_items`에 적는 방식과 같이 아이템을 적습니다. JEI 정보 카테고리(`jei.information`)에서 이 중 하나가 들어 있는 설명 페이지는 모두 숨겨지며, 어느 모드가 추가했든 상관없습니다                                                                                                                                                                                                                                                                     |
| `category_order`   | JEI 카테고리 id(뷰어 자체의 id, 예: `minecraft:smelting`)입니다. 나열한 카테고리가 그 순서대로 앞에 오고, 나머지는 원래 순서대로 뒤따릅니다. 파일은 로드 순서대로 쌓입니다                                                                                                                                                                                                                                                                            |
| `add_fluids`       | JEI 재료 목록에 추가할 유체를 `minecraft:water`처럼 유체 id로 적으며 각각 1000 mB입니다. 네임스페이스가 없는 이름은 `minecraft`로 읽습니다. 등록되지 않은 유체 id는 기록되고 건너뜁니다                                                                                                                                                                                                                                                               |
| `add_ingredients`  | 각 항목은 `type`과 `entries`를 가집니다. `type`은 JEI 정적 필드를 `package.Class.FIELD` 형태로 적거나(예: `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`), REI나 EMI의 항목 종류 id(예: `minecraft:item`, `minecraft:fluid`)를 적습니다. `entries`는 레지스트리 id 목록이고 끝에 `*`를 붙이면 접두사로 맞춥니다. 뷰어 파일이 같은 로드에서 숨긴 것만 되살리며, 다른 모드가 숨긴 것은 되살리지 않습니다. 찾지 못한 종류나 항목은 기록되고 건너뜁니다 |
| `hide_ingredients` | `add_ingredients`와 같은 항목을 적습니다. 맞는 재료는 뷰어에서 숨겨지며, 재료는 게임에 그대로 남습니다. JEI 유체 타입은 `mezz.jei.api.forge.ForgeTypes.FLUID_STACK`이고 각 유체의 id는 `minecraft:lava`처럼 적습니다                                                                                                                                                                                                                                  |

각 뷰어가 읽는 내용:

| 키                 | JEI                                  | REI                                                                                                                                  | EMI                                                                                                      |
| ------------------ | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------- |
| `info`             | 예                                   | 예                                                                                                                                   | 예                                                                                                       |
| `hide_recipes`     | 예, `types`는 JEI 카테고리 id를 받음 | 예, `types`는 레시피 타입 id 또는 REI 카테고리 id를 받음. JEI 바닐라 id인 `minecraft:fuel`은 REI의 `minecraft:plugins/fuel`로 대응됨 | 예, 게임의 레시피 매니저에 있는 레시피를 선택자 키 또는 `types`로 고름. `types`는 EMI 카테고리 id도 받음 |
| `add_items`        | 예                                   | 예                                                                                                                                   | 예                                                                                                       |
| `hide_items`       | 예                                   | 예                                                                                                                                   | 예                                                                                                       |
| `hide_fluids`      | 예                                   | 예                                                                                                                                   | 예                                                                                                       |
| `subtypes`         | 예                                   | 예                                                                                                                                   | 예                                                                                                       |
| `catalysts`        | 예                                   | 예                                                                                                                                   | 예, `category`는 EMI 카테고리 id를 받음                                                                  |
| `groups`           | 아니요                               | 예, 접을 수 있는 항목으로                                                                                                            | 아니요, 지원하지 않는다고 로그에 남김                                                                    |
| `remove_catalysts` | 예                                   | 예                                                                                                                                   | 예, 모든 플러그인이 등록한 뒤에 적용되므로 나중에 모드가 추가하는 작업대는 남음                          |
| `hide_info`        | 예                                   | 예                                                                                                                                   | 예                                                                                                       |
| `category_order`   | 예                                   | 예, 세션 동안 REI의 카테고리 순서에서 맨 앞에 놓임. REI는 REI가 저장할 때만 자체 설정에 저장함                                       | 예                                                                                                       |
| `add_fluids`       | 예                                   | 예                                                                                                                                   | 예                                                                                                       |
| `add_ingredients`  | `hide_ingredients`와 같음            | `hide_ingredients`와 같음. 추가가 같은 항목의 숨김을 이김                                                                            | `hide_ingredients`와 같음                                                                                |
| `hide_ingredients` | 예                                   | 예, 타입은 `minecraft:item`, `minecraft:fluid` 또는 REI 엔트리 타입 id                                                               | 예, 아이템과 유체만. 다른 타입은 로그에 남기고 건너뜀                                                    |

뷰어 파일은 레시피 뷰어가 시작할 때마다 읽으므로, 바뀐 내용은 뷰어를 다시 시작한 뒤에 보입니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](09-control-2.md) · [다음 →](11-reference.md)
