[Obsah](../../HOWTO.md#čeština) · [← Předchozí](09-control-2.md) · [Další →](11-reference.md)

# Další módy

## Universal Tweaks

*další módy*

Universal Tweaks se překrývá s několika vanilkovými úpravami tohoto módu. Kde se překrývají, tento mód ustoupí (pokaždé se to zaloguje s uvedením toho, co bylo přeskočeno), aby dva módy neupravovaly stejnou metodu.

| Co se překrývá              | Kdy tento mód ustoupí                         |
| --------------------------- | --------------------------------------------- |
| `promptLeafDecay`           | Universal Tweaks má zapnuté `Fast Leaf Decay` |
| `lenientPaths`              | Universal Tweaks má zapnuté `Lenient Paths`   |
| `cactusMaxHeight`           | Universal Tweaks je nainstalován              |
| `caneMaxHeight`             | Universal Tweaks je nainstalován              |
| Návrat z portálu do Netheru | Universal Tweaks je nainstalován              |

První dva čtou vlastní přepínače Universal Tweaks ze souboru `config/Universal Tweaks - Tweaks.cfg`, takže když ho tam vypneš, předáš tuto práci zpět sem. Dvojice výšek žádný takový přepínač ke čtení nemá, jen `Cactus Size` a `Sugar Cane Size`, takže tento mód ustoupí vždy, když je Universal Tweaks vůbec přítomen, a výšku nastavíš tam.

**Návrat z portálu do Netheru**: tento mód si zaznamená, kde jsi vstoupil do Netheru, a vrátí tě tam, místo vanilkového hledání nejbližšího portálu. Universal Tweaks má vlastní zpracování, takže se při jeho instalaci přeskočí úplně.

**Nic z toho se balíčku nedotýká.** Vše výše se týká vlastního kaktusu, třtiny, listí, cest a portálů Minecraftu. Bloky, které definuje tvůj balíček, nesou své vlastní chování, a portály balíčku v `portals/*.json` jsou samostatný systém, který Universal Tweaks nikdy nevidí.

## Mo' Villages

*další módy*

Mo' Villages přidává biomy vesnic a vyměňuje materiály vesnic, obojí lze nastavit i v balíčcích. Na rozdíl od překryvů s Universal Tweaks si zde poslední slovo ponechává balíček.

| Co se překrývá                 | Co se stane                                                                                                                                                                       |
| ------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing` pro vesnice | Mo' Villages nastaví vlastní rozestup z `villageDistance` poté, co o něj tento mód požádal. Pokud balíček uvedl rozestup, tento mód vrátí své číslo zpět a jednou to řekne v logu |
| `villageBlocks`                | Mo' Villages vyměňuje materiály vesnic podle biomu a výměnu označí za konečnou. Mapa balíčku se použije až po ní, takže vyhraje balíček                                           |
| `structureBiomes` pro vesnice  | Mo' Villages přidá své biomy do seznamu hry. Whitelist balíčku stále rozhoduje, co přežije                                                                                        |

Nic z toho není třeba zapínat. Pokud balíček neuvádí rozestup ani mapu bloků, Mo' Villages se nechá dělat, co chce.

Dvě věci, které je dobré znát, když jsou nainstalovány oba. Mo' Villages nastavuje i `minTownSeparation`, což v 1.12 nedělá vůbec nic: pole se jednou zapíše a nikdy nečte, ani hrou, ani tímto módem. A bloky vesnice se rozhodují podle biomu v Mo' Villages dřív, než se spustí `villageBlocks`, takže namapování původního bloku i bloku, na který ho Mo' Villages vyměnil, zachytí vesnici v obou případech, například `minecraft:cobblestone=...` a `minecraft:brick_block=...` společně.

## CoFH World

*další módy*

Módy, které vyžadují CoFH World, se načtou i bez něj, požadavek se odstraní automaticky, kromě módů, které skutečně volají jeho API a spadly by.

Jejich vlastní generování se pak neděje, protože právě CoFH World čte jejich `assets/<modid>/world/*.json`. Očekává se, že to pokryje balíček.

Jinak `readCofhWorldFiles` čte tyto soubory přímo z jar souborů módů a generuje je prostřednictvím tohoto módu. Je ve výchozím stavu `false` a ustoupí, když je nainstalován skutečný CoFH World, který pak generuje jako obvykle. Převede se každý generátor a distribuce CoFH, který cokoli vytváří, a namapuje se na výše uvedené tvary a rozptyly. Tvary jsou vlastní geometrie tohoto módu, takže jezero nebo špice nebudou vypadat stejně. Seznamy vážených struktur, tabulky rotace a zrcadlení, seznamy ignorovaných bloků i zužování stalagmitů se přenesou. Zužování se shoduje tvarem, ne vzorcem, takže obrys špice je podobný, ale ne totožný.

Převod souborů do balíčku je podporovaná cesta a jediný způsob, jak změnit, co generují.

## Lost Cities

*další módy*

Lost Cities nahrazuje generátor Overworldu vlastním, takže cokoli napojené na běžný generátor by v jeho světech přestalo fungovat. Kompatibilita, která se načítá jen při instalaci Lost Cities, přenáší tři věci:

- `generatorOptions` tvaruje zemi mezi městy a pod nimi. Lost Cities čte jen nastavení šumu, takže úroveň terénu, hladina vody, jeskyně, jezera a přepínače struktur vycházejí z jeho vlastních profilů a `seaLevel` v jeho světech nic nedělá; shrnutí v logu to říká. `terrainWorldTypes` ho řídí jako kterýkoli jiný typ, přiřazený jako `lostcities`.
- Prázdný svět funguje, včetně toho, který způsobí zcela zablokovaný seznam biomů. Města i země zmizí a plošina i spawn se chovají stejně jako kdekoli jinde.
- `stoneBlock` biomu balíčku nahradí kámen pod ním, na každém typu krajiny, který Lost Cities má: normální, plovoucí, vesmírné i jeskynní.

Samotná města nejsou věcí tohoto módu. Jak jsou velká a jak častá, z čeho jsou budovy, úroveň terénu a vody, to vše žije ve vlastních souborech profilů Lost Cities v `config/lostcities` a jeho JSON budov prochází vlastním nastavením `assets` na stejném místě. Balíček, který dodává svět Lost Cities, dodává tyto soubory spolu s ním, stejně jako dodává konfiguraci kteréhokoli jiného módu.

`worldType` nastavený na `lostcities` udělá z každého nového světa svět Lost Cities, stejně jako z něj udělá `biomesop` nebo `realistic`. Vynucení typu zahodí nastavení, která by svět nesl, takže svět skončí na výchozím profilu Lost Cities a `defaultProfile` v `config/lostcities/general.cfg` říká, který to je. Obráceně, balíček, který vynutí jiný typ, vezme Lost Cities hráči, který si ho vybral, takže balíček, který chce tuto volbu nechat otevřenou, přidá `lostcities` do `worldTypeExceptions`.

Vše ostatní nikdy generátorem neprocházelo a funguje stejně jako kdekoli jinde: worldgen balíčku, blokování rud a biomů, rozestupy struktur a líhně, plochá podloží, retrogen, předgenerování a jeho dvě tabulky kořisti z truhel se přepisují a doplňují jako jakékoli jiné.

## Integrace Blast Plaster

*další módy*

`<namespace>/blastplaster/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se skládá na sebe.

Blast Plaster (závislost tohoto módu) řeší chování po výbuchu: hojení kráterů blok po bloku, kácení stromů s ohledem na strom a řízení dropů. Sám o sobě čte jednu globální konfiguraci. Řízen z balíčku odpovídá **podle dimenze** a balíček dodává rozhodnutí, místo aby hráči museli upravovat konfiguraci. Kácení stromů ve vesnicích také znovu používá jeho geometrii stromů, a proto strom nad novou cestou padne celý. Bez souborů balíčku se Blast Plaster chová přesně tak, jako by byl nainstalován sám.

Klíče zapsané na nejvyšší úrovni souboru platí všude; blok `dimensions` je pro jednu dimenzi podle id přepíše. Cokoli balíček nikdy neuvede, si ponechá, co říká konfigurace samotného Blast Plasteru, takže balíček nastaví hrstku toho, na čem mu záleží, a zbytek nechá být.

Každý klíč najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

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

`explosionMode` je hlavní přepínač: `HEAL` obnoví kráter v čase, `EJECT_DROPS` nechá díru a vyhodí zhruba třetinu bloků (vanilkové chování), `VISUAL_TOSS` nechá díru a nevyhodí nic. Při řízení z balíčku je výchozí `EJECT_DROPS` (ne `HEAL` z Blast Plasteru), takže nenastavená instalace se chová jako vanilla.

| Klíč                                                                                                        | Hodnota                              | Co dělá                                                                                                                                                                                                                                                                      |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Co se stane po výbuchu                                                                                                                                                                                                                                                       |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true nebo false                      | `true`: ty výbuchy se řeší. `false`: nechají se být                                                                                                                                                                                                                          |
| `processPlayerIgnitedTNT`                                                                                   | true nebo false                      | `true`: TNT zapálené hráčem se řeší spolu s ostatními. `false`: nechá se být                                                                                                                                                                                                 |
| `customEntitiesToHeal`                                                                                      | seznam názvů entit                   | Výbuchy z jiných módů, zapsané jako `modid:entity`                                                                                                                                                                                                                           |
| `healFullTrees`                                                                                             | true nebo false                      | `true`: strom zasažený výbuchem se odebere nebo obnoví celý. `false`: prostřihne se                                                                                                                                                                                          |
| `maxTreeSize`                                                                                               | číslo                                | Nejvíc bloků, které si jeden strom smí nárokovat, než se nechá na pokoji                                                                                                                                                                                                     |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | čísla                                | Jak dlouho před začátkem hojení a jak nerovnoměrné je jeho tempo                                                                                                                                                                                                             |
| `overrideBlocks`                                                                                            | true nebo false                      | `true`: hojení přepíše to, co bylo mezitím v díře postaveno. `false`: hojení ponechá na místě to, co tam bylo postaveno                                                                                                                                                      |
| `enableFakeTossedBlocks`                                                                                    | true nebo false                      | `true`: trosky, které z výbuchu létají. `false`: z výbuchu neletí žádné trosky                                                                                                                                                                                               |
| `enableExplosionFlash`                                                                                      | true nebo false                      | `true`: jasný záblesk v okamžiku výbuchu. `false`: žádný záblesk                                                                                                                                                                                                             |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | čísla                                | Jak dlouho záblesk trvá, jak jasně hoří, kolik částic vyšle a kolikrát pulzuje                                                                                                                                                                                               |
| `enableExplosionSmoke`                                                                                      | true nebo false                      | `true`: sloup kouře potom. `false`: žádný kouř                                                                                                                                                                                                                               |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | čísla                                | Jak dlouho kouř setrvává a jak hustý je                                                                                                                                                                                                                                      |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true nebo false                      | `playerTNTAlwaysDrops` `true`: hráčovo vlastní TNT vždy odhodí skutečné předměty a odstraní bloky, bez ohledu na režim výbuchu; `false`: řídí se režimem. `playerTNTDropFullBlocks` `true`: ty dropy jsou celé bloky, jako s hedvábným dotekem; `false`: obvyklé dropy bloků |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true nebo false                      | `enableDropSuppression` `true`: v režimech hojení a odhazování nevzniká z výbuchu žádný náhodný předmět (semínka, klacky, liány); `false`: mohou vznikat. `dtSpecialDrops` `true`: bloky Dynamic Trees odhodí prostý kmen a klacky; `false`: plné předměty Dynamic Trees     |
| `preventMobDrops`                                                                                           | true nebo false                      | `true`: moby zabité výbuchem nedropují. `false`: stále dropují                                                                                                                                                                                                               |
| `blockConversions`                                                                                          | seznam pravidel                      | Na co se vybuchlý blok změní, místo aby se vrátil, jaký byl, takže stavba se s každým výbuchem opotřebuje o jeden krok                                                                                                                                                       |

`blockConversions` rozhoduje, na co se vybuchlý blok změní, místo aby se vrátil, jaký byl. Pravidlo se čte `<source>=<result>[@chance]`: zdrojem je id bloku, id bloku s meta (`minecraft:log:1`) nebo název ze slovníku rud s úvodním `#`; výsledkem je id bloku, id bloku s meta nebo `nothing`, aby místo zůstalo prázdné; šance se pohybuje od 0.0 do 1.0 a výchozí je 1.0. Vyhrává první odpovídající pravidlo, takže konkrétní pravidla patří nad obecná, a blok, který už je výsledkem některého pravidla, se znovu nepřevádí, takže zeď ztratí s každým výbuchem jeden krok a neopotřebuje se na nic.

**Zcela vanilkový vzhled:** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` a `playerTNTAlwaysDrops`, vše vypnuté. Každý klíč lze nastavit pro jednotlivou dimenzi.

**Vanilkoví klienti** neuvidí nic neobvyklého. Záblesk je jediná funkce, která umisťuje blok, takže s `vanillaClients` nastaveným na `true` se vynutí na `false`; vše ostatní jsou částice a předměty, kterým obyčejný klient rozumí.

Nejsou to klíče balíčku: ladicí logování Blast Plasteru a jeho párování kmenů s listím (určení stromu musí být jedna odpověď pro celou hru). Obojí zůstává ve vlastní konfiguraci Blast Plasteru.

## Materiály pro Tinkers' Construct

*další módy*

`<namespace>/tinker_materials/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Soubor přidává materiály do Tinkers' Construct, nebo do jeho antického sestavení. Čte se při startu, ještě dřív, než Tinkers dokončí načítání, takže ho berou díly na odlévání a recepty tavení, které Tinkers staví z tekutiny materiálu. Soubory s `requires`, které není splněno, se přeskočí.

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

Klíče nejvyšší úrovně:

| Klíč              | Význam                                                                                                                          |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | Id módů, které musí být načtené, jako u každého obsahového souboru                                                              |
| `removeMaterials` | Id materiálů, které se odeberou z Tinkers. Běží jako první v souboru, takže soubor může materiál odebrat a přidat se stejným id |
| `materials`       | Nové materiály, níže. Id, které už existuje, se přeskočí s chybou; pro něj použij `edits`                                       |
| `edits`           | Změny existujících materiálů, níže. Běží až po `materials`                                                                      |

Klíče položky `materials`:

| Klíč            | Význam                                                                                                                                                                               |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `id`            | Malými písmeny, bez mezer. Povinné                                                                                                                                                   |
| `color`         | Barva jako `#RRGGBB`. Výchozí bílá                                                                                                                                                   |
| `displayName`   | Název zobrazený ve hře. Bez něj Tinkers hledá `material.<id>.name` v jazykovém souboru                                                                                               |
| `craftable`     | `true` umožní vyrobit materiál v dílně dílů z jeho předmětů. Výchozí `false`                                                                                                         |
| `fluid`         | Název registrované tekutiny; materiál se stane odlévatelným. Neznámá tekutina přeskočí materiál                                                                                      |
| `ore`           | Název rudy ve slovníku pro ingot; zároveň reprezentativní předmět                                                                                                                    |
| `repair`        | Seznam opravných předmětů. Každý má `ore` nebo `item` (s volitelným `meta`), `needed` (spotřebované předměty, výchozí 1) a `matched` (ingoty opravné hodnoty, které dají, výchozí 1) |
| `shard`         | `{"item": "mod:name", "meta": 0}`, předmět vrácený jako úlomek (má hodnotu půl ingotu)                                                                                               |
| `traits`        | Id existujících vlastností, přidané jako výchozí vlastnosti                                                                                                                          |
| Bloky statistik | Vypsané níže                                                                                                                                                                         |

Bloky statistik se používají v `materials` i `edits`. V úpravě pole, které se vynechá, si zachová dosavadní hodnotu materiálu; u nového materiálu dostane výchozí hodnotu.

| Klíč                     | Pole (výchozí)                                                                                                                                                                                                                               |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `head`                   | `durability` (100), `speed` (1.0), `attack` (1.0), `level` (0)                                                                                                                                                                               |
| `handle`                 | `modifier` (1.0), `durability` (0)                                                                                                                                                                                                           |
| `extra`                  | `durability` (0)                                                                                                                                                                                                                             |
| `bow`                    | `drawSpeed` (1.0), `range` (1.0), `damage` (0.0)                                                                                                                                                                                             |
| `bowString`              | `modifier` (1.0)                                                                                                                                                                                                                             |
| `projectile`             | `{}`; označí materiál jako použitelný pro hroty projektilů. Statistika hlavy to přidá sama                                                                                                                                                   |
| `arrowShaft`             | `modifier` (1.0), `bonusAmmo` (0)                                                                                                                                                                                                            |
| `fletching`              | `accuracy` (1.0), `modifier` (1.0)                                                                                                                                                                                                           |
| `core`, `plates`, `trim` | Statistiky Construct's Armory: `core` má `durability` (1.0) a `defense` (0.0); `plates` má `modifier` (1.0), `durability` (0.0), `toughness` (0.0); `trim` má `durability` (0.0). Když není Construct's Armory načtený, přeskočí se s chybou |

Klíče položky `edits`:

| Klíč            | Význam                                                                                                                 |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `id`            | Existující materiál. Neznámé id přeskočí položku. Povinné                                                              |
| Bloky statistik | Nahradí ten blok statistik; pole, která se vynechají, zůstanou, jaká jsou. Statistika, kterou materiál neměl, se přidá |
| `traits`        | Id existujících vlastností, které se přidají jako výchozí vlastnosti                                                   |
| `removeTraits`  | Id vlastností, které se z materiálu odeberou, ze všech seznamů statistik                                               |

Úpravy běží při inicializaci RDPL. Construct's Armory přidává svoje pancéřové vlastnosti vanilkovým materiálům ve své vlastní inicializaci, takže odebrání jedné z nich nemusí zůstat; statistiky brnění tím nejsou dotčeny.

RDPL nepřidává pro ingot žádný recept na tavení v tavírně, díl odlitku si sestaví Tinkers z tekutiny sám. Při `vanillaClients` nastaveném na `true` se tu nic nezaregistruje, stejně jako u jakéhokoli jiného obsahu, který přidává do hry.

Řádky v logu:

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)` a `Loaded N Tinkers material removal(s)`, když se přečtou všechny soubory.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`
- `Tinkers material <id> in <file> has no trait <trait> to remove`
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`

Vynecháno:

| Položka                               | Proč                                                                                                                              |
| ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| Definování nové vlastnosti            | Vlastnost Tinkers je kód v Javě (podtřída `ModifierTrait`), takže nemůže být data. Materiál používá vlastnosti, které už existují |
| Skryté materiály                      | Tinkers na konci post-initu zahodí skryté materiály, pokud je neukáže integrace Tinkers, a integrace je kód                       |
| Funkce lokalizéru                     | Skriptová funkce; `displayName` pokryje pevný název                                                                               |
| Odebrání vlastnosti z celého registru | Data se dají použít jen na odebrání z jednoho materiálu                                                                           |

## Typy infuzí Mekanism

*další módy*

`<namespace>/infusion_types/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Soubor přidává typy infuze do Mekanism, druhy infuze, které bere Metallurgic Infuser, a může z předmětů udělat jejich zdroj. Typy se registrují při startu, ještě před sešitím textur bloků, takže ikonu si balíček vezme bez dalšího kroku. Mosty receptů módu pak na nový typ dosáhnou podle jeho jména, jako `mekanism:metallurgic_infuser` přes `infuse`.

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

| Klíč       | Povinné | Hodnota              | Výchozí | Co dělá                                                                                                                                                                                              |
| ---------- | ------- | -------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | ne      | seznam textů         | žádný   | Id módů, namespace balíčků nebo položky `config:`, které musí být přítomny                                                                                                                           |
| `remove`   | ne      | seznam textů         | žádný   | Názvy existujících typů infuze k odebrání, napsané přesně tak, jak je Mekanism pojmenovává. Běží před `types`, takže soubor může typ odebrat a přidat jiný se stejným jménem                         |
| `name`     | ano     | text                 | žádný   | Jméno typu. Jméno, které Mekanism už má, se zaloguje a přeskočí                                                                                                                                      |
| `texture`  | ano     | identifikátor zdroje | žádný   | Ikona jako cesta pod `textures/`. `mypack:blocks/infuse/sapphire` je `assets/mypack/textures/blocks/infuse/sapphire.png`, obrázek 16 na 16. Potřebuje ji jen klient                                  |
| `items`    | ne      | seznam objektů       | žádný   | Předměty, které se počítají jako tato infuze. Každý má `item`, zapsaný jako v ostatních složkách balíčku, a `amount` 1 nebo více. Špatný předmět nebo množství se zaloguje a ten předmět se přeskočí |

Jméno typu ve hře je jazykový klíč `infuse.<name>`, který dá jazykový soubor balíčku. Server potřebuje soubor také, protože uložený stroj nebo předmět jmenuje svůj typ a Mekanism při načtení hledá právě toto jméno. Chyba v jednom typu se zaloguje a neruší ostatní. Jméno v `remove`, které Mekanism nemá, se zaloguje jako `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it` a odebrání, které selže, jako `Mekanism infusion type {name} in {key}: could not remove it: {cause}`.

## Módy s hroby

*další módy*

Není třeba žádné nastavení. Předměty z `player_loot` se připojí k běžným dropům po smrti dřív, než je přečte jakýkoli mód s hroby, takže skončí v hrobě spolu s inventářem. Funguje s Gravestone, GraveStone Mod, Corail Tombstone a čímkoli jiným, co čte seznam dropů po smrti. U jednotlivé položky `dropLoose` obejde seznam dropů, takže předměty leží na zemi pro zabijáka, místo aby šly do hrobu. Klíče a upozornění k `dropLoose`: [Kořist hráčů](04-crafting-loot-and-trade.md#kořist-hráčů).

## Soubory prohlížeče JEI

*další módy*

`<namespace>/viewer/*.json` (klient RDPL)

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Soubor prohlížeče mění, co JEI ukazuje, aniž by měnil hru: přidá stránky s popisem, skryje předměty, tekutiny, recepty a celé kategorie, přidá stacky předmětů, rozliší varianty předmětu a pojmenuje katalyzátory. Bez JEI nedělá nic; Had Enough Items bere pluginy JEI, takže soubory čte také.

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

| Klíč               | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Módy, jmenné prostory nebo volby `config:`, které musí být přítomny, jako u každého souboru balíčku                                                                                                                                                                                                                                                                                                                                                 |
| `info`             | Každý záznam uvádí `items` a `text`. Text je klíč jazyka, který se při vykreslení stránky přeloží z `assets/<namespace>/lang` balíčku. Předmět zapsaný jako `#name` znamená každý předmět s tímto názvem ze slovníku rud                                                                                                                                                                                                                            |
| `hide_recipes`     | Klíče výběru receptu (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) skryjí výrobní recepty podle id; JEI nese id jen u výrobních receptů, takže ostatní recepty se skryjí podle kategorie. `types` uvádí id kategorií JEI, například `minecraft.fuel`, a skryje každou z nich i s recepty. Id, které žádný načtený plugin nezaregistruje, se zaloguje a kategorie se zobrazí jako dřív                                    |
| `add_items`        | Stacky předmětů přidané do seznamu předmětů, zapsané jako id předmětu s volitelným `{nbt}`, například `minecraft:diamond_sword{tier:2}`. JEI ukazuje jednu položku na předmět, takže stack, který se od prostého předmětu liší jen NBT, se ukáže jen tehdy, když `subtypes` uvádí klíče NBT pro jeho předmět. Neznámý předmět se zaloguje a přeskočí                                                                                                |
| `hide_items`       | Předměty skryté v seznamu předmětů. Názvy se píšou jako `names` v souboru zakázaných bloků a předmětů a `#name` bere název ze slovníku rud. Předměty ve hře zůstávají                                                                                                                                                                                                                                                                               |
| `hide_fluids`      | Tekutiny skryté v JEI podle názvu tekutiny, například `lava`. Název, který není registrovanou tekutinou, se zaloguje a přeskočí                                                                                                                                                                                                                                                                                                                     |
| `subtypes`         | Objekt od id předmětu k seznamu klíčů NBT nejvyšší úrovně. Stacky tohoto předmětu, jejichž uvedené hodnoty se liší, dostanou vlastní položky a vlastní vyhledávání receptů v JEI                                                                                                                                                                                                                                                                    |
| `catalysts`        | Každý záznam uvádí id `category` JEI a `items`, které se ukážou jako katalyzátory, takže stránka receptu dané kategorie je ukáže a vyhledání podle nich najde kategorii                                                                                                                                                                                                                                                                             |
| `remove_catalysts` | Každý záznam uvádí id `category` JEI a `items`, které se z jejích katalyzátorů odeberou, ať je přidal kterýkoli mod; kategorie zůstane. Názvy se píšou jako v `hide_items`. Id, které žádný plugin nezaregistruje, neodpovídá ničemu                                                                                                                                                                                                                |
| `hide_info`        | Předměty zapsané jako v `hide_items`. Skryje se každá stránka popisu v kategorii `jei.information` v JEI, která některý z nich uvádí, ať ji přidal kterýkoli mod                                                                                                                                                                                                                                                                                    |
| `category_order`   | Id kategorií JEI. Uvedené kategorie jsou první v tomto pořadí a zbylé následují ve svém obvyklém pořadí. Soubory se skládají v pořadí načítání                                                                                                                                                                                                                                                                                                      |
| `add_fluids`       | Tekutiny přidané do seznamu ingrediencí JEI podle názvu tekutiny, po 1000 mB. Název, který není registrovanou tekutinou, se zaloguje a přeskočí                                                                                                                                                                                                                                                                                                     |
| `add_ingredients`  | Pro typy ingrediencí jiné než předměty a tekutiny. Každý záznam má `type`, statické pole `IIngredientType` modu zapsané jako `package.Class.FIELD` (například `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), a `entries`, unikátní id ingrediencí v JEI, s koncovou `*` pro předponu. Vrací zaregistrované ingredience, které byly skryté; ty, které JEI nezaregistrovala, nevytvoří. Typ nebo položka, která se nenajde, se zaloguje a přeskočí |
| `hide_ingredients` | Stejné položky jako u `add_ingredients`; odpovídající ingredience se skryjí v JEI. Ingredience zůstávají ve hře. Skrývá i tekutiny, s typem `mezz.jei.api.ingredients.VanillaTypes.FLUID` a JEI id každé tekutiny, `fluid:` a jejím názvem, například `fluid:lava`                                                                                                                                                                                  |
| `groups`           | JEI nemá API pro skupiny předmětů, takže soubor, který je vypisuje, se zaloguje jednou při každém načtení a skupiny se nezobrazí                                                                                                                                                                                                                                                                                                                    |

Soubory znovu načte `/rdpl reload`, protože JEI se restartuje pokaždé, když se načtou zdroje; F3+T dělá totéž.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](09-control-2.md) · [Další →](11-reference.md)
