[Obsah](../../HOWTO.md#čeština) · [← Předchozí](01-getting-started.md) · [Další →](03-blocks-and-items-1.md)

# Jak fungují balíčky

## Jak fungují definice

*jak fungují balíčky*

Složky balíčku dělají dvě věci: některé popisují nové věci a zbytek nahrazuje soubory, které hra nebo mód už má, což popisuje [Co můžeš přepsat](#co-můžeš-přepsat). U prvního druhu je identitou cesta: soubor na `assets/mypack/blocks/ruby_ore.json` registruje blok jménem `mypack:ruby_ore`.

Registrace probíhá s nejnižší prioritou, jakou Forge nabízí, takže když skutečný mód zaregistruje stejný název, vyhraje mód a tvůj soubor se ignoruje. Nic zde nemůže nahradit mód.

Když dva balíčky definují stejné id, vyhraje poslední balíček v pořadí načítání a log napíše, který nahradil. Výjimkou jsou názvy týmů a bodovacích cílů: zůstane ten první a log pozdější uvede jako chybu.

**Kde je hranice.** Cokoli, co potřebuje blokový objekt, GUI, inventář nebo vlastní logiku v každém ticku, potřebuje skutečný mód. Všechno pod touto hranicí je povoleno.

### Tvůj namespace je tvůj mód

*jak fungují definice*

Namespace, který zvolíš, je ze všech praktických hledisek id módu. Nic se nenačítá jako mód a v seznamu módů se nikdy neobjeví, ale všechno, co čte id módu, čte i to tvoje:

- Názvy v registru jsou `mypack:ruby_ore`, přesně jako u módu, a zapisují se do každého uloženého světa, který je obsahuje.
- Whitelisty rud, biomů, generátorů a receptů v `settings` [šablony světa](06-the-world-1.md#šablony-světa) s ním souhlasí, takže `"oreWhitelist": ["mypack"]` ponechá tvé rudy a bloky všech ostatních.
- `/rdpl which`, `/rdplserver oregen` a reporty podle něj všechno seskupují.
- JEI, slovník rud a vyhledávání jiných módů ho vidí stejně.

Zvol tedy jeden název hned na začátku a nikdy ho neměň. Přejmenování namespace osiří všechno, co už je ve světě umístěné, stejně jako když mód změní své id; k nápravě existuje `registry_remap`.

Funguje to oběma směry: `requires` přijímá namespace balíčku stejně ochotně jako id nainstalovaného módu, takže jeden balíček může záviset na jiném a přeskočit se, když není nainstalovaný.

**Chybějící mód zastaví hru, stejně jako vlastní závislost módu.** Každé id módu uvedené v `requires` kdekoli v tvých balíčcích se před načtením čehokoli předá Forge jako závislost tohoto módu. Pokud některý není nainstalovaný, dostaneš standardní obrazovku Missing Mods s uvedením, co je potřeba, na klientu i na dedikovaném serveru, a mezitím se nic negeneruje ani neregistruje.

Chybějící *balíček* je jiný případ. Namespace balíčků nejsou módy, takže se do té kontroly nikdy nedostanou, definice se přeskočí, do `logs/rdpl.log` jde jeden řádek s názvem toho, co chybělo, a hra pokračuje. Pokud blok, který čekáš, není na kartě kreativního režimu, tento řádek logu je první místo, kam se podívat.

`requires` přijímá jen holá id. Žádná syntaxe rozsahu verzí neexistuje, takže může říct, že mód musí být přítomný, ale ne jaká verze.

Dvě vlastní id módu, `resourcedatapackloader` a `resourcedatapackloader_mixin`, jsou rezervovaná. Definice obsahu pod nimi se ignorují a zapíšou do logu, protože by si nárokovaly vlastnictví věcí, které tento mód registruje. Přepisovat vlastní zdroje tohoto módu je stále v pořádku, jen registrovat tam obsah ne.

Každá tabulka níže se řídí konvencemi v [Čtení tabulek](01-getting-started.md#čtení-tabulek).

Většina definic také přijímá `requires`, seznam id módů nebo namespace balíčků, které musí být přítomné, jinak se soubor přeskočí.

### Možnosti balíčku

*jak fungují definice*

Balíček může vedle `assets` nést složku `config` s JSON soubory voleb typu `true`/`false` s jejich výchozími hodnotami:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Soubor s `"hide": true` na nejvyšší úrovni úplně vyřadí volby daného balíčku z obrazovky voleb a z generovaného souboru, zatímco volby dál řídí obsah podle svých výchozích hodnot. Hodí se to ve dvou případech: pro obsah, který ještě není připravený k vydání, a pro šablonové balíčky, kde jsou volby mechanikou držící definice pohromadě, ne volbou, kterou by měl kdokoli dělat. K jejich zveřejnění klíč odstraň. Totéž funguje pro jednotlivé volby: `"hide": true` uvnitř objektu volby skryje jen tu jednu, takže hotový balíček může nést přepínač pro nedokončený obsah nebo šablonovou bránu, aniž by se kterýkoli zobrazil:

    { "enablePackB": { "default": false, "hide": true } }

Protože skrytou volbu nelze přepnout, ta skrytá s výchozí hodnotou true je prakticky vynucená na `true`, pro obsah, který musí zůstat napojený přes mechaniku voleb, ale není volbou.

Volba může být také objekt s popisem, zobrazeným pod jejím názvem na obrazovce voleb:

    { "enableTestingContent": { "default": true, "description": "Zaregistruje testovací bloky a předměty" } }

Každý klíč, který soubor voleb přijímá:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Zaregistruje bloky poražených"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Klíč                        | Povinné | Hodnota             | Výchozí                      | Co dělá                                                                                                                                                                                                                         |
| --------------------------- | ------- | ------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| název volby                 | ano     | boolean nebo objekt |                              | `true`: volba začíná jako `true` a její obsah je od začátku v hře. `false`: začíná jako `false` a obsah zůstane vyřazen, dokud ji uživatel nepřepne. Objekt nese tři klíče níže                                                 |
| `hide` na nejvyšší úrovni   | ne      | boolean             | `false`                      | `true`: volby tohoto balíčku zcela vypadnou z obrazovky voleb i z generovaného souboru, zatímco dál řídí obsah podle svých výchozích hodnot. `false`: volby se zobrazí na obrazovce voleb a zapisují se do generovaného souboru |
| `default`                   | ano     | boolean             |                              | Hodnota volby, dokud ji uživatel nezmění. Objekt bez booleanu `default` se ignoruje a vypíše se varování                                                                                                                        |
| `hide` uvnitř volby         | ne      | boolean             | `false`                      | `true`: skryje tu jednu volbu, takže ji nelze přepnout a zůstane na výchozí hodnotě. `false`: volbu zobrazí na obrazovce voleb, kde ji lze přepnout                                                                             |
| `description`               | ne      | řetězec             | žádný                        | Zobrazí se pod názvem volby na obrazovce voleb                                                                                                                                                                                  |
| `stages` na nejvyšší úrovni | ne      | objekt              | `{"provider": "gamestages"}` | Není to volba: určuje, kde stage žijí. `provider` je `gamestages` nebo `tags`; viz odstavec níže                                                                                                                                |

Nejvyšší úroveň `stages` se nečte jako volba. Určuje, kde se ukládají stage, se kterými pracují `hasStage`, `addStage`, `removeStage` a podmínky stage. S `gamestages`, výchozí hodnotou, jsou to stage GameStages, je-li nainstalován, takže je vidí i vlastní příkazy GameStages a kontroly stage jiných módů. S `tags`, nebo bez GameStages, jsou to značky na hráči. Rozhoduje první balíček, který nastaví `provider`; pozdější balíček s jinou hodnotou se zaloguje a ignoruje, stejně jako neznámá hodnota. Kořenový balíček se k tomu nečte.

Při spuštění se soubory voleb balíčku stanou jedním skutečným konfiguračním souborem, který vlastní uživatel, pojmenovaným podle balíčku, `rdploader/config/PackA.json`, vytvořeným s výchozími hodnotami balíčku a slučovaným při aktualizacích balíčku, takže nové volby přibudou, aniž by se dotkly toho, co uživatel už nastavil. Změny se projeví při dalším spuštění hry, kromě voleb, které čte jen [jazyková brána](04-crafting-loot-and-trade.md#jazykové-brány) – ty platí hned po stisku Hotovo. Volby patří jen pojmenovaným balíčkům, tedy zipům, protože generovaný soubor nese název balíčku; volné soubory pod `rdploader/assets` nemají název balíčku a žádné volby nenesou, takže pokud potřebuje přepínač, zabal volný obsah do pojmenovaného balíčku.

Pokud některý z těchto souborů není platný JSON, přepíše se výchozími hodnotami balíčku, původní soubor se ponechá vedle něj jako `<pack>.json.bak` a log to napíše. Konfigurační soubor samotného módu se také zálohuje, než z něj odstraní klíče, které mód už nemá: první kopie končí na `.bak`, pozdější nesou v názvu datum a čas, aby se první nepřepsala.

`requires` kterékoli definice pak může pojmenovat volbu položkou `config:`: `"requires": ["config:enableTestingContent"]` zaregistruje tento obsah jen tehdy, když je volba true, přesně jako by ho přeskočil chybějící mód. Holý název zkontroluje soubor každého balíčku a všechny balíčky, které ho definují, se musí shodnout; `"config:PackA:enableTestingContent"` pojmenuje jeden balíček. Volba, kterou nedefinuje žádný balíček, se počítá jako false a jednou se na ni upozorní.

Položka `file:` podmiňuje existenci souboru nebo složky ve složce hry, pro navázání obsahu na něco mimo vlastní balíčky RDPL, například balíček zdrojů jiného módu: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` zaregistruje obsah jen tehdy, když je přesně tento soubor nainstalovaný. Cesta je relativní ke složce hry, vždy s lomítky dopředu, a nesmí obsahovat `..`.

Položka `class:` podmiňuje přítomnost třídy Javy, zadané celým názvem: `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` zaregistruje obsah jen tehdy, když se tato třída dá najít. Rozliší dva módy, které sdílejí jedno id módu, jako IC2 a IC2 Classic, podle třídy, kterou má jen jeden z nich. Třída se hledá bez spuštění a výsledek se drží po celou relaci.

### Dědění definic

*jak fungují definice*

Definice bloku nebo předmětu může začít od jiné téhož druhu pomocí `"inherits"`, který pojmenuje registrační název kterékoli varianty, a pak přepsat, co se liší:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

Potomek zkopíruje všechny staty rodičovského souboru a pojmenované varianty, na pořadí souborů nikdy nezáleží, řetězce se řeší od rodiče a kruh nebo chybějící rodič se zapíše do logu a potomek zůstane tak, jak je napsaný. Pole, která potomek napíše, nahradí zděděnou hodnotu; vnořené vlastnosti variant se přepisují po jedné, ale seznamy jako `requires` se nahrazují celé, takže napiš celý požadovaný seznam. Bloky dědí jen z bloků a předměty jen z předmětů.

Soubory dimenzí a biomů dědí stejným způsobem, jen po souborech a ne po variantách. `"inherits"` pojmenuje jiný soubor stejného druhu, jako `namespace:cesta` nebo jen cestu ve stejném jmenném prostoru, a potomek vychází z jeho kopie:

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

Klíče, které potomek napíše, nahradí zděděnou hodnotu, kromě objektu nejvyšší úrovně jako `terrain`, `biomes`, `sky` nebo `placement`, který se sloučí o úroveň hlouběji: klíče potomka vyhrají a ostatní klíče rodiče zůstanou. Vše uvnitř těchto klíčů a každý seznam se nahradí celé. `id` a `suffix` se nikdy nedědí, takže potomek dimenze stále potřebuje vlastní `id`. `requires` se dědí jako každý seznam, k vyprázdnění proto napište `"requires": []`. Řetězy se řeší od rodiče, na pořadí souborů nikdy nezáleží a kruh nebo chybějící rodič se zapíše do `rdpl.log` a potomek zůstane tak, jak je napsán. Mají-li dva packy stejný název souboru, rodiče dodá pack, který jej vyhraje. Biom stavějící na vanilla biomu používá `baseBiome`; `inherits` jmenuje jen soubory biomů RDPL.

### Šablony bloků a předmětů

*jak fungují definice*

Rodič může být čistá šablona, která nikdy nevstoupí do hry, protože dědění čte samotné soubory definic, ne to, co se zaregistrovalo. Podmiň šablonu skrytou volbou vynucenou na `false`, a nezaregistruje nic, zatímco její staty zůstanou dostupné pro dědění:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Nikdy zapnuto, jen pro rodiče" }
}
```

`assets/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

Šablona se nikdy nezaregistruje, zatímco `jacks_ore` se zaregistruje s materiálem, zvukem, nástrojem, kartou, dropy zkušeností a odolností šablony a přepíše jen tvrdost. Potomek musí napsat vlastní `requires`, zde vymazaný na prázdný seznam, protože jinak zdědí rodičův a zmizel by s ním. Rodič dimenze nebo biomu může být šablona stejným způsobem, uzamčená stejnou volbou natvrdo nastavenou na `false`; šablonová dimenze stále potřebuje `id`, dejte jí tedy takové, které žádná dimenze nepoužívá.

## Co můžeš přepsat

*jak fungují balíčky*

- **Cokoli ve složce assets módu**, textury, modely, stavy bloků, jazykové soubory, zvuky, fonty, úvodní hlášky, knihy průvodců, příručky
- **Advancementy a tabulky kořisti**, na straně serveru, takže fungují i na dedikovaných serverech
- **Recepty**, nahraď recept módu nebo přidej vlastní
- **Šablony struktur**, soubory `.nbt`, které módy používají pro generované budovy, pod `<namespace>/structures/`
- **Funkce**, soubory `.mcfunction` pod `<namespace>/functions/`
- **Přejmenování v registru**, udrží staré světy funkční, když mód přejmenuje blok nebo předmět
- **Odebrání receptů**, smaž recept na výrobu podle názvu, namespace nebo výstupu
- **Výměna receptů**, nahraď jeden předmět jiným ve všech výrobních a pecních receptech, které ho používají, viz [Výměna receptů](04-crafting-loot-and-trade.md#výměna-receptů)
- **Zakázané bloky a předměty**, vyřaď ze hry libovolný blok nebo předmět, viz [Zakázané bloky a předměty](04-crafting-loot-and-trade.md#zakázané-bloky-a-předměty)
- **Vstřiky kořisti**, přidej pool do tabulky kořisti místo nahrazení celé tabulky; soubor může nést `requires`, seznam id módů, namespace balíčků nebo voleb `config:`, které musí být přítomny, jinak se přeskočí
- **Odstranění z kořisti**, vyjmi položku nebo předmět z tabulky kořisti, nebo ji vyprázdni, aniž bys tabulku nahradil
- **Kořist hráčů**, losuj tabulku kořisti, když hráč zemře, navíc k tomu, co nesl, nebo místo toho
- **Předměty vázané k duši**, zachovej označené předměty přes smrt a oživení
- **Dropy z bloků**, přidej k tomu, co libovolný blok dropne po rozbití hráčem, nebo to nahraď
- **Jídla pro množení**, přidej jídla, na která se zvíře množí, a u některých zvířat i to, za kým chodí, viz [Jídla pro množení](04-crafting-loot-and-trade.md#krmiva-k-rozmnožování)
- **Vlastnosti existujících bloků, předmětů a lektvarů**, tvrdost, světlo, velikosti stacků, jídlo na čemkoli, efekty lektvaru, viz [Přepsání vlastností](03-blocks-and-items-2.md#přepsání-vlastností)
- **Existující moby**, atributy, úkoly, zvuky, příznaky a spawny moba, který hra nebo mód už má, viz [Úprava existujícího moba](05-creatures-and-hazards-1.md#úprava-existujícího-moba)
- **Názvy ze slovníku rud, recepty pro pec, doby hoření paliv, karty kreativního režimu a zvukové události**

Každá z těchto složek má také přepínač v konfiguraci, takže modpack může jednu nastavit na `false`, aniž by sahal na balíčky:

| Volba              | Kategorie  | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ---------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`  | `true`: registruje bloky a předměty z `blocks/*.json` a `items/*.json`. `false`: nejsou registrovány, světy, které je obsahují, mají chybějící bloky; je potřeba restart                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `oreDictionary`    | `content`  | `true`  | `true`: použije `oredict/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `removals`         | `recipes`  | `true`  | `true`: použije `recipe_removals/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `swaps`            | `recipes`  | `true`  | `true`: použije `recipe_swaps/*.json` a `craft_rules/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `disableOverrides` | `recipes`  | `false` | `true`: tento mod nenahrazuje ani nepřidává recepty, potřeba jen tehdy, když se jiný coremod hádá o načítání receptů. `false`: nahrazuje a přidává                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `lootInjections`   | `data`     | `true`  | `true`: použije `loot_injections/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `lootRemovals`     | `data`     | `true`  | `true`: použije `loot_removals/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `enchanting`       | `data`     | `true`  | `true`: použije `enchanting/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `breeding`         | `data`     | `true`  | `true`: použije `breeding/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `affixes`          | `data`     | `true`  | `true`: použije `affixes/*.json` a `gems/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `blockDrops`       | `data`     | `true`  | `true`: použije `block_drops/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `mobDrops`         | `data`     | `true`  | `true`: použije `mob_drops/*.json`. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `registryRemaps`   | `data`     | `true`  | `true`: použije soubory registry_remap, které přejmenují položku registru, takže světy uložené před přejmenováním si své bloky a předměty ponechají místo jejich ztráty. `false`: tyto soubory se nepoužijí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `foldersOff`       | `content`  | prázdné | Názvy složek, jeden na řádek, jejichž soubory se nečtou: `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` a `zones`. Jsou to složky bez vlastního přepínače. Název, který v tomto seznamu není, se zapíše do logu a nic neudělá. Prázdné čte každou složku; každá uvedená složka, kterou balíček naplní, se zapíše do logu |
| `load`             | `worldgen` | `true`  | `true`: generuje rudné žíly z `worldgen/*.json` v nových chuncích; existující chunky se nemění. `false`: negeneruje se žádná žíla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

RDPL se hodí k nahrazení jednoho nebo dvou receptů a recepty pro vlastní obsah by se měly přidávat v balíčku vedle něj. Pro plnou kontrolu nad recepty v celém modpacku jsou lepší volbou CraftTweaker a GroovyScript, a soubor zde stále nahradí originál celý, takže ke změně jedné ingredience nebo vypuštění jedné položky kořisti použij je.

## Balíčky na straně serveru

*jak fungují balíčky*

Balíček může žít jen na serveru, zatímco hráči hrají na čistých vanilla klientech, za jedné podmínky: **nic v něm nesmí nic registrovat**. Obě id módu přijmou jakéhokoli protějšku; rozhoduje balíček. Vanilla klient hraje s registry, se kterými byl dodán, takže balíček, který do nich přidává, musí být na obou stranách.

| Stačí jen server                                                                                                                                                                                       | Vyžaduje balíček i na klientu                                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------ |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                       |
| `for_each` (jeho generátory jen s assety potřebují i klienta), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                               | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (řádky popisků předmětů a kouzel, názvy afixů a slotů) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions`, které přidávají novou dimenzi, `portalframes`                                                          |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                    |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (pro profese, které klient zná: vanilla nebo módu na obou stranách)                                                              | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (úvod se vanilla klientovi nikdy nezobrazí)                        |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (složky klienta, bez klienta je vynech)                                            |
| celá vrstva ovládání, nastavení a předgenerování                                                                                                                                                       |                                                                                                                                |

Pravý sloupec je tvrdá zarážka: vanilla klient poslaný do neznámé dimenze se odpojí a neznámé bloky mu nelze popsat. Levý sloupec funguje, protože všechno v něm buď běží celé na straně serveru, nebo se ke klientovi dostane přes pakety, které vanilla už mluví (výsledkový slot výroby plněný serverem, běžné pakety advancementů, odmítnutí brány ve stavových zprávách a předgenerovací držení složené z vanilla paketů herního režimu, titulků a teleportu).

Na serveru zůstává a vykresluje je jen vlastní klient módu: `background` lišty bosse, `heartColors` v souboru srdcí, `tooExpensive` v souboru kovadliny, `enchantCosts` a `lapisCosts` v souboru zaklínání, názvy afixů a slotů pro drahokamy a také tooltip „Vázáno k duši“. Totéž platí pro `hideOnly` v souboru `disabled`, `tooltip` zámku receptu, `hideInViewer`, `hide` a `tooltip` pravidla výroby, `rarity` přepsání a klíče oblohy v souboru dimenze. Při `vanillaClients` nastaveném na `true` se každá taková hodnota, kterou balíček nastaví, jmenuje v logu a zbytek jejího souboru platí dál. Tooltip „Vázáno k duši“ se v logu nejmenuje, protože ho má každý soubor soulbound.

Čtou se i soubory dimenzí. Soubor, jehož `id` je [existující dimenze](06-the-world-1.md#existující-dimenze), použije své klíče pro server, například `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` a `seasons`. Soubor, který by přidal nové id dimenze, se nezaregistruje a tělo Galacticraftu se přeskočí, každé s varováním v logu.

`worldtemplates` je na straně serveru s jednou výjimkou: **`rubicWorld` nelze použít s `vanillaClients`**. Svět Rubic je složený z kostek a klientovi bez módu je nelze poslat, takže by byl při přihlášení odmítnut nebo by neviděl nic. Když jsou nastavené obě, nové světy se vytvoří jako obyčejné místo Rubic a log řekne proč, místo aby server odmítal každého hráče. Nastavení `vanillaClients` na `true` pro svět, který už *byl* vytvořen jako svět Rubic, je jediný případ, který hru úplně zastaví: načtení takového uložení jako obyčejného světa by ho zničilo, takže zůstane nedotčené, aby ses mohl rozhodnout sám.

Nastavení:

1. Nastav `vanillaClients` na `true` v konfiguraci (kategorie `content`, vyžaduje restart). Prosadí pravý sloupec: tyto složky se při načtení přeskočí a každý přeskočený soubor se jmenuje v logu, takže uklouznutý soubor bloku se stane řádkem v logu místo odmítnutého připojení.
2. Definice z pravých složek stejně vynech; přeskočené soubory jsou zbytečná zátěž. Tam, kde balíček odkazuje na předměty (`hold` brány, `killedDrops`, výstupy receptů, obchody), uváděj jen předměty, které poskytuje vanilla nebo ostatní módy serveru na obou stranách.
3. Varianty entit vynech. Každá se registruje jako samostatná entita, kterou vanilla klient nemá jak spawnout, takže je `vanillaClients` přeskočí stejně jako bloky a pojmenuje je v logu; `standIn` strany nebo spawn, který jednu pojmenovává, pak nemá co vytvořit.
4. Nainstaluj na server jako obvykle. Na počítače hráčů nejde nic; `/rdpl` pro ně nebude existovat, takže používají tvary `/rdplserver`: `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` a `reset.voteSays` ve výchozím stavu pojmenovávají `/rdpl`, takže je v balíčku servírovaném vanilla klientům formuluj s `/rdplserver`.
5. Otestuj jedním čistým připojením vanilla klienta stejné verze. Selhání jsou hlasitá: připojení je odmítnuto u dveří, ne tiše rozbité později.
6. Přijaté mezery:
   - Recepty přidané serverem se dají vyrobit, ale v knize receptů se nezobrazí.
   - Úvod do světa se nezobrazí. Na vanilla klienta se také nečeká: je okamžitě přivítán, spolu s ostatními propuštěn z předgenerovacího držení a nikdy nezdržuje `/rdpl round start`.
   - Cokoli, co tento mód ukazuje jako kartu, například výsledky, oznámení o vedení nebo řádky `saysCard`, dorazí jako řádky chatu a poznámky uprostřed obrazovky, například v lobby, jako titulky.
   - Dialog vesničana dorazí jako řádky chatu, každá odpověď jako očíslovaný řádek, na který se klikne a který spustí `/rdplserver talk <number>`.
   - Skupina tvrdosti nastavuje, jak dlouho server rozbíjí blok, ale animace prasklin u klienta běží obvyklým tempem bloku. Přepis čísla, které čte i klient, například velikost stacku, odolnost, tvrdost nebo světlo, tam stále ukazuje starou hodnotu.
   - Těžba `adventure` ve skupině tvrdosti nefunguje: vanilla klient v dobrodružném režimu nikdy nezačne kopat, pokud držený předmět nepojmenuje blok ve svém vlastním tagu `CanDestroy`.
   - Zakázaný blok nebo předmět se vanilla klientovi stále zobrazuje na kartách kreativního režimu, které si klient sestavuje sám; všechno ostatní o zakazování funguje ze serveru.

## Přejmenování v registru

*jak fungují balíčky*

`<namespace>/registry_remap/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Když mód přejmenuje jeden ze svých bloků nebo předmětů, světy uložené před přejmenováním je ztratí. Vlož sem soubor, který přiřadí starý název novému:

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Klíč       | Povinné | Hodnota        | Výchozí | Co dělá                                                                                                |
| ---------- | ------- | -------------- | ------- | ------------------------------------------------------------------------------------------------------ |
| `registry` | ano     | název registru |         | Registr, do kterého položky patří, obvykle `minecraft:items` nebo `minecraft:blocks`                   |
| `mapping`  | ano     | objekt         |         | Staré názvy na nové, jeden pár `"oldmod:old_name": "newmod:new_name"` pro každou přejmenovanou položku |

Přejmenování se řetězí, takže přiřazení A na B a později B na C pošle A rovnou na C. Název předmětu, který balíček zapisuje a který už není registrován, se řídí i přejmenováními `minecraft:items`.

## Mod API

*jak fungují balíčky*

Mód může nést obsah RDPL uvnitř vlastního jaru, takže nepotřebuje samostatný balíček. Vlož složku jménem `rdploader` do kořene jaru a rozlož ji přesně jako balíček:

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

To, co mód dodá, je výchozí hodnota, ne přepis. Načítá se pod každým balíčkem ve složce balíčků, takže cokoli napíše autor balíčku, ji přebije, a mód smí dodat soubory jen pod namespace, který deklaruje ve vlastním `mcmod.info`, což je buď prostý seznam módů, nebo objekt obsahující seznam `modList`, kde každá položka nese `modid`. Soubory pod jakýmkoli jiným namespace se ignorují s varováním, stejně jako vnořená složka `rdploader` uvnitř namespace, takže mód nemůže potichu předefinovat obsah jiného módu ani autora balíčku.

Každý mód, který ji dodává, dostane při prvním spatření záznam v `rdploader/config/mods.json`:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Pole       | Hodnoty             | Výchozí | Co dělá                                                                                                                                                           |
| ---------- | ------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` nebo `false` | `true`  | `true`: obsah onoho módu je zapnutý. `false`: je nastavený na `false`, tak jako `.disabled` vypne balíček                                                         |
| `priority` | `-1` nebo číslo     | `-1`    | `-1` drží mód pod každým balíčkem; jakékoli jiné číslo ho zařadí do běžného pořadí [priority](01-getting-started.md#organizace-balíčků) vedle číslovaných balíčků |

Balíček módu se nikdy nezařadí do úrovně přepisu balíčků zdrojů, ať `overrideResourcePacks` říká cokoli, protože o to může požádat jen autor balíčku písmenem `O`. Log označuje balíčky módů a vypisuje balíčky od nejnižšího, takže se nic nenačte nepozorovaně.

## Balíčky psané pro 1.20.1, 1.21.1 a 26.x

*jak fungují balíčky*

Balíček vytvořený pro řadu 1.20.1, 1.21.1 nebo 26.x tohoto módu se načte i zde. Loader ho pozná podle `pack.mcmeta` s formátem nad 3, podle složky `data/` vedle `assets/` nebo podle jazykových souborů `.json` a `textures/block/` bez protějšku v 1.12.2, a převede ho zpět stejným způsobem, ať byl napsán pro kteroukoli z těchto řad. Zip se převede jednou, sám v sobě: každý soubor, který 1.12.2 čte jinak, se zapíše do složky `versions/1.12.2/` zipu a moderní soubory v kořeni zůstanou, jak byly, takže se stejný zip dál načte na 1.20.1, 1.21.1 i 26.x, jak popisuje [jeden zip pro každou verzi](01-getting-started.md#organizace-balíčků). Port označí složku, kterou zapisuje, souborem `port.stamp` obsahujícím verzi RDPL. Zip, který už složku `versions/1.12.2/` má, se čte přes ni; když jeho `port.stamp` uvádí jinou verzi RDPL, port složku zapíše znovu, nahradí v ní každý soubor a v logu každý pojmenuje, a složka bez `port.stamp`, například taková, kterou napsal autor balíčku, se už nikdy nepřevádí. Z kořenových souborů se čtou stále jen ty, které port předává beze změny, například zvuky a textury mimo `textures/block/` a `textures/item/`. Zip se nejprve zapíše do dočasného souboru a původní nahradí, teprve až je kompletní. Volné soubory pod `rdploader/assets` a `rdploader/data` se nepřepisují; čtou se přes týž port při každém prohledání složky. Soubory jazyků, modelů, blockstates a pixelových map, které pro takový balíček vytvoří generátor, se převádějí stejně jako vlastní soubory balíčku; ostatní vygenerovaný JSON se zapisuje jako soubory pro 1.12.2.

Moderní soubor bloku se vrátí s `meta` pro každou variantu v pořadí, v jakém jsou varianty napsány, a jeho tagy jako názvy ze slovníku rud. Části vysoké rostliny se portují stejně jako základ: každá dostane svůj blockstate a modely stejným způsobem.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| Moderní soubor                                                               | Soubor 1.12.2                                                                          |
| ---------------------------------------------------------------------------- | -------------------------------------------------------------------------------------- |
| `data/<ns>/<folder>/` pro každou složku definic                              | `assets/<ns>/<folder>/`                                                                |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`               |
| `data/*/tags/items/` (1.21.1: `tags/item/`)                                  | `assets/<ns>/oredict/converted_tags.json`                                              |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, `gameLoopFunction` Overworldu             |
| recepty `minecraft:smelting`                                                 | `assets/<ns>/furnace/converted_smelting.json`                                          |
| `assets/<ns>/lang/<lang>.json`                                               | `assets/<ns>/lang/<lang>.lang`                                                         |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, `gate.json` beze změny                     |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                                  |
| `models/item/<variant>.json`                                                 | `models/item/<file>/<variant>.json`                                                    |
| žádný blockstate (na moderní řadě se generuje)                               | generovaný blockstate Forge pro každý soubor bloku, s modely, které jeho typ potřebuje |

- Každé moderní vanilla id se převádí zpět přes zploštěvací tabulku dodanou v jaru, sestavenou z vlastních data fixerů hry, takže vyjde jako blok nebo předmět z 1.12.2 s metadaty: `minecraft:red_wool` se stane `minecraft:wool:14`, `minecraft:oak_log` s `axis=x` se stane `minecraft:log:4`. Tam, kde klíč drží blok a meta zvlášť, například `block` ve worldgenu a `modelBlock`, jde meta do `meta` nebo `modelMeta`; `soil` si ponechá celý blok. Vlastní id balíčku se řeší přes jeho vlastní soubory: `mypack:worm` se stane `mypack:test_ore:1`. Názvy entit, biomů, tabulek kořisti, zvuků, částic a atributů se převádějí zpět stejným způsobem a pojmenovaná dimenze se stane číslem: dimenze balíčku převezmou své `id` nebo, bez něj, stabilní číslo od 1000 výše, které log uvede.
- Název se převádí zpět jen pod klíčem, o kterém konvertor ví, že drží blok, předmět nebo entitu: mezi nimi `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` a `match` pro předměty, `block`, `fillBlock`, `spreadsOnto` a `ignitedByFluid` pro bloky, a `entity`, `catchers` a `victim` pro entity. Vanilla název pod jakýmkoli jiným klíčem zůstane tak, jak je napsán, a log vždy uvede klíč, když 1.12.2 tomu názvu říká jinak.
- Tagy se stanou názvy ze slovníku rud přes opak konvenčního mapování: `forge:gems/testium` a `c:gems/testium` se stanou `gemTestium`, `minecraft:logs` se stane `logWood`. `tag` ingredience receptu se stane ingrediencí `forge:ore_dict` a recept `forge:ore_shaped` nebo `forge:ore_shapeless`; `tag` paliva se stane `oreDict`. Každá položka receptu dostane `data`, protože 1.12.2 odmítá předmět s podtypy bez něj.
- Jazykový soubor `block.mypack.worm` se stane `tile.mypack:test_ore.worm.name`, `item.` stejně pod `item.`, `itemGroup.mypack.tab` se stane `itemGroup.tab` a `fluid.mypack.x` se stane oběma klíči tekutiny z 1.12.2.
- Tabulky kořisti ztratí to, co 1.12.2 neumí číst: varianta předmětu se stane `set_data`, poskytovatelé čísel se stanou `min` a `max`, pooly dostanou `name`, položky `alternatives` a `group` se zploští a funkce, podmínka nebo typ položky, který 1.12.2 nemá, se vynechá s řádkem v logu. `items` advancementu se stane `item` a `data` a `tag` se stane `forge:ore_dict`.
- Funkce se přepisují řádek po řádku do syntaxe 1.12.2: `execute as ... at @s run` se stane `execute <entity> ~ ~ ~`, `execute if block` se stane `detect`, `tag` a `team` se stanou `scoreboard players tag` a `scoreboard teams`, `data merge` se stane `blockdata` a `entitydata` a selektory vymění `distance`, `scores`, `limit` a `gamemode` za `r`, `score_X_min`, `c` a `m`. `SpawnData` líhně ztratí svůj obal `entity`. Řádek, který port nedokáže převést, například `bossbar` nebo řádek s makrem, se změní na komentář a log uvede soubor, řádek a důvod, takže se funkce stále načte.
- Struktura `.nbt` nad datovou verzí 1343 má zpětně převedenou paletu, líhně, stacky předmětů i id entit; blok bez protějšku v 1.12.2 zůstane, jak byl napsán, a klade vzduch.
- Podlaha moderního plochého světa leží na dně světa a 1.12.2 pokládá plochý svět od y 0, takže port posune výšky o 64 nahoru (o `worldMinHeight` šablony, když ho uvádí): `worldSpawn` a `resetSendsTo` ploché šablony, výšky spawnu týmu, `groundLevel` ploché dimenze a každé absolutní y ve funkcích, když je Overworld balíčku plochý.
- Vynecháno, každé s řádkem v logu: worldgen řízený daty z vanilly, typy dimenzí, typy poškození, enchanty a další registry, které 1.12.2 nemá; tagy bloků, entit a tekutin; tagy funkcí jiné než `tick`; stonecutting, smithing a další typy receptů, které 1.12.2 nemá; komponenty předmětů; klíče struktur, které generují jen moderní světy; název `behavesAs` jiný než `till`, `path`, `bush` a `animals`; `jobSite` a profese bez `careers` dostane jedno pojmenované podle svého souboru.

Log nese jeden souhrnný řádek za každý převedený balíček a řádek za každý soubor, který přesunul, převedl, vynechal nebo nedokázal převést, a každý klíč, který 1.12.2 nečte, pojmenuje parser, který na něj narazí. Port je pokus podle nejlepších sil, ne hotový balíček: přečti si ty řádky a dokonči ručně, co uvádějí, počínaje každým generovaným blockstatem, jehož textury nenašel. Tyto opravy dělej v kořeni balíčku nebo v samostatném zipu, nikdy ve složce `versions/1.12.2/`, kterou port zapsal: jiná verze RDPL tuto složku zapíše znovu.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](01-getting-started.md) · [Další →](03-blocks-and-items-1.md)
