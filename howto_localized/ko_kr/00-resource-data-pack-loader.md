[목차](../../HOWTO.md#한국어) · [다음 →](01-getting-started.md)

# Resource Data Pack Loader

**하나의 폴더로 Minecraft나 모드가 제공하는 모든 것을 재정의하고, JSON으로 새로운 콘텐츠를 정의하며, 클라이언트와 서버를 가리지 않고 모든 월드에서 생성되는 내용을 제어합니다. 플레이어가 따로 켜야 하는 것은 없습니다.**

동작하는 예시 14개입니다. 아무거나 그대로 `rdploader`에 넣고 각 파일이 어떻게 쓰였는지 살펴보세요.

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip)은 로더가 읽는 거의 모든 종류의 파일을 사용합니다: 블록, 아이템, 유체, 크리에이티브 탭, 생물 군계, 월드 템플릿, 게이트 뒤의 차원, 월드젠, 물약과 그 양조, 주민과 거래, 레시피, 전리품, 바닐라 재정의, 소리, 발전 과제, 함수. readme에 게임에서 확인할 내용이 적혀 있습니다.
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip)은 오버월드를 텅 빈 공허로 만들고 높이 구간마다 모양 하나씩 월드젠을 허공에 띄워, 각각을 따로 보기 쉽게 했습니다.
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip)은 평범한 오버월드에 광맥 패턴(일반, 줄무늬, 관 모양)마다 하나씩 광맥 셋을 넣으며, 각각 풍부, 보통, 빈약 등급이 있고 그 위 지표에 탐사 단서가 되는 표식 블록이 몇 개 놓입니다.
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip)은 같은 세 광맥 패턴을 텅 빈 공허에 띄워, 각 모양을 통째로 볼 수 있습니다.
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip)은 오버월드 바닥을 -320으로 낮춰 바닐라 바닥 아래에 256블록 분량의 생성된 월드가 놓이게 합니다. 심층암 혼합, 심층암에서 서서히 사라지는 안산암, 맨 아래까지 이어지는 게임 자체의 노이즈 동굴, 각자 장식과 분위기를 가진 내려갈 수 있는 동굴 지역 셋이 들어 있습니다.
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip)은 칸 세 개부터 허용되는 최대 크기까지 모든 크기의 인벤토리를 가진 블록과 들고 다니는 아이템을 추가합니다. 전리품 테이블, 바닐라 시트에서 색조를 바꾼 상자 모델, 픽셀 맵으로 그린 모든 텍스처, Curios에서 착용할 수 있는 주머니와 배낭이 들어 있습니다.
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip)은 도시 구역을 끝에서 끝까지 깔아 놓은 슈퍼플랫 월드를 만듭니다. 구획 천 개까지 키우고 원점에 고정했으며, 콘크리트 거리와 그 아래의 하수도, 그 아래 지하철 두 노선, 도시를 가로지르는 철도, 최대 123블록 높이의 골조 건물이 있습니다.
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip)은 같은 도시에서 월드를 512까지 높이고 구름을 384까지 올린 것으로, 가로수와 너비 16, 32, 64의 구획에 선 최대 251블록 높이의 골조 탑이 있습니다. 이 도시에는 끝이 없습니다. 월드의 모든 구역이 저마다 하나의 도시이므로 어디로 가든 거리가 이어집니다.
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip)은 같은 도시를 무작위로 만들지 않고 도시 배치 맵에서 그려 냅니다. 한 칸이 48블록인 문자 격자 하나와, 거리, 광장, 골목, 가중치가 붙은 건물 선택지를 이름으로 지정한 팔레트로, 블록 배치도를 손으로 직접 짭니다.
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip)은 영구적인 밤의 기반암 경기장에서 네 진영을 맞붙입니다. 각 진영은 몹이 스폰될 때 합류하는 바닐라 스코어보드 팀이며, 다른 진영의 몹을 죽일 때마다 점수를 얻고, 2분이 지나면 카드와 함께 라운드가 끝나며, 세 라운드가 한 경기입니다.
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip)은 게임의 마을 하나를 둘러싼 평지 월드를 만들고 접속하면 플레이어에게 흉조를 줍니다. 바닐라 일리저, 마녀, 팩 자체의 약탈자, 습격 대장, 도끼 투척병, 파괴수로 이루어진 다섯 웨이브, 픽셀 맵 아이콘이 있는 팩 자체 효과로서의 흉조와 마을의 영웅, 팩 자체의 종 블록, 흉조를 다시 얻게 하는 음료, 습격을 끝내는 함수가 들어 있습니다.
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip)은 평지 월드를 게임장으로 바꿉니다. 가중치가 있는 팩 주사위, 스스로 다시 섞이는 몹 덱과 섞기 전에는 비어 있는 운세 덱, 우클릭으로 2d6을 굴리는 주사위 컵, 하우스를 상대로 턴마다 진행하며 비기면 동점 결정 뽑기로 승부를 가르는 주사위 대결, 몹을 말로 쓰며 컴퓨터와 두는 체스와 체커가 있습니다.
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip)은 소개를 닫으면 작업장을 스스로 짓고 주민 일꾼을 모든 종류의 작업 지시에 투입합니다. 곡괭이에 따라 작업 범위가 넓어지는 광부, 베어 낸 것을 간직하는 벌목꾼, 밀을 일정량 비축해 두는 농부, 조약돌을 나르는 운반꾼이 있으며, 각각 표지판, 도구, 고용, 비축 상자로 시작합니다.
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip)은 작은 사당에서 모든 스크립트 형태를 보여 줍니다. 여섯 이벤트 모두의 인라인 스크립트와 파일 스크립트가 든 이벤트 항목, 각 필터, `every`, 스크립트가 취소하는 이벤트, 사용할 때 스크립트를 실행하는 아이템 두 개, 그리고 `rdpl`이 닿는 것 대부분을 다룹니다. 저장된 데이터와 단계부터 점수, 카드, 구조물까지입니다.

