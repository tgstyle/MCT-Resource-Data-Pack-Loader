[Obsah](../../HOWTO.md#čeština) · [← Předchozí](10-other-mods.md)

# Referenční přehled

## Seznamy hodnot

*reference*

Toto jsou názvy, které parser přijímá všude, kde tabulky výše říkají „jeden z materiálů“ a podobně. Cokoli nerozpoznaného se zaloguje a nahradí výchozí hodnotou.

### Přijímané názvy

*seznamy hodnot*

**Materiály bloků.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Typy zvuků.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Barvy mapy.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Vrstvy vykreslování.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Když zůstane prázdné, blok si vybere vrstvu podle svého typu.

**Vzácnosti.** `common`, `uncommon`, `rare`, `epic`.

**Částice pochodní.** `none`, `flame`, `colored`. `colored` používá `particleColor`.

**Třídy nástrojů.** `pickaxe`, `axe`, `shovel`, `sword`.

**Sloty zbroje.** `head` nebo `helmet`, `chest` nebo `chestplate`, `legs` nebo `leggings`, `feet` nebo `boots`.

**Odstíny.** `biome`, `none` nebo šestimístná hexadecimální barva. Barvy kdekoli v definici jsou hexadecimální, s úvodním `#` nebo bez něj.

**Výběry předmětů.** Všude, kde seznam přijímá názvy předmětů (soubor zákazů nebo zámků, `inputs` souboru receptů, seznam popisku), `"@tab:<label>"` znamená každý předmět v kreativním panelu s tímto názvem, například `"@tab:buildingBlocks"` nebo `"@tab:tools"`. Název rozlišuje velká a malá písmena. Neznámý název zaloguje jednu chybu, která pojmenuje výběr a známé názvy, a nevybere nic.

**Chování** pro `behavesAs`. `till`, `path`, `bush`, `animals`.

**Typy rostlin** pro `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Struktury** pro šablonu světa a pro vlastní seznamy skupiny `structures`. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines` a `reccomplex`, které vypne vše, co Recurrent Complex generuje samo, tedy jeho přirozené struktury i jeho zástupné dekorace, a ponechá nedotčeno to, co už ve světě stojí. Dalších osm pojmenovává to, co umisťuje krok osídlení, ne generátor struktur: `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` a `animals`.

**Typy tvorů** pro spawny a četnosti biomů. `creature`, `monster`, `ambient`, `water_creature`.

**Role** pro `roles` šablony světa. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Každá pojmenovává biom, který tuto roli vyplní poté, co blokování odstranilo ty, které by to jinak udělaly.

**Typy rud** pro `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Položky seznamu biomů

*seznamy hodnot*

Každá položka `biomeNames`, `biomeWhitelist` a `flatBedrockBiomes` je prostý název, nebo jeden z těchto objektů.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Tvar                     | Odpovídá                                                                                 |
| ------------------------ | ---------------------------------------------------------------------------------------- |
| `"name"`                 | Přátelský název, celý registrový název, holá cesta nebo typ `#` ze slovníku              |
| `{"regex": "<pattern>"}` | Biomy, jejichž celý registrový název, například `minecraft:ocean`, odpovídá celému vzoru |
| `{"and": [<položky>]}`   | Biomy, kterým odpovídá každá položka uvnitř                                              |
| `{"or": [<položky>]}`    | Biomy, kterým odpovídá aspoň jedna položka uvnitř                                        |

### Nastavení světa

*seznamy hodnot*

Klíče `terrain` níže, společně v bloku `settings` šablony světa:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| Nastavení        | Typ                  | Výchozí | Co dělá                                                                                                                                                                                                              |
| ---------------- | -------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | řetězec              | prázdný | Předvyplní pole názvu na obrazovce vytvoření světa a podle něj se řídí složka uložení. Pole vyplní jen tehdy, když v něm stále je výchozí hodnota hry, a na rozdíl od seedu a herního režimu se poté znovu nepoužije |
| `worldSpawn`     | `x,z` nebo `x,y,z`   | prázdný | Kde se spawnuje každý nový svět, použito jen při vytvoření. Bez y se použije povrch na úrovni terénu daného typu světa                                                                                               |
| `worldBorder`    | celé číslo, bloky    | `0`     | Průměr hranice, který dostane každý nový svět, číslo, které přijímá `/worldborder set`. `0` nechá hranici na pokoji                                                                                                  |
| `worldTime`      | celé číslo, ticky    | `-1`    | Denní doba, na které je Overworld zamčen, v ticích, hodnota, kterou přijímá /time set, takže 18000 je půlnoc. Hodiny se zastaví a už se nehnou, v nových i stávajících světech. `-1` nechá čas běžet                 |
| `weatherCeiling` | seznam `dimension=y` | žádné   | Nejvyšší y, kam sahá déšť a sníh. Samotné číslo platí pro každou dimenzi                                                                                                                                             |
| `cloudHeight`    | seznam `dimension=y` | žádné   | Y, ve kterém se kreslí mraky. Samotné číslo platí pro každou dimenzi a prázdná hodnota ponechá výšku samotné hry                                                                                                     |

**`worldName`** (skupina `terrain`) předvyplní pole názvu na obrazovce vytvoření světa; složka uložení se podle něj řídí jako obvykle. Pole vyplní jen tehdy, když v něm stále je výchozí hodnota hry, takže název napsaný hráčem se nikdy nepřepíše, a na rozdíl od seedu a herního režimu se poté znovu nepoužije: názvem je to, co je v poli při vytvoření.

**`worldSpawn`** (skupina `terrain`): `x,z` nebo `x,y,z`. Použije se jen při vytvoření. Bez y se použije povrch na úrovni terénu daného typu světa. Neceločíselné položky se ohlásí a ignorují. Týká se zvlášť superplochého světa: vanilkové hledání spawnu hledá trávu na úrovni moře, na zásobníku vrstev ji nikdy nenajde a může zabloudit o stovky bloků, `worldSpawn` ho připne.

**`worldBorder`** (skupina `terrain`): průměr hranice v blocích, číslo, které přijímá `/worldborder set`. Použije se při vytvoření; `0` (výchozí) nechá hranici na pokoji; příkazem ji lze později stále posunout. `worldBorderLimit` v konfiguraci omezuje, co smí balíček požadovat: balíček, který žádá víc, je odmítnut a zalogován, ne zkrácen, takže balíček nemůže serveru podstrčit hranici, se kterou provozovatel nesouhlasil.

**`worldTime`** (skupina `terrain`): hodnota v tikech, jakou přijímá `/time set` (`18000` půlnoc, `6000` poledne). Zamkne hodiny Overworldu; vše, co čte denní dobu (spawnování mobů, spaní), vidí zamčenou hodnotu. `-1` (výchozí) nechá čas běžet. Obdoba `fixedTime` vlastní dimenze pro Overworld, nezávislá na `doDaylightCycle`.

**`cloudHeight`** (skupina `terrain`): y, ve kterém se kreslí mraky. Samotné číslo platí pro každou dimenzi; řádky `dimension=y` (`0=384`) ho přepíšou pro jednotlivou dimenzi. Nastavuje to balíček s vysokými budovami, aby panorama stálo pod mraky a ne skrz ně, a ve světě Rubic je to absolutní y, takže zvýšený strop je místem, nad které mraky umístit. Prázdná hodnota (výchozí) ponechá výšku samotné hry, 128 v Overworldu, ve světě Rubic posunutou nahoru o `terrainOffset`.

**`weatherCeiling`** (skupina `terrain`): nejvyšší y, kam sahá déšť a sníh. Samotné číslo platí pro každou dimenzi; řádky `dimension=y` (`0=128`) ho přepíšou pro jednotlivou dimenzi. Nad ním déšť nepadá, sníh nezůstává ležet, kotlíky se neplní, blesky nebijí a nekreslí se žádné srážky; pod ním je počasí beze změny. Prázdná hodnota (výchozí) znamená žádný strop. Led je věcí teploty, ne srážek, takže se nad čarou stále tvoří.

### Fyzika světa

*seznamy hodnot*

**Fyzika světa**: čtyři klíče `terrain`, každý je násobkem vanilly (`1.0` = beze změny) a každý přijímá samotnou hodnotu pro všechny dimenze nebo přepsání `dimension=value`:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| Nastavení               | Co škáluje                                                                                                     | Poznámky                                                                                                                                        |
| ----------------------- | -------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | Zrychlení pádu hráčů, mobů, upuštěných předmětů, padajících bloků, šípů, vržených entit, TNT a orbů zkušeností | `0.17` odpovídá Měsíci; oblouky skoků a dostřely projektilů se přizpůsobí automaticky                                                           |
| `worldFallDamage`       | Poškození pádem                                                                                                | Dimenze s nízkou gravitací obvykle chce, aby bylo sladěno                                                                                       |
| `worldJumpStrength`     | Rychlost skoku                                                                                                 | Škáluje sílu skoku stejným způsobem. Násobí rychlost skoku, takže výška roste rychleji než hodnota: 1.5 zhruba zdvojnásobí, jak vysoko se skáče |
| `worldTerminalVelocity` | Maximální rychlost pádu jako podíl vanilkového limitu                                                          | Let s elytrami se nemění                                                                                                                        |

Všechny čtyři prázdné (výchozí) ponechají vanilkovou fyziku. V dimenzích Galacticraftu klíč gravitace škáluje vlastní gravitaci Galacticraftu.

### Švy světa

*seznamy hodnot*

**Švy světa**: skládají dimenze svisle nad sebe; opuštění světa přes jeho podlahu nebo strop doručí entitu do dimenze pod ním nebo nad ním, na stejné x a z.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| Nastavení           | Hodnota                                                     | Výchozí | Co dělá                                                                                                       |
| ------------------- | ----------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------- |
| `worldBelow`        | řádky `dimension=target` nebo samotné id pro každou dimenzi | žádné   | Dimenze, do které se vstoupí pádem pod podlahu světa                                                          |
| `worldAbove`        | totéž                                                       | žádné   | Dimenze, do které se vstoupí výstupem nad vygenerovaný vrch, tedy nad strop Netheru, ne nad jeho limit stavby |
| `worldSeamEntities` | boolean                                                     | `true`  | `true`: přecházejí i předměty, moby a další entity. `false`: přecházejí jen hráči                             |
| `worldSeamBedrock`  | boolean                                                     | `false` | `true`: ponechat podloží na hranici švu. `false`: hranice žádné negeneruje, takže se průchod dá prokopat      |

Oba seznamy prázdné (výchozí) nechají každý svět uzavřený. Nejkrajnější vrstva bloků světa je jeho průchod: vstup do spodní vrstvy tě nese dolů, vstup do horní vrstvy tě nese zpět nahoru. Příchozí dopadnou mimo ni, tři vrstvy dovnitř při cestě dolů a jednu při cestě nahoru, takže se nic neodrazí rovnou zpět. Cesta dolů také otevře vrstvy nad místem příchodu až k průchodu, takže cesta dovnitř zůstane vidět zespodu a slouží jako cesta zpět.

Rozbij blok ve vrstvě průchodu a svět na druhé straně skrz ni prosvítá: obloha dimenze pod ní se objeví pod podlahou a obloha té nad ní se objeví nad stropem. Kreslí se to jen na klientovi, v rámci vykreslovací vzdálenosti, a na samotném světě se nic nemění. Hybnost se přenáší.

Hráčovy přechody se pamatují. Cesta dolů označí díru a návrat nahoru poblíž ní tě postaví tam, kam tě ta díra posadila naposledy, takže šachta, kterou často používáš, tě vždy vrátí na stejné známé místo, a ne někam nově. První návrat místo určí: to místo, pokud je pod ním půda, jinak nejbližší stojné místo hledané od švu směrem ven po jedné výšce, a jinak kapsa vyříznutá do okraje hned vedle díry, protože šachta vykopaná přímo dolů ještě nemá vlastní římsu. Přechod nahoru někde, kde poblíž není žádná tvá díra, prostě vytvoří nové místo dopadu. Příchod zespodu, kdy nikde poblíž není nic, na čem se dá stát, spadne zpět na povrch onoho sloupce. Chodidla a hlava se vyříznou volně, pokud je místo uvnitř skály, přičemž se tyto bloky řádně rozbijí, aby dropovaly, včetně kontejnerů.

Řetězce se skládají tak, že každá dimenze dostane vlastní řádky, a jezdci a zvířata, na kterých jezdí, přecházejí odděleně.

Brány platí pro hráče. Hráč, který neodemkl cíl, dostane zprávu o odmítnutí z brány a je vrácen na poslední zem, na které stál, nebo na římsu poblíž švu; švy neumisťují žádné bloky, takže zamčenou šachtu nelze farmit pádem dolů. Předměty a moby žádnou vlastní bránu nenesou: s `worldSeamEntities` nastaveným na `true` přecházejí bez ohledu na to, kdo je ztratil, a vypnuté propadnou otevřenou podlahou a ztratí se jako v jakékoli díře. `worldSeamBedrock` místo toho podlahu zapečetí a balíček, který si ponechává podloží, si průchod zajistí sám, obvykle [přepsáním vlastností](03-blocks-and-items-2.md#přepsání-vlastností), které dá `minecraft:bedrock` kladné `hardness`. Chunky vygenerované před švem si ponechají podloží, které už mají.

**Světy rubic**: `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` a `terrainOffset` jsou také klíče `terrain`: viz [Světy Rubic](06-the-world-2.md#světy-rubic).

## Klíče keybind, HUD a událostí klienta

*reference*

Klíče čtyř souborů balíčku, které běží na klientu. Každá sekce má svá pravidla v [Soubory keybind](09-control-1.md#soubory-keybind), [Soubory HUD](09-control-1.md#soubory-hud), [Události klienta](09-control-1.md#události-klienta) a [Soubory prohlížeče JEI](10-other-mods.md#soubory-prohlížeče-jei).

### Klíče keybind

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Klíč       | Povinné | Hodnota               | Výchozí | Co dělá                                                                  |
| ---------- | ------- | --------------------- | ------- | ------------------------------------------------------------------------ |
| `requires` | ne      | seznam řetězců        | žádný   | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny |
| `key`      | ano     | název klávesy         | žádný   | Stisknutá klávesa, například `key.keyboard.g`                            |
| `name`     | ano     | text                  | žádný   | Popisek v nastavení ovládání; jazykový klíč se přeloží                   |
| `category` | ne      | text                  | `RDPL`  | Skupina v nastavení ovládání                                             |
| `runs`     | ne      | text                  | žádný   | Spustí se pro hráče při stisku                                           |
| `cooldown` | ne      | celé číslo, ticky     | `0`     | Nejkratší čas mezi dvěma stisky                                          |
| `command`  | ne      | název z malých písmen | žádný   | Příkaz balíčku se stejnou akcí; potřebuje funkci v `runs`                |

### Klíče HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Kde       | Klíč                                  | Hodnota                                                                                            | Výchozí              | Co dělá                                                                  |
| --------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------ |
| soubor    | `requires`                            | seznam řetězců                                                                                     | žádný                | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny |
| soubor    | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Kde řádek na obrazovce stojí                                             |
| soubor    | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Posun řádku od ukotvení, v pixelech                                      |
| soubor    | `show`                                | objekt                                                                                             | vždy                 | Kdy se řádek ukazuje                                                     |
| soubor    | `parts`                               | seznam                                                                                             | žádný                | Části, zleva doprava                                                     |
| zobrazení | `synced`                              | název synchronizované hodnoty                                                                      | žádný                | Hodnota, kterou testují klíče níže                                       |
| zobrazení | `is`, `isNot`                         | text, číslo nebo true/false                                                                        | žádný                | Rovná se, nebo nerovná se                                                |
| zobrazení | `atLeast`, `atMost`, `above`, `below` | číslo                                                                                              | žádný                | Číselné meze; `above` a `below` jsou ostře                               |
| zobrazení | `set`                                 | logická hodnota                                                                                    | `true`               | `false` ukáže jen při nenastavené hodnotě                                |
| zobrazení | `data`                                | jedna kontrola, nebo seznam                                                                        | žádný                | Kontroly jako v synchronizovaných datech                                 |
| zobrazení | `stage`, `notStage`                   | název fáze, nebo seznam                                                                            | žádný                | Ukáže se s těmito fázemi, nebo bez nich                                  |
| zobrazení | `holds`                               | id předmětu, tag `#`, nebo `*`                                                                     | žádný                | Ukáže se, když ruka drží odpovídající předmět                            |
| zobrazení | `screen`                              | `none`, `any`, nebo název třídy obrazovky                                                          | any                  | Která obrazovka smí být otevřená                                         |
| část      | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | žádný                | Část, která se kreslí                                                    |
| část      | `text`                                | text s `{name}`                                                                                    | prázdné              | Text textové části                                                       |
| část      | `texture`                             | `namespace:path`                                                                                   | žádný                | Obrázek ikony, nebo obdélníku                                            |
| část      | `item`                                | id předmětu                                                                                        | žádný                | Předmět položkové části                                                  |
| část      | `value`, `max`                        | číslo nebo `{name}`                                                                                | `0`, `100`           | Naplnění ukazatele vůči `max`                                            |
| část      | `color`                               | hex barva                                                                                          | `#FFFFFF`            | Barva výplně ukazatele, obdélníku nebo čáry                              |
| část      | `back`                                | hex barva                                                                                          | `#000000`            | Pozadí ukazatele                                                         |
| část      | `from`, `to`                          | hex barvy pro přechod                                                                              | `#FFFFFF`, `#000000` | Začátek a konec přechodu                                                 |
| část      | `to`                                  | `[x, y]` pro čáru                                                                                  | žádný                | Koncový bod čáry, vzhledem k části                                       |
| část      | `direction`                           | `vertical` nebo `horizontal`                                                                       | `vertical`           | Směr přechodu                                                            |
| část      | `width`, `height`                     | celé pixely                                                                                        | podle typu           | Velikost části                                                           |
| část      | `x`, `y`, `alpha`                     | celé pixely; 0 až 1                                                                                | `0`, `1`             | Posun a průhlednost                                                      |

### Klíče události klienta

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Klíč         | Povinné                | Hodnota                                                                                                                                                | Výchozí   | Co dělá                                                                  |
| ------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | ------------------------------------------------------------------------ |
| `requires`   | ne                     | seznam řetězců                                                                                                                                         | žádný     | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny |
| `event`      | ano                    | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | žádný     | Druh události                                                            |
| `every`      | ne                     | celé číslo ticků, alespoň 1                                                                                                                            | `20`      | Jen pro `client_tick`                                                    |
| `filter`     | ne                     | `dimension`; u `tooltip` také `item`, u `block_highlight` `block` a `item`                                                                             | všechny   | Které události se počítají                                               |
| `when`       | ne                     | objekt                                                                                                                                                 | žádný     | Podmínky, které klient umí otestovat; ostatní odmítnou záznam            |
| `show`       | ne                     | seznam id souborů HUD                                                                                                                                  | žádný     | Prvky HUD k zobrazení                                                    |
| `hide`       | ne                     | seznam id souborů HUD                                                                                                                                  | žádný     | Prvky HUD ke skrytí                                                      |
| `sound`      | ne                     | id zvukové události                                                                                                                                    | žádný     | Zvuk k přehrání                                                          |
| `volume`     | ne                     | číslo                                                                                                                                                  | `1.0`     | Hlasitost zvuku                                                          |
| `pitch`      | ne                     | číslo                                                                                                                                                  | `1.0`     | Výška zvuku                                                              |
| `line`       | `debug_text` povinné   | text s `{name}`                                                                                                                                        | žádný     | Přidaný řádek F3                                                         |
| `side`       | ne                     | `left` nebo `right`                                                                                                                                    | `left`    | Sloupec F3 pro řádek                                                     |
| `color`      | ne                     | hex barva                                                                                                                                              | `#000000` | Barva krabice pro `block_highlight`                                      |
| `alpha`      | ne                     | 0 až 1                                                                                                                                                 | `0.4`     | Průhlednost krabice pro `block_highlight`                                |
| `script`     | ne                     | text                                                                                                                                                   | žádný     | Vložený JavaScript, ne s `scriptFile`                                    |
| `scriptFile` | ne                     | cesta pod `scripts/`, končící `.js`                                                                                                                    | žádný     | Soubor skriptu stejného jmenného prostoru                                |
| `key`        | `key_press` povinné    | id keybindu                                                                                                                                            | žádný     | Keybind, který záznam poslouchá                                          |
| `class`      | `client_event` povinné | celý název třídy události                                                                                                                              | žádný     | Třída události, která se poslouchá                                       |
| `bus`        | ne                     | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`   | Sběrnice třídy, jen pro `client_event`                                   |
| `subclasses` | ne                     | logická hodnota                                                                                                                                        | `false`   | Běží také pro třídy, které rozšiřují `class`                             |

Klíče `when` události klienta, které klient nedokáže přečíst, odmítnou záznam: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` a klíče týmu, skóre a stravy. Záznam s `when` obsahujícím `script` se také odmítne. `hud_draw` je část souboru HUD typu `script`, ne druh zde, a `screen_close` se při načtení odmítne. Skripty: [Události klienta](09-control-1.md#události-klienta).

### Klíče prohlížeče

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Klíč           | Povinné | Hodnota                                           | Výchozí | Co dělá                                                                                      |
| -------------- | ------- | ------------------------------------------------- | ------- | -------------------------------------------------------------------------------------------- |
| `requires`     | ne      | seznam řetězců                                    | žádný   | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny                     |
| `info`         | ne      | seznam objektů s `items` a `text`                 | žádný   | Stránka popisu v JEI pro uvedené předměty; `text` je jazykový klíč                           |
| `hide_recipes` | ne      | výběr receptu, plus `types` jako id kategorií JEI | žádný   | Skryje výrobní recepty, které výběr zachytí, a každou kategorii uvedenou v `types`           |
| `add_items`    | ne      | seznam id předmětů, `{nbt}` je povoleno           | žádný   | Stacky předmětů přidané do seznamu předmětů JEI; stack lišící se jen NBT vyžaduje `subtypes` |
| `hide_items`   | ne      | seznam názvů bloků a předmětů, `#ore` je povoleno | žádný   | Předměty skryté v seznamu předmětů JEI                                                       |
| `hide_fluids`  | ne      | seznam názvů tekutin                              | žádný   | Tekutiny skryté v seznamu ingrediencí JEI                                                    |
| `subtypes`     | ne      | objekt, id předmětu k seznamu klíčů NBT           | žádný   | Klíče NBT, podle kterých se stacky předmětu počítají jako různé položky                      |
| `catalysts`    | ne      | seznam objektů s `category` a `items`             | žádný   | Předměty zobrazené jako katalyzátory kategorie JEI                                           |
| `groups`       | ne      | seznam objektů                                    | žádný   | Pod JEI nepodporováno: zaloguje se jednou a nezobrazí se                                     |

## Mosty receptů

*reference*

Mosty receptů, které RDPL dodává, argumenty volání `add` každého z nich, stroje, které vynechává, a řádky logu, které most může zapsat. Jak balíček most používá, je v [Strojové recepty](04-crafting-loot-and-trade.md#strojové-recepty).

### Dodané mosty

*mosty receptů*

Mosty pro Immersive Engineering, Mekanism a níže uvedené módy. Každý je pojmenován svým id v souboru `machine_recipes` a jeho jména argumentů jsou klíče položky `add`. Jméno s `?` je volitelné.

| Id mostu                                      | Mod                   | Argumenty add                                                                                                                                                                              |
| --------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ie:alloy_furnace`                            | Immersive Engineering | `output`, `input0`, `input1`, `time`                                                                                                                                                       |
| `ie:arc_furnace`                              | Immersive Engineering | `output`, `input`, `slag`, `time`, `energy`, `additives`                                                                                                                                   |
| `ie:blast_fuel`                               | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                         |
| `ie:blast_furnace`                            | Immersive Engineering | `output`, `input`, `time`, `slag`                                                                                                                                                          |
| `ie:blueprint`                                | Immersive Engineering | `category`, `output`, `inputs`                                                                                                                                                             |
| `ie:bottling_machine`                         | Immersive Engineering | `output`, `input`, `fluid`                                                                                                                                                                 |
| `ie:coke_oven`                                | Immersive Engineering | `output`, `input`, `time`, `creosote`                                                                                                                                                      |
| `ie:crusher`                                  | Immersive Engineering | `output`, `input`, `energy`                                                                                                                                                                |
| `ie:excavator`                                | Immersive Engineering | `name`, `weight`, `failChance`, `ores`, `chances`                                                                                                                                          |
| `ie:fermenter`                                | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                             |
| `ie:metal_press`                              | Immersive Engineering | `output`, `input`, `mold`, `energy`                                                                                                                                                        |
| `ie:mixer`                                    | Immersive Engineering | `fluidOutput`, `fluidInput`, `itemInputs`, `energy`                                                                                                                                        |
| `ie:refinery`                                 | Immersive Engineering | `output`, `input0`, `input1`, `energy`                                                                                                                                                     |
| `ie:squeezer`                                 | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                             |
| `mekanism:chemical_infuser`                   | Mekanism              | `left`, `right`, `output`                                                                                                                                                                  |
| `mekanism:combiner`                           | Mekanism              | `input`, `extra?`, `output`                                                                                                                                                                |
| `mekanism:crusher`                            | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:crystallizer`                       | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:dissolution`                        | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:enrichment`                         | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:injection`                          | Mekanism              | `input`, `gas`, `output`                                                                                                                                                                   |
| `mekanism:metallurgic_infuser`                | Mekanism              | `infuse`, `amount`, `input`, `output`                                                                                                                                                      |
| `mekanism:osmium_compressor`                  | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:oxidizer`                           | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:prc`                                | Mekanism              | `solid`, `fluid`, `gas`, `outSolid`, `outGas`, `energy`, `ticks`                                                                                                                           |
| `mekanism:purification`                       | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:sawmill`                            | Mekanism              | `input`, `primary`, `secondary?`, `chance?`                                                                                                                                                |
| `mekanism:separator`                          | Mekanism              | `fluid`, `energy`, `left`, `right`                                                                                                                                                         |
| `mekanism:solar_neutron`                      | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:thermal_evaporation`                | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:washer`                             | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `actuallyadditions:atomic_reconstructor`      | Actually Additions    | `input`, `output`, `energyUse`                                                                                                                                                             |
| `actuallyadditions:ball_of_fur`               | Actually Additions    | `output`, `chance`                                                                                                                                                                         |
| `actuallyadditions:compost`                   | Actually Additions    | `input`, `inputDisplay`, `output`, `outputDisplay`                                                                                                                                         |
| `actuallyadditions:crusher`                   | Actually Additions    | `input`, `outputOne`, `outputTwo`, `outputTwoChance`                                                                                                                                       |
| `actuallyadditions:empowerer`                 | Actually Additions    | `input`, `output`, `modifier1`, `modifier2`, `modifier3`, `modifier4`, `energyPerStand`, `time`, `particleColor`                                                                           |
| `actuallyadditions:nether_lens`               | Actually Additions    | `output`, `weight`                                                                                                                                                                         |
| `actuallyadditions:oil_generator`             | Actually Additions    | `fluidName`, `genAmount`, `genTime`                                                                                                                                                        |
| `actuallyadditions:stone_lens`                | Actually Additions    | `output`, `weight`                                                                                                                                                                         |
| `actuallyadditions:treasure_chest`            | Actually Additions    | `output`, `chance`, `minAmount`, `maxAmount`                                                                                                                                               |
| `immersivepetroleum:distillation`             | Immersive Petroleum   | `fluidOutputs`, `itemOutputs`, `input`, `energy`, `time`, `chances`                                                                                                                        |
| `immersivepetroleum:reservoir`                | Immersive Petroleum   | `name`, `fluid`, `minSize`, `maxSize`, `replenishRate`, `weight`                                                                                                                           |
| `immersivetech:boiler_liquid`                 | Immersive Technology  | `fluidInput`, `time`, `heatPerTick`, `targetHeat`                                                                                                                                          |
| `immersivetech:boiler_solid`                  | Immersive Technology  | `itemInput`, `heatPerTick`, `targetHeat`                                                                                                                                                   |
| `immersivetech:boiler_tank`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredHeat`                                                                                                                                        |
| `immersivetech:cooling_tower`                 | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `fluidInput0`, `fluidInput1`, `time`                                                                                                       |
| `immersivetech:distiller`                     | Immersive Technology  | `fluidOutput`, `fluidInput`, `itemOutput`, `energy`, `time`, `chance`                                                                                                                      |
| `immersivetech:electrolytic_crucible_battery` | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `itemOutput`, `fluidInput0`, `energy`, `time`                                                                                              |
| `immersivetech:gas_turbine`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `immersivetech:heat_exchanger`                | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidInput0`, `fluidInput1`, `energy`, `time`                                                                                                             |
| `immersivetech:high_pressure_steam_turbine`   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `immersivetech:melting_crucible`              | Immersive Technology  | `fluidOutput`, `itemInput`, `time`, `requiredTemp?`                                                                                                                                        |
| `immersivetech:radiator`                      | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`                                                                                                                                                        |
| `immersivetech:solar_tower`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredTemp?`                                                                                                                                       |
| `immersivetech:steam_turbine`                 | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `tconstruct:alloy`                            | Tinkers' Construct    | `result`, `inputs`                                                                                                                                                                         |
| `tconstruct:casting_basin`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                           |
| `tconstruct:casting_table`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                           |
| `tconstruct:drying`                           | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                  |
| `tconstruct:drying_ore`                       | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                  |
| `tconstruct:entity_melting`                   | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                          |
| `tconstruct:melting`                          | Tinkers' Construct    | `input`, `fluid`, `amount`                                                                                                                                                                 |
| `tconstruct:melting_ore`                      | Tinkers' Construct    | `input`, `fluid`, `amount`                                                                                                                                                                 |
| `tconstruct:smeltery_fuel`                    | Tinkers' Construct    | `fluid`, `duration`                                                                                                                                                                        |
| `industrialforegoing:bioreactor`              | Industrial Foregoing  | `input`                                                                                                                                                                                    |
| `industrialforegoing:extractor`               | Industrial Foregoing  | `input`, `output`, `breakChance?`                                                                                                                                                          |
| `industrialforegoing:fluid_dictionary`        | Industrial Foregoing  | `input`, `output`, `ratio`                                                                                                                                                                 |
| `industrialforegoing:ore_fermenter`           | Industrial Foregoing  | `input`, `output`                                                                                                                                                                          |
| `industrialforegoing:ore_sieve`               | Industrial Foregoing  | `input`, `output`, `sieveItem`                                                                                                                                                             |
| `industrialforegoing:ore_washer`              | Industrial Foregoing  | `ore`, `input`, `output`                                                                                                                                                                   |
| `industrialforegoing:protein_reactor`         | Industrial Foregoing  | `input`                                                                                                                                                                                    |
| `industrialforegoing:sludge_refiner`          | Industrial Foregoing  | `output`, `weight`                                                                                                                                                                         |
| `industrialforegoing:straw`                   | Industrial Foregoing  | `fluid`, `name`, `potion`, `duration`, `amplifier`                                                                                                                                         |
| `industrialforegoing:laser_drill`             | Industrial Foregoing  | `output`, `lens`, `weight`, `minY`, `maxY`, `whitelist?`, `blacklist?`                                                                                                                     |
| `chisel:carving`                              | Chisel                | `group`, `output?`, `order?`                                                                                                                                                               |
| `draconicevolution:fusion`                    | Draconic Evolution    | `output`, `catalyst`, `ingredients`, `energy`, `tier?`                                                                                                                                     |
| `appliedenergistics2:charger`                 | Applied Energistics 2 | `item`, `rate`                                                                                                                                                                             |
| `appliedenergistics2:grinder`                 | Applied Energistics 2 | `input`, `output`, `turns?`, `optional?`, `optional_chance?`, `second_optional?`, `second_chance?`                                                                                         |
| `appliedenergistics2:inscriber`               | Applied Energistics 2 | `type`, `input`, `output`, `top?`, `bottom?`                                                                                                                                               |
| `forestry:bronze_engine_fuel`                 | Forestry              | `fluid`, `powerPerCycle`, `burnDuration`, `dissipationMultiplier`                                                                                                                          |
| `forestry:carpenter`                          | Forestry              | `packagingTime`, `liquid?`, `box`, `product`, `materials`                                                                                                                                  |
| `forestry:centrifuge`                         | Forestry              | `timePerItem`, `resource`, `products`                                                                                                                                                      |
| `forestry:copper_engine_fuel`                 | Forestry              | `fuel`, `powerPerCycle`, `burnDuration`                                                                                                                                                    |
| `forestry:fabricator`                         | Forestry              | `plan`, `molten`, `result`, `pattern`                                                                                                                                                      |
| `forestry:fabricator_smelting`                | Forestry              | `resource`, `molten`, `meltingPoint`                                                                                                                                                       |
| `forestry:fermenter`                          | Forestry              | `resource`, `fermentationValue`, `modifier`, `output`, `liquid?`                                                                                                                           |
| `forestry:fermenter_fuel`                     | Forestry              | `item`, `fermentPerCycle`, `burnDuration`                                                                                                                                                  |
| `forestry:generator_fuel`                     | Forestry              | `fuel`, `eu`, `rate`                                                                                                                                                                       |
| `forestry:hygroregulator`                     | Forestry              | `resource`, `transferTime`, `tempChange`, `humidChange`                                                                                                                                    |
| `forestry:moistener`                          | Forestry              | `resource`, `product`, `timePerItem`                                                                                                                                                       |
| `forestry:moistener_resource`                 | Forestry              | `item`, `product`, `stage`, `moistenerValue`                                                                                                                                               |
| `forestry:rain_substrate`                     | Forestry              | `item`, `duration?`, `speed`                                                                                                                                                               |
| `forestry:squeezer`                           | Forestry              | `timePerItem`, `resources`, `liquid`, `remnants?`, `chance?`                                                                                                                               |
| `forestry:squeezer_container`                 | Forestry              | `container`, `time`, `remnants`, `chance`                                                                                                                                                  |
| `forestry:still`                              | Forestry              | `timePerUnit`, `input`, `output`                                                                                                                                                           |
| `ic2:macerator`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:extractor`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:compressor`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:centrifuge`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:block_cutter`                            | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:blast_furnace`                           | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_extruding`                  | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_cutting`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_rolling`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:ore_washing`                             | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:canner_bottle`                           | IndustrialCraft 2     | `container`, `fill`, `output`                                                                                                                                                              |
| `ic2:canner_enrich`                           | IndustrialCraft 2     | `fluid`, `additive`, `output`                                                                                                                                                              |
| `ic2:fermenter`                               | IndustrialCraft 2     | `input`, `inputAmount`, `heat`, `output`, `outputAmount`                                                                                                                                   |
| `ic2:electrolyzer`                            | IndustrialCraft 2     | `input`, `inputAmount`, `euPerTick`, `ticksNeeded`, `outputs`                                                                                                                              |
| `ic2:semi_fluid_generator`                    | IndustrialCraft 2     | `fluidName`, `energyPerMb`, `energyPerTick`                                                                                                                                                |
| `ic2:fluid_heat_generator`                    | IndustrialCraft 2     | `fluidName`, `amount`, `heat`                                                                                                                                                              |
| `ic2:liquid_heatup`                           | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                      |
| `ic2:liquid_cooldown`                         | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                      |
| `ic2:matter_amplifier`                        | IndustrialCraft 2     | `input`, `amplification`, `metadata`, `replace`                                                                                                                                            |
| `ic2:recycler_blacklist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                    |
| `ic2:recycler_whitelist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                    |
| `ic2:scrapbox_drops`                          | IndustrialCraft 2     | `drop`, `weight`                                                                                                                                                                           |
| `ic2classic:macerator`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:compressor`                       | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:extractor`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:sawmill`                          | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:massfab_amplifier`                | IC2 Classic           | `input`, `amplification`, `id`                                                                                                                                                             |
| `ic2classic:recycler`                         | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:electrolyzer_charge`              | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                          |
| `ic2classic:electrolyzer_discharge`           | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                          |
| `ic2classic:fluid_generator`                  | IC2 Classic           | `fluid`, `burnTicks`, `euPerTick`                                                                                                                                                          |
| `ic2classic:rare_earth`                       | IC2 Classic           | `value`, `items`                                                                                                                                                                           |
| `ic2classic:scrapbox`                         | IC2 Classic           | `drop`, `chance`                                                                                                                                                                           |
| `ic2classic:canner`                           | IC2 Classic           | `container`, `input`, `output`, `amount?`                                                                                                                                                  |
| `ic2classic:canner_fuel`                      | IC2 Classic           | `item`, `amount?`, `multiplier?`                                                                                                                                                           |
| `extrautils2:furnace`                         | Extra Utilities 2     | `input`, `output`                                                                                                                                                                          |
| `extrautils2:crusher`                         | Extra Utilities 2     | `input`, `output`, `secondary?`, `chance?`                                                                                                                                                 |
| `extrautils2:enchanter`                       | Extra Utilities 2     | `input`, `output`, `lapis`, `energy`, `gem`                                                                                                                                                |
| `extrautils2:resonator`                       | Extra Utilities 2     | `input`, `output`, `energy`, `ownerTag`                                                                                                                                                    |
| `extrautils2:generator_tnt`                   | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_pink`                  | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_netherstar`            | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_ender`                 | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_dragon`                | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_ice`                   | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_death`                 | Extra Utilities 2     | `input`, `energy`, `rate?`                                                                                                                                                                 |
| `extrautils2:generator_lava`                  | Extra Utilities 2     | `energy`, `rate`, `fluid`, `amount`                                                                                                                                                        |
| `extrautils2:generator_redstone`              | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `fluid`, `amount`                                                                                                                                       |
| `extrautils2:generator_slime`                 | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `item2`                                                                                                                                                 |
| `extrautils2:grid_power`                      | Extra Utilities 2     | `generator`, `multiplier`, `scaling`                                                                                                                                                       |
| `botania:apothecary`                          | Botania               | `output`, `inputs`                                                                                                                                                                         |
| `botania:brew`                                | Botania               | `brew`                                                                                                                                                                                     |
| `botania:brew_recipe`                         | Botania               | `brew`, `inputs`                                                                                                                                                                           |
| `botania:elven_trade`                         | Botania               | `outputs`, `inputs`                                                                                                                                                                        |
| `botania:flower_menu`                         | Botania               | `key`                                                                                                                                                                                      |
| `botania:flowers`                             | Botania               | `key`, `class`, `mod?`                                                                                                                                                                     |
| `botania:knowledge`                           | Botania               | `id`, `color`, `autoUnlock`                                                                                                                                                                |
| `botania:lexicon_category`                    | Botania               | `name`, `icon`, `priority`                                                                                                                                                                 |
| `botania:lexicon_entry`                       | Botania               | `name`, `category`, `icon?`, `priority?`, `knowledge?`                                                                                                                                     |
| `botania:lexicon_page`                        | Botania               | `entry`, `type`, `name`, `index?`, `resource?`, `recipe?`, `output?`, `brew?`, `bottom?`                                                                                                   |
| `botania:magnet_block`                        | Botania               | `block`, `meta`                                                                                                                                                                            |
| `botania:magnet_item`                         | Botania               | `item`                                                                                                                                                                                     |
| `botania:mana_alchemy`                        | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:mana_conjuration`                    | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:mana_infusion`                       | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:orechid`                             | Botania               | `ore`, `weight`                                                                                                                                                                            |
| `botania:orechid_ignem`                       | Botania               | `ore`, `weight`                                                                                                                                                                            |
| `botania:pure_daisy`                          | Botania               | `input`, `output`, `time?`                                                                                                                                                                 |
| `botania:rune_altar`                          | Botania               | `output`, `mana`, `inputs`                                                                                                                                                                 |
| `astralsorcery:altar`                         | Astral Sorcery        | `tier`, `id`, `output`, `rows`, `key`, `starlight?`, `constellation?`, `outer?`, `attunement_slots`, `constellation_slots`, `trait_slots`                                                  |
| `astralsorcery:chalice_interaction`           | Astral Sorcery        | `probability`, `fluid1`, `fluid2`, `action`                                                                                                                                                |
| `astralsorcery:fountain`                      | Astral Sorcery        | `fluid`, `rarity`, `guaranteedAmount`, `additionalRandomAmount`                                                                                                                            |
| `astralsorcery:grindstone`                    | Astral Sorcery        | `recipe`                                                                                                                                                                                   |
| `astralsorcery:infusion`                      | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                       |
| `astralsorcery:infusion_low`                  | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                       |
| `astralsorcery:light_transmutation`           | Astral Sorcery        | `transmutation`, `constellation?`                                                                                                                                                          |
| `astralsorcery:lightwell`                     | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`, `color`                                                                                                                  |
| `astralsorcery:constellation_map_effect`      | Astral Sorcery        | `constellation`, `enchantments`, `potions`                                                                                                                                                 |
| `astralsorcery:aevitas_ore_perk`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:mineralis_ritual`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:treasure_shrine`               | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:perk_void_trash_replacement`   | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:research`                      | Astral Sorcery        | `op?`, `name`, `tab`, `x`, `z`, `icon?`, `texture?`, `pages`, `connections?`, `from`, `to`                                                                                                 |
| `astralsorcery:constellation`                 | Astral Sorcery        | `type`, `name`, `color?`, `stars?`, `connections`, `phases?`, `signature?`, `constellation`                                                                                                |
| `astralsorcery:perk_tree`                     | Astral Sorcery        | `op`, `perk`, `x`, `y`, `to`, `connect`, `modifiers`, `multiplier`, `cap?`, `xp?`                                                                                                          |
| `armorplus:workbench`                         | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:high_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:ulti_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:champion_bench`                    | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:lava_infuser`                      | ArmorPlus             | `input`, `output`, `xp?`                                                                                                                                                                   |
| `avaritia:extreme_crafting`                   | Avaritia              | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `avaritia:compressor`                         | Avaritia              | `name`, `output`, `cost`, `absolute?`, `ingredients`                                                                                                                                       |
| `extendedcrafting:table`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `tier?`                                                                                                                            |
| `extendedcrafting:ender`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `time?`                                                                                                                            |
| `extendedcrafting:compression`                | Extended Crafting     | `output`, `input`, `inputCount`, `catalyst`, `consumeCatalyst?`, `powerCost`, `powerRate?`                                                                                                 |
| `extendedcrafting:combination`                | Extended Crafting     | `output`, `cost`, `perTick?`, `input`, `pedestals`                                                                                                                                         |
| `betterwithmods:anvil`                        | Better With Mods      | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `pyrotech:campfire`                           | Pyrotech              | `name`, `output`, `input`, `ticks`                                                                                                                                                         |
| `pyrotech:anvil`                              | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tier`, `inherit?`                                                                                                                              |
| `pyrotech:barrel`                             | Pyrotech              | `name`, `output`, `inputs`, `fluid`, `time`                                                                                                                                                |
| `pyrotech:chopping_block`                     | Pyrotech              | `name`, `output`, `input`, `chops?`, `quantities?`, `inherit?`                                                                                                                             |
| `pyrotech:compacting_bin`                     | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses?`, `inherit?`                                                                                                                               |
| `pyrotech:compost_bin`                        | Pyrotech              | `name`, `output`, `input`, `value?`                                                                                                                                                        |
| `pyrotech:crude_drying_rack`                  | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:drying_rack`                        | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:pit_kiln`                           | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                             |
| `pyrotech:soaking_pot`                        | Pyrotech              | `name`, `output`, `input`, `fluid`, `campfire`, `time`                                                                                                                                     |
| `pyrotech:tanning_rack`                       | Pyrotech              | `name`, `output`, `input`, `rainFailureItem?`, `time`                                                                                                                                      |
| `pyrotech:stone_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                             |
| `pyrotech:brick_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`                                                                                                                         |
| `pyrotech:stone_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`, `inherit?`                                                                                                                                             |
| `pyrotech:brick_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`                                                                                                                                                         |
| `pyrotech:stone_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:brick_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`                                                                                                                                                          |
| `pyrotech:stone_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`, `inherit?`                                                                                                                        |
| `pyrotech:brick_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`                                                                                                                                    |
| `pyrotech:worktable`                          | Pyrotech              | `name`, `recipe`, `tool?`, `toolDamage?`, `stages?`                                                                                                                                        |
| `pyrotech:worktable_blacklist`                | Pyrotech              | `recipe`                                                                                                                                                                                   |
| `pyrotech:worktable_whitelist`                | Pyrotech              | `recipe`                                                                                                                                                                                   |
| `pyrotech:pit_burn`                           | Pyrotech              | `name`, `output`, `inputMatcher`, `burnStages`, `totalBurnTimeTicks`, `fluidProduced?`, `failureChance`, `failureItems`, `requiresRefractoryBlocks`, `fluidLevelAffectsFailureChance`      |
| `pyrotech:bloomery`                           | Pyrotech              | `name`, `output`, `input`, `burnTimeTicks`, `experience`, `failureChance`, `bloomYieldMin`, `bloomYieldMax`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers`, `langKey?`, `inherit?` |
| `pyrotech:wither_forge`                       | Pyrotech              | stejné klíče jako `pyrotech:bloomery`                                                                                                                                                      |
| `pyrotech:bloomery_anvil`                     | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                         |
| `pyrotech:wither_forge_anvil`                 | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                         |
| `pyrotech:mechanical_compacting_bin`          | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses`                                                                                                                                            |
| `pyrotech:stages`                             | Pyrotech              | `target`, název zařízení; `stages`, název fáze nebo strom `and`, `or` nebo `not`                                                                                                           |
| `pyrotech:lists`                              | Pyrotech              | `target`, jeden z osmi názvů seznamů; `item`                                                                                                                                               |
| `pyrotech:biome_speed`                        | Pyrotech              | `target`, `drying_rack` nebo `crude_drying_rack`; `biome`; `speed`                                                                                                                         |
| `pyrotech:fuel_modifier`                      | Pyrotech              | `target`, `bloomery` nebo `wither_forge`; `fuel`; `value`                                                                                                                                  |

Recept bloomery nebo wither forge potřebuje druhou položku v `pyrotech:bloomery_anvil` nebo `pyrotech:wither_forge_anvil` se stejným `name`, jinak se jeho bloom nedá vykovat. Recept odeberte z obou mostů. Položka `inherit: true` u záznamu bloomery také přidá recept wither forge a jeho recept kovadliny; jinak se nic nekopíruje. `fluidProduced` a `langKey` se vždy zapisují: tekutina nebo text, nebo `null` pro žádnou (`langKey` `null` vezme klíč ze vstupu). Most Worktable přidává recepty bez nástroje a `mirrored: false` brání tvarovanému receptu, aby sedl na svůj zrcadlový obraz.

Člen `inherit`, výchozí `false`, pokud není nastaven, také přidá recept do dalších stupňů, jako to dělá `inherit` v CraftTweaker. Kopie se jmenuje `<namespace>:<source machine>/<name>`, takže recept sušáku `rdpl:x` je `rdpl:drying_rack/x` v kamenné peci a `rdpl:stone_oven/drying_rack/x` v cihlové peci. Předává se jen recept kovadliny granite (na ironclad a obsidian), ironclad jen na obsidian. Recept bloomery dostane také svůj recept kovadliny wither forge s počtem úderů kladiva z konfigurace Pyrotech. Recept řezacího bloku se promění ve čtyři recepty kamenné pily, jeden na stupeň čepele, pojmenované `pyrotech:chopping_block/<name>_tier_0` až `_tier_3`, každý zkopírovaný do cihlové pily; dva balíčky přidávající recept řezacího bloku se stejnou cestou kolidují. Stupeň, jehož modul Pyrotech je vypnutý, se přeskočí.

Mosty `ic2:` se načtou jen pod experimentálním IndustrialCraft 2 a mosty `ic2classic:` jen pod IndustrialCraft 2 Classic, protože obě verze používají id módu `ic2` a každý most jmenuje třídu, kterou má jen jeho verze (viz [Možnosti balíčku](02-how-packs-work.md#možnosti-balíčku)). Výpadky Scrap Boxu `ic2:scrapbox_drops` nemají refresh: po odebrání si zbylé výpadky ponechají staré meze šance. Vestavěné recepty `extrautils2:furnace` kopírují vanilkové tavení, takže `remove` na tomto mostu je nikdy nezasáhne; odeberte je přes vanilkové tavení a most použijte jen k přidání receptů pouze pro pec.

### Vynechané stroje

*mosty receptů*

Tyto stroje nemají most, z uvedených důvodů.

| Rodina                                                    | Proč tu most není                                                            |
| --------------------------------------------------------- | ---------------------------------------------------------------------------- |
| Immersive Engineering tepelné zdroje                      | Předmět je klíčem mapy, takže není dvojice vstupu a výstupu, kterou jmenovat |
| Immersive Engineering dráty a recepty na pracovním stole  | Žijí ve vanilla registru výroby, takže most není potřeba                     |
| Mekanism plynové okolí                                    | Vstupem je id dimenze, takže není předmět ani plyn, který by šlo jmenovat    |
| Mekanism energizovaná pec                                 | Stroj nemá metodu add                                                        |
| IndustrialCraft 2 recyklátor, recepty                     | Stroj nedrží recepty, jen dva seznamy, které mají most                       |
| IndustrialCraft 2 odstraňování a plnění nádob s tekutinou | IndustrialCraft 2 pro ně nemá úložiště, stroje je odvozují samy              |
| IndustrialCraft 2 pec                                     | Čte vanilkové recepty pece, takže most není potřeba                          |
| IndustrialCraft 2 pokročilá výroba                        | Jsou to recepty stolu pro výrobu ve vanilla registru výroby                  |
| IndustrialCraft 2 Classic pec                             | Čte vanilkové recepty pece, takže most není potřeba                          |
| IndustrialCraft 2 Classic pokročilá výroba                | Jsou to recepty stolu pro výrobu ve vanilla registru výroby                  |
| IndustrialCraft 2 Classic registr rud a teleportérů       | Tabulka hodnot skeneru a seznam tříd dlaždic, ne recepty strojů              |
| Extra Utilities 2 pec, survivalist a overclock            | Používají vanilkové doby hoření, které mění obsluha paliv Forge              |
| Extra Utilities 2 generátory potion, enchant a culinary   | Každý počítá výstup z předmětu, takže neexistuje seznam, který by šel změnit |

### Řádky logu mostů

*mosty receptů*

Každý řádek jmenuje soubor nebo most, kterého se týká. Většina znamená, že RDPL přeskočila položku, volání nebo most, které řádek jmenuje; řádky označené info jsou jen informační.

| Řádek logu                                                                                                                              | Význam                                                                                                                                                                        |
| --------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Recipe bridge <id> needs an id like ie:crusher, ignoring it`                                                                           | Soubor mostu nemá `id`                                                                                                                                                        |
| `<file> needs class, add and list, ignoring it`                                                                                         | Souboru mostu chybí jeden ze tří povinných klíčů                                                                                                                              |
| `<file> sets machine without an adapter, ignoring it`                                                                                   | Klíč `machine` je uveden bez `adapter`                                                                                                                                        |
| `<file> sets adapter with class, add, list or refresh, ignoring it`                                                                     | Most s `adapter` uvádí také `class`, `add`, `list` nebo `refresh`                                                                                                             |
| `<file> names the adapter <name>, which this RDPL does not have or whose mod is not loaded, ignoring it`                                | Jméno adaptéru je neznámé, nebo jeho mód není načten                                                                                                                          |
| `<file> names an adapter and needs machine, ignoring it`                                                                                | Most s `adapter` nemá `machine`                                                                                                                                               |
| `The enderio_xml adapter has no machine <machine>, it knows <list>`                                                                     | Hodnota `machine` není jednou z `alloying`, `sagmilling`, `enchanting` nebo `slicing`                                                                                         |
| `Recipe bridge machine <machine> (enderio_xml): could not <what>: <cause>`                                                              | Ender IO odmítla seznam, odebrání nebo přidaný recept; položka se přeskočí                                                                                                    |
| `Machine recipes <file>: <reason>, skipping it`                                                                                         | Položka `enderio_xml` má špatný počet, neznámý předmět nebo kouzlo, prázdné jméno rudy nebo špatnou šanci                                                                     |
| `Recipe bridge <id>: the class <class> was not found, ignoring it`                                                                      | `class` není v načtených módech                                                                                                                                               |
| `Recipe bridge <id>: the class <class> cannot be used on this side, it needs <mod>`                                                     | Třída potřebuje mód, který na této straně není                                                                                                                                |
| `<file> needs list.field, ignoring it`                                                                                                  | `list` nemá `field`                                                                                                                                                           |
| `<file>: <part> needs exactly one of method and new, ignoring it`                                                                       | Volání uvádí buď `method` a `new` oba, nebo ani jedno                                                                                                                         |
| `<file>: then needs a method, ignoring the bridge's <part>`                                                                             | Položka `then` nemá `method`, nebo má `new`                                                                                                                                   |
| `<file>: argument <n> '<text>' is not name:kind, ignoring the bridge's <part>`                                                          | Položka `args` není `name:kind`                                                                                                                                               |
| `<file>: <arg> is <value>, which is not <kind>, skipping it`                                                                            | Hodnota položky strojového receptu nesedí na druh argumentu                                                                                                                   |
| `Recipe bridge <id>: adding entry <n> of <file> failed: <message>`                                                                      | Volání add vyhodilo chybu při přidávání té položky                                                                                                                            |
| `Recipe bridge <id>: refresh failed: <message>`                                                                                         | Volání `refresh` vyhodilo chybu                                                                                                                                               |
| `Recipe bridge <id>: list path <field> stops at <get> (no such method), ignoring it`                                                    | Metoda `get` na poli neexistuje                                                                                                                                               |
| `Recipe bridge <id>: list.field resolves to <class>, which is not a List, Map, Multimap or array, ignoring it`                          | Pole není druh seznamu, který RDPL umí číst                                                                                                                                   |
| `Recipe bridge <id>: a map store with new needs list.key, ignoring it`                                                                  | Úložiště mapy přidává přes `new` bez `key`                                                                                                                                    |
| `Recipe bridge <id>: an array store cannot grow, ignoring the add`                                                                      | Úložiště pole je plné, takže přidání se přeskočí                                                                                                                              |
| `Recipe bridge <id>: an array store cannot shrink, ignoring the removal`                                                                | Odebrání by zmenšilo úložiště pole                                                                                                                                            |
| `Recipe bridge <id>: cannot read <class> at <path>, so it is never matched`                                                             | Cestu vstupu nebo výstupu položky nelze přečíst, takže se nikdy neshoduje                                                                                                     |
| `<file> has a remove object with no usable input or output text, ignoring it`                                                           | Objekt `remove` neuvádí použitelný text vstupu ani výstupu                                                                                                                    |
| `Machine recipes <file> needs a bridge id like ie:crusher, ignoring it`                                                                 | Soubor `machine_recipes` nemá `bridge`                                                                                                                                        |
| `Machine recipes <file> skipped, bridge <id> needs <mod>`                                                                               | Info: chybí mód z `requires` mostu                                                                                                                                            |
| `Machine recipes <file> name the bridge <id>, which no pack or loaded mod provides, ignoring it`                                        | Žádný balíček ani načtený mód most nedodává                                                                                                                                   |
| `Machine recipes <file>: a remove entry names no input, output or shape, skipping it`                                                   | Položka `remove` nejmenuje ani `input`, ani `output`, ani `shape`                                                                                                             |
| `Recipe bridge <id> in <file> is already defined by <file>, ignoring it`                                                                | Dva balíčky definují stejné id mostu                                                                                                                                          |
| `Parsing error in shipped recipe bridge <id>, ignoring it: <message>`                                                                   | Soubor mostu dodaný s RDPL se nedá zpracovat                                                                                                                                  |
| `Could not read the recipe bridges shipped with RDPL: <message>`                                                                        | Mosty dodané s RDPL nešly přečíst                                                                                                                                             |
| `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`                                      | Info: výměna nechala položky rud mostu beze změny                                                                                                                             |
| `Recipe bridge <id>: list.by key needs list.field to resolve to a Map, but it resolves to <class>, ignoring it`                         | `list.by` je nastaveno na poli, které není mapa                                                                                                                               |
| `Recipe bridge <id>: list.kind forge_registry needs list.field to resolve to a Forge registry, but it resolves to <class>, ignoring it` | `list.kind` je nastaveno na poli, které není Forge registr                                                                                                                    |
| `Recipe bridge <id>: the Forge registry has no names, ids and owners tables this RDPL can edit, ignoring it`                            | Vnitřní tabulky registru se nenašly, takže ho nelze upravit                                                                                                                   |
| `Recipe bridge <id>: registering <entry> in the Forge registry failed: <message>`                                                       | Registr odmítl přidaný objekt                                                                                                                                                 |
| `Recipe bridge <id>: putting <name> back into the Forge registry failed: <message>`                                                     | Reload nemohl vrátit odebranou položku registru                                                                                                                               |
| `Recipe bridge <id>: list.sort needs a List store, ignoring it`                                                                         | `list.sort` je nastaveno na úložišti, které není seznam                                                                                                                       |
| `Recipe bridge <id>: list.sort path <path> does not give a number on <class>, ignoring the sort`                                        | Cesta řazení končí na něčem, co není číslo, takže pořadí zůstane                                                                                                              |
| `<file> sets list.by with list.kind, ignoring it`                                                                                       | `list` nastavuje zároveň `by` a `kind`                                                                                                                                        |
| `<file> sets refresh_with without refresh, ignoring it`                                                                                 | Most dává hodnoty pro volání `refresh`, které nemá                                                                                                                            |
| `Machine recipes <file>: remove all does not work on the adapter bridge <id>, ignoring it`                                              | `{ "all": true }` byl použit na mostu s `adapter`                                                                                                                             |
| `The <adapter> adapter has no machine <machine>, it knows [<list>]`                                                                     | U `appliedenergistics2_native`, `chisel_native`, `draconicevolution_native`, `industrialforegoing_native`, `ic2classic_native` nebo `extrautils2_native` není `machine` známý |
| `Recipe bridge machine <machine> (<adapter>): could not <what>: <cause>`                                                                | Stejný řádek jako u `enderio_xml`, zapisuje ho každý adaptér, když mód odmítl nebo volání selhalo                                                                             |
| `<where>: <why>, skipping it`                                                                                                           | Položka adaptéru Chisel, Draconic Evolution nebo Industrial Foregoing byla odmítnuta, například kvůli existující skupině nebo špatné výšce                                    |
| `Tinkers material in <file> needs a lowercase id with no spaces, got '<id>', skipping it`                                               | Položka `tinker_materials` má špatné `id`                                                                                                                                     |
| `Tinkers material <id> in <file> already exists, skipping it`                                                                           | Tinkers už má materiál s tímto id                                                                                                                                             |
| `Tinkers material <id> in <file> names the fluid <fluid>, which is not registered, skipping the material`                               | `fluid` materiálu není registrovaná tekutina                                                                                                                                  |
| `Tinkers refused material <id> from <file>, see the Tinkers log`                                                                        | Tinkers materiál nepřijal, podrobnosti jsou v logu Tinkers                                                                                                                    |
| `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`                                                   | Jméno v `traits` není vlastnost Tinkers; ostatní vlastnosti platí dál                                                                                                         |
| `Mekanism infusion type in <file> needs a name and a texture, skipping it`                                                              | Položka `infusion_types` nemá `name` nebo `texture`                                                                                                                           |
| `Mekanism infusion type <name> in <file> already exists, skipping it`                                                                   | Mekanism už má typ s tímto jménem                                                                                                                                             |
| `Mekanism infusion type <name> in <file>: could not register it: <cause>`                                                               | Mekanism typ odmítl                                                                                                                                                           |
| `Mekanism infusion type <name> in <file> has an item without a known item or an amount of 1 or more, skipping it`                       | Položka v `items` má neznámý předmět nebo špatný `amount`; typ se přesto zaregistruje                                                                                         |
| `Mekanism infusion types: Mekanism has no class <class>, so no infusion type is registered`                                             | Mekanism na této straně nemá třídy API infuze, takže se nezaregistruje žádný typ                                                                                              |

## Seznam složek

*reference*

Každá složka s plnou cestou a odkazem na sekci, která ji popisuje, je v [Kam patří soubory](01-getting-started.md#kam-patří-soubory).

## Příkazy

*reference*

### Tvoje vlastní příkazy

*příkazy*

`/rdpl` běží na tvém vlastním počítači a nepotřebuje žádná oprávnění, protože vše, čeho se dotýká, je tvé. Znovunačtení znovu prohledá složku, kterou vlastníš, znovu použije tvá [přepsání vlastností](03-blocks-and-items-2.md#přepsání-vlastností) na tvou vlastní kopii bloků a předmětů a obnoví tvé vlastní zdroje; nedosáhne na žádný server, takže kopie serveru se načte znovu pomocí `/rdplserver reload`. Ve hře pro jednoho hráče jsou oba jedním počítačem, takže `/rdpl reload` znovu načte také tabulky kořisti, pokroky a funkce integrovaného serveru, stejně jako vanilkové znovunačtení. Funguje na jakémkoli serveru, ať už mód má, nebo ne.

| Příkaz                                                                                        | Úroveň    | Co dělá                                                                                                                                                                                                                         |
| --------------------------------------------------------------------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | žádná     | Každý načtený balíček, jeho priorita a co obsahuje. Kliknutím na balíček v něm vyhledáš soubor                                                                                                                                  |
| `/rdpl which <namespace:path>`                                                                | žádná     | Který balíček poskytuje daný soubor a které balíčky zastiňuje                                                                                                                                                                   |
| `/rdpl reload`                                                                                | žádná     | Znovu prohledá složku, znovu použije vaše přepsání vlastností a obnoví vaše vlastní zdroje. Na žádný server nedosáhne, takže kopii serveru načte `/rdplserver reload`; recepty vyžadují restart                                 |
| `/rdpl reload <group>`                                                                        | žádná     | Znovu načíst jen jeden druh: `textures`, `models`, `languages`, `sounds` nebo `shaders`                                                                                                                                         |
| `/rdpl unused`                                                                                | žádná     | Soubory ve tvých balíčcích, které si zatím nikdo nevyžádal, obvykle překlep v cestě                                                                                                                                             |
| `/rdpl config unused`                                                                         | žádná     | Soubory voleb v `rdploader/config`, které už žádný nainstalovaný balíček nedefinuje                                                                                                                                             |
| `/rdpl config prune`                                                                          | žádná     | Tyto soubory smazat                                                                                                                                                                                                             |
| `/rdpl pixelmap <namespace:path>`                                                             | žádná     | Co z [pixelové mapy](03-blocks-and-items-1.md#textury-zapsané-jako-pixelové-mapy) vzešlo, znak po znaku                                                                                                                         |
| `/rdpl biome list`                                                                            | žádná     | Každý biom, který se může generovat, a jeho id                                                                                                                                                                                  |
| `/rdpl biome list all`                                                                        | žádná     | Totéž, včetně biomů, které nic nemůže vygenerovat                                                                                                                                                                               |
| `/rdpl biome here`                                                                            | žádná     | Biom, ve kterém stojíš                                                                                                                                                                                                          |
| `/rdpl dumpregistry`                                                                          | serverová | Propojeno. Zapíše id každého bloku a předmětu s metadaty a výchozím NBT do `rdpl-registry.txt` ve složce serveru                                                                                                                |
| `/rdpl biome find <name>`                                                                     | serverová | Propojeno. Předá se do `/rdplserver biome find`, jediné strany, která zná seed                                                                                                                                                  |
| `/rdpl team`                                                                                  | žádná     | Strany, které balíček postavil, každá vlastní barvou, na které z nich jsi a kdo každou vede                                                                                                                                     |
| `/rdpl team join [name]`                                                                      | žádná     | Připojit se ke straně. Nabízejí se jen strany, které balíček nechává otevřené; stranu složenou z mobů nelze vstoupit. Když jméno vynecháš, zařadí tě na stranu s nejméně hráči mezi těmi, které přijímají hráče podle `balance` |
| `/rdpl team leave`                                                                            | žádná     | Opustit stranu, na které jsi                                                                                                                                                                                                    |
| `/rdpl team vote <player>`                                                                    | žádná     | Hlasovat, kdo povede tvou stranu, kde balíček volí vedoucího hlasováním. Při shodě hlasů nevede nikdo                                                                                                                           |
| `/rdpl team claim`                                                                            | žádná     | Převzít vedení své strany, kde to balíček dovoluje a nikdo na straně vedení nemá                                                                                                                                                |
| `/rdpl round start`                                                                           | žádná     | Spustit kolo, kde ho balíček drží v lobby (`opens.by`). Pro vedoucího strany nebo operátora                                                                                                                                     |
| `/rdpl round reset`                                                                           | žádná     | Resetovat probíhající kolo, nebo svolat hlasování o něm, jak povoluje `reset` balíčku. Pro vedoucího strany, hráče na straně, které balíček dovolí svolat hlasování, nebo operátora                                             |
| `/rdpl round vote yes`, `no`                                                                  | žádná     | Hlasovat v probíhajícím hlasování o resetu kola. Pro hráče na straně                                                                                                                                                            |
| `/rdpl team members [side]`                                                                   | žádná     | Propojeno. Hráči na každé straně, nebo na jmenované straně                                                                                                                                                                      |
| `/rdpl team join <side> <player>`                                                             | serverová | Propojeno. Hned zařadí hráče na stranu a spustí `team_join`. Pro operátora                                                                                                                                                      |
| `/rdpl round end`                                                                             | serverová | Propojeno. Ukončí běžící kolo běžným ukončením a spustí `round_end`. Pro operátora                                                                                                                                              |
| `/rdpl round scores`                                                                          | žádná     | Propojeno. Skóre každé strany v tomto kole                                                                                                                                                                                      |
| `/rdpl intro [player] [now]`                                                                  | žádná     | Propojeno. Přehraje úvod při dalším připojení, nebo s `now` hned. Jiný hráč vyžaduje operátora                                                                                                                                  |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | serverová | Propojeno. Předá se slovo od slova do `/rdplserver`, které rozhoduje, viz tabulka níže                                                                                                                                          |

**Které serverové podpříkazy jsou propojené a proč ostatní ne.** Serverový podpříkaz dostane průchozí předání přesně tehdy, když klient pro to jméno nemá vlastní význam: `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` a `game` mohou znamenat jedině serverové, takže je `/rdpl` předá dál. Šest, které má i klient, `reload`, `list`, `which`, `unused`, `config` a `biome`, si ponechává svůj vlastní význam pro tvé balíčky a tvého klienta a jejich přeposílání by ho vzalo. `biome find` je jediná část sdíleného názvu, která stejně patří serveru, protože jen server zná seed světa, takže se předává tato jediná forma, zatímco `biome list` a `biome here` zůstávají u tebe. Tím je také rozhodnuto o oprávnění: rozhoduje vlastní kontrola operátora na serveru a klient ji nemůže ošidit ani mu nelze podstrčit vymyšlenou odpověď.

**`/rdpl` dosáhne i na serverový příkaz.** Cokoli si `/rdpl` nevyřídí samo, tedy `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` a `game`, se předá rovnou do `/rdplserver` a nabídne se v doplňování tabulátorem, takže ve hře pro jednoho hráče stačí psát jeden příkaz. Předá se slovo od slova a server rozhodne jako vždy, včetně oprávnění, takže psaním kratšího jména se nic neotevírá. Podpříkazy, které mají oba, `reload`, `list`, `which`, `unused`, `biome` a `config`, zůstávají u `/rdpl` a znamenají klientovy vlastní balíčky. `biome find` je jediná výjimka uvnitř sdíleného názvu: jen server zná seed světa, takže se předává tato forma, zatímco `biome list` a `biome here` odpovídají z tvého vlastního klienta.

**Každodenní úpravy:** `/rdpl reload textures` je ve velkém modpacku mnohem rychlejší než F3+T. F3+T stále funguje a znovu načte vše. Prosté `/rdpl reload` použij, když soubor *přidáš* nebo *smažeš*, protože to mění, co složka obsahuje.

### Příkazy serveru

*příkazy*

Na dedikovaném serveru dělá `/rdplserver` totéž pro vlastní kopii složky na serveru. Sloupec Úroveň je úroveň oprávnění, kterou odesílatel potřebuje: `3` je operátor, `2` připouští i příkazové bloky, `0` je kterýkoli hráč a `4` je nad operátorem a nedosáhne na nikoho. Pod operátorem jsou otevřené jen `intro`, `team`, `card`, `data` a tři formy `goto` a `goto` je ten, který může balíček přesunout.

#### Balíčky a soubory

*příkazy serveru*

| Příkaz                                                                        | Úroveň | Co dělá                                                                                                                                                                                                                                                                       |
| ----------------------------------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3      | Znovu prohledat složku serveru a znovu načíst složky z tabulky níže                                                                                                                                                                                                           |
| `/rdplserver list`                                                            | 3      | Každý balíček, který server načetl, jeho priorita a co obsahuje                                                                                                                                                                                                               |
| `/rdplserver which <namespace:path>`                                          | 3      | Který balíček poskytuje daný soubor a které balíčky zastiňuje                                                                                                                                                                                                                 |
| `/rdplserver unused`                                                          | 3      | Soubory v balíčcích serveru, které si zatím nikdo nevyžádal                                                                                                                                                                                                                   |
| `/rdplserver config unused`                                                   | 3      | Soubory voleb v `rdploader/config`, které už žádný nainstalovaný balíček nedefinuje                                                                                                                                                                                           |
| `/rdplserver config prune`                                                    | 3      | Tyto soubory smazat                                                                                                                                                                                                                                                           |
| `/rdplserver dumpregistry`                                                    | 3      | Zapíše id každého bloku a předmětu s metadaty, variantami a výchozím NBT do `rdpl-registry.txt` ve složce serveru a odpoví cestou a počty                                                                                                                                     |
| `/rdplserver weight [player]`                                                 | 3      | Vypíše nesenou váhu hráče, limit, stupeň a rychlost pohybu, nebo oznámí, že váhy předmětů jsou vypnuté                                                                                                                                                                        |
| `/rdplserver weight held`                                                     | 3      | Vypíše váhu předmětu v hlavní ruce: jednoho kusu, celého stacku a samotného předmětu, pokud je to kontejner, který počítá svůj obsah                                                                                                                                          |
| `/rdplserver locks [player]`                                                  | 3      | Vypíše, které skupiny [zámků předmětů](04-crafting-loot-and-trade.md#zámky-předmětů) jsou pro hráče otevřené a kolik receptů jim brání [zámky receptů](04-crafting-loot-and-trade.md#zámky-receptů) (prvních deset podle jména). Když nejsou definované žádné zámky, řekne to |
| `/rdplserver ender <player> list`                                             | 3      | Vypíše sloty [ender úložiště](03-blocks-and-items-1.md#kontejnery) hráče, ať je online, nebo ne                                                                                                                                                                               |
| `/rdplserver ender <player> give`                                             | 3      | Přesune stack předmětu v hlavní ruce do ender úložiště hráče, nejdřív ho sloučí s odpovídajícími stacky, a když není místo, řekne to                                                                                                                                          |
| `/rdplserver ender <player> take <slot>`                                      | 3      | Přesune stack v tom slotu (počítáno od 1) do tvého inventáře; co se nevejde, zůstane ve slotu                                                                                                                                                                                 |
| `/rdplserver ender <player> clear [slot]`                                     | 3      | Vyprázdní ten slot, nebo celé úložiště bez slotu                                                                                                                                                                                                                              |
| `/rdplserver scriptdata list world`                                           | 3      | Vypíše klíče [skriptovacích dat](09-control-1.md#skriptování) světa. Když jsou prázdná, řekne to                                                                                                                                                                              |
| `/rdplserver scriptdata list player <player>`                                 | 3      | Vypíše klíče skriptovacích dat toho online hráče                                                                                                                                                                                                                              |
| `/rdplserver scriptdata list team <team>`                                     | 3      | Vypíše klíče skriptovacích dat toho týmu. Tým musí být takový, který balíček definuje                                                                                                                                                                                         |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3      | Vypíše hodnotu jednoho klíče: text, číslo, nebo true či false. Odmítne se, když klíč není nastaven                                                                                                                                                                            |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3      | Odstraní jeden klíč. Odmítne se, když klíč není nastaven                                                                                                                                                                                                                      |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3      | Odstraní každý klíč toho rozsahu                                                                                                                                                                                                                                              |
| `/rdplserver diet <player> [get]`                                             | 3      | Vypíše, kolik různých jídel má hráč v paměti stravy a kolik jídel kdy snědl. Odmítnuto, když žádný balíček nedefinuje [dietu](04-crafting-loot-and-trade.md#pestrost-jídla)                                                                                                   |
| `/rdplserver diet <player> reset`                                             | 3      | Vrátí snědená jídla hráče do výchozího stavu a potom vypíše nové počty                                                                                                                                                                                                        |
| `/rdplserver hearts <player> [get]`                                           | 3      | Vypíše aktuální srdce hráče a jeho maximální zdraví                                                                                                                                                                                                                           |
| `/rdplserver hearts <player> reset`                                           | 3      | Vrátí počítadla srdcí hráče na počáteční srdce stejně jako reset kola: počítadla ztrát zůstanou, ostatní se vynulují. Potom vypíše nová srdce                                                                                                                                 |
| `/rdplserver exposure <player> [get]`                                         | 3      | Vypíše každou [expozici](05-creatures-and-hazards-2.md#expozice) s aktuální úrovní hráče a jeho nejvyšší úrovní. Odmítnuto, když žádný balíček nedefinuje expozici                                                                                                            |
| `/rdplserver exposure <player> reset`                                         | 3      | Vynuluje každou úroveň expozice a časovač poškození hráče. Hráč, který ještě stojí ve zdroji, dostane úroveň zpět při dalším skenu                                                                                                                                            |
| `/rdplserver schedule list`                                                   | 3      | Vypíše každý [plán](05-creatures-and-hazards-1.md#časovače) s jeho id, funkcí, kterou spouští, a kdy poběží příště: za kolik ticků, poté denně u plánu `at`, nebo už nikdy u jednorázového plánu, který proběhl. Id je `id` souboru, nebo název souboru, když žádné nemá      |
| `/rdplserver schedule run <id>`                                               | 3      | Spustí funkci toho plánu hned jako server, bez ohledu na jeho podmínky, a jeho časovač nechá, jak byl                                                                                                                                                                         |

`/rdplserver reload` nejdřív znovu prohledá složku, potom načte znovu složky v této tabulce a přidá, odebere a přepočítá úrovně [příkazů balíčku](#příkazy-balíčku). Vše ostatní se načte jednou při startu serveru, takže změna vyžaduje restart. Složky receptů patří do této druhé skupiny: `recipes`, `recipe_swaps`, `craft_rules` a `recipe_removals` se použijí, když hra sestavuje recepty při startu, a reload to znovu nespouští. `recipe_locks` je jediná složka receptů, která se načítá znovu.

| Složky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Načte se znovu při `/rdplserver reload`                                                                                                                                                             |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Ano, hra si načte znovu své vlastní kopie                                                                                                                                                           |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Ano, načte se při prohledání složky                                                                                                                                                                 |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `recipe_bridges`, `machine_recipes`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Ano, každá se reloadem načte znovu                                                                                                                                                                  |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Ano, každá se po prohledání složky načte znovu                                                                                                                                                      |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | Ne, čtou se při startu a potřebují restart                                                                                                                                                          |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Ano, generátory se spustí znovu. Změna souborů `items`, `blocks`, `recipes`, `furnace` nebo `oredict`, které zapisují, vyžaduje restart; viz [Generátory](04-crafting-loot-and-trade.md#generátory) |

#### Svět a generování

*příkazy serveru*

| Příkaz                                    | Úroveň | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3      | Průběžné součty zablokovaného generování rud podle módu a typu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver generators`                  | 3      | Průběžné součty zablokovaných generátorů světa podle módu a typu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome`                       | 3      | Každý biom, který se na serveru může generovat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver biome list [all]`            | 3      | Totéž s id každého biomu a `all` zahrnuje i ty, které nic nemůže vygenerovat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver biome here`                  | 3      | Biom, ve kterém stojíš, potom oblast jeskyně (nebo `none`) a struktury tam. Konzole nikde nestojí, takže místo toho vyžádá hráče                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome here <player>`         | 3      | Biom, oblast jeskyně a struktury u daného hráče, což je forma, kterou potřebují konzole a skript                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome find <name>`           | 3      | Nejbližší místo, kde se biom generuje, bez generování chunků při hledání                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver dimensions`                  | 3      | Každá dimenze, včetně těch, které přidaly balíčky, každá s druhým řádkem svých vlastností (gravitace, poškození pádem, gravitace šípů, délka dne, déšť, sníh), svých prostředí a toho, které se používá, své sezóny a dne, a zda její soubor překrývá existující dimenzi, nebo zda je dimenze vlastní balíčku                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver vein <entry> [radius]`       | 3      | Kde má položka worldgenu tvaru `vein` podle seedu své žíly do vzdálenosti tolika chunků (1 až 64, výchozí 8) od místa spuštění, od nejbližší, ať tyto chunky už existují, nebo ne. `/rdpl vein` na něj přesměrovává                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3      | Bez `grow` vypíše rostoucí strom na tom základu nebo sazenici, nebo na libovolném bloku, který ten strom postavil: jeho pravidlo nebo sazenici, vybraný tvar s jeho otočením a zrcadlením, dosavadní krok z celkového počtu, výšku a šířku konečného tvaru, fázi, režim, postup k dalšímu kroku, věk, poslední důvod, proč nerostl, kolik bloků vlastní a ztratil, a kolik kmenů leží volně mimo kmen (0, když je strom pevný). Pokácený strom řekne, kolik listí ještě musí uvolnit. Když tam žádný není, řekne `no tree at x y z`. `grow n` (výchozí 1, nejvíc 64) provede n kroků naráz, nejdřív fáze sazenice, bez testu šance, světla nebo podmínek; místo se pořád kontroluje. U sazenice odpovídající se `trees` a bez stromu první `grow` strom spustí |

#### Příkazy bran

*příkazy serveru*

| Příkaz                                    | Úroveň | Co dělá                       |
| ----------------------------------------- | ------ | ----------------------------- |
| `/rdplserver gate list`                   | 3      | Každá brána a zda je otevřená |
| `/rdplserver gate check <player>`         | 3      | Kterými branami hráč prošel   |
| `/rdplserver gate grant <player> <gate>`  | 3      | Otevře bránu hráči            |
| `/rdplserver gate revoke <player> <gate>` | 3      | Znovu ji zavře                |

#### Příkazy synchronizovaných dat

*příkazy serveru*

`<target>` je `world`, nebo hráč: jméno, nebo selektor, který vybere jednoho hráče. `<team>` je název týmu v scoreboardu. `<name>` je název hodnoty. Každý příkaz odpoví v chatu a nastavení, které pravidla odmítnou, to řekne tam i v logu.

| Příkaz                                                   | Úroveň | Co dělá                                                                                                                                                                       |
| -------------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2      | Nastaví deklarovanou hodnotu, typu, s jakým byla deklarována. Text může obsahovat mezery                                                                                      |
| `/rdplserver data set <target> <name> <type> <value>`    | 2      | Nastaví hodnotu s uvedeným typem: `text`, `number` nebo `bool`. Jméno bez souboru typ potřebuje a jméno se souborem potřebuje svůj typ. Bool je `true`, `false`, `1` nebo `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2      | Přičte číslo k číselné hodnotě, počítáno od její výchozí hodnoty nebo 0. Hodnota, která není číslo, se odmítne                                                                |
| `/rdplserver data remove <target> <name>`                | 2      | Odstraní hodnotu, takže znovu ukáže výchozí, nebo nic                                                                                                                         |
| `/rdplserver data get <target> <name>`                   | 2      | Řekne, co čtení dá: pro hráče jeho vlastní hodnotu, pak hodnotu jeho týmu, pak hodnotu světa, pak výchozí; pro svět jeho hodnotu, pak výchozí                                 |
| `/rdplserver data list [target]`                         | 2      | Vypíše hodnoty nastavené pro cíl, bez něj pro svět. Výchozí hodnoty se nevypisují                                                                                             |
| `/rdplserver data team <team> set <name> <value>`        | 2      | Nastaví deklarovanou hodnotu pro tým, typu, s jakým byla deklarována. Tým, který neexistuje, se odmítne                                                                       |
| `/rdplserver data team <team> set <name> <type> <value>` | 2      | Nastaví hodnotu týmu s uvedením jejího typu, jako u hráče                                                                                                                     |
| `/rdplserver data team <team> add <name> <amount>`       | 2      | Přičte číslo k číselné hodnotě týmu, počínaje jeho výchozí hodnotou nebo 0                                                                                                    |
| `/rdplserver data team <team> remove <name>`             | 2      | Odebere hodnotu týmu, takže jeho členům se znovu ukáže hodnota světa, jeho výchozí hodnota, nebo nic. Funguje i pro tým, který už neexistuje                                  |
| `/rdplserver data team <team> get <name>`                | 2      | Řekne vlastní hodnotu týmu, potom výchozí                                                                                                                                     |
| `/rdplserver data team <team> list`                      | 2      | Vypíše hodnoty nastavené pro tým. Výchozí hodnoty se nevypisují                                                                                                               |

#### Příkazy průchodů

*příkazy serveru*

| Příkaz                                                           | Úroveň | Co dělá                                                                                                                                                                                                                     |
| ---------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <hráč>`                                | 2      | Zastávky v seznamu hráče                                                                                                                                                                                                    |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2      | Přidá průchod na dané pozici do seznamu, který určuje jeho `scope`: globální seznam pro globální průchod, seznam týmu hráče pro průchod `team`, jinak vlastní seznam hráče. Dimenze je dimenze odesílatele, když se vynechá |
| `/rdplserver portway forget <hráč> <x> <y> <z> [dimenze]`        | 2      | Odebere jednu zastávku ze seznamu hráče                                                                                                                                                                                     |
| `/rdplserver portway forget <hráč> all`                          | 2      | Vyprázdní seznam hráče                                                                                                                                                                                                      |
| `/rdplserver portway forget <hráč> network <název>`              | 2      | Odebere zastávky jedné sítě                                                                                                                                                                                                 |
| `/rdplserver portway global list`                                | 2      | Zastávky, které zná každý hráč, tedy průchody s nastaveným `global`                                                                                                                                                         |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2      | Odstraní jednu zastávku ze sdíleného globálního seznamu; místo pozice fungují `all` a `network <name>`                                                                                                                      |
| `/rdplserver portway team <name> list`                           | 2      | Zastávky, které tým sdílí                                                                                                                                                                                                   |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2      | Odebere jednu zastávku ze seznamu týmu; místo pozice fungují `all` a `network <name>`                                                                                                                                       |
| `/rdplserver portway send <hráč> <x> <y> <z> [dimenze]`          | 2      | Pošle hráče k průchodu na dané pozici, s přenášením, zvuky, částicemi a kartou příchodu, bez brány, ceny a čekání                                                                                                           |
| `/rdplserver portway cooldown <hráč> <sekundy>`                  | 2      | Nastaví, jak dlouho musí hráč čekat na další cestu. `0` ho smaže                                                                                                                                                            |

#### Příkazy předgenerování

*příkazy serveru*

| Příkaz                                | Úroveň | Co dělá                                                                                                                                   |
| ------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3      | Vytvoří všechny chunky v daném počtu chunků od místa, kde příkaz spustíš. Viz [Předgenerování](07-generating-the-world.md#předgenerování) |
| `/rdplserver pregen <radius> relight` | 3      | Spustí jen průchod osvětlení nad již existující krajinou                                                                                  |
| `/rdplserver pregen status`           | 3      | Jak daleko běh pokročil                                                                                                                   |
| `/rdplserver pregen stop`             | 3      | Ukončí ho                                                                                                                                 |

#### Hráči, týmy a kola

*příkazy serveru*

| Příkaz                                                                                   | Úroveň | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0      | Nechá úvod světa znovu přehrát při dalším připojení, nebo ho s `now` přehraje hned, stejně jako volání skriptu `rdpl.playIntro()`. Bez hráče jde o tebe a spustit ho smí kterýkoli hráč. Pojmenování jiného hráče vyžaduje úroveň 3. `now` nic nedělá u hráče na vanilla klientu, u hráče, který intro už čte, nebo u hráče bez stránky                                                                                                                                                              |
| `/rdplserver sneak [on\|off]`                                                            | 0      | Zapne nebo vypne přikrčovací růst pro sebe tam, kde má prostředí `growth.sneak.toggle` (samotné slovo nic nepřepne); jinde jen oznámí, že účinek je vypnutý. Může ho spustit kterýkoli hráč                                                                                                                                                                                                                                                                                                          |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0      | Totéž jako výše uvedené tvary `/rdpl team`, které se sem předávají                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver round start`                                                                | 0      | Totéž jako `/rdpl round start`, které se sem předává                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0      | Totéž jako výše uvedené tvary `/rdpl round`, které se sem předávají                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver card <rule> [players]`                                                      | 2      | Ukáže [pravidlo karty](08-game-modes.md#karty) uvedeným hráčům, nebo tobě, podle jeho id nebo názvu souboru. `when`, `repeat` a `cooldown` se přeskočí                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver card <rule> [players] key=value...`                                         | 2      | Jako příkaz výše, a každé `key=value` nahradí `{key}` v titulku a řádcích karty. Slova za dvojicí bez `=` patří k její hodnotě                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver talk <number>`                                                              | 0      | Vybere odpověď podle čísla v otevřeném dialogu. Spouštějí ho klikací odpovědi vanilla klienta. [Dialogy](08-game-modes.md#dialogy)                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2      | Otevře dialog uvedeným hráčům s uvedenou entitou jako mluvčím, podle id dialogu nebo názvu souboru. Mluvčí musí být ve stejném světě a nejvýše 8 bloků daleko. [Dialogy](08-game-modes.md#dialogy)                                                                                                                                                                                                                                                                                                   |
| `/rdplserver team members [side]`                                                        | 0      | Hráči na každé straně, nebo na jediné pojmenované, v barvě strany. Strana bez hráčů to řekne. Totéž jako `/rdpl team members`, jemuž se příkaz předává                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver team join <side> <player>`                                                  | 3      | Hned přidá hráče na stranu stejným připojením, jaké použije vlastní `team join` hráče, takže se spustí `team_join`. Připojí se okamžitě, i když kolo běží. Odmítne se u neznámé strany nebo strany, kterou balíček ponechá zavřenou                                                                                                                                                                                                                                                                  |
| `/rdplserver team set <player> [side]`                                                   | 3      | Hned zařadí hráče na stranu stejným připojením jako `team join <side> <player>`, takže se pro stranu, kterou opouští, spustí `team_leave` a pro novou `team_join`. Bez strany jde hráč na nejmenší stranu, čímž se týmy vyrovnají. Odmítne se u neznámé strany nebo strany, kterou balíček ponechá zavřenou                                                                                                                                                                                          |
| `/rdplserver team remove <player>`                                                       | 3      | Odebere hráče z jeho strany, takže se spustí `team_leave`. Když hráč není na žádné straně, řekne to                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver round end`                                                                  | 3      | Ukončí běžící kolo běžným ukončením, takže se připíšou body, ukážou výsledky a spustí se `round_end`. Odmítne se, když žádné kolo neběží, nebo když ho drží lobby                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver round scores`                                                               | 0      | Skóre každé strany v tomto kole, jeden řádek na stranu v její barvě, s výpisem každého bodového cíle kola. Totéž jako `/rdpl round scores`, jemuž se příkaz předává                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver raid list`                                                                  | 3      | Každý probíhající nájezd v libovolné dimenzi: jeho nájezd, druh cíle, dimenze, pozice a vlna                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver raid stop [raid\|player]`                                                   | 3      | Zastaví probíhající nájezdy. Bez pojmenování zastaví všechny, s pojmenovaným nájezdem ten jeden, s pojmenovaným hráčem nájezdy na něj nebo na jeho základnu. Zastavený nájezd skončí bez vítězství i porážky                                                                                                                                                                                                                                                                                         |
| `/rdplserver raid <raid> [hráč nebo x y z]`                                              | 3      | Spustí [nájezd](08-game-modes.md#nájezdy) daného názvu na hráči, na pozici nebo, bez obojího, na vás, bez vesnice. Odmítne se, dokud v dosahu `reach` probíhá jiný nájezd                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver raid <raid> base [hráč]`                                                    | 3      | Spustí [nájezd](08-game-modes.md#nájezdy) daného názvu na základně hráče nebo, bez hráče, na vaší vlastní, jak popisují [Nájezdy na základny a hráče](08-game-modes.md#nájezdy-na-základny-a-hráče). Odmítne se, když žádná základna nevyhovuje nebo na základně toho hráče už probíhá nájezd                                                                                                                                                                                                        |
| `/rdplserver raid <raid> player <hráč>`                                                  | 3      | Spustí [nájezd](08-game-modes.md#nájezdy) daného názvu na tomto hráči, ať stojí kdekoli. Odmítne se, když na tomto hráči už probíhá nájezd                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver environment [<dimension> <name>]`                                           | 2      | Přepne dimenzi na jedno z jejích [prostředí](06-the-world-1.md#prostředí), nebo jí pomocí `default` vrátí vlastní podobu. Samotný vypíše každou dimenzi s prostředími a to, které právě používá                                                                                                                                                                                                                                                                                                      |
| `/rdplserver season <dimension> [name]`                                                  | 2      | Ukáže aktuální [sezónu](06-the-world-1.md#roční-období) dimenze s jejím dnem a místem v roce. S názvem posune hodiny dimenze na první den té sezóny: dimenze na `ownDay` mění jen svůj počet dnů, ta na `worldTime` posune počet dnů hlavního světa, a tím i každou dimenzi na těchto hodinách, a ta na `totalTime` odmítne, protože tenhle čas nelze nastavit. `/rdplserver environment` bez argumentů navíc ukončí každý řádek sezónou a dnem dimenze. Změna prostředí se projeví do jedné sekundy |
| `/rdplserver portal list <player>`                                                       | 2      | Portál, který si hráč pamatuje pro každou dimenzi, a portály každé načtené dimenze, které hráč zapálil                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2      | Dá hráči zapomenout zapamatovaný portál té dimenze, nebo každé dimenze bez argumentu či s `all`, takže další přechod najde nebo postaví nový od nuly. Hráč musí být online                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver reset`                                                                      | 3      | Vrátí mapu do stavu, v jakém ji nechává konec kola: všichni jsou zadrženi, entity smeteny, skóre vymazáno, spuštěno `resetRuns`, hráči přesunuti na `resetSendsTo` a propuštěni a otevře se kolo s úvodním počtem, jak popisují nastavení resetu v části [Předgenerování](07-generating-the-world.md#předgenerování). Z `/rdpl` se nepředává                                                                                                                                                         |
| `/rdplserver ownership sweep [dimension]`                                                | 3      | Načte každý uložený chunk, jeden za tik, aby se uvolnění nebo odstranění bloků zaniklých stran dostalo i do chunků, kam nikdo nechodí. Bez dimenze projde všechny dimenze, pak přepočítá, kolik bloků drží každý vlastník, a zapomene zaniklé vlastníky, kteří žádné nedrží; s dimenzí projde jen tu jednu a nic nepřepočítává. Restart naváže tam, kde skončil                                                                                                                                      |
| `/rdplserver ownership status`                                                           | 3      | Jak daleko se průchod dostal                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver ownership cancel`                                                           | 3      | Zastaví průchod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver claim`                                                                      | 0      | Zabere chunk, ve kterém stojíš, pro tvou stranu, nebo pro tebe, podle `claimWho`. Potřebuje `command` v `methods`; úroveň je `commandLevel`                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver claim <radius>`                                                             | 0      | Zabere každý volný chunk ve čtverci o tolik chunků kolem tebe, nejvýš do `commandRadius`. Obsazené chunky se přeskočí a počítají se v odpovědi; celý příkaz se odmítne, pokud by čtverec přesáhl limit                                                                                                                                                                                                                                                                                               |
| `/rdplserver claim for <team or player>`                                                 | 2      | Zabere chunk, ve kterém stojíš, pro jinou stranu nebo hráče, bez limitu, `mustTouch`, `minDistance` a `spawnRadius`. Potřebuje `opLevel` i úroveň příkazu                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim`                                                                    | 0      | Uvolní chunk, ve kterém stojíš, pokud je tvůj. Operátoři tímto způsobem smějí uvolnit chunk jiného vlastníka                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver unclaim <radius>`                                                           | 0      | Uvolní tvé chunky ve čtverci o tolik chunků kolem tebe                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver unclaim all`                                                                | 0      | Uvolní každý chunk, který drží tvoje strana, nebo ty                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claims`                                                                     | 0      | Vypíše tvé zábory podle dimenze a chunku, seskupené do řad, s počtem a limitem                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver claims <team or player>`                                                    | 2      | Vypíše zábory jiného vlastníka. Potřebuje `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

#### Cestování na místa

*příkazy serveru*

| Příkaz                              | Úroveň               | Co dělá                                                                                                                                                                                                                                                  |
| ----------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Přenese tě k nejbližší, kde ještě nikdo nebyl, přičemž ji hledá bez generování krajiny na cestě                                                                                                                                                          |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Přenese tě dál k nejbližší, kam jsi v této relaci ještě nebyl přenesen, ať už ji někdo navštívil, nebo ne                                                                                                                                                |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Přenese tě k té předchozí, tedy krok zpět po místech, kam tě tato relace poslala                                                                                                                                                                         |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Přenese tě na nejbližší místo v daném biomu, zadaném jeho id, například `minecraft:river`, a postaví tě na jeho povrch; `next` a `back` fungují jako u struktury. Příkazový blok nebo konzole smí vždy spustit libovolný `goto`, ať úrovně říkají cokoli |

#### Hry

*příkazy serveru*

| Příkaz                                                     | Úroveň   | Co dělá                                                                                                                                                   |
| ---------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0        | Hodí mincí. Hlava se počítá jako 1, orel jako 0                                                                                                           |
| `/rdplserver game die <sides>`                             | 0        | Hodí jednou kostkou o 2 až 1000 stěnách                                                                                                                   |
| `/rdplserver game die <name>`                              | 0        | Hodí [kostkou z balíčku](08-game-modes.md#kostky-a-balíčky-karet) podle jejích vah                                                                        |
| `/rdplserver game dice <roll>`                             | 0        | Hodí až 100 kostkami a sečte je, například `2d6`, `d20` nebo `3d8-2`. Každá kostka se zobrazí                                                             |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0        | Hodí dvakrát a ponechá vyšší, respektive nižší součet. Pokud hod vynecháš, je to `1d20`                                                                   |
| `/rdplserver game pick player`                             | 0        | Náhodně vybere jednoho připojeného hráče                                                                                                                  |
| `/rdplserver game pick team [team]`                        | 0        | Náhodně vybere jeden tým skóre, nebo jednoho připojeného člena zadaného týmu                                                                              |
| `/rdplserver game deck draw <name>`                        | 0        | Vytáhne kartu z toho, co v balíčku karet z packu zbývá                                                                                                    |
| `/rdplserver game deck left <name>`                        | 0        | Kolik karet v balíčku zbývá                                                                                                                               |
| `/rdplserver game deck shuffle <name>`                     | 2        | Vrátí všechny karty zpět                                                                                                                                  |
| `/rdplserver game teamroll [roll]`                         | 0        | Všichni na straně odesílatele hodí a vyhrává nejvyšší hod, při shodě se losuje. Bez týmů hází odesílatel sám                                              |
| `/rdplserver game tiebreak [objective]`                    | 2        | Vylosuje jednu ze stran, které jsou na vrcholu cíle vyrovnané: zadaný cíl, jinak první bodovaný cíl s `tiebreak`, jinak první                             |
| `/rdplserver game board list`                              | 0        | Všechny desky ve světě s jejich hrou, pozicí a stavem                                                                                                     |
| `/rdplserver game board start <game> <board> [x y z]`      | 2        | Připraví desku tam, kde odesílatel stojí, nebo na zadané pozici, a rozmístí její figurky                                                                  |
| `/rdplserver game board end <board>`                       | 2        | Odstraní desku a její figurky                                                                                                                             |
| `/rdplserver game board show <board>`                      | 0        | Pozice jako písmena, řada po řadě, s údajem, kdo drží kterou stranu, jejím časem a kdo je na tahu                                                         |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0        | Přesune figurku podle názvů polí, například `e2 e4`, s figurkou, kterou se proměňuje pěšec                                                                |
| `/rdplserver game board resign <board>`                    | 0        | Vzdá hru                                                                                                                                                  |
| `/rdplserver game board draw <board>`                      | 0        | Nabídne remízu, nebo přijme nabídku druhé strany                                                                                                          |
| `/rdplserver game board takeback <board>`                  | 0        | Požádá o vzetí posledního tahu zpět, nebo souhlasí se žádostí druhé strany                                                                                |
| `/rdplserver game board ai <board> <side> <level>`         | 2        | Nechá počítač hrát za stranu na úrovni od 1 do 4, nebo 0 pro vrácení strany                                                                               |
| `/rdplserver game last [count]`                            | 0        | Nejnovější hody, nejnovější první: 10, nebo zadaný počet do 50                                                                                            |
| `/rdplserver game pass`                                    | 0        | Předčasně ukončí tah strany odesílatele tam, kde se soubor skóre střídá po tazích. Z příkazového bloku nebo konzole ukončí tah toho, kdo je právě na tahu |
| `/rdplserver game <roll> store <objective>`                | jako hod | Zapíše číslo hodu do vlastního skóre odesílatele v daném cíli                                                                                             |
| `/rdplserver game <roll> audience <who>`                   | jako hod | Přepíše, kdo se o hodu dozví, jak je uvedeno níže                                                                                                         |

Každý hod může končit na `store <objective>`, které zapíše jeho číslo do vlastního skóre odesílatele v daném cíli, a na `audience <who>`, které přepíše výchozí hodnotu balíčku: `self`, `team` (strana odesílatele, nebo jen odesílatel, pokud nejsou týmy), `all`, `radius <blocks>` (hráči ve stejném světě v dané vzdálenosti) nebo `silent`, které jen ukládá. `/rdpl game` se sem předává.

### Kdo smí používat goto

*příkazy*

**Zpřístupnění `goto`.** Každá část `/rdplserver` vyžaduje operátora, úroveň 3, kromě `intro` a `team`, což jsou vlastní příkazy hráče a vždy mají úroveň 0, dále kromě `card`, které má úroveň 2, aby command block mohl ukázat kartu, a kromě `game`, jehož části mají [vlastní úrovně](#kdo-smí-používat-game). O jediné věci rozhoduje balíček: tři tvary `goto`. Každý má vlastní úroveň oprávnění, kterou smí balíček snížit, a to zvlášť u každého z nich i zvlášť od zbytku příkazu.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` patří do stejné skupiny a určuje, kdo smí spustit vanilla `/locate`. Výchozí `2` je původní hodnota vanilly, takže se nic nemění, dokud ji pack nenastaví. `0` dovolí příkaz každému hráči, `3` jej nechá operátorům a `4` jej omezí na operátory úrovně 4.

| Nastavení         | Co řídí                                         |
| ----------------- | ----------------------------------------------- |
| `locateLevel`     | Vanilla `/locate`                               |
| `gotoLevel`       | `goto <structure>`                              |
| `gotoNextLevel`   | `goto <structure> next`                         |
| `gotoBackLevel`   | `goto <structure> back`                         |
| `gotoPlaceLevels` | Jedno pojmenované místo, ve všech třech tvarech |

Hodnota je úroveň oprávnění, kterou odesílatel potřebuje. Výchozí je `3` (operátor). `2` ho pustí i moderátorům a `0` ho otevře kterémukoli hráči. Příkazový blok nebo konzole smí `goto` spustit vždy, ať úrovně říkají cokoli, takže balíček může umístit skok na tlačítko nebo tlakovou desku, aniž by zpřístupnil zbytek `/rdplserver`. Tato tři nastavení jsou nezávislá: například `next` otevřené pro moderátory kvůli prohlídce vesnic, zatímco `back` zůstane jen pro operátory.

Protože `intro` je otevřené všem, dostane se každý hráč k samotnému `/rdplserver`, a proto každý další podpříkaz sám kontroluje operátora a odmítne to se zprávou. Doplňování tabulátorem odpovídá: ne-operátorovi se nabídne `intro`, `team` tam, kde balíček zavádí strany, a také `goto`, jakmile mu to nějaká úroveň povolí.

`gotoPlaceLevels` přepisuje ta tři nastavení pro jednotlivá místa, jako položky `name=level`, jak ukazuje příklad výše. Název je to, co bys napsal za `goto`: vanilla název, například `Village` nebo `Mansion`, nebo název zaregistrovaný pomocí `locateAs` u položky imprint. Velikost písmen se nerozlišuje. Úroveň `4` je nad operátorem a toto místo uzavře všem, což je způsob, jak skrýt jedno místo, zatímco zbytek `goto` je otevřený. Průchody nejsou místa pro `goto`: cestování mezi průchody se řídí vlastními klíči průchodu a `gotoPlaceLevels` se na něj nevztahuje.

Položka nastaví jednu úroveň pro všechny tři tvary daného místa. Místo, které není uvedeno, se vrátí k těm třem nastavením výše a nezaregistrovaný název nikdy nesedí.

Doplňování tabulátorem se řídí stejnými pravidly, takže po `goto` se odesílateli nabídnou jen místa, kam smí být skutečně přenesen.

Tato nastavení jsou ve skupině `commands`, takže o tom, zda je balíček vůbec smí nastavit, rozhoduje `control.commands` v konfiguraci, a `off` tam nechá vše na úrovni operátora, ať balíček žádá cokoli.

### Kdo smí používat game

*příkazy*

Každá část `game` má vlastní úroveň: 0 pro každý hod a 2 pro `deck shuffle`, `tiebreak`, `board start`, `board end` a `board ai`. `gameLevels` změní kteroukoli z nich, jako položky `part=level`, kde část je to, co následuje za `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Nastavení    | Co řídí                                                                                                                                                                                                          |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | Jedna část `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` nebo `board` a jeho akce, například `board move` |

Stupnice je stejná jako u `goto` a `4` uzavře část všem. Doplňování tabulátorem nabízí jen části, které smí odesílatel spustit. `gameLevels` je ve skupině `commands` spolu s nastaveními `goto`.

### Příkazy balíčku

*příkazy*

`<namespace>/commands/*.json`

Název souboru si zvolíte sami a několik souborů se sčítá. Soubor přidá jeden lomítkový příkaz, který může napsat každý, koho dovoluje `permission`, s typovanými argumenty, a při použití spustí funkci. Funkce běží jako hráč, který příkaz napsal, s úrovní oprávnění 2 pro příkazy uvnitř a bez výpisu do chatu, nebo jako server, když příkaz přijde z konzole nebo z příkazového bloku. Příkazy se přidávají při startu serveru a `/rdplserver reload` je potom přidá, změní a odebere, takže nový, změněný nebo smazaný soubor potřebuje jen reload. Příkaz, jehož soubor zmizel, odpoví `The command /<name> is no longer defined by any pack`.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

a funkce `mypack/functions/giveruby.mcfunction`:

```
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| Klíč         | Povinné                                | Hodnota               | Výchozí       | Co dělá                                                                                                                                                                 |
| ------------ | -------------------------------------- | --------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | ne                                     | text                  | název souboru | Slovo napsané za lomítkem: malá písmena, číslice a podtržítka. Cokoli jiného se zaloguje a soubor se přeskočí. Stejně tak název, který už používá jiný příkaz           |
| `runs`       | jedno z `runs`, `script`, `scriptFile` | ID funkce             | žádná         | Funkce ke spuštění. Soubor bez žádného z těch tří se přeskočí a log to řekne. Funkce, kterou žádný balíček neposkytuje, se zaloguje při každém použití příkazu          |
| `permission` | ne                                     | celé číslo `0` až `4` | `2`           | Potřebná úroveň oprávnění. `0` dovolí použít příkaz každému hráči, `2` připouští i příkazové bloky, `3` je operátor. Číslo mimo `0` až `4` se zaloguje a použije se `2` |
| `args`       | ne                                     | seznam objektů        | žádné         | Argumenty v pořadí, v jakém se píšou. Viz níže                                                                                                                          |
| `requires`   | ne                                     | seznam ID modů        | žádné         | Soubor se přeskočí, dokud není načten každý uvedený mod. Položky `config:` a `file:` fungují stejně jako všude jinde                                                    |
| `script`     | jedno z `runs`, `script`, `scriptFile` | text                  | žádný         | Vložený JavaScript místo funkce                                                                                                                                         |
| `scriptFile` | jedno z `runs`, `script`, `scriptFile` | cesta                 | žádná         | Cesta pod `scripts/` ve stejném jmenném prostoru, končící na `.js`                                                                                                      |

Soubor s příkazem potřebuje přesně jedno z `runs`, `script` a `scriptFile`. Soubor bez nich se přeskočí, stejně tak soubor s více než jedním, a log to řekne. Skriptový příkaz dostane každý argument jako proměnnou stejného jména: celé číslo pro `int`, desetinné číslo pro `number`, text pro ostatní a nic, když byl argument vynechán nebo není číslo. Žádný argument nesmí být pojmenován `rdpl` ani `sender`, protože skript dostane i tyto dva. `sender.reply(text)` odpoví tomu, kdo příkaz použil, `sender.getName()` vrátí jeho jméno, `sender.isPlayer()` řekne, zda je hráč, a `sender.player()` je ten hráč, nebo nic. Skript, který selže, nejde zkompilovat nebo překročí limit, způsobí, že příkaz odpoví `The command /<name> failed; the server log names the script`, a skript se nevypne.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

Každý argument:

| Klíč       | Povinné | Hodnota                                     | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                     |
| ---------- | ------- | ------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | ano     | text                                        |          | Jméno, které funkce používá, `$(name)`, malá písmena, číslice a podtržítka. Argument bez použitelného jména nebo druhý se stejným jménem se zaloguje a vynechá                                                                                                                                              |
| `type`     | ne      | `player`, `int`, `number`, `string`, `text` | `string` | `player` je jméno hráče, který je online, doplňované tabulátorem. `int` je celé číslo a `number` jakékoli číslo. `string` je jedno slovo. `text` je zbytek řádku, včetně mezer, a smí být jen posledním argumentem, jinak se to zaloguje a je z něj `string`. Neznámý typ se zaloguje a použije se `string` |
| `optional` | ne      | boolean                                     | `false`  | `true`: hráč ho může vynechat. Povinný argument napsaný za volitelným se zaloguje a také se stane volitelným                                                                                                                                                                                                |
| `default`  | ne      | text                                        | prázdné  | Co funkce dostane, když se volitelný argument vynechá. Argument `player` vynechaný znamená hráče, který příkaz napsal, nebo chybné hlášení použití pro konzoli, a `default` ignoruje                                                                                                                        |

Napíšete-li málo argumentů, nebo příliš mnoho, když poslední není `text`, zobrazí se řádek použití, například `/giveruby [who] [count] [note]`, s povinnými argumenty v lomených závorkách a volitelnými v hranatých. Hodnota `string` nebo `text`, která začíná `@` nebo obsahuje některý ze znaků `{ } " \` nebo zalomení řádku, se odmítne s řádkem použití, takže hráč nemůže do funkce propašovat selektor ani další text příkazu. `number` se předá vypsané prostými číslicemi. Před během funkce se každé `$(name)` v ní nahradí hodnotou argumentu, řádek po řádku, a řádek začínající `$` ztratí tento `$`. `$(name)`, pro které příkaz nemá argument, zůstane tak, jak je napsáno, a log to při načtení příkazů pojmenuje. Funkce, která po dosazení hodnot už nejde přečíst, se zaloguje a nic se nespustí.

### Strážci příkazů

*příkazy*

`<namespace>/command_guards/*.json`

Název souboru si zvolíte sami, čte se jen složka a několik souborů se sčítá. Strážce brání hráči použít příkaz, ať z hry nebo z jiného modu, dokud platí podmínka. Čte se při startu a znovu při `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Klíč      | Povinné | Hodnota                            | Výchozí               | Co dělá                                                                                                                                                                                                            |
| --------- | ------- | ---------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `guard`   | ano     | název příkazu                      |                       | Příkaz, který se zastaví, napsaný bez lomítka, například `home` nebo `tp`. Počítá se i alias příkazu. Soubor bez názvu se přeskočí. `rdpl` a `rdplserver` strážce mít nemohou a soubor se přeskočí s řádkem v logu |
| `when`    | ne      | objekt                             | vždy                  | Strážce zastaví příkaz jen dokud platí tyto podmínky. Stejné klíče jako [Kdy](08-game-modes.md#kdy) u karty                                                                                                        |
| `unless`  | ne      | objekt                             | žádný                 | Strážce pustí příkaz, dokud platí tyto podmínky, a jinak ho zastaví. Stejné klíče jako `when`                                                                                                                      |
| `message` | ne      | klíč jazykového souboru, nebo text | běžná chyba oprávnění | Zobrazí se červeně hráči, který je zastaven. Text bez mezery, který obsahuje tečku, se čte jako klíč jazykového souboru, cokoli jiného se zobrazí tak, jak je                                                      |

Příkaz je zastaven, když platí `when`, nebo není zadán, a neplatí `unless`, nebo není zadán. Soubor bez obou klíčů zastaví příkaz pro všechny a log na to upozorní. Prázdné `when` nebo `unless` se zaloguje a ignoruje. Strážci platí jen pro hráče: konzole a příkazové bloky se nikdy nezastaví a log zaznamená každé zastavení se souborem, příkazem a hráčem. Mluví jen první strážce, který příkaz zastaví. U `unless` uveďte podmínku, kterou musí hráč splnit, aby příkaz mohl použít; u `when` podmínku, za které je příkaz zavřený.

## Dobré vědět

*referenční část*

- CraftTweaker a GroovyScript se spouštějí po RDPL, takže jejich změny stále vyhrávají.
- Recepty se načítají jen při spuštění, takže změny receptů vyžadují restart, nikoli opětovné načtení.
- Funkce uložené ve vlastní datové složce světa mají stále přednost před funkcí z balíčku, stejně jako vlastní advancementy tohoto světa.
- Struktura, která už byla vygenerována, zůstává načtená, dokud svět neopustíš.
- Na velikosti písmen v názvech souborů záleží. Pokud velikost písmen tvého souboru neodpovídá tomu, co hra požadovala, RDPL ho přesto načte, ale upozorní tě, protože na Linuxu by se vůbec nenašel. `warnOnCaseMismatch` v kategorii konfigurace `packs` varování vypne.
- Vlož do `rdploader` soubor `pack.png`, aby balíček dostal ikonu. Bez něj se zobrazí ikona RDPL.
- Složku lze přesunout nebo přejmenovat pomocí volby `rootDirectory` v `config/mct_resourcedatapackloader_mixin.cfg`. Funguje i absolutní cesta a vyžaduje restart.
- Blockstaty, které pojmenují holý vanilla model, dědí i vanilla textury. Rodičovské modely jako `cube_all` a `cross` berou textury z blockstatu a jsou v pořádku.
- `forge_marker: 1` nepodporuje multipart, takže blockstaty popínavých rostlin musí být obyčejný vanilla multipart s texturami zapečenými v modelu.
- Úvodní obrazovka načítání Forge se kreslí v tmavých barvách, s logem tohoto módu místo loga Forge. `darkSplash` v kategorii konfigurace `client` vrátí vlastní barvy Forge; barvy nastavené ručně v `config/splash.properties` zůstanou v obou případech nedotčeny a vyžaduje to restart.

## Když něco nefunguje

*referenční část*

**Nejdřív se podívej do `logs/rdpl.log`.** Vše, co RDPL dělá, jde sem a ne do hlavního logu. Advancementy, tabulky kořisti, recepty, funkce, struktury i každý kus obsahu se zapisují s balíčkem, ze kterého pocházejí, a cokoli chybně utvořeného se zapíše i s důvodem.

**Chyby se hlásí operátorům.** Když balíček způsobí chybu při načítání nebo běhu (soubor, který nejde zpracovat, skript, který selže, recept nebo tabulka kořisti se špatnou strukturou), dostane každý připojený operátor (úroveň oprávnění 2 nebo vyšší) jeden řádek do chatu: "Balíček <pack> měl chyby, další informace najdete v rdpl.log". Operátor, který je offline, ho dostane při příštím přihlášení. Každý balíček se hlásí jednou za každé načtení a stejný řádek se krátce po startu serveru zapíše i do `logs/latest.log`. Řádek říká, který balíček se má prohlédnout; `rdpl.log` říká, co je špatně.

**U textur a dalších assetů je to jiné.** Žádají se příliš často na to, aby se zapisovaly jednotlivě, proto `/rdpl unused` vypíše soubory ve tvých balíčcích, o které nikdo nepožádal. Spusť to, až se hra dočte. Soubor se správnou cestou je vždy vyžádán, takže cokoli ve výpisu je obvykle překlep, ale pamatuj, že některé soubory se načítají, jen když jsou potřeba, například jazyky jiné než ten, ve kterém hraješ.

**Zip bez adresáře `assets` uvnitř se přeskočí,** stejně jako jakákoli složka v `rdploader`, a log to uvede.

**`/rdpl which minecraft:textures/blocks/stone.png`** ti přesně řekne, který balíček soubor poskytuje a co zastiňuje.

**Chceš-li vidět, co který balíček poskytuje,** nastav `logContents` na `true` v kategorii konfigurace `packs`. Log pak vypíše každý nalezený balíček a kolik souborů jednotlivých typů poskytuje. Ve výchozím stavu je `false`.

**Požadavek na soubor s `#` v názvu** obvykle znamená proměnnou textury v modelu, kterou nic nevyplnilo. `traceUnresolvedVariables` ve stejné kategorii zapíše stack trace při prvním takovém požadavku a uvede, co o něj požádalo. Ve výchozím stavu je `false`.

**Pokud podezíráš zrychlení generování,** `disableOptimizations` v kategorii konfigurace `worldgen` vypne všechny optimalizace předgenerování i generování, takže uvidíš, zda je příčinou některá z nich. Ve výchozím stavu je `false` a vyžaduje restart.

## Bonus: úpravy vanilla hry

*referenční část*

Drobné změny chování vanilla hry, každá se zapíná v kategorii konfigurace `tweaks`.

| Volba                  | Výchozí | Co dělá                                                                                                                                  |
| ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`: listy, které přijdou o svůj strom, zahynou do vteřiny, místo aby čekaly na náhodné ticky. `false`: listy čekají na náhodné ticky |
| `lenientPaths`         | `true`  | `true`: pěšiny z trávy lze vytvořit pod blokem a zůstanou tam, i když se nad ně nějaký položí. `false`: platí pravidlo vanilly           |
| `unbreakableSpawners`  | `false` | `true`: líhně mobů nelze vytěžit ani vyhodit do vzduchu. `false`: lze je vytěžit a vyhodit do vzduchu jako obvykle                       |
| `modernChestPlacement` | `true`  | `true`: truhly se spojují tak, jak je tomu od 1.13. `false`: truhly si ponechají umístění z 1.12.2                                       |

Další jsou v kategorii `content`, ne v `tweaks`:

| Volba                        | Výchozí | Co dělá                                                                                                                         |
| ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`     | Jak vysoko roste vanilla kaktus                                                                                                 |
| `caneMaxHeight`              | `3`     | Jak vysoko roste vanilla cukrová třtina                                                                                         |
| `fluidRules`                 | `true`  | `true`: čte `fluid_rules/*.json`, které připojují reakce k vanilla vodě a lávě. `false`: tyto soubory se nečtou                 |
| `fluidReactionsPerChunk`     | `16`    | Body reakcí, které chunk smí za tik utratit. Změna bloku stojí 1, funkce 4 a výbuch 16                                          |
| `fluidReactionsPerDimension` | `256`   | Body reakcí, které dimenze smí za tik utratit napříč všemi svými chunky                                                         |
| `fluidWatched`               | `4096`  | Nejvíce kontaktů tekutin držených pod dohledem na dimenzi, pro reakce zadržené rozpočtem nebo nastavené na kontrolu v intervalu |
| `shovelPaths`                | `true`  | `true`: lopata změní bloky označené `behavesAs` path na pěšinu a plížení ji vrátí zpět. `false`: lopata z nich cestu nedělá     |
| `shovelPathBecomes`          | prázdné | Na co lopata tyto bloky změní, jako název bloku. Prázdné použije pěšinu z trávy                                                 |
| `shovelPathReverts`          | prázdné | Na co se pěšina změní zpět při plížení s lopatou, jako název bloku. Prázdné použije hlínu                                       |
| `hoeTilling`                 | `true`  | `true`: motyka kypří bloky označené `behavesAs` till. `false`: motyka je nekypří                                                |
| `hoeTillsInto`               | prázdné | Na co motyka tyto bloky změní, jako název bloku. Prázdné použije pole                                                           |

Další dvě jsou v jiných kategoriích:

| Volba                   | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                          |
| ----------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false` | V kategorii `client`. `true`: odebere tlačítko receptáře z obrazovky inventáře a pracovního stolu a udrží panel receptáře zavřený, i když zůstal otevřený. `false`: tlačítko zůstane                                                                                                                             |
| `loadingScreenPercent`  | `true`  | V kategorii `client`. `true`: přidá procento oblasti spawnu na obrazovku načítání světa, takže pomalé první načtení ukazuje průběh místo nehybného „Building terrain“. `false`: procento se nezobrazí                                                                                                            |
| `fixTinkersModelErrors` | `false` | V kategorii `compat`. `true`: potlačí chyby „Could not load material model“ a „Could not load multimodel“, které Tinkers' Construct a Construct's Armory zapisují pro každý nástroj, součástku a kus zbroje. Nemění, který model se použije, a vyžaduje restart. `false`: chyby se zapisují do logu jako obvykle |

**Tyto volby ustupují Universal Tweaks**, které mění stejné vanilla bloky. Přesně kdy, viz [Universal Tweaks](10-other-mods.md#universal-tweaks).

**Nic z toho se nedotkne balíčku.** Tyto volby mění jen vlastní kaktus, třtinu, listy a pěšiny Minecraftu. Blok, který tvůj balíček definuje s `"type": "cane"`, má vlastní sekci `growth` a roste do jakékoli výšky, kterou jsi zadal, ať je nainstalováno cokoli jiného. `lenientPaths` také zrušuje stejné omezení u bloků z balíčku používajících `behavesAs`, kterých se Universal Tweaks nedotýká, takže tato polovina zůstává zapnutá v každém případě.

### Nerozbitné líhně

*bonus: úpravy vanilla hry*

`unbreakableSpawners` dá bloku líhně mobů hodnoty podkladové skály: nezničitelnou tvrdost a odolnost proti výbuchu, kterou nic nepřežije. Hráč ho nevytěží, ať je krumpáč sebelepší, a nevyřadí ho ani creepeři, TNT, ani entita z balíčku, která `explodes`. Kreativní režim je stále odstraní, stejně jako stále odstraní podkladovou skálu, takže autor balíčku není nikdy vyřazen ze své vlastní stavby. Vyžaduje restart, protože se hodnoty nastavují jednou, když hra dokončí načítání.

**Jde o blok, ne o líheň.** Přepínač pro jednotlivou líheň neexistuje. Volba mění samotný `minecraft:mob_spawner`, takže zasáhne každou líheň ve světě najednou: čtyři vanilla struktury, které nějakou umísťují, jakoukoli, kterou umístí nějaký mód, a jakoukoli, kterou umístí tvé vlastní balíčky.

To poslední je odpověď pro vlastní strukturu. Líheň uvnitř některé z tvých šablon `.nbt`, umístěná položkou `imprint`, je obyčejný blok líhně mobů s vlastní blokovou entitou, takže je pokryt v okamžiku, kdy je volba nastavená na `true`. Postav strukturu s líhní obvyklým způsobem, v datech blokové entity šablony nastav, co spawnuje, nastav `unbreakableSpawners` na `true` a ta ve tvém dungeonu je stejně nerozbitná jako ta ve vanilla hře. V balíčku se pro to nedává nic a neexistuje způsob, jak chránit jen ty tvé a zbytek světa nechat rozbitný.

### Umístění truhel

*bonus: úpravy vanilla hry*

`modernChestPlacement` umísťuje truhly a pasti s truhlou tak, jak to dělá 1.13 a novější.

- Truhla se spojí s jednou truhlou přímo vlevo nebo vpravo, a to jen když obě směřují stejným směrem. Truhla před jinou nebo za ní se s ní nikdy nespojí.
- Plížení nechá novou truhlu samostatnou, pokud neklikneš na bok samostatné truhly: pak se s ní spojí a otočí se stejným směrem.
- Truhla smí stát vedle dvojité truhly, kde zůstane samostatná, takže řada truhel podél zdi je možná.

Každá truhla si pamatuje svého partnera, takže co bylo umístěno, zůstane po opětovném načtení spojené nebo samostatné, výsypka nebo potrubí plní jen truhlu, které se dotýká, a rozbití jedné poloviny nechá druhou samostatnou. Truhly umístěné před nastavením volby na `true` nebo generováním světa a strukturami se spojují jako vždy v 1.12. Klient bez RDPL stále vykreslí dvě samostatné truhly, které se dotýkají, jako jednu dvojitou truhlu, i když je otevírá zvlášť.

## Bonus: oprava konfliktu pluginu JEI

*referenční část*

Některé módy se dotazují na registr receptů JEI dřív, než módy, které jej poskytují, dokončí inicializaci, což zaplaví logy stovkami neškodných, ale hlučných chyb a může potichu rozbít integraci JEI v módu. RDPL to zjistí automaticky a opraví pořadí oznámení. Funguje s Just Enough Items i s Had Enough Items. Pokud není nainstalováno ani jedno, nic se neděje.

## Bonus: méně chyb při spuštění

*referenční část*

- Recepty, které odkazují na předmět, jejž žádný mód ve skutečnosti nezaregistroval, obvykle obsah vypnutý v konfiguraci módu, se přeskočí místo vyhození chyby při zpracování. Počet se zapíše do logu jednou. (`skipMissingItems`)
- Advancementy, které odměňují receptem, jejž skript mezitím odstranil, se stále načtou místo selhání. Jen tento recept nikdy neodemknou a celá sada se shrne do jedné řádky. (`tolerateMissingInAdvancements`)

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](10-other-mods.md)
