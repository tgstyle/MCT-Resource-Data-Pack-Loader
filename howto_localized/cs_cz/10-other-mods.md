[Obsah](../../HOWTO.md#čeština) · [← Předchozí](09-control-2.md) · [Další →](11-reference.md)

# Další módy

## Integrace Blast Plaster

*další módy*

`<namespace>/blastplaster/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Blast Plaster řeší chování po výbuchu: hojení kráterů blok po bloku, kácení s ohledem na stromy, řízení dropů. Sám o sobě čte jednu globální konfiguraci. Řízen z balíčku odpovídá **pro každou dimenzi zvlášť** a balíček dodá rozhodnutí místo toho, aby hráče nutil upravovat konfiguraci. Bez souborů balíčku, nebo bez nainstalovaného Blast Plasteru, zde nic nefunguje a složka se přeskočí s řádkem v logu.

Klíče zapsané na nejvyšší úrovni souboru platí všude; blok `dimensions` je pro jednu dimenzi podle id přepíše. Cokoli balíček nikdy neuvede, si ponechá, co říká konfigurace samotného Blast Plasteru, takže balíček nastaví hrstku toho, na čem mu záleží, a zbytek nechá být.

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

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
| `overrideBlocks`                                                                                            | true nebo false                      | `true`: hojení přepíše to, co bylo mezitím v díře postaveno. `false`: hojení to nechá být                                                                                                                                                                                    |
| `enableFakeTossedBlocks`                                                                                    | true nebo false                      | `true`: trosky z výbuchu létají. `false`: žádné trosky nelétají                                                                                                                                                                                                              |
| `enableExplosionFlash`                                                                                      | true nebo false                      | `true`: jasný záblesk v okamžiku výbuchu. `false`: žádný záblesk                                                                                                                                                                                                             |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | čísla                                | Jak dlouho záblesk trvá, jak jasně hoří, kolik částic vyšle a kolikrát pulzuje                                                                                                                                                                                               |
| `enableExplosionSmoke`                                                                                      | true nebo false                      | `true`: sloup kouře potom. `false`: žádný kouř                                                                                                                                                                                                                               |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | čísla                                | Jak dlouho kouř setrvává a jak hustý je                                                                                                                                                                                                                                      |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true nebo false                      | `playerTNTAlwaysDrops` `true`: hráčovo vlastní TNT vždy odhodí skutečné předměty a odstraní bloky, bez ohledu na režim výbuchu; `false`: řídí se režimem. `playerTNTDropFullBlocks` `true`: ty dropy jsou celé bloky, jako s hedvábným dotekem; `false`: obvyklé dropy bloků |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true nebo false                      | `enableDropSuppression` `true`: v režimech hojení a odhazování nevzniká z výbuchu žádný náhodný předmět (semínka, klacky, liány); `false`: mohou vznikat. `dtSpecialDrops` `true`: bloky Dynamic Trees odhodí prostý kmen a klacky; `false`: plné předměty Dynamic Trees     |
| `preventMobDrops`                                                                                           | true nebo false                      | `true`: moby zabité výbuchem nedropují nic. `false`: dropují dál                                                                                                                                                                                                             |
| `blockConversions`                                                                                          | seznam pravidel                      | Na co se vybuchlý blok změní, místo aby se vrátil, jaký byl, takže stavba se s každým výbuchem opotřebuje o jeden krok                                                                                                                                                       |

`blockConversions` rozhoduje, na co se vybuchlý blok změní, místo aby se vrátil, jaký byl. Pravidlo se čte `<source>=<result>[@chance]`: zdrojem je id bloku nebo tag bloku s úvodním `#`; výsledkem je id bloku, nebo `nothing`, aby prostor zůstal prázdný; šance se pohybuje od 0.0 do 1.0 a výchozí je 1.0. Vyhrává první odpovídající pravidlo, takže konkrétní pravidla patří nad široká, a blok, který už je výsledkem nějakého pravidla, se už nikdy nepřevádí: zeď přijde s každým výbuchem o jeden krok, místo aby se rozpadla na nic.

**Zcela vanilkový vzhled:** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` a `playerTNTAlwaysDrops`, vše `false`. Každý klíč lze nastavit pro jednotlivou dimenzi.

**Vanilkoví klienti** neuvidí nic neobvyklého. Záblesk je jediná funkce, která umisťuje blok, takže při `vanillaClients` `true` se vynutí `enableExplosionFlash` `false`; vše ostatní jsou částice a předměty, kterým obyčejný klient rozumí.

Nejsou to klíče balíčku: ladicí logování Blast Plasteru a jeho párování kmenů s listím (určení stromu musí být jedna odpověď pro celou hru). Obojí zůstává ve vlastní konfiguraci Blast Plasteru.

## Soubory pro prohlížeč receptů

*další módy*

`data/<namespace>/viewer/*.json` (klient RDPL)

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Soubor prohlížeče mění, co prohlížeč receptů ukazuje, aniž by měnil hru: přidává popisné stránky, skrývá předměty, tekutiny, recepty a celé kategorie, přidává stacky předmětů, rozlišuje varianty předmětu, pojmenovává katalyzátory a seskupuje předměty do skupin. Funguje s JEI, REI a EMI a bez kteréhokoli z nich nedělá nic; tabulka za klíči říká, co který prohlížeč čte.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| Klíč               | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny, jako v každém souboru balíčku                                                                                                                                                                                                                                                                                                                                                                                      |
| `info`             | Každá položka uvádí `items` a `text`. Text je klíč jazyka, přeložený z `assets/<namespace>/lang` balíčku, když se stránka vykresluje. Položka zapsaná jako `#název` je každý předmět toho tagu předmětů                                                                                                                                                                                                                                                                                      |
| `hide_recipes`     | Klíče výběru receptu (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) skryjí crafting recepty podle id; ostatní recepty se skrývají podle své kategorie. `types` uvádí id jako `minecraft:fuel` a skryje každé z nich i se svými recepty; tabulka za klíči říká, jaký druh id který prohlížeč bere. Id, které žádný načtený plugin nezaregistroval, se zapíše do logu a kategorie se ukáže jako dřív                                                        |
| `add_items`        | Stacky předmětů přidané do seznamu předmětů, zapsané jako id předmětu s volitelným `{nbt}`, například `minecraft:diamond_sword{tier:2}`; NBT se stane daty předmětu a klíče, které hra nemá jako komponentu, se zachovají jako vlastní data. JEI ukazuje jednu položku na předmět, takže stack, který se od prostého předmětu liší jen vlastními daty, se ukáže, jen když `subtypes` u jeho předmětu uvede tyto klíče. Neznámý předmět se zapíše do logu a přeskočí                          |
| `hide_items`       | Předměty skryté v seznamu předmětů. Názvy se píší jako v `names` zakázaného souboru a `#název` vezme tag předmětů. Předměty zůstávají ve hře                                                                                                                                                                                                                                                                                                                                                 |
| `hide_fluids`      | Tekutiny skryté v JEI podle id tekutiny, například `minecraft:lava`; název bez jmenného prostoru se čte jako `minecraft`. Název, který není registrovanou tekutinou, se zapíše do logu a přeskočí                                                                                                                                                                                                                                                                                            |
| `subtypes`         | Objekt od id předmětu k seznamu klíčů vlastních dat nejvyšší úrovně. Stacky toho předmětu, jejichž uvedené hodnoty se liší, dostanou vlastní položky a vlastní vyhledávání receptů v JEI                                                                                                                                                                                                                                                                                                     |
| `catalysts`        | Každá položka uvádí id kategorie JEI `category` a `items`, které se ukážou jako katalyzátory, takže stránka receptů té kategorie je ukáže a hledání podle nich kategorii najde                                                                                                                                                                                                                                                                                                               |
| `groups`           | Každá položka má `id`, `name`, což je klíč jazyka, a `items` zapsané jako v `hide_items`. REI je ukazuje jako sbalitelné položky v seznamu předmětů. JEI a EMI nemají API pro skupiny předmětů, takže soubor, který je uvádí, se zapíše do logu a skupiny se neukážou                                                                                                                                                                                                                        |
| `remove_catalysts` | Každý záznam uvádí id kategorie JEI `category`, tedy vlastní id prohlížeče, například `minecraft:smelting`, a `items`, které se z jejích katalyzátorů odeberou, ať je přidal kterýkoli mod; kategorie zůstane. Názvy se píšou jako v `hide_items`. Id, které žádný plugin nezaregistruje, neodpovídá ničemu                                                                                                                                                                                  |
| `hide_info`        | Předměty zapsané jako v `hide_items`. Skryje se každá stránka popisu v kategorii informací JEI, která některý z nich uvádí, ať ji přidal kterýkoli mod                                                                                                                                                                                                                                                                                                                                       |
| `category_order`   | Id kategorií, vlastní id prohlížeče, například `minecraft:smelting`. Uvedené kategorie jsou první v tomto pořadí a zbylé následují ve svém obvyklém pořadí. Soubory se skládají v pořadí načítání                                                                                                                                                                                                                                                                                            |
| `add_fluids`       | Tekutiny přidané do seznamu ingrediencí podle id tekutiny, například `minecraft:water`, po 1000 mB. Název bez jmenného prostoru se čte jako `minecraft`. Id, které není registrovanou tekutinou, se zapíše do logu a přeskočí                                                                                                                                                                                                                                                                |
| `add_ingredients`  | Každý záznam má `type` a `entries`. Typ je statické pole JEI zapsané jako `package.Class.FIELD`, například `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, nebo id typu záznamu REI či EMI, například `minecraft:item` nebo `minecraft:fluid`. Položky jsou id registrovaných ingrediencí s koncovou `*` jako zástupným znakem. Vrací jen to, co soubor prohlížeče skryl ve stejném načtení, nikdy to, co skryl jiný mod; typ nebo položka, která se nenajde, se zapíše do logu a přeskočí |
| `hide_ingredients` | Stejné položky jako u `add_ingredients`; odpovídající ingredience se skryjí v prohlížeči. Ingredience zůstávají ve hře. Typ tekutin v JEI je `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` s id každé tekutiny, například `minecraft:lava`                                                                                                                                                                                                                                               |

Co čte který prohlížeč:

| Klíč               | JEI                                | REI                                                                                                                                  | EMI                                                                                                   |
| ------------------ | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------- |
| `info`             | ano                                | ano                                                                                                                                  | ano                                                                                                   |
| `hide_recipes`     | ano, `types` bere id kategorií JEI | ano, `types` bere id typů receptů nebo id kategorií REI; id z JEI, například `minecraft:fuel`, se mapuje na `minecraft:plugins/fuel` | ano, pro recepty správce receptů hry podle klíčů výběru nebo `types`; `types` bere i id kategorií EMI |
| `add_items`        | ano                                | ano                                                                                                                                  | ano                                                                                                   |
| `hide_items`       | ano                                | ano                                                                                                                                  | ano                                                                                                   |
| `hide_fluids`      | ano                                | ano                                                                                                                                  | ano                                                                                                   |
| `subtypes`         | ano                                | ano                                                                                                                                  | ano                                                                                                   |
| `catalysts`        | ano                                | ano                                                                                                                                  | ano, `category` bere id kategorie EMI                                                                 |
| `groups`           | ne                                 | ano, jako sbalitelné položky                                                                                                         | ne, zapíše se do logu jako nepodporované                                                              |
| `remove_catalysts` | ano                                | ano                                                                                                                                  | ano, použije se až po registraci všech pluginů, takže pracoviště, které mod přidá později, zůstane    |
| `hide_info`        | ano                                | ano                                                                                                                                  | ano                                                                                                   |
| `category_order`   | ano                                | ano, v REI je první v pořadí kategorií pro danou relaci; REI ho uloží do vlastní konfigurace jen tehdy, když REI ukládá              | ano                                                                                                   |
| `add_fluids`       | ano                                | ano                                                                                                                                  | ano                                                                                                   |
| `add_ingredients`  | stejné jako `hide_ingredients`     | stejné jako `hide_ingredients`; přidání má v REI přednost před skrytím téhož záznamu                                                 | stejné jako `hide_ingredients`                                                                        |
| `hide_ingredients` | ano                                | ano, typ `minecraft:item` nebo `minecraft:fluid` nebo libovolné id typu záznamu REI                                                  | ano pro předměty a tekutiny; jiný typ se zapíše do logu a přeskočí                                    |

Soubory se čtou pokaždé, když prohlížeč receptů startuje, takže změna se ukáže až po jeho restartu.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](09-control-2.md) · [Další →](11-reference.md)
