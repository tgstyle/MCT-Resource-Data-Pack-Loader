[Obsah](../../HOWTO.md#čeština) · [← Předchozí](07-generating-the-world.md) · [Další →](09-control-1.md)

# Herní režimy

## Úvod do světa

*herní režimy*

`<namespace>/worldintro/*.json`

Název souboru si zvolíš sám, čte se jen složka. Spustí se každý úvod, který balíček dodává, v pořadí balíčků.

Ukáže řadu stránek, když hráč vstoupí do světa, než převezme ovládání. Posouvající se text nad obrázkem, titulní karta, prezentace, nebo všechno tři za sebou.

```json
{
  "once": true,
  "music": "minecraft:music.credits",
  "requires": ["mypack"],
  "pages": [
    {
      "background": "mypack:textures/gui/sunrise.png",
      "text": "mypack:texts/opening.txt",
      "mode": "scroll",
      "time": 14.0,
      "direction": "up",
      "textScale": 3.0,
      "settle": true
    },
    {
      "backgrounds": [
        "mypack:textures/gui/logo_a.png",
        "mypack:textures/gui/logo_b.png"
      ],
      "interval": 4.0,
      "text": "mypack:texts/title.txt",
      "mode": "static",
      "textScale": 2.0
    }
  ]
}
```

| Klíč       | Povinné | Hodnota                               | Výchozí | Co dělá                                                                                                           |
| ---------- | ------- | ------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------- |
| `pages`    | ano     | seznam stránek                        | žádný   | Ukazují se v pořadí. Soubor bez stránek se odmítne s chybou                                                       |
| `once`     | ne      | boolean                               | `false` | `true`: přehraje se jednou pro hráče a svět místo při každém připojení. `false`: přehraje se při každém připojení |
| `music`    | ne      | název zvukové události                | žádný   | Jedna skladba pro celý průběh, spuštěná s první stránkou                                                          |
| `requires` | ne      | seznam id módů nebo namespace balíčků | žádný   | Úvod se přeskočí, pokud nejsou přítomny všechny                                                                   |

### Stránky

*úvod do světa*

| Klíč          | Povinné | Hodnota                | Výchozí                 | Co dělá                                                                                                                                                                                                            |
| ------------- | ------- | ---------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `mode`        | ne      | `scroll` nebo `static` | `scroll`                | Text, který se pohybuje, nebo text, který stojí, dokud hráč nepokročí dál                                                                                                                                          |
| `text`        | ne      | cesta k souboru `.txt` | žádný                   | Slova. Vynech ho u stránky, která je jen z obrázků                                                                                                                                                                 |
| `background`  | ne      | cesta k textuře        | dlaždicové pozadí hlíny | Jedno pozadí                                                                                                                                                                                                       |
| `backgrounds` | ne      | seznam cest k texturám | žádný                   | Několik, střídají se. Přidávají se k `background`, pokud zadáš obojí                                                                                                                                               |
| `interval`    | ne      | sekundy                | `5.0`                   | Jak dlouho se drží každé pozadí, když je jich víc                                                                                                                                                                  |
| `time`        | ne      | sekundy                | vypočteno z textu       | Jak dlouho trvá posouvající se stránka od začátku do konce. U statické stránky, nebo u poslední stránky jakéhokoli druhu, je to doba, než stránka sama přejde dál, a bez něj čekají na tlačítko                    |
| `direction`   | ne      | `up` nebo `down`       | `up`                    | Kterým směrem se posouvající text pohybuje                                                                                                                                                                         |
| `textScale`   | ne      | číslo                  | `1.0`                   | Násobí velikost písma. Stránka `static` zalamuje text na šířku obrazovky, zmenšenou o okraj na každé straně, a když by text přesto zasahoval pod tlačítka, nakreslí se menší, nejvýš na polovinu, dokud se nevejde |
| `settle`      | ne      | boolean                | `false`                 | `true`: skončí s posledním řádkem uprostřed místo toho, aby úplně odjel z obrazovky. `false`: poslední řádek úplně odjede z obrazovky                                                                              |

### Text a časování

*úvod do světa*

Textové soubory patří do `assets/<namespace>/texts/*.txt`. Prostý text, jeden odstavec na řádek, a prázdné řádky zůstanou prázdnými řádky. Soubor `.md` se čte stejně a oba druhy berou formátování níže. `PLAYERNAME` se nahradí jménem hráče, stejnou substitucí jako vanilla závěrečné titulky.

`time` určuje, jak dlouho stránka trvá, takže stejná stránka trvá stejně dlouho, ať obsahuje jeden řádek, nebo dvacet. Rychlost čtení ladíš tím, kolik toho na stránku dáš. Vynech `time` a stránka běží stejnou rychlostí jako vanilla titulky, kde víc textu prostě trvá déle.

### Formátování textu

*úvod do světa*

Texty úvodu berou Markdown. Soubor bez značek se zobrazí přesně jako prostý text.

```
# The Long Night
## Chapter one
Welcome, **PLAYERNAME**. The *old roads* are ~~open~~ closed; type `/spawn` to go back.
- Find the **lighthouse**
- Keep the fire lit; a long item wraps under its own text, not under the bullet
  - A nested item
1. Gather wood
2. Build the gate
> The keeper wrote this before the storm.
---
![The lighthouse](mypack:textures/gui/lighthouse.png)
See [the map](https://example.com/map) for the way, and \*this\* stays plain.
```

| Značka        | Zápis                                                     | Zobrazí se jako                                                                                                                                                                                                                                                    |
| ------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Nadpis        | `# `, `## `, `### ` na začátku řádku                      | Tučně a větší: dvakrát, jeden a půlkrát a jeden a čtvrtkrát větší než text, zarovnáno jako běžný text                                                                                                                                                              |
| Tučné         | `**text**`                                                | Tučný řez písma                                                                                                                                                                                                                                                    |
| Kurzíva       | `*text*`                                                  | Kurzívní řez písma                                                                                                                                                                                                                                                 |
| Tučná kurzíva | `***text***`                                              | Tučný řez, nakloněný                                                                                                                                                                                                                                               |
| Přeškrtnuté   | `~~text~~`                                                | Přeškrtnuto                                                                                                                                                                                                                                                        |
| Kód           | `` `text` ``                                              | Podbarveno tyrkysově                                                                                                                                                                                                                                               |
| Odkaz         | `[text](url)`                                             | Samotný text, podtržený; nedá se kliknout                                                                                                                                                                                                                          |
| Runové        | `{runic}text{/runic}`                                     | Text v runové šifře, `resourcedatapackloader:rdpl_runic`, zatímco zbytek řádku si drží své písmo; tučné a kurzíva uvnitř berou tučný a kurzívní řez šifry. Funguje v nadpisech, položkách seznamu i citacích a neuzavřené `{runic}` se zobrazí tak, jak je napsáno |
| Odrážka       | `- ` nebo `* ` na začátku řádku                           | Odrážka, zalomené řádky odsazené pod text; dvě mezery před značkou ji zanoří o úroveň                                                                                                                                                                              |
| Číslovaný     | `1. ` na začátku řádku                                    | Číslo tak, jak je napsáno, odsazené stejně                                                                                                                                                                                                                         |
| Citace        | `> ` na začátku řádku                                     | Odsazeno a ztlumeno                                                                                                                                                                                                                                                |
| Čára          | `---` na samostatném řádku                                | Vodorovná čára přes šířku textu                                                                                                                                                                                                                                    |
| Obrázek       | `![alt](namespace:textures/....png)` na samostatném řádku | Obrázek zmenšený na šířku textu se zachováním tvaru; alternativní text se ukáže, pokud ho nejde přečíst                                                                                                                                                            |
| Escape        | `\` před značkou, např. `\*`                              | Značka jako obyčejný znak                                                                                                                                                                                                                                          |

Tabulky a bloky kódu v ohraničení (mezi řádky ```) se kreslí jako prostý text, se všemi značkami. Vypočtený čas posouvající se stránky i zmenšení statické stránky, aby se vešla, počítají s výškou po rozložení, včetně obrázků. Titulky a řádky karet, zprávy Says a uvítací a zadržovací poznámky berou vložené značky od tučné po runovou, každá jeden řádek.

### Jak se hraje

*úvod do světa*

Posouvající se stránka přejde na další, když vyprší její čas. Poslední stránka nepostupuje sama, čeká. Dole jsou **Next Page** a **Skip All**, nebo na poslední stránce jediné **Continue to World**. Escape dělá totéž co Skip All. Statické stránky centrují každý řádek. Posouvající se stránky drží pevný sloupec, jako titulky.

V režimu pro jednoho hráče se svět za úvodem pozastaví, takže se na hráče nic nepodplíží, zatímco čte. Jedinou výjimkou je terén, který se ještě vytváří, když se úvod otevře: tvorba pak pokračuje za stránkami a hráč zůstane zadržen jako pozorovatel, dokud nepokračuje do světa, i když běh skončí dřív. Na serveru svět běží dál a vanilla klient úvod nikdy nevidí a připojí se jako obvykle. Uvítání čeká, až se stránky zavřou, takže se za nimi neztratí.

`once` se pamatuje v uložených datech hráče a přežije smrt. `/rdplserver intro` ho pro toho, kdo ho spustí, smaže, takže se úvod přehraje při jeho dalším připojení. Na místě se znovu nepřehraje, takže se nedá použít jako cesta zpět do úvodní sekvence uprostřed hry.

Pozadí se roztahují, aby vyplnila okno, takže obrázek 16:9 sedí do okna 16:9 a čtvercový vypadá zmáčknutě. Obrázek ořízni do tvaru, nespoléhej na přizpůsobení. `music` bere jakoukoli registrovanou zvukovou událost, vanilla nebo takovou, kterou tvůj balíček přidá přes `sounds`. Neopakuje se, takže krátká skladba skončí a za sebou nechá ticho.

Pokud úvod dodává víc než jeden balíček, jejich stránky běží za sebou v pořadí balíčků, nevyhrává jediný. Chceš-li jen jeden, omez je pomocí `requires`.

## Týmy

*herní režimy*

`<namespace>/teams/*.json`

Název souboru si zvolíš sám, čte se jen složka, a více souborů se skládá. Každý soubor je jedna strana.

Strana je skutečný tým na tabulce skóre samotné hry, takže ji vidí `/team list`, uchová si své členy přes uložení a znovunačtení a klient bez tohoto módu ukazuje barvy a jmenovky stejně jako u kteréhokoli vanilla týmu. Členství je podle jména, takže na straně může být cokoli se jménem nebo UUID: hráč, zombie, vesničan, stojan na brnění.

```json
{
  "name": "red",
  "displayName": "Red Team",
  "color": "red",
  "prefix": "[R] ",
  "suffix": "!",
  "scoreboard": true,
  "friendlyFire": false,
  "mobFriendlyFire": false,
  "seeFriendlyInvisibles": true,
  "nameTags": "always",
  "deathMessages": "always",
  "collision": "always",
  "joinable": false,
  "balance": false,
  "entities": ["mypack:zombie_a", "mypack:sapper_a"],
  "spawnBox": [0, 60, 0, 16, 80, 16],
  "picks": 0,
  "picksFrom": ["players"],
  "gives": ["minecraft:iron_pickaxe", { "item": "minecraft:bread", "count": 8 }, { "item": "minecraft:iron_sword", "unbreakable": true }],
  "standIn": { "entity": "mypack:herobrine", "at": "23,31,0" },
  "spawn": "0,64,0",
  "lead": "topScore",
  "leadOn": "kaboom",
  "leadIs": "Steve",
  "leadSays": "You are the current round leader",
  "leadRuns": "mypack:lead_chosen",
  "down": { "seconds": 30, "reviveSeconds": 5 }
}
```

### Strana

*týmy*

| Nastavení     | Typ     | Výchozí       | Co dělá                                                                                                                                                                                                                                      |
| ------------- | ------- | ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | text    | název souboru | Jméno týmu na tabulce skóre, 1 až 16 znaků. Podle něj jednají `/team` a ostatní soubory                                                                                                                                                      |
| `displayName` | text    | jméno         | Co se hráčům ukazuje místo jména                                                                                                                                                                                                             |
| `color`       | text    | `white`       | Jedna ze šestnácti barev textu. Zabarví jmenovku a podle ní se řídí postranní sloty pro jednotlivé týmy                                                                                                                                      |
| `prefix`      | text    | prázdný       | Vloží se před jméno člena, za barvu                                                                                                                                                                                                          |
| `suffix`      | text    | prázdný       | Vloží se za jméno člena                                                                                                                                                                                                                      |
| `scoreboard`  | boolean | `true`        | `true`: strana stojí jako tým na tabulce skóre hry. `false`: žádný tým se nenasadí: její mobové místo toho nosí barvu strany ve jménu, nic jim nebrání, aby spolu bojovali, a nepřistávají na ní žádné body, protože bodování jde podle týmu |

Strana je nasazena jen tam, kde o ni balíček požádá: bez složky `teams` kdekoli mód nepřidá žádný tým, na nic nenaslouchá a nenabízí příkaz. Operátor serveru, který soubor upraví, může spustit `/rdplserver reload`, aby změnu nasadil do běžícího světa bez restartu.

### Boj a viditelnost

*týmy*

| Nastavení               | Typ     | Výchozí        | Co dělá                                                                                                                                                               |
| ----------------------- | ------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `friendlyFire`          | boolean | `false`        | `true`: členové se mohou zraňovat navzájem. `false`: nemohou. Také výchozí hodnota `mobFriendlyFire`                                                                  |
| `mobFriendlyFire`       | boolean | `friendlyFire` | `true`: mobové strany mohou zranit vlastní stranu výbuchy a hozeným TNT, což samotná hra nikdy nezastaví, takže to zůstává tak, jak to hra má. `false`: stranu ušetří |
| `seeFriendlyInvisibles` | boolean | `true`         | `true`: členové se vidí navzájem, i když jsou neviditelní. `false`: nevidí se                                                                                         |
| `nameTags`              | text    | `always`       | `always`, `never`, `hideForOtherTeams` nebo `hideForOwnTeam`, na velikosti písmen nezáleží                                                                            |
| `deathMessages`         | text    | `always`       | Stejná čtyři slova, pro to, komu se oznámí, že člen zemřel                                                                                                            |
| `collision`             | text    | `always`       | `always`, `never`, `pushOtherTeams` nebo `pushOwnTeam`, na velikosti písmen nezáleží                                                                                  |

### Kdo se připojí

*týmy*

| Nastavení       | Typ     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------- | ------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`      | seznam  | prázdný | Id entit, jejichž každý spawn se připojí k této straně, například `minecraft:zombie` nebo jedna z tvých vlastních                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `players`       | seznam  | prázdný | Jména hráčů, kteří se k této straně připojí při přihlášení                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `spawnBox`      | seznam  | žádný   | Šest celých čísel, x y z až x y z. Cokoli, co se spawnuje uvnitř, se připojí, a rohy lze zadat v kterémkoli pořadí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `joinable`      | boolean | `true`  | `true`: hráč se smí připojit pomocí `/rdplserver team join`. `false`: nikdo se připojit nemůže. Nastav na `false` pro stranu jen pro moby                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `balance`       | boolean | `false` | `true`: `/rdplserver team join` bez jména smí umístit hráče sem. Mezi stranami, které to dovolují, se vybere ta s nejméně hráči. `false`: sem hráče nikdy neumístí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `picks`         | číslo   | `0`     | Kolik členů tato strana losuje náhodně. Na začátku každého kola strana nechá poslední vylosované vrátit se tam, kde stáli, a znovu losuje ze všeho, co `picksFrom` jmenuje; mezi losováními přihlášení nebo spawn z tohoto fondu okamžitě zaplní prázdné místo. Slouží k tomu, aby jeden hráč z celku byl na vlastní straně                                                                                                                                                                                                                                                                                                                                                                     |
| `picksFrom`     | seznam  | prázdný | Z čeho se losuje: `players` pro všechny online a id entit pro každého živého moba toho druhu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `standIn`       | objekt  | žádný   | Mob, který drží stranu, dokud na ní není žádný hráč: `{ "entity": "mypack:herobrine", "at": "23,31,0" }` udržuje jednu takovou entitu naživu na tom místě v Overworldu, přivolá ji, když chybí, a odstraní ji ve chvíli, kdy se ke straně připojí hráč, takže hra běží proti AI, dokud roli nepřevezme hráč. Kontroluje se každých pět sekund; místo musí být v načteném terénu. Ve hře s lobby (`opens.by: leader`) se zástupný mob přivolá jen zatímco lobby čeká a při otevírání kola, takže ten, který padne, zůstane pryč po zbytek kola a jeho konec, dokud nejsou všichni zpět v lobby; bez lobby se padlý zástupný mob nenahrazuje, dokud běží kolo, které končí na `ends.lastStanding` |
| `adoptsOutside` | boolean | `false` | `true`: člen strany přidaný mimo RDPL, příkazem `/scoreboard teams join` nebo funkcí, se zaznamená do sekundy a zachází se s ním, jako by se připojil přes RDPL: dostane `gives` strany, zaujme její místo pro vedení `first` a dostane zprávu, pokud vede. Členové, kteří už na straně byli při načtení světa, se znovu nic nedostanou. `false`: tyto věci dělá jen připojení přes RDPL                                                                                                                                                                                                                                                                                                        |

Tři způsoby, jak se připojit, a strana smí použít všechny. `entities` pojmenovává id entit a cokoli toho typu se připojí při spawnu, čímž balíček dává mobům strany, aniž by se jich dotkl. `spawnBox` si nárokuje kout světa a cokoli, co se spawnuje uvnitř, se připojí, což se hodí na arénu, kde obě strany používají stejného moba. `players` pojmenovává hráče přímo. Kromě toho se hráč může připojit pomocí `/rdplserver team join <name>`, pokud strana nenastaví `joinable` na false, a odejít pomocí `/rdplserver team leave`.

### Startovní výbava a spawn

*týmy*

| Nastavení           | Typ     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                     |
| ------------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives`             | seznam  | prázdný | Předměty vložené do inventáře hráče, když se připojí ke straně: název předmětu pro jeden nebo `{ "item", "count", "unbreakable" }` pro víc, nebo pro takový, který se nikdy neopotřebuje, do libovolného volného slotu a upuštěné k jeho nohám, když žádný není. Rozdá se znovu po resetu, který vyčistí inventáře (`resetClearsInventory`) |
| `gives.unbreakable` | boolean | `false` | `true`: v objektovém tvaru položky `gives` způsobí, že se ten předmět nikdy neopotřebuje. `false`: předmět se opotřebuje jako obvykle                                                                                                                                                                                                       |
| `spawn`             | text    | žádný   | `x,y,z` v Overworldu, kam se hráči strany umístí při otevření kola, takže každá strana začíná na vlastním terénu; bez něj zůstanou tam, kde je nechal reset nebo lobby                                                                                                                                                                      |

### Vedoucí

*týmy*

`leadRuns` přijímá také tvar objektu. Jeho `runs` pojmenuje funkci a `scriptFile` nebo `script`, `args` a `include` stojí vedle něj ve stejném objektu. Funkce běží první, pak skript. Členy skriptu jsou popsány v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Nastavení  | Typ  | Výchozí                            | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------- | ---- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `lead`     | text | `none`                             | Jak se vybírá vedoucí strany: `none`, `first` pro toho, kdo se ke straně připojil nejdřív z těch online, takže se předává v pořadí připojení, zatímco je někdo pryč, a vrací se s ním; dostane o tom zprávu, když přijde, po úvodu a po zadržení, a znovu, když se vedení přenese na něj, `topScore` pro toho, kdo je nejvýš v cíli, který jmenuje `leadOn`, `appointed` pro hráče, kterého jmenuje `leadIs`, `vote` pro toho, koho členové zvolí, nebo `claim` pro toho, kdo si ho nárokuje první. Vedoucí je jen označení a barva a nic víc: nepřináší žádnou moc, takže vedoucí, který se odhlásí, nic nerozbije |
| `leadOn`   | text | prázdný                            | Se `topScore` cíl, podle něhož se členové řadí. Počítá se znovu při každém čtení, takže sleduje skóre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `leadIs`   | text | prázdný                            | S `appointed` hráč, který vede                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `leadSays` | text | `You are the current round leader` | Řekne se hráči, když k němu vedení přijde: při příchodu na stranu, kterou vede, při nárokování, nebo když na něj přejde vedení `first`, kdy nese, kdo odešel. `{side}` je zobrazované jméno strany; prázdné neřekne nic                                                                                                                                                                                                                                                                                                                                                                                             |
| `leadRuns` | text | prázdný                            | Funkce, `namespace:path`, spuštěná jednou pokaždé, když vedení přejde na hráče: první vedoucí i každé další předání. Běží jako vedoucí, na jeho pozici, s oprávněním, které má funkce odměňující pokrok, takže `@s` je vedoucí. Kontroluje se každou sekundu; u vedoucího, který je offline, se spustí, až bude příště online. Restart rozhodne o vedoucím znovu                                                                                                                                                                                                                                                    |

### Sražení k zemi

*týmy*

| Nastavení       | Typ                       | Výchozí                                                                         | Co dělá                                                                                                                                                                                                                                                                              |
| --------------- | ------------------------- | ------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `seconds`       | číslo                     | `0`                                                                             | Jak dlouho hráč této strany zůstane sražený, než vykrvácí, v sekundách. `0` nebo chybějící objekt `down` funkci vypne, takže hráči strany umírají jako obvykle a nic se neposlouchá. Vykrvácení je skutečná smrt, takže skóre, vyřazení i kořist přijdou až tehdy, ne při pádu hráče |
| `reviveSeconds` | číslo                     | `5`                                                                             | Jak dlouho musí spoluhráč, který sám není sražený, stát do 2 bloků od sraženého hráče a krčit se, aby ho oživil. Postup začne od nuly, jakmile se přestane krčit nebo odejde                                                                                                         |
| `says`          | text                      | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Řekne se hráči, když je sražen. `{seconds}` je doba do vykrvácení. Prázdné neřekne nic                                                                                                                                                                                               |
| `revivedSays`   | text                      | `You were revived`                                                              | Řekne se hráči, když ho spoluhráč oživí. Prázdné neřekne nic                                                                                                                                                                                                                         |
| `bleedOutAs`    | `outOfWorld` nebo `cause` | `outOfWorld`                                                                    | Jak hráč zemře, když vyprší čas. `outOfWorld` je obyčejné vykrvácení. `cause` zabije zraněním, které ho sundalo, takže hláška o smrti, dropy a každý skript `player_death` uvidí původního vraha a typ zranění. Příčina se drží jen v paměti                                         |

