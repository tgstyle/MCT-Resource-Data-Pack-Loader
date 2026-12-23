[목차](../../HOWTO.md#한국어) · [← 이전](00-resource-data-pack-loader.md) · [다음 →](02-how-packs-work.md)

# 시작하기

## 개요

*시작하기*

Resource Data Pack Loader(RDPL)는 `rdploader` 폴더 하나를 읽으며 세 가지 일을 합니다.

- **재정의.** 폴더에 넣은 파일이 게임이나 모드가 불러왔을 파일을 대체합니다. 전환 스위치도, 월드별 설정도 없고, 플레이어가 켜야 할 것도 없습니다.
- **새 콘텐츠.** JSON 정의로 블록, 아이템, 유체, 생물 군계, 차원, 물약, 주민을 등록합니다. Java도 jar도 필요 없습니다.
- **제어.** 광석, 생물 군계, 구조물, 레시피 생성을 막고, 기반암을 평평하게 하고, 스폰 비율을 정하고, 오버월드를 공허로 만들고, 월드 기본값을 정합니다.

## 파일 위치

*시작하기*

팩에는 바닐라 팩과 똑같은 두 개의 루트가 있습니다. `assets/`에는 클라이언트가 그리고 들려주는 것, 즉 모델, 블록 상태, 텍스처, 언어 파일, 소리, 월드 소개의 텍스트가 들어갑니다. `data/`에는 나머지 전부, 즉 이 모드가 읽는 모든 정의와 팩이 교체하는 바닐라 데이터 파일이 들어갑니다. 이 문서의 모든 경로는 네임스페이스부터 적으므로, 네임스페이스가 `mypack`인 팩에서 `<namespace>/blocks/*.json`은 디스크상 `data/mypack/blocks/ruby_ore.json`이고 `<namespace>/models/`는 `assets/mypack/models/`입니다. 각 절은 제목 아래에 자기 경로를 다시 적습니다.

`data/` 아래:

| 경로                                         | 내용                                                                                                                                                                                    |
| -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                  | 블록 정의. [블록](03-blocks-and-items-1.md#블록)                                                                                                                                        |
| `<namespace>/curioslots/*.json`              | 아이템을 착용할 수 있는 Curios 슬롯 종류. [Curios 슬롯 종류](03-blocks-and-items-1.md#curios-슬롯-종류)                                                                                 |
| `<namespace>/items/*.json`                   | 아이템 정의. [아이템](03-blocks-and-items-1.md#아이템)                                                                                                                                  |
| `<namespace>/fluids/*.json`                  | 블록과 양동이가 딸린 유체. [유체](03-blocks-and-items-2.md#유체)                                                                                                                        |
| `<namespace>/fluid_rules/*.json`             | 바닐라 물과 용암에 반응을 붙입니다. [물과 용암의 규칙](03-blocks-and-items-2.md#물과-용암의-규칙)                                                                                       |
| `<namespace>/materials/*.json`               | 도구와 방어구 재질. [재질, 탭, 소리, 태그](03-blocks-and-items-2.md#재질-탭-소리-태그)                                                                                                  |
| `<namespace>/tabs/*.json`                    | 크리에이티브 탭. [재질, 탭, 소리, 태그](03-blocks-and-items-2.md#재질-탭-소리-태그)                                                                                                     |
| `<namespace>/sounds/*.json`                  | 소리 이벤트. [재질, 탭, 소리, 태그](03-blocks-and-items-2.md#재질-탭-소리-태그)                                                                                                         |
| `<namespace>/biomes/*.json`                  | 생물 군계 정의. [생물 군계](06-the-world.md#생물-군계)                                                                                                                                  |
| `<namespace>/worldgen/*.json`                | 무엇이 어디에 생성되는지. [월드젠 항목](07-generating-the-world.md#월드젠-항목)                                                                                                         |
| `<namespace>/caveregions/*.json`             | 지하에 덧칠하는 이름 붙은 지역. [동굴 지역](06-the-world.md#동굴-지역)                                                                                                                  |
| `<namespace>/dimensions/*.json`              | 차원 정의. [차원](06-the-world.md#차원)                                                                                                                                                 |
| `<namespace>/worldtemplates/*.json`          | 월드 하나의 설정 전체를 한 파일에 담은 것. [월드 템플릿](06-the-world.md#월드-템플릿)                                                                                                   |
| `<namespace>/worldintro/*.json`              | 플레이어가 월드에 들어올 때 보여 주는 페이지. [월드 소개](08-game-modes.md#월드-소개)                                                                                                   |
| `<namespace>/gates/*.json`                   | 포털과 차원에 거는 조건. [포털과 게이트](06-the-world.md#포털과-게이트)                                                                                                                 |
| `<namespace>/gamerules/*.json`               | 새 월드의 게임 규칙. [게임 규칙](06-the-world.md#게임-규칙)                                                                                                                             |
| `<namespace>/teams/*.json`                   | 바닐라 스코어보드의 진영과 거기에 합류하는 대상. [팀](08-game-modes.md#팀)                                                                                                              |
| `<namespace>/scoring/*.json`                 | 목표, 점수, 경기가 끝나는 방식. [점수 계산](08-game-modes.md#점수-계산)                                                                                                                 |
| `<namespace>/raids/*.json`                   | 플레이어가 흉조를 마을에 가져오면 몰려오는 웨이브. [습격](08-game-modes.md#습격)                                                                                                        |
| `<namespace>/entities/*.json`                | 이미 있는 엔티티를 바탕으로 만든 엔티티 변형. [엔티티 변형](05-creatures-and-hazards.md#엔티티-변형)                                                                                    |
| `<namespace>/hardness/*.json`                | 블록 그룹의 채굴 시간과 폭발 배율. [경도 그룹](03-blocks-and-items-2.md#경도-그룹)                                                                                                      |
| `<namespace>/affixes/*.json`                 | 플레이어가 처음 들었을 때 아이템이 굴리는 무작위 속성 보너스와 소켓. [접사와 소켓](04-crafting-loot-and-trade.md#접사와-소켓)                                                           |
| `<namespace>/gems/*.json`                    | 모루가 속성 보너스를 위해 소켓에 끼우는 아이템. [접사와 소켓](04-crafting-loot-and-trade.md#접사와-소켓)                                                                                |
| `<namespace>/anvils/*.json`                  | 모루가 이름 붙은 아이템에 부여하는 마법 부여, 그로 얻는 발전 과제, 그때까지의 잠금. [모루 작업](04-crafting-loot-and-trade.md#모루-작업)                                                |
| `<namespace>/enchanting/*.json`              | 마법 부여대가 내놓고 요구하고 가져가는 것. 마법마다, 아이템마다, 그리고 전체. [마법 부여대](04-crafting-loot-and-trade.md#마법-부여대)                                                  |
| `<namespace>/sleeping/*.json`                | 침대가 리스폰 지점을 정할지, 밤을 건너뛰려면 몇 명이 자야 하는지, 플레이어가 잠들고 깨고 아침이 올 때 나오는 줄. [수면](04-crafting-loot-and-trade.md#수면)                             |
| `<namespace>/cards/*.json`                   | 트리거에 따라 화면에 표시되는 카드와 이 모드가 직접 전하는 메시지. [카드](08-game-modes.md#카드)                                                                                        |
| `<namespace>/dialogs/*.json`                 | 엔티티 변형과 함께 쓰는 갈래 대화: 텍스트 노드와 선택지. [대화](08-game-modes.md#대화)                                                                                                  |
| `<namespace>/dice/*.json`                    | 면마다 가중치가 있는 팩 주사위, 카드 덱, 굴림을 누가 듣는지, 결과의 문구. [주사위와 덱](08-game-modes.md#주사위와-덱)                                                                   |
| `<namespace>/games/*.json`                   | 몹을 말로 쓰는 보드 게임: 판, 말과 그 이동 방식, 결과에 따른 보상. [보드 게임](08-game-modes.md#보드-게임)                                                                              |
| `<namespace>/ranks/*.json`                   | 몹이 스폰될 때 뽑을 수 있는 무작위 단계: 추가 체력, 피해, 효과, 전리품, 이름표. [몹 등급](05-creatures-and-hazards.md#몹-등급)                                                          |
| `<namespace>/hearts/*.json`                  | 플레이어가 발전 과제, 다양한 식단, 팀 점수로 얻는 추가 체력. 플레이어와 함께 저장되며, 다시 잃는 방법도 있습니다. [최대 체력 보상](05-creatures-and-hazards.md#최대-체력-보상)          |
| `<namespace>/orders/*.json`                  | 엔티티 변형이 상자 앞의 플레이어를 위해 하는 일. [작업 지시](05-creatures-and-hazards.md#작업-지시)                                                                                     |
| `<namespace>/exposures/*.json`               | 지정한 블록 근처, 지정한 아이템을 지녔을 때, 지정한 차원, 생물 군계, 구조물, 동굴 지역, 높이에서 플레이어를 노출시키는 위험 요소. [노출](05-creatures-and-hazards.md#노출)              |
| `<namespace>/overrides/<target>/<name>.json` | 기존 블록, 아이템, 물약 유형의 속성을 그 자리에서 바꾸는 것. [속성 재정의](03-blocks-and-items-2.md#속성-재정의)                                                                        |
| `<namespace>/villages/*.json`                | 도시나 마을이 지을 수 있는 구획. [마을 구획](07-generating-the-world.md#마을-구획)                                                                                                      |
| `<namespace>/pathintersects/*.json`          | 마을 도로가 만나는 곳에 칠하는 디자인. [마을 도로](09-control-1.md#마을-도로)                                                                                                           |
| `<namespace>/structuremaps/*.json`           | 격자 위에서 하나의 큰 건물로 조합하는 템플릿. [구조물 맵](07-generating-the-world.md#구조물-맵)                                                                                         |
| `<namespace>/citymaps/*.json`                | 도시를 무작위로 만드는 대신 그것을 바탕으로 배치하는, 손으로 그린 거리 계획. [도시 배치 맵](07-generating-the-world.md#도시-배치-맵)                                                    |
| `<namespace>/portalframes/*.json`            | 플레이어가 짓고 점화할 수 있는 프레임. [포털 프레임](06-the-world.md#포털-프레임)                                                                                                       |
| `<namespace>/blastplaster/*.json`            | 폭발 뒤 Blast Plaster가 하는 일, 차원별. [Blast Plaster 연동](10-other-mods.md#blast-plaster-연동)                                                                                      |
| `<namespace>/structures/*.nbt`               | 묘목, `imprint`, 모드 재정의용 템플릿. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                                              |
| `<namespace>/recipes/*.json`                 | 추가하거나 교체하는 제작 레시피. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                                                    |
| `<namespace>/recipe_removals/*.json`         | 이름, 네임스페이스, 결과물로 삭제하는 레시피. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                                       |
| `<namespace>/recipe_swaps/*.json`            | 제작 및 제련 레시피에서 아이템 하나를 다른 아이템으로 바꿉니다. [레시피 교체](04-crafting-loot-and-trade.md#레시피-교체)                                                                |
| `<namespace>/zones/*.json`                   | 플레이어가 부수거나, 놓거나, 쓰거나, 열거나, 날 수 없는 고정된 구역입니다. [구역 규칙](08-game-modes.md#구역-규칙)                                                                      |
| `<namespace>/schedules/*.json`               | 타이머에 따라 한 번 또는 반복해서, 서버로서 실행되는 함수입니다. [예약 실행](05-creatures-and-hazards.md#예약-실행)                                                                     |
| `<namespace>/commands/*.json`                | 함수나 스크립트를 실행하는, 타입 있는 인자를 받는 나만의 슬래시 명령어입니다. [팩 명령어](11-reference.md#팩-명령어)                                                                    |
| `<namespace>/syncdata/*.json`                | 이름 붙은 값으로, 플레이어마다, 그리고 월드 전체에 대해 보관됩니다. 카드, 대화, 명령어, 스크립트가 값을 설정하고 표시합니다. [동기화 데이터](05-creatures-and-hazards.md#동기화-데이터) |
| `<namespace>/command_guards/*.json`          | 조건이 맞을 때까지 플레이어의 다른 명령어를 막습니다. [명령어 가드](11-reference.md#명령어-가드)                                                                                        |
| `<namespace>/scripts/events/*.json`          | 블록이 놓이거나 플레이어가 접속하는 등 게임 이벤트가 일어날 때 실행되는 스크립트입니다. [스크립팅](09-control-1.md#스크립팅)                                                            |
| `<namespace>/scripts/registries/*.json`      | 게임이 무언가를 등록하는 동안 실행되어 레지스트리에 객체를 추가하는 스크립트입니다. [레지스트리 스크립트](09-control-1.md#레지스트리-스크립트)                                          |
| `<namespace>/item_locks/*.json`              | 플레이어가 발전 과제를 달성할 때까지 해당 플레이어의 목록에서 숨기는 아이템. [아이템 잠금](04-crafting-loot-and-trade.md#아이템-잠금)                                                   |
| `<namespace>/weights/*.json`                 | 아이템 무게, 짐 한도와 무게 단계. [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게)                                                                                              |
| `<namespace>/recipe_locks/*.json`            | 플레이어가 발전 과제를 달성할 때까지 잠겨 있는 레시피. [레시피 잠금](04-crafting-loot-and-trade.md#레시피-잠금)                                                                         |
| `<namespace>/craft_rules/*.json`             | 지정한 제작 레시피가 무엇을 만들고 무엇을 남기는지, 그리고 누가 제작할 수 있는지. [제작 규칙](04-crafting-loot-and-trade.md#제작-규칙)                                                  |
| `<namespace>/for_each/*.json`                | 파일을 템플릿으로 삼아, 일치 항목마다 한 번씩 팩 파일을 쓰는 생성기. [생성기](04-crafting-loot-and-trade.md#생성기)                                                                     |
| `<namespace>/spawn_locks/*.json`             | 조건이 충족될 때까지 스폰되지 않는 몹. [스폰 잠금](05-creatures-and-hazards.md#스폰-잠금)                                                                                               |
| `<namespace>/spawn_swaps/*.json`             | 다른 것으로 스폰되는 몹과, 그 옆에 생기는 추가 복사본. [스폰 교체](05-creatures-and-hazards.md#스폰-교체)                                                                               |
| `<namespace>/hurt_rules/*.json`              | 다른 몹을 해치는 몹의 공격을 취소하거나 함수를 실행합니다. [피해 규칙](05-creatures-and-hazards.md#피해-규칙)                                                                           |
| `<namespace>/disabled/*.json`                | 사용에서 제외한 블록과 아이템. [비활성화된 블록과 아이템](04-crafting-loot-and-trade.md#비활성화된-블록과-아이템)                                                                       |
| `<namespace>/furnace/*.json`                 | 추가하거나 제거하는 화로 레시피. [화로 레시피와 연료](04-crafting-loot-and-trade.md#화로-레시피와-연료)                                                                                 |
| `<namespace>/tooltips/*.json`                | 추가 툴팁 줄. [툴팁](04-crafting-loot-and-trade.md#툴팁)                                                                                                                                |
| `<namespace>/fuels/*.json`                   | 연소 시간. [화로 레시피와 연료](04-crafting-loot-and-trade.md#화로-레시피와-연료)                                                                                                       |
| `<namespace>/brewing/*.json`                 | 양조기 레시피. [물약, 물약 유형, 양조](04-crafting-loot-and-trade.md#물약-물약-유형-양조)                                                                                               |
| `<namespace>/potions/*.json`                 | 물약 효과. [물약, 물약 유형, 양조](04-crafting-loot-and-trade.md#물약-물약-유형-양조)                                                                                                   |
| `<namespace>/potion_types/*.json`            | 그 효과로 만든 병에 담긴 물약. [물약, 물약 유형, 양조](04-crafting-loot-and-trade.md#물약-물약-유형-양조)                                                                               |
| `<namespace>/enchantments/*.json`            | 사용자 지정 마법. [마법 부여](04-crafting-loot-and-trade.md#마법-부여)                                                                                                                  |
| `<namespace>/villagers/*.json`               | 주민 직업. [주민과 거래](04-crafting-loot-and-trade.md#주민과-거래)                                                                                                                     |
| `<namespace>/trades/*.json`                  | 직업이 사고파는 것. [주민과 거래](04-crafting-loot-and-trade.md#주민과-거래)                                                                                                            |
| `<namespace>/loot_tables/*.json`             | 교체하는 전리품 테이블. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                                                             |
| `<namespace>/loot_injections/*.json`         | 이미 있는 테이블에 추가하는 풀. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                                                     |
| `<namespace>/loot_removals/*.json`           | 이미 있는 테이블에서 빼는 항목, 또는 테이블 전체를 비운 것. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                         |
| `<namespace>/block_drops/*.json`             | 팩이 소유하지 않은 블록에 추가하거나 대체하는 드롭. [블록 드롭](04-crafting-loot-and-trade.md#블록-드롭)                                                                                |
| `<namespace>/harvests/*.json`                | 우클릭으로 수확하고 다시 심는 작물. [우클릭 수확](04-crafting-loot-and-trade.md#우클릭-수확)                                                                                            |
| `<namespace>/veins/*.json`                   | 도구 하나로 한 번에 캐는 블록 그룹으로, 제한과 허기 비용을 정합니다. [광맥 채굴](04-crafting-loot-and-trade.md#광맥-채굴)                                                               |
| `<namespace>/carries/*.json`                 | 웅크린 플레이어가 들어 올렸다가 다시 내려놓는 블록과 몹. [들기](04-crafting-loot-and-trade.md#들기)                                                                                     |
| `<namespace>/breeding/*.json`                | 동물을 번식시키고 유인하는 음식. [번식 음식](05-creatures-and-hazards.md#번식-음식)                                                                                                     |
| `<namespace>/mob_drops/*.json`               | 이름이 지정된 몹의 드롭에서 빼거나 더하는 아이템. [몹 드롭](04-crafting-loot-and-trade.md#몹-드롭)                                                                                      |
| `<namespace>/player_loot/*.json`             | 플레이어가 죽을 때 굴리는 전리품 테이블. [플레이어 전리품](04-crafting-loot-and-trade.md#플레이어-전리품)                                                                               |
| `<namespace>/soulbound/*.json`               | 죽어도 플레이어가 계속 지니는 아이템. [영혼 귀속 아이템](04-crafting-loot-and-trade.md#영혼-귀속-아이템)                                                                                |
| `<namespace>/diets/*.json`                   | 같은 음식을 반복하면 덜 채우고 다양하게 먹으면 더 채우도록 만드는 규칙. [음식 다양성](04-crafting-loot-and-trade.md#음식-다양성)                                                        |
| `<namespace>/columns/*.json`                 | 플레이어가 부순 블록 위에 이어진 떨어지는 블록들을 함께 부숩니다. [떨어지는 기둥](04-crafting-loot-and-trade.md#떨어지는-기둥)                                                          |
| `<namespace>/leaf_decay/*.json`              | 변하는 블록 옆의 나뭇잎은 짧은 타이머로 소멸합니다. [나뭇잎 소멸](04-crafting-loot-and-trade.md#나뭇잎-소멸)                                                                            |
| `<namespace>/tree_growth/*.json`             | 바닐라와 다른 모드의 묘목이 나무를 몇 블록씩 나눠 키웁니다. [나무 성장 규칙](04-crafting-loot-and-trade.md#나무-성장-규칙)                                                              |
| `<namespace>/flower_spreads/*.json`          | 풀이나 다른 블록에 뼛가루를 쓸 때 주변에 추가로 놓이는 꽃. [꽃 퍼뜨리기](04-crafting-loot-and-trade.md#꽃-퍼뜨리기)                                                                     |
| `<namespace>/paired_doors/*.json`            | 문 옆에 경첩이 좌우 대칭인 이웃 문이 함께 열리고 닫힙니다. [짝 문](04-crafting-loot-and-trade.md#짝-문)                                                                                 |
| `<namespace>/piston_conversions/*.json`      | 피스톤이 밀면 다른 블록으로 바뀌는 블록입니다. [피스톤 변환](04-crafting-loot-and-trade.md#피스톤-변환)                                                                                 |
| `<namespace>/item_in_fluid/*.json`           | 유체에 잠기면 다른 아이템으로 바뀌는 떨어진 아이템입니다. [월드의 아이템 변환](04-crafting-loot-and-trade.md#월드의-아이템-변환)                                                        |
| `<namespace>/burn_conversions/*.json`        | 불에 타면 다른 아이템으로 바뀌는 떨어진 아이템입니다. [월드의 아이템 변환](04-crafting-loot-and-trade.md#월드의-아이템-변환)                                                            |
| `<namespace>/dispenser_behaviors/*.json`     | 디스펜서가 아이템을 어떻게 다룰지 정합니다. [디스펜서 동작](04-crafting-loot-and-trade.md#디스펜서-동작)                                                                                |
| `<namespace>/explosion_conversions/*.json`   | 폭발로 다른 것으로 바뀌는 블록과 떨어진 아이템입니다. [폭발 변환](04-crafting-loot-and-trade.md#폭발-변환)                                                                              |
| `<namespace>/wandering_traders/*.json`       | 떠돌이 상인의 거래를 추가하거나 제거합니다. [떠돌이 상인](04-crafting-loot-and-trade.md#떠돌이-상인)                                                                                    |
| `<namespace>/compostables/*.json`            | 퇴비통이 받는 아이템과 각 아이템이 퇴비통의 단계를 올릴 확률입니다. [퇴비](03-blocks-and-items-2.md#퇴비)                                                                               |
| `<namespace>/grass_seeds/*.json`             | 풀을 부술 때 떨어질 수 있는 씨앗입니다. [풀 씨앗](03-blocks-and-items-2.md#풀-씨앗)                                                                                                     |
| `<namespace>/advancements/*.json`            | 발전 과제. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                                                                          |
| `<namespace>/functions/*.mcfunction`         | 함수 파일. [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)                                                                                                          |
| `<namespace>/tags/<kind>/*.json`             | 태그, 게임 자체 형식. [재질, 탭, 소리, 태그](03-blocks-and-items-2.md#재질-탭-소리-태그)                                                                                                |
| `<namespace>/registry_remap/*.json`          | 옛 이름을 새 이름에 대응시킨 것. [레지스트리 이름 변경](02-how-packs-work.md#레지스트리-이름-변경)                                                                                      |

`assets/` 아래:

| 경로                                                                                            | 내용                                                                                                  |
| ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | 일반적인 에셋 폴더. [모델, 블록 상태, 텍스처](03-blocks-and-items-1.md#모델-블록-상태-텍스처)         |
| `<namespace>/langgates/<name>/`                                                                 | 조건이 성립하는 동안에만 불러오는 언어 항목. [언어 게이트](04-crafting-loot-and-trade.md#언어-게이트) |
| `<namespace>/sounds.json`                                                                       | 게임이 읽는 소리 색인이며, `data/` 아래 `sounds/` 정의와 짝을 이룹니다                                |
| `<namespace>/texts/*.txt`                                                                       | 월드 소개에서 쓰는 일반 텍스트 파일. [월드 소개](08-game-modes.md#월드-소개)                          |

**1.21.1**은 바닐라 데이터 폴더 이름을 단수형으로 씁니다: `loot_table/`, `recipe/`, `advancement/`, `function/`, `structure/`, `tags/item/`, `tags/block/`. 팩은 어느 철자를 써도 되며, 위의 복수형 이름은 단수형 짝으로 읽히므로 팩 하나로 두 빌드를 모두 지원합니다.

## 표 읽는 방법

*시작하기*

모든 파일은 표준 JSON입니다. 대표적인 월드젠 항목은 다음과 같습니다.

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

이 문서의 키 표는 키가 필수인지, 무엇을 담는지, 생략했을 때의 기본값이 무엇인지 설명합니다. 인식되지 않는 값은 로그에 기록되고 기본값으로 대체되며, 게임이 충돌하지는 않습니다. 전반에서 사용하는 값의 유형은 다음과 같습니다.

| 표에 적힌 값                                           | 작성하는 형식                                                                                                                                                          |
| ------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 정수                                                   | `8`                                                                                                                                                                    |
| 정수, 틱                                               | `100` (20틱 = 1초)                                                                                                                                                     |
| 정수 또는 범위                                         | `8`, 또는 그 사이에서 굴리려면 `{ "min": 4, "max": 12 }`                                                                                                               |
| 0~15, 1~100 등                                         | 그 범위 안의 정수                                                                                                                                                      |
| 소수                                                   | `0.5`                                                                                                                                                                  |
| 불리언                                                 | `true` 또는 `false`                                                                                                                                                    |
| 문자열                                                 | `"words in quotes"`                                                                                                                                                    |
| 블록 이름, 아이템 이름                                 | `"minecraft:stone"`. 블록 상태는 이름 옆에 `properties`를 붙인 형태입니다: `{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                           |
| `namespace:name`                                       | `"mypack:ruby_ore"`                                                                                                                                                    |
| 생물 군계 이름, 소리 이름, 탭 이름                     | 따옴표를 친 같은 `namespace:name` 형식                                                                                                                                 |
| 차원 id                                                | `"minecraft:overworld"`, `"minecraft:the_nether"`, `"minecraft:the_end"` 또는 팩 자체의 `"mypack:verdant"`. 1.12.2의 숫자 `0`, `-1`, `1`도 그 세 차원으로 받아들입니다 |
| 16진수 색                                              | 16진수 여섯 자리 `"A0C8FF"`, `#`는 생략 가능                                                                                                                           |
| 텍스처 경로                                            | `"mypack:block/ruby_ore"`                                                                                                                                              |
| 정수 목록                                              | `[4, 12]`                                                                                                                                                              |
| 블록 이름 목록                                         | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                            |
| 생물 군계 이름 목록                                    | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                                   |
| 생물 군계 유형 목록                                    | `["mountain", "forest"]`, [값 목록](11-reference.md#값-목록)에 나열된 유형 단어이며 각각 생물 군계 태그 하나를 뜻합니다                                                |
| 모드 id 또는 팩 네임스페이스 목록                      | `["quark", "mypack"]`                                                                                                                                                  |
| 객체 목록                                              | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, 키는 해당 객체 자신의 표를 따릅니다                                                                            |
| 객체                                                   | `{ "type": "cluster" }`, 키는 해당 객체 자신의 표를 따릅니다                                                                                                           |
| 역할에서 생물 군계로, 변형 이름에서 변형으로 가는 객체 | 키는 앞의 것, 값은 뒤의 것입니다: `{ "ocean": "mypack:ruby_ocean" }`                                                                                                   |

대부분의 정의는 `requires`도 받습니다. 존재해야 하는 모드 id 또는 팩 네임스페이스의 목록이며, 없으면 파일을 건너뜁니다.

## 단 하나의 규칙

*시작하기*

jar를 열고 바꾸려는 파일을 찾은 다음, 그 경로를 `assets`나 `data`부터 복사하세요:

```
assets/minecraft/textures/block/iron_ore.png                 (Minecraft jar 안)
rdploader/assets/minecraft/textures/block/iron_ore.png       (재정의 파일)

data/minecraft/loot_tables/blocks/iron_ore.json              (Minecraft jar 안)
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    (재정의 파일)
```

`assets`나 `data` 뒤의 경로는 항상 jar 안의 경로와 똑같습니다. 이름을 바꾸거나 옮기는 것은 없습니다.

## 팩 정리하기

*시작하기*

낱개 파일은 `rdploader/assets/<namespace>/`와 `rdploader/data/<namespace>/` 아래에서 동작합니다. zip으로 묶어도 됩니다. `rdploader` 안의 폴더는 팩으로 취급되지 않고 로그에 경고를 남기고 건너뛰므로, 넣기 전에 팩을 zip으로 묶으세요. 압축할 때는 폴더가 아니라 그 안의 내용을 선택해 압축하세요. 최상위가 `assets`나 `data`를 감싼 폴더 하나인 zip은 건너뛰며, 로그에 그렇게 남습니다.

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**엉뚱한 폴더에 있는 팩.** 시작할 때 `rdploader`를 읽기 전에 RDPL은 게임의 `resourcepacks` 폴더와 모든 월드의 `datapacks` 폴더(전용 서버에서는 `level-name`이 가리키는 월드)를 훑어, 발견한 모든 RDPL 팩 zip을 `rdploader`로 옮깁니다. RDPL 정의 파일이 들어 있으면 RDPL 팩으로 판단하며, 예를 들어 `data/<namespace>/blocks/`가 있거나, 1.12.2 팩이라면 `assets/<namespace>/blocks/`가 있는 경우입니다. 일반 리소스 팩이나 데이터 팩은 그 자리에 남습니다. 이름이 이미 `rdploader`에 있는 zip은 그대로 두며 폴더 형태의 RDPL 팩도 마찬가지이고, 둘 다 경고를 남깁니다. 이동은 모두 `logs/rdpl.log`에 기록됩니다. 게임은 옮겨진 팩을 리소스 팩 목록이나 월드의 데이터 팩에서 알아서 빼고, 그 뒤로 RDPL이 `rdploader`에서 로드합니다.

**우선순위.** 두 팩에 같은 파일이 있으면 이름 앞에 `RDPL`과 숫자를 붙이세요. 숫자가 클수록 나중에 불러와져 우선합니다.

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

대소문자는 구분하지 않으며, 숫자 뒤의 공백, 대시, 밑줄은 있어도 없어도 됩니다. 접두사는 표시 이름에서 숨겨집니다. 접두사가 없는 팩은 가장 먼저 불러와지고 번호가 붙은 팩에 밀립니다. 우선순위는 월드젠 항목의 순서도 정하므로, 한 팩이 놓은 블록을 다른 팩이 대체할 때 중요합니다.

**한 팩 안에서.** 네임스페이스는 알파벳순으로 불러오며, 각 네임스페이스 안에서는 버전 폴더의 파일을 먼저, 그다음 팩의 나머지 부분의 파일을, 마지막으로 RDPL이 다른 게임 버전용 팩에서 변환한 파일을 각각 경로순으로 불러옵니다. 두 파일이 같은 경로를 가질 수는 없으므로 대부분의 콘텐츠는 한 팩 안에서 충돌할 수 없습니다. 파일 안에서 이름을 붙이는 항목은 충돌할 수 있습니다. 팀과 점수 목표는 처음 정의를 유지하고 오류를 기록하며, 주사위, 덱, 게임 규칙, 수확 규칙, Blast Plaster 설정, 레지스트리 이름 변경은 마지막 정의를 유지합니다. 게임은 경로만으로 이름이 정해지므로, 두 네임스페이스에 같은 경로가 있으면 처음 것이 유지됩니다.

**팩을 비활성화하려면** 이름 끝에 `.disabled`를 붙이세요.

**zip 하나로 모든 버전을.** zip은 지원하는 Minecraft 버전마다 `versions/<version>/` 폴더를 둘 수 있습니다: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/`, 그리고 26.x에서는 실행 중인 정확한 버전인 `versions/26.1.2/`, `versions/26.2/`, `versions/26.3/` 또는 `versions/26.4.1/`. 각 폴더는 그 버전용 팩의 루트와 같은 구조이며 `pack.mcmeta`도 포함합니다. 실행 중인 버전의 폴더에 있는 파일은, 그 파일이 대신하는 루트 파일 대신 이 버전이 읽는 경로에서 읽힙니다. 예를 들어 1.20.1에서는 1.12.2 루트의 `assets/mypack/blocks/ruby_ore.json`이 `versions/1.20.1/data/mypack/blocks/ruby_ore.json`으로 대체되고, `assets/mypack/textures/blocks/ruby_ore.png`는 `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`로 대체됩니다. 1.21.1과 26.x에서는 바닐라 데이터 폴더가 단수형 이름을 쓰므로, 루트의 `recipes/` 파일은 `recipe/` 아래의 파일로 대체됩니다. 루트는 모든 버전이 공유하며, 다른 버전의 폴더는 절대 읽히지 않습니다. 실행 중인 버전의 폴더가 변환이 써 넣은 것이든 팩 작성자가 넣은 것이든 일단 있으면, 루트는 더 이상 변환되지 않습니다. 사운드처럼 이 버전이 그대로 읽는 루트 파일은 계속 로드되고, 다른 버전용으로 작성되어 옮기거나 다시 써야 하는 루트 파일은 모두 건너뛰므로, 그것을 대신할 파일은 버전 폴더에 넣어야 합니다. 모든 버전이 똑같이 읽는 것은 루트에 두고 다른 것만 버전 폴더에 넣으면, zip 하나가 네 버전 모두에서 로드됩니다.

**팩은 버전 사이에서 변환됩니다.** 다른 라인용으로 작성된 팩을 로드하면 처음 한 번 같은 방식으로 변환하며, 바뀐 내용은 위에서 설명한 대로 팩 자체의 `versions/<version>/` 폴더에 기록됩니다. 이는 로드할 때 자동으로 일어나고 `/rdpl reload`나 `/rdplserver reload`가 일으키는 로드도 포함하며, 별도 명령어는 없습니다. 모든 버전 쌍이 양방향으로 변환되므로 1.12.2, 1.20.1, 1.21.1, 26.x 팩은 서로 어느 쪽에서든 로드됩니다. 26.3 팩도 모든 라인에서 로드되며 구버전에서는 26.2 형식으로 읽히고, 구버전 팩은 26.3에서도 로드됩니다. 26.4.1 팩도 모든 라인에서 로드되며 구버전에서는 26.3 형식으로 읽히고, 구버전 팩은 26.4.1에서도 로드됩니다. 한쪽에는 있고 다른 쪽에서는 담을 수 없는 것은 버려지며, 버려진 항목은 로그에 하나씩 이름이 남습니다. 26.3에서 내려갈 때는 그 밖에도 디버그 밀도 함수, 팩 자체의 대수층 exclusion과 surface level, 26.2에 없는 명령어가 버려지고, 26.3으로 올라갈 때는 스폰 대상의 `depth`와 `offset`, 노이즈 라우터의 광맥 키가 버려지고, 26.4.1에서 내려갈 때는 그 밖에도 엔티티 조건의 `saddle` 검사, 나무 줄기 너비, dispense behavior 컴포넌트가 버려지며, 26.4.1로 올라갈 때는 유체의 온도와 밀도 크기가 버려집니다. 전체 목록은 [이어지지 않은 키](11-reference.md#이어지지-않은-키)에 있습니다.

zip 루트의 `pack.mcmeta`는 있으면 좋지만 필수는 아닙니다. 모드가 모든 팩을 게임이 기대하는 팩 형식으로 자기 항목 하나 아래에 보여 주므로, 팩이 형식 번호 때문에 낡을 일이 없습니다. 그 옆에 `pack.png`를 두면 폴더 항목에 아이콘이 생기며, 없으면 항목에 RDPL 아이콘이 표시됩니다.

### 괄호로 묶은 폴더

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

괄호로 묶은 폴더는 ID를 바꾸지 않고 파일의 정렬 순서만 정합니다. `assets/` 또는 `data/` 아래, 네임스페이스 위에 있는 모든 경로에서 ID나 검색 경로에서 빠집니다.

| 경우                            | 결과                                                                                                                                                                                                       |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                        | 경로에서 빠짐                                                                                                                                                                                              |
| `(ores`, `a(b)`, `()`, `(a)(b)` | 경로에 그대로 남는 일반 폴더이며, 로그에 경고가 한 번 남음. 괄호를 허용하지 않는 ID에서는 파일이 무시됨                                                                                                    |
| `(ruby).json`이라는 파일        | 폴더만 대상이므로 이름은 그대로 남음                                                                                                                                                                       |
| 같은 경로에 들어가는 두 파일    | 로그에 오류가 남고 첫 번째 파일이 유지됨. 파일은 적힌 경로 순으로 정렬되며, `(`은 숫자, 글자, `_`, `-`, `.`보다 앞에 오므로 `blocks/(ores)/x.json`이 `blocks/x.json`보다 우선하고 `(a)`가 `(b)`보다 우선함 |
| `pack_format`이 없는 팩         | 형식은 폴더 이름에서 읽으므로, 형식을 나타내는 폴더는 괄호 밖에 둘 것                                                                                                                                      |

## 리소스 팩: 우선 적용되는 쪽

*시작하기*

기본적으로 RDPL 파일은 플레이어가 선택한 리소스 팩보다 위에 있어서 리소스 팩이 이를 재정의할 수 없습니다. `RDPL` 접두사 뒤에 `O` 또는 `N`을 붙이면 팩마다 정할 수 있습니다.

```
rdploader/RDPLO Branding        항상 우선하며 리소스 팩이 건드릴 수 없음
rdploader/RDPLN BaseTextures    리소스 팩이 재정의할 수 있음
rdploader/RDPL1O Seasonal       우선순위와 재정의를 함께 지정
```

글자가 없는 팩은 `overrideResourcePacks` 설정 옵션을 따릅니다. `/rdpl list`는 재정의하는 팩을 표시합니다. 글자는 접두사의 끝에 와야 하며(뒤에는 공백, 대시, 밑줄이 오거나 아무것도 없어야 함), 따라서 `RDPLOverhaul`은 `O` 플래그가 아니라 `Overhaul`이라는 이름의 팩입니다.

같은 계층이 데이터 팩에도 적용됩니다. `N`이 붙은 팩은 월드가 자체 `datapacks` 폴더에 가진 데이터 팩보다 아래에 놓이고, `O`가 붙은 팩은 그 위에 놓입니다.

### 팩 목록

`assets/<namespace>/packlist/` 아래의 파일은 게임의 리소스 팩 목록이 클라이언트 리소스 팩을 어떻게 다룰지 정합니다. RDPL 자체 팩을 포함한 모든 클라이언트 리소스 팩이 대상입니다. 파일이 없으면 목록은 예전과 똑같이 동작합니다.

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

팩은 ID로 지정합니다. `resourcepacks`의 파일 이름(`file/`은 있어도 되고 없어도 됨)을 쓰고, RDPL 자체 팩은 `RDPL`과 `RDPL (overriding)`, 게임 자체 팩은 `vanilla`입니다. 팩은 팩 순서대로 병합되므로, 뒤에 오는 팩이 키와 ID마다 우선합니다. 뒤에 오는 `defaultPacks`는 앞의 것을 통째로 대체합니다. 변경 사항은 다음 게임 시작 때 적용됩니다.

| 파일 키          | 타입 | 기본값    | 역할                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------- | ---- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `defaultPacks`   | 목록 | 비어 있음 | 아무것도 선택되지 않은 상태로 게임을 처음 시작할 때 켜지는 팩. RDPL은 `rdploader/config/packlist.seen`에 확인했음을 기록합니다.                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `reloadFailures` | 숫자 | 0         | 한 세션에서 리소스 재로드가 이 횟수만큼 실패하면, 선택이 비는 대신 `defaultPacks`가 됩니다. 0이면 게임의 동작을 그대로 유지합니다. 26.1.2에서는 코어 셰이더 컴파일에 실패하는 팩이 있으면, 대체 동작이 실행되기도 전에 시작 시 클라이언트가 충돌합니다. 이는 26.2에서 수정된 바닐라 버그입니다. 화면에서 그런 팩을 선택하면 모든 버전에서 복구됩니다. 실패한 재로드 뒤에 남겨진 팩도 실패하면, 팩을 켜 두는 규칙은 그 세션 동안 멈추고, 게임은 손상된 팩 없이 타이틀 화면에서 종료됩니다. 팩이 필수로 남아 있는 동안에는 재로드 실패가 재시작할 때마다 반복됩니다. |
| `packs`          | 객체 | 비어 있음 | 팩 ID별 설정. 아래에서 설명합니다.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

| 팩 키           | 타입                | 기본값  | 역할                                                                                                                                                                                             |
| --------------- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `title`         | 텍스트 또는 언어 키 | -       | 목록에 표시되는 이름을 바꿉니다.                                                                                                                                                                 |
| `description`   | 텍스트 또는 언어 키 | -       | 목록에 표시되는 설명을 바꿉니다.                                                                                                                                                                 |
| `compatible`    | true 또는 false     | `false` | `true`이면 호환되지 않는다는 경고를 띄우지 않고, 게임이 형식을 이유로 팩을 선택에서 빼지 않습니다. `false`이면 호환되지 않는다는 경고가 뜨며, 게임이 형식을 이유로 팩을 선택에서 뺄 수 있습니다. |
| `hidden`        | true 또는 false     | `false` | `true`이면 팩은 켜진 상태로 유지되며 목록에 나타나지 않습니다. 이 설정은 팩을 필수로도 만듭니다. `false`이면 팩이 목록에 나타나고 켜거나 끌 수 있습니다.                                         |
| `required`      | true 또는 false     | `false` | `true`이면 팩이 항상 켜져 있으며 끌 수 없습니다. `false`이면 팩을 켜거나 끌 수 있습니다.                                                                                                         |
| `position`      | `top` 또는 `bottom` | -       | 켤 때 팩이 놓이는 위치. `fixedPosition`과 함께 쓰면 그 위치에 고정됩니다.                                                                                                                        |
| `fixedPosition` | true 또는 false     | `false` | `true`이면 팩을 옮기거나 건너뛸 수 없습니다. 게임은 고정된 팩을 저장하지 않으므로 이 설정은 팩을 필수로도 만듭니다. `false`이면 팩을 다른 팩처럼 옮기고 건너뛸 수 있습니다.                      |

RDPL 자체 팩과 게임 자체 팩은 항상 켜져 있으며, `required: false`로도 끌 수 없습니다. 1.12.2에서 `vanilla`는 `title`, `description`, `hidden`만 받습니다. 게임 자체 팩은 그곳에서 목록에서 고를 수 있는 항목이 아니기 때문입니다. RDPL 자체 팩의 위치는 `N`과 `O` 단계만으로 정해지므로, `RDPL` 또는 `RDPL (overriding)`의 `position`은 아무 일도 하지 않으며 오류로 기록됩니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](00-resource-data-pack-loader.md) · [다음 →](02-how-packs-work.md)
