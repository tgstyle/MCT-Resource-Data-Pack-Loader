[목차](../../HOWTO.md#한국어) · [← 이전](01-getting-started.md) · [다음 →](03-blocks-and-items-1.md)

# 팩의 작동 방식

## 정의의 작동 방식

*팩의 작동 방식*

파일을 재정의하는 폴더 외에 새로운 것을 설명하는 폴더도 있습니다. 정의 파일은 같은 종류의 항목 하나 이상을 `variants` 아래에 묶으며, `variants` 안의 각 키가 레지스트리 이름입니다. `ruby_ore`라는 변형을 담은 `data/mypack/blocks/ore.json`은 `mypack:ruby_ore`를 등록합니다. 파일 자체의 이름은 묶음일 뿐 그 이상의 의미는 없으며, 파일 하나에 블록 하나를 담을 수도, 설정을 공유하는 열두 개를 담을 수도 있습니다.

등록은 로더가 제공하는 가장 낮은 우선순위에서 일어나므로, 실제 모드가 같은 이름을 등록하면 모드가 이기고 여러분의 파일은 무시됩니다. 여기서는 어떤 것도 모드를 대체할 수 없습니다.

팩 두 개가 같은 id를 정의하면 불러오는 순서상 마지막 팩이 이기고, 로그에는 어느 정의를 대체했는지 기록됩니다. 팀과 점수 목표 이름은 예외입니다. 처음 것이 유지되고, 로그에는 나중 것이 오류로 기록됩니다.

**한계선.** 자체 블록 엔티티, 화면, 인벤토리, 자체 틱 로직이 필요한 것은 실제 모드가 필요합니다. 단 하나의 예외는 인벤토리와 자체 화면을 갖는 [컨테이너](03-blocks-and-items-1.md#컨테이너) 유형입니다. 그에 못 미치는 것은 모두 해도 됩니다.

### 네임스페이스가 곧 내 모드

*정의의 작동 방식*

선택한 네임스페이스는 실질적으로 모드 id와 다름없습니다. 모드로 로드되지도 않고 모드 목록에 나타나지도 않지만, 모드 id를 읽는 모든 것이 여러분의 네임스페이스도 똑같이 읽습니다.

- 레지스트리 이름은 모드의 이름과 똑같이 `mypack:ruby_ore` 형태이며, 그것을 포함하는 모든 저장된 월드에 기록됩니다.
- 설정의 광석, 생물 군계, 레시피 화이트리스트가 [월드 템플릿](06-the-world-1.md#월드-템플릿)의 `settings`에서 이를 기준으로 일치하므로, `"oreWhitelist": ["mypack"]`이면 여러분의 광석은 유지되고 다른 모든 광석은 막힙니다.
- `/rdpl which`, `/rdplserver oregen`, 보고서는 모두 이를 기준으로 묶습니다.
- JEI, 태그, 다른 모드의 조회도 똑같이 인식합니다.

그러니 처음에 이름을 하나 정하고 절대 바꾸지 마세요. 네임스페이스를 바꾸면 이미 월드에 놓인 모든 것이 고아가 되며, 이는 모드가 id를 바꾸는 것과 같고, 이를 복구하기 위해 `registry_remap`이 존재합니다.

이는 양방향으로 적용됩니다. `requires`는 설치된 모드 id만큼 쉽게 팩 네임스페이스도 받으므로, 한 팩이 다른 팩에 의존하다가 그 팩이 설치되어 있지 않으면 건너뛰어질 수 있습니다.

`requires`에 지정한 모드나 팩이 설치되어 있지 않으면 해당 정의는 건너뜁니다. 무엇이 없었는지 이름을 적은 한 줄이 `logs/rdpl.log`에 남고 게임은 계속 진행됩니다. 예상한 블록이 크리에이티브 탭에 없다면 이 로그 줄을 가장 먼저 확인하세요.

`requires`는 id만 받습니다. 버전 범위 문법은 없으므로 모드가 있어야 한다는 것은 말할 수 있어도 어느 버전인지는 말할 수 없습니다.

모드 자신의 id인 `resourcedatapackloader`는 예약되어 있습니다. 이 아래에 콘텐츠를 정의하면 이 모드가 등록하는 것의 소유권을 주장하는 셈이므로 무시되고 로그에 남습니다. 이 모드 자체 에셋을 재정의하는 것은 여전히 가능하며, 그 아래에 콘텐츠를 등록하는 것만 안 됩니다.

아래의 모든 표는 [표 읽는 방법](01-getting-started.md#표-읽는-방법)의 규칙을 따릅니다.

대부분의 정의는 `requires`도 받습니다. 존재해야 하는 모드 id 또는 팩 네임스페이스의 목록이며, 없으면 파일을 건너뜁니다.

### 팩 옵션

*정의의 작동 방식*

옵션 파일이 받는 모든 키는 다음과 같습니다.

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| 키                | 필수   | 값               | 기본값                 | 설명                                                                                                                                                                                              |
| ----------------- | ------ | ---------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 옵션 이름         | 예     | 불리언 또는 객체 |                        | 옵션의 기본값입니다. `true`이면 그 옵션이 제어하는 콘텐츠를 등록하고, `false`이면 빼 둡니다. 객체는 아래 세 키를 담습니다                                                                         |
| 최상위의 `hide`   | 아니요 | 불리언           | `false`                | `true`이면 이 팩의 옵션을 옵션 화면과 생성되는 파일에서 완전히 빼지만, 옵션은 계속 기본값으로 콘텐츠를 제어합니다. `false`이면 옵션 화면과 생성되는 파일에 옵션이 보입니다                        |
| `default`         | 예     | 불리언           |                        | 사용자가 바꾸기 전까지의 옵션 값입니다. `true`이면 그 옵션이 제어하는 콘텐츠를 등록하고, `false`이면 빼 둡니다. 불리언 `default`가 없는 객체는 경고와 함께 무시됩니다                             |
| 옵션 안의 `hide`  | 아니요 | 불리언           | `false`                | `true`이면 해당 옵션 하나만 숨기므로, 바꿀 수 없고 기본값으로 유지됩니다. `false`이면 옵션 화면에 보이며 바꿀 수 있습니다                                                                         |
| `description`     | 아니요 | 문자열           | 없음                   | 옵션 화면에서 옵션 이름 아래에 표시됩니다                                                                                                                                                         |
| 최상위의 `stages` | 아니요 | 객체             | `{"provider": "tags"}` | 옵션이 아니라 스테이지가 어디에 저장되는지를 정합니다. 이 버전에서 스테이지는 언제나 플레이어의 태그이므로, 이 키는 1.12.2 및 1.20.1과 함께 쓰는 팩에서만 의미가 있습니다. 아래 단락을 참고하세요 |

팩은 `assets`, `data` 옆에 `config` 폴더를 둘 수 있으며, 여기에 참/거짓 옵션과 그 기본값을 담은 JSON 파일을 넣습니다:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

최상위에 `"hide": true`가 있는 파일은 그 팩의 옵션을 옵션 화면과 생성되는 파일에서 완전히 빼지만, 옵션은 계속 기본값으로 콘텐츠를 제어합니다. 이를 쓰는 경우가 둘 있습니다. 출시할 준비가 되지 않은 콘텐츠, 그리고 옵션이 누군가 고를 선택이 아니라 정의들을 묶어 두는 장치인 템플릿 팩입니다. 공개할 때는 키를 지우세요. 옵션마다도 적용할 수 있습니다. 옵션 객체 안의 `"hide": true`는 그 옵션 하나만 숨기므로, 완성된 팩이 미완성 콘텐츠용 스위치나 템플릿 게이트를 가지고 있어도 어느 쪽도 드러나지 않습니다.

    { "enablePackB": { "default": false, "hide": true } }

숨겨진 옵션은 바꿀 수 없으므로, 기본값이 `true`인 채 숨겨진 옵션은 사실상 `true`로 강제되어 있는 것이며, 옵션 장치를 통해 연결되어 있어야 하지만 선택 사항은 아닌 콘텐츠에 쓰입니다.

옵션은 설명을 담은 객체가 될 수도 있으며, 설명은 옵션 화면에서 이름 아래에 표시됩니다.

    { "enableTestingContent": { "default": true, "description": "테스트용 블록과 아이템을 등록합니다" } }

최상위 `stages` 객체는 옵션으로 읽히지 않습니다. `hasStage`, `addStage`, `removeStage`와 스테이지 조건이 쓰는 스테이지의 제공자를 정합니다. 이 버전에는 GameStages 빌드가 없으므로 스테이지는 언제나 플레이어의 태그입니다. `tags`는 그것을 뜻하며, `gamestages`는 로그에 남기고 `tags`로 읽습니다. `provider`를 처음 설정한 팩의 값이 적용되며, 이후 다른 값을 지정한 팩은 로그에 남기고 무시합니다. 알 수 없는 값도 무시합니다. 루트 팩은 이 값을 읽지 않습니다.

실행할 때 팩의 옵션 파일들은 사용자가 소유하는 실제 설정 파일 하나가 되며, 팩 이름을 따라 `rdploader/config/PackA.json`이라는 이름으로 팩의 기본값과 함께 만들어지고, 팩이 업데이트될 때 병합되므로 사용자가 이미 정한 값은 건드리지 않은 채 새 옵션이 들어옵니다. 변경은 다음 게임 시작 때 적용됩니다. 다만 [언어 게이트](04-crafting-loot-and-trade.md#조건부-언어-항목)가 읽는 옵션은 완료를 누르는 즉시 적용됩니다. 플레이어는 월드 선택 화면과 월드 만들기 화면의 팩 옵션 버튼에서 옵션을 바꿉니다. 옵션은 생성되는 파일이 팩 이름을 따르므로 이름 있는 팩, 즉 zip에만 속합니다. `rdploader/assets`와 `rdploader/data` 아래의 낱개 파일은 팩 이름이 없어 옵션을 가질 수 없으므로, 스위치가 필요한 낱개 콘텐츠는 이름 있는 팩으로 zip해 두세요.

이 파일 중 하나가 올바른 JSON이 아니면 팩의 기본값으로 다시 쓰이고, 기존 파일은 `<pack>.json.bak`이라는 이름으로 옆에 남으며 로그에 그 사실이 기록됩니다.

이후 어떤 정의의 `requires` 목록이든 `config:` 항목으로 옵션을 지정할 수 있습니다. `"requires": ["config:enableTestingContent"]`는 옵션이 true인 동안에만 그 콘텐츠를 등록하며, 없는 모드가 건너뛰게 하는 것과 똑같습니다. 이름만 쓰면 모든 팩의 파일을 확인하고 그것을 정의한 모든 팩이 일치해야 하며, `"config:PackA:enableTestingContent"`는 팩 하나를 지정합니다. 어떤 팩도 정의하지 않은 옵션은 false로 간주되고 한 번 경고합니다.

월드가 만들어질 때 쓰인 것을 가로막는 옵션은 그 월드가 기억하며, 월드가 저장될 때마다 다시 기록됩니다. 옵션을 바꾸고 월드를 다시 열었을 때 그 변경 때문에 월드에 있는 콘텐츠가 등록되지 않은 채 남게 되면, 월드 편집 화면과 똑같이 먼저 게임 자체의 `backups` 폴더에 월드를 백업하며, 백업이 실패하면 월드를 열지 않습니다. 오버월드에 처음 들어간 플레이어는 어떤 옵션이 바뀌었는지, 그리고 백업이 만들어졌다면 그 사실을 안내받습니다.

`file:` 항목은 게임 폴더 아래에 파일이나 폴더가 존재하는지로 조건을 걸며, 다른 모드의 리소스 팩처럼 RDPL 자체 팩 바깥의 무언가에 콘텐츠를 연결할 때 씁니다. `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]`는 바로 그 파일이 설치된 동안에만 콘텐츠를 등록합니다. 경로는 게임 폴더 기준 상대 경로이고, 항상 슬래시를 쓰며, `..`를 포함할 수 없습니다.

### 정의 상속

*정의의 작동 방식*

블록이나 아이템 정의는 같은 종류의 다른 정의에서 `"inherits"`로 시작할 수 있으며, 어느 변형의 레지스트리 이름이든 지정한 뒤 달라지는 것만 재정의합니다.

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

자식은 부모 파일과 지정된 변형의 모든 수치를 복사하며, 파일 순서는 중요하지 않고, 연쇄는 부모부터 해결되며, 순환이나 없는 부모는 로그에 기록되고 자식은 쓰인 그대로 남습니다. 자식이 적은 필드는 상속받은 값을 대체하고, 중첩된 변형 속성은 하나씩 재정의하지만 `requires` 같은 목록은 통째로 대체되므로 원하는 목록 전체를 쓰세요. 블록은 블록에서만, 아이템은 아이템에서만 상속합니다.

차원과 생물 군계 파일도 같은 방식으로 상속하며, 변형 대신 같은 종류의 다른 파일(`ns:path`, 또는 같은 네임스페이스라면 `path`만)을 지정합니다.

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

자식은 부모 파일의 사본에서 시작합니다. 자식이 쓴 값은 상속된 값을 대체하고, `requires` 같은 목록은 통째로 대체되며, `sky` 같은 객체는 한 단계 아래까지 키별로 병합되므로 자식은 부모의 나머지 `sky` 키를 그대로 유지합니다. 연쇄는 부모부터 해결되고, 순환이나 없는 부모는 `rdpl.log`에 기록되며 자식은 쓰인 그대로 남습니다. 부모는 자식이 어느 팩에 있든 그 이름으로 최종 채택된 팩의 파일입니다. 차원은 차원에서만, 생물 군계는 생물 군계에서만 상속합니다. 바닐라 생물 군계에서 시작하려면 `baseBiome`을 사용하세요.

### 블록 및 아이템 템플릿

*정의의 작동 방식*

상속은 등록된 것이 아니라 정의 파일 자체를 읽으므로, 부모는 게임에 전혀 들어가지 않는 순수한 템플릿일 수 있습니다. 템플릿을 항상 `false`인 숨겨진 옵션 뒤에 두면 아무것도 등록하지 않으면서 수치는 계속 상속할 수 있습니다.

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

템플릿은 등록되지 않지만, `jacks_ore`는 템플릿의 재질, 소리, 도구, 탭, 경험치 드롭, 저항을 가지고 등록되고 경도만 재정의합니다. 자식은 자기 `requires`를 직접 써야 하며, 여기서는 빈 목록으로 비웠습니다. 그렇지 않으면 부모의 것을 상속해 부모와 함께 사라지기 때문입니다. 차원과 생물 군계의 부모도 같은 방식으로 템플릿이 될 수 있습니다.

## 재정의할 수 있는 항목

*팩의 작동 방식*

- **모드의 에셋 폴더에 있는 모든 것**: 텍스처, 모델, 블록 상태, 언어 파일, 소리, 글꼴, 스플래시 텍스트, 안내서, 설명서
- **발전 과제, 전리품 테이블, 태그, 함수**: 서버 측이므로 전용 서버에서도 동작합니다
- **레시피**: 모드의 레시피를 교체하거나 직접 추가합니다
- **구조물 템플릿**: 모드가 생성되는 건물에 쓰는 `.nbt` 파일이며 `<namespace>/structures/` 아래에 있습니다
- **레지스트리 이름 변경**: 모드가 블록이나 아이템의 이름을 바꿔도 기존 월드가 계속 동작하게 합니다
- **레시피 제거**: 이름, 네임스페이스, 결과물 기준으로 제작 레시피를 삭제합니다
- **레시피 교체**: 사용하는 모든 제작 및 제련 레시피에서 아이템 하나를 다른 아이템으로 바꿉니다. [레시피 교체](04-crafting-loot-and-trade.md#레시피-교체) 참고
- **비활성화된 블록과 아이템**: 어떤 블록이나 아이템이든 사용에서 제외합니다. [비활성화된 블록과 아이템](04-crafting-loot-and-trade.md#비활성화된-블록과-아이템) 참고
- **전리품 주입**: 전리품 테이블을 통째로 교체하는 대신 풀을 추가합니다
- **전리품 제거**: 전리품 테이블을 통째로 교체하지 않고, 항목이나 아이템을 빼거나 테이블을 비웁니다
- **블록 드롭**: 블록이 부서질 때 드롭하는 것을, 경험치까지 포함해, 추가하거나 교체합니다
- **플레이어 전리품**: 플레이어가 죽을 때 들고 있던 것에 더해, 또는 그 대신 전리품 테이블을 굴립니다
- **영혼 귀속 아이템**: 표시한 아이템을 죽음과 리스폰을 거쳐도 계속 지니게 합니다
- **기존 블록, 아이템, 물약의 속성**: 경도, 빛, 스택 크기, 무엇에든 붙이는 음식 속성, 물약의 효과. [속성 재정의](03-blocks-and-items-2.md#속성-재정의) 참고
- **기존 몹**: 게임이나 모드가 이미 가진 몹의 속성, 작업, 브레인, 소리, 플래그, 스폰을 바꿉니다. [기존 몹 바꾸기](05-creatures-and-hazards.md#기존-몹-바꾸기) 참고
- **화로 레시피, 연료 연소 시간, 크리에이티브 탭, 소리 이벤트**

이 버전에서 블록이 드롭하는 것은 그 블록의 전리품 테이블입니다. 돌이 드롭하는 것을 바꾸려면 `data/minecraft/loot_tables/blocks/stone.json`을 넣고, 교체하지 않고 더하려면 전리품 주입이나 경험치도 줄 수 있는 [블록 드롭](04-crafting-loot-and-trade.md#블록-드롭) 규칙을 쓰세요.

RDPL은 레시피 한두 개를 교체하는 데 적합하며, 자기 콘텐츠의 레시피는 팩에 함께 추가하는 것이 좋습니다. 모드팩 전체의 레시피를 완전히 제어하려면 KubeJS와 CraftTweaker가 더 낫습니다. 여기의 파일은 원본을 여전히 완전히 대체하므로, 재료 하나를 바꾸거나 전리품 항목 하나를 빼려면 그 도구를 쓰세요.

## 서버 측 팩

*팩의 작동 방식*

팩은 서버에만 두고 플레이어는 순정 바닐라 클라이언트로 접속하게 할 수 있으며, 조건은 하나입니다. **팩의 어떤 것도 무언가를 등록해서는 안 됩니다.** 모드는 어떤 원격 상대든 받아들이고, 판단은 팩이 합니다. 바닐라 클라이언트는 자기가 가진 레지스트리로 플레이하므로, 레지스트리에 추가하는 팩은 양쪽에 있어야 합니다.

| 서버만 있으면 충분                                                                                                                                                                                                                | 클라이언트에도 팩이 필요                                                                                                                 |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `pathintersects`, `caveregions`, `biomes`, `dimensions`                                                                         | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                                   |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `enchantments`, `tags`, `disabled`, `for_each`(`assets/` 출력은 클라이언트에도 필요합니다) | `potions`, `potion_types`, `sounds`, `tabs`, `exposures`, `tooltips`(아이템과 마법 부여의 툴팁 줄, 접사와 소켓의 이름)                   |
| `loot_tables`, `loot_injections`, `loot_removals`, `player_loot`, `soulbound`, `mob_drops`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                        | `entities`, `villagers`, `portalframes`, `curioslots` (Curios는 바닐라 클라이언트를 거부합니다)                                          |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                  | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (클라이언트 폴더: 클라이언트가 없으면 빼세요) |
| 제어 계층 전체, 설정, 사전 생성                                                                                                                                                                                                   |                                                                                                                                          |

오른쪽 열은 절대적인 한계입니다. 바닐라 클라이언트에 없는 블록, 아이템, 엔티티 유형, 소리, 물약 효과는 클라이언트에 설명할 수 없고, 차원의 자체 포털도 팩의 블록 중 하나이며, 노출은 그 콘텐츠와 함께일 때만 로드됩니다. 왼쪽 열이 동작하는 것은 거기 있는 모든 것이 전부 서버 측에서 돌거나, 바닐라가 이미 읽는 데이터 팩 항목(생물 군계, 동굴 지역, 차원 유형, 마법 부여)으로 클라이언트에 전달되거나, 바닐라가 이미 쓰는 패킷(서버가 채우는 제작 결과 칸, 일반 발전 과제 패킷, 상태 메시지로 표시되는 게이트 거부, 바닐라의 게임 모드, 제목, 순간 이동 패킷으로 이루어진 사전 생성 대기)으로 전달되기 때문입니다.

서버에만 남고 모드 자체 클라이언트만 그리는 항목은 다음과 같습니다: 보스 바의 `background`, 하트 파일의 `heartColors`, 모루 파일의 `tooExpensive`, 마법 부여 파일의 `enchantCosts`와 `lapisCosts`, 어펙스와 보석 소켓의 이름, 영혼 귀속 파일의 `tooltip` 줄, 레시피 잠금의 `tooltip`, 제작 규칙의 `hideInViewer`, `hide`와 `tooltip`, 오버라이드의 `rarity`, 월드를 불러올 때 한 번 설정되는 것을 제외한 차원의 `sky` 키, 차원의 `ambience`와 날씨 `rain`, `wind`, 그리고 환경이 만드는 모든 `sky`와 `ambience` 변화(계절 색조 포함)입니다. `vanillaClients`를 `true`로 설정하면 팩이 설정한 각 항목이 로그에 이름으로 기록되고, 그 파일의 나머지는 계속 적용됩니다. 영혼 귀속 툴팁은 모든 영혼 귀속 파일에 있으므로 로그에 기록되지 않습니다.

설정 방법:

1. 설정(`content` 카테고리, 재시작 필요)에서 `vanillaClients`를 `true`로 둡니다. 오른쪽 열을 강제합니다. 그 폴더들은 로드할 때 건너뛰고 건너뛴 파일마다 로그에 이름이 기록되므로, 실수로 들어간 블록 파일은 연결 거부가 아니라 로그 한 줄이 됩니다.
2. 그래도 정의는 오른쪽 열의 폴더 밖에 두세요. 건너뛴 파일은 쓸모없는 짐일 뿐입니다. 팩이 아이템을 참조하는 곳(게이트의 `hold`, `killedDrops`, 레시피 결과물, 거래)에는 바닐라나 서버의 다른 양쪽 설치 모드가 제공하는 아이템 이름만 쓰세요. 팩 자체의 지면 블록을 지정한 생물 군계는 기본 생물 군계의 지면을 유지하고, 자체 포털로 열리는 차원은 그 포털 블록이 필요하므로, 플레이어는 명령어로 보내세요.
3. 엔티티 변형은 이 버전에서 각자 하나의 엔티티 유형이므로 오른쪽 열에 속합니다. `vanillaClients`를 `true`로 두면 건너뛰어지고 그 스폰도 함께 건너뛰며, 로그에 이름이 남습니다.
4. 평소처럼 서버에 설치하되, 이 모드가 필요로 하며 마찬가지로 아무것도 등록하지 않는 Blast Plaster도 함께 설치하세요. 플레이어의 컴퓨터에는 아무것도 설치하지 않으며, 플레이어에게 `/rdpl`은 존재하지 않습니다.
5. 같은 버전의 깨끗한 바닐라 클라이언트로 한 번 접속해 테스트하세요. 실패는 분명하게 드러납니다. 나중에 조용히 망가지는 것이 아니라 입구에서 연결이 거부됩니다.
6. 받아들여야 하는 외형상의 차이가 셋 있습니다. 서버가 추가한 레시피는 제작은 되지만 레시피 책에 나타나지 않고, 땅이 만들어지는 동안의 대기는 진행 상황이 액션바에 표시되는 일반 관전자 대기이며 모드 자체 클라이언트가 그리는 안개와 로고는 없고, 마을 주민과의 대화는 채팅 줄로 도착하며 각 응답은 클릭할 수 있는 번호 줄로 나타나 `/rdplserver talk <number>`를 실행합니다.

### 바닐라 레지스트리 파일

팩은 데이터 팩과 같은 방식으로 게임의 데이터 기반 레지스트리에 항목을 추가할 수 있습니다. 파일은 `data/<namespace>/<registry>/<name>.json` 아래에 두세요. 예를 들면 `data/mypack/damage_type/zap.json`, `data/mypack/enchantment/sharpish.json`, `data/mypack/trim_material/amber.json`, `data/mypack/trim_pattern/swirl.json`, `data/mypack/worldgen/configured_feature/gold_pad.json`과 같습니다. 그러면 항목은 그 id(`mypack:zap`)로 명령어와 다른 파일에서 인식됩니다. 이 레지스트리들은 월드를 불러올 때 한 번만 읽히므로, 변경 사항은 `/rdplserver reload`가 아니라 재시작해야 적용됩니다. 바닐라 자체의 `worldgen` 폴더는 네임스페이스 아래에 있으며, 위 표의 RDPL `worldgen` 폴더는 그와 다른 것입니다.

## 레지스트리 이름 변경

*팩의 작동 방식*

`<namespace>/registry_remap/*.json`

파일 이름은 마음대로 정하며 폴더만 읽히고, 여러 파일이 겹쳐 적용됩니다.

모드가 블록이나 아이템의 이름을 바꾸면 이름 변경 전에 저장된 월드는 그것들을 잃습니다. 여기에 파일을 넣어 옛 이름을 새 이름에 대응시키세요.

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| 키         | 필수 | 값                                | 기본값 | 설명                                                                                                                                                                                                                                                                                                |
| ---------- | ---- | --------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | 예   | 레지스트리 이름                   | 없음   | 이름이 속한 레지스트리입니다. 1.12.2의 이름 `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities`, `minecraft:villagerprofessions`는 해당하는 최신 레지스트리로 읽습니다 |
| `mapping`  | 예   | 옛 이름에서 새 이름으로 가는 객체 | 없음   | 옛 이름과 그것이 지금 가진 이름                                                                                                                                                                                                                                                                     |

레지스트리는 항목이 속한 것이며 게임이 부르는 이름으로 적습니다: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` 등. 이름 변경은 연쇄되므로 A를 B에, 나중에 B를 C에 대응시키면 A는 곧바로 C로 갑니다.

## Mod API

*팩의 작동 방식*

모드는 자체 jar 안에 RDPL 콘텐츠를 담아 배포할 수 있어서 별도의 팩이 필요 없습니다. jar의 루트에 `rdploader`라는 폴더를 두고 팩과 똑같이 구성하세요.

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

모드가 배포하는 것은 재정의가 아니라 기본값입니다. 팩 폴더의 모든 팩보다 아래에서 로드되므로 팩 작성자가 쓴 것이 항상 이기며, 모드는 자신의 mods 파일에 선언한 네임스페이스 아래의 파일만 제공할 수 있습니다. 다른 네임스페이스 아래의 파일은 경고와 함께 무시되고, 네임스페이스 안에 중첩된 `rdploader` 폴더도 마찬가지이므로, 모드가 다른 모드나 팩 작성자의 콘텐츠를 몰래 다시 정의할 수 없습니다.

이를 배포하는 모드는 처음 발견될 때 `rdploader/config/mods.json`에 항목이 생깁니다.

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| 필드       | 값                  | 기본값 | 설명                                                                                                                                  |
| ---------- | ------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` 또는 `false` | `true` | `true`이면 해당 모드의 콘텐츠가 로드됩니다. `false`이면 `.disabled`가 팩을 끄듯이 해당 모드의 콘텐츠를 끕니다                         |
| `priority` | `-1` 또는 숫자      | `-1`   | `-1`은 모드를 모든 팩 아래에 두고, 다른 숫자는 번호가 붙은 팩 옆의 일반 [우선순위](01-getting-started.md#팩-정리하기) 순서에 놓습니다 |

모드 팩은 `overrideResourcePacks`가 무엇이든 리소스 팩 재정의 계층에 들어가지 않습니다. 그것은 `O` 글자로 팩 작성자만 요청할 수 있기 때문입니다. 로그는 모드 팩을 표시하고 팩을 낮은 순서부터 나열하므로, 보이지 않게 로드되는 것은 없습니다.

## 1.12.2용으로 작성된 팩

*팩의 작동 방식*

1.12.2 라인용으로 만든 팩은 그대로 로드됩니다. 로더는 `pack.mcmeta` 형식, `data/` 없이 `assets/` 아래에 있는 정의 폴더, 또는 `.lang` 파일로 1.12.2 팩을 알아보고 이어 받습니다. zip은 한 번, 자기 안에서 변환됩니다. 이 버전이 다르게 읽는 모든 파일이 아래의 모든 처리를 마친 채 zip의 `versions/1.20.1/` 폴더(1.21.1: `versions/1.21.1/`)에 기록되고, 루트의 1.12.2 파일은 그대로 남으므로 [zip 하나로 모든 버전을](01-getting-started.md#팩-정리하기) 설명한 대로 같은 zip이 1.12.2에서도 여전히 로드됩니다. 포팅은 자신이 기록한 폴더에 RDPL의 버전을 담은 `port.stamp` 파일로 표시를 남깁니다. 이 버전의 폴더가 이미 있는 zip은 그 폴더를 통해 읽습니다. `port.stamp`가 RDPL의 다른 버전을 가리키면 포팅은 폴더를 새로 기록해 안의 모든 파일을 교체하고 파일마다 로그에 이름을 남기며, `port.stamp`가 없는 폴더, 예를 들어 팩 작성자가 직접 만든 폴더는 다시 변환되지 않습니다. 포팅이 교체한 루트의 1.12.2 파일, 즉 `assets/` 아래의 정의, `.lang` 파일, 1.12.2 블록 상태와 모델, `textures/blocks/`와 `textures/items/` 아래의 텍스처는 이 버전에서 읽지 않으며, 소리처럼 포팅이 그대로 통과시킨 루트 파일만 여전히 읽습니다. zip은 먼저 임시 파일로 기록되고 완성된 뒤에야 원본을 대체합니다. `rdploader/assets` 아래의 낱개 파일은 다시 기록되지 않고, 폴더를 스캔할 때마다 같은 포팅을 거쳐 읽힙니다. 이 팩을 위해 생성기가 만드는 파일은 팩 자체의 파일과 같이 변환되며, 이 버전에 형식이 없는 파일(예: 광석 사전 파일)은 경고와 함께 버려집니다.

- 정의 폴더가 `assets/<namespace>/`에서 `data/<namespace>/`로 옮겨지며, 바닐라 데이터 폴더인 레시피, 전리품 테이블, 전리품 주입, 발전 과제, 함수, 구조물도 함께 옮겨지고, 1.21.1이 읽는 단수형 이름(`recipe`, `loot_table`, `advancement`, `function`, `structure`, `tags/item`)으로 바뀝니다.
- `textures/blocks/`와 `textures/items/`는 모델, 픽셀 맵, 파일 자체에서 `textures/block/`과 `textures/item/`으로 제공됩니다. `models/item/<file>/<variant>.json`의 아이템 모델은 `models/item/<variant>.json`으로 제공됩니다.
- `minecraft:wool:14`나 `minecraft:dye:4`처럼 메타데이터가 붙은 모든 id는 1.12.2 월드를 업그레이드하는 것과 같은 코드인 게임 자체의 데이터 픽서를 거치므로, `minecraft:red_wool`, `minecraft:lapis_lazuli`처럼 바뀐 블록이나 아이템으로 나옵니다. 평탄화 뒤에 속성으로 남은 블록 상태, 즉 `minecraft:log:1`에서 `axis=y`인 `minecraft:oak_log`는 `properties` 객체로 나옵니다. 팩 자체의 id는 팩 자신의 정의를 통해 해석됩니다. `mypack:materials:5`는 `meta`가 5였던 변형이 되고, `mypack:ruby_ore`는 파일의 첫 번째 변형이 되는데, 여기서는 변형마다 별개의 블록이기 때문입니다. 엔티티와 생물 군계 이름도 같은 방식으로 고쳐지고, 차원 번호는 id가 됩니다. [영혼 귀속 아이템](04-crafting-loot-and-trade.md#영혼-귀속-아이템) 파일의 `items` 목록은 1.12.2에서만 `name:meta`와 `name:*`를 받으며, 최신 버전에서는 아이템 id만 씁니다.
- `variants`는 키를 유지하며, `meta`는 버려지고 `oreDict`는 광석 사전을 규약 태그에 대응시키는 방식으로 `tags`가 됩니다. `oredict/*.json` 파일은 추가하거나 제거하는 이름마다 아이템 태그 파일 하나가 됩니다. `-name` 제거는 태그의 `remove` 목록에 들어가고, `*`를 제거하면 태그가 교체됩니다. 맨 이름의 `creativeTab`은 팩의 네임스페이스를 갖고, `misc` 같은 1.12.2 바닐라 탭 라벨은 가장 가까운 바닐라 탭이 됩니다.
- `.lang` 파일은 게임이 읽는 `.json`으로 제공됩니다. `tile.mypack:file.variant.name`은 `block.mypack.variant`가 되고, `item.`도 같은 방식이며, `itemGroup.x`는 `itemGroup.mypack.x`, `fluid.x`는 두 유체 키 모두가 되고, 나머지는 적힌 그대로입니다. `langgates/<name>/` 폴더 안의 `.lang` 파일도 같은 방식으로 변환됩니다.
- 1.12.2 블록 상태는 전혀 제공되지 않습니다. 대신 그 텍스처를 읽어 생성기가 찾는 이름으로 제공하며, 블록 상태에 `end`, `top`, `bottom`이 있던 곳에는 `_top`과 `_bottom`이 붙은 `textures/block/<variant>.png`를 씁니다. 그러면 여기서 작성한 팩과 마찬가지로 변형마다 블록 상태와 모델이 생성됩니다.
- 레시피는 `data`를 잃고 평탄화된 id를 얻습니다. `forge:ore_shaped`는 `ore` 재료를 `tag`로 바꾼 `minecraft:crafting_shaped`가 되고, 전리품 테이블도 같은 방식으로 `set_data`를 잃으며, `data`가 있는 발전 과제의 `item`은 `items`가 됩니다. 발전 과제의 `background`는 `textures/blocks/`에서 `textures/block/`으로 옮겨지고, 아이콘은 아이템을 `id`로 지정합니다.
- 레시피의 1.12.2 Forge 어휘도 함께 변환됩니다. `forge:ore_dict` 또는 `minecraft:item` 재료 유형은 버려지고, `minecraft:item_nbt` 재료는 nbt를 데이터 픽서에 통과시킨 `forge:nbt`(1.21.1: `neoforge:components`)가 되며, `minecraft:item_exists`는 `forge:item_exists`가 되고(1.21.1: 모든 조건이 `neoforge:conditions` 아래에서 `neoforge` 이름을 가짐), 네임스페이스가 없는 아이템은 레시피의 네임스페이스를 갖고, `data` 32767은 모든 변형의 목록이 됩니다. 모드의 `_constants.json`에 있는 `#CONSTANT`는 함께 가져올 수 없으며 로그에 이름이 남습니다. 아이템을 나열하는 곳이면 어디든 `name:*`는 그 아이템이 가졌던 모든 변형이 되고, 단일 값은 첫 번째를 취하며, 이는 `recipe_removals` 결과물과 `furnace` 제거에도 미치고 이들도 아이템으로 변환됩니다. `name:*`로 쓴 모루의 `item`이나 `with`는 모든 변형의 목록이 되며, 그중 어느 것이든 응답합니다.
- 1.12.2 이후 이름이 바뀐 전리품 테이블은 팩이 그것을 지정하는 모든 곳에서 이름이 바뀝니다. `loot_injections` 대상, `loot_removals` 대상과 그 아이템 ID, `player_loot` 테이블, `loot_table` 항목(1.21.1: 그 `value`)이 해당하므로, `minecraft:entities/zombie_pigman`은 `minecraft:entities/zombified_piglin`이 됩니다. `inverse`가 있는 `killed_by_player`는 `inverted` 조건이 되고, `on_fire`가 있는 `entity_properties`는 `flags` 조건자가 되며, `generic.maxHealth` 같은 `set_attributes` 이름은 `generic.max_health`가 됩니다(1.21.1: 연산이 새 이름을 얻고 수정자의 `name`은 `id`가 됨).
- 평탄화가 쪼갠 1.12.2 블록에 대한 재정의, 예를 들어 `overrides/minecraft/wool.json`은 1.12.2가 모든 변형을 한꺼번에 바꾸었으므로 그것이 된 모든 블록, 즉 열여섯 가지 양털 전부에 대한 재정의로 읽힙니다.
- 게임 규칙 파일의 `gameLoopFunction`은 게임 규칙이 없어졌으므로 `#minecraft:tick` 함수 태그가 되어 `data/minecraft/tags/function/tick.json`으로 기록됩니다. 팩 자체의 차원 번호는 그 `dimensions` 파일을 통해 읽으므로, `dimensions/verdant.json`의 `"id": 7`은 팩이 7을 지정하는 모든 곳에서 7을 `mypack:verdant`로 만듭니다. `villageBlocks` 쌍은 양쪽 모두 고쳐지고 확률은 유지되며, `registry_remap` 파일은 1.12.2의 복수형 `minecraft:blocks`와 `minecraft:items`를 그대로 써도 됩니다.
- 1.12.2가 한 차원에 두었던 모든 구조물을 끄는 월드 템플릿은 이 버전에만 있는 구조물도 거기서 끕니다. 오버월드의 `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks`, `trail_ruins`, `trial_chambers`와 네더의 `nether_fossils`입니다. 1.12.2 이름 중 하나라도 켜 두면 나머지는 그대로 둡니다. `blockWorldGenerators`와 그 짝 키 같은 생성기 제어 키는 여기서 읽는 곳이 없으므로 로그에 한 줄을 남기고 변환된 템플릿에서 빠집니다. 평지 템플릿의 `generatorOptions` 계층도 블록 이름이 같은 방식으로 고쳐져, `minecraft:grass`는 `minecraft:grass_block`이 됩니다.
- 함수는 줄 단위로 이 버전의 명령어 문법으로 다시 쓰입니다. 데이터 값이 붙은 id는 같은 데이터 픽서를 거치므로 `give @p minecraft:wool 1 14`는 `give @p minecraft:red_wool 1`이 되고 `give @p mypack:materials 1 5`는 `meta`가 5였던 변형을 주며, 아이템, 엔티티, 블록 nbt는 월드의 경우와 똑같이 고쳐집니다(1.21.1: 아이템의 nbt는 컴포넌트가 됨). `testforblock`, `testfor`, `scoreboard players test`는 `execute if`가 되고, `execute <entity> <x> <y> <z> [detect ...]`는 `execute as ... at @s [positioned ...] [if block ...] run`이 되며, `effect`는 `give`와 `clear`를 받고, `blockdata`, `entitydata`, `replaceitem`은 `data merge`와 `item replace`가 되고, `scoreboard teams`와 `scoreboard players tag`는 `team`과 `tag`가 됩니다. 선택자는 `score_X_min`과 `score_X`를 `scores`로, `r`과 `rm`을 `distance`로, `l`과 `lm`을 `level`로, `m`을 `gamemode`로, `c`를 `limit`과 `sort`로, `rx`와 `ry`를 `x_rotation`과 `y_rotation`으로 바꿉니다. 마법 부여와 효과 번호, 파티클과 소리 이름, 게임 모드와 난이도 번호, 초 단위의 `weather` 지속 시간, 다른 엔티티의 상대 `tp`도 함께 변환됩니다. 포팅이 변환하지 못하는 줄은 주석으로 바뀌고(줄 앞에 `# `) 로그에 파일, 줄, 이유가 남으며, 함수는 그 줄 없이 로드되다가 손으로 복원하면 다시 동작합니다. `block_drops`는 `meta`를 블록 이름이나 `properties`에 접어 넣은 채 그대로 변환됩니다.
- 1.12.2 평지 월드의 바닥은 y 0에 있었고 이 버전은 평지 월드를 바닥 y -64부터 까므로, 포팅은 높이를 그에 맞춰 64만큼 내립니다. 월드 템플릿의 `worldType`이 `flat` 또는 `superflat`이면 그 `worldSpawn`과 `resetSendsTo`가 64 내려가고(`worldMinHeight`를 지정했다면 그 값까지), 팩이 제공하는 모든 월드 템플릿이 평지일 때는 팀의 `spawn`, `standIn`의 `at`, `spawnBox` 높이와 점수 파일의 `opens.lobby`도 같습니다. `flat` 지형인 팩 차원은 `groundLevel`을, 그 차원을 지정한 모든 위치도 같은 방식으로(`minHeight`가 있으면 그 값 기준으로) 내립니다. 함수는 어디서 실행되는지 알려 주지 않으므로, 팩의 오버월드가 평지이면 함수 안의 모든 절대 y가 64 내려가며 선택자의 `y`도 포함되고, 로그에 한 번 그렇게 남습니다. `~`와 `^` 높이는 그대로 둡니다. 일반 지형의 월드는 지표가 해수면에 있으므로 모든 좌표를 유지합니다.

로그에는 포팅한 팩마다 요약 한 줄과, 옮기거나 빼거나 변환하지 못한 파일마다 한 줄이 남으며, 이 버전이 더 이상 읽지 않는 키는 그것을 만난 파서가 여전히 하나씩 이름을 적습니다. 포팅은 완성된 팩이 아니라 최선의 결과입니다. 그 줄들을 읽고 거기 적힌 것을 손으로 마무리하세요. 주석으로 바뀐 명령어 줄과 이름을 찾지 못한 텍스처부터 시작하면 됩니다. 이 수정은 팩 루트나 별도의 zip에서 하고, 포팅이 기록한 `versions/` 폴더에서는 하지 마세요. RDPL의 다른 버전이 그 폴더를 새로 기록합니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](01-getting-started.md) · [다음 →](03-blocks-and-items-1.md)
