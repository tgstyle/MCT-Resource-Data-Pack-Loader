[목차](../../HOWTO.md#한국어) · [다음 →](01-getting-started.md)

# Resource Data Pack Loader

**하나의 폴더로 Minecraft나 모드가 제공하는 모든 것을 재정의하고, JSON으로 새로운 콘텐츠를 정의하며, 클라이언트와 서버를 가리지 않고 모든 월드에서 생성되는 내용을 제어합니다. 플레이어가 따로 켜야 하는 것은 없습니다.**

동작하는 예시 15개입니다. 아무거나 `rdploader`에 그대로 넣고 각 파일이 어떻게 작성되었는지 살펴보세요.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip)은 블록, 아이템, 생물 군계, 차원, 월드 템플릿, 모든 월드젠 모양까지 대부분의 기능을 다룹니다.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip)은 오버월드를 텅 빈 공허로 만들고 높이 구간마다 모양 하나씩을 공중에 띄워, 각각을 따로 쉽게 볼 수 있게 합니다.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip)은 일반 오버월드에 광맥 세 개를 넣습니다. 광맥 패턴(단순형, 줄무늬형, 관형)마다 하나씩이며, 각각 풍부, 보통, 빈약 등급이 있고 그 위 지표에는 탐사 단서가 되는 표식 블록이 몇 개 놓입니다.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip)은 같은 광맥 패턴 세 가지를 빈 공허에 띄워, 각 모양을 통째로 볼 수 있게 합니다.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip)은 오버월드를 Rubic 월드로 만들어 바닐라 월드 아래로 256블록, 위로 128블록의 생성된 월드를 더합니다. 깊은 돌이 섞이는 구간, 최신 노이즈 동굴, 협곡, 줄무늬 광맥, 내려가며 지나는 동굴 지역 세 곳, 그리고 같은 노이즈로 깎아 낸 머리 위의 떠다니는 섬이 들어 있습니다.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip)은 인벤토리를 가진 블록과 들고 다니는 아이템을 추가합니다. 슬롯 세 개부터 허용되는 최대 크기까지 모든 크기가 있으며, 전리품 테이블, 바닐라 시트에서 색을 입혀 만든 상자 모델, 픽셀 맵으로 그린 모든 텍스처, Baubles에서 착용할 수 있는 주머니 두 개가 포함됩니다.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip)은 슈퍼플랫 월드에 일부러 거대하게 만든 마을 하나를 둡니다. 구획 천 개까지 키워 원점에 고정했으며, 거리는 콘크리트 도로, 인도, 점선 중앙선, 가로등으로 꾸미고, 거리 아래에는 하수도가, 그 아래에는 역이 있는 지하철 두 노선이, 마을을 가로지르는 철도가 있습니다. 건물은 바닐라 집 대신 네 가지 크기와 세 가지 외관의 구조물 맵으로 구성합니다.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip)은 천장이 512이고 구름이 384로 올라간 Rubic 월드에 같은 도시를 만든 것입니다. 탑이 거리 위로 256블록 솟고, 구역마다 블록 깊이 16, 32, 64 중 하나를 무작위로 정해 굵은 격자와 가는 격자가 섞입니다. 이 도시에는 가장자리가 없습니다. 월드의 모든 구역이 각각 하나의 마을이므로 어디로 가든 거리가 이어집니다.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip)은 같은 도시를 무작위로 만드는 대신 도시 맵으로 그립니다. 한 칸이 48블록인 문자 격자 하나와, 거리, 광장, 골목, 가중치가 붙은 건물 선택지를 지정하는 팔레트로 블록 배치를 직접 짭니다.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip)은 영원히 밤인 기반암 경기장에서 네 진영이 서로 맞붙게 합니다. 각 진영은 바닐라 스코어보드 팀이며 몹이 스폰될 때 팀에 합류하고, 다른 진영의 몹을 처치할 때마다 점수를 얻으며, 라운드는 2분 뒤 카드와 함께 끝나고, 세 라운드가 한 경기입니다.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip)은 우물이 종 정자인 마을 둘레에 평지 월드를 만들고, 접속하는 플레이어에게 흉조를 줍니다. 바닐라 일리저와 마녀, 팩 고유의 약탈자, 습격 대장, 도끼 투척병, 파괴수로 이루어진 다섯 웨이브, 팩 고유의 효과로 만든 흉조와 마을의 영웅(픽셀 맵 아이콘 포함), 흉조를 다시 얻는 음료, 습격을 끝내는 함수가 들어 있습니다.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip)은 Galacticraft가 필요하며, 별 지도에 자체 항성계를 추가합니다. 2단계 로켓으로 갈 수 있는 행성은 고유한 하늘, 중력, 낮 길이, 날씨, 대기를 갖고, 보기만 할 뿐 착륙할 수 없는 행성도 있으며, GalaxySpace가 있으면 타우 세티 주위의 얼음 행성도 있습니다.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip)은 평지 월드를 게임장으로 만듭니다. 가중치가 붙은 팩 주사위, 스스로 다시 섞이는 몹 덱, 섞기 전까지 비어 있는 운세 덱, 우클릭으로 2d6을 굴리는 주사위 컵, 턴 방식으로 진행하며 동점이면 타이브레이크 추첨으로 결판내는 하우스와의 주사위 대결, 몹을 말로 써서 컴퓨터와 두는 체스와 체커가 들어 있습니다.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip)은 소개 화면을 닫으면 작업장을 저절로 짓고, 주민 일꾼에게 모든 종류의 작업 지시를 맡깁니다. 곡괭이에 따라 작업 범위가 넓어지는 광부, 베어 낸 나무를 보관하는 벌목꾼, 밀 재고를 꾸준히 유지하는 농부, 조약돌을 나르는 운반꾼이 있으며, 각각 표지판, 도구, 고용, 재고 상자로 시작됩니다.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip)은 작은 사당에서 모든 스크립트 형태를 보여 줍니다. 여섯 이벤트 모두의 인라인 스크립트와 파일 스크립트가 든 이벤트 항목, 각 필터, `every`, 스크립트가 취소하는 이벤트, 사용할 때 스크립트를 실행하는 아이템 두 개, 그리고 `rdpl`이 닿는 것 대부분을 다룹니다. 저장된 데이터와 단계부터 점수, 카드, 구조물까지입니다.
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
- [1.20.1, 1.21.1, 26.x용으로 작성된 팩](02-how-packs-work.md#1201-1211-26x용으로-작성된-팩)

**블록과 아이템**
- [블록](03-blocks-and-items-1.md#블록)
- [키 큰 식물](03-blocks-and-items-1.md#키-큰-식물)
- [컨테이너](03-blocks-and-items-1.md#컨테이너)
- [종](03-blocks-and-items-1.md#종)
- [포트웨이](03-blocks-and-items-1.md#포트웨이)
- [모델, 블록 상태, 텍스처](03-blocks-and-items-1.md#모델-블록-상태-텍스처)
- [유형별 블록 상태](03-blocks-and-items-1.md#유형별-블록-상태)
- [바닐라가 블록을 제대로 처리하게 하기](03-blocks-and-items-1.md#바닐라가-블록을-제대로-처리하게-하기)
- [아이템](03-blocks-and-items-2.md#아이템)
  - [파생 아이템](03-blocks-and-items-2.md#파생-아이템)
- [폭죽](03-blocks-and-items-2.md#폭죽)
- [유체](03-blocks-and-items-2.md#유체)
- [재질, 탭, 소리, 광석 사전](03-blocks-and-items-2.md#재질-탭-소리-광석-사전)
- [속성 재정의](03-blocks-and-items-2.md#속성-재정의)
- [경도 그룹](03-blocks-and-items-2.md#경도-그룹)
- [풀 씨앗](03-blocks-and-items-2.md#풀-씨앗)

**제작, 전리품, 거래**
- [비활성화된 블록과 아이템](04-crafting-loot-and-trade.md#비활성화된-블록과-아이템)
- [아이템 잠금](04-crafting-loot-and-trade.md#아이템-잠금)
- [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게)
- [화로 레시피와 연료](04-crafting-loot-and-trade.md#화로-레시피와-연료)
- [레시피 제거](04-crafting-loot-and-trade.md#레시피-제거)
- [레시피 교체](04-crafting-loot-and-trade.md#레시피-교체)
- [기계 레시피](04-crafting-loot-and-trade.md#기계-레시피)
- [레시피 잠금](04-crafting-loot-and-trade.md#레시피-잠금)
- [제작 규칙](04-crafting-loot-and-trade.md#제작-규칙)
- [생성기](04-crafting-loot-and-trade.md#생성기)
- [툴팁](04-crafting-loot-and-trade.md#툴팁)
- [언어 게이트](04-crafting-loot-and-trade.md#언어-게이트)
- [물약, 물약 유형, 양조](04-crafting-loot-and-trade.md#물약-물약-유형-양조)
- [마법 부여](04-crafting-loot-and-trade.md#마법-부여)
- [모루 작업](04-crafting-loot-and-trade.md#모루-작업)
- [접사와 소켓](04-crafting-loot-and-trade.md#접사와-소켓)
- [마법 부여대](04-crafting-loot-and-trade.md#마법-부여대)
- [수면](04-crafting-loot-and-trade.md#수면)
- [블록 드롭](04-crafting-loot-and-trade.md#블록-드롭)
- [번식 음식](04-crafting-loot-and-trade.md#번식-음식)
- [우클릭 수확](04-crafting-loot-and-trade.md#우클릭-수확)
- [광맥 채굴](04-crafting-loot-and-trade.md#광맥-채굴)
- [떨어지는 기둥](04-crafting-loot-and-trade.md#떨어지는-기둥)
- [나뭇잎 소멸](04-crafting-loot-and-trade.md#나뭇잎-소멸)
- [나무 성장 규칙](04-crafting-loot-and-trade.md#나무-성장-규칙)
- [꽃 퍼뜨리기](04-crafting-loot-and-trade.md#꽃-퍼뜨리기)
- [들기](04-crafting-loot-and-trade.md#들기)
- [짝 문](04-crafting-loot-and-trade.md#짝-문)
- [디스펜서 동작](04-crafting-loot-and-trade.md#디스펜서-동작)
- [피스톤 변환](04-crafting-loot-and-trade.md#피스톤-변환)
- [월드의 아이템 변환](04-crafting-loot-and-trade.md#월드의-아이템-변환)
- [폭발 변환](04-crafting-loot-and-trade.md#폭발-변환)
- [전리품 주입](04-crafting-loot-and-trade.md#전리품-주입)
- [전리품 제거](04-crafting-loot-and-trade.md#전리품-제거)
- [최신 전리품 테이블 이름](04-crafting-loot-and-trade.md#최신-전리품-테이블-이름)
- [몹 드롭](04-crafting-loot-and-trade.md#몹-드롭)
- [플레이어 전리품](04-crafting-loot-and-trade.md#플레이어-전리품)
- [영혼 귀속 아이템](04-crafting-loot-and-trade.md#영혼-귀속-아이템)
- [음식 다양성](04-crafting-loot-and-trade.md#음식-다양성)
- [주민과 거래](04-crafting-loot-and-trade.md#주민과-거래)

**생물과 위험 요소**
- [엔티티 변형](05-creatures-and-hazards-1.md#엔티티-변형)
- [기존 몹 바꾸기](05-creatures-and-hazards-1.md#기존-몹-바꾸기)
- [엔티티 종류](05-creatures-and-hazards-1.md#엔티티-종류)
- [몹 등급](05-creatures-and-hazards-1.md#몹-등급)
- [최대 체력 보상](05-creatures-and-hazards-1.md#최대-체력-보상)
- [작업 지시](05-creatures-and-hazards-2.md#작업-지시)
- [노출](05-creatures-and-hazards-2.md#노출)

**월드**
- [월드 템플릿](06-the-world-1.md#월드-템플릿)
- [게임 규칙](06-the-world-1.md#게임-규칙)
- [생물 군계](06-the-world-1.md#생물-군계)
- [차원](06-the-world-1.md#차원)
- [Galacticraft 천체](06-the-world-1.md#galacticraft-천체)
- [포털과 게이트](06-the-world-2.md#포털과-게이트)
- [Rubic 월드](06-the-world-2.md#rubic-월드)
- [깊은 월드](06-the-world-2.md#깊은-월드)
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
- [그룹별 역할](09-control-2.md#그룹별-역할)

**다른 모드**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Blast Plaster 연동](10-other-mods.md#blast-plaster-연동)
- [Tinkers' Construct 재료](10-other-mods.md#tinkers-construct-재료)
- [Mekanism 주입 타입](10-other-mods.md#mekanism-주입-타입)
- [무덤 모드](10-other-mods.md#무덤-모드)
- [레시피 뷰어 파일](10-other-mods.md#레시피-뷰어-파일)

**참조**
- [값 목록](11-reference.md#값-목록)
- [키 바인드, HUD, 클라이언트 이벤트 키](11-reference.md#키-바인드-hud-클라이언트-이벤트-키)
- [레시피 브리지](11-reference.md#레시피-브리지)
- [폴더 목록](11-reference.md#폴더-목록)
- [명령어](11-reference.md#명령어)
- [알아 두면 좋은 점](11-reference.md#알아-두면-좋은-점)
- [작동하지 않을 때](11-reference.md#작동하지-않을-때)
- [추가: 바닐라 조정](11-reference.md#추가-바닐라-조정)
- [추가: JEI 플러그인 충돌 해결](11-reference.md#추가-jei-플러그인-충돌-해결)
- [추가: 시작 시 오류 줄이기](11-reference.md#추가-시작-시-오류-줄이기)

---

[목차](../../HOWTO.md#한국어) · [다음 →](01-getting-started.md)