Člen strany s `down` je místo smrti sražen: drží se na 1 životu, nemůže se hýbat ani skákat (sesednou z čehokoli, na čem jedou, a když se pohnou, vrátí se na místo, kde byli sraženi; Zpomalení na nejvyšší úrovni to ukazuje), září, nedostává žádné zranění kromě propasti, `/kill` a vykrvácení a nemůže útočit, používat předměty ani klikat na bloky či entity. Propast a `/kill` zabijí hráče, který není sražen, rovnou a vykrvácení se počítá jako zabití nepřítelem, který hráče srazil. Oživený hráč se vrátí s polovinou maximálního zdraví. Hráči bez strany umírají jako obvykle a moby se nemění. Stav se drží jen v paměti: hráč, který se odhlásí, zatímco je sražen, zemře, a server, který se zastaví, když je někdo sražen, ho vrátí s 1 životem a bez účinků. Zprávy se zobrazí jako karty `rdpl:downed` a `rdpl:revived`

Když kolo skončí nebo se vynuluje, všichni sražení jsou okamžitě uvolněni: účinky zmizí a mají zase plné zdraví.

### Vlastněné bloky

*týmy*

Blok, který hráč položí, může patřit straně hráče, nebo přímo hráči. Vlastněné bloky jsou základ pro zábory a nájezdy; samy o sobě nemění nic, co hráč vidí. Klíče patří do `settings` šablony světa a `control.ownership` v konfiguraci rozhodne, zda se čtou ([Vrstva ovládání](09-control-1.md#vrstva-ovládání)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Nastavení          | Typ    | Výchozí      | Co dělá                                                                                                                                                                                                                                                                                            |
| ------------------ | ------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`           | seznam | prázdný      | Bloky, které vlastní ten, kdo je položí: `modid:name`, `modid:*` pro každý blok jednoho módu, nebo `*` pro každý blok. Porovnává se podle jména, nikdy podle meta. Prázdný seznam nevlastní nic a funkce nedělá žádnou práci                                                                       |
| `who`              | text   | `team`       | `team` vlastní blok, jen když je jeho položitel na straně, a dá ho straně; `teamOrPlayer` dá položiteli bez strany blok jako jeho vlastní; `player` ho vždy dá položiteli                                                                                                                          |
| `onJoinTeam`       | text   | `keep`       | Vlastní bloky hráče, když se připojí ke straně: `keep` je nechá hráči, `move` je předá straně                                                                                                                                                                                                      |
| `onDissolve`       | text   | `keep`       | Bloky strany, když je strana odebrána z výsledkové tabule: `keep` je nechá zaniklé straně, takže nepatří nikomu; `release` zruší vlastnictví; `remove` vyjme bloky ze světa                                                                                                                        |
| `removeAs`         | text   | `drop`       | S `remove`: `drop` rozbije bloky i s jejich dropy, `vanish` promění bloky ve vzduch                                                                                                                                                                                                                |
| `dissolvePerTick`  | číslo  | `64`         | Vlastněné bloky uvolněné nebo odstraněné za každý tik, všechny chunky dohromady, včetně průchodu (1 až 100000)                                                                                                                                                                                     |
| `checkTicks`       | číslo  | `20`         | Jak často se v tikech kontroluje výsledková tabule kvůli odebraným stranám (1 až 1200)                                                                                                                                                                                                             |
| `teamSource`       | text   | `scoreboard` | Odkud strana pochází: `scoreboard` bere týmy z výsledkové tabule, `ftb` místo toho hráčův tým FTB Teams. `ftb` potřebuje FTB Teams; bez něj se použije výsledková tabule a při startu serveru se zapíše jeden řádek do logu                                                                        |
| `onFtbTeamDeleted` | text   | `follow`     | Čte se jen s `teamSource` `ftb`: co se stane s bloky smazané party FTB. `follow` dělá totéž co `onDissolve`; `keep`, `release` a `remove` berou tytéž hodnoty jako `onDissolve`, jen pro party FTB                                                                                                 |
| `ftbMirror`        | text   | `warn`       | S `team_sync_enabled` na `scoreboard_team` v FTB Teams FTB při přihlášení přesouvá hráče z týmů scoreboardu balíčku do týmů `ftbteams-`. `warn` to při startu serveru zapíše, když balíček týmy definuje; `packWins` navíc po zpracování přihlášení od FTB vrátí hráče zpět do jeho týmu z balíčku |

Blok zůstane vlastněný jen tak dlouho, dokud na tom místě stojí tentýž blok. Blok, který je rozbit, vyhozen do povětří, nahrazen, posunut pístem nebo změněn příkazem, ztratí majitele. Když strana zanikne, její bloky se uvolňují nebo odstraňují po jednom chunku, jak se chunky načítají, takže bloky v chuncích, kam nikdo nechodí, čekají, až se načtou; `/rdplserver ownership sweep` projde každý uložený chunk a dokončí to.

### Zabrané chunky

*týmy*

Strana nebo hráč může zabírat chunky půdy. Zabraný chunk zůstává vlastníkovi, dokud není uvolněn, a níže popsané ochrany rozhodují, co v něm mohou ostatní dělat. Když je `methods` prázdné, nic se nedá zabrat a nic z této části nefunguje. Klíče patří do `settings` šablony světa a `control.claims` v konfiguraci rozhodne, zda se čtou ([Vrstva ovládání](09-control-1.md#vrstva-ovládání)). Zábor chrání každý blok v něm, vlastněný nebo ne; vlastněné bloky se sledují zvlášť.

```json
{
  "settings": {
    "methods": ["command", "item"],
    "claimWho": "team",
    "limitMode": "perMember",
    "limitPerMember": 4,
    "protectBreak": true,
    "protectPlace": true,
    "protectPvp": true,
    "message": true,
    "claimOnDissolve": "release",
    "ftbPolicy": "independent",
    "ftbAllies": "ally",
    "ftbClaimsOnRdpl": "deny",
    "dissolveOnFtbLand": "skip",
    "fakePlayers": "owner"
  }
}
```

| Nastavení                | Typ     | Výchozí       | Co dělá                                                                                                                                                                                                                                                 |
| ------------------------ | ------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `methods`                | seznam  | prázdný       | Jak se dá zábor udělat: `command` pro tvary `/rdplserver claim`, `item` pro zabírací předmět, `block` pro zabírací blok. Libovolná kombinace. Prázdné znamená, že nic nejde zabrat                                                                      |
| `claimWho`               | text    | `team`        | Komu zábor patří. `team` ho dá straně zabírajícího a potřebuje ji; `teamOrPlayer` dá zabírajícímu bez strany zábor jeho samotnému; `player` ho vždy dá zabírajícímu                                                                                     |
| `commandRadius`          | číslo   | `3`           | Nejvíce chunků na každou stranu, které smí `/rdplserver claim <radius>` vzít (0 až 64)                                                                                                                                                                  |
| `commandLevel`           | číslo   | `0`           | Úroveň oprávnění, kterou potřebují příkazy claim, unclaim a claims. 0 znamená každého (0 až 4)                                                                                                                                                          |
| `opLevel`                | číslo   | `2`           | Úroveň oprávnění, která smí jednat se zábory jiného vlastníka a při `claim for` přeskakuje níže uvedené limity (0 až 4)                                                                                                                                 |
| `item`                   | text    | prázdný       | Zabírací předmět jako `modid:name`. Prázdné znamená žádný zabírací předmět                                                                                                                                                                              |
| `itemConsume`            | boolean | `false`       | `true`: každý zabraný chunk spotřebuje jeden zabírací předmět a uvolnění žádný nevrací. `false`: zábor nespotřebuje žádný zabírací předmět                                                                                                              |
| `block`                  | text    | prázdný       | Zabírací blok jako `modid:name`. Prázdné znamená žádný zabírací blok                                                                                                                                                                                    |
| `blockRadius`            | číslo   | `0`           | Kolik chunků na každou stranu zabere položený zabírací blok. 0 je jen jeho vlastní chunk (0 až 64)                                                                                                                                                      |
| `blockOverlap`           | text    | `refuse`      | Co udělá zabírací blok, když jeho čtverec narazí na chunk jiného vlastníka. `refuse` položení zruší; `skip` vezme jen volné chunky                                                                                                                      |
| `claimCheckTicks`        | číslo   | `100`         | Jak často, v tikech, se načtené zabírací bloky kontrolují, zda nebyly rozbity nebo posunuty (1 až 1200)                                                                                                                                                 |
| `limitMode`              | text    | `flat`        | `flat` dá každému `limit`; `perMember` dá každému členu strany `limitPerMember`; `score` čte z objektivu `limitScore` výsledkové tabule                                                                                                                 |
| `limit`                  | číslo   | `16`          | Nejvíce chunků, které může každý zabírající držet v režimu `flat`. 0 znamená žádné zábory pro daného vlastníka                                                                                                                                          |
| `limitPerMember`         | číslo   | `4`           | Chunky, které přidá každý člen strany v režimu `perMember`. Hráč je jeden člen                                                                                                                                                                          |
| `limitScore`             | text    | prázdný       | Objektiv, který drží limit každého zabírajícího v režimu `score`. Limit strany je součet skóre jejích členů                                                                                                                                             |
| `mustTouch`              | boolean | `false`       | `true`: nový chunk musí sdílet hranu s chunkem, který vlastník už má, kromě prvního záboru vlastníka. `false`: nový chunk může stát odděleně od chunků vlastníka                                                                                        |
| `minDistance`            | číslo   | `0`           | Nejméně chunků, které nový zábor nechá mezi sebou a záborem jiného vlastníka. 0 dovoluje dotyk                                                                                                                                                          |
| `spawnRadius`            | číslo   | `0`           | Žádný zábor v tomto počtu chunků od spawnu dimenze (0 až 64)                                                                                                                                                                                            |
| `dimensions`             | seznam  | prázdný       | Id dimenzí, ve kterých zábory fungují. Prázdné znamená všechny dimenze                                                                                                                                                                                  |
| `dimensionsAreBlacklist` | boolean | `false`       | `true`: zábory ve `dimensions` nefungují. `false`: fungují jen v nich                                                                                                                                                                                   |
| `orphanAccess`           | text    | `locked`      | Půda, jejíž vlastník zmizel. `locked` nepustí nikoho kromě operátorů; `open` pustí každého dovnitř a ignoruje ochrany, zatímco chunk zůstává zabraný                                                                                                    |
| `fakePlayers`            | text    | `deny`        | Zda fake hráči, například stroje, smějí jednat v záborech jiných. `deny` jim to zakáže; `allow` dovolí; `owner` dovolí fake hráči, jehož UUID je členem vlastníka záboru. Hráč bez připojení se počítá jako fake, stejně jako ve FTB                    |
| `fakePlayerBlocks`       | text    | `source`      | Bloky, které položí fake hráč: `source` je vlastní podle toho, jak rozhodne zdroj týmů (party FTB pro UUID člena); `none` jim žádného vlastníka nedá na žádném zdroji                                                                                   |
| `ftbAllies`              | text    | `none`        | `ally` dovolí spojencům party FTB jednat v záborech, které ta party vlastní, stejně jako jejím členům. Vyžaduje `teamSource` `ftb`                                                                                                                      |
| `ftbClaimsOnRdpl`        | text    | `allow`       | `deny` zabrání tomu, aby FTB Chunks zabral chunk, který drží nebo ještě uklízí zábor RDPL, nebo chunk v dimenzi, kde zábory RDPL nefungují                                                                                                              |
| `dissolveOnFtbLand`      | text    | `purge`       | S `remove` `skip` zruší čekající úklid chunku, který FTB Chunks mezitím zabralo, a jeho bloky nechá být                                                                                                                                                 |
| `denyMessage`            | boolean | `true`        | `true`: hráč zastavený záborem je o tom informován, nejvýš jednou za sekundu. `false`: žádná zpráva se neposílá                                                                                                                                         |
| `protectBreak`           | boolean | `false`       | `true`: ostatní nesmějí rozbíjet bloky ani zasahovat do rámů na obrázky, obrazů a stojanů na zbroj v záboru. `false`: mohou                                                                                                                             |
| `protectPlace`           | boolean | `false`       | `true`: ostatní nesmějí pokládat bloky ani plnit kbelíky v záboru. `false`: mohou                                                                                                                                                                       |
| `protectUse`             | boolean | `false`       | `true`: ostatní nesmějí používat bloky, které jmenuje `useBlocks`, pokud je `useExceptions` nepustí, ani otevírat inventář entity v záboru. `false`: mohou ty bloky používat a otevírat inventáře entit v záboru                                        |
| `useBlocks`              | seznam  | `*`           | Bloky, které `protectUse` ostatním zakazuje, jako `modid:name`, `modid:*`, nebo `*` pro každý blok                                                                                                                                                      |
| `useExceptions`          | seznam  | prázdný       | Bloky, které `protectUse` ostatním přesto povoluje, psané stejně jako `useBlocks`                                                                                                                                                                       |
| `protectExplosions`      | boolean | `false`       | `true`: výbuchy v záboru neničí bloky. `false`: ničí je                                                                                                                                                                                                 |
| `protectMobGriefing`     | boolean | `false`       | `true`: mob stojící v záboru nemůže měnit jeho bloky, například enderman, který jeden odnese, nebo zombie, který rozbije dveře. `false`: může                                                                                                           |
| `protectFluids`          | boolean | `false`       | `true`: tekutiny neproudí do záboru z půdy, kterou drží někdo jiný. `false`: proudí                                                                                                                                                                     |
| `protectPistons`         | boolean | `false`       | `true`: písty nemohou z venku strkat bloky do záboru ani z něj ven. `false`: mohou                                                                                                                                                                      |
| `protectFire`            | boolean | `false`       | `true`: oheň se do záboru z venku nešíří a nepálí jeho bloky. `false`: šíří se a pálí je                                                                                                                                                                |
| `mobGriefingAt`          | text    | `mob`         | Kde se dívá `protectMobGriefing`. `mob`: na blok, ve kterém mob stojí. `block`: na blok, na kterém pracuje, jako když kopající mob nebo nájezdník rozbíjí dveře. `either`: na oba. Práce na kovadlině a sbírání předmětů moby se řídí stejným pravidlem |
| `mobGriefingOwners`      | boolean | `false`       | `true`: mob, jehož tým na scoreboardu zábor vlastní, smí své bloky stále měnit. `false`: moby vlastníka jsou odmítnuty jako všechny ostatní                                                                                                             |
| `protectGrowth`          | boolean | `false`       | `true`: strom, který roste z pravidla `tree_growth`, přeskočí každý blok, který by přistál v záboru patřícím někomu jinému, nebo který pravidlo zóny `place` odmítá. `false`: stromy rostou do jakéhokoli záboru                                        |
| `protectMobSpawning`     | boolean | `false`       | `true`: nepřátelské moby se v záboru nespawnují. Spawner je zadržen jen tehdy, když je `gateSpawners` `true`. `false`: spawnují se jako dřív                                                                                                            |
| `gateSpawners`           | boolean | `false`       | `true`: spawnery se řídí podmínkami spawnu, zámky spawnu i `protectMobSpawning`. `false`: spawner je ignoruje                                                                                                                                           |
| `protectPvp`             | boolean | `false`       | `true`: hráči si v záboru neublíží. Členové vlastníka mezi sebou výjimku nemají. `false`: mohou si ublížit                                                                                                                                              |
| `protectStorageMobs`     | boolean | `false`       | `true`: ostatní nemohou otevřít úložiště moba v záboru shift-kliknutím na něj ani do něj vylít kbelík. Členové vlastníka a operátoři projdou. `false`: ostatní mohou                                                                                    |
| `message`                | boolean | `false`       | `true`: hráč, který přejde hranu záboru, je informován, čí je to země. `false`: nedostane žádnou zprávu                                                                                                                                                 |
| `messageWilderness`      | boolean | `false`       | `true`: hráč, který přejde ze záboru na nezabranou půdu, je o tom informován také. `false`: nedostane žádnou zprávu                                                                                                                                     |
| `claimOnDissolve`        | text    | `keep`        | Co se stane se zábory zaniklého vlastníka. `keep` je ponechá pod zaniklým vlastníkem; `release` je uvolní; `remove` vezme zemi zpět a odstraní, co na ní bylo postaveno                                                                                 |
| `restore`                | boolean | `false`       | `true`: s `remove` se chunk nejdřív vrátí z čisté kopie, pokud ji kopie pokrývá. `false`: žádný chunk se z kopie nevrací                                                                                                                                |
| `regenerate`             | boolean | `false`       | `true`: s `remove` se chunk, který obnova nepokryje, znovu vygeneruje ze semene světa. `false`: žádný chunk se neregeneruje                                                                                                                             |
| `restorePerTick`         | číslo   | `1`           | Kolik sekcí se obnoví nebo znovu vygeneruje za každý tik, všechny chunky dohromady (1 a výš)                                                                                                                                                            |
| `movePlayers`            | boolean | `true`        | `true`: hráči uvnitř chunku, který se má obnovit nebo znovu vygenerovat, jsou nejdřív přesunuti ven. `false`: nejsou přesunuti                                                                                                                          |
| `entities`               | text    | `keep`        | Co se stane s entitami v obnoveném nebo znovu vygenerovaném chunku. `keep` je ponechá; `remove` odstraní každou entitu, která není hráč                                                                                                                 |
| `ftbPolicy`              | text    | `independent` | Jak zábory sedí vedle záborů FTB Chunks: `independent` je ignoruje; `yield` nechá chunky FTB na FTB; `exclusive` odmítá zábory RDPL, zatímco jsou aktivní zábory FTB                                                                                    |

**Zabírání.** `command` uvádí tvary `/rdplserver claim`, a jen když je v `methods`. `item` zabere chunk, na který se použije, nebo chunk, ve kterém hráč stojí, když se použije ve vzduchu; plížení se s ním zábor ruší. `block` zabere chunk položeného zabíracího bloku, nebo každý chunk ve čtverci o `blockRadius` kolem něj, a rozbití bloku uvolní přesně ty chunky, které udělal. Kdokoli ze strany smí zabírat a uvolňovat pro ni, protože výsledkové tabule nemají vedoucího.

**Limity.** Nový zábor se kontroluje v tomto pořadí a první neúspěšná kontrola dá svou jedinou zprávu: dimenze, poloměr spawnu, obsazeno jiným vlastníkem, chunk, který se ještě uklízí, limit, `mustTouch`, `minDistance`. Operátoři zabírající příkazem `claim for` přeskakují limit, `mustTouch`, `minDistance` a `spawnRadius`. Limit 0 znamená žádné zábory pro daného vlastníka.

**Ochrana.** Člen vlastníka záboru projde, stejně jako operátor na `opLevel` nebo výš. Každý klíč `protect*` je vlastní obslužná rutina události hry na normální prioritě, takže zamítnutí od FTB Chunks přijde první a ukáže se jen jedna zpráva. `protectPlace` pokrývá také entitní podoby pokládání a použití kbelíku; `protectUse` pokrývá také rámy na obrázky a stojany na zbroj. Rozvaděče, výdejníky a jiné stroje, které přesouvají předměty bez hráče, zastaveny nejsou, stejně jako mod, který mění bloky přímým voláním. Moby mimo zábor, které do něj prorazí, nejsou pokryty `protectMobGriefing`.

**Zprávy při vstupu a odchodu.** S `message` je hráč, který přejde hranu záboru do jiného vlastnictví, informován na panelu akcí zprávou `Entering <owner>'s land` nebo `Leaving <owner>'s land`: zelenou pro člena, červenou pro ostatní a žlutou pro půdu bez vlastníka. `messageWilderness` přidá `Wilderness`, když hráč přejde ze záboru na nezabranou půdu. Teleporty a respawny se počítají jako přechod při další kontrole.

**Rozpuštění.** Když je strana odebrána z výsledkové tabule, nebo je parta FTB smazána s `onFtbTeamDeleted`, rozhodne `claimOnDissolve` o jejích záborech. `keep` je ponechá drženy pod zaniklým vlastníkem, takže `orphanAccess` rozhoduje, kdo smí dovnitř. `release` je okamžitě uvolní a vlastněné bloky na té půdě se řídí `onDissolve`. `remove` zábory okamžitě uvolní a pak prochází každý chunk po řadě: obnovení, pokud je `restore` `true` a čistá kopie chunk pokrývá; regenerace, pokud je `regenerate` `true`; jinak se odeberou jen vlastněné bloky, jak říká `removeAs`. Obnova čte čistou kopii uloženou v `rdpl-pristine/<world>` vedle uložené hry. Regenerace obnoví tvar terénu jen ze semene, bez stromů, rud a staveb, takže věrný výsledek potřebuje obnovu na předgenerované oblasti. Obnova a regenerace nahradí každý blok v chunku, ať ho položil kdokoli. Práce je líná: chunk se zařadí, když se načte, každý tik se dokončí `restorePerTick` sekcí, a chunk s hráčem uvnitř čeká, pokud `movePlayers` hráče nepřesune na nejbližší bezpečné místo mimo každý čekající chunk. `entities` rozhoduje, zda mobové, předměty a vozidla v obnoveném chunku zůstanou.

**FTB Chunks a `no_wilderness`.** S `no_wilderness=true` ve FTB Chunks FTB také přestane stavět v chuncích, které drží jen zábor RDPL, protože je FTB vidí jako nezabrané. Nastavte ji na `false`, nebo použijte `ftbPolicy` `yield` a nechte hráče zabírat přes FTB Chunks.

**FTB Chunks.** `ftbPolicy` se čte samo o sobě a zábory RDPL a zábory FTB Chunks jsou oddělené záznamy. `independent` (výchozí) zábory FTB ignoruje. `yield` odmítne zábor na chunku, který drží FTB, a ochranu tam nechá na FTB, takže zábor udělaný předtím, než ho FTB převzalo, přestane chránit, dokud ho FTB drží. `exclusive` odmítá každý zábor RDPL, ukazuje hráči na příkaz záboru FTB a vypíná ochranu RDPL, zatímco jsou aktivní zábory FTB. Když žádné zábory FTB aktivní nejsou, `yield` a `exclusive` fungují jako `independent` a při startu serveru se zapíše jeden řádek do logu.

### Pravidla zón

*týmy*

`<namespace>/zones/*.json`

Název souboru si zvolíš sám, čte se jen složka, jedna zóna na soubor a více souborů se skládá. Zóna je pevná oblast jedné dimenze, kde hráči nesmějí ničit, pokládat, používat nebo otevírat určité věci, případně létat. Je to statické pravidlo a žádný zábor nepotřebuje.

```json
{
  "id": "rift_rules",
  "where": { "dimension": "ftb:rift", "box": [-256, -64, -207, 192, 320, 256], "claim": false },
  "except": { "creative": true, "tag": "builder" },
  "break": { "allow": ["#minecraft:logs"] },
  "place": { "deny": "all", "on": ["#mypack:altar_base"] },
  "use": { "deny": ["minecraft:ender_pearl"] },
  "open": { "allow": ["minecraft:chest"] },
  "fly": false,
  "message": "mypack.rift.nope"
}
```

`enter` a `leave` přijímají tvar objektu, s `runs` a členy skriptu vedle něj; funkce běží první, pak skript. `when` přijímá člen `script` vedle svých klíčů JSON: zóna platí, dokud skript vrací true. Skript, který selže, se počítá jako nepravda, takže zóna neplatí, a log to uvádí. Členy skriptu jsou popsány v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

Druhý soubor zón, který drží nástroje a poškození mimo ohraničený kvádr pro všechny kromě hráčů v kreativním režimu. Hráči v kreativním režimu tam mohou dál motykou orat a zvířata ranit:

```json
{
  "id": "farm_guard",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "except": { "creative": true },
  "denyToolActions": ["hoe_till", "axe_strip", "shovel_flatten"],
  "damage": { "entities": ["minecraft:cow", "minecraft:pig", "#creature"], "unlessAttackerInside": true },
  "open": { "allow": ["minecraft:chest"], "close": true }
}
```

| Klíč              | Povinné | Hodnota          | Výchozí            | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------- | ------- | ---------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | ne      | text             | název souboru      | Název, pod kterým log zónu uvádí                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `where`           | ne      | objekt           | celý svět          | Kde zóna je. Hráč je v zóně, když sedí každý zadaný rozsah. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                       |
| `except`          | ne      | objekt           | nikdo              | Hráči, které zóna nechá být. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `break`           | ne      | objekt           | žádné pravidlo     | Které bloky smí hráč rozbít. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `place`           | ne      | objekt           | žádné pravidlo     | Které bloky smí hráč položit a na čem smí stát. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `use`             | ne      | objekt           | žádné pravidlo     | Které předměty smí hráč použít pravým kliknutím                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `open`            | ne      | objekt           | žádné pravidlo     | Které kontejnery smí hráč otevřít                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `denyToolActions` | ne      | text nebo seznam | žádný              | Akce s nástroji, které se uvnitř zóny odmítnou: `hoe_till` (motyka, která mění hlínu nebo trávu na pole), `axe_strip` (sekera, která odlupuje kůru kmene) a `shovel_flatten` (lopata, která mění trávu na cestu). Názvy nerozlišují velká a malá písmena. Opracovávaný blok musí být uvnitř zóny a odmítnutý hráč vidí `message` zóny. Hodnota, která není ani text, ani seznam, položka, která není text, a název, který není žádným ze tří, se každý zaloguje a ignoruje |
| `damage`          | ne      | objekt           | žádný              | Chrání živé tvory před poškozením uvnitř zóny. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `mobs`            | ne      | objekt           | žádný              | `{"deny": [ids or kinds]}`: živé bytosti těchto id nebo druhů, například `#monster`, se odstraní, jakmile se v zóně spawnou nebo přivolají, a přirozené spawny tam jsou odmítnuty. Moby už ve světě zůstávají. Hráči a `except` nehrají roli                                                                                                                                                                                                                               |
| `fly`             | ne      | logická hodnota  | `true`             | `false`: jednou za sekundu je hráč uvnitř zóny, který letí, stažen k zemi a ztratí schopnost létat, pokud není v kreativním nebo divákovském režimu; tam se zastaví jen let                                                                                                                                                                                                                                                                                                |
| `message`         | ne      | text             | `rdpl.zone.denied` | Klíč jazyka zobrazený nad hotbarem hráči, který je odmítnut, nejvýše každé dva sekundy. Výchozí klíč `rdpl.zone.denied` říká „Tady to udělat nemůžeš“                                                                                                                                                                                                                                                                                                                      |

| Klíč `where`   | Hodnota              | Co dělá                                                                                                                                              |
| -------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`    | název dimenze        | Jen tato dimenze, pojmenovaná jako všude jinde v RDPL, s namespace i bez něj. Vynecháno: každá dimenze                                               |
| `dimensions`   | seznam názvů dimenzí | Jen tyto dimenze, pojmenované stejným způsobem. Když chybí, všechny dimenze. Pokud je uvedeno i `dimension`, musí oba sedět                          |
| `environments` | seznam názvů         | Jen tam, kde je v bloku aktivní jedno z těchto prostředí, jak je popsáno v [Prostředí](06-the-world.md#prostředí). Když chybí, jakékoli              |
| `seasons`      | seznam názvů         | Jen když je dimenze v jednom z těchto ročních období. Když chybí, jakékoli                                                                           |
| `biomes`       | seznam názvů         | Jen v těchto biomech, pojmenovaných jako všude jinde, s `#name` pro typ biomu. Když chybí, jakékoli                                                  |
| `structures`   | seznam názvů         | Jen do 32 bloků od jedné z těchto struktur, pojmenovaných jako v `structures` karty. Když chybí, jakékoli                                            |
| `team`         | seznam názvů týmů    | Jen pro hráče v jednom z těchto týmů na scoreboardu. Zóna s `team` se nevztahuje na poškození bez hráče jako útočníka. Když chybí, každý hráč        |
| `box`          | šest čísel bloků     | `[x1, y1, z1, x2, y2, z2]`, dva protilehlé rohy v libovolném pořadí, oba včetně. Blok, se kterým se pracuje, musí být uvnitř. Vynecháno: bez omezení |
| `claim`        | logická hodnota      | `true`: jen uvnitř chunků zabraných v [Zabrané chunky](#zabrané-chunky). `false` nebo vynecháno: zábory nerozhodují                                  |

| Klíč `except` | Hodnota           | Co dělá                                                                                                                                                                          |
| ------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `creative`    | logická hodnota   | `true`: hráči v kreativním režimu se přeskočí                                                                                                                                    |
| `tag`         | text              | Hráči s touto značkou scoreboardu, nastavenou přes `/tag`, se přeskočí                                                                                                           |
| `team`        | seznam názvů týmů | Hráči v jednom z těchto týmů na scoreboardu se přeskočí                                                                                                                          |
| `standing`    | objekt            | Hráči, kteří ji splňují, se přeskočí. Přijímá stejné klíče jako `standing` u brány: `team`, `notTeam`, `anyTeam`, `tag`, `objective` s `scoreAtLeast`, `scoreOf` a `dietAtLeast` |

`break`, `place`, `use` a `open` mají každý tyto klíče. Všechny jsou nepovinné a pravidlo bez nich se ignoruje a log to řekne.

| Klíč    | Hodnota              | Co dělá                                                                                                                                                                         |
| ------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `allow` | seznam id nebo tagů  | Povoleno je jen tohle, vše ostatní je odmítnuto                                                                                                                                 |
| `deny`  | seznam, nebo `"all"` | Tohle je odmítnuto. `"all"` odmítne všechno                                                                                                                                     |
| `on`    | seznam id nebo tagů  | Jen u `place`: blok smí být položen, jen když je blok pod ním jedním z těchto. Platí navrch k `allow` a `deny`, takže položení, které ostatní klíče odmítnou, zůstane odmítnuto |
| `close` | logická hodnota      | Jen u `open`: zavře i kontejner, který je už otevřený. Výchozí `false`. Viz níže                                                                                                |

Položka je id bloku nebo předmětu, například `minecraft:chest`, id končící na `*` pro celý namespace, například `minecraft:*`, nebo `#name` pro tag. `break`, `place` a `open` odpovídají blokům podle id a tagu bloku, `use` odpovídá předmětu v ruce hráče podle id a tagu předmětu a `on` odpovídá bloku pod ním. Id nebo tag, který nic nezaregistruje, se zapíše do logu a neodpovídá ničemu.

**`open`** platí jen pro blok, který se při použití otevře jako nabídka: blok s kontejnerem nebo strojem (truhla, pec, rozvaděč), pracovní stůl nebo kovadlina, a pro blok entity, který nabídku nabízí. Jiný blok `open` nikdy neodmítne, ať `allow` vypisuje cokoli. Odmítnutý klik nedělá nic, takže se kontejner neotevře.

**`use`** odmítá jen předmět. Pravý klik na blok s odmítnutým předmětem blok stále spustí, například tlačítko. Blok pod kliknutím do pravidla nepatří.

**`damage`** odmítne poškození uvedených živých věcí, zatímco stojí uvnitř zóny, ať je útočník kdekoli. Testuje se blok, na kterém entita sama stojí, proti `where`. Položka v `entities` je id entity, například `minecraft:pig`, s `minecraft:` nebo bez něj, druh (`#monster`, `#creature`, `#ambient` nebo `#water_creature`), nebo tag typu entity s namespace, například `#c:bosses`. Poškození, které obchází nezranitelnost, například void nebo `/kill`, se nikdy neodmítne. Hráč, který útočí a odpovídá `except`, se nikdy neodmítne, takže zóna, která vyjímá kreativní hráče, nechá jejich útoky fungovat. Odmítnutý útočník, který je hráč, vidí `message` zóny; ostatní útočníci se zastaví bez zprávy. `damage`, které není objekt, `entities`, které není seznam, položka `#`, která není ani druh, ani tag entity, položka, která není text, nebo seznam `entities` bez použitelné položky, se zaloguje a `damage` se ignoruje.

| Klíč `damage`          | Povinné | Hodnota                 | Výchozí | Co dělá                                                                                                   |
| ---------------------- | ------- | ----------------------- | ------- | --------------------------------------------------------------------------------------------------------- |
| `entities`             | ano     | seznam id, druhů a tagů | žádný   | Živé věci, které zóna chrání                                                                              |
| `unlessAttackerInside` | ne      | logická hodnota         | `false` | `true`: poškození od útočníka, který je také uvnitř zóny, je povoleno a odmítne se jen poškození zvenčí   |
| `allowNoAttacker`      | ne      | logická hodnota         | `false` | `true`: poškození bez útočníka, například pádem, ohněm nebo lávou, je povoleno. `false`: odmítne se i ono |

Hodnota `unlessAttackerInside` nebo `allowNoAttacker`, která není `true` ani `false`, se zapíše do logu a počítá se jako `false`.

**`close`** dělá, že `open` posuzuje víc než blok, na který se kliklo. S ním se kontejner, který hráč otevřel kliknutím na blok mimo zónu, hned zavře, pokud hráč stojí uvnitř zóny a pravidlo `open` ten blok odmítne. Hráč uvidí `message` zóny. Bez něj rozhoduje jen kliknutý blok. `close` se čte jen v `open` a počítá se jako `false`, pokud není `true` nebo `false`; jinak se to zapíše do logu. Zavírá kontejnery otevřené kliknutím na blok, ne ty otevřené jinak.

Zónový soubor, v němž chybí všechny z `break`, `place`, `use`, `open`, `damage`, `denyToolActions` nebo `fly: false`, se ignoruje a log to řekne. `where.box` s jiným počtem hodnot než šest se zapíše do logu jako `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone` a zóna se nenačte.

**Kdo je v zóně.** `break`, `place` a `open` se dívají na blok, který se rozbíjí, pokládá nebo na který se klikne, takže hráč venku nemůže pracovat s bloky uvnitř zóny a hráč uvnitř může pracovat s bloky venku. `use` na bloku funguje stejně, kdežto `use` ve vzduchu a `fly` se dívají na blok, ve kterém hráč stojí. Zóna bez `where` pokrývá každého ve světě. Hráči, na které sedí `except`, nejsou nikdy odmítnuti a nikdy staženi k zemi.

**Let.** `fly: false` jen vypíná létání. Hráč, který zónu opustí, zůstane s vypnutým létáním, dokud mu něco jiného nedá létání znovu, například kreativní režim nebo příkaz.

Bez souboru není nic omezeno. Log po načtení souborů vypíše `Loaded N zone(s)` a `/rdplserver reload` je načte znovu.

## Bodování

*herní režimy*

`<namespace>/scoring/*.json`

Název souboru si zvolíš sám, čte se jen složka, a více souborů se skládá. Každý soubor je jeden cíl.

Cíl je skutečný cíl na tabulce skóre samotné hry, takže ho čte `/scoreboard players list` a uchová si své skóre přes uložení. `criterion` je to, co hra počítá sama: `dummy` pro skóre, kterým hýbe jen tento balíček, nebo `deathCount`, `playerKillCount`, `totalKillCount`, `health`, `air`, `armor`, `food`, `level`, `xp`, `trigger`, nebo jakákoli statistika zapsaná tak, jak ji bere `/scoreboard`, například `minecraft.custom:minecraft.jump`. Statistika z 1.12.2, například `stat.jump`, se čte jako ta, kterou se stala.

```json
{
  "name": "kaboom",
  "displayName": "Kills",
  "criterion": "dummy",
  "display": "sidebar",
  "render": "integer",
  "teamTotals": true,
  "individuals": false,
  "carries": false,
  "awardsTo": "totals",
  "tiebreak": true,
  "points": {
    "kill": { "mypack:zombie_a": 1, "mypack:zombie_b": 1 },
    "death": -1,
    "revive": 2,
    "raid": true,
    "order": true,
    "ownKill": -1
  },
  "opens": { "by": "leader", "lobby": "0,64,0", "says": "Waiting for {leader} to start the round", "leaderSays": "Type /rdpl round start", "lobbyJoins": true, "joinsSays": "Round is in progress, you can join after it ends" },
  "ends": {
    "afterMinutes": 10,
    "atScore": 100,
    "afterRounds": 3,
    "lastStanding": false,
    "outSays": "You are out until the round ends",
    "locksTeams": true,
    "resets": true,
    "intermissionSeconds": 10,
    "intermissionSays": "Round cooldown {seconds}",
    "startsSays": "Round starting in {seconds}"
  },
  "results": {
    "card": true,
    "title": "Final standings",
    "icon": "minecraft:tnt",
    "image": "mypack:textures/gui/results.png",
    "background": "1E2630",
    "seconds": 15
  }
}
```

### Cíl

*bodování*

| Nastavení     | Typ     | Výchozí                  | Co dělá                                                                                                                                                                                                                                                                           |
| ------------- | ------- | ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | text    | název souboru            | Jméno cíle na tabulce skóre, 1 až 16 znaků                                                                                                                                                                                                                                        |
| `displayName` | text    | jméno                    | Co se hráčům ukazuje místo jména                                                                                                                                                                                                                                                  |
| `criterion`   | text    | `dummy`                  | Co hra počítá sama. Neznámé se odmítne s řádkem, který to říká                                                                                                                                                                                                                    |
| `display`     | text    | prázdný                  | `sidebar`, `list`, `belowName` (přijímá se i `below_name`) nebo `sidebar.team.<color>`. Prázdné ho nezobrazí nikde; není žádná obrazovka tabulky skóre, kterou by šlo otevřít                                                                                                     |
| `render`      | text    | vlastní hodnota kritéria | `integer` nebo `hearts`                                                                                                                                                                                                                                                           |
| `teamTotals`  | boolean | `true`                   | `true`: body přistanou na řádku pojmenovaném podle týmu člena. `false`: body na ten řádek nepřistanou                                                                                                                                                                             |
| `individuals` | boolean | `false`                  | `true`: body přistanou i na řádku pro samotného člena. `false`: nepřistanou                                                                                                                                                                                                       |
| `carries`     | boolean | `false`                  | `true`: cíl přežije reset mapy místo toho, aby se s ním smazal. Zápasová bilance výher kol je jeden z nich. `false`: smaže se s mapou                                                                                                                                             |
| `awardsTo`    | text    | prázdný                  | Jiný cíl, kterému tento předá bod, když skončí, straně, která vedla. Pořadí úrovní nic nerozdává                                                                                                                                                                                  |
| `tiebreak`    | boolean | `false`                  | `true`: kolo, které skončí nahoře nerozhodně, vylosuje jednu z remizujících stran náhodou světa, losování zapíše do logu a udělí ji jako obvykle. Zápas, cíl bez `awardsTo`, losuje stejně a jmenuje vylosovanou stranu na začátku svých výsledků. `false`: remíza se nerozhoduje |

### Body

*bodování*

| Nastavení           | Typ        | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                           |
| ------------------- | ---------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `points.kill`       | objekt     | prázdný | Id entity na body, připsané straně zabijáka. `minecraft:player` boduje zabití hráče; `entity@rank`, například `minecraft:zombie@brute`, boduje jen moba této hodnosti                                                                                                                                             |
| `points.kill` klíče | text       | žádný   | Vedle `id` a `id@rank` může klíč být druh (`#monster`, `#creature`, `#ambient` nebo `#water_creature`), který boduje každého moba tohoto druhu, nebo `*`, který boduje každou entitu. Zabití vezme nejkonkrétnější klíč, který sedí: `id@rank`, pak `id`, pak druh, pak `*`. Když chybí, bodují jen id a hodnosti |
| `points.dimensions` | seznam     | všechny | Id dimenzí, které bodují. Body za zabití, smrt, oživení, nájezd nebo pracovní příkaz se počítají jen tehdy, když se to stane v jedné z nich. Když chybí nebo je prázdný, bodují všechny dimenze                                                                                                                   |
| `points.death`      | celé číslo | `0`     | Body, kdykoli člen zemře, ať už jakkoli. Může být záporné                                                                                                                                                                                                                                                         |
| `points.revive`     | celé číslo | `0`     | Body pro člena, který oživí sraženého spoluhráče, připsané oživujícímu. Smí být záporné                                                                                                                                                                                                                           |
| `points.raid`       | boolean    | `false` | `true`: přebírá `points` každého vyhraného [nájezdu](#nájezdy): každému hráči v dosahu se tolik připíše na řádek jeho strany a s `individuals` i na jeho vlastní. `false`: nájezdy nepřidělují žádné body                                                                                                         |
| `points.order`      | boolean    | `false` | `true`: přebírá `points` každé splněné [zakázky](05-creatures-and-hazards.md#zakázky): každému odměněnému hráči se tolik připíše na řádek jeho strany a s `individuals` i na jeho vlastní. `false`: zakázky nepřidělují žádné body                                                                                |
| `points.ownKill`    | celé číslo | `0`     | Body za zabití člena vlastní strany zabijáka, místo hodnoty `kill`. 0 za to nebodují nic; záporné číslo je trest                                                                                                                                                                                                  |

`points` je to, co tento mód přidává nad to, co hra počítá, přivedené do téhož cíle, takže ho `/scoreboard` pořád čte. `kill` má hodnotu tolika bodů za každé zabité id entity, připsaných straně zabijáka; `death` má hodnotu tolika bodů, kdykoli zemře člen strany, a může být záporné. S `teamTotals` body dopadají na řádek pojmenovaný podle týmu, díky čemuž postranní panel ukáže čtyři strany místo řádku pro každého moba. `individuals` přidá i řádek pro každého člena a je ve výchozím stavu `false`, protože řádek na UUID moba působí jako šum.

### Jak kolo končí

*bodování*

| Nastavení           | Typ        | Výchozí                            | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------- | ---------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.atScore`      | celé číslo | `0`                                | Zápas skončí ve chvíli, kdy některá strana dosáhne této hodnoty. Při 0 zápas na skóre nikdy nekončí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `ends.afterMinutes` | celé číslo | `0`                                | Zápas skončí po tolika minutách. 0 nikdy nekončí na čas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `ends.afterRounds`  | celé číslo | `0`                                | Pro cíl, jemuž jiný cíl předává `awardsTo`: zápas skončí, jakmile bylo celkem uděleno tolik kol, ať je vzal kdokoli. 0 nikdy nekončí na kola                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `ends.lastStanding` | boolean    | `false`                            | `true`: kolo skončí, když zůstane stát jen jedna strana. Stranami ve hře jsou ty, které mají hráče nebo živého moba při otevírání kola, nejméně dvě; hráč, který zemře, je venku, zpět jako pozorovatel, dokud kolo neskončí, a strana, jejíž hráči jsou všichni venku nebo pryč a jejíž mobové jsou všichni mrtví, padla. Strana, která zůstane stát, kolo vyhraje a `awardsTo` ho pro ni zaznamená bez ohledu na skóre. S `resets` a `opens.by: leader` se hra pak vrátí do lobby. `standIn` strany se znovu nepřivolá, dokud takové kolo běží. `false`: žádné kolo neskončí tím, že zůstane stát jen jedna strana |
| `ends.outSays`      | text       | `You are out until the round ends` | Co se řekne vyřazenému hráči. Prázdné neřekne nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `ends.watchesBoard` | boolean    | `false`                            | `true`: cíl tabulky skóre se sleduje a kolo skončí, jakmile dosáhne `atScore`, ať se tam dostal jakkoli. Potřebuje `atScore` nad 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `ends.locksTeams`   | boolean    | `true`                             | `true`: připojení ke straně během běžícího kola počká, dokud kolo neskončí, takže nikdo nespadne do bodovaného kola uprostřed. `false`: hráč se připojí hned, i uprostřed kola                                                                                                                                                                                                                                                                                                                                                                                                                                       |

`ends` ukončí zápas, buď ve chvíli, kdy strana dosáhne `atScore`, nebo po uplynutí `afterMinutes`. Pořadí se pak zobrazí, seřazené samotnou hrou: jako chat, nebo jako karta, pokud o ni `results` žádá. Hráč bez tohoto módu dostane stejné pořadí jako řádky chatu, takže nikdo nezůstane bez výsledku. S `resets` je tento konec koncem kola: pořadí zůstane stát po `intermissionSeconds`, zatímco se na action baru odpočítává pauza, mapa se resetuje na uvítání a další kolo se otevře po pětisekundovém odpočtu. `awardsTo` předá kolo straně, která vedla, v cíli, který `carries` přes reset. Přenášený cíl může skončit sám -- `atScore` pro nejlepší z několika, `afterRounds` pro pevný počet -- a jeho stav se vymaže při následujícím resetu, takže se otevře nový zápas.

### Ukazatel bosse kola

*bodování*

```json
{
  "name": "kaboom",
  "criterion": "dummy",
  "ends": { "afterMinutes": 10 },
  "bossBar": {
    "name": "Kaboom",
    "color": "blue",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Nastavení            | Typ    | Výchozí            | Co dělá                                                                                                                                                                                                                  |
| -------------------- | ------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bossBar`            | objekt | žádný              | Ukazuje všem hráčům ukazatel bosse, dokud kolo běží                                                                                                                                                                      |
| `bossBar.name`       | text   | `displayName` cíle | Název na ukazateli                                                                                                                                                                                                       |
| `bossBar.color`      | text   | `purple`           | `pink`, `blue`, `red`, `green`, `yellow`, `purple` nebo `white`                                                                                                                                                          |
| `bossBar.style`      | text   | `progress`         | `progress`, `notched_6`, `notched_10`, `notched_12` nebo `notched_20`                                                                                                                                                    |
| `bossBar.background` | objekt | žádný              | Textura vykreslená za ukazatelem a jeho názvem: `texture` (`namespace:cesta.png`, povinná), `width` a `height` (výchozí 182 a výška řádku ukazatele), `x` a `y` (posun od levého horního rohu řádku s názvem, výchozí 0) |

Ukazatel se objeví, když kolo začne, a zmizí, když skončí. S `ends.afterMinutes` se vyprazdňuje s uplývajícím časem. Jinak se s `ends.atScore` plní, jak se vedoucí strana tomuto skóre blíží. Bez obou zůstává plný. Neznámá hodnota `color` nebo `style` se zapíše do logu a použije se výchozí.

### Mezi koly

*bodování*

| Nastavení                  | Typ        | Výchozí                       | Co dělá                                                                                                                                                                                          |
| -------------------------- | ---------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ends.resets`              | boolean    | `false`                       | `true`: konec kola resetuje mapu, jak popisují `resetSays` a další nastavení resetu v části [Šablony světa](06-the-world.md#šablony-světa), a poté se otevře nové kolo. `false`: mapa se zachová |
| `ends.intermissionSeconds` | celé číslo | `10`                          | Jak dlouho stojí pořadí mezi koncem a resetem                                                                                                                                                    |
| `ends.intermissionSays`    | text       | `Round cooldown {seconds}`    | Zobrazuje se na action baru každou sekundu pauzy po skončení kola, přičemž `{seconds}` odpočítává do resetu. Prázdné nezobrazí nic                                                               |
| `ends.startsSays`          | text       | `Round starting in {seconds}` | Zobrazuje se na action baru během pětisekundového odpočtu, který po resetu otevírá další kolo, přičemž `{seconds}` odpočítává. Prázdné nezobrazí nic                                             |

### Lobby

*bodování*

| Nastavení          | Typ     | Výchozí                                            | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | ------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `opens`            | objekt  | prázdný                                            | Obsahuje níže uvedená nastavení lobby, každé zapsané uvnitř něj. Když chybí, každé z nich si ponechá výchozí hodnotu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `opens.by`         | text    | `auto`                                             | `auto` otevře další kolo samo, pět sekund po resetu. `leader` místo toho drží hru v lobby: po resetu a při prvním načtení světa se nic nebodá a neběží žádné hodiny, strany se lze volně připojovat i je opouštět a kolo se otevře, až když vedoucí strany, nebo operátor, spustí `/rdplserver round start`, a ne dokud někdo čte úvod do světa; pak běží pětisekundový odpočet, provedou se losování a každá strana je umístěna na svůj `spawn`. Dokud svět čeká, do konce pětisekundového odpočtu, hráči zůstávají, kde stojí, a nemohou nic rozbít, položit, použít, udeřit ani upustit a nedostávají žádné poškození, přičemž při pokusu vidí řádek čekání, a každá další živá bytost stojí na místě: žádná AI, žádný pohyb. Příkazy stále fungují, takže se lze připojit ke stranám a spustit kolo |
| `opens.says`       | text    | `Waiting for {leader} to start the round`          | Probliká uprostřed obrazovky, jako uvítání, každému hráči, který nevede: když dorazí do lobby po úvodu, jakmile se zobrazilo uvítání; když se lobby po kole znovu otevře; kdykoli se změní, jak vedoucí přichází a odchází; a když zkusí něco, co lobby odmítá. `{leader}` jsou vedoucí všech stran, nebo `a leader`, dokud nikdo nevede. Prázdné nezobrazí nic                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `opens.leaderSays` | text    | `Type /rdpl round start`                           | Probliká stejným způsobem a ve stejných chvílích hráči, který vede stranu, místo `opens.says`. Prázdné nezobrazí nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `opens.lobby`      | text    | žádný                                              | `x,y,z` v Overworldu, nebo `dimension:x,y,z` v jiném světě, například `minecraft:the_nether:0,64,0`, kde všichni čekají, dokud lobby drží: každý hráč a každý živý mob na straně je postaven na kruh kolem toho místa, každý čelem ke středu, takže stojí a zírají na sebe. Každý dostane oblouk široký jako on sám plus dva bloky, aby se žádný nepřekrýval s jiným, a kruh roste, jak jich přibývá; rozloží se znovu, kdykoli se k němu někdo přidá nebo ho opustí. Výška je podlaha, na které stojí, nalezená do tří bloků na obě strany. Hráči a mobové přecházejí do toho světa a zpět přímo, bez postaveného portálu. Když se kolo otevře, hráči jdou na `spawn` své strany a mob, který ještě stojí, je vrácen tam, kde byl, ve svém vlastním světě                                              |
| `opens.lobbyJoins` | boolean | `false`                                            | `true`: hráč, který se přihlásí uprostřed kola, je umístěn do lobby jako pozorovatel, dokud kolo neskončí, místo tam, kde se odhlásil. Vyžaduje `opens.lobby`. `false`: hráč, který se přihlásí uprostřed kola, jde tam, kde se odhlásil                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `opens.joinsSays`  | text    | `Round is in progress, you can join after it ends` | Co se jim řekne. Prázdné neřekne nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

### Resetování kola

*bodování*

```json
{
  "name": "wall",
  "opens": { "by": "leader" },
  "ends": { "lastStanding": true, "resets": true },
  "reset": {
    "lead": "now",
    "players": "vote",
    "teams": ["miners", "raiders"],
    "passPercent": 51,
    "voteSeconds": 30,
    "cooldownSeconds": 60,
    "leadSays": "{player} reset the round",
    "voteSays": "{player} calls a vote to reset the round",
    "tallySays": "Reset the round? {yes} yes, {no} no, {seconds}",
    "passSays": "The vote passed, so the round is reset",
    "failSays": "The vote failed, so the round goes on"
  }
}
```

| Nastavení               | Typ        | Výchozí                                                                                   | Co dělá                                                                                                                                                                                                                                                                                                           |
| ----------------------- | ---------- | ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `reset.lead`            | text       | `none`                                                                                    | Co dělá `/rdplserver round reset` pro vedoucího strany, zatímco kolo běží. `now` kolo ukončí hned a resetuje mapu; `vote` místo toho svolá hlasování; `none` nedá vedoucímu žádné vlastní slovo, takže vedoucí svolává hlasování jako každý jiný hráč tam, kde to `players` dovoluje. Operátor resetuje vždy hned |
| `reset.players`         | text       | `none`                                                                                    | `vote` dovolí hráči na kterékoli straně svolat hlasování pomocí `/rdplserver round reset`. `none` nechá resetování na vedoucím                                                                                                                                                                                    |
| `reset.teams`           | seznam     | prázdný                                                                                   | Strany, jejichž hráči smějí svolat hlasování. Prázdné jsou všechny strany                                                                                                                                                                                                                                         |
| `reset.passPercent`     | celé číslo | `51`                                                                                      | Podíl hlasujících, 1 až 100, kteří musí hlasovat ano, aby se kolo resetovalo. `51` je víc než polovina, `100` jsou všichni                                                                                                                                                                                        |
| `reset.voteSeconds`     | celé číslo | `30`                                                                                      | Jak dlouho hlasování běží, nejméně pět sekund. Skončí dřív, jakmile je jeho výsledek jistý                                                                                                                                                                                                                        |
| `reset.cooldownSeconds` | celé číslo | `60`                                                                                      | Jak dlouho po neúspěšném hlasování, než lze svolat další. Vedoucí s `now` jím není zdržen                                                                                                                                                                                                                         |
| `reset.leadSays`        | text       | `{player} reset the round`                                                                | Řekne se všem, když se kolo resetuje hned, přičemž `{player}` je ten, kdo ho resetoval. Prázdné neřekne nic                                                                                                                                                                                                       |
| `reset.voteSays`        | text       | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Řekne se všem, když je svoláno hlasování, přičemž `{player}` je ten, kdo ho svolal. Prázdné neřekne nic                                                                                                                                                                                                           |
| `reset.tallySays`       | text       | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Zobrazuje se na action baru každou sekundu hlasování, přičemž `{seconds}` odpočítává. Prázdné nezobrazí nic                                                                                                                                                                                                       |
| `reset.passSays`        | text       | `The vote passed, so the round is reset`                                                  | Řekne se všem, když hlasování projde. Prázdné neřekne nic                                                                                                                                                                                                                                                         |
| `reset.failSays`        | text       | `The vote failed, so the round goes on`                                                   | Řekne se všem, když hlasování selže. Prázdné neřekne nic                                                                                                                                                                                                                                                          |

Reset utne kolo tam, kde stojí. Pořadí se ukáže pod `The round was reset`, kolo nikomu nepřipadne, pauza odpočítává a mapa se resetuje, jako by kolo skončilo s `ends.resets`, zpět do lobby tam, kde je `opens.by` rovno `leader`. Funguje bez ohledu na to, zda by kolo někdy skončilo samo, ale ne v lobby, během odpočtu, který kolo otevírá, ani poté, co kolo skončilo a jeho reset je na cestě; hlasování, které tehdy ještě běží, se zahodí.

Hlasuje každý online hráč na straně, ať je na jaké, pomocí `/rdplserver round vote yes` nebo `no`, a může svůj hlas měnit, dokud hlasování běží. Kdo hlasování svolá, hlasoval ano, a hráč, který nehlasoval, když čas vyprší, se počítá jako ne. V balíčku se stranami hráč na žádné nehlasuje ani nesvolává; v balíčku bez stran to dělá každý online hráč. Použije se první soubor skóre, jehož `reset` někomu dovoluje resetovat.

### Výsledky

*bodování*

| Nastavení            | Typ        | Výchozí           | Co dělá                                                                |
| -------------------- | ---------- | ----------------- | ---------------------------------------------------------------------- |
| `results.card`       | boolean    | `false`           | `true`: ukáže pořadí jako kartu místo chatu. `false`: ukáže je v chatu |
| `results.title`      | text       | jméno a `results` | Nadpis karty                                                           |
| `results.icon`       | text       | prázdný           | Předmět nakreslený na kartě, např. `minecraft:tnt`                     |
| `results.image`      | text       | prázdný           | Obrázek nakreslený na kartě místo předmětu                             |
| `results.background` | text       | tmavá břidlice    | Barva pozadí karty                                                     |
| `results.seconds`    | celé číslo | `8`               | Jak dlouho karta stojí, nejméně jednu sekundu                          |

### Střídání tahů

*bodování*

```json
{
  "name": "duel",
  "displayName": "Duel",
  "turns": {
    "order": "lowestFirst",
    "seconds": 45,
    "gapSeconds": 3,
    "held": "frozen",
    "endsAtScore": 10,
    "cycles": 5,
    "mobTags": ["duelist"],
    "mobTypes": ["minecraft:zombie"]
  }
}
```

| Nastavení           | Typ        | Výchozí  | Co dělá                                                                                                                                                                                                                                                                             |
| ------------------- | ---------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `turns.order`       | text       | `fixed`  | Kdo je kdy na řadě, určeno na začátku každého cyklu. `fixed` drží pořadí, v jakém byly strany poprvé spatřeny, `random` míchá každý cyklus, `lowestFirst` začíná s nejnižším skóre v tomto cíli a `lastWinner` začíná stranou, která vyhrála poslední kolo, ostatní v pevném pořadí |
| `turns.seconds`     | celé číslo | `60`     | Jak dlouho tah trvá, nejméně jednu sekundu                                                                                                                                                                                                                                          |
| `turns.gapSeconds`  | celé číslo | `3`      | Pauza mezi tahy, zatímco všechny strany čekají. 0 jde rovnou dál                                                                                                                                                                                                                    |
| `turns.held`        | text       | `frozen` | Jak hráč čeká na svůj tah: `frozen` ho postaví na místo a zabrání mu v úderech, kopání, stavění, používání i upouštění, jako lobby; `spectator` nebo `adventure` ho do tohoto herního režimu dá, dokud nepřijde na řadu, a pak mu vrátí jeho vlastní                                |
| `turns.endsAtScore` | celé číslo | `0`      | Tahy skončí, a s nimi kolo, jakmile strana dosáhne této hodnoty v cíli. 0 nikdy nekončí na skóre                                                                                                                                                                                    |
| `turns.cycles`      | celé číslo | `0`      | Tahy skončí, a s nimi kolo, po tolika cyklech, přičemž cyklus je jeden tah každé strany ve hře. 0 běží, dokud kolo neukončí něco jiného                                                                                                                                             |
| `turns.mobTags`     | seznam     | prázdný  | Tagy tabulky skóre, které zapojí do tahů mob bez týmu, jedna skupina na tag                                                                                                                                                                                                         |
| `turns.mobTypes`    | seznam     | prázdný  | Id entit, které zapojí do tahů mob bez týmu, jedna skupina na id                                                                                                                                                                                                                    |
| `skipDead`          | true/false | `false`  | `true`: mrtvý hráč se při řadě přeskočí                                                                                                                                                                                                                                             |

`turns` způsobí, že se strany během kola střídají v tazích. Každý tým je jedna strana; bez týmů je každý hráč sám o sobě stranou a mob v týmu jde s ním. Zatímco má tah jedna strana, všechny ostatní čekají: její hráči tak, jak říká `held`, její mobové zmrazení na místě tak, jak je drží lobby. Strana, v níž nikdo není ve hře nebo jejíž všichni hráči jsou vyřazeni, se přeskočí.

Každý tah se oznámí v chatu a jeho hodiny odpočítávají na action baru. Strana, která je na tahu, dostane v chatu varování se zvonkem při zbývajících 10 sekundách a znovu při 3. `/rdplserver game pass` nebo pravý klik předmětem s `passesTurn` ukončí tah předčasně: hráč předá jen tah vlastní strany a příkazový blok nebo konzole předá toho, kdo je na tahu.

Konec na `endsAtScore` nebo `cycles` ukončí kolo jako jakýkoli jiný konec: ukáže se pořadí, platí `awardsTo` a `tiebreak` a `ends.resets` resetuje mapu. Tahy se střídají jen podle prvního souboru skóre s `turns`. Znění určují klíče `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` a `noturns`, které může změnit `says` souboru kostek.

## Nájezdy

*herní režimy*

`<namespace>/raids/*.json`

Název souboru si zvolíš sám, čte se jen složka, a více souborů se skládá. Každý soubor je jeden nájezd.

Nájezd je druh, jaký hra má od 1.14, svedený nad jednou z vesnic samotné hry. Začíná, když je hráč nesoucí efekt `omen` uvnitř vesnice: efekt se odebere a každému hráči v dosahu `reach` od středu vesnice se zobrazí boss bar. Po `waveDelay` ticích dorazí první vlna na kruhu kolem vesnice a pochoduje ke středu, přičemž cestou útočí na hráče, vesničany a železné golemy. Nájezdníci si navzájem nikdy neubližují ani se nezaměřují, takže zbloudilý šíp nebo rána mezi dvěma z nich nic nedělá. Lišta ukazuje zdraví, které vlně zbývá, a počítá nájezdníky, jakmile zbývají dva nebo méně. Jakmile vlna zmizí, další čeká `waveDelay` ticků. Když zmizí poslední vlna a dvě sekundy se nic nevrátilo, nájezd je vyhrán; když je každý vesničan mrtvý nebo vesnice sama zmizí poté, co vlna přišla, je prohrán. V obou případech to lišta říká třicet sekund a odpovídající funkce se spustí jako každý hráč v dosahu.

Probíhající nájezd se ukládá se světem a jeho nájezdníci po opětovném načtení znovu vyrazí na pochod. Skončí bez závěru v klidném režimu, po `timeout` ticích nebo když žádné místo kolem vesnice nemůže vlnu přijmout. Vesnice je místo, kde hra drží své body vesnice, postele, pracovní bloky a zvony, které si vesničané přivlastňují: její střed je prostředek těch bodů, sahá nejméně 32 bloků kolem něj a její vesničané jsou ti v tomto dosahu a do čtyř bloků od výšky středu. Vlastní `minecraft:bad_omen` hry spouští nejdřív vlastní nájezd hry, takže nájezd pojmenovává efekt vlastního balíčku. [Prostředí](06-the-world.md#prostředí) může také spouštět nájezdy podle hodin a měnit jejich vlny a body.

Zatímco je vlna ve vesnici, její vesničané běží domů a zůstávají tam, jako když zazvoní zvon hry. Nájezdníci rozbíjejí dřevěné dveře, které jim stojí v cestě, aby se k nim dostali, dvanáct sekund na dveře, na obtížnosti normální a těžká, zatímco je `mobGriefing` `true`; železné dveře vydrží. Blok typu `bell` je vesnický zvon, kdekoli stojí, a zvoní, jak popisuje část [Zvony](03-blocks-and-items-1.md#zvony); `bell` nájezdu pojmenovává libovolný jiný blok, který má zvonit jako zvon. Každý zvon ve vesnici zazvoní, když vlna dorazí, a pojmenovaný blok zazvoní také, když ho hráč použije: vesničané do 48 bloků se schovají na patnáct sekund a nájezdníci do 48 bloků září tři. `minecraft:bell` ve vesnicích hry už stojí a lze ho pojmenovat a zvoní dál i způsobem hry; vlastní zvonový blok balíčku se do vesnice umístí přes strukturu NBT, jako pozemek nebo jako středový prvek náměstí.

```json
{
  "omen": "mypack:bad_omen",
  "bossBar": { "name": "Raid", "color": "red", "style": "notched_10" },
  "waveDelay": 300,
  "spawnDistance": 32,
  "reach": 96,
  "timeout": 48000,
  "sound": "mypack:raid_horn",
  "wins": "mypack:raid_won",
  "loses": "mypack:raid_lost",
  "points": 10,
  "loot": "mypack:raid_reward",
  "anywhere": true,
  "bell": "minecraft:bell",
  "waves": [
    [ { "entity": "minecraft:vindicator", "count": 2 }, { "entity": "mypack:raider", "count": { "min": 1, "max": 3 } } ],
    [ { "entity": "minecraft:evoker" }, { "entity": "minecraft:vindicator", "count": 4 } ]
  ]
}
```

### Nájezd

*nájezdy*

`starts`, `onWave`, `wins` a `loses` přijímají tvar objektu: `runs` pojmenuje funkci a `scriptFile` nebo `script`, `args` a `include` stojí vedle ní. Funkce běží první, pak skript. Členy skriptu jsou popsány v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Nastavení       | Typ                     | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                                                                     |
| --------------- | ----------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `omen`          | název efektu            | žádný, povinné | Efekt, který nájezd spustí, když je jeho nositel uvnitř vesnice. Postačí jakýkoli registrovaný efekt, včetně lektvaru vlastního balíčku                                                                                                                                                                                                                                                     |
| `name`          | text                    | `Raid`         | Titulek boss baru                                                                                                                                                                                                                                                                                                                                                                           |
| `color`         | text                    | `red`          | Barva lišty: `pink`, `blue`, `red`, `green`, `yellow`, `purple` nebo `white`                                                                                                                                                                                                                                                                                                                |
| `bossBar`       | objekt                  | žádný          | Lišta bosse: `name`, `color`, `style` a `background`, jako u `bossBar` stvoření. Vynechané `name` nebo `color` převezme `name` a `color` výše a vynechaný `style` je `notched_10`                                                                                                                                                                                                           |
| `waves`         | seznam vln              | žádný, povinné | Každá vlna je seznam skupin a vlny přicházejí v pořadí                                                                                                                                                                                                                                                                                                                                      |
| `anywhere`      | boolean                 | `false`        | `true`: omen spustí tento nájezd i na hráči, který není poblíž žádné vesnice, se středem na hráči. Takový nájezd i ten spuštěný příkazem `/rdplserver raid` vesnici nepotřebuje: nelze ho prohrát, končí jen vítězstvím nebo po `timeout` a zvoní na každý zvon do 32 bloků od středu. Body a kořist se vyplácejí jako u každého jiného nájezdu. `false`: omen spouští nájezdy jen u vesnic |
| `waveDelay`     | celé číslo              | `300`          | Ticky před první vlnou a mezi koncem vlny a další                                                                                                                                                                                                                                                                                                                                           |
| `spawnDistance` | celé číslo              | `32`           | Jak daleko od středu vesnice vlna dorazí. První pokusy jsou na dvojnásobku, pak na této hodnotě, pak uvnitř vesnice                                                                                                                                                                                                                                                                         |
| `reach`         | celé číslo              | `96`           | Hráči do tolika bloků od středu vidí lištu a závěrečná funkce se spustí jako oni. Nájezdník, který zabloudí šestnáct bloků za ni, nájezd opouští                                                                                                                                                                                                                                            |
| `timeout`       | celé číslo              | `48000`        | Ticky, po nichž nedokončený nájezd skončí bez závěru. `0` ho nikdy nezastaví                                                                                                                                                                                                                                                                                                                |
| `sound`         | název zvuku             | žádný          | Přehraje se každému hráči v dosahu, ze strany, odkud vlna přichází, když každá vlna dorazí                                                                                                                                                                                                                                                                                                  |
| `wins`          | funkce                  | žádný          | Spustí se jako každý hráč v dosahu, když je nájezd vyhrán                                                                                                                                                                                                                                                                                                                                   |
| `loses`         | funkce                  | žádný          | Spustí se jako každý hráč v dosahu, když je nájezd prohrán                                                                                                                                                                                                                                                                                                                                  |
| `points`        | celé číslo              | `0`            | Body, které se připíšou každému hráči v dosahu, když je nájezd vyhrán, v každém cíli, který má `points.raid` nastaveno na `true`. Za prohru se nic neplatí                                                                                                                                                                                                                                  |
| `loot`          | tabulka kořisti         | žádná          | Tabulka kořisti, která se vylosuje jednou pro každého hráče v dosahu, když je nájezd vyhrán. Předměty přijdou do jeho inventáře, nebo mu spadnou k nohám, když je plný                                                                                                                                                                                                                      |
| `bell`          | název bloku nebo seznam | žádný          | Další bloky, které zvoní jako zvon, když je hráč použije a kdykoli dorazí vlna. Blok typu `bell` zvoní, i když není pojmenován                                                                                                                                                                                                                                                              |
| `onWave`        | funkce                  | žádný          | Spustí se jako každý hráč v dosahu, pokaždé když přijde vlna                                                                                                                                                                                                                                                                                                                                |
| `waveLoot`      | tabulka kořisti         | žádný          | Tabulka kořisti, která se vylosuje jednou pro každého hráče v dosahu, pokaždé když přijde vlna. Předměty jdou do jeho inventáře, nebo mu spadnou k nohám, když je plný                                                                                                                                                                                                                      |

### Jedna skupina

*nájezdy*

| Nastavení | Typ                                | Výchozí        | Co dělá                                                                    |
| --------- | ---------------------------------- | -------------- | -------------------------------------------------------------------------- |
| `entity`  | název entity                       | žádný, povinné | Co přichází. Varianta entity si ponechá veškeré své chování a získá pochod |
| `count`   | celé číslo nebo `{ "min", "max" }` | `1`            | Kolik jich přijde                                                          |

---

### Nájezdy na základny a hráče

*nájezdy*

Nájezd může jít za tím, co hráč postavil, nebo za samotným hráčem, nejen za vesnicí. Seznam `target` uvádí druhy v pořadí priority: první druh, který najde cíl, nájezd spustí, a `anywhere` se zkouší jako poslední. Soubor nájezdu, který neuvádí `base` ani `player`, ignoruje objekt `base` a chová se jako dřív.

Základnu najdeme podle toho, co hráč dělal, ne jen podle zámků. Hra vede záznam pro každý svět: nastavené postele a body oživení, otevřené truhly a jiné kontejnery s devíti sloty nebo více, bloky položené hráči a strávený čas, po sloupcích chunků. Sousední sloupce, které spolu získají body, tvoří shluk, a základnou je shluk s postelí majitele nebo s nejvíce časem. Jeho skóre je součet vah níže přes celý shluk, takže jediná postel z první noci (20) zůstane pod výchozím `minScore` 40. Položené bloky se počítají jen v chunku, kde hráč spal, otevřel truhlu nebo strávil minutu. Pokud základnu kryje zábor z RDPL nebo z FTB, je považována za zabranou: zábor RDPL také určuje majitele a přidává body `claim` za každý zabraný chunk, až 100 chunků, kdežto zábor FTB jen označí základnu jako zabranou a hráč, který ji postavil, zůstává majitelem. Základna se zábory RDPL se najde, i když nic jiného zaznamenáno nebylo. Napadnout lze jen základnu majitele nebo základnu člena jeho týmu nebo záboru, pokud `share` není `true`.

Nájezd na základnu bere místo vesnice střed a poloměr základny: nájezdníci přicházejí na prstencích o poloměru základny plus dvojnásobek `spawnDistance` a plus `spawnDistance`, zvony uvnitř prstence poloměru a `reach` pořád rozhoduje, kdo vidí lištu. Nájezd na `player` se na začátku soustředí na hráče a při `follow` se s ním pohybuje. Druhý nájezd nikdy nezačne u majitele, jehož nájezd právě probíhá, ani blíž než poloměr základny plus 32 bloků od jiného nájezdu.

Nájezd se vyhrává jako každý jiný, když zmizí poslední vlna. Prohraje se, když žádný obránce není v dosahu `reach` po dobu `loseGrace` ticků poté, co přišla první vlna. Obránci jsou majitel online a členové týmu nebo záboru majitele online, v dimenzi základny, a cílový hráč nájezdu `player`. Vesničané se nepočítají. Prohraný nájezd spustí `loses` a ukáže kartu prohraného nájezdu každému obránci online v této dimenzi, i když žádný není v dosahu `reach`. Jen vyhraný nájezd vyplácí `points` a `loot` a spouští `wins`; vyplácí obráncům v dosahu `reach`, nebo každému hráči v dosahu `reach` při `rewardAll`. Když majitel odejde, rozhodne `onLogoff`: nájezd se podrží, nájezdníci stojí na místě, a zastaví se bez konce po `logoffGrace` ticích, nebo běží dál, nebo se zastaví hned. Obránce, který se vrátí v rámci lhůty, ho obnoví. Opuštění dimenze se počítá jako nepřítomnost.

Nájezdníci jdou nejdřív na obránce a při `hostileToAll` na každého jiného hráče, kterého vidí. Lámou nezabraná dřevěná dvířka jako při nájezdu na vesnici, po dvanácti sekundách každá, dokud je `mobGriefing` `true`; železná dvířka vydrží. Dvířka na zabraném území zůstanou chráněna, pokud `breakClaimed` není `allow` a zábor nepatří majiteli nájezdu; zábory FTB zůstanou chráněny v každém případě. Ostatní bloky, včetně poklopů, se lámou jen tehdy, jsou-li v `breakable`, a otevřeným poklopem se prochází.

```json
{
  "omen": "mypack:bad_omen",
  "target": ["base", "player", "village"],
  "waves": [ [ { "entity": "minecraft:vindicator", "count": 3 } ] ],
  "base": {
    "claims": "any",
    "minScore": 60,
    "fullScore": 200,
    "radius": 48,
    "weights": { "bed": 20, "chest": 3, "placed": 0.05, "minutes": 0.5 },
    "chance": 0.5,
    "rollEvery": 6000,
    "cooldown": 72000,
    "loss": "defenders",
    "loseGrace": 600,
    "onLogoff": "pause",
    "logoffGrace": 1200,
    "breakClaimed": "protect",
    "breakable": ["minecraft:trapdoor"]
  }
}
```

Tvary příkazu jsou `/rdplserver raid <raid>` a `/rdplserver raid <raid> <player>`, které se řídí seznamem `target` pro daného hráče, `/rdplserver raid <raid> base [player]` a `/rdplserver raid <raid> player <player>`, které vynucují druh, a `/rdplserver raid <raid> <x> <y> <z>`, nájezd kolem toho místa. Zprávy jsou `rdpl.command.raidstarted` (začíná ve středu), `raidnotarget` (seznam `target` pro hráče nic nenašel), `raidnobase` (žádná vhodná základna nebo hráč pro vynucený druh), `raidownerbusy` (na základně toho majitele už nájezd probíhá) a `raidbusy` (poblíž místa už probíhá jiný nájezd).

### Klíče cíle nájezdu

*nájezdy*

| Nastavení | Typ          | Výchozí         | Co dělá                                                                                                                                |
| --------- | ------------ | --------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `target`  | seznam textu | `["village"]`   | Druhy zkoušené postupně: `village`, `base` nebo `player`. Název, který žádný z nich není, se zahodí a prázdný seznam znamená `village` |
| `base`    | objekt       | všechna výchozí | Pravidla pro nájezdy `base` a `player`, níže. Čte se, jen když `target` některý z nich uvádí                                           |

### Klíče základny

*nájezdy*

| Nastavení         | Typ                | Výchozí     | Co dělá                                                                                                                                                      |
| ----------------- | ------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `claims`          | text               | `any`       | Které základny lze napadnout: `any`, `unclaimed` (bez záboru) nebo `claimed` (se zábory)                                                                     |
| `minScore`        | číslo, 0 nebo více | `40`        | Základna s nižším skóre se nenapadne a cíl `base` nedá nic                                                                                                   |
| `fullScore`       | číslo, 0 nebo více | `0`         | Skóre, při kterém se použije celý seznam vln. Nižší skóre úměrně snižuje počet nájezdníků, nejméně na jednoho. `0` vypíná škálování                          |
| `radius`          | int, 16 až 128     | `48`        | Dosah základny v blocích. Velký shluk ji může zvětšit                                                                                                        |
| `weights`         | objekt             | níže        | Body, které každý signál přidá ke skóre                                                                                                                      |
| `weights.bed`     | číslo, 0 nebo více | `20`        | Postel ve shluku                                                                                                                                             |
| `weights.spawn`   | číslo, 0 nebo více | `10`        | Bod oživení ve shluku. Postel nastavená jako bod oživení dává obojí                                                                                          |
| `weights.chest`   | číslo, 0 nebo více | `3`         | Každý kontejner s devíti sloty nebo více, který se otevřel, až 8 na sloupec chunků                                                                           |
| `weights.placed`  | číslo, 0 nebo více | `0.05`      | Každý blok položený hráčem, až 4000 na sloupec chunků                                                                                                        |
| `weights.minutes` | číslo, 0 nebo více | `0.5`       | Každá minuta, kterou hráč tam strávil, až 60 na sloupec chunků. Hráči v kreativním režimu nebo ve spectatoru se nepočítají, viz `creative`                   |
| `weights.claim`   | číslo, 0 nebo více | `10`        | Každý chunk, který majitel zabral zábory RDPL, až 100. Váha `0` tento signál vypne                                                                           |
| `decayDays`       | číslo, 0 nebo více | `0`         | Dny, za které zanikne vše, co sloupec chunků zaznamenal. `0` nikdy nezaniká                                                                                  |
| `cellFloor`       | číslo              | `1`         | Sloupec chunků s tímto nebo nižším skóre se nikdy nepřipojí ke shluku                                                                                        |
| `cellCap`         | int, 100 nebo více | `20000`     | Kolik sloupců chunků záznam drží. Při limitu se zahodí nejstarší s nejnižším skóre                                                                           |
| `creative`        | logická hodnota    | `false`     | `true`: počítá se čas, který hráči strávili v kreativním režimu. `false`: nepočítá se                                                                        |
| `chance`          | číslo, 0 až 1      | `1`         | Šance, že časovač nájezdu v [dimenzi](06-the-world.md#dimenze) nájezd spustí, když je jeho čas. Omen nebo příkaz ho spustí vždy                              |
| `rollEvery`       | int, 20 nebo více  | `6000`      | Ticky, než se hráči, jehož hod selhal, hodí znovu                                                                                                            |
| `cooldown`        | int, 0 nebo více   | `0`         | Ticky po skončení nájezdu na majiteli, než na něm může začít další. `0` znamená žádnou                                                                       |
| `onlineOnly`      | logická hodnota    | `true`      | `true`: nájezd začne jen tehdy, je-li majitel nebo člen online. `false`: nájezd může začít, i když z této základny není nikdo online                         |
| `share`           | logická hodnota    | `false`     | Při `false` může hráč napadnout jen základnu, kterou vlastní nebo jejímž je členem. Při `true` se napadne nalezená základna poblíž, ať ji vlastní kdokoli    |
| `loss`            | text               | `defenders` | `defenders` prohraje nájezd, když žádný obránce není v dosahu po `loseGrace`. `none` ho nikdy neprohraje, takže skončí jen vítězstvím nebo na `timeout`      |
| `loseGrace`       | int, 20 nebo více  | `600`       | Ticky bez obránce v dosahu po první vlně, než je nájezd prohraný                                                                                             |
| `rewardAll`       | logická hodnota    | `false`     | `true`: `points` a `loot` dostanou všichni hráči v dosahu, ne jen obránci. `false`: dostanou je jen obránci                                                  |
| `onLogoff`        | text               | `pause`     | Když žádný obránce není online: `pause` drží nájezd `logoffGrace`, `continue` ho nechá běžet, `end` ho hned zastaví. Zastavení nic nevyplácí a nic nespouští |
| `logoffGrace`     | int, 20 nebo více  | `1200`      | Ticky, které pozastavený nájezd čeká na obránce, než se zastaví                                                                                              |
| `follow`          | logická hodnota    | `true`      | `true`: u nájezdu `player` se střed nájezdu pohybuje za hráčem. `false`: střed zůstane tam, kde byl nastaven                                                 |
| `hostileToAll`    | logická hodnota    | `true`      | `true`: nájezdníci útočí i na hráče, kteří nejsou obránci, když je vidí. `false`: útočí jen na obránce                                                       |
| `insideSpawn`     | logická hodnota    | `false`     | `true`: přidá poslední pokus přivolat vlnu ve středu, když oba prstence nenajdou místo. `false`: takový poslední pokus se nedělá                             |
| `breakClaimed`    | text               | `protect`   | `protect` nechá dvířka na zabraném území stát. `allow` je nechá nájezdníky rozbít tam, kde zábor patří majiteli nájezdu, stále s ohledem na `mobGriefing`    |
| `breakable`       | seznam názvů bloků | žádné       | Bloky, které nájezdníci lámou kromě dřevěných dvířek. Otevřený poklop se nerozbije. Název, který nic nezaregistruje, se zahodí                               |

---

## Karty

*herní režimy*

`<namespace>/cards/*.json`

Název souboru si zvolíš sám, čte se jen složka, a více souborů se skládá. Každý soubor je jedno pravidlo a jeho id je `<namespace>:<file name>`. Pravidlo čeká na spouštěč, zkontroluje své `when` a ukáže kartu svému publiku; může také spustit funkci. Na klientovi nemusí být nic: hráč bez módu dostane rohovou kartu jako řádky chatu a středovou kartu jako titulek.

Každá zpráva, kterou tento mód říká sám, je vestavěné pravidlo, uvedené níže. Balíček jedno změní napsáním souboru s tímto id, `rdpl/cards/<name>.json`, který nepotřebuje žádný spouštěč: co vynechá, zůstane tak, jak je dnes, a `{text}` zastupuje zprávu, kterou by mód řekl. Balíček, který žádné z nich nepíše, vidí každou zprávu jako dřív.

```json
{
  "trigger": "biome_enter",
  "biomes": ["minecraft:desert", "#minecraft:is_badlands"],
  "title": "The Dry Lands",
  "lines": ["Day {day}, {player}.", "Water is scarce from here on."],
  "style": "center",
  "image": "mypack:textures/gui/desert_card.png",
  "color": "3A2A10",
  "ticks": 120,
  "when": { "timeFrom": 0, "timeTo": 12000, "biomes": ["minecraft:desert"], "dayAtLeast": 3, "advancement": "minecraft:story/mine_stone", "gameMode": "survival", "team": "red", "objective": "kills", "scoreAtLeast": 5 },
  "repeat": "once_per_player"
}
```

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "icon": "minecraft:ender_eye",
  "cooldown": 30,
  "audience": "player",
  "runs": "mypack:card_shown"
}
```

Druhý soubor, uložený jako `rdpl/cards/gate_blocked.json`, změní červený řádek na action baru, který ukazuje zavřená brána, na kartu s ikonou a druhým řádkem a ukáže ji nejvýš jednou za třicet sekund.

```json
{
  "trigger": "first_join",
  "title": "Ruby World",
  "lines": ["Welcome, {player}."],
  "style": "center",
  "background": false,
  "font": "mypack:runes"
}
```

Třetí pozdraví hráče při prvním připojení středovou kartou bez panelu za sebou, jen s textem a jeho stínem, nakresleným písmem balíčku.

### Spouštěče

*karty*

`<namespace>/cards/*.json`

```json
{
  "trigger": "login",
  "title": "Welcome back, {player}",
  "sound": "minecraft:entity.player.levelup",
  "runs": "mypack:login_news"
}
```

```json
{
  "trigger": "command",
  "title": "{player} found {item}",
  "lines": ["Worth {value} coins."]
}
```

`login` se spustí při každém přihlášení, `first_join` jen při prvním. Příkaz `/rdplserver card mypack:found Steve item=Ruby value=50` ukáže druhou kartu s dosazeným `{item}` a `{value}` z dvojic `key=value`.

| Spouštěč             | Vyžaduje                   | Spustí se, když                                                                                                                                                                                                                                                                                                                                                                                                                                |
| -------------------- | -------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | nic                        | Spustí se `/rdplserver card <rule> [players]`. Příkaz přeskočí `when`, `repeat` a `cooldown` a stále spouští `runs`. Takto lze ukázat jakékoli pravidlo, ať má jakýkoli spouštěč                                                                                                                                                                                                                                                               |
| `first_join`         | nic                        | Hráč se poprvé připojí do světa                                                                                                                                                                                                                                                                                                                                                                                                                |
| `login`              | nic                        | Hráč se přihlásí, pokaždé a ne jen poprvé. `runs` se spustí jako u každého jiného spouštěče                                                                                                                                                                                                                                                                                                                                                    |
| `dimension_enter`    | `dimension`                | Hráč dorazí do této dimenze                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `biome_enter`        | `biomes`                   | Hráč vejde do jednoho z těchto biomů odjinud                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structure_enter`    | `structures`               | Hráč vejde do jedné z těchto struktur zvenčí                                                                                                                                                                                                                                                                                                                                                                                                   |
| `advancement`        | `advancement`              | Hráč získá tento pokrok                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `time_of_day`        | `time`                     | Denní hodiny projdou tímto tickem, `0` až `23999` ve stejném měřítku jako `time.windows`, přepočtené na `dayLength` dimenze, zatímco jsou hráči v dimenzi. Dimenze s `fixedTime` ho nikdy nespustí. Hodiny nastavené příkazem nebo postelí se nepočítají                                                                                                                                                                                       |
| `day`                | nic, nebo `day`            | V dimenzi začne nový den; s `day` jen tento den                                                                                                                                                                                                                                                                                                                                                                                                |
| `craft`              | `item`                     | Hráč vyrobí tento předmět                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `pickup`             | `item`                     | Hráč zvedne tento předmět                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `kill`               | `entity`                   | Hráč zabije tuto entitu, nebo `count`-tou z nich                                                                                                                                                                                                                                                                                                                                                                                               |
| `raid_won`           | nic, nebo `raid`           | Nájezd je vyhrán, jednou pro každého hráče v dosahu. S `raid` ho spustí jen tento nájezd                                                                                                                                                                                                                                                                                                                                                       |
| `raid_lost`          | nic, nebo `raid`           | Nájezd je prohrán, jednou pro každého hráče v dosahu. S `raid` ho spustí jen tento nájezd                                                                                                                                                                                                                                                                                                                                                      |
| `respawn`            | nic                        | Hráč se po smrti znovu zrodí                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `death`              | nic                        | Hráč zemře                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `y_level`            | `below` nebo `above`       | Hráč klesne pod tuto výšku nebo vystoupí nad ni                                                                                                                                                                                                                                                                                                                                                                                                |
| `play_time`          | `minutes`                  | Čas hráče ve světě dosáhne tolika minut, počítáno od zavření úvodu do světa, nebo od připojení, když se mu žádný úvod nezobrazuje                                                                                                                                                                                                                                                                                                              |
| `roll`               | nic, nebo `roll`           | Hráč hodí příkazem `/rdplserver game` nebo předmětem s `rolls`. S `roll` pravidlo spustí jen tento hod a `atLeast` a `atMost` omezují součet                                                                                                                                                                                                                                                                                                   |
| `order_done`         | nic, nebo `order`          | Zakázka je splněna, a to jednou pro každého hráče, kterého odměňuje. S `order` ji spustí jen zakázka s tímto slovem `sign`                                                                                                                                                                                                                                                                                                                     |
| `downed`             | nic                        | Člen strany s `down` je sražen k zemi, místo aby zemřel                                                                                                                                                                                                                                                                                                                                                                                        |
| `revived`            | nic                        | Spoluhráč oživí sraženého hráče. Karta jde oživenému hráči                                                                                                                                                                                                                                                                                                                                                                                     |
| `environment_change` | nic, nebo `environment`    | Prostředí se v dimenzi zapne příkazem nebo ročním obdobím, nebo se vrátí `default`: jednou pro každého hráče tam, nebo jednou pro `audience`. S `environment` jen toto prostředí. S `change` nastaveným na `leave` se spustí, když se prostředí vypne místo toho, a `both` se spustí na obojí. Načtení uloženého světa ho nikdy nespustí                                                                                                       |
| `worn`               | `when.worn`                | Ne okamžik, ale měřák: dokud hráč nosí předmět z `when.worn`, karta se mu ukazuje znovu každých `every` tiků. Viz níže. Pravidlo bez `when.worn` se přeskočí a log to řekne                                                                                                                                                                                                                                                                    |
| `portway_activate`   | nic                        | Hráč aktivuje průchod pravým klikem. `portway` nebo `network` ji omezí na jeden                                                                                                                                                                                                                                                                                                                                                                |
| `portway_travel`     | nic                        | Cesta prošla všemi kontrolami a chystá se, ještě než se hráč pohne                                                                                                                                                                                                                                                                                                                                                                             |
| `portway_arrive`     | nic                        | Hráč přišel průchodem                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `portway_refused`    | nic                        | Průchod nebo cestovní předmět hráče odmítne. `reason` říká proč                                                                                                                                                                                                                                                                                                                                                                                |
| `portway_paid`       | nic                        | Cesta si vzala nenulovou cenu                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway_forget`     | nic                        | Zastávka opustí seznam hráče, protože ji zapomněl, odebral ji příkaz nebo průchod zmizel                                                                                                                                                                                                                                                                                                                                                       |
| `portway_bind`       | nic                        | Hráč naváže cestovní předmět na průchod                                                                                                                                                                                                                                                                                                                                                                                                        |
| `score`              | `objective`                | Skóre hráče v tomto cíli dosáhne `score`                                                                                                                                                                                                                                                                                                                                                                                                       |
| `exposure_level`     | nic, nebo `exposure`       | Úroveň hráče v některém nebezpečí se změní, nahoru i dolů. S `exposure` jen u tohoto nebezpečí, s `level` jen při změně, která dosáhne této úrovně. První kontrola po připojení ji nikdy nespustí                                                                                                                                                                                                                                              |
| `round_start`        | nic                        | Kolo se otevře po odpočtu: jednou pro každého hráče, nebo jednou pro `audience`. Spustí se po resetu stejně jako po `/rdplserver round start`                                                                                                                                                                                                                                                                                                  |
| `cave_region_enter`  | `caveRegions`              | Hráč zvenčí vejde do jedné z těchto jeskynních oblastí                                                                                                                                                                                                                                                                                                                                                                                         |
| `consume`            | `item`                     | Hráč dokončí používání tohoto předmětu, například jídlo, pití nebo dopití lektvaru                                                                                                                                                                                                                                                                                                                                                             |
| `smelt`              | `item`                     | Hráč vyjme tento předmět z pece                                                                                                                                                                                                                                                                                                                                                                                                                |
| `toss`               | `item`                     | Hráč tento předmět vyhodí                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `harvest`            | nic, nebo `item`           | Hráč pravým kliknutím sklidí zralou plodinu, viz Pravé kliknutí na sklizeň. S `item` jen předmět té plodiny, například `minecraft:wheat`                                                                                                                                                                                                                                                                                                       |
| `trade`              | nic, nebo `item`           | Hráč dokončí obchod s vesničanem. S `item` jen obchod, který dává tento předmět                                                                                                                                                                                                                                                                                                                                                                |
| `eat`                | nic, nebo `item`           | Hráč dojí jídlo. S `item` jen toto jídlo                                                                                                                                                                                                                                                                                                                                                                                                       |
| `carry`              | nic, nebo `item`           | Hráč zvedne blok nebo moba podle pravidel nošení, nebo ho položí. `change` určuje, které: `enter` (výchozí) pro zvednutí, `leave` pro položení, `both` pro obojí. S `item` jen blok tohoto předmětu; nesený mob žádný nemá                                                                                                                                                                                                                     |
| `player_hurt_entity` | nic, nebo `entity`, `rank` | Hráč zraní živou entitu, zobrazí se tomuto hráči. S `entity` jen tato entita nebo druh; s `rank` jen mob této hodnosti. Spouští se při každém útoku, který nezablokuje nezranitelnost, proto aby se neopakoval, použijte `cooldown` nebo `repeat`                                                                                                                                                                                              |
| `entity_hurt_player` | nic, nebo `entity`, `rank` | Entita zraní hráče, zobrazí se zraněnému hráči. `entity` a `rank` popisují útočníka. Platí stejná pravidla o opakování                                                                                                                                                                                                                                                                                                                         |
| `raid_start`         | nic, nebo `raid`           | Nálet začne, jednou pro každého hráče v dosahu. S `raid` ho spustí jen tento nálet                                                                                                                                                                                                                                                                                                                                                             |
| `raid_wave`          | nic, nebo `raid`           | Vlna náletu dorazí, jednou pro každého hráče v dosahu. S `raid` ho spustí jen tento nálet                                                                                                                                                                                                                                                                                                                                                      |
| `dialog_pick`        | nic, nebo `dialog`         | Hráč vybere odpověď v dialogu, zobrazí se tomuto hráči. S `dialog` ho spustí jen výběr v tom dialogu                                                                                                                                                                                                                                                                                                                                           |
| `data_change`        | nic, nebo `data`           | Synchronizovaná hodnota se změní, zobrazí se každému online hráči, kterého dosáhne: u hodnoty hráče tomuto hráči, u týmové hodnoty online členům týmu, u hodnoty světa každému online hráči. S `data` ho spustí jen změna této hodnoty. Spustí se na konci tiku, ve kterém ke změně došlo, až po ostatní práci tohoto tiku, takže pravidlo, jehož `sets` mění hodnotu, kterou sleduje, se spustí znovu až v dalším tiku, nikdy ve stejném tiku |
| `portal_lit`         | nic, nebo `portal`         | Hráč zapálí rám dimenzionálního portálu svým zapalovačem. `portal` omezí spouštěč na blok portálu s tímto ID. Zapálení tekutinou nemá hráče, proto nezobrazí kartu                                                                                                                                                                                                                                                                             |
| `portal_travel`      | nic, nebo `portal`         | Hráč se chystá projít blokem dimenzionálního portálu, před změnou dimenze                                                                                                                                                                                                                                                                                                                                                                      |
| `gate_unlock`        | nic, nebo `gate`           | Brána se hráči otevře kartou, příkazem, předmětem nebo skriptem. `gate` omezí spouštěč na jednu bránu podle klíče nebo názvu souboru                                                                                                                                                                                                                                                                                                           |
| `gate_refused`       | nic, nebo `gate`           | Brána hráče odmítne                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gate_spent`         | nic, nebo `gate`           | Časový limit hráče v bráně vyčerpán, nebo se pokusí vstoupit poté, co byl vyčerpán. Viz `stayMinutes`                                                                                                                                                                                                                                                                                                                                          |
| `hearts_change`      | nic, `reward` nebo `loss`  | Hráči se uděluje odměna nebo ztráta srdcí. `reward` odpovídá `id` záznamu, `loss` je `true` pro ztrátu a `false` pro odměnu                                                                                                                                                                                                                                                                                                                    |
| `round_end`          | nic                        | Kolo skončí z jakéhokoli důvodu, až po vypořádání pořadí: jednou pro každého online hráče, nebo jednou pro `audience`. `objective` omezí spouštěč na kolo jednoho souboru skóre. `{winner}` obsahuje zobrazované jméno strany nebo hráče, který je na vrcholu cíle tohoto souboru skóre sám, a je prázdné, když je nejvyšší skóre shodné (remíza z `tiebreak` ho nevyplní), když nikdo nezískal body, nebo když bylo kolo resetováno           |
| `team_joined`        | nic, nebo `team`           | Hráč se připojí k týmu balíčku výběrem (včetně losování), hlasováním nebo příkazem. `team` omezí spouštěč na jedno ID týmu. `{team}` a `{teamName}` obsahují tým, ke kterému se připojil                                                                                                                                                                                                                                                       |
| `team_left`          | nic, nebo `team`           | Hráč opustí tým, přejde do jiného, nebo je při opakování losování uvolněn z losovaného týmu. `team` omezí spouštěč na opuštěný tým. `{team}` a `{teamName}` obsahují opuštěný tým                                                                                                                                                                                                                                                              |
| `turn_start`         | nic, `group` nebo `team`   | Tah začne, zobrazí se každému hráči ve skupině, na jejímž je tahu. `group` omezí spouštěč na jednu skupinu (ID týmu, tag moba nebo ID entity moba), `team` na hráče v jednom týmu tabulky skóre                                                                                                                                                                                                                                                |
| `board_won`          | nic, nebo `game`           | Hra na desce skončí výhrou jedné strany, zobrazí se každému online hráči, který drží vítěznou stranu. S `game` ho spustí jen tento soubor hry                                                                                                                                                                                                                                                                                                  |
| `board_lost`         | nic, nebo `game`           | Hra na desce skončí výhrou jedné strany, zobrazí se každému online hráči, který drží prohrávající stranu. S `game` ho spustí jen tento soubor hry                                                                                                                                                                                                                                                                                              |
| `board_drawn`        | nic, nebo `game`           | Hra na desce skončí remízou, zobrazí se každému online hráči, který drží kteroukoli stranu. S `game` ho spustí jen tento soubor hry                                                                                                                                                                                                                                                                                                            |
| `board_move`         | nic, nebo `game`           | Na desce hry se zahraje tah, zobrazí se každému online hráči, který drží stranu, jež táhla. Tah počítače se nezobrazí nikomu. S `game` ho spustí jen tento soubor hry                                                                                                                                                                                                                                                                          |
| `turn_end`           | nic, `group` nebo `team`   | Tah skončí, ať vypršel čas, byl předán, nebo skupinu nechal prázdnou. Zobrazí se každému hráči ve skupině, na jejímž tahu to bylo. Filtry jako u `turn_start`                                                                                                                                                                                                                                                                                  |
| `structure_respawn`  | nic, nebo `structures`     | Obnovitelná struktura se resetuje. Zobrazí se každému hráči do vzdálenosti `radius` bloků od jejího počátku, výchozí `32`. S `structures` jen tyto struktury, podle klíče                                                                                                                                                                                                                                                                      |

Úrovně nebezpečí se čtou při každé kontrole, takže karta s `exposure_level` se spustí do `scanInterval` nebezpečí od změny.

Biom, struktura, výška, herní čas a skóre se kontrolují jednou za sekundu u každého hráče a spouštějí se při změně zvenčí dovnitř, nikdy při první kontrole po připojení. Pravidlo `time_of_day` nebo `day`, jehož publikum není `player`, se spustí jednou pro dimenzi místo jednou pro každého hráče v ní.

Karta, která se spustí, zatímco má hráč stále otevřený úvod do světa, počká a ukáže se, až se úvod zavře, ať je její spouštěč jakýkoli, včetně `command`. Zahodí se, pokud hráč do té doby odejde.

Pravidlo `worn` je živý měřák, například pro ukazatel výdrže nebo řádek stavu. Každých `every` tiků se podívá na každého hráče a pro toho, kdo nosí předmět z `when.worn`, ukáže kartu jen tomuto hráči, bez ohledu na `audience`. Neukáže se, dokud má hráč otevřený úvod světa. Zbytek `when` a `dimension` musí stále platit. `repeat` a `cooldown` pro měřák nemají význam a log varuje, když jsou nastaveny; `sets` a `runs` běží při každém obnovení. Nošení znamená v slotu brnění, nebo ve slotu Curios, když je Curios nainstalován. Text karty může použít `{worn}`, název předmětu, `{percent}`, zbývající výdrž od 0 do 100, `{left}`, zbývající použití, `{max}`, plnou výdrž, a `{bar}`, ukazatel z deseti znaků `|` pro to, co zbývá, a `.` pro to, co je spotřebováno. Předmět bez výdrže ukazuje 100 procent, 0 pro `{left}` a `{max}` a plný ukazatel. S `style` `bar` se řádek nahradí sám na liště akcí.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Nastavení spouštěčů

*karty*

```json
{
  "trigger": "kill",
  "dimension": "minecraft:the_nether",
  "biomes": ["minecraft:desert"],
  "structures": ["minecraft:village_plains"],
  "radius": 32,
  "advancement": "minecraft:story/mine_stone",
  "item": "minecraft:diamond_sword",
  "entity": "minecraft:zombie",
  "count": 3,
  "rank": "brute",
  "raid": "mypack:siege",
  "below": 0,
  "above": 64,
  "time": 13000,
  "day": 5,
  "minutes": 30,
  "roll": "2d6",
  "order": "Mine",
  "exposure": "heat",
  "level": 2,
  "atLeast": 10,
  "atMost": 12,
  "objective": "kills",
  "score": 5,
  "every": 40,
  "requires": ["mypack"]
}
```

| Nastavení            | Typ                                   | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                |
| -------------------- | ------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trigger`            | text                                  | žádný, povinné | Jeden ze spouštěčů výše. Vestavěné pravidlo žádný nebere                                                                                                                                                                                                                                                               |
| `dimension`          | text                                  | žádný          | Id dimenze, například `minecraft:the_nether`; id bez namespace se čte jako `minecraft:`. U `dimension_enter` je to ta, do které se vstoupilo; u každého jiného spouštěče omezuje pravidlo na hráče v té dimenzi                                                                                                        |
| `biomes`             | seznam                                | žádný          | Id biomů, například `minecraft:desert`, nebo `#tag` pro tag biomů, například `#minecraft:is_ocean`                                                                                                                                                                                                                     |
| `structures`         | seznam                                | žádný          | Id struktur, například `minecraft:village_plains`, nebo `#tag` pro tag struktur, například `#minecraft:village`, které se počítají, zatímco je hráč uvnitř některého jejich kusu; nebo jméno struktury, kterou balíček umisťuje přes `structures`, které se počítá do vzdálenosti `radius` od místa, kde byla umístěna |
| `radius`             | celé číslo                            | `32`           | Jak blízko se počítá jako uvnitř vlastní struktury balíčku                                                                                                                                                                                                                                                             |
| `caveRegions`        | seznam                                | žádný          | Názvy jeskynních oblastí, například `mypack:glowdeep`, pro `cave_region_enter`. Název bez jmenného prostoru převezme vlastní jmenný prostor pravidla                                                                                                                                                                   |
| `advancement`        | text                                  | žádný          | Id pokroku                                                                                                                                                                                                                                                                                                             |
| `item`               | text                                  | žádný          | Předmět, zapsaný jako jinde v balíčku, například `minecraft:diamond_sword`                                                                                                                                                                                                                                             |
| `entity`             | text                                  | žádný          | Id entity, například `minecraft:zombie`                                                                                                                                                                                                                                                                                |
| `count`              | celé číslo                            | `1`            | Pro `kill`: kolik zabití je potřeba. Počet začíná znovu po spuštění pravidla                                                                                                                                                                                                                                           |
| `killedBy`           | text nebo seznam                      | žádný          | Pro `death`: vrah musí být jeden z těchto, zapsaný jako `entities`. Pravidlo, které ho jmenuje, ale nedá nic použitelného, se přeskočí a log to řekne                                                                                                                                                                  |
| `includeVariants`    | boolean                               | `false`        | `true`: varianta entity se počítá jako vanilla nebo modová entita, na které je založena, v `entity`, `entities` a `killedBy`. `false`: počítá se jen přesné ID                                                                                                                                                         |
| `at`                 | text                                  | `killer`       | Pro `kill`: `killer` posuzuje `when` tam, kde hráč stojí, `victim` tam, kde mob zemřel                                                                                                                                                                                                                                 |
| `damageType`         | text nebo seznam                      | žádný          | Pro `kill`: počítá se jen zabití jedním z těchto názvů zdroje poškození, například `arrow` nebo `fireworks`                                                                                                                                                                                                            |
| `rank`               | text                                  | žádný          | Pro `kill`: počítá se jen mob, na kterém padla tato hodnost moba. Holé jméno dostane namespace karty                                                                                                                                                                                                                   |
| `raid`               | text                                  | žádný          | Pro `raid_won` a `raid_lost`: klíč nájezdu v registru. Prázdné znamená jakýkoli nájezd                                                                                                                                                                                                                                 |
| `below`, `above`     | celé číslo                            | žádný          | Pro `y_level`: výška, pod kterou nebo nad kterou se jde                                                                                                                                                                                                                                                                |
| `change`             | text                                  | `enter`        | Pro `environment_change`: `enter` se spustí, když se prostředí zapne, `leave`, když se vypne, `both` při kterémkoli                                                                                                                                                                                                    |
| `time`               | celé číslo                            | `0`            | Pro `time_of_day`: tick dne                                                                                                                                                                                                                                                                                            |
| `day`                | celé číslo                            | žádný          | Pro `day`: jediný den, kdy se spustit. Bez něj každý den                                                                                                                                                                                                                                                               |
| `minutes`            | celé číslo                            | žádný          | Pro `play_time`                                                                                                                                                                                                                                                                                                        |
| `roll`               | text                                  | žádný          | Pro `roll`: `coin`, zápis jako `2d6` (`d6` a `1d6` jsou totéž) nebo název kostky či balíčku karet z datového balíčku. Bez něj pravidlo spustí každý hod                                                                                                                                                                |
| `order`              | text                                  | žádný          | Pro `order_done`: slovo `sign` zakázky. Bez něj spustí pravidlo každá splněná zakázka                                                                                                                                                                                                                                  |
| `drew`               | text                                  | žádný          | Pro `roll`: text karty, kterou musí tah z balíčku vytáhnout, přesně tak, jak ho balíček uvádí. Bez něj pravidlo spustí jakákoli karta a každý hod, který není tahem z balíčku. S ním spustí pravidlo jen tah té karty                                                                                                  |
| `exposure`           | text                                  | žádný          | Pro `exposure_level`: název souboru nebezpečí ve složce `exposures`. Bez něj spustí pravidlo každé nebezpečí                                                                                                                                                                                                           |
| `reward`             | text                                  | žádný          | Pro `hearts_change`: `id` odměny nebo ztráty srdcí. Bez něj spustí pravidlo každé udělení                                                                                                                                                                                                                              |
| `level`              | celé číslo                            | žádný          | Pro `exposure_level`: spustí se, až se úroveň hráče stane touto; `0` znamená, že už není vystaven. Bez něj spustí pravidlo každá změna                                                                                                                                                                                 |
| `environment`        | text                                  | žádný          | Pro `environment_change`: název prostředí, které se zapnulo, například `night`, nebo `default`. Bez něj spustí pravidlo každé zapnuté prostředí                                                                                                                                                                        |
| `atLeast`, `atMost`  | celé číslo                            | žádný          | Pro `roll`: nejnižší a nejvyšší součet, který pravidlo spustí. Mince se počítá jako 1 za líc a 0 za rub, kostka či balíček z datového balíčku jako pořadí výsledku v jeho souboru od 1                                                                                                                                 |
| `objective`, `score` | text, celé číslo                      | žádný, `1`     | Pro `score`: cíl a hodnota, které je třeba dosáhnout                                                                                                                                                                                                                                                                   |
| `scoreOf`            | text                                  | `player`       | Pro `score`: `team` čte řádek týmu hráče místo jeho vlastního řádku                                                                                                                                                                                                                                                    |
| `every`              | celé číslo v tickách                  | `40`           | Pro `worn`: tiky mezi obnovami měřáku. Hodnota, která není násobkem 20, se zaokrouhlí nahoru na další a log to napíše. Nejnižší je `20`                                                                                                                                                                                |
| `portway`            | text                                  | žádný          | Pro triggery `portway_*`: id bloku průchodu, například `mypack:northgate`. Bez něj platí jakýkoli průchod                                                                                                                                                                                                              |
| `portal`             | text                                  | žádný          | Pro `portal_lit` a `portal_travel`: ID bloku portálu, například `mypack:ember_portal`. Bez něj jakýkoli portál                                                                                                                                                                                                         |
| `gate`               | text                                  | žádný          | Pro `gate_unlock`, `gate_refused` a `gate_spent`: klíč brány, například `mypack:ember`, nebo název jejího souboru. Bez něj jakákoli brána                                                                                                                                                                              |
| `group`              | text                                  | žádný          | Pro `turn_start` a `turn_end`: skupina tahu, ID týmu, tag moba nebo ID entity moba. Bez něj každá skupina spouští pravidlo                                                                                                                                                                                             |
| `network`            | text                                  | žádný          | Pro triggery `portway_*`: síť průchodu. Bez ní platí jakákoli síť                                                                                                                                                                                                                                                      |
| `reason`             | text                                  | žádný          | Pro `portway_refused`: `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` nebo `item`. Pro `portway_forget`: `gone`, `player` nebo `command`. Bez něj platí jakýkoli důvod                                                                                                                        |
| `requires`           | seznam id módů nebo namespace balíčků | žádný          | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                      |

### Kdy

*karty*

`when` obsahuje podmínky, které musí všechny platit ve chvíli, kdy se spouštěč spustí.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "minecraft:overworld", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

| Nastavení                   | Typ                | Co kontroluje                                                                                                                                                                                                            |
| --------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `biomes`                    | seznam             | Hráč stojí v jednom z těchto biomů, zapsaných jako u spouštěče                                                                                                                                                           |
| `environments`              | seznam             | Jedno z těchto prostředí je v hráčově dimenzi zapnuté, včetně `default`                                                                                                                                                  |
| `season`                    | seznam             | Dimenze je podle ročního hodinového cyklu v jednom z těchto ročních období, i když bylo prostředí přepnuto ručně. Název ročního období je první název prostředí u položky `order` ročních období                         |
| `dimension`                 | text               | Dimenze, jejíž roční období `season` čte, registrový název dimenze, například `minecraft:overworld`. Bez něj se bere hráčova dimenze                                                                                     |
| `dimensionIs`               | seznam             | Hráč je v jedné z těchto dimenzí, každá jako id dimenze, například `minecraft:the_nether`. `dimension` jen vybírá hodiny ročních období, takže toto je test, kde hráč stojí                                              |
| `structures`, `radius`      | seznam, celé číslo | Hráč je uvnitř jedné z těchto struktur, zapsaných stejně jako u nastavení `structures` karty. `radius` (výchozí `32`) je, jak blízko se počítá jako uvnitř vlastní struktury balíčku                                     |
| `caveRegions`               | seznam             | Hráč je v jedné z těchto jeskynních oblastí, například `mypack:glowdeep`. Název bez jmenného prostoru převezme vlastní jmenný prostor souboru                                                                            |
| `gate`                      | seznam             | Každá jmenovaná brána, podle klíče nebo názvu souboru, je pro hráče otevřená. Brána, která neexistuje, se počítá jako zavřená                                                                                            |
| `tag`                       | seznam             | Hráč má všechny tyto tagy tabulky skóre, nastavené příkazem `/tag`                                                                                                                                                       |
| `noTag`                     | seznam             | Hráč nemá žádnou z těchto značek tabulky skóre                                                                                                                                                                           |
| `holds`                     | objekt             | Hráč drží předmět v jedné ze rukou: `{ "item": "minecraft:diamond", "count": 2 }`. `item` se zapisuje jako jinde v balíčku, `count` je výchozí `1` a udává, kolik kusů stack potřebuje                                   |
| `timeFrom`, `timeTo`        | celé číslo         | Denní hodiny jsou uvnitř tohoto okna, které může přesahovat půlnoc, například `13000` až `1000`                                                                                                                          |
| `dayAtLeast`                | celé číslo         | Číslo dne je alespoň toto                                                                                                                                                                                                |
| `advancement`               | text               | Hráč má tento pokrok                                                                                                                                                                                                     |
| `portway`, `network`        | text               | Hráč má ve svém seznamu nebo mezi globálními průchody s tímto id bloku nebo z této sítě. Kterékoli z obou lze vynechat                                                                                                   |
| `via`                       | text               | Jen pro pravidlo `dimension_enter`: jak se hráč tam dostal, `portal`, `portway` nebo `command`. Změna dimenze, kterou si nic jiné nepřivlastní, například `/tp`, se počítá jako `command`. Bez něj platí jakýkoli způsob |
| `gameMode`                  | text               | Hráč je v tomto herním režimu: `survival`, `creative`, `adventure` nebo `spectator`                                                                                                                                      |
| `notTeam`                   | text nebo seznam   | Hráč není v žádném z těchto týmů tabulky skóre                                                                                                                                                                           |
| `anyTeam`                   | true nebo false    | `true`: hráč je v nějakém týmu tabulky skóre                                                                                                                                                                             |
| `team`                      | text               | Hráč je v tomto týmu tabulky skóre                                                                                                                                                                                       |
| `dietAtLeast`               | celé číslo         | Zapamatovaná jídla hráče obsahují alespoň tolik různých jídel, nebo s `dietCount` `lifetime` každé jídlo, které hráč kdy snědl (vyžaduje soubor Pestrost jídla)                                                          |
| `dietCount`                 | text               | `memory` (výchozí) nebo `lifetime`: co počítá `dietAtLeast`                                                                                                                                                              |
| `scoreOf`                   | text               | `player` (výchozí) nebo `team`: čí řádek cíle čte `scoreAtLeast`                                                                                                                                                         |
| `objective`, `scoreAtLeast` | text, celé číslo   | Skóre hráče v cíli je alespoň toto                                                                                                                                                                                       |
| `worn`                      | text               | Hráč nosí tento předmět v slotu brnění, nebo ve slotu Curios, když je Curios nainstalován. Jinde v balíčku se zapisuje jako předmět, například `minecraft:iron_helmet`. Spouštěč `worn` ho potřebuje                     |
| `data`                      | objekt nebo seznam | Platí všechny tyto kontroly synchronizovaných hodnot. Viz [Synchronizovaná data](05-creatures-and-hazards.md#synchronizovaná-data)                                                                                       |

### Karta

*karty*

`<namespace>/cards/*.json`

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "sound": "minecraft:block.note_block.chime"
}
```

Karta přijímá členy skriptu vedle svého `runs`, ve stejném objektu: `scriptFile` nebo `script`, `args` a `include`. Skript karty, který vrátí `"cancel"`, kartu zastaví a její funkce neproběhne, protože skript na kartě běží před funkcí. Také `when` karty přijímá člen `script`. Členy skriptu jsou popsány v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Nastavení    | Typ        | Výchozí          | Co dělá                                                                                                                                                                                                                                               |
| ------------ | ---------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | text       | žádný            | První řádek, na středové kartě kreslený větší                                                                                                                                                                                                         |
| `lines`      | seznam     | žádný            | Až šestnáct řádků. Pravidlo potřebuje titulek nebo řádky, kromě vestavěného. Doplní se `{player}`, `{dim}`, `{biome}` a `{day}`; `{text}` je vestavěná zpráva a na samostatném řádku dá všechny její řádky                                            |
| `style`      | text       | `corner`         | `corner` je karta vpravo dole, kterou ukazuje `saysCard`; `center` je karta uprostřed obrazovky; `chat` jsou řádky chatu; `bar` je action bar                                                                                                         |
| `icon`       | text       | `saysIcon`       | Předmět nakreslený na rohové kartě. Prázdný nenakreslí žádný                                                                                                                                                                                          |
| `color`      | text       | `saysColor`      | Barva pozadí karty jako hex                                                                                                                                                                                                                           |
| `image`      | text       | `saysImage`      | PNG z klientských prostředků balíčku, roztažený přes kartu jako její pozadí                                                                                                                                                                           |
| `background` | boolean    | `saysBackground` | `true`: panel, jeho okraj a barevný pruh se kreslí. `false` zahodí panel, jeho okraj a barevný pruh; text si drží stín a `image` se stále kreslí                                                                                                      |
| `font`       | text       | `saysFont`       | Písmo, jímž se kreslí text karty, jako `namespace:name`. Prázdné používá písmo RDPL                                                                                                                                                                   |
| `ticks`      | celé číslo | `0`              | Jak dlouho karta zůstává, včetně mizení. `0` ponechá standardních 160                                                                                                                                                                                 |
| `sound`      | text       | žádný            | ID zvukové události, například `minecraft:entity.player.levelup`, se přehraje každému hráči, kterému se karta ukáže. Prázdné nepřehraje nic                                                                                                           |
| `audience`   | text       | `player`         | Kdo ji vidí: `player`, `everyone`, `dimension` (všichni v dimenzi hráče) nebo `team` (tým hráče na tabulce skóre)                                                                                                                                     |
| `repeat`     | text       | `always`         | `always`, `once_per_player`, `once_per_world` nebo `once_per_session` (znovu po opětovném přihlášení hráče)                                                                                                                                           |
| `cooldown`   | celé číslo | `0`              | Sekundy, než se pravidlo znovu spustí pro stejného hráče                                                                                                                                                                                              |
| `runs`       | text       | žádný            | Funkce spuštěná jako hráč, když se pravidlo spustí                                                                                                                                                                                                    |
| `sets`       | objekt     | žádný            | Hodnoty synchronizovaných dat nastavené hráči, pro kterého se pravidlo spustí, jako `name: value`. Viz [Synchronizovaná data](05-creatures-and-hazards.md#synchronizovaná-data)                                                                       |
| `worldSets`  | objekt     | žádný            | Hodnoty synchronizovaných dat nastavené pro celý svět, ve stejném tvaru                                                                                                                                                                               |
| `teamSets`   | objekt     | žádný            | Synchronizované hodnoty, které se nastaví pro tým hráče, pro kterého pravidlo běží, ve stejném tvaru                                                                                                                                                  |
| `points`     | objekt     | žádný            | `objective` a `amount` (výchozí `1`): při každém spuštění pravidla se hráči připíše `amount` na cíl souboru skóre, jako při zabití, takže se uplatní součty týmů, `endsAtScore` a dokončené kolo. Cíl, který žádný soubor skóre nevede, nic nevyplácí |
| `loot`       | text       | žádný            | Tabulka kořisti, ze které se losuje pro hráče, kterému se karta ukazuje, při každém spuštění. Prázdná hodnota nelosuje nic                                                                                                                            |
| `dialog`     | text       | žádný            | U pravidla `dialog_pick` id dialogu: spustí ho jen výběr v tomto dialogu                                                                                                                                                                              |

Rohová karta jde do chatu, když je `saysCard` `false`. Co bylo hráči ukázáno, se ukládá u hráče, takže to přežije smrt i přesun mezi dimenzemi; `once_per_world` se ukládá u světa.

`sets` a `worldSets` se použijí, když se pravidlo spustí, až po splnění jeho podmínek a před sestavením karty, takže vlastní text karty už ukazuje nové hodnoty. `title` a `lines` mohou ukázat synchronizovanou hodnotu pomocí `{data:name|fallback}`, viz [Synchronizovaná data](05-creatures-and-hazards.md#synchronizovaná-data).

Písmo RDPL, `resourcedatapackloader:rdpl`, je výchozí pro veškerý text: karty, zprávy Says, uvítání a zadržovací poznámky, úvod do světa i vlastní nabídky hry, chat, HUD a popisky. Jeho tučný a kurzívní řez jsou `resourcedatapackloader:rdpl_bold` a `resourcedatapackloader:rdpl_italic`. Písmo kouzelnického stolu zůstává takové, jaké má hra.

RDPL dodává tato písma a znaky. `font` karty, poznámky nebo úvodu může pojmenovat písmo RDPL krátkým názvem, nebo jeho plným id:

| Název                                                   | Co kreslí                                                                                                                                                                    |
| ------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl` (nebo `resourcedatapackloader:rdpl`)             | Písmo RDPL, s cyrilicí (U+0400 až U+04FF) a runovou abecedou (U+16A0 až U+16F8)                                                                                              |
| `rdpl_runic` (nebo `resourcedatapackloader:rdpl_runic`) | Runová šifra: písmena A až Z a a až z se kreslí jako runy a každý jiný znak se kreslí písmem RDPL. Tučný úsek se kreslí v `rdpl_runic_bold` a kurzívní v `rdpl_runic_italic` |
| Runy, U+16A0 až U+16F8                                  | Zapsané jako samotné runové znaky (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), v jakémkoli textu, který písmo RDPL kreslí, včetně chatu; tučné a kurzívní úseky si drží svůj řez                           |

Písmo karty je definice písma v `assets/<namespace>/font/<name>.json`, ve stejném formátu jako vlastní písma hry, a karta se přizpůsobí šířkám tohoto písma. Poskytovatel `bitmap`, jehož `file` je `<namespace>:font/<name>.png` a jehož `chars` je šestnáct řádků `ascii.png` hry, čte stejné PNG, jaké používá sestavení pro 1.12.2 v `assets/<namespace>/textures/font/<name>.png`, takže jeden balíček kreslí stejné písmo na všech třech verzích. `minecraft:default` pojmenovává písmo hry. Písmo, které nemá žádný balíček, se vrátí k písmu hry s jedním varováním v `rdpl.log`.

Balíček změní písmo RDPL dodáním vlastního `assets/resourcedatapackloader/font/rdpl.json` nebo PNG pod `assets/resourcedatapackloader/textures/font/`, z nichž se kreslí; obojí ho nahradí všude, včetně textu hry. Text hry používá písmo RDPL, protože mód dodává `assets/minecraft/font/default.json` s písmem RDPL na prvním místě a vlastními písmy hry za ním pro každý jiný znak. `assets/minecraft/font/default.json` balíčku se čte před tím od módu, takže kopie vanilla souboru vrátí textu hry jeho vlastní písmo; vlastní text RDPL si ponechá písmo RDPL, pokud `saysFont` není `minecraft:default`.

Titulky a řádky karet, zprávy Says a uvítací a zadržovací poznámky berou vložené značky z tabulky v části Úvod do světa, Formátování textu: tučné, kurzívu, tučnou kurzívu, přeškrtnutí, kód, odkazy a runové úseky. Tučný úsek se kreslí v řezu `_bold` písma a kurzívní v řezu `_italic`; u písma bez tohoto řezu úsek převezme tučný nebo kurzívní styl hry a karta se přizpůsobí úsekům, jak se kreslí. Hráči bez módu dostanou stejné značky jako formátování chatu a runový úsek jako jeho prosté písmena.

### Vestavěná pravidla

*karty*

| Id                       | Zpráva                                                            | Odkud pochází její text                                                                                                           |
| ------------------------ | ----------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:gate_unlocked`     | Brána se otevře                                                   | `unlockedMessage` v [Brány](06-the-world.md#brány)                                                                                |
| `rdpl:gate_blocked`      | Zavřená brána hráče vrátí, na action baru                         | `blockedMessage` v [Brány](06-the-world.md#brány)                                                                                 |
| `rdpl:gate_stay`         | Zbývající čas v dimenzi brány, na action baru                     | `stayMessage` v [Brány](06-the-world.md#brány)                                                                                    |
| `rdpl:gate_expired`      | Časový rozpočet brány je vyčerpán nebo je hráč kvůli němu vrácen  | `onExpire.message` v [Brány](06-the-world.md#brány)                                                                               |
| `rdpl:gate_loot_left`    | Označená kořist zůstane na místě, když hráč opouští dimenzi brány | `dropOnLeave.message` v [Brány](06-the-world.md#brány)                                                                            |
| `rdpl:portway_activated` | Hráč přidá průchod do svého seznamu, na liště akcí                | jazykový soubor                                                                                                                   |
| `rdpl:portway_refused`   | Průchod hráče odmítne, na liště akcí                              | jazykový soubor                                                                                                                   |
| `rdpl:portway_forgot`    | Zastávka opustí seznam hráče, na liště akcí                       | jazykový soubor                                                                                                                   |
| `rdpl:team_joined`       | Hráč se připojí ke straně                                         | `displayName` strany                                                                                                              |
| `rdpl:team_lead`         | Vedení strany přejde na hráče                                     | `leadSays` v [Týmy](#týmy)                                                                                                        |
| `rdpl:team_picked`       | Hráč je vybrán pro stranu                                         | `displayName` strany                                                                                                              |
| `rdpl:team_round_ended`  | Kolo skončilo, takže se hráč přesune na stranu                    | `displayName` strany                                                                                                              |
| `rdpl:downed`            | Hráč je místo smrti sražen                                        | `down.says` v [Týmy](#týmy)                                                                                                       |
| `rdpl:revived`           | Spoluhráč oživí sraženého hráče                                   | `down.revivedSays` v [Týmy](#týmy)                                                                                                |
| `rdpl:lobby_joins`       | Hráč, který se přihlásí uprostřed kola, je poslán do lobby        | `opens.joinsSays` v [Lobby](#lobby)                                                                                               |
| `rdpl:lobby_note`        | Řádek lobby uprostřed obrazovky                                   | `opens.says`, `opens.leaderSays` v [Lobby](#lobby)                                                                                |
| `rdpl:scoring_results`   | Pořadí na konci kola, každému hráči                               | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` v [Výsledky](#výsledky) |
| `rdpl:scoring_out`       | Vyřazený hráč                                                     | `ends.outSays` v [Jak kolo končí](#jak-kolo-končí)                                                                                |
| `rdpl:reset_lead`        | Vedoucí resetuje kolo                                             | `reset.leadSays` v [Resetování kola](#resetování-kola)                                                                            |
| `rdpl:reset_vote`        | Je svoláno hlasování o resetu                                     | `reset.voteSays`                                                                                                                  |
| `rdpl:reset_pass`        | Hlasování projde                                                  | `reset.passSays`                                                                                                                  |
| `rdpl:reset_fail`        | Hlasování neprojde                                                | `reset.failSays`                                                                                                                  |
| `rdpl:anvil_waits`       | Práce kovadliny čeká na pokrok                                    | [Práce s kovadlinou](04-crafting-loot-and-trade.md#práce-s-kovadlinou)                                                            |
| `rdpl:threat`            | Změní se pásmo hrozby hráče                                       | `threatSays`                                                                                                                      |
| `rdpl:prospect`          | Každý řádek, který hlásí nález při průzkumu                       | nález                                                                                                                             |
| `rdpl:prospect_none`     | Průzkum nic nenašel                                               | jazykový soubor                                                                                                                   |
| `rdpl:board_result`      | Skončí desková hra                                                | jazykový soubor                                                                                                                   |
| `rdpl:pregen_ended`      | Předgenerování skončí nebo se zastaví                             | `pregenFinishedSays`, `pregenStoppedSays` v [Předgenerování](07-generating-the-world.md#předgenerování)                           |
| `rdpl:pregen_running`    | Řádek průběhu, který hráč vidí při připojení během předgenerování | `pregenRunningSays`                                                                                                               |

`welcomeSays` není pravidlo a drží si své logo; pravidlo `first_join` nebo `dimension_enter` se k němu přidá. Odpočty a součty kola na action baru zůstávají takové, jak je určují jejich nastavení.

## Dialogy

*herní režimy*

`<namespace>/dialogs/*.json`

Název souboru si zvolíš sám, čte se jen složka, a více souborů se skládá. Každý soubor je jeden dialog a jeho id je `<namespace>:<file name>`. Varianta entity otevře dialog přes klíč `dialog`: pravý klik na tuto entitu pak ukáže uzel `start` dialogu místo toho, co entita při pravém kliku jinak dělá, třeba místo obchodní obrazovky vesničana.

```json
{
  "start": "hello",
  "title": "{npc}",
  "icon": "minecraft:emerald",
  "color": "3A2A10",
  "font": "mypack:runes",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}.", "What brings you to {biome}?"],
      "replies": [
        { "text": "Who are you?", "goto": "who" },
        { "text": "I want work.", "runs": "mypack:give_work", "card": "mypack:work_card" },
        { "text": "Adventure only.", "when": { "gameMode": "adventure" } },
        { "text": "Goodbye." }
      ]
    },
    "who": { "title": "The Guide", "lines": ["I keep the road."], "replies": [{ "text": "Back.", "goto": "hello" }] }
  }
}
```

První odpověď vede do uzlu `who`, který má vlastní `title` a odpověď zpět. Druhá spustí funkci a ukáže kartu. Třetí je skrytá, dokud hráč není v dobrodružném režimu, a poslední nemá `goto`, takže rozhovor končí.

### Klíče dialogu

*dialogy*

`opens` a `closes` přijímají tvar objektu, s `runs` a členy skriptu vedle něj. Odpověď přijímá členy skriptu přímo, vedle svého `runs`. Odpověď, jejíž skript vrátí `"cancel"`, výběr odmítne a uzel se nakreslí znovu, a její funkce neproběhne. `when` startu a `when` odpovědi přijímají také člen `script`. Členy skriptu jsou popsány v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

Odpověď v uzlu může nést vlastní skript stejným způsobem:

```json
{ "text": "I want work.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Nastavení         | Typ                                   | Výchozí          | Co dělá                                                                                                                                                                                                                                                             |
| ----------------- | ------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `start`           | text                                  | žádný, povinné   | Název uzlu, ve kterém rozhovor začíná. Dialog, jehož `start` není mezi jeho uzly, se zahodí                                                                                                                                                                         |
| `nodes`           | objekt                                | žádný, povinné   | Uzly, každý pod svým názvem. Nejvýše 64                                                                                                                                                                                                                             |
| `title`           | text                                  | jméno varianty   | První řádek panelu. `{npc}` je jméno entity                                                                                                                                                                                                                         |
| `icon`            | text                                  | `saysIcon`       | Jako na kartě, viz [Karta](#karta)                                                                                                                                                                                                                                  |
| `color`           | text                                  | `saysColor`      | Jako na kartě, viz [Karta](#karta)                                                                                                                                                                                                                                  |
| `image`           | text                                  | `saysImage`      | Jako na kartě, viz [Karta](#karta)                                                                                                                                                                                                                                  |
| `background`      | boolean                               | `saysBackground` | `true`: jako na kartě, viz [Karta](#karta). `false`: nekreslí se panel, okraj ani barevný pruh                                                                                                                                                                      |
| `font`            | text                                  | `saysFont`       | Jako na kartě, viz [Karta](#karta)                                                                                                                                                                                                                                  |
| `titleColor`      | text                                  | `FFFFFF`         | Barva nadpisu jako hex                                                                                                                                                                                                                                              |
| `textColor`       | text                                  | `E8E8E8`         | Barva řádků textu jako hex                                                                                                                                                                                                                                          |
| `replyColor`      | text                                  | `FFFFFF`         | Barva odpovědí jako hex                                                                                                                                                                                                                                             |
| `hoverColor`      | text                                  | `FFFF55`         | Barva odpovědi pod ukazatelem jako hex                                                                                                                                                                                                                              |
| `hoverBackground` | text                                  | `FFFFFF`         | Barva pásu za odpovědí pod ukazatelem jako hex. Vykresluje se průhledně                                                                                                                                                                                             |
| `history`         | boolean                               | `true`           | `true` ukáže tlačítka `<` a `>`, kterými se lze vrátit na řádky už zobrazené v tomto rozhovoru. `false` je odstraní                                                                                                                                                 |
| `requires`        | seznam id módů nebo namespace balíčků | žádný            | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                   |
| `starts`          | seznam objektů                        | žádný            | Každá položka je `{ "node", "when" }`, `when` jako v [Kdy](#kdy). První položka, jejíž `when` platí, nebo která žádné nemá, vybere uzel, ve kterém se rozhovor otevře. `node` musí jmenovat jeden z uzlů. Když žádná položka neplatí, rozhovor se otevře na `start` |
| `closes`          | id funkce                             | žádný            | Spustí se jako hráč, když rozhovor skončí, ať skončí jakkoli                                                                                                                                                                                                        |

### Klíče uzlu

*dialogy*

| Nastavení | Typ    | Výchozí         | Co dělá                                                                                                        |
| --------- | ------ | --------------- | -------------------------------------------------------------------------------------------------------------- |
| `title`   | text   | titulek dialogu | Nahradí `title` dialogu, dokud se tento uzel zobrazuje                                                         |
| `lines`   | seznam | žádný           | Až šestnáct řádků. `{player}`, `{npc}`, `{dim}`, `{biome}` a `{day}` se doplní                                 |
| `replies` | seznam | žádný           | Až osm odpovědí, zobrazených jako číslovaný seznam. Uzel bez odpovědí jen ukáže své řádky a rozhovor tam končí |

### Klíče odpovědi

*dialogy*

| Nastavení   | Typ     | Výchozí           | Co dělá                                                                                                                                                                                                                                                                                                  |
| ----------- | ------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `text`      | text    | žádný, povinné    | Odpověď tak, jak ji hráč čte. Odpověď bez `text` se zahodí                                                                                                                                                                                                                                               |
| `goto`      | text    | žádný             | Uzel, kam se pokračuje, podle názvu. Odpověď, jejíž `goto` nepojmenuje žádný uzel, se zahodí                                                                                                                                                                                                             |
| `card`      | text    | žádný             | Id pravidla z [Karty](#karty), které se ukáže při výběru odpovědi. Jeho `when`, `repeat` a `cooldown` se přeskočí, `runs` se spustí i tak                                                                                                                                                                |
| `runs`      | text    | žádný             | Funkce spuštěná jako hráč při výběru odpovědi. Takto odpověď spouští příkazy                                                                                                                                                                                                                             |
| `takes`     | objekt  | žádný             | Předmět, který odpověď bere, jako `{ "item", "count" }`, `count` je výchozí 1. Odpověď je skrytá hráči, který ho nemá. Při výběru se hráč zkontroluje znovu, a pokud ho nemá, uzel se nakreslí znovu, jinak se předmět vezme. Předmět, který nejmenuje nic použitelného, odpověď přeskočí a zapíše chybu |
| `loot`      | text    | žádný             | Tabulka kořisti, ze které se losuje pro hráče, který vybral, po `runs` a `card` výběru                                                                                                                                                                                                                   |
| `when`      | objekt  | žádný             | Podmínky z [Kdy](#kdy). Odpověď, která je nesplní, je skrytá                                                                                                                                                                                                                                             |
| `close`     | boolean | `true` bez `goto` | `true`: po výběru rozhovor ukončí. Při nastaveném `goto` nic nedělá. `false`: rozhovor zůstane otevřený i po výběru                                                                                                                                                                                      |
| `trade`     | boolean | `false`           | `true`: po výběru otevře vlastní obchody mluvčího a ukončí rozhovor, takže `goto` se ignoruje. Mluvčí, který není obchodník nebo právě obchoduje, nic neotevře a rozhovor přesto skončí. `false`: žádné obchody se neotevřou                                                                             |
| `sets`      | objekt  | žádný             | Hodnoty synchronizovaných dat nastavené pro hráče, který vybral odpověď, jako `name: value`. Viz [Synchronizovaná data](05-creatures-and-hazards.md#synchronizovaná-data)                                                                                                                                |
| `worldSets` | objekt  | žádný             | Hodnoty synchronizovaných dat nastavené pro celý svět, ve stejném tvaru                                                                                                                                                                                                                                  |
| `teamSets`  | objekt  | žádný             | Synchronizované hodnoty, které se nastaví pro tým hráče, pro kterého pravidlo běží, ve stejném tvaru                                                                                                                                                                                                     |

Výběr nejdřív spustí `runs`, potom ukáže `card` a pak přejde na `goto` nebo rozhovor ukončí. Dialog si sám nic nepamatuje: neukládá se a rozhovor, který hráč zavřel nebo který přerušilo odhlášení, nelze obnovit. Větev, která si má něco zapamatovat, nastaví ve své funkci skóre nebo štítek.

Výběr nejdřív nastaví `sets` a `worldSets`, potom spustí `runs`. `title` dialogu, `title` a `lines` uzlu a `text` odpovědi mohou ukázat synchronizovanou hodnotu pomocí `{data:name|fallback}`. `when` odpovědi ji může otestovat přes `data`, viz [Synchronizovaná data](05-creatures-and-hazards.md#synchronizovaná-data). Uzel ukazuje hodnoty tak, jak jsou v okamžiku vykreslení, takže odpověď, která hodnotu nastaví a přejde na jiný uzel, tam ukáže novou hodnotu.

Klient s módem ukáže dialog jako panel u dolního okraje obrazovky, s jedním řádkem pro každou odpověď. Klikni na řádek nebo stiskni jeho číslo, 1 až 8; Esc nebo klávesa inventáře rozhovor zavře. Vanilla klient dostane stejný text jako řádky chatu, kde je každá odpověď klikací `[n]`, která spustí `/rdplserver talk n`. Server přijme výběr jen tehdy, když entita žije a je nejvýše 8 bloků od hráče, a ignoruje číslo, které aktuální uzel nemá; obrazovka se sama zavře, když se hráč vzdálí o více než 8 bloků. Chybějící `start`, odpověď bez `text` a neznámé `goto` se zapíší do logu a zahodí dialog nebo odpověď; varianta entity, jejíž `dialog` žádný balíček neposkytuje, se zapíše do logu a zůstane bez dialogu. Vysoký panel má vpravo posuvník a posouvá se také kolečkem myši nad panelem.

## Kostky a balíčky karet

*herní režimy*

`<namespace>/dice/*.json`

Název souboru si zvolíš sám a více souborů se sčítá. Soubor pojmenovává kostky, jejichž stěny mají váhy, balíčky karet, ze kterých se táhne bez vracení, dále kdo ve výchozím stavu slyší hod a znění výsledků. Samotné hody se provádějí příkazem [`/rdplserver game`](11-reference.md#hry) a libovolným předmětem s [`rolls`](03-blocks-and-items-1.md#klíče-souboru-předmětu).

```json
{
  "audience": "all",
  "dice": {
    "fate": { "plus": 1, "blank": 2, "minus": 1 }
  },
  "decks": {
    "mobs": ["Creeper", "Zombie", "Skeleton", "Enderman"]
  },
  "says": {
    "coin": "{player} tosses the old coin: {result}",
    "pickplayer": "{player} picks a player: {result}",
    "pickteam": "{player} picks a team: {result}",
    "heads": "heads",
    "tails": "tails",
    "lastnone": "No rolls yet",
    "nobody": "There is nobody to pick from",
    "notallowed": "You are not allowed to run that part of /rdplserver game",
    "usage": "/rdplserver game <coin|die|dice|deck|teamroll|tiebreak>",
    "die": "{player} rolls {dice}: {result}",
    "packdie": "{player} rolls {die}: {result}",
    "dice": "{player} rolls {dice}: {rolls} = {result}",
    "advantage": "{player} rolls {dice} with advantage: {first} and {second}, keeps {result}",
    "disadvantage": "{player} rolls {dice} with disadvantage: {first} and {second}, keeps {result}",
    "pickmember": "{player} picks from {team}: {result}",
    "draw": "{player} draws from {deck}: {result} ({left} left)",
    "reshuffled": "{deck} was empty, so it is reshuffled: {player} draws {result} ({left} left)",
    "shuffle": "{player} shuffles {deck}: {left} cards",
    "left": "{deck} has {left} card(s) left",
    "empty": "{deck} is empty, so shuffle it first",
    "nodeck": "There is no deck called {deck}",
    "teamroll": "{member} rolls {dice}: {result}",
    "teamrollwin": "{result} wins the team roll with {score}",
    "tiebreak": "The tie in {objective} between {sides} goes to {result}",
    "notie": "{objective} has no tie at the top",
    "noobjective": "There is no objective called {objective}",
    "turn": "{group}'s turn: {seconds} seconds",
    "turnclock": "{group}'s turn: {seconds}",
    "turnwarn": "{group}: {seconds} seconds left",
    "turnout": "{group} ran out of time",
    "turnpass": "{group} passes the turn",
    "turngap": "Next turn in {seconds}",
    "notturn": "It is not your turn",
    "noturns": "No turns are running",
    "badsides": "A die has 2 to 1000 sides, not {sides}",
    "badroll": "'{roll}' is not a roll such as 2d6+1, with 1 to 100 dice of 2 to 1000 sides",
    "badaudience": "'{audience}' is not self, team, all, radius <blocks> or silent",
    "nodie": "There is no die called {name}",
    "noteam": "There is no team called {team}"
  }
}
```

Položky `runs` na jednotlivé karty balíčku přijímají tvar objektu, takže funkce karty může nést vlastní členy skriptu vedle `runs`. Funkce běží první, pak skript. Členy skriptu jsou popsány v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse"],
      "runs": { "Curse": { "runs": "mypack:bad_luck", "scriptFile": "scripts/curse.js", "args": { "power": 2 } } }
    }
  }
}
```

| Klíč balíčku | Typ                    | Výchozí | Co dělá                                                                                                                      |
| ------------ | ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `runs`       | objekt z textu na text | prázdný | Text karty na funkci, která se spustí, když se karta táhne, po `loot`. Hráč, který táhne, je ten, za něhož se funkce spouští |
| `loot`       | objekt z textu na text | prázdný | Text karty na tabulku kořisti, která se hodí do inventáře tahajícího hráče při tahu karty, před spuštěním funkce             |

Karta `roll` může shodovat jednu taženou kartu přes `drew` a skript může poslouchat každý hod přes `dice_roll`.

| Klíč       | Typ    | Výchozí | Co dělá                                                                                                                                                                                                                                                                  |
| ---------- | ------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `audience` | text   | `all`   | Kdo slyší hod, který nepojmenovává vlastní publikum: `self`, `team`, `all`, `radius <blocks>` nebo `silent`. Vyhrává první balíček, který ho nastaví; pozdější se zapíše do logu                                                                                         |
| `dice`     | objekt | prázdný | Název kostky na objekt stěny a váhy. Stěna s váhou 2 padá dvakrát tak často jako stěna s váhou 1. Váhy jsou celá čísla 1 nebo víc                                                                                                                                        |
| `decks`    | objekt | prázdný | Název balíčku karet na jeho seznam karet, nebo na objekt `{ "cards": [...], "reshuffle": false }`. `reshuffle` je `true`, pokud není nastaveno jinak: tah z prázdného balíčku zamíchá všechny karty a táhne. S `false` zůstane balíček prázdný až do `game deck shuffle` |
| `says`     | objekt | prázdný | Klíč znění na text, použitý místo vlastního znění módu ve všech jazycích. Klíče a jejich zástupné značky jsou níže                                                                                                                                                       |

Název kostky nebo balíčku karet patří prvnímu balíčku, který ho načte. Jiný balíček se stejným názvem nebo s názvem `coin` se vynechá a v logu se objeví chyba. Kostka z balíčku se hází příkazem `game die <name>` a ukáže svou stěnu; uložena jako skóre se počítá jako pořadí stěny v souboru, počínaje 1.

Balíček karet je hromádka, která ubývá. `game deck draw <name>` vezme jednu náhodnou kartu z toho, co zbylo, a nic se nevrací, dokud se prázdný balíček sám nezamíchá při dalším tahu nebo dokud `game deck shuffle <name>` nevrátí všechny karty. Hromádka se ukládá se světem, takže restart ji nezamíchá znovu.

Každý hod používá vlastní náhodu světa a zapisuje se do logu s tím, kdo ho provedl, co provedl a co padlo. `game last` ukáže nejnovější z nich. Výsledky se posílají jako běžné řádky chatu sestavené na serveru, takže je přečte i hráč bez módu. Zápis kostek se čte jako počet, `d`, počet stěn a volitelný modifikátor: `3d8-2` jsou tři osmistěnné kostky sečtené dohromady minus 2 a `d20` je jedna dvacetistěnná kostka. Chat i log hod vypíšou slovy, například „Boss hodil 3 osmistěnnými kostkami, minus 2: [2, 6, 7] = 13“, a `{dice}` obsahuje právě toto znění.

Předmět umí uložit, co hodil, a karta umí na hod odpovědět. Předmět níže při použití hodí `2d6`, oznámí to posluchačům a zapíše součet jako skóre držitele do cíle `dice_total`. Karta se ukáže, když někdo hodí `2d6` a padne mu 10 nebo víc, a spustí funkci, která si toto skóre může přečíst.

```json
{
  "type": "basic",
  "rolls": "2d6",
  "rollStore": "dice_total",
  "cooldown": 20,
  "variants": { "dice_pair": { "maxSize": 16 } }
}
```

```json
{
  "trigger": "roll",
  "roll": "2d6",
  "atLeast": 10,
  "title": "Šťastný hod",
  "lines": ["{player} hodil vysoko."],
  "runs": "mypack:lucky_throw"
}
```

Kartu spustí jak `/rdplserver game`, tak hod předmětem, a to po uložení skóre. Hod z konzole nebo příkazového bloku nemá hráče, a proto žádnou kartu nespustí. Bez `rollStore` a `roll` se předmět i karta chovají jako dřív.

| Klíč znění                                                    | Zástupné značky                                                      |
| ------------------------------------------------------------- | -------------------------------------------------------------------- |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                               |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | žádné                                                                |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                          |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                                      |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                          |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`              |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                                     |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                           |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                       |
| `left`, `empty`, `nodeck`                                     | `{deck}` a `{left}` pro `left`                                       |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                                     |
| `teamrollwin`                                                 | `{result}`, `{score}`                                                |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                                 |
| `notie`, `noobjective`                                        | `{objective}`                                                        |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                               |
| `turnout`, `turnpass`                                         | `{group}`                                                            |
| `turngap`                                                     | `{seconds}`                                                          |
| `notturn`, `noturns`                                          | žádné                                                                |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}` v tomto pořadí |

Vlastní znění módu je v jeho jazykových souborech jako `rdpl.game.<key>`, takže ho balíček zdrojů může měnit také po jednotlivých jazycích.

## Deskové hry

*herní režimy*

`<namespace>/games/*.json`

Soubor je jedna desková hra pojmenovaná podle názvu souboru. Určuje herní desku, obě strany, figury a jejich tahy, výchozí postavení i to, co výsledek vyplatí. `game board start <game> <board>` postaví desku tam, kde stojí odesílatel, nebo na zadané pozici: pole se kladou o jeden blok níž, sloupce vedou na východ a řady na jih a každá figura je mob podle volby balíčku, držený na místě, tichý a nezranitelný, pojmenovaný podle své strany. Sebraná figura stojí vedle desky.

```json
{
  "name": "Chess",
  "board": { "files": 8, "ranks": 8, "light": "minecraft:quartz_block", "dark": "minecraft:coal_block" },
  "sides": [
    { "name": "White", "color": "white" },
    { "name": "Black", "color": "dark_gray" }
  ],
  "pieces": {
    "pawn": {
      "letter": "p", "value": 1, "mobs": ["minecraft:snow_golem", "minecraft:zombie"],
      "moves": [
        { "steps": [[0, 1]], "captures": "never", "firstRange": 2 },
        { "steps": [[-1, 1], [1, 1]], "captures": "only" }
      ],
      "enPassant": true, "promotes": ["queen", "rook", "bishop", "knight"]
    },
    "knight": {
      "letter": "n", "value": 3, "mobs": ["minecraft:horse", "minecraft:skeleton_horse"],
      "moves": [{ "steps": [[1, 2], [2, 1], [2, -1], [1, -2], [-1, -2], [-2, -1], [-2, 1], [-1, 2]] }]
    },
    "bishop": {
      "letter": "b", "value": 3, "mobs": ["minecraft:villager", "minecraft:witch"],
      "moves": [{ "steps": [[1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "rook": {
      "letter": "r", "value": 5, "mobs": ["minecraft:iron_golem", "minecraft:wither_skeleton"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1]], "slides": true }]
    },
    "queen": {
      "letter": "q", "value": 9, "mobs": ["minecraft:polar_bear", "minecraft:blaze"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "king": {
      "letter": "k", "value": 0, "royal": true, "castles": "rook", "mobs": ["minecraft:evoker", "minecraft:vindicator"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]] }]
    }
  },
  "setup": ["RNBQKBNR", "PPPPPPPP", "........", "........", "........", "........", "pppppppp", "rnbqkbnr"],
  "rules": { "quietDraw": 100, "repeatDraw": 3 },
  "clock": { "minutes": 10, "addSeconds": 2 },
  "ai": 2,
  "quiet": false,
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1 }
}
```

Klíče výsledku `wins`, `loses` a `draws` přijímají tvar objektu, s `runs` a členy skriptu vedle něj. Funkce běží první, pak skript. Členy skriptu jsou popsány v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Klíč                 | Typ             | Výchozí          | Co dělá                                                                                                                                                                                                 |
| -------------------- | --------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`               | text            | název souboru    | Jméno zobrazené v chatu a u výsledku                                                                                                                                                                    |
| `board`              | objekt          | 8 × 8            | `files` a `ranks`, každé 2 až 16, a stavy bloků `light` a `dark` položené pod pole. Když chybí, země zůstane, jaká je                                                                                   |
| `sides`              | seznam          | `White`, `Black` | Dva objekty `name` a `color`, barva chatu. První strana táhne první a staví z velkých písmen                                                                                                            |
| `pieces`             | objekt          | žádný            | Název figury na objekt klíčů figury níže                                                                                                                                                                |
| `setup`              | seznam          | žádný            | Jeden text na řadu, řada 1 první. Písmeno figury ji položí, velké pro první stranu a malé pro druhou, a `.` nechá pole prázdné                                                                          |
| `rules`              | objekt          | žádný            | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw` a `respectsClaims`, níže                                                                                                                      |
| `clock`              | objekt          | žádný            | `minutes` pro každou stranu a `addSeconds` přidané po každém tahu. Strana, jíž vyprší čas, prohrává                                                                                                     |
| `ai`                 | číslo           | `2`              | Úroveň počítače, 1 až 4, pro stranu, kterou nikdo nedrží                                                                                                                                                |
| `result`             | objekt          | žádný            | `objective` vyplacený na konci hry, s body `win`, `draw` a `loss`, 1, 0 a 0, když chybí                                                                                                                 |
| `result.paysSelf`    | true nebo false | `true`           | `true`: hráč, který drží obě strany, je vyplacen za obě. `false`: když jeden hráč drží obě strany, nic se nevyplácí                                                                                     |
| `result.paysClosed`  | true nebo false | `true`           | `true`: body se vyplácejí, i když je bodování zavřené, například při čekání v lobby. `false`: když je bodování zavřené, nic se nevyplácí. Body se nikdy nevyplácejí do kola, které už skončilo          |
| `result.paysMembers` | true nebo false | `false`          | `true`: body jdou každému online členovi týmu držitele, podle toho, co říkají `individuals` a `teamTotals` cíle. `false`: vyplatí se řádek samotného držitele                                           |
| `result.draws`       | text            | žádný            | Funkce spuštěná jako každý online hráč, který drží některou ze stran, když hra skončí remízou. Stejné pravidlo platí pro hráče, který drží obě strany                                                   |
| `result.loot`        | text            | žádný            | Tabulka kořisti, ze které se losuje pro každého online hráče, který drží vítěznou stranu, a stacky jdou do jeho inventáře. Při remíze se nic nelosuje                                                   |
| `seat`               | objekt          | žádný            | Podmínka `when`, jako na kartě, kterou musí hráč splnit, aby se posadil na volné místo. Hráč, který ji nesplní, je odmítnut řádkem v chatu a místo nezíská. Místo, které už drží, se znovu nekontroluje |
| `quiet`              | true nebo false | `false`          | `true`: vynechá z chatu řádky tahů, výběrů a šachů. Odmítnutí a výsledek se stále posílají a každý tah se stále zapisuje do `logs/rdpl.log`. `false`: řádky tahů, výběrů a šachů jdou i do chatu        |

| Klíč figury | Typ             | Co dělá                                                                                                                                                                                                                                                                                                                          |
| ----------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `letter`    | text            | Písmeno použité v `setup` a v `game board show`                                                                                                                                                                                                                                                                                  |
| `value`     | číslo           | Její cena pro počítač                                                                                                                                                                                                                                                                                                            |
| `mobs`      | seznam          | Mob pro každou stranu, první strana první. `mob` dává jednoho pro obě                                                                                                                                                                                                                                                            |
| `moves`     | seznam          | Kroky jako objekty: `steps`, seznam odsazení `[file, rank]` viděných od vlastního konce strany; `slides`, pro pokračování, dokud nenarazí; `captures`, `both` (výchozí), `never`, `only` nebo `hop`, který přeskočí figuru druhé strany na prázdné pole za ní a vezme ji; a `firstRange`, kolik kroků smí udělat při prvním tahu |
| `royal`     | true nebo false | `true`: strana prohrává, když je tato figura v matu, a žádný tah ji nesmí nechat napadenou. Bez královské figury strana, která zůstane bez tahu, prohrává. `false`: mat touto figurou hru neukončí                                                                                                                               |
| `enPassant` | true nebo false | `true`: smí vzít figuru, která právě přeskočila dvě pole kolem ní. `false`: braní mimochodem není možné                                                                                                                                                                                                                          |
| `castles`   | text            | Partnerská figura: tato figura se posune o dvě pole k nepohnutému partnerovi, který ji přeskočí                                                                                                                                                                                                                                  |
| `promotes`  | seznam          | Čím se smí stát na vzdálené řadě. Použije se první, pokud tah nejmenuje jinou                                                                                                                                                                                                                                                    |

| Pravidlo         | Co dělá                                                                                                                                                                                                                                                  |
| ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | Strana, která může brát, musí brát                                                                                                                                                                                                                       |
| `chainCaptures`  | Po braní skokem pokračuje stejná figura v braní, dokud může                                                                                                                                                                                              |
| `quietDraw`      | Kolik tahů v řadě, počítáno za obě strany, smí uplynout bez braní nebo tahu figury, která může být proměněna, než je hra remíza. 0 nikdy nekončí remízou                                                                                                 |
| `repeatDraw`     | Hra je remíza, když se stejná pozice se stejnou stranou na tahu objeví tolikrát; 3 je šachové trojnásobné opakování. Počítají se jen pozice od posledního braní nebo tahu figury, která může být proměněna. 0 nikdy nekončí remízou                      |
| `respectsClaims` | `true`: hráč potřebuje oprávnění claimu na poli (blok pole při kliknutí na pole nebo figuru, výchozí pole pro `game board move`), aby mohl vybrat, táhnout nebo se posadit; odmítnutý hráč dostane řádek v chatu. `false` (výchozí): claimy se neověřují |
| `fakePlayers`    | `false`: falešný hráč, například stroj nebo dávkovač, je odmítnut při každém kliknutí a tahu. `true` (výchozí): hraje jako kdokoli jiný                                                                                                                  |
| `reach`          | Kolik bloků od startovní pozice desky smí hráč být v dimenzi desky, aby kliknul na figuru nebo pole nebo použil `game board move`. 0 (výchozí) nenastaví žádný limit                                                                                     |

Strana patří prvnímu hráči, který klikne pravým tlačítkem na některou její figuru, nebo jeho týmu na výsledkové tabuli, pokud v nějakém je, takže ji pak může hrát kterýkoli člen. Stranu, kterou nikdo neovládá, hraje počítač, jakmile je druhá strana na tahu, nebo ihned, když pro ni `game board ai` nastaví úroveň; počítač přemýšlí mimo vlákno serveru a svůj tah provede na něm. Pravým tlačítkem na figuru zobrazíš, kam může jít, a pak pravým tlačítkem na pole nebo figuru druhé strany tam táhneš. `game board move` dělá totéž podle názvů polí, například `e2 e4`, s názvem figury na konci pro proměnu. Když tah proměňuje a `promotes` uvádí víc než jednu figuru, hráč si vybere z klikacích voleb v chatu; první se zahraje, pokud do 10 sekund nepřijde žádná volba nebo hráč klikne místo toho na desku. Počítač vybere tu, kterou považuje za nejlepší. Figura, která bere, nejprve udeří sebranou švihem, zablikáním poranění a zvukem úderu, ale bez poškození, a sebraná figura se pak přesune do své řady vedle desky.

`game board resign` hru vzdá. `game board draw` nabídne remízu, kterou druhá strana přijme stejným příkazem; počítač ji odmítne, když stojí lépe. `game board takeback` požádá o vrácení posledního tahu žadatele a druhá strana souhlasí stejným příkazem; proti počítači se vrátí okamžitě.

Deska se v uložených datech světa uchovává jako seznam tahů. Při načtení světa nebo opětovném načtení balíčku se pozice přehraje z tohoto seznamu, figury se vrátí tak, aby odpovídaly, a každá starší figura desky se odstraní.

Na konci `result` vyplatí držiteli každé strany do jejího cíle (objective), jako řádek hráče nebo týmu. Výsledek dostanou hráči poblíž desky a ti, kdo drží stranu, jako karta `rdpl:board_result`, pokud ji nastavuje soubor karet, a jinak jako řádek chatu. Znění je v jazykových souborech módu jako `rdpl.game.board.<key>`.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](07-generating-the-world.md) · [Další →](09-control-1.md)