이 문서는 1.20.1과 1.21.1 빌드용입니다. 두 빌드는 같은 팩을 읽으며, 둘이 다른 몇 곳은 **1.20.1**과 **1.21.1**로 표시했습니다.

---

## 목차

**시작하기**
- [개요](01-getting-started.md#개요)
- [파일 위치](01-getting-started.md#파일-위치)
- [표 읽는 방법](01-getting-started.md#표-읽는-방법)
- [단 하나의 규칙](01-getting-started.md#단-하나의-규칙)
- [팩 정리하기](01-getting-started.md#팩-정리하기)
  - [괄호로 묶은 폴더](01-getting-started.md#괄호로-묶은-폴더)
- [리소스 팩: 우선 적용되는 쪽](01-getting-started.md#리소스-팩-우선-적용되는-쪽)
  - [팩 목록](01-getting-started.md#팩-목록)

**팩의 작동 방식**
- [정의의 작동 방식](02-how-packs-work.md#정의의-작동-방식)
- [재정의할 수 있는 항목](02-how-packs-work.md#재정의할-수-있는-항목)
- [서버 측 팩](02-how-packs-work.md#서버-측-팩)
- [레지스트리 이름 변경](02-how-packs-work.md#레지스트리-이름-변경)
- [Mod API](02-how-packs-work.md#mod-api)
- [1.12.2용으로 작성된 팩](02-how-packs-work.md#1122용으로-작성된-팩)

**블록과 아이템**
- [블록](03-blocks-and-items-1.md#블록)
- [키 큰 식물](03-blocks-and-items-1.md#키-큰-식물)
- [컨테이너](03-blocks-and-items-1.md#컨테이너)
- [Curios 슬롯 종류](03-blocks-and-items-1.md#curios-슬롯-종류)
- [종](03-blocks-and-items-1.md#종)
- [포트웨이](03-blocks-and-items-1.md#포트웨이)
- [모델, 블록 상태, 텍스처](03-blocks-and-items-1.md#모델-블록-상태-텍스처)
- [바닐라가 블록을 제대로 처리하게 하기](03-blocks-and-items-1.md#바닐라가-블록을-제대로-처리하게-하기)
- [아이템](03-blocks-and-items-1.md#아이템)
  - [파생 아이템](03-blocks-and-items-1.md#파생-아이템)
- [폭죽](03-blocks-and-items-1.md#폭죽)
- [유체](03-blocks-and-items-2.md#유체)
- [재질, 탭, 소리, 태그](03-blocks-and-items-2.md#재질-탭-소리-태그)
- [속성 재정의](03-blocks-and-items-2.md#속성-재정의)
- [경도 그룹](03-blocks-and-items-2.md#경도-그룹)
- [퇴비](03-blocks-and-items-2.md#퇴비)
- [풀 씨앗](03-blocks-and-items-2.md#풀-씨앗)

**제작, 전리품, 거래**
- [비활성화된 블록과 아이템](04-crafting-loot-and-trade.md#비활성화된-블록과-아이템)
- [아이템 잠금](04-crafting-loot-and-trade.md#아이템-잠금)
- [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게)
- [화로 레시피와 연료](04-crafting-loot-and-trade.md#화로-레시피와-연료)
- [레시피 제거](04-crafting-loot-and-trade.md#레시피-제거)
- [레시피 교체](04-crafting-loot-and-trade.md#레시피-교체)
- [레시피 잠금](04-crafting-loot-and-trade.md#레시피-잠금)
- [제작 규칙](04-crafting-loot-and-trade.md#제작-규칙)
- [생성기](04-crafting-loot-and-trade.md#생성기)
- [툴팁](04-crafting-loot-and-trade.md#툴팁)
- [조건부 언어 항목](04-crafting-loot-and-trade.md#조건부-언어-항목)
- [물약, 물약 유형, 양조](04-crafting-loot-and-trade.md#물약-물약-유형-양조)
- [마법 부여](04-crafting-loot-and-trade.md#마법-부여)
- [모루 작업](04-crafting-loot-and-trade.md#모루-작업)
- [접사와 소켓](04-crafting-loot-and-trade.md#접사와-소켓)
- [마법 부여대](04-crafting-loot-and-trade.md#마법-부여대)
- [수면](04-crafting-loot-and-trade.md#수면)
- [블록 드롭](04-crafting-loot-and-trade.md#블록-드롭)
- [우클릭 수확](04-crafting-loot-and-trade.md#우클릭-수확)
- [광맥 채굴](04-crafting-loot-and-trade.md#광맥-채굴)
- [떨어지는 기둥](04-crafting-loot-and-trade.md#떨어지는-기둥)
- [나뭇잎 소멸](04-crafting-loot-and-trade.md#나뭇잎-소멸)
- [나무 성장 규칙](04-crafting-loot-and-trade.md#나무-성장-규칙)
- [꽃 퍼뜨리기](04-crafting-loot-and-trade.md#꽃-퍼뜨리기)
- [들기](04-crafting-loot-and-trade.md#들기)
- [짝 문](04-crafting-loot-and-trade.md#짝-문)
- [피스톤 변환](04-crafting-loot-and-trade.md#피스톤-변환)
- [월드의 아이템 변환](04-crafting-loot-and-trade.md#월드의-아이템-변환)
- [디스펜서 동작](04-crafting-loot-and-trade.md#디스펜서-동작)
- [폭발 변환](04-crafting-loot-and-trade.md#폭발-변환)
- [전리품 주입](04-crafting-loot-and-trade.md#전리품-주입)
- [전리품 제거](04-crafting-loot-and-trade.md#전리품-제거)
- [RDPL이 추가하는 전리품 함수와 조건](04-crafting-loot-and-trade.md#rdpl이-추가하는-전리품-함수와-조건)
- [번식 음식](04-crafting-loot-and-trade.md#번식-음식)
- [몹 드롭](04-crafting-loot-and-trade.md#몹-드롭)
- [플레이어 전리품](04-crafting-loot-and-trade.md#플레이어-전리품)
- [영혼 귀속 아이템](04-crafting-loot-and-trade.md#영혼-귀속-아이템)
- [음식 다양성](04-crafting-loot-and-trade.md#음식-다양성)
- [주민과 거래](04-crafting-loot-and-trade.md#주민과-거래)
- [떠돌이 상인](04-crafting-loot-and-trade.md#떠돌이-상인)

**생물과 위험 요소**
- [엔티티 변형](05-creatures-and-hazards.md#엔티티-변형)
  - [Ad Astra 로켓](05-creatures-and-hazards.md#ad-astra-로켓)
- [기존 몹 바꾸기](05-creatures-and-hazards.md#기존-몹-바꾸기)
- [엔티티 종류](05-creatures-and-hazards.md#엔티티-종류)
- [몹 등급](05-creatures-and-hazards.md#몹-등급)
- [최대 체력 보상](05-creatures-and-hazards.md#최대-체력-보상)
- [작업 지시](05-creatures-and-hazards.md#작업-지시)
- [노출](05-creatures-and-hazards.md#노출)

**월드**
- [월드 템플릿](06-the-world-1.md#월드-템플릿)
- [게임 규칙](06-the-world-1.md#게임-규칙)
- [생물 군계](06-the-world-1.md#생물-군계)
- [차원](06-the-world-1.md#차원)
  - [Ad Astra 행성](06-the-world-1.md#ad-astra-행성)
  - [Ad Astra 항성계](06-the-world-1.md#ad-astra-항성계)
  - [지도 키 (Ad Astra)](06-the-world-1.md#지도-키-ad-astra)
  - [Ad Astra 우주 정거장](06-the-world-1.md#ad-astra-우주-정거장)
- [포털과 게이트](06-the-world-1.md#포털과-게이트)
- [깊은 월드](06-the-world-1.md#깊은-월드)
- [하늘 땅](06-the-world-1.md#하늘-땅)
- [동굴 지역](06-the-world-2.md#동굴-지역)

**월드 생성**
- [월드젠 항목](07-generating-the-world.md#월드젠-항목)
- [모양](07-generating-the-world.md#모양)
- [퍼짐](07-generating-the-world.md#퍼짐)
- [구조물 맵](07-generating-the-world.md#구조물-맵)
- [구조물 리스폰](07-generating-the-world.md#구조물-리스폰)
- [절차적 던전](07-generating-the-world.md#절차적-던전)
- [마을 구획](07-generating-the-world.md#마을-구획)
- [도시 배치 맵](07-generating-the-world.md#도시-배치-맵)
- [연속 도시](07-generating-the-world.md#연속-도시)
- [Retrogen](07-generating-the-world.md#retrogen)
- [사전 생성](07-generating-the-world.md#사전-생성)

**게임 모드**
- [월드 소개](08-game-modes.md#월드-소개)
- [팀](08-game-modes.md#팀)
- [점수 계산](08-game-modes.md#점수-계산)
- [습격](08-game-modes.md#습격)
- [카드](08-game-modes.md#카드)
- [대화](08-game-modes.md#대화)
- [주사위와 덱](08-game-modes.md#주사위와-덱)
- [보드 게임](08-game-modes.md#보드-게임)

**제어**
- [스크립팅](09-control-1.md#스크립팅)
- [제어 계층](09-control-1.md#제어-계층)
- [그룹별 역할](09-control-1.md#그룹별-역할)

**다른 모드**
- [Blast Plaster 연동](10-other-mods.md#blast-plaster-연동)
- [레시피 뷰어 파일](10-other-mods.md#레시피-뷰어-파일)

**참조**
- [값 목록](11-reference.md#값-목록)
- [키 바인드, HUD, 클라이언트 이벤트 키](11-reference.md#키-바인드-hud-클라이언트-이벤트-키)
- [폴더 목록](11-reference.md#폴더-목록)
- [명령어](11-reference.md#명령어)
- [알아 두면 좋은 점](11-reference.md#알아-두면-좋은-점)
- [작동하지 않을 때](11-reference.md#작동하지-않을-때)
- [추가: 바닐라 조정](11-reference.md#추가-바닐라-조정)
- [이어지지 않은 키](11-reference.md#이어지지-않은-키)

---

[목차](../../HOWTO.md#한국어) · [다음 →](01-getting-started.md)
